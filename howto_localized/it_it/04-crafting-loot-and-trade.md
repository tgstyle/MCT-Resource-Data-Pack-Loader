[Indice](../../HOWTO.md#italiano) · [← Precedente](03-blocks-and-items-2.md) · [Successivo →](05-creatures-and-hazards.md)

# Crafting, bottino e scambi

## Blocchi e oggetti disattivati

*crafting, bottino e scambi*

`<namespace>/disabled/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

Toglie blocchi e oggetti dal gioco senza annullarne la registrazione, quindi i mondi mantengono i loro id e basta eliminare il file per riavere tutto. I contenuti di vanilla, delle mod e dei pack sono trattati allo stesso modo, compresi i blocchi e gli oggetti del pack stesso, e disattivare un blocco disattiva il suo oggetto, proprio come disattivare un oggetto disattiva il suo blocco.

```json
{
  "requires": ["thermal"],
  "names": ["thermal:tin_ore", "thermal:deepslate_tin_ore", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "tags": ["forge:ores/tin"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "fluids": ["minecraft:water"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Chiave           | Obbligatorio | Valore                              | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------- | ------------ | ----------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | no           | elenco di nomi di blocchi e oggetti | nessuno     | Cosa viene disattivato. Un nome che termina con `*` corrisponde a ogni nome che inizia con il resto. `"@tab:building_blocks"` corrisponde a ogni oggetto di quella scheda creativa, scritta con l'id della scheda dopo `@tab:` (senza namespace vale `minecraft`); una scheda sconosciuta registra un errore che elenca le schede note e non corrisponde a nulla. `"*"` da solo significa tutto                                                                                                                                                                                                                                                                  |
| `namespaces`     | no           | elenco di id di mod                 | nessuno     | Ogni blocco e oggetto della mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `tags`           | no           | elenco di nomi di tag               | nessuno     | Ogni oggetto del tag di oggetti e ogni blocco del tag di blocchi con quel nome, ed entrambi i tag vengono svuotati. Un `#` iniziale è ammesso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `hideOnly`       | no           | `true` o `false`                    | `false`     | `true` fa sì che questo file nasconda ciò che elenca solo in JEI. Quei blocchi e oggetti restano creabili, piazzabili e utilizzabili                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `untag`          | no           | elenco di nomi di blocchi e oggetti | nessuno     | Toglie gli oggetti elencati da ogni tag di oggetti al caricamento. Restano in gioco, a differenza di quelli disattivati. I nomi si scrivono come in `names`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `hideCategories` | no           | elenco di id di tipi di ricetta JEI | nessuno     | Categorie di ricette JEI da nascondere, per l'id che JEI assegna alla categoria, come `minecraft:smelting` per le ricette del forno. Ogni categoria elencata scompare da JEI e HEI, con le sue ricette. Letta da ogni file, qualunque cosa dica `hideOnly`, e non cambia nulla per il gioco stesso. Un id non valido, o che nessun plugin caricato registra, viene registrato come errore ("Disabled file hides JEI category") e la categoria resta visibile come prima. Senza JEI o HEI non fa nulla. Un pack che vuole nascondere categorie senza un file disattivato usa un [file di visualizzazione](10-other-mods.md#file-di-visualizzazione-delle-ricette) |
| `fluids`         | no           | elenco di nomi di fluidi            | nessuno     | Toglie i fluidi elencati da ogni tag di fluidi al caricamento. Restano in gioco                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `requires`       | no           | elenco di id di mod                 | nessuno     | Il file viene saltato a meno che ogni mod indicata sia caricata. Le voci `config:` e `file:` funzionano come ovunque altrove                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `withPlacedForm` | no           | `true` o `false`                    | `false`     | `true` disattiva anche, per ogni oggetto che questo file seleziona, l'oggetto in cui viene piazzato. Un blocco piazzato scelto solo da un tag di oggetti non è nel tag di blocchi disattivati                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `bridges`        | no           | `true` o `false`                    | `false`     | `true` rimuove anche ogni ricetta i cui dati nominano un oggetto disattivato come risultato, o solo oggetti disattivati in uno slot, il che raggiunge i tipi di ricetta di altre mod. Un file che lo imposta lo attiva per ogni file disattivato                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `dimensions`     | no           | elenco di dimensioni                | nessuno     | Limita ciò che il file disattiva per uso, piazzamento, raccolta e pulizia a queste dimensioni, per nome come `the_nether` o per id completo come `minecraft:the_nether`. Ricette, bottini e scambi restano disattivati ovunque. Un file senza questo campo disattiva ovunque                                                                                                                                                                                                                                                                                                                                                                                     |

Un blocco o un oggetto disattivato:

- scompare da ogni scheda creativa e dalla scheda di ricerca, ed è nascosto in JEI
- non ha nessuna ricetta che lo produca o lo usi: sparisce ogni ricetta di ogni tipo che lo ha come risultato, di crafting, cottura, taglio della pietra e forgiatura, e sparisce anche ogni ricetta con uno slot che solo lui può riempire. Uno slot che accetta anche altro mantiene la sua ricetta, e uno slot a tag la perde semplicemente insieme al tag
- viene tolto da ogni tag di oggetti e di blocchi, ed è elencato invece in `resourcedatapackloader:disabled`
- viene tolto da ogni estrazione di bottino, di bauli, mob e pesca, dai drop dei blocchi e dagli scambi di villici e mercanti ambulanti, e una sua pila lasciata cadere svanisce
- non può essere piazzato, usato, brandito né raccolto, e la pila in mano viene eliminata quando un giocatore ci prova
- viene eliminato ovunque compaia una sua pila: dall'inventario e dal baule di Ender del giocatore al login e ogni secondo dopo, da qualsiasi contenitore quando un giocatore lo apre, e da bauli e altri inventari quando si carica il loro chunk
- viene rimosso dal mondo dove è piazzato: ogni suo blocco diventa aria, insieme alla sua entità blocco, quando si carica il suo chunk

Per sostituire i blocchi piazzati con qualcos'altro invece di rimuoverli, dai loro una riga `blockReplacements` come `thermal:tin_ore=minecraft:stone` nel modello di mondo, vedi [Sostituzioni](09-control-1.md#sostituzioni). Un blocco che il processo di sostituzione cambia viene lasciato a quest'ultimo. Le ricette che un'altra mod tiene dentro le proprie macchine appartengono a quella mod e non vengono toccate. Nascondere dalle schede creative e da JEI avviene sul client, quindi un client vanilla elenca comunque l'oggetto. `content.disabled` nella configurazione disattiva la cartella.

Per svuotare un tag lasciando in gioco i suoi oggetti, usa invece un file di tag con `"replace": true` e `"values": []` vuoto, vedi [Tag](03-blocks-and-items-2.md#tag).

## Blocchi degli oggetti

*crafting, bottino e scambi*

`<namespace>/item_locks/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Nasconde gli oggetti dalle schede creative, dalla ricerca creativa e da JEI di un giocatore finché non ottiene un progresso.

```json
{
  "advancement": "mypack:deep_miner",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "tags": ["forge:ingots/tin"],
  "recipes": true,
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Chiave                                                                                                  | Obbligatorio | Valore                          | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                            |
| ------------------------------------------------------------------------------------------------------- | ------------ | ------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`                                                                                           | sì           | `namespace:path`                | nessuno     | Il progresso che un giocatore deve aver ottenuto perché questi oggetti gli vengano mostrati. Un file senza progresso resta bloccato per tutti, come uno che indica un progresso che nessun pack definisce; il log lo segnala all'avvio del server                                                                                                                  |
| `names`                                                                                                 | no           | elenco di nomi di oggetti       | nessuno     | Cosa viene bloccato. Un nome che termina con `*` corrisponde a ogni nome che inizia con il resto. `"@tab:building_blocks"` corrisponde a ogni oggetto di quella scheda creativa, come in un file di disattivazione. `"*"` da solo significa tutto                                                                                                                  |
| `namespaces`                                                                                            | no           | elenco di id di mod             | nessuno     | Ogni oggetto della mod                                                                                                                                                                                                                                                                                                                                             |
| `tags`                                                                                                  | no           | elenco di tag di oggetti        | nessuno     | Ogni oggetto del tag                                                                                                                                                                                                                                                                                                                                               |
| `requires`                                                                                              | no           | elenco di id di mod             | nessuno     | Il file viene saltato a meno che ogni mod indicata sia caricata. Le voci `config:` e `file:` funzionano come ovunque altrove                                                                                                                                                                                                                                       |
| `recipes`                                                                                               | no           | `true` o `false`                | `false`     | `true` blocca anche il crafting: una ricetta di crafting il cui risultato è uno di questi oggetti mostra uno slot del risultato vuoto mentre il blocco è chiuso per quel giocatore, come fa un [blocco delle ricette](#blocchi-delle-ricette). Un giocatore che ha soddisfatto il blocco crea come al solito                                                       |
| `message`                                                                                               | no           | testo o `card:<id>`             | nessuno     | Testo semplice, non una chiave di lingua, mostrato in rosso con i soliti segni di testo (grassetto, corsivo, codice) sopra la barra rapida quando il blocco impedisce un crafting, quindi solo con `recipes` impostato su `true`, al massimo una volta ogni 2 secondi. `card:<id>` mostra invece quella scheda                                                     |
| `withPlacedForm`                                                                                        | no           | `true` o `false`                | `false`     | `true` blocca anche, per ogni oggetto che questo file seleziona, l'oggetto in cui viene piazzato                                                                                                                                                                                                                                                                   |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no           | come in un blocco delle ricette | nessuno     | La condizione che il giocatore deve soddisfare, verificata come per un blocco delle ricette. Con `advancement` impostato, il giocatore deve soddisfare entrambi                                                                                                                                                                                                    |
| `data`                                                                                                  | no           | oggetto o elenco di oggetti     | nessuno     | Controlli dei dati sincronizzati che il giocatore deve soddisfare, scritti come il `data` di un cancello di spawn. Ogni controllo deve valere                                                                                                                                                                                                                      |
| `worn`                                                                                                  | no           | nome dell'oggetto               | nessuno     | Un oggetto che il giocatore deve indossare in uno slot di armatura, o in uno slot di Curios quando Curios è installato                                                                                                                                                                                                                                             |
| `gate`                                                                                                  | no           | id del cancello                 | nessuno     | Un [varco](06-the-world-1.md#varchi) che il giocatore deve aver sbloccato. Un varco che nessuno definisce non si apre mai                                                                                                                                                                                                                                          |
| `fluids`                                                                                                | no           | elenco di nomi di fluidi        | nessuno     | Ogni oggetto che contiene uno di questi fluidi, come un secchio pieno o un oggetto serbatoio. I nomi sono id di fluido completi come `minecraft:lava`                                                                                                                                                                                                              |
| `tooltip`                                                                                               | no           | testo                           | nessuno     | Una riga aggiunta al tooltip di un oggetto bloccato mentre fallisce la condizione `team`, `notTeam`, `anyTeam` o di punteggio del giocatore. Il client vede sempre le squadre e un punteggio solo quando lo scoreboard ha inviato quell'obiettivo, quindi un blocco che attende `tag`, `dietAtLeast`, `data`, `worn`, `gate` o un progresso non mostra alcuna riga |

Un oggetto bloccato resta nascosto nelle schede creative, nella ricerca creativa e in JEI di un giocatore finché non ottiene il progresso. Vale per ogni giocatore, e il server comunica a ogni client quali blocchi sono aperti per quel giocatore.  Un blocco cambia solo ciò che mostrano le liste: l'uso viene trattenuto dai [Blocchi delle ricette](#blocchi-delle-ricette) e da `anvils`, e [Blocchi e oggetti disattivati](#blocchi-e-oggetti-disattivati) toglie un oggetto dal gioco per tutti. Più file si sommano, e un oggetto che corrisponde a due file richiede entrambi i progressi. Un file che non seleziona nessun oggetto viene saltato e il log lo segnala. `content.itemLocks` nella configurazione disattiva la cartella.

## Pesi degli oggetti

*crafting, bottino e scambi*

`<namespace>/weights/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Dà agli oggetti un peso portato e un limite di carico, e rallenta il giocatore a gradini man mano che il carico supera quel limite. Non si pesa nulla finché non è caricato nessun peso. `content.weights` nella configurazione: `true` pesa ciò che caricano i pack; `false` non pesa nulla, qualunque cosa caricano i pack.

```json
{
  "requires": ["thermalfoundation"],
  "unit": "kg",
  "default": 0.5,
  "limit": 120,
  "hardLimit": 1.25,
  "stackBudget": 64,
  "bonuses": [
    { "advancement": "mypack:pack_mule", "add": 40 },
    { "worn": ["mypack:strap_belt"], "add": 25 }
  ],
  "tiers": [
    { "above": 0.75, "speed": -0.10, "color": "FFFF00" },
    { "above": 1.0, "speed": -0.25, "sprint": false, "exhaustion": 0.01, "message": "mypack.weight.heavy",
      "effects": [ { "potion": "minecraft:mining_fatigue", "amplifier": 0 } ] },
    { "above": 1.25, "speed": -0.60, "sprint": false, "jump": false }
  ],
  "containerFactor": 1.0,
  "countContents": "rdpl",
  "wornFactor": 1.0,
  "creative": false,
  "tooltip": true,
  "hud": { "show": "tiers", "anchor": "hotbar", "x": 0, "y": 0, "inventory": true },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone*"], "weight": 1.5 },
    { "tags": ["forge:storage_blocks/iron"], "weight": 8 },
    { "namespaces": ["mypack"], "weight": 1 },
    { "names": ["minecraft:feather"], "weight": 0 }
  ]
}
```

| Chiave            | Obbligatorio | Valore                    | Predefinito | Cosa fa                                                                                                                            |
| ----------------- | ------------ | ------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | no           | elenco di id di mod       | nessuno     | Il file viene saltato a meno che ogni mod indicata sia caricata. Le voci `config:` e `file:` funzionano come ovunque altrove       |
| `unit`            | no           | stringa                   | `""`        | Etichetta per i numeri, come `kg`. Vince l'ultimo file che la imposta                                                              |
| `default`         | no           | numero da 0 in su         | `0`         | Peso di ogni oggetto che nessuna voce nomina. `0` lascia gratuiti gli oggetti senza nome                                           |
| `limit`           | no           | numero sopra 0            | nessuno     | Il limite di carico. Senza, i pesi vengono contati ma nulla viene applicato                                                        |
| `hardLimit`       | no           | numero sopra 0            | nessuno     | Un tetto rigido come multiplo di `limit` (`1.1` significa il 110 per cento). Oltre, viene rifiutato ciò che indica `hardLimitMode` |
| `hardLimitMode`   | no           | `pickup`, `take` o `both` | `both`      | Quale modo di ottenere oggetti il tetto rigido rifiuta, vedi sotto                                                                 |
| `stackBudget`     | no           | numero sopra 0            | nessuno     | Abbassa la dimensione massima della pila di ogni oggetto con peso a questo valore diviso per il peso dell'oggetto, vedi sotto      |
| `stackBudgetMin`  | no           | numero intero da 1 a 64   | `1`         | La dimensione massima della pila più bassa che imposta `stackBudget`                                                               |
| `bonuses`         | no           | elenco di voci bonus      | nessuno     | Ognuna aggiunge al limite finché vale la sua condizione, vedi sotto                                                                |
| `tiers`           | no           | elenco di voci di livello | nessuno     | Gradini di sovraccarico, vedi sotto                                                                                                |
| `containerFactor` | no           | numero da 0 in su         | `1.0`       | Quota del contenuto di un contenitore portato che conta. Il peso del contenitore stesso conta sempre per intero                    |
| `countContents`   | no           | `none`, `rdpl` o `all`    | `rdpl`      | Quali contenitori portati contano il loro contenuto, vedi sotto                                                                    |
| `wornFactor`      | no           | numero da 0 in su         | `1.0`       | Quota degli slot di armature e Curios che conta                                                                                    |
| `creative`        | no           | booleano                  | `false`     | `true`: i giocatori in creativa sono appesantiti. `false`: non lo sono. Gli spettatori non lo sono mai                             |
| `tooltip`         | no           | booleano                  | `true`      | `true`: i tooltip degli oggetti mostrano i pesi, vedi sotto. `false`: non li mostrano                                              |
| `hud`             | no           | oggetto                   | vedi sotto  | La barra del peso e la riga dell'inventario, vedi sotto                                                                            |
| `items`           | no           | elenco di voci oggetto    | nessuno     | Il peso di ogni oggetto o gruppo, vedi sotto                                                                                       |

`items` è un elenco di voci. Ognuna prende `weight` (un numero da 0 in su, obbligatorio; una voce senza viene saltata con una riga nel log) e almeno un modo per scegliere gli oggetti: `names` (le stesse forme del resto: `namespace:name`, e un `*` finale per ogni nome che inizia con il resto; un nome di blocco pesa il suo oggetto), `namespaces` (ogni oggetto della mod) oppure `tags` (ogni oggetto nel tag degli oggetti, scritto `namespace:path` senza `#`). Quando più regole corrispondono a un oggetto, vince la più specifica, in quest'ordine: la chiave `weight` nel file dell'oggetto, del blocco o di un override; una voce `names`; `tags`; `namespaces` o un prefisso `*` finale; e `default`. Una chiave `oreDict` non viene letta su questa riga e registra un avviso.

`bonuses` è un elenco di voci che ognuna aggiunge `add` al limite finché vale una condizione. `add` è un numero, obbligatorio, e può essere negativo. `advancement` (`namespace:path`) vale quando il giocatore l'ha ottenuto, e `worn` (un elenco di nomi di oggetti) vale mentre uno di essi è indossato in uno slot di armatura, della mano secondaria o di Curios. Una voce senza nessuna delle due condizioni viene saltata, e il log lo dice.

`tiers` è un elenco di gradini, ordinati per `above`, che è un multiplo di `limit` (`0.75` significa il 75 per cento). Vale il livello più alto raggiunto, e i livelli non si sommano. Ogni gradino prende `above` (un numero sopra 0, obbligatorio), `speed` (da -1 a 0, predefinito `0`, la variazione della velocità di movimento, quindi `-0.25` è il 25 per cento più lento), `sprint` (booleano, predefinito `true`, `false` impedisce di correre), `jump` (booleano, predefinito `true`, `false` impedisce di saltare), `exhaustion` (un numero da 0 in su, predefinito `0`, esaurimento extra della fame al secondo), `effects` (un elenco degli stessi oggetti che gli effetti del cibo accettano, mantenuti mentre il giocatore è nel livello e rinnovati ogni 2 secondi, con le particelle nascoste) `color` (un colore esadecimale come `FF8800`, predefinito `FFFFFF`, il colore della barra del peso mentre il giocatore è nel livello), e `message` (testo o una chiave di lingua, mostrato nella barra delle azioni quando il giocatore entra nel livello).

Cosa vede il giocatore: con `tooltip` impostato a `true`, il tooltip di un oggetto termina con una riga grigia con il suo peso, più il peso dell'intera pila quando ce n'è più di una, e un contenitore portato aggiunge una riga con il peso del suo contenuto. `hud` accetta `show` (`never`, `tiers` o `always`, predefinito `tiers`, che mostra la barra solo quando si raggiunge il primo livello) e `inventory` (booleano, predefinito `true`, una riga con il totale e il limite sotto la finestra dell'inventario). `anchor` sceglie dove sta la barra: `hotbar` (predefinito, a destra della barra rapida), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` o `bottom_right`. `x` e `y` (numeri interi, predefinito `0`) la spostano poi in pixel della GUI, `x` verso destra e `y` verso il basso; non viene limitato nulla, quindi una barra spostata fuori dallo schermo non si vede. La barra è piena a `limit` per `hardLimit` (a `limit` senza `hardLimit`) e prende il `color` del livello corrente. Nulla di tutto questo viene disegnato finché l'opzione di configurazione `vanillaClients` è attiva.

| Chiave          | Tipo     | Predefinito | Cosa fa                                                                                                                                                  |
| --------------- | -------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hud.actionBar` | booleano | `false`     | `true`: ogni volta che il giocatore passa a un nuovo livello, la barra delle azioni mostra il suo peso, il limite, il livello e la velocità di movimento |

`hardLimit` rifiuta gli oggetti che porterebbero il giocatore oltre `limit` per `hardLimit`. Con `pickup` o `both`, un giocatore raccoglie da una pila lasciata a terra solo quanto ci sta, il resto resta a terra e la barra delle azioni indica che è troppo pesante. Con `take` o `both`, un clic che porterebbe il giocatore oltre il tetto viene rifiutato e nulla si sposta: prelevare da una cassa o da un altro contenitore, dall'output di un tavolo da lavoro o di un forno, oppure da un contenitore portato aperto (in proporzione a `containerFactor`, quindi mai con `1`). Un clic sinistro o uno shift-clic pesa l'intera pila, un clic destro metà di essa arrotondata per eccesso, e la barra delle azioni indica che è troppo pesante. Non verificato: uno shift-clic sull'output di un tavolo da lavoro pesa solo la prima creazione, e uno slot di un altro mod che sovrascrive `mayPickup` senza chiamare l'originale, come lo `SlotItemHandler` di Forge usato da molti blocchi di stoccaggio modded. `stackBudget` imposta la dimensione massima della pila di ogni oggetto a `stackBudget` diviso per il suo peso, arrotondato per difetto, mai sotto `stackBudgetMin` e mai sopra la dimensione massima propria dell'oggetto. Un oggetto con più pesi nei metadati usa il più pesante; gli oggetti danneggiabili, quelli che si impilano già a 1 e quelli che pesano 0 mantengono la loro dimensione massima della pila. `/give` e gli altri comandi rifiutano poi una quantità superiore alla nuova dimensione massima della pila.

Cosa conta come portato: l'inventario principale e la barra rapida, la mano secondaria, la pila sul cursore, gli slot di armatura e Curios (per `wornFactor`), un blocco portato con la funzione di trasporto di RDPL, e i contenitori portati secondo quanto permette `countContents`. Un baule aperto, il baule del Ender e gli oggetti a terra non contano. `countContents` accetta `none` (solo l'oggetto contenitore), `rdpl` (borse e oggetti contenitore di RDPL) oppure `all` (anche qualsiasi altro oggetto portato che contiene oggetti, come uno shulker box o lo zaino di un'altra mod, tramite un item handler o i dati della block entity dell'oggetto con una lista `Items`, annidato fino a 3 livelli). `containerFactor` imposta la quota del contenuto di un contenitore che conta.

I valori sono tenuti in millesimi. Il totale si aggiorna alla raccolta, al lancio, alla creazione, alla fusione, all'uso, al piazzamento, all'apertura e chiusura di un contenitore, al login, alla rinascita, al cambio di dimensione e ai progressi, e viene controllato anche ogni mezzo secondo. Un valore errato registra un errore che nomina il file e viene ignorato. Gli operatori possono leggere il totale di un giocatore con `/rdplserver weight [player]`. La velocità è un modificatore di attributo e non richiede una mod sul client, quindi i pesi funzionano con i client vanilla.

## Ricette e combustibili della fornace

*crafting, bottino e scambi*

`<namespace>/furnace/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

Aggiunge e rimuove ricette della fornace. Una rimozione toglie anche le ricette corrispondenti di forno fusorio, affumicatore e fuoco da campo, dato che 1.12.2 teneva ogni ricetta di cottura nell'unico elenco della fornace; un'aggiunta è solo una ricetta della fornace.

```json
{
  "remove": [
    "minecraft:iron_ingot",
    { "input": "minecraft:gold_ore" },
    { "input": "minecraft:iron_ore", "result": "minecraft:iron_ingot" }
  ],
  "add": [
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0, "time": 100 }
  ],
  "fuel_conversions": [
    { "smelted": "minecraft:wet_sponge", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
  ]
}
```

Voci sotto `add`:

| Chiave       | Obbligatorio | Valore            | Predefinito | Cosa fa                                                                                                                                                         |
| ------------ | ------------ | ----------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | sì           | nome dell'oggetto | nessuno     | Cosa entra                                                                                                                                                      |
| `output`     | sì           | nome dell'oggetto | nessuno     | Cosa esce                                                                                                                                                       |
| `count`      | no           | intero            | `1`         | Quanti ne escono                                                                                                                                                |
| `experience` | no           | numero            | `0.0`       | Esperienza per oggetto cotto, al massimo uno: da 1.0 in su dà un punto per ogni oggetto estratto, quindi un `count` di 2 ne dà due. Il minerale di ferro dà 0.7 |
| `time`       | no           | int, tick         | `200`       | Quanto dura una fusione, almeno 1                                                                                                                               |

Un'aggiunta il cui input viene già cotto da qualcos'altro viene ignorata e il log nomina la ricetta che sta in mezzo, come fa 1.12.2; rimuovi quella ricetta nello stesso file o in uno precedente per sostituirla. L'eccezione è un'aggiunta con lo stesso input e output di una ricetta esistente e un `time` diverso da 200, che imposta soltanto il tempo di quella ricetta. I visualizzatori di ricette e le fornaci delle mod che leggono il tempo proprio di una ricetta vedono ancora il vecchio tempo.

Le voci sotto `remove` sono o un semplice nome di oggetto, che rimuove ogni ricetta che lo produce, oppure un oggetto JSON che indica `input`, `result` o entrambi per restringere la scelta. Una rimozione che non indica nessuno dei due viene saltata e il log lo segnala.

`fuel_conversions` è un elenco di regole per lo slot del combustibile: quando una fornace finisce di cuocere un `smelted` con `fuel` in quello slot, l'intero contenuto dello slot viene sostituito da un oggetto `leaves`, come una spugna bagnata con un secchio vuoto lascia un secchio d'acqua. Vince la regola successiva. Altiforni e affumicatori fanno lo stesso.

| Chiave    | Obbligatorio | Valore                            | Predefinito | Cosa fa                                                                                                                                                                     |
| --------- | ------------ | --------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `smelted` | sì           | nome dell'oggetto, nome `#` o `*` | nessuno     | Cosa deve essere fuso                                                                                                                                                       |
| `fuel`    | sì           | nome dell'oggetto, nome `#` o `*` | nessuno     | Cosa deve essere nello slot del combustibile                                                                                                                                |
| `leaves`  | sì           | nome di oggetto                   | nessuno     | Cosa contiene lo slot del combustibile a cottura finita. Il NBT tra parentesi graffe può seguire il nome; il NBT che non viene interpretato viene registrato a ogni cottura |

I file si applicano nell'ordine di caricamento, con le rimozioni di ogni file prima delle sue aggiunte. Una rimozione in un file successivo toglie quindi anche un'aggiunta fatta da un file precedente, ma non raggiunge mai un'aggiunta che viene dopo. Un'aggiunta conta come ricetta della fornace della mod a cui appartiene il suo output, quindi `blockFurnaceRecipes` e `blockedFurnaceMods` la bloccano come ogni altra.

`<namespace>/fuels/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "tag": "forge:gems/ruby", "burnTime": 800 }
  ]
}
```

| Chiave     | Obbligatorio | Valore            | Predefinito | Cosa fa                              |
| ---------- | ------------ | ----------------- | ----------- | ------------------------------------ |
| `item`     | uno dei due  | nome dell'oggetto | nessuno     | L'oggetto che brucia                 |
| `tag`      | uno dei due  | id del tag        | nessuno     | Tutto ciò che sta in quel tag brucia |
| `burnTime` | sì           | intero, tick      | `0`         | Il carbone è 1600, un'asse 300       |

## Eliminazioni di ricette

*crafting, bottino e scambi*

`<namespace>/recipe_removals/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Elimina ricette. Una ricetta viene tolta quando un qualsiasi selettore la riguarda o, con `match` impostato su `all`, quando la riguarda ogni chiave che il file elenca.

```json
{
  "names": ["minecraft:bow", "thermal:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "inputs": ["minecraft:string", "#minecraft:planks"],
  "regex": ["^minecraft:.*_slab$"],
  "types": ["minecraft:smelting", "create:milling"],
  "includeScripted": true
}
```

Con `match` impostato su `all`, un file rimuove solo le ricette che soddisfano ogni chiave che elenca. Questo rimuove gli archi che richiedono filo:

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

Con `match` impostato su `all`, i `types` elencati sono i tipi sui quali vengono giudicate le altre chiavi. Questo file elimina le ricette con i nomi indicati di ogni tipo:

```json
{
  "match": "all",
  "types": ["*"],
  "names": ["minecraft:iron_ingot_from_blasting_iron_ore", "minecraft:iron_ingot_from_smelting_iron_ore"]
}
```

`outputNbt` sceglie una ricetta dal NBT del suo risultato, e `grid` dalla disposizione in cui viene craftata. Questo file rimuove la ricetta della torcia con forma:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "#minecraft:coals", "S": "#forge:rods/wooden" } }
}
```

Questa rimuove le ricette il cui risultato porta il tag:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Chiave            | Obbligatorio | Valore                    | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------- | ------------ | ------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | no           | elenco di stringhe        | nessuno     | Id di mod, namespace del pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `includeScripted` | no           | booleano                  | `false`     | `true`: questo file rimuove anche le ricette risparmiate indicate sotto e giudica ogni chiave su ogni tipo di ricetta; `false`: restano                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `names`           | no           | elenco                    | nessuno     | Nomi di ricette da eliminare. Un `*` finale corrisponde a ogni nome che inizia con quel testo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `namespaces`      | no           | elenco                    | nessuno     | Ogni ricetta di questi namespace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `outputs`         | no           | elenco di nomi di oggetti | nessuno     | Ogni ricetta che crea uno di questi oggetti. Un nome che inizia con `#` è un tag di oggetti e corrisponde a ogni ricetta il cui risultato vi appartiene                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `inputs`          | no           | elenco di nomi di oggetti | nessuno     | Ogni ricetta con un ingrediente in cui entra uno di questi oggetti. Un nome che inizia con `#` è un tag di oggetti. `"@tab:building_blocks"` indica ogni oggetto di quella scheda creativa (`outputs` non lo accetta)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `regex`           | no           | elenco di testi           | nessuno     | Un'espressione regolare Java che corrisponde a una parte qualsiasi del nome della ricetta (trovata, non una corrispondenza completa; ancorala con `^` e `$`), come `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `types`           | no           | elenco                    | nessuno     | Id dei tipi di ricetta, come `minecraft:smelting`, mai l'id del serializzatore come `minecraft:crafting_shaped`. Vanno via tutte le ricette di questi tipi, qualunque mod abbia registrato il tipo. Un `*` finale corrisponde a ogni tipo che inizia con il testo che lo precede: `create:*` sono tutti i tipi di Create e `*` da solo sono tutti i tipi. Con `match` impostato su `all`, i `types` elencati sono quelli sui quali vengono giudicate le altre chiavi. `minecraft:brewing` (ricette di brassatura e miscele vanilla) e `minecraft:anvil` (lavoro sull'incudine del pack) contano anch'essi come tipi; `*` e `minecraft:*` non raggiungono mai brewing né anvil, quindi vanno nominati |
| `groups`          | no           | elenco di testi           | nessuno     | Ogni ricetta il cui testo `group` è uno di questi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `paths`           | no           | elenco di percorsi        | nessuno     | Per un tipo di ricetta i cui ingredienti o risultati stanno sotto chiavi JSON insolite. Ogni percorso è indicato con punti dall'inizio del JSON della ricetta, come `ingredients.0.item` o `results.0.id`, e viene letto da `inputs` e `outputs` quando la ricetta non offre altro da leggere. Un percorso mancante in una ricetta viene saltato in silenzio. Un percorso con una parte vuota viene registrato e saltato                                                                                                                                                                                                                                                                             |
| `match`           | no           | `any` o `all`             | `any`       | `any`: una ricetta viene selezionata quando corrisponde a una qualsiasi delle chiavi elencate. `all`: solo quando corrisponde a ogni chiave elencata; dentro una chiave basta uno qualsiasi dei suoi valori. Ogni altro valore registra un errore e non seleziona nulla. Ogni file mantiene il proprio `match`                                                                                                                                                                                                                                                                                                                                                                                       |
| `outputNbt`       | no           | testo SNBT                | nessuno     | Ricette il cui risultato contiene questo NBT. Corrispondenza parziale, quindi il risultato può contenerne di più. Funziona da solo, sulle ricette di creazione; con altre chiavi accanto, tutte devono valere                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `grid`            | no           | oggetto o elenco          | nessuno     | Ricette create in questo modo. Un oggetto con `pattern` e `key` è una disposizione con forma della stessa dimensione, con la forma speculare accettata; uno spazio è uno slot vuoto. Un elenco è una disposizione senza forma con lo stesso conteggio. Ogni cella è un nome di oggetto o un tag di oggetti `#` e deve coincidere con ciò che lo slot accetta. Non corrisponde mai a voci di cottura, pozioni o incudine. Funziona da solo; con altre chiavi accanto, devono valere tutte                                                                                                                                                                                                             |

`names`, `namespaces`, `regex`, `outputs`, `inputs`, `groups` e `paths` giudicano solo le ricette di creazione. `types` giudica ogni tipo di ricetta, per il suo id di tipo. Un file con `includeScripted` giudica ogni chiave su ogni tipo. `outputNbt` e `grid` vengono giudicati anche una volta caricati i tag. Una ricetta che il selettore non riesce a leggere, come quella di un'altra mod che genera un errore durante la lettura, viene saltata con una riga di log e non viene selezionata. Quando un tipo di ricetta non ha un oggetto, un tag o un id che il selettore sa leggere, il log lo dice una volta sola: `Recipe type {} has no item, tag or id a recipe selector can read, so a recipe of it is not selected by inputs or outputs; list paths in the selector to read it`. `inputs` e un selettore che nomina un tag di oggetti vengono giudicati quando i tag sono collegati, un momento dopo le ricette, quindi tali rimozioni compaiono nella seconda riga di log, `Removed N more recipe(s) by an item tag or an input, once the tags were bound`. Le ricette create da uno script come KubeJS vengono risparmiate, a meno che il file non imposti `includeScripted`.

## Scambi di ricette

*crafting, bottino e scambi*

`<namespace>/recipe_swaps/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Sostituisce un oggetto con un altro nelle ricette di creazione e di cottura, senza riscrivere ogni ricetta a mano.

```json
{
  "requires": ["thermal"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermal:tin_ingot"], "tags": ["forge:ingots/tin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermal:cured_rubber",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermal:*"], "namespaces": ["tconstruct"] }
    }
  ]
}
```

Un file che imposta i resti invece degli scambi:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle" },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Chiave      | Obbligatorio                                                                                          | Valore              | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------- | ----------------------------------------------------------------------------------------------------- | ------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | no                                                                                                    | elenco di id di mod | nessuno     | Il file viene letto solo se sono caricate tutte queste mod                                                                                                                                                                                                                                                                                                                                                |
| `swaps`     | sì, a meno che il file non abbia `remainder`, `transfer`, `template`, `edit`, `script` o `scriptFile` | elenco              | nessuno     | Gli scambi, applicati in ordine                                                                                                                                                                                                                                                                                                                                                                           |
| `transfer`  | no                                                                                                    | oggetto             | nessuno     | Un file con `transfer` e un oggetto `recipes`, senza `swaps`, fa sì che le ricette di creazione indicate portino dati dalla griglia al risultato, come descritto sotto in Trasferimento                                                                                                                                                                                                                   |
| `remainder` | no                                                                                                    | elenco              | nessuno     | Un file con `remainder` e un oggetto `recipes`, senza `swaps`, imposta ciò che le ricette di creazione indicate lasciano nella griglia, al posto di ciò che lasciavano prima; le voci sono descritte sotto. `recipes` accetta i selettori di [Eliminazioni di ricette](#eliminazioni-di-ricette). Le ricette create da uno script vengono toccate solo quando il file imposta `includeScripted` su `true` |

Voci sotto `remainder`:

| Chiave       | Obbligatorio        | Valore                                         | Predefinito | Funzione                                                                                                                                          |
| ------------ | ------------------- | ---------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sì                  | nome dell'oggetto o nome `#`                   | nessuno     | L'ingrediente consumato a cui si applica la voce                                                                                                  |
| `returns`    | in modalità `fixed` | nome di oggetto, `"self"` o `"none"`           | nessuno     | Cosa lascia. `"self"` equivale a `reuse` e `"none"` a `none`; entrambi contano solo in modalità `fixed`                                           |
| `slot`       | no                  | int                                            | ogni slot   | L'indice della griglia a partire da 0, come sotto Regole di creazione                                                                             |
| `mode`       | no                  | `fixed`, `reuse`, `damage`, `none` o `destroy` | `fixed`     | `fixed` lascia `returns`; `reuse` lascia l'ingrediente stesso; `damage` lo lascia danneggiato; `none` e `destroy` lasciano entrambi lo slot vuoto |
| `amount`     | no                  | int                                            | `1`         | Quanti ne vengono restituiti, nelle modalità `fixed`, `reuse` e `damage`                                                                          |
| `damage`     | no                  | int                                            | `1`         | Danno aggiunto in modalità `damage`. Un oggetto oltre il suo massimo si rompe, e uno senza durabilità non cambia                                  |
| `nbt`        | no                  | testo SNBT                                     | nessuno     | Unito all'NBT di ciò che viene restituito                                                                                                         |

Voci sotto `swaps`:

| Chiave     | Obbligatorio | Valore                     | Predefinito  | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------- | ------------ | -------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | sì           | oggetto                    | nessuno      | Ciò che viene sostituito: `names` (un `*` finale corrisponde a ogni nome che inizia con quel testo), `namespaces` e `tags`, le chiavi di [Blocchi e oggetti disattivati](#blocchi-e-oggetti-disattivati)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `to`       | sì           | nome dell'oggetto o `#tag` | nessuno      | Ciò che lo sostituisce, come `minecraft:iron_ingot`, oppure un tag di oggetti scritto con `#`, come `#c:ingots/iron`. Con un tag, ogni slot di una ricetta che contiene un oggetto sostituito diventa quel tag, quindi viene accettato qualsiasi membro. Un tag non può essere ciò che una ricetta produce: dove `output` o un percorso del risultato sostituirebbe un risultato con il tag, il risultato viene lasciato stare e il log lo dice. Un `to` che non è un nome valido di oggetto o di tag salta la voce, e lo stesso fa un tag che non esiste                                                                                                                                |
| `output`   | no           | booleano                   | `false`      | `true`: sostituisce anche `from` dove è ciò che una ricetta produce. Il conteggio resta, e l'NBT del vecchio risultato viene eliminato. `false`: sostituisce `from` solo dove è un ingrediente                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `recipes`  | no           | oggetto                    | ogni ricetta | Limita lo scambio alle ricette che il suo selettore sceglie, con le stesse chiavi e `match` di [Eliminazioni di ricette](#eliminazioni-di-ricette). `recipes.types` è l'id del tipo di ricetta, come `minecraft:smelting`. Un ambito che elenca `types` copre anche le ricette di quei tipi, cercate nel loro JSON. Una voce con `recipes` lascia in pace le ricette di cottura, a meno che il suo ambito non elenchi il loro tipo. Il lavoro di pozioni e incudine viene scambiato solo quando `recipes.types` li nomina                                                                                                                                                                |
| `types`    | no           | elenco di tipi di ricetta  | nessuno      | Tipi di ricetta che lo scambio raggiunge anche, tramite la stringa JSON `type` della ricetta, come `minecraft:smoking` o un tipo proprio di una mod. Un `*` finale corrisponde a ogni tipo che inizia con il testo prima di esso, quindi `create:*` sono tutti i tipi di Create e `*` da solo sono tutti i tipi. Un `*` altrove, o un nome non valido, viene registrato e saltato. Una ricetta di un tipo elencato viene cercata nel suo JSON, non letta per tipo                                                                                                                                                                                                                        |
| `except`   | no           | oggetto                    | nessuno      | Esclude le ricette che seleziona. Accetta le stesse chiavi e `match` di `recipes`, `types` compreso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `to` + NBT | no           | stringa                    | nessuno      | `to` può portare NBT dopo il nome, come `mod:sword{Tier:2}`. Uno slot sostituito accetta allora solo oggetti con quell'NBT, e un risultato sostituito lo porta. 1.12.2 lascia invariati gli ingressi della fornace. Su 1.21.1 e 26.x ogni componente deve corrispondere esattamente                                                                                                                                                                                                                                                                                                                                                                                                      |
| `paths`    | no           | elenco di percorsi         | nessuno      | Richiede `types`. Limita la ricerca nelle ricette di quei tipi a questi punti, ognuno un percorso con punti dalla radice del JSON della ricetta, come `ingredients.0.item` o `results.0.id`. Un percorso assente in una ricetta viene saltato in silenzio. Un percorso con una parte vuota viene registrato e saltato. I percorsi senza `types` vengono registrati come `has paths but no types, ignoring its paths`. Un percorso che ha `result` o `output` in una sua parte è trattato come un risultato e viene sostituito anche quando `output` è `false`. Se omesso, viene cercata ogni parte della ricetta, e le parti la cui chiave contiene `result` o `output` seguono `output` |

Una ricetta la cui forma scambiata non si legge più viene lasciata com'era, e il log dice `Left <recipe> alone, its swapped form does not parse`. I limiti `recipes` e `except` di uno scambio leggono ogni chiave di [Eliminazioni di ricette](#eliminazioni-di-ricette). Attenzione: `types` ha due significati. Dentro `recipes` o `except` è l'id del tipo di ricetta, come `minecraft:smelting`; i `types` di una voce di scambio e il `types` di primo livello di un file di riscrittura, invece, vengono confrontati con la stringa JSON `type` della ricetta, come `minecraft:crafting_shaped`.

Uno slot che accetta solo oggetti `from` diventa `to`. Uno slot che accetta anche altri oggetti li mantiene e accetta anche `to`, ma perde il suo tag, quindi un oggetto aggiunto in seguito a quel tag non vi viene preso. Un oggetto `from` raggiunge uno slot scritto come tag che lo contiene, e un tag `from` raggiunge uno slot che nomina uno dei suoi oggetti.

Un `to` scritto come `#tag` è uno scambio di tag, non di oggetto. Ogni slot che prendeva un oggetto sostituito prende invece il tag, e uno slot che prendeva anche altri oggetti li conserva e riceve il tag in aggiunta. Uno slot che è esso stesso scritto come tag viene lasciato stare, e il log lo dice.

Brewing e lavori sull'incudine vengono toccati solo quando `recipes.types` nomina `minecraft:brewing` o `minecraft:anvil`, e `output` scambia allora anche i loro risultati. Le miscele di pozioni restano come sono.

Un `to` che coincide con il proprio `from` viene mantenuto: gli altri oggetti di `from` vengono sostituiti, e uno slot che contiene solo `to` resta com'è. Un ingrediente di cottura non viene scambiato quando `to` è già l'ingrediente di un'altra ricetta dello stesso tipo, fusione, altoforno, affumicatore o falò, e il log nomina quella ricetta.

Gli scambi riscrivono i file delle ricette al caricamento, quindi girano di nuovo a ogni `/reload`. Le rimozioni e il blocco delle ricette giudicano una ricetta da ciò che produceva prima dello scambio, come su 1.12.2; [Blocchi e oggetti disattivati](#blocchi-e-oggetti-disattivati), i [file della fornace](#ricette-e-combustibili-della-fornace) e i [blocchi delle ricette](#blocchi-delle-ricette) vedono la ricetta già scambiata.

Vengono riscritte le ricette di creazione e di cottura, e ogni ricetta di un tipo nominato in `types`. Una ricetta di un altro tipo che nomina un oggetto sostituito resta com'è, e il log nomina il suo tipo una volta con un esempio di ricetta. Il log riassume poi: `Replaced N ingredient(s) and N result(s) in N recipe(s)`, e `Left N recipe(s) alone` quando ne sono rimaste. Le ricette create da una mod di script non vengono riscritte, e il log lo dice.

Trasferimento: un file che fa sì che il risultato conservi i dati di un ingrediente e prenda parti di un altro:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Chiave   | Obbligatorio | Valore                                              | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                   |
| -------- | ------------ | --------------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | sì           | `armor`, `tool`, `weapon`, nome di oggetto o `#tag` | nessuno     | L'ingrediente di cui il risultato conserva i dati interi, danno compreso. `armor`, `tool` e `weapon` corrispondono per tipo di oggetto; un nome di oggetto o un tag di oggetti `#` corrisponde a quello                                                                                                                                   |
| `source` | sì           | `book`, nome di oggetto o `#tag`                    | nessuno     | L'ingrediente da cui vengono prese le parti di `take`. `book` è un libro incantato, i cui incantesimi memorizzati contano come i suoi incantesimi                                                                                                                                                                                         |
| `take`   | sì           | elenco                                              | nessuno     | Le parti prese da `source`: `enchantments` si uniscono al risultato, vince il livello più alto, e un incantesimo che il risultato non può avere o che ne contrasta uno già presente viene saltato, come fa un'incudine; `name` imposta il nome personalizzato; `damage` imposta il danno; `nbt` unisce i tag NBT della radice dello stack |

Viene usato il primo ingrediente corrispondente nella griglia per ciascuno, e i due devono essere in slot diversi. Solo una ricetta di crafting shaped o shapeless semplice accetta un trasferimento; qualsiasi altro tipo di ricetta viene saltato e il log lo segnala. L'anteprima dello slot del risultato, un clic normale e un clic con shift danno lo stesso risultato, e un client vanilla lo vede dall'aggiornamento dello slot. Il log lo riassume così: `Gave N crafting recipe(s) a transfer`.

Riscritture di ricette: un file in `recipe_swaps` che ha `template`, `edit`, `script` o uno di essi insieme agli altri, senza bisogno di `swaps`, modifica le ricette tramite il loro JSON. Copre le ricette nominate dal suo limite `recipes` e dalla sua lista `types`, e quando sono forniti entrambi una ricetta deve corrispondere a entrambi.

```json
{
  "types": ["minecraft:smelting", "minecraft:blasting"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_ore$"] },
  "edit": [
    { "op": "multiply", "path": "cookingtime", "by": 0.5, "round": "down" },
    { "op": "set", "path": "experience", "value": 1.0 }
  ]
}
```

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.id}" }],
    "result": { "id": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Chiave         | Obbligatorio              | Valore        | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| -------------- | ------------------------- | ------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | no                        | elenco di mod | nessuno     | Il file viene letto solo se sono caricate tutte queste mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `recipes`      | uno di questo e `types`   | oggetto       | nessuno     | Quali ricette, con le stesse chiavi e `match` di [Eliminazioni di ricette](#eliminazioni-di-ricette): `names` (un `*` finale corrisponde a ogni nome che inizia con quel testo), `namespaces`, `regex`, `outputs`, `inputs`, `groups`, `types` e `paths`. `types` qui è l'id del tipo di ricetta, mentre il `types` di primo livello qui sotto è la stringa JSON `type` della ricetta. Una `regex` non valida viene registrata e il file viene saltato                                                                                                                                                                                                                  |
| `types`        | uno di questo e `recipes` | elenco        | nessuno     | Il `type` JSON delle ricette, con un `*` finale per un prefisso, come nei `types` di uno scambio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `template`     | no                        | oggetto       | nessuno     | La ricetta diventa questo oggetto. In ogni stringa, `{path}` viene sostituito con ciò che la vecchia ricetta contiene a quel percorso con punti, come `{result.id}` o `{ingredients.0.item}`. Una stringa che è solo un segnaposto prende il valore così com'è, che sia un numero, un testo, un oggetto o un elenco. Un segnaposto dentro un testo più lungo richiede un valore singolo, altrimenti la ricetta viene lasciata com'è e il log dice perché. Un percorso che manca nella vecchia ricetta lascia la ricetta com'è. Un template che non è un oggetto viene registrato e ignorato. Le condizioni della ricetta vengono mantenute quando il template non ne ha |
| `edit`         | no                        | elenco        | nessuno     | Modifiche apportate alla ricetta, in ordine. Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `script`       | no                        | testo         | nessuno     | JavaScript che modifica ogni ricetta corrispondente, vedi sotto. Non insieme a `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `scriptFile`   | no                        | percorso      | nessuno     | Lo stesso, come percorso sotto `scripts/` nello stesso namespace, che termina con `.js`, vedi [Scripting](09-control-1.md#scripting)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `before_swaps` | no                        | boolean       | `false`     | `true`: la riscrittura viene eseguita prima degli scambi di oggetti. `false`: dopo di essi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

| Chiave `edit` | Obbligatorio          | Valore             | Predefinito | Cosa fa                                                                                                                                                                                                                   |
| ------------- | --------------------- | ------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`          | sì                    | testo              | nessuno     | `set` mette `value` su `path`, aggiungendolo se manca, purché la parte sopra esista. `replace` mette `value` su `path` e richiede che il percorso esista. `multiply` moltiplica il numero su `path` per `by`              |
| `path`        | sì                    | percorso con punti | nessuno     | Dove si trova nel JSON della ricetta, come `cookingtime`, `result.count` o `ingredients.0.item`. Un percorso con una parte vuota viene registrato e la modifica saltata                                                   |
| `value`       | per `set` e `replace` | qualsiasi JSON     | nessuno     | Cosa scrivere lì. Un `value` mancante viene registrato e la modifica saltata                                                                                                                                              |
| `by`          | per `multiply`        | numero             | nessuno     | Il fattore. Un `by` mancante o non numerico viene registrato e la modifica saltata                                                                                                                                        |
| `round`       | no                    | testo              | `nearest`   | Per `multiply` su un numero intero: `nearest`, `down` o `up`. Un numero positivo non arrotonda mai a 0, diventa 1. Un numero scritto con la virgola resta decimale. Ogni altro valore viene registrato e si usa `nearest` |

Uno script di riscrittura viene eseguito una volta per ogni ricetta corrispondente, dopo la lista `edit` e `template` del file. Lo script deve valutarsi come funzione, quindi va messo tra parentesi come nell'esempio. La funzione riceve il JSON della ricetta come testo, nient'altro, e restituisce testo JSON o un oggetto, che diventa la ricetta. Una ricetta resta com'era prima dello script quando la funzione restituisce null o niente, restituisce qualcosa che non è un oggetto JSON, restituisce una ricetta che non si legge, o fallisce. Uno script che fallisce o supera 50 ms non viene richiamato fino al prossimo ricaricamento, quindi le altre ricette di quel file restano come erano. Il log segnala ogni caso una volta per file e per ricaricamento: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, con `<why>` che vale `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` o `returned a recipe that does not parse`. Un file con sia `script` sia `scriptFile` viene registrato come `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; i suoi `edit` e `template` restano applicati.

Una modifica che non può essere applicata, perché il percorso manca per `replace` o `multiply` o il numero non è un numero, lascia quella ricetta com'è, e il log dice quale. Una ricetta la cui forma riscritta non si legge viene lasciata com'era, e il log dice `Left <recipe> alone, its rewritten form from <file> does not parse`. Una modifica con un `op` diverso da questi tre, o senza `path`, viene registrata e saltata. Il log riassume con `Edited N recipe(s) and rewrote N recipe(s) from a template`. Un file in `recipe_swaps` che non ha né `swaps`, né `template`, né `edit`, né `remainder`, né `transfer` viene registrato come privo di un array swaps. Impostare `swaps` a `false` nella configurazione `recipes` disattiva le riscritture insieme agli scambi. Le ricette create da una mod di script non vengono riscritte, e il log lo dice.

## Blocchi delle ricette

*crafting, bottino e scambi*

`<namespace>/recipe_locks/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Tiene chiuse le ricette di crafting per un giocatore finché non ottiene un progresso.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5,
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "regex": ["^tconstruct:.*_pickaxe$"]
}
```

| Chiave                      | Obbligatorio | Valore                    | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| --------------------------- | ------------ | ------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`               | no           | `namespace:path`          | nessuno     | Il progresso di cui un giocatore ha bisogno prima che queste ricette funzionino. Un blocco richiede questo oppure una condizione di squadra o punteggio (`team`, oppure `objective` con `scoreAtLeast`); se sono impostati entrambi, servono tutti e due. Un file con nessuno dei due viene saltato e il log lo segnala                                                                                                                                |
| `team`, `notTeam`           | no           | testo o elenco            | nessuno     | La squadra dello scoreboard in cui il giocatore deve trovarsi (una qualsiasi di esse, per un elenco), o in cui non deve trovarsi. `anyTeam` (`true`) richiede che il giocatore sia in una squadra qualsiasi, e `tag` richiede tutti i tag dello scoreboard indicati, impostati con `/tag`, così che una fase di `RdplApi` possa aprire il blocco                                                                                                       |
| `scoreOf`                   | no           | `player` o `team`         | `player`    | Di chi legge la riga `objective`: quella del giocatore, oppure la riga della squadra del giocatore, che è dove i file di punteggio scrivono i totali di squadra                                                                                                                                                                                                                                                                                        |
| `anyTeam`, `tag`            | no           | booleano, elenco          | nessuno     | Vedi la riga di `team`                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `objective`, `scoreAtLeast` | no           | testo, intero             | nessuno     | Il punteggio del giocatore nell'obiettivo deve essere almeno questo. Servono entrambi                                                                                                                                                                                                                                                                                                                                                                  |
| `dietAtLeast`               | no           | intero, 1 o più           | nessuno     | Le pietanze ricordate dal giocatore contengono almeno questo numero di cibi diversi, oppure, con `dietCount` `lifetime`, ogni cibo che il giocatore abbia mai mangiato. Richiede un file di varietà dei cibi, altrimenti non viene mai soddisfatto                                                                                                                                                                                                     |
| `dietCount`                 | no           | `memory`, `lifetime`      | `memory`    | Cosa conta `dietAtLeast`: le pietanze ricordate, oppure ogni cibo diverso che il giocatore abbia mai mangiato                                                                                                                                                                                                                                                                                                                                          |
| `data`                      | no           | oggetto o elenco          | nessuno     | Controlli dei dati sincronizzati che il giocatore deve soddisfare, scritti come il `data` di un cancello di spawn. Ogni controllo deve valere. Uno qualsiasi tra `data`, `worn` e `gate` conta anche come condizione per un blocco senza `advancement`                                                                                                                                                                                                 |
| `worn`                      | no           | nome dell'oggetto         | nessuno     | Un oggetto che il giocatore deve indossare in uno slot dell'armatura, o in uno slot di Curios quando Curios è installato                                                                                                                                                                                                                                                                                                                               |
| `gate`                      | no           | id del varco              | nessuno     | Un [varco](06-the-world-1.md#varchi) che il giocatore deve aver sbloccato. Un varco che nessuno definisce non si apre mai                                                                                                                                                                                                                                                                                                                              |
| `names`                     | no           | elenco                    | nessuno     | I nomi delle ricette da trattenere. Un `*` finale corrisponde a ogni nome che inizia con quel testo, come `thermalfoundation:*`. Un `*` da solo corrisponde a ogni ricetta                                                                                                                                                                                                                                                                             |
| `namespaces`                | no           | elenco                    | nessuno     | Ogni ricetta di questi namespace                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `outputs`                   | no           | elenco di nomi di oggetti | nessuno     | Ogni ricetta che crea uno di questi oggetti. Un nome che inizia con `#` è un tag di oggetti e corrisponde a ogni ricetta il cui risultato vi appartiene                                                                                                                                                                                                                                                                                                |
| `inputs`                    | no           | elenco di nomi di oggetti | nessuno     | Ogni ricetta con un ingrediente a cui si adatta uno di questi oggetti. Un nome che inizia con `#` è un tag di oggetti. `"@tab:building_blocks"` indica ogni oggetto di quella scheda creativa. `*` corrisponde a ogni ricetta                                                                                                                                                                                                                          |
| `groups`                    | no           | elenco di testi           | nessuno     | Ogni ricetta il cui testo `group` è uno di questi                                                                                                                                                                                                                                                                                                                                                                                                      |
| `regex`                     | no           | elenco di testi           | nessuno     | Un'espressione regolare Java che corrisponde a una parte qualsiasi del nome della ricetta (trovata, non una corrispondenza completa; ancorala con `^` e `$`)                                                                                                                                                                                                                                                                                           |
| `types`                     | no           | elenco                    | nessuno     | Id dei tipi di ricetta, come `minecraft:smelting`, con un `*` finale per un prefisso, come in [Eliminazioni di ricette](#eliminazioni-di-ricette)                                                                                                                                                                                                                                                                                                      |
| `paths`                     | no           | elenco di percorsi        | nessuno     | Per un tipo di ricetta i cui ingredienti o risultati stanno sotto chiavi JSON insolite, come in [Eliminazioni di ricette](#eliminazioni-di-ricette)                                                                                                                                                                                                                                                                                                    |
| `match`                     | no           | `any` o `all`             | `any`       | `any`: una ricetta viene bloccata quando corrisponde a una qualsiasi delle chiavi elencate. `all`: solo quando corrisponde a ogni chiave elencata; dentro una chiave basta uno qualsiasi dei suoi valori. Ogni altro valore registra un errore e non seleziona nulla                                                                                                                                                                                   |
| `message`                   | no           | testo o `card:<id>`       | nessuno     | Mostrato sopra la barra rapida al giocatore la cui creazione questo blocco impedisce. `card:<id>` mostra invece quella scheda. Al massimo una volta ogni 2 secondi per giocatore e file. Un blocco senza `message` impedisce in silenzio, come prima                                                                                                                                                                                                   |
| `tooltip`                   | no           | testo                     | nessuno     | Una riga aggiunta al tooltip di un oggetto che questo file seleziona tramite `outputs`, finché il giocatore resta bloccato. I blocchi che selezionano per `names`, `namespaces`, `regex`, `types`, `inputs` o `groups` non mostrano tooltip, perché un tooltip conosce l'oggetto, non la ricetta. Con `match` impostato su `all`, un blocco che elenca `outputs` insieme a un'altra chiave non ne mostra nessuno, anche se la creazione resta bloccata |

Un giocatore senza il progresso vede vuoto lo slot del risultato di una ricetta corrispondente, in un banco da lavoro, nella griglia 2x2 dell'inventario e quando il ricettario riempie la griglia; chi ce l'ha crea come al solito. Fornaci, incudini e crafter automatici non vengono trattenuti. Più file si sommano, e una ricetta che corrisponde a due file richiede entrambi i progressi. Un file che non seleziona nessuna ricetta viene saltato e il log lo segnala.

## Regole di creazione

*crafting, bottino e scambi*

`<namespace>/craft_rules/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Cambia ciò che producono le ricette di crafting con nome, ciò che lasciano nella griglia e chi può crearle, per giocatore.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": { "minecraft:stick": "minecraft:coal" },
  "deny": "Only smiths can craft this",
  "scriptFile": "scripts/rune_craft.js"
}
```

Una regola può eseguire uno script da sola, e anche `when` può contenerne uno. Qui lo script di `when` riceve un argomento `rank`, e lo script del risultato include prima un file condiviso:

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| Chiave            | Obbligatorio | Valore                                  | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------------- | ------------ | --------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | no           | elenco di testi                         | nessuno     | Id di mod, namespace del pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `recipes`         | sì           | oggetto                                 | nessuno     | Le ricette di crafting che la regola copre, con le stesse chiavi e `match` di [Eliminazioni di ricette](#eliminazioni-di-ricette). Un file che non seleziona ricette viene saltato, e il log lo segnala                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `when`            | no           | oggetto                                 | nessuno     | Ciò che il crafter deve soddisfare, tutte le chiavi elencate: le stesse condizioni del giocatore di [Blocchi delle ricette](#blocchi-delle-ricette) (`tag`, `objective` con `scoreAtLeast`, `gate` e le altre), più `advancement` e `dimensions` (un nome come `minecraft:the_nether`, oppure un elenco, basta uno)                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `includeScripted` | no           | booleano                                | `false`     | `true`: questo file raggiunge anche le ricette che gli script aggiungono tardi. `false`: le lascia stare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `result`          | no           | oggetto                                 | nessuno     | Modifiche al risultato: `count` (da 1 in su, mai oltre il limite della pila), `copy` (un elenco di `damage`, `enchantments`, `name`, `nbt`) con `from` (l'ingrediente da cui provengono: `armor`, `tool`, `weapon`, `book`, un oggetto o un `#` tag di oggetti, come per `transfer` in [Scambi di ricette](#scambi-di-ricette)), e `set` (NBT in forma testuale unito al risultato)                                                                                                                                                                                                                                                                                                                                                                                                         |
| `remainders`      | no           | oggetto                                 | nessuno     | Ciò che un ingrediente lascia nella griglia. Può essere un oggetto, con ogni chiave un nome di oggetto o un tag di oggetti `#` e ogni valore l'oggetto lasciato indietro, oppure un elenco di voci con `ingredient`, un oggetto `returns` e, facoltativi, `slot`, `mode`, `amount`, `damage` e `nbt`, come descrive la tabella dopo le regole. `slot` è l'indice a base 0 della griglia, riga per riga, cioè l'indice di slot dell'inventario di creazione: da 0 a 8 in un tavolo da lavoro e da 0 a 3 nella griglia 2x2 dell'inventario, quindi lo slot 5 lì non esiste. La voce si applica allora solo a quello slot. Senza `slot` si applica a ogni slot. Uno slot fuori dalla griglia in cui si crea registra una riga con il nome della regola e lo slot, e quella voce viene ignorata |
| `ingredients`     | no           | elenco di oggetti                       | nessuno     | Ciò che la griglia deve contenere perché la ricetta corrisponda. Ogni voce richiede almeno uno stack corrispondente e devono valere tutte. Altrimenti la ricetta non corrisponde per nessuno, automazione compresa, e non compare alcun testo `deny`. Le chiavi delle voci sono nella tabella dopo le regole                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `hideInViewer`    | no           | booleano                                | `false`     | `true`: le ricette che questo file copre vengono nascoste in JEI a un giocatore la cui `when` non vale, e tornano visibili appena la condizione è soddisfatta. `false`: restano elencate. Uno `script` in `when` non può essere giudicato prima di una creazione, quindi non nasconde nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hide`            | no           | booleano                                | `false`     | `true`: lo stesso, e anche gli oggetti che quelle ricette creano vengono nascosti, in JEI e nelle schede creative. `false`: gli oggetti restano elencati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `tooltip`         | no           | testo                                   | nessuno     | Una riga aggiunta al tooltip di un oggetto che questo file seleziona tramite `outputs`, mentre il giocatore è fuori da `dimensions` o non soddisfa la squadra o un punteggio che il client conosce. Le altre chiavi di `when` non mostrano alcuna riga                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `deny`            | no           | testo                                   | nessuno     | Mostrato sopra la barra rapida a un giocatore per cui `when` fallisce, al massimo una volta ogni 2 secondi per giocatore e file. `card:<id>` mostra invece quella carta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `script`          | no           | testo                                   | nessuno     | Testo di script in linea al posto di `scriptFile`, mai entrambi. Viene eseguito e restituisce allo stesso modo di `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `args`            | no           | oggetto                                 | nessuno     | I valori che lo script legge come `args`. Un valore che non è un oggetto viene registrato nel log e ignorato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `include`         | no           | `scripts/<nome>.js` o un elenco di essi | nessuno     | File di script che girano per primi, nello stesso ambito dello script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `scriptFile`      | no           | `scripts/<nome>.js`                     | nessuno     | Uno script eseguito per un giocatore che soddisfa `when`. Vede `rdpl`, `player`, `result` (una copia della pila del risultato) e `inputs` (le pile della griglia, un array di copie). Restituire una pila di oggetti la rende il risultato, restituire `"cancel"` lascia vuoto lo slot del risultato, e qualsiasi altro valore mantiene il risultato e registra un errore                                                                                                                                                                                                                                                                                                                                                                                                                   |

Una regola può contenere uno script da sola accanto a `recipes`, senza altre chiavi. Un `when` accetta le stesse chiavi di script, e uno script di regola di creazione che restituisce `"cancel"` rifiuta la creazione. L'intero contratto degli script è in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

Un giocatore per cui `when` fallisce vede vuoto lo slot del risultato per una ricetta corrispondente, in un banco da lavoro, nella griglia 2x2 dell'inventario e quando il libro delle ricette riempie la griglia, e `deny` viene mostrato; chi soddisfa `when` crea come al solito. Un clic normale e uno con shift danno lo stesso risultato, e un client vanilla lo vede dall'aggiornamento dello slot. Una ricetta che nessuna regola seleziona resta invariata. `result` funziona solo su una ricetta di crafting semplice, a forma o senza forma; su ogni altra ricetta il log la nomina e il risultato resta invariato, mentre `when`, `deny`, `remainders` e lo script continuano ad applicarsi. Quando più regole selezionano una ricetta si applicano in ordine di file, e la prima il cui `when` fallisce interrompe il controllo. La creazione attraverso la griglia di un'altra mod, JEI e l'automazione ottengono il risultato e i resti modificati ma nessun `when`, `deny` o script. Un tavolo di creazione di una mod che non usa l'aggiornamento della griglia vanilla salta anch'esso `when`, `deny` e lo script, quindi crea la ricetta per chiunque. Le regole vengono lette ogni volta che il server carica i suoi dati, all'avvio, con `/reload` e con `/rdplserver reload`, e `config` `recipes.swaps` impostato su `false` disattiva la cartella. Il log riassume: `Gave N crafting recipe(s) a craft rule`.

Ogni voce della lista `remainders` accetta queste chiavi.

```json
{
  "remainders": [
    { "ingredient": "minecraft:iron_sword", "returns": "self", "mode": "damage", "damage": 2 },
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal", "mode": "fixed", "amount": 1 },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1, "nbt": "{Tag:1b}" }
  ]
}
```

| Chiave       | Obbligatorio        | Valore                                         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                       |
| ------------ | ------------------- | ---------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sì                  | nome dell'oggetto o tag di oggetti `#`         | nessuno     | L'ingrediente a cui si applica la voce                                                                                                                                                                                                                                                        |
| `returns`    | in modalità `fixed` | nome dell'oggetto, `self` o `none`             | nessuno     | Cosa resta nella griglia: un oggetto, `self` per riusare l'ingrediente, o `none` per nulla                                                                                                                                                                                                    |
| `slot`       | no                  | int, 0 o più                                   | nessuno     | Lo slot della griglia, come nella riga `remainders` della tabella delle regole. Senza di esso, ogni slot                                                                                                                                                                                      |
| `mode`       | no                  | `fixed`, `reuse`, `damage`, `none` o `destroy` | `fixed`     | `fixed` lascia `returns` com'è. `reuse` riporta indietro l'ingrediente. `damage` lo riporta indietro con `damage` tolto dalla sua durabilità, e l'oggetto si rompe oltre l'ultimo uso. `none` e `destroy` non lasciano nulla. Una modalità sconosciuta registra un errore e vale come `fixed` |
| `amount`     | no                  | int, 1 o più                                   | `1`         | Quanti restano                                                                                                                                                                                                                                                                                |
| `damage`     | no                  | int, 0 o più                                   | `1`         | Quanta durabilità consuma ogni crafting, per la modalità `damage`                                                                                                                                                                                                                             |
| `nbt`        | no                  | testo SNBT                                     | nessuno     | Unito a ciò che resta                                                                                                                                                                                                                                                                         |

Ogni voce di `ingredients` accetta queste chiavi.

```json
{
  "ingredients": [
    { "ingredient": "mypack:rune_blade", "slot": 4, "damaged": false, "tag": "{RuneMark:1b}", "count": 1 },
    { "ingredient": "minecraft:water_bucket", "slot": 1, "contains": "water" },
    { "ingredient": "minecraft:coal", "count": 2, "consume": 2 }
  ]
}
```

| Chiave       | Obbligatorio | Valore                                      | Predefinito | Cosa fa                                                                                             |
| ------------ | ------------ | ------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------- |
| `ingredient` | sì           | nome dell'oggetto, tag di oggetti `#` o `*` | nessuno     | L'oggetto che lo slot della griglia deve contenere, `*` per qualsiasi oggetto                       |
| `slot`       | no           | int, 0 o più                                | nessuno     | Lo slot della griglia, come in `remainders`                                                         |
| `damaged`    | no           | booleano                                    | `false`     | `true`: conta solo un oggetto danneggiato                                                           |
| `tag`        | no           | testo SNBT                                  | nessuno     | NBT che l'oggetto deve contenere                                                                    |
| `contains`   | no           | nome del fluido                             | nessuno     | Un fluido che l'oggetto deve contenere                                                              |
| `count`      | no           | int, 0 o più                                | `0`         | La dimensione minima dello stack che conta                                                          |
| `consume`    | no           | int, 1 o più                                | `1`         | Quanti vengono consumati dal crafting                                                               |
| `nbtMatch`   | no           | `subset` o `exact`                          | `subset`    | Come `tag` viene confrontato con l'NBT dell'oggetto, come sottoinsieme o come corrispondenza esatta |

## Generatori

*crafting, bottino e scambi*

`<namespace>/for_each/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Un generatore scrive file del pack a partire da un modello, una volta per ogni oggetto, blocco, entità, valore o ricetta che corrisponde, così una famiglia di lingotti richiede un file invece di una dozzina. Il primo esempio crea un oggetto polvere, la sua ricetta e il suo modello per due lingotti. Il secondo crea una ricetta da ogni ricetta che il selettore trova.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "data/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": {} }
    },
    "data/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}" }, { "item": "minecraft:redstone" }],
      "result": { "item": "mypack:{ingot.path}_dust" }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "minecraft:item/generated",
      "textures": { "layer0": "{ingot.namespace}:item/{ingot.path}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_iron_block"] }, "as": "r" },
  "files": {
    "data/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}" },
        { "item": "{r.result.id}" }
      ],
      "result": { "item": "minecraft:diamond" }
    }
  }
}
```

Un generatore può costruire i suoi file con uno script invece che con un modello. Lo script viene eseguito una volta per corrispondenza e lo legge come `match`, con le chiavi usate dai segnaposto, quindi `{ingot.name}` equivale a `match.name`. Restituisce i percorsi e il loro JSON, e `args` e `include` funzionano come in ogni definizione. Un generatore che usa solo uno script, senza selettore `#` e senza `recipes`, scrive solo cartelle di asset, e `files` può essere omesso:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Chiave                                   | Obbligatorio       | Valore                                  | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                          |
| ---------------------------------------- | ------------------ | --------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                               | no                 | elenco di testi                         | nessuno     | Id di mod, namespace del pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                           |
| `for_each`                               | sì                 | oggetto                                 | nessuno     | Su cosa iterare, con esattamente uno tra `items`, `blocks`, `entities`, `values` o `recipes`, e `as`, il prefisso dei segnaposto                                                                                                                                                                 |
| `for_each.items`, `.blocks`, `.entities` | no                 | elenco di testi                         | nessuno     | Gli id da far corrispondere. Ogni voce è un id, un'espressione regolare, `namespace:*` o, solo per `items`, `#namespace:tag` per un tag di oggetti. Una voce `#` sotto `blocks` o `entities` registra un errore e viene saltata                                                                  |
| `for_each.values`                        | no                 | elenco di oggetti                       | nessuno     | Una corrispondenza per oggetto. `{as.<chiave>}` legge quella chiave dell'oggetto, con i punti per le chiavi annidate                                                                                                                                                                             |
| `for_each.recipes`                       | no                 | selettore di ricette                    | nessuno     | Seleziona le ricette con le stesse chiavi di [Eliminazioni di ricette](#eliminazioni-di-ricette) e [Blocchi delle ricette](#blocchi-delle-ricette). Un selettore non seleziona mai una ricetta creata da un generatore                                                                           |
| `for_each.as`                            | sì                 | testo                                   | nessuno     | Il prefisso dei segnaposto, `ingot` in `{ingot.id}`                                                                                                                                                                                                                                              |
| `files`                                  | no, con uno script | oggetto                                 | nessuno     | Ogni chiave è un percorso completo nel pack e ogni valore è il modello JSON scritto lì. Una chiave che inizia con `data/` è un dato del server, `data/<namespace>/<cartella>/<nome>.json`; una chiave che inizia con `assets/` è un dato del client, `assets/<namespace>/<cartella>/<nome>.json` |
| `script`                                 | no                 | testo                                   | nessuno     | Testo di script in linea al posto di `scriptFile`, mai entrambi. Restituisce un oggetto che associa ogni percorso di output al suo JSON, come nell'esempio sopra                                                                                                                                 |
| `args`                                   | no                 | oggetto                                 | nessuno     | I valori che lo script legge come `args`. Un valore che non è un oggetto viene registrato nel log e ignorato                                                                                                                                                                                     |
| `include`                                | no                 | `scripts/<nome>.js` o un elenco di essi | nessuno     | File di script che girano per primi, nello stesso ambito dello script                                                                                                                                                                                                                            |
| `scriptFile`                             | no                 | percorso                                | nessuno     | Un file di script, eseguito allo stesso modo di `script`, al suo posto, mai entrambi. Restituisce un oggetto che associa ogni percorso di output al suo JSON, come nell'esempio sopra                                                                                                            |

I segnaposto vengono riempiti in ogni valore di testo e in ogni chiave di oggetto, quindi funzionano nei percorsi dei file e nei nomi dentro un modello.

| Segnaposto                                                     | Disponibile per          | Cosa contiene                                                                                                                         |
| -------------------------------------------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | oggetti, blocchi, entità | L'id completo, `minecraft:iron_ingot`                                                                                                 |
| `{as.namespace}`, `{as.path}`                                  | oggetti, blocchi, entità | Le due metà dell'id                                                                                                                   |
| `{as.name}`                                                    | oggetti, blocchi, entità | La parte nome dell'id                                                                                                                 |
| `{as.<chiave>}`                                                | valori                   | Quella chiave dell'oggetto, con i punti per le chiavi annidate                                                                        |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | ricette                  | Il nome della ricetta, il suo id, le due metà dell'id e il suo gruppo. Qui `r` sta per il tuo `as`                                    |
| `{r.result.id}`, `{r.result.count}`                            | ricette                  | Il risultato della ricetta                                                                                                            |
| `{r.ingredient}`, `{r.ingredients.N}`                          | ricette                  | Il primo ingrediente e l'ingrediente numero `N`. Un ingrediente si scrive `namespace:item`, o `#namespace:tag` per un ingrediente tag |

Un segnaposto sconosciuto salta quella corrispondenza con un errore nel log che lo nomina; le altre corrispondenze vengono scritte lo stesso. Una ricetta il cui ingrediente è un insieme di oggetti non correlati lascia fuori quel campo, quindi un modello che lo usa salta quella ricetta.

I generatori vengono eseguiti in quattro fasi:

| Fase     | Quando viene eseguita                                                                             | Cosa esegue                                                                                                                                              |
| -------- | ------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| registro | Alla costruzione del mod                                                                          | I generatori che corrispondono per id, espressione regolare o `values`. È l'unica fase che può scrivere definizioni in `items/`, `blocks/` o `entities/` |
| tag      | A ogni ricaricamento dei dati, quando le ricette vengono caricate, prima della fase delle ricette | I generatori con un selettore `#`. Vedono i tag di oggetti di quel ricaricamento, con i file `tags/` del pack inclusi                                    |
| ricette  | A ogni ricaricamento dei dati, quando le ricette vengono caricate, dopo la fase dei tag           | I generatori con `for_each.recipes`                                                                                                                      |
| asset    | Quando le risorse vengono caricate, solo sul client                                               | I generatori i cui file sono tutti modelli, texture, blockstate, lingua o suoni. Vengono rieseguiti a ogni ricaricamento del client                      |

Un generatore di tag o ricette che scrive in `items/`, `blocks/` o `entities/` viene rifiutato per intero: il log indica il file e dice che le definizioni degli oggetti esistono solo prima degli eventi di registro. Un generatore di registro è l'unico che può creare un nuovo oggetto, blocco o entità. Su 1.20.1, un'espressione regolare o `namespace:*` in un generatore di registro vede solo gli id vanilla, perché la fase di registro viene eseguita alla costruzione del mod, prima che gli altri mod registrino i loro; quindi elenca gli id di un altro mod uno per uno. Un generatore solo di asset vede gli id di tutti i mod.

Ogni tipo di ricetta è JSON su questa versione, quindi un generatore può scrivere una ricetta di qualsiasi tipo che il gioco conosce, anche di un altro mod. Un tipo che nessuno ha registrato fallisce quando il gioco carica la ricetta, e il gioco lo registra nel log come qualsiasi altra ricetta che non si legge.

Le ricette scritte nelle fasi dei tag e delle ricette fanno parte dello stesso ricaricamento dei dati, quindi eliminazioni, scambi e blocchi di ricette le vedono come normali ricette del pack. Gli altri file che scrivono le due fasi, per esempio un modello o una tabella di bottino, hanno effetto al ricaricamento successivo. I file generati si comportano come normali file del pack per eliminazioni, scambi, blocchi e il resto. Un file che il pack fornisce a mano con lo stesso percorso prevale, e il log lo dice. `/rdplserver dump generated` scrive ogni file generato in `rdpl_generated/` nella cartella del server, che è il modo più rapido per controllare un modello.

Un percorso di script che il passaggio non può scrivere, perché non si trova sotto `data/<namespace>/<folder>/<name>.json` o `assets/<namespace>/<folder>/<name>.json`, oppure perché la sua cartella non viene letta in quel passaggio, viene registrato nel log e solo quel percorso viene saltato; gli altri percorsi vengono comunque scritti.

`/rdplserver reload` esegue di nuovo i generatori subito dopo la scansione dei pack, e così `/reload`; un ricaricamento del client esegue di nuovo la fase degli asset. Una modifica all'output in `items/`, `blocks/` o `entities/` richiede un riavvio, e la riga del log `Generators reload: <n> file(s) differ from startup, restart needed` indica quanti file; quando nessuno di quelli è cambiato la riga è `Generators reload: <n> file(s) differ from startup`. Altre due righe in `logs/rdpl.log` mostrano cosa è stato eseguito: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` e `Generators <file id>: for_each.recipes matched <n>`.

## Descrizioni comando

*oggetti, blocchi e incantesimi*

`<namespace>/tooltips/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Ogni riga è una chiave di lingua se i file di lingua caricati la contengono, altrimenti testo semplice. Le righe di un oggetto vengono aggiunte per ultime, in grigio; quelle di un incantesimo stanno subito sotto il suo nome, su un libro incantato come su un oggetto incantato. `content.tooltips` nella configurazione disattiva la cartella.

```json
{
  "items": [
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" },
    { "item": "mypack:ruby", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } }
  ],
  "enchantments": [
    { "enchantment": "minecraft:sharpness", "lines": ["Extra damage to every mob."] }
  ]
}
```

| Chiave         | Obbligatorio | Valore         | Predefinito | Cosa fa                                        |
| -------------- | ------------ | -------------- | ----------- | ---------------------------------------------- |
| `items`        | no           | elenco di voci | nessuno     | Righe aggiunte a oggetti e blocchi             |
| `enchantments` | no           | elenco di voci | nessuno     | Righe aggiunte sotto il nome di un incantesimo |

Una voce di `items` o `enchantments` accetta queste chiavi.

| Chiave        | Obbligatorio                         | Valore                   | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------- | ------------------------------------ | ------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | sì, a meno che `food` non sia `true` | nome dell'oggetto        | nessuno     | L'oggetto, o l'oggetto di un blocco. `#nome` corrisponde a ogni oggetto di quel tag di oggetti e `*` corrisponde a ogni oggetto. Solo una voce di `items` lo accetta, e una voce più precisa non nasconde mai una generale: ogni voce corrispondente aggiunge le sue righe                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `food`        | no                                   | booleano                 | `false`     | Solo una voce di `items`. `true`: la voce corrisponde solo agli oggetti alimentari, e `item` può allora essere omesso per corrispondere a ogni alimento. `false`: `item` da solo sceglie gli oggetti                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `potion`      | no                                   | nome del tipo di pozione | nessuno     | Solo una voce di `items`: le righe si vedono solo su una pila di questo tipo di pozione, come `minecraft:strong_healing` o `minecraft:water`, così una singola pozione, una pozione lanciabile o una pozione persistente può portare righe per tipo. Omessa, la voce corrisponde a ciò che corrisponde al suo `item`. Un nome che non è un tipo di pozione salta la voce e lo registra nel log                                                                                                                                                                                                                                                                                                                                       |
| `enchantment` | sì                                   | nome dell'incantesimo    | nessuno     | L'incantesimo che riceve le righe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `lines`       | sì                                   | elenco di testi          | nessuno     | Chiavi di lingua o testo semplice, mostrate in ordine. Una voce di `items` con `clear` o `regex` può ometterle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `shift`       | no                                   | booleano                 | `false`     | `true`: le righe si vedono solo mentre il giocatore tiene premuto Shift, così un oggetto può portare un breve suggerimento e il resto a richiesta. `false`: si vedono sempre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `position`    | no                                   | intero, 0 o più          | nessuno     | Dove vanno le righe. `0` le mette subito sotto il nome dell'oggetto, o subito sotto il nome dell'incantesimo per una voce di incantesimo; `1` le mette una riga più in basso. Un numero oltre la fine del tooltip le aggiunge in fondo. Omesso, le righe di oggetto vanno per ultime e quelle di incantesimo subito dopo il nome. Un numero negativo viene registrato nel log e la voce saltata                                                                                                                                                                                                                                                                                                                                      |
| `replace`     | no                                   | booleano                 | `false`     | `true`: la prima riga della voce prende il posto della riga già presente in `position`, e le eventuali righe successive si aggiungono dopo di essa. `false`: le righe si aggiungono senza togliere nulla. Richiede `position`: senza, il log lo dice e le righe si aggiungono in fondo. Nulla viene sostituito quando `position` è oltre la fine del tooltip                                                                                                                                                                                                                                                                                                                                                                         |
| `when`        | no                                   | oggetto                  | nessuno     | Mostra le righe solo finché i controlli valgono. `tag` e `noTag`: tag di stadio, come in [Blocchi delle ricette](#blocchi-delle-ricette). `data`: un controllo o un elenco, come in [Dati sincronizzati](05-creatures-and-hazards.md#dati-sincronizzati). `worn`: un nome di oggetto che il giocatore che guarda indossa in uno slot dell'armatura o, con Curios, in uno slot di Curios. `holds`: un oggetto in una delle due mani, un nome di oggetto da solo o con testo NBT `{...}`. `advancement`: un id di progresso che il giocatore ha completato. Anche `biomes`, `dimension`, le chiavi dell'orologio, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` e `dietAtLeast`. Ogni chiave indicata deve valere |
| `clear`       | no                                   | booleano                 | `false`     | Solo per una voce di `items`. `true`: ogni riga del tooltip tranne il nome dell'oggetto viene tolta prima, poi le righe della voce si aggiungono come di consueto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `regex`       | no                                   | testo                    | nessuno     | Solo per una voce di `items`. Un'espressione regolare (sintassi Java). Ogni riga in cui trova una corrispondenza viene tolta, mai il nome dell'oggetto. Con `replace` a `true` le righe della voce prendono il posto della prima riga corrispondente, e non si aggiunge nulla se nessuna riga corrisponde. Con `regex` non serve `position`. Un pattern non valido viene registrato nel log con il file, l'oggetto e il pattern, e la chiave viene ignorata                                                                                                                                                                                                                                                                          |

**Condizioni che il client non può verificare.** Un `when` che contiene `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` con `scoreAtLeast`, `luckAtLeast` o `luckAtMost` non è verificabile sul client, quindi quella voce viene saltata con un errore.

**Cancellazione e corrispondenza.** Una voce di `items` può omettere `lines` se ha `clear` o `regex`. Le righe esistenti vengono confrontate senza i loro codici colore, quindi `regex` vede `Attack Damage`, mai `+7 Attack Damage` colorato, e il pattern può corrispondere in un punto qualsiasi della riga. L'elenco contiene ogni riga, comprese quelle di attributi e incantesimi. Una voce con `clear` o `regex` viene eseguita dopo ogni altro gestore del client eseguito con priorità normale o superiore, quindi toglie anche le righe che altri mod aggiungono in quel modo e le righe del pack stesso: peso, dieta, blocco, affisso e castone, e le righe delle altre voci per lo stesso oggetto. Le righe della voce vengono aggiunte dopo la rimozione. Le altre voci mantengono il loro posto come prima. Un mod che aggiunge le sue righe con la priorità più bassa può essere eseguito dopo questa, e le sue righe restano. `clear` e `regex` funzionano solo su un client che ha il pack, e non con `vanillaClients` attivo.

Una riga può mostrare un valore sincronizzato con `{data:name|fallback}`. Il client legge i valori sincronizzati che il server gli ha inviato, quindi un client senza il mod, o un server con `vanillaClients` attivo, non mostra mai una voce con `when`, e mostra il fallback in una riga.

**Valori dall'oggetto.** Una riga può mostrare un valore memorizzato nell'oggetto guardato. `{nbt:path}` viene sostituito dal valore trovato a quel percorso nel tag dell'oggetto, e `{item:path}` fa lo stesso. Il percorso si scrive come nomi separati da punti, e una parte che è un numero intero sceglie quel posto di un elenco, contando da 0. Funziona allo stesso modo nelle chiavi di lingua e nel testo semplice.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Un numero si mostra come intero quando non ha parte decimale, e un valore testo si mostra senza i suoi codici colore. Ciò che non c'è, un posto oltre la fine di un elenco, o una parte che contiene più valori invece di un numero o un testo, non mostra nulla. Un `{nbt:}` senza percorso, e una `{nbt:` aperta che non viene mai chiusa con `}`, restano nella riga come scritti, e quello vuoto viene registrato nel log.

## Voci di lingua condizionali

*voci di lingua che dipendono da una condizione*

`<namespace>/langgates/<name>/*.json`

Una cartella di condizione raccoglie voci di lingua che un pack carica solo finché valgono le sue condizioni, per esempio un'opzione del pack attiva. Il nome della cartella lo scegli tu. `gate.json` elenca le condizioni, e ogni `<code>.json` accanto, chiamato come un file di `lang/` tipo `en_us.json`, contiene solo le voci che la cartella modifica.

`assets/mypack/langgates/stupid_names/gate.json` attiva la cartella con un'opzione del pack.

```json
{
  "requires": ["config:stupidNames"]
}
```

`assets/mypack/langgates/stupid_names/en_us.json` contiene le voci che modifica.

```json
{
  "block.mypack.block_a": "Stupid Block!"
}
```

| Chiave     | Obbligatorio | Valore          | Predefinito       | Cosa fa                                                                                                                                                                       |
| ---------- | ------------ | --------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no           | elenco di testi | si applica sempre | Quello che accetta il `requires` di ogni definizione: id di mod, namespace di pack, opzioni `config:` e percorsi `file:`. La cartella vale solo finché sono soddisfatti tutti |

Le voci di una cartella sostituiscono la stessa chiave del file di lingua e aggiungono quelle che gli mancano, anche una chiave che nessun file di lingua ha. Finché nessuna cartella vale, il file di lingua si usa così com'è.

Le cartelle di condizione vengono lette a ogni caricamento della lingua, quindi F3+T applica una modifica ai file. Cambiare un'opzione `config:` usata da una cartella ricarica le lingue quando premi Fine in Opzioni del pack, senza riavvio.

Più cartelle si sommano. Valgono nell'ordine dei pack, dal più basso, e dentro un pack per nome di cartella senza distinguere maiuscole e minuscole; vince l'ultima che imposta una chiave. Tutti i `requires` di una cartella devono valere, quindi due cartelle con condizioni diverse funzionano come un «oppure». Una cartella si applica sopra il file di lingua, qualunque pack tenga l'uno o l'altra, ma un file `lang/` in un pack del livello che sovrascrive ([Resource pack: chi vince](01-getting-started.md#resource-pack-chi-vince)) batte comunque una cartella in un pack che non lo è.

Una cartella per le chiavi di vanilla o di un altro mod sta sotto quel namespace, `assets/minecraft/langgates/<name>/`, e si impila sopra il jar del mod. Per una cartella che deve valere solo se un mod è installato, usa una voce `file:` o un namespace di pack: un id di mod in `requires` che non è installato ferma il gioco ed elenca i mod di cui i pack hanno bisogno. Un pack scritto per 1.12.2 mette file `<code>.lang` nelle stesse cartelle ([Pack scritti per 1.12.2](02-how-packs-work.md#pack-scritti-per-1122)).

## Pozioni, tipi di pozione e preparazione

*crafting, bottino e scambi*

`<namespace>/potions/*.json`

Il percorso del file è il nome di registro dell'effetto, quindi `mypack/potions/ruby_sight.json` registra `mypack:ruby_sight`, che un tipo di pozione può poi indicare.

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "iconTexture": "mypack:textures/effect/ruby_sight.png",
  "attributes": [
    { "attribute": "minecraft:generic.movement_speed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

`<namespace>/potions/*.json`

```json
{
  "color": "C0304A",
  "icon": { "x": 2, "y": 1 }
}
```

| Chiave          | Obbligatorio | Valore                 | Predefinito                                       | Cosa fa                                                                                                                            |
| --------------- | ------------ | ---------------------- | ------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `name`          | no           | chiave di traduzione   | `effect.<namespace>.<name>`                       | Ciò che vede il giocatore                                                                                                          |
| `color`         | no           | colore esadecimale     | `FFFFFF`                                          | Colore delle particelle                                                                                                            |
| `badEffect`     | no           | booleano               | `false`                                           | `true`: conta come dannoso, quindi un occhio di ragno fermentato lo inverte. `false`: non conta come dannoso                       |
| `beneficial`    | no           | booleano               | `false`                                           | `true`: mostrato come effetto positivo. `false`: non mostrato come effetto positivo                                                |
| `instant`       | no           | booleano               | `false`                                           | `true`: si applica una volta sola invece che nel tempo. `false`: si applica nel tempo                                              |
| `effectiveness` | no           | decimale               | `0.5`                                             | Accettata perché un file di 1.12.2 si carichi, e non fa nulla in nessuna versione: nemmeno il vanilla di 1.12.2 la legge           |
| `attributes`    | no           | elenco di oggetti JSON | nessuno                                           | `attribute` (l'id del gioco, come `minecraft:generic.movement_speed`), `uuid`, `amount` (`0.0`), `operation` (`0`)                 |
| `icon`          | no           | oggetto JSON           | nessuno                                           | `x` e `y`, la colonna e la riga dell'icona nella tavola di stato di 1.12.2, ciascuna `0` se omessa. Letto solo senza `iconTexture` |
| `iconTexture`   | no           | percorso della texture | l'icona RDPL, o nessuna quando `icon` è impostata | Un'immagine fornita da un pack, come `mypack:textures/effect/rage.png`, disegnata per intero come icona                            |
| `noAI`          | no           | booleano               | `false`                                           | `true`: un mob con l'effetto ha l'IA spenta finché l'effetto non finisce                                                           |

L'icona dell'effetto è la texture `assets/<namespace>/textures/mob_effect/<name>.png`, di 18 per 18 come quelle del gioco, e un pack che la fornisce lì vince sempre. Altrimenti `iconTexture` indica un'immagine fornita da un pack, che viene copiata lì per intero; la sola `icon` sceglie l'icona di un effetto vanilla in base alla sua posizione nella tavola di stato di 1.12.2, `x` in orizzontale e `y` in verticale a partire da 0, come `{ "x": 2, "y": 1 }` per Salto potenziato; e un effetto che non indica nessuna delle due mostra l'icona RDPL.

### Comportamento delle pozioni

*pozioni*

| Impostazione                      | Tipo                  | Predefinito | Cosa fa                                                                                                                                                  |
| --------------------------------- | --------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breakSpeed`                      | decimale, da 0 a 16   | `1.0`       | Moltiplicatore della velocità di scavo per livello; `0` ferma lo scavo                                                                                   |
| `jump`                            | decimale, da 0 a 16   | `1.0`       | Moltiplicatore della forza di salto per livello; `0` ferma i salti                                                                                       |
| `blocksSprint`                    | booleano              | `false`     | `true`: un giocatore con l'effetto non può correre                                                                                                       |
| `noAI`                            | booleano              | `false`     | `true`: un mob con l'effetto sta fermo con l'IA spenta                                                                                                   |
| `tickDamage`                      | oggetto               | nessuno     | Ferisce l'entità a un ritmo fisso mentre l'effetto dura, con `amount` (`1.0`), `every` (`20` tick) e `damageType` (`magic`), oltre alle chiavi qui sotto |
| `tickDamage.perAmplifier`         | decimale, da 0 a 1000 | `0.0`       | Danno aggiunto per ogni livello sopra I                                                                                                                  |
| `tickDamage.halvesPerAmplifier`   | booleano              | `false`     | `true`: ogni livello sopra I dimezza `every`; a 0 colpisce a ogni tick                                                                                   |
| `tickDamage.fireImmuneMultiplier` | decimale, da 0 a 100  | `1.0`       | Moltiplicatore del danno sulle entità che il fuoco non può ferire                                                                                        |
| `tickDamage.ignoresHurtTime`      | booleano              | `false`     | `true`: ogni colpo arriva per intero, anche subito dopo un altro                                                                                         |

### Tipi di pozione

*pozioni, tipi di pozione e preparazione*

`<namespace>/potion_types/*.json`

Il percorso del file è il nome di registro del tipo di pozione, che un oggetto `potion_bottle` indica poi in `potionTypes`.

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| Chiave     | Obbligatorio | Valore                 | Predefinito            | Cosa fa                                                                                                                                                                                                                                                                                                                       |
| ---------- | ------------ | ---------------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `baseName` | no           | stringa                | il namespace e il nome | Dà il nome alla pozione: la chiave lang `item.minecraft.potion.effect.<baseName>`, con `splash_potion`, `lingering_potion` o `tipped_arrow` al posto di `potion` per le altre forme. Un `potion_bottle` che la contiene mostra lo stesso nome, e le chiavi `potion.effect.<baseName>` di un pack di 1.12.2 vengono convertite |
| `effects`  | sì           | elenco di oggetti JSON |                        | Vedi sotto                                                                                                                                                                                                                                                                                                                    |

Ogni effetto accetta `potion` (obbligatorio), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) e `showParticles` (`true`).

### Preparazione delle pozioni

*pozioni, tipi di pozione e preparazione*

`<namespace>/brewing/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" }
  ]
}
```

Ogni voce è o `input`, `ingredient` e `output`, che trasforma un oggetto in un altro, oppure `from`, `ingredient` e `to`, che trasforma un tipo di pozione in un altro. `ingredient` è obbligatorio in entrambi i casi, e una voce accetta anche `requires`, così si può saltare una singola ricetta senza saltare il file. `remove` (predefinito `false`) toglie la ricetta descritta invece di aggiungerla, comprese le ricette del gioco stesso.

## Incantesimi

*crafting, bottino e scambi*

`<namespace>/enchantments/*.json`

Il percorso del file è il nome di registro dell'incantesimo, quindi `mypack/enchantments/venom_edge.json` registra `mypack:venom_edge`. Si applica agli oggetti della sua `category` e a ogni oggetto indicato in `items`; il tavolo degli incantesimi lo offre, il bottino lo porta e gli abitanti lo scambiano come qualsiasi altro. Con un file per [oggetti legati all'anima](#oggetti-legati-allanima) un incantesimo può anche diventare una marcatura, vedi [Oggetti legati all'anima](#oggetti-legati-allanima).

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 } }
  ],
  "requires": ["mypack"]
}
```

| Chiave         | Obbligatorio | Valore                                                                                                                              | Predefinito                                       | Cosa fa                                                                                                                                                              |
| -------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | no           | chiave di traduzione                                                                                                                | `enchantment.<namespace>.<name>`                  | Ciò che vede il giocatore                                                                                                                                            |
| `maxLevel`     | no           | numero intero da 1 a 255                                                                                                            | `1`                                               | Il livello massimo. Un valore fuori intervallo viene limitato, con una riga di errore                                                                                |
| `rarity`       | no           | `common`, `uncommon`, `rare`, `very_rare`                                                                                           | `common`                                          | Quanto spesso lo scelgono il tavolo degli incantesimi e il bottino: peso 10, 5, 2 o 1                                                                                |
| `slots`        | no           | elenco di `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`                                                                    | `["mainhand"]`                                    | Dove l'oggetto va tenuto o indossato perché l'incantesimo conti                                                                                                      |
| `category`     | no           | `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | nessuna                                           | I tipi di oggetto che lo accettano. `weapon` sono le spade e `digger` sono asce, picconi e pale                                                                      |
| `items`        | no           | elenco di id di oggetti                                                                                                             | nessuno                                           | Altri oggetti che lo accettano, oppure gli unici quando manca `category`                                                                                             |
| `treasure`     | no           | booleano                                                                                                                            | `false`                                           | `true`: si trova solo nel bottino o negli scambi, il tavolo degli incantesimi non lo offre mai. `false`: il tavolo degli incantesimi può offrirlo                    |
| `minCost`      | no           | oggetto JSON con `base` e `perLevel`                                                                                                | `11` e `10`                                       | La potenza di incantamento che serve al livello                                                                                                                      |
| `maxCost`      | no           | oggetto JSON con `base` e `perLevel`                                                                                                | il `base` di `minCost` più 5, e il suo `perLevel` | La massima potenza di incantamento a cui il livello compare ancora                                                                                                   |
| `incompatible` | no           | elenco di id di incantesimi                                                                                                         | nessuno                                           | Incantesimi che non possono stare sullo stesso oggetto insieme a questo, al tavolo degli incantesimi, all'incudine e con `/enchant`. Basta elencarlo da un lato solo |
| `effects`      | no           | elenco di oggetti JSON                                                                                                              | nessuno                                           | Cosa fa l'incantesimo, vedi sotto                                                                                                                                    |
| `requires`     | no           | elenco di id di mod                                                                                                                 | nessuno                                           | Salta il file quando manca uno di quei mod                                                                                                                           |

Un file senza `category` e senza `items` viene saltato con una riga di errore nel log, come uno senza uno slot utilizzabile. Un id in `items` che nessun mod installato fornisce non causa problemi. I costi seguono `base + perLevel * (level - 1)`.

Ogni voce di `effects` ha un `type`:

| Tipo           | Chiavi                                  | Cosa fa                                                                                                                                                                                                                                             |
| -------------- | --------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`   | `from`, `amount`                        | Conta come punti di protezione sull'armatura indossata, come gli incantesimi di protezione di vanilla. `from` elenca `all`, `fire`, `fall`, `explosion` e `projectile` (se manca vale `all`, che non copre il danno che ignora la protezione)       |
| `damage`       | `mob`, `amount`                         | Danno extra con l'arma, contro i mob `any` (predefinito), `undead`, `arthropod` o `illager`                                                                                                                                                         |
| `apply_effect` | `on`, `potion`, `duration`, `amplifier` | Dà un effetto di pozione. `on` è `attack` (lo riceve il mob colpito, predefinito) oppure `hurt` (lo riceve l'attaccante quando chi lo porta viene colpito). `potion` è obbligatorio, `duration` è in tick (`100`) e `amplifier` va da 0 a 255 (`0`) |

`amount` e `duration` usano la stessa coppia `base` e `perLevel` dei costi, e `protection` arrotonda entrambi per difetto a punti interi. Un effetto `protection` su uno slot che non è di armatura, e un `apply_effect` che nomina una pozione sconosciuta, vengono saltati con una riga di errore.

Il registro degli incantesimi viene salvato con il mondo, come le pozioni personalizzate. Rimuovere il pack fa passare il server per la richiesta di Forge sulle voci mancanti, che chiede una conferma e prima crea un backup del mondo; un server dedicato la aspetta, a meno che non parta con `-Dfml.queryResult=confirm`. L'id resta riservato perché nessun altro incantesimo lo prenda, gli oggetti lo conservano nel loro tag come id testuale, vanilla lo ignora finché il pack manca, e con il pack rimesso torna.

## Lavori all'incudine

*crafting, bottino e scambi*

`<namespace>/anvils/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Ogni file è un lavoro.

Metti l'oggetto indicato nello slot sinistro di un'incudine e il suo oggetto `with` in quello destro, e l'incudine restituisce l'oggetto di sinistra con gli incantesimi elencati, oppure il suo `result`, per i livelli indicati; ne viene consumato uno per tipo a meno che un conteggio non ne richieda di più, e il resto di ciascuna pila rimane nell'incudine. Prelevarlo può anche far ottenere un progresso, e l'oggetto può restare inutilizzabile finché quel progresso non è ottenuto: una spada che si può brandire solo dopo essere stata lavorata.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "result": "minecraft:golden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "grants": "mypack:sword_rite",
  "locks": true
}
```

| Chiave                                                                      | Obbligatorio | Valore                                                             | Predefinito           | Cosa fa                                                                                                                                                                                                                                                                                                                |
| --------------------------------------------------------------------------- | ------------ | ------------------------------------------------------------------ | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                                                      | sì           | nome dell'oggetto, un elenco di nomi, oppure `{ "item", "count" }` |                       | Cosa entra nello slot sinistro, un oggetto qualsiasi di un elenco, e quanti ne richiede un lavoro, uno per impostazione predefinita; il resto della pila resta per il successivo. `{ "item": "minecraft:coal", "count": 8 }` con un `result` di diamante sono otto carboni per un diamante                             |
| `with`                                                                      | sì           | nome dell'oggetto, un elenco di nomi, oppure `{ "item", "count" }` |                       | Cosa entra nello slot destro, un oggetto qualsiasi di un elenco, e quanti ne vengono spesi, uno per impostazione predefinita: `{ "item": "minecraft:coal", "count": 10 }` richiede una pila di almeno dieci e ne prende dieci. Un'incudine non offre mai nulla per un oggetto da solo, quindi ogni lavoro è una coppia |
| `result`                                                                    | no           | nome dell'oggetto, oppure `{ "item", "count" }`                    | l'oggetto di sinistra | Ciò che esce al posto dell'oggetto di sinistra, e quanti, uno per impostazione predefinita, mantenendo i tag dell'oggetto di sinistra, così un piccone di ferro infrangibile e dieci carboni possono tornare come un piccone di diamante infrangibile. Gli incantesimi vanno su qualunque dei due esca                 |
| `levels`                                                                    | no           | intero                                                             | `1`                   | I livelli di esperienza che il lavoro costa, almeno 1                                                                                                                                                                                                                                                                  |
| `enchantments`                                                              | no           | oggetto JSON da nome dell'incantesimo a livello                    | nessuno               | Con cosa torna l'oggetto. Un livello che ha già a quell'altezza o più viene lasciato com'è, e se non c'è nulla da alzare l'incudine non offre nulla, a meno che `grants` sia impostato                                                                                                                                 |
| `grants`                                                                    | no           | `namespace:path`                                                   | nessuno               | Un progresso ottenuto quando il lavoro viene prelevato. Distribuiscilo sotto `advancements/` con un criterio `impossible`, così nient'altro lo ottiene                                                                                                                                                                 |
| `locks`                                                                     | no           | booleano                                                           | `false`               | `true`: finché il giocatore non ha `grants`, l'oggetto non può essere brandito contro nulla, usato né impiegato per scavare; gli viene detto cosa aspetta quando gli arriva in mano. Metterlo nell'incudine è comunque permesso, ed è così che lo si sblocca. `false`: niente è bloccato                               |
| `advancement`                                                               | no           | `namespace:path`                                                   | nessuno               | Un progresso che il giocatore deve avere prima che il lavoro venga proposto, quindi senza di esso lo slot del risultato resta vuoto. A differenza di `grants`, che il lavoro concede, questo è un requisito del lavoro                                                                                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no           | come le chiavi `needs` di un oggetto                               | nessuno               | Le chiavi di stato, uguali a `needs` di un oggetto: il lavoro viene proposto solo a un giocatore che le soddisfa                                                                                                                                                                                                       |

Le riparazioni e le combinazioni proprie dell'incudine restano intatte: questo risponde solo quando a sinistra c'è un oggetto indicato e a destra il suo `with`.

Anche un mob con `collectsExperience` spende qui i suoi livelli. Finché tiene `item` nella mano principale e `with` nella mano secondaria e ha `levels` da pagare, va a un'incudine, un'incudine scheggiata o un'incudine danneggiata entro 16 blocchi in orizzontale e 4 in alto o in basso, e la usa una volta arrivato entro 3 blocchi: i livelli vengono tolti ai suoi come a un giocatore, `with` viene consumato, l'incudine si usura come sotto un giocatore, e il lavoro finisce nella sua mano principale. Quando passa su un oggetto lasciato cadere che qualche lavoro all'incudine indica sotto `with`, lo raccoglie nella mano secondaria. `grants` e `locks` riguardano solo i giocatori, quindi un mob non ottiene nulla da `grants` e nessun blocco lo trattiene.

Il lavoro all'incudine di un mob ignora `advancement` e le chiavi di stato, dato che un mob non ha progressi né stato di squadra.

### Troppo costoso

Un file che contiene `tooExpensive` sposta il punto in cui l'incudine si arrende. Un lavoro che costa quei livelli o più mostra «Troppo costoso!» e non si può estrarre, tranne in modalità creativa, e una semplice rinomina costa comunque al massimo un livello in meno. Può stare in un file tutto suo o accanto a un lavoro, e vince il file caricato per ultimo.

```json
{
  "tooExpensive": 60
}
```

| Chiave         | Obbligatorio | Valore               | Predefinito | Cosa fa                                                                  |
| -------------- | ------------ | -------------------- | ----------- | ------------------------------------------------------------------------ |
| `tooExpensive` | sì           | intero, da 1 a 32767 | `40`        | Il costo in livelli da cui un lavoro all'incudine diventa troppo costoso |

### Regole dell'incudine

Un file che contiene `match` cambia il modo in cui l'incudine ripara e combina l'oggetto che nomina. Una chiave assente mantiene il modo vanilla, quindi un file con solo `match` funziona esattamente come vanilla. La rinomina non viene mai toccata: il suo livello e il costo dei lavori precedenti che gli oggetti si portano dietro si sommano sempre a qualunque costo fissato qui.

```json
{
  "match": "minecraft:iron_sword",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Chiave                                                                      | Obbligatorio | Valore                                            | Predefinito                                      | Cosa fa                                                                                                                                                                   |
| --------------------------------------------------------------------------- | ------------ | ------------------------------------------------- | ------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`                                                                     | sì           | nome dell'oggetto, `#tag` oppure `*`              |                                                  | L'oggetto nello slot sinistro a cui si applica la regola. Un nome di oggetto vince su un tag e un tag su `*`; tra due dello stesso tipo vince il file caricato per ultimo |
| `advancement`                                                               | no           | `namespace:path`                                  |                                                  | Un progresso che il giocatore deve avere prima che la regola si applichi. Se non soddisfatto, l'incudine risponde come vanilla                                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no           | come le chiavi `needs` di un oggetto              |                                                  | Le chiavi di stato, uguali a `needs` di un oggetto. Se non soddisfatte, l'incudine risponde come vanilla                                                                  |
| `repairWith`                                                                | no           | nome dell'oggetto, `#tag` oppure `*`              | il materiale di riparazione proprio dell'oggetto | Cosa lo ripara dallo slot destro                                                                                                                                          |
| `repairPerUnit`                                                             | no           | numero sopra 0 fino a 1                           | `0.25`                                           | La quota della durabilità piena che ogni oggetto di riparazione restituisce                                                                                               |
| `repairCost`                                                                | no           | intero da 1 a 32767, oppure `{ "multiplier": n }` | vanilla                                          | I livelli che costa una riparazione. Un numero sostituisce il prezzo vanilla, e un moltiplicatore sopra 0 fino a 100 lo scala, arrotondato e almeno 1                     |
| `combineCost`                                                               | no           | come `repairCost`                                 | vanilla                                          | Lo stesso per unire due di quegli oggetti                                                                                                                                 |
| `bookCost`                                                                  | no           | come `repairCost`                                 | vanilla                                          | Lo stesso per un libro incantato nello slot destro                                                                                                                        |
| `penalty`                                                                   | no           | `"vanilla"`, `"none"` oppure `{ "factor": n }`    | `"vanilla"`                                      | Come cresce il costo dei lavori precedenti a ogni uso. Vanilla lo raddoppia e aggiunge uno, `none` lo lascia dov'è, e un fattore da 0 a 16 lo moltiplica e aggiunge uno   |
| `repair`                                                                    | no           | booleano                                          | `true`                                           | `true`: l'incudine lo ripara. `false`: l'incudine non lo ripara                                                                                                           |
| `combine`                                                                   | no           | booleano                                          | `true`                                           | `true`: l'incudine unisce due di quegli oggetti. `false`: l'incudine non unisce due di quegli oggetti; i libri incantati si applicano comunque                            |

## Affissi e castoni

*crafting, bottino e scambi*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

I nomi dei file li scegli tu, vengono lette solo le cartelle e più file si sommano. Un file di affissi nomina un oggetto e i bonus che può tirare, e un file di gemme nomina un oggetto che entra in un castone.

Un oggetto corrispondente viene tirato una volta sola, la prima volta che un giocatore lo tiene, e conserva ciò che ha tirato. Le gemme entrano nei suoi castoni a un'incudine per i livelli della gemma. L'oggetto non deve impilarsi. Un pacchetto rimosso lascia sulla pila i valori tirati.

Con un oggetto già tirato che ha un castone vuoto nello slot sinistro di un'incudine e una gemma in quello destro, l'incudine restituisce l'oggetto con la gemma nel primo castone vuoto e il bonus della gemma aggiunto, e consuma una gemma. Un oggetto senza castoni vuoti non riceve alcuna offerta, e una gemma non viene mai tolta. Il suggerimento dell'oggetto mostra ogni affisso con il suo `name`, poi ogni castone, vuoto o con la sua gemma.

```json
{
  "item": "minecraft:diamond_sword",
  "rolls": { "min": 1, "max": 2 },
  "sockets": { "min": 0, "max": 3 },
  "affixes": [
    { "name": "Keen", "attribute": "generic.attackDamage", "min": 1.0, "max": 3.0, "operation": 0, "slot": "mainhand", "weight": 3 }
  ]
}
```

| Chiave    | Obbligatorio | Valore             | Predefinito | Cosa fa                                                                                           |
| --------- | ------------ | ------------------ | ----------- | ------------------------------------------------------------------------------------------------- |
| `item`    | sì           | nome dell'oggetto  |             | L'oggetto che tira. Non deve impilarsi: un oggetto impilabile è un errore e il file viene saltato |
| `rolls`   | no           | `{ "min", "max" }` | `1`         | Quanti affissi diversi tira                                                                       |
| `sockets` | no           | `{ "min", "max" }` | `0`         | Quanti castoni per gemme tira                                                                     |
| `affixes` | sì           | elenco di oggetti  |             | Cosa può tirare, ogni voce come sotto. Una voce con un attributo sconosciuto viene saltata        |

Ogni voce di `affixes` accetta:

| Chiave      | Obbligatorio | Valore                                                         | Predefinito | Cosa fa                                                                                                         |
| ----------- | ------------ | -------------------------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------- |
| `name`      | no           | testo, o una chiave di lingua                                  | nessuno     | La riga che il suggerimento dell'oggetto mostra per lui                                                         |
| `attribute` | sì           | nome dell'attributo                                            |             | Cosa cambia, come `generic.attackDamage` o `generic.maxHealth`                                                  |
| `min`       | no           | numero                                                         | `0`         | Il minimo che aggiunge                                                                                          |
| `max`       | no           | numero                                                         | `min`       | Il massimo che aggiunge. Valori uguali danno un bonus esatto, altrimenti si tira tra i due                      |
| `operation` | no           | `0`, `1` o `2`                                                 | `0`         | `0` somma all'attributo, `1` moltiplica la sua base, `2` moltiplica il totale                                   |
| `slot`      | no           | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` o `any` | `any`       | Lo slot in cui deve trovarsi l'oggetto perché il bonus conti                                                    |
| `weight`    | no           | intero                                                         | `1`         | Quanto è probabile rispetto agli altri. Gli affissi di un oggetto sono diversi tra loro, scelti in base al peso |

```json
{
  "item": "minecraft:emerald",
  "name": "Emerald",
  "attribute": "generic.maxHealth",
  "amount": 2.0,
  "operation": 0,
  "slot": "any",
  "levels": 1
}
```

| Chiave      | Obbligatorio | Valore                                                         | Predefinito | Cosa fa                                                                                                                   |
| ----------- | ------------ | -------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------- |
| `item`      | sì           | nome dell'oggetto                                              |             | La gemma, che va nello slot destro dell'incudine                                                                          |
| `name`      | no           | testo, o una chiave di lingua                                  | l'oggetto   | Cosa mostra il suggerimento quando la gemma sta in un castone                                                             |
| `attribute` | sì           | nome dell'attributo                                            |             | Cosa cambia la gemma                                                                                                      |
| `amount`    | no           | numero                                                         | `0`         | Cosa aggiunge                                                                                                             |
| `operation` | no           | `0`, `1` o `2`                                                 | `0`         | Come per un affisso                                                                                                       |
| `slot`      | no           | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` o `any` | `any`       | Come per un affisso                                                                                                       |
| `levels`    | no           | intero                                                         | `1`         | I livelli di esperienza che costa incastonare la gemma, almeno 1 e sempre sotto la soglia di troppo costoso dell'incudine |

## Tavolo per incantesimi

*crafting, bottino e scambi*

`<namespace>/enchanting/*.json`

Il nome del file è a tua scelta, viene letta solo la cartella, e più file si sommano. Un file che contiene `enchantment` modella un incantesimo, uno che contiene `match` un oggetto, e qualunque altro file regola il tavolo nel suo insieme. Una chiave assente mantiene il modo vanilla, quindi un file con solo `enchantment` o `match` non cambia nulla. L'impostazione `enchanting` nella categoria `data` della configurazione disattiva l'intera cartella.

### Ogni incantesimo

```json
{
  "enchantment": "minecraft:sharpness",
  "weight": 30,
  "minLevel": 2,
  "maxLevel": 4
}
```

| Chiave        | Obbligatorio | Valore                | Predefinito | Cosa fa                                                                                                                              |
| ------------- | ------------ | --------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `enchantment` | sì           | nome dell'incantesimo |             | L'incantesimo a cui si riferisce il file                                                                                             |
| `off`         | no           | booleano              | `false`     | Con `true` il tavolo non lo offre mai; bottino, scambi e incudini possono ancora farlo. `false`: il tavolo lo offre come di consueto |
| `weight`      | no           | intero, 1 o più       | il suo      | Quanto spesso esce rispetto agli altri; in vanilla va da 1 per i più rari a 10                                                       |
| `minLevel`    | no           | intero, 1 o più       | il suo      | Il livello più basso che il tavolo offre                                                                                             |
| `maxLevel`    | no           | intero, 1 o più       | il suo      | Il livello più alto che il tavolo offre, che può superare il massimo proprio dell'incantesimo                                        |

### Ogni oggetto

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Chiave           | Obbligatorio | Valore                               | Predefinito                   | Cosa fa                                                                                                                                                                 |
| ---------------- | ------------ | ------------------------------------ | ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | sì           | nome dell'oggetto, `#tag` oppure `*` |                               | L'oggetto sul tavolo. Un nome di oggetto vince su un tag e un tag su `*`; tra due dello stesso tipo vince il file caricato per ultimo                                   |
| `enchantable`    | no           | booleano                             | vanilla                       | `true` fa accettare al tavolo un oggetto che vanilla rifiuta, e `false` ne rifiuta uno che accetterebbe                                                                 |
| `enchantability` | no           | intero, 1 o più                      | quella dell'oggetto           | Quanto bene accetta gli incantesimi: più è alta, più le estrazioni sono forti e numerose. In vanilla va da 1 a 25; gli strumenti di diamante hanno 10 e quelli d'oro 22 |
| `enchantments`   | no           | elenco di nomi di incantesimi        | ciò che si adatta all'oggetto | Gli unici incantesimi che il tavolo può estrarre per lui, che altrimenti gli si adattino o no                                                                           |

Un oggetto reso incantabile che non ha un'incantabilità propria ha bisogno anche di `enchantability`, altrimenti per lui non esce mai nulla.

### L'intero tavolo

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "keepLapis": true
}
```

| Chiave          | Obbligatorio | Valore                               | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------- | ------------ | ------------------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels` | no           | elenco di 3 interi, ciascuno 1 o più | estratto    | Il livello che ogni slot, dall'alto in basso, chiede al posto di quello estratto; anche i suoi incantesimi vengono estratti a quel livello                                                                                                                                                                                                                                              |
| `enchantCosts`  | no           | elenco di 3 interi, ciascuno 0 o più | `[1, 2, 3]` | I livelli che ogni slot toglie una volta scelto                                                                                                                                                                                                                                                                                                                                         |
| `lapisCosts`    | no           | elenco di 3 interi, ciascuno 1 o più | `[1, 2, 3]` | I lapislazzuli che ogni slot toglie una volta scelto, che devono trovarsi nel tavolo                                                                                                                                                                                                                                                                                                    |
| `shelfCap`      | no           | intero, 0 o più                      | `15`        | Quante librerie contano al massimo                                                                                                                                                                                                                                                                                                                                                      |
| `shelfPower`    | no           | numero da 0 a 16                     | `1`         | Quanto conta ogni libreria, arrotondato sul totale                                                                                                                                                                                                                                                                                                                                      |
| `keepLapis`     | no           | booleano                             | `false`     | `true` fa sì che i lapislazzuli messi nel tavolo restino lì quando lo schermo si chiude, vengano mostrati al giocatore successivo che lo apre e cadano quando il tavolo viene rotto. Un secondo giocatore che apre il tavolo mentre un altro lo ha aperto trova lo slot vuoto. `false`: il tavolo non lo tiene, quindi i lapislazzuli tornano al giocatore quando lo schermo si chiude. |

Lo schermo mostra ancora l'uno, due e tre di vanilla accanto agli slot e nei loro suggerimenti; ciò che il tavolo controlla e toglie segue il file.

## Dormire

`<namespace>/sleeping/*.json` decide come funzionano letti e salto della notte su tutto il server. Il nome del file è a scelta del pack; più file si sommano, una chiave impostata da un file successivo vince, e una chiave omessa mantiene il comportamento di vanilla.

```json
{
  "bedSetsSpawn": false,
  "bedSpawnByDay": true,
  "sleepShare": 50,
  "sleepLeavesOutBelow": 54,
  "sleepSays": "rdpl.sleep.asleep",
  "wakeSays": "rdpl.sleep.awake",
  "morningSays": "rdpl.sleep.morning",
  "sleepSaysIn": "chat"
}
```

| Chiave                | Obbligatoria | Valore                   | Predefinito | Cosa fa                                                                                                                                                                                                                                                                             |
| --------------------- | ------------ | ------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | no           | booleano                 | `true`      | `true`: dormire in un letto imposta il punto di spawn. `false` e dormire in un letto non sposta più un punto di spawn che il giocatore ha già; la schermata del letto riceve invece un pulsante Imposta spawn. Un giocatore senza un punto di spawn valido riceve comunque il letto |
| `bedSpawnByDay`       | no           | booleano                 | `false`     | `true` e usare un letto di giorno imposta lì il punto di spawn, a meno che il giocatore non si accovacci. `false`: un letto usato di giorno non imposta lì alcun punto di spawn. Letto solo quando `bedSetsSpawn` è `false`                                                         |
| `sleepShare`          | no           | intero da 0 a 100        | `100`       | Percentuale dei giocatori conteggiati che devono dormire per saltare la notte; `0` significa che basta un dormiente                                                                                                                                                                 |
| `sleepLeavesOutBelow` | no           | intero (Y)               | nessuno     | I giocatori svegli che stanno sotto questa Y non vengono conteggiati                                                                                                                                                                                                                |
| `sleepSays`           | no           | chiave di lingua o testo | nessuno     | Riga per i giocatori di quella dimensione quando qualcuno si addormenta                                                                                                                                                                                                             |
| `wakeSays`            | no           | chiave di lingua o testo | nessuno     | Riga quando qualcuno si alza dal letto mentre è ancora notte                                                                                                                                                                                                                        |
| `morningSays`         | no           | chiave di lingua o testo | nessuno     | Riga quando dormire salta la notte                                                                                                                                                                                                                                                  |
| `sleepSaysIn`         | no           | `chat` o `bar`           | `chat`      | Dove appaiono le tre righe: in chat o nella barra delle azioni                                                                                                                                                                                                                      |

Le righe prendono `%1$s` il nome del giocatore, `%2$s` i giocatori addormentati, `%3$s` i giocatori conteggiati e `%4$s` i giocatori lasciati fuori; la riga del mattino nomina uno degli ultimi giocatori addormentati. Un valore è una delle chiavi pronte di RDPL (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), una chiave del file di lingua del pack o testo semplice, mostrato così come è scritto.

Con `bedSetsSpawn` impostato a `false`, la schermata del letto mostra il pulsante Imposta spawn quando il letto non è il punto di spawn del giocatore, una riga blu quando lo è, una riga rossa quando il giocatore non ha ancora un punto di spawn e questo letto lo diventa, e una riga verde una volta che il pulsante lo ha spostato. Un punto di spawn impostato con `/spawnpoint` conta come uno che il giocatore ha. Con `bedSpawnByDay`, la riga propria di vanilla dice che il punto di spawn è stato impostato. Un giocatore senza RDPL sul client non riceve il pulsante, e il punto di spawn resta dov'era.

`sleepShare` imposta la regola di gioco `playersSleepingPercentage` in ogni dimensione all'avvio del server; una dimensione il cui file `gamerules` proprio cita quella regola conserva il suo valore, e il `/gamerule` di un operatore viene ripristinato al riavvio successivo finché la chiave è impostata. `sleepLeavesOutBelow` è il conteggio proprio di RDPL, quindi il conteggio dei giocatori addormentati nella barra delle azioni di vanilla continua a mostrare i numeri di vanilla.

Un `rules.sleep` impostato a `false` in un ambiente impedisce a una dimensione di dormire del tutto ([Ambienti](06-the-world-1.md#ambienti)).

## Drop dei blocchi

*crafting, bottino e scambi*

`<namespace>/block_drops/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

La loot table di un blocco decide cosa lascia cadere, ma fornirne una sostituisce l'intera tabella, e una loot table non può dare esperienza. Una regola qui indica un blocco e ciò che la sua rottura lascia cadere in aggiunta ai drop usuali, o al loro posto, esperienza compresa, e lascia stare la tabella del blocco.

```json
{
  "block": "minecraft:stone",
  "replace": false,
  "advancement": "mypack:deep_miner",
  "luckAtLeast": 1,
  "drops": [
    { "item": "minecraft:diamond", "count": "1-2", "chance": 0.05, "fortune": 1, "silkTouch": "never" },
    { "item": "minecraft:emerald", "silkTouch": "only" },
    { "experience": "2-4", "chance": 0.5 }
  ]
}
```

`<namespace>/block_drops/*.json`

```json
{
  "block": "minecraft:wheat",
  "properties": { "age": "7" },
  "drops": [
    { "item": "minecraft:gold_nugget", "chance": 0.1 }
  ]
}
```

Una regola può eseguire uno script al posto dei suoi drop, o accanto ad essi. Questa esegue un file di script con un argomento e un include condiviso, e non fa cadere nulla di suo:

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Chiave                                                                                                  | Obbligatorio       | Valore                                         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ------------------ | ---------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                                                                                 | sì                 | id del blocco                                  |             | Il blocco che la regola osserva                                                                                                                                                                                                                                         |
| `properties`                                                                                            | no                 | oggetto JSON da proprietà a valore             | nessuno     | Solo gli stati con questi valori, come `{ "axis": "x" }` su un tronco; senza, ogni stato. Un `meta` di 1.12.2 non viene letto                                                                                                                                           |
| `replace`                                                                                               | no                 | booleano                                       | `false`     | `true`: i drop usuali vengono scartati prima di estrarre questi. `false`: restano accanto a questi                                                                                                                                                                      |
| `advancement`                                                                                           | no                 | `namespace:path`                               | nessuno     | La regola vale solo per un giocatore che ha quel progresso, così lo stesso blocco può lasciare una cosa prima e un'altra dopo                                                                                                                                           |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no                 | come in un blocco di ricetta                   | nessuno     | Lo stato che il giocatore che rompe il blocco deve avere, verificato come per un blocco di ricetta. Una rottura senza giocatore non lo soddisfa mai                                                                                                                     |
| `luckAtLeast`, `luckAtMost`                                                                             | no                 | decimale                                       | nessuno     | L'attributo Fortuna del giocatore deve essere almeno, o al massimo, questo valore. Una rottura senza giocatore non ne soddisfa mai una                                                                                                                                  |
| `once`                                                                                                  | no                 | oggetto                                        | nessuno     | Fa valere la regola una sola volta per ogni giocatore. `per` deve essere `player` e `grant` l'id di un progresso. La regola vale per un giocatore che non ha ancora quel progresso, e il progresso gli viene concesso non appena la regola è stata eseguita. Vedi sotto |
| `runs`                                                                                                  | no                 | id di funzione                                 | nessuno     | Una funzione eseguita ogni volta che la regola vale, come il giocatore che ha rotto il blocco, o sul blocco quando nessun giocatore l'ha rotto. Una funzione che nessun pack fornisce viene registrata nel log                                                          |
| `where`                                                                                                 | no                 | oggetto                                        | nessuno     | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificati sul blocco. Se assente, vale ovunque                                                                                                                                                       |
| `when`                                                                                                  | no                 | oggetto                                        | nessuno     | Giudica la rottura con le stesse chiavi del `when` di una carta. Se assente, non c'è alcun controllo                                                                                                                                                                    |
| `script`                                                                                                | no                 | testo                                          | nessuno     | Testo dello script inline al posto di `scriptFile`, mai entrambi. Vede `pos`, la posizione del blocco, con accanto `drops` e `state`. Restituire `"cancel"` annulla i drop                                                                                              |
| `scriptFile`                                                                                            | no                 | `scripts/<name>.js`                            | nessuno     | Un file di script eseguito allo stesso modo di `script`, al suo posto                                                                                                                                                                                                   |
| `args`                                                                                                  | no                 | oggetto                                        | nessuno     | I valori che lo script legge come `args`. Un valore che non è un oggetto viene registrato nel log e ignorato                                                                                                                                                            |
| `include`                                                                                               | no                 | `scripts/<name>.js` oppure un elenco di questi | nessuno     | File di script che vengono eseguiti per primi, nello stesso ambito dello script                                                                                                                                                                                         |
| `drops`                                                                                                 | no, con uno script | elenco di drop                                 |             | Ciascuno estratto per conto suo quando il blocco viene rotto                                                                                                                                                                                                            |

Ogni drop:

| Chiave       | Obbligatorio                | Valore                     | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | --------------------------- | -------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`       | sì, tranne con `experience` | id dell'oggetto            |             | Cosa cade                                                                                                                                                                                                                                                                                                                                                          |
| `experience` | no                          | numero o `low-high`        |             | Al posto di un oggetto, quella quantità di esperienza sotto forma di sfere, estratta in modo uniforme nell'intervallo. `chance` e `silkTouch` valgono come per un oggetto                                                                                                                                                                                          |
| `count`      | no                          | numero o `low-high`        | `1`         | Quanti, estratti in modo uniforme nell'intervallo                                                                                                                                                                                                                                                                                                                  |
| `chance`     | no                          | decimale                   | `1.0`       | La probabilità che il drop avvenga, `0.05` essendo una rottura su venti                                                                                                                                                                                                                                                                                            |
| `fortune`    | no                          | intero                     | `0`         | Fino a tanti in più per livello di Fortuna sullo strumento                                                                                                                                                                                                                                                                                                         |
| `silkTouch`  | no                          | `either`, `only` o `never` | `either`    | Se il drop richiede un raccolto con Tocco di velluto, lo rifiuta, o gli è indifferente. Conta come raccolto con Tocco di velluto quando un giocatore, con uno strumento con Tocco di velluto, rompe un blocco che 1.12.2 considerava raccoglibile così: un blocco pieno senza entità blocco, oppure pannelli di vetro, sbarre di ferro, ragnatele e bauli di Ender |

Le regole vedono ogni rottura che lascia il bottino del blocco, come in 1.12.2: quella di un giocatore, ed esplosioni, pistoni, acqua che scorre, mob e un mob di un pack che scava nel blocco, che estraggono ogni regola senza `advancement`. Dove un'esplosione riduce i drop del blocco, ogni oggetto estratto sopravvive con la stessa probabilità; l'esperienza non viene ridotta. Più regole per lo stesso blocco si applicano tutte, e un `replace` su una qualsiasi cancella prima i drop usuali.

Un `when` accetta anche un membro `script`. Una regola con uno script e nessun drop è valida. Lo script viene eseguito dopo la funzione `runs`, e uno script che restituisce `"cancel"` annulla i drop di quella rottura. L'intero contratto degli script è descritto in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

**Un tag in `block`.** `block` può anche essere un tag di blocchi scritto con `#`, come `"#minecraft:logs"`, e una regola su un tag accetta un oggetto `properties` facoltativo che la limita ai blocchi con quei valori di stato, come fa una regola su un solo blocco. Un id di tag non valido viene registrato e il file ignorato. I membri vengono calcolati la prima volta che la regola serve, e di nuovo dopo un ricaricamento.

**Una volta per giocatore.** `once` consegna una ricompensa una sola volta a ciascun giocatore, usando un progresso per ricordare chi l'ha già avuta. `per` (che deve essere `player`) e `grant` sono obbligatori, e il file viene ignorato con una riga nel log se manca uno dei due o se `once` non è un oggetto. La regola conta solo per un vero giocatore su un server, mai per un'esplosione, una macchina o un giocatore finto, e solo finché quel giocatore non ha il progresso `grant`. Dopo che la regola ha fatto cadere i suoi oggetti ed eseguito la sua funzione, al giocatore viene concesso il progresso, così la rottura successiva non fa nulla. Se nessun pack fornisce il progresso, il log dice che la regola viene saltata, e non si applica mai. `once` si può combinare con `advancement`, che deve valere anch'esso.

```json
{
  "block": "minecraft:dirt",
  "replace": true,
  "once": { "per": "player", "grant": "mypack:first_dirt" },
  "runs": "mypack:first_dirt",
  "drops": [ { "item": "minecraft:diamond" } ]
}
```

## Raccolta con clic destro

*crafting, bottino e scambi*

`<namespace>/harvests/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Un clic destro su una coltura matura normalmente non fa nulla. Un file qui fa raccogliere le colture indicate quando un giocatore ci fa clic destro a maturazione: la coltura lascia i suoi drop abituali e viene ripiantata sul posto a età 0, così un clic fa il lavoro di romperla e piantare un seme. Senza file non cambia nulla, e un pack che vuole lasciare la scelta al giocatore mette una voce `config:` in `requires`, come descritto in Opzioni dei pack.

```json
{
  "requires": ["config:enableRightClickHarvest"],
  "crops": ["minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots", "minecraft:nether_wart"],
  "replant": true
}
```

`<namespace>/harvests/*.json`

```json
{
  "crops": ["minecraft:beetroots", "minecraft:nether_wart"],
  "age": 3,
  "replant": true
}
```

| Chiave                                                                                                  | Obbligatorio | Valore                       | Predefinito                            | Cosa fa                                                                                                                                          |
| ------------------------------------------------------------------------------------------------------- | ------------ | ---------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `crops`                                                                                                 | sì           | elenco di id di blocchi      |                                        | I blocchi di coltura che si raccolgono con il clic destro, vanilla o di un pack. Un blocco che nulla registra viene saltato con una riga nel log |
| `age`                                                                                                   | no           | int                          | il massimo `age` che il blocco ammette | L'età da cui una coltura conta come matura, per tutte le colture del file                                                                        |
| `replant`                                                                                               | no           | boolean                      | `true`                                 | `true`: la coltura torna a età 0 dov'è. `false`: viene rimossa una volta usciti i suoi drop                                                      |
| `requires`                                                                                              | no           | elenco di stringhe           | nessuno                                | Id di mod, namespace di pack od opzioni `config:` che devono essere presenti, come in ogni definizione                                           |
| `advancement`                                                                                           | no           | testo                        | nessuno                                | Un progresso che il giocatore deve avere perché questo file funzioni per lui. Senza, il file vale per tutti                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no           | come in un blocco di ricetta | nessuno                                | Lo stato che il giocatore deve avere perché questo file funzioni per lui, verificato come per un blocco di ricetta                               |

Si può indicare qualsiasi blocco con una proprietà intera `age`. Una coltura non matura, un giocatore accovacciato e uno spettatore restano al solito clic destro. I drop sono quelli che darebbe la rottura della coltura, con la Fortuna dello strumento in mano e tutte le regole di Drop dei blocchi, e la ripiantatura ne toglie un seme della coltura se ne contengono uno. Il compito `harvestFarmland` di un abitante è a parte e invariato.

## Estrazione di filoni

*crafting, bottino e scambi*

`<namespace>/veins/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Rompere un minerale con un piccone normalmente rompe solo quel blocco. Un file qui indica un gruppo di blocchi e gli strumenti che lo estraggono in un colpo solo: quando un giocatore in sopravvivenza rompe un blocco del gruppo con uno di questi strumenti nella mano principale, si rompono anche i blocchi dello stesso tipo che lo toccano, prima i più vicini, fino a un limite. Senza file non cambia nulla, e un pack che vuole lasciare la scelta al giocatore mette una voce `config:` in `requires`, come descritto in Opzioni dei pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| Chiave                                                                                                  | Obbligatorio | Valore                                                                                                         | Predefinito | Cosa fa                                                                                                                                                        |
| ------------------------------------------------------------------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | sì           | elenco di id di blocchi, con `meta` (1.12.2) o `properties` (1.20.1 e successive) come in un gruppo di durezza |             | Il gruppo. Solo i blocchi di uno stesso tipo formano un filone, mai due blocchi diversi del gruppo                                                             |
| `tools`                                                                                                 | sì           | elenco di id di oggetti, `modid:item:meta` in 1.12.2                                                           |             | Tenuto nella mano principale quando si rompe il primo blocco. Un oggetto che non esiste viene saltato con una riga nel log                                     |
| `limit`                                                                                                 | no           | int, da 1 a 256                                                                                                | `16`        | Numero massimo di blocchi rotti oltre al primo                                                                                                                 |
| `hunger`                                                                                                | no           | float, 0 o più                                                                                                 | `0.1`       | Punti di fame per ogni blocco in più. 1 punto vale 4 di esaurimento. Il primo blocco costa la quantità abituale di vanilla                                     |
| `advancement`                                                                                           | no           | testo                                                                                                          | nessuno     | Un progresso che il giocatore deve avere perché il gruppo valga per lui. Senza, vale per tutti                                                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no           | come in un blocco di ricetta                                                                                   | nessuno     | Lo stato che il giocatore deve avere perché questo gruppo funzioni per lui, verificato come per un blocco di ricetta. Un giocatore finto non estrae mai filoni |
| `requires`                                                                                              | no           | elenco di stringhe                                                                                             | nessuno     | Id di mod, namespace di pack od opzioni `config:` che devono essere presenti, come in ogni definizione                                                         |

Toccarsi significa condividere una faccia, uno spigolo o un angolo, quindi un blocco ha 26 vicini. Solo in sopravvivenza: i giocatori in creativa e gli spettatori rompono un solo blocco come sempre. Si ferma quando lo strumento si rompe o la barra del cibo del giocatore arriva a 0. Ogni blocco in più lascia i suoi drop abituali, con la Fortuna dello strumento in mano e tutte le regole di Drop dei blocchi, e consuma lo strumento di un uso. Non agisce su un blocco che un gruppo di durezza mantiene. Sono dati di pack solo lato server e non serve nulla sul client. Un file senza blocchi o strumenti validi viene ignorato con una riga di errore.

## Colonne che cadono

*crafting, bottino e scambi*

`<namespace>/columns/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Quando un giocatore rompe un blocco, la serie di blocchi che cadono elencati subito sopra di esso si rompe anch'essa, fino a un limite. Ogni blocco lancia il proprio evento di rottura, quindi le protezioni possono fermarlo, e la colonna non consuma lo strumento né usa Fortuna, Tocco di seta, fusione o fame, qualunque cosa sia in mano.

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand"}, "minecraft:red_sand"],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1}
}
```

| Chiave                                                                                                  | Obbligatorio | Valore                                                                                                         | Predefinito | Cosa fa                                                                                                                                                                             |
| ------------------------------------------------------------------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | no           | elenco di stringhe                                                                                             | nessuno     | Id di mod che devono essere caricati, come altrove.                                                                                                                                 |
| `blocks`                                                                                                | sì           | elenco di id di blocchi, con `meta` (1.12.2) o `properties` (1.20.1 e successive) come in un gruppo di durezza |             | Corrispondenze di blocchi, nella stessa forma di `blocks` dell'estrazione di filoni.                                                                                                |
| `limit`                                                                                                 | no           | int, da 1 a 256                                                                                                | `256`       | Numero massimo di blocchi rimossi sopra quello rotto.                                                                                                                               |
| `includeSelf`                                                                                           | no           | bool                                                                                                           | `false`     | Con `true`, rompere un blocco elencato rimuove anche i blocchi elencati sopra di esso. Con `false` ne rimuove solo il blocco rotto.                                                 |
| `unlessSneaking`                                                                                        | no           | bool                                                                                                           | `false`     | Con `true`, un giocatore accovacciato rompe solo quel blocco. Con `false` accovacciarsi non cambia nulla.                                                                           |
| `dropRules`                                                                                             | no           | bool                                                                                                           | `false`     | Con `true`, i drop di ogni blocco della colonna passano per tutte le regole sotto Drop dei blocchi, come fa un raccolto. Con `false` quelle regole non vedono i drop delle colonne. |
| `alternate`                                                                                             | no           | oggetto con `item` e `chance` (da 0 a 1)                                                                       | nessuno     | Ogni blocco della colonna fa cadere `item` con un tiro riuscito, o il proprio oggetto blocco in caso di fallimento. Senza, ogni blocco dà i drop normali con Fortuna 0.             |
| `advancement`                                                                                           | no           | testo                                                                                                          | nessuno     | Un progresso che il giocatore deve avere perché questo file funzioni per lui. Senza, il file vale per tutti.                                                                        |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no           | come in un blocco di ricetta                                                                                   | nessuno     | Lo stato che il giocatore deve avere perché questo file funzioni per lui, verificato come per un blocco di ricetta.                                                                 |

I giocatori finti non la attivano mai e i giocatori in creativa non ricevono drop. I file si sommano; viene usato il primo file i cui blocchi contengono il blocco sopra quello rotto. Al caricamento il log scrive `Loaded N falling column group(s)`, e un file che nomina un blocco non registrato o un `alternate` errato scrive un errore.

## Decadimento delle foglie

*crafting, bottino e scambi*

`<namespace>/leaf_decay/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, ogni file contiene una regola e più file si sommano. Un primo file richiede un riavvio, perché i punti di aggancio del decadimento vengono registrati all'avvio solo se esiste un file a quel punto.

Quando cambia un blocco vicino a foglie, ogni foglia raggiunta dall'aggiornamento che vanilla lascerebbe decadere viene programmata per un tick di decadimento dopo un ritardo casuale tra `minTicks` e `maxTicks`, invece di aspettare i tick casuali di vanilla. Poi è il decadimento di vanilla a decidere se ogni foglia cade davvero: le foglie ancora collegate a un tronco restano, e quelle piazzate da un giocatore non vengono mai toccate.

```json
{
  "blocks": ["minecraft:oak_leaves", {"block": "minecraft:birch_leaves"}],
  "tag": ["minecraft:leaves"],
  "except": {"blocks": ["minecraft:azalea_leaves"]},
  "dimensions": ["minecraft:overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Chiave       | Obbligatorio | Valore                                                                                                            | Predefinito     | Cosa fa                                                                                                                                      |
| ------------ | ------------ | ----------------------------------------------------------------------------------------------------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no           | elenco di stringhe                                                                                                | nessuno         | Id di mod che devono essere caricati, come altrove.                                                                                          |
| `blocks`     | uno dei tre  | elenco di id di blocchi, o oggetti con `block` e una mappa facoltativa `properties` di nomi di stato con i valori | nessuno         | Blocchi di foglie coperti dalla regola.                                                                                                      |
| `tag`        | uno dei tre  | elenco di id di tag di blocchi                                                                                    | nessuno         | Tag di blocchi i cui blocchi sono coperti dalla regola, come `minecraft:leaves`.                                                             |
| `all`        | uno dei tre  | bool                                                                                                              | `false`         | Con `true`, ogni blocco di foglie che vanilla lascia decadere è coperto. Con `false` decidono le altre due chiavi quali foglie sono coperte. |
| `except`     | no           | oggetto con `blocks` e `tag`                                                                                      | nessuno         | Foglie che la regola non copre anche se le chiavi qui sopra le nominano, nelle stesse forme.                                                 |
| `dimensions` | no           | elenco di id di dimensioni, come `minecraft:overworld` o `minecraft:the_nether`                                   | ogni dimensione | Le dimensioni in cui la regola vale. Nomi e numeri non corrispondono.                                                                        |
| `minTicks`   | no           | int, da 1 a 1200                                                                                                  | `10`            | Ritardo minimo prima del tick di decadimento di una foglia.                                                                                  |
| `maxTicks`   | no           | int, da 1 a 1200                                                                                                  | `60`            | Ritardo massimo. Non può essere inferiore a `minTicks`.                                                                                      |

Una regola richiede almeno una tra `blocks`, `tag` e `all`; un file che non ne ha nessuna viene ignorato con una riga di errore, come quello in cui `maxTicks` è inferiore a `minTicks`. La prima regola, nell'ordine dei file, che copre la foglia e la dimensione e non la esclude stabilisce il ritardo. Sono coperte solo le foglie che vanilla lascia decadere. Le foglie di Dynamic Trees non vengono mai toccate, nemmeno se un file le elenca. Sono dati del pack lato server e non richiedono nulla sul client; senza file non c'è lavoro in più e le foglie si comportano come oggi. Un caricamento scrive `Loaded N leaf decay rule(s)` nel log, e un file che non nomina alcun blocco registrato né alcun tag scrive `Leaf decay <key> names no registered blocks, ignoring it`.

## Regole di crescita degli alberi

*crafting, bottino e scambi*

`<namespace>/tree_growth/*.json`

Una regola dà alberi in crescita agli arboscelli che non sono tuoi: quelli vanilla o di un altro mod. Ha le stesse chiavi di crescita del blocco `sapling` in [Arboscelli](03-blocks-and-items-1.md#arboscelli), e non registra nulla. Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

```json
{
  "saplings": ["minecraft:oak_sapling", {"block": "minecraft:birch_sapling"}, "#minecraft:saplings"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:birch_sapling", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Chiave                                      | Obbligatorio | Valore                     | Predefinito                               | Cosa fa                                                                                                                                                                                                                                                                                  |
| ------------------------------------------- | ------------ | -------------------------- | ----------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`                                  | sì           | un bersaglio o un elenco   |                                           | Gli stati dell'arboscello che la regola prende. Un bersaglio è `"minecraft:oak_sapling"`, `{"block": "minecraft:birch_sapling"}`, oppure un tag di blocco `"#minecraft:saplings"`. Quando due regole corrispondono allo stesso stato, vince la prima caricata e l'altra scrive un avviso |
| `chance`                                    | no           | numero da `0` a `1`        | nessuno: decide il random tick del blocco | Probabilità che un random tick o un tick di crescita conti, `0.2` per uno su cinque. Se è data, RDPL decide il random tick dell'arboscello al posto del blocco                                                                                                                           |
| `light`                                     | no           | intero, come in Arboscelli | nessuno: decide il random tick del blocco | Se è data, RDPL decide il random tick dell'arboscello al posto del blocco                                                                                                                                                                                                                |
| ogni altra chiave di crescita in Arboscelli | no           | come in Arboscelli         | come in Arboscelli                        | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` e `waterRange` funzionano qui allo stesso modo                                                                          |

Senza `trees` una regola cambia solo ciò che cambiano le sue altre chiavi. Una regola senza chiavi oltre a `saplings` scrive un avviso e non fa nulla.

Una regola non legge mai `stages`, `soil`, `log`, `leaves`, `height`, `structure` o `structures`: decidono la fase propria del blocco, il suo test di sopravvivenza e il suo albero. Una regola che nomina un tuo blocco `sapling` RDPL viene saltata con un avviso, perché il JSON di quel blocco è la sua regola. Un blocco abbinato che non può ricevere farina d'ossa e non riceve random tick viene saltato con un avviso, perché RDPL non ha modo di avviarlo.

Gli arboscelli di Dynamic Trees restano sempre a Dynamic Trees. Una regola che ne nomina uno viene saltata e il log lo dice.

La crescita per probabilità e per random tick richiede randomTickSpeed sopra 0; a 0 non cresce nulla di quel tipo. Un arboscello piazzato dalla worldgen o da una struttura sotto una regola `time` parte solo da un random tick, quindi con randomTickSpeed 0 aspetta, mentre un arboscello piazzato da un giocatore cresce.

## Diffusione dei fiori

*crafting, bottino e scambi*

`<namespace>/flower_spreads/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

La farina d'ossa sull'erba fa crescere erba alta e i fiori propri del bioma. Un file qui aggiunge intorno al blocco fiori a tua scelta, da qualsiasi mod, che a usare la farina d'ossa sia un giocatore o un dispenser. La crescita vanilla continua a funzionare, quindi questi fiori si aggiungono a quella. Senza file non cambia nulla; un pack che vuole che la scelta sia del giocatore mette una voce `config:` in `requires`, come descritto in Opzioni del pack.

```json
{
  "on": ["minecraft:grass_block"],
  "flowers": ["minecraft:blue_orchid", {"block": "minecraft:dandelion"}],
  "tag": ["minecraft:small_flowers"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Chiave     | Obbligatorio | Valore                                                                                                         | Predefinito                                                               | Cosa fa                                                                                                                                                                                                             |
| ---------- | ------------ | -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no           | elenco di stringhe                                                                                             | nessuno                                                                   | Id di mod che devono essere caricati, o opzioni `config:`, come altrove.                                                                                                                                            |
| `on`       | no           | elenco di id di blocchi, con `meta` (1.12.2) o `properties` (1.20.1 e successive) come in un gruppo di durezza | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 e successive) | Blocchi su cui si usa la farina d'ossa. Va bene qualsiasi blocco che la farina d'ossa può far crescere, come una coltura.                                                                                           |
| `flowers`  | no           | elenco di id di blocchi, con `meta` o `properties`                                                             | nessuno                                                                   | Fiori da piazzare. Un blocco senza `meta` o `properties` piazza uno qualsiasi dei suoi stati.                                                                                                                       |
| `oreDict`  | no           | elenco di nomi di minerale (solo 1.12.2)                                                                       | nessuno                                                                   | Ogni blocco registrato con questi nomi di minerale si aggiunge ai fiori.                                                                                                                                            |
| `tag`      | no           | elenco di tag di blocchi (1.20.1 e successive)                                                                 | nessuno                                                                   | Ogni blocco in questi tag si aggiunge ai fiori.                                                                                                                                                                     |
| `everyMod` | no           | bool                                                                                                           | `false`                                                                   | Con `true` si aggiunge ogni fiore di ogni mod: su 1.12.2 ogni blocco fiore, su 1.20.1 e successive il tag `minecraft:small_flowers` senza la rosa avvizzita. Con `false` contano solo i fiori nominati nell'elenco. |
| `radius`   | no           | int, da 1 a 8                                                                                                  | `3`                                                                       | Distanza massima dal blocco, in cerchio, a cui possono arrivare i fiori.                                                                                                                                            |
| `count`    | no           | int, da 1 a 64                                                                                                 | `4`                                                                       | Numero massimo di fiori piazzati per ogni uso di farina d'ossa.                                                                                                                                                     |

Un fiore va solo nell'aria, un blocco sopra il livello del suolo del blocco usato o un blocco più su o più giù, e solo dove quel fiore potrebbe restare, mai nel blocco appena sopra quello usato. La lista dei fiori viene letta a ogni uso, quindi contano anche i tag e i nomi di minerale che altri mod riempiono più tardi. I file si sommano; viene usato il primo file il cui `on` contiene il blocco. Un file richiede almeno uno tra `flowers`, `oreDict`, `tag` o `everyMod`. Al caricamento il log scrive `Loaded N flower spread rule(s)`, e un file senza blocco `on` registrato o senza fonte di fiori scrive un errore nel log e viene ignorato. Su 1.20.1 e successive, un file che usa `oreDict` scrive un avviso per usare `tag`. È un dato del server e non richiede nulla sul client.

## Trasporto

*crafting, bottino e scambi*

`<namespace>/carries/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Un giocatore che si accovaccia e fa clic destro con la mano principale vuota raccoglie un blocco o un mob dell'elenco, e accovacciato un clic destro su un blocco lo rimette sulla faccia cliccata. Un blocco trasportato mantiene i dati della sua entità blocco e un mob trasportato tutti i dati della sua entità. Chi trasporta si muove a metà velocità, una riga della barra delle azioni dice cosa porta, e ciò che porta resta nei dati del giocatore dopo la morte e la riconnessione.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "properties": { "facing": "north" } }],
  "mobs": ["minecraft:cow", "minecraft:sheep"]
}
```

| Chiave                                                                                                  | Obbligatorio | Valore                                             | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ------------ | -------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | no           | elenco di id di blocco o oggetti di corrispondenza | nessuno     | I blocchi che si possono portare, vanilla o da un pack. Ogni voce si scrive come una voce `blocks` di Estrazione di filoni: un id oppure un oggetto con `block` e `properties`. Un blocco che nulla registra viene saltato con una riga nel log                                                         |
| `mobs`                                                                                                  | no           | elenco di id di entità                             | nessuno     | I mob che si possono trasportare, per id di entità, vanilla o da un pack. Un id che nulla registra viene saltato con una riga di log                                                                                                                                                                    |
| `onDeath`                                                                                               | no           | `keep`, `drop`, `release`                          | `keep`      | Cosa succede a un portato quando chi lo porta muore. `keep`: resta nei dati del giocatore. `drop`: un blocco cade come oggetto, un mob viene lasciato andare. `release`: un blocco viene posato dove il giocatore è morto, o cade come oggetto se quel punto è occupato, e un mob viene lasciato andare |
| `includeVariants`                                                                                       | no           | booleano                                           | `false`     | `true`: i mob elencati in questo file coprono anche le varianti di entità basate su di loro. `false`: si portano solo gli id esatti                                                                                                                                                                     |
| `requires`                                                                                              | no           | elenco di stringhe                                 | nessuno     | Id di mod, namespace di pack od opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                  |
| `advancement`                                                                                           | no           | testo                                              | nessuno     | Un progresso che il giocatore deve avere per raccogliere ciò che elenca questo file. Senza, il file vale per tutti                                                                                                                                                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no           | come in un blocco di ricetta                       | nessuno     | Lo stato che il giocatore deve avere per raccogliere ciò che elenca questo file, verificato come per un blocco di ricetta. Un giocatore che non lo ha riceve la solita riga di rifiuto                                                                                                                  |

Solo id, niente tag. Le strutture da due blocchi, come porte, piante alte e letti, non si possono trasportare, né i blocchi protetti o con durezza inferiore a 0. I passeggeri di un mob scendono quando viene raccolto, il guinzaglio non ha un trattamento a parte e sul portatore non viene disegnato nulla. I dati trasportati non passano dal data fixer negli aggiornamenti del gioco, e un carico il cui blocco o mob non si risolve più viene cancellato con una riga di errore nel log. Un mob di un pack accovacciato con interfaccia di deposito viene raccolto invece di aprirla.

## Porte accoppiate

*crafting, bottino e scambi*

`<namespace>/paired_doors/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Una porta che sta accanto a un'altra, con i cardini specchiati, si muove con essa. Quando un giocatore ne usa una, un segnale di redstone la cambia, o un mob la apre o la chiude, il suo compagno si apre o si chiude allo stesso modo, così una porta doppia si comporta come una porta sola. Senza file non cambia nulla; un pack che vuole che l'accoppiamento sia una scelta del giocatore mette una voce `config:` in `requires`, come descritto sotto Opzioni del pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:oak_door", {"block": "mypack:gate_door"}],
  "tag": ["minecraft:wooden_doors"],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Chiave           | Obbligatorio | Valore                                       | Predefinito | Cosa fa                                                                                                                                                                                                                                                                         |
| ---------------- | ------------ | -------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | no           | elenco di stringhe                           | nessuno     | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti, come altrove.                                                                                                                                                                                      |
| `blocks`         | no           | elenco di id di blocco o oggetti con `block` | nessuno     | Le porte che questa regola copre. Scrivi solo id: lo stato di blocco di una porta contiene orientamento, cardine e stato aperto, non il tipo, quindi non isola una porta. Una regola richiede `blocks`, `tag` o `all`, altrimenti registra una riga di errore e viene ignorata. |
| `tag`            | no           | elenco di id di tag di blocco                | nessuno     | Tag di blocchi le cui porte sono coperte da questa regola. Un tag che non è un id di tag valido registra una riga di errore ed è lasciato fuori.                                                                                                                                |
| `all`            | no           | booleano                                     | `false`     | Con `true`, conta ogni porta di ogni mod, senza elenco. Con `false` contano solo le porte nominate nell'elenco.                                                                                                                                                                 |
| `unlessSneaking` | no           | booleano                                     | `true`      | Con `true`, un giocatore accovacciato sposta solo la porta che ha usato. Con `false` accovacciarsi non cambia nulla.                                                                                                                                                            |
| `mobs`           | no           | booleano                                     | `false`     | Con `true`, una porta cambiata da un mob, da un comando o da codice di un altro mod sposta anche il suo compagno. Con `false` il comportamento è quello attuale, quindi una porta così si sposta da sola.                                                                       |

Due porte si accoppiano quando il compagno sta direttamente accanto alla porta, ha il cardine specchiato e lo stesso orientamento, è coperto dalla stessa regola, era nello stesso stato aperto della porta prima della modifica e si può aprire a mano nello stesso modo. Una porta che non si può aprire a mano, come la porta di ferro, si accoppia solo con un'altra porta di quel tipo e segue redstone e mob, ma un clic a mano non ne muove mai una. Un segnale di redstone su una delle due muove entrambe, e un compagno che la redstone tiene alimentato non viene mai chiuso dalla coppia. Tutto ciò che non è un clic del giocatore né redstone conta come modifica da mob, e il compagno la segue solo se `mobs` è vero. Un clic sposta il compagno solo se il giocatore può usare entrambe le porte secondo le regole dei claim, e una modifica da redstone o da mob solo se entrambe le porte hanno lo stesso proprietario di claim. I giocatori finti non muovono mai una coppia, e botole e cancelli non sono inclusi. Un caricamento registra `Loaded N paired door rule(s)`, e un file che non nomina alcun blocco registrato né alcun tag valido registra una riga di errore ed è ignorato.

## Conversioni a pistone

*crafting, bottino e scambi*

`<namespace>/piston_conversions/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

Trasforma un blocco in un altro quando un pistone lo spinge: il blocco si sposta di un passo e arriva come il nuovo blocco. Una voce può anche trasformare un oggetto caduto in un altro quando un blocco spinto si sposta nel suo spazio. Un file contiene un oggetto o un elenco di oggetti, ciascuno con una chiave `block` o `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]", "maxPerPush": 1 },
  { "item": "minecraft:sugar_cane", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Chiave                                    | Valore                                             | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | -------------------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id di blocco, o oggetto con `block` e `properties` | nessuno     | Il blocco che una spinta converte. Un id copre ogni stato di quel blocco; un oggetto con `properties` copre solo gli stati con quei valori. Un blocco sconosciuto registra una riga e salta la voce. Un id 1.12.2 `namespace:name:meta` registra un avviso e copre ogni stato del blocco. Indica `block` o `item`, mai entrambi. |
| `item`                                    | id oggetto                                         | nessuno     | L'oggetto lasciato cadere che una spinta converte, come `namespace:name`, con NBT tra parentesi graffe dopo di esso se serve.                                                                                                                                                                                                    |
| `becomes`                                 | id di blocco o oggetto                             | nessuno     | Obbligatorio. Per un `block`, in cosa diventa, con `[proprietà=valore,...]` se serve; le proprietà non nominate mantengono i valori predefiniti del blocco. Per un `item`, un oggetto con le chiavi `item` e `count` di [Conversioni da esplosione](#conversioni-da-esplosione).                                                 |
| `minHarvestLevel`                         | numero                                             | nessuno     | Solo voci `block`. Il blocco spinto deve richiedere almeno questo livello di raccolta.                                                                                                                                                                                                                                           |
| `maxPerPush`                              | numero                                             | `0`         | Il numero massimo di conversioni che questa voce fa in una spinta. `0` significa nessun limite.                                                                                                                                                                                                                                  |
| `when`                                    | oggetto                                            | nessuno     | Le chiavi di un [Quando](08-game-modes.md#quando) di una scheda, verificate dove atterra il blocco spinto.                                                                                                                                                                                                                       |
| `script`, `scriptFile`, `args`, `include` | come di consueto                                   | nessuno     | [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Un valore vero converte; `false` o un errore lasciano le cose come sono, e un errore registra una riga.                                                                                                                                      |
| `requires`                                | elenco di stringhe                                 | nessuno     | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti, come altrove.                                                                                                                                                                                                                                       |

Le voci `item` e le voci con `maxPerPush`, `when` o uno script girano solo sul server, quindi un client vede il vecchio blocco muoversi e quello nuovo quando atterra.

Solo una spinta converte: un pistone appiccicoso che tira indietro un blocco lo lascia com'è. Una regola con `properties` vince su una regola per l'intero blocco, e quando due voci nominano lo stesso blocco o stato, vince quella letta per ultima. Quando due voci nominano lo stesso oggetto, vince la prima letta. I blocchi che il pistone rompe invece di spostarli, come i fiori, non vengono convertiti, e un oggetto lasciato cadere si converte solo tramite una voce `item`. Il blocco mostra il suo nuovo aspetto mentre si sposta, e un mondo salvato a metà di una spinta conserva il nuovo blocco. Su un server i cui giocatori non hanno il pack, questi vedono muoversi il blocco vecchio e quello nuovo solo quando atterra. Ogni ricaricamento parte da zero regole, quindi togliere un file ferma la conversione. Un caricamento registra `Loaded N piston conversion(s)`, dove N conta ogni blocco intero e ogni singolo stato di blocco coperto dalle regole.

## Conversioni di oggetti nel mondo

*crafting, bottino e scambi*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

Il nome del file nel percorso lo identifica nel log e nient'altro lo legge, quindi più file si sommano.

Un oggetto caduto si trasforma in un altro oggetto, dopo essere rimasto per un po' in un fluido o non appena il fuoco lo danneggia. Ogni file contiene una conversione.

Un file `item_in_fluid`:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

Un file `item_in_fluid` con più ingressi:

```json
{
  "inputs": [
    { "item": "minecraft:sand", "count": 4 },
    { "item": "minecraft:bucket", "consume": false }
  ],
  "fluid": "lava",
  "fluidConsume": true,
  "ticks": 1,
  "becomes": { "block": "minecraft:glass" }
}
```

Un file `burn_conversions`:

```json
{ "item": "minecraft:oak_log", "becomes": { "item": "minecraft:charcoal" }, "ticks": 40, "requires": ["mypack"] }
```

| Chiave                                    | Tipo             | Predefinito | Cosa fa                                                                                                                                                                                                                                                                         |
| ----------------------------------------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | id oggetto       | nessuno     | L'oggetto lasciato cadere che si converte, come `namespace:name`, con NBT tra parentesi graffe dopo di esso se serve. Un oggetto sconosciuto registra una riga con il nome del file e l'id, e il file viene saltato. Obbligatorio, a meno che non sia indicato `inputs`.        |
| `inputs`                                  | elenco           | nessuno     | Solo `item_in_fluid`, al posto di `item`. Oggetti con `item`, `count` (`1`) e `consume` (`true`: gli oggetti vengono consumati; `false`: devono solo essere presenti). Tutti devono trovarsi nello stesso spazio di blocco.                                                     |
| `fluid`                                   | nome fluido      | nessuno     | Solo `item_in_fluid`, obbligatorio. Il fluido in cui deve stare l'oggetto: `water`, `lava`, il nome del fluido di un altro mod o l'id del suo blocco. Contano sia il fluido fermo sia quello che scorre. Un nome che non corrisponde a nessun fluido piazzabile salta il file.  |
| `fluidConsume`                            | booleano         | `false`     | Solo `item_in_fluid`. `true`: il blocco di fluido viene rimosso dalla conversione.                                                                                                                                                                                              |
| `ticks`                                   | numero           | `20` / `0`  | In `item_in_fluid`, quanti tick di gioco (20 al secondo) l'oggetto deve restare nel fluido; uscirne riparte il conteggio da zero. In `burn_conversions`, quanto a lungo l'oggetto deve subire danni da fuoco prima di convertirsi, `0` subito; nel frattempo non subisce danni. |
| `becomes`                                 | oggetto          | nessuno     | Obbligatorio. In cosa diventa l'oggetto, con le chiavi sotto.                                                                                                                                                                                                                   |
| `when`                                    | oggetto          | nessuno     | Le chiavi di un [Quando](08-game-modes.md#quando) di una scheda, verificate dove si trova l'oggetto.                                                                                                                                                                            |
| `script`, `scriptFile`, `args`, `include` | come di consueto | nessuno     | [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Lo script vede l'oggetto caduto come `entity`. Un valore vero converte; `false` o un errore lo lasciano com'è, e un errore registra una riga.                                               |
| `requires`                                | elenco           | nessuno     | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti, come altrove.                                                                                                                                                                                      |

| Chiave di `becomes` | Tipo       | Predefinito | Cosa fa                                                                                                                  |
| ------------------- | ---------- | ----------- | ------------------------------------------------------------------------------------------------------------------------ |
| `item`              | id oggetto | nessuno     | Il risultato, come `namespace:name`, con NBT dopo se serve, come `mod:sword{Tier:2}`. Facoltativo con `block` o `fluid`. |
| `count`             | numero     | `1`         | Quanti risultati dà ogni oggetto in ingresso, o ogni serie di `inputs`.                                                  |
| `block`             | id blocco  | nessuno     | Solo `item_in_fluid`. Il blocco che prende il posto del fluido. Non insieme a `fluid`.                                   |
| `fluid`             | fluido     | nessuno     | Solo `item_in_fluid`. Il fluido che prende il posto del fluido di partenza. Non insieme a `block`.                       |

Con `block`, `fluid` o `fluidConsume`, una conversione alla volta avviene e prende uno di ogni ingresso, o `count` di ogni ingresso in `inputs`.

Ogni oggetto di una pila lasciata cadere si converte: 16 sabbie con `count` 2 danno 32 palle d'argilla. Il risultato prende il posto dell'oggetto lasciato cadere, e ciò che non entra in una sola pila cade accanto come altre pile. Quando due file convertono lo stesso oggetto (nello stesso fluido), vince il primo letto.

Una conversione per fuoco scatta a ogni danno da fuoco: lava, un blocco di fuoco, un fluido in fiamme o un oggetto già in fiamme. Il risultato non brucia. Resta nella lava o nel fuoco illeso finché non viene raccolto o sparisce, e resta illeso dal fuoco anche dopo un salvataggio e un ricaricamento. Un oggetto che il fuoco non può ferire (uno resistente al fuoco, come l'equipaggiamento di netherite) non si converte mai per combustione, perché né la lava né un blocco di fuoco lo danneggiano.

La lava distrugge un oggetto in un paio di tick, quindi un file `item_in_fluid` per `lava` richiede `ticks` 1, un ingresso resistente al fuoco, oppure una conversione per fuoco.

Il tempo che un oggetto ha passato in un fluido viene salvato con lui. Entrambe le cartelle vengono rilette a ogni ricaricamento. Un caricamento registra `Loaded N item in fluid conversion(s)` e `Loaded N burn conversion(s)` per ogni cartella che ne contiene.

## Comportamenti dei dispenser

*crafting, bottino e scambi*

`<namespace>/dispenser_behaviors/*.json`

Il nome del file nel percorso lo identifica nel log e nient'altro lo legge, quindi più file si sommano.

Decide cosa fa un distributore con un oggetto. Un file contiene un oggetto o un elenco di oggetti.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:oak_sapling" },
  { "item": ["mypack:dust", "#forge:dusts/redstone"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Chiave                                    | Tipo             | Predefinito            | Cosa fa                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------------------- | ---------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | testo o elenco   | nessuno                | Gli oggetti che il dispenser gestisce. Ciascuno è `namespace:name`, con NBT tra parentesi graffe dopo di esso se serve, oppure `#` e un tag di oggetti. `*` non è accettato. Un oggetto sconosciuto registra una riga.                                                                                                                    |
| `food`                                    | booleano         | `false`                | `true`: corrispondono solo gli oggetti alimentari, e senza `item` corrisponde ogni oggetto alimentare.                                                                                                                                                                                                                                    |
| `action`                                  | testo            | nessuno                | Una delle azioni qui sotto. Un'azione sconosciuta registra una riga con il nome del file e salta la voce. Può essere omessa se c'è uno script.                                                                                                                                                                                            |
| `when`                                    | oggetto          | nessuno                | Le chiavi di un [Quando](08-game-modes.md#quando) di una scheda, verificate al distributore. Se fallisce, si prova la regola successiva per l'oggetto, poi il comportamento che l'oggetto aveva prima.                                                                                                                                    |
| `script`, `scriptFile`, `args`, `include` | come di consueto | nessuno                | [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Lo script vede `world`, `pos`, `facing` (un nome), `stack` e `rdpl`. Un valore vero significa che ha gestito l'oggetto e deve ridurre lo stack da sé. `false` o `null` esegue `action`. Uno script che fallisce non cambia nulla e registra una riga. |
| `block`                                   | id blocco        | il blocco dell'oggetto | Solo `place`. Il blocco messo davanti al dispenser, come `namespace:name`, con `[proprietà=valore,...]` se serve. Un blocco sconosciuto salta la voce.                                                                                                                                                                                    |
| `entity`                                  | id entità        | nessuno                | Solo `shoot`, obbligatorio. L'entità generata davanti al dispenser. Un id sconosciuto, o nessuno, salta la voce.                                                                                                                                                                                                                          |
| `speed`                                   | numero           | `1.1`                  | Solo `shoot`. Quanto velocemente l'entità lascia il dispenser.                                                                                                                                                                                                                                                                            |
| `inaccuracy`                              | numero           | `6.0`                  | Solo `shoot`. Di quanto il colpo può deviare dalla traiettoria dritta. `0` vola dritto.                                                                                                                                                                                                                                                   |
| `requires`                                | elenco           | nessuno                | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti, come altrove.                                                                                                                                                                                                                                                |

| Azione  | Cosa fa il dispenser                                                                                                                                                                     |
| ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Sputa un oggetto, come fa vanilla per un oggetto che non ha un comportamento.                                                                                                            |
| `place` | Mette il blocco davanti a sé se quel posto è sostituibile, come l'aria, e usa un oggetto. Altrimenti fa cadere l'oggetto.                                                                |
| `shoot` | Genera l'entità davanti a sé, muovendosi nella direzione in cui il dispenser è rivolto, e usa un oggetto.                                                                                |
| `fluid` | Piazza davanti a sé il fluido che l'oggetto contiene, come un secchio pieno, e lascia il contenitore vuoto nello slot. Senza fluido, o senza un posto sostituibile, fa cadere l'oggetto. |
| `none`  | Non fa nulla e tiene la pila. Il dispenser emette il suo clic di fallimento.                                                                                                             |

La voce sostituisce qualunque comportamento avesse l'oggetto, incluso quello proprio di un oggetto del pack. Quando due voci corrispondono alla stessa pila, viene provata prima quella letta per ultima. Una regola il cui script restituisce `false` o `null` e non ha `action` passa alla regola successiva, poi al comportamento che l'oggetto aveva prima. Le regole si caricano all'avvio del server, e ogni caricamento rimette prima i comportamenti del gioco, quindi togliere un file li ripristina. Un caricamento registra `Loaded N dispenser behavior(s)`.

## Conversioni da esplosione

*crafting, bottino e scambi*

`<namespace>/explosion_conversions/*.json`

Il nome del file nel percorso lo identifica nel log e nient'altro lo legge, quindi più file si sommano.

Trasforma un blocco o un oggetto lasciato cadere in un altro quando un'esplosione lo colpisce. Un file contiene un oggetto o un elenco di oggetti, ciascuno con un `block` o un `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]" },
  { "item": "minecraft:raw_iron", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Chiave                                    | Tipo                                            | Predefinito | Cosa fa                                                                                                                                                                                                                                                 |
| ----------------------------------------- | ----------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id blocco, o oggetto con `block` e `properties` | nessuno     | Un blocco che l'esplosione romperebbe. Un id copre ogni stato di quel blocco; un oggetto con `properties` copre solo gli stati con quei valori. Un blocco sconosciuto registra una riga e salta la voce. Indica `block` oppure `item`, mai entrambi.    |
| `item`                                    | id oggetto                                      | nessuno     | Un oggetto lasciato cadere che l'esplosione cattura, come `namespace:name`, con NBT tra parentesi graffe dopo di esso se serve. Un oggetto sconosciuto registra una riga e salta la voce.                                                               |
| `becomes`                                 | id blocco/oggetto                               | nessuno     | Obbligatorio. Per un `block`, il blocco che resta al suo posto, come `namespace:name`, con `[proprietà=valore,...]` se serve. Per un `item`, un oggetto con le chiavi sotto.                                                                            |
| `chance`                                  | numero                                          | `1.0`       | Da 0 a 1. La probabilità che ogni blocco catturato o stack caduto si converta.                                                                                                                                                                          |
| `when`                                    | oggetto                                         | nessuno     | Le chiavi di un [Quando](08-game-modes.md#quando) di una scheda, verificate sul blocco o sull'oggetto.                                                                                                                                                  |
| `script`, `scriptFile`, `args`, `include` | come di consueto                                | nessuno     | [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Un valore vero converte; `false` o un errore lasciano le cose come sono, e un errore registra una riga. Lo script di una voce oggetto vede l'oggetto come `entity`. |
| `requires`                                | elenco                                          | nessuno     | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti, come altrove.                                                                                                                                                              |

| Chiave di `becomes` | Tipo       | Predefinito | Cosa fa                                                                                  |
| ------------------- | ---------- | ----------- | ---------------------------------------------------------------------------------------- |
| `item`              | id oggetto | nessuno     | Il risultato, come `namespace:name`, con NBT tra parentesi graffe dopo di esso se serve. |
| `count`             | numero     | `1`         | Quanti risultati dà ciascun oggetto in ingresso.                                         |

Un blocco convertito non viene rotto e non fa cadere nulla: diventa il nuovo blocco dove stava. Una regola con `properties` vince su una regola per l'intero blocco, e quando due voci nominano lo stesso blocco o stato, vince quella letta per ultima. Un oggetto convertito prende il posto dell'oggetto lasciato cadere, e l'esplosione non lo danneggia. Ogni oggetto di una pila si converte, e ciò che non entra in una sola pila cade accanto come altre pile. Quando due voci nominano lo stesso oggetto, vince la prima letta. Solo le esplosioni sul server convertono. Ogni ricaricamento riparte senza regole, quindi togliere un file ferma la conversione. Un caricamento registra `Loaded N explosion conversion(s)`.

## Iniezioni di loot

*crafting, bottino e scambi*

`data/<namespace>/loot_injections/*.json`

Un file qui aggiunge pool a una loot table che esiste già, sia vanilla sia di una mod, senza sostituirla come fa un file in `loot_tables/`. Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Un pool iniettato viene aggiunto dopo che le rimozioni di [Rimozioni di loot](#rimozioni-di-loot) sono state eseguite, così una rimozione non lo toglie mai.

```json
{
  "target": ["minecraft:chests/simple_dungeon", "@mymod", "/minecraft:chests/village/.*/"],
  "targetType": "chest",
  "where": { "dimensions": ["overworld"] },
  "pools": [
    {
      "name": "mypack_extra",
      "rolls": 1,
      "entries": [
        { "type": "item", "name": "mypack:turnip", "weight": 3 }
      ]
    }
  ]
}
```

| Chiave       | Obbligatorio                        | Valore                       | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                               |
| ------------ | ----------------------------------- | ---------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no                                  | elenco di stringhe           | nessuno     | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                                                                                 |
| `target`     | sì, salvo che sia dato `targetType` | stringa o elenco di stringhe | nessuno     | Le tabelle a cui il file aggiunge. Ogni parola è un id di tabella (un nome senza namespace riceve `minecraft:`), `@namespace` per ogni tabella di quel namespace, o `/regex/`, che deve corrispondere a tutto `namespace:path`                                                                                                                                        |
| `targetType` | sì, salvo che sia dato `target`     | stringa                      | nessuno     | Restringe le tabelle per tipo: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`), `fishing` (`gameplay/fishing`), `gift` (`gameplay/hero_of_the_village/` e `gameplay/cat_morning_gift`), `barter` (`gameplay/piglin_bartering`) o `archaeology` (`archaeology/`). Con anche `target`, devono corrispondere entrambi. Ogni altro valore ignora il file |
| `pools`      | sì                                  | elenco di pool di loot       | nessuno     | Pool ordinari di loot table, scritti come in un file in `data/<namespace>/loot_tables/`. Ognuno viene aggiunto a ogni tabella che il file indica. Dai a ogni pool iniettato un suo `name`: un pool il cui nome è già nella tabella viene registrato e saltato                                                                                                         |
| `where`      | no                                  | oggetto                      | nessuno     | `dimensions`, `environments`, `seasons`, `biomes` e `structures`. Aggiunto come condizione a ogni pool del file, così il pool viene tirato solo in quel luogo. Assente significa ovunque                                                                                                                                                                              |

Qualsiasi tabella di loot può anche usare la condizione di script e la funzione di script di RDPL, in una pool iniettata o in qualsiasi altro punto.

La condizione `rdpl:script` accetta le chiavi di un [Quando](08-game-modes.md#quando) di una scheda e le chiavi dello script, scritte direttamente nella condizione. Il giocatore è chi ha ucciso, altrimenti viene giudicato il mob saccheggiato, altrimenti la posizione. Un errore conta come falso.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

La condizione `rdpl:standing` accetta `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` e `dietCount`, controllate come per i [blocchi degli oggetti](#blocchi-degli-oggetti). Il giocatore è chi ha ucciso, altrimenti il giocatore per cui si tira la tabella, come chi apre una cassa. Senza giocatore, fallisce.

La condizione `rdpl:where` accetta `dimensions`, `environments`, `seasons`, `biomes` e `structures` e vale quando la posizione del drop rientra in tutte le chiavi indicate. Senza posizione, una chiave che ne ha bisogno fallisce, mentre `dimensions` e `seasons` vengono comunque controllate.

La funzione `rdpl:script` esegue uno script sullo stack caduto. Vede `item`, `entity` (il mob saccheggiato), `player` (chi ha ucciso), `pos` e `rdpl`. Uno stack di oggetti che restituisce sostituisce la caduta; `false`, `null` o un errore la mantengono. Richiede `script` o `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Entrambe accettano [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

- Imposta `lootInjections` nella categoria `data` della config a `false` per disattivare la cartella. Le loot table sono dati del server, quindi basta il server.
- Le chiavi `target` e `targetType` funzionano allo stesso modo in [Rimozioni di loot](#rimozioni-di-loot).
- [Funzioni e condizioni di loot che RDPL aggiunge](#funzioni-e-condizioni-di-loot-che-rdpl-aggiunge) possono essere usate in un pool iniettato.

## Rimozioni di loot

*crafting, bottino e scambi*

`data/<namespace>/loot_removals/*.json`

Un file qui modifica una loot table che esiste già, sia vanilla sia di una mod: toglie voci, ne cambia peso, quantità o oggetto, modifica un pool, oppure svuota la tabella, senza sostituirla come fa un file in `data/<namespace>/loot_tables/`. Un file può indicare più tabelle con `target` e `targetType` (le stesse chiavi di [Iniezioni di loot](#iniezioni-di-loot)), e più file per la stessa tabella si applicano tutti.

```json
{
  "target": "minecraft:chests/simple_dungeon",
  "entries": [
    { "pool": "main", "entry": "minecraft:saddle" },
    { "pool": "main", "item": "minecraft:golden_apple", "set": { "weight": 1, "quality": 0, "count": { "min": 1, "max": 2 } } }
  ],
  "items": [
    "minecraft:golden_apple",
    { "id": "minecraft:diamond_sword", "enchanted": true, "not": { "nbt": { "display": { "Name": "Keepsake" } } } }
  ],
  "pools": [
    { "pool": "main", "rolls": { "min": 1, "max": 3 }, "bonusRolls": 0, "conditions": [], "functions": [] }
  ],
  "replace": { "minecraft:saddle": "minecraft:lead" }
}
```

```json
{ "targetType": "entity", "target": "@nyx", "clear": true }
```

| Chiave       | Tipo                                                   | Significato                                                                                                                                                                                                                                        |
| ------------ | ------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | elenco di stringhe                                     | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                              |
| `target`     | stringa o elenco di stringhe                           | Le tabelle che il file modifica: un id di tabella (un nome senza namespace riceve `minecraft:`), `@namespace` per ogni tabella di quel namespace, o `/regex/` confrontata con `namespace:path` intero. Necessario salvo che sia dato `targetType`. |
| `targetType` | stringa                                                | `chest`, `block`, `entity`, `fishing`, `gift`, `barter` o `archaeology`: solo tabelle di quel tipo. Con anche `target`, devono corrispondere entrambi. Un altro valore ignora il file.                                                             |
| `clear`      | booleano, predefinito `false`                          | `true` rimuove ogni pool. La tabella resta, vuota, e ogni altra chiave viene ignorata. `false`: i pool restano come scritti.                                                                                                                       |
| `entries`    | array di `{pool, entry}` o `{pool, item o entry, set}` | `{pool, entry}` rimuove la voce chiamata `entry` dal pool chiamato `pool`. Un oggetto con `set` modifica invece le voci, vedi sotto.                                                                                                               |
| `items`      | array di id di oggetti o oggetti                       | Rimuove ogni voce di quell'oggetto, in ogni pool, anche dentro alternative, gruppi e sequenze. Un oggetto verifica l'oggetto in modo più preciso, vedi sotto.                                                                                      |
| `pools`      | array di oggetti                                       | Modifica un pool sul posto, vedi sotto.                                                                                                                                                                                                            |
| `replace`    | oggetto, id oggetto in id oggetto                      | Ogni voce di oggetto di primo livello del primo oggetto, in ogni pool, diventa il secondo. Peso, qualità, funzioni e condizioni restano.                                                                                                           |

Un oggetto `items` accetta queste chiavi, e una voce che non ne verifica nessuna viene ignorata:

| Chiave                 | Valore                               | Cosa verifica                                                                                                                                                                             |
| ---------------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                   | id oggetto                           | L'oggetto è questo                                                                                                                                                                        |
| `enchanted`, `damaged` | booleano                             | La pila è, o non è, incantata o danneggiata                                                                                                                                               |
| `nbt` o `component`    | oggetto o stringa NBT                | La pila porta questi tag, come corrispondenza NBT parziale. `component` è un alias di `nbt`: entrambe le chiavi significano lo stesso su questa versione, e darle entrambe ignora la voce |
| `allOf`, `anyOf`       | elenco non vuoto di forme di oggetto | Tutte, o almeno una, delle forme corrisponde. Una forma è un id oggetto o un oggetto con queste chiavi                                                                                    |
| `not`                  | una forma di oggetto                 | La forma non corrisponde                                                                                                                                                                  |

Un oggetto `entries` con `set` cambia le voci che trova e non ne rimuove nessuna. Richiede esattamente uno tra `item` (ogni voce di quell'oggetto) o `entry` (la voce di quel nome), e `pool` è facoltativo: omesso significa ogni pool:

| Chiave (dentro `set`) | Valore                               | Cosa fa                                                                                                                       |
| --------------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------- |
| `weight`              | numero intero, da 0 a 1000000        | Il peso della voce                                                                                                            |
| `quality`             | numero intero, da -1000000 a 1000000 | La qualità della voce                                                                                                         |
| `count`               | numero o `{min, max}`                | Una funzione `set_count` aggiunta dopo le funzioni proprie della voce. Una voce che non è di oggetto la ignora, con un avviso |

Un oggetto `pools` richiede `pool` e almeno una delle altre chiavi:

| Chiave       | Valore                       | Cosa fa                                                                                    |
| ------------ | ---------------------------- | ------------------------------------------------------------------------------------------ |
| `pool`       | nome del pool                | Il pool da modificare, trovato come lo trova `entries`                                     |
| `rolls`      | numero o `{min, max}`        | Sostituisce i tiri del pool                                                                |
| `bonusRolls` | numero o `{min, max}`        | Sostituisce i tiri bonus del pool                                                          |
| `conditions` | elenco di condizioni di loot | Sostituisce ogni condizione del pool, quindi `[]` lo lascia senza                          |
| `functions`  | elenco di funzioni di loot   | Aggiunte alle funzioni proprie del pool, dopo le funzioni di ogni voce di oggetto del pool |

- `pool` corrisponde prima al nome di un pool. Se nessun pool ha quel nome, `main` indica il primo pool e `pool<N>` il pool all'indice N, contando da 0.
- Le voci non hanno nomi, quindi `entry` corrisponde a ciò che una voce dà: un id di oggetto, un id di tag o un id di loot table. Un pack che indica una voce con un `entryName` personalizzato deve usare invece l'id dell'oggetto.
- Un id semplice in `items` ignora le funzioni di una voce, quindi rimuove la voce qualunque quantità, danno o NBT avrebbe dato. Un oggetto `items` che verifica `enchanted`, `damaged` o `nbt` può essere giudicato solo sulla pila che una tabella tira, quindi rimuove le pile corrispondenti da ciò che la tabella dà invece di rimuovere la voce. Una voce `tag` che darebbe l'oggetto resta, quindi indica il tag in `entry`.
- `replace` mantiene le funzioni di ogni voce.
- In un file l'ordine è: rimozioni di `entries`, `items`, `replace`, `entries` con `set`, poi `pools`.
- Una voce `alternatives`, `group` o `sequence` rimasta senza figli viene rimossa.
- Le rimozioni vengono eseguite prima di `loot_injections`, quindi un pool iniettato non viene mai rimosso. Una mod che aggiunge alla tabella dopo RDPL mantiene ciò che ha aggiunto.
- Un pool, una voce o un oggetto che non corrisponde a nulla produce un avviso in `rdpl.log`, così un pack continua a funzionare quando una mod viene tolta.
- `lootRemovals` nella config le disattiva. Le loot table sono dati del server, quindi basta il server.
- Una tabella non può rimuovere ciò che un mob fa cadere dal proprio equipaggiamento (l'arco o la spada di uno scheletro); [Bottino dei mob](#bottino-dei-mob) rimuove per oggetto, qualunque ne sia la fonte.

## Funzioni e condizioni di loot che RDPL aggiunge

*crafting, bottino e scambi*

Oltre alle funzioni e alle condizioni di loot di vanilla, RDPL ne fornisce altre due, utilizzabili in una loot table `data/<namespace>/loot_tables/` o in un pool di un file `loot_injections/` o `loot_removals/`.

```json
{
  "pools": [
    {
      "name": "mypack_bow_only",
      "rolls": 1,
      "conditions": [
        { "condition": "minecraft:entity_properties", "entity": "this", "predicate": { "slots": { "weapon.mainhand": { "items": ["minecraft:bow"] } } } }
      ],
      "entries": [
        { "type": "minecraft:item", "name": "mypack:turnip",
          "functions": [ { "function": "minecraft:toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
      ]
    }
  ]
}
```

| Nome                        | Chiave                                         | Valore                              | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| --------------------------- | ---------------------------------------------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minecraft:toggle_tooltips` | `toggles`                                      | oggetto da id di tooltip a booleano | Una funzione di loot. `true` mostra quella parte del tooltip dell'oggetto, `false` la nasconde, cambiando i `HideFlags` dell'oggetto. Gli id sono `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents` e `minecraft:jukebox_playable`, che condividono un solo flag. Un altro id viene ignorato, con un avviso |
| `slots`                     | oggetto da nome di slot a predicato di oggetto | oggetto                             | Un membro del `predicate` di una condizione `entity_properties`. Soddisfatto quando, per ogni nome di slot dato, almeno uno slot di quel nome contiene un oggetto che corrisponde al predicato. Un nome di slot sconosciuto o non supportato fa fallire la lettura della tabella                                                                                                                                                                                                      |

## Cibi per l'allevamento

*creature e pericoli*

`<namespace>/breeding/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye"], "temptSpeed": 1.2 }
  ]
}
```

| Chiave       | Obbligatorio | Valore               | Predefinito | Cosa fa                                                                         |
| ------------ | ------------ | -------------------- | ----------- | ------------------------------------------------------------------------------- |
| `entity`     | sì           | id entità            | nessuno     | L'animale, per id esatto. Le sottoclassi non vengono riconosciute               |
| `items`      | sì           | elenco di id oggetto | nessuno     | Gli alimenti                                                                    |
| `temptSpeed` | no           | numero               | `1.0`       | Quanto velocemente l'animale segue un giocatore che tiene uno di questi oggetti |

Questi si aggiungono a ciò che l'animale accetta già. Lo nutrono come fa il suo cibo: il clic destro innamora un adulto e accelera un cucciolo. Cavalli, asini, muli e lama devono essere domati e adulti, come con la carota d'oro, e il cibo non cura né fa crescere un puledro. Un animale che già segue il proprio cibo segue anche un giocatore che tiene questi oggetti, a `temptSpeed`; gli altri non iniziano a seguire. Un animale di una mod funziona tramite il suo id, a meno che la sua classe non decida da sé il cibo.

## Bottino dei mob

*crafting, bottino e scambi*

`<namespace>/mob_drops/*.json`

Un file qui cambia ciò che i mob con nome lasciano cadere quando muoiono: toglie oggetti dai drop, comunque ci siano arrivati (la loot table o l'equipaggiamento indossato e tenuto in mano), e aggiunge pile, facoltativamente in base a ciò che tiene l'uccisore o al danno che ha ucciso il mob. Funziona su qualunque mob, vanilla o di un altro mod, cosa che il `dropChance` di una variante di entità non può fare. Più file si sommano. Prima girano tutte le rimozioni, poi ogni aggiunta in ordine di file, così un controllo `unlessDropped` vede le aggiunte precedenti.

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:wither_skeleton_skull", "killerHolds": ["mypack:blade"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:wither_skeleton_skull"] },
    { "item": "mypack:fragment", "count": { "min": 1, "max": 2 }, "chance": 0.5, "unlessDropped": ["minecraft:wither_skeleton_skull"] }
  ]
}
```

Un file può scambiare un drop con un altro, e un'aggiunta può dipendere da un drop già presente, dare esperienza o chiedere la Fortuna dell'uccisore:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow": "mypack:flint_arrow" },
  "adds": [
    { "item": "mypack:marrow", "ifDropped": ["mypack:old_bone"], "luckAtLeast": 1 },
    { "experience": "3-6", "playerOnly": true, "luckAtMost": 0 }
  ]
}
```

Un file dei mob può giudicare il mob con uno script `when`, e un'aggiunta può eseguire uno script proprio con un argomento:

```json
{
  "entities": ["minecraft:zombie"],
  "when": { "dimensions": ["overworld"], "scriptFile": "scripts/night_only.js" },
  "adds": [
    { "item": "mypack:coin", "count": 1, "scriptFile": "scripts/coin.js", "args": { "value": 5 }, "include": ["scripts/common.js"] }
  ]
}
```

| Chiave                                                                                                         | Obbligatorio                | Valore                                             | Predefinito | Cosa fa                                                                                                                                                                                                                                                                             |
| -------------------------------------------------------------------------------------------------------------- | --------------------------- | -------------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                     | sì                          | lista di id di entità o categorie                  |             | I mob a cui si applica il file, per id di registro o per categoria (`#monster`, `#creature`, `#ambient`, `#water_creature`)                                                                                                                                                         |
| `strip`                                                                                                        | no                          | lista di id di oggetti o `#tag`                    | nessuno     | Tolti dai drop di quei mob                                                                                                                                                                                                                                                          |
| `stripTagged`                                                                                                  | no                          | booleano                                           | `false`     | `true`: una pila con NBT diverso dal danno (incantata, con nome) viene rimossa dal bottino, come fa `strip`. `false`: viene tenuta                                                                                                                                                  |
| `except`                                                                                                       | no                          | elenco di nomi, categorie, squadre o tag di entità | nessuno     | Mob che il file lascia fuori anche se `entities` li nomina, nelle stesse forme                                                                                                                                                                                                      |
| `requires`                                                                                                     | no                          | elenco di stringhe                                 | nessuno     | Id di mod, namespace di pacchetti o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                          |
| `includeVariants`                                                                                              | no                          | booleano                                           | `false`     | `true`: una variante di entità conta anche come l'entità su cui si basa, quindi una variante di `minecraft:zombie` prende la regola elencata per lo zombie. `false`: conta solo l'id esatto                                                                                         |
| `replace`                                                                                                      | no                          | oggetto, id oggetto in id oggetto                  | nessuno     | Ogni drop del primo oggetto diventa il secondo, con la sua quantità ma senza l'NBT della vecchia pila. Viene eseguito dopo `strip` e prima di `adds`. Un file con il solo `replace` è valido                                                                                        |
| `when`                                                                                                         | no                          | oggetto                                            | nessuno     | Giudica il mob dove si trova: le chiavi di mondo come per `where`, più `script`, che vede il mob come `entity`. Le chiavi che servono un giocatore, come `advancement` o uno stato, non vengono verificate per un mob. Un mob che non la supera viene saltato dal file              |
| `ranks`                                                                                                        | no                          | elenco di nomi di grado                            | qualsiasi   | Il file si applica solo a un mob di uno di questi [gradi](05-creatures-and-hazards.md#ranghi-dei-mob). Se assente, vale per ogni mob, con o senza grado                                                                                                                             |
| `where`                                                                                                        | no                          | oggetto                                            | nessuno     | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificati sul mob. Se assente, vale ovunque. Ammesso anche in un'aggiunta                                                                                                                                        |
| `adds`                                                                                                         | no                          | lista di oggetti                                   | nessuno     | Pile aggiunte ai drop                                                                                                                                                                                                                                                               |
| `adds[].item`                                                                                                  | sì, a meno che `experience` | id di oggetto                                      |             | Ciò che viene aggiunto                                                                                                                                                                                                                                                              |
| `adds[].count`                                                                                                 | no                          | intero, oppure `{min, max}`                        | `1`         | Dimensione della pila                                                                                                                                                                                                                                                               |
| `adds[].chance`                                                                                                | no                          | numero da 0 a 1                                    | `1.0`       | Tirato una volta per uccisione                                                                                                                                                                                                                                                      |
| `adds[].killerHolds`                                                                                           | no                          | lista di id di oggetti o `#tag`                    | nessuno     | La mano principale dell'uccisore tiene uno di questi                                                                                                                                                                                                                                |
| `adds[].damageTypes`                                                                                           | no                          | lista di id di tipi di danno                       | nessuno     | Il danno mortale è uno di questi. Un nome senza namespace significa `minecraft:`, quindi `fireworks` è il danno dei fuochi d'artificio, e anche i tipi di danno dei mod corrispondono                                                                                               |
| `adds[].requireAll`                                                                                            | no                          | booleano                                           | `false`     | `true`: ogni elemento indicato deve valere. `false`: basta `killerHolds` oppure `damageTypes`. Senza nessuno dei due l'aggiunta vale sempre                                                                                                                                         |
| `adds[].unlessDropped`                                                                                         | no                          | lista di id di oggetti o `#tag`                    | nessuno     | Salta l'aggiunta se i drop, comprese le aggiunte precedenti, contengono già uno di questi                                                                                                                                                                                           |
| `adds[].killerWears`                                                                                           | no                          | lista di id di oggetti o `#tag`                    | nessuno     | Chi uccide, un giocatore, ne indossa uno in uno slot armatura o in uno slot di Curios. Si aggiunge a `killerHolds`: devono valere entrambi                                                                                                                                          |
| `adds[].advancement`                                                                                           | no                          | `namespace:path`                                   | nessuno     | L'aggiunta si applica solo quando un giocatore ha ucciso il mob e ha questo progresso                                                                                                                                                                                               |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no                          | come in un blocco di ricetta                       | nessuno     | Lo stato che il giocatore che uccide deve avere, verificato come per un blocco di ricetta. Un'uccisione da parte di qualunque cosa che non sia un giocatore non lo soddisfa mai                                                                                                     |
| `adds[].ifDropped`                                                                                             | no                          | lista di id di oggetti                             | nessuno     | L'aggiunta si applica solo quando i drop, comprese le aggiunte precedenti, ne contengono almeno uno di questi                                                                                                                                                                       |
| `adds[].experience`                                                                                            | no                          | numero o `low-high`                                | nessuno     | Sfere di esperienza generate sul mob quando l'aggiunta si applica, estratte in modo uniforme nell'intervallo. Senza `item`, l'aggiunta dà solo l'esperienza. `chance`, le condizioni di uccisione e `runs` valgono come per un oggetto. `count` e `looting` cambiano solo l'oggetto |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | no                          | decimale                                           | nessuno     | L'attributo Fortuna del giocatore che uccide deve essere almeno, o al massimo, questo valore. Un'uccisione da parte di qualunque cosa che non sia un giocatore non ne soddisfa mai una                                                                                              |
| `adds[].runs`                                                                                                  | no                          | id di funzione                                     | nessuno     | Una funzione eseguita ogni volta che l'aggiunta si applica, come il giocatore che uccide, oppure sul mob quando nessun giocatore lo ha ucciso                                                                                                                                       |
| `adds[].script`                                                                                                | no                          | testo                                              | nessuno     | Testo di script in linea al posto di `adds[].scriptFile`, mai entrambi. Vede `entity`, il mob, con accanto `drops`. Restituire `"cancel"` annulla i drop del mob                                                                                                                    |
| `adds[].scriptFile`                                                                                            | no                          | `scripts/<nome>.js`                                | nessuno     | Un file di script eseguito allo stesso modo di `adds[].script`, al suo posto                                                                                                                                                                                                        |
| `adds[].args`                                                                                                  | no                          | oggetto                                            | nessuno     | I valori che lo script legge come `args`. Un valore che non è un oggetto viene registrato nel log e ignorato                                                                                                                                                                        |
| `adds[].include`                                                                                               | no                          | `scripts/<nome>.js` o un elenco di essi            | nessuno     | File di script che girano per primi, nello stesso ambito dello script                                                                                                                                                                                                               |
| `adds[].looting`                                                                                               | no                          | int                                                | `0`         | Oggetti extra aggiunti per ogni livello di Saccheggio sull'arma di chi uccide                                                                                                                                                                                                       |
| `adds[].playerOnly`                                                                                            | no                          | booleano                                           | `false`     | `true`: l'aggiunta si applica solo quando un giocatore ha ucciso il mob, quindi un'uccisione con `/kill`, il fuoco o un altro mob non aggiunge nulla                                                                                                                                |

I mob fanno cadere l'equipaggiamento indossato e tenuto in mano solo quando un giocatore li ha uccisi o quando la probabilità di drop dell'oggetto è sopra 1, quindi una rimozione di equipaggiamento si vede solo in un'uccisione del genere. `mobDrops` nella categoria `data` della config disattiva la cartella. I drop sono dati del server, quindi basta il server.

Un file può anche avere un proprio `script` o `scriptFile`, che viene eseguito dopo le rimozioni e le aggiunte. Uno script lì che restituisce `"cancel"` annulla tutti i drop di quel mob. L'intero contratto degli script è descritto in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

## Bottino dei giocatori

*crafting, bottino e scambi*

`<namespace>/player_loot/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

Il gioco non dà ai giocatori una loot table propria: alla morte cade solo l'inventario, e non c'è nessun nome di tabella che un pack possa sovrascrivere. RDPL ne aggiunge una, estratta quando un giocatore muore:

```json
{
  "table": "mypack:entities/player",
  "mode": "add",
  "rollOnKeepInventory": false,
  "dropLoose": false
}
```

Una voce può essere uno script da sola, senza tabella, e riceve i suoi argomenti e include come ogni altro script:

```json
{
  "scriptFile": "scripts/death_toll.js",
  "args": { "toll": 5 },
  "include": ["scripts/common.js"]
}
```

| Chiave                | Obbligatorio       | Valore                                  | Predefinito | Cosa fa                                                                                                                                                                                |
| --------------------- | ------------------ | --------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `table`               | no, con uno script | nome della tabella                      |             | La loot table estratta quando un giocatore muore                                                                                                                                       |
| `mode`                | no                 | `add` o `replace`                       | `add`       | Se gli oggetti della tabella si aggiungono all'inventario o ne prendono il posto                                                                                                       |
| `rollOnKeepInventory` | no                 | booleano                                | `false`     | Con `true` la tabella viene estratta anche in una morte in cui l'inventario è stato mantenuto; con `false` no                                                                          |
| `script`              | no                 | testo                                   | nessuno     | Testo di script in linea al posto di `scriptFile`, mai entrambi. Vede il giocatore che muore come `entity`, con `drops` accanto. Restituire `"cancel"` cancella i drop di quella morte |
| `scriptFile`          | no                 | `scripts/<nome>.js`                     | nessuno     | Un file di script eseguito allo stesso modo di `script`, al suo posto                                                                                                                  |
| `args`                | no                 | oggetto                                 | nessuno     | I valori che lo script legge come `args`. Un valore che non è un oggetto viene registrato nel log e ignorato                                                                           |
| `include`             | no                 | `scripts/<nome>.js` o un elenco di essi | nessuno     | File di script che girano per primi, nello stesso ambito dello script                                                                                                                  |
| `when`                | no                 | oggetto                                 | nessuno     | Giudica il giocatore che muore: le stesse chiavi del `when` di una carta, più `script`, che vede il giocatore morente come `player`. Trattiene la voce quando non la supera            |
| `dropLoose`           | no                 | booleano                                | `false`     | Con `true` gli oggetti vengono messi direttamente a terra invece di unirsi ai drop della morte; con `false` si uniscono ai drop della morte                                            |
| `where`               | no                 | oggetto                                 | nessuno     | `dimensions`, `environments`, `seasons`, `biomes` e `structures` come per la condizione `rdpl:where` qui sotto, verificati dove è morto il giocatore. Se assente vale ovunque          |

`add` lascia cadere gli oggetti della tabella accanto all'inventario, il che va bene per le taglie. `replace` scarta l'inventario e lascia cadere solo ciò che la tabella estrae, ma non scarta mai un oggetto [legato all'anima](#oggetti-legati-allanima).

Con `rollOnKeepInventory` impostato a `false`, le morti sotto `keepInventory` (e le morti da spettatore, che mantengono sempre l'inventario) non estraggono nulla. Impostarlo a `true` mantiene costose le morti nei mondi con inventario mantenuto.

Più file si sommano, ciascuno valutato per conto suo. Se una qualsiasi voce applicabile è `replace`, l'inventario viene svuotato una sola volta prima dell'estrazione, quindi una voce `add` accanto ad essa viene comunque applicata.

La tabella è una normale loot table cercata per nome: può stare nel pack in `loot_tables/entities/player.json`, essere una qualsiasi tabella vanilla o di una mod, ed essere raggiunta da `loot_injections`. Contesto del bottino: il giocatore che muore è l'entità depredata, l'uccisore (se c'è) è il giocatore che uccide, e la fonte di danno è impostata, quindi `killed_by_player`, `entity_properties`, `random_chance_with_looting` e il resto si comportano tutti normalmente.

Una funzione di bottino è propria di RDPL, utilizzabile in qualsiasi tabella con un'entità depredata: `rdpl:killed_name` dà all'oggetto lasciato il nome della vittima. `format` modella il nome visualizzato (`%s` è la vittima, per impostazione predefinita solo il nome), e `tag` scrive invece il nome semplice in una chiave stringa NBT per gli oggetti che lo leggono da soli.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

**Mod delle tombe.** Gli oggetti estratti si uniscono ai normali drop della morte prima che una mod delle tombe li legga, quindi finiscono nella tomba insieme a tutto il resto (`replace` mette nella tomba il contenuto della tabella invece dell'inventario). Non serve nessuna configurazione.

`dropLoose` salta del tutto l'elenco dei drop: gli oggetti vengono piazzati direttamente nel mondo, quindi le mod delle tombe non li vedono mai; l'inventario va nella tomba, gli oggetti della tabella restano a terra per l'uccisore. Usalo per il bottino che spetta all'uccisore e non alla tomba della vittima. Senza una mod delle tombe cambia poco. Avvertenza: gli oggetti esistono prima che qualcosa più a valle possa annullare i drop, quindi le voci che non devono sopravvivere a una morte annullata dovrebbero lasciarlo disattivato.

Una voce con script gira dopo la sua tabella, se ne ha una, e uno script che restituisce `"cancel"` cancella i drop di quella morte, come per un drop di mob. L'intero contratto degli script è in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

Imposta `playerLoot` nella categoria di configurazione `data` su `false` per disattivare del tutto la cartella.

## Oggetti legati all'anima

*crafting, bottino e scambi*

`<namespace>/soulbound/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Ogni file imposta una marcatura: va in ciascuno esattamente uno tra `enchantment`, `items` e `nbt`, e un file senza nessuno dei tre o con più di uno viene registrato nel log e saltato. Uno stack marcato resta con il giocatore dopo morte e respawn, secondo le chiavi qui sotto.

```json
{
  "enchantment": "mypack:binding_soul",
  "loseChance": 0.25,
  "rollOnKeepInventory": false,
  "graves": "player",
  "loseFirst": false,
  "keepVanishing": false,
  "tooltip": "Soulbound"
}
```

```json
{ "items": ["minecraft:elytra", "mypack:ruby_blade"], "tooltip": "mypack.tooltip.bound" }
```

```json
{ "nbt": "mypack_soulbound", "loseChance": 0.1 }
```

| Chiave                                                                      | Richiesto  | Valore                        | Predefinito                                         | Cosa fa                                                                                                                                                                                                                                                                                                           |
| --------------------------------------------------------------------------- | ---------- | ----------------------------- | --------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment`                                                               | uno di tre | ID dell'incantesimo           |                                                     | Qualsiasi incantesimo registrato: uno del pack, di vanilla o di un altro mod. Uno stack con l'incantesimo a livello 1 o superiore viene marcato. Un id sconosciuto viene registrato una volta sola e il file viene saltato al momento dell'uso                                                                    |
| `items`                                                                     | uno di tre | lista di ID di oggetti        |                                                     | Marcati qualunque siano i loro tag. Su 1.12.2 `:meta` e `:*` dopo l'id funzionano come in `tooltips`; sulle versioni moderne solo l'id semplice                                                                                                                                                                   |
| `nbt`                                                                       | uno di tre | nome del tag                  |                                                     | Marcato quando il tag radice dello stack (custom data da 1.21 in su) ha quel booleano come vero                                                                                                                                                                                                                   |
| `loseChance`                                                                | no         | da 0 a 1                      | `0`                                                 | Probabilità per morte che la marcatura venga persa: un livello per `enchantment` (l'ultimo livello rimuove l'incantesimo), il flag per `nbt`. Le marcature di `items` non si possono perdere, quindi la chiave viene ignorata lì con una riga di log. 0 mai, 1 sempre, i valori intermedi non vengono arrotondati |
| `rollOnKeepInventory`                                                       | no         | booleano                      | `false`                                             | Con `true` la probabilità viene tirata in una morte che ha mantenuto l'inventario (regola keepInventory o spettatore); con `false` viene saltata. Stesso nome e stesso predefinito di `player_loot`                                                                                                               |
| `graves`                                                                    | no         | `player` o `grave`            | `player`                                            | `player`: l'oggetto non arriva mai alla lista dei drop, quindi nessun mod delle tombe lo vede. `grave`: viaggia con i drop; un mod delle tombe che lo prende o lo rimuove lo tiene, altrimenti torna al giocatore                                                                                                 |
| `loseFirst`                                                                 | no         | booleano                      | `false`                                             | `false`: l'oggetto torna in questa morte e ricompare senza la marcatura persa. `true`: il tiro avviene per primo, e un oggetto che ha perso tutta la marcatura cade come qualsiasi altro oggetto                                                                                                                  |
| `keepVanishing`                                                             | no         | booleano                      | `false`                                             | `false`: un oggetto con la Maledizione del vanishing scompare ancora, come in vanilla. `true`: vince la marcatura                                                                                                                                                                                                 |
| `baubles`                                                                   | no         | booleano                      | `false`                                             | `true`: un oggetto marcato indossato in uno slot di Curios viene tenuto anche lui, e torna nello stesso slot alla rinascita quando è libero. Su questa riga gli slot sono quelli di Curios, che 1.12.2 chiama Baubles. Serve Curios; la chiave senza di esso non fa nulla                                         |
| `tooltip`                                                                   | no         | chiave lang o testo semplice  | `rdpl.tooltip.soulbound` (legge "Legato all'anima") | La riga mostrata. Una stringa vuota non ne mostra nessuna. Una chiave lang quando un file lang caricato la contiene, altrimenti testo semplice, come fa `tooltips`                                                                                                                                                |
| `advancement`                                                               | no         | `namespace:path`              | nessuno                                             | Il progresso che il giocatore che muore deve avere perché questo segno mantenga qualcosa. Senza di esso il segno non si applica a quel giocatore                                                                                                                                                                  |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no         | come in un vincolo di ricetta | nessuno                                             | La posizione che il giocatore che muore deve avere perché questo segno mantenga qualcosa, verificata come per un vincolo di ricetta. `tag` accetta un nome o una lista. Un segno che non si applica al giocatore non segna nulla in quella morte                                                                  |

Uno stack che corrisponde a più voci è marcato se ne corrisponde una. `graves` è `player` se una voce corrispondente lo dice, ogni voce `enchantment` o `nbt` corrispondente tira la sua probabilità, e per ogni `tooltip` diverso e non vuoto compare una riga.

**Ad ogni morte.** Gli oggetti marcati vengono tolti dall'inventario all'inizio della morte, prima che li legga un altro mod o la lista dei drop. In modalità `player` restano fuori dai drop, quindi nessun mod delle tombe li vede, e tornano al giocatore al respawn. In modalità `grave` vanno con i drop: un mod delle tombe che li prende li tiene, altrimenti tornano al respawn. Se un altro mod annulla la morte, come fa un effetto simile al totem, tutti gli oggetti tolti tornano nell'inventario.

**keepInventory e spettatori.** Vanilla tiene tutto l'inventario in queste morti, quindi non si toglie nulla. Una probabilità viene tirata solo se `rollOnKeepInventory` è vero, la stessa regola che segue `player_loot`.

**Replace.** Una tabella `replace` di `player_loot` non scarta mai un oggetto legato all'anima.

**Vanishing.** Vanilla distrugge un oggetto con la Maledizione del vanishing prima che esistano i drop, quindi un oggetto con quella maledizione e `keepVanishing` vero prende sempre la modalità `player`. Con `keepVanishing` falso scompare come in vanilla.

**Cosa non raggiunge.** Viene letto solo l'inventario vanilla. Gli oggetti negli slot di Curios e di altri mod non vengono raggiunti.

**Config.** Imposta `soulbound` nella categoria di config `data` su `false` per spegnere la funzione: nessun file viene letto, niente viene mantenuto e nessun tooltip viene disegnato. Il tooltip è spento anche con `vanillaClients` attivo. Le marcature funzionano anche solo sul server con client vanilla; il tooltip richiede la mod sul client.

## Varietà del cibo

*crafting, bottino e scambi*

`<namespace>/diets/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e conta un solo file: se ce n'è più di uno, si usa il primo caricato e gli altri vengono registrati nel log e ignorati.

Di norma un cibo sazia sempre allo stesso modo, quante volte lo mangi. Un file qui fa sì che un cibo già presente tra gli ultimi pasti di un giocatore sazi meno e che una dieta varia sazi di più. Senza file non cambia nulla e non si tiene traccia di niente.

```json
{
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#forge:raw_meats"],
  "variety": [ { "distinct": 4, "multiplier": 1.25, "effects": [ { "potion": "minecraft:regeneration", "duration": 200 } ] },
               { "distinct": 7, "multiplier": 1.5, "effects": [ { "potion": "minecraft:resistance" } ], "runs": "mypack:diet/well_fed" } ],
  "keepOnDeath": { "hunger": [4, 20], "saturation": [0, 20] }
}
```

| Chiave        | Obbligatorio | Valore                                  | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------- | ------------ | --------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | no           | int ≥ 1                                 | `10`        | Quanti pasti ricorda ogni giocatore; il più vecchio viene dimenticato per primo                                                                                                                                                                                                                                                                                                                                                                                       |
| `repeat`      | no           | elenco di float ≥ 0                     | `[1.0]`     | Il moltiplicatore per la 1ª, 2ª, 3ª volta che lo stesso cibo compare tra i pasti ricordati; l'ultima voce si ripete                                                                                                                                                                                                                                                                                                                                                   |
| `variety`     | no           | elenco di oggetti                       | nessuno     | Ogni oggetto ha `distinct` (int ≥ 1) e `multiplier` (float ≥ 0): quando i pasti ricordati contengono tanti cibi diversi, il guadagno viene moltiplicato per `multiplier`                                                                                                                                                                                                                                                                                              |
| `groups`      | no           | elenco di testi                         | nessuno     | ID di oggetti o tag di oggetti con `#` iniziale; un cibo che corrisponde conta come quella voce, quindi un tag è un solo cibo; vale la prima corrispondenza                                                                                                                                                                                                                                                                                                           |
| `exempt`      | no           | elenco di testi                         | nessuno     | ID di oggetti o tag di oggetti con `#` iniziale; un cibo che corrisponde a una voce viene lasciato stare: non viene ricordato né contato, e il suo effetto non cambia mai. Ha la precedenza su `groups`                                                                                                                                                                                                                                                               |
| `effects`     | no           | elenco di oggetti                       | nessuno     | Dentro un oggetto `variety`: effetti di pozione dati dopo ogni pasto finché quel livello è il più alto raggiunto dal giocatore. Ognuno ha `potion`, `duration` in tick (predefinito `1200`), `amplifier`, `ambient` e `showParticles` (predefinito `false`)                                                                                                                                                                                                           |
| `runs`        | no           | id di funzione                          | nessuno     | Dentro un oggetto `variety`: una funzione eseguita come il giocatore al pasto che lo porta in quel livello da sotto, una volta per ogni passaggio                                                                                                                                                                                                                                                                                                                     |
| `script`      | no           | testo                                   | nessuno     | Dentro un oggetto `variety`: testo di script in linea, eseguito con `runs` nello stesso pasto, una volta per attraversamento. Mai con `scriptFile` nello stesso grado                                                                                                                                                                                                                                                                                                 |
| `scriptFile`  | no           | `scripts/<nome>.js`                     | nessuno     | Dentro un oggetto `variety`: un file di script eseguito allo stesso modo di `script`                                                                                                                                                                                                                                                                                                                                                                                  |
| `args`        | no           | oggetto                                 | nessuno     | Dentro un oggetto `variety`: i valori che lo script legge come `args`. Un valore che non è un oggetto viene registrato nel log e ignorato                                                                                                                                                                                                                                                                                                                             |
| `include`     | no           | `scripts/<nome>.js` o un elenco di essi | nessuno     | Dentro un oggetto `variety`: file di script che girano per primi, nello stesso ambito dello script                                                                                                                                                                                                                                                                                                                                                                    |
| `keepOnDeath` | no           | oggetto                                 | nessuno     | Quando un giocatore rinasce dopo la morte, il nuovo giocatore riceve fame e saturazione del vecchio, ciascuna limitata all'intervallo `hunger` o `saturation`, una coppia `[min, max]` tra 0 e 20 che per impostazione predefinita è `[0, 20]`. Senza la chiave resta l'azzeramento di vanilla. Un file che contiene solo questa chiave non è un file di dieta: non imposta la dieta e non conta come l'unico file di dieta. Vale il primo file che imposta la chiave |
| `tooltip`     | no           | booleano                                | `false`     | `true`: ogni cibo mostra una riga in più nel suo tooltip: se il giocatore lo ha già mangiato, se non lo ha mai mangiato, oppure se il cibo non conta. Il pack deve essere presente anche sul client. `false`: i tooltip del cibo restano invariati                                                                                                                                                                                                                    |
| `messages`    | no           | oggetto                                 | —           | Barra delle azioni dopo un pasto: `repeat` se il moltiplicatore di ripetizione è sotto 1, `variety` se sopra; testo, chiave o `""`; predefiniti `rdpl.diet.*`                                                                                                                                                                                                                                                                                                         |

Un valore errato scrive nel log un errore con il nome del file, e quel file viene saltato. Una pozione che non esiste viene saltata quando si dà l'effetto. `runs` scatta di nuovo se dei pasti escono dalla memoria, il giocatore scende sotto il livello e lo raggiunge ancora. Una voce di `exempt` che non corrisponde a nulla scrive nel log un avviso con il nome del file e della voce, e viene saltata solo quella; il resto del file viene caricato.

Ovunque si legga una condizione di squadra o di punteggio, come il `when` di una carta, un varco o una ricompensa di cuori guadagnati, accanto vale anche `dietAtLeast` (intero ≥ 1): è vera finché i pasti ricordati del giocatore contengono almeno altrettanti cibi diversi, con i `groups` applicati. Aggiungi `"dietCount": "lifetime"` accanto per contare ogni cibo diverso che il giocatore ha mai mangiato, invece dei soli pasti ricordati; `"dietCount": "memory"` è il predefinito e il vecchio comportamento. Senza un file di Varietà del cibo non è mai soddisfatta e il log riporta un errore.

Quando un giocatore finisce di mangiare, la fame e la saturazione che il cibo ha davvero ripristinato (dopo il limite proprio di vanilla) vengono moltiplicate per un unico numero: la voce di `repeat` per quante volte il cibo è già tra i pasti ricordati (nessuna è la 1ª voce), per il livello di `variety` con il `distinct` più grande raggiunto, in qualunque posizione stia nel file. `distinct` conta i cibi diversi tra i pasti ricordati, compreso questo, dopo aver ridotto l'elenco a `memory`. Il guadagno di fame è arrotondato a mezze cosce intere e il nuovo livello di fame resta tra 0 e 20; la saturazione è scalata allo stesso modo e non supera mai il nuovo livello di fame. Con l'esempio qui sopra, una seconda mela di fila ripristina la metà, e il quarto cibo diverso in memoria ripristina 1,25 volte tanto.

Conta ogni cibo, di vanilla, di una mod o di un pack, anche uno impostato tramite `overrides`. Un cibo che dà 1 o più punti di fame viene sempre ricordato, anche quando il giocatore ha già la fame al massimo e non viene ripristinato nulla, quindi una mela d'oro mangiata a fame piena conta. Un cibo che non dà punti di fame conta solo se il pasto aumenta la fame o la saturazione; pozioni e latte non contano mai. La torta e tutto ciò che non si mangia usando un oggetto non sono coperti. I pasti sono salvati per giocatore e sopravvivono a morte e riavvii.

Oltre ai pasti ricordati, ogni giocatore ha un elenco a vita: ogni cibo diverso che ha mai mangiato, con `groups` e `exempt` applicati, mai ridotto da `memory`. Sopravvive a morte e riavvii. Un giocatore il cui salvataggio precede l'elenco lo riceve riempito una sola volta, dai suoi pasti ricordati. L'elenco viene letto solo dove un pack lo chiede con `dietCount` `lifetime`, in una ricompensa o perdita di cuori e in ogni `dietAtLeast`; `repeat` e `variety` usano sempre i pasti ricordati.

## Villici e scambi

*crafting, bottino e scambi*

`<namespace>/villagers/*.json`

Il percorso del file è il nome di registro della professione, quindi `mypack/villagers/jeweller.json` registra `mypack:jeweller`, che uno scambio indica poi in `profession`.

```json
{
  "jobSite": "mypack:gem_bench",
  "workSound": "minecraft:entity.villager.work_toolsmith"
}
```

| Chiave      | Obbligatorio | Valore          | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                       |
| ----------- | ------------ | --------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jobSite`   | no           | nome del blocco | nessuno     | Il blocco che un villico reclama per assumere questa professione, come un banco da forgiatura fa di un villico un attrezzista. Senza, nessun blocco assegna la professione: come in 1.12.2, un villico generato o nato la riceve a caso, la mantiene e, senza un blocco a cui lavorare, non si rifornisce mai |
| `workSound` | no           | nome del suono  | nessuno     | Cosa riproduce mentre lavora a quel blocco                                                                                                                                                                                                                                                                    |

Le carriere sono un'idea di 1.12.2 che il gioco non ha più: una professione è un solo insieme di scambi, quindi un pack che aveva due carriere fornisce due file di villici. L'aspetto del villico è una normale texture, fornita in `assets/<namespace>/textures/entity/villager/profession/<name>.png` e `textures/entity/zombie_villager/profession/<name>.png`, esattamente dove il gioco tiene le proprie. Uno scambio che indica una professione vanilla di 1.12.2 insieme alla sua `career`, come `minecraft:smith` con `armor`, va alla professione in cui quella carriera si è trasformata, qui `minecraft:armorer`. `texture` e `zombieTexture` di un file di 1.12.2, una skin intera fornita da un pack, vengono copiate in quei due percorsi quando il pack lì non ha nulla, e la skin viene disegnata sopra quella del villico.

### Scambi

*villici e scambi*

`<namespace>/trades/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "level": 1,
      "maxUses": 12,
      "xp": 2,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:paper", "min": 1 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Chiave         | Obbligatorio | Valore                 | Predefinito | Cosa fa                                                                                                                      |
| -------------- | ------------ | ---------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `profession`   | sì           | nome della professione |             | Di chi è questo scambio. Viene letto anche un nome vanilla di 1.12.2 con la sua `career`, vedi sopra                         |
| `level`        | no           | intero                 | `1`         | A quale livello di scambio compare, da 1 a 5. Un livello più alto si unisce al 5, il massimo che un villico raggiunge        |
| `buy`          | sì           | pila                   | nessuno     | Cosa prende il villico, scritto come una pila (vedi sotto). Uno scambio senza oggetto in acquisto o in vendita viene saltato |
| `buySecondary` | no           | pila                   | nessuno     | Un secondo oggetto che il villico prende insieme a `buy`, scritto allo stesso modo                                           |
| `sell`         | sì           | pila                   | nessuno     | Cosa consegna il villico, scritto come una pila (vedi sotto)                                                                 |
| `maxUses`      | no           | intero                 | `12`        | Volte in cui può essere usato prima di bloccarsi                                                                             |
| `xp`           | no           | intero                 | `2`         | Esperienza che il villico guadagna per scambio verso il livello successivo                                                   |

Un file può anche rimuovere scambi prima di aggiungere i propri.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "fisherman", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#minecraft:crops"] }
  ]
}
```

| Chiave               | Obbligatorio | Valore                                       | Predefinito | Cosa fa                                                                                                           |
| -------------------- | ------------ | -------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------- |
| `clear`              | no           | lista                                        | nessuno     | Voci che rimuovono scambi, accanto a `trades` o al posto di esso                                                  |
| `clear[].profession` | sì           | nome della professione                       |             | Di quale professione rimuovere gli scambi. Viene letto anche un nome vanilla di 1.12.2                            |
| `clear[].career`     | no           | nome della carriera                          | tutte       | Limita una professione di 1.12.2 a una sola carriera                                                              |
| `clear[].level`      | no           | intero                                       | tutti       | Quale livello svuotare, da `1` a `5`. Ogni altro numero registra un errore e salta la voce                        |
| `clear[].sells`      | no           | selettori di oggetti                         | nessuno     | Rimuove solo gli scambi il cui oggetto risultato corrisponde; gli altri scambi della carriera restano             |
| `clear[].buys`       | no           | selettori di oggetti                         | nessuno     | Rimuove solo gli scambi con un oggetto di prezzo che corrisponde in uno dei due slot di prezzo; gli altri restano |
| `clear[].requires`   | no           | lista di ID di mod o namespace del pacchetto | nessuno     | La voce viene saltata a meno che non siano tutti presenti                                                         |

`sells` e `buys` accettano un nome o un elenco di nomi: `mod:item`, `mod:*` per un intero mod, `#tag` e `@tab:Label`. Con entrambi, uno scambio deve corrispondere a tutti e due per essere tolto. Una rimozione con `sells` o `buys` toglie gli scambi corrispondenti dagli elenchi che la professione ha già, entro il `level` indicato, e lascia il resto. Un selettore che non corrisponde a nessun oggetto registra una riga nel log con il nome del file e del selettore, e quella voce non rimuove nulla.

Svuotare rimuove gli scambi dati da vanilla e dagli altri mod, dopo che ogni mod ha aggiunto i propri e prima di quelli del pacchetto. Una professione di 1.12.2 senza carriera copre tutte le professioni in cui si sono trasformate le sue carriere, quindi `minecraft:farmer` svuota il contadino, il pescatore, il pastore e il fabbricante di frecce. I villici che hanno già degli scambi li conservano. Svuotare il livello 1 senza aggiungere nulla lascia un villico che non può commerciare. Gli scambi del pacchetto ora vengono dopo quelli degli altri mod allo stesso livello.

Una pila è `item` con `min` (`1`) e `max` (`min`), quindi un prezzo fisso è semplicemente `min`. Un `nbt` facoltativo contiene i dati dell'oggetto come testo, nella stessa forma di 1.12.2.

Uno scambio può dipendere anche dal giocatore che apre la finestra. Chi non soddisfa una condizione non vede lo scambio, e gli altri giocatori non ne sono toccati. Tutte le condizioni devono valere insieme, e vengono controllate a ogni apertura della finestra.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "level": 1,
      "advancement": "mypack:ready",
      "team": "red",
      "objective": "rep",
      "scoreAtLeast": 5,
      "priceScale": { "objective": "rep", "perPoint": -0.1, "min": 0.5, "max": 2.0 },
      "buy": { "item": "minecraft:clay_ball", "min": 10 },
      "sell": { "item": "minecraft:emerald" }
    }
  ]
}
```

| Chiave                      | Obbligatorio | Valore                            | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                        |
| --------------------------- | ------------ | --------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | no           | `namespace:path`                  | nessuno     | Solo un giocatore con questo progresso vede lo scambio                                                                                                                                                                                                                                         |
| `notTeam`                   | no           | testo o elenco                    | nessuno     | Lo scambio è nascosto a un membro di queste squadre dello scoreboard                                                                                                                                                                                                                           |
| `anyTeam`                   | no           | booleano                          | `false`     | `true`: solo un giocatore in una squadra qualsiasi dello scoreboard vede lo scambio                                                                                                                                                                                                            |
| `team`                      | no           | nome della squadra                | nessuno     | Solo un membro di questa squadra del tabellone vede lo scambio                                                                                                                                                                                                                                 |
| `scoreOf`                   | no           | `player` o `team`                 | `player`    | Di chi è la riga `objective` da leggere: quella del giocatore, o la riga della squadra del giocatore                                                                                                                                                                                           |
| `objective`, `scoreAtLeast` | no           | testo, intero                     | nessuno     | Solo un giocatore il cui punteggio nell'obiettivo è almeno questo valore vede lo scambio. Servono entrambi, e un giocatore senza punteggio non lo soddisfa                                                                                                                                     |
| `priceScale`                | no           | oggetto                           | nessuno     | Moltiplica la quantità di `buy` per `clamp(1 + score * perPoint, min, max)`, arrotondata, almeno 1 e al massimo la dimensione della pila. `objective` e `perPoint` sono obbligatori, `min` vale `0.0` per impostazione predefinita e `max` `10.0`, e un giocatore senza punteggio conta come 0 |
| `dimensions`                | no           | elenco di ID o nomi di dimensione | nessuno     | Offerto solo mentre il villico si trova in una di queste dimensioni, per nome, come `the_nether`, o per ID completo, come `minecraft:the_nether`                                                                                                                                               |
| `environments`              | no           | elenco di nomi di ambiente        | nessuno     | Offerto solo mentre uno di questi ambienti è attivo nella posizione del villico. È una condizione sullo scambio; l'elenco `trades` di un ambiente è un modo separato per dare al villico altri scambi                                                                                          |
| `seasons`                   | no           | elenco di nomi di stagione        | nessuno     | Offerto solo mentre la dimensione del villico è in una di queste stagioni                                                                                                                                                                                                                      |

`priceScale` cambia solo `buy`, mai `buySecondary`, e al costo scalato si applicano comunque anche la domanda e la reputazione del gioco. Il gioco distingue uno scambio condizionale dagli altri scambi del villico dalla sua professione e dai suoi oggetti (`buy`, `buySecondary` e `sell`), perciò dagli oggetti che nessun altro scambio di quella professione usa. Due scambi del pack con gli stessi oggetti: il secondo viene saltato e scritto nel log. I villici i cui scambi sono già stati generati li mantengono.

---

## Mercante errante

*crafting, bottino e scambi*

`<namespace>/wandering_traders/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

Il mercante errante ha due pool di scambi, uno generico e uno raro. Un file aggiunge scambi a uno dei due, e può prima rimuovere scambi, come fa un file di scambi dei villici.

```json
{
  "clear": [
    { "sells": "minecraft:sea_pickle" },
    { "rare": true, "buys": "minecraft:emerald" }
  ],
  "trades": [
    { "sell": { "item": "minecraft:diamond" }, "buy": { "item": "minecraft:emerald", "min": 8, "max": 12 }, "maxUses": 4, "rare": true },
    { "sell": { "item": "minecraft:bread", "min": 2 }, "buy": { "item": "minecraft:wheat", "min": 6 } }
  ]
}
```

| Chiave                  | Obbligatorio | Valore               | Predefinito | Cosa fa                                                                              |
| ----------------------- | ------------ | -------------------- | ----------- | ------------------------------------------------------------------------------------ |
| `trades`                | no           | elenco               | nessuno     | Scambi aggiunti al mercante errante                                                  |
| `trades[].sell`         | sì           | pila                 |             | Cosa dà il mercante: `item`, `min`, `max`, `nbt`, come in uno scambio di villico     |
| `trades[].buy`          | sì           | pila                 |             | Il primo oggetto di prezzo, scritto come `sell`                                      |
| `trades[].buySecondary` | no           | pila                 | nessuno     | Il secondo oggetto di prezzo, scritto come `sell`                                    |
| `trades[].maxUses`      | no           | intero               | `12`        | Volte in cui può essere usato prima di bloccarsi                                     |
| `trades[].xp`           | no           | intero               | `2`         | Esperienza che il giocatore guadagna per scambio                                     |
| `trades[].rare`         | no           | booleano             | `false`     | `true`: lo scambio entra nel pool raro; `false`: il pool generico                    |
| `trades[].requires`     | no           | elenco di mod        | nessuno     | Lo scambio viene saltato a meno che non siano tutti caricati                         |
| `clear`                 | no           | elenco               | nessuno     | Voci che rimuovono scambi, accanto a `trades` o al posto di esso                     |
| `clear[].rare`          | no           | booleano             | entrambi    | `true`: solo il pool raro; `false`: solo il pool generico; omesso: entrambi          |
| `clear[].requires`      | no           | elenco di mod        | nessuno     | La voce viene saltata a meno che non siano tutti presenti                            |
| `clear[].sells`         | no           | selettori di oggetti | nessuno     | Rimuove solo gli scambi il cui oggetto risultato corrisponde; gli altri restano      |
| `clear[].buys`          | no           | selettori di oggetti | nessuno     | Rimuove solo gli scambi con un oggetto di prezzo che corrisponde in uno dei due slot |

Svuotare rimuove gli scambi dati da vanilla e dagli altri mod, dopo che ogni mod ha aggiunto i propri e prima di quelli del pack. `sells` e `buys` accettano un nome o un elenco di nomi, come in uno svuotamento di villici, e un selettore che non corrisponde a nessun oggetto registra una riga nel log e quella voce non rimuove nulla. Le condizioni dei villici come `advancement` o `team` non si applicano a un mercante errante. Il gioco non può scegliere uno scambio raro da un pool vuoto, quindi quando gli svuotamenti lascerebbero il pool raro vuoto e nessuno scambio raro viene aggiunto, gli scambi rari restano e una riga di errore indica i file. Il pool generico può restare vuoto.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](03-blocks-and-items-2.md) · [Successivo →](05-creatures-and-hazards.md)
