[Indice](../../HOWTO.md#italiano) · [← Precedente](03-blocks-and-items-2.md) · [Successivo →](05-creatures-and-hazards-1.md)

# Crafting, bottino e scambi

## Blocchi e oggetti disattivati

*crafting, bottino e scambi*

`<namespace>/disabled/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Toglie blocchi e oggetti dal gioco senza annullarne la registrazione, quindi i mondi mantengono i loro id e basta eliminare il file per riavere tutto. I contenuti di vanilla, delle mod e dei pack sono trattati allo stesso modo, compresi i blocchi e gli oggetti del pack stesso, e disattivare un blocco disattiva il suo oggetto, proprio come disattivare un oggetto disattiva il suo blocco.

```json
{
  "requires": ["thermalfoundation"],
  "names": ["thermalfoundation:ore", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "dimensions": ["the_nether"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Chiave           | Obbligatorio | Valore                                     | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------- | ------------ | ------------------------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | no           | elenco di nomi di blocchi e oggetti        | nessuno     | Cosa viene disattivato. I metadati come terza parte, `"thermalfoundation:material:128"`, disattivano quel solo oggetto, e `:*` ogni metadato. Un nome che termina con `*` corrisponde a ogni nome che inizia con il resto. `"@tab:buildingBlocks"` corrisponde a ogni oggetto di quella scheda creativa, scritta con l'etichetta della scheda come testo sensibile alle maiuscole dopo `@tab:`; un'etichetta sconosciuta registra un errore che elenca le etichette note e non corrisponde a nulla. `"*"` da solo significa tutto                                                                           |
| `namespaces`     | no           | elenco di id di mod                        | nessuno     | Ogni blocco e oggetto della mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `oreDict`        | no           | elenco di nomi del dizionario dei minerali | nessuno     | Ogni oggetto registrato con quel nome, e il nome resta vuoto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `hideOnly`       | no           | `true` o `false`                           | `false`     | Con `true`, il file nasconde ciò che elenca solo in JEI e HEI. Quei blocchi e oggetti restano craftabili, piazzabili e utilizzabili                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `untag`          | no           | elenco di nomi di blocchi e oggetti        | nessuno     | Toglie gli oggetti elencati da ogni nome del dizionario dei minerali in una volta. Restano in gioco, a differenza di quelli disabilitati. I nomi si scrivono come in `names`                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `hideCategories` | no           | elenco di id di categorie JEI              | nessuno     | Categorie di ricette JEI da nascondere, con l'id che JEI dà alla categoria, come `minecraft.smelting` per le ricette di fornace. Ogni categoria elencata sparisce da JEI e HEI, con le sue ricette. Viene letto da ogni file, qualunque cosa dica `hideOnly`, e non cambia nulla per il gioco stesso. Un id che nessun plugin caricato registra viene segnalato come errore e la categoria resta visibile come prima. Non fa nulla senza JEI o HEI. Un pack che nasconde categorie senza un file di disattivazione può farlo in un [file di visualizzazione](10-other-mods.md#file-di-visualizzazione-jei). |
| `fluids`         | no           | elenco di nomi di fluidi                   | nessuno     | Ogni oggetto che contiene uno di questi fluidi, come un secchio pieno, un oggetto serbatoio o una tanica, è disattivato come un oggetto elencato: non può essere usato, piazzato o raccolto, e il fluido non può esserne versato. I nomi sono nomi di fluidi di 1.12.2 come `lava`; uno che non è un fluido registrato viene registrato nel log come errore                                                                                                                                                                                                                                                 |
| `dimensions`     | no           | elenco di dimensioni                       | nessuno     | Limita ciò che il file disattiva per uso, piazzamento, raccolta e pulizia a queste dimensioni, per id come `-1` o per nome come `the_nether`. Ricette, bottini e scambi restano disattivati ovunque. Un file senza questo campo disattiva ovunque                                                                                                                                                                                                                                                                                                                                                           |
| `requires`       | no           | elenco di id di mod                        | nessuno     | Il file viene saltato a meno che ogni mod indicata sia caricata. Le voci `config:` e `file:` funzionano come ovunque altrove                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `withPlacedForm` | no           | `true` o `false`                           | `false`     | `true` disattiva anche, per ogni oggetto che questo file seleziona, l'oggetto in cui viene piazzato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `bridges`        | no           | `true` o `false`                           | `false`     | `true` rimuove anche le voci disattivate dalle macchine raggiunte da un [ponte di ricette](#ricette-delle-macchine). Un file che lo imposta lo attiva per ogni file di disattivazione                                                                                                                                                                                                                                                                                                                                                                                                                       |

Un blocco o un oggetto disattivato:

- scompare da ogni scheda creativa e dalla scheda di ricerca, e viene nascosto in JEI e HEI
- non ha alcuna ricetta che lo produca o lo usi: sparisce ogni ricetta di crafting che lo ha come risultato, e anche ogni ricetta di crafting con uno slot che solo lui può riempire, insieme a ogni ricetta della fornace che lo cuoce o che cuoce in esso. Una ricetta con uno slot che accetta anche altro resta com'è, e uno slot del dizionario dei minerali perde semplicemente quell'oggetto insieme al nome
- viene tolto da ogni nome del dizionario dei minerali
- viene tolto da ogni estrazione di bottino, da bauli, mob e pesca allo stesso modo, dai drop dei blocchi e dagli scambi dei villici, e una pila di esso lasciata cadere sparisce
- non può essere piazzato, usato, brandito né raccolto, e la pila in mano viene eliminata quando un giocatore ci prova
- viene eliminato ovunque compaia una sua pila: dall'inventario e dal baule di Ender del giocatore al login e ogni secondo dopo, da qualsiasi contenitore quando un giocatore lo apre, da bauli e altri inventari quando si carica il loro chunk, e da un deposito di Ender del pack al login e ogni volta che viene aperto o raggiunto dall'automazione. La pulizia copre anche ciò che tengono mob ed entità, controllato quando entrano nel mondo o quando si carica il loro chunk: cornici per oggetti, equipaggiamento di armature e mob, bauli nei minecart, inventari di cavalli e villici e lo storage di entità del pack, che rifiuta anche di prendere dall'automazione una pila disattivata
- viene rimosso dal mondo dove è piazzato: ogni suo blocco diventa aria, insieme alla sua entità blocco, man mano che il chunk si carica e di nuovo quando il chunk e i suoi vicini sono popolati, quindi un blocco in cui la generazione del mondo decora viene pulito anche lui
- non viene mai piazzato da una reazione di fluidi o da uno scambio di durezza `becomes`: una reazione o uno scambio che piazzerebbe un blocco disattivato non piazza nulla, e il log lo indica all'avvio

Per sostituire i blocchi piazzati con qualcos'altro invece di rimuoverli, dai loro una riga `blockReplacements` come `thermalfoundation:ore=minecraft:stone` nel template del mondo, vedi [Sostituzioni](09-control-2.md#sostituzioni). Un blocco che il processo di sostituzione cambia viene lasciato a quest'ultimo. Le ricette che un'altra mod tiene dentro le proprie macchine appartengono a quella mod e non vengono toccate, tranne quelle che un ponte di ricette raggiunge quando `bridges` è `true`. I file vengono letti una sola volta all'avvio, e `content.disabled` nella configurazione disattiva la cartella, cosa che richiede un riavvio.

Per svuotare un nome del dizionario dei minerali lasciando in gioco i suoi oggetti, usa invece `"-name": ["*"]` in un file del [dizionario dei minerali](03-blocks-and-items-2.md#dizionario-dei-minerali).

## Blocchi degli oggetti

*crafting, bottino e scambi*

`<namespace>/item_locks/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Nasconde gli oggetti dalle schede creative, dalla ricerca creativa e da JEI di un giocatore finché non ottiene un progresso.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "recipes": true,
  "tooltip": "Reserved for the miners team",
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Chiave                                                                                                  | Obbligatorio | Valore                                     | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                            |
| ------------------------------------------------------------------------------------------------------- | ------------ | ------------------------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`                                                                                           | no           | `namespace:path`                           | nessuno     | Il progresso che un giocatore deve aver ottenuto perché questi oggetti gli vengano mostrati. Un file senza questo campo né una delle chiavi di condizione sotto resta bloccato per tutti, e così fa uno che nomina un progresso che nessun pack definisce; il log lo dice all'avvio del server                                                                     |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no           | come in un blocco delle ricette            | nessuno     | La condizione che il giocatore deve soddisfare, verificata come per un blocco delle ricette. Con `advancement` impostato, il giocatore deve soddisfare entrambi                                                                                                                                                                                                    |
| `data`                                                                                                  | no           | oggetto o elenco di oggetti                | nessuno     | Controlli dei dati sincronizzati che il giocatore deve soddisfare, scritti come il `data` di un cancello di spawn. Ogni controllo deve valere                                                                                                                                                                                                                      |
| `worn`                                                                                                  | no           | nome dell'oggetto                          | nessuno     | Un oggetto che il giocatore deve indossare in uno slot di armatura, o in uno slot di Baubles quando Baubles è installato                                                                                                                                                                                                                                           |
| `gate`                                                                                                  | no           | id del cancello                            | nessuno     | Un [cancello](03-blocks-and-items-1.md#porte-botole-e-cancelli) che il giocatore deve aver sbloccato. Un cancello che nessuno definisce non si apre mai                                                                                                                                                                                                            |
| `names`                                                                                                 | no           | elenco di nomi di oggetti                  | nessuno     | Cosa viene bloccato. I metadati come terza parte, `"thermalfoundation:material:128"`, bloccano quel solo oggetto, e `:*` ogni metadato. Un nome che termina con `*` corrisponde a ogni nome che inizia con il resto. `"@tab:buildingBlocks"` corrisponde a ogni oggetto di quella scheda creativa, come nel file di disattivazione. `"*"` da solo significa tutto  |
| `namespaces`                                                                                            | no           | elenco di id di mod                        | nessuno     | Ogni oggetto della mod                                                                                                                                                                                                                                                                                                                                             |
| `oreDict`                                                                                               | no           | elenco di nomi del dizionario dei minerali | nessuno     | Ogni oggetto registrato con quel nome                                                                                                                                                                                                                                                                                                                              |
| `fluids`                                                                                                | no           | elenco di nomi di fluidi                   | nessuno     | Ogni oggetto che contiene uno di questi fluidi, come un secchio pieno o un oggetto serbatoio. I nomi sono nomi di fluidi di 1.12.2 come `lava`                                                                                                                                                                                                                     |
| `recipes`                                                                                               | no           | `true` o `false`                           | `false`     | `true` blocca anche il crafting: una ricetta di crafting il cui risultato è uno di questi oggetti mostra uno slot del risultato vuoto mentre il blocco è chiuso per quel giocatore, come fa un [blocco delle ricette](#blocchi-delle-ricette). Un giocatore che ha soddisfatto il blocco crea come al solito                                                       |
| `tooltip`                                                                                               | no           | testo                                      | nessuno     | Una riga aggiunta al tooltip di un oggetto bloccato mentre fallisce la condizione `team`, `notTeam`, `anyTeam` o di punteggio del giocatore. Il client vede sempre le squadre e un punteggio solo quando lo scoreboard ha inviato quell'obiettivo, quindi un blocco che attende `tag`, `dietAtLeast`, `data`, `worn`, `gate` o un progresso non mostra alcuna riga |
| `requires`                                                                                              | no           | elenco di id di mod                        | nessuno     | Il file viene saltato a meno che ogni mod indicata sia caricata. Le voci `config:` e `file:` funzionano come ovunque altrove                                                                                                                                                                                                                                       |
| `message`                                                                                               | no           | testo o `card:<id>`                        | nessuno     | Testo semplice, non una chiave di lingua, mostrato in rosso con i soliti segni di testo (grassetto, corsivo, codice) sopra la barra rapida quando il blocco impedisce un crafting, quindi solo con `recipes` impostato su `true`, al massimo una volta ogni 2 secondi. `card:<id>` mostra invece quella scheda                                                     |
| `withPlacedForm`                                                                                        | no           | `true` o `false`                           | `false`     | `true` blocca anche, per ogni oggetto che questo file seleziona, l'oggetto in cui viene piazzato                                                                                                                                                                                                                                                                   |

Un oggetto bloccato resta nascosto dalle schede creative del giocatore, dalla ricerca creativa e da JEI finché quel giocatore non ha ottenuto il progresso e soddisfa ogni condizione impostata nel file. Un file con condizioni e senza progresso si apre appena queste valgono. Funziona per giocatore, e il server dice a ogni client quali blocchi sono aperti per quel giocatore. Una lista JEI aperta si aggiorna al cambio di schermata successivo. Un blocco cambia solo ciò che mostrano le liste: l'uso è trattenuto dai [Blocchi delle ricette](#blocchi-delle-ricette) e da `anvils`, e [Blocchi e oggetti disattivati](#blocchi-e-oggetti-disattivati) toglie un oggetto dal gioco per tutti. Più file si sommano, e un oggetto che corrisponde a due file richiede entrambi i progressi. Un file che non seleziona alcun oggetto viene saltato, e il log lo segnala. `content.itemLocks` nella configurazione disattiva la cartella. Il tooltip mostra dove l'oggetto è visibile, come nell'inventario di un giocatore; un oggetto chiuso resta nascosto dalle schede creative, dalla ricerca e da JEI.

## Pesi degli oggetti

*crafting, bottino e scambi*

`<namespace>/weights/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Dà agli oggetti un peso portato e un limite di carico, e rallenta il giocatore a gradini man mano che il carico supera quel limite. La funzione è disattivata finché non è caricato nessun peso, e `content.weights` nella configurazione su `false` la disattiva a sua volta.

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
    { "worn": ["mypack:strap_belt", "mypack:pack_frame:*", "#itemBelt"], "add": 25 },
    { "team": "porters", "data": { "name": "quest.stage", "atLeast": 2 }, "add": 10 }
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
  "hud": { "show": "tiers", "inventory": true, "anchor": "hotbar", "x": 0, "y": 0, "actionBar": false },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone:*"], "weight": 1.5 },
    { "oreDict": ["blockIron"], "weight": 8 },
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
| `wornFactor`      | no           | numero da 0 in su         | `1.0`       | Quota degli slot di armature e Baubles che conta                                                                                   |
| `creative`        | no           | booleano                  | `false`     | `true`: i giocatori in creativa sono appesantiti. `false`: non lo sono. Gli spettatori non lo sono mai                             |
| `tooltip`         | no           | booleano                  | `true`      | `true`: i tooltip degli oggetti mostrano i pesi, vedi sotto. `false`: non li mostrano                                              |
| `hud`             | no           | oggetto                   | vedi sotto  | La barra del peso e la riga dell'inventario, vedi sotto                                                                            |
| `items`           | no           | elenco di voci oggetto    | nessuno     | Il peso di ogni oggetto o gruppo, vedi sotto                                                                                       |

`items` è un elenco di voci. Ognuna prende `weight` (un numero da 0 in su, obbligatorio; una voce senza viene saltata con una riga nel log) e almeno un modo per scegliere gli oggetti: `names` (le stesse forme del resto: `namespace:name`, `namespace:name:meta`, `namespace:name:*` per ogni metadato, e un `*` finale per ogni nome che inizia con il resto; un nome di blocco pesa il suo oggetto), `namespaces` (ogni oggetto della mod) oppure `oreDict` (ogni oggetto registrato sotto quel nome). Quando più regole corrispondono a un oggetto, vince la più specifica, in quest'ordine: la chiave `weight` nel file dell'oggetto, del blocco o di un override; una voce `names` con metadati; una voce `names`; `oreDict`; `namespaces` o un prefisso `*` finale; e `default`.

`bonuses` è un elenco di voci che aggiungono ciascuna `add` al limite finché vale una condizione. `add` è un numero, obbligatorio, e può essere negativo. `advancement` (`namespace:path`) vale quando il giocatore l'ha ottenuto, e `worn` (un elenco di nomi di oggetti) vale mentre uno di essi è indossato in uno slot di armatura, di mano secondaria o di Baubles, e accetta le stesse forme di `names` in `items`: `namespace:name:meta`, `namespace:name:*`, un `*` finale e `#oreName` per un nome del dizionario dei minerali. Una voce che imposta `advancement` e `worn` vale quando ne vale una delle due. `data` (controlli dei dati sincronizzati, scritti come il `data` di un cancello di spawn) e le chiavi di condizione `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` e `dietCount` (come in un blocco delle ricette) devono valere anch'essi, e una voce che imposta solo queste conta mentre valgono. Una voce senza nessuna di queste condizioni viene saltata, e il log lo dice. Un `advancement` che nessun pack definisce viene segnalato nel log all'avvio del server e dopo un refield, e quel bonus non si applica mai.

`tiers` è un elenco di gradini, ordinati per `above`, che è un multiplo di `limit` (`0.75` significa il 75 per cento). Vale il livello più alto raggiunto, e i livelli non si sommano. Ogni gradino prende `above` (un numero sopra 0, obbligatorio), `speed` (da -1 a 0, predefinito `0`, la variazione della velocità di movimento, quindi `-0.25` è il 25 per cento più lento), `sprint` (booleano, predefinito `true`, `false` impedisce di correre), `jump` (booleano, predefinito `true`, `false` impedisce di saltare), `exhaustion` (un numero da 0 in su, predefinito `0`, esaurimento extra della fame al secondo), `effects` (un elenco degli stessi oggetti che gli effetti del cibo accettano, mantenuti mentre il giocatore è nel livello e rinnovati ogni 2 secondi, con le particelle nascoste) `color` (un colore esadecimale come `FF8800`, predefinito `FFFFFF`, il colore della barra del peso mentre il giocatore è nel livello), e `message` (testo o una chiave di lingua, mostrato nella barra delle azioni quando il giocatore entra nel livello).

Cosa vede il giocatore: con `tooltip` impostato a `true`, il tooltip di un oggetto termina con una riga grigia con il suo peso, più il peso dell'intera pila quando ce n'è più di una, e un contenitore portato aggiunge una riga con il peso del suo contenuto. `hud` accetta `show` (`never`, `tiers` o `always`, predefinito `tiers`, che mostra la barra solo quando si raggiunge il primo livello) e `inventory` (booleano, predefinito `true`, una riga con il totale e il limite sotto la finestra dell'inventario). `anchor` indica dove si trova la barra: `hotbar` (il predefinito, a destra della barra rapida), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` o `bottom_right`. `x` e `y` (numeri interi, predefinito `0`) la spostano in pixel della GUI, `x` a destra e `y` in basso; nulla viene limitato, quindi una barra spostata fuori dallo schermo non si vede. È piena a `limit` per `hardLimit` (a `limit` senza `hardLimit`) e prende il `color` del livello corrente. Nulla di tutto questo viene disegnato finché l'opzione di configurazione `vanillaClients` è `true`. `actionBar` (booleano, predefinito `false`) è l'unica chiave di `hud` che i client vanilla vedono: con `true`, il server mette una riga nella barra delle azioni ogni volta che cambia il livello del giocatore, come `Steve carries 62.500 of 50.000, tier 2, speed 0.0750`, che è la riga stampata da `/rdplserver weight`.

`hardLimit` rifiuta gli oggetti che porterebbero il giocatore oltre `limit` per `hardLimit`. Con `pickup` o `both`, un giocatore raccoglie da una pila lasciata a terra solo quanto ci sta, il resto resta a terra e la barra delle azioni indica che è troppo pesante. Con `take` o `both`, un clic che porterebbe il giocatore oltre il tetto viene rifiutato e nulla si sposta: prelevare da una cassa o da un altro contenitore, dall'output di un tavolo da lavoro o di un forno, oppure da un contenitore portato aperto (in proporzione a `containerFactor`, quindi mai con `1`). Un clic sinistro o uno shift-clic pesa l'intera pila, un clic destro metà di essa arrotondata per eccesso, e la barra delle azioni indica che è troppo pesante. Non verificato: uno shift-clic sull'output di un tavolo da lavoro pesa solo la prima creazione, e uno slot di un altro mod che sovrascrive `canTakeStack` senza chiamare l'originale, come lo `SlotItemHandler` di Forge usato da molti blocchi di stoccaggio modded, o uno slot di Baubles. `stackBudget` imposta la dimensione massima della pila di ogni oggetto a `stackBudget` diviso per il suo peso, arrotondato per difetto, mai sotto `stackBudgetMin` e mai sopra la dimensione massima propria dell'oggetto. Un oggetto con più pesi nei metadati usa il più pesante; gli oggetti danneggiabili, quelli che si impilano già a 1 e quelli che pesano 0 mantengono la loro dimensione massima della pila. `/give` e gli altri comandi rifiutano poi una quantità superiore alla nuova dimensione massima della pila.

Cosa conta come portato: l'inventario principale e la barra rapida, la mano secondaria, la pila sul cursore, gli slot di armatura e Baubles (per `wornFactor`), un blocco portato con la funzione di trasporto di RDPL, e i contenitori portati secondo quanto permette `countContents`. Un baule aperto, il baule del Ender e gli oggetti a terra non contano. `countContents` accetta `none` (solo l'oggetto contenitore), `rdpl` (borse e oggetti contenitore di RDPL) oppure `all` (anche qualsiasi altro oggetto portato che contiene oggetti, come uno shulker box o lo zaino di un'altra mod, tramite un item handler o un `BlockEntityTag` con una lista `Items`, annidato fino a 3 livelli). `containerFactor` imposta la quota del contenuto di un contenitore che conta.

I valori sono tenuti in millesimi. Il totale si aggiorna alla raccolta, al lancio, alla creazione, alla fusione, all'uso, al piazzamento, all'apertura e chiusura di un contenitore, al login, alla rinascita, al cambio di dimensione e ai progressi, e viene controllato anche ogni mezzo secondo. Un valore errato registra un errore che nomina il file e viene ignorato. Gli operatori possono leggere il totale di un giocatore con `/rdplserver weight [player]`. La velocità è un modificatore di attributo e non richiede una mod sul client, quindi i pesi funzionano con i client vanilla.

## Ricette e combustibili della fornace

*crafting, bottino e scambi*

`<namespace>/furnace/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Aggiunge e rimuove ricette di cottura.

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
    { "smelted": "minecraft:sponge:1", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
  ]
}
```

Un file può avere `requires`, un elenco di id di mod, namespace di pack o opzioni `config:` che devono essere presenti; altrimenti il file viene saltato.

Voci sotto `add`:

| Chiave       | Obbligatorio | Valore            | Predefinito | Cosa fa                                                                                                                            |
| ------------ | ------------ | ----------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | sì           | nome dell'oggetto | nessuno     | Cosa entra. Un nome che inizia con `#` è un nome del dizionario dei minerali e aggiunge una ricetta per ogni oggetto sotto di esso |
| `output`     | sì           | nome dell'oggetto | nessuno     | Cosa esce                                                                                                                          |
| `count`      | no           | intero            | `1`         | Quanti ne escono                                                                                                                   |
| `experience` | no           | numero            | `0.0`       | Esperienza per cottura. Il minerale di ferro dà 0.7                                                                                |
| `time`       | no           | int, tick         | `200`       | Quanto dura una fusione, almeno 1                                                                                                  |

Un'aggiunta il cui input viene già fuso da qualcosa viene ignorata, e il log indica in cosa quell'input viene fuso ora; rimuovi quella ricetta nello stesso file per sostituirla. Fa eccezione un'aggiunta con lo stesso input e output di una ricetta esistente e un `time` diverso da 200, che imposta solo il tempo di quella ricetta.

Le voci sotto `remove` sono o un semplice nome di oggetto, che rimuove ogni ricetta che lo produce, oppure un oggetto che indica `input`, `result` o entrambi per restringere la scelta. Un `input` che inizia con `#` è un nome del dizionario dei minerali e rimuove le ricette di ogni oggetto sotto di esso. Una rimozione che non indica nessuno dei due viene saltata, e il log lo segnala.

`fuel_conversions` è un elenco di regole per lo slot del combustibile: quando una fornace finisce di fondere un `smelted` con `fuel` in quello slot, l'intero contenuto dello slot viene sostituito da un oggetto `leaves`, come una spugna bagnata con un secchio vuoto lascia un secchio d'acqua. Vince la regola successiva.

| Chiave    | Obbligatorio | Valore                            | Predefinito | Cosa fa                                      |
| --------- | ------------ | --------------------------------- | ----------- | -------------------------------------------- |
| `smelted` | sì           | nome dell'oggetto, nome `#` o `*` | nessuno     | Cosa deve essere fuso                        |
| `fuel`    | sì           | nome dell'oggetto, nome `#` o `*` | nessuno     | Cosa deve essere nello slot del combustibile |
| `leaves`  | sì           | nome dell'oggetto                 | nessuno     | Cosa contiene lo slot del combustibile dopo  |

`<namespace>/fuels/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "oreDict": "gemRuby", "burnTime": 800 }
  ]
}
```

| Chiave     | Obbligatorio | Valore                           | Predefinito | Cosa fa                                  |
| ---------- | ------------ | -------------------------------- | ----------- | ---------------------------------------- |
| `item`     | uno dei due  | nome dell'oggetto                | nessuno     | L'oggetto che brucia                     |
| `oreDict`  | uno dei due  | nome del dizionario dei minerali | nessuno     | Tutto ciò che sta sotto quel nome brucia |
| `burnTime` | sì           | intero, tick                     | `0`         | Il carbone è 1600, un'asse 300           |

## Eliminazioni di ricette

*crafting, bottino e scambi*

`<namespace>/recipe_removals/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Elimina ricette di crafting, e altri tipi di ricetta come descrivono `types` e le chiavi sotto. Una ricetta viene tolta quando un solo selettore la corrisponde, oppure, con `match` impostato su `all`, quando la corrispondono tutte le chiavi che il file elenca.

```json
{
  "names": ["minecraft:bow", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "inputs": ["minecraft:string", "#plankWood"],
  "regex": ["^minecraft:.*_slab$"],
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

Un nome di oggetto in `inputs` può essere anche `@tab:` seguito dall'etichetta di una scheda creativa, che vale per ogni oggetto di quella scheda (`outputs` non lo accetta). Questo rimuove ogni ricetta che usa un oggetto della scheda blocchi da costruzione:

```json
{
  "inputs": ["@tab:buildingBlocks"]
}
```

`outputNbt` sceglie una ricetta dal NBT del suo risultato, e `grid` dalla disposizione in cui viene craftata. Questo file rimuove la ricetta della torcia con forma:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "minecraft:coal", "S": "#stickWood" } }
}
```

Questa rimuove le ricette il cui risultato porta il tag:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Chiave            | Obbligatorio | Valore                    | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ----------------- | ------------ | ------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | no           | elenco di stringhe        | nessuno     | Id di mod, namespace del pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                                                                                                                                                                                                        |
| `includeScripted` | no           | booleano                  | `false`     | `true`: questo file rimuove anche le ricette risparmiate elencate sotto; `false`: restano                                                                                                                                                                                                                                                                                                                                                                                                     |
| `names`           | no           | elenco                    | nessuno     | Nomi di ricette da eliminare. Un `*` finale corrisponde a ogni nome che inizia con quel testo                                                                                                                                                                                                                                                                                                                                                                                                 |
| `namespaces`      | no           | elenco                    | nessuno     | Ogni ricetta di questi namespace                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `outputs`         | no           | elenco di nomi di oggetti | nessuno     | Ogni ricetta che produce uno di questi oggetti. Un nome che inizia con `#` è un nome del dizionario dei minerali e corrisponde a ogni ricetta il cui risultato vi appartiene                                                                                                                                                                                                                                                                                                                  |
| `inputs`          | no           | elenco di nomi di oggetti | nessuno     | Ogni ricetta con un ingrediente in cui rientra uno di questi oggetti. Un nome che inizia con `#` è un nome del dizionario dei minerali                                                                                                                                                                                                                                                                                                                                                        |
| `regex`           | no           | elenco di testi           | nessuno     | Un'espressione regolare Java che corrisponde a una parte qualsiasi del nome della ricetta (trovata, non una corrispondenza completa; ancorala con `^` e `$`), come `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                         |
| `types`           | no           | elenco                    | nessuno     | Su 1.12.2 indica i tipi di ricetta: `minecraft:crafting` (con e senza forma), `minecraft:smelting`, `minecraft:brewing` (ricette di brewing di Forge e le miscele vanilla), `minecraft:anvil` (lavori sull'incudine del pack), un id di ponte come `ie:crusher`, o un glob come `ie:*`. `*` e `minecraft:*` non raggiungono mai fusione, brewing o anvil, quindi questi vanno nominati. Con `match` su `any` seleziona interi tipi; con `all` restringe le altre chiavi ai tipi elencati      |
| `paths`           | no           | elenco                    | nessuno     | Non disponibile su 1.12.2, che legge gli ingredienti dall'oggetto ricetta. Il log lo segnala una volta per file e la chiave viene ignorata                                                                                                                                                                                                                                                                                                                                                    |
| `groups`          | no           | elenco di testi           | nessuno     | Ogni ricetta il cui testo `group` è uno di questi                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `match`           | no           | `any` o `all`             | `any`       | `any`: una ricetta viene selezionata quando corrisponde a una chiave qualsiasi dell'elenco. `all`: solo quando corrisponde a tutte; all'interno di una chiave basta uno dei suoi valori. Qualsiasi altro valore scrive una riga nel log e non seleziona nulla. Ogni file mantiene il proprio `match`                                                                                                                                                                                          |
| `outputNbt`       | no           | testo SNBT                | nessuno     | Ricette il cui risultato contiene questo NBT. Corrispondenza parziale, quindi il risultato può contenerne di più. Funziona da solo; con altre chiavi accanto, devono valere tutte                                                                                                                                                                                                                                                                                                             |
| `grid`            | no           | oggetto o elenco          | nessuno     | Ricette craftate in questo modo. Un oggetto con `pattern` e `key` è una disposizione con forma della stessa dimensione, accettata anche la forma speculare, con uno spazio come slot vuoto. Un elenco è una disposizione senza forma con lo stesso conteggio. Ogni cella è `mod:item`, `mod:item:meta` o `#ore` e deve coincidere con ciò che lo slot accetta. Non corrisponde mai a voci di fornace, brewing, anvil o ponte. Funziona da solo; con altre chiavi accanto, devono valere tutte |

Un selettore con soli `types` funziona in `recipe_removals`, nell'ambito di uno scambio, nelle riscritture delle ricette e nei tooltip dei blocchi delle ricette. Un pacchetto che su 1.12.2 elencava `types` lo vedeva ignorato; ora seleziona interi tipi con `any` e li restringe con `all`. In un ponte di macchina, un testo di input o output senza `:` è il nome di un fluido, e `gas:<name>` indica un gas di Mekanism. Un blocco in una ricetta, come l'input del Pure Daisy, corrisponde come il suo oggetto oppure per nome del fluido quando è un fluido come l'acqua. Un selettore che nomina un id di ponte in `types` rimuove anche le ricette di macchina di quel ponte, e il riepilogo le conta separatamente dalle ricette di crafting.

Le ricette registrate da un altro mod dopo quelle di questo mod, e quelle di CraftTweaker, KubeJS e GroovyScript, sono risparmiate dalla rimozione e dal blocco delle ricette. Un file con `includeScripted` impostato a `true` le rimuove anche; il blocco delle ricette continua a risparmiarle. Una ricetta che il selettore non riesce a leggere, come una ricetta di un altro mod che genera un errore mentre viene letta, viene saltata con una riga nel log e non viene selezionata.

## Scambi di ricette

*crafting, bottino e scambi*

`<namespace>/recipe_swaps/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Sostituisce un oggetto con un altro nelle ricette di crafting e di fornace, senza riscrivere ogni ricetta a mano.

```json
{
  "requires": ["thermalfoundation"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermalfoundation:material:128"], "oreDict": ["ingotTin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermalfoundation:material:801",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermalfoundation:*"], "namespaces": ["tconstruct"], "regex": ["^minecraft:.*_bow$"], "inputs": ["#plankWood"] }
    }
  ]
}
```

Un file che imposta i resti al posto degli scambi:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Chiave      | Obbligatorio                                                                                          | Valore              | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                             |
| ----------- | ----------------------------------------------------------------------------------------------------- | ------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | no                                                                                                    | elenco di id di mod | nessuno     | Il file viene letto solo se sono caricate tutte queste mod                                                                                                                                                                                                                                          |
| `swaps`     | sì, a meno che il file non abbia `remainder`, `transfer`, `template`, `edit`, `script` o `scriptFile` | elenco              | nessuno     | Gli scambi, applicati in ordine                                                                                                                                                                                                                                                                     |
| `transfer`  | no                                                                                                    | oggetto             | nessuno     | Un file con `transfer` e un oggetto `recipes`, senza `swaps`, fa sì che le ricette di crafting indicate trasportino dati dalla griglia al risultato, come descritto sotto Transfer più avanti                                                                                                       |
| `remainder` | no                                                                                                    | elenco              | nessuno     | Un file con `remainder` e un oggetto `recipes`, senza `swaps`, stabilisce cosa lasciano nella griglia le ricette di crafting indicate, al posto di ciò che lasciavano prima; le voci sono descritte più sotto. `recipes` accetta i selettori di [Eliminazioni di ricette](#eliminazioni-di-ricette) |

Voci sotto `remainder`:

| Chiave       | Obbligatorio        | Valore                                          | Predefinito | Cosa fa                                                                                                                                           |
| ------------ | ------------------- | ----------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sì                  | nome dell'oggetto o nome `#`                    | nessuno     | L'ingrediente consumato a cui si applica la voce                                                                                                  |
| `returns`    | in modalità `fixed` | nome dell'oggetto, `"self"`, `"none"` o oggetto | nessuno     | Cosa lascia. `"self"` equivale a `reuse` e `"none"` equivale a `none`; entrambi, e la forma a oggetto, contano solo in modalità `fixed`           |
| `slot`       | no                  | int                                             | ogni slot   | L'indice della griglia da 0, come nelle regole di crafting                                                                                        |
| `mode`       | no                  | `fixed`, `reuse`, `damage`, `none` o `destroy`  | `fixed`     | `fixed` lascia `returns`; `reuse` lascia l'ingrediente stesso; `damage` lo lascia danneggiato; `none` e `destroy` lasciano entrambi lo slot vuoto |
| `amount`     | no                  | int                                             | `1`         | Quanti vengono restituiti, nelle modalità `fixed`, `reuse` e `damage`. In modalità `fixed` senza di esso, vale il conteggio scritto in `returns`  |
| `damage`     | no                  | int                                             | `1`         | Danno aggiunto in modalità `damage`. Un oggetto oltre il suo massimo si rompe, e uno senza durabilità non cambia                                  |
| `nbt`        | no                  | testo SNBT                                      | nessuno     | Unito a ciò che viene restituito                                                                                                                  |

Voci sotto `swaps`:

| Chiave     | Obbligatorio | Valore            | Predefinito  | Cosa fa                                                                                                                                                                                                                                                                                                                                              |
| ---------- | ------------ | ----------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | sì           | oggetto           | nessuno      | Ciò che viene sostituito: `names` (con un valore di metadati come terza parte, `:*` per ognuno, o un `*` finale), `namespaces` e `oreDict`, le chiavi di [Blocchi e oggetti disattivati](#blocchi-e-oggetti-disattivati)                                                                                                                             |
| `to`       | sì           | nome dell'oggetto | nessuno      | Ciò che lo sostituisce, con un valore di metadati facoltativo come `thermalfoundation:material:128`. Un jolly o un oggetto sconosciuto salta la voce e il log lo segnala                                                                                                                                                                             |
| `output`   | no           | booleano          | `false`      | `true`: sostituisce anche `from` dove è ciò che una ricetta produce. Il conteggio resta. `false`: gli output restano invariati                                                                                                                                                                                                                       |
| `recipes`  | no           | oggetto           | ogni ricetta | Limita lo scambio alle ricette di crafting che il suo selettore sceglie, con le stesse chiavi e lo stesso `match` di [Eliminazioni di ricette](#eliminazioni-di-ricette). Una voce con `recipes` lascia in pace le ricette della fornace, che non hanno nome. Brewing e lavori sull'incudine vengono scambiati solo quando `recipes.types` li nomina |
| `types`    | no           | elenco            | nessuno      | Non letto direttamente su una voce di scambio in 1.12.2; indica i tipi in `recipes.types`. La voce funziona comunque per le ricette di crafting e di fornace, e il log dice `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                                                                                    |
| `except`   | no           | oggetto           | nessuno      | Esclude le ricette che seleziona: le chiavi di `recipes`, più `outputs`, i nomi di oggetti o nomi con `#` di ciò che una ricetta produce                                                                                                                                                                                                             |
| `to` + NBT | no           | stringa           | nessuno      | `to` può portare NBT dopo il nome, come `mod:sword{Tier:2}`. Uno slot sostituito accetta allora solo oggetti con quell'NBT, e un risultato sostituito lo porta. 1.12.2 lascia invariati gli ingressi della fornace. Su 1.21.1 e 26.x ogni componente deve corrispondere esattamente                                                                  |
| `paths`    | no           | elenco            | nessuno      | Non letto su 1.12.2. La voce funziona comunque per le ricette di crafting e di fornace, e il log dice `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                                                                                                                                          |

Uno slot che accetta solo oggetti `from` diventa `to`. Uno slot che accetta anche altri oggetti li mantiene e accetta anche `to`, ma perde il suo legame con il dizionario dei minerali, quindi un oggetto aggiunto in seguito a quel nome non vi viene preso. Un oggetto nascosto nelle schede creative esce anche da uno slot così.

Su 1.12.2 un `to` che inizia con `#` è un nome dell'ore dictionary, quindi uno slot sostituito accetta ogni oggetto sotto di esso. Lascia invariati gli ingressi della fornace, e `output` viene segnalato nel log e ignorato insieme ad esso. Non può sostituire un risultato di brewing, né un reagente di brewing che non sia un oggetto.

Brewing e lavori sull'incudine vengono toccati solo quando `recipes.types` nomina `minecraft:brewing` o `minecraft:anvil`, e `output` scambia allora anche i loro risultati. Le miscele di pozioni restano come sono.

Un `to` che coincide con il proprio `from` viene mantenuto: gli altri oggetti di `from` vengono sostituiti, e uno slot che contiene solo `to` resta com'è. Un ingrediente di fornace non viene scambiato quando `to` è già l'ingrediente di un'altra ricetta, e il log nomina quella ricetta.

Gli scambi si applicano al termine del caricamento, dopo che le rimozioni e il blocco delle ricette hanno scelto le loro ricette, quindi continuano a giudicare una ricetta da ciò che produceva prima dello scambio. [Blocchi e oggetti disattivati](#blocchi-e-oggetti-disattivati) e i [blocchi delle ricette](#blocchi-delle-ricette) vedono la ricetta già scambiata.

Le ricette di crafting dei tipi vanilla e Forge, con e senza forma, vengono riscritte, insieme a quelle di fornace, alle macchine con ponte, e ai lavori di brewing e anvil quando nominati. Una ricetta di un'altra mod, del suo tipo, che nomina un oggetto sostituito viene lasciata com'è, e il log ne nomina il tipo una volta con un esempio di ricetta. Il log riassume poi: `Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`, e `Left N recipe(s) of N type(s) alone` quando ne restano.

Gli scambi riscrivono anche le ricette di macchina di un ponte ([Ricette delle macchine](#ricette-delle-macchine)). Uno scambio con `recipes` raggiunge un ponte solo se il suo `recipes.types` elenca l'id di quel ponte, mentre uno scambio senza limiti raggiunge ogni ponte. I nomi del dizionario dei minerali restano invariati e vengono registrati: una voce che ne nomina uno viene saltata, e il log dice `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`. Fluidi e gas non vengono mai riscritti e non vengono registrati. Il riepilogo conta le modifiche come `Replaced <n> item(s) in <n> entry(ies) of bridge <id>`.

Una riscrittura di ricette può cambiare anche le voci di macchina di un ponte, solo con `edit`. Ogni `path` è un membro della voce di macchina; un numero, un testo o un booleano esistente può essere impostato o sostituito con uno dello stesso tipo, non si aggiunge nulla, e `multiply` scala anche i conteggi degli stack. Un `template` o uno `script` rivolto a un ponte registra un errore e viene ignorato.

Transfer: un file che fa sì che il risultato mantenga i dati di un ingrediente e prenda parti di un altro:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Chiave   | Obbligatorio | Valore                                              | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                          |
| -------- | ------------ | --------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`   | sì           | `armor`, `tool`, `weapon`, nome di oggetto o `#ore` | nessuno     | L'ingrediente di cui il risultato mantiene i dati interi, danni compresi. `armor`, `tool` e `weapon` corrispondono per tipo di oggetto; un nome di oggetto o un nome del dizionario dei minerali con `#` corrisponde a quello                                                                                                                    |
| `source` | sì           | `book`, nome di oggetto o `#ore`                    | nessuno     | L'ingrediente da cui vengono prese le parti di `take`. `book` è un libro incantato, i cui incantesimi memorizzati contano come i suoi incantesimi                                                                                                                                                                                                |
| `take`   | sì           | elenco                                              | nessuno     | Le parti prese da `source`: `enchantments` si fondono sul risultato, vince il livello più alto, e un incantesimo che il risultato non può accogliere o che cozza con uno già presente viene saltato, come fa un'incudine; `name` imposta il nome personalizzato; `damage` imposta il danno; `nbt` unisce il resto del tag, senza gli incantesimi |

Il primo ingrediente corrispondente nella griglia viene usato per ciascuna parte, e i due devono stare in slot diversi. La ricetta viene avvolta, così l'anteprima dello slot del risultato, un clic normale e un clic con shift danno tutti lo stesso risultato, e un client vanilla lo vede dall'aggiornamento dello slot. Il log lo riassume: `Gave N crafting recipe(s) a transfer`.

Riscritture di ricette: un file in `recipe_swaps` che ha `template`, `edit`, `script` o uno di questi, anche insieme agli altri, senza bisogno di `swaps`, modifica le ricette tramite il loro JSON. Copre le ricette nominate dal suo limite `recipes` e dalla sua lista `types`, e quando sono forniti entrambi una ricetta deve corrispondere a entrambi. Su 1.12.2 una riscrittura raggiunge le ricette di crafting che vengono da un file di ricette: quelle vanilla, i file `assets/<mod>/recipes` di una mod e la cartella `recipes` del pack. Il JSON è quello delle ricette 1.12.2, quindi un risultato è `result.item`, `result.data` e `result.count`, e uno slot del dizionario dei minerali è `{ "type": "forge:ore_dict", "ore": "ingotIron" }`. Un oggetto con sottotipi, come la tintura, richiede `data` su ogni oggetto che un `template` scrive, come `"data": 0`; senza di esso la forma riscritta non si legge e la ricetta resta com'è.

Edit: un file che raddoppia il numero di risultati di ogni ricetta delle assi e ne imposta il gruppo.

```json
{
  "types": ["minecraft:crafting_shaped", "minecraft:crafting_shapeless"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_planks$"] },
  "edit": [
    { "op": "multiply", "path": "result.count", "by": 2 },
    { "op": "set", "path": "group", "value": "boards" }
  ]
}
```

Template: un file che sostituisce ogni ricetta nominata con una ricetta senza forma che mantiene il suo numero di risultati.

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.item}" }],
    "result": { "item": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

Script: un file che fa produrre 8 unità a ogni ricetta del bastone indicata.

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Chiave       | Obbligatorio              | Valore        | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------ | ------------------------- | ------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no                        | elenco di mod | nessuno     | Il file viene letto solo se sono caricate tutte queste mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `recipes`    | uno di questo e `types`   | oggetto       | nessuno     | Quali ricette, con le stesse chiavi e `match` di [Eliminazioni di ricette](#eliminazioni-di-ricette): `names` (un `*` finale corrisponde a ogni nome che inizia con quel testo), `namespaces`, `regex`, un elenco di espressioni verificate sull'id intero della ricetta, come `minecraft:iron_ingot`, dove conta una corrispondenza in un punto qualsiasi, e anche `outputs`, `inputs`, `groups` e `types`. Su 1.12.2 `inputs`, `outputs` e `groups` leggono la ricetta registrata, e `types` funziona come in [Eliminazioni di ricette](#eliminazioni-di-ricette). Una `regex` non valida viene registrata e il file viene saltato                                      |
| `types`      | uno di questo e `recipes` | elenco        | nessuno     | La stringa JSON `type` della ricetta, con un `*` finale per un prefisso, come nei `types` di uno scambio. Un tipo scritto senza namespace, come fa vanilla, conta nel namespace della ricetta, quindi `crafting_shaped` in un file vanilla è `minecraft:crafting_shaped`                                                                                                                                                                                                                                                                                                                                                                                                  |
| `template`   | no                        | oggetto       | nessuno     | La ricetta diventa questo oggetto. In ogni stringa, `{path}` viene sostituito con ciò che la vecchia ricetta contiene a quel percorso con punti, come `{result.item}` o `{ingredients.0.item}`. Una stringa che è solo un segnaposto prende il valore così com'è, che sia un numero, un testo, un oggetto o un elenco. Un segnaposto dentro un testo più lungo richiede un valore singolo, altrimenti la ricetta viene lasciata com'è e il log dice perché. Un percorso che manca nella vecchia ricetta lascia la ricetta com'è. Un template che non è un oggetto viene registrato e ignorato. Le condizioni della ricetta vengono mantenute quando il template non ne ha |
| `edit`       | no                        | elenco        | nessuno     | Modifiche apportate alla ricetta, in ordine. Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `script`     | no                        | testo         | nessuno     | JavaScript che modifica ogni ricetta corrispondente, vedi sotto. Non insieme a `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `scriptFile` | no                        | percorso      | nessuno     | Lo stesso, come percorso sotto `scripts/` nello stesso namespace, che termina con `.js`, vedi [Scripting](09-control-1.md#scripting)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

| Chiave `edit` | Obbligatorio          | Valore             | Predefinito | Cosa fa                                                                                                                                                                                                                   |
| ------------- | --------------------- | ------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`          | sì                    | testo              | nessuno     | `set` mette `value` su `path`, aggiungendolo se manca, purché la parte sopra esista. `replace` mette `value` su `path` e richiede che il percorso esista. `multiply` moltiplica il numero su `path` per `by`              |
| `path`        | sì                    | percorso con punti | nessuno     | Dove si trova nel JSON della ricetta, come `cookingtime`, `result.count` o `ingredients.0.item`. Un percorso con una parte vuota viene registrato e la modifica saltata                                                   |
| `value`       | per `set` e `replace` | qualsiasi JSON     | nessuno     | Cosa scrivere lì. Un `value` mancante viene registrato e la modifica saltata                                                                                                                                              |
| `by`          | per `multiply`        | numero             | nessuno     | Il fattore. Un `by` mancante o non numerico viene registrato e la modifica saltata                                                                                                                                        |
| `round`       | no                    | testo              | `nearest`   | Per `multiply` su un numero intero: `nearest`, `down` o `up`. Un numero positivo non arrotonda mai a 0, diventa 1. Un numero scritto con la virgola resta decimale. Ogni altro valore viene registrato e si usa `nearest` |

Uno script di riscrittura viene eseguito una volta per ogni ricetta corrispondente, dopo la lista `edit` e il `template` del file. Lo script deve valutarsi come funzione, quindi va messo tra parentesi come nell'esempio. La funzione riceve il JSON della ricetta come testo, nient'altro, e restituisce testo JSON o un oggetto, che diventa la ricetta. Una ricetta resta com'era prima dello script quando la funzione restituisce null o niente, restituisce qualcosa che non è un oggetto JSON, restituisce una ricetta che non si legge, o fallisce. Uno script che fallisce o supera 50 ms non viene richiamato fino al ricaricamento successivo, quindi le altre ricette di quel file restano come erano. Il log segnala ogni caso una volta per file e per ricaricamento: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, con `<why>` che vale `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` o `returned a recipe that does not parse`. Un file con sia `script` sia `scriptFile` viene registrato come `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; i suoi `edit` e `template` restano applicati.

Una modifica che non può essere applicata, perché il percorso manca per `replace` o `multiply` o il numero non è un numero, lascia quella ricetta com'è, e il log dice quale. Una ricetta la cui forma riscritta non si legge viene lasciata com'era, e il log dice `Left <recipe> alone, its rewritten form from <file> does not parse`. Una modifica con un `op` diverso da questi tre, o senza `path`, viene registrata e saltata. Il log riassume con `Edited N recipe(s) and rewrote N recipe(s) from a template`. Un file in `recipe_swaps` che non ha né `swaps`, né `template`, né `edit`, né `remainder`, né `transfer` viene registrato come privo di un array swaps. Impostare `swaps` a `false` nella configurazione `recipes` disattiva le riscritture insieme agli scambi. Una ricetta che nessun file di ricette ha creato, come una ricetta che una mod registra dal codice, quella di una mod di script o una delle ricette speciali di vanilla (tintura delle armature, fuochi d'artificio, clonazione di mappe e libri, stendardi, decorazione degli scudi, frecce con effetti, riparazione, colorazione delle shulker box), viene lasciata com'è, e il log dice `Left <recipe> alone, no recipe file made it` per ognuna che un limite `recipes` ha nominato. Le riscritture vengono eseguite prima degli scambi e prima delle rimozioni quando le ricette si registrano, e ogni file di riscrittura viene eseguito una volta all'avvio, quindi `before_swaps` non viene letto.

## Ricette delle macchine

*crafting, bottino e scambi*

Un ponte di ricette dice a RDPL come raggiungere la lista delle ricette della macchina di un'altra mod. È un file JSON in `<namespace>/recipe_bridges/`: RDPL legge la lista e chiama per riflessione il metodo add della mod. Un file `machine_recipes` aggiunge e toglie poi voci tramite un ponte, indicato con il suo id.

`<namespace>/machine_recipes/*.json`

Il nome del file lo scegli tu, si legge solo la cartella, e più file si sommano. Le voci finiscono nella lista propria della macchina: è così che un pacchetto cambia le ricette di una macchina di una mod, come il frantumatore di Immersive Engineering.

```json
{
  "bridge": "ie:crusher",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    { "output": "mypack:ruby_dust", "input": "mypack:ruby_ore", "energy": 6400 }
  ]
}
```

| Chiave     | Obbligatorio | Valore            | Predefinito | Cosa fa                                                                                                                                                                                                                                                           |
| ---------- | ------------ | ----------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bridge`   | sì           | id del ponte      | nessuno     | L'id del ponte di ricette, come `ie:crusher`. Un file senza uno viene registrato e ignorato                                                                                                                                                                       |
| `add`      | no           | elenco di oggetti | nessuno     | Una ricetta per oggetto. Ogni chiave è il nome di un argomento della chiamata `add` del ponte, come `output`, `input` ed `energy` per `ie:crusher`. Un argomento facoltativo può essere omesso                                                                    |
| `remove`   | no           | elenco di oggetti | nessuno     | Voci tolte dalla lista della macchina. Ogni oggetto indica `input`, `output`, o entrambi, con `shape` (`shaped` o `shapeless`) ed `exact` accanto, oppure è `{ "all": true }`, che svuota la lista. Un oggetto senza nessuno di questi viene registrato e saltato |
| `requires` | no           | elenco di testi   | nessuno     | Mod, namespace del pacchetto o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                             |

Un `remove` non richiede alcun metodo della mod: le voci corrispondenti vengono tolte dalla lista. `{ "all": true }` svuota l'intera lista prima degli altri `remove` del file e prima di ogni `add`, così un file può svuotare una macchina e aggiungere solo le proprie ricette. Un ricaricamento rimette ogni voce tolta. `{ "all": true }` svuota anche un ponte che usa un adattatore, come la tabella delle macchine di Thermal Expansion. Un file che nomina un ponte la cui mod manca viene saltato con una riga informativa.

```json
{
  "bridge": "mekanism:sawmill",
  "remove": [
    { "all": true }
  ],
  "add": [
    { "input": "minecraft:log", "primary": "minecraft:planks 0*6" }
  ]
}
```

Un `remove` può elencare più testi per `input` o `output`, ed `exact` rende la corrispondenza completa. Questo esempio rimuove solo le ricette dell'apotecario i cui ingredienti sono esattamente questi due petali:

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "input": ["#petalYellow", "#petalBrown"], "exact": true }
  ]
}
```

In `input` e `output` sono accettati un testo o un elenco di testi, e ogni testo di un elenco deve corrispondere alla ricetta. Con `exact: true` accanto, ogni selettore deve colpire uno slot e ogni slot della ricetta deve essere colpito da un selettore. `shape` limita la corrispondenza alle ricette di quella forma. Un gas si indica come `#gas:<nome>` o con il solo nome, un fluido con il solo nome, e una classe di entità con l'id di registro dell'entità, come `minecraft:zombie`. I token di ruolo `#<role>:<id>[:meta]`, come `#catalyst:`, `#additive:` o `#no_additive`, e i token di nome `#<nome>` corrispondono dove un ponte li espone; la sezione di ogni mod elenca i suoi token. `exact` fallisce su un ponte le cui voci espongono token di nome o di ruolo, perché un token occupa uno slot che nessun selettore di oggetto colpisce, quindi lì usare la forma a elenco.

Alcuni ponti di Immersive Engineering accettano argomenti extra o rispondono a una rimozione in un modo che vale la pena spiegare. Questo file aggiunge una ricetta del forno ad arco di tipo Lega, una ricetta della pressa a stampo che richiede 2 oggetti in input e un minerale dell'escavatore che funziona solo nell'Overworld e nel Nether:

```json
{
  "bridge": "ie:arc_furnace",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore", "time": 200, "energy": 512, "additives": [], "specialRecipeType": "Alloying" }
  ]
}
```

```json
{
  "bridge": "ie:metal_press",
  "remove": [{ "input": "immersiveengineering:mold:4" }],
  "add": [
    { "output": "minecraft:stick 0*4", "input": "minecraft:planks", "mold": "immersiveengineering:mold:2", "energy": 2400, "inputSize": 2 }
  ]
}
```

```json
{
  "bridge": "ie:excavator",
  "add": [
    { "name": "mypack_gold", "weight": 20, "failChance": 0.1, "ores": ["oreGold"], "chances": [1.0], "whitelist": [0, -1] }
  ]
}
```

`specialRecipeType` è il testo che il manuale e gli script di Immersive Engineering usano per la scheda del forno ad arco: `Alloying`, `Ores` o `Recycling`. `inputSize` è il numero di oggetti che la pressa prende dall'input. Su `ie:excavator`, `whitelist` elenca gli id di dimensione in cui il minerale può generarsi, e `blacklist` quelli in cui non può; senza nessuno dei due si applica la lista nera predefinita della mod. Un `remove` su `ie:metal_press` che nomina un oggetto stampo elimina ogni ricetta fatta con quello stampo, e un `remove` su `ie:blueprint` il cui `input` è un nome di categoria, come `components`, elimina ogni ricetta di quel blueprint. I combustibili del generatore diesel, i combustibili della trivella e le fonti di calore termoelettriche sono ponti separati:

```json
{
  "bridge": "ie:diesel_fuel",
  "remove": [{ "input": "biodiesel" }],
  "add": [{ "fuel": "lava", "burnTime": 100 }]
}
```

```json
{
  "bridge": "ie:thermoelectric",
  "add": [{ "source": "blockGold", "kelvin": 900 }]
}
```

`ie:diesel_fuel` prende il nome del fluido e il tempo di combustione per 1000 mB, `ie:drill_fuel` solo `fuel`, `ie:thermoelectric` un nome di dizionario dei minerali e una temperatura in Kelvin, e `ie:thermoelectric_item` scrive la fonte come oggetto, come `{ "item": "minecraft:magma" }`. Una rimozione nomina il fluido, il nome del minerale o l'oggetto allo stesso modo.

Immersive Petroleum e Immersive Technology hanno altri ponti che sono solo un fluido e uno o due numeri. Questo file aggiunge un giacimento che si forma solo nel Nether e fuori dai biomi freddi, un combustibile per generatori portatili, un lubrificante, un combustibile per motoscafi e un fluido che le tubazioni di Immersive Technology trattano come naturalmente pressurizzato:

```json
{
  "bridge": "immersivepetroleum:reservoir",
  "add": [
    { "name": "mypack_lava", "fluid": "lava", "minSize": 1000, "maxSize": 5000, "replenishRate": 100, "weight": 20, "dimensionWhitelist": [-1], "biomeBlacklist": ["cold"] }
  ]
}
```

```json
{
  "bridge": "immersivepetroleum:portable_generator_fuel",
  "add": [{ "fuel": "lava", "fluxPerTick": 150, "mbPerTick": 2 }]
}
```

```json
{
  "bridge": "immersivetech:pressurized_fluid",
  "remove": [{ "input": "fluegas" }],
  "add": [{ "fluid": "lava" }]
}
```

Su `immersivepetroleum:reservoir`, `dimensionWhitelist` e `dimensionBlacklist` sono elenchi di id di dimensione, e `biomeWhitelist` e `biomeBlacklist` elenchi di nomi di tipo di bioma, come `cold` o `hot`; una whitelist prevale sulla blacklist del suo tipo, e senza nessuna delle due il giacimento si forma ovunque. `immersivepetroleum:portable_generator_fuel` prende il fluido, il flusso prodotto per tick e i millibuckets usati per tick, `immersivepetroleum:motorboat_fuel` il fluido (`fuel`) e `mbPerTick`, e `immersivepetroleum:lubricant` il fluido (`lubricant`) e il suo `amount`, il numero che Immersive Petroleum tiene per esso. `immersivetech:pressurized_fluid` prende solo `fluid`. Una rimozione su questi quattro nomina il fluido in `input`; su un combustibile per generatori portatili toglie il combustibile dall'elenco dei combustibili validi.

Un ponte è a sua volta un file JSON. Questo esempio inventato raggiunge la lista di ricette di una mod di mulini:

```json
{
  "id": "mypack:mill",
  "requires": ["mypack"],
  "class": "com.example.mill.MillRecipes",
  "list": { "field": "RECIPES", "input": "input", "output": "output" },
  "add": { "method": "addRecipe", "args": ["output:stack", "input:ingredient", "energy:int?"] }
}
```

Un ponte con `inherit` può creare una ricetta corrispondente in un'altra macchina dopo che è stata aggiunta una ricetta del pack, come fa la mod stessa quando aggiunge la propria ricetta con l'ereditarietà. Il ponte dell'incudine Pyrotech incluso ha questa chiave:

```json
{
  "inherit": [
    {
      "when": "inherit",
      "into": "pyrotech:anvil",
      "from": "add",
      "transform": {
        "class": "com.codetaylor.mc.pyrotech.modules.tech.basic.init.recipe.AnvilIroncladRecipesAdd",
        "field": "INHERIT_TRANSFORMER"
      },
      "prefix": "granite_anvil",
      "if": { "tier": ["granite"] }
    }
  ]
}
```

| Chiave         | Obbligatorio  | Valore                      | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| -------------- | ------------- | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`           | sì            | testo `mod:name`            | nessuno     | L'id che i file `machine_recipes` nominano. Due pacchetti non possono definire lo stesso id; un file del pacchetto con l'id di un ponte incluso in RDPL sostituisce quello incluso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `requires`     | no            | elenco di testi             | nessuno     | Mod, namespace del pacchetto o opzioni `config:` che devono essere presenti. Altrimenti il ponte viene saltato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `class`        | sì            | nome di classe              | nessuno     | La classe che contiene il campo della lista e la chiamata add, con il nome completo. Una classe mancante, o che non può essere usata su questo lato, viene registrata e il ponte viene saltato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `add`          | no            | oggetto                     | nessuno     | La chiamata che aggiunge una ricetta. Ha `method` (un metodo di `class`) oppure `new` (un costruttore), esattamente uno, più `args`, la lista degli argomenti, e `then`, chiamate eseguite sull'oggetto restituito. Ogni chiamata in `then` ha un `method` e i propri `args`, oppure un `set` che nomina un campo pubblico di quell'oggetto e prende esattamente un argomento, che viene scritto nel campo. Una chiamata in `then` i cui argomenti facoltativi sono tutti omessi viene saltata                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `list`         | sì            | oggetto                     | nessuno     | Dove sono le ricette. `field` è un campo statico di `class`. `get` è un metodo senza argomenti chiamato su quel campo quando la lista si trova un passo più in là. `input` e `output` indicano i campi di ogni voce che ne contengono gli ingressi e le uscite, come testo o come elenco di testi. `key` è `input` o `field:<name>` ed è la chiave di un archivio a mappa, obbligatoria con `new`. `roles` dà i token di ruolo, come `{ "<role>": ["<path>", ...] }`: ogni percorso si legge come `input`, e ogni valore che raggiunge diventa un token di ingresso `<role>:<id>`, che un remove seleziona come `#<role>:<id>[:meta]`, così un ponte JSON può esporre parti che non hanno uno slot proprio. `by`, `kind` e `sort` sono descritti sotto questa tabella                                                                                                                                                                                                                                                                                                                                                                                                           |
| `refresh`      | no            | oggetto o elenco di oggetti | nessuno     | Una chiamata con `method` o `new` e `args`, eseguita dopo che il ponte cambia la sua lista, oppure un elenco di tali chiamate eseguite in ordine. Un errore viene registrato e la chiamata successiva viene comunque eseguita. Una chiamata può anche avere `each`, descritto sotto questa tabella                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `refresh_with` | no            | oggetto                     | nessuno     | Valori per gli argomenti della chiamata `refresh`, con i nomi usati in una voce di `machine_recipes`. Richiede `refresh`; senza di esso la chiave viene registrata e ignorata. `{ "refresh": { "method": "recalculateChances", "args": ["mute:boolean"] }, "refresh_with": { "mute": false } }` è il modo in cui un ponte passa un booleano alla sua chiamata di refresh                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `adapter`      | no            | testo                       | nessuno     | Un adattatore incorporato per nome, usato al posto di `class`, `add`, `list` e `refresh`. Gli adattatori sono `enderio_xml` (vedi Macchine Ender IO più sotto), `thermalexpansion_native` (macchine di Thermal Expansion), `chisel_native`, `draconicevolution_native` e `industrialforegoing_native` (le tre sezioni dopo Thermal Expansion), `appliedenergistics2_native` (macchine di Applied Energistics 2), `ic2classic_native` (macchine di IndustrialCraft 2 Classic), `extrautils2_native` (macchine di Extra Utilities 2), `botania_native` (Botania), `astralsorcery_native` (Astral Sorcery), `armorplus_native` (banchi di ArmorPlus), `avaritia_native` (tavolo da crafting estremo di Avaritia), `extendedcrafting_native` (tavolo di Extended Crafting e Ender Crafter), `betterwithmods_native` (incudine di Better With Mods), `pyrotech_native` (impostazioni di Pyrotech), `quarryplus_native` (Quarry Plus), `advancedmortars_native` (Advanced Mortars), `advancedrocketry_native` (Advanced Rocketry) e `alchemistry_native` (elettrolizzatore di Alchemistry); un nome sconosciuto, o di una mod non caricata, viene registrato e il ponte viene saltato |
| `machine`      | con `adapter` | testo                       | nessuno     | La macchina che l'adattatore alimenta. Per `enderio_xml` sono `alloying`, `sagmilling`, `enchanting`, `slicing`, `fermenting`, `grinding`, `soulbinding`, `tanking`, `fuel` o `coolant`; gli altri adattatori elencano le proprie nella loro sezione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

`inherit` è una chiave di ponte in più: un elenco di passi. Non è per i ponti adattatore.

| Chiave      | Obbligatorio                | Valore                        | Predefinito | Cosa fa                                                                                                                                                                      |
| ----------- | --------------------------- | ----------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `when`      | sì                          | nome di un membro             | nessuno     | Un membro `true` o `false` della voce di ricetta del pack. Quando è `false` o manca, il passo viene saltato                                                                  |
| `into`      | sì                          | id del ponte                  | nessuno     | Il ponte che riceve la copia                                                                                                                                                 |
| `from`      | no                          | `add` o `previous`            | `add`       | Da cosa parte il passo: la ricetta appena aggiunta, o ciò che ha prodotto l'ultimo passo eseguito                                                                            |
| `transform` | uno di questo e `native`    | oggetto con `class` e `field` | nessuno     | Un `Function` statico nel codice della mod che prende la ricetta di origine e restituisce quella nuova                                                                       |
| `prefix`    | con `transform`             | testo                         | nessuno     | La copia viene registrata come `<namespace>:<prefix>/<path>` dell'origine, quindi l'origine ha bisogno di un nome nel registro                                               |
| `native`    | uno di questo e `transform` | nome                          | nessuno     | Un passo integrato in RDPL, senza `prefix`. Serve i ponti che RDPL include; un pack di solito usa `transform`                                                                |
| `if`        | no                          | oggetto                       | nessuno     | Altri membri della voce, ciascuno con un valore o un elenco di valori ammessi, senza distinzione di maiuscole. Devono corrispondere tutti, altrimenti il passo viene saltato |

Quando la macchina in cui un passo entra non è caricata, o un passo non produce nulla, i passi rimanenti non vengono eseguiti.

Una mod che tiene una cache di ricerca accanto alla propria lista di ricette deve avere la cache ricostruita dopo che RDPL modifica la lista, altrimenti una ricetta rimossa continua a funzionare. Una lista `refresh` può farlo. Una chiamata con `each` indica un percorso, scritto come un campo di `list`, che restituisce una collezione, e il suo `method` viene eseguito una volta per ogni elemento. Ogni argomento di questa chiamata è `name:each`, che passa l'elemento stesso, e `then` non è ammesso. I ponti delle macchine IC2 incluse svuotano le due cache del gestore e riaggiungono ogni ricetta rimasta:

```json
{
  "refresh": [
    { "method": "macerator.recipeCache#clear" },
    { "method": "macerator.uncacheableRecipes#clear" },
    { "each": "macerator.recipes.values()", "method": "macerator#addToCache", "args": ["recipe:each"] }
  ]
}
```

Quattro chiavi di `list` cambiano il modo in cui l'archivio viene letto. Vanno accanto a `field`, e `field`, `input` e `output` della lista indicano ancora l'archivio e le sue voci.

```json
{
  "id": "mypack:reservoir",
  "requires": ["mypack"],
  "class": "com.example.oil.Reservoirs",
  "list": { "field": "reservoirList", "by": "key", "input": ["name"], "output": ["fluid"] },
  "add": { "method": "addReservoir", "args": ["name:string", "fluid:string", "weight:int"] }
}
```

| Chiave    | Valore                                             | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| --------- | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `by`      | `key`                                              | L'archivio è una mappa le cui chiavi sono le ricette e i cui valori sono solo un peso o una quantità. Le voci vengono lette, abbinate e tolte per chiave, e una coppia tolta viene rimessa intera al ricaricamento. Un add deve passare da `method`, e quel metodo deve inserire la coppia da sé; `new` su una mappa così non è supportato. Un campo che non è una mappa viene registrato e la chiave ignorata                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `entries` | nome di classe                                     | Vengono lette, abbinate e tolte solo le voci di questa classe; ogni altra voce dell'archivio resta com'è. Si usa quando una mod tiene più tipi di ricetta in un'unica lista. Una classe non trovata viene registrata e vengono lette tutte le voci                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `kind`    | `forge_registry`                                   | `field` è un registro statico di Forge. RDPL lo sblocca, registra ogni oggetto aggiunto e toglie modificando le tabelle del registro stesso, poi lo blocca di nuovo se era bloccato. L'oggetto aggiunto ha bisogno di un nome di registro, quindi il suo `add` ne imposta uno con una chiamata `then` a `setRegistryName`. Un ricaricamento rimette le voci tolte e scarta quelle aggiunte. Il nome è un testo `namespace:name` completo, e un'aggiunta il cui nome è già registrato viene registrata e saltata. Le varianti che una mod deriva da sé, come le copie di mattone e meccaniche di Pyrotech, sono aggiunte separate. Un registro salvato con il mondo e sincronizzato ai giocatori conserva le voci aggiunte: ogni client ha bisogno dello stesso pacchetto, e togliere il pacchetto da un mondo esistente fa chiedere a Forge delle voci mancanti. Non si può usare insieme a `by` |
| `sort`    | percorso, con `-` davanti per l'ordine decrescente | Un percorso, scritto come in `input` e `output`, verso un numero su ogni voce di un archivio a lista. Dopo gli add la lista viene ordinata per quel numero, mantenendo l'ordine delle voci uguali. Un percorso che non dà un numero viene registrato e l'ordine resta invariato. Un ricaricamento annulla l'ordinamento prima di rimettere le altre voci                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

In un percorso `input` o `output`, un segmento può dare più nomi separati da `|`, come `getMatchingStacks|func_193365_a()`. RDPL li prova in ordine sulla voce e usa il primo che esiste, come campo o come metodo, il che permette a un solo file di ponte di funzionare sia su una copia di sviluppo sia su una copia rilasciata di una mod. Le `()` in fondo indicano che l'intero segmento è una chiamata a metodo. Lo stesso vale per il tipo `lookup`, scritto `lookup:<class>.<name>|<name>`, che usa il primo metodo statico pubblico di quel nome che prende un testo. Non viene registrato nulla, a meno che nessun nome esista.

I tipi `pattern` e `map` accettano strutture JSON. Questa voce di `machine_recipes` per i ponti inclusi `forestry:carpenter` e `forestry:centrifuge` scrive una griglia a forma e una mappa di uscite con probabilità:

```json
{
  "bridge": "forestry:carpenter",
  "add": [
    {
      "packagingTime": 50,
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

```json
{
  "bridge": "forestry:centrifuge",
  "add": [
    {
      "timePerItem": 20,
      "resource": "minecraft:string",
      "products": { "minecraft:wool 0": 0.5, "minecraft:feather": 0.25 }
    }
  ]
}
```

Ogni voce di `args` è `name:kind`, come `output:stack`. Un `?` dopo il tipo, come in `energy:int?`, segna un argomento facoltativo: viene omesso quando la voce di `machine_recipes` non lo nomina. Un `?=<valore>` dopo il tipo, come in `chance:int?=0`, dà il valore da usare quando la voce non lo nomina. Un valore predefinito di lista è un array JSON, come in `output:list:stack?=[]`. Un valore predefinito di mappa segue il tipo del valore dopo un `=`, come in `products:map:stack:float=1.0`, e vale per una chiave il cui valore è `null` o omesso. Un intervallo va per ultimo, dopo un eventuale valore predefinito, come in `chance:int?=0@0..100`; è inclusivo, un estremo può essere omesso (`int@1..`), e si controlla solo sugli argomenti `int`, `long` e `float`. Un valore fuori da esso viene registrato come `<name> is X, which is outside the range a..b, skipping it`, e quella voce viene saltata. Un argomento facoltativo scritto come `null` in una voce di `machine_recipes` passa `null` alla chiamata, per una mod che non ammette alcun valore lì; un argomento a lista non può essere `null`. Quando i costruttori di una mod accettano solo la forma corta o quella completa, gli argomenti facoltativi si danno insieme o non si danno affatto: `chops` e `quantities` di `pyrotech:chopping_block` vanno entrambi nominati o entrambi omessi.

```json
{
  "add": { "method": "addRecipe", "args": ["output:list:stack?=[]", "products:map:stack:float=1.0", "chance:int?=0@0..100", "energy:int@1.."] }
}
```

| Tipo               | Accetta                                                                                                                                                                                                                                                                                                                                                                                                                                   | Esempio                                                                                                      |
| ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `stack`            | Un nome di oggetto, con metadati e quantità facoltativi dopo uno spazio: `4*2` sono metadati 4 e quantità 2. Un nome del dizionario dei minerali scritto `#ore`, che si espande come descritto sotto la tabella. Le graffe dopo la quantità contengono SNBT che lo stack conserva, come in `minecraft:stick 0*1 {Unbreakable:1b}`. Il testo `empty` dà uno stack vuoto                                                                    | `minecraft:dye 4*2`                                                                                          |
| `ingredient`       | Un oggetto come con `stack`, un nome del dizionario dei minerali, o più oggetti separati da `\|`, che vanno bene come un solo ingrediente. Dove il costruttore accetta l'Ingredient di Minecraft, un nome del dizionario dei minerali fa un ingrediente da minerale, e oggetti uniti con `\|` ne fanno uno che accetta qualsiasi di essi                                                                                                  | `#ingotIron` oppure `minecraft:coal\|minecraft:charcoal`                                                     |
| `fluid`            | Un nome di fluido, con una quantità facoltativa in millibuckets dopo uno spazio. La quantità è 1000 se omessa                                                                                                                                                                                                                                                                                                                             | `water 250`                                                                                                  |
| `int`              | Un numero intero. Riempie anche un parametro byte o short, e un valore fuori da quell'intervallo è un errore                                                                                                                                                                                                                                                                                                                              | `6400`                                                                                                       |
| `long`             | Un numero intero fino all'intervallo di un long. Riempie anche un parametro int, che viene controllato per intervallo. Un valore che non è un long viene registrato e la voce viene saltata                                                                                                                                                                                                                                               | `9000000000`                                                                                                 |
| `float`            | Un numero, con decimali ammessi                                                                                                                                                                                                                                                                                                                                                                                                           | `0.5`                                                                                                        |
| `block`            | Un nome di blocco. L'argomento è il blocco, non uno stato; un metadato si dà come argomento `int` separato                                                                                                                                                                                                                                                                                                                                | `minecraft:log`                                                                                              |
| `registry`         | Un nome cercato nel registro di Forge che contiene la classe, scritto `registry:<class>`; la classe è il tipo di voce del registro. Un nome sconosciuto viene registrato e la voce saltata. La ricetta va aggiunta prima, quindi un ponte che nomina voci di un altro ponte deve ordinarsi dopo di esso                                                                                                                                   | `"name:registry:<class>"`                                                                                    |
| `crafting`         | Una ricetta vanilla di crafting per una griglia 3 x 3, scritta come oggetto nel formato di tabella condiviso: `pattern` e `key` per una ricetta a forma, oppure `ingredients` per una senza forma, più `output` (`mod:item meta*count`). L'argomento è la ricetta, per un parametro che accetta `IRecipe`                                                                                                                                 | `{ "pattern": ["XX", "XX"], "key": { "X": "minecraft:cobblestone" }, "output": "minecraft:stonebrick 0*4" }` |
| `string`           | Un testo. Un parametro che accetta un ResourceLocation riceve il testo letto come tale                                                                                                                                                                                                                                                                                                                                                    | `"metal"`                                                                                                    |
| `boolean`          | `true` o `false`                                                                                                                                                                                                                                                                                                                                                                                                                          | `true`                                                                                                       |
| `enum`             | Il nome di una costante del tipo enum del parametro, in qualsiasi maiuscolo                                                                                                                                                                                                                                                                                                                                                               | `"HIGH"`                                                                                                     |
| `list`             | Una lista JSON le cui voci prendono il tipo dopo i due punti, scritto come `list:<kind>`. Un valore predefinito è un array JSON, come in `?=[]`                                                                                                                                                                                                                                                                                           | `"additives:list:ingredient"`                                                                                |
| `lookup`           | Un testo passato a un metodo statico pubblico, scritto come `lookup:<class>.<method>`, che prende un testo. L'oggetto restituito è l'argomento. Un risultato `null` viene registrato e la voce viene saltata                                                                                                                                                                                                                              | `"gas:lookup:<class>.<method>"`                                                                              |
| `field:<Class>`    | Il nome di un campo statico pubblico della classe, scritto `field:<fully.qualified.Class>`. Il valore del campo è l'argomento e deve adattarsi al parametro. Un valore predefinito è un nome tra virgolette. Un nome senza un campo del genere viene registrato e la voce viene saltata                                                                                                                                                   | `"lensDefaultConversion"`                                                                                    |
| `pattern`          | Una griglia a forma per un parametro che accetta `Object[]` nella forma vanilla delle ricette a forma. Un oggetto con `rows`, una lista di testi, uno per riga della griglia, e `key`, un oggetto che associa ogni simbolo di un carattere usato nelle righe a un `ingredient` (un oggetto, o un nome del dizionario dei minerali). Uno spazio in una riga non ha bisogno di una chiave ed è uno slot vuoto                               | `{ "rows": ["II", "I "], "key": { "I": "minecraft:iron_ingot" } }`                                           |
| `map`              | Un oggetto JSON o una lista di coppie, scritto come `map:<key kind>:<value kind>`. Il tipo della chiave è un tipo semplice come `stack`; il tipo del valore può essere un tipo qualsiasi, quindi `map:stack:float` associa oggetti a numeri. Come oggetto le chiavi sono i testi delle chiavi; come lista di coppie ogni voce è `[key, value]`. Un valore predefinito segue il tipo del valore dopo un `=`, come in `map:stack:float=1.0` | `"products:map:stack:float"` con `{ "minecraft:string": 0.5 }` oppure `[["minecraft:string", 0.5]]`          |
| `entity`           | Un id di entità, che diventa la classe dell'entità. Un id sconosciuto viene registrato e la voce viene saltata. Il parametro deve accettare una classe                                                                                                                                                                                                                                                                                    | `minecraft:zombie`                                                                                           |
| `entity_predicate` | Un id di entità, che la ricetta prende come test che corrisponde a quel tipo di entità. Un id sconosciuto viene registrato e la voce viene saltata                                                                                                                                                                                                                                                                                        | `minecraft:zombie`                                                                                           |
| `predicate`        | Un testo di ingrediente, come lo accetta `ingredient`, costruito come predicato sugli stack di oggetti che accetta qualsiasi oggetto accettato dall'ingrediente                                                                                                                                                                                                                                                                           | `minecraft:nether_star`                                                                                      |
| `object`           | Scritto come oggetto, non come testo: `name`, `kind` impostato a `object`, `class` e `args`. L'argomento è costruito dal costruttore di `class` dai suoi `args`, e `optional` può essere impostato                                                                                                                                                                                                                                        | `{ "name": "left", "kind": "object", "class": "<class>", "args": [] }`                                       |
| `objects`          | Scritto come `object`, con `kind` impostato a `objects`. Il valore di `machine_recipes` è un elenco JSON di oggetti, e ciascuno è costruito dal costruttore di `class` dai `args`. L'argomento è una lista quando la chiamata accetta una `List`, e un array di quella classe quando accetta varargs; se entrano entrambe, viene scelta la versione con `List`                                                                            | `{ "name": "outputs", "kind": "objects", "class": "<class>", "args": ["name:string", "amount:int"] }`        |

Un nome `#ore` dato come stack si espande in una ricetta per ciascun oggetto sotto quel nome del dizionario dei minerali, e lo stack conserva l'SNBT scritto dopo la quantità. L'espansione raggiunge anche una `list` di stack, e gli stack dentro gli argomenti `object` e `objects` e nelle liste di quelli, con una ricetta per ogni combinazione.

I ponti di Mekanism inclusi usano `lookup` per gli argomenti del tipo di gas e di infusione.

```json
{
  "bridge": "mekanism:osmium_compressor",
  "add": [
    { "input": "minecraft:glowstone_dust", "output": "minecraft:glowstone" }
  ]
}
```

Alcuni ponti di Mekanism e di Tinkers' Construct accettano chiavi che gli altri ponti del loro mod non hanno. Il loro elenco completo delle chiavi è nel [riferimento](11-reference.md).

| Ponte                                                        | Note                                                                                                                                                                                                                                                                              |
| ------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mekanism:smelter`                                           | Il Fonditore energizzato. `input` e `output` sono stack; `add` e `remove` funzionano entrambi.                                                                                                                                                                                    |
| `mekanism:osmium_compressor`, `mekanism:purification`        | `gas` è facoltativo. Senza di esso la ricetta usa il gas predefinito della macchina.                                                                                                                                                                                              |
| `mekanism:gas_conversion`                                    | Fa contare un oggetto o un nome di minerale come un gas. `item` oppure `ore`, uno dei due; `gas`, un nome di gas; `amount`, un numero intero. Un `remove` toglie la voce dalla mappa di conversione ma la lascia nella lista di visualizzazione di Mekanism (`gasToIngredients`). |
| `tconstruct:melting`, `tconstruct:melting_ore`               | `temperature` è facoltativo ed è la temperatura grezza di Tinkers. Senza di esso la ricetta usa la temperatura predefinita di Tinkers.                                                                                                                                            |
| `tconstruct:entity_melting`, `tconstruct:entity_melting_key` | Entrambi aggiungono la stessa ricetta. Un `remove` in `entity_melting` va per `fluid`; un `remove` in `entity_melting_key` va per l'id `entity`.                                                                                                                                  |
| `tconstruct:casting_table`, `tconstruct:casting_basin`       | Una voce `remove` confronta `cast`.                                                                                                                                                                                                                                               |

### Macchine Ender IO

Ender IO legge le sue ricette da XML, quindi i suoi ponti inclusi usano l'adattatore `enderio_xml` al posto di `class`, `add` e `list`. RDPL scrive ogni voce `add` come XML di ricetta di Ender IO e la passa al caricatore di Ender IO, e toglie una voce `remove` dalla lista attiva della macchina.

```json
{
  "bridge": "enderio:alloysmelter",
  "remove": [
    { "output": "enderio:item_alloy_ingot 3" }
  ],
  "add": [
    { "input": ["minecraft:iron_ingot", "#dustRedstone"], "output": "mypack:red_iron", "energy": 3000, "exp": 0.2, "level": "advanced" }
  ]
}
```

| Ponte                      | Macchina            | Chiavi della voce                                                                                                                                                                                                                                                                                                                                              |
| -------------------------- | ------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enderio:alloysmelter`     | Alloy Smelter       | `input`, da uno a tre oggetti; `output`, un oggetto; `energy`, facoltativo, predefinito 5000 (un valore sotto 1 usa 5000); `exp`, facoltativo, predefinito 0, portato a 0 se sotto 0 e lasciato se sopra 1; `level`, facoltativo, `any`, `simple`, `normal` o `advanced`, il livello di Alloy Smelter che può eseguirla, predefinito `any`                     |
| `enderio:sagmill`          | SAG Mill            | `input`, un oggetto; `output`, da uno a quattro oggetti; `energy`, facoltativo, predefinito 5000 (un valore sotto 1 usa 5000); `chance`, un numero da 0 a 1 o un elenco di numeri, uno per ogni output in ordine, predefinito 1; `bonus`, `none`, `multiply_output` o `chance_only`, predefinito `none`; `level`, facoltativo, `simple`, `normal` o `advanced` |
| `enderio:sagmill_grinding` | SAG Mill (grinding) | `input`, un oggetto senza quantità; `duration`, intero maggiore di 0; `chance`, `power` e `grinding`, moltiplicatori maggiori di 0, ciascuno facoltativo con predefinito 1; i valori sopra 5 sono limitati a 5                                                                                                                                                 |
| `enderio:enchanter`        | Enchanter           | `input`, un oggetto, la cui quantità è la quantità per livello; `enchantment`, un id di incantesimo; `cost` sopra 0, predefinito 1, il moltiplicatore del costo                                                                                                                                                                                                |
| `enderio:slicensplice`     | Slice'n'Splice      | `input`, da uno a sei oggetti; `output`, un oggetto; `energy`, facoltativo, predefinito 5000 (un valore sotto 1 usa 5000); `xp`, facoltativo, l'esperienza che dà l'output, predefinito 0 (un valore sotto 0 usa 0)                                                                                                                                            |
| `enderio:soulbinder`       | Soul Binder         | `input`, un oggetto; `output`, un oggetto; `entity`, un id di entità o un elenco di essi, le anime che la ricetta accetta (un id sconosciuto salta la voce); `energy`, facoltativo, predefinito 5000; `levels`, facoltativo, da 1 a 100, predefinito 2, i livelli di esperienza che costa la ricetta                                                           |
| `enderio:tank`             | Tank                | `type`, `fill` o `empty`; `input`, un oggetto; `fluid`, testo come `"water 500"`, quantità predefinita 1000; `output`, facoltativo, un oggetto                                                                                                                                                                                                                 |
| `enderio:fuel`             | Fuel                | `fluid`, un nome di fluido; `perTick`, intero maggiore di 0, la quantità bruciata a ogni tick; `ticks`, intero maggiore di 0, per quanto tempo brucia una porzione                                                                                                                                                                                             |
| `enderio:coolant`          | Coolant             | `fluid`, un nome di fluido; `amount`, numero maggiore di 0, il valore di raffreddamento del fluido                                                                                                                                                                                                                                                             |
| `enderio:vat`              | Vat                 | `input`, uno o due oggetti, uno per slot, quantità 1 ciascuno; `inputFluid` e `outputFluid`, testo come `"water 500"`, entrambe le quantità sopra 0; `energy`, facoltativo, predefinito 5000                                                                                                                                                                   |

Un oggetto si scrive come per `stack`, oppure come nome del dizionario dei minerali che inizia con `#`. Una voce con un numero errato, un oggetto o un incantesimo sconosciuto, o un nome di minerale senza oggetti, viene registrata e saltata prima che Ender IO la veda, perché Ender IO interrompe il gioco su una ricetta che non riesce a leggere così tardi. L'Enchanter indicizza le ricette per il loro input, quindi una ricetta aggiunta il cui input è già usato da una ricetta di Ender IO sostituisce quella ricetta; un ricaricamento la ripristina.

`enderio:sagmill_grinding` prende come `input` un oggetto senza quantità, e una voce `remove` corrisponde su `input`.

```json
{
  "bridge": "enderio:soulbinder",
  "remove": [
    { "input": "enderio:item_soul_vial", "output": "enderio:item_soul_vial" }
  ],
  "add": [
    { "input": "minecraft:emerald", "output": "mypack:soul_gem", "entity": ["minecraft:villager", "minecraft:witch"], "energy": 20000, "levels": 4 }
  ]
}
```

La voce `remove` del Soul Binder corrisponde agli stack di oggetti `input` e `output`. La voce `remove` del Tank corrisponde all'oggetto insieme al fluido, che sta in `input` per una ricetta `fill` e in `output` per una ricetta `empty`. `enderio:fuel` e `enderio:coolant` rimuovono con `{ "input": "<nome del fluido>" }`. La voce `remove` del Vat elenca in `input` un oggetto per slot e il fluido di input, e in `output` solo il fluido di output; le ricette Vat fornite con Ender IO leggono il fluido di input come 1000 qualunque sia il moltiplicatore dell'oggetto, quindi indica il fluido senza quantità.

### Macchine Thermal Expansion

I ponti di Thermal Expansion si caricano solo se Thermal Expansion è installato. Le loro voci `add` usano come chiavi i nomi degli argomenti del metodo di ricetta della macchina, e una voce `remove` toglie una ricetta dalla mappa attiva della macchina.

```json
{
  "bridge": "thermalexpansion:pulverizer",
  "remove": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ],
  "add": [
    { "energy": 4000, "input": "minecraft:iron_ore", "output": "mypack:iron_dust", "secondary": "minecraft:gravel", "chance": 10 }
  ]
}
```

Una voce mob su `thermalexpansion:centrifuge_mobs` nomina un'entità, e un ponte a insieme come `thermalexpansion:food` accetta solo un `input`.

```json
{
  "bridge": "thermalexpansion:centrifuge_mobs",
  "remove": [
    { "input": "minecraft:zombie" }
  ],
  "add": [
    { "entity": "minecraft:cow", "xp": 100, "output": ["minecraft:leather", "minecraft:beef"], "chance": [50, 25] }
  ]
}
```

```json
{
  "bridge": "thermalexpansion:fossil_fuel",
  "add": [
    { "input": "creosote" }
  ]
}
```

| Ponte                                       | Macchina                        | Chiavi della voce                                                                                                                                                                                                                                                                                                                        |
| ------------------------------------------- | ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `thermalexpansion:pulverizer`               | Pulverizer                      | `energy`, intero, facoltativo, predefinito 4000; `input`, un oggetto; `output`, un oggetto; `secondary`, un oggetto, facoltativo, predefinito `empty`; `chance`, intero, facoltativo, predefinito 0                                                                                                                                      |
| `thermalexpansion:sawmill`                  | Sawmill                         | `energy`, intero, facoltativo, predefinito 2000; `input`, un oggetto; `output`, un oggetto; `secondary`, un oggetto, facoltativo, predefinito `empty`; `chance`, intero, facoltativo, predefinito 0                                                                                                                                      |
| `thermalexpansion:furnace`                  | Redstone Furnace                | `energy`, intero, facoltativo, predefinito 2000; `input`, un oggetto; `output`, un oggetto                                                                                                                                                                                                                                               |
| `thermalexpansion:furnace_pyrolysis`        | Pyrolyzer                       | `energy`, intero, facoltativo, predefinito 2000; `input`, un oggetto; `output`, un oggetto; `creosote`, intero, facoltativo, predefinito 0                                                                                                                                                                                               |
| `thermalexpansion:charger`                  | Charger                         | `energy`, intero, facoltativo, predefinito 8000; `input`, un oggetto; `output`, un oggetto                                                                                                                                                                                                                                               |
| `thermalexpansion:smelter`                  | Induction Smelter               | `energy`, intero, facoltativo, predefinito 4000; `primaryInput`, un oggetto; `secondaryInput`, un oggetto; `primaryOutput`, un oggetto; `secondaryOutput`, un oggetto, facoltativo, predefinito `empty`; `secondaryChance`, intero, facoltativo, predefinito 0                                                                           |
| `thermalexpansion:insolator`                | Phytogenic Insolator            | `energy`, intero, facoltativo, predefinito 4800; `primary`, un oggetto; `secondary`, un oggetto; `output`, un oggetto; `water`, intero, facoltativo, predefinito 0; `byproduct`, un oggetto, facoltativo, predefinito `empty`; `chance`, intero, facoltativo, predefinito 0, almeno 0; `type`, enum, facoltativo, predefinito `STANDARD` |
| `thermalexpansion:crucible`                 | Magma Crucible                  | `energy`, intero, facoltativo, predefinito 8000; `input`, un oggetto; `output`, un fluido                                                                                                                                                                                                                                                |
| `thermalexpansion:brewer`                   | Alchemical Imbuer               | `energy`, intero, facoltativo, predefinito 4800; `input`, un oggetto; `inputFluid`, un fluido; `outputFluid`, un fluido                                                                                                                                                                                                                  |
| `thermalexpansion:compactor_plate`          | Compactor (plate)               | `energy`, intero, facoltativo, predefinito 4000; `input`, un oggetto; `output`, un oggetto; `mode`, enum, facoltativo, predefinito il modo proprio del file (PLATE)                                                                                                                                                                      |
| `thermalexpansion:compactor_coin`           | Compactor (coin)                | `energy`, intero, facoltativo, predefinito 4000; `input`, un oggetto; `output`, un oggetto; `mode`, enum, facoltativo, predefinito il modo proprio del file (COIN)                                                                                                                                                                       |
| `thermalexpansion:compactor_gear`           | Compactor (gear)                | `energy`, intero, facoltativo, predefinito 4000; `input`, un oggetto; `output`, un oggetto; `mode`, enum, facoltativo, predefinito il modo proprio del file (GEAR)                                                                                                                                                                       |
| `thermalexpansion:transposer_fill`          | Fluid Transposer (fill)         | `energy`, intero, facoltativo, predefinito 400; `input`, un oggetto; `output`, un oggetto, facoltativo, predefinito `empty`; `fluid`, un fluido; `chance`, intero, facoltativo, predefinito 0, da 0 a 100; `reversible`, booleano, facoltativo, predefinito `false`                                                                      |
| `thermalexpansion:transposer_extract`       | Fluid Transposer (extract)      | `energy`, intero, facoltativo, predefinito 400; `input`, un oggetto; `output`, un oggetto, facoltativo, predefinito `empty`; `fluid`, un fluido; `chance`, intero, facoltativo, predefinito 0, da 0 a 100; `reversible`, booleano, facoltativo, predefinito `false`                                                                      |
| `thermalexpansion:centrifuge`               | Centrifuge                      | `energy`, intero, facoltativo, predefinito 2000; `input`, un oggetto; `output`, un elenco di oggetti; `chance`, un elenco di interi da 0 a 100, facoltativo, predefinito 100 per ogni output; `fluid`, un fluido, facoltativo                                                                                                            |
| `thermalexpansion:centrifuge_mobs`          | Centrifuge (mobs)               | `energy`, intero, facoltativo, predefinito 2000; `input`, un oggetto; `output`, un elenco di oggetti; `chance`, un elenco di interi, obbligatorio; `fluid`, un fluido, facoltativo. Oppure, con una chiave `entity`, una ricetta morb come nella tabella sotto                                                                           |
| `thermalexpansion:compactor_all`            | Compactor (tutte le modalità)   | `energy`, intero, facoltativo, predefinito 4000; `input`, un oggetto; `output`, un oggetto; `mode`, enum, facoltativo, predefinito la modalità propria del file (ALL)                                                                                                                                                                    |
| `thermalexpansion:fossil_fuel`              | Fractionating Still (fossile)   | `input`, un fluido                                                                                                                                                                                                                                                                                                                       |
| `thermalexpansion:bio_fuel`                 | Fractionating Still (bio)       | `input`, un fluido                                                                                                                                                                                                                                                                                                                       |
| `thermalexpansion:food`                     | Redstone Furnace (cibo)         | `input`, un oggetto                                                                                                                                                                                                                                                                                                                      |
| `thermalexpansion:fertilizer`               | Phytogenic Insolator (bloccati) | `input`, un oggetto                                                                                                                                                                                                                                                                                                                      |
| `thermalexpansion:flux`                     | Induction Smelter (bloccati)    | `input`, un oggetto                                                                                                                                                                                                                                                                                                                      |
| `thermalexpansion:arcana`                   | Arcane Ensorcellator (bloccati) | `input`, un oggetto                                                                                                                                                                                                                                                                                                                      |
| `thermalexpansion:reactant_fluid_elemental` | Reactant Dynamo (fluidi)        | `input`, un fluido                                                                                                                                                                                                                                                                                                                       |
| `thermalexpansion:refinery`                 | Fractionating Still             | `energy`, intero, facoltativo, predefinito 5000; `input`, un fluido; `output`, un fluido; `item`, un oggetto, facoltativo, predefinito `empty`; `chance`, intero, facoltativo, predefinito 0                                                                                                                                             |
| `thermalexpansion:refinery_potion`          | Fractionating Still (potion)    | `energy`, intero, facoltativo, predefinito 5000; `input`, un fluido; `output`, un fluido; `item`, un oggetto, facoltativo, predefinito `empty`; `chance`, intero, facoltativo, predefinito 0, da 0 a 100                                                                                                                                 |
| `thermalexpansion:enchanter`                | Arcane Ensorcellator            | `energy`, intero, facoltativo, predefinito 4000; `primaryInput`, un oggetto; `secondaryInput`, un oggetto; `output`, un oggetto; `experience`, intero, facoltativo, predefinito 500; `type`, enum, facoltativo, predefinito `STANDARD`                                                                                                   |
| `thermalexpansion:factorizer`               | Pneumatic Servo                 | `input`, un oggetto; `output`, un oggetto; `reverse`, booleano, facoltativo, predefinito `false`                                                                                                                                                                                                                                         |
| `thermalexpansion:factorizer_reverse`       | Pneumatic Servo (reverse)       | `input`, un oggetto; `output`, un oggetto; `reverse`, booleano, facoltativo, predefinito `true`                                                                                                                                                                                                                                          |
| `thermalexpansion:reactant`                 | Reactant Dynamo                 | `reactant`, un oggetto; `fluid`, un fluido; `energy`, intero, facoltativo, predefinito 100000, da 10000 a 200000000                                                                                                                                                                                                                      |
| `thermalexpansion:reactant_elemental`       | Reactant Dynamo (elemental)     | `reactant`, un oggetto; `fluid`, un fluido; `energy`, intero, da 10000 a 200000000, obbligatorio                                                                                                                                                                                                                                         |

Una voce `remove` corrisponde a `input` e `output`, e i ponti Reactant rimuovono solo per `input` (`reactant`). Le chiavi contrassegnate come facoltative si possono omettere; tutte le altre sono obbligatorie. Una voce mob su `centrifuge_mobs` prende `entity`, un id di entità che Thermal Expansion ammette come morb; `xp`, intero, facoltativo, predefinito 0; `energy`, intero, facoltativo, predefinito 4000; `output`, un elenco di oggetti; `chance`, un elenco di interi, uno per ogni output; e `fluid`, un fluido, facoltativo. Quando `fluid` è omesso e `xp` è maggiore di 0, il fluido è esperienza pari a `xp` per 20. Aggiunge sia la ricetta morb standard sia quella riutilizzabile, e una voce `remove` su `centrifuge_mobs` può indicare l'id dell'entità come `input` per toglierle entrambe. I sette ponti a insieme (`fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux`, `arcana` e `reactant_fluid_elemental`) aggiungono o tolgono un solo `input` dalle liste di fluidi validi e oggetti bloccati di Thermal Expansion, e un fluido si scrive con il suo nome. `{ "all": true }` svuota una qualsiasi di queste tabelle. I ponti `transposer_fill`, `insolator` e `refinery_potion` sostituiscono una ricetta che ha la stessa chiave invece di rifiutare l'aggiunta. Le chiavi `chance` di `transposer_extract`, `transposer_fill` e `refinery_potion` vanno da 0 a 100, e la `chance` di `insolator` va da 0 in su.

L'adattatore `thermalexpansion_native` raggiunge una macchina di Thermal Expansion per nome invece che per classe, quindi il ponte indica una `machine` al posto di `class`, `add` e `list`. I 21 ponti che prendono una ricetta per i propri argomenti del metodo o modificano una lista di Thermal Expansion, `compactor_plate`, `compactor_coin`, `compactor_gear`, `compactor_all`, `factorizer`, `factorizer_reverse`, `transposer_fill`, `transposer_extract`, `insolator`, `refinery_potion`, `reactant`, `reactant_elemental`, `reactant_fluid_elemental`, `centrifuge`, `centrifuge_mobs`, `fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux` e `arcana`, usano anche questo adattatore. Il file del ponte per il Magmatic Dynamo imposta `"id": "thermalexpansion:magmatic"`, `"requires": ["thermalexpansion"]`, `"adapter": "thermalexpansion_native"` e `"machine": "magmatic"`; il suo file machine_recipes si legge così.

```json
{
  "bridge": "thermalexpansion:magmatic",
  "remove": [
    { "input": "lava" }
  ],
  "add": [
    { "input": "creosote", "energy": 120000 }
  ]
}
```

| Macchina               | Cosa contiene                                                        | Chiavi di aggiunta                                              |
| ---------------------- | -------------------------------------------------------------------- | --------------------------------------------------------------- |
| `extruder_igneous`     | Ricette dell'Igneous Extruder                                        | `energy`, `output`, `hot`, `cold`                               |
| `extruder_sedimentary` | Ricette del Sedimentary Extruder                                     | `energy`, `output`, `hot`, `cold`                               |
| `precipitator`         | Ricette del Precipitator                                             | `energy`, `output`, `input`                                     |
| `fisher`               | Esiti di pesca del Fisher, con peso                                  | `output`, `weight`                                              |
| `steam`                | Combustibili a oggetti per lo Steam Dynamo                           | `input`, `energy`                                               |
| `enervation`           | Combustibili a oggetti per l'Enervation Dynamo                       | `input`, `energy`                                               |
| `numismatic`           | Combustibili a oggetti per il Numismatic Dynamo                      | `input`, `energy`                                               |
| `lapidary`             | Combustibili a gemme per il Lapidary Dynamo                          | `input`, `energy`                                               |
| `gourmand`             | Combustibili alimentari per il Gourmand Dynamo                       | `input`, `energy`                                               |
| `magmatic`             | Combustibili fluidi per il Magmatic Dynamo                           | `input`, `energy`                                               |
| `compression`          | Combustibili fluidi per il Compression Dynamo                        | `input`, `energy`                                               |
| `coolant`              | Refrigeranti, ciascuno con un valore RF e un fattore                 | `input`, `rf`, `factor`                                         |
| `fisher_bait`          | Esche per il Fisher, ciascuna con un moltiplicatore                  | `input`, `multiplier`                                           |
| `tapper_fertilizer`    | Fertilizzanti per il Tapper, ciascuno con un moltiplicatore          | `input`, `multiplier`                                           |
| `xp_collector`         | Catalizzatori per lo XP Collector, ciascuno con XP e un fattore      | `input`, `xp`, `factor`                                         |
| `diffuser`             | Reagenti per il Diffuser, ciascuno con un amplificatore e una durata | `input`, `amplifier`, `duration`                                |
| `tapper_item`          | Output di fluido per un oggetto in input                             | `input`, `output` (un fluido)                                   |
| `tapper_block`         | Output di fluido per un blocco in input                              | `input`, `output` (un fluido)                                   |
| `tapper_tree`          | Blocchi di tronco e di foglie che il Tapper legge da un albero       | `log`, `leaf` (un blocco come `modid:name` o `modid:name:meta`) |

Una voce `remove` corrisponde a `input` (`output` per `fisher`, `log` per `tapper_tree`). Un ricaricamento ripristina i valori originali. L'ultima voce di `fisher` e l'ultima voce di `tapper_tree` non si possono rimuovere, perché Thermal Expansion andrebbe in crash, quindi RDPL la registra e mantiene quella voce.

### Carving di Chisel

L'adattatore `chisel_native` modifica i gruppi di carving di Chisel, gli insiemi di blocchi che lo scalpello trasforma l'uno nell'altro. Il ponte `chisel:carving` si carica solo se Chisel è installato. Le sue voci sono di tre tipi: una per gruppo, che ha un nome e nessun output, una per variante, che ha un output e nessun nome, e una per suono del gruppo, che ha un nome e nessun output. Una voce `remove` quindi nomina un gruppo, una variante oppure, tramite il nome del gruppo, il suo suono. Chisel tiene i suoi gruppi in più indici collegati, quindi RDPL li cambia solo tramite le chiamate di Chisel stesso.

```json
{
  "bridge": "chisel:carving",
  "remove": [
    { "input": "#cobblestone" },
    { "output": "minecraft:stonebrick:1" }
  ],
  "add": [
    { "group": "mypack_marble", "output": "minecraft:stone:3" },
    { "group": "cobblestone", "output": "minecraft:glass", "order": 40 },
    { "group": "cobblestone", "sound": "minecraft:block.glass.break" }
  ]
}
```

| Chiave della voce | Dove   | Valore                           | Cosa fa                                                                                                                                                                          |
| ----------------- | ------ | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`           | remove | `#<nome del gruppo>`             | Toglie l'intero gruppo con le sue varianti                                                                                                                                       |
| `output`          | remove | oggetto                          | Toglie quella variante da ogni gruppo che la contiene. Con `input` impostato a `#<nome del gruppo>` nella stessa voce, toglie la variante solo da quel gruppo                    |
| `group`           | add    | testo, obbligatorio              | Il nome del gruppo. Un gruppo che non esiste viene creato                                                                                                                        |
| `output`          | add    | oggetto, facoltativo             | La variante da mettere nel gruppo. Se omesso, la voce crea solo un gruppo vuoto                                                                                                  |
| `order`           | add    | numero intero, facoltativo       | Dove la variante si ordina nel gruppo. Il predefinito è l'ordine più alto del gruppo più 1                                                                                       |
| `sound`           | add    | id di evento sonoro, facoltativo | Il suono che lo scalpello riproduce per il gruppo. Senza `output`, imposta il suono di un gruppo esistente, o crea prima il gruppo. Un evento sonoro sconosciuto viene rifiutato |

Un add viene rifiutato e registrato quando il gruppo esiste già e non sono dati né `output` né `sound`, o quando il gruppo contiene già quell'oggetto. Chisel non toglie varianti da un gruppo costruito da un nome del dizionario dei minerali, quindi toglierne una registra il rifiuto di Chisel stesso. Un ricaricamento annulla ogni add e ogni remove, e rimette il suono del gruppo modificato a quello che aveva.

### Fusione di Draconic Evolution

L'adattatore `draconicevolution_native` modifica le ricette di Fusion Crafting. Il ponte `draconicevolution:fusion` si carica solo se Draconic Evolution è installato. Ogni ricetta di fusione è una voce: i suoi ingredienti sono il catalizzatore e gli ingredienti, il suo output è il risultato. La struttura del Nucleo di energia non fa parte di essa: i suoi blocchi hanno un ponte proprio, `draconicevolution:energy_core`, nella sezione successiva.

```json
{
  "bridge": "draconicevolution:fusion",
  "remove": [
    { "output": "draconicevolution:draconic_core" }
  ],
  "add": [
    { "output": "minecraft:diamond 2", "catalyst": "minecraft:diamond", "ingredients": ["#gemEmerald", "minecraft:gold_ingot"], "energy": 20000, "tier": 1 }
  ]
}
```

| Chiave        | Dove   | Valore                                     | Cosa fa                                                                                        |
| ------------- | ------ | ------------------------------------------ | ---------------------------------------------------------------------------------------------- |
| `input`       | remove | oggetto o `#<nome del minerale>`           | Corrisponde al catalizzatore o a ogni ingrediente                                              |
| `output`      | remove | oggetto                                    | Corrisponde al risultato. Dare entrambe le chiavi per corrispondere a entrambi                 |
| `output`      | add    | oggetto, obbligatorio                      | Il risultato                                                                                   |
| `catalyst`    | add    | oggetto, obbligatorio                      | L'oggetto nell'iniettore centrale                                                              |
| `ingredients` | add    | elenco di oggetti o `#<nome del minerale>` | Uno o più oggetti per gli iniettori esterni. Un nome di minerale senza oggetti viene rifiutato |
| `energy`      | add    | numero intero, 0 o più                     | L'energia che costa ogni ingrediente                                                           |
| `tier`        | add    | numero intero da 0 a 3, facoltativo        | `0` è base e `3` è caotico. Il predefinito è `0`                                               |

Il controllo proprio di Draconic Evolution può ancora rifiutare una ricetta, per esempio quando ha troppi ingredienti, e il rifiuto viene registrato. Un ricaricamento rimette ciò che è stato tolto e scarta ciò che è stato aggiunto.

### Bioreattore e reattore proteico di Industrial Foregoing

L'adattatore `industrialforegoing_native` modifica gli oggetti che il Bioreattore e il Reattore proteico accettano. I ponti `industrialforegoing:bioreactor` e `industrialforegoing:protein_reactor` si caricano solo se Industrial Foregoing è installato. Ogni voce è un oggetto accettato e non ha output.

```json
{
  "bridge": "industrialforegoing:bioreactor",
  "remove": [
    { "input": "minecraft:carrot" }
  ],
  "add": [
    { "input": "minecraft:apple" },
    { "input": "minecraft:golden_apple", "nbt": { "Foo": 1 } }
  ]
}
```

| Chiave  | Dove   | Valore                             | Cosa fa                                                                                                                                                                                                                               |
| ------- | ------ | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input` | remove | oggetto o `#<nome del minerale>`   | Toglie la voce che accetta quell'oggetto                                                                                                                                                                                              |
| `input` | add    | oggetto, obbligatorio              | L'oggetto che la macchina accetta                                                                                                                                                                                                     |
| `nbt`   | add    | compound o testo SNBT, facoltativo | Uno stack con NBT viene accettato solo se il suo tag contiene ogni chiave e valore indicati qui. Uno stack senza NBT viene sempre accettato. Se omesso, l'NBT non viene mai controllato. Un compound che non si legge rifiuta la voce |

Un ricaricamento scarta le voci aggiunte e rimette quelle tolte al loro posto.

### Nucleo di energia di Draconic Evolution

L'adattatore `draconicevolution_native` modifica anche la struttura del Nucleo di energia. Il ponte `draconicevolution:energy_core` si carica solo se Draconic Evolution è installato. Ogni voce imposta il blocco che sostituisce uno strato di un livello del nucleo, quello esterno o quello interno, in ogni nucleo di energia di quel livello. Gli strati sono quelli vanilla: lo strato esterno contiene blocchi di draconium nei livelli da 2 a 7 e blocchi draconic nel livello 8, e lo strato interno contiene blocchi di redstone nei livelli da 4 a 7 e blocchi di draconium nel livello 8.

```json
{
  "bridge": "draconicevolution:energy_core",
  "add": [
    { "tier": 5, "inner": "minecraft:gold_block", "outer": "minecraft:iron_block" }
  ]
}
```

| Chiave della voce | Dove | Valore                                 | Cosa fa                                                                                     |
| ----------------- | ---- | -------------------------------------- | ------------------------------------------------------------------------------------------- |
| `tier`            | add  | numero intero da 1 a 8, obbligatorio   | Il livello del nucleo da modificare                                                         |
| `inner`           | add  | nome di blocco registrato, facoltativo | Sostituisce lo strato interno di quel livello. I livelli da 1 a 3 non hanno blocchi interni |
| `outer`           | add  | nome di blocco registrato, facoltativo | Sostituisce lo strato esterno di quel livello. Il livello 1 non ha blocchi esterni          |

Dare `inner`, `outer` o entrambi. Un nome che non è un blocco registrato, o uno strato che il livello non ha, rifiuta l'intera voce e ne registra il motivo, e anche l'altra chiave di quella voce non viene applicata. Un ricaricamento annulla ogni modifica e rimette i blocchi vanilla.

### Laser drill di Industrial Foregoing

L'adattatore `industrialforegoing_native` modifica ciò che il Laser Drill estrae. Il ponte `industrialforegoing:laser_drill` si carica solo se Industrial Foregoing è installato. Ogni voce è un grado di rarità di un minerale: l'output è il minerale, e non ci sono input. Dopo ogni modifica RDPL ricostruisce le tabelle per livello del drill come fa Industrial Foregoing.

```json
{
  "bridge": "industrialforegoing:laser_drill",
  "remove": [
    { "output": "minecraft:coal_ore" },
    { "lens": 4, "output": "minecraft:glowstone" },
    { "whitelist": "minecraft:mesa" }
  ],
  "add": [
    { "output": "minecraft:diamond_ore", "lens": 3, "weight": 4, "minY": 5, "maxY": 40, "whitelist": ["minecraft:plains"] }
  ]
}
```

| Chiave      | Dove   | Valore                                         | Cosa fa                                                                                                                                       |
| ----------- | ------ | ---------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `output`    | remove | oggetto o `#<nome del minerale>`               | Toglie ogni grado di rarità di quel minerale                                                                                                  |
| `lens`      | remove | numero intero da 0 a 32767                     | Toglie i gradi di ogni minerale estratto con quella lente, per il suo valore di metadati                                                      |
| `whitelist` | remove | id di bioma o elenco di id di biomi            | Toglie i gradi la cui whitelist contiene uno di quei biomi. Un id di bioma che non esiste non toglie nulla                                    |
| `blacklist` | remove | id di bioma o elenco di id di biomi            | Toglie i gradi la cui blacklist contiene uno di quei biomi. Un id di bioma che non esiste non toglie nulla                                    |
| `output`    | add    | oggetto o `#<nome del minerale>`, obbligatorio | Il minerale. Un nome del dizionario dei minerali usa la sua prima voce                                                                        |
| `lens`      | add    | numero intero da 0 a 32767, obbligatorio       | La lente, per il suo valore di metadati, che lo estrae. Se il minerale ha già una voce, Industrial Foregoing mantiene la lente di quella voce |
| `weight`    | add    | numero intero, 1 o più, obbligatorio           | Quanto è probabile rispetto agli altri minerali alla stessa altezza                                                                           |
| `minY`      | add    | numero intero da 0 a 255, obbligatorio         | L'altezza più bassa a cui si trova                                                                                                            |
| `maxY`      | add    | numero intero da 0 a 255, obbligatorio         | L'altezza più alta. `minY` non può essere sopra di essa                                                                                       |
| `whitelist` | add    | elenco di id di biomi, facoltativo             | I biomi in cui si trova. Se omesso, qualsiasi bioma                                                                                           |
| `blacklist` | add    | elenco di id di biomi, facoltativo             | I biomi in cui non si trova. Un id di bioma che non esiste rifiuta la voce                                                                    |

Una voce di remove può contenere insieme `output`, `input`, `lens`, `whitelist` e `blacklist`, e toglie solo i gradi che corrispondono a tutte le chiavi che nomina. Una voce con solo `lens`, `whitelist` o `blacklist` è valida. Un minerale che resta senza gradi viene tolto dal drill.

Un ricaricamento rimette i gradi tolti al loro posto e scarta quelli aggiunti.

### Macchine Applied Energistics 2

I ponti di Applied Energistics 2 si caricano solo quando Applied Energistics 2 è installato. `appliedenergistics2:charger` è un ponte semplice. Grinder, Inscriber, Attunement, Matter Cannon e Spatial passano dall'adattatore `appliedenergistics2_native`, quindi i loro file di ponte nominano una `machine` (`grinder`, `inscriber`, `attunement`, `cannon` o `spatial`) al posto di `class`, `add` e `list`.

```json
{
  "bridge": "appliedenergistics2:grinder",
  "remove": [
    { "input": "minecraft:gravel" }
  ],
  "add": [
    { "input": "minecraft:stick", "output": "minecraft:planks 0*2", "turns": 4, "optional": "minecraft:gravel", "optional_chance": 0.3 }
  ]
}
```

| Ponte                            | Macchina                            | Chiavi della voce                                                                                                                                                                                                                                                                                                                                           |
| -------------------------------- | ----------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `appliedenergistics2:charger`    | Charger                             | `item`, un oggetto; `rate`, un numero, che Applied Energistics 2 limita a 16000                                                                                                                                                                                                                                                                             |
| `appliedenergistics2:grinder`    | Grinder                             | `input`, un oggetto; `output`, un oggetto; `turns`, numero intero, predefinito 8; `optional`, un oggetto, facoltativo; `optional_chance`, un numero, facoltativo, predefinito 1.0; `second_optional`, un oggetto, facoltativo; `second_chance`, un numero, facoltativo, predefinito 1.0                                                                     |
| `appliedenergistics2:inscriber`  | Inscriber                           | `type`, `inscribe` o `press`, facoltativo, predefinito `press`; `input`, una lista di oggetti o nomi di minerali; `output`, un oggetto; `top`, un oggetto; `bottom`, un oggetto                                                                                                                                                                             |
| `appliedenergistics2:attunement` | Attunement (tunnel P2P)             | esattamente uno tra `item` (un oggetto o un nome di minerale che inizia con `#`), `mod` (un id di mod) o `capability` (il nome di classe dell'interfaccia della capability, come `net.minecraftforge.energy.IEnergyStorage`); `tunnel`, uno tra `ME`, `IC2_POWER`, `FE_POWER`, `REDSTONE`, `FLUID`, `ITEM`, `LIGHT`, `BUNDLED_REDSTONE`, `COMPUTER_MESSAGE` |
| `appliedenergistics2:cannon`     | Munizioni del Matter Cannon         | `item`, un oggetto (la sua dimensione viene ignorata); `weight`, un numero zero o maggiore                                                                                                                                                                                                                                                                  |
| `appliedenergistics2:spatial`    | Lista bianca dello storage spaziale | `class`, il nome di classe di una tile entity che lo storage spaziale può spostare                                                                                                                                                                                                                                                                          |

Un `remove` per il Charger prende `input`, l'oggetto, e nient'altro, perché il charger tiene solo una quantità per ogni oggetto. Aggiungere un oggetto che ha già una quantità ne cambia la quantità, e un ricaricamento non rimette la vecchia. Grinder e Inscriber abbinano una voce `remove` su `input` e `output`, e l'`input` di Inscriber accetta anche un nome del minerale che inizia con `#`. Un `add` di Inscriber ha bisogno di almeno uno tra `top` e `bottom`. Il Grinder registra `already has a recipe` quando l'ingresso è occupato. Un `optional_chance` o `second_chance` dato senza il suo oggetto viene rifiutato. Un `remove` per Attunement prende `input`, l'oggetto, l'id del mod o il nome di classe della capability. Un `remove` per il Matter Cannon prende `input`, l'oggetto. Un `remove` per Spatial prende `input`, il nome di classe. Aggiungere un oggetto che Attunement o il Matter Cannon hanno già sostituisce il loro vecchio valore. Spatial rifiuta una classe che non è una tile entity, `TileEntity` stesso e una classe già presente nella lista.

Una ricetta rimossa di Inscriber resta nelle liste di Applied Energistics 2 degli ingressi accettati e degli oggetti facoltativi, perché la sua API non può svuotarle. La ricetta in sé non viene più eseguita.

### Macchine Forestry

I ponti di Forestry si caricano solo quando Forestry è installato. La maggior parte prende la ricetta o il combustibile di una macchina come argomenti della sua chiamata add, quindi una voce nomina quegli argomenti come chiavi. Una voce `remove` confronta l'ingrediente e il risultato di una ricetta, e `{ "all": true }` svuota la macchina.

```json
{
  "bridge": "forestry:carpenter",
  "remove": [
    { "output": "minecraft:paper" }
  ],
  "add": [
    {
      "packagingTime": 50,
      "liquid": "water 250",
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

Le voci delle api e della carbonaia indicano le specie per uid e i blocchi per nome:

```json
{
  "bridge": "forestry:bee_mutation",
  "remove": [
    { "input": "forestry.speciesWintry", "output": "forestry.speciesCommon" }
  ],
  "add": [
    {
      "output": "forestry.speciesDiligent",
      "first": "forestry.speciesForest",
      "second": "forestry.speciesValiant",
      "chance": 0.2,
      "temperature": "ICY",
      "maxTemperature": "COLD",
      "time": "night"
    }
  ]
}
```

| Ponte                          | Macchina                             | Chiavi della voce                                                                                                                                                                                                         |
| ------------------------------ | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `forestry:carpenter`           | Carpentiere                          | `packagingTime`, int, facoltativo, predefinito 20; `liquid`, un fluido, facoltativo; `box`, un oggetto, facoltativo, predefinito `empty`; `product`, un oggetto; `materials`, un `pattern`                                |
| `forestry:centrifuge`          | Centrifuga                           | `timePerItem`, int, facoltativo, predefinito 20; `resource`, un oggetto; `products`, una `map:stack:float` di oggetti con probabilità; una probabilità omessa è 1.0                                                       |
| `forestry:fabricator`          | Fabbricatore termoionico             | `plan`, un oggetto, facoltativo, predefinito `empty`; `molten`, un fluido; `result`, un oggetto; `pattern`, un `pattern`                                                                                                  |
| `forestry:fabricator_smelting` | Fusione del Fabbricatore termoionico | `resource`, un oggetto; `molten`, un fluido; `meltingPoint`, int                                                                                                                                                          |
| `forestry:fermenter`           | Fermentatore                         | `resource`, un oggetto; `fermentationValue`, int, facoltativo, predefinito 100; `modifier`, float, facoltativo, predefinito 1.0; `output`, un fluido; `liquid`, un fluido, facoltativo                                    |
| `forestry:fermenter_ore`       | Fermentatore (minerali)              | `resource`, un nome del dizionario dei minerali; `fermentationValue`, int, facoltativo, predefinito 100; `modifier`, float, facoltativo, predefinito 1.0; `output`, un fluido; `liquid`, un fluido, facoltativo           |
| `forestry:moistener`           | Inumiditore                          | `resource`, un oggetto; `product`, un oggetto; `timePerItem`, int, facoltativo, predefinito 20                                                                                                                            |
| `forestry:squeezer`            | Spremitore                           | `timePerItem`, int, facoltativo, predefinito 20; `resources`, una lista da uno a nove oggetti; `liquid`, un fluido; `remnants`, un oggetto, facoltativo, predefinito `empty`; `chance`, int, facoltativo, predefinito 100 |
| `forestry:still`               | Alambicco                            | `timePerUnit`, int, facoltativo, predefinito 100; `input`, un fluido; `output`, un fluido                                                                                                                                 |
| `forestry:hygroregulator`      | Igroregolatore                       | `resource`, un fluido; `transferTime`, int; `tempChange`, float; `humidChange`, float                                                                                                                                     |
| `forestry:squeezer_container`  | Spremitore (contenitori)             | `container`, un oggetto; `time`, int; `remnants`, un oggetto; `chance`, float                                                                                                                                             |
| `forestry:fermenter_fuel`      | Combustibile del fermentatore        | `item`, un oggetto; `fermentPerCycle`, int; `burnDuration`, int                                                                                                                                                           |
| `forestry:moistener_resource`  | Risorse dell'inumiditore             | `item`, un oggetto; `product`, un oggetto; `stage`, int; `moistenerValue`, int                                                                                                                                            |
| `forestry:rain_substrate`      | Substrati del Rainmaker              | `item`, un oggetto; `duration`, int, facoltativo; `speed`, float                                                                                                                                                          |
| `forestry:bronze_engine_fuel`  | Combustibile del Motore di bronzo    | `fluid`, un nome di fluido; `powerPerCycle`, int; `burnDuration`, int; `dissipationMultiplier`, int                                                                                                                       |
| `forestry:copper_engine_fuel`  | Combustibile del Motore di rame      | `fuel`, un oggetto; `powerPerCycle`, int; `burnDuration`, int                                                                                                                                                             |
| `forestry:generator_fuel`      | Combustibile del Motore elettrico    | `fuel`, un fluido; `eu`, int; `rate`, int                                                                                                                                                                                 |
| `forestry:bee_product`         | Prodotti delle api                   | `species`, un uid di specie di ape come `forestry.speciesForest`; `output`, un oggetto; `chance`, un numero sopra 0 e fino a 1. Un `remove` dà l'uid della specie come `input` e l'oggetto come `output`                  |
| `forestry:bee_specialty`       | Prodotti speciali delle api          | `species`, un uid di specie di ape; `output`, un oggetto; `chance`, un numero sopra 0 e fino a 1. Un `remove` dà l'uid della specie come `input` e l'oggetto come `output`                                                |
| `forestry:bee_mutation`        | Mutazioni delle api                  | `output`, `first` e `second`, uid di specie di ape; `chance`, un numero sopra 0 e fino a 1; condizioni facoltative `secret`, `temperature`, `maxTemperature`, `humidity`, `maxHumidity` e `time`                          |
| `forestry:charcoal_wall`       | Pareti della carbonaia               | `block`, un blocco; `amount`, int                                                                                                                                                                                         |
| `forestry:charcoal_wall_state` | Pareti della carbonaia (stato)       | `state`, uno stato di blocco; `amount`, int                                                                                                                                                                               |

Carpentiere e Fabbricatore prendono la griglia come `pattern`. I loro pattern non hanno un flag di specchiatura, e Forestry rifiuta un'alternativa `|`, quindi scrivi ogni alternativa come nome del dizionario dei minerali. Nel Carpentiere `liquid` può essere omesso. `resources` dello Spremitore è una lista, scritta come `["minecraft:sugar"]`; una stringa sola non funziona più. `remnants` e `chance` dello Spremitore vanno insieme: dai entrambi o nessuno. Una voce `rain_substrate` senza `duration` è un substrato inverso che il Rainmaker prende come carica di dissipazione predefinita. In `bronze_engine_fuel` il fluido si scrive solo col nome, come `water`, e una voce `remove` lo nomina allo stesso modo. Le voci predefinite di `generator_fuel` usano uno stack da 1 mB, quindi un pacchetto scrive `"bio.ethanol 1"` per il suo combustibile.

L'Igroregolatore e i combustibili senza prodotto non hanno un `output` da confrontare, quindi una voce `remove` per loro dà solo `input`.

Un `remove` salta la rimozione propria di Forestry, quindi Alambicco e Fermentatore tengono il fluido di una ricetta tolta nelle loro liste di fluidi accettati, e il serbatoio lo accetta ancora. Una macchina che la config di Forestry disabilita non ha una lista di ricette, e il suo ponte registra che non riesce a trovarla. Le liste dei combustibili vengono riempite durante la pre-inizializzazione di Forestry, quindi un ponte le cambia solo dopo.

`forestry:fermenter_ore` prende come `resource` un nome del dizionario dei minerali senza `#`, come `treeSapling`, e per il resto ha le chiavi, i predefiniti e l'elenco delle ricette di `forestry:fermenter`.

I ponti delle api indicano una specie con il suo uid, come `forestry.speciesForest`, e una specie non registrata salta la voce. `bee_product` aggiunge un prodotto che un'ape di quella specie fa nell'apiario, e `bee_specialty` aggiunge un prodotto speciale, che un'ape fa solo mentre è giubilante, cioè contenta dell'ambiente circostante; ciascuno prende un `chance` sopra 0 e fino a 1. Un `remove` per entrambi dà l'uid della specie come `input` e l'oggetto come `output`. Il confronto avviene sull'oggetto, quindi il `chance` della voce non viene confrontato e la rimozione toglie il prodotto qualunque sia il suo chance.

`forestry:bee_mutation` aggiunge una mutazione di due specie genitrici in un unico risultato. `chance` è una frazione e Forestry la salva come percentuale intera, arrotondata, quindi `0.2` vale il 20 per cento. `secret` è true o false e segna la mutazione come segreta, come fa Forestry per le sue. `temperature` e `humidity` sono nomi come `ICY`, `COLD`, `NORMAL`, `WARM`, `HOT`, `HELLISH` (e `NONE`) e `ARID`, `NORMAL`, `DAMP`; con una chiave `max` accanto danno un intervallo, e una chiave `max` da sola viene rifiutata. `time` è `day` o `night`. A una mutazione non si può dare un tipo di bioma, un intervallo di date o un requisito di blocco. Un `remove` prende un uid genitore come `input` e l'uid del risultato come `output`; `output` da solo toglie ogni mutazione che produce quella specie.

I due ponti della carbonaia aggiungono una parete per la carbonaia. `forestry:charcoal_wall` prende un intero blocco di qualsiasi stato, e `forestry:charcoal_wall_state` uno stato di blocco, scritto come `minecraft:stone[variant=granite]`. `amount` è quanto carbone la parete aggiunge, da -7 a 54 con la quantità di carbone predefinita di Forestry. Forestry rifiuta ogni altra quantità, e RDPL registra quella voce come fallita. Un `remove` su uno dei due ponti dà il nome del blocco come `input` e toglie ogni parete che corrisponde, qualunque ponte l'abbia aggiunta, mentre la rimozione propria di Forestry ne toglie solo la prima.

### Macchine IndustrialCraft 2

IndustrialCraft 2 esiste in due versioni che condividono l'id di mod `ic2`, quella sperimentale e IndustrialCraft 2 Classic, e il loro codice delle macchine è diverso. I ponti per la versione sperimentale sono descritti qui e hanno la voce `class:` di [Opzioni del pack](02-how-packs-work.md#opzioni-del-pack) nel loro `requires`, quindi restano inattivi con Classic. I ponti Classic sono nella sezione successiva.

```json
{
  "bridge": "ic2:macerator",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    {
      "input": "minecraft:cobblestone*2",
      "metadata": "{}",
      "replace": false,
      "outputs": ["minecraft:gravel"]
    }
  ]
}
```

Un `input` si scrive come `modid:item@meta*quantità`, `OreDict:nome*quantità` oppure, per un fluido, `Fluid:nome*quantità`. Omettere `@meta` vuol dire metadato 0, e `@*` corrisponde a qualsiasi metadato. `metadata` è un testo nella forma di un compound NBT, come `{minHeat:1000}`, e `{}` quando la macchina non ne ha bisogno. Con `replace` impostato a `true` una ricetta esistente per lo stesso input viene sostituita. Un oggetto sconosciuto viene registrato e la voce viene saltata.

| Ponte                        | Macchina                                         | Chiavi della voce                                                                                      |
| ---------------------------- | ------------------------------------------------ | ------------------------------------------------------------------------------------------------------ |
| `ic2:macerator`              | Macerator                                        | `input`, `metadata`, `replace`, `outputs`, un elenco di oggetti                                        |
| `ic2:extractor`              | Estrattore                                       | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:compressor`             | Compressore                                      | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:centrifuge`             | Centrifuga termica                               | `input`, `metadata` con `minHeat`, `replace`, `outputs`                                                |
| `ic2:block_cutter`           | Taglia-blocchi                                   | `input`, `metadata` con `hardness`, `replace`, `outputs`                                               |
| `ic2:blast_furnace`          | Altoforno                                        | `input`, `metadata` con `fluid` e `duration`, `replace`, `outputs`                                     |
| `ic2:metal_former_extruding` | Formatrice di metallo (estrusione)               | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:metal_former_cutting`   | Formatrice di metallo (taglio)                   | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:metal_former_rolling`   | Formatrice di metallo (laminazione)              | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:ore_washing`            | Impianto di lavaggio minerali                    | `input`, `metadata` con `amount`, `replace`, `outputs`                                                 |
| `ic2:canner_bottle`          | Macchina per il riempimento                      | `container`, `fill`, entrambi scritti come un `input`; `output`, un oggetto                            |
| `ic2:canner_enrich`          | Macchina per l'arricchimento                     | `fluid`, un fluido; `additive`, scritto come un `input`; `output`, un fluido                           |
| `ic2:fermenter`              | Fermentatore                                     | `input`, un nome di fluido; `inputAmount`; `heat`; `output`, un nome di fluido; `outputAmount`         |
| `ic2:electrolyzer`           | Elettrolizzatore                                 | `input`, un nome di fluido; `inputAmount`; `euPerTick`; `ticksNeeded`; `outputs`, un elenco di oggetti |
| `ic2:semi_fluid_generator`   | Generatore semifluido                            | `fluidName`; `energyPerMb`; `energyPerTick`                                                            |
| `ic2:fluid_heat_generator`   | Fornace a combustibile liquido                   | `fluidName`; `amount`; `heat`                                                                          |
| `ic2:liquid_heatup`          | Scambiatore di calore a liquido (riscaldamento)  | `fluidName`, il fluido freddo; `fluidOutput`; `huPerMB`                                                |
| `ic2:liquid_cooldown`        | Scambiatore di calore a liquido (raffreddamento) | `fluidName`, il fluido caldo; `fluidOutput`; `huPerMB`                                                 |
| `ic2:matter_amplifier`       | Amplificatori del Mass Fabricator                | `input`, `amplification`, `metadata`, `replace`                                                        |
| `ic2:recycler_blacklist`     | Lista nera del Riciclatore                       | `input`                                                                                                |
| `ic2:recycler_whitelist`     | Lista bianca del Riciclatore                     | `input`                                                                                                |
| `ic2:scrapbox_drops`         | Drop della Scatola di scarti                     | `drop`, un oggetto; `weight`, un numero rispetto agli altri drop                                       |

Gli `outputs` dell'Elettrolizzatore sono oggetti con `fluidName`, `fluidAmount` e `tankDirection`, un nome di lato; è il tipo `objects` della tabella dei tipi di argomento sotto [Ricette delle macchine](#ricette-delle-macchine). Una voce `remove` confronta `input` e `output` dove la lista della macchina contiene entrambi. Il Fermentatore e l'Elettrolizzatore confrontano una voce `remove` sul nome del fluido di output. I combustibili fluidi, lo scambiatore di calore e le liste del Riciclatore non hanno un output da confrontare, quindi le loro voci `remove` danno solo `input`, e anche gli amplificatori del Mass Fabricator funzionano allo stesso modo. I drop della Scatola di scarti confrontano `output`, cioè l'oggetto. Le macchine che tengono una cache di ricette, dal Macerator alle liste del Riciclatore, vengono aggiornate dopo una modifica, come mostrato sopra sotto `refresh`, quindi una ricetta rimossa smette di funzionare subito. Dai le chiavi dei metadati elencate nella tabella: una ricetta dell'Altoforno con `{}` ha `fluid` e `duration` a 0 e non gira mai.

IndustrialCraft 2 non ha un archivio che un ponte possa cambiare per quattro cose, quindi non hanno un ponte: le ricette del Riciclatore in sé (usa le due liste sopra), le macchine che svuotano e riempiono i contenitori di fluidi, la fornace (legge le ricette di fusione vanilla, vedi [Ricette e combustibili della fornace](#ricette-e-combustibili-della-fornace)) e le ricette di crafting avanzato, che sono ricette del tavolo da crafting.

Il Fermentatore e l'Elettrolizzatore passano anche dall'adattatore `ic2_native`, con le macchine `fermenter` ed `electrolyzer`, quindi una voce `remove` per l'uno o l'altro va per nome del fluido di output, e le chiavi di `add` sono quelle della tabella. I drop della Scatola di scarti passano dallo stesso adattatore, con la macchina `scrapbox`. Dopo ogni modifica, una rimozione, un'aggiunta o un ripristino, il ponte ricalcola i limiti di probabilità cumulativi dei drop, così i drop rimasti dividono la probabilità in base ai loro pesi.

### Macchine IndustrialCraft 2 Classic

I ponti Classic si caricano solo con IndustrialCraft 2 Classic, che riconoscono dalla voce `class:` del loro `requires`. Ogni voce `add` richiede un `id`, un nome a scelta per la ricetta; un duplicato riceve un suffisso. La macchina per il riempimento, il suo combustibile e le sue ricette di riparazione passano dall'adattatore `ic2classic_native`, quindi i loro file di ponte indicano un `machine` al posto di `class`, `add` e `list`.

```json
{
  "bridge": "ic2classic:macerator",
  "remove": [
    { "input": "minecraft:redstone_ore" }
  ],
  "add": [
    {
      "id": "pack_gravel",
      "input": { "stack": "minecraft:cobblestone", "amount": 2 },
      "output": "minecraft:gravel"
    }
  ]
}
```

| Ponte                               | Macchina                                       | Chiavi della voce                                                                                                                                                                                                                                |
| ----------------------------------- | ---------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `ic2classic:macerator`              | Macerator                                      | `id`; `input`, un oggetto con `stack` e `amount`; `output`, un oggetto; `xp`, numero, facoltativo, predefinito 0                                                                                                                                 |
| `ic2classic:compressor`             | Compressore                                    | `id`, `input`, `output`, `xp`, numero, facoltativo, predefinito 0                                                                                                                                                                                |
| `ic2classic:extractor`              | Estrattore                                     | `id`, `input`, `output`, `xp`, numero, facoltativo, predefinito 0                                                                                                                                                                                |
| `ic2classic:sawmill`                | Segheria                                       | `id`, `input`, `output`, `xp`, numero, facoltativo, predefinito 0                                                                                                                                                                                |
| `ic2classic:massfab_amplifier`      | Amplificatori del Mass Fabricator              | `input`, un oggetto; `amplification`, numero intero; `id`, facoltativo; l'output di materia UU è aggiunto da IC2 Classic                                                                                                                         |
| `ic2classic:recycler`               | Riciclatore                                    | `id`, `input`, `output`                                                                                                                                                                                                                          |
| `ic2classic:electrolyzer_charge`    | Elettrolizzatore (carica)                      | `id`; `input`, un oggetto; `output`, un oggetto; `energy`, numero intero                                                                                                                                                                         |
| `ic2classic:electrolyzer_discharge` | Elettrolizzatore (scarica)                     | `id`, `input`, `output`, `energy`                                                                                                                                                                                                                |
| `ic2classic:electrolyzer_both`      | Elettrolizzatore (entrambi i sensi)            | `id`, `input`, `output`, `energy`; una sola ricetta che carica e scarica                                                                                                                                                                         |
| `ic2classic:fluid_generator`        | Generatore di fluidi                           | `fluid`, un nome di fluido; `burnTicks`, numero intero; `euPerTick`, un numero                                                                                                                                                                   |
| `ic2classic:rare_earth`             | Estrattore di terre rare                       | `value`, un numero; `items`, un elenco di oggetti                                                                                                                                                                                                |
| `ic2classic:scrapbox`               | Drop della Scatola di scarti                   | `drop`, un oggetto; `chance`, un numero                                                                                                                                                                                                          |
| `ic2classic:canner`                 | Macchina per il riempimento                    | `container`, un oggetto; `input`, un oggetto o un nome di minerale che inizia con `#`; `output`, un oggetto; `amount`, facoltativo                                                                                                               |
| `ic2classic:canner_fuel`            | Combustibile della macchina per il riempimento | `item`, un oggetto; `amount`, obbligatorio, da 1 a 1000000; `multiplier`, facoltativo, predefinito 0                                                                                                                                             |
| `ic2classic:canner_effect`          | Macchina per il riempimento (effetto)          | `item`, un oggetto; `effect`, numero intero da 1 a 1023                                                                                                                                                                                          |
| `ic2classic:canner_repair`          | Macchina per il riempimento (riparazione)      | `item`, un oggetto danneggiabile di IC2 Classic; `meta`, numero intero da 0 a 32767, facoltativo, predefinito 32767; `input`, un oggetto o un nome di minerale che inizia con `#`; `amount`, facoltativo; `effect`, numero intero da 1 a 1000000 |

Nelle macchine una voce `remove` confronta `input` e `output`. Il Generatore di fluidi e l'Estrattore di terre rare danno solo `input`, e la Scatola di scarti dà `output`. Un `remove` del Riciclatore non può impedire che un oggetto venga riciclato, perché gli oggetti senza ricetta ricadono sugli scarti nella macchina stessa. Una ricetta dell'Elettrolizzatore che funziona in entrambi i sensi è una sola voce in `ic2classic:electrolyzer_both`; rimuoverla lì elimina entrambe le direzioni, mentre una rimozione nel ponte di carica o in quello di scarica lascia l'altra direzione. Se un `id` è già usato, il ponte riprova come `id_2`, `id_3` e così via fino a 99 prima di rinunciare. Dopo una modifica alla Scatola di scarti il ponte ricalcola da sé le probabilità dei drop.

`ic2classic:canner_repair` elenca le ricette di riparazione della Macchina per il riempimento, quindi una voce `remove` confronta `input`, e un `all` a livello di file le rimuove tutte.

`ic2classic:canner_effect` imposta quale id di effetto la Macchina per il riempimento dà a un oggetto. Un `add` dà all'oggetto un id di effetto, e una voce `remove` indica `item` e gli toglie l'id di effetto. L'effetto stesso, cioè cosa fa l'id quando l'oggetto viene riempito, è codice di IC2 Classic, quindi un pacchetto può solo collegare a un oggetto un id che esiste già; un effetto nuovo sta sotto Esclusi nel [riferimento](11-reference.md).

IndustrialCraft 2 Classic non ha un ponte per la fornace (legge le ricette di fusione vanilla), per le ricette di crafting avanzato (sono ricette del tavolo da crafting), per il registro di scansione dei minerali e per il registro dei teletrasporti, nessuno dei quali è una lista di ricette di macchine.

### Macchine Extra Utilities 2

I ponti di Extra Utilities 2 si caricano solo quando Extra Utilities 2 è installato. Fornace, frantoio, incantatore, risonatore e i dieci generatori passano tutti dall'adattatore `extrautils2_native`, e ogni file di ponte indica la macchina o il generatore come suo `machine`.

```json
{
  "bridge": "extrautils2:crusher",
  "remove": [
    { "input": "minecraft:blaze_rod" }
  ],
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget 0*9", "secondary": "minecraft:gravel", "chance": 0.25, "energy": 6000, "time": 100 }
  ]
}
```

```json
{
  "bridge": "extrautils2:resonator",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "energy": 4000, "ownerTag": false, "rainbow": true, "requirementText": "Richiede un arcobaleno" }
  ]
}
```

| Ponte                              | Macchina                        | Chiavi della voce                                                                                                                                     |
| ---------------------------------- | ------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `extrautils2:furnace`              | Fornace                         | `input`, un oggetto; `output`, un oggetto; `energy`, facoltativo, predefinito 2000; `time`, facoltativo, predefinito 200                              |
| `extrautils2:crusher`              | Frantoio                        | `input`, `output`; `secondary` e `chance` insieme, facoltativi; `energy`, facoltativo, predefinito 4000; `time`, facoltativo, predefinito 200         |
| `extrautils2:enchanter`            | Incantatore                     | `input`, `output`; `lapis`, numero intero; `gem`, un nome di minerale; `energy`, obbligatorio; `time`, facoltativo                                    |
| `extrautils2:resonator`            | Risonatore                      | `input`, `output`; `energy`, numero intero; `ownerTag`, `true` o `false`; `requirementText`, facoltativo; `rainbow`, facoltativo, predefinito `false` |
| `extrautils2:generator_tnt`        | Generatore di TNT               | `input`, un oggetto; `energy`, RF totali; `rate`, RF per tick, obbligatorio                                                                           |
| `extrautils2:generator_pink`       | Generatore rosa                 | `input`, `energy`, `rate`, obbligatorio                                                                                                               |
| `extrautils2:generator_netherstar` | Generatore di stella del Nether | `input`, `energy`, `rate`, obbligatorio                                                                                                               |
| `extrautils2:generator_ender`      | Generatore dell'End             | `input`, `energy`, `rate`, obbligatorio                                                                                                               |
| `extrautils2:generator_dragon`     | Generatore del drago            | `input`, `energy`, `rate`, obbligatorio                                                                                                               |
| `extrautils2:generator_ice`        | Generatore di ghiaccio          | `input`, `energy`, `rate`, obbligatorio                                                                                                               |
| `extrautils2:generator_death`      | Generatore della morte          | `input`, `energy`, `rate`, obbligatorio                                                                                                               |
| `extrautils2:generator_lava`       | Generatore di lava              | `energy`, `rate`; `fluid`, un nome di fluido; `amount`, in millibuckets                                                                               |
| `extrautils2:generator_redstone`   | Generatore di redstone          | `energy`, `rate`; `item`, un oggetto o un nome di minerale; `count`; `fluid`; `amount`                                                                |
| `extrautils2:generator_slime`      | Generatore di slime             | `energy`, `rate`; `item`; `count`; `item2`, un oggetto con la sua quantità                                                                            |

Per la Fornace, il Frantoio e l'Incantatore, `energy` è l'RF totale che una lavorazione consuma e `time` è il tempo di lavorazione in tick (da 1 a 1000000). L'Incantatore richiede `energy`; senza `time` usa la velocità dell'Incantatore, 40 RF per tick. `secondary` e `chance` del Frantoio devono essere entrambi indicati o entrambi omessi. Sul Risonatore, `rainbow` impostato su `true` fa avanzare la ricetta solo mentre un Generatore Arcobaleno sulla stessa frequenza fornisce potenza, e imposta il testo del requisito a "[Richiede un Generatore Arcobaleno attivo]" a meno che `requirementText` non dia un altro testo. Senza `rainbow`, `requirementText` cambia solo il testo mostrato. Una closure `shouldProgress` del Risonatore (una funzione Groovy) non ha una forma di dati, quindi un pack non può impostarne una; `rainbow` copre il caso standard.

Il primo gruppo di generatori prende un oggetto bruciabile. Il suo tempo di combustione è `energy` diviso `rate`, e `rate` è obbligatorio. Anche il Generatore di ghiaccio accetta la neve, che è uno dei suoi combustibili. Gli ultimi tre generatori prendono una ricetta con gli input mostrati, e una chiave che la macchina non ha viene rifiutata. Un `remove` confronta l'oggetto, o per il Frantoio `input` e `output`. Le ricette incorporate della Fornace rispecchiano la fusione vanilla, quindi un `remove` su `extrautils2:furnace` non le confronta mai: rimuovile tramite la fusione vanilla (vedi [Ricette e combustibili della fornace](#ricette-e-combustibili-della-fornace)), e usa il ponte solo per aggiungere ricette valide per la sola fornace. La ricetta predefinita del Generatore rosa non ha input elencati, quindi un `remove` non la toglie mai. Il ponte dell'Incantatore si apre solo quando Extra Utilities 2 ha impostato le sue macchine, e i generatori e le altre macchine ripristinano una ricetta rimossa nel suo vecchio posto a ogni ricaricamento.

Sei generatori non hanno un ponte. I generatori della fornace, del sopravvissuto e dell'overclock usano i tempi di combustione vanilla, che cambiano tramite un gestore di combustibili di Forge. I generatori di pozioni, di incantesimi e culinario calcolano il loro output dallo stack, quindi non esiste una lista di ricette per loro.

Il ponte Grid Power (`extrautils2:grid_power`) imposta il moltiplicatore di potenza, la scala e la potenza di base di un generatore passivo. Ogni voce indica un `generator`, uno dei tipi di generatore passivo di Extra Utilities 2, confrontato senza distinguere maiuscole e minuscole. Dai un `multiplier`, uno `scaling`, un `basePower` o più di questi insieme. `basePower` è la potenza di base del generatore in GP, il numero che Extra Utilities 2 mostra come "Base Power Given": l'output del generatore viene moltiplicato per il tuo valore diviso per quello originale, quindi il Pannello solare con `basePower` 3 dà tre volte il suo output normale, e un valore uguale all'originale non cambia nulla. La descrizione continua a mostrare il numero originale. Il livello di potenza di chiusura non è modificabile. Questo ponte non ha `remove`: togli la voce dal file, o l'intero pack, e ricarica, e i valori del generatore tornano esattamente com'erano.

```json
{
  "bridge": "extrautils2:grid_power",
  "add": [
    { "generator": "dragon", "multiplier": "solar" },
    { "generator": "netherstar", "scaling": [80, 0.66, 160, 0.5] },
    { "generator": "wind", "basePower": 3 }
  ]
}
```

| Chiave       | Obbligatorio                                  | Tipo            | Predefinito              | Significato                                                                                                                                  |
| ------------ | --------------------------------------------- | --------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `generator`  | Sì                                            | Testo           | Nessuno                  | Il tipo di generatore passivo. L'errore elenca i nomi accettati.                                                                             |
| `multiplier` | Uno tra `multiplier`, `scaling` o `basePower` | Numero o testo  | Il valore prima del pack | Un numero da 0 a 1000000, o uno tra `constant`, `solar`, `lunar` o `wind`.                                                                   |
| `scaling`    | Uno tra `multiplier`, `scaling` o `basePower` | Array di numeri | Il valore prima del pack | Coppie di una soglia di potenza (GP, da 0 a 1000000000, crescente) e un fattore (da 0 a 1), come `[80, 0.66, 160, 0.5]`.                     |
| `basePower`  | Uno tra `multiplier`, `scaling` o `basePower` | Numero          | Il valore prima del pack | Un numero da 0 a 1000000, la potenza di base del generatore in GP. L'output viene scalato da questo rispetto alla potenza di base originale. |

### Botania

I ponti di Botania si caricano solo quando Botania è installato. La maggior parte sono ponti semplici che dichiarano le proprie chiavi nel file del ponte. I fiori speciali, i tipi di pozione, le voci del Lexicon, le pagine del Lexicon e le mappature di ricette del Lexicon passano dall'adattatore `botania_native`, quindi i loro file di ponte indicano un `machine` al posto di `class`, `add` e `list`. Il builder di agglomerazione di Botania Tweaks e le pagine di agglomerazione passano dallo stesso adattatore (vedi Botania Tweaks più sotto). Questi sono i limiti noti:

- Rimuovere per output rimuove anche le ricette del dizionario dei minerali che producono quell'oggetto.
- Rimuovere l'output di un fiore speciale (Petal Apothecary) rimuove ogni ricetta dell'apothecary per un fiore speciale, perché gli output combaciano senza NBT.
- Una ricetta rimossa compare ancora nella sua pagina del Lexicon.
- Infusione di mana, alchimia ed evocazione condividono un'unica lista di ricette, quindi un remove per output in un ponte rimuove anche le ricette corrispondenti degli altri due.
- Una ricetta il cui input è un contenitore di fluido non combacia mai con un selettore per nome di fluido.
- Un fiore piazzato la cui chiave è stata rimossa resta nel mondo e non fa nulla.
- Le pagine di ricetta del Lexicon (crafting, infusion, rune, petal, elven) prendono la prima ricetta il cui output combacia con l'oggetto e il meta della voce, senza NBT; una pagina di crafting prende un id `recipe` o un elenco di id; una pagina di brew prende i testi `brew` e `bottom`. Un `remove` su `botania:lexicon_entry` con `input` impostato su `#<nome della categoria>` rimuove ogni voce di quella categoria, e su `botania:lexicon_page` con `input` impostato su `#<nome della voce>` rimuove le pagine di quella voce.
- Una mappatura di ricetta del Lexicon decide quale voce e quale pagina il Lexicon apre per un oggetto. Un remove toglie solo la mappatura; la pagina resta.
- Un `remove` su `botania:mana_infusion` con `input` impostato su `#catalyst:<blocco>` o `#catalyst:<blocco>:<meta>` toglie le ricette della lista condivisa che usano quel blocco catalizzatore, come `#catalyst:botania:alchemycatalyst`; una ricetta senza catalizzatore non combacia mai. Solo l'infusione di mana ha il ruolo di catalizzatore.
- Un fiore aggiunto con `mini` viene tolto insieme al suo mini fiore quando il pack si ricarica; togliere un fiore di Botania stesso non toglie il suo fiore Chibi, che resta sotto la propria chiave.

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "output": "botania:petal 0" }
  ],
  "add": [
    { "output": "mypack:mossy_petal", "inputs": ["minecraft:cobblestone", "minecraft:vine"] }
  ]
}
```

```json
{
  "bridge": "botania:mana_infusion",
  "remove": [
    { "input": "#catalyst:botania:conjurationcatalyst" }
  ],
  "add": [
    { "output": "minecraft:emerald", "input": "minecraft:bone", "mana": 700, "catalyst": "botania:alchemycatalyst" }
  ]
}
```

```json
{
  "bridge": "botania:brew",
  "add": [
    {
      "brew": {
        "key": "mypack_quick",
        "name": "mypack.quick",
        "cost": 1200,
        "incense": false,
        "bloodPendant": false,
        "effects": [{ "potion": "minecraft:speed", "duration": 200, "amplifier": 0 }]
      }
    }
  ]
}
```

| Ponte                      | Macchina                                      | Chiavi della voce                                                                                                                                                                                                                                                                                                                                                                                                                           |
| -------------------------- | --------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botania:apothecary`       | Petal Apothecary                              | `output`, un oggetto; `inputs`, un elenco di ingredienti                                                                                                                                                                                                                                                                                                                                                                                    |
| `botania:brew`             | Tipi di pozione                               | `brew`, un oggetto con `key`, `name`, `color`, `cost`, `effects`, `incense` e `bloodPendant`; `color` è facoltativo, predefinito 16777215 (0xFFFFFF); ogni effetto ha `potion`, `duration` e `amplifier`; `incense` e `bloodPendant` sono facoltativi, `true` o `false`, predefinito `true`, e `false` tiene la pozione fuori dai bastoncini d'incenso o dal pendente di sangue. Un remove prende la `key` del tipo di pozione come `input` |
| `botania:brew_recipe`      | Ricette di pozione                            | `brew`, la chiave di un tipo di pozione; `inputs`, un elenco di ingredienti                                                                                                                                                                                                                                                                                                                                                                 |
| `botania:elven_trade`      | Elven Trade                                   | `outputs`, un elenco di oggetti; `inputs`, un elenco di ingredienti                                                                                                                                                                                                                                                                                                                                                                         |
| `botania:flower_menu`      | Menu creativo dei fiori                       | `key`, la chiave di un fiore speciale                                                                                                                                                                                                                                                                                                                                                                                                       |
| `botania:flowers`          | Fiori speciali (adattatore)                   | `key`; `class`, la classe del fiore; `mod`, facoltativo, predefinito `botania`; `mini`, facoltativo, la classe di un mini fiore, registrato come `<key>Chibi` con la sua firma, la sua voce nella tabella dei mini fiori e la ricetta di infusione di mana che trasforma il fiore in esso                                                                                                                                                   |
| `botania:knowledge`        | Tipi di conoscenza del Lexicon                | `id`; `color`, un nome di colore, facoltativo, predefinito `RESET`; `autoUnlock`, `true` o `false`, facoltativo, predefinito `false`                                                                                                                                                                                                                                                                                                        |
| `botania:lexicon_category` | Categorie del Lexicon                         | `name`; `icon`, un oggetto con `path`; `priority`, un numero intero, facoltativo, predefinito 5                                                                                                                                                                                                                                                                                                                                             |
| `botania:lexicon_entry`    | Voci del Lexicon (adattatore)                 | `name`; `category`; `icon`, facoltativo; `priority`, facoltativo, `true` o `false`; `knowledge`, facoltativo, un id di tipo di conoscenza; `extra`, un oggetto o un elenco, facoltativo                                                                                                                                                                                                                                                     |
| `botania:lexicon_page`     | Pagine del Lexicon (adattatore)               | `entry`, il nome della voce del Lexicon; `type`; `name`; `index`, facoltativo; `resource` per un'immagine; `entity` e `size` per una pagina di entità, `size` un numero intero da 1 in su; `recipe` per una pagina di crafting, un id o un elenco; `output` per una pagina di petal, rune, infusion o elven, un oggetto o un elenco; `brew` e `bottom` per una pagina di brew                                                               |
| `botania:lexicon_mapping`  | Mappature di ricette del Lexicon (adattatore) | `stack`, un oggetto; `entry`, il nome della voce del Lexicon; `page`, un numero intero da 0 all'ultima pagina della voce. Un add viene rifiutato quando lo stack ha già una mappatura, la voce è sconosciuta o la pagina è fuori intervallo. Un remove prende l'oggetto mappato come `input`, o `#<nome della voce>` per ogni mappatura di una voce                                                                                         |
| `botania:magnet_block`     | Lista nera del magnete di mana (blocchi)      | `block`, un nome di blocco; `meta`, un numero intero                                                                                                                                                                                                                                                                                                                                                                                        |
| `botania:magnet_item`      | Lista nera del magnete di mana (oggetti)      | `item`, un oggetto                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `botania:mana_alchemy`     | Alchimia di mana                              | `output`, un oggetto; `input`, un ingrediente; `mana`, un numero intero, facoltativo, predefinito 100                                                                                                                                                                                                                                                                                                                                       |
| `botania:mana_conjuration` | Evocazione di mana                            | `output`, un oggetto; `input`, un ingrediente; `mana`, un numero intero, facoltativo, predefinito 100                                                                                                                                                                                                                                                                                                                                       |
| `botania:mana_infusion`    | Infusione di mana                             | `output`, un oggetto; `input`, un ingrediente; `mana`, un numero intero, facoltativo, predefinito 100; `catalyst`, uno stato di blocco, facoltativo, come `botania:alchemycatalyst`                                                                                                                                                                                                                                                         |
| `botania:orechid`          | Orechid                                       | `ore`, un nome di minerale; `weight`, un numero intero                                                                                                                                                                                                                                                                                                                                                                                      |
| `botania:orechid_ignem`    | Orechid Ignem                                 | `ore`, un nome di minerale; `weight`, un numero intero                                                                                                                                                                                                                                                                                                                                                                                      |
| `botania:pure_daisy`       | Pure Daisy                                    | `input`, uno stato di blocco; `output`, uno stato di blocco; `time`, facoltativo, un numero intero                                                                                                                                                                                                                                                                                                                                          |
| `botania:rune_altar`       | Altare delle rune                             | `output`, un oggetto; `mana`, un numero intero; `inputs`, un elenco di ingredienti                                                                                                                                                                                                                                                                                                                                                          |

Un `remove` per `input` prende le ricette che contengono tutti gli input dati; con `exact: true` gli input della ricetta devono essere esattamente l'insieme dato.

### Tavoli da crafting

I banchi di ArmorPlus, il tavolo di Extreme Crafting di Avaritia, il tavolo di Extended Crafting e l'incudine di Better With Mods condividono un solo formato di ricetta. Ogni ponte si carica solo quando la sua mod è installata. Una ricetta è a forma (`pattern` e `key`) oppure senza forma (`ingredients`), mai tutte e due. Una voce `remove` toglie ricette per `output` o `input`; `{ "all": true }` non è ammesso su questi ponti. Un ricaricamento rimette quello che è stato tolto e scarta quello che è stato aggiunto.

```json
{
  "bridge": "avaritia:extreme_crafting",
  "remove": [
    { "output": "avaritia:resource" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:gold_ingot" }, "output": "minecraft:gold_block 0*2" },
    { "ingredients": ["minecraft:stone", "#ingotIron"], "output": "minecraft:diamond" }
  ]
}
```

Il tavolo di lavoro di Pyrotech accetta lo stesso formato di ricetta in `recipe` e in un `name`, con uno strumento facoltativo: `tool` è un oggetto o `#<ore name>` che il giocatore deve tenere in mano, e `toolDamage` è il danno che ogni crafting gli fa. I ponti `pyrotech:worktable_blacklist` e `pyrotech:worktable_whitelist` aggiungono un id di ricetta vanilla (`recipe`) alle liste del tavolo; un percorso `*` prende un'intera mod, come in `minecraft:*`. `stages`, facoltativo, è l'albero di stage che il giocatore deve avere per usare quella ricetta, come nella sezione Pyrotech più sotto.

```json
{
  "bridge": "pyrotech:worktable",
  "add": [
    { "name": "mypack:iron_plate", "recipe": { "ingredients": ["minecraft:iron_ingot", "minecraft:iron_ingot"], "output": "minecraft:iron_block" }, "tool": "pyrotech:iron_hammer", "toolDamage": 3 }
  ]
}
```

| Chiave        | Dove   | Valore                                                               | Cosa fa                                                                                                                                                                                                                                                                                                                   |
| ------------- | ------ | -------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`       | remove | oggetto o `#<ore name>`                                              | Corrisponde a qualsiasi ingrediente                                                                                                                                                                                                                                                                                       |
| `output`      | remove | oggetto                                                              | Corrisponde al risultato                                                                                                                                                                                                                                                                                                  |
| `output`      | add    | oggetto come `mod:item meta*count`, obbligatorio                     | Il risultato e la sua quantità                                                                                                                                                                                                                                                                                            |
| `pattern`     | add    | lista di righe                                                       | La griglia a forma, una stringa per riga, uno spazio per uno slot vuoto; ogni riga della stessa lunghezza e dentro la dimensione della tabella                                                                                                                                                                            |
| `key`         | add    | oggetto con nomi di un carattere associati a oggetti o `#<ore name>` | Cosa significa ogni carattere del pattern; ogni chiave deve essere usata. Un nome del dizionario senza oggetti viene rifiutato                                                                                                                                                                                            |
| `ingredients` | add    | lista di oggetti o `#<ore name>`                                     | Gli ingredienti senza forma, non più di quanti slot ha la tabella                                                                                                                                                                                                                                                         |
| `mirrored`    | add    | `true` o `false`, facoltativo                                        | Se vale anche il pattern specchiato; predefinito `false` per il Tavolo di Extreme Crafting di Avaritia, i tavoli di Extended Crafting, l'incudine di Better With Mods, il banco di Pyrotech e l'infusore di Better With Addons, e `true` altrimenti. ArmorPlus corrisponde in entrambi i modi, qualunque cosa dica questo |
| `tier`        | add    | numero intero da 0 a 4, facoltativo                                  | Solo Extended Crafting: `1` Basic, `2` Advanced, `3` Elite, `4` Ultimate; `0`, il predefinito, va bene in qualsiasi tavolo abbastanza grande                                                                                                                                                                              |
| `shape`       | remove | `shaped` o `shapeless`, facoltativo                                  | Limita il remove a ricette a forma o senza forma; da solo rimuove ogni ricetta di quella forma. Le tabelle di Extended Crafting non le distinguono, quindi lì registra un errore e non rimuove nulla                                                                                                                      |

| Ponte                       | Tavolo                                  | Griglia          |
| --------------------------- | --------------------------------------- | ---------------- |
| `armorplus:workbench`       | ArmorPlus Workbench                     | 3 x 3            |
| `armorplus:high_tech_bench` | ArmorPlus High-Tech Bench               | 5 x 5            |
| `armorplus:ulti_tech_bench` | ArmorPlus Ulti-Tech Bench               | 7 x 7            |
| `armorplus:champion_bench`  | ArmorPlus Champion Bench                | 9 x 9            |
| `avaritia:extreme_crafting` | Avaritia Extreme Crafting Table         | 9 x 9            |
| `extendedcrafting:table`    | Extended Crafting tables                | da 3 x 3 a 9 x 9 |
| `betterwithmods:anvil`      | Better With Mods Soulforged Steel Anvil | 4 x 4            |

Limiti: l'incudine di Better With Mods crafta anche ogni ricetta vanilla che ci entra, e un `remove` raggiunge solo la lista propria dell'incudine. Il tavolo di lavoro di Pyrotech crafta anche le ricette vanilla, a meno che la sua blacklist non le nasconda, e un `remove` raggiunge solo la sua lista. Non esiste un'opzione «Blacklist everything»: elenca invece le ricette vanilla o `mod:*`.

```json
{
  "bridge": "extendedcrafting:ender",
  "remove": [
    { "input": "minecraft:redstone_block" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:iron_ingot" }, "output": "minecraft:iron_block", "time": 10 }
  ]
}
```

`extendedcrafting:ender` (Ender Crafter) prende le chiavi del tavolo qui sopra tranne `tier`, su una griglia 3 x 3. `time` è il tempo di crafting in secondi interi, 1 o più; quando manca lo imposta la configurazione della mod. Un `remove` toglie ricette per `output` o `input`.

```json
{
  "bridge": "extendedcrafting:compression",
  "add": [
    { "output": "minecraft:gold_ingot 0*7", "input": "minecraft:clay_ball", "inputCount": 100, "catalyst": "minecraft:diamond", "consumeCatalyst": true, "powerCost": 10000, "powerRate": 1000 }
  ],
  "remove": [
    { "output": "extendedcrafting:singularity:6" }
  ]
}
```

`extendedcrafting:compression` (Compressor) prende `inputCount` oggetti per crafting, e `catalyst` va nello slot del catalizzatore ed è facoltativo: di default vale `extendedcrafting:material 11`, e la config `default_catalyst` della mod non viene letta. `consumeCatalyst` vale false di default. `powerCost` è il totale di RF e `powerRate` gli RF per tick, il valore predefinito della configurazione quando manca. Un remove per `input` toglie anche le ricette che usano quell'oggetto come catalizzatore.

```json
{
  "bridge": "extendedcrafting:combination",
  "add": [
    { "input": "minecraft:iron_block", "pedestals": ["minecraft:redstone", "minecraft:gold_ingot"], "output": "minecraft:diamond", "cost": 10000, "perTick": 100 }
  ]
}
```

`extendedcrafting:combination` (Crafting Core) prende `input` sul core e `pedestals`, una lista di oggetti o `#ore`. `cost` è il totale di RF e `perTick` gli RF per tick, il valore predefinito della configurazione quando manca. `cost` è un numero intero da 0 fino a 9223372036854775807.

```json
{
  "bridge": "avaritia:compressor",
  "add": [
    { "name": "mypack:iron_compressed", "output": "minecraft:iron_block", "cost": 9, "absolute": true, "ingredients": ["#ingotIron"] }
  ],
  "remove": [
    { "output": "avaritia:singularity" }
  ]
}
```

`avaritia:compressor` (Neutronium Compressor) prende `cost`, il numero di oggetti necessario, facoltativo, predefinito 300, e `ingredients`, una lista di oggetti o `#ore` di cui ne serve uno. `absolute: true` salta il fattore di bilanciamento di Avaritia, e `name` è il nome della ricetta.

```json
{
  "bridge": "armorplus:lava_infuser",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:clay_ball 0*2", "xp": 5.0 }
  ],
  "remove": [
    { "output": "armorplus:lava_infused_obsidian" }
  ]
}
```

`armorplus:lava_infuser` prende `input` e `output` come oggetti e un `xp` facoltativo (predefinito 0). Un `remove` per `input` o `output` ferma anche la macchina e nasconde la ricetta JEI.

### Pyrotech

I ponti di Pyrotech si caricano solo quando Pyrotech è installato; `pyrotech:stages` richiede anche Game Stages. Quattro di essi non aggiungono ricette: cambiano le impostazioni di Pyrotech come fa CraftTweaker, e ogni voce dice cosa cambia con `target`. Un file di macchina può mescolare più target. Un `remove` per `input` raggiunge solo `pyrotech:lists` e `pyrotech:fuel_modifier`, su tutti i loro target; per annullare gli altri elimina la voce e ricarica, e l'impostazione torna com'era.

```json
{
  "bridge": "pyrotech:stages",
  "add": [
    { "target": "drying_rack", "stages": { "and": ["chapter_1", { "not": "cursed" }] } },
    { "target": "crate", "stages": "chapter_2" }
  ]
}
```

```json
{
  "bridge": "pyrotech:lists",
  "add": [
    { "target": "campfire_fuel_whitelist", "item": "minecraft:coal_block" }
  ]
}
```

```json
{
  "bridge": "pyrotech:biome_speed",
  "add": [
    { "target": "drying_rack", "biome": "minecraft:desert", "speed": 2.0 }
  ]
}
```

```json
{
  "bridge": "pyrotech:fuel_modifier",
  "add": [
    { "target": "bloomery", "fuel": "minecraft:coal_block", "value": 1.5 }
  ]
}
```

| Nodo           | Cosa fa                                   |
| -------------- | ----------------------------------------- |
| `<stage name>` | Il giocatore deve avere quello stage.     |
| `and`          | Ogni nodo di una lista non vuota.         |
| `or`           | Un nodo qualsiasi di una lista non vuota. |
| `not`          | Il nodo non deve valere.                  |

I target di `pyrotech:stages`, una riga per modulo. Un target prende il nome del suo campo di configurazione di Pyrotech, in minuscolo, e `drying_rack_crude` appare come `crude_drying_rack`.

| Modulo          | Target                                                                                                                                                                                                                                      |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `storage`       | `durable_rock_bag`, `simple_rock_bag`, `brick_tank`, `stone_tank`, `wood_rack`, `crate`, `durable_crate`, `shelf`, `durable_shelf`, `stash`, `durable_stash`, `faucet_stone`, `faucet_brick`                                                |
| `hunting`       | `carcass`, `butchers_block`                                                                                                                                                                                                                 |
| `ignition`      | `oil_lamp`                                                                                                                                                                                                                                  |
| `tech.basic`    | `worktable`, `worktable_stone`, `soaking_pot`, `pit_kiln`, `crude_drying_rack`, `drying_rack`, `compacting_bin`, `compost_bin`, `chopping_block`, `campfire`, `anvil_ironclad`, `anvil_granite`, `anvil_obsidian`, `barrel`, `tanning_rack` |
| `tech.bloomery` | `bloom`, `bloomery`, `wither_forge`                                                                                                                                                                                                         |
| `tech.machine`  | `brick_crucible`, `brick_kiln`, `brick_oven`, `brick_sawmill`, `stone_crucible`, `stone_kiln`, `stone_oven`, `stone_sawmill`, `mechanical_hopper`, `mechanical_mulcher`, `trip_hammer`, `bellows`, `mechanical_bellows`                     |

Per i target di `pyrotech:lists`, `item` è un oggetto, `#<ore name>` oppure oggetti uniti da `|`.

| Target                          | Cosa fa                                                     |
| ------------------------------- | ----------------------------------------------------------- |
| `campfire_smelting_blacklist`   | Oggetti che il falò non può fondere.                        |
| `campfire_smelting_whitelist`   | Oggetti che il falò può fondere.                            |
| `stone_oven_smelting_blacklist` | Oggetti che il forno di pietra non può fondere.             |
| `stone_oven_smelting_whitelist` | Oggetti che il forno di pietra può fondere.                 |
| `brick_oven_smelting_blacklist` | Oggetti che il forno di mattoni non può fondere.            |
| `brick_oven_smelting_whitelist` | Oggetti che il forno di mattoni può fondere.                |
| `campfire_fuel_whitelist`       | Oggetti che il falò può bruciare.                           |
| `campfire_fuel_blacklist`       | Oggetti che il falò non può bruciare; la blacklist prevale. |

`speed` su `pyrotech:biome_speed` è un numero, 1.0 normale. Un bioma sconosciuto registra un errore.

`value` su `pyrotech:fuel_modifier` moltiplica la combustione. Le voci si controllano in ordine e conta la prima che corrisponde.

Non esiste un ponte per «Blacklist everything».

I ponti delle macchine di Pyrotech indicano ciascuno una macchina e ne prendono la ricetta. Si caricano solo quando Pyrotech è installato, e ogni voce prende `name`, il nome di registro della ricetta.

```json
{
  "bridge": "pyrotech:stone_sawmill",
  "add": [
    { "name": "mypack:planks_sawing", "output": "minecraft:stick 0*4", "input": "minecraft:planks", "time": 100, "woodChips": 2, "tiers": true }
  ]
}
```

Con `tiers` true e senza `blade`, la voce è la ricetta della lama di pietra di tier 0, e i tier da 1 a 3 (le lame di selce e osso, di ferro e di diamante) si aggiungono come `<name>_tier_1` fino a `<name>_tier_3`, ciascuno con il proprio tempo e output. La sega di mattoni prende le stesse chiavi e lo stesso default di lama. Una ricetta della sega di pietra con `inherit` va anche nella sega di mattoni, e con `tiers` true va solo il suo tier 0.

| Ponte                                                    | Chiavi obbligatorie                                                              | Chiavi facoltative, con i default                                                                                                            |
| -------------------------------------------------------- | -------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `pyrotech:stone_sawmill`, `pyrotech:brick_sawmill`       | `name`, `output`, `input`, `time`, `woodChips`                                   | `blade` (un ingrediente, `pyrotech:sawmill_blade_stone:*` di default), `tiers` (true o false), `inherit` (solo sega di pietra, true o false) |
| `pyrotech:bloomery`, `pyrotech:wither_forge`             | `name`, `output`, `input`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers` | `burnTimeTicks` 21600, `experience` 0, `failureChance` 0.25, `bloomYieldMin` 12, `bloomYieldMax` 15, `langKey` (un testo)                    |
| `pyrotech:bloomery_anvil`, `pyrotech:wither_forge_anvil` | `name`, `output`, `input`, `tiers`                                               | `hits` 8, `type` `hammer`                                                                                                                    |
| `pyrotech:soaking_pot`                                   | `name`, `output`, `input`, `fluid`, `time`                                       | `campfire` false                                                                                                                             |
| `pyrotech:mechanical_compacting_bin`                     | `name`, `output`, `input`, `amount`                                              | `toolUses` `[4,3,2,1]`                                                                                                                       |

`failureItems` è un elenco di oggetti, ciascuno con `itemStack` e `weight`. Il default di `hits` dell'incudine, 8, e quello di `toolUses` del bin di compattazione, `[4,3,2,1]`, sono i default di configurazione di Pyrotech, scritti nel ponte. Una configurazione cambiata non viene seguita: imposta il valore nella voce quando un pack ne ha bisogno di un altro.

### Advanced Mortars

Il ponte `advancedmortars:mortar` si carica solo quando Advanced Mortars è installato e usa l'adattatore `advancedmortars_native`.

```json
{
  "bridge": "advancedmortars:mortar",
  "add": [
    { "types": ["stone", "iron"], "output": "minecraft:blaze_powder 0*2", "duration": 3, "secondaryOutput": "minecraft:gunpowder", "secondaryChance": 0.25, "inputs": ["minecraft:blaze_rod"] }
  ]
}
```

`types` elenca i mortai che ricevono la ricetta: `wood`, `stone`, `iron`, `diamond`, `gold`, `obsidian` o `emerald`. `output` è un oggetto e `duration` un numero intero, 1 o più. `secondaryOutput` è un secondo oggetto facoltativo e `secondaryChance` la sua probabilità, da 0 a 1, predefinita 1.0. `inputs` sono da uno a otto oggetti o nomi `#ore`. Un `remove` per `input` o `output` toglie la ricetta da ogni tipo di mortaio che la ha; `output` corrisponde anche all'output secondario.

### Advanced Rocketry

I ponti di Advanced Rocketry si caricano solo quando Advanced Rocketry e LibVulpes sono installati e usano l'adattatore `advancedrocketry_native`. C'è un ponte per macchina, indicato nella sua chiave `machine`: `advancedrocketry:arc_furnace`, `centrifuge`, `chemical_reactor`, `crystallizer`, `cutting_machine`, `electrolyser`, `laser_etcher`, `lathe`, `plate_press`, `precision_assembler` e `rolling_machine`.

```json
{
  "bridge": "advancedrocketry:crystallizer",
  "add": [
    { "inputs": ["minecraft:quartz 0*2"], "fluidInputs": ["water 500"], "outputs": ["minecraft:quartz_block", { "item": "minecraft:diamond", "chance": 0.1 }], "time": 100, "power": 40 }
  ]
}
```

`time` è 1 o più e `power` 1 o più, nelle unità proprie della mod. `inputs` è un elenco di oggetti o nomi `#ore`, `fluidInputs` un elenco di fluidi con una quantità facoltativa in millibucket (1000 se omessa). `outputs` è un elenco le cui voci sono un oggetto o un oggetto con `item` e `chance` (da 0 a 1, predefinita 1), e `fluidOutputs` un elenco di fluidi. Una voce ha bisogno di almeno un input di un tipo qualsiasi e di almeno un output di un tipo qualsiasi. `outputSize` è facoltativo, 0 o più, e limita il numero di output; 0 o assente non pone limite. Un `remove` per `input` o `output` funziona; `{ "all": true }` no, perché questi ponti usano un adattatore. Ogni macchina controlla il proprio numero di input e output, come fa GroovyScript: l'arc furnace ammette 11 hatch e la precision assembler 6, e la plate press accetta solo blocchi come input.

### Aether

I ponti di Aether si caricano solo quando l'Aether (legacy) è installato. Aggiungono alle liste proprie dell'Aether, quindi un `remove` toglie una voce dal registro e una ricarica la rimette.

```json
{
  "bridge": "aether:enchanter",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_block", "time": 1000 }
  ]
}
```

| Ponte                   | Chiavi                                       |
| ----------------------- | -------------------------------------------- |
| `aether:enchanter`      | `input`, `output`, `time` (un numero intero) |
| `aether:enchanter_fuel` | `fuel`, `time`                               |
| `aether:freezer`        | `input`, `output`, `time`                    |
| `aether:freezer_fuel`   | `fuel`, `time`                               |
| `aether:accessory`      | `item`, `type`                               |

`type` di `aether:accessory` è il nome di uno dei tipi di accessorio dell'Aether, in maiuscole o minuscole. I due ponti di combustibile e il ponte degli accessori non hanno output, quindi un `remove` indica `input` (il combustibile o l'oggetto).

### Alchemistry

I ponti di Alchemistry si caricano solo quando Alchemistry è installato. Cinque sono ponti semplici e `alchemistry:electrolyzer` usa l'adattatore `alchemistry_native`.

```json
{
  "bridge": "alchemistry:combiner",
  "add": [
    { "output": "minecraft:diamond", "inputs": ["minecraft:coal 0*4", "minecraft:coal_block"] }
  ]
}
```

| Ponte                      | Chiavi                                                         |
| -------------------------- | -------------------------------------------------------------- |
| `alchemistry:atomizer`     | `reversible?`, `input` (un fluido), `output`                   |
| `alchemistry:combiner`     | `output`, `inputs`, `gamestage?`                               |
| `alchemistry:dissolver`    | `input`, `reversible?`, `outputs`                              |
| `alchemistry:evaporator`   | `input` (un fluido), `output`                                  |
| `alchemistry:liquifier`    | `input`, `output` (un fluido)                                  |
| `alchemistry:electrolyzer` | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?` |

`reversible` è false per impostazione predefinita. Gli `outputs` di un dissolver sono un oggetto scritto come nella tabella dei tipi più sopra: `groups`, un elenco di oggetti con `items` (un elenco di oggetti) e `probability` (predefinita 1.0), più `relativeProbability` (predefinita false) e `rolls` (predefinito 1). Un dissolver si rimuove solo per `input`.

```json
{
  "bridge": "alchemistry:electrolyzer",
  "add": [
    { "input": "water 1000", "electrolyte": "minecraft:redstone", "consumption": 10, "outputs": ["minecraft:redstone", "minecraft:glowstone_dust"], "chances": [50] }
  ]
}
```

Per l'elettrolizzatore, `input` è un fluido con una quantità facoltativa (1000 se omessa) ed `electrolyte` un oggetto o un nome `#ore` facoltativo. `consumption` è un numero intero da 0 a 100, predefinito 0. `outputs` sono da uno a quattro oggetti, e `chances` fino a due numeri interi da 0 a 100, per il terzo e il quarto output in ordine; una probabilità omessa vale 50.

### Arcane Archives

`arcanearchives:gem_cutting_table` si carica solo quando Arcane Archives è installato e usa l'adattatore `arcanearchives_native`.

```json
{
  "bridge": "arcanearchives:gem_cutting_table",
  "add": [
    {
      "recipe": {
        "name": "mypack:cut_diamond",
        "result": "minecraft:diamond 0*2",
        "ingredients": [ { "stack": "minecraft:diamond_ore" } ]
      }
    }
  ]
}
```

La voce ha una sola chiave, `recipe`, un oggetto che contiene `name` (un testo), `result` (un oggetto) e `ingredients`, un elenco di oggetti che contengono ciascuno uno `stack` (un oggetto o un nome `#ore`, con una quantità facoltativa dopo `*`, come `"#gemDiamond * 2"`). Il `refresh` del ponte rimuove una ricetta per il suo `name` prima che RDPL rimetta l'elenco alla ricarica. Un `name` senza due punti prende il namespace `arcanearchives`, e uno con namespace mantiene il proprio; un nome duplicato viene rifiutato. Un `remove` si fa per `input`, che corrisponde agli stack degli ingredienti, o per `output`.

### Arcane World

I ponti dei rituali di Arcane World si caricano solo quando Arcane World è installato. Ognuno aggiunge un tipo di rituale al registro dei rituali, quindi ogni voce prende `name` (il nome di registro, `mod:name`), `key` (la chiave di traduzione) e `ingredients` (un elenco di oggetti o nomi `#ore`) più le chiavi della tabella.

```json
{
  "bridge": "arcaneworld:ritual_time",
  "add": [
    { "name": "mypack:ritual_midnight", "key": "mypack.ritual.midnight", "time": 18000, "ingredients": ["minecraft:clock", "minecraft:ender_pearl"] }
  ]
}
```

| Ponte                              | Chiavi aggiuntive                                        |
| ---------------------------------- | -------------------------------------------------------- |
| `arcaneworld:ritual_arena`         | `entity`, un id di entità                                |
| `arcaneworld:ritual_command`       | `commands`, un elenco di testi                           |
| `arcaneworld:ritual_create_item`   | `result`, un oggetto                                     |
| `arcaneworld:ritual_dragon_breath` | nessuna                                                  |
| `arcaneworld:ritual_dungeon`       | nessuna                                                  |
| `arcaneworld:ritual_summon`        | `entity`, un id di entità                                |
| `arcaneworld:ritual_time`          | `time`, un numero intero                                 |
| `arcaneworld:ritual_weather`       | `weather`, il nome di un meteo, in maiuscole o minuscole |

Un `remove` si fa per `input`, che corrisponde agli ingredienti del rituale, e `arcaneworld:ritual_create_item` accetta anche `output`. `arcaneworld:ritual_command` è solo di aggiunta. Un rituale aggiunto viene tolto di nuovo alla ricarica.

### Atum

I ponti di Atum si caricano solo quando Atum è installato. Ognuno aggiunge alle liste di ricette proprie di Atum, quindi ogni voce prende un `name`, il nome di registro della ricetta.

```json
{
  "bridge": "atum:quern",
  "add": [
    { "name": "mypack:flint_dust", "input": "minecraft:flint", "output": "minecraft:gunpowder", "rotations": 3 }
  ]
}
```

| Ponte                     | Chiavi                                                             |
| ------------------------- | ------------------------------------------------------------------ |
| `atum:kiln`               | `name`, `input`, `output`, `experience?` (un numero, 0 di default) |
| `atum:kiln_ore`           | `name`, `input` (un nome ore), `output`, `experience?`             |
| `atum:quern`              | `name`, `input`, `output`, `rotations` (un numero intero)          |
| `atum:quern_ore`          | `name`, `input` (un nome ore), `output`, `rotations`               |
| `atum:spinning_wheel`     | `name`, `input`, `output`, `rotations`                             |
| `atum:spinning_wheel_ore` | `name`, `input` (un nome ore), `output`, `rotations`               |

I ponti `_ore` prendono come testo `input` un nome dell'ore dictionary, come `ingotIron`, e condividono l'elenco del loro ponte semplice; entrambi i tipi si leggono e si rimuovono per `input` e `output`.

### The Aurorian

I ponti di The Aurorian si caricano solo quando The Aurorian è installato.

```json
{
  "bridge": "theaurorian:moonlight_forge",
  "add": [
    { "input1": "minecraft:iron_ingot", "input2": "minecraft:coal", "output": "minecraft:diamond" }
  ]
}
```

| Ponte                         | Chiavi                       |
| ----------------------------- | ---------------------------- |
| `theaurorian:moonlight_forge` | `input1`, `input2`, `output` |
| `theaurorian:scrapper`        | `input`, `output`            |

Ciascuno tra `input1`, `input2` e `input` è un oggetto o un nome ore con `#`, e deve corrispondere ad almeno un oggetto. `output` è un oggetto. Tutte le chiavi sono obbligatorie, e su nessuno dei due ponti è facoltativa una chiave.

`theaurorian:moonlight_forge` aggiunge una ricetta per ogni coppia di stack corrisposti da `input1` e `input2`. `theaurorian:scrapper` aggiunge una ricetta per ogni stack corrisposto da `input`.

### Better With Addons

I ponti di Better With Addons si caricano solo quando Better With Addons è installato. Due di essi richiedono anche un modulo di Better With Mods: `betterwithaddons:packing` e `betterwithaddons:spindle` richiedono il modulo CondensedOutputs di Better With Mods, e un ponte la cui classe manca viene registrato e saltato.

```json
{
  "bridge": "betterwithaddons:sand_net",
  "add": [
    { "outputs": ["minecraft:gold_nugget", "minecraft:flint"], "input": "minecraft:gravel", "sand": 2 }
  ]
}
```

| Ponte                                  | Chiavi                                   |
| -------------------------------------- | ---------------------------------------- |
| `betterwithaddons:drying_box`          | `input`, `output`                        |
| `betterwithaddons:soaking_box`         | `input`, `output`                        |
| `betterwithaddons:tatara`              | `input`, `output`                        |
| `betterwithaddons:fire_net`            | `outputs`, `input`, `sand?`              |
| `betterwithaddons:sand_net`            | `outputs`, `input`, `sand?`              |
| `betterwithaddons:water_net`           | `outputs`, `input`, `sand?`              |
| `betterwithaddons:infuser`             | `recipe`, `spirits`                      |
| `betterwithaddons:transmutation`       | `input`, `spirits`, `output`             |
| `betterwithaddons:packing`             | `output`, `jeiOutput?`, `input`          |
| `betterwithaddons:spindle`             | `outputs`, `input`, `consumesSpindle`    |
| `betterwithaddons:lure_tree`           | `stack`, `amount`                        |
| `betterwithaddons:lure_tree_blacklist` | `entity` (un nome di registro di entità) |
| `betterwithaddons:rotting`             | `match`, `time?`, `baseName?`, `rotted?` |

`input` è un oggetto, un nome `#ore` oppure oggetti uniti da `|`. `outputs` è un elenco di oggetti. `spirits`, `sand`, `amount` e `time` sono numeri interi, e `consumesSpindle` è true o false. `recipe` dell'infuser è una ricetta di crafting nel formato condiviso del tipo `crafting`. `output` di `betterwithaddons:packing` è uno stato di blocco, un nome di blocco con proprietà facoltative come in `minecraft:stone[variant=granite]`, e `jeiOutput` è un oggetto mostrato in JEI. `betterwithaddons:lure_tree` non ha output, quindi un `remove` indica il cibo come `input`. `betterwithaddons:rotting` prende `match` come l'oggetto che marcisce, `baseName` come nome per lo stadio di marcescenza e `rotted` come l'oggetto in cui si trasforma. Se omessi, `time` è il default di configurazione di 72000, che una configurazione cambiata non segue, `baseName` è `food` e `rotted` è `betterwithaddons:rotten_food`. `betterwithaddons:lure_tree_blacklist` aggiunge un'entità alla blacklist dell'albero da esca, e un `remove` indica l'entità come `input` tramite il suo nome di classe.

### Better With Mods

I ponti di Better With Mods si caricano solo quando Better With Mods è installato.

```json
{
  "bridge": "betterwithmods:cauldron",
  "add": [
    { "input": ["#ingotIron*2", "minecraft:gunpowder"], "output": ["mypack:red_mash"], "heat": 2, "priority": 2 }
  ]
}
```

| Ponte                           | Chiavi                                                                                                                                                  |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `betterwithmods:cauldron`       | `input` (elenco di ingredienti contati), `output` (elenco di stack), `heat?` (numero intero), `ignoreHeat?` (true o false), `priority?` (numero intero) |
| `betterwithmods:crucible`       | `input` (elenco di ingredienti contati), `output` (elenco di stack), `heat?` (numero intero), `ignoreHeat?` (true o false), `priority?` (numero intero) |
| `betterwithmods:heat`           | `input` (ingrediente di blocco), `heat` (numero intero)                                                                                                 |
| `betterwithmods:hopper`         | `name` (testo), `input` (ingrediente contato), `output?` (elenco di stack), `inWorldItemOutput?` (elenco di stack)                                      |
| `betterwithmods:hopper_filters` | `name` (testo), `filter` (ingrediente), `filtered?` (elenco di ingredienti)                                                                             |
| `betterwithmods:kiln`           | `input` (ingrediente di blocco), `output` (elenco di stack), `heat?` (numero intero), `ignoreHeat?` (true o false)                                      |
| `betterwithmods:mill`           | `input` (elenco di ingredienti contati), `output` (elenco di stack), `sound?` (testo), `ticks?` (numero intero), `priority?` (numero intero)            |
| `betterwithmods:saw`            | `input` (ingrediente di blocco), `output` (elenco di stack)                                                                                             |
| `betterwithmods:turntable`      | `input` (ingrediente di blocco), `output?` (elenco di stack), `outputBlock?` (stato di blocco), `rotations?` (numero intero)                            |

Un ingrediente di blocco è un oggetto con una chiave `ingredient`, `{ "ingredient": "#ore" }` o `{ "ingredient": "mod:item meta" }`. Lo prendono la kiln, la sega, la turntable e l'heat. Un nome ore in un ingrediente di blocco viene letto nei suoi stack quando il ponte si costruisce.

Un ingrediente contato è `#ore*N` o `mod:item meta*N`. Il conteggio dopo `*` vale 1 se omesso. Lo prendono il calderone, il crogiolo, il mulino e la tramoggia.

Su calderone e crogiolo, `heat` vale 1 per default, `ignoreHeat` false e `priority` 1. `heat` e `ignoreHeat` della kiln hanno gli stessi default. Sul mulino, `ticks` e `priority` valgono 1 per default, e `sound` si applica solo quando è dato. `outputBlock` della turntable vale `minecraft:air` e `rotations` 1. L'`output` della turntable, e l'`output` e l'`inWorldItemOutput` della tramoggia, hanno come default una lista vuota, e così la lista `filtered` di un filtro della tramoggia. Il `name` di un filtro della tramoggia non ha default e resta obbligatorio.

Una voce `remove` prende `input`, `output` o `all`, come sugli altri ponti. Il calore e il filtro della tramoggia prendono solo `input` e `all`. Sulla tramoggia, `input` corrisponde agli input e `output` corrisponde agli inserti e agli output nel mondo. Sul filtro della tramoggia, `input` corrisponde al nome, al filtro o agli oggetti filtrati. Rimuovere dalla kiln, dalla sega o dalla turntable svuota anche la cache delle ricette di quella macchina.

L'anvil di Better With Mods (`betterwithmods:anvil`) è documentato sotto Tavoli da crafting.

### The Betweenlands

I ponti di The Betweenlands si caricano solo quando The Betweenlands è installato. I loro id usano l'id mod `thebetweenlands`.

```json
{
  "bridge": "thebetweenlands:purifier",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore" }
  ]
}
```

| Ponte                                   | Chiavi                                                                                            |
| --------------------------------------- | ------------------------------------------------------------------------------------------------- |
| `thebetweenlands:animator`              | `input`, `fuel`, `life`, `result?`, `lootTable?`, `entity?`, `render?`                            |
| `thebetweenlands:compost`               | `amount`, `time`, `input`                                                                         |
| `thebetweenlands:crab_pot_bubbler`      | `output`, `input`                                                                                 |
| `thebetweenlands:crab_pot_silt`         | `output`, `input`                                                                                 |
| `thebetweenlands:druid_altar`           | `input1`, `input2`, `input3`, `input4`, `output`                                                  |
| `thebetweenlands:pestle_mortar`         | `output`, `input`                                                                                 |
| `thebetweenlands:purifier`              | `output`, `input`                                                                                 |
| `thebetweenlands:smoking_rack`          | `output`, `time?`, `input`                                                                        |
| `thebetweenlands:steeping_pot`          | `output`, `fluid`, `input`, un elenco di oggetti                                                  |
| `thebetweenlands:steeping_pot_fluid`    | `fluidOutput`, `fluid`, `input` (un elenco di oggetti), `meta?` (un numero intero, 0 per default) |
| `thebetweenlands:steeping_pot_accepted` | `stack` (un oggetto che la pentola accetta)                                                       |

Tutti gli oggetti si scrivono come `stack`; `fluid` è un fluido con una quantità facoltativa. `amount`, `fuel`, `life` e `time` sono numeri interi. Il `time` dello smoking rack è facoltativo, 1 per default, e l'animator prende uno tra `result`, `lootTable` o `entity`. L'animator si rimuove per `input` o `result`, oppure per `output` come `#<id della loot table>` per la sua loot table o come `#<id di registro dell'entità>`, come `#minecraft:zombie`, per la sua entità. Il ponte del compost si rimuove solo per `input`, e gli altri per `input` o `output`.

Il ponte `thebetweenlands:steeping_pot` lascia sfuggire, alla ricarica, gli oggetti che accetta. `thebetweenlands:steeping_pot_accepted` e `thebetweenlands:steeping_pot_fluid` sostituiscono quella parte: il primo aggiunge gli oggetti accettati, uno `stack` per voce, e il secondo aggiunge la ricetta del fluido. Una voce `remove` di `steeping_pot_accepted` corrisponde su `stack`, e `all` a livello di file svuota ogni oggetto accettato.

### Quarry Plus

`quarryplus:workbench` si carica solo quando Quarry Plus è installato e usa l'adattatore `quarryplus_native`.

```json
{
  "bridge": "quarryplus:workbench",
  "add": [
    { "name": "mypack:iron_block_craft", "output": "minecraft:iron_block", "energy": 4000, "inputs": ["minecraft:iron_ingot 0*9"] }
  ]
}
```

`name` è il nome della ricetta; senza un `:` va nel namespace `rdpl`. `output` è un oggetto e `energy` un numero maggiore di 0. `inputs` è un elenco di uno o più oggetti o nomi `#ore`, uno per slot. Un oggetto porta la sua quantità come `minecraft:iron_ingot 0*9`, un nome ore come `#ingotIron*9`; una quantità vale 1 se omessa. Un `remove` per `input` o `output` funziona.

### Astral Sorcery

I ponti di Astral Sorcery si caricano solo quando Astral Sorcery è installato. La maggior parte sono ponti semplici che dichiarano le proprie chiavi nel file del ponte. L'altare, l'effetto della mappa delle costellazioni, le costellazioni, l'albero dei perk, i quattro ponti di probabilità dei minerali e il ponte della ricerca passano dall'adattatore `astralsorcery_native`, quindi i loro file di ponte indicano un `machine` al posto di `class`, `add` e `list`. Questi sono i limiti noti:

- Ogni modifica di Astral deve essere anche nel pack sul client: il diario, JEI e gli id delle ricette provengono dal registro del client, e nessun pacchetto li sincronizza.
- Le modifiche all'infusione riassegnano gli id delle ricette salvati negli altari di infusione piazzati.
- L'infusione non può impostare "consume multiple".
- La trasmutazione di luce, anche sul ponte per blocchi, accetta in `constellation` solo le costellazioni maggiori.
- Le aggiunte all'altare non possono impostare un tempo di creazione, e le modifiche all'altare non passano a JEI.
- Le modifiche alla ricerca funzionano solo su un client; un server dedicato registra una riga e le salta.
- `/rdpl reload` su un server dedicato non raggiunge i client. Dopo una modifica di costellazioni o dell'albero dei perk, riavvia il server e i client.

```json
{
  "bridge": "astralsorcery:infusion",
  "remove": [
    { "output": "minecraft:emerald" }
  ],
  "add": [
    { "output": "mypack:star_crystal", "input": "minecraft:quartz", "consumptionChance": 0.5 }
  ]
}
```

| Ponte                                       | Macchina                                                 | Chiavi della voce                                                                                                                                                                                                                                                                          |
| ------------------------------------------- | -------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `astralsorcery:altar`                       | Altare della luce stellare (adattatore)                  | `tier`, uno tra `discovery`, `attunement`, `constellation` o `trait`; `id`; `output`; `rows`; `key`; `outer`, facoltativo; `starlight`, facoltativo, 1 per default e limitato al massimo del tier; `constellation`, facoltativo; `attunement_slots`, `constellation_slots` e `trait_slots` |
| `astralsorcery:chalice_interaction`         | Interazione dei calici con i liquidi                     | `probability`, facoltativo, un numero intero, 1 per default; `fluid1` e `fluid2`, nomi di fluidi; `action`, un oggetto con `chance1` e `chance2`, entrambi facoltativi, 1.0 per default, e `result`                                                                                        |
| `astralsorcery:fountain`                    | Fontana                                                  | `fluid`, un nome di fluido; `rarity`, un numero intero; `guaranteedAmount`, un numero intero; `additionalRandomAmount`, un numero intero                                                                                                                                                   |
| `astralsorcery:grindstone`                  | Macina                                                   | `recipe`, un oggetto con `input`, un oggetto, oppure `inputOre`, un oggetto con `ore`, un nome del dizionario dei minerali; `output`, un oggetto; `chance`, un numero intero; `doubleChance`, un numero                                                                                    |
| `astralsorcery:infusion`                    | Infusione stellare                                       | `output`, un oggetto; `input`, un oggetto; `consumptionChance`, facoltativo, un numero, 0.05 per default; `chalices`, facoltativo, `true` o `false`, `true` per default                                                                                                                    |
| `astralsorcery:infusion_low`                | Infusione a basso consumo                                | `output`, un oggetto; `input`, un oggetto; `consumptionChance`, facoltativo, un numero, 0.05 per default; `chalices`, facoltativo, `true` o `false`, `true` per default                                                                                                                    |
| `astralsorcery:light_transmutation`         | Trasmutazione di luce                                    | `transmutation`, un oggetto con `input`, uno stato di blocco; `output`, uno stato di blocco; `cost`, un numero; `constellation`, facoltativo, il nome di una costellazione maggiore                                                                                                        |
| `astralsorcery:light_transmutation_block`   | Trasmutazione di luce, input di blocco                   | `input`, un blocco; `output`, uno stato di blocco; `inputDisplay`, uno stack; `outputDisplay?`, uno stack, `empty` per default; `cost`, un numero; `constellation?`, il nome di una costellazione maggiore                                                                                 |
| `astralsorcery:lightwell`                   | Pozzo di luce                                            | `catalyst`, un oggetto; `fluid`, un nome di fluido; `productionMultiplier` e `shatterMultiplier`, numeri; `color`, un oggetto con `rgb`                                                                                                                                                    |
| `astralsorcery:lightwell_nocolor`           | Pozzo di luce senza colore                               | Le chiavi di `astralsorcery:lightwell`, senza `color`                                                                                                                                                                                                                                      |
| `astralsorcery:constellation_map_effect`    | Effetto della mappa delle costellazioni (adattatore)     | `constellation`; `enchantments`, un elenco di `enchantment`, `min`, `max` e `ignoreCompatibility` facoltativo; `potions`, un elenco di `potion`, `min` e `max`                                                                                                                             |
| `astralsorcery:aevitas_ore_perk`            | Perk dei minerali di Aevitas (adattatore)                | `ore`; `weight`, un numero intero                                                                                                                                                                                                                                                          |
| `astralsorcery:mineralis_ritual`            | Rituale di Mineralis (adattatore)                        | `ore`; `weight`, un numero intero                                                                                                                                                                                                                                                          |
| `astralsorcery:treasure_shrine`             | Santuario del tesoro (adattatore)                        | `ore`; `weight`, un numero intero                                                                                                                                                                                                                                                          |
| `astralsorcery:perk_void_trash_replacement` | Perk di sostituzione dello scarto del vuoto (adattatore) | `ore`; `weight`, un numero intero                                                                                                                                                                                                                                                          |
| `astralsorcery:research`                    | Nodi di ricerca (adattatore)                             | vedi Ricerche di Astral Sorcery                                                                                                                                                                                                                                                            |
| `astralsorcery:constellation`               | Costellazioni e oggetti firma (adattatore)               | vedi Costellazioni di Astral Sorcery                                                                                                                                                                                                                                                       |
| `astralsorcery:perk_tree`                   | Albero dei perk (adattatore)                             | vedi Albero dei perk di Astral Sorcery                                                                                                                                                                                                                                                     |
| `astralsorcery:stage_level_cap`             | Limite di livello dei perk per stage di gioco            | `stage`, il nome di uno stage di gioco; `levelCap`, un numero intero da 1 a 100                                                                                                                                                                                                            |
| `astralsorcery:stage_constellation`         | Scoperta di costellazioni per stage di gioco             | `stage`, il nome di uno stage di gioco; `constellation`, il nome completo della costellazione, per esempio `astralsorcery.constellation.discidia`                                                                                                                                          |

`astralsorcery:light_transmutation_block` è la trasmutazione di luce per un input di blocco. `inputDisplay` è obbligatorio, perché il mod fallisce su un input di blocco con un display vuoto. `astralsorcery:lightwell_nocolor` prende le chiavi del pozzo di luce senza `color` e non registra nessun colore, come fa GroovyScript. Come per `astralsorcery:light_transmutation`, `constellation` accetta solo le costellazioni maggiori.

La macina accetta `input` oppure `inputOre` in `recipe`; con `inputOre` viene macinato ogni oggetto di quella voce del dizionario dei minerali. `astralsorcery:stage_level_cap` e `astralsorcery:stage_constellation` richiedono Astral Sorcery, CraftTweaker e Game Stages insieme, perché il mod li legge solo in quel caso. Un limite di livello limita il livello di perk di un giocatore finché ha lo stage. Una costellazione con almeno uno stage elencato può essere scoperta solo da un giocatore che possiede uno dei suoi stage, e una senza stage resta aperta a tutti.

### Costellazioni di Astral Sorcery

`astralsorcery:constellation` aggiunge e rimuove intere costellazioni e i loro oggetti firma, cioè gli oggetti che entrano nella carta della costellazione e nel mantello.

```json
{
  "bridge": "astralsorcery:constellation",
  "remove": [
    { "input": "astralsorcery.constellation.bootes" },
    { "input": "astralsorcery.constellation.discidia.signature" }
  ],
  "add": [
    {
      "type": "major",
      "name": "square",
      "color": "0xE01903",
      "connections": [[12, 2, 2, 2], [12, 12, 12, 2], [2, 12, 12, 12], [2, 2, 2, 12]],
      "signature": ["minecraft:diamond", "#gemEmerald"]
    },
    {
      "type": "minor",
      "name": "slow",
      "connections": [[10, 5, 5, 5], [5, 10, 5, 5]],
      "phases": ["FULL", "NEW"]
    },
    { "constellation": "astralsorcery.constellation.discidia", "signature": ["minecraft:gold_ingot"] }
  ]
}
```

Una voce di aggiunta con `type` crea una costellazione. Una voce di aggiunta con `constellation` assegna oggetti firma a una costellazione che esiste già.

| Chiave          | Valore                                                                                                                                           |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`          | `major`, `weak` o `minor`                                                                                                                        |
| `name`          | Lettere minuscole, cifre e trattini bassi. Il nome completo diventa `astralsorcery.constellation.<name>`                                         |
| `connections`   | Le linee, ciascuna `[x1, y1, x2, y2]` con numeri interi da 0 a 29. Ogni estremo è una stella, e una linea unisce due stelle diverse              |
| `stars`         | Facoltativo. Altre stelle, ciascuna `[x, y]` da 0 a 29                                                                                           |
| `color`         | Facoltativo. Un numero intero, oppure un testo come `0xE01903` o `#E01903`                                                                       |
| `phases`        | Solo per `minor`, dove è obbligatorio. Un elenco di `FULL`, `WANING3_4`, `WANING1_2`, `WANING1_4`, `NEW`, `WAXING1_4`, `WAXING1_2` e `WAXING3_4` |
| `signature`     | Un elenco di oggetti: `modid:item`, `modid:item:meta`, `#oreName` o `~fluid`. Facoltativo su una nuova costellazione                             |
| `constellation` | Il nome completo della costellazione che riceve gli oggetti firma                                                                                |

In `remove`, `input` è un nome completo di costellazione; un nome completo con `.signature` in fondo rimuove tutti i suoi oggetti firma; un oggetto rimuove gli oggetti firma che lo accettano.

Dai a una nuova costellazione queste chiavi di lingua: `astralsorcery.constellation.<name>` per il suo nome e `astralsorcery.constellation.<name>.info` per la riga del tema. Il diario mostra anche `.effect`, `.enchantments`, `.capeeffect`, `.ritual` e `.trait` dopo lo stesso nome, quando esistono.

Questi sono i limiti:

- Una nuova costellazione `weak` o `major` può essere scoperta e sintonizzata, ma non ha rituale, effetto del mantello né perk radice. Un piedistallo rituale con il suo cristallo non fa nulla.
- Aggiungere o rimuovere una costellazione cambia in quali notti compare ogni costellazione, anche nei mondi esistenti.
- Rimuovere una costellazione toglie in modo definitivo la sintonia ai giocatori sintonizzati su di essa. I suoi cristalli collettori scompaiono senza far cadere nulla, e le sue carte si trasformano in un'altra costellazione. Ciò che i giocatori hanno scoperto viene conservato e torna se la costellazione viene riaggiunta.
- Non riaggiungere mai un nome rimosso con l'altro tipo, `minor` al posto di `weak` o `major` o viceversa: i suoi cristalli fanno crashare il gioco.
- Non rimuovere mai tutte le costellazioni `weak` e `major`: il potenziamento dei cristalli ne richiede almeno una.
- Una modifica delle firme riscrive le ricette della carta della costellazione e del mantello e il diario. Le altre ricette dell'altare mantengono i loro oggetti.
- Dopo un ricaricamento, un mondo con `doDaylightCycle` disattivato non ha costellazioni in cielo finché la regola non viene riattivata.

### Albero dei perk di Astral Sorcery

`astralsorcery:perk_tree` rimuove perk, e le sue voci di aggiunta eseguono ciascuna un'operazione, indicata da `op`.

```json
{
  "bridge": "astralsorcery:perk_tree",
  "remove": [
    { "input": "astralsorcery.mec_inc_ms_2" }
  ],
  "add": [
    { "op": "disable", "perk": "astralsorcery:key_reach" },
    { "op": "modify", "perk": "astralsorcery:med_inc_ms", "multiplier": 2.0 },
    { "op": "move", "perk": "astralsorcery:magnet_ats_reach", "x": 30, "y": 30 },
    { "op": "connect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:magnet_ats_reach" },
    { "op": "disconnect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:not_vic_dodge_ms" },
    {
      "op": "add",
      "perk": "mypack:swift",
      "x": 40,
      "y": 12,
      "connect": ["astralsorcery:med_inc_ms"],
      "modifiers": [{ "type": "astralsorcery.movespeed", "mode": "added_multiply", "value": 0.1 }]
    },
    { "op": "levels", "cap": 5, "xp": [200, 250, 300, 350, 400] }
  ]
}
```

| `op`                     | Chiavi                                                                                                                                                                                                                                                               |
| ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disable`                | `perk`. Il perk resta nell'albero e i suoi bonus di attributo si fermano                                                                                                                                                                                             |
| `modify`                 | `perk`; `multiplier`, da 0.001 a 1000, moltiplica ciò che il perk dà                                                                                                                                                                                                 |
| `move`                   | `perk`; `x` e `y`, numeri interi da -1000 a 1000, un punto che nessun altro perk occupa                                                                                                                                                                              |
| `connect` o `disconnect` | `perk` e `to`, i due perk                                                                                                                                                                                                                                            |
| `add`                    | `perk`, il nuovo id con il tuo namespace; `x` e `y`; `connect`, un elenco di almeno un perk; `modifiers`, un elenco di `type`, un attributo come `astralsorcery.movespeed`; `mode`, uno tra `addition`, `added_multiply` o `stacking_multiply`; e `value`, un numero |
| `levels`                 | `cap`, il livello più alto del perk, da 1 a 100; `xp`, l'esperienza che serve per ogni livello, un numero intero per livello. Si può lasciare fuori uno dei due                                                                                                      |

In `remove`, scrivi l'id del perk con un punto al posto dei due punti, `astralsorcery.mec_inc_ms_2`, perché un testo con i due punti viene letto come un oggetto. Un `output` di `base`, `root`, `major`, `key`, `epiphany` o `focus` rimuove ogni perk di quel tipo.

Dai a un nuovo perk le chiavi di lingua `perk.<namespace>.<path>.name` e `perk.<namespace>.<path>.desc`.

Questi sono i limiti:

- `disable` non ferma l'effetto speciale di un perk chiave o di un perk radice. Rimuovi il perk per fermare anche quello.
- Un perk rimosso lascia il progresso di un giocatore quando il server o il mondo si avvia di nuovo, e il suo punto torna. Il punto non viene restituito se il perk ritorna. I punti liberi di un perk epifania rimosso vengono conservati.
- I giocatori sintonizzati su una costellazione il cui perk radice viene rimosso non hanno un punto di partenza nell'albero.
- Un limite di livello più basso non toglie alcun perk, ma un giocatore sopra di esso non può spendere punti finché i punti non tornano sopra zero.
- Dopo un ricaricamento, i giocatori nel mondo si ricollegano per vedere la modifica. In single player, ricollegati prima di sbloccare un altro perk. Un giocatore che ha già un perk creato da `add` mantiene i suoi valori precedenti finché il server o il mondo non si riavvia.

### Ricerche di Astral Sorcery

`astralsorcery:research` rimuove, aggiunge, sposta e collega i nodi del diario. In `remove`, `input` è il nome di un nodo.

```json
{
  "bridge": "astralsorcery:research",
  "remove": [
    { "input": "CPAPER" }
  ],
  "add": [
    {
      "name": "MY_NODE",
      "tab": "discovery",
      "x": 3,
      "z": 4,
      "icon": "minecraft:pumpkin",
      "pages": [
        { "type": "text", "key": "mypack.journal.my_node.1" },
        { "type": "empty" },
        { "type": "discovery", "output": "astralsorcery:blockaltar 1" }
      ],
      "connections": ["ALTAR1"]
    },
    { "op": "move", "name": "SOOTYMARBLE", "x": 5, "z": 4 },
    { "op": "connect", "from": "MY_NODE", "to": "SOOTYMARBLE" },
    { "op": "disconnect", "from": "SHRINES", "to": "WAND" }
  ]
}
```

| `op`                       | Chiavi                                                                                                                                                                                                                                                                                                  |
| -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `node`, oppure nessun `op` | `name`, nuovo e unico; `tab`, uno tra `discovery`, `exploration`, `attunement`, `constellation`, `radiance` o `brilliance`; `x` e `z`, numeri interi da -100 a 100, un posto che nessun altro nodo occupa; `icon`, un oggetto, oppure `texture`; `pages`; `connections`, facoltativo, un elenco di nodi |
| `move`                     | `name`, `x` e `z`                                                                                                                                                                                                                                                                                       |
| `connect` o `disconnect`   | `from` e `to`, i due nodi                                                                                                                                                                                                                                                                               |

Una `texture` è un oggetto con `location`, uno tra `items`, `blocks`, `gui`, `misc`, `models`, `effect` o `environment`, e `name`, un file in `assets/astralsorcery/textures/<location>/` senza `.png`. `rows` e `columns`, dati insieme, leggono il file come un foglio di sprite.

| `type` della pagina                                  | Mostra                                                                           |
| ---------------------------------------------------- | -------------------------------------------------------------------------------- |
| `text`                                               | Il testo della chiave di lingua in `key`. `<NL>` nel testo inizia una nuova riga |
| `empty`                                              | Niente                                                                           |
| `discovery`, `attunement`, `constellation` o `trait` | La ricetta dell'altare di quel livello che crea `output`, un oggetto             |

Il titolo di un nuovo nodo è la chiave di lingua `research.<NAME>.name`. Per sostituire un nodo, rimuovilo e aggiungine uno con lo stesso nome nello stesso file. Dopo un ricaricamento, apri di nuovo la scheda per vedere la modifica.

### Bewitchment

I ponti di Bewitchment si caricano solo quando Bewitchment è installato. Il suo forno prende uno stack come input, non un nome del dizionario dei minerali.

```json
{
  "bridge": "bewitchment:oven",
  "add": [
    { "name": "mypack:bone_oven", "input": "minecraft:bone", "output": "minecraft:stick", "byproduct": "minecraft:flint", "chance": 0.5, "requiresJar": false }
  ]
}
```

| Ponte                        | Chiavi                                                                                                                                                                                                                                                |
| ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bewitchment:altar_upgrade`  | `type`, `state` oppure `item`, `gain?`, `multiplier?`                                                                                                                                                                                                 |
| `bewitchment:athame_loot`    | `entity` (un predicato di entità), `loot` (un elenco di stack)                                                                                                                                                                                        |
| `bewitchment:brew`           | `name`, `input` (un ingrediente), `output?` (uno stack), `effect` (un oggetto: `potion`, `duration`, `amplifier`), `outputCheck?` (un ingrediente, che richiede `output`)                                                                             |
| `bewitchment:cauldron`       | `name`, `input` (un elenco di ingredienti), `output` (un elenco di stack)                                                                                                                                                                             |
| `bewitchment:curse`          | (solo rimozione)                                                                                                                                                                                                                                      |
| `bewitchment:distillery`     | `name`, `input` (un elenco di ingredienti), `output` (un elenco di stack)                                                                                                                                                                             |
| `bewitchment:fortune`        | (solo rimozione)                                                                                                                                                                                                                                      |
| `bewitchment:frostfire`      | `name`, `input` (un ingrediente), `output` (uno stack)                                                                                                                                                                                                |
| `bewitchment:incense`        | `name`, `input` (un elenco di ingredienti), `effects` (un elenco di pozioni), `time` (un numero intero sopra 0)                                                                                                                                       |
| `bewitchment:oven`           | `name`, `input` (uno stack), `output` (uno stack), `byproduct?` (uno stack, `empty` di default), `chance?` (un numero), `requiresJar?` (true o false, false di default)                                                                               |
| `bewitchment:pet`            | `entity` (un nome di registro di entità)                                                                                                                                                                                                              |
| `bewitchment:ritual`         | `name`, `input` (un elenco di ingredienti), `sacrifice?` (un predicato di entità), `output` (un elenco di stack), `remote?` (true o false), `time`, `startingPower`, `runningPower`, `small` (numeri interi sopra 0), `medium`, `big` (numeri interi) |
| `bewitchment:sigil`          | `name`, `input` (un elenco di ingredienti), `output` (uno stack)                                                                                                                                                                                      |
| `bewitchment:spinning_wheel` | `name`, `input` (un elenco di ingredienti), `output` (un elenco di stack)                                                                                                                                                                             |

Il ponte `altar_upgrade` è un ponte adattatore. `type` è `cup`, `pentacle`, `sword` o `wand`, e ogni voce prende esattamente uno tra `state`, uno stato di blocco, oppure `item`, un nome di oggetto o del dizionario dei minerali. `gain` è un numero intero e `multiplier` un numero qualsiasi, decimali e negativi inclusi; entrambi valgono 0 se omessi. Un `remove` per `output` indica il tipo di potenziamento, come `cup`, e toglie ogni potenziamento di quel tipo. `curse` e `fortune` rimuovono solo ciò che l'elenco già contiene.

Un brew viene rimosso tramite `input`, che corrisponde anche al nome di registro della sua pozione, come `minecraft:strength`. Un incenso viene rimosso tramite `input` come `#potion:<nome pozione>`, come `#potion:minecraft:haste`. Un rituale senza output si scrive con `"output": []`, un elenco vuoto.

### Blood Arsenal

I ponti di Blood Arsenal si caricano solo quando Blood Arsenal è installato.

```json
{
  "bridge": "bloodarsenal:sanguine_infusion",
  "add": [
    { "output": "mypack:ruby_dust", "cost": 500, "infuse": "minecraft:redstone", "inputs": [{ "left": "minecraft:gold_ingot", "right": 2 }] }
  ]
}
```

| Ponte                             | Chiavi                                                                                                                                               |
| --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bloodarsenal:sanguine_blacklist` | `class` (un nome di classe)                                                                                                                          |
| `bloodarsenal:sanguine_infusion`  | `output` (uno stack), `cost?` (un numero intero, 0 di default), `infuse` (uno stack), `inputs` (un elenco di coppie)                                 |
| `bloodarsenal:sanguine_modifier`  | `cost?` (un numero intero, 0 di default), `modifier` (un testo), `levelMultiplier?` (un numero intero, 0 di default), `inputs` (un elenco di coppie) |

Ogni coppia in `inputs` è un oggetto con `left`, un ingrediente, e `right`, un numero intero. `left` può anche essere un nome del dizionario dei minerali con `#`, oggetti uniti da `|` (conta il primo), oppure `filter:<oggetto, a|b o #ore>`, che prende `right` 0. `class` della blacklist è un nome di classe completo, cercato per nome.

### Blood Magic

I ponti di Blood Magic si caricano solo quando Blood Magic è installato.

```json
{
  "bridge": "bloodmagic:blood_altar",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "mypack:blood_gold", "minimumTier": 1, "syphon": 500, "consumeRate": 10, "drainRate": 5 }
  ]
}
```

| Ponte                               | Chiavi                                                                                                                                                                                                                           |
| ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bloodmagic:alchemy_array`          | `input` (un ingrediente), `catalyst` (un ingrediente), `output` (uno stack), `texture?` (un testo)                                                                                                                               |
| `bloodmagic:alchemy_array_catalyst` | (solo rimozione)                                                                                                                                                                                                                 |
| `bloodmagic:alchemy_table`          | `inputs` (un elenco di ingredienti), `output` (uno stack), `syphon?`, `ticks`, `minimumTier?` (numeri interi; syphon e minimumTier 0 di default)                                                                                 |
| `bloodmagic:blood_altar`            | `input` (un ingrediente), `output` (uno stack), `minimumTier?`, `syphon?`, `consumeRate?`, `drainRate?` (numeri interi, 0 di default)                                                                                            |
| `bloodmagic:meteor`                 | `catalyst` (uno stack), `components` (un elenco di oggetti), `explosionStrength?` (un numero, 0 di default), `radius` (un numero intero), `cost?` (un numero intero, impostato dopo che la meteora è creata, 1000000 di default) |
| `bloodmagic:sacrificial`            | `entity` (un testo), `value` (un numero intero)                                                                                                                                                                                  |
| `bloodmagic:tartaric_forge`         | `inputs` (un elenco di ingredienti), `output` (uno stack), `minimumSouls?`, `soulDrain?` (numeri, 0 di default)                                                                                                                  |
| `bloodmagic:tranquility_block`      | `block` (un blocco), `tranquility` (un oggetto: `type`, un nome di tipo di tranquillità, e `value`, un numero)                                                                                                                   |
| `bloodmagic:tranquility`            | `state` (uno stato di blocco), `type` (un testo), `value` (un numero)                                                                                                                                                            |

Ogni voce di `components` in una meteora è un oggetto con `weight`, un numero intero, e `oreName`, un nome del dizionario dei minerali. Il `cost` della meteora non fa parte del suo costruttore: RDPL lo imposta sulla meteora dopo che è stata costruita. La chiave `entity` di `sacrificial` è il nome dell'entità senza il suo namespace. Un remove per input sacrificale prende l'entità come `#minecraft:villager`; un nome nudo non corrisponde più. `alchemy_array` rimuove solo per input, `alchemy_array_catalyst` rimuove per il suo catalizzatore, e `tranquility_block` aggiunge il valore per ogni stato del blocco.

`bloodmagic:alchemy_array_catalyst` non ha voci di aggiunta. Una voce `remove` corrisponde al catalizzatore tramite `input`. `bloodmagic:tranquility_block` imposta il valore di tranquillità di ogni stato di `block`.

### Botania Tweaks

I ponti di Botania Tweaks si caricano solo quando Botania Tweaks è installato. Il builder di agglomerazione e le pagine di agglomerazione passano dall'adattatore `botania_native`, quindi i loro file di ponte indicano un `machine`.

```json
{
  "bridge": "botaniatweaks:agglomeration",
  "add": [
    { "inputs": ["minecraft:diamond", "#gemEmerald"], "output": "mypack:agglomerated_gem", "mana": 5000, "colorStart": 0, "colorEnd": 16777215, "center": "minecraft:diamond_block", "edge": "minecraft:emerald_block", "corner": "minecraft:lapis_block" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_multiblock",
  "add": [
    { "inputs": ["minecraft:flint"], "output": "minecraft:diamond", "mana": 4242, "checker": { "five": "minecraft:stone", "four": "minecraft:cobblestone" }, "allReplacement": "minecraft:air" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_page",
  "add": [
    { "entry": "botania.entry.terrasteel", "name": "mypack.page", "inputs": ["minecraft:flint"], "output": "minecraft:prismarine_shard" }
  ]
}
```

| Ponte                                    | Chiavi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `botaniatweaks:agglomeration`            | `inputs` (un elenco di ingredienti), `output` (uno stack), `mana?`, `colorStart?`, `colorEnd?` (numeri interi; mana 500000 di default e almeno 1, i colori 0), `center`, `edge`, `corner` (stati di blocco), `centerReplacement?`, `edgeReplacement?`, `cornerReplacement?` (stati di blocco)                                                                                                                                                                                                                                                                                                                                        |
| `botaniatweaks:agglomeration_multiblock` | `inputs` (oggetti o nomi `#ore`), `output` (un oggetto), `mana?`, `colorStart?`, `colorEnd?` (mana 500000 e almeno 1, colori 255 e 65280 di default); il multiblocco come `center`, `edge`, `corner`, oppure `all`, oppure `checker` (un oggetto con `five` per il centro e gli angoli e `four` per i lati), una delle tre forme, omessa per livingrock al centro, lapis block sui lati e livingrock negli angoli; la sostituzione come `centerReplacement`, `edgeReplacement`, `cornerReplacement` (quelle omesse), oppure `allReplacement`, oppure `checkerReplacement`. Un blocco è `<mod>:<blocco>` con un `:<meta>` facoltativo |
| `botaniatweaks:agglomeration_page`       | `entry`, il nome della voce del Lexicon; `name`; `index?` (predefinito dopo l'ultima pagina); e le stesse chiavi di `botaniatweaks:agglomeration_multiblock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

Le tre chiavi `Replacement` sono stati di blocco che di default vengono omessi. Un remove per input accetta `#center:<blocco>`, `#edge:<blocco>` o `#corner:<blocco>`, ciascuno con un `:<meta>` facoltativo. `inputs` accetta oggetti o nomi del dizionario dei minerali, come fa il tipo `ingredient`. Un remove su `botaniatweaks:agglomeration` accetta anche `#mana:<quantità>` e `#centerReplacement:<blocco>`, `#edgeReplacement:<blocco>`, `#cornerReplacement:<blocco>`, e con `"exact": true` corrisponde all'intera ricetta, come fa il remove di CraftTweaker, che ignora i colori. Per consumare un blocco a fine ricetta (`consumeCenter` di CraftTweaker), dai alla sostituzione `minecraft:air`. I ponti `agglomeration_multiblock` e `agglomeration_page` rimuovono per i loro oggetti di input e output; un remove sul ponte della pagina accetta `#<nome della voce>` o il nome della pagina, e rimuove anche la mappatura del Lexicon dell'oggetto.

### Botanic Additions

I ponti di Botanic Additions si caricano solo quando Botanic Additions è installato.

```json
{
  "bridge": "botanicadds:gaia_plate",
  "add": [
    { "output": "minecraft:diamond", "mana": 10000, "inputs": ["minecraft:emerald", "#gemLapis"] }
  ]
}
```

| Ponte                    | Chiavi                                                                                                      |
| ------------------------ | ----------------------------------------------------------------------------------------------------------- |
| `botanicadds:gaia_plate` | `output` (uno stack), `mana?` (un numero intero sopra 0, 1 di default), `inputs` (un elenco di ingredienti) |

L'elenco `inputs` accetta oggetti o nomi del dizionario dei minerali, come fa il tipo `ingredient`.

### Calculator

I ponti di Calculator si caricano solo quando Calculator è installato. Ogni macchina prende le chiavi del proprio tipo, e ogni ponte indica la sua macchina tramite l'adattatore.

```json
{
  "bridge": "calculator:calculator",
  "add": [
    { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:iron_alloy"] }
  ]
}
```

| Ponte                              | Chiavi                                                                                                    |
| ---------------------------------- | --------------------------------------------------------------------------------------------------------- |
| `calculator:algorithm_separator`   | `inputs` (1 oggetto o nome del dizionario dei minerali), `outputs` (2 oggetti)                            |
| `calculator:analysing_chamber`     | `slot`, `location` (numeri interi), `output` (uno stack)                                                  |
| `calculator:atomic_calculator`     | `inputs` (3 oggetti o nomi del dizionario dei minerali), `outputs` (1 oggetto)                            |
| `calculator:calculator`            | `inputs` (2 oggetti o nomi del dizionario dei minerali), `outputs` (1 oggetto)                            |
| `calculator:conductor_mast`        | `input` (un oggetto o nome del dizionario dei minerali), `value` (un numero intero), `output` (uno stack) |
| `calculator:extraction_chamber`    | `input` (un oggetto o nome del dizionario dei minerali), `output` (uno stack), `damaged?` (true o false)  |
| `calculator:fabrication_chamber`   | `inputs` (un elenco di schede circuito), `output` (uno stack)                                             |
| `calculator:flawless_calculator`   | `inputs` (4 oggetti o nomi del dizionario dei minerali), `outputs` (1 oggetto)                            |
| `calculator:glowstone_extractor`   | `input` (un oggetto o nome del dizionario dei minerali), `value` (un numero intero)                       |
| `calculator:health_processor`      | `input` (un oggetto o nome del dizionario dei minerali), `value` (un numero intero)                       |
| `calculator:precision_chamber`     | `inputs` (1 oggetto o nome del dizionario dei minerali), `outputs` (2 oggetti)                            |
| `calculator:processing_chamber`    | `inputs` (1 oggetto o nome del dizionario dei minerali), `outputs` (1 oggetto)                            |
| `calculator:reassembly_chamber`    | `inputs` (1 oggetto o nome del dizionario dei minerali), `outputs` (1 oggetto)                            |
| `calculator:redstone_extractor`    | `input` (un oggetto o nome del dizionario dei minerali), `value` (un numero intero)                       |
| `calculator:restoration_chamber`   | `inputs` (1 oggetto o nome del dizionario dei minerali), `outputs` (1 oggetto)                            |
| `calculator:scientific_calculator` | `inputs` (2 oggetti o nomi del dizionario dei minerali), `outputs` (1 oggetto)                            |
| `calculator:starch_extractor`      | `input` (un oggetto o nome del dizionario dei minerali), `value` (un numero intero)                       |
| `calculator:stone_separator`       | `inputs` (1 oggetto o nome del dizionario dei minerali), `outputs` (2 oggetti)                            |

Gli elenchi `inputs` e `outputs` si scrivono come testo: un nome di oggetto, oppure un nome del dizionario dei minerali con `#` davanti per un input. Un input di oggetto può terminare con SNBT, come in `calculator:circuitboard:8 {Stable:0,Analysed:1}`. `damaged` della camera di estrazione è un flag, e gli altri numeri interi si leggono come sono scritti.

### Compact Machines

Il ponte di Compact Machines si carica solo quando Compact Machines è installato. Aggiunge alle ricette di miniaturizzazione.

```json
{
  "bridge": "compactmachines3:miniaturization",
  "add": [
    { "name": "mypack:stone_cell", "input": "minecraft:stone", "output": "mypack:miniature_stone", "shape": [["XX", "X "]], "keys": { "X": { "state": "minecraft:stone" } } }
  ]
}
```

| Ponte                              | Chiavi                                                                                                                                                                                            |
| ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `compactmachines3:miniaturization` | `name?`, `input` (un oggetto), `output` (un oggetto), `symmetrical?` (un flag), `ticks?` (un numero intero, 100 di default), `shape` (un elenco di strati), `keys` (un oggetto di oggetti chiave) |

Ogni strato di `shape` è un elenco di righe di testo, e ogni carattere di una riga è una posizione. Uno spazio o `_` è aria. Ogni lettera in `keys` è un oggetto con `state`, un blocco come `modid:name` o `modid:name:meta`, e i facoltativi `ignoreMeta`, `nbt` (NBT scritto come testo) e `reference` (un oggetto). Una ricetta senza nome riceve `rdpl:autogenerated_<n>`, il primo numero libero. Il nome deve essere unico tra le ricette di miniaturizzazione.

### Cyclic

I ponti di Cyclic si caricano solo quando Cyclic è installato.

```json
{
  "bridge": "cyclic:packager",
  "add": [
    { "output": "mypack:packed_coal", "inputs": ["minecraft:coal", "minecraft:coal"] }
  ]
}
```

| Ponte               | Chiavi                                                                                                                            |
| ------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `cyclic:dehydrator` | `input` (uno stack), `output` (uno stack), `time?` (un numero intero, 10 di default), `water?` (un numero intero, 100 di default) |
| `cyclic:hydrator`   | `inputs` (un elenco di stack), `output` (uno stack), `water?` (un numero intero, 25 di default)                                   |
| `cyclic:melter`     | `inputs` (un elenco di stack), `fluidName` (un testo), `amount` (un numero intero)                                                |
| `cyclic:packager`   | `output` (uno stack), `inputs` (un elenco di stack)                                                                               |
| `cyclic:solidifier` | `inputs` (un elenco di stack), `output` (uno stack), `fluidName` (un testo), `amount` (un numero intero)                          |

La chiave `fluidName` è un nome di fluido, e `amount` è la quantità di fluido in millibuckets. Un nome di fluido sconosciuto salta la voce e registra un errore. Le chiavi `water` e `time` si omettono di default, quindi valgono i default della tabella.

### Erebus

I ponti di Erebus si caricano solo quando Erebus è installato. Il ponte del materiale del compostatore è un ponte adattatore.

```json
{
  "bridge": "erebus:offering_altar",
  "add": [
    { "output": "mypack:cursed_gem", "inputs": ["minecraft:bone", "#gemEmerald"] }
  ]
}
```

| Ponte                        | Chiavi                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `erebus:composter_blacklist` | `item` (uno stack)                                                                                                                                                                                                                                                                                                                                                                    |
| `erebus:composter_material`  | `material` (uno tra `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`) |
| `erebus:composter_registry`  | `item` (uno stack)                                                                                                                                                                                                                                                                                                                                                                    |
| `erebus:offering_altar`      | `output` (uno stack), `inputs` (un elenco di ingredienti)                                                                                                                                                                                                                                                                                                                             |
| `erebus:smoothie`            | `output` (uno stack), `container` (uno stack), `fluids` (un elenco di fluidi), `inputs` (un elenco di ingredienti)                                                                                                                                                                                                                                                                    |

La chiave `material` di `composter_material` nomina un materiale vanilla, uno dei nomi sopra, che il compostatore aggiunge alla sua lista. Un materiale già presente nella lista non viene aggiunto due volte. Un remove per input di smoothie prende `#container:<oggetto>` per corrispondere al contenitore.

### EssentialCraft

I ponti di EssentialCraft si caricano solo quando EssentialCraft è installato. I ponti dello scambio con il demone, della runa del vento, della tavola del mago e della camera radiante sono ponti adattatori.

```json
{
  "bridge": "essentialcraft:magician_table",
  "add": [
    { "inputs": ["minecraft:diamond", "minecraft:gold_ingot"], "output": "mypack:arcane_ingot", "mru": 2000 }
  ]
}
```

| Ponte                               | Chiavi                                                                                                                                                                                              |
| ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `essentialcraft:demon_trade`        | `item` (uno stack) oppure `entity` (un nome di registro), esattamente uno dei due                                                                                                                   |
| `essentialcraft:magician_table`     | `inputs` (un elenco di ingredienti), `output` (uno stack), `mru` (un numero intero)                                                                                                                 |
| `essentialcraft:magmatic_smeltery`  | `ore` (un testo), `output` (un testo), `color`, `amount?` (numeri interi; amount 1 di default)                                                                                                      |
| `essentialcraft:mithriline_furnace` | `input` (un ingrediente), `output` (uno stack), `espe` (un numero), `count?` (un numero intero, 1 di default)                                                                                       |
| `essentialcraft:radiating_chamber`  | `inputs` (un elenco di ingredienti), `output` (uno stack), `mru` (un numero intero), `upper?`, `lower?` (numeri da 0 a 2, 2.0 e 0.0 di default), `modifier?` (un numero, 1.0 o più, 1.0 di default) |
| `essentialcraft:wind_rune`          | `input` (un oggetto o nome del dizionario dei minerali), `output` (uno stack), `espe` (un numero intero, 1 o più)                                                                                   |

Uno scambio con il demone si trova e si toglie tramite l'id dell'entità, come `minecraft:zombie`. Il `input` di una runa del vento è un oggetto o un nome del dizionario dei minerali con `#` davanti, e il suo `espe` è un numero intero di 1 o più. La tavola del mago accetta da 1 a 5 input e la camera radiante 1 o 2; ogni altro numero viene rifiutato.

### EvilCraft

I ponti di EvilCraft si caricano solo quando EvilCraft è installato. Entrambi i ponti sono ponti adattatori.

```json
{
  "bridge": "evilcraft:environmental_accumulator",
  "add": [
    { "input": "minecraft:sand", "output": "minecraft:glass", "input_weather": "rain", "output_weather": "clear", "duration": 100, "cooldown": 20, "speed": 1.5 }
  ]
}
```

| Ponte                                 | Chiavi                                                                                                                                                                                                                          |
| ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `evilcraft:blood_infuser`             | `input` (un oggetto o nome del dizionario dei minerali), `output` (uno stack), `fluid` (un nome di fluido), `amount` (un numero intero), `tier?` (un numero intero da 0 a 3), `duration?` (un numero intero), `xp?` (un numero) |
| `evilcraft:environmental_accumulator` | `input` (un oggetto o nome del dizionario dei minerali), `output` (uno stack), `input_weather`, `output_weather` (any, clear, rain o lightning), `duration?`, `cooldown?` (numeri interi), `speed?` (un numero, 0 o più)        |

La `duration` e la `speed` dell'accumulatore possono essere 0. Le chiavi del meteo sono obbligatorie e prendono uno tra `any`, `clear`, `rain` o `lightning`. Un `duration`, `cooldown` o `speed` non impostato prende il default del config di EvilCraft. Sull'infusore di sangue, un `tier`, `duration` o `xp` non impostato vale 0.

### ExtraBotany

I ponti di ExtraBotany si caricano solo quando ExtraBotany è installato.

```json
{
  "bridge": "extrabotany:pedestal",
  "add": [
    { "output": "minecraft:diamond", "input": "minecraft:coal" }
  ]
}
```

| Ponte                  | Chiavi                                    |
| ---------------------- | ----------------------------------------- |
| `extrabotany:pedestal` | `output` (uno stack), `input` (uno stack) |

Entrambe le chiavi prendono un solo stack, senza elenco e senza nome del dizionario dei minerali, e il ponte del piedistallo è l'unico della mod.

### Factory Tech

I ponti di Factory Tech si caricano solo quando Factory Tech è installato. Il centrifugatore, il centrifugatore magnetico, il trapano profondo, la griglia del fiume e il disassemblatore sono ponti adattatori.

```json
{
  "bridge": "factorytech:compressor",
  "add": [
    { "input": "minecraft:cobblestone", "fluidIn": "water", "output": "minecraft:gravel" }
  ]
}
```

| Ponte                           | Chiavi                                                                                                                             |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `factorytech:agitator`          | `input?` (uno stack o un nome `#ore`), `output?` (uno stack), `fluidOut?` (un fluido), `fluidA` (un fluido), `fluidB?` (un fluido) |
| `factorytech:centrifuge`        | `input` (uno stack o un nome `#ore`), `outputs` (un elenco di stack), `bad?` (true o false)                                        |
| `factorytech:compressor`        | `input` (uno stack o un nome `#ore`), `fluidIn?` (un fluido), `output` (uno stack)                                                 |
| `factorytech:crucible`          | `input` (uno stack o un nome `#ore`), `output` (un fluido)                                                                         |
| `factorytech:deep_drill`        | `output` (uno stack), `weight?` (un numero, 0 di default)                                                                          |
| `factorytech:disassembler`      | `entity` (un nome di registro di un'entità vivente), `outputs` (un elenco di stack)                                                |
| `factorytech:electroplater`     | `input` (uno stack o un nome `#ore`), `output` (uno stack), `bad?` (true o false)                                                  |
| `factorytech:grindstone`        | `input` (uno stack o un nome `#ore`), `output` (uno stack), `bad?` (true o false)                                                  |
| `factorytech:hightechfurnace`   | `input` (uno stack o un nome `#ore`), `output` (uno stack), `bad?` (true o false)                                                  |
| `factorytech:magnet_centrifuge` | `input` (uno stack o un nome `#ore`), `outputs` (un elenco di stack), `bad?` (true o false)                                        |
| `factorytech:magnetizer`        | `input` (uno stack o un nome `#ore`), `output` (uno stack), `bad?` (true o false)                                                  |
| `factorytech:metalcutter`       | `input` (uno stack o un nome `#ore`), `output` (uno stack), `bad?` (true o false)                                                  |
| `factorytech:oredrill`          | `input` (uno stack o un nome `#ore`), `output` (uno stack), `bad?` (true o false)                                                  |
| `factorytech:reclaimer`         | `input` (uno stack o un nome `#ore`), `output` (uno stack), `bad?` (true o false)                                                  |
| `factorytech:refrigerator`      | `input` (un fluido), `output` (uno stack)                                                                                          |
| `factorytech:river_grate`       | `weight?` (un numero, 0 di default), `output` (uno stack), `bad?` (true o false)                                                   |
| `factorytech:saw`               | `input` (uno stack o un nome `#ore`), `output` (uno stack), `bad?` (true o false)                                                  |
| `factorytech:temperer`          | `input` (uno stack o un nome `#ore`), `output` (uno stack), `time?` (un numero intero, 5 di default)                               |

Un flag `bad?` vale false quando viene omesso, su ogni macchina che lo prende, comprese le centrifughe. I valori `weight` del trapano profondo e della griglia del fiume sono numeri da 0 in su, 0 di default. Una voce del disassemblatore si trova e si toglie tramite l'id dell'entità, come `minecraft:zombie`, e il suo `entity` deve essere un'entità vivente.

### FutureMC

I ponti di FutureMC si caricano solo quando FutureMC è installato.

```json
{
  "bridge": "futuremc:smoker",
  "add": [
    { "input": "minecraft:kelp", "output": "minecraft:dried_kelp" }
  ]
}
```

| Ponte                    | Chiavi                                                                        |
| ------------------------ | ----------------------------------------------------------------------------- |
| `futuremc:blast_furnace` | `input` (un ingrediente), `output` (uno stack)                                |
| `futuremc:campfire`      | `input` (un ingrediente), `output` (uno stack), `duration` (un numero intero) |
| `futuremc:composter`     | `input` (un ingrediente), `chance` (un numero intero da 0 a 100)              |
| `futuremc:smithing`      | `input` (un ingrediente), `material` (un ingrediente), `output` (uno stack)   |
| `futuremc:smoker`        | `input` (un ingrediente), `output` (uno stack)                                |
| `futuremc:stonecutter`   | `input` (un ingrediente), `output` (uno stack)                                |

Ogni `input` e `material` accetta un oggetto o un nome del dizionario dei minerali, come fa il tipo `ingredient`. Il ponte `composter` non ha output: aggiunge il proprio `input` agli oggetti validi del compostatore con un `chance` intero. Il ponte `smithing` prende due ingredienti, `input` e `material`.

### HorsePower

I ponti di HorsePower si caricano solo quando HorsePower è installato.

```json
{
  "bridge": "horsepower:grindstone",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 25, "time": 200, "hand": false }
  ]
}
```

| Ponte                              | Chiavi                                                                                                                                      |
| ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `horsepower:chopping_block`        | `input`, `output`, `secondary?` (stack, nessuno di default), `chance?`, `time` (numeri interi, chance 0 di default), `hand?` (true o false) |
| `horsepower:grindstone`            | `input`, `output`, `secondary?` (stack, nessuno di default), `chance?`, `time` (numeri interi, chance 0 di default), `hand?` (true o false) |
| `horsepower:manual_chopping_block` | `input`, `output`, `secondary?` (stack, nessuno di default), `chance?`, `time` (numeri interi, chance 0 di default), `hand?` (true o false) |
| `horsepower:manual_grindstone`     | `input`, `output`, `secondary?` (stack, nessuno di default), `chance?`, `time` (numeri interi, chance 0 di default), `hand?` (true o false) |
| `horsepower:press`                 | `input` (uno stack), `output` (uno stack)                                                                                                   |
| `horsepower:press_fluid`           | `input` (uno stack), `fluidOutput` (un fluido)                                                                                              |

Il flag `hand` vale false di default sui ponti delle macchine e true su quelli manuali. Il ceppo da taglio manuale scarta anche `secondary`. I ponti di HorsePower vengono applicati di nuovo ogni volta che HorsePower ricarica le proprie ricette, quindi il suo ricaricamento conserva le modifiche del pacchetto. Con il config di default di HorsePower, la macina manuale e il ceppo da taglio manuale condividono l'elenco della macchina principale.

### Ice and Fire

I ponti di Ice and Fire si caricano solo quando Ice and Fire è installato.

```json
{
  "bridge": "iceandfire:ice_forge",
  "add": [
    { "input": "minecraft:packed_ice", "blood": "minecraft:redstone", "output": "mypack:frost_ingot" }
  ]
}
```

| Ponte                   | Chiavi                             |
| ----------------------- | ---------------------------------- |
| `iceandfire:fire_forge` | `input`, `blood`, `output` (stack) |
| `iceandfire:ice_forge`  | `input`, `blood`, `output` (stack) |

Ogni fucina prende gli stessi tre stack, `input`, `blood` e `output`, come mostrano le sue chiavi. Ogni fucina mantiene la propria lista, quindi la fucina di fuoco e quella di ghiaccio non condividono le ricette.

### Inspirations

I ponti di Inspirations si caricano solo quando Inspirations è installato.

```json
{
  "bridge": "inspirations:cauldron_standard",
  "add": [
    { "input": { "stacks": ["minecraft:gold_ingot"] }, "fluidInput": "water", "output": "minecraft:gold_nugget", "levels": 1, "sound": "minecraft:block.anvil.land" }
  ]
}
```

| Ponte                                | Chiavi                                                         |
| ------------------------------------ | -------------------------------------------------------------- |
| `inspirations:anvil_breaking`        | (solo rimozione)                                               |
| `inspirations:anvil_smashing`        | `input`, `output`                                              |
| `inspirations:anvil_smashing_blocks` | `input`, `output`                                              |
| `inspirations:cauldron_brewing`      | `inputPotion`, `input`, `outputPotion`                         |
| `inspirations:cauldron_dye`          | `input`, `dye`, `output`, `levels`                             |
| `inspirations:cauldron_fill`         | `input`, `fluidInput`, `amount`, `output`, `boiling?`, `sound` |
| `inspirations:cauldron_mix`          | `fluidInput`, `secondFluidInput`, `output`                     |
| `inspirations:cauldron_potion`       | `input`, `inputPotion`, `output`, `levels`, `boiling?`         |
| `inspirations:cauldron_standard`     | `input`, `fluidInput`, `output`, `boiling?`, `levels`, `sound` |
| `inspirations:cauldron_transform`    | `input`, `fluidInput`, `fluidOutput`, `boiling?`, `levels`     |

I ponti dei calderoni non hanno una classe adattatrice. Le loro chiavi vengono dal JSON del ponte. Sui ponti dei calderoni, `input` è un oggetto con `stacks`, un elenco di oggetti (obbligatorio), `needed` (predefinito 1) e `matched` (predefinito 1).

`boiling` è facoltativo e vale null di default, cioè qualsiasi stato di ebollizione. `levels` è obbligatorio, un numero intero sopra 0 e fino al massimo del calderone. `dye` è il nome di un enum, in qualsiasi caso. `inputPotion` e `outputPotion` sono nomi del registro dei tipi di pozione. `sound` è un id di evento sonoro. `amount` su `cauldron_fill` è un numero intero.

Sul ponte di schiacciamento dell'incudine, `input` e `output` sono stati di blocco. Sul ponte di schiacciamento dei blocchi dell'incudine, `input` è un id di blocco e `output` è uno stato di blocco. Entrambe le chiavi sono obbligatorie. Un nome mancante o sconosciuto viene rifiutato.

`inspirations:anvil_breaking` non ha `add`. Si rimuove tramite `input`, che corrisponde a qualsiasi blocco del materiale. Rimuovendo tramite uno dei suoi blocchi si rimuove l'intero materiale.

I selettori di rimozione sono `input` e `output`. Sui ponti di schiacciamento dell'incudine corrispondono alla coppia di input e output. `cauldron_mix` e `cauldron_brewing` non hanno alcun selettore che li raggiunga.

### Integrated Dynamics

I ponti di Integrated Dynamics si caricano solo quando Integrated Dynamics è installato.

```json
{
  "bridge": "integrateddynamics:mechanical_squeezer",
  "add": [
    { "input": "minecraft:cobblestone", "outputs": [ { "item": "minecraft:gravel", "chance": 0.5 }, { "item": "minecraft:flint" } ], "fluid": "water", "amount": 250, "duration": 20 }
  ]
}
```

| Ponte                                        | Chiavi                                                                                               |
| -------------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| `integrateddynamics:drying_basin`            | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_drying_basin` | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_squeezer`     | `input`, `outputs?`, `fluid?`, `amount?`, `duration?`                                                |
| `integrateddynamics:squeezer`                | `input`, `outputs?`, `fluid?`, `amount?`                                                             |

Sugli squeezer, `input` è un oggetto o un nome di minerale con `#` iniziale. Sui bacini di essiccazione, `input` è solo un oggetto.

Ogni bacino di essiccazione richiede `input` o `input_fluid`, e `output` o `output_fluid`. `input_amount` è obbligatorio con `input_fluid`, e `output_amount` con `output_fluid`. Ogni quantità è un numero intero da 1 in su.

Su uno squeezer, `outputs` accetta fino a 3 oggetti. Ognuno ha un `item` obbligatorio e un `chance` facoltativo, predefinito 1, da 0 a 1. Uno squeezer richiede `outputs`, `fluid`, o entrambi. `fluid` è il fluido in uscita, e `amount` è obbligatorio con esso, come numero intero da 1 in su.

`duration` è un numero intero da 0 in su, predefinito 10, sullo squeezer meccanico e su entrambi i bacini di essiccazione. Lo squeezer base non ha la chiave `duration`, e le sue ricette salvano una durata di 0.

Ogni voce rifiutata viene registrata con il motivo e saltata.

I selettori di rimozione sono `input` e `output`, e corrispondono solo a oggetti. L'output di uno squeezer corrisponde ai suoi oggetti in uscita. L'output di un bacino di essiccazione corrisponde al suo primo oggetto in uscita. I lati dei fluidi non vengono letti, quindi nessun selettore di rimozione corrisponde a un fluido.

### LazyAE2

I ponti di LazyAE2 si caricano solo quando il mod `threng` è installato.

```json
{
  "bridge": "lazyae2:energizer",
  "add": [
    { "input": "minecraft:iron_ingot", "energy": 1000, "output": "minecraft:gold_ingot" }
  ]
}
```

| Ponte                | Chiavi                               |
| -------------------- | ------------------------------------ |
| `lazyae2:aggregator` | `inputs`, `output`                   |
| `lazyae2:centrifuge` | `input`, `output`                    |
| `lazyae2:energizer`  | `input`, `output`, `energy`          |
| `lazyae2:etcher`     | `input`, `top?`, `bottom?`, `output` |

Sull'aggregatore, `inputs` accetta da una a tre voci, ognuna un oggetto o un nome `#oredict`, e ogni altro numero viene rifiutato. Sull'etcher, `input` è lo slot centrale. `top` e `bottom` sono facoltativi, e uno slot assente corrisponde solo a uno slot vuoto. Sull'energizer, `energy` è obbligatorio e accetta un numero intero da 1 a 2147483647.

Un nome `#` senza oggetti nel dizionario dei minerali viene rifiutato. La rimozione tramite `input` o `output` corrisponde alla voce della ricetta. Il ripristino riaggiunge la voce in fondo alla lista delle ricette, non nella sua posizione originale.

### LightningCraft

I ponti di LightningCraft si caricano solo quando LightningCraft è installato.

```json
{
  "bridge": "lightningcraft:infusion",
  "add": [
    { "center": "minecraft:diamond", "inputs": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": "minecraft:emerald", "le": 500, "nbt_sensitive": false }
  ]
}
```

| Ponte                           | Chiavi                                                 |
| ------------------------------- | ------------------------------------------------------ |
| `lightningcraft:crusher`        | `input`, `output`                                      |
| `lightningcraft:infusion`       | `center`, `inputs?`, `output`, `le?`, `nbt_sensitive?` |
| `lightningcraft:transformation` | `inputs`, `output`                                     |

Sul frantumatore, `input` accetta un oggetto o un nome `#ore`, e ogni stack che corrisponde finisce in un'unica ricetta.

Sulla trasformazione, `inputs` accetta una o più voci, ognuna un oggetto o un nome `#ore`. Ogni combinazione delle scelte crea una ricetta. Un elenco vuoto viene rifiutato.

Sull'infusione, `center` accetta un oggetto o un nome `#ore`, e ogni stack che corrisponde crea una ricetta. Ogni stack del centro deve avere una dimensione di 1, altrimenti l'intera voce viene rifiutata. `inputs` è facoltativo e accetta fino a quattro voci, ognuna un oggetto o un nome `#ore`. Ogni combinazione crea una ricetta, e una quinta voce viene rifiutata. Se omesso, la ricetta non ha input. `le` vale 0 di default e accetta un numero intero da 0 a 2147483647. `nbt_sensitive` accetta true o false. Se omesso, la ricetta è sensibile agli NBT quando il centro o un qualsiasi stack di input ha dati NBT.

La rimozione tramite `input` su frantumatore e infusione corrisponde agli stack di input, e sull'infusione include il centro. Sulla trasformazione, la rimozione tramite `input` corrisponde a ogni stack dell'elenco di input della ricetta.

### Magneticraft

I ponti di Magneticraft si caricano solo quando Magneticraft è installato.

```json
{
  "bridge": "magneticraft:grinder",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 0.25, "ticks": 200 }
  ]
}
```

| Ponte                            | Chiavi                                                                    |
| -------------------------------- | ------------------------------------------------------------------------- |
| `magneticraft:crushing_table`    | `input`, `output`                                                         |
| `magneticraft:gasification_unit` | `input`, `output?`, `fluidOutput?`, `duration`, `minTemperature?`         |
| `magneticraft:grinder`           | `input`, `output`, `secondary?`, `chance?`, `ticks`                       |
| `magneticraft:hydraulic_press`   | `input`, `output`, `ticks`, `mode?`                                       |
| `magneticraft:oil_heater`        | `fluidInput`, `fluidOutput`, `duration`, `minTemperature?`                |
| `magneticraft:refinery`          | `fluidInput`, `fluidOutput`, `fluidOutput2?`, `fluidOutput3?`, `duration` |
| `magneticraft:sieve`             | `input`, `outputs`, `duration`                                            |
| `magneticraft:sluice_box`        | `input`, `outputs`                                                        |
| `magneticraft:thermopile`        | `state`, `temperature?`, `conductivity?`                                  |

`input` sulle macchine a oggetti è un oggetto, oppure un nome di minerale con `#` iniziale. Un nome di minerale usa solo il primo oggetto che il dizionario dei minerali elenca per lui, e un nome di minerale senza oggetti viene rifiutato. La termopila non ha `input`; legge `state`.

`duration` e `ticks` sono obbligatori, sopra 0 e fino a 1.0E9. `minTemperature`, `temperature` e `conductivity` sono facoltativi, predefinito 0, e accettano qualsiasi valore da -1.0E9 a 1.0E9.

`chance` sul macinatore è facoltativo, predefinito 0, da 0 a 1. Un `chance` sull'uscita di un setaccio o di una canaletta è facoltativo, predefinito 1.0, sopra 0 e fino a 1.

`mode` sulla pressa idraulica è facoltativo, predefinito `light`. Accetta `light`, `medium` o `heavy`, in qualsiasi caso. Qualsiasi altro testo viene rifiutato.

`state` sulla termopila è un blocco come `modid:name` o `modid:name:meta`.

Le chiavi dei fluidi accettano il nome di un fluido registrato, seguito facoltativamente da uno spazio e una quantità. La quantità vale 1000 di default. Un nome con prefisso `modid:` ricade sul nome dopo i due punti quando il nome completo non è un fluido.

`outputs` sul setaccio accetta da 1 a 3 voci, ognuna con un `item` e un `chance` facoltativo. Sulla canaletta accetta una o più voci. Un'unità di gassificazione richiede `output`, `fluidOutput`, o entrambi.

Ogni voce rifiutata viene registrata con il motivo e saltata. I metadati jolly non vengono espansi.

I selettori di rimozione sono `input` e `output`, letti dai getter della macchina stessa. La pressa idraulica accetta anche `#mode:light`, `#mode:medium` o `#mode:heavy` in `input`. La rimozione di una voce della termopila tramite il testo del suo stato di blocco non è stata testata.

### Mystical Agriculture

Il ponte di Mystical Agriculture si carica solo quando Mystical Agriculture è installato.

```json
{
  "bridge": "mysticalagriculture:reprocessor",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ]
}
```

| Ponte                             | Chiavi            |
| --------------------------------- | ----------------- |
| `mysticalagriculture:reprocessor` | `output`, `input` |

`output` è un oggetto e `input` è un oggetto o un nome di minerale `#`. `input` deve corrispondere ad almeno un oggetto. Viene aggiunta una ricetta per ogni stack che corrisponde, ognuna con una quantità di input pari a 1. Un `input` mancante, illeggibile o vuoto viene registrato e la voce non viene aggiunta.

### Nature's Aura

I ponti di Nature's Aura si caricano solo quando Nature's Aura è installato.

```json
{
  "bridge": "naturesaura:altar",
  "add": [
    { "name": "mypack:cobble_altar", "input": "minecraft:cobblestone", "output": "minecraft:stone", "catalyst": "minecraft:gold_ingot", "aura": 500, "time": 100 }
  ]
}
```

| Ponte                  | Chiavi                                                                                                                                                        |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `naturesaura:altar`    | `name?` (testo), `input` (oggetto o #ore), `output` (oggetto), `catalyst?` (oggetto o #ore), `aura` (numero intero, 1 o più), `time` (numero intero, 1 o più) |
| `naturesaura:offering` | `name?` (testo), `input` (oggetto o #ore), `catalyst` (oggetto o #ore), `output` (oggetto)                                                                    |
| `naturesaura:ritual`   | `name?` (testo), `sapling` (oggetto o #ore), `output` (oggetto), `time` (numero intero, 1 o più), `input` (elenco da 1 a 8 oggetti o #ore)                    |
| `naturesaura:spawning` | `name?` (testo), `entity` (id di entità), `aura` (numero intero, 1 o più), `time` (numero intero, 1 o più), `input` (elenco di 1 o più oggetti o #ore)        |

La chiave `name` è testo facoltativo. Quando è assente o vuota, l'adattatore scrive `rdpl:<machine>_<hex>`, contando alla rovescia da `ffff`, e usa il primo id che non è nella mappa delle ricette attiva. Un nome dato va alla ricetta come scritto, e l'adattatore non aggiunge alcun namespace, quindi scrivi tu il namespace.

`altar` e `offering` accettano un ingrediente in `input`. `altar` non ha catalizzatore quando `catalyst` è assente. `offering` richiede `catalyst`. `ritual` prende il suo sapling in `sapling` e i suoi ingredienti nell'elenco `input`, fino a 8. `spawning` accetta il suo elenco `input` senza limite massimo, e `entity` deve essere un id di entità registrato.

I numeri interi vanno da 1 a 2147483647 per `aura` e `time`. Un valore che non è intero, o che è fuori da questo intervallo, viene rifiutato. Altri rifiuti: una chiave obbligatoria mancante o non testuale, un elenco `input` vuoto, un oggetto o un'entità sconosciuti, e un nome di minerale senza oggetti. Una chiave sconosciuta viene registrata come avviso e ignorata.

Una voce di rimozione seleziona la ricetta tramite il suo output o tramite `#naturesaura:<name>`. L'output è quello della ricetta, e `spawning` espone invece il suo id di entità. `altar` e `offering` espongono anche il loro catalizzatore come `#catalyst:<id>` o `#catalyst:<id>:<meta>`, con il meta omesso per una corrispondenza jolly. `ritual` espone il suo sapling allo stesso modo come `#sapling:<id>` o `#sapling:<id>:<meta>`, e i suoi ingredienti come elenco di input. Catalizzatore e sapling non sono input di oggetti, quindi solo i loro token li selezionano. I token vengono dagli stack che l'ingrediente corrisponde.

Ogni ricaricamento annulla le modifiche del ponte e applica di nuovo il pacchetto.

### PneumaticCraft

I ponti di PneumaticCraft si caricano solo quando PneumaticCraft è installato.

```json
{
  "bridge": "pneumaticcraft:thermopneumatic",
  "add": [
    { "input": "minecraft:iron_ingot", "fluid_input": "water 1000", "fluid_output": "lava 1000", "pressure": 2.5, "required_temperature": -20 }
  ]
}
```

| Ponte                                                              | Chiavi                                                                                                        |
| ------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------- |
| `pneumaticcraft:amadron_periodic`, `pneumaticcraft:amadron_static` | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                          |
| `pneumaticcraft:assembly_drill`, `pneumaticcraft:assembly_laser`   | `input`, `output`                                                                                             |
| `pneumaticcraft:explosion`                                         | `input`, `output`, `loss_rate?`                                                                               |
| `pneumaticcraft:heat_frame_cooling`                                | `input`, `output`                                                                                             |
| `pneumaticcraft:liquid_fuel`                                       | `fluid_input`, `pressure`                                                                                     |
| `pneumaticcraft:plastic_mixer`                                     | `fluid_input`, `output`, `meta?`, `required_temperature?`, `allow_melting?`, `allow_solidifying?`, `use_dye?` |
| `pneumaticcraft:pressure_chamber`                                  | `inputs`, `pressure`, `outputs`                                                                               |
| `pneumaticcraft:refinery`                                          | `temperature?`, `input`, `outputs`                                                                            |
| `pneumaticcraft:thermopneumatic`                                   | `input?`, `fluid_input`, `fluid_output`, `pressure?`, `required_temperature?`                                 |
| `pneumaticcraft:xp_fluid`                                          | `fluid_input`, `ratio`                                                                                        |

Una chiave di fluido accetta un nome di registro, seguito facoltativamente da uno spazio e una quantità. Senza quantità il fluido è 1000. Un nome sconosciuto, una quantità che non è un numero intero, o più di due parti vengono rifiutati. La `fluid_input` di `liquid_fuel` e `xp_fluid` accetta solo il nome, quindi una quantità lì viene rifiutata.

Sui ponti Amadron, `input` accetta un oggetto o un nome `#ore`, e `fluid_input` accetta un fluido. `output` accetta un oggetto, e `fluid_output` accetta un fluido. Se sono dati sia `input` sia `fluid_input`, si usa `input`. Se sono dati sia `output` sia `fluid_output`, si usa `fluid_output`. Ogni stack che corrisponde a un input `#ore` aggiunge un'offerta. Un'offerta periodica già presente nella lista non viene aggiunta di nuovo. Le offerte aggiunte da un ponte vengono scritte nei file di config di Amadron di PneumaticCraft alla chiusura del server, e possono sopravvivere a un ricaricamento, come con GroovyScript.

Sul ponte thermopneumatic, `input` è facoltativo. Senza di esso la ricetta ha un input di oggetto vuoto. `input` accetta un oggetto o un nome `#ore`, e ogni stack che corrisponde aggiunge una ricetta. `pressure` e `required_temperature` valgono 0 di default e accettano valori negativi.

La `pressure` della camera di pressione è obbligatoria e accetta valori negativi. La `required_temperature` del miscelatore di plastica vale 0 di default, accetta qualsiasi numero intero, e accetta valori negativi. I valori che non sono numeri, o che sono NaN o infiniti, vengono rifiutati.

Sul miscelatore di plastica, `meta` vale 0 di default e accetta un numero intero da -1 a 32767. `allow_melting` e `allow_solidifying` valgono false di default, e almeno uno dei due deve essere true o la voce viene rifiutata. `use_dye` vale false di default.

Sul ponte di esplosione, `loss_rate` vale 0 di default e accetta un numero intero da 0 a 2147483647. `input` accetta un oggetto o un nome `#ore`, e ogni stack che corrisponde aggiunge una ricetta.

Sui ponti di assemblaggio, ogni stack che corrisponde a un input `#ore` aggiunge una ricetta. Il programma è fisso per la macchina, quindi trapano e laser hanno ciascuno la propria lista. La catena di assemblaggio viene ricalcolata dopo ogni modifica.

Sui ponti di raffreddamento del telaio termico e della camera di pressione, un ingrediente è un oggetto, un nome `#ore`, oppure un oggetto JSON con `ore` e `amount`. `amount` vale 1 di default e accetta un numero intero di 1 o più. Un nome di minerale che il dizionario dei minerali non conosce viene rifiutato. Sulla camera di pressione, `inputs` richiede uno o più ingredienti, e `outputs` richiede uno o più oggetti.

Sul ponte del combustibile liquido, `pressure` è obbligatoria e accetta un numero intero da 1 a 2147483647. Sul ponte del fluido xp, `ratio` accetta lo stesso intervallo ed è obbligatoria. Un fluido già presente nella tabella ha il suo valore sostituito.

Sul ponte della raffineria, `temperature` vale 373 di default. `outputs` deve contenere da due a quattro fluidi, e uno oppure cinque o più fa fallire l'aggiunta. `input` e ciascuno degli `outputs` è un nome di fluido con una quantità facoltativa in millibuckets dopo uno spazio, come `oil 10`.

I selettori di rimozione sono le corrispondenze semplici `input` e `output`. Il ripristino rimette un'offerta Amadron rimossa al suo vecchio indice.

### Primal Tech

I ponti di Primal Tech si caricano solo quando Primal Tech è installato.

```json
{
  "bridge": "primaltech:wooden_basin",
  "add": [
    { "inputs": ["minecraft:dirt", "minecraft:sand"], "fluid": "water", "amount": 500, "output": "minecraft:clay_ball" }
  ]
}
```

| Ponte                     | Chiavi                                                                                                                                 |
| ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `primaltech:clay_kiln`    | `input` (oggetto o #ore), `output` (oggetto), `cookTime?` (numero intero, da 0 a 1000000)                                              |
| `primaltech:stone_anvil`  | `input` (oggetto o #ore), `output` (oggetto)                                                                                           |
| `primaltech:water_saw`    | `input` (oggetto o #ore), `output` (oggetto), `choppingTime?` (numero intero, da 0 a 1000000)                                          |
| `primaltech:wooden_basin` | `inputs` (elenco da 1 a 4 oggetti o #ore), `fluid` (nome di fluido registrato), `amount?` (numero intero, 1 o più), `output` (oggetto) |

Questi ponti non accettano `name`, e le loro ricette non portano alcun nome.

`cookTime` su `clay_kiln` e `choppingTime` su `water_saw` valgono 0 di default quando sono assenti. `stone_anvil` non ha una chiave di tempo, quindi un `cookTime` lì è una chiave sconosciuta, registrata e ignorata. Ognuno di questi tre ponti registra una ricetta per ogni stack che il suo input corrisponde, quindi un nome di minerale registra una ricetta per ogni stack di quel minerale.

Su `wooden_basin`, `amount` vale 1 di default e va da 1 a 2147483647. Ogni slot di `inputs` contiene un oggetto o un nome di minerale. Uno slot oggetto si espande in ogni stack che corrisponde, e un nome di minerale resta un nome per slot. Gli slot si combinano come prodotto cartesiano, quindi il ponte registra una ricetta per ogni combinazione.

Rifiuti: una chiave obbligatoria mancante o non testuale, un oggetto sconosciuto, un nome di minerale senza oggetti, un tempo o una quantità fuori intervallo o non interi, un `fluid` mancante o non registrato, un elenco `inputs` fuori da 1-4 oggetti, e un output sconosciuto. Una chiave sconosciuta viene registrata come avviso e ignorata.

Una voce di rimozione seleziona tramite input e output della ricetta. Su `wooden_basin` sono esposti anche gli stack di input e il fluido. Una ricetta rimossa torna al suo vecchio posto nell'elenco quando il ponte la ripristina.

Ogni ricaricamento annulla le modifiche del ponte e applica di nuovo il pacchetto.

### ProdigyTech

I ponti di ProdigyTech si caricano solo quando ProdigyTech è installato.

```json
{
  "bridge": "prodigytech:solderer",
  "add": [
    { "pattern": "minecraft:iron_ingot", "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget", "gold": 2, "time": 100 }
  ]
}
```

| Ponte                                                            | Chiavi                                                       |
| ---------------------------------------------------------------- | ------------------------------------------------------------ |
| `prodigytech:atomic_reshaper`                                    | `input`, `outputs`, `weights?`, `time?`, `primordium`        |
| `prodigytech:dampener`, `prodigytech:explosive`                  | `input`, `power`                                             |
| `prodigytech:explosion_furnace`                                  | `input`, `reagent?`, `output`, `power`, `craft_per_reagent?` |
| `prodigytech:heat_sawmill`, `prodigytech:ore_refinery`           | `input`, `output`, `time?`, `secondary?`, `chance?`          |
| `prodigytech:magnetic_reassembler`, `prodigytech:rotary_grinder` | `input`, `output`, `time?`                                   |
| `prodigytech:primordialis_reactor`                               | `input`                                                      |
| `prodigytech:solderer`                                           | `pattern`, `input?`, `output`, `gold`, `time?`               |
| `prodigytech:zorra_bow`, `prodigytech:zorra_sword`               | `enchantment`, `level`                                       |

Le chiavi `input`, `pattern` e `reagent` accettano un oggetto come `mod:item`, un nome `#ore`, `ore:name`, oppure un nome di minerale semplice. Un nome semplice conta come nome di minerale solo quando non ha due punti e il dizionario dei minerali lo contiene. Ogni stack che corrisponde a un nome di minerale aggiunge una ricetta.

Su `explosive`, `dampener` e `primordialis_reactor`, un `input` di oggetto deve avere una dimensione dello stack pari a 1. Un testo di oggetto con un conteggio superiore a 1 viene rifiutato. Un nome di minerale non porta alcun conteggio.

Sulle macchine semplici, `time` vale di default il valore del config di ProdigyTech per quella macchina, e accetta un numero intero di 1 o più. Sul segatoio termico e sulla raffineria di minerali, `secondary` è un oggetto e vale nessuno di default, e `chance` vale 1 di default e deve essere un numero da 0 a 1. Queste due chiavi vengono rifiutate sulle altre macchine semplici.

Sul riformatore atomico, `outputs` richiede uno o più oggetti. `weights` è facoltativo e, se dato, deve contenere un numero intero di 1 o più per ogni output. Senza `weights` ogni output pesa 1. `primordium` è obbligatorio e accetta un numero intero da 1 a 100 volte il massimo del riformatore atomico nel config di ProdigyTech. `time` vale di default il valore del config.

Sulla fornace a esplosione, `power` è obbligatorio e accetta un numero intero di 1 o più. `craft_per_reagent` vale 1 di default e accetta un numero intero di 1 o più. La vecchia chiave `craftPerReagent` viene rifiutata. Senza `reagent`, ogni input aggiunge una ricetta senza reagente. Con `reagent`, ogni reagente aggiunge la propria ricetta.

Su `explosive` e `dampener`, `power` è obbligatorio e accetta qualsiasi numero intero. Ogni fonte `input` viene aggiunta come additivo.

Sul saldatore, `pattern` accetta un oggetto o un nome di minerale, e ogni stack che corrisponde è un pattern. `input` è facoltativo e accetta un oggetto o un nome di minerale. Ogni stack che corrisponde è un additivo. Senza `input` la ricetta non ha additivo. `gold` è obbligatorio e accetta un numero intero da 1 al massimo di oro del saldatore nel config di ProdigyTech. `time` vale di default il valore del config. Il saldatore e la fornace a esplosione non controllano la dimensione dello stack.

Sul saldatore, i selettori di rimozione su `input` sono `#additive:<modid:item>` e `#additive:<modid:item>:<meta>`, che selezionano le ricette tramite il loro stack additivo, e `#no_additive`, che seleziona le ricette senza additivo. Il pattern e lo stack additivo continuano a corrispondere come prima.

Sui ponti Zorra, `enchantment` è un nome di registro come `minecraft:sharpness`, e un nome non registrato viene rifiutato. `level` è obbligatorio e accetta un numero intero da 1 a 32767. La rimozione tramite `input` corrisponde al nome di registro dell'incantesimo.

Oltre a input e output semplici, gli unici selettori di rimozione sono i token del saldatore qui sopra.

### ProjectE

I ponti di ProjectE si caricano solo quando ProjectE è installato.

```json
{
  "bridge": "projecte:entity_randomizer_mobs",
  "add": [
    { "entity": "minecraft:zombie" }
  ]
}
```

| Ponte                                                                     | Chiavi                    |
| ------------------------------------------------------------------------- | ------------------------- |
| `projecte:entity_randomizer_mobs`, `projecte:entity_randomizer_peacefuls` | `entity`                  |
| `projecte:world_transmutation`                                            | `input`, `output`, `alt?` |

Il ponte dei mob aggiunge alla lista di mob del randomizzatore, e il ponte dei pacifici aggiunge alla sua lista di pacifici. Ognuno accetta un `entity`, un id di entità come `minecraft:zombie`; un id sconosciuto viene registrato e la voce viene saltata.

Il ponte della trasmutazione del mondo accetta stati di blocco per `input`, `output` e `alt`, scritti come nome di blocco con proprietà facoltative tra parentesi quadre, come in `minecraft:stone[variant=granite]`. `output` è ciò che produce un uso normale, e `alt`, che può essere omesso, ciò che produce un uso da accovacciato.

Una voce del randomizzatore si rimuove tramite il suo id di registro di entità, scritto con un cancelletto davanti, come `"input": "#minecraft:zombie"` sul ponte dei mob o `"input": "#minecraft:pig"` sul ponte dei pacifici.

### Random Things

I ponti di Random Things si caricano solo quando Random Things è installato.

```json
{
  "bridge": "randomthings:anvil",
  "add": [
    { "first": "minecraft:iron_ingot", "second": "minecraft:redstone", "output": "minecraft:dirt", "cost": 5 }
  ]
}
```

| Ponte                  | Chiavi                              |
| ---------------------- | ----------------------------------- |
| `randomthings:anvil`   | `first`, `second`, `output`, `cost` |
| `randomthings:imbuing` | `main`, `inputs`, `output`          |

`randomthings:anvil` accetta `first` e `second` come oggetti o nomi di minerale, e `output` come un oggetto. `cost` è obbligatorio e un numero intero da 1 in su. Viene aggiunta una ricetta per ogni coppia di stack corrispondenti a `first` e `second`.

`randomthings:imbuing` accetta `main` come un oggetto o un nome di minerale, `inputs` come elenco di esattamente 3 oggetti o nomi di minerale distinti, e `output` come un oggetto. Un elenco che non ha esattamente 3 voci distinte viene rifiutato. Viene aggiunta una ricetta per ogni combinazione degli stack che corrispondono a `main` e dei tre input.

### Roots

I ponti di Roots si caricano solo quando Roots è installato.

```json
{
  "bridge": "roots:mortar",
  "add": [
    { "name": "grit", "output": "minecraft:sand", "inputs": ["minecraft:gravel"], "red1": 0.5, "generate": true }
  ]
}
```

| Ponte                       | Chiavi                                                                                                                                                                                                                                                       |
| --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `roots:animal_harvest`      | `name?` (testo), `entity` (id di entità vivente)                                                                                                                                                                                                             |
| `roots:animal_harvest_fish` | `name?` (testo), `output` (oggetto), `weight` (numero intero, 1 o più)                                                                                                                                                                                       |
| `roots:bark_carving`        | `name?` (testo), `input` (oggetto blocco), `output` (oggetto)                                                                                                                                                                                                |
| `roots:chrysopoeia`         | `name?` (testo), `input` (oggetto), `output` (oggetto)                                                                                                                                                                                                       |
| `roots:fey_crafter`         | `name?` (testo), `output` (oggetto), `xp?` (numero intero, 0 o più), `inputs` (esattamente 5 oggetti o #ore)                                                                                                                                                 |
| `roots:flower_generation`   | `name?` (testo), `flower` (stato di blocco), `allowedSoils?` (da 0 a 64 oggetti o #ore)                                                                                                                                                                      |
| `roots:life_essence`        | `entity` (id di entità vivente)                                                                                                                                                                                                                              |
| `roots:modifiers`           | `modifier?` (id del modificatore), `spell?` (nome dell'incantesimo), `disable_all?` (true o false); esattamente uno dei tre                                                                                                                                  |
| `roots:mortar`              | `name?` (testo), `output` (oggetto), `inputs` (da 1 a 5 oggetti o #ore), `red1?`, `green1?`, `blue1?`, `red2?`, `green2?`, `blue2?` (decimale, da 0 a 1), `generate?` (true o false)                                                                         |
| `roots:moss`                | `input` (oggetto blocco), `output` (oggetto blocco)                                                                                                                                                                                                          |
| `roots:pacifist`            | `name?` (testo), `entity` (id di entità)                                                                                                                                                                                                                     |
| `roots:pyre`                | `name?` (testo), `output` (oggetto), `xp?` (numero intero, 0 o più), `inputs` (esattamente 5 oggetti o #ore), `burnTime?` (numero intero, 0 o più)                                                                                                           |
| `roots:rituals`             | `ritual?` (nome del rituale), `recipe?` (esattamente 5 oggetti o #ore), `disabled?` (true o false), `properties?` (oggetto), `disable_all?` (true o false); `disable_all` vale da solo                                                                       |
| `roots:runic_shear_block`   | `name?` (testo), `state` (stato di blocco), `replacement` (stato di blocco), `output` (oggetto), `display?` (oggetto)                                                                                                                                        |
| `roots:runic_shear_entity`  | `name?` (testo), `entity` (id di entità vivente), `output` (oggetto), `cooldown?` (numero intero, 0 o più)                                                                                                                                                   |
| `roots:spells`              | `spell?` (nome dell'incantesimo), `recipe?` (da 1 a 5 oggetti o #ore), `disabled?` (true o false), `properties?` (oggetto), `sound?` (oggetto), `costs?` (oggetto), `clear_costs?` (true o false), `disable_all?` (true o false); `disable_all` vale da solo |
| `roots:summon_creature`     | `name?` (testo), `entity` (id di entità vivente), `inputs` (da 1 a 10 oggetti o #ore)                                                                                                                                                                        |
| `roots:transmutation`       | `name?` (testo), `start` (stato di blocco), `state?` (stato di blocco), `output?` (oggetto); esattamente uno tra `state` e `output`                                                                                                                          |

Ogni ponte accetta `name` come testo. Un nome senza due punti va nel namespace `roots`, quindi `grit` diventa `roots:grit`. Un nome con due punti viene usato come scritto. Senza `name`, l'adattatore scrive `roots:rdpl_<machine>_<N>`, dove N è il primo numero da 1 il cui id non è nella mappa delle ricette attiva. Un nome vuoto o non testuale viene rifiutato. I ponti `modifiers`, `life_essence`, `moss`, `rituals` e `spells` non hanno una chiave `name`.

I valori predefiniti delle chiavi facoltative sono i seguenti. `xp` è 0. `allowedSoils` è un elenco vuoto. I colori del mortaio da `red1` a `blue2` valgono 1.0. `generate` è true. `burnTime` vale 200. `cooldown` vale 0. In `sound`, `enabled` è true e `volume` è 1.0. Le altre chiavi facoltative non hanno un predefinito: quando una è assente, non cambia nulla.

Intervalli: `weight` va da 1 a 2147483647. `xp`, `burnTime` e `cooldown` vanno da 0 a 2147483647. I colori del mortaio vanno da 0 a 1. `allowedSoils` contiene da 0 a 64 oggetti. `inputs` contiene da 1 a 10 su `summon_creature`, da 1 a 5 su `mortar`, ed esattamente 5 su `fey_crafter` e `pyre`. `recipe` contiene da 1 a 5 su `spells` ed esattamente 5 su `rituals`. Un numero che non è intero viene rifiutato.

Con `generate` true e un solo input, `mortar` registra cinque ricette, da `<name>_1` a `<name>_5`, ognuna con un numero di copie dell'input pari a quel numero, e un conteggio di output pari al conteggio base moltiplicato per quel numero. Qualsiasi altro numero di input, o `generate` false, registra una sola ricetta sotto `name`. Rimuovendo il nome base si rimuovono tutte e cinque. Il nome generato considera un base occupato quando `<name>_1` esiste.

Una voce viene rifiutata, registrata e saltata quando una chiave obbligatoria manca o è del tipo sbagliato, un numero è fuori intervallo o non è intero, un oggetto, uno stato di blocco, un'entità, un modificatore, un incantesimo o un'erba è sconosciuto, un'entità non è vivente dove la tabella dice vivente, un elenco ha il numero sbagliato di voci, `disable_all` o `clear_costs` non è true o false, `generate` non è true o false, `sound` non è un oggetto, `costs` non è un oggetto o nomina un'erba sconosciuta, `modifiers` non ha esattamente una delle sue chiavi, `transmutation` ha entrambi o nessuno tra `state` e `output`, oppure un `runic_shear_block` non ha `display` e nessun oggetto corrisponde al suo stato. Roots rifiuta come aggiunta non riuscita un nome, una classe o un insieme di ingredienti duplicato di una summon creature. Una chiave sconosciuta viene registrata come avviso e ignorata.

Un id di modificatore senza due punti viene letto come `roots:<id>`. Un nome di incantesimo senza due punti viene letto come `roots:spell_<name>`, a meno che non inizi già con `spell_`. `spell` in `modifiers` disabilita ogni modificatore che l'incantesimo elenca. `disable_all` impostato a true in `modifiers` disabilita ogni modificatore registrato. In `spells`, `disable_all` impostato a true disabilita ogni incantesimo, e in `rituals` ogni rituale, che riceve anche una ricetta vuota. Impostato a false, non fa nulla. In `spells`, `clear_costs` impostato a true svuota la tabella dei costi prima che venga applicato `costs`, e `costs` associa il nome di un'erba a una quantità, con il prefisso `roots:` iniziale rimosso dal nome. `properties` è un oggetto da nome di proprietà a valore; una proprietà sconosciuta o un valore che non va bene viene registrato e saltato. I costi dei modificatori non hanno una forma JSON.

Una voce di rimozione corrisponde a ciò che ogni ponte espone. Il nome della ricetta è uno di questi su ogni ponte tranne `life_essence`, `moss`, `modifiers`, `spells` e `rituals`. `mortar` espone anche il suo nome base, cioè il nome senza `_1` fino a `_5`. `runic_shear_block`, `runic_shear_entity` e `transmutation` rimuovono tramite nome come `#<name>`. Gli altri valori esposti sono il nome della classe dell'entità e l'id dell'entità su `animal_harvest` e `pacifist`, l'id dell'entità su `life_essence` e `runic_shear_entity`, gli elenchi di ingredienti su `fey_crafter`, `pyre`, `mortar` e `summon_creature`, l'id del modificatore su `modifiers`, gli stack di input e output su `moss`, i terreni e il nome del blocco fiore su `flower_generation`, e l'oggetto di display e gli oggetti corrispondenti su `runic_shear_block`. `spells` e `rituals` non espongono né input né output, quindi una voce di rimozione non può selezionarne uno.

Ogni ricaricamento annulla le modifiche del ponte e applica di nuovo il pacchetto. `pacifist` e `summon_creature` ricostruiscono le mappe delle classi di Roots dopo ogni modifica, `moss` ricostruisce le sue mappe dei blocchi, `runic_shear_entity` svuota le ricette di entità generate da Roots, e `animal_harvest` aggiorna la cache di Roots.

### Rustic

I ponti di Rustic si caricano solo quando Rustic è installato.

```json
{
  "bridge": "rustic:alchemy",
  "add": [
    { "inputs": ["minecraft:gold_ingot"], "output": "minecraft:gold_nugget", "fluid": "water", "amount": 125, "time": 400, "advanced": false }
  ]
}
```

| Ponte                      | Chiavi                                                                                            |
| -------------------------- | ------------------------------------------------------------------------------------------------- |
| `rustic:alchemy`           | `inputs`, `output?`, `effect?`, `fluid?`, `amount?`, `time?`, `advanced?`, `modifier?`, `bottle?` |
| `rustic:brewing_barrel`    | `output`, `input`                                                                                 |
| `rustic:crushing_tub`      | `input`, `fluid`, `amount`, `byproduct?`                                                          |
| `rustic:evaporating_basin` | `fluid`, `amount`, `output`, `time?`                                                              |

`rustic:alchemy` accetta `inputs` come elenco di uno o più oggetti o nomi di minerale, con al massimo 2 voci quando `advanced` è false e al massimo 3 quando è true. È richiesto esattamente uno tra `output` e `effect`. Un oggetto `effect` contiene `id` (un id di pozione registrato), `duration` e `amplifier`, e il risultato è un elisir di Rustic con quell'effetto. Un `modifier` richiede `advanced` impostato a true, e un `modifier` o `bottle` che non è un oggetto o un nome di minerale viene rifiutato. `fluid` vale `water` di default; `amount` vale 125 di default e deve essere un numero intero da 1 in su. `time` vale 400 di default e deve essere un numero intero da 1 in su. Quanti di ogni input prende la ricetta dipende dal conteggio di quell'input, quindi `minecraft:gold_ingot 0*2` ne prende due; un nome di minerale ne prende uno. `advanced` vale false di default.

`rustic:crushing_tub` accetta `input` come un oggetto o un nome di minerale, e `fluid` è obbligatorio e non ha un valore predefinito. `amount` è obbligatorio, un numero intero da 1 in su. `byproduct` è un oggetto facoltativo. Viene aggiunta una ricetta per ogni stack che corrisponde all'input.

`rustic:evaporating_basin` accetta `fluid` (il fluido in ingresso, obbligatorio) e `amount` (obbligatorio, un numero intero da 1 in su). `output` è un oggetto. `time` è un numero intero da 1 in su e vale di default la quantità `amount` del fluido.

`rustic:brewing_barrel` viene letto tramite il ponte di classe generico, non un adattatore, quindi i suoi predefiniti e i suoi rifiuti non sono indicati qui.

### Silent's Gems

Il ponte di Silent's Gems si carica solo quando Silent's Gems è installato.

```json
{
  "bridge": "silentgems:chaos_altar",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "cost": 10, "catalyst": "minecraft:nether_star" }
  ]
}
```

| Ponte                    | Chiavi                                 |
| ------------------------ | -------------------------------------- |
| `silentgems:chaos_altar` | `output`, `cost`, `catalyst?`, `input` |

`output` è un oggetto. `cost` è obbligatorio, un numero intero da 1 in su. `catalyst` è un oggetto facoltativo. `input` è un oggetto o un nome di minerale, e viene aggiunta una ricetta per ogni stack che corrisponde. Un `input` mancante, illeggibile o vuoto viene registrato e la voce non viene aggiunta.

Una ricetta con un catalizzatore risponde anche ai selettori di rimozione `#catalyst:<id>` e `#catalyst:<id>:<meta>`, dove `<id>` è il nome di registro dell'oggetto catalizzatore e `<meta>` il suo valore di metadati.

### Tech Reborn

I ponti di Tech Reborn si caricano solo quando Tech Reborn è installato.

```json
{
  "bridge": "techreborn:alloy_smelter",
  "add": [
    { "input": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": ["minecraft:dirt"], "time": 200, "perTick": 20 }
  ]
}
```

| Ponte                                                                                                                                                                                                                                                                                      | Chiavi                                                                                                              |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------- |
| `techreborn:alloy_smelter`, `techreborn:assembling_machine`, `techreborn:centrifuge`, `techreborn:chemical_reactor`, `techreborn:compressor`, `techreborn:extractor`, `techreborn:grinder`, `techreborn:plate_bending_machine`, `techreborn:solid_canning_machine`, `techreborn:wire_mill` | `input`, `output`, `time`, `perTick` (numeri interi)                                                                |
| `techreborn:implosion_compressor`, `techreborn:vacuum_freezer`                                                                                                                                                                                                                             | `input`, `output`, `time?`, `perTick?`                                                                              |
| `techreborn:blast_furnace`                                                                                                                                                                                                                                                                 | `input`, `output`, `time?`, `perTick?`, `neededHeat?`                                                               |
| `techreborn:distillation_tower`, `techreborn:industrial_electrolyzer`                                                                                                                                                                                                                      | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                                  |
| `techreborn:industrial_grinder`, `techreborn:industrial_sawmill`                                                                                                                                                                                                                           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                                    |
| `techreborn:scrapbox`                                                                                                                                                                                                                                                                      | `output`, `time?`, `perTick?`                                                                                       |
| `techreborn:fluid_replicator`                                                                                                                                                                                                                                                              | `fluidOutput`, `matter?`, `time?`, `perTick?`                                                                       |
| `techreborn:fusion_reactor`                                                                                                                                                                                                                                                                | `input`, `output`, `start?`, `time?`, `perTick?`, `size?`                                                           |
| `techreborn:fuel_diesel_generator`, `techreborn:fuel_gas_turbine`, `techreborn:fuel_plasma_generator`, `techreborn:fuel_semi_fluid_generator`, `techreborn:fuel_thermal_generator`                                                                                                         | `fluidInput`, `energy`, `perTick` (numeri sopra zero)                                                               |
| `techreborn:rolling_machine`                                                                                                                                                                                                                                                               | `pattern` e `key`, oppure `ingredients` (una griglia di crafting), `output` (uno stack), `mirrored?` (true o false) |

Le liste `input` e `output` accettano questi conteggi. Per alloy_smelter, assembling_machine, chemical_reactor e solid_canning_machine, `input` accetta esattamente 2 voci e `output` 1. Per centrifuge, `input` accetta da 1 a 2 voci e `output` da 1 a 4. Per compressor, extractor, grinder, plate_bending_machine e wire_mill, entrambe le liste accettano 1 voce (`output` 1). Per le macchine di stile vecchio, `input` accetta da 1 a 2 voci su blast_furnace, distillation_tower, implosion_compressor e industrial_electrolyzer, e 1 voce su industrial_grinder, industrial_sawmill e vacuum_freezer; scrapbox non ha `input`. `output` accetta da 1 a 2 voci su blast_furnace e implosion_compressor, da 1 a 4 su distillation_tower, industrial_electrolyzer e industrial_grinder, da 1 a 3 su industrial_sawmill, e 1 su vacuum_freezer e scrapbox. Un elenco fuori dal suo conteggio viene rifiutato.

Gli oggetti in `input` e `output` vengono letti come testi di oggetto. Sul primo gruppo, un testo `input` può anche iniziare con `fluid:`, che rende l'input un fluido; un testo `#` è un nome di minerale con un `*count` facoltativo, e un conteggio deve essere superiore a zero. Un nome di minerale senza oggetti viene rifiutato. Un testo di fluido è un nome di fluido registrato con un `*amount` facoltativo, e un fluido sconosciuto viene rifiutato. Quando un nome di fluido semplice non si risolve, viene tentato di nuovo nel namespace `techreborn:`, su ogni chiave che accetta un testo di fluido.

`time` e `perTick` del primo gruppo sono numeri interi obbligatori da 1 in su. Sulle macchine di stile vecchio, `time` vale 0 di default e `perTick` vale 0, tranne che su blast_furnace, dove `perTick` vale 128 di default. `neededHeat` vale 0 di default. `oreDict` è un booleano e vale false di default. `fluidInput` è obbligatorio su industrial_grinder e industrial_sawmill; un testo di fluido senza `*amount` prende 1000.

`fluidOutput` su fluid_replicator è obbligatorio e accetta lo stesso testo di fluido, con 1000 come quantità quando non ne viene data una. `matter`, `time` e `perTick` valgono 0 di default e sono numeri interi da 0 in su.

Su fusion_reactor, `input` contiene esattamente 2 voci (sopra e sotto), e `output` è un oggetto. `start`, `time` e `perTick` valgono 0 di default, e `size` vale 0 di default con un intervallo da 0 a 50. Viene aggiunta una ricetta per ogni coppia di stack corrispondenti sopra e sotto.

I generatori a combustibile accettano `fluidInput` (obbligatorio, con 1000 come quantità quando non viene dato alcun `*amount`), `energy` e `perTick`. Entrambi i numeri sono obbligatori, possono essere decimali e devono essere sopra zero. Non hanno `output` né input di oggetti.

Una chiave che l'adattatore non legge viene rifiutata.

La macchina di laminazione accetta le stesse chiavi delle ricette da tavolo da crafting: `pattern` e `key` per una ricetta con forma, oppure `ingredients` per una senza forma, più `output` e `mirrored`. La ricetta non ha livelli, e `mirrored` vale false di default. Ogni ricetta viene inserita come `rdpl:rolling_<n>`, dove `n` parte dal numero di ricette già presenti nella macchina e conta in avanti oltre ogni nome in uso. Per rimuovere una ricetta di laminazione tramite nome si usa un input di rimozione `#<name>`, per esempio `#rdpl:rolling_0`. Una ricetta rimossa senza un nome ricordato viene rimessa come nuova ricetta quando il ponte viene ripristinato.

### Thaumcraft

I ponti di Thaumcraft si caricano solo quando Thaumcraft è installato.

```json
{
  "bridge": "thaumcraft:arcane_shaped",
  "add": [
    { "output": "minecraft:diamond", "pattern": ["AB", "BA"], "key": { "A": "minecraft:iron_ingot", "B": "minecraft:stick" }, "vis": 10, "crystals": { "ignis": 5 }, "research": "EXAMPLE", "name": "example_recipe" }
  ]
}
```

| Ponte                           | Chiavi                                                                                                  |
| ------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `thaumcraft:arcane_shaped`      | `output`, `pattern`, `mirrored?`, `key?`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`         |
| `thaumcraft:arcane_shapeless`   | `output`, `inputs`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                               |
| `thaumcraft:aspect`             | `tag`, `chatColor?`, `blend?`, `components?`, `image?`                                                  |
| `thaumcraft:crucible`           | `output`, `catalyst`, `aspects`, `research?`, `name?`                                                   |
| `thaumcraft:dust_trigger_block` | `research`, `block`, `output`                                                                           |
| `thaumcraft:dust_trigger_ore`   | `research`, `ore`, `output`                                                                             |
| `thaumcraft:entity_aspects`     | `entity`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:infusion`           | `output`, `instability?`, `aspects?`, `main`, `inputs`, `research?`, `name?`                            |
| `thaumcraft:loot_bag_common`    | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_rare`      | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_uncommon`  | `item`, `weight`                                                                                        |
| `thaumcraft:object_aspects`     | `object`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:research_category`  | `key`, `researchKey?`, `formula?`, `icon`, `background`, `background2?`, `location?`                    |
| `thaumcraft:scannable`          | `item?`, `block?`, `entity?`, `material?`, `enchantment?`, `potion?`, `inherited?`, `nbt?`, `research?` |
| `thaumcraft:smelting_bonus`     | `input`, `output`, `chance?`                                                                            |
| `thaumcraft:warp`               | `item`, `amount`                                                                                        |

Gli importi degli aspetti in `aspects`, `crystals` e `formula` sono oggetti da nome di aspetto a numero intero. Gli importi dei cristalli e dell'infusione valgono almeno 1. Su `entity_aspects` e `object_aspects` un importo di 0 rimuove quell'aspetto.

Sui ponti arcani, `vis` è un numero intero da zero in su e vale 0 di default. `crystals` è facoltativo. `research` vale una chiave di ricerca vuota di default. `mirrored` vale false di default su `arcane_shaped`; `arcane_shapeless` non ha una chiave `mirrored`.

`replace` è facoltativo sui ponti arcani. Un valore di `output` rimuove ogni ricetta dello stesso tipo di ponte con lo stesso oggetto in uscita, quindi shaped sostituisce solo shaped, e un valore di `name` rimuove la ricetta con il `name` dato. Ogni altro valore viene rifiutato, e `name` come valore richiede un `name` nella voce. Un `name` dato che è già registrato viene rifiutato. Un nome senza due punti va nel namespace `rdpl`. Senza nome, la ricetta è `rdpl:arcane_shaped_<namespace>_<path>` o `rdpl:arcane_shapeless_<namespace>_<path>` dell'oggetto in uscita, con `_2`, `_3` e così via aggiunti finché il nome è occupato. La rimozione corrisponde anche al nome di registro di una ricetta, scritto come `#<registry name>`.

Un testo di oggetto può portare SNBT dopo i suoi metadati, come `mod:item meta {snbt}`. Funziona nelle voci `key` e in `inputs`. Un nome di minerale (che inizia con `#`) non può portare SNBT e viene rifiutato.

Su `aspect`, `tag` è il nome dell'aspetto, in minuscolo, e non deve essere già registrato. `chatColor` è un numero intero da 0 a 16777215 (0xFFFFFF) e vale 0 di default. `blend` è un numero intero da zero in su e vale 1 di default. `components` nomina esattamente due aspetti oppure viene omesso. `image` è un percorso di risorsa. Un nuovo tipo di aspetto sopravvive a un ricaricamento.

Su `crucible`, `catalyst` è un oggetto o un nome di minerale. `aspects` è obbligatorio e deve essere un oggetto non vuoto di importi di aspetti. `research` vale vuoto di default. `name` è facoltativo. Senza nome la ricetta prende come chiave il nome visualizzato del suo output, senza namespace `rdpl`, quindi due ricette crucible con lo stesso nome di output si sovrascrivono a vicenda. Un nome già tenuto da una ricetta di un altro tipo viene rifiutato.

Sui ponti dei trigger di polvere, `research`, `block` o `ore`, e `output` sono obbligatori. `ore` accetta un nome di minerale. La rimozione legge solo l'output.

Sui ponti dei sacchetti di bottino, `item` e `weight` sono obbligatori. `weight` è un intero. Ogni sacchetto ha la propria lista, e la rimozione legge solo l'oggetto.

Su `entity_aspects`, `entity` è obbligatorio e deve essere un id di entità registrato. `strip` vale false di default; quando è true, gli aspetti esistenti dell'entità vengono cancellati prima che venga applicato `aspects`. `aspects` può essere omesso solo con `strip`, perché il file rifiuta una voce con nessuno dei due. Dare a un'entità non ancora scansionata un importo di 0 aggiunge un tag con importo 0. La rimozione accetta il nome dell'entità o il suo id di registro.

Su `object_aspects`, `object` è un oggetto o un nome di minerale che corrisponde ad almeno un oggetto, e gli aspetti si applicano a ogni oggetto corrispondente. Un oggetto che non corrisponde a nessun oggetto viene rifiutato. `strip` e `aspects` funzionano come su `entity_aspects`.

Su `infusion`, `output`, `main` e `inputs` sono obbligatori. `main` è un oggetto o un nome di minerale, e `inputs` è un elenco non vuoto di oggetti o nomi di minerale. `instability` è un numero intero che vale 0 di default; un valore negativo viene portato a 0. `aspects` è facoltativo. `research` vale vuoto di default. Un `name` dato riceve il namespace `rdpl` quando non ha due punti; senza di esso la ricetta è `rdpl:<namespace>_<path>` dell'output, con `_2` e così via finché il nome è occupato. Un nome tenuto da una ricetta di un altro tipo viene rifiutato. La rimozione può nominare l'oggetto principale o uno qualsiasi degli input elencati.

`research_category` accetta una categoria oppure una `location`. Una categoria richiede `key`, `icon` e `background`, e può avere `researchKey` (vuoto di default), `formula` (importi di aspetti) e `background2` come sovrapposizione. Una `location` è un percorso di risorsa che sta da solo, senza altre chiavi nella voce; registra una posizione di ricerca e rielabora la ricerca. Una posizione di ricerca sopravvive a un ricaricamento.

`scannable` accetta esattamente uno tra `item`, `block`, `entity`, `material`, `enchantment` o `potion`. `item` è uno stack di oggetti. `block`, `entity`, `enchantment` e `potion` sono id registrati, e `material` è un nome di materiale; un nome di materiale sconosciuto viene rifiutato. `entity` e `material` richiedono una chiave `research`. `enchantment` e `potion` rifiutano una chiave `research`, perché la loro ricerca viene dai loro nomi. `item` accetta un `research` facoltativo, e così `block`, dove uno vuoto usa il nome di registro del blocco. `inherited` e `nbt` valgono solo per `entity`; `inherited` vale false di default, e `nbt` è un oggetto da nome di tag a testo, `true` o `false`, o un numero intero. Un `true` o `false` corrisponde a un tag byte e un numero intero a un tag int, quindi i tag di altro tipo non corrispondono mai. La rimozione corrisponde a un oggetto tramite il suo stack e a un'entità tramite il suo id di registro.

Su `smelting_bonus`, `input` è un oggetto o un nome di minerale (che inizia con `#`) che ha oggetti; un elenco separato da `|` viene rifiutato. `output` è un oggetto. `chance` è un numero che vale 0.33 di default; un numero negativo diventa 0.33. La rimozione confronta `input` con l'input e `output` con l'output.

Su `warp`, `item` è uno stack di oggetti e `amount` è un numero intero da zero in su; il warp viene aggiunto a quell'oggetto e al suo meta. La rimozione corrisponde all'oggetto e al suo meta.

### Tinkers' Complement

I ponti di Tinkers' Complement si caricano solo quando Tinkers' Complement è installato.

```json
{
  "bridge": "tcomplement:high_oven_mixing",
  "add": [
    { "input": "water", "input_amount": 500, "output": "iron", "output_amount": 500, "time": 100, "oxidizer": "minecraft:coal", "oxidizer_chance": 10 }
  ]
}
```

| Ponte                           | Chiavi                                                                                                                                                                       |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tcomplement:high_oven`         | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:high_oven_fuel`    | `input`, `time?`, `rate?`                                                                                                                                                    |
| `tcomplement:high_oven_heating` | `input`, `output`, `temperature?`, `time?`                                                                                                                                   |
| `tcomplement:high_oven_mixing`  | `input`, `input_amount`, `output`, `output_amount`, `temperature?`, `time?`, `oxidizer?`, `oxidizer_chance?`, `reducer?`, `reducer_chance?`, `purifier?`, `purifier_chance?` |
| `tcomplement:melter`            | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:melter_blacklist`  | `input`                                                                                                                                                                      |

`input` su melter, high oven e blacklist è un oggetto o un nome di minerale con `#` iniziale. Un nome di minerale corrisponde a ogni oggetto che il dizionario dei minerali elenca per lui. `input` sul ponte del combustibile è lo stesso tipo di oggetto o nome di minerale.

`amount` su melter e high oven è un numero intero da 1 in su ed è obbligatorio. `output` lì è un nome di fluido.

Sul ponte di riscaldamento, `input` e `output` sono testi di fluido, cioè un nome con una quantità facoltativa. La quantità vale 1000 di default.

`temperature` è facoltativo, vale 0 di default, e viene salvato come 300. Un valore dato viene salvato come il valore più 300, quindi accetta da -299 in su. Su melter e high oven, un risultato salvato sotto 1 viene rifiutato.

`time` è facoltativo, un numero intero da 1 in su. Quando è dato, `time` decide la temperatura, calcolata dalla temperatura del fluido in uscita, e `temperature` non viene letto. Sul ponte di miscelazione la temperatura calcolata usa il più caldo tra i fluidi in input e in output. L'adattatore non applica alcun controllo sotto 1 sui ponti di riscaldamento o di miscelazione.

`time` e `rate` sul ponte del combustibile sono numeri interi da 1 in su, ognuno con 1 di default.

`input_amount` e `output_amount` sul ponte di miscelazione sono numeri interi da 1 in su e sono obbligatori. `input` e `output` lì sono nomi di fluidi.

Il ponte di miscelazione richiede almeno uno tra `oxidizer`, `reducer` o `purifier`. Ognuno accetta un oggetto o un nome di minerale. La sua chiave `_chance` è un numero intero da 0 a 100, predefinito 0.

Ogni voce rifiutata viene registrata con il motivo e saltata.

I selettori di rimozione sono `input` e `output`. Melter e high oven corrispondono ai loro oggetti in input e al nome del fluido in output. Il ponte di riscaldamento corrisponde ai suoi nomi di fluido. I ponti del combustibile e della blacklist corrispondono solo a `input`. Il ponte di miscelazione corrisponde al suo fluido in input, ai suoi oggetti additivi e al suo fluido in output.

Il ponte di miscelazione accetta anche `#oxidizer:<modid:item>[:meta]`, `#reducer:<modid:item>[:meta]` e `#purifier:<modid:item>[:meta]` in `input`. La parte `:meta` viene omessa per i metadati jolly.

Rimuovere o ripristinare una ricetta di miscelazione aggiunta da questo ponte toglie anche le sue corrispondenze additive dal pool globale degli additivi, o le rimette dentro. Una rimozione dal pacchetto di una ricetta di miscelazione base lascia il pool com'è.

### Woot

I ponti di Woot si caricano solo quando Woot è installato.

```json
{
  "bridge": "woot:anvil",
  "add": [
    { "inputs": ["minecraft:iron_ingot"], "base": "minecraft:anvil", "output": "minecraft:diamond", "preserveBase": false }
  ]
}
```

Un'impostazione globale su `woot:mob_config` non ha `name` né `tag`, e la ricetta di spawn predefinita su `woot:spawning` è contrassegnata con `default`:

```json
{ "bridge": "woot:mob_config", "add": [ { "key": "spawn_ticks", "value": 100 } ] }
```

```json
{ "bridge": "woot:spawning", "add": [ { "default": true, "items": ["minecraft:gold_ingot"], "fluids": ["water 1000"] } ] }
```

| Ponte             | Chiavi                                           |
| ----------------- | ------------------------------------------------ |
| `woot:anvil`      | `output`, `base`, `inputs`, `preserveBase?`      |
| `woot:drops`      | `name`, `tag?`, `output`, `chance`, `size`       |
| `woot:mob_config` | `name?`, `tag?`, `value`, `key`                  |
| `woot:policy`     | `list`, `value`, `tag?`                          |
| `woot:spawning`   | `default?`, `name?`, `tag?`, `items?`, `fluids?` |

`preserveBase` vale false di default. `inputs` è un elenco di uno o più oggetti o nomi di minerale; viene usato il primo stack che corrisponde di ciascuno. `base` deve avere una dimensione dello stack pari a 1. La rimozione corrisponde all'oggetto base. Gli ingredienti non si rimuovono tramite il loro input.

`name` è un nome di registro di entità ed è obbligatorio su `drops`. `tag` è facoltativo. Su `drops`, `chance` e `size` sono ciascuno un elenco di esattamente quattro numeri interi da zero in su, e qualsiasi altra forma viene rifiutata. La rimozione corrisponde al nome del mob.

Su `mob_config`, `key` è il nome di una chiave di config di Woot in qualsiasi maiuscolo o minuscolo; viene confrontata in maiuscolo e deve essere una chiave di config di Woot nota, altrimenti la voce viene rifiutata. `value` è un numero intero. Con un `name` la voce imposta il valore di quel mob, e `name` è allora obbligatorio. Senza `name` e senza `tag` imposta il valore globale della chiave. Gli input di una voce sono la sua chiave completa salvata e, quando quella chiave ha due punti, la chiave prima dell'ultimo due punti e quella dopo. Togliendo dal pacchetto un'impostazione globale e ricaricando, torna il valore di Woot stesso, oppure la chiave viene scartata se il mod non ne aveva uno. Quando due voci impostano una stessa chiave, l'originale torna solo quando entrambe sono sparite.

`list` su `policy` deve essere uno tra `entity_mod_blacklist`, `entity_blacklist`, `item_mod_blacklist`, `item_blacklist`, `entity_whitelist` o `generate_only_list`; ogni altro nome viene rifiutato, e il rifiuto elenca i sei nomi. `value` è obbligatorio. Sulle due blacklist di mod è un id di mod, su `item_blacklist` è un oggetto, e sulle liste di entità e su `generate_only_list` è un nome di entità, con `tag` facoltativo. La rimozione corrisponde al valore, e `output` nomina la lista, quindi un output limita una rimozione a una sola lista.

`items` accetta fino a 6 oggetti o nomi di minerale e `fluids` fino a 6 fluidi, e ogni elenco viene rifiutato sopra 6. Un fluido si scrive come il suo nome con una quantità facoltativa; la quantità vale 1000 di default e deve essere un numero. Un fluido sconosciuto viene rifiutato, e un testo di oggetto che non corrisponde a nessun oggetto viene rifiutato. Una ricetta per mob richiede `name`, con `tag` facoltativo. Con `default` impostato a true, `name` e `tag` vengono rifiutati, e gli oggetti e i fluidi vengono aggiunti alla ricetta di spawn predefinita di Woot. Togli quella voce e ricarica, e la ricetta predefinita torna a come era prima; Woot la fornisce vuota. La rimozione di una ricetta per mob corrisponde al nome del mob, a qualsiasi stack di oggetto della ricetta, o a uno qualsiasi dei suoi fluidi.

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
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "regex": ["^tconstruct:.*_pickaxe$"],
  "message": "Join the miners team to craft this",
  "tooltip": "Reserved for the miners team"
}
```

| Chiave                      | Obbligatorio | Valore                    | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------------------- | ------------ | ------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                  | no           | elenco di stringhe        | nessuno     | Id di mod, namespace del pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                                                                                                                                                                                                                  |
| `advancement`               | no           | `namespace:path`          | nessuno     | Il progresso di cui un giocatore ha bisogno prima che queste ricette funzionino. Un blocco richiede questo oppure una condizione di squadra o punteggio (`team`, oppure `objective` con `scoreAtLeast`); se sono impostati entrambi, servono tutti e due. Un file con nessuno dei due viene saltato e il log lo segnala                                                                                                                                                                                 |
| `names`                     | no           | elenco                    | nessuno     | I nomi delle ricette da trattenere. Un `*` finale corrisponde a ogni nome che inizia con quel testo, come `thermalfoundation:*`. Un `*` da solo corrisponde a ogni ricetta                                                                                                                                                                                                                                                                                                                              |
| `namespaces`                | no           | elenco                    | nessuno     | Ogni ricetta di questi namespace.                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `outputs`                   | no           | elenco di nomi di oggetti | nessuno     | Ogni ricetta che produce uno di questi oggetti. Un nome che inizia con `#` è un nome del dizionario dei minerali e corrisponde a ogni ricetta il cui risultato vi appartiene.                                                                                                                                                                                                                                                                                                                           |
| `inputs`                    | no           | elenco di nomi di oggetti | nessuno     | Ogni ricetta con un ingrediente in cui rientra uno di questi oggetti. Un nome che inizia con `#` è un nome del dizionario dei minerali.                                                                                                                                                                                                                                                                                                                                                                 |
| `groups`                    | no           | elenco di testi           | nessuno     | Ogni ricetta il cui testo `group` è uno di questi.                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `regex`                     | no           | elenco di testi           | nessuno     | Un'espressione regolare Java che corrisponde a una parte qualsiasi del nome della ricetta (trovata, non una corrispondenza completa; ancorala con `^` e `$`)                                                                                                                                                                                                                                                                                                                                            |
| `match`                     | no           | `any` o `all`             | `any`       | `any`: una ricetta viene bloccata quando corrisponde a una chiave qualsiasi dell'elenco. `all`: solo quando corrisponde a tutte; all'interno di una chiave basta uno dei suoi valori. Qualsiasi altro valore scrive una riga nel log e non seleziona nulla, quindi il file viene saltato                                                                                                                                                                                                                |
| `types`                     | no           | elenco                    | nessuno     | Su 1.12.2 indica i tipi: `minecraft:crafting`, `minecraft:smelting`, un id di ponte come `ie:crusher` o un glob come `ie:*`. Con `match` su `any` seleziona interi tipi; con `all` restringe le altre chiavi                                                                                                                                                                                                                                                                                            |
| `paths`                     | no           | elenco                    | nessuno     | Non disponibile su 1.12.2, che legge gli ingredienti dall'oggetto ricetta. Il log lo segnala una volta per file e la chiave viene ignorata                                                                                                                                                                                                                                                                                                                                                              |
| `team`, `notTeam`           | no           | testo o elenco            | nessuno     | La squadra dello scoreboard in cui il giocatore deve trovarsi (una qualsiasi di esse, per un elenco), o in cui non deve trovarsi. `anyTeam` (`true`) richiede che il giocatore sia in una squadra qualsiasi, e `tag` richiede tutti i tag dello scoreboard indicati, impostati con `/tag`, così che una fase di `RdplApi` possa aprire il blocco                                                                                                                                                        |
| `scoreOf`                   | no           | `player` o `team`         | `player`    | Di chi legge la riga `objective`: quella del giocatore, oppure la riga della squadra del giocatore, che è dove i file di punteggio scrivono i totali di squadra                                                                                                                                                                                                                                                                                                                                         |
| `anyTeam`, `tag`            | no           | booleano, elenco          | nessuno     | Vedi la riga di `team`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `objective`, `scoreAtLeast` | no           | testo, intero             | nessuno     | Il punteggio del giocatore nell'obiettivo deve essere almeno questo. Servono entrambi                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `dietAtLeast`               | no           | intero, 1 o più           | nessuno     | Le pietanze ricordate dal giocatore contengono almeno questo numero di cibi diversi, oppure, con `dietCount` `lifetime`, ogni cibo che il giocatore abbia mai mangiato. Richiede un file di varietà dei cibi, altrimenti non viene mai soddisfatto                                                                                                                                                                                                                                                      |
| `dietCount`                 | no           | `memory`, `lifetime`      | `memory`    | Cosa conta `dietAtLeast`: le pietanze ricordate, oppure ogni cibo diverso che il giocatore abbia mai mangiato                                                                                                                                                                                                                                                                                                                                                                                           |
| `data`                      | no           | oggetto o elenco          | nessuno     | Controlli dei dati sincronizzati che il giocatore deve soddisfare, scritti come il `data` di un cancello di spawn. Ogni controllo deve valere. Uno qualsiasi tra `data`, `worn` e `gate` conta anche come condizione per un blocco senza `advancement`                                                                                                                                                                                                                                                  |
| `worn`                      | no           | nome dell'oggetto         | nessuno     | Un oggetto che il giocatore deve indossare in uno slot di armatura, o in uno slot di Baubles quando Baubles è installato                                                                                                                                                                                                                                                                                                                                                                                |
| `gate`                      | no           | id del cancello           | nessuno     | Un [cancello](03-blocks-and-items-1.md#porte-botole-e-cancelli) che il giocatore deve aver sbloccato. Un cancello che nessuno definisce non si apre mai                                                                                                                                                                                                                                                                                                                                                 |
| `message`                   | no           | testo o `card:<id>`       | nessuno     | Mostrato sopra la barra rapida al giocatore la cui creazione questo blocco impedisce. `card:<id>` mostra invece quella scheda. Al massimo una volta ogni 2 secondi per giocatore e file. Un blocco senza `message` impedisce in silenzio, come prima                                                                                                                                                                                                                                                    |
| `tooltip`                   | no           | testo                     | nessuno     | Una riga aggiunta al tooltip di un oggetto che questo file seleziona tramite `outputs`, mentre la squadra del giocatore o un punteggio che il client conosce fa fallire il blocco. I blocchi che selezionano per `names`, `namespaces`, `regex`, `inputs` o `groups` non mostrano alcun tooltip, perché un tooltip conosce l'oggetto, non la ricetta. Con `match` impostato su `all`, un blocco che elenca `outputs` con un'altra chiave non ne mostra nessuno, ma la creazione resta comunque bloccata |

Un giocatore senza il progresso vede vuoto lo slot del risultato per una ricetta corrispondente, in un banco da lavoro, nella griglia 2x2 dell'inventario e quando il ricettario riempie la griglia; chi ha il progresso crea come al solito. Fornaci, incudini e crafter automatici non vengono trattenuti. Più file si sommano, e una ricetta che corrisponde a due file richiede entrambi i progressi. Un file che non seleziona alcuna ricetta viene saltato, e il log lo segnala. Un file che nomina un progresso che nessun pack definisce blocca tutti, e il log lo segnala all'avvio del server e dopo un refield. JEI nasconde le ricette di crafting che un blocco impedisce al giocatore che non può crearle, e le mostra di nuovo quando il blocco si apre; il server comunica a un client con mod quali ricette sono bloccate, mentre a un client vanilla non viene comunicato nulla. Un file con `message` dice anche al giocatore il motivo.

## Regole di creazione

*crafting, bottino e scambi*

`<namespace>/craft_rules/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Cambia ciò che producono le ricette di crafting con nome, ciò che lasciano nella griglia e chi può crearle, per giocatore.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": [
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal" },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1 }
  ],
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

| Chiave            | Obbligatorio | Valore                                  | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------- | ------------ | --------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`        | no           | elenco di stringhe                      | nessuno     | Id di mod, namespace del pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `recipes`         | sì           | oggetto                                 | nessuno     | Le ricette di crafting che la regola copre, con le stesse chiavi e `match` di [Eliminazioni di ricette](#eliminazioni-di-ricette). Un file che non seleziona ricette viene saltato, e il log lo segnala                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `when`            | no           | oggetto                                 | nessuno     | Ciò che il crafter deve soddisfare, tutte le chiavi elencate: le stesse condizioni del giocatore di [Blocchi delle ricette](#blocchi-delle-ricette) (`tag`, `objective` con `scoreAtLeast`, `gate` e le altre), più `advancement` e `dimensions` (un nome come `minecraft:the_nether`, oppure un elenco, basta uno)                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `includeScripted` | no           | booleano                                | `false`     | `true`: questo file raggiunge anche le ricette che gli script aggiungono tardi. `false`: le lascia stare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `result`          | no           | oggetto                                 | nessuno     | Modifiche al risultato: `count` (da 1 in su, mai oltre il limite della pila), `copy` (un elenco di `damage`, `enchantments`, `name`, `nbt`) con `from` (l'ingrediente da cui provengono: `armor`, `tool`, `weapon`, `book`, un oggetto o un nome del dizionario dei minerali con `#`, come per il trasferimento), e `set` (NBT in forma testuale unito al risultato)                                                                                                                                                                                                                                                                                                                                                                                                           |
| `remainders`      | no           | oggetto                                 | nessuno     | Ciò che un ingrediente lascia nella griglia: ogni chiave è un nome di oggetto o un nome del dizionario dei minerali con `#`, ogni valore è l'oggetto che resta, oppure un elenco di voci con un `ingredient`, un oggetto `returns` e facoltativi `slot`, `mode`, `amount`, `damage` e `nbt`, come descrive la tabella dopo le regole. `slot` è l'indice della griglia che parte da 0, riga per riga, cioè l'indice di slot dell'inventario di crafting: da 0 a 8 nel tavolo da crafting e da 0 a 3 nella griglia 2x2 dell'inventario, quindi lo slot 5 lì non esiste. La voce si applica allora solo a quello slot. Senza `slot` si applica a ogni slot. Uno slot fuori dalla griglia in cui si crafta registra una riga con la regola e lo slot, e quella voce viene ignorata |
| `ingredients`     | no           | elenco di oggetti                       | nessuno     | Ciò che la griglia deve contenere perché la ricetta corrisponda. Ogni voce richiede almeno uno stack corrispondente e devono valere tutte. Altrimenti la ricetta non corrisponde per nessuno, automazione compresa, e non compare alcun testo `deny`. Le chiavi delle voci sono nella tabella dopo le regole                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `hideInViewer`    | no           | booleano                                | `false`     | `true`: le ricette coperte da questo file sono nascoste in JEI e HEI a un giocatore per cui `when` fallisce, e tornano appena è soddisfatto. `false`: restano in elenco. Uno `script` in `when` non può essere valutato prima di una creazione, quindi non nasconde nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `hide`            | no           | booleano                                | `false`     | `true`: lo stesso, e sono nascosti anche gli oggetti prodotti da quelle ricette, in JEI, HEI e nelle schede creative. `false`: gli oggetti restano in elenco                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `tooltip`         | no           | testo                                   | nessuno     | Una riga aggiunta al tooltip di un oggetto che questo file seleziona tramite `outputs`, mentre il giocatore è fuori da `dimensions` o non soddisfa la squadra o un punteggio che il client conosce. Le altre chiavi di `when` non mostrano alcuna riga                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `deny`            | no           | testo                                   | nessuno     | Mostrato sopra la barra rapida a un giocatore per cui `when` fallisce, al massimo una volta ogni 2 secondi per giocatore e file. `card:<id>` mostra invece quella carta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `script`          | no           | testo                                   | nessuno     | Testo di script in linea al posto di `scriptFile`, mai entrambi. Viene eseguito e restituisce allo stesso modo di `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `args`            | no           | oggetto                                 | nessuno     | I valori che lo script legge come `args`. Un valore che non è un oggetto viene registrato nel log e ignorato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `include`         | no           | `scripts/<nome>.js` o un elenco di essi | nessuno     | File di script che girano per primi, nello stesso ambito dello script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `scriptFile`      | no           | `scripts/<nome>.js`                     | nessuno     | Uno script eseguito per un giocatore che soddisfa `when`. Vede `rdpl`, `player`, `result` (una copia della pila del risultato) e `inputs` (le pile della griglia, un array di copie). Restituire una pila di oggetti la rende il risultato, restituire `"cancel"` lascia vuoto lo slot del risultato, e qualsiasi altro valore mantiene il risultato e registra un errore                                                                                                                                                                                                                                                                                                                                                                                                      |

Una regola può contenere uno script da sola accanto a `recipes`, senza altre chiavi. Un `when` accetta le stesse chiavi di script, e uno script di regola di creazione che restituisce `"cancel"` rifiuta la creazione. L'intero contratto degli script è in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

Un giocatore per cui `when` fallisce vede vuoto lo slot del risultato per una ricetta corrispondente, in un banco da lavoro e nella griglia 2x2 dell'inventario, e `deny` viene mostrato; chi soddisfa `when` crea come al solito. La ricetta viene intercettata, quindi un clic normale e uno con shift danno lo stesso risultato, e un client vanilla lo vede dall'aggiornamento dello slot. Una ricetta che nessuna regola seleziona resta invariata. Quando più regole selezionano una ricetta si applicano in ordine di file, e la prima il cui `when` fallisce interrompe il controllo. Il crafting tramite la griglia di un'altra mod, JEI o l'automazione ottiene il risultato e i resti modificati, ma nessun `when`, `deny` o script. Anche un banco da lavoro di una mod che non usa l'aggiornamento della griglia vanilla salta `when`, `deny` e lo script, quindi chiunque può creare la ricetta. Le regole vengono lette mentre il gioco costruisce le ricette all'avvio, una regola modificata si applica con `/rdplserver reload` alle ricette che avevano una regola al caricamento del gioco. Una ricetta che non ne aveva bisogna dell'opzione di configurazione `reload.recipes` o di un riavvio, e `config` `recipes.swaps` impostato su `false` disattiva la cartella. Il log riassume: `Gave N crafting recipe(s) a craft rule`.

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

| Chiave       | Obbligatorio        | Valore                                                   | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                       |
| ------------ | ------------------- | -------------------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sì                  | nome dell'oggetto o nome `#` del dizionario dei minerali | nessuno     | L'ingrediente a cui si applica la voce                                                                                                                                                                                                                                                        |
| `returns`    | in modalità `fixed` | nome dell'oggetto, `self` o `none`                       | nessuno     | Cosa resta nella griglia: un oggetto, `self` per riusare l'ingrediente, o `none` per nulla                                                                                                                                                                                                    |
| `slot`       | no                  | int, 0 o più                                             | nessuno     | Lo slot della griglia, come nella riga `remainders` della tabella delle regole. Senza di esso, ogni slot                                                                                                                                                                                      |
| `mode`       | no                  | `fixed`, `reuse`, `damage`, `none` o `destroy`           | `fixed`     | `fixed` lascia `returns` com'è. `reuse` riporta indietro l'ingrediente. `damage` lo riporta indietro con `damage` tolto dalla sua durabilità, e l'oggetto si rompe oltre l'ultimo uso. `none` e `destroy` non lasciano nulla. Una modalità sconosciuta registra un errore e vale come `fixed` |
| `amount`     | no                  | int, 1 o più                                             | `1`         | Quanti restano                                                                                                                                                                                                                                                                                |
| `damage`     | no                  | int, 0 o più                                             | `1`         | Quanta durabilità consuma ogni crafting, per la modalità `damage`                                                                                                                                                                                                                             |
| `nbt`        | no                  | testo SNBT                                               | nessuno     | Unito a ciò che resta                                                                                                                                                                                                                                                                         |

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

| Chiave       | Obbligatorio | Valore                                                        | Predefinito | Cosa fa                                                                                             |
| ------------ | ------------ | ------------------------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------- |
| `ingredient` | sì           | nome dell'oggetto, nome `#` del dizionario dei minerali o `*` | nessuno     | L'oggetto che lo slot della griglia deve contenere, `*` per qualunque oggetto                       |
| `slot`       | no           | int, 0 o più                                                  | nessuno     | Lo slot della griglia, come in `remainders`                                                         |
| `damaged`    | no           | booleano                                                      | `false`     | `true`: conta solo un oggetto danneggiato                                                           |
| `anyDamage`  | no           | booleano                                                      | `false`     | `true`: il danno dell'oggetto non conta                                                             |
| `tag`        | no           | testo SNBT                                                    | nessuno     | NBT che l'oggetto deve contenere                                                                    |
| `contains`   | no           | nome del fluido                                               | nessuno     | Un fluido che l'oggetto deve contenere                                                              |
| `count`      | no           | int, 0 o più                                                  | `0`         | La dimensione minima dello stack che conta                                                          |
| `consume`    | no           | int, 1 o più                                                  | `1`         | Quanti vengono consumati dal crafting                                                               |
| `nbtMatch`   | no           | `subset` o `exact`                                            | `subset`    | Come `tag` viene confrontato con l'NBT dell'oggetto, come sottoinsieme o come corrispondenza esatta |

## Generatori

*crafting, bottino e scambi*

`<namespace>/for_each/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Un generatore scrive file del pack a partire da un modello, una volta per ogni oggetto, blocco, entità, valore o ricetta che corrisponde, così una famiglia di lingotti richiede un file invece di una dozzina. Il primo esempio crea un oggetto polvere, la sua ricetta e il suo modello per due lingotti. Il secondo crea una ricetta da ogni ricetta che il selettore trova.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "assets/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": { "meta": 0 } }
    },
    "assets/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}", "data": 0 }],
      "result": { "item": "mypack:{ingot.path}_dust", "data": 0 }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "item/generated",
      "textures": { "layer0": "{ingot.id}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_block"] }, "as": "r" },
  "files": {
    "assets/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}", "data": 0 },
        { "item": "{r.result.id}", "data": 0 }
      ],
      "result": { "item": "minecraft:diamond", "data": 0 }
    }
  }
}
```

Un generatore può costruire i suoi file con uno script invece che con un modello. Lo script viene eseguito una volta per corrispondenza e lo legge come `match`, con le chiavi usate dai segnaposto, quindi `{ingot.name}` equivale a `match.name`. Restituisce i percorsi e il loro JSON, e `args` e `include` funzionano come in ogni definizione. Un generatore che usa solo uno script scrive solo cartelle di asset, e `files` può essere omesso:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Chiave                                   | Obbligatorio       | Valore                                  | Predefinito | Cosa fa                                                                                                                                                                                                                |
| ---------------------------------------- | ------------------ | --------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | no                 | elenco di testi                         | nessuno     | Id di mod, namespace del pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                 |
| `for_each`                               | sì                 | oggetto                                 | nessuno     | Su cosa iterare, con esattamente uno tra `items`, `blocks`, `entities`, `values` o `recipes`, e `as`, il prefisso dei segnaposto                                                                                       |
| `for_each.items`, `.blocks`, `.entities` | no                 | elenco di testi                         | nessuno     | Gli id da far corrispondere. Ogni voce è un id, una forma `id@meta`, un'espressione regolare, `namespace:*` o `#nomeDizionario` per un nome del dizionario dei minerali                                                |
| `for_each.values`                        | no                 | elenco di oggetti                       | nessuno     | Una corrispondenza per oggetto. `{as.<chiave>}` legge quella chiave dell'oggetto, con i punti per le chiavi annidate                                                                                                   |
| `for_each.recipes`                       | no                 | selettore di ricette                    | nessuno     | Seleziona le ricette con le stesse chiavi di [Eliminazioni di ricette](#eliminazioni-di-ricette) e [Blocchi delle ricette](#blocchi-delle-ricette). Un selettore non seleziona mai una ricetta creata da un generatore |
| `for_each.as`                            | sì                 | testo                                   | nessuno     | Il prefisso dei segnaposto, `ingot` in `{ingot.id}`                                                                                                                                                                    |
| `files`                                  | no, con uno script | oggetto                                 | nessuno     | Ogni chiave è un percorso completo del pack, `assets/<namespace>/<cartella>/<nome>.json`, e ogni valore è il modello JSON scritto lì                                                                                   |
| `script`                                 | no                 | testo                                   | nessuno     | Testo di script in linea al posto di `scriptFile`, mai entrambi. Restituisce un oggetto che associa ogni percorso di output al suo JSON, come nell'esempio sopra                                                       |
| `args`                                   | no                 | oggetto                                 | nessuno     | I valori che lo script legge come `args`. Un valore che non è un oggetto viene registrato nel log e ignorato                                                                                                           |
| `include`                                | no                 | `scripts/<nome>.js` o un elenco di essi | nessuno     | File di script che girano per primi, nello stesso ambito dello script                                                                                                                                                  |
| `scriptFile`                             | no                 | percorso                                | nessuno     | Un file di script, eseguito allo stesso modo di `script`, al suo posto, mai entrambi. Restituisce un oggetto che associa ogni percorso di output al suo JSON, come nell'esempio sopra                                  |

I segnaposto vengono riempiti in ogni valore di testo e in ogni chiave di oggetto, quindi funzionano nei percorsi dei file e nei nomi dentro un modello.

| Segnaposto                                                     | Disponibile per          | Cosa contiene                                                                                                                                                      |
| -------------------------------------------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `{as.id}`                                                      | oggetti, blocchi, entità | L'id completo, `minecraft:iron_ingot`                                                                                                                              |
| `{as.namespace}`, `{as.path}`                                  | oggetti, blocchi, entità | Le due metà dell'id                                                                                                                                                |
| `{as.name}`                                                    | oggetti, blocchi, entità | La parte nome dell'id                                                                                                                                              |
| `{as.meta}`                                                    | oggetti, blocchi         | Il meta di una voce `id@meta`                                                                                                                                      |
| `{as.<chiave>}`                                                | valori                   | Quella chiave dell'oggetto, con i punti per le chiavi annidate                                                                                                     |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | ricette                  | Il nome della ricetta, il suo id, le due metà dell'id e il suo gruppo. Qui `r` sta per il tuo `as`                                                                 |
| `{r.result.id}`, `{r.result.meta}`, `{r.result.count}`         | ricette                  | Il risultato della ricetta                                                                                                                                         |
| `{r.ingredient}`, `{r.ingredients.N}`                          | ricette                  | Il primo ingrediente, e l'ingrediente numero `N`. Un ingrediente appare come `ns:oggetto@meta`, o `#nomeDizionario` per un ingrediente del dizionario dei minerali |

Un segnaposto sconosciuto salta quella corrispondenza con un errore nel log che lo nomina; le altre corrispondenze vengono scritte lo stesso. Una ricetta il cui ingrediente è un insieme di oggetti non correlati lascia fuori quel campo, quindi un modello che lo usa salta quella ricetta.

I generatori vengono eseguiti in quattro passate, in quest'ordine:

| Passata  | Cosa esegue                                                                                                                                    |
| -------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| registry | Generatori che corrispondono per id, espressione regolare o `values`. È l'unica passata che può scrivere file di `items/` o `blocks/`          |
| tags     | Generatori con un selettore `#`. Vedono il dizionario dei minerali così com'è all'evento delle ricette, con i file `oredict/` del pack inclusi |
| recipes  | Generatori con `for_each.recipes`                                                                                                              |
| assets   | Generatori i cui file sono tutti modelli, texture, blockstate, lang o suoni. Vengono eseguiti solo sul client                                  |

Un generatore di tags o recipes che scrive file di `items/` o `blocks/` viene rifiutato per intero. Su 1.12.2 un'espressione regolare o `namespace:*` in un generatore che crea oggetti o blocchi vede solo id vanilla, perché le definizioni degli oggetti vengono caricate prima che gli altri mod registrino i propri, quindi nomina gli id di un altro mod in un elenco. Un generatore di soli asset vede gli id di ogni mod.

I file di ricetta su 1.12.2 possono essere solo crafting (`minecraft:crafting_shaped`, `minecraft:crafting_shapeless`, `forge:ore_shaped` o `forge:ore_shapeless`) oppure un file `furnace/`. Ogni altro tipo viene segnalato nel log come da portare tramite un bridge e saltato.

I file generati si comportano come normali file del pack per eliminazioni, scambi, blocchi e il resto. Un file che il pack fornisce a mano con lo stesso percorso vince, e il log lo dice. `/rdplserver dump generated` scrive ogni file generato in `rdpl_generated/` nella cartella del server, il modo più rapido per controllare un modello.

Un percorso di script che il passaggio non può scrivere, perché non sta sotto `assets/<namespace>/<cartella>/<nome>.json` o perché la sua cartella non viene letta in quel passaggio, viene registrato nel log e salta solo quel percorso; gli altri percorsi vengono scritti comunque.

`/rdplserver reload` esegue di nuovo i generatori. Una modifica all'output in `items/`, `blocks/`, `recipes/`, `furnace/` o `oredict/` richiede un riavvio, e la riga di log `Generators reload: <n> file(s) differ from startup, restart needed` dice quanti file. Gli altri dati e gli asset si ricaricano al volo. Due righe in `logs/rdpl.log` mostrano cosa è stato eseguito: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` e `Generators <file id>: for_each.recipes matched <n>`.

## Descrizioni comando

*oggetti, blocchi e incantesimi*

`<namespace>/tooltips/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Ogni riga è una chiave di lingua se i file di lingua caricati la contengono, altrimenti testo semplice. Le righe di un oggetto vengono aggiunte per ultime, in grigio; quelle di un incantesimo stanno subito sotto il suo nome, su un libro incantato come su un oggetto incantato. `content.tooltips` nella configurazione disattiva la cartella.

```json
{
  "items": [
    { "item": "mypack:ruby:1", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } },
    { "item": "mypack:ruby_ring", "lines": ["Hums while you wear the crown."], "when": { "worn": "mypack:crown", "holds": "minecraft:diamond", "advancement": "mypack:quest/ring" } },
    { "item": "#gemRuby", "lines": ["A cut ruby of any mod."] },
    { "item": "minecraft:potion", "potion": "minecraft:healing", "lines": ["Smells of copper and honey."] },
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" }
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

| Chiave        | Obbligatorio                         | Valore                   | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------- | ------------------------------------ | ------------------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | sì, a meno che `food` non sia `true` | nome dell'oggetto        | nessuno     | L'oggetto, o l'oggetto di un blocco. `:meta` dopo il nome sceglie una variante, `:*` le sceglie tutte, `#name` corrisponde a ogni oggetto di quel nome del dizionario dei minerali e `*` corrisponde a ogni oggetto. Solo una voce in `items` lo accetta, e una voce più precisa non nasconde mai una più generale: ogni voce che corrisponde aggiunge le sue righe                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `food`        | no                                   | booleano                 | `false`     | `true`: la voce corrisponde a ogni oggetto alimentare, e `item` può allora essere omesso. `false`: solo `item` sceglie gli oggetti                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `potion`      | no                                   | nome del tipo di pozione | nessuno     | Solo una voce di `items`: le righe compaiono solo su una pila di questo tipo di pozione, come `minecraft:strong_healing` o `minecraft:water`, così una bottiglia di pozione, una pozione da lancio o una pozione persistente può avere righe per tipo. Se omesso, la voce corrisponde a qualsiasi cosa corrisponda al suo `item`. Un nome che non è un tipo di pozione salta la voce e lo registra nel log                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `enchantment` | sì                                   | nome dell'incantesimo    | nessuno     | L'incantesimo che riceve le righe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `lines`       | sì                                   | elenco di testi          | nessuno     | Chiavi di lingua o testo semplice, in ordine. Una voce di `items` con `clear` o `regex` può ometterlo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `shift`       | no                                   | booleano                 | `false`     | `true`: le righe si vedono solo mentre il giocatore tiene premuto Shift, così un oggetto può portare un breve suggerimento e il resto a richiesta. `false`: si vedono sempre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `position`    | no                                   | intero, 0 o più          | nessuno     | Dove vanno le righe. `0` le mette subito sotto il nome dell'oggetto, o subito sotto il nome dell'incantesimo per una voce di incantesimo; `1` le mette una riga più in basso. Un numero oltre la fine del tooltip le aggiunge in fondo. Omesso, le righe di oggetto vanno per ultime e quelle di incantesimo subito dopo il nome. Un numero negativo viene registrato nel log e la voce saltata                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `replace`     | no                                   | booleano                 | `false`     | `true`: la prima riga della voce prende il posto della riga già presente in `position`, e le eventuali righe successive si aggiungono dopo di essa. `false`: le righe si aggiungono senza togliere nulla. Richiede `position`: senza, il log lo dice e le righe si aggiungono in fondo. Nulla viene sostituito quando `position` è oltre la fine del tooltip                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `when`        | no                                   | oggetto                  | nessuno     | Mostra le righe solo finché i controlli valgono. `tag`: tag di stage, come in [Blocchi delle ricette](#blocchi-delle-ricette). `data`: un controllo o un elenco, come in [Dati sincronizzati](05-creatures-and-hazards-1.md#dati-sincronizzati). `worn`: un oggetto che il giocatore che guarda indossa in uno slot di armatura o, con Baubles, in uno slot di bauble. `holds`: un oggetto in una delle due mani, e anche un solo nome di oggetto funziona. `advancement`: un id di progresso che il giocatore ha completato. Anche `biomes`, `dimension`, le chiavi dell'orologio, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` e `dietAtLeast`. Ogni chiave indicata deve valere, e un oggetto `worn` o `holds` accetta `:meta` e `:*` come `item`. Ogni altra chiave viene registrata nel log e la voce viene saltata |
| `clear`       | no                                   | booleano                 | `false`     | Solo una voce di `items`. `true`: prima viene tolta ogni riga del tooltip tranne il nome dell'oggetto, poi si aggiungono le righe della voce come al solito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `regex`       | no                                   | testo                    | nessuno     | Solo una voce di `items`. Un'espressione regolare (sintassi Java). Vengono tolte tutte le righe in cui trova una corrispondenza, mai il nome dell'oggetto. Con `replace` impostato a `true` le righe della voce prendono il posto della prima riga corrispondente, e non si aggiunge nulla se nessuna riga corrisponde. `position` non serve con `regex`. Un pattern non valido viene registrato nel log con il file, l'oggetto e il pattern, e la chiave viene ignorata                                                                                                                                                                                                                                                                                                                                                                       |

**Condizioni che il client non può verificare.** Un `when` che contiene `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` con `scoreAtLeast`, `luckAtLeast` o `luckAtMost` non è verificabile sul client, quindi quella voce viene saltata con un errore.

**Cancellazione e corrispondenza.** `lines` può essere omesso da una voce di `items` che ha `clear` o `regex`. Le righe esistenti vengono confrontate senza i codici di formattazione, quindi `regex` vede `Attack Damage`, mai `§9+7 Attack Damage`, e il pattern può corrispondere in un punto qualsiasi della riga. Una voce con `clear` o `regex` viene eseguita dopo che ogni altro gestore sul client è stato eseguito con priorità normale o superiore, quindi rimuove anche le righe che altre mod aggiungono in quel modo, e le righe del pack stesso: le righe di peso, dieta, blocco, affisso e incastonatura, e le righe delle altre voci per lo stesso oggetto. Le righe proprie della voce vengono aggiunte dopo la rimozione. Le altre voci mantengono il loro posto di prima. Una mod che aggiunge le sue righe con la priorità più bassa può essere eseguita dopo questa, e le sue righe restano. `clear` e `regex` funzionano solo su un client che ha il pack, e non con `vanillaClients` attivo.

**Valori dall'oggetto.** Una riga può mostrare un valore memorizzato nell'oggetto guardato. `{nbt:path}` viene sostituito dal valore trovato a quel percorso nel tag dell'oggetto, e `{item:path}` fa lo stesso su 1.12.2. Il percorso si scrive come nomi separati da punti, e una parte che è un numero intero sceglie quel posto di un elenco, contando da 0. Funziona nelle chiavi di lingua come nel testo semplice.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Un numero si mostra come intero quando non ha parte decimale, e un valore testo si mostra senza i suoi codici colore. Ciò che non c'è, un posto oltre la fine di un elenco, o una parte che contiene più valori invece di un numero o un testo, non mostra nulla. Un `{nbt:}` senza percorso, e una `{nbt:` aperta che non viene mai chiusa con `}`, restano nella riga come scritti, e quello vuoto viene registrato nel log.

Una riga può mostrare un valore sincronizzato con `{data:name|fallback}`. Il client legge i valori sincronizzati che il server gli ha inviato, quindi un client senza il mod, o un server con `vanillaClients` attivo, non mostra mai una voce con `when` e mostra il fallback in una riga. I controlli `worn`, `holds` e `advancement` leggono ciò che il client del giocatore conosce, quindi richiedono anche il pack sul client, e un `advancement` appare una volta che il server ha comunicato al client che il progresso è completato.

## Varchi di lingua

*voci di lingua che dipendono da una condizione*

`<namespace>/langgates/<name>/gate.json`

Un varco di lingua è un insieme di voci di lingua che un pack carica solo finché valgono i suoi `requires`, così un pack può portare nomi alternativi dietro un'opzione del pack, un mod installato o un file. Le voci stanno in `<namespace>/langgates/<name>/<lang>.lang`, scritte come i file di `lang/` ma con le sole voci che cambiano, e `gate.json`, nella stessa cartella, dice quando si applicano. Il nome della cartella lo scegli tu.

Poniamo che un pack abbia l'opzione `stupidNames` e voglia che `Block A` si chiami `Stupid Block!` finché è `true`:

    mypack/langgates/stupid_names/gate.json
    mypack/langgates/stupid_names/en_us.lang

```json
{
  "requires": ["config:stupidNames"]
}
```

e `en_us.lang`, in quella cartella, contiene la voce cambiata:

    tile.mypack:block_a.name=Stupid Block!

| Chiave     | Obbligatorio | Valore          | Predefinito       | Cosa fa                                                                                                                                                        |
| ---------- | ------------ | --------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no           | elenco di testi | si applica sempre | Ogni voce deve valere perché il varco si applichi. Le stesse voci di qualsiasi definizione: un id di mod o uno spazio dei nomi di un pack, `config:` e `file:` |

- Il nome del file è il codice della lingua, quindi `de_de.lang` cambia solo il tedesco. Una cartella con file di lingua ma senza `gate.json` viene ignorata, con un avviso. Una chiave di `gate.json` diversa da `requires` genera un avviso, e il log elenca le porte ancora chiuse all'avvio.
- Finché il varco vale, le sue voci vengono posate sopra il `lang/<lang>.lang` dello stesso spazio dei nomi, e una voce del varco batte la stessa chiave di quel file. Un varco per una lingua di cui il pack non ha un file aggiunge le voci di quella lingua finché vale. Quando non vale, il file di base viene letto così com'è.
- Ogni voce del `requires` di un varco deve valere. Per un «oppure» scrivi due cartelle.
- I varchi si applicano nell'ordine dei pack, poi per nome della cartella, e il successivo vince una chiave. Un varco modifica il file di base qualunque pack lo contenga, ma un file di lingua in un pack che sovrascrive batte comunque un varco in un pack normale, vedi [Resource pack: chi vince](01-getting-started.md#resource-pack-chi-vince).
- Le chiavi di vanilla o di un altro mod vanno in un varco sotto quello spazio dei nomi, per esempio `minecraft/langgates/<name>/en_us.lang`. Sta sopra il file del mod stesso, quindi cambia anche i nomi del mod.
- Un id di mod in `requires` è qui una dipendenza obbligatoria, come ovunque. Per un testo che deve comparire solo quando qualcosa è installato, usa invece una voce `file:` o uno spazio dei nomi di un pack.
- I file di lingua vengono letti quando si caricano le risorse, quindi un varco che dipende da un mod o da un file si decide in quel momento, e F3+T lo rilegge. Con un'opzione `config:`, premere Fatto nella schermata delle opzioni del pack ricarica subito i file di lingua, senza l'avviso di riavvio.
- La lingua viene letta solo sul client, quindi un server dedicato ignora la cartella. Un `<lang>.json` in un pack scritto per 1.20.1, 1.21.1 o 26.x viene riportato a `.lang` come i file di `lang/`; un pack scritto per 1.12.2 usa solo `.lang`.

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
  "icon": { "x": 0, "y": 0 },
  "iconTexture": "mypack:textures/gui/effects.png",
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40 },
  "breakSpeed": 0.8,
  "attributes": [
    { "attribute": "generic.movementSpeed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

| Chiave          | Obbligatorio | Valore                     | Predefinito                                                       | Cosa fa                                                                                                                     |
| --------------- | ------------ | -------------------------- | ----------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `name`          | no           | chiave di traduzione       | `effect.<namespace>.<name>`                                       | Ciò che vede il giocatore                                                                                                   |
| `color`         | no           | colore esadecimale         | `FFFFFF`                                                          | Colore delle particelle                                                                                                     |
| `badEffect`     | no           | booleano                   | `false`                                                           | `true`: conta come dannoso, quindi un occhio di ragno fermentato lo inverte. `false`: non conta come dannoso                |
| `beneficial`    | no           | booleano                   | `false`                                                           | `true`: mostrato come effetto positivo. `false`: non lo è                                                                   |
| `instant`       | no           | booleano                   | `false`                                                           | `true`: si applica una volta sola invece che nel tempo. `false`: si applica nel tempo                                       |
| `effectiveness` | no           | decimale                   | `0.5`                                                             | Accettato e memorizzato, ma non fa nulla: vanilla non lo legge mai                                                          |
| `icon`          | no           | oggetto JSON con `x` e `y` | `0`, `0`                                                          | Dove si trova l'icona nella tavola                                                                                          |
| `iconTexture`   | no           | percorso della texture     | l'icona di RDPL, o la tavola di vanilla quando `icon` è impostato | La tua icona di 18 per 18                                                                                                   |
| `attributes`    | no           | elenco di oggetti JSON     | nessuno                                                           | `attribute`, `uuid`, `amount` (`0.0`), `operation` (`0`)                                                                    |
| `tickDamage`    | no           | oggetto                    | nessuno                                                           | Danneggia l'entità a un ritmo fisso finché dura l'effetto. Vedi [Comportamento delle pozioni](#comportamento-delle-pozioni) |
| `breakSpeed`    | no           | decimale, da 0 a 16        | `1.0`                                                             | Moltiplicatore della velocità di scavo per livello                                                                          |
| `jump`          | no           | decimale, da 0 a 16        | `1.0`                                                             | Moltiplicatore della forza del salto per livello                                                                            |
| `blocksSprint`  | no           | booleano                   | `false`                                                           | `true`: un giocatore con l'effetto non può correre                                                                          |
| `noAI`          | no           | booleano                   | `false`                                                           | `true`: un mob con l'effetto ha l'IA spenta finché l'effetto non finisce                                                    |

### Comportamento delle pozioni

```json
{
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40, "halvesPerAmplifier": true,
                  "damageType": "magic", "fireImmuneMultiplier": 2.0, "ignoresHurtTime": false },
  "breakSpeed": 0.8,
  "jump": 0.75,
  "blocksSprint": true,
  "noAI": true
}
```

Queste chiavi danno all'effetto di un pack un comportamento proprio; un effetto senza di esse funziona come prima.

`tickDamage` danneggia l'entità ogni `every` tick, contati sul tempo che resta all'effetto, come fanno Veleno e Wither. Ogni colpo vale `amount` più `perAmplifier` per ogni livello sopra il primo, moltiplicato per `fireImmuneMultiplier` su un'entità che il fuoco non può danneggiare (blaze, cubi di magma, zombi piglin). Con `halvesPerAmplifier`, ogni livello sopra il primo dimezza `every`, come fa il Veleno che accelera. Una creatura appena colpita ignora i colpi più piccoli per mezzo secondo, quindi un `every` sotto 10 perde colpi a meno che `ignoresHurtTime` non sia `true`. A differenza del Veleno, questo danno può uccidere. Un tipo di danno da fuoco (`lava`, `in_fire`, `on_fire`, `hot_floor`) non danneggia mai un'entità che il fuoco non può ferire, quindi `fireImmuneMultiplier` richiede un altro tipo. Each hit is `amount` plus `perAmplifier` for every level above the first, multiplied by `fireImmuneMultiplier` on an entity that fire cannot hurt (blazes, magma cubes, zombie pigmen). With `halvesPerAmplifier`, each level above the first halves `every`, as Poison speeds up. A creature that was just hurt ignores smaller hits for half a second, so an `every` under 10 loses hits unless `ignoresHurtTime` is `true`. Unlike Poison, this damage can kill. A fire damage type (`lava`, `in_fire`, `on_fire`, `hot_floor`) never hurts an entity fire cannot hurt, so `fireImmuneMultiplier` needs another type.

`breakSpeed` e `jump` si moltiplicano una volta per livello: `0.8` al livello II è 0.8 × 0.8 = 0.64. `jump` scala l'intero salto, incluso Salto Potenziato, per giocatori e mob. Più effetti di questo tipo si moltiplicano tra loro. `blocksSprint` ferma la corsa di un giocatore a ogni tick, come fa un carico pesante con `sprint` disattivato.

`noAI` spegne l'IA di un mob, come fa il tag `NoAI`, per tutta la durata dell'effetto; i giocatori non sono colpiti. Quando l'effetto scade o viene rimosso, l'IA torna, a meno che un altro effetto `noAI` sia ancora sul mob. Un mob che già aveva `NoAI` lo mantiene. Mentre è bloccato, il mob porta il tag dello scoreboard `rdpl_potion_noai`, che RDPL usa per sapere cosa ha cambiato; non dare tu quel tag.

I salti e la corsa del giocatore vengono calcolati sul computer del giocatore, quindi queste chiavi richiedono RDPL sul client, come già fanno gli effetti del pack.

| Chiave                            | Obbligatorio | Valore                       | Predefinito | Cosa fa                                                                                                                                                                                             |
| --------------------------------- | ------------ | ---------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tickDamage.amount`               | no           | decimale, da 0 a 1000        | `1.0`       | Danno di ogni colpo al livello I                                                                                                                                                                    |
| `tickDamage.perAmplifier`         | no           | decimale, da 0 a 1000        | `0.0`       | Danno aggiunto per ogni livello sopra il I                                                                                                                                                          |
| `tickDamage.every`                | no           | intero di tick, da 1 a 72000 | `20`        | Tick tra un colpo e l'altro                                                                                                                                                                         |
| `tickDamage.halvesPerAmplifier`   | no           | booleano                     | `false`     | `true`: ogni livello sopra il I dimezza `every`; a 0 colpisce a ogni tick                                                                                                                           |
| `tickDamage.damageType`           | no           | nome del danno               | `magic`     | `magic`, `wither`, `generic`, `lava`, `in_fire`, `on_fire`, `hot_floor`, `drown`, `fireworks`, oppure qualsiasi altro nome per un danno proprio (il suo messaggio di morte è `death.attack.<name>`) |
| `tickDamage.fireImmuneMultiplier` | no           | decimale, da 0 a 100         | `1.0`       | Moltiplicatore del danno sulle entità che il fuoco non può danneggiare                                                                                                                              |
| `tickDamage.ignoresHurtTime`      | no           | booleano                     | `false`     | `true`: ogni colpo arriva per intero, anche subito dopo un altro                                                                                                                                    |
| `breakSpeed`                      | no           | decimale, da 0 a 16          | `1.0`       | Moltiplicatore della velocità di scavo per livello; `0` ferma lo scavo                                                                                                                              |
| `jump`                            | no           | decimale, da 0 a 16          | `1.0`       | Moltiplicatore della forza del salto per livello; `0` impedisce di saltare                                                                                                                          |
| `blocksSprint`                    | no           | booleano                     | `false`     | `true`: un giocatore con l'effetto non può correre                                                                                                                                                  |
| `noAI`                            | no           | booleano                     | `false`     | `true`: un mob con l'effetto sta fermo con l'IA spenta                                                                                                                                              |

Un numero fuori dal suo intervallo viene registrato nel log e si usa il valore predefinito.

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

| Chiave     | Obbligatorio | Valore                 | Predefinito            | Cosa fa                                     |
| ---------- | ------------ | ---------------------- | ---------------------- | ------------------------------------------- |
| `baseName` | no           | stringa                | il namespace e il nome | Il nome da cui viene costruita la bottiglia |
| `effects`  | sì           | elenco di oggetti JSON |                        | Vedi sotto                                  |

Ogni effetto accetta `potion` (obbligatorio), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) e `showParticles` (`true`).

### Preparazione delle pozioni

*pozioni, tipi di pozione e preparazione*

`<namespace>/brewing/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" },
    { "from": "minecraft:awkward", "ingredient": "#gemRuby", "to": "minecraft:strong_healing" },
    { "from": "minecraft:awkward", "ingredient": "minecraft:ghast_tear", "to": "minecraft:regeneration", "remove": true }
  ]
}
```

Ogni voce è `input`, `ingredient` e `output`, che trasforma un oggetto in un altro, oppure `from`, `ingredient` e `to`, che trasforma un tipo di pozione in un altro. `ingredient` è obbligatorio in entrambi i casi.

| Chiave       | Significato                                                                                                                                                                             |
| ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | L'oggetto messo negli slot della bottiglia, con `output`                                                                                                                                |
| `output`     | L'oggetto che esce, con `input`                                                                                                                                                         |
| `from`       | Il tipo di pozione inserito, con `to`                                                                                                                                                   |
| `to`         | Il tipo di pozione che esce, con `from`                                                                                                                                                 |
| `ingredient` | L'oggetto che va nello slot superiore. `#name` accetta qualsiasi oggetto di quella voce del dizionario dei minerali                                                                     |
| `requires`   | Mod o pacchetti che devono essere presenti, così una singola ricetta viene saltata senza che salti l'intero file                                                                        |
| `remove`     | `true` rimuove la ricetta descritta da `from`, `ingredient` e `to`, oppure da `input`, `ingredient` e `output`, invece di aggiungerne una, miscele vanilla incluse. Predefinito `false` |

I file di preparazione vengono letti ogni volta che `content.brewing` è attivo, con o senza `content.potions` e con client vanilla ammessi. Una ricetta il cui input, ingrediente o output è un oggetto disattivato viene saltata. Dopo `/rdpl reload`, le ricette aggiunte da un pacchetto vengono tolte e aggiunte di nuovo dai file così come sono ora, e quelle che ha rimosso tornano per prime. Una rimozione raggiunge solo miscele e ricette del tipo di pozione o della forma di oggetto che nomina, quindi una bottiglia modificata con `splash` o `lingering` non è una ricetta di preparazione che può rimuovere.

## Incantesimi

*crafting, bottino e scambi*

`<namespace>/enchantments/*.json`

Il percorso del file è il nome di registro dell'incantesimo, quindi `mypack/enchantments/venom_edge.json` registra `mypack:venom_edge`. Si applica agli oggetti della sua `category` e a ogni oggetto indicato in `items`; il tavolo degli incantesimi lo offre, il bottino lo porta e gli abitanti lo scambiano come qualsiasi altro.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "incompatible": ["mypack:solar_edge"],
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 }, "when": "night" },
    { "type": "attract_items", "radius": 6, "amount": { "base": 0.004, "perLevel": 0.002 } }
  ],
  "requires": ["mypack"]
}
```

| Chiave         | Obbligatorio | Valore                                                                                                                                     | Predefinito                                       | Cosa fa                                                                                                                                                |
| -------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`         | no           | chiave di traduzione                                                                                                                       | `enchantment.<namespace>.<name>`                  | Ciò che vede il giocatore                                                                                                                              |
| `maxLevel`     | no           | numero intero da 1 a 255                                                                                                                   | `1`                                               | Il livello massimo. Un valore fuori intervallo viene limitato, con una riga di errore                                                                  |
| `rarity`       | no           | `common`, `uncommon`, `rare`, `very_rare`                                                                                                  | `common`                                          | Quanto spesso lo scelgono il tavolo degli incantesimi e il bottino: peso 10, 5, 2 o 1                                                                  |
| `slots`        | no           | elenco di `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn`                                                                   | `["mainhand"]`                                    | Dove l'oggetto va tenuto o indossato perché l'incantesimo conti. `worn` è uno slot di Baubles                                                          |
| `category`     | no           | `all`, `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | nessuna                                           | I tipi di oggetto che lo accettano. `weapon` sono le spade e `digger` sono asce, picconi e pale. `all` sono tutti gli oggetti                          |
| `items`        | no           | elenco di id di oggetti, o nomi del dizionario dei minerali con `#`                                                                        | nessuno                                           | Altri oggetti che lo accettano anche, oppure gli unici se manca `category`. `#ingotGold` indica ogni oggetto con quel nome del dizionario dei minerali |
| `treasure`     | no           | booleano                                                                                                                                   | `false`                                           | `true`: si trova solo nel bottino o negli scambi, il tavolo degli incantesimi non lo offre mai. `false`: il tavolo degli incantesimi può offrirlo      |
| `minCost`      | no           | oggetto JSON con `base` e `perLevel`                                                                                                       | `11` e `10`                                       | La potenza di incantamento che serve al livello                                                                                                        |
| `maxCost`      | no           | oggetto JSON con `base` e `perLevel`                                                                                                       | il `base` di `minCost` più 5, e il suo `perLevel` | La massima potenza di incantamento a cui il livello compare ancora                                                                                     |
| `effects`      | no           | elenco di oggetti JSON                                                                                                                     | nessuno                                           | Cosa fa l'incantesimo, vedi sotto                                                                                                                      |
| `incompatible` | no           | elenco di id di incantesimi                                                                                                                | nessuno                                           | Incantesimi che non possono stare sullo stesso oggetto di questo, al tavolo da incantesimi, all'incudine e con `/enchant`. Basta indicarlo da un lato  |
| `requires`     | no           | elenco di id di mod                                                                                                                        | nessuno                                           | Salta il file quando manca uno di quei mod                                                                                                             |

Un file senza `category` e senza `items` viene saltato con una riga di errore nel log, come uno senza uno slot utilizzabile. Un id in `items` che nessun mod installato fornisce non causa problemi. I costi seguono `base + perLevel * (level - 1)`.

Ogni voce di `effects` ha un `type`:

| Tipo            | Chiavi                                  | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                     |
| --------------- | --------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`    | `from`, `amount`, `mode`                | Conta come punti di protezione sull'armatura indossata, come gli incantesimi di protezione di vanilla. `from` elenca `all`, `fire`, `fall`, `explosion` e `projectile` (se manca vale `all`, che salta il danno che ignora la protezione). Con `mode` `fraction` l'importo è una quota del danno tolto (0,01 è l'uno per cento), sommata sui pezzi indossati e limitata a 1, invece dei punti di protezione |
| `damage`        | `mob`, `amount`                         | Danno extra con l'arma, contro i mob `any` (predefinito), `undead`, `arthropod` o `illager`                                                                                                                                                                                                                                                                                                                 |
| `attract_items` | `radius`, `amount`                      | Attira gli oggetti caduti verso chi li tiene o li indossa a ogni tick. `radius` è in blocchi (`4`, da 0,5 a 32), `amount` è quanto forte spinge ogni tick, in blocchi per tick al quadrato (la gravità è 0,04). Gli oggetti che non si possono ancora raccogliere restano fermi                                                                                                                             |
| `apply_effect`  | `on`, `potion`, `duration`, `amplifier` | Dà un effetto di pozione. `on` è `attack` (lo riceve il mob colpito, predefinito) oppure `hurt` (lo riceve l'attaccante quando chi lo porta viene colpito). `potion` è obbligatorio, `duration` è in tick (`100`) e `amplifier` va da 0 a 255 (`0`)                                                                                                                                                         |

Uno slot `worn` agisce su un oggetto in uno slot di Baubles, quando chi lo indossa colpisce o viene colpito: `protection` abbassa il danno subito da chi lo indossa (i punti di tutti gli incantesimi indossati sommati arrivano al massimo a 20, ciascuno vale il 4 per cento, come in vanilla), `damage` si aggiunge al danno inflitto in mischia, e `apply_effect` dà la sua pozione su `attack` o `hurt`. Senza Baubles non fa nulla. Un anello indossato che protegge dal fuoco e si indossa su qualsiasi oggetto:

```json
{
  "name": "enchantment.mypack.ember_ward",
  "maxLevel": 2,
  "slots": ["worn"],
  "category": "all",
  "items": ["#ingotGold"],
  "effects": [
    { "type": "protection", "from": ["fire"], "amount": { "base": 4, "perLevel": 2 } }
  ]
}
```

`amount` e `duration` usano la stessa coppia `base` e `perLevel` dei costi, e `protection` arrotonda entrambi per difetto a punti interi, a meno che `mode` non sia `fraction`. Un effetto `protection` su uno slot che non è di armatura, e un `apply_effect` che nomina una pozione sconosciuta, vengono saltati con una riga di errore.

Ogni effetto accetta anche `when`: `always` (il predefinito), `day` (tempo di mondo da 0 a 12000) o `night` (da 13000 a 23000), letto dall'orologio del mondo in cui si trova chi tiene o indossa. Il giorno è quello di 24000 tick del mondo stesso, non la durata personalizzata del giorno di un pacchetto. Un effetto `damage` con `when` è pensato per gli attacchi dei giocatori: un mob che impugna l'oggetto può ottenerlo o no. `mode` è letto solo da `protection`, `radius` solo da `attract_items`, e un valore fuori dagli elenchi viene registrato e si usa il predefinito.

Il registro degli incantesimi viene salvato con il mondo, come le pozioni personalizzate. Rimuovere il pack fa passare il server per la richiesta di Forge sulle voci mancanti, che chiede una conferma e prima crea un backup del mondo; un server dedicato la aspetta, a meno che non parta con `-Dfml.queryResult=confirm`. L'id resta riservato perché nessun altro incantesimo lo prenda, gli oggetti lo conservano nel loro tag, vanilla lo ignora finché il pack manca, e con il pack rimesso torna.

Un file per [oggetti legati all'anima](#oggetti-legati-allanima) può anche indicare un incantesimo, così ogni pila che lo porta resta con il giocatore dopo la morte.

## Lavori all'incudine

*crafting, bottino e scambi*

`<namespace>/anvils/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Ogni file è un lavoro.

Metti l'oggetto indicato nello slot sinistro di un'incudine e il suo oggetto `with` in quello destro, e l'incudine restituisce l'oggetto di sinistra con gli incantesimi elencati, oppure il suo `result`, per i livelli indicati; ne viene consumato uno per tipo a meno che un conteggio non ne richieda di più, e il resto di ciascuna pila rimane nell'incudine. Prelevarlo può anche far ottenere un progresso, e l'oggetto può restare inutilizzabile finché quel progresso non è ottenuto: una spada che si può brandire solo dopo essere stata lavorata.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "result": { "item": "minecraft:diamond_sword", "count": 1 },
  "advancement": "mypack:sword_rite",
  "grants": "mypack:sword_rite",
  "locks": true
}
```

Qualsiasi nome del dizionario dei minerali o `*` funziona anche per gli oggetti di sinistra e destra, quindi questo accetta qualsiasi asse e qualsiasi bastoncino, e blocca le cesoie finché il lavoro non viene ritirato dall'incudine:

```json
{
  "item": "#plankWood",
  "with": "#stickWood",
  "levels": 1,
  "enchantments": { "minecraft:unbreaking": 1 },
  "grants": "mypack:plank_rite",
  "locks": true
}
```

| Chiave                                                                      | Obbligatorio | Valore                                          | Predefinito           | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| --------------------------------------------------------------------------- | ------------ | ----------------------------------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                                                      | sì           | nome dell'oggetto, oppure `{ "item", "count" }` |                       | Ciò che va nello slot sinistro, e quanti ne richiede un lavoro, uno per impostazione predefinita; il resto della pila resta per il lavoro successivo. `{ "item": "minecraft:coal", "count": 8 }` con un `result` di diamante significa otto carboni per un diamante. Metadati come `minecraft:dye:4`. Può essere anche `#oreName` per qualsiasi oggetto registrato con quel nome del dizionario dei minerali, oppure `*` per qualsiasi oggetto |
| `with`                                                                      | sì           | nome dell'oggetto, oppure `{ "item", "count" }` |                       | Ciò che va nello slot destro, e quanti ne vengono consumati, uno per impostazione predefinita: `{ "item": "minecraft:coal", "count": 10 }` richiede una pila di almeno dieci e ne prende dieci. Un'incudine non risponde mai per un oggetto singolo, quindi ogni lavoro è una coppia. Accetta le stesse forme `#oreName`, `*` e metadati di `item`                                                                                             |
| `result`                                                                    | no           | nome dell'oggetto, oppure `{ "item", "count" }` | l'oggetto di sinistra | Ciò che esce al posto dell'oggetto di sinistra, e quanti, uno per impostazione predefinita, mantenendo i tag dell'oggetto di sinistra, così un piccone di ferro infrangibile e dieci carboni possono tornare come un piccone di diamante infrangibile. Gli incantesimi vanno su qualunque dei due esca                                                                                                                                         |
| `levels`                                                                    | no           | intero                                          | `1`                   | I livelli di esperienza che il lavoro costa, almeno 1                                                                                                                                                                                                                                                                                                                                                                                          |
| `enchantments`                                                              | no           | oggetto JSON da nome dell'incantesimo a livello | nessuno               | Con cosa torna l'oggetto. Un livello che ha già a quell'altezza o più viene lasciato com'è, e se non c'è nulla da alzare l'incudine non offre nulla, a meno che `grants` sia impostato                                                                                                                                                                                                                                                         |
| `grants`                                                                    | no           | `namespace:path`                                | nessuno               | Un progresso ottenuto quando il lavoro viene prelevato. Distribuiscilo sotto `advancements/` con un criterio `impossible`, così nient'altro lo ottiene                                                                                                                                                                                                                                                                                         |
| `locks`                                                                     | no           | booleano                                        | `false`               | `true`: finché il giocatore non ha `grants`, l'oggetto non può essere brandito contro nulla, usato, usato su un blocco o su un'entità, né impiegato per scavare; gli viene detto cosa aspetta quando gli arriva in mano. Metterlo nell'incudine è comunque permesso, ed è così che lo si sblocca. `false`: niente è bloccato                                                                                                                   |
| `advancement`                                                               | no           | `namespace:path`                                | nessuno               | Un progresso che il giocatore deve avere prima che il lavoro venga proposto, quindi senza di esso lo slot del risultato resta vuoto. A differenza di `grants`, che il lavoro concede, questo è un requisito del lavoro                                                                                                                                                                                                                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no           | come le chiavi `needs` di un oggetto            | nessuno               | Le chiavi di stato, uguali a `needs` di un oggetto: il lavoro viene proposto solo a un giocatore che le soddisfa                                                                                                                                                                                                                                                                                                                               |
| `requires`                                                                  | no           | elenco di stringhe                              | nessuno               | Id di mod, namespace di pacchetti o opzioni `config:` che devono essere tutti presenti, altrimenti il file viene saltato                                                                                                                                                                                                                                                                                                                       |

Il lavoro all'incudine di un mob ignora `advancement` e le chiavi di stato, dato che un mob non ha progressi né stato di squadra.

Le riparazioni e le combinazioni proprie dell'incudine restano intatte: questo risponde solo quando a sinistra c'è un oggetto indicato e a destra il suo `with`.

Anche un mob con `collectsExperience` spende qui i suoi livelli. Finché tiene `item` nella mano principale e `with` nella mano secondaria e ha `levels` da pagare, cammina verso un'incudine entro 16 blocchi e la usa una volta arrivato entro 3 blocchi: i livelli vengono sottratti ai suoi come a un giocatore, `with` viene consumato, l'incudine si usura come sotto un giocatore, e il lavoro finisce nella sua mano principale. Quando passa sopra un oggetto lasciato a terra che un lavoro all'incudine indica sotto `with`, lo raccoglie nella mano secondaria. `grants` e `locks` riguardano solo i giocatori, quindi un mob non ottiene nulla da `grants` e nessun blocco lo trattiene.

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

Un file che contiene `match` cambia il modo in cui l'incudine ripara e combina l'oggetto che nomina. Una chiave assente mantiene il modo vanilla, quindi un file con solo `match` funziona esattamente come vanilla. La rinomina non viene mai toccata: il suo livello e il costo dei lavori precedenti che gli oggetti si portano dietro si sommano sempre a qualunque costo fissato qui. JEI elenca ogni lavoro all'incudine della cartella `anvils` in una categoria Anvil Work, con l'input sinistro, l'input destro, il risultato e il costo in livelli.

```json
{
  "match": "minecraft:iron_sword",
  "advancement": "mypack:sword_rite",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Chiave                                                                      | Obbligatorio | Valore                                                                   | Predefinito                                      | Cosa fa                                                                                                                                                                                   |
| --------------------------------------------------------------------------- | ------------ | ------------------------------------------------------------------------ | ------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`                                                                     | sì           | nome dell'oggetto, `#` e un nome del dizionario dei minerali, oppure `*` |                                                  | L'oggetto nello slot sinistro a cui si applica la regola. Un nome di oggetto vince su un nome del dizionario e questo su `*`; tra due dello stesso tipo vince il file caricato per ultimo |
| `advancement`                                                               | no           | `namespace:path`                                                         |                                                  | Un progresso che il giocatore deve avere prima che la regola si applichi. Se non soddisfatto, l'incudine risponde come vanilla                                                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no           | come le chiavi `needs` di un oggetto                                     |                                                  | Le chiavi di stato, uguali a `needs` di un oggetto. Se non soddisfatte, l'incudine risponde come vanilla                                                                                  |
| `repairWith`                                                                | no           | nome dell'oggetto, `#` e un nome del dizionario dei minerali, oppure `*` | il materiale di riparazione proprio dell'oggetto | Cosa lo ripara dallo slot destro                                                                                                                                                          |
| `repairPerUnit`                                                             | no           | numero sopra 0 fino a 1                                                  | `0.25`                                           | La quota della durabilità piena che ogni oggetto di riparazione restituisce                                                                                                               |
| `repairCost`                                                                | no           | intero da 1 a 32767, oppure `{ "multiplier": n }`                        | vanilla                                          | I livelli che costa una riparazione. Un numero sostituisce il prezzo vanilla, e un moltiplicatore sopra 0 fino a 100 lo scala, arrotondato e almeno 1                                     |
| `combineCost`                                                               | no           | come `repairCost`                                                        | vanilla                                          | Lo stesso per unire due di quegli oggetti                                                                                                                                                 |
| `bookCost`                                                                  | no           | come `repairCost`                                                        | vanilla                                          | Lo stesso per un libro incantato nello slot destro                                                                                                                                        |
| `penalty`                                                                   | no           | `"vanilla"`, `"none"` oppure `{ "factor": n }`                           | `"vanilla"`                                      | Come cresce il costo dei lavori precedenti a ogni uso. Vanilla lo raddoppia e aggiunge uno, `none` lo lascia dov'è, e un fattore da 0 a 16 lo moltiplica e aggiunge uno                   |
| `repair`                                                                    | no           | booleano                                                                 | `true`                                           | `true`: l'incudine lo ripara. `false`: l'incudine non lo ripara                                                                                                                           |
| `combine`                                                                   | no           | booleano                                                                 | `true`                                           | `true`: l'incudine unisce due di quegli oggetti. `false`: l'incudine non unisce due di quegli oggetti; i libri incantati si applicano comunque                                            |
| `requires`                                                                  | no           | elenco di stringhe                                                       | nessuno                                          | Id di mod, namespace di pacchetti o opzioni `config:` che devono essere tutti presenti, altrimenti il file viene saltato                                                                  |

## Affissi e castoni

*crafting, bottino e scambi*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

I nomi dei file li scegli tu, vengono lette solo le cartelle e più file si sommano. Un file di affissi nomina un oggetto e i bonus che può tirare, e un file di gemme nomina un oggetto che entra in un castone.

Un oggetto corrispondente viene tirato una volta sola, la prima volta che un giocatore lo tiene, e conserva ciò che ha tirato. Con Baubles installato, anche un oggetto in uno slot di Baubles viene tirato, e un affisso o una gemma con `"slot": "worn"` modifica l'attributo di chi lo indossa finché l'oggetto resta in uno slot di Baubles; il bonus viene tolto quando viene rimosso. Non conta mai altrove. Le gemme entrano nei suoi castoni a un'incudine per i livelli della gemma. L'oggetto non deve impilarsi. Un pacchetto rimosso lascia sulla pila i valori tirati.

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

| Chiave    | Obbligatorio | Valore                         | Predefinito | Cosa fa                                                                                           |
| --------- | ------------ | ------------------------------ | ----------- | ------------------------------------------------------------------------------------------------- |
| `item`    | sì           | nome dell'oggetto, o `id:meta` |             | L'oggetto che tira. Non deve impilarsi: un oggetto impilabile è un errore e il file viene saltato |
| `rolls`   | no           | `{ "min", "max" }`             | `1`         | Quanti affissi diversi tira                                                                       |
| `sockets` | no           | `{ "min", "max" }`             | `0`         | Quanti castoni per gemme tira                                                                     |
| `affixes` | sì           | elenco di oggetti              |             | Cosa può tirare, ogni voce come sotto. Una voce con un attributo sconosciuto viene saltata        |

Un anello che tira un bonus indossato:

```json
{
  "item": "mypack:lucky_ring",
  "rolls": { "min": 1, "max": 1 },
  "affixes": [
    { "name": "Hardy", "attribute": "generic.maxHealth", "min": 2.0, "max": 4.0, "operation": 0, "slot": "worn" }
  ]
}
```

Una gemma con lo stesso `slot` funziona allo stesso modo attraverso un castone. L'oggetto non deve impilarsi.

Ogni voce di `affixes` accetta:

| Chiave      | Obbligatorio | Valore                                                                 | Predefinito | Cosa fa                                                                                                                     |
| ----------- | ------------ | ---------------------------------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------- |
| `name`      | no           | testo, o una chiave di lingua                                          | nessuno     | La riga che il suggerimento dell'oggetto mostra per lui                                                                     |
| `attribute` | sì           | nome dell'attributo                                                    |             | Cosa cambia, come `generic.attackDamage` o `generic.maxHealth`                                                              |
| `min`       | no           | numero                                                                 | `0`         | Il minimo che aggiunge                                                                                                      |
| `max`       | no           | numero                                                                 | `min`       | Il massimo che aggiunge. Valori uguali danno un bonus esatto, altrimenti si tira tra i due                                  |
| `operation` | no           | `0`, `1` o `2`                                                         | `0`         | `0` somma all'attributo, `1` moltiplica la sua base, `2` moltiplica il totale                                               |
| `slot`      | no           | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` o `any` | `any`       | Lo slot in cui deve trovarsi l'oggetto perché il bonus conti. `worn` conta solo mentre l'oggetto sta in uno slot di Baubles |
| `weight`    | no           | intero                                                                 | `1`         | Quanto è probabile rispetto agli altri. Gli affissi di un oggetto sono diversi tra loro, scelti in base al peso             |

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

| Chiave      | Obbligatorio | Valore                                                                 | Predefinito         | Cosa fa                                                                                                                                                             |
| ----------- | ------------ | ---------------------------------------------------------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`      | sì           | nome dell'oggetto, o `id:meta`                                         |                     | La gemma, che va nello slot destro dell'incudine                                                                                                                    |
| `name`      | no           | testo, o una chiave di lingua                                          | il nome della gemma | Cosa mostra il suggerimento quando la gemma sta in un castone. Se omesso, il suggerimento mostra il nome visualizzato dell'oggetto gemma nella lingua del giocatore |
| `attribute` | sì           | nome dell'attributo                                                    |                     | Cosa cambia la gemma                                                                                                                                                |
| `amount`    | no           | numero                                                                 | `0`                 | Cosa aggiunge                                                                                                                                                       |
| `operation` | no           | `0`, `1` o `2`                                                         | `0`                 | Come per un affisso                                                                                                                                                 |
| `slot`      | no           | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` o `any` | `any`               | Come per un affisso, `worn` incluso                                                                                                                                 |
| `levels`    | no           | intero                                                                 | `1`                 | I livelli di esperienza che costa incastonare la gemma, almeno 1 e sempre sotto la soglia di troppo costoso dell'incudine                                           |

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

| Chiave        | Obbligatorio | Valore                | Predefinito | Cosa fa                                                                                                                           |
| ------------- | ------------ | --------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment` | sì           | nome dell'incantesimo |             | L'incantesimo a cui si riferisce il file                                                                                          |
| `off`         | no           | booleano              | `false`     | `true`: il tavolo non lo offre mai; bottino, scambi e incudini possono ancora farlo. `false`: il tavolo lo offre come di consueto |
| `weight`      | no           | intero, 1 o più       | il suo      | Quanto spesso esce rispetto agli altri; in vanilla va da 1 per i più rari a 10                                                    |
| `minLevel`    | no           | intero, 1 o più       | il suo      | Il livello più basso che il tavolo offre                                                                                          |
| `maxLevel`    | no           | intero, 1 o più       | il suo      | Il livello più alto che il tavolo offre, che può superare il massimo proprio dell'incantesimo                                     |
| `requires`    | no           | elenco di stringhe    | nessuno     | Id di mod, namespace di pacchetti o opzioni `config:` che devono essere tutti presenti, altrimenti il file viene saltato          |

### Ogni oggetto

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Chiave           | Obbligatorio | Valore                                                                   | Predefinito                   | Cosa fa                                                                                                                                                                 |
| ---------------- | ------------ | ------------------------------------------------------------------------ | ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | sì           | nome dell'oggetto, `#` e un nome del dizionario dei minerali, oppure `*` |                               | L'oggetto sul tavolo. Un nome di oggetto vince su un nome del dizionario e questo su `*`; tra due dello stesso tipo vince il file caricato per ultimo                   |
| `enchantable`    | no           | booleano                                                                 | vanilla                       | `true` fa accettare al tavolo un oggetto che vanilla rifiuta, e `false` ne rifiuta uno che accetterebbe                                                                 |
| `enchantability` | no           | intero, 1 o più                                                          | quella dell'oggetto           | Quanto bene accetta gli incantesimi: più è alta, più le estrazioni sono forti e numerose. In vanilla va da 1 a 25; gli strumenti di diamante hanno 10 e quelli d'oro 22 |
| `enchantments`   | no           | elenco di nomi di incantesimi                                            | ciò che si adatta all'oggetto | Gli unici incantesimi che il tavolo può estrarre per lui, che altrimenti gli si adattino o no                                                                           |
| `requires`       | no           | elenco di stringhe                                                       | nessuno                       | Id di mod, namespace di pacchetti o opzioni `config:` che devono essere tutti presenti, altrimenti il file viene saltato                                                |

Un oggetto reso incantabile che non ha un'incantabilità propria ha bisogno anche di `enchantability`, altrimenti per lui non esce mai nulla.

### L'intero tavolo

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "advancement": "mypack:enchanter_rite",
  "keepLapis": true
}
```

| Chiave                                                                      | Obbligatorio | Valore                               | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------------------------------------------------------------------- | ------------ | ------------------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels`                                                             | no           | elenco di 3 interi, ciascuno 1 o più | estratto    | Il livello che ogni slot, dall'alto in basso, chiede al posto di quello estratto; anche i suoi incantesimi vengono estratti a quel livello                                                                                                                                                                                                                                              |
| `enchantCosts`                                                              | no           | elenco di 3 interi, ciascuno 0 o più | `[1, 2, 3]` | I livelli che ogni slot toglie una volta scelto                                                                                                                                                                                                                                                                                                                                         |
| `lapisCosts`                                                                | no           | elenco di 3 interi, ciascuno 1 o più | `[1, 2, 3]` | I lapislazzuli che ogni slot toglie una volta scelto, che devono trovarsi nel tavolo                                                                                                                                                                                                                                                                                                    |
| `shelfCap`                                                                  | no           | intero, 0 o più                      | `15`        | Quante librerie contano al massimo                                                                                                                                                                                                                                                                                                                                                      |
| `shelfPower`                                                                | no           | numero da 0 a 16                     | `1`         | Quanto conta ogni libreria, arrotondato sul totale                                                                                                                                                                                                                                                                                                                                      |
| `keepLapis`                                                                 | no           | booleano                             | `false`     | `true` fa sì che i lapislazzuli messi nel tavolo restino lì quando lo schermo si chiude, vengano mostrati al giocatore successivo che lo apre e cadano quando il tavolo viene rotto. Un secondo giocatore che apre il tavolo mentre un altro lo ha aperto trova lo slot vuoto. `false`: il tavolo non lo tiene, quindi i lapislazzuli tornano al giocatore quando lo schermo si chiude. |
| `advancement`                                                               | no           | `namespace:path`                     | nessuno     | Un progresso che il giocatore deve avere per usare affatto il tavolo. Se non soddisfatto, il clic per incantare non fa nulla                                                                                                                                                                                                                                                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no           | come le chiavi `needs` di un oggetto | nessuno     | Le chiavi di stato, uguali a `needs` di un oggetto. Se non soddisfatte, il clic per incantare non fa nulla                                                                                                                                                                                                                                                                              |
| `requires`                                                                  | no           | elenco di stringhe                   | nessuno     | Id di mod, namespace di pacchetti o opzioni `config:` che devono essere tutti presenti, altrimenti il file viene saltato                                                                                                                                                                                                                                                                |

Con Quark's Matrix Enchanting attivo, il tavolo di Quark conserva i suoi lapislazzuli e `keepLapis` non viene considerato.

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

| Chiave                | Obbligatoria | Valore                   | Predefinito | Cosa fa                                                                                                                                                                                                                                                                           |
| --------------------- | ------------ | ------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | no           | booleano                 | `true`      | `true`: dormire in un letto sposta il punto di spawn. `false`: dormire in un letto non sposta più un punto di spawn che il giocatore ha già; la schermata del letto riceve invece un pulsante Imposta spawn. Un giocatore senza un punto di spawn valido riceve comunque il letto |
| `bedSpawnByDay`       | no           | booleano                 | `false`     | `true` e usare un letto di giorno imposta lì il punto di spawn, a meno che il giocatore non si accovacci. `false`: un letto usato di giorno non imposta lì alcun punto di spawn. Letto solo quando `bedSetsSpawn` è `false`                                                       |
| `sleepShare`          | no           | intero da 0 a 100        | `100`       | Percentuale dei giocatori conteggiati che devono dormire per saltare la notte; `0` significa che basta un dormiente                                                                                                                                                               |
| `sleepLeavesOutBelow` | no           | intero (Y)               | nessuno     | I giocatori svegli che stanno sotto questa Y non vengono conteggiati                                                                                                                                                                                                              |
| `sleepSays`           | no           | chiave di lingua o testo | nessuno     | Riga per i giocatori di quella dimensione quando qualcuno si addormenta                                                                                                                                                                                                           |
| `wakeSays`            | no           | chiave di lingua o testo | nessuno     | Riga quando qualcuno si alza dal letto mentre è ancora notte                                                                                                                                                                                                                      |
| `morningSays`         | no           | chiave di lingua o testo | nessuno     | Riga quando dormire salta la notte                                                                                                                                                                                                                                                |
| `sleepSaysIn`         | no           | `chat` o `bar`           | `chat`      | Dove appaiono le tre righe: in chat o nella barra delle azioni                                                                                                                                                                                                                    |

Le righe prendono `%1$s` il nome del giocatore, `%2$s` i giocatori addormentati, `%3$s` i giocatori conteggiati e `%4$s` i giocatori lasciati fuori; la riga del mattino nomina uno degli ultimi giocatori addormentati. Un valore è una delle chiavi pronte di RDPL (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), una chiave del file di lingua del pack o testo semplice, mostrato così come è scritto.

Con `bedSetsSpawn` su `false`, la schermata del letto mostra il pulsante Imposta spawn quando il letto non è il punto di spawn del giocatore, una riga blu quando lo è, una riga rossa quando il giocatore non ha ancora un punto di spawn e questo letto lo diventa, e una riga verde una volta che il pulsante lo ha spostato. Un punto di spawn impostato con `/spawnpoint` conta come uno che il giocatore ha. Con `bedSpawnByDay`, una riga in chat dice che il punto di spawn è stato impostato. Un giocatore senza RDPL sul client non riceve il pulsante, e il punto di spawn resta dov'era.

Un `rules.sleep` impostato a `false` in un ambiente impedisce a una dimensione di dormire del tutto ([Ambienti](06-the-world-1.md#ambienti)).

## Drop dei blocchi

*crafting, bottino e scambi*

`<namespace>/block_drops/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

I blocchi di vanilla 1.12 non hanno loot table, quindi un pack poteva aggiungere qualcosa a ciò che lasciano i suoi blocchi ma non toccare la pietra, un minerale o il blocco di un'altra mod. Questo lo permette: una regola indica un blocco e ciò che lascia un giocatore che lo raccoglie, in aggiunta ai drop usuali o al loro posto.

```json
{
  "block": "minecraft:stone",
  "meta": 0,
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

Una regola può eseguire uno script al posto dei suoi drop, o accanto ad essi. Questa esegue un file di script con un argomento e un include condiviso, e non lascia drop di suo:

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Chiave                                                                                                  | Obbligatorio       | Valore                                  | Predefinito | Cosa fa                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ------------------ | --------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | no                 | elenco di stringhe                      | nessuno     | Id di mod, namespace di pacchetti o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                              |
| `block`                                                                                                 | sì                 | id del blocco                           |             | Il blocco che la regola osserva                                                                                                                                                                                                                                         |
| `meta`                                                                                                  | no                 | intero                                  | `-1`        | Solo questo metadato del blocco; `-1` è ogni stato                                                                                                                                                                                                                      |
| `replace`                                                                                               | no                 | booleano                                | `false`     | `true`: i drop usuali vengono scartati prima di estrarre questi. `false`: restano accanto a questi                                                                                                                                                                      |
| `advancement`                                                                                           | no                 | `namespace:path`                        | nessuno     | La regola vale solo per un giocatore che ha quel progresso, così lo stesso blocco può lasciare una cosa prima e un'altra dopo                                                                                                                                           |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no                 | come in un blocco di ricetta            | nessuno     | Lo stato che il giocatore che rompe il blocco deve avere, verificato come per un blocco di ricetta. Una rottura senza giocatore non lo soddisfa mai                                                                                                                     |
| `luckAtLeast`, `luckAtMost`                                                                             | no                 | decimale                                | nessuno     | L'attributo Fortuna del giocatore deve essere almeno, o al massimo, questo valore. Una rottura senza giocatore non lo soddisfa mai                                                                                                                                      |
| `once`                                                                                                  | no                 | oggetto                                 | nessuno     | Fa valere la regola una sola volta per ogni giocatore. `per` deve essere `player` e `grant` l'id di un progresso. La regola vale per un giocatore che non ha ancora quel progresso, e il progresso gli viene concesso non appena la regola è stata eseguita. Vedi sotto |
| `runs`                                                                                                  | no                 | id di funzione                          | nessuno     | Una funzione eseguita ogni volta che la regola vale, come il giocatore che ha rotto il blocco, o sul blocco quando nessun giocatore l'ha rotto. Una funzione che nessun pack fornisce viene registrata nel log                                                          |
| `where`                                                                                                 | no                 | oggetto                                 | nessuno     | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificati sul blocco. Se assente, vale ovunque                                                                                                                                                       |
| `when`                                                                                                  | no                 | oggetto                                 | nessuno     | Giudica la rottura con le stesse chiavi del `when` di una carta. Se assente, non c'è alcun controllo                                                                                                                                                                    |
| `script`                                                                                                | no                 | testo                                   | nessuno     | Testo di script in linea al posto di `scriptFile`, mai entrambi. Vede `pos`, la posizione del blocco, con `drops` e `state` accanto. Restituire `"cancel"` cancella i drop                                                                                              |
| `scriptFile`                                                                                            | no                 | `scripts/<nome>.js`                     | nessuno     | Un file di script eseguito allo stesso modo di `script`, al suo posto                                                                                                                                                                                                   |
| `args`                                                                                                  | no                 | oggetto                                 | nessuno     | I valori che lo script legge come `args`. Un valore che non è un oggetto viene registrato nel log e ignorato                                                                                                                                                            |
| `include`                                                                                               | no                 | `scripts/<nome>.js` o un elenco di essi | nessuno     | File di script che girano per primi, nello stesso ambito dello script                                                                                                                                                                                                   |
| `drops`                                                                                                 | no, con uno script | elenco di drop                          |             | Ciascuno estratto per conto suo quando un giocatore rompe il blocco                                                                                                                                                                                                     |

Ogni drop:

| Chiave       | Obbligatorio                | Valore                     | Predefinito | Cosa fa                                                                                                                                                                   |
| ------------ | --------------------------- | -------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | sì, tranne con `experience` | id dell'oggetto            |             | Ciò che viene lasciato, con i metadati come `minecraft:dye:4`                                                                                                             |
| `experience` | no                          | numero o `low-high`        |             | Al posto di un oggetto, quella quantità di esperienza sotto forma di sfere, estratta in modo uniforme nell'intervallo. `chance` e `silkTouch` valgono come per un oggetto |
| `count`      | no                          | numero o `low-high`        | `1`         | Quanti, estratti in modo uniforme nell'intervallo                                                                                                                         |
| `chance`     | no                          | decimale                   | `1.0`       | La probabilità che il drop avvenga, `0.05` essendo una rottura su venti                                                                                                   |
| `fortune`    | no                          | intero                     | `0`         | Fino a tanti in più per livello di Fortuna sullo strumento                                                                                                                |
| `silkTouch`  | no                          | `either`, `only` o `never` | `either`    | Se il drop richiede uno strumento con Tocco di velluto, lo rifiuta, o non fa differenza                                                                                   |

Le regole vedono solo il raccolto di un giocatore; esplosioni, pistoni e il vandalismo dei mob non estraggono nulla. Più regole per uno stesso blocco si applicano tutte, e un `replace` su una qualsiasi di esse cancella prima i drop usuali.

Un `when` accetta anche un membro `script`. Una regola con uno script e senza drop è valida. Lo script gira dopo la funzione `runs`, e uno script che restituisce `"cancel"` cancella i drop di quella rottura. L'intero contratto degli script è in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

**Un tag in `block`.** Scrivi il nome di un dizionario dei minerali con un `#` davanti, come `"#oreIron"`, e la regola vale per ogni blocco che ha un oggetto con quel nome nel dizionario. Un nome con i due punti, come `"#forge:ores/iron"`, viene trasformato nel suo nome del dizionario dei minerali dove esiste. Un nome che non ha un nome del dizionario dei minerali su questa versione, o uno senza membri, viene registrato nel log e il file ignorato. `meta` si applica comunque ai blocchi che corrispondono. I membri vengono calcolati la prima volta che la regola serve, e di nuovo dopo un ricaricamento.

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
  "replant": true,
  "age": 7,
  "advancement": "mypack:farmer"
}
```

| Chiave                                                                                                  | Obbligatorio | Valore                       | Predefinito                            | Cosa fa                                                                                                                                          |
| ------------------------------------------------------------------------------------------------------- | ------------ | ---------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `crops`                                                                                                 | sì           | elenco di id di blocchi      |                                        | I blocchi di coltura che si raccolgono con il clic destro, vanilla o di un pack. Un blocco che nulla registra viene saltato con una riga nel log |
| `age`                                                                                                   | no           | int                          | il massimo `age` che il blocco ammette | L'età da cui una coltura conta come matura, per tutte le colture del file                                                                        |
| `replant`                                                                                               | no           | boolean                      | `true`                                 | `true`: la coltura torna a età 0 dov'è. `false`: viene rimossa una volta usciti i suoi drop                                                      |
| `advancement`                                                                                           | no           | testo                        | nessuno                                | Un progresso che il giocatore deve avere perché questo file funzioni per lui. Senza, il file vale per tutti                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no           | come in un blocco di ricetta | nessuno                                | Lo stato che il giocatore deve avere perché questo file funzioni per lui, verificato come per un blocco di ricetta                               |
| `requires`                                                                                              | no           | elenco di stringhe           | nessuno                                | Id di mod, namespace di pack od opzioni `config:` che devono essere presenti, come in ogni definizione                                           |

Si può indicare qualsiasi blocco con una proprietà intera `age`. Una coltura non matura, un giocatore accovacciato, uno spettatore e un giocatore che non ha `advancement` o lo stato richiesto restano al solito clic destro. Il raccolto chiede prima l'evento di rottura del blocco, quindi claim, zone e script possono rifiutarlo, e conta nella statistica del blocco e costa l'esaurimento di rompere un blocco. I drop sono quelli che darebbe la rottura della coltura, con la Fortuna dello strumento in mano e tutte le regole di Drop dei blocchi che si applicano, e la ripiantatura ne toglie un seme della coltura se ne contengono uno. Il compito `harvestFarmland` di un abitante è a parte e invariato.

## Estrazione di filoni

*crafting, bottino e scambi*

`<namespace>/veins/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Rompere un minerale con un piccone normalmente rompe solo quel blocco. Un file qui indica un gruppo di blocchi e gli strumenti che lo estraggono in un colpo solo: quando un giocatore in sopravvivenza rompe un blocco del gruppo con uno di questi strumenti nella mano principale, si rompono anche i blocchi dello stesso tipo che lo toccano, prima i più vicini, fino a un limite. Senza file non cambia nulla, e un pack che vuole lasciare la scelta al giocatore mette una voce `config:` in `requires`, come descritto in Opzioni dei pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:log", "meta": 0 }],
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
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand", "meta": 0}],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1},
  "dropRules": true,
  "advancement": "mypack:found_gravel"
}
```

| Chiave                                                                                                  | Obbligatorio | Valore                                                                                                         | Predefinito | Cosa fa                                                                                                                                                                             |
| ------------------------------------------------------------------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | no           | elenco di stringhe                                                                                             | nessuno     | Id di mod che devono essere caricati, come altrove.                                                                                                                                 |
| `blocks`                                                                                                | sì           | elenco di id di blocchi, con `meta` (1.12.2) o `properties` (1.20.1 e successive) come in un gruppo di durezza |             | Corrispondenze di blocchi, nella stessa forma di `blocks` dell'estrazione di filoni.                                                                                                |
| `limit`                                                                                                 | no           | int, da 1 a 256                                                                                                | `256`       | Numero massimo di blocchi rimossi sopra quello rotto.                                                                                                                               |
| `includeSelf`                                                                                           | no           | bool                                                                                                           | `false`     | Con `true`, rompere un blocco elencato rimuove anche i blocchi elencati sopra di esso. Con `false` ne rimuove solo il blocco rotto.                                                 |
| `unlessSneaking`                                                                                        | no           | bool                                                                                                           | `false`     | Con `true`, un giocatore accovacciato rompe solo quel blocco. Con `false` accovacciarsi non cambia nulla.                                                                           |
| `alternate`                                                                                             | no           | oggetto con `item` e `chance` (da 0 a 1)                                                                       | nessuno     | Ogni blocco della colonna fa cadere `item` con un tiro riuscito, o il proprio oggetto blocco in caso di fallimento. Senza, ogni blocco dà i drop normali con Fortuna 0.             |
| `dropRules`                                                                                             | no           | bool                                                                                                           | `false`     | Con `true`, i drop di ogni blocco della colonna passano per tutte le regole sotto Drop dei blocchi, come fa un raccolto. Con `false` quelle regole non vedono i drop delle colonne. |
| `advancement`                                                                                           | no           | testo                                                                                                          | nessuno     | Un progresso che il giocatore deve avere perché questo file funzioni per lui. Senza, il file vale per tutti.                                                                        |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no           | come in un blocco di ricetta                                                                                   | nessuno     | Lo stato che il giocatore deve avere perché questo file funzioni per lui, verificato come per un blocco di ricetta.                                                                 |

I giocatori finti non la attivano mai e i giocatori in creativa non ricevono drop. I file si sommano; viene usato il primo file i cui blocchi contengono il blocco sopra quello rotto. Al caricamento il log scrive `Loaded N falling column group(s)`, e un file che nomina un blocco non registrato o un `alternate` errato scrive un errore.

## Decadimento delle foglie

*crafting, bottino e scambi*

`<namespace>/leaf_decay/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, ogni file contiene una regola e più file si sommano.

Quando viene rimosso un tronco o un altro blocco che regge le foglie, le foglie coperte entro 4 blocchi vengono segnate per decadere e, dopo un ritardo casuale tra `minTicks` e `maxTicks`, viene programmato un tick di decadimento, invece di aspettare i tick casuali di vanilla. Poi è il decadimento di vanilla a decidere se ogni foglia cade davvero: le foglie ancora collegate a un tronco restano e quelle piazzate da un giocatore non vengono mai toccate.

```json
{
  "blocks": ["minecraft:leaves", "minecraft:leaves2"],
  "tag": ["#treeLeaves"],
  "except": {"blocks": [{"block": "minecraft:leaves2", "meta": 1}]},
  "dimensions": ["overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Chiave       | Obbligatorio | Valore                                                                                                         | Predefinito     | Cosa fa                                                                                                                                       |
| ------------ | ------------ | -------------------------------------------------------------------------------------------------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no           | elenco di stringhe                                                                                             | nessuno         | Id di mod che devono essere caricati, come altrove.                                                                                           |
| `blocks`     | uno dei tre  | elenco di id di blocchi, con `meta` (1.12.2) o `properties` (1.20.1 e successive) come in un gruppo di durezza |                 | Blocchi di foglie coperti dalla regola, nella stessa forma di `blocks` delle colonne che cadono.                                              |
| `tag`        | uno dei tre  | elenco di stringhe                                                                                             |                 | Nomi del dizionario dei minerali con un `#` davanti, come `#treeLeaves`. Si accetta anche un id di blocco. I nomi vengono letti al primo uso. |
| `all`        | uno dei tre  | bool                                                                                                           | `false`         | `true`: viene coperto ogni blocco di foglie che può decadere. `false`: non li copre.                                                          |
| `except`     | no           | oggetto con `blocks` e `tag`                                                                                   | nessuno         | Foglie che la regola non copre anche se le chiavi qui sopra le nominano, nelle stesse forme.                                                  |
| `dimensions` | no           | elenco di id o nomi di dimensioni                                                                              | ogni dimensione | Le dimensioni in cui la regola vale, per id o per nome, come `-1` o `the_nether`.                                                             |
| `minTicks`   | no           | int, da 1 a 1200                                                                                               | `10`            | Ritardo minimo prima del tick di decadimento di una foglia.                                                                                   |
| `maxTicks`   | no           | int, da 1 a 1200                                                                                               | `60`            | Ritardo massimo. Non può essere inferiore a `minTicks`.                                                                                       |

Una regola richiede almeno una tra `blocks`, `tag` e `all`; un file che non ne ha nessuna viene ignorato con una riga di errore, come quello in cui `maxTicks` è inferiore a `minTicks`. La prima regola, nell'ordine dei file, che copre la foglia e la dimensione e non la esclude stabilisce il ritardo. Sono coperte solo le foglie che vanilla lascia decadere, e solo nei chunk caricati. Un blocco di foglie di un mod che sovrascrive `updateTick` riceve un tick in più per ogni attivazione, e le foglie di Dynamic Trees non vengono mai toccate, nemmeno se un file le elenca. Sono dati di pacchetto del server e non richiedono nulla sul client; senza file non c'è lavoro in più e le foglie si comportano come oggi. Al caricamento il log scrive `Loaded N leaf decay rule(s)`, e un file che non nomina né un blocco registrato né un tag scrive `Leaf decay <key> names no registered blocks, ignoring it`.

## Regole di crescita degli alberi

*crafting, bottino e scambi*

`<namespace>/tree_growth/*.json`

Una regola dà alberi in crescita agli arboscelli che non sono tuoi: quelli vanilla o di un altro mod. Ha le stesse chiavi di crescita del blocco `sapling` in [Arboscelli](03-blocks-and-items-1.md#arboscelli), e non registra nulla. Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

```json
{
  "saplings": ["minecraft:sapling:0", { "block": "minecraft:sapling", "meta": 2 }, "#treeSapling"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:sapling:2", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Chiave                                      | Obbligatorio | Valore                     | Predefinito                               | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------------------------------- | ------------ | -------------------------- | ----------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`                                  | sì           | un bersaglio o un elenco   |                                           | Gli stati dell'arboscello che la regola prende. Un bersaglio è `"minecraft:sapling:0"` (blocco, poi meta), `{ "block": "minecraft:sapling", "meta": 2 }`, oppure `"#treeSapling"`, un nome del dizionario dei minerali confrontato tramite l'oggetto del blocco e la sua meta di drop. Quando due regole corrispondono allo stesso stato, vince la prima caricata e l'altra scrive un avviso |
| `chance`                                    | no           | numero da `0` a `1`        | nessuno: decide il random tick del blocco | Probabilità che un random tick o un tick di crescita conti, `0.2` per uno su cinque. Se è data, RDPL decide il random tick dell'arboscello al posto del blocco                                                                                                                                                                                                                               |
| `light`                                     | no           | intero, come in Arboscelli | nessuno: decide il random tick del blocco | Se è data, RDPL decide il random tick dell'arboscello al posto del blocco                                                                                                                                                                                                                                                                                                                    |
| ogni altra chiave di crescita in Arboscelli | no           | come in Arboscelli         | come in Arboscelli                        | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` e `waterRange` funzionano qui allo stesso modo                                                                                                                                                                              |

Senza `trees` una regola cambia solo ciò che cambiano le sue altre chiavi. Una regola senza chiavi oltre a `saplings` scrive un avviso e non fa nulla.

Una regola non legge mai `stages`, `soil`, `log`, `leaves`, `height`, `structure` o `structures`: decidono la fase propria del blocco, il suo test di sopravvivenza e il suo albero. Una regola che nomina un tuo blocco `sapling` RDPL viene saltata con un avviso, perché il JSON di quel blocco è la sua regola. Un blocco abbinato che non può ricevere farina d'ossa e non riceve random tick viene saltato con un avviso, perché RDPL non ha modo di avviarlo.

Gli arboscelli di Dynamic Trees restano sempre a Dynamic Trees. Una regola che ne nomina uno viene saltata e il log lo dice.

La crescita per probabilità e per random tick richiede randomTickSpeed sopra 0; a 0 non cresce nulla di quel tipo. Un arboscello piazzato dalla worldgen o da una struttura sotto una regola `time` parte solo da un random tick, quindi con randomTickSpeed 0 aspetta, mentre un arboscello piazzato da un giocatore cresce.

## Diffusione dei fiori

*crafting, bottino e scambi*

`<namespace>/flower_spreads/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

La farina d'ossa sull'erba fa crescere erba alta e i fiori propri del bioma. Un file qui aggiunge intorno al blocco fiori a tua scelta, da qualsiasi mod, che a usare la farina d'ossa sia un giocatore o un dispenser. La crescita vanilla continua a funzionare, quindi questi fiori si aggiungono a quella. Un fiore non viene mai piazzato in un punto dove chi usa la farina d'ossa non potrebbe piazzarlo: un claim che ne rifiuta il piazzamento, o una zona la cui lista `places` rifiuta quel fiore, salta il punto. Senza file non cambia nulla; un pack che vuole che la scelta sia del giocatore mette una voce `config:` in `requires`, come descritto in Opzioni del pack.

```json
{
  "on": ["minecraft:grass"],
  "flowers": ["minecraft:red_flower:1", {"block": "minecraft:yellow_flower"}],
  "oreDict": ["flowerCustom"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Chiave     | Obbligatorio | Valore                                                                                                         | Predefinito                                                               | Cosa fa                                                                                                                                                                                                    |
| ---------- | ------------ | -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no           | elenco di stringhe                                                                                             | nessuno                                                                   | Id di mod che devono essere caricati, o opzioni `config:`, come altrove.                                                                                                                                   |
| `on`       | no           | elenco di id di blocchi, con `meta` (1.12.2) o `properties` (1.20.1 e successive) come in un gruppo di durezza | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 e successive) | Blocchi su cui si usa la farina d'ossa. Va bene qualsiasi blocco che la farina d'ossa può far crescere, come una coltura.                                                                                  |
| `flowers`  | no           | elenco di id di blocchi, con `meta` o `properties`                                                             | nessuno                                                                   | Fiori da piazzare. Un blocco senza `meta` o `properties` piazza uno qualsiasi dei suoi stati.                                                                                                              |
| `oreDict`  | no           | elenco di nomi di minerale (solo 1.12.2)                                                                       | nessuno                                                                   | Ogni blocco registrato con questi nomi di minerale si aggiunge ai fiori.                                                                                                                                   |
| `tag`      | no           | elenco di tag di blocchi (1.20.1 e successive)                                                                 | nessuno                                                                   | Ogni blocco in questi tag si aggiunge ai fiori.                                                                                                                                                            |
| `everyMod` | no           | bool                                                                                                           | `false`                                                                   | `true`: si aggiunge ogni fiore di ogni mod: su 1.12.2 ogni blocco fiore, su 1.20.1 e successive il tag `minecraft:small_flowers` senza la rosa avvizzita. `false`: non si aggiunge ogni fiore di ogni mod. |
| `radius`   | no           | int, da 1 a 8                                                                                                  | `3`                                                                       | Distanza massima dal blocco, in cerchio, a cui possono arrivare i fiori.                                                                                                                                   |
| `count`    | no           | int, da 1 a 64                                                                                                 | `4`                                                                       | Numero massimo di fiori piazzati per ogni uso di farina d'ossa.                                                                                                                                            |

Un fiore va solo nell'aria, un blocco sopra il livello del suolo del blocco usato o un blocco più su o più giù, e solo dove quel fiore potrebbe restare, mai nel blocco appena sopra quello usato. La lista dei fiori viene letta a ogni uso, quindi contano anche i tag e i nomi di minerale che altri mod riempiono più tardi. I file si sommano; viene usato il primo file il cui `on` contiene il blocco. Un file richiede almeno uno tra `flowers`, `oreDict`, `tag` o `everyMod`. Al caricamento il log scrive `Loaded N flower spread rule(s)`, e un file senza blocco `on` registrato o senza fonte di fiori scrive un errore nel log e viene ignorato. Su 1.20.1 e successive, un file che usa `oreDict` scrive un avviso per usare `tag`. È un dato del server e non richiede nulla sul client.

## Trasporto

*crafting, bottino e scambi*

`<namespace>/carries/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Un giocatore che si accovaccia e fa clic destro con la mano principale vuota raccoglie un blocco o un mob dell'elenco, e accovacciato un clic destro su un blocco lo rimette sulla faccia cliccata. Un blocco trasportato mantiene i dati della sua entità blocco e un mob trasportato tutti i dati della sua entità. Chi trasporta si muove a metà velocità, una riga della barra delle azioni dice cosa porta, e ciò che porta resta nei dati del giocatore dopo una riconnessione, e anche dopo la morte, a meno che `onDeath` non dica altrimenti. Le righe della barra delle azioni vengono inviate come testo finito, quindi anche un client senza la mod le legge.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "meta": 2 }],
  "mobs": ["minecraft:cow", "minecraft:sheep"],
  "advancement": "mypack:strong_back",
  "onDeath": "drop",
  "includeVariants": true
}
```

| Chiave                                                                                                  | Obbligatorio | Valore                                             | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ------------ | -------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | no           | testo                                              | nessuno     | Un progresso che il giocatore deve avere per raccogliere ciò che elenca questo file. Senza, il file vale per tutti                                                                                                                                                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no           | come in un blocco di ricetta                       | nessuno     | Lo stato che il giocatore deve avere per raccogliere ciò che elenca questo file, verificato come per un blocco di ricetta. Un giocatore che non lo ha riceve la solita riga di rifiuto                                                                                                                  |
| `onDeath`                                                                                               | no           | `keep`, `drop`, `release`                          | `keep`      | Cosa succede a un portato quando chi lo porta muore. `keep`: resta nei dati del giocatore. `drop`: un blocco cade come oggetto, un mob viene lasciato andare. `release`: un blocco viene posato dove il giocatore è morto, o cade come oggetto se quel punto è occupato, e un mob viene lasciato andare |
| `blocks`                                                                                                | no           | elenco di id di blocco o oggetti di corrispondenza | nessuno     | I blocchi che si possono portare, vanilla o da un pack. Ogni voce si scrive come una voce `blocks` di Estrazione di filoni: un id, `modid:block:meta` o un oggetto con `block` e `meta`. Un blocco che nulla registra viene saltato con una riga nel log                                                |
| `mobs`                                                                                                  | no           | elenco di id di entità                             | nessuno     | I mob che si possono trasportare, per id di entità, vanilla o da un pack. Un id che nulla registra viene saltato con una riga di log                                                                                                                                                                    |
| `includeVariants`                                                                                       | no           | booleano                                           | `false`     | `true`: i mob elencati in questo file coprono anche le varianti di entità basate su di loro. `false`: si portano solo gli id esatti                                                                                                                                                                     |
| `requires`                                                                                              | no           | elenco di stringhe                                 | nessuno     | Id di mod, namespace di pack od opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                  |

Solo id, niente tag. Le strutture da due blocchi, come porte, piante alte e letti, non si possono trasportare, né i blocchi protetti o con durezza inferiore a 0. I passeggeri di un mob scendono quando viene raccolto, il guinzaglio non ha un trattamento a parte e sul portatore non viene disegnato nulla. I dati trasportati non passano dal data fixer negli aggiornamenti del gioco, e un carico il cui blocco o mob non si risolve più viene cancellato con una riga di errore nel log. Un mob di un pack accovacciato con interfaccia di deposito viene raccolto invece di aprirla.

## Porte accoppiate

*crafting, bottino e scambi*

`<namespace>/paired_doors/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Una porta che sta accanto a un'altra, con i cardini specchiati, si muove con essa. Quando un giocatore ne usa una, un segnale di redstone la cambia, o un mob la apre o la chiude, il suo compagno si apre o si chiude allo stesso modo, così una porta doppia si comporta come una porta sola. Senza file non cambia nulla; un pack che vuole che l'accoppiamento sia una scelta del giocatore mette una voce `config:` in `requires`, come descritto sotto Opzioni del pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:wooden_door", {"block": "mypack:gate_door"}],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Chiave           | Obbligatorio | Valore                                       | Predefinito | Cosa fa                                                                                                                                                                                                                                              |
| ---------------- | ------------ | -------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | no           | elenco di stringhe                           | nessuno     | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti, come altrove.                                                                                                                                                           |
| `blocks`         | no           | elenco di id di blocco o oggetti con `block` | nessuno     | Le porte che questa regola copre. Scrivi solo id: il meta di una porta contiene orientamento e stato aperto, non il tipo, quindi non isola una porta. Una regola richiede `blocks` o `all`, altrimenti registra una riga di errore e viene ignorata. |
| `all`            | no           | booleano                                     | `false`     | `true`: conta ogni porta di ogni mod, senza elenco. `false`: contano solo le porte nell'elenco.                                                                                                                                                      |
| `unlessSneaking` | no           | booleano                                     | `true`      | Con `true`, un giocatore accovacciato sposta solo la porta che ha usato. Con `false` accovacciarsi non cambia nulla.                                                                                                                                 |
| `mobs`           | no           | booleano                                     | `false`     | Con `true`, una porta cambiata da un mob, da un comando o da codice di un altro mod sposta anche il suo compagno. Con `false` il comportamento è quello attuale, quindi una porta così si sposta da sola.                                            |

Due porte si accoppiano quando il compagno sta direttamente accanto alla porta, ha il cardine specchiato e lo stesso orientamento, è coperto dalla stessa regola, si trova nello stesso stato aperto in cui era la porta prima della modifica e si può aprire a mano nello stesso modo. Le porte di ferro si accoppiano con porte di ferro e seguono redstone e mob, ma un clic a mano non ne muove mai una. Un segnale di redstone su una delle due muove entrambe, e un compagno che la redstone tiene alimentato non viene mai chiuso dalla coppia. Tutto ciò che non è un clic del giocatore né redstone conta come modifica da mob su 1.12.2, e il compagno la segue solo se `mobs` è vero. Un clic sposta il compagno solo se il giocatore può usare entrambe le porte secondo le regole dei claim, e una modifica da redstone o da mob solo se entrambe le porte hanno lo stesso proprietario di claim. Un compagno che si trova in una zona la cui lista `opens` rifiuta quella porta non viene spostato, chiunque abbia cambiato la prima porta. Un compagno che viene spostato per primo fa scattare l'evento di script `block_interact` per la sua posizione, e uno script che lo annulla lascia il compagno com'è. I giocatori finti non muovono mai una coppia, e botole e cancelli non sono inclusi. Un caricamento registra `Loaded N paired door rule(s)`, e un file che non nomina alcun blocco registrato registra una riga di errore ed è ignorato. Su 1.12.2 non esiste la chiave `tag`; i tag sono dalla 1.20.1 in poi.

## Comportamenti dei distributori

*crafting, bottino e scambi*

`<namespace>/dispenser_behaviors/*.json`

Il nome del file nel percorso lo identifica nel log e nient'altro lo legge, quindi più file si sommano.

Decide cosa fa un distributore con un oggetto. Un file contiene un oggetto o un elenco di oggetti.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": ["mypack:dust", "#dustIron"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Chiave                                    | Tipo             | Predefinito            | Cosa fa                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------------------- | ---------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | testo o lista    | nessuno                | Gli oggetti che il distributore gestisce. Ognuno è `namespace:name` (ogni meta), `namespace:name:meta` oppure `#` seguito da un nome del dizionario dei minerali. `*` non è accettato. Un oggetto sconosciuto scrive una riga nel log.                                                                                                    |
| `food`                                    | booleano         | `false`                | `true`: corrispondono solo gli oggetti alimentari, e senza `item` corrisponde ogni oggetto alimentare.                                                                                                                                                                                                                                    |
| `action`                                  | testo            | nessuno                | Una delle azioni qui sotto. Un'azione sconosciuta registra una riga con il nome del file e salta la voce. Può essere omessa se c'è uno script.                                                                                                                                                                                            |
| `when`                                    | oggetto          | nessuno                | Le chiavi di un [Quando](08-game-modes.md#quando) di una scheda, verificate al distributore. Se fallisce, si prova la regola successiva per l'oggetto, poi il comportamento che l'oggetto aveva prima.                                                                                                                                    |
| `script`, `scriptFile`, `args`, `include` | come di consueto | nessuno                | [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Lo script vede `world`, `pos`, `facing` (un nome), `stack` e `rdpl`. Un valore vero significa che ha gestito l'oggetto e deve ridurre lo stack da sé. `false` o `null` esegue `action`. Uno script che fallisce non cambia nulla e registra una riga. |
| `block`                                   | id blocco        | il blocco dell'oggetto | Solo per `place`. Il blocco messo davanti al distributore, come `namespace:name` o `namespace:name:meta`. Un blocco sconosciuto salta la voce.                                                                                                                                                                                            |
| `entity`                                  | id entità        | nessuno                | Solo per `shoot`, obbligatorio. L'entità generata davanti al distributore. Un id sconosciuto, o assente, salta la voce.                                                                                                                                                                                                                   |
| `speed`                                   | numero           | `1.1`                  | Solo per `shoot`. Quanto velocemente l'entità esce dal distributore.                                                                                                                                                                                                                                                                      |
| `inaccuracy`                              | numero           | `6.0`                  | Solo per `shoot`. Quanto può deviare il tiro rispetto al dritto davanti. `0` vola dritto.                                                                                                                                                                                                                                                 |
| `requires`                                | elenco           | nessuno                | Id di pack che devono essere tutti caricati perché la voce si applichi.                                                                                                                                                                                                                                                                   |

| Azione  | Cosa fa il distributore                                                                                                                                                                  |
| ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Sputa un oggetto, come fa vanilla per un oggetto per cui non ha un comportamento.                                                                                                        |
| `place` | Mette il blocco davanti a sé se quel punto è sostituibile, come l'aria, e usa un oggetto. Altrimenti fa cadere l'oggetto.                                                                |
| `shoot` | Genera l'entità davanti a sé, muovendosi nella direzione in cui è rivolto il distributore, e usa un oggetto.                                                                             |
| `fluid` | Piazza davanti a sé il fluido contenuto nell'oggetto, come un secchio pieno, e lascia il contenitore vuoto nello slot. Senza fluido, o senza un punto sostituibile, fa cadere l'oggetto. |
| `none`  | Non fa nulla e trattiene la pila. Il distributore emette il suo clic di fallimento.                                                                                                      |

La voce sostituisce qualsiasi comportamento avesse l'oggetto, compreso quello proprio di un oggetto del pack. Quando due voci corrispondono allo stesso stack, viene provata per prima quella letta per ultima. Una regola il cui script restituisce `false` o `null` e non ha `action` passa alla regola successiva, poi al comportamento che l'oggetto aveva prima. Ogni ricaricamento ripristina prima i comportamenti del gioco, quindi togliendo un file tornano quelli originali.

## Conversioni dei pistoni

*crafting, bottino e scambi*

`<namespace>/piston_conversions/*.json`

Il nome del file nel percorso lo identifica nel log e nient'altro lo legge, quindi più file si sommano.

Trasforma un blocco in un altro quando un pistone lo spinge: il blocco si sposta di un passo e arriva come il nuovo blocco. Una voce può anche trasformare un oggetto caduto in un altro quando un blocco spinto si sposta nel suo spazio. Un file contiene un oggetto o un elenco di oggetti, ciascuno con una chiave `block` o `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2", "minHarvestLevel": 0, "maxPerPush": 1 },
  { "item": "minecraft:reeds", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Chiave                                    | Tipo              | Predefinito | Cosa fa                                                                                                                                                                                                                                       |
| ----------------------------------------- | ----------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id blocco         | nessuno     | Il blocco che una spinta converte. `namespace:name` copre ogni variante di quel blocco; `namespace:name:meta` copre solo quel meta. Un blocco sconosciuto registra una riga e la voce viene saltata. Indicare `block` o `item`, mai entrambi. |
| `item`                                    | id oggetto        | nessuno     | L'oggetto caduto che una spinta converte, come `namespace:name`, `namespace:name:meta` o `namespace:name:*` per ogni meta.                                                                                                                    |
| `becomes`                                 | id blocco/oggetto | nessuno     | Obbligatorio. Per un `block`, in cosa si trasforma, come `namespace:name` o `namespace:name:meta`. Per un `item`, un oggetto con le chiavi `item` e `count` di [Conversioni delle esplosioni](#conversioni-delle-esplosioni).                 |
| `minHarvestLevel`                         | numero            | nessuno     | Solo voci `block`. Il blocco spinto deve richiedere almeno questo livello di raccolta.                                                                                                                                                        |
| `maxPerPush`                              | numero            | `0`         | Il numero massimo di conversioni che questa voce fa in una spinta. `0` significa nessun limite.                                                                                                                                               |
| `when`                                    | oggetto           | nessuno     | Le chiavi di un [Quando](08-game-modes.md#quando) di una scheda, verificate dove atterra il blocco spinto.                                                                                                                                    |
| `script`, `scriptFile`, `args`, `include` | come di consueto  | nessuno     | [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Un valore vero converte; `false` o un errore lasciano le cose come sono, e un errore registra una riga.                                                   |
| `requires`                                | elenco            | nessuno     | Id di pack che devono essere tutti caricati perché la voce si applichi.                                                                                                                                                                       |

Le voci `item` e le voci con `maxPerPush`, `when` o uno script girano solo sul server, quindi un client vede il vecchio blocco muoversi e quello nuovo quando atterra.

Converte solo una spinta: un pistone appiccicoso che tira indietro un blocco lo lascia com'è. Una regola con un meta prevale su una regola per l'intero blocco, e quando due voci nominano lo stesso blocco vince quella letta per ultima. I blocchi che il pistone spacca invece di spostarli, come i fiori, non vengono convertiti, e un oggetto caduto si converte solo tramite una voce `item`. Il blocco mostra il suo nuovo aspetto mentre si sposta, e un mondo salvato a metà di una spinta conserva il nuovo blocco. Su un server, i giocatori che non hanno il pack vedono il vecchio blocco muoversi e quello nuovo solo quando atterra. Ogni ricaricamento riparte da nessuna regola, quindi togliendo un file la conversione si ferma. Un caricamento registra `Loaded N piston conversion(s)`.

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
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "ticks": 40, "requires": ["mypack"] }
```

| Chiave                                    | Tipo             | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                  |
| ----------------------------------------- | ---------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | id oggetto       | nessuno     | L'oggetto caduto che si converte, come `namespace:name`, `namespace:name:meta` o `namespace:name:*` per ogni meta. Un oggetto sconosciuto registra una riga con il nome del file e l'id, e il file viene saltato. Obbligatorio se non è indicato `inputs`.                               |
| `inputs`                                  | elenco           | nessuno     | Solo `item_in_fluid`, al posto di `item`. Oggetti con `item`, `count` (`1`) e `consume` (`true`: gli oggetti vengono consumati; `false`: devono solo essere presenti). Tutti devono trovarsi nello stesso spazio di blocco.                                                              |
| `fluid`                                   | nome di fluido   | nessuno     | Solo per `item_in_fluid`, obbligatorio. Il fluido in cui deve trovarsi l'oggetto: `water`, `lava`, il nome di un fluido Forge o l'id del suo blocco. Il fluido fermo e quello che scorre contano allo stesso modo. Un nome che non corrisponde a nessun fluido piazzabile salta il file. |
| `fluidConsume`                            | booleano         | `false`     | Solo `item_in_fluid`. `true`: il blocco di fluido viene rimosso dalla conversione.                                                                                                                                                                                                       |
| `ticks`                                   | numero           | `20` / `0`  | In `item_in_fluid`, quanti tick di gioco (20 al secondo) l'oggetto deve restare nel fluido; uscirne riparte il conteggio da zero. In `burn_conversions`, quanto a lungo l'oggetto deve subire danni da fuoco prima di convertirsi, `0` subito; nel frattempo non subisce danni.          |
| `becomes`                                 | oggetto          | nessuno     | Obbligatorio. In cosa si trasforma l'oggetto, con le chiavi qui sotto.                                                                                                                                                                                                                   |
| `when`                                    | oggetto          | nessuno     | Le chiavi di un [Quando](08-game-modes.md#quando) di una scheda, verificate dove si trova l'oggetto.                                                                                                                                                                                     |
| `script`, `scriptFile`, `args`, `include` | come di consueto | nessuno     | [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Lo script vede l'oggetto caduto come `entity`. Un valore vero converte; `false` o un errore lo lasciano com'è, e un errore registra una riga.                                                        |
| `requires`                                | elenco           | nessuno     | Id di pack che devono essere tutti caricati perché il file si applichi.                                                                                                                                                                                                                  |

| Chiave di `becomes` | Tipo       | Predefinito | Cosa fa                                                                                                                                        |
| ------------------- | ---------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`              | id oggetto | nessuno     | Il risultato, come `namespace:name` o `namespace:name:meta`, con l'NBT tra parentesi graffe dopo, se serve. Facoltativo con `block` o `fluid`. |
| `count`             | numero     | `1`         | Quanti risultati dà ogni oggetto in ingresso, o ogni serie di `inputs`.                                                                        |
| `block`             | id blocco  | nessuno     | Solo `item_in_fluid`. Il blocco che prende il posto del fluido. Non insieme a `fluid`.                                                         |
| `fluid`             | fluido     | nessuno     | Solo `item_in_fluid`. Il fluido che prende il posto del fluido di partenza. Non insieme a `block`.                                             |

Con `block`, `fluid` o `fluidConsume`, una conversione alla volta avviene e prende uno di ogni ingresso, o `count` di ogni ingresso in `inputs`.

Ogni oggetto di una pila caduta si converte: 16 sabbie con `count` 2 danno 32 palline di argilla. Il risultato prende il posto dell'oggetto caduto, e ciò che non entra in una sola pila cade accanto come altre pile. Quando due file convertono lo stesso oggetto (nello stesso fluido), vince il primo letto.

Una conversione da fuoco avviene con ogni danno da fuoco: lava, un blocco di fuoco, un fluido in fiamme, o un oggetto già in fiamme. Il risultato non brucia. Resta nella lava o nel fuoco illeso finché non viene raccolto o scompare, oppure finché il suo chunk non si scarica; dopo, brucia come ogni altro oggetto. Un oggetto che il fuoco non può danneggiare (quello con `fireResistant`) si converte solo in un blocco di fuoco, dato che la lava non lo danneggia mai.

La lava distrugge un oggetto entro due tick, quindi un file `item_in_fluid` per `lava` richiede `ticks` 1, un ingresso con `fireResistant`, oppure una conversione da fuoco.

Il tempo passato in un fluido non viene salvato: un oggetto il cui chunk si scarica prima di convertirsi ricomincia a contare. Entrambe le cartelle vengono rilette a ogni ricaricamento.

## Conversioni delle esplosioni

*crafting, bottino e scambi*

`<namespace>/explosion_conversions/*.json`

Il nome del file nel percorso lo identifica nel log e nient'altro lo legge, quindi più file si sommano.

Trasforma un blocco o un oggetto caduto in un altro quando un'esplosione lo investe. Un file contiene un oggetto o un elenco di oggetti, ciascuno con un `block` oppure un `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "item": "minecraft:iron_ore", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Chiave                                    | Tipo              | Predefinito | Cosa fa                                                                                                                                                                                                                                                 |
| ----------------------------------------- | ----------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id blocco         | nessuno     | Un blocco che l'esplosione spaccherebbe. `namespace:name` copre ogni variante di quel blocco; `namespace:name:meta` copre solo quel meta. Un blocco sconosciuto registra una riga e salta la voce. Usa `block` o `item`, mai entrambi.                  |
| `item`                                    | id oggetto        | nessuno     | Un oggetto caduto che l'esplosione investe, come `namespace:name`, `namespace:name:meta` o `namespace:name:*` per ogni meta. Un oggetto sconosciuto registra una riga e salta la voce.                                                                  |
| `becomes`                                 | id blocco/oggetto | nessuno     | Obbligatorio. Per un `block`, il blocco che resta al suo posto, come `namespace:name` o `namespace:name:meta`. Per un `item`, un oggetto con le chiavi qui sotto.                                                                                       |
| `chance`                                  | numero            | `1.0`       | Da 0 a 1. La probabilità che ogni blocco catturato o stack caduto si converta.                                                                                                                                                                          |
| `when`                                    | oggetto           | nessuno     | Le chiavi di un [Quando](08-game-modes.md#quando) di una scheda, verificate sul blocco o sull'oggetto.                                                                                                                                                  |
| `script`, `scriptFile`, `args`, `include` | come di consueto  | nessuno     | [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Un valore vero converte; `false` o un errore lasciano le cose come sono, e un errore registra una riga. Lo script di una voce oggetto vede l'oggetto come `entity`. |
| `requires`                                | elenco            | nessuno     | Id di pack che devono essere tutti caricati perché la voce si applichi.                                                                                                                                                                                 |

| Chiave di `becomes` | Tipo       | Predefinito | Cosa fa                                                                                                     |
| ------------------- | ---------- | ----------- | ----------------------------------------------------------------------------------------------------------- |
| `item`              | id oggetto | nessuno     | Il risultato, come `namespace:name` o `namespace:name:meta`, con l'NBT tra parentesi graffe dopo, se serve. |
| `count`             | numero     | `1`         | Quanti risultati dà ogni oggetto in ingresso.                                                               |

Un blocco convertito non viene spaccato e non lascia nulla: diventa il nuovo blocco al suo posto. Una regola con un meta prevale su una regola per l'intero blocco, e quando due voci nominano lo stesso blocco vince quella letta per ultima. Un oggetto convertito prende il posto dell'oggetto caduto e l'esplosione non lo danneggia. Ogni oggetto di una pila si converte, e ciò che non entra in una sola pila cade accanto come altre pile. Quando due voci nominano lo stesso oggetto, vince la prima letta. Convertono solo le esplosioni sul server. Ogni ricaricamento riparte da nessuna regola, quindi togliendo un file la conversione si ferma. Un caricamento registra `Loaded N explosion conversion(s)`.

---

## Iniezioni di loot

*crafting, bottino e scambi*

`<namespace>/loot_injections/*.json`

Un file qui aggiunge pool a loot table già esistenti, che siano di vanilla o di un mod, senza sostituirle come fa un file in `loot_tables/`. Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Un pool iniettato viene aggiunto dopo che le [Rimozioni di loot](#rimozioni-di-loot) sono state eseguite, quindi una rimozione non lo toglie mai.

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

| Chiave       | Obbligatorio                             | Valore                         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                             |
| ------------ | ---------------------------------------- | ------------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no                                       | elenco di stringhe             | nessuno     | Id di mod, namespace di pacchetti o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                                          |
| `target`     | sì, a meno che non sia dato `targetType` | stringa o elenco di stringhe   | nessuno     | Le tabelle a cui il file aggiunge. Ogni parola è un id di tabella (un nome senza namespace riceve `minecraft:`), `@namespace` per ogni tabella di quel namespace, o `/regex/`, che deve corrispondere all'intero `namespace:path`                                                                                                   |
| `targetType` | sì, a meno che non sia dato `target`     | stringa                        | nessuno     | Restringe le tabelle per tipo: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`) o `fishing` (`gameplay/fishing`). Con anche `target` devono corrispondere entrambi. `gift`, `barter` e `archaeology` sono accettati e non corrispondono a nulla su questa versione, con un avviso. Ogni altro valore ignora il file |
| `pools`      | sì                                       | elenco di oggetti pool di loot | nessuno     | Pool di loot normali, scritti come in un file di `loot_tables/`. Ognuno viene aggiunto a ogni tabella che il file indica. Dai a ogni pool iniettato un proprio `name`, perché un pool il cui nome è già nella tabella viene registrato nel log e saltato                                                                            |
| `where`      | no                                       | oggetto                        | nessuno     | `dimensions`, `environments`, `seasons`, `biomes` e `structures`. Aggiunto come condizione a ogni pool del file, così il pool tira solo in quel luogo. Se assente, vale ovunque                                                                                                                                                     |

Qualsiasi tabella di loot può anche usare la condizione di script e la funzione di script di RDPL, in una pool iniettata o in qualsiasi altro punto.

La condizione `rdpl:script` accetta le chiavi di un [Quando](08-game-modes.md#quando) di una scheda e le chiavi dello script, scritte direttamente nella condizione. Il giocatore è chi ha ucciso, altrimenti viene giudicato il mob saccheggiato, altrimenti la posizione. Un errore conta come falso.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

La funzione `rdpl:script` esegue uno script sullo stack caduto. Vede `item`, `entity` (il mob saccheggiato), `player` (chi ha ucciso), `pos` e `rdpl`. Uno stack di oggetti che restituisce sostituisce la caduta; `false`, `null` o un errore la mantengono. Richiede `script` o `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Entrambe accettano [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

- Imposta `lootInjections` nella configurazione a `false` per spegnere la cartella. Le loot table sono dati del server, quindi basta il server.
- Le chiavi `target` e `targetType` funzionano allo stesso modo in [Rimozioni di loot](#rimozioni-di-loot).

## Rimozioni di loot

*crafting, bottino e scambi*

`<namespace>/loot_removals/*.json`

Un file qui modifica una loot table già esistente, che sia di vanilla o di un mod: toglie voci, cambia il loro peso, la quantità o l'oggetto, modifica un pool, oppure svuota la tabella, senza sostituirla come fa un file in `loot_tables/`. Un file può indicare più tabelle con `target` e `targetType` (le stesse chiavi di [Iniezioni di loot](#iniezioni-di-loot)), e più file per la stessa tabella si applicano tutti.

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

| Chiave       | Valore                                                 | Cosa fa                                                                                                                                                                                                                                                  |
| ------------ | ------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | elenco di stringhe                                     | Id di mod, namespace di pacchetti o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                               |
| `target`     | stringa o elenco di stringhe                           | Le tabelle modificate dal file: un id di tabella (un nome senza namespace riceve `minecraft:`), `@namespace` per ogni tabella di quel namespace, o `/regex/`, confrontata con l'intero `namespace:path`. Richiesta a meno che non sia dato `targetType`. |
| `targetType` | stringa                                                | `chest`, `block`, `entity` o `fishing`: solo tabelle di quel tipo. Con `target` servono entrambi. `gift`, `barter` e `archaeology` non corrispondono a nulla su questa versione. Un altro valore ignora il file                                          |
| `clear`      | booleano, predefinito `false`                          | `true`: rimuove tutti i pool. La tabella resta vuota e ogni altra chiave viene ignorata. `false`: i pool restano come scritti.                                                                                                                           |
| `entries`    | array di `{pool, entry}` o `{pool, item o entry, set}` | `{pool, entry}` rimuove la voce `entry` dal pool `pool`. Un oggetto con `set` modifica invece le voci, vedi sotto.                                                                                                                                       |
| `items`      | array di id di oggetti o di oggetti                    | Rimuove ogni voce di quell'oggetto, in ogni pool. Un oggetto permette di verificare l'oggetto con più precisione, vedi sotto.                                                                                                                            |
| `pools`      | array di oggetti                                       | Modifica direttamente un pool, vedi sotto.                                                                                                                                                                                                               |
| `replace`    | oggetto, da id a id                                    | Ogni voce del primo oggetto, in ogni pool, diventa il secondo. Peso, qualità, funzioni, condizioni e nome della voce restano.                                                                                                                            |

Un oggetto `items` accetta queste chiavi, e una voce che non ne verifica nessuna viene ignorata:

| Chiave                 | Valore                               | Cosa verifica                                                                                                     |
| ---------------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------- |
| `id`                   | id di oggetto                        | L'oggetto è questo                                                                                                |
| `enchanted`, `damaged` | booleano                             | La pila è, o non è, incantata o danneggiata                                                                       |
| `nbt` o `component`    | oggetto o stringa NBT                | La pila porta questi tag. Le due chiavi significano lo stesso su questa versione, e darle entrambe ignora la voce |
| `allOf`, `anyOf`       | elenco non vuoto di forme di oggetto | Tutte, o almeno una, delle forme corrispondono. Una forma è un id di oggetto o un oggetto con queste chiavi       |
| `not`                  | una forma di oggetto                 | La forma non corrisponde                                                                                          |

Un oggetto `entries` con `set` modifica le voci che trova e non ne rimuove nessuna. Richiede esattamente uno tra `item` (ogni voce di quell'oggetto) o `entry` (la voce con quel nome), e `pool` è facoltativo: se omesso vale ogni pool:

| Chiave (dentro `set`) | Valore                       | Cosa fa                                                                                                                        |
| --------------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `weight`              | intero da 0 a 1000000        | Il peso della voce                                                                                                             |
| `quality`             | intero da -1000000 a 1000000 | La qualità della voce                                                                                                          |
| `count`               | numero o `{min, max}`        | Una funzione `set_count` aggiunta dopo le funzioni della voce. Una voce che non è una voce di oggetto la ignora, con un avviso |

Un oggetto `pools` richiede `pool` e almeno una delle altre chiavi:

| Chiave       | Valore                       | Cosa fa                                                                 |
| ------------ | ---------------------------- | ----------------------------------------------------------------------- |
| `pool`       | nome del pool                | Il pool da modificare, trovato come lo trova `entries`                  |
| `rolls`      | numero o `{min, max}`        | Sostituisce i tiri del pool                                             |
| `bonusRolls` | numero o `{min, max}`        | Sostituisce i tiri bonus del pool                                       |
| `conditions` | elenco di condizioni di loot | Sostituisce ogni condizione del pool, quindi `[]` non ne lascia nessuna |
| `functions`  | elenco di funzioni di loot   | Aggiunte dopo le funzioni di ogni voce di oggetto del pool              |

- `pool` corrisponde prima al nome di un pool. Se nessun pool ha quel nome, `main` indica il primo pool e `pool<N>` il pool all'indice N, contando da 0.
- `entry` è il nome della voce, cioè il suo id oggetto a meno che la tabella non imposti un `entryName`.
- Un id `items` semplice ignora le funzioni di una voce, quindi la rimuove qualunque siano il conteggio, il danno o l'NBT che avrebbe dato. Un oggetto `items` che verifica `enchanted`, `damaged` o `nbt` può essere giudicato solo sulla pila che una tabella tira, quindi rimuove le pile corrispondenti da ciò che la tabella dà, invece di rimuovere la voce.
- In un file l'ordine è: rimozioni di `entries`, `items`, `replace`, `entries` con `set`, poi `pools`.
- Le rimozioni girano prima di `loot_injections`, quindi un pool iniettato non viene mai rimosso. Una mod che aggiunge alla tabella dopo RDPL mantiene ciò che ha aggiunto.
- Un pool, una voce o un oggetto che non corrisponde a nulla produce un avviso in `rdpl.log`, così il pacchetto continua a funzionare quando una mod viene tolta.
- `lootRemovals` nella configurazione le disattiva. Le loot table sono dati del server, quindi basta il server.
- Per togliere un oggetto dai drop di un mob in base a ciò che indossava o teneva, usa [Drop dei mob](#drop-dei-mob): l'equipaggiamento cade fuori dalla tabella di bottino, quindi `items` qui non può raggiungerlo.

## Nomi delle loot table moderne

*crafting, bottino e scambi*

Le loot table scritte per versioni più recenti di Minecraft usano nomi che la 1.12.2 non ha. RDPL ne registra nove, quindi una tabella del genere, o un pool in un file di `loot_tables/`, `loot_injections/` o `loot_removals/`, si legge come è scritto. I nomi si usano come li usa la versione più recente: le condizioni con `condition`, le voci con `type`, le funzioni con `function`, e le proprietà delle entità dentro `entity_properties`.

```json
{
  "pools": [
    {
      "name": "mypack_rain_only",
      "rolls": 1,
      "conditions": [
        { "condition": "any_of", "terms": [
          { "condition": "weather_check", "raining": true },
          { "condition": "inverted", "term": { "condition": "time_check", "value": { "min": 0, "max": 12000 }, "period": 24000 } }
        ] },
        { "condition": "location_check", "offsetY": 1, "predicate": { "light": { "light": { "min": 0, "max": 7 } } } },
        { "condition": "entity_properties", "entity": "this", "properties": { "distance": { "horizontal": { "min": 0, "max": 20 } }, "slots": { "weapon.mainhand": { "item": "minecraft:bow" } } } }
      ],
      "entries": [
        { "type": "minecraft:alternatives", "children": [
          { "type": "item", "name": "mypack:rain_drop", "conditions": [ { "condition": "weather_check", "thundering": true } ] },
          { "type": "item", "name": "mypack:turnip",
            "functions": [ { "function": "toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
        ] }
      ]
    }
  ]
}
```

Condizioni:

| Nome             | Chiave                                       | Valore                                  | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------- | -------------------------------------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `any_of`         | `terms`                                      | elenco di condizioni                    | Verificata quando almeno un termine è verificato                                                                                                                                                                                                                                                                                                                                                                                                       |
| `all_of`         | `terms`                                      | elenco di condizioni                    | Verificata quando ogni termine è verificato                                                                                                                                                                                                                                                                                                                                                                                                            |
| `inverted`       | `term`                                       | una condizione                          | Verificata quando il termine non lo è                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `weather_check`  | `raining`, `thundering`                      | booleano ciascuno, entrambi facoltativi | Verificata quando pioggia e temporale del mondo sono come indicato. Una chiave omessa non viene controllata                                                                                                                                                                                                                                                                                                                                            |
| `time_check`     | `value`, `period`                            | numero o `{min, max}`; intero           | Verificata quando l'ora del mondo è in `value`. Con un `period` sopra 0 l'ora viene prima ridotta modulo quel periodo, quindi `24000` la rende l'ora del giorno                                                                                                                                                                                                                                                                                        |
| `location_check` | `offsetX`, `offsetY`, `offsetZ`, `predicate` | interi, predefinito `0`; oggetto        | Controlla il blocco nella posizione dell'entità a cui appartiene il bottino, o in quella di chi uccide quando non c'è, spostata dagli offset. Mai verificata quando non c'è né l'una né l'altra. `predicate.light.light` è un numero o `{min, max}` in cui deve stare il livello di luce, e `predicate.fluid.fluids` un elenco di nomi di fluido, uno dei quali il blocco deve contenere. Un altro membro di `predicate` viene ignorato, con un avviso |

Proprietà delle entità, scritte dentro le `properties` di una condizione `entity_properties`:

| Nome       | Valore                                              | Cosa fa                                                                                                                                                                                        |
| ---------- | --------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `distance` | oggetto con `x`, `y`, `z`, `horizontal`, `absolute` | Verificata quando la distanza dall'entità a cui appartiene il bottino a quella da verificare rientra nei limiti. Mai verificata quando la tabella non ha un'entità a cui appartenga il bottino |
| `slots`    | oggetto da nome di slot a predicato di oggetto      | Verificata quando, per ogni nome indicato, almeno uno slot di quel nome contiene un oggetto che corrisponde al predicato. Un nome di slot sconosciuto fa fallire la lettura della tabella      |

I nomi di slot sono `weapon` (uguale a `weapon.mainhand`), `weapon.mainhand`, `weapon.offhand`, `weapon.*`, `armor.head`, `armor.chest`, `armor.legs`, `armor.feet`, `armor.*`, da `hotbar.0` a `hotbar.8`, da `inventory.0` a `inventory.26`, da `enderchest.0` a `enderchest.26`, da `villager.0` a `villager.7`, `horse.saddle` e da `horse.0` a `horse.14`. Un `*` in fondo a un nome (`hotbar.*`, `inventory.*`, `enderchest.*`, `villager.*`, `horse.*`) indica qualsiasi slot di quel gruppo.

Voci, scritte come `type` con o senza `minecraft:`:

| Nome           | Chiavi                                                     | Cosa fa                                                                               |
| -------------- | ---------------------------------------------------------- | ------------------------------------------------------------------------------------- |
| `alternatives` | `children`, `conditions`, `weight`, `quality`, `entryName` | Offre la prima voce figlia le cui condizioni sono verificate, e nessuna dopo di essa  |
| `sequence`     | `children`, `conditions`, `weight`, `quality`, `entryName` | Offre le voci figlie in ordine, fino alla prima le cui condizioni non sono verificate |
| `group`        | `children`, `conditions`, `weight`, `quality`, `entryName` | Offre ogni voce figlia le cui condizioni sono verificate                              |

Ciò che una voce composita offre viene tirato dal pool come le sue altre voci: un'estrazione per tiro, per peso, tra tutto ciò che offre. `weight` vale `1` di predefinito e `quality` `0`. Le `conditions` della voce devono essere verificate prima, e le voci figlie possono essere a loro volta composite.

Funzione:

| Nome              | Chiave    | Valore                              | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | --------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `toggle_tooltips` | `toggles` | oggetto da id di tooltip a booleano | `true` mostra quella parte della descrizione dell'oggetto, `false` la nasconde, cambiando gli `HideFlags` dell'oggetto. Gli id sono `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, e `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents`, `minecraft:jukebox_playable`, che condividono un solo flag. Un altro id viene ignorato, con un avviso |

## Cibi per l'allevamento

*animali*

`<namespace>/breeding/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye:0"], "temptSpeed": 1.2 }
  ]
}
```

| Chiave       | Obbligatorio | Valore                       | Predefinito | Cosa fa                                                                                |
| ------------ | ------------ | ---------------------------- | ----------- | -------------------------------------------------------------------------------------- |
| `entity`     | sì           | nome di registro dell'entità | nessuno     | L'animale, con il suo esatto nome di registro. Le sottoclassi non vengono riconosciute |
| `items`      | sì           | elenco di nomi di oggetti    | nessuno     | I cibi. Un nome di oggetto può terminare con `:meta`                                   |
| `temptSpeed` | no           | numero                       | `1.0`       | Quanto velocemente l'animale segue un giocatore che tiene uno di questi oggetti        |

Questi si aggiungono a ciò che l'animale già accetta. Lo nutrono come fa il proprio cibo: il clic destro innamora un adulto e accelera un cucciolo. Cavalli, asini, muli e lama devono essere domati e adulti, come con una carota d'oro, e il cibo non cura né fa crescere un puledro. Un animale che già segue il proprio cibo (maiale, gallina, mucca, pecora, mucca fungo, coniglio, ocelot) segue anche un giocatore che tiene in mano questi oggetti, alla velocità `temptSpeed`; gli altri non iniziano a seguire. Un animale di una mod funziona tramite il suo id, a meno che la sua classe non decida da sé il proprio cibo.

## Drop dei mob

*crafting, bottino e scambi*

`<namespace>/mob_drops/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Un file toglie oggetti con nome da ciò che i mob indicati lasciano cadere quando muoiono, comunque ci siano arrivati (una loot table oppure un equipaggiamento indossato e tenuto in mano), e aggiunge pile. Una regola può dipendere da ciò che tiene chi uccide, dal tipo di danno che ha ucciso il mob, e dal fatto che il mob abbia già lasciato cadere un oggetto. Senza un file non viene tolto né aggiunto nulla.

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray", "#water_creature", "team:Red", "tag:boss"],
  "includeVariants": false,
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:skull:0", "count": 1, "chance": 1.0, "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"] }
  ]
}
```

Un'aggiunta può anche dipendere dal giocatore che uccide e scalare con Saccheggio:

```json
{
  "entities": ["minecraft:zombie"],
  "ranks": ["mypack:elite"],
  "where": { "dimensions": ["overworld"] },
  "adds": [
    { "item": "mypack:coin", "count": 1, "looting": 1, "playerOnly": true, "advancement": "mypack:knight", "tag": "guard", "killerWears": ["mypack:helm"], "runs": "mypack:paid" }
  ]
}
```

Un secondo file dà a uno scheletro wither la sua testa, a meno che ne abbia già lasciata una:

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "adds": [
    { "item": "minecraft:skull:1", "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:skull:1"] },
    { "item": "mypack:fragment", "chance": 1.0, "unlessDropped": ["minecraft:skull:1"] }
  ]
}
```

Un file può scambiare un drop con un altro, e un'aggiunta può dipendere da un drop già presente, dare esperienza o chiedere la Fortuna di chi uccide:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow:0": "mypack:flint_arrow" },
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

| Chiave                                                                                                         | Obbligatorio                | Valore                                                                                | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                       |
| -------------------------------------------------------------------------------------------------------------- | --------------------------- | ------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                                     | no                          | elenco di stringhe                                                                    | nessuno     | Id di mod, namespace di pacchetti o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                    |
| `entities`                                                                                                     | sì                          | elenco di nomi, categorie, squadre o tag di entità                                    | nessuno     | I mob a cui si applica il file, vanilla o di una mod qualsiasi: id, una categoria (`#monster`, `#creature`, `#ambient`, `#water_creature`, oppure `#skeleton` per ogni tipo di scheletro), `team:<team>` per i membri di una squadra dello scoreboard, `tag:<tag>` per le entità con quel tag di comando.     |
| `includeVariants`                                                                                              | no                          | booleano                                                                              | `false`     | `true`: una variante di entità conta anche come l'entità su cui si basa, quindi una variante di `minecraft:zombie` prende la regola elencata per lo zombie. `false`: conta solo l'id esatto                                                                                                                   |
| `strip`                                                                                                        | no                          | elenco di id di oggetti (`id:meta`), oppure `#` e un nome del dizionario dei minerali | nessuno     | Tolti dai drop di quei mob                                                                                                                                                                                                                                                                                    |
| `stripTagged`                                                                                                  | no                          | booleano                                                                              | `false`     | `true`: una pila con NBT diverso dal danno (incantata, con nome) viene rimossa dal bottino, come fa `strip`. `false`: viene tenuta                                                                                                                                                                            |
| `replace`                                                                                                      | no                          | oggetto, da oggetto a oggetto                                                         | nessuno     | Ogni drop del primo oggetto (`id` o `id:meta`; senza meta qualsiasi meta corrisponde) diventa il secondo oggetto, mantenendo la sua quantità. Quando il nuovo oggetto ha sottotipi, si mantiene anche il meta del drop. Viene eseguito dopo `strip` e prima di `adds`. Un file con il solo `replace` è valido |
| `except`                                                                                                       | no                          | elenco di nomi, categorie, squadre o tag di entità                                    | nessuno     | Mob che il file lascia fuori anche se `entities` li nomina, nelle stesse forme                                                                                                                                                                                                                                |
| `adds`                                                                                                         | no                          | elenco di oggetti                                                                     | nessuno     | Pile aggiunte ai drop, in ordine                                                                                                                                                                                                                                                                              |
| `adds[].item`                                                                                                  | sì, tranne con `experience` | id di oggetto, `id:meta`                                                              | nessuno     | Ciò che viene aggiunto                                                                                                                                                                                                                                                                                        |
| `adds[].count`                                                                                                 | no                          | intero, o `{min, max}`                                                                | `1`         | La dimensione della pila                                                                                                                                                                                                                                                                                      |
| `adds[].chance`                                                                                                | no                          | decimale da 0 a 1                                                                     | `1.0`       | Tirato una volta per uccisione                                                                                                                                                                                                                                                                                |
| `adds[].killerHolds`                                                                                           | no                          | elenco di id di oggetti o `#` e un nome del dizionario dei minerali                   | nessuno     | La mano principale di chi uccide tiene uno di questi                                                                                                                                                                                                                                                          |
| `adds[].damageTypes`                                                                                           | no                          | elenco di nomi di fonte di danno                                                      | nessuno     | Il danno che ha ucciso il mob è uno di questi. Il danno dei fuochi d'artificio è `fireworks`, il danno istantaneo e la vita istantanea sui non morti `magic`                                                                                                                                                  |
| `adds[].requireAll`                                                                                            | no                          | booleano                                                                              | `false`     | Con `false` basta uno tra `killerHolds` e `damageTypes`; con `true` servono entrambi. Senza nessuno dei due l'aggiunta vale sempre                                                                                                                                                                            |
| `adds[].unlessDropped`                                                                                         | no                          | elenco di id di oggetti (`id:meta`; senza meta qualsiasi meta corrisponde)            | nessuno     | L'aggiunta viene saltata se i drop, comprese le aggiunte precedenti, contengono già uno di questi                                                                                                                                                                                                             |
| `adds[].ifDropped`                                                                                             | no                          | elenco di id di oggetti (`id:meta`; senza meta qualsiasi meta corrisponde)            | nessuno     | L'aggiunta si applica solo quando i drop, comprese le aggiunte precedenti, contengono almeno uno di questi                                                                                                                                                                                                    |
| `adds[].experience`                                                                                            | no                          | numero o `low-high`                                                                   | nessuno     | Sfere di esperienza generate sul mob quando l'aggiunta si applica, estratte in modo uniforme nell'intervallo. Senza `item`, l'aggiunta dà solo l'esperienza. `chance`, le condizioni di uccisione e `runs` valgono come per un oggetto. `count` e `looting` cambiano solo l'oggetto                           |
| `when`                                                                                                         | no                          | oggetto                                                                               | nessuno     | Giudica il mob dove si trova: le chiavi di mondo come per `where`, più `script`, che vede il mob come `entity`. Le chiavi che servono un giocatore, come `advancement` o uno stato, non vengono verificate per un mob. Un mob che non la supera viene saltato dal file                                        |
| `ranks`                                                                                                        | no                          | elenco di nomi di grado                                                               | qualsiasi   | Il file si applica solo a un mob di uno di questi [gradi](05-creatures-and-hazards-1.md#ranghi-dei-mob). Se assente, vale per ogni mob, con o senza grado                                                                                                                                                     |
| `where`                                                                                                        | no                          | oggetto                                                                               | nessuno     | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificati sul mob. Se assente, vale ovunque. Ammesso anche in un'aggiunta                                                                                                                                                                  |
| `adds[].killerWears`                                                                                           | no                          | elenco di id di oggetti o nomi del dizionario dei minerali con `#`                    | nessuno     | Chi uccide, un giocatore, ne indossa uno in uno slot armatura o in uno slot di Baubles. Si aggiunge a `killerHolds`: devono valere entrambi                                                                                                                                                                   |
| `adds[].advancement`                                                                                           | no                          | `namespace:path`                                                                      | nessuno     | L'aggiunta si applica solo quando un giocatore ha ucciso il mob e ha questo progresso                                                                                                                                                                                                                         |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no                          | come in un blocco di ricetta                                                          | nessuno     | Lo stato che il giocatore che uccide deve avere, verificato come per un blocco di ricetta. Un'uccisione da parte di qualunque cosa che non sia un giocatore non lo soddisfa mai                                                                                                                               |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | no                          | decimale                                                                              | nessuno     | L'attributo Fortuna del giocatore che uccide deve essere almeno, o al massimo, questo valore. Un'uccisione da parte di qualunque cosa che non sia un giocatore non lo soddisfa mai                                                                                                                            |
| `adds[].script`                                                                                                | no                          | testo                                                                                 | nessuno     | Testo di script in linea al posto di `adds[].scriptFile`, mai entrambi. Vede `entity`, il mob, con `drops` accanto. Restituire `"cancel"` cancella i drop del mob                                                                                                                                             |
| `script`, `scriptFile`, `args`, `include`                                                                      | no                          | come di consueto                                                                      | nessuno     | Uno script per l'intero file, eseguito dopo le rimozioni e le aggiunte: [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione)                                                                                                                                                    |
| `adds[].scriptFile`                                                                                            | no                          | `scripts/<nome>.js`                                                                   | nessuno     | Un file di script eseguito allo stesso modo di `adds[].script`, al suo posto                                                                                                                                                                                                                                  |
| `adds[].args`                                                                                                  | no                          | oggetto                                                                               | nessuno     | I valori che lo script legge come `args`. Un valore che non è un oggetto viene registrato nel log e ignorato                                                                                                                                                                                                  |
| `adds[].include`                                                                                               | no                          | `scripts/<nome>.js` o un elenco di essi                                               | nessuno     | File di script che girano per primi, nello stesso ambito dello script                                                                                                                                                                                                                                         |
| `adds[].runs`                                                                                                  | no                          | id di funzione                                                                        | nessuno     | Una funzione eseguita ogni volta che l'aggiunta si applica, come il giocatore che uccide, oppure sul mob quando nessun giocatore lo ha ucciso                                                                                                                                                                 |
| `adds[].looting`                                                                                               | no                          | int                                                                                   | `0`         | Oggetti extra aggiunti per ogni livello di Saccheggio sull'arma di chi uccide                                                                                                                                                                                                                                 |
| `adds[].playerOnly`                                                                                            | no                          | booleano                                                                              | `false`     | `true`: l'aggiunta si applica solo quando un giocatore ha ucciso il mob, quindi un'uccisione con `/kill`, il fuoco o un altro mob non aggiunge nulla                                                                                                                                                          |

- L'equipaggiamento cade solo quando un giocatore ha ucciso il mob o la probabilità di drop dello slot è sopra 1, quindi un pack che toglie la spada di uno scheletro la vede sparire solo in quel caso.
- Prima girano le rimozioni, poi le aggiunte in ordine, dopo i drop propri del mob e dopo i drop di grado.
- Un file può anche avere un suo `script` o `scriptFile`, che gira dopo gli strip e le aggiunte. Uno script lì che restituisce `"cancel"` cancella tutti i drop di quel mob. L'intero contratto degli script è in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).
- `mobDrops` nella configurazione spegne la cartella. I drop sono dati del server, quindi basta il server.

## Bottino dei giocatori

*crafting, bottino e scambi*

`<namespace>/player_loot/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Vanilla 1.12 non dà ai giocatori alcuna loot table: alla morte cade solo l'inventario, e non c'è un nome di tabella che un pack possa sovrascrivere. RDPL ne aggiunge una, estratta quando un giocatore muore:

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
| `requires`            | no                 | elenco di stringhe                      | nessuno     | ID di mod, namespace del pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                 |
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

`add` lascia cadere gli oggetti della tabella insieme all'inventario: usalo per le taglie. `replace` scarta l'inventario e lascia cadere solo ciò che la tabella estrae. Una voce `replace` non scarta mai un oggetto [legato all'anima](#oggetti-legati-allanima).

Con `rollOnKeepInventory` impostato a `false`, le morti sotto `keepInventory` (e le morti da spettatore, che mantengono sempre l'inventario) non estraggono nulla. Impostarlo a `true` mantiene costose le morti nei mondi con inventario mantenuto.

Più file si sommano, ciascuno valutato per conto suo. Se una qualsiasi voce applicabile è `replace`, l'inventario viene svuotato una sola volta prima dell'estrazione, quindi una voce `add` accanto ad essa viene comunque applicata.

La tabella è una normale loot table cercata per nome: può stare nel pack in `loot_tables/entities/player.json`, essere una qualsiasi tabella di vanilla o di una mod, ed essere raggiunta da `loot_injections`. Contesto del bottino: il giocatore che muore è l'entità depredata, l'uccisore (se c'è) è il giocatore che uccide, e la fonte del danno è impostata; `killed_by_player`, `entity_properties`, `random_chance_with_looting`, `looting_enchant` e `quality` si comportano tutti normalmente.

Una funzione di bottino è propria di RDPL, utilizzabile in qualsiasi tabella con un'entità depredata: `rdpl:killed_name` dà all'oggetto lasciato il nome della vittima. `format` modella il nome visualizzato (`%s` è la vittima, per impostazione predefinita solo il nome), e `tag` scrive invece il nome semplice in una chiave stringa NBT per gli oggetti che lo leggono da soli.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "Teschio di %s" } ] }
```

Due condizioni del bottino sono proprie di RDPL, utilizzabili in ogni pool o voce di qualsiasi tabella:

```json
{ "item": "mypack:crest", "weight": 1,
  "conditions": [
    { "condition": "rdpl:standing", "advancement": "mypack:knight", "tag": "guard", "notTeam": "red" },
    { "condition": "rdpl:where", "dimensions": ["overworld"], "biomes": ["minecraft:plains"] }
  ] }
```

Un file `loot_injections`, un file `block_drops`, un file `mob_drops` e un file `player_loot` accettano anch'essi un oggetto `where` con le stesse chiavi, così il pool iniettato o la regola si applica solo in quel luogo; senza `where` si applica ovunque, come prima.

| Condizione      | Chiavi                                                                                                                 | Cosa fa                                                                                                                                                                                                                                                                                                  |
| --------------- | ---------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:standing` | `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | Vale quando il giocatore del contesto di bottino soddisfa la posizione, verificata come per il vincolo di una ricetta: l'uccisore quando un giocatore ha ucciso l'entità saccheggiata, altrimenti il giocatore per cui viene tirata la tabella, come quello che apre una cassa. Senza giocatore fallisce |
| `rdpl:where`    | `dimensions`, `environments`, `seasons`, `biomes`, `structures`                                                        | Vale quando il luogo del contesto di bottino rientra in ogni chiave indicata. Il luogo è quello dell'entità saccheggiata, altrimenti quello del giocatore; senza nessuno dei due, una chiave che richiede una posizione fallisce, e `dimensions` e `seasons` vengono comunque verificate                 |

Una voce con script gira dopo la sua tabella, se ne ha una, e uno script che restituisce `"cancel"` cancella i drop di quella morte, come per un drop di mob. L'intero contratto degli script è in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

**Mod delle tombe.** Gli oggetti estratti si uniscono ai normali drop della morte prima che una mod delle tombe li legga, quindi finiscono nella tomba con tutto il resto (`replace` mette nella tomba il contenuto della tabella al posto dell'inventario). Vale per Gravestone, GraveStone Mod, Corail Tombstone e qualsiasi altra mod che lavori a partire dall'elenco dei drop della morte. Non serve alcuna configurazione.

`dropLoose` aggira del tutto l'elenco dei drop: gli oggetti vengono messi direttamente nel mondo, quindi le mod delle tombe non li vedono mai: l'inventario va nella tomba, gli oggetti della tabella restano a terra per l'uccisore. Usalo per il bottino che spetta all'uccisore e non alla tomba della vittima. Senza una mod delle tombe cambia poco. Attenzione: gli oggetti esistono prima che qualcosa più a valle possa annullare i drop, quindi le voci che non devono sopravvivere a una morte annullata dovrebbero lasciarlo a `false`.

Imposta `playerLoot` nella categoria di configurazione `data` su `false` per disattivare del tutto la cartella.

## Oggetti legati all'anima

*crafting, bottino e scambi*

`<namespace>/soulbound/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Ogni file imposta una marcatura: con un incantesimo, una lista di oggetti o un booleano nel tag dello stack, quindi in ogni file va esattamente uno tra `enchantment`, `items` e `nbt`. Un file senza nessuno dei tre, o con più di uno, viene registrato nel log e saltato.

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
| `requires`                                                                  | no         | elenco di stringhe            | nessuno                                             | ID di mod, namespace del pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                            |
| `enchantment`                                                               | uno di tre | ID dell'incantesimo           |                                                     | Qualsiasi incantesimo registrato: uno del pack, di vanilla o di un altro mod. Uno stack con l'incantesimo a livello 1 o superiore viene marcato. Un id sconosciuto viene registrato una volta sola e il file viene saltato al momento dell'uso                                                                    |
| `items`                                                                     | uno di tre | lista di ID di oggetti        |                                                     | Marcati qualunque siano i loro tag. Su 1.12.2 `:meta` e `:*` dopo l'id funzionano come in `tooltips`                                                                                                                                                                                                              |
| `nbt`                                                                       | uno di tre | nome del tag                  |                                                     | Marcato quando il tag radice dello stack ha quel booleano come vero                                                                                                                                                                                                                                               |
| `loseChance`                                                                | no         | da 0 a 1                      | `0`                                                 | Probabilità per morte che la marcatura venga persa: un livello per `enchantment` (l'ultimo livello rimuove l'incantesimo), il flag per `nbt`. Le marcature di `items` non si possono perdere, quindi la chiave viene ignorata lì con una riga di log. 0 mai, 1 sempre, i valori intermedi non vengono arrotondati |
| `rollOnKeepInventory`                                                       | no         | booleano                      | `false`                                             | Con `true` la probabilità viene tirata in una morte che ha mantenuto l'inventario (regola keepInventory o spettatore); con `false` viene saltata. Stesso nome e stesso predefinito di `player_loot`                                                                                                               |
| `graves`                                                                    | no         | `player` o `grave`            | `player`                                            | `player`: l'oggetto non arriva mai alla lista dei drop, quindi nessun mod delle tombe lo vede. `grave`: viaggia con i drop; un mod delle tombe che lo prende o lo rimuove lo tiene, altrimenti torna al giocatore                                                                                                 |
| `loseFirst`                                                                 | no         | booleano                      | `false`                                             | `false`: l'oggetto torna in questa morte e ricompare senza la marcatura persa. `true`: il tiro avviene per primo, e un oggetto che ha perso tutta la marcatura cade come qualsiasi altro oggetto                                                                                                                  |
| `keepVanishing`                                                             | no         | booleano                      | `false`                                             | `false`: un oggetto con la Maledizione del vanishing scompare ancora, come in vanilla. `true`: vince la marcatura                                                                                                                                                                                                 |
| `tooltip`                                                                   | no         | chiave lang o testo semplice  | `rdpl.tooltip.soulbound` (legge "Legato all'anima") | La riga mostrata. Una stringa vuota non ne mostra nessuna. Una chiave lang quando un file lang caricato la contiene, altrimenti testo semplice, come fa `tooltips`                                                                                                                                                |
| `advancement`                                                               | no         | `namespace:path`              | nessuno                                             | Il progresso che il giocatore che muore deve avere perché questo segno mantenga qualcosa. Senza di esso il segno non si applica a quel giocatore                                                                                                                                                                  |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no         | come in un vincolo di ricetta | nessuno                                             | La posizione che il giocatore che muore deve avere perché questo segno mantenga qualcosa, verificata come per un vincolo di ricetta. `tag` accetta un nome o una lista. Un segno che non si applica al giocatore non segna nulla in quella morte                                                                  |
| `baubles`                                                                   | no         | booleano                      | `false`                                             | `true`: anche un oggetto segnato indossato in uno slot Baubles viene mantenuto e torna nello stesso slot al respawn, se è libero. Richiede Baubles; senza, la chiave non fa nulla                                                                                                                                 |

Più marcature su uno stack: è marcato se una voce corrispondente lo riguarda. `graves` è `player` se una voce corrispondente lo dice. Ogni voce corrispondente `enchantment` o `nbt` tira la sua probabilità. Compare una riga di tooltip per ogni `tooltip` diverso e non vuoto delle voci corrispondenti.

**Ad ogni morte.** Con `graves` su `player`, il valore predefinito, gli oggetti marcati escono dall'inventario all'inizio della morte, prima che li legga un altro mod o la lista dei drop, e tornano al giocatore al respawn. Se un altro mod annulla la morte, come fa un effetto simile al totem, gli oggetti tornano nell'inventario.

**Perdere la marcatura.** Con `loseFirst` su `false`, una marcatura persa tiene comunque l'oggetto per quella morte, e l'oggetto torna senza marcatura. Con `loseFirst` su `true`, il tiro viene prima, e un oggetto che perde tutta la marcatura cade come qualsiasi altro oggetto.

**Tombe.** Con `graves` su `grave`, gli oggetti marcati entrano nei drop con tutto il resto. Gli oggetti che un mod delle tombe prende restano con lui, e il resto torna al giocatore al respawn.

**keepInventory e spettatori.** Vanilla tiene tutto in queste morti, quindi non si sposta nulla. Una probabilità viene tirata in queste morti solo se `rollOnKeepInventory` è vero.

**Replace.** Una voce `replace` in [Bottino dei giocatori](#bottino-dei-giocatori) non scarta mai un oggetto legato all'anima.

**Maledizione del vanishing.** Vanilla distrugge un oggetto con la Maledizione del vanishing prima che esistano i drop, quindi un oggetto con quella maledizione prende sempre la modalità `player` quando `keepVanishing` è vero, qualunque cosa dica `graves`. Con `keepVanishing` falso scompare come in vanilla.

**Condizioni.** Un segno con `advancement` o con una chiave di posizione viene verificato sul giocatore che muore a ogni passo della morte. Il tooltip controlla il giocatore che tiene in mano la pila, e controlla il progresso e le righe dello scoreboard come le conosce il client. I tag dello scoreboard non vengono inviati a un client, quindi un segno condizionato da `tag` non mostra una riga di tooltip lì, anche se il server mantiene comunque l'oggetto.

**Cosa non raggiunge.** Gli oggetti fuori dall'inventario vanilla vengono raggiunti solo negli slot dei Baubles, e solo da un segno con `baubles` impostato a `true`.

**Config.** Imposta `soulbound` nella categoria di config `data` su `false` per spegnere la funzione: nessun file viene letto, niente viene mantenuto e nessun tooltip viene mostrato. Il tooltip è `false` anche quando `vanillaClients` è `true`, e richiede la mod sul client. Le marcature funzionano anche solo sul server con client vanilla.

## Varietà del cibo

*crafting, bottino e scambi*

`<namespace>/diets/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e conta un solo file: se ce n'è più di uno, si usa il primo caricato e gli altri vengono registrati nel log e ignorati.

Di norma un cibo sazia sempre allo stesso modo, quante volte lo mangi. Un file qui fa sì che un cibo già presente tra gli ultimi pasti di un giocatore sazi meno e che una dieta varia sazi di più. Senza file non cambia nulla e non si tiene traccia di niente.

```json
{
  "requires": [],
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#listAllmeatraw"],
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
| `groups`      | no           | elenco di testi                         | nessuno     | ID di oggetti o nomi `#ore`; un cibo che corrisponde conta come quella voce, quindi un nome di minerale è un solo cibo; vale la prima corrispondenza                                                                                                                                                                                                                                                                                                                  |
| `exempt`      | no           | elenco di testi                         | nessuno     | Id di oggetto o nomi `#ore`; un cibo che corrisponde a una voce viene lasciato stare: non viene ricordato né contato, e il suo effetto non cambia mai. Ha la precedenza su `groups`                                                                                                                                                                                                                                                                                   |
| `effects`     | no           | elenco di oggetti                       | nessuno     | Dentro un oggetto `variety`: effetti di pozione dati dopo ogni pasto finché quel livello è il più alto raggiunto dal giocatore. Ognuno ha `potion`, `duration` in tick (predefinito `1200`), `amplifier`, `ambient` e `showParticles` (predefinito `false`)                                                                                                                                                                                                           |
| `runs`        | no           | id di funzione                          | nessuno     | Dentro un oggetto `variety`: una funzione eseguita come il giocatore al pasto che lo porta in quel livello da sotto, una volta per ogni passaggio                                                                                                                                                                                                                                                                                                                     |
| `script`      | no           | testo                                   | nessuno     | Dentro un oggetto `variety`: testo di script in linea, eseguito con `runs` nello stesso pasto, una volta per attraversamento. Mai con `scriptFile` nello stesso grado                                                                                                                                                                                                                                                                                                 |
| `scriptFile`  | no           | `scripts/<nome>.js`                     | nessuno     | Dentro un oggetto `variety`: un file di script eseguito allo stesso modo di `script`                                                                                                                                                                                                                                                                                                                                                                                  |
| `args`        | no           | oggetto                                 | nessuno     | Dentro un oggetto `variety`: i valori che lo script legge come `args`. Un valore che non è un oggetto viene registrato nel log e ignorato                                                                                                                                                                                                                                                                                                                             |
| `include`     | no           | `scripts/<nome>.js` o un elenco di essi | nessuno     | Dentro un oggetto `variety`: file di script che girano per primi, nello stesso ambito dello script                                                                                                                                                                                                                                                                                                                                                                    |
| `keepOnDeath` | no           | oggetto                                 | nessuno     | Quando un giocatore rinasce dopo la morte, il nuovo giocatore riceve fame e saturazione del vecchio, ciascuna limitata all'intervallo `hunger` o `saturation`, una coppia `[min, max]` tra 0 e 20 che per impostazione predefinita è `[0, 20]`. Senza la chiave resta l'azzeramento di vanilla. Un file che contiene solo questa chiave non è un file di dieta: non imposta la dieta e non conta come l'unico file di dieta. Vale il primo file che imposta la chiave |
| `tooltip`     | no           | booleano                                | `false`     | `true`: ogni cibo mostra una riga in più nel suo tooltip: se il giocatore lo ha già mangiato, se non lo ha mai mangiato, oppure se il cibo non conta. Il pack deve essere presente anche sul client. `false`: i tooltip del cibo restano come sono                                                                                                                                                                                                                    |
| `messages`    | no           | oggetto                                 | —           | Barra delle azioni dopo un pasto: `repeat` se il moltiplicatore di ripetizione è sotto 1, `variety` se sopra; testo, chiave o `""`; predefiniti `rdpl.diet.*`                                                                                                                                                                                                                                                                                                         |
| `requires`    | no           | elenco di stringhe                      | nessuno     | Id di mod, namespace di pack od opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                                                                                                                                                                                |

Un valore errato scrive nel log un errore con il nome del file, e quel file viene saltato. Una pozione che non esiste viene saltata quando si dà l'effetto. `runs` scatta di nuovo se dei pasti escono dalla memoria, il giocatore scende sotto il livello e lo raggiunge ancora. Una voce di `exempt` che non corrisponde a nulla scrive nel log un avviso con il nome del file e della voce, e viene saltata solo quella; il resto del file viene caricato.

Ovunque si legga una condizione di squadra o di punteggio, come il `when` di una carta, un varco o una ricompensa di cuori guadagnati, accanto vale anche `dietAtLeast` (intero ≥ 1): è vera finché i pasti ricordati del giocatore contengono almeno altrettanti cibi diversi, con i `groups` applicati. Aggiungi `"dietCount": "lifetime"` accanto per contare ogni cibo diverso che il giocatore ha mai mangiato, invece dei soli pasti ricordati; `"dietCount": "memory"` è il predefinito e il vecchio comportamento. Senza un file di Varietà del cibo non è mai soddisfatta e il log riporta un errore.

Quando un giocatore finisce di mangiare, la fame e la saturazione che il cibo ha davvero ripristinato (dopo il limite proprio di vanilla) vengono moltiplicate per un unico numero: la voce di `repeat` per quante volte il cibo è già tra i pasti ricordati (nessuna è la 1ª voce), per il livello di `variety` con il `distinct` più grande raggiunto, in qualunque posizione stia nel file. `distinct` conta i cibi diversi tra i pasti ricordati, compreso questo, dopo aver ridotto l'elenco a `memory`. Il guadagno di fame è arrotondato a mezze cosce intere e il nuovo livello di fame resta tra 0 e 20; la saturazione è scalata allo stesso modo e non supera mai il nuovo livello di fame. Con l'esempio qui sopra, una seconda mela di fila ripristina la metà, e il quarto cibo diverso in memoria ripristina 1,25 volte tanto.

Conta ogni cibo, di vanilla, di una mod o di un pack, anche uno impostato tramite `overrides`. Un cibo che dà 1 o più punti fame viene sempre ricordato, anche quando il giocatore è già sazio e non viene ripristinato nulla, quindi una mela d'oro mangiata a fame piena conta. Un cibo che non dà punti fame conta solo se il pasto aumenta la fame o la saturazione; pozioni e latte non contano mai. Conta anche la torta, una fetta per pasto, come il cibo `minecraft:cake`, e così anche un blocco torta di una mod che estende quello vanilla; `groups` ed `exempt` si applicano a essa tramite il suo oggetto. Un oggetto che non è un cibo, una torta o un cibo creato con un override non conta mai, qualunque cosa ripristini. La riga `tooltip` segue la stessa regola, quindi compare su torta e cibi da override e su nessun altro. I pasti sono salvati per giocatore e sopravvivono a morte e riavvii.

Oltre ai pasti ricordati, ogni giocatore ha un elenco a vita: ogni cibo diverso che ha mai mangiato, con `groups` e `exempt` applicati, mai ridotto da `memory`. Sopravvive a morte e riavvii. Un giocatore il cui salvataggio precede l'elenco lo riceve riempito una sola volta, dai suoi pasti ricordati. L'elenco viene letto solo dove un pack lo chiede con `dietCount` `lifetime`, in una ricompensa o perdita di cuori e in ogni `dietAtLeast`; `repeat` e `variety` usano sempre i pasti ricordati.

Un cibo con varianti, come la mela d'oro, conta ogni variante come un cibo a sé.

## Villici e scambi

*crafting, bottino e scambi*

`<namespace>/villagers/*.json`

Il percorso del file è il nome di registro della professione, quindi `mypack/villagers/jeweller.json` registra `mypack:jeweller`, che uno scambio indica poi in `profession`.

```json
{
  "careers": ["gem_cutter", "appraiser"],
  "texture": "mypack:textures/entity/villager/jeweller.png",
  "zombieTexture": "mypack:textures/entity/zombie_villager/jeweller.png"
}
```

| Chiave          | Obbligatorio | Valore                 | Predefinito                 | Cosa fa                                                                                 |
| --------------- | ------------ | ---------------------- | --------------------------- | --------------------------------------------------------------------------------------- |
| `careers`       | sì           | elenco di nomi         | nessuno                     | I mestieri che questa professione offre. Una professione senza mestieri viene rifiutata |
| `texture`       | no           | percorso della texture | il villico di vanilla       | L'aspetto del villico                                                                   |
| `zombieTexture` | no           | percorso della texture | il villico zombi di vanilla | L'aspetto una volta trasformato in zombi                                                |

### Scambi

*villici e scambi*

`<namespace>/trades/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "career": "gem_cutter",
      "level": 1,
      "maxUses": 12,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:gold_nugget", "min": 1, "max": 2 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Chiave         | Obbligatorio | Valore                 | Predefinito | Cosa fa                                          |
| -------------- | ------------ | ---------------------- | ----------- | ------------------------------------------------ |
| `profession`   | sì           | nome della professione |             | Di chi è questo scambio                          |
| `career`       | sì           | nome del mestiere      |             | Quale mestiere al suo interno                    |
| `level`        | no           | intero                 | `1`         | A quale livello di scambio compare               |
| `maxUses`      | no           | intero                 | `12`        | Volte in cui può essere usato prima di bloccarsi |
| `buy`          | sì           | pila                   |             | Ciò che il villico chiede                        |
| `buySecondary` | no           | pila                   | nessuno     | Un secondo oggetto richiesto insieme a `buy`     |
| `sell`         | sì           | pila                   |             | Ciò che il villico dà in cambio                  |

Una pila è `item` con `min` (`1`) e `max` (`min`), quindi un prezzo fisso è semplicemente `min`. Aggiungi `nbt` per chiedere o consegnare una pila con tag:

```json
{ "item": "minecraft:potion", "min": 1, "nbt": "{Potion:\"minecraft:healing\"}" }
```

| Chiave | Obbligatoria | Valore              | Predefinito | Cosa fa                                                                                                                  |
| ------ | ------------ | ------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------ |
| `item` | sì           | nome dell'oggetto   |             | L'oggetto, come `mod:item` o `mod:item:meta`                                                                             |
| `min`  | no           | int                 | `1`         | La quantità, o la quantità minima                                                                                        |
| `max`  | no           | int                 | `min`       | La quantità massima                                                                                                      |
| `nbt`  | no           | testo NBT (`{...}`) | nessuno     | Il tag della pila. Lo stesso testo può seguire il nome dell'oggetto, come `minecraft:potion{Potion:"minecraft:healing"}` |

Ovunque un nome venga letto come pila, un `{...}` dopo di esso imposta il tag della pila, e un vincolo, un combustibile o un altro controllo che confronta pile accetta qualsiasi pila con almeno quei tag, quindi una pila semplice dell'oggetto non conta. Un nome in una pila che non esiste più viene cercato anche tra le rinominazioni del registro.

Un array `clear` accanto a `trades` rimuove gli scambi che un mestiere ha già. Un file può contenere `clear` senza `trades`.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "farmer", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack:library"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#cropPumpkin"] }
  ]
}
```

| Chiave               | Obbligatorio | Valore                 | Predefinito | Cosa fa                                                                                                                               |
| -------------------- | ------------ | ---------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `clear`              | no           | array                  | nessuno     | I mestieri da svuotare, ciascuno come oggetto                                                                                         |
| `clear[].profession` | sì           | nome della professione |             | Di chi rimuovere gli scambi                                                                                                           |
| `clear[].career`     | no           | nome del mestiere      | tutti       | Quale mestiere al suo interno; se omesso, tutti i mestieri della professione                                                          |
| `clear[].level`      | no           | da `1` a `5`           | tutti       | Quale livello di scambio svuotare; se omesso, tutti i livelli                                                                         |
| `clear[].requires`   | no           | elenco di mod          | nessuno     | La voce si applica solo quando questi mod sono caricati, come `requires` altrove                                                      |
| `clear[].sells`      | no           | selettori di oggetti   | nessuno     | Rimuove solo gli scambi il cui oggetto risultato corrisponde; gli altri scambi del mestiere restano                                   |
| `clear[].buys`       | no           | selettori di oggetti   | nessuno     | Rimuove solo gli scambi con un oggetto di prezzo che corrisponde in uno dei due slot di prezzo; gli altri scambi del mestiere restano |

`sells` e `buys` accettano un nome o un elenco di nomi: `mod:item`, `mod:item:meta`, `mod:*` per un'intera mod, `#nomeoredict` e `@tab:Etichetta`. Con entrambi, uno scambio deve corrispondere a entrambi per essere rimosso. Una rimozione con `sells` o `buys` toglie gli scambi corrispondenti dalle liste che il mestiere già ha, entro il `level` e il `career` indicati, e lascia il resto. Un selettore che non corrisponde a nessun oggetto registra una riga con il nome del file e del selettore, e quella voce non rimuove nulla.

Svuotare rimuove gli scambi che il gioco base e altri mod hanno dato al mestiere, dopo che ogni mod ha aggiunto i propri, e prima che venga aggiunto qualsiasi scambio del pacchetto. Gli scambi che un mod aggiunge più tardi, all'avvio del server, non vengono rimossi. I villici che hanno già degli scambi li conservano. Svuotare il livello 1 senza aggiungere nulla lascia un villico che non può commerciare. Gli scambi del pacchetto ora vengono dopo quelli degli altri mod allo stesso livello.

Uno scambio può dipendere anche dal giocatore che apre la finestra. Chi non soddisfa una condizione non vede lo scambio, e gli altri giocatori non ne sono toccati. Tutte le condizioni devono valere insieme, e vengono controllate a ogni apertura della finestra.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "career": "farmer",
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

| Chiave                                 | Obbligatorio | Valore                            | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                        |
| -------------------------------------- | ------------ | --------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                          | no           | `namespace:path`                  | nessuno     | Solo un giocatore con questo progresso vede lo scambio                                                                                                                                                                                                                                         |
| `team`                                 | no           | nome della squadra                | nessuno     | Solo un membro di questa squadra del tabellone vede lo scambio                                                                                                                                                                                                                                 |
| `objective`, `scoreAtLeast`            | no           | testo, intero                     | nessuno     | Solo un giocatore il cui punteggio nell'obiettivo è almeno questo valore vede lo scambio. Servono entrambi, e un giocatore senza punteggio non lo soddisfa                                                                                                                                     |
| `notTeam`, `anyTeam`, `tag`, `scoreOf` | no           | come in un vincolo di ricetta     | nessuno     | `team` accetta anche una lista. `notTeam` nasconde lo scambio a un membro di queste squadre, `anyTeam` (`true`) richiede che il giocatore sia in una squadra, `tag` richiede ogni tag dello scoreboard indicato, e `scoreOf` impostato a `team` legge la riga della squadra del giocatore      |
| `dimensions`                           | no           | elenco di ID o nomi di dimensione | nessuno     | Offerto solo mentre il villico si trova in una di queste dimensioni, per ID o nome, come `-1` o `the_nether`                                                                                                                                                                                   |
| `environments`                         | no           | elenco di nomi di ambiente        | nessuno     | Offerto solo mentre uno di questi ambienti è attivo nella posizione del villico. È una condizione sullo scambio; l'elenco `trades` di un ambiente è un modo separato per dare al villico altri scambi                                                                                          |
| `seasons`                              | no           | elenco di nomi di stagione        | nessuno     | Offerto solo mentre la dimensione del villico è in una di queste stagioni                                                                                                                                                                                                                      |
| `priceScale`                           | no           | oggetto                           | nessuno     | Moltiplica la quantità di `buy` per `clamp(1 + score * perPoint, min, max)`, arrotondata, almeno 1 e al massimo la dimensione della pila. `objective` e `perPoint` sono obbligatori, `min` vale `0.0` per impostazione predefinita e `max` `10.0`, e un giocatore senza punteggio conta come 0 |

`priceScale` cambia solo `buy`, mai `buySecondary`. Il gioco distingue uno scambio condizionale dagli altri scambi del villico in base alla sua professione e ai suoi oggetti (`buy`, `buySecondary` e `sell`, con i loro metadati), quindi usa oggetti che nessun altro scambio di quella professione usa. Due scambi del pack con gli stessi oggetti: il secondo viene saltato e registrato nel log. Lo stesso vale per gli scambi condizionali dentro `trades` di un ambiente, che vengono confrontati solo all'interno di quell'ambiente, quindi due ambienti possono avere ciascuno uno scambio con gli stessi oggetti. I villici i cui scambi sono già stati generati li mantengono.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](03-blocks-and-items-2.md) · [Successivo →](05-creatures-and-hazards-1.md)
