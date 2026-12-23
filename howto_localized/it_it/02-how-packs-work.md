[Indice](../../HOWTO.md#italiano) · [← Precedente](01-getting-started.md) · [Successivo →](03-blocks-and-items-1.md)

# Come funzionano i pack

## Come funzionano le definizioni

*come funzionano i pack*

Le cartelle di un pack fanno due cose: alcune descrivono cose nuove, le altre sostituiscono file che il gioco o una mod ha già, trattate in [Cosa puoi sovrascrivere](#cosa-puoi-sovrascrivere). Per il primo tipo, il percorso è l'identità: un file in `assets/mypack/blocks/ruby_ore.json` registra un blocco chiamato `mypack:ruby_ore`.

La registrazione avviene alla priorità più bassa che Forge offre, quindi se una vera mod registra lo stesso nome, vince la mod e il tuo file viene ignorato. Niente di quanto descritto qui può sostituire una mod.

Quando due pack definiscono lo stesso id, vince l'ultimo pack nell'ordine di caricamento e il log dice quale ha sostituito. I nomi di squadre e obiettivi di punteggio fanno eccezione: viene mantenuto il primo e il log segnala il successivo come errore.

**Dove sta il limite.** Tutto ciò che richiede un'entità blocco, una GUI, un inventario o una logica per tick propria richiede una vera mod. Tutto ciò che non arriva a tanto è alla tua portata.

### Il tuo namespace è la tua mod

*come funzionano le definizioni*

Il namespace che scegli è, a tutti gli effetti pratici, un id di mod. Nulla viene caricato come mod e non compare mai nell'elenco delle mod, ma tutto ciò che legge un id di mod legge il tuo:

- I nomi di registro sono `mypack:ruby_ore`, esattamente come quelli di una mod, e vengono scritti in ogni mondo salvato che li contiene.
- Le whitelist di minerali, biomi, generatori e ricette nei `settings` di un [modello di mondo](06-the-world-1.md#modelli-di-mondo) lo riconoscono, quindi `"oreWhitelist": ["mypack"]` conserva i tuoi minerali e blocca quelli di tutti gli altri.
- `/rdpl which`, `/rdplserver oregen` e i report raggruppano tutti per namespace.
- JEI, il dizionario dei minerali e le ricerche di altre mod lo vedono allo stesso modo.

Quindi scegli un nome all'inizio e non cambiarlo mai. Rinominare un namespace rende orfano tutto ciò che è già stato piazzato in un mondo, come quando una mod cambia il proprio id; è proprio quello che `registry_remap` serve a riparare.

Funziona in entrambe le direzioni: `requires` accetta un namespace di pack tanto quanto l'id di una mod installata, quindi un pack può dipendere da un altro e venire saltato quando questo non è installato.

**Una mod mancante ferma il gioco, come fa la dipendenza di una mod.** Ogni id di mod nominato da un `requires` in qualsiasi punto dei tuoi pack viene passato a Forge come dipendenza di questa mod, prima che si carichi qualsiasi cosa. Se uno non è installato compare la consueta schermata Mod mancanti che indica cosa serve, su un client o su un server dedicato, e nel frattempo non si genera né registra nulla.

Un *pack* mancante è diverso. I namespace dei pack non sono mod, quindi non arrivano mai a quel controllo: la definizione viene saltata, una riga in `logs/rdpl.log` indica cosa mancava e il gioco prosegue. Se un blocco che ti aspettavi non è nella scheda creativa, quella riga del log è il primo posto dove guardare.

`requires` accetta solo id semplici. Non esiste una sintassi per gli intervalli di versione, quindi può dire che una mod deve essere presente ma non quale versione.

I due id propri della mod, `resourcedatapackloader` e `resourcedatapackloader_mixin`, sono riservati. Definire contenuti sotto di essi viene ignorato e registrato nel log, perché rivendicherebbe la proprietà di cose che questa mod registra. Sovrascrivere gli asset della mod stessa resta consentito; è solo registrarvi dei contenuti a non esserlo.

Ogni tabella qui sotto segue le convenzioni di [Come leggere le tabelle](01-getting-started.md#come-leggere-le-tabelle).

La maggior parte delle definizioni accetta anche `requires`, un elenco di id di mod o namespace di pack che devono essere presenti, altrimenti il file viene saltato.

### Opzioni del pack

*come funzionano le definizioni*

Un pack può contenere una cartella `config` accanto ad `assets`, con file JSON di opzioni true/false e i loro valori predefiniti:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Un file con `"hide": true` al livello superiore tiene le opzioni di quel pack fuori dalla schermata delle opzioni e dal file generato, mentre le opzioni continuano a condizionare i contenuti ai loro valori predefiniti. Due casi lo richiedono: contenuti non ancora pronti per essere rilasciati e pack modello, dove le opzioni sono un meccanismo che tiene insieme le definizioni e non una scelta che qualcuno debba fare. Rimuovi la chiave per pubblicarli. Lo stesso vale per singola opzione: `"hide": true` dentro l'oggetto di un'opzione nasconde solo quella, così un pack finito può portare un interruttore per contenuti incompleti, o un varco di modello, senza che nessuno dei due compaia:

    { "enablePackB": { "default": false, "hide": true } }

Poiché un'opzione nascosta non può essere cambiata, una nascosta con valore predefinito true è di fatto forzata a `true`, per contenuti che devono restare collegati al meccanismo delle opzioni ma non sono una scelta.

Un'opzione può anche essere un oggetto con una descrizione, mostrata sotto il suo nome nella schermata delle opzioni:

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

Ogni chiave che un file di opzioni accetta:

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Registers the loser blocks"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| Chiave                        | Obbligatorio | Valore                       | Predefinito                  | Cosa fa                                                                                                                                                                                                                                                                                   |
| ----------------------------- | ------------ | ---------------------------- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| un nome di opzione            | sì           | booleano oppure oggetto JSON |                              | `true`: l'opzione parte con `true` e il suo contenuto è incluso fin dall'inizio. `false`: parte con `false` e il suo contenuto resta escluso finché l'utente non la cambia. Un oggetto contiene le tre chiavi qui sotto                                                                   |
| `hide` al livello superiore   | no           | booleano                     | `false`                      | `true`: tiene le opzioni di questo pack fuori dalla schermata delle opzioni e del tutto fuori dal file generato, mentre continuano a condizionare i contenuti ai loro valori predefiniti. `false`: le opzioni compaiono nella schermata delle opzioni e vengono scritte nel file generato |
| `default`                     | sì           | booleano                     |                              | Il valore dell'opzione finché l'utente non lo cambia. Un oggetto senza un `default` booleano viene ignorato, con un avviso                                                                                                                                                                |
| `hide` dentro un'opzione      | no           | booleano                     | `false`                      | `true`: nasconde quella singola opzione, che quindi non può essere cambiata e resta al valore predefinito. `false` la mostra nella schermata delle opzioni, dove può essere cambiata                                                                                                      |
| `description`                 | no           | stringa                      | nessuno                      | Mostrata sotto il nome dell'opzione nella schermata delle opzioni                                                                                                                                                                                                                         |
| `stages` al livello superiore | no           | oggetto                      | `{"provider": "gamestages"}` | Non è un'opzione: stabilisce dove risiedono gli stage. `provider` è `gamestages` oppure `tags`; vedi il paragrafo qui sotto                                                                                                                                                               |

Il livello superiore `stages` non viene letto come opzione. Decide dove vivono gli stage che usano `hasStage`, `addStage`, `removeStage` e le condizioni di stage. `gamestages`, il valore predefinito, li rende stage di GameStages quando GameStages è installato, così anche i comandi di GameStages e i controlli di stage delle altre mod li vedono. `tags`, o un gioco senza GameStages, li memorizza come tag sul giocatore. Vale il primo pack che imposta `provider`: se un pack successivo ne indica un altro, la voce viene registrata nel log e ignorata, e lo stesso vale per un valore sconosciuto. Il pack radice non viene letto per questa chiave.

All'avvio i file di opzioni del pack diventano un vero file di configurazione di proprietà dell'utente, con il nome del pack, `rdploader/config/PackA.json`, creato con i valori predefiniti del pack e unito agli aggiornamenti del pack, così le nuove opzioni arrivano senza toccare quanto l'utente ha già impostato. Le modifiche si applicano al successivo avvio del gioco, tranne per un'opzione che legge solo un [varco di lingua](04-crafting-loot-and-trade.md#varchi-di-lingua): quella si applica non appena premi Fatto. Le opzioni appartengono solo ai pack con nome, cioè agli zip, poiché il file generato prende il nome dal pack; i file sciolti sotto `rdploader/assets` non hanno un nome di pack e non portano opzioni, quindi comprimi i contenuti sciolti in un pack con nome se serve un interruttore.

Se uno di questi file non è JSON valido, viene riscritto con i valori predefiniti del pack e il tuo vecchio file viene conservato accanto come `<pack>.json.bak`, e il log lo segnala. Anche il file di configurazione della mod viene salvato come backup prima che le chiavi che la mod non usa più vengano rimosse: la prima copia termina in `.bak`, e quelle successive riportano data e ora nel nome, così la prima non viene sovrascritta.

L'elenco `requires` di qualsiasi definizione può poi nominare un'opzione con una voce `config:`: `"requires": ["config:enableTestingContent"]` registra quel contenuto solo mentre l'opzione è true, esattamente come una mod mancante lo farebbe saltare. Un nome semplice controlla il file di ogni pack e tutti i pack che lo definiscono devono concordare; `"config:PackA:enableTestingContent"` indica un solo pack. Un'opzione che nessun pack definisce vale false e viene segnalata con un avviso una sola volta.

Una voce `file:` condiziona l'esistenza di un file o di una cartella nella cartella del gioco, per legare i contenuti a qualcosa fuori dai pack propri di RDPL, come il resource pack di un'altra mod: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` registra il contenuto solo finché quel file esatto è installato. Il percorso è relativo alla cartella del gioco, sempre con barre in avanti, e non può contenere `..`.

Una voce `class:` condiziona la presenza di una classe Java, indicata con il nome completo: `"requires": ["ic2", "class:ic2.core.recipe.MachineRecipeHelper"]` registra il contenuto solo finché quella classe può essere trovata. Distingue due mod che condividono lo stesso id, come IC2 e IC2 Classic, tramite una classe che ha solo una delle due. La classe viene cercata senza eseguirla, e la risposta viene conservata per la sessione.

### Ereditare le definizioni

*come funzionano le definizioni*

La definizione di un blocco o di un oggetto può partire da un'altra dello stesso tipo con `"inherits"`, indicando il nome di registro di una qualsiasi variante, e poi sovrascrivere ciò che differisce:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "meta": 0, "hardness": 4.0 } } }

Il figlio copia ogni statistica del file del genitore e della variante indicata, l'ordine dei file non conta mai, le catene si risolvono partendo dal genitore, e un ciclo o un genitore mancante viene registrato nel log e lascia il figlio com'è scritto. I campi scritti dal figlio sostituiscono il valore ereditato; le proprietà annidate delle varianti si sovrascrivono una per una, ma gli elenchi come `requires` vengono sostituiti per intero, quindi scrivi l'elenco completo che vuoi. I blocchi ereditano solo da blocchi e gli oggetti solo da oggetti.

I file di dimensione e di bioma ereditano allo stesso modo, ma per file e non per variante. `"inherits"` nomina un altro file dello stesso tipo, come `namespace:percorso` o come semplice percorso nello stesso namespace, e il figlio parte da una copia di quello:

    { "inherits": "mypack:ruby_overworld",
      "id": 13,
      "sky": { "fogColor": "112233" } }

Le chiavi scritte dal figlio sostituiscono il valore ereditato, tranne che un oggetto di primo livello come `terrain`, `biomes`, `sky` o `placement` viene unito un livello più in basso: vincono le chiavi del figlio e le altre chiavi del genitore restano. Tutto ciò che sta dentro quelle chiavi, e ogni lista, viene sostituito per intero. `id` e `suffix` non si ereditano mai, quindi un figlio di dimensione ha ancora bisogno di un proprio `id`. `requires` si eredita come ogni lista, perciò per svuotarlo scrivi `"requires": []`. Le catene si risolvono partendo dal genitore, l'ordine dei file non conta mai, e un ciclo o un genitore mancante viene registrato in `rdpl.log` e lascia il figlio com'è scritto. Quando due pack hanno lo stesso nome di file, il pack che lo vince fornisce il genitore. Un bioma che parte da un bioma vanilla usa `baseBiome`; `inherits` nomina solo file di bioma RDPL.

### Modelli di blocchi e oggetti

*come funzionano le definizioni*

Un genitore può essere un puro modello che non entra mai nel gioco, poiché l'ereditarietà legge i file di definizione stessi, non ciò che è stato registrato. Vincola il modello a un'opzione nascosta che resta forzata a `false` e non registrerà nulla, mentre le sue statistiche restano ereditabili:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`assets/jacksmod/blocks/ore_template.json`

```json
{
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "creativeTab": "jacksmod:tab",
  "expDrop": { "min": 2, "max": 5 },
  "requires": ["config:templates"],
  "variants": {
    "ore_template": { "meta": 0, "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`assets/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "meta": 0, "hardness": 4.0 }
  }
}
```

Il modello non si registra mai, mentre `jacks_ore` si registra con il materiale, il suono, lo strumento, la scheda, i drop di esperienza e la resistenza del modello, sovrascrivendo solo la durezza. Il figlio deve scrivere il proprio `requires`, qui svuotato in un elenco vuoto, perché altrimenti eredita quello del genitore e sparirebbe insieme a lui. Un genitore di dimensione o di bioma può essere un modello allo stesso modo, bloccato dalla stessa opzione forzata a `false`; una dimensione modello ha comunque bisogno di un `id`, quindi dagliene uno che nessuna dimensione usa.

## Cosa puoi sovrascrivere

*come funzionano i pack*

- **Qualsiasi cosa nella cartella assets di una mod**, texture, modelli, blockstate, file di lingua, suoni, font, testi splash, libri guida, manuali
- **Progressi e loot table**, lato server, così funzionano anche sui server dedicati
- **Ricette**, sostituisci la ricetta di una mod o aggiungi la tua
- **Modelli di struttura**, i file `.nbt` che le mod usano per gli edifici generati, sotto `<namespace>/structures/`
- **Funzioni**, i file `.mcfunction` sotto `<namespace>/functions/`
- **Ridenominazioni nel registro**, mantieni funzionanti i vecchi mondi quando una mod rinomina un blocco o un oggetto
- **Eliminazioni di ricette**, elimina una ricetta di crafting per nome, namespace o risultato
- **Scambi di ricette**, sostituisci un oggetto con un altro in ogni ricetta di crafting e di fornace che lo usa, vedi [Scambi di ricette](04-crafting-loot-and-trade.md#scambi-di-ricette)
- **Blocchi e oggetti disattivati**, togli dal gioco qualsiasi blocco o oggetto, vedi [Blocchi e oggetti disattivati](04-crafting-loot-and-trade.md#blocchi-e-oggetti-disattivati)
- **Iniezioni di loot**, aggiungi un pool a una loot table invece di sostituire tutta la tabella; un file può contenere `requires`, un elenco di id di mod, namespace di pack od opzioni `config:` che devono essere presenti, altrimenti viene saltato
- **Rimozioni di loot**, togli una voce o un oggetto da una loot table, o svuotala, senza sostituire la tabella
- **Bottino dei giocatori**, tira una loot table quando un giocatore muore, oltre a ciò che portava con sé o al posto di esso
- **Oggetti legati all'anima**, tengono gli oggetti marcati attraverso morte e rinascita
- **Drop dei blocchi**, aggiungi o sostituisci ciò che un blocco rilascia quando un giocatore lo rompe
- **Cibi per l'allevamento**, aggiungi cibi con cui un animale si accoppia e, per alcuni animali, che segue, vedi [Cibi per l'allevamento](04-crafting-loot-and-trade.md#cibi-per-lallevamento)
- **Proprietà di blocchi, oggetti e pozioni esistenti**, durezza, luce, dimensioni delle pile, cibo su qualsiasi cosa, effetti di una pozione, vedi [Override delle proprietà](03-blocks-and-items-2.md#override-delle-proprietà)
- **Mob esistenti**, attributi, compiti, suoni, flag e spawn di un mob che il gioco o una mod ha già, vedi [Modificare un mob esistente](05-creatures-and-hazards-1.md#modificare-un-mob-esistente)
- **Nomi nel dizionario dei minerali, ricette di fornace, tempi di combustione, schede creative ed eventi sonori**

Ognuna di queste cartelle ha anche un interruttore nella configurazione, così un modpack può impostarne uno su `false` senza toccare i pack:

| Opzione            | Categoria  | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------------ | ---------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `load`             | `content`  | `true`      | `true`: registra i blocchi e gli oggetti da `blocks/*.json` e `items/*.json`. `false`: non vengono registrati, i mondi che li contengono perdono dei blocchi; serve un riavvio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `oreDictionary`    | `content`  | `true`      | `true`: applica `oredict/*.json`. `false`: questi file non vengono applicati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `removals`         | `recipes`  | `true`      | `true`: applica `recipe_removals/*.json`. `false`: questi file non vengono applicati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `swaps`            | `recipes`  | `true`      | `true`: applica `recipe_swaps/*.json` e `craft_rules/*.json`. `false`: questi file non vengono applicati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `disableOverrides` | `recipes`  | `false`     | `true`: questa mod non sostituisce né aggiunge ricette, serve solo se un altro coremod è in conflitto sul caricamento delle ricette. `false`: lo fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `lootInjections`   | `data`     | `true`      | `true`: applica `loot_injections/*.json`. `false`: questi file non vengono applicati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lootRemovals`     | `data`     | `true`      | `true`: applica `loot_removals/*.json`. `false`: questi file non vengono applicati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `enchanting`       | `data`     | `true`      | `true`: applica `enchanting/*.json`. `false`: questi file non vengono applicati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `breeding`         | `data`     | `true`      | `true`: applica `breeding/*.json`. `false`: quei file non vengono applicati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `affixes`          | `data`     | `true`      | `true`: applica `affixes/*.json` e `gems/*.json`. `false`: questi file non vengono applicati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `blockDrops`       | `data`     | `true`      | `true`: applica `block_drops/*.json`. `false`: questi file non vengono applicati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `mobDrops`         | `data`     | `true`      | `true`: applica `mob_drops/*.json`. `false`: questi file non vengono applicati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `registryRemaps`   | `data`     | `true`      | `true`: applica i file `registry_remap`, che rinominano una voce del registro, così i mondi salvati prima della rinomina conservano i propri blocchi e oggetti invece di perderli. `false`: questi file non vengono applicati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `foldersOff`       | `content`  | vuoto       | Nomi delle cartelle, uno per riga, i cui file non vengono letti: `blastplaster`, `burn_conversions`, `carries`, `caveregions`, `citymaps`, `columns`, `command_guards`, `commands`, `dice`, `diets`, `dispenser_behaviors`, `dungeons`, `dungeonthemes`, `explosion_conversions`, `exposures`, `flower_spreads`, `for_each`, `gamerules`, `games`, `grass_seeds`, `harvests`, `hearts`, `hurt_rules`, `infusion_types`, `item_in_fluid`, `leaf_decay`, `machine_recipes`, `orders`, `packlist`, `paired_doors`, `pathintersects`, `piston_conversions`, `portalframes`, `raids`, `ranks`, `recipe_bridges`, `recipe_locks`, `schedules`, `scoring`, `scripts`, `sleeping`, `spawn_locks`, `spawn_swaps`, `starting_items`, `structuremaps`, `tabs`, `teams`, `tinker_materials`, `tree_growth`, `veins` e `zones`. Sono le cartelle senza un interruttore proprio. Un nome non presente in quell'elenco viene segnalato nel log e non fa nulla. Vuoto legge ogni cartella; ogni cartella elencata che un pack riempie viene segnalata nel log |
| `load`             | `worldgen` | `true`      | `true`: genera i filoni di minerale da `worldgen/*.json` nei nuovi chunk; i chunk esistenti non vengono modificati. `false`: non viene generato alcun filone                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

RDPL va bene per sostituire una o due ricette, e le ricette per i tuoi contenuti vanno aggiunte nel pack insieme a essi. Per un controllo completo delle ricette in un modpack, CraftTweaker e GroovyScript sono le opzioni migliori, e un file qui sostituisce comunque l'originale per intero, quindi per cambiare un solo ingrediente o togliere una sola voce di loot usa quelli.

## Pack lato server

*come funzionano i pack*

Un pack può stare solo sul server, con giocatori su normali client vanilla, a una condizione: **nulla al suo interno può registrare qualcosa**. Entrambi gli id di mod accettano qualsiasi remoto; decide il pack. Un client vanilla gioca con i registri con cui è stato distribuito, quindi un pack che vi aggiunge qualcosa deve essere su entrambi i lati.

| Basta il solo server                                                                                                                                                                                   | Serve il pack anche sul client                                                                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `caveregions`                                                                                                                                 | `blocks`, `items`, `fluids`, `materials`                                                                                                           |
| `for_each` (i suoi generatori di soli asset richiedono anche il client), `villages`, `pathintersects`, `structuremaps`, `citymaps`                                                                     | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `tooltips` (righe delle descrizioni di oggetti e incantesimi, nomi di affissi e slot) |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `breeding`, `brewing`, `oredict`, `disabled`, `spawn_swaps`, `soulbound`                                              | `biomes`, `dimensions` che aggiungono una nuova dimensione, `portalframes`                                                                         |
| `loot_tables`, `loot_injections`, `loot_removals`, `block_drops`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `player_loot`, `advancements`, `functions`, `veins`, `weights`, `item_locks` | `villagers`                                                                                                                                        |
| `gates`, `cards`, `registry_remap`, `exposures`, `hardness`, `trades` (per le professioni che il client conosce: quelle vanilla o di una mod presente su entrambi i lati)                              | `entities`, `celestial`, `overrides`, `worldintro`, `texts` (l'introduzione non viene mai mostrata a un client vanilla)                            |
| `teams`, `scoring`, `ranks`, `starting_items`, `grass_seeds`, `dispenser_behaviors`, `piston_conversions`, `item_in_fluid`, `burn_conversions`, `explosion_conversions`                                | `models`, `blockstates`, `textures`, `lang` (cartelle del client: senza client, escludile)                                                         |
| l'intero livello di controllo, le impostazioni e la pregenerazione                                                                                                                                     |                                                                                                                                                    |

La colonna di destra è un blocco netto: un client vanilla mandato in una dimensione sconosciuta si disconnette, e i blocchi sconosciuti non possono essere descritti al client. La colonna di sinistra funziona perché tutto ciò che contiene o gira interamente lato server o raggiunge il client tramite pacchetti che vanilla già conosce (slot del risultato del crafting riempito dal server, normali pacchetti dei progressi, rifiuti dei varchi come messaggi di stato e una pausa di pregenerazione fatta di pacchetti vanilla di modalità di gioco, titolo e teletrasporto).

Restano sul server e le disegna solo il client della mod: il `background` di una barra del boss, `heartColors` in un file dei cuori, `tooExpensive` in un file dell'incudine, `enchantCosts` e `lapisCosts` in un file dell'incantamento, e i nomi di affissi e slot per gemme, e il tooltip degli oggetti legati all'anima. Lo stesso vale per `hideOnly` in un file di disabilitazione, per il `tooltip` di un blocco di recipe lock, per `hideInViewer`, `hide` e `tooltip` di una regola di creazione, per la `rarity` di un override e per le chiavi del cielo di un file di dimensione. Con `vanillaClients` a `true`, ciascuno di questi valori che un pack imposta viene nominato nel log, e il resto del suo file continua ad applicarsi. Il tooltip degli oggetti legati all'anima non viene nominato nel log, dato che ogni file soulbound ne ha uno.

Vengono letti anche i file delle dimensioni. Uno il cui `id` è una [dimensione esistente](06-the-world-1.md#dimensioni-esistenti) applica le sue chiavi lato server, come `keepLoaded`, `physics`, `weather`, `darkDamage`, `skyEvents`, `gameRules`, `environments` e `seasons`. Un file che aggiungerebbe un nuovo id di dimensione non viene registrato, e un corpo Galacticraft viene saltato, ciascuno con un avviso nel log.

`worldtemplates` è lato server con un'eccezione: **`rubicWorld` non può essere usato con `vanillaClients`**. Un mondo rubic è fatto di cubi, e a un client senza la mod non si possono inviare, quindi verrebbe respinto al login o non vedrebbe nulla. Con entrambi impostati, i nuovi mondi vengono creati normali anziché rubic e il log ne spiega il motivo, invece di lasciare un server che respinge ogni giocatore. Impostare `vanillaClients` a `true` per un mondo che era *già* stato creato come mondo rubic è l'unico caso che ferma del tutto il gioco: caricare un simile salvataggio come mondo normale lo rovinerebbe, quindi viene lasciato intatto perché tu decida.

Configurazione:

1. Imposta `vanillaClients` a `true` nella configurazione (categoria `content`, richiede un riavvio). Fa rispettare la colonna di destra: quelle cartelle vengono saltate al caricamento e ogni file saltato è nominato nel log, così un file di blocchi sfuggito diventa una riga di log invece di una connessione rifiutata.
2. Tieni comunque le definizioni fuori dalle cartelle di destra; i file saltati sono peso morto. Dove il pack fa riferimento a oggetti (l'`hold` di un varco, `killedDrops`, i risultati delle ricette, gli scambi), indica solo oggetti forniti da vanilla o dalle altre mod del server presenti su entrambi i lati.
3. Lascia fuori le varianti di entità. Ognuna viene registrata come entità a sé, che un client vanilla non ha modo di generare, quindi `vanillaClients` le salta come salta i blocchi e le nomina nel log; lo `standIn` di una fazione o uno spawn che ne nomina una non ha allora nulla da creare.
4. Installa sul server come di consueto. Nulla va sulle macchine dei giocatori; `/rdpl` non esisterà per loro, quindi usano le forme `/rdplserver`: `/rdplserver team join`, `/rdplserver round start`, `round reset`, `round vote yes`. `opens.leaderSays` e `reset.voteSays` nominano `/rdpl` per impostazione predefinita, quindi formulali con `/rdplserver` in un pack servito a client vanilla.
5. Prova con un solo ingresso pulito di un client vanilla della stessa versione. I guasti sono evidenti: la connessione viene rifiutata alla porta, non rotta in silenzio più tardi.
6. Limiti accettati:
   - Le ricette aggiunte dal server si possono fabbricare ma non compaiono nel libro delle ricette.
   - L'introduzione al mondo non viene mostrata. Un client vanilla non viene nemmeno atteso: viene accolto subito, rilasciato da una pausa di pregenerazione insieme a tutti gli altri e non trattiene mai `/rdpl round start`.
   - Tutto ciò che questa mod mostra come carta, come i risultati, l'avviso del capo o le righe `saysCard`, arriva come righe di chat, e le note a metà schermo, come quelle della lobby, arrivano come titoli.
   - Il dialogo di un abitante arriva come righe di chat, con ogni risposta come riga numerata da cliccare, che esegue `/rdplserver talk <number>`.
   - Un gruppo di durezza imposta quanto tempo impiega il server a rompere un blocco, ma l'animazione di rottura del client procede al ritmo usuale del blocco. Un override di un numero che legge anche il client, come la dimensione della pila, la durabilità, la durezza o la luce, vi mostra comunque il vecchio valore.
   - L'estrazione `adventure` di un gruppo di durezza non funziona: un client vanilla in modalità Avventura non inizia mai a scavare, a meno che l'oggetto in mano non nomini il blocco nel proprio tag `CanDestroy`.
   - Un blocco o un oggetto disattivato compare comunque nelle schede creative di un client vanilla, che le costruisce da sé; tutto il resto della disattivazione funziona dal server.

## Ridenominazioni nel registro

*come funzionano i pack*

`<namespace>/registry_remap/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

Quando una mod rinomina uno dei suoi blocchi o oggetti, i mondi salvati prima della rinomina li perdono. Metti qui un file per mappare il vecchio nome sul nuovo:

```json
{
  "registry": "minecraft:items",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Chiave     | Obbligatorio | Valore            | Predefinito | Cosa fa                                                                                           |
| ---------- | ------------ | ----------------- | ----------- | ------------------------------------------------------------------------------------------------- |
| `registry` | sì           | nome del registro |             | Il registro a cui appartengono le voci, di solito `minecraft:items` o `minecraft:blocks`          |
| `mapping`  | sì           | oggetto JSON      |             | Vecchi nomi sui nuovi, una coppia `"oldmod:old_name": "newmod:new_name"` per ogni voce rinominata |

Le ridenominazioni si concatenano, quindi mappare A su B e poi B su C porta A direttamente a C. Un nome di oggetto scritto da un pack che non è più registrato segue anche le ridenominazioni di `minecraft:items`.

## Mod API

*come funzionano i pack*

Una mod può includere contenuti RDPL nel proprio jar, così non le serve un pack separato. Metti una cartella di nome `rdploader` nella radice del jar e organizzala esattamente come un pack:

```
thatmod.jar
  mcmod.info
  rdploader/assets/thatmod/blocks/ruby_ore.json
```

Ciò che una mod distribuisce è un valore predefinito, non un override. Si carica sotto ogni pack della cartella dei pack, quindi tutto ciò che scrive l'autore di un pack ha la precedenza, e una mod può fornire file solo sotto un namespace che dichiara nel proprio `mcmod.info`, che è un semplice elenco di mod oppure un oggetto con un elenco `modList`, in cui ogni voce porta un `modid`. I file sotto qualsiasi altro namespace vengono ignorati con un avviso, e così una cartella `rdploader` annidata dentro un namespace, quindi una mod non può ridefinire di nascosto i contenuti di un'altra mod o di un autore di pack.

Ogni mod che ne include una ottiene una voce in `rdploader/config/mods.json` la prima volta che viene rilevata:

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| Campo      | Valori                | Predefinito | Cosa fa                                                                                                                                                             |
| ---------- | --------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` oppure `false` | `true`      | `true`: i contenuti di quella mod sono in gioco. `false`: la mod viene esclusa, come `.disabled` esclude un pack                                                    |
| `priority` | `-1` o un numero      | `-1`        | `-1` tiene la mod sotto ogni pack; qualsiasi altro numero la inserisce nell'ordinaria [priorità](01-getting-started.md#organizzare-i-pack) accanto ai pack numerati |

Un pack di mod non entra mai nel livello di override dei resource pack, qualunque cosa dica `overrideResourcePacks`, poiché solo l'autore di un pack può chiederlo con la lettera `O`. Il log segna i pack di mod ed elenca i pack dal più basso, così nulla si carica senza essere visto.

## Pack scritti per 1.20.1, 1.21.1 e 26.x

*come funzionano i pack*

Un pack creato per la linea 1.20.1, 1.21.1 o 26.x di questa mod si carica anche qui. Il loader ne riconosce uno da un formato di `pack.mcmeta` superiore a 3, da una cartella `data/` accanto ad `assets/`, oppure da file di lingua `.json` e da `textures/block/` senza equivalente in 1.12.2, e lo riporta indietro allo stesso modo qualunque di quelle linee fosse la sua origine. Uno zip viene convertito una sola volta, al proprio interno: ogni file che 1.12.2 legge in modo diverso viene scritto nella cartella `versions/1.12.2/` dello zip, e i file moderni nella radice restano com'erano, così lo stesso zip si carica ancora su 1.20.1, 1.21.1 e 26.x, come descrive [un solo zip per ogni versione](01-getting-started.md#organizzare-i-pack). Il port segna la cartella che scrive con un file `port.stamp` che contiene la versione di RDPL. Uno zip che ha già una cartella `versions/1.12.2/` viene letto attraverso di essa; quando il suo `port.stamp` indica un'altra versione di RDPL, il port riscrive la cartella da capo, sostituendo ogni file al suo interno e nominando ciascuno nel log, mentre una cartella senza `port.stamp`, per esempio una scritta dall'autore del pack, non viene mai più convertita. Dei file della radice vengono ancora letti solo quelli che il port lascia passare invariati, come i suoni e le texture fuori da `textures/block/` e `textures/item/`. Lo zip viene scritto prima in un file temporaneo e sostituisce l'originale solo a scrittura completata. I file sciolti sotto `rdploader/assets` e `rdploader/data` non vengono riscritti; vengono letti attraverso lo stesso port ogni volta che la cartella viene scansionata. I file di lingua, modello, blockstate e mappa dei pixel che un generatore costruisce per un pack del genere vengono convertiti come i file del pack; il suo altro JSON generato viene scritto come file 1.12.2.

Un file di blocchi moderno torna con un `meta` per ogni variante, nell'ordine in cui le varianti sono scritte, e i suoi tag come nomi del dizionario dei minerali. I blocchi parte di una pianta alta vengono portati come la base: ciascuno riceve allo stesso modo il suo blockstate e i suoi modelli.

```json
{
  "type": "ore",
  "creativeTab": "rdpltest",
  "variants": {
    "cluster": { "meta": 0, "hardness": 3.0 },
    "worm": { "meta": 1, "hardness": 3.0, "oreDict": ["oreTestium"] }
  }
}
```

| File moderno                                                                 | File 1.12.2                                                                                   |
| ---------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- |
| `data/<ns>/<folder>/` per ogni cartella di definizioni                       | `assets/<ns>/<folder>/`                                                                       |
| `recipe/`, `loot_table/`, `advancement/`, `function/`, `structure/` (1.21.1) | `recipes/`, `loot_tables/`, `advancements/`, `functions/`, `structures/`                      |
| `data/*/tags/items/` (1.21.1: `tags/item/`)                                  | `assets/<ns>/oredict/converted_tags.json`                                                     |
| `data/minecraft/tags/functions/tick.json`                                    | `assets/<ns>/gamerules/converted_tick.json`, il `gameLoopFunction` dell'Overworld             |
| ricette `minecraft:smelting`                                                 | `assets/<ns>/furnace/converted_smelting.json`                                                 |
| `assets/<ns>/lang/<lang>.json`                                               | `assets/<ns>/lang/<lang>.lang`                                                                |
| `assets/<ns>/langgates/<name>/<lang>.json`                                   | `assets/<ns>/langgates/<name>/<lang>.lang`, `gate.json` resta com'è                           |
| `textures/block/`, `textures/item/`                                          | `textures/blocks/`, `textures/items/`                                                         |
| `models/item/<variant>.json`                                                 | `models/item/<file>/<variant>.json`                                                           |
| nessun blockstate (generato sulla linea moderna)                             | un blockstate Forge generato per ogni file di blocchi, con i modelli che il suo tipo richiede |

- Ogni id vanilla moderno viene riportato indietro attraverso una tabella di appiattimento inclusa nel jar, costruita dai data fixer del gioco stesso, così diventa il blocco o l'oggetto 1.12.2 con i suoi metadati: `minecraft:red_wool` diventa `minecraft:wool:14`, `minecraft:oak_log` con `axis=x` diventa `minecraft:log:4`. Dove una chiave contiene un blocco e un meta separati, come `block` nel worldgen e `modelBlock`, il meta va in `meta` o `modelMeta`; un `soil` conserva l'intero blocco. Gli id propri del pack si risolvono attraverso i suoi file: `mypack:worm` diventa `mypack:test_ore:1`. I nomi di entità, biomi, loot table, suoni, particelle e attributi vengono riportati indietro allo stesso modo, e una dimensione con nome diventa un numero: quelle del pack prendono il proprio `id` oppure, in sua assenza, un numero stabile da 1000 in su che il log indica.
- Un nome viene riportato indietro solo sotto una chiave che il convertitore sa contenere un blocco, un oggetto o un'entità: tra queste `item`, `output`, `repairWith`, `pullItem`, `digItem`, `keep`, `foods`, `worn`, `inputs` e `match` per gli oggetti, `block`, `fillBlock`, `spreadsOnto` e `ignitedByFluid` per i blocchi, e `entity`, `catchers` e `victim` per le entità. Un nome vanilla sotto qualunque altra chiave resta com'è, e il log indica la chiave ogni volta che 1.12.2 chiama quel nome in un altro modo.
- I tag diventano nomi del dizionario dei minerali attraverso l'inverso della mappatura di convenzione: `forge:gems/testium` e `c:gems/testium` diventano `gemTestium`, `minecraft:logs` diventa `logWood`. Il `tag` di un ingrediente di ricetta diventa un ingrediente `forge:ore_dict` e la ricetta `forge:ore_shaped` o `forge:ore_shapeless`; il `tag` di un combustibile diventa `oreDict`. Ogni oggetto di ricetta riceve un `data`, poiché 1.12.2 rifiuta un oggetto con sottotipi che ne sia privo.
- Il `block.mypack.worm` di un file di lingua diventa `tile.mypack:test_ore.worm.name`, `item.` allo stesso modo sotto `item.`, `itemGroup.mypack.tab` diventa `itemGroup.tab` e `fluid.mypack.x` diventa entrambe le chiavi dei fluidi di 1.12.2.
- Le loot table perdono ciò che 1.12.2 non sa leggere: la variante di un oggetto diventa `set_data`, i fornitori di numeri diventano `min` e `max`, i pool ricevono un `name`, le voci `alternatives` e `group` vengono appiattite, e una funzione, condizione o tipo di voce che 1.12.2 non ha viene omessa con una riga nel log. Gli `items` di un progresso diventano `item` e `data`, e un `tag` diventa `forge:ore_dict`.
- Le funzioni vengono riscritte riga per riga nella sintassi 1.12.2: `execute as ... at @s run` diventa `execute <entity> ~ ~ ~`, `execute if block` diventa `detect`, `tag` e `team` diventano `scoreboard players tag` e `scoreboard teams`, `data merge` diventa `blockdata` e `entitydata`, e nei selettori `distance`, `scores`, `limit` e `gamemode` lasciano il posto a `r`, `score_X_min`, `c` e `m`. Lo `SpawnData` di un generatore di mostri perde il suo involucro `entity`. Una riga che il port non sa riportare, come `bossbar` o una riga di macro, viene trasformata in un commento e il log indica il file, la riga e il motivo, così la funzione si carica comunque.
- Un `.nbt` di struttura sopra la versione dati 1343 ha la palette, i generatori di mostri, le pile di oggetti e gli id delle entità riportati indietro; un blocco senza equivalente in 1.12.2 viene lasciato com'è scritto e piazza aria.
- Il pavimento di un mondo piatto moderno sta in fondo al mondo, mentre 1.12.2 stende un mondo piatto a partire da y 0, quindi il port sposta le altezze in alto di 64 (del `worldMinHeight` del modello quando ne indica uno): `worldSpawn` e `resetSendsTo` di un modello piatto, le altezze di spawn di una squadra, il `groundLevel` di una dimensione piatta e ogni y assoluta nelle funzioni quando l'Overworld del pack è piatto.
- Omesso, ciascuno con una riga nel log: il worldgen guidato dai dati di vanilla, i tipi di dimensione, i tipi di danno, gli incantesimi e altri registri che 1.12.2 non ha; i tag di blocchi, entità e fluidi; i tag di funzione diversi da `tick`; il taglio con il tagliapietre, la forgiatura e altri tipi di ricetta che 1.12.2 non ha; i componenti degli oggetti; le chiavi di struttura che generano solo i mondi moderni; un nome `behavesAs` diverso da `till`, `path`, `bush` e `animals`; `jobSite`, e una professione senza `careers` ne riceve una con il nome del proprio file.

Il log riporta una riga di riepilogo per ogni pack convertito e una riga per ogni file che ha spostato, convertito, omesso o non ha saputo riportare, e ogni chiave che 1.12.2 non legge viene comunque nominata dal parser che la incontra. Il port è un tentativo al meglio, non un pack finito: leggi quelle righe e completa a mano ciò che nominano, a partire da ogni blockstate generato di cui non ha trovato le texture. Fai quelle correzioni nella radice del pack o in uno zip separato, mai nella cartella `versions/1.12.2/` scritta dal port: un'altra versione di RDPL riscrive quella cartella da capo.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](01-getting-started.md) · [Successivo →](03-blocks-and-items-1.md)
