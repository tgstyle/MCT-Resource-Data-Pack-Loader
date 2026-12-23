[Indice](../../HOWTO.md#italiano) · [← Precedente](01-getting-started.md) · [Successivo →](03-blocks-and-items-1.md)

# Come funzionano i pack

## Come funzionano le definizioni

*come funzionano i pack*

Accanto alle cartelle che sostituiscono file, ci sono cartelle che descrivono cose nuove. Un file di definizione raggruppa una o più cose di un tipo sotto `variants`, e ogni chiave dentro `variants` è un nome di registro: `data/mypack/blocks/ore.json` che contiene una variante chiamata `ruby_ore` registra `mypack:ruby_ore`. Il nome del file è solo un raggruppamento e nient'altro; un file può contenere un blocco o una dozzina che condividono le stesse impostazioni.

La registrazione avviene alla priorità più bassa che il loader offre, quindi se una vera mod registra lo stesso nome, vince la mod e il tuo file viene ignorato. Nulla qui può sostituire una mod.

Quando due pack definiscono lo stesso id, vince l'ultimo pack nell'ordine di caricamento e il log dice quale ha sostituito. I nomi di squadre e obiettivi di punteggio fanno eccezione: viene mantenuto il primo e il log segnala il successivo come errore.

**Dove sta il confine.** Tutto ciò che richiede un'entità blocco propria, una schermata, un inventario o una logica per tick propria richiede una vera mod, con una sola eccezione: il tipo [contenitore](03-blocks-and-items-1.md#contenitori), che porta con sé un inventario e una schermata propria. Tutto ciò che sta al di qua è lecito.

### Il tuo namespace è la tua mod

*come funzionano le definizioni*

Il namespace che scegli è, a tutti gli effetti pratici, un id di mod. Nulla viene caricato come mod e non compare mai nell'elenco delle mod, ma tutto ciò che legge un id di mod legge il tuo:

- I nomi di registro sono `mypack:ruby_ore`, esattamente come quelli di una mod, e vengono scritti in ogni mondo salvato che li contiene.
- Le whitelist di minerali, biomi e ricette nelle `settings` di un [modello di mondo](06-the-world-1.md#modelli-di-mondo) le confrontano, quindi `"oreWhitelist": ["mypack"]` tiene il tuo minerale e blocca quelli di tutti gli altri.
- `/rdpl which`, `/rdplserver oregen` e i report raggruppano tutti per namespace.
- JEI, i tag e le ricerche delle altre mod lo vedono allo stesso modo.

Quindi scegli un nome all'inizio e non cambiarlo mai. Rinominare un namespace rende orfano tutto ciò che è già stato piazzato in un mondo, come quando una mod cambia il proprio id; è proprio quello che `registry_remap` serve a riparare.

Funziona in entrambe le direzioni: `requires` accetta un namespace di pack tanto quanto l'id di una mod installata, quindi un pack può dipendere da un altro e venire saltato quando questo non è installato.

Una mod o un pack indicato in `requires` che non è installato fa saltare la definizione: una riga va in `logs/rdpl.log` e dice cosa mancava, e il gioco prosegue. Se un blocco che ti aspettavi non è nella scheda creativa, quella riga del log è il primo posto dove guardare.

`requires` accetta solo id semplici. Non esiste una sintassi per gli intervalli di versione, quindi può dire che una mod deve essere presente ma non quale versione.

L'id della mod stessa, `resourcedatapackloader`, è riservato. Definire contenuti sotto di esso viene ignorato e registrato nel log, perché rivendicherebbe la proprietà di cose che questa mod registra. Sovrascrivere gli asset di questa mod va ancora bene, è solo registrarvi contenuti che non è permesso.

Ogni tabella qui sotto segue le convenzioni di [Come leggere le tabelle](01-getting-started.md#come-leggere-le-tabelle).

La maggior parte delle definizioni accetta anche `requires`, un elenco di id di mod o namespace di pack che devono essere presenti, altrimenti il file viene saltato.

### Opzioni del pack

*come funzionano le definizioni*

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

| Chiave                        | Obbligatorio | Valore                       | Predefinito                  | Cosa fa                                                                                                                                                                                                                                                   |
| ----------------------------- | ------------ | ---------------------------- | ---------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| un nome di opzione            | sì           | booleano oppure oggetto JSON |                              | `true` avvia l'opzione con valore `true`, `false` la avvia con valore `false`. Un oggetto contiene le tre chiavi qui sotto                                                                                                                                |
| `hide` al livello superiore   | no           | booleano                     | `false`                      | `true` tiene le opzioni di questo pack fuori dalla schermata delle opzioni e del tutto fuori dal file generato, mentre continuano a condizionare i contenuti ai loro valori predefiniti. `false` le mostra nella schermata delle opzioni come di consueto |
| `default`                     | sì           | booleano                     |                              | Il valore dell'opzione finché l'utente non lo cambia: `true` la avvia con valore `true`, `false` con valore `false`. Un oggetto senza un `default` booleano viene ignorato, con un avviso                                                                 |
| `hide` dentro un'opzione      | no           | booleano                     | `false`                      | `true` nasconde quella singola opzione, che quindi non può essere cambiata e resta al valore predefinito. `false` la mostra nella schermata delle opzioni, dove può essere cambiata                                                                       |
| `description`                 | no           | stringa                      | nessuno                      | Mostrata sotto il nome dell'opzione nella schermata delle opzioni                                                                                                                                                                                         |
| `stages` al livello superiore | no           | oggetto                      | `{"provider": "gamestages"}` | Non è un'opzione: stabilisce dove risiedono gli stage. `provider` è `gamestages` oppure `tags`; vedi il paragrafo qui sotto                                                                                                                               |

Un pack può avere una cartella `config` accanto ad `assets` e `data`, con file JSON di opzioni vero/falso e i loro valori predefiniti:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Un file con `"hide": true` al livello superiore tiene le opzioni di quel pack fuori dalla schermata delle opzioni e dal file generato, mentre le opzioni continuano a condizionare i contenuti ai loro valori predefiniti. Due casi lo richiedono: contenuti non ancora pronti per essere rilasciati e pack modello, dove le opzioni sono un meccanismo che tiene insieme le definizioni e non una scelta che qualcuno debba fare. Rimuovi la chiave per pubblicarli. Lo stesso vale per singola opzione: `"hide": true` dentro l'oggetto di un'opzione nasconde solo quella, così un pack finito può portare un interruttore per contenuti incompleti, o un varco di modello, senza che nessuno dei due compaia:

    { "enablePackB": { "default": false, "hide": true } }

Poiché un'opzione nascosta non può essere cambiata, una nascosta con valore predefinito true è di fatto forzata a `true`, per contenuti che devono restare collegati al meccanismo delle opzioni ma non sono una scelta.

Un'opzione può anche essere un oggetto con una descrizione, mostrata sotto il suo nome nella schermata delle opzioni:

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

Il livello superiore `stages` non viene letto come opzione. Decide quali sono gli stage che `hasStage`, `addStage`, `removeStage` e le condizioni di stage usano. `gamestages`, il valore predefinito, li rende stage di GameStages quando GameStages è installato, così anche i comandi di GameStages e i controlli di stage delle altre mod li vedono. `tags`, oppure un gioco senza GameStages, li rende tag sul giocatore. Vale il primo pack che imposta `provider`: un pack successivo che ne indica un altro viene scritto nel log e ignorato, e lo stesso vale per un valore sconosciuto. Il pack radice non viene letto per questo.

All'avvio le opzioni del pack diventano un vero file di configurazione che appartiene all'utente, con il nome del pack, `rdploader/config/PackA.json`, creato con i valori predefiniti del pack e unito agli aggiornamenti del pack, così le nuove opzioni arrivano senza toccare ciò che l'utente ha già impostato. Le modifiche si applicano al successivo avvio del gioco, tranne per un'opzione letta solo dalle [voci di lingua condizionali](04-crafting-loot-and-trade.md#voci-di-lingua-condizionali): vale quando premi Fine, e il pulsante Opzioni del pack nelle schermate di selezione e creazione del mondo è dove un giocatore le cambia. Le opzioni appartengono solo a pack con nome, cioè zip, dato che il file generato prende il nome dal pack; i file sciolti sotto `rdploader/assets` e `rdploader/data` non hanno un nome di pack e non portano opzioni, quindi comprimi i contenuti sciolti in un pack con nome se serve un interruttore.

Se uno di questi file non è JSON valido, viene riscritto con i valori predefiniti del pack e il file precedente viene conservato accanto come `<pack>.json.bak`, e il log lo segnala.

L'elenco `requires` di qualsiasi definizione può poi nominare un'opzione con una voce `config:`: `"requires": ["config:enableTestingContent"]` registra quel contenuto solo mentre l'opzione è true, esattamente come una mod mancante lo farebbe saltare. Un nome semplice controlla il file di ogni pack e tutti i pack che lo definiscono devono concordare; `"config:PackA:enableTestingContent"` indica un solo pack. Un'opzione che nessun pack definisce vale false e viene segnalata con un avviso una sola volta.

Un'opzione che condiziona qualcosa con cui è stato creato un mondo viene ricordata da quel mondo, registrata di nuovo a ogni salvataggio. Cambiala e riapri il mondo, e quando la modifica lascia non registrati dei contenuti che il mondo contiene, il mondo viene prima salvato in un backup, nella cartella `backups` del gioco, esattamente come fa la schermata Modifica mondo; se quel backup fallisce, il mondo non viene aperto. Il primo giocatore nell'Overworld viene informato di quali opzioni sono cambiate e, quando c'è stata, che la copia è stata fatta.

Una voce `file:` condiziona l'esistenza di un file o di una cartella nella cartella del gioco, per legare i contenuti a qualcosa fuori dai pack propri di RDPL, come il resource pack di un'altra mod: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` registra il contenuto solo finché quel file esatto è installato. Il percorso è relativo alla cartella del gioco, sempre con barre in avanti, e non può contenere `..`.

### Ereditare le definizioni

*come funzionano le definizioni*

La definizione di un blocco o di un oggetto può partire da un'altra dello stesso tipo con `"inherits"`, indicando il nome di registro di una qualsiasi variante, e poi sovrascrivere ciò che differisce:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "hardness": 4.0 } } }

Il figlio copia ogni statistica del file del genitore e della variante indicata, l'ordine dei file non conta mai, le catene si risolvono partendo dal genitore, e un ciclo o un genitore mancante viene registrato nel log e lascia il figlio com'è scritto. I campi scritti dal figlio sostituiscono il valore ereditato; le proprietà annidate delle varianti si sovrascrivono una per una, ma gli elenchi come `requires` vengono sostituiti per intero, quindi scrivi l'elenco completo che vuoi. I blocchi ereditano solo da blocchi e gli oggetti solo da oggetti.

Può ereditare anche un file di dimensione o di bioma: indica un altro file dello stesso tipo come `namespace:percorso`, oppure solo con il percorso se sta nel proprio namespace. Le dimensioni ereditano solo da dimensioni e i biomi solo da biomi:

    { "inherits": "mypack:ruby_overworld",
      "sky": { "fogColor": "112233" } }

Il figlio mantiene tutto ciò che scrive il file del genitore e sovrascrive solo ciò che scrive lui stesso. Un valore singolo o un elenco sostituisce per intero quello ereditato, mentre un oggetto di primo livello, come `sky`, `terrain` o `weather`, viene unito un livello più sotto: le chiavi scritte dal figlio vincono, quelle che omette restano dal genitore, e tutto ciò che è annidato più in profondità viene sostituito per intero. `requires` si eredita come ogni altro elenco, quindi il figlio di un modello disattivato scrive `"requires": []`. Catene, cicli e un genitore mancante sono trattati come per i blocchi, e il genitore è la copia di quel file del pack che vince il nome del file. Una dimensione o un bioma vanilla senza un tuo file non può essere genitore; un bioma prende le impostazioni vanilla con `baseBiome`.

### Modelli di blocchi e oggetti

*come funzionano le definizioni*

Un genitore può essere un puro modello che non entra mai nel gioco, poiché l'ereditarietà legge i file di definizione stessi, non ciò che è stato registrato. Vincola il modello a un'opzione nascosta che resta forzata a `false` e non registrerà nulla, mentre le sue statistiche restano ereditabili:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`data/jacksmod/blocks/ore_template.json`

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
    "ore_template": { "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`data/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "hardness": 4.0 }
  }
}
```

Il modello non si registra mai, mentre `jacks_ore` si registra con il materiale, il suono, lo strumento, la scheda, i drop di esperienza e la resistenza del modello, sovrascrivendo solo la durezza. Il figlio deve scrivere il proprio `requires`, qui svuotato in un elenco vuoto, perché altrimenti eredita quello del genitore e sparirebbe insieme a lui.

Il genitore di una dimensione o di un bioma può essere un modello allo stesso modo, protetto dalla stessa opzione forzata a `false`.

## Cosa puoi sovrascrivere

*come funzionano i pack*

- **Qualsiasi cosa nella cartella assets di una mod**: texture, modelli, blockstate, file di lingua, suoni, font, testi splash, libri guida, manuali
- **Progressi, loot table, tag e funzioni**, lato server, quindi funzionano anche sui server dedicati
- **Ricette**: sostituisci la ricetta di una mod o aggiungi la tua
- **Modelli di struttura**, i file `.nbt` che le mod usano per gli edifici generati, sotto `<namespace>/structures/`
- **Ridenominazioni nel registro**: mantieni funzionanti i vecchi mondi quando una mod rinomina un blocco o un oggetto
- **Rimozioni di ricette**: elimina una ricetta di crafting per nome, namespace o risultato
- **Scambi di ricette**: sostituisce un oggetto con un altro in ogni ricetta di creazione e di cottura che lo usa, vedi [Scambi di ricette](04-crafting-loot-and-trade.md#scambi-di-ricette)
- **Blocchi e oggetti disattivati**: togli dal gioco qualsiasi blocco o oggetto, vedi [Blocchi e oggetti disattivati](04-crafting-loot-and-trade.md#blocchi-e-oggetti-disattivati)
- **Iniezioni di loot**: aggiungi un pool a una loot table invece di sostituirla per intero
- **Rimozioni di loot**: tolgono una voce o un oggetto da una loot table, oppure la svuotano, senza sostituirla
- **Drop dei blocchi**: aggiungi o sostituisci ciò che qualsiasi blocco lascia cadere quando viene rotto, esperienza inclusa
- **Bottino dei giocatori**: tira una loot table quando un giocatore muore, oltre a ciò che portava con sé oppure al suo posto
- **Oggetti legati all'anima**: gli oggetti marcati restano con il giocatore attraverso morte e rinascita
- **Proprietà di blocchi, oggetti e pozioni esistenti**: durezza, luce, dimensioni delle pile, cibo su qualsiasi cosa, gli effetti di una pozione, vedi [Override delle proprietà](03-blocks-and-items-2.md#override-delle-proprietà)
- **Mob esistenti**, attributi, compiti, cervelli, suoni, flag e spawn di un mob che il gioco o una mod ha già, vedi [Modificare un mob esistente](05-creatures-and-hazards.md#modificare-un-mob-esistente)
- **Ricette della fornace, tempi di combustione, schede creative ed eventi sonori**

Ciò che un blocco lascia cadere è la sua loot table in questa versione: per cambiare cosa lascia cadere la pietra, includi `data/minecraft/loot_tables/blocks/stone.json`, e per aggiungere senza sostituire, un'iniezione di loot o una regola di [drop dei blocchi](04-crafting-loot-and-trade.md#drop-dei-blocchi), che può dare anche esperienza.

RDPL va bene per sostituire una o due ricette, e le ricette per i tuoi contenuti vanno aggiunte nel pack accanto. Per il pieno controllo delle ricette in un modpack, KubeJS e CraftTweaker sono le opzioni migliori, e un file qui sostituisce comunque l'originale per intero, quindi per cambiare un ingrediente o togliere una voce di loot usa quelli.

## Pack lato server

*come funzionano i pack*

Un pack può stare solo sul server, con giocatori su client vanilla puri, a una condizione: **nulla al suo interno può registrare qualcosa**. La mod accetta qualsiasi remoto; decide il pack. Un client vanilla gioca con i registri con cui è stato distribuito, quindi un pack che vi aggiunge qualcosa deve stare su entrambi i lati.

| Basta il solo server                                                                                                                                                                                                                                                                              | Serve il pack anche sul client                                                                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `structuremaps`, `citymaps`, `villages`, `for_each` (i suoi generatori solo di asset e qualsiasi generatore che scrive `items`, `blocks` o `entities` richiede anche il client), `pathintersects`, `caveregions`, `biomes`, `dimensions` | `blocks`, `items`, `fluids`, `materials`, `containers`                                                                                     |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `brewing`, `anvils`, `affixes`, `gems`, `enchanting`, `tags`, `disabled`                                                                                                                                         | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `exposures`, `tooltips`                                                       |
| `loot_tables`, `loot_injections`, `loot_removals`, `mob_drops`, `player_loot`, `soulbound`, `advancements`, `functions`, `veins`, `weights`, `spawn_swaps`                                                                                                                                        | `entities`, `villagers`, `portalframes`, `curioslots`                                                                                      |
| `gates`, `cards`, `trades`, `registry_remap`, `teams`, `scoring`, `ranks`, `starting_items`, `raids`, `hardness`, `blastplaster`                                                                                                                                                                  | `models`, `blockstates`, `textures`, `lang`, `worldintro`, `overrides`, `entity_overrides` (cartelle client: senza client, lasciale fuori) |
| l'intero livello di controllo, le impostazioni e la pregenerazione                                                                                                                                                                                                                                |                                                                                                                                            |

La colonna di destra è un limite invalicabile: blocchi, oggetti, tipi di entità, suoni ed effetti di pozione che un client vanilla non ha non possono essere descritti a quel client, e il portale di una dimensione è uno dei blocchi del pack; le esposizioni si caricano solo insieme a quei contenuti. La colonna di sinistra funziona perché tutto ciò che contiene o gira interamente lato server, o raggiunge il client come voci di data pack che vanilla già legge (biomi, regioni di grotte, tipi di dimensione), o lo raggiunge tramite pacchetti che vanilla già parla (slot del risultato del crafting riempito dal server, normali pacchetti dei progressi, rifiuti dei varchi come messaggi di stato e un'attesa di pregenerazione fatta di pacchetti vanilla di modalità di gioco, titolo e teletrasporto).

Resta sul server e lo disegna solo il client della mod: il `background` di una barra del boss, `heartColors` in un file dei cuori, `tooExpensive` in un file dell'incudine, `enchantCosts` e `lapisCosts` in un file dell'incantesimo, i nomi degli affissi e degli alloggiamenti delle gemme, il tooltip degli oggetti legati all'anima, il `tooltip` di un blocco della ricetta, `hideInViewer`, `hide` e `tooltip` di una regola di creazione, la `rarity` di un override, le chiavi `sky` di una dimensione diverse da quelle impostate una sola volta al caricamento del mondo, la sua `ambience` e il suo meteo `rain` e `wind`, e ogni cambiamento di `sky` e di `ambience` che un ambiente produce, incluse le tinte delle stagioni. Con `vanillaClients` impostato a `true`, ciascuno di questi valori che un pack imposta viene nominato nel log, e il resto del suo file continua ad applicarsi. Il tooltip degli oggetti legati all'anima non viene registrato, perché ogni file legato all'anima ne ha uno.

Configurazione:

1. Imposta `vanillaClients` a `true` nella configurazione (categoria `content`, richiede un riavvio). Fa rispettare la colonna di destra: quelle cartelle vengono saltate al caricamento e ogni file saltato è nominato nel log, così un file di blocchi sfuggito diventa una riga di log invece di una connessione rifiutata.
2. Tieni comunque le definizioni fuori dalle cartelle di destra; i file saltati sono peso morto. Dove il pack fa riferimento a oggetti (l'`hold` di un varco, `killedDrops`, i risultati delle ricette, gli scambi), nomina solo oggetti forniti da vanilla o dalle altre mod del server presenti su entrambi i lati. Un bioma che nomina i blocchi di terreno propri del pack mantiene il terreno del bioma di base, e una dimensione aperta dal proprio portale ha bisogno di quel blocco portale, quindi manda i giocatori lì con un comando.
3. Le varianti di entità sono tipi di entità a sé in questa versione, quindi appartengono alla colonna di destra: con `vanillaClients` attivo vengono saltate, insieme ai loro spawn, e il log le nomina.
4. Installa sul server come al solito, con Blast Plaster, che la mod richiede e che non registra nulla nemmeno lui. Nulla va sulle macchine dei giocatori; `/rdpl` non esisterà per loro.
5. Prova con un solo ingresso pulito di un client vanilla della stessa versione. I fallimenti sono rumorosi: la connessione viene rifiutata alla porta, non rotta in silenzio più tardi.
6. Tre lacune estetiche accettate: le ricette aggiunte dal server si creano ma non compaiono nel ricettario; l'attesa mentre viene creato il terreno è una semplice attesa da spettatore con l'avanzamento sulla barra delle azioni, senza la nebbia e il logo che disegna il client della mod; e il dialogo di un abitante arriva come righe di chat, con ogni risposta come riga numerata da cliccare, che esegue `/rdplserver talk <number>`.

## Ridenominazioni nel registro

*come funzionano i pack*

`<namespace>/registry_remap/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

Quando una mod rinomina uno dei suoi blocchi o oggetti, i mondi salvati prima della rinomina li perdono. Metti qui un file per mappare il vecchio nome sul nuovo:

```json
{
  "registry": "minecraft:item",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Chiave     | Obbligatorio | Valore                                    | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                               |
| ---------- | ------------ | ----------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry` | sì           | nome di registro                          | nessuno     | Il registro a cui appartengono i nomi. I nomi di 1.12.2 `minecraft:blocks`, `minecraft:items`, `minecraft:biomes`, `minecraft:enchantments`, `minecraft:potions`, `minecraft:potiontypes`, `minecraft:soundevents`, `minecraft:entities` e `minecraft:villagerprofessions` vengono letti come i loro registri moderni |
| `mapping`  | sì           | oggetto JSON da vecchio nome a nuovo nome | nessuno     | Ogni vecchio nome e il nome che ha ora                                                                                                                                                                                                                                                                                |

Il registro è quello a cui appartiene la voce, nominato come lo nomina il gioco: `minecraft:item`, `minecraft:block`, `minecraft:entity_type` e così via. Le rinomine si concatenano, quindi mappare A su B e poi B su C manda A direttamente a C.

## Mod API

*come funzionano i pack*

Una mod può includere contenuti RDPL nel proprio jar, così non le serve un pack separato. Metti una cartella di nome `rdploader` nella radice del jar e organizzala esattamente come un pack:

```
thatmod.jar
  META-INF/mods.toml                (1.21.1: META-INF/neoforge.mods.toml)
  rdploader/data/thatmod/blocks/ruby_ore.json
  rdploader/assets/thatmod/textures/block/ruby_ore.png
```

Ciò che una mod include è un valore predefinito, non un override. Si carica sotto ogni pack della cartella dei pack, quindi qualsiasi cosa scriva l'autore di un pack vince su di esso, e una mod può fornire solo file sotto un namespace che dichiara nel proprio file delle mod. I file sotto qualsiasi altro namespace vengono ignorati con un avviso, e lo stesso vale per una cartella `rdploader` annidata dentro un namespace, così una mod non può ridefinire di nascosto i contenuti di un'altra mod o di un autore di pack.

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

## Pack scritti per 1.12.2

*come funzionano i pack*

Un pack creato per la linea 1.12.2 si carica così com'è. Il loader ne riconosce uno dal formato del suo `pack.mcmeta`, da cartelle di definizione sotto `assets/` senza `data/` accanto, o da un file `.lang`, e lo porta avanti. Uno zip viene convertito una sola volta, al suo interno: ogni file che questa versione legge in modo diverso viene scritto nella cartella `versions/1.20.1/` dello zip (1.21.1: `versions/1.21.1/`) con tutto ciò che segue già fatto, e i file 1.12.2 nella radice restano com'erano, quindi lo stesso zip si carica ancora su 1.12.2, come descrive [uno zip per ogni versione](01-getting-started.md#organizzare-i-pack). La conversione contrassegna la cartella che scrive con un file `port.stamp` che contiene la versione di RDPL. Uno zip che ha già la cartella di questa versione viene letto attraverso di essa; quando il suo `port.stamp` indica un'altra versione di RDPL, la conversione riscrive la cartella da capo, sostituendo ogni file al suo interno e nominando ciascuno nel log, e una cartella senza `port.stamp`, come una scritta dall'autore del pack, non viene mai più convertita. I file 1.12.2 della radice che la conversione ha sostituito, come le definizioni sotto `assets/`, i file `.lang`, i blockstate e i modelli 1.12.2 e le texture sotto `textures/blocks/` e `textures/items/`, non vengono letti in questa versione; solo i file della radice che la conversione lascia passare invariati, come i suoni, vengono ancora letti. Lo zip viene scritto prima in un file temporaneo e sostituisce l'originale solo a scrittura completata. I file sciolti sotto `rdploader/assets` non vengono riscritti; vengono letti attraverso la stessa conversione ogni volta che la cartella viene scansionata. I file che un generatore crea per un pack del genere vengono convertiti come i file del pack stesso, e uno che non ha forma in questa versione, come un file di dizionario dei minerali, viene scartato con un avviso.

- Le cartelle di definizione si spostano da `assets/<namespace>/` a `data/<namespace>/`, e con esse le cartelle di dati vanilla: ricette, loot table, iniezioni di loot, progressi, funzioni e strutture.
- `textures/blocks/` e `textures/items/` vengono servite come `textures/block/` e `textures/item/`, nei modelli, nelle mappe di pixel e nei file stessi. Un modello di oggetto in `models/item/<file>/<variant>.json` viene servito come `models/item/<variant>.json`.
- Ogni id con metadati, `minecraft:wool:14` o `minecraft:dye:4`, passa attraverso i data fixer del gioco, lo stesso codice che aggiorna un mondo 1.12.2, così esce come il blocco o l'oggetto che è diventato: `minecraft:red_wool`, `minecraft:lapis_lazuli`. Uno stato del blocco sopravvissuto all'appiattimento come proprietà, da `minecraft:log:1` a `minecraft:oak_log` con `axis=y`, esce come oggetto `properties`. Gli id propri del pack si risolvono attraverso le sue definizioni: `mypack:materials:5` diventa la variante il cui `meta` era 5, e `mypack:ruby_ore` la prima variante del file, dato che qui ogni variante è un blocco a sé. I nomi di entità e di biomi vengono corretti allo stesso modo, e i numeri di dimensione diventano id.
- Le `variants` mantengono le loro chiavi; `meta` viene scartato e `oreDict` diventa `tags` tramite la mappatura del dizionario dei minerali sui tag di convenzione. Un file `oredict/*.json` diventa un file di tag di oggetti per ogni nome a cui aggiunge o da cui rimuove: una rimozione `-name` finisce nell'elenco `remove` del tag, e rimuovere `*` sostituisce il tag. Un `creativeTab` semplice prende il namespace del pack, e un'etichetta di scheda vanilla 1.12.2 come `misc` diventa la scheda vanilla più vicina.
- Un file `.lang` viene servito come il `.json` che il gioco legge, con `tile.mypack:file.variant.name` come `block.mypack.variant`, `item.` allo stesso modo, `itemGroup.x` come `itemGroup.mypack.x`, `fluid.x` come entrambe le chiavi del fluido, e tutto il resto com'è scritto.
- Un file `.lang` in una cartella `langgates/<name>/` viene servito allo stesso modo, quindi una cartella di condizione scritta per 1.12.2 non richiede modifiche.
- Un blockstate 1.12.2 non viene servito affatto. Si leggono invece le sue texture, servite con i nomi che il generatore cerca, `textures/block/<variant>.png` con `_top` e `_bottom` dove il blockstate aveva `end`, `top` o `bottom`, così il blockstate e i modelli vengono generati per ogni variante come lo sarebbero per un pack scritto qui.
- Le ricette perdono il loro `data` e ottengono id appiattiti, `forge:ore_shaped` diventa `minecraft:crafting_shaped` con gli ingredienti `ore` come `tag`, le loot table perdono `set_data` allo stesso modo e l'`item` con `data` di un progresso diventa `items`. Lo `background` di un progresso passa da `textures/blocks/` a `textures/block/`.
- Viene portato anche il vocabolario Forge 1.12.2 di una ricetta: un tipo di ingrediente `forge:ore_dict` o `minecraft:item` viene scartato, un ingrediente `minecraft:item_nbt` diventa `forge:nbt` (1.21.1: `neoforge:components`) con il suo nbt passato attraverso i data fixer, `minecraft:item_exists` diventa `forge:item_exists` (1.21.1: ogni condizione prende il proprio nome `neoforge`, sotto `neoforge:conditions`), un oggetto senza namespace prende quello della ricetta e `data` 32767 diventa un elenco di ogni variante. Una `#CONSTANT` dal `_constants.json` di una mod non può seguire, e il log la nomina. Ovunque un elenco nomini oggetti, `name:*` diventa ogni variante che l'oggetto aveva, e un valore singolo prende la prima; ciò raggiunge i risultati di `recipe_removals` e le rimozioni di `furnace`, che vengono portati anch'essi come oggetti. L'`item` o il `with` di un'incudine scritto come `name:*` diventa un elenco di ogni variante, e una qualsiasi risponde.
- Le loot table rinominate dopo 1.12.2 vengono rinominate ovunque un pack ne nomini una: il bersaglio di un `loot_injections`, il bersaglio di un `loot_removals` e i relativi id degli oggetti, una tabella di `player_loot` e una voce `loot_table` (1.21.1: il suo `value`), così `minecraft:entities/zombie_pigman` diventa `minecraft:entities/zombified_piglin`. `killed_by_player` con `inverse` diventa una condizione `inverted`, `entity_properties` con `on_fire` diventa un predicato `flags`, e i nomi di `set_attributes` come `generic.maxHealth` diventano `generic.max_health` (1.21.1: l'operazione prende il suo nuovo nome, e il `name` del modificatore diventa il suo `id`).
- Un override di un blocco 1.12.2 che l'appiattimento ha diviso, come `overrides/minecraft/wool.json`, viene letto come override di ogni blocco che è diventato, tutte e sedici le lane, dato che 1.12.2 cambiava ogni variante in una volta.
- Il `gameLoopFunction` di un file di regole di gioco diventa il tag di funzione `#minecraft:tick`, scritto come `data/minecraft/tags/functions/tick.json`, dato che la regola di gioco non esiste più. I numeri di dimensione propri del pack vengono letti attraverso i suoi file `dimensions`, quindi `"id": 7` in `dimensions/verdant.json` fa di 7 `mypack:verdant` ovunque il pack lo nomini. Entrambi i lati di una coppia `villageBlocks` vengono corretti, la probabilità mantenuta, e un file `registry_remap` può conservare i plurali 1.12.2 `minecraft:blocks` e `minecraft:items`.
- Un modello di mondo che disattiva ogni struttura che 1.12.2 aveva in una dimensione disattiva anche le strutture che solo questa versione ha lì: `ancient_cities`, `buried_treasures`, `ocean_ruins`, `pillager_outposts`, `ruined_portals`, `shipwrecks` e `trail_ruins` nell'Overworld e `nether_fossils` nel Nether. Se lasci attivo uno dei nomi 1.12.2, le strutture nuove restano come sono. Le chiavi di controllo del generatore, `blockWorldGenerators` e le sue compagne, vengono lasciate fuori da un modello convertito con una riga nel log, dato che qui nulla le legge. I nomi di blocco degli strati `generatorOptions` di un modello piatto vengono corretti allo stesso modo, quindi `minecraft:grass` diventa `minecraft:grass_block`.
- Le funzioni vengono riscritte riga per riga nella sintassi dei comandi di questa versione. Gli id con valori di dati passano per gli stessi data fixer, quindi `give @p minecraft:wool 1 14` diventa `give @p minecraft:red_wool 1` e `give @p mypack:materials 1 5` dà la variante il cui `meta` era 5, e l'nbt di oggetti, entità e blocchi viene corretto come lo sarebbe in un mondo (1.21.1: l'nbt di un oggetto diventa i suoi componenti). `testforblock`, `testfor` e `scoreboard players test` diventano `execute if`, `execute <entity> <x> <y> <z> [detect ...]` diventa `execute as ... at @s [positioned ...] [if block ...] run`, `effect` prende `give` e `clear`, `blockdata`, `entitydata` e `replaceitem` diventano `data merge` e `item replace`, e `scoreboard teams` e `scoreboard players tag` diventano `team` e `tag`. I selettori scambiano `score_X_min` e `score_X` con `scores`, `r` e `rm` con `distance`, `l` e `lm` con `level`, `m` con `gamemode`, `c` con `limit` e `sort`, e `rx` e `ry` con `x_rotation` e `y_rotation`. Vengono portati anche i numeri di incantamenti ed effetti, i nomi di particelle e suoni, i numeri di modalità di gioco e difficoltà, la durata in secondi di un `weather` e un `tp` relativo di un'altra entità. Una riga che la conversione non può portare viene trasformata in commento (un `# ` davanti alla riga) e il log nomina il file, la riga e il motivo; la funzione si carica comunque, senza quella riga, finché non viene ripristinata a mano. `block_drops` viene portato così com'è, con il suo `meta` assorbito nel nome del blocco o nelle sue `properties`.
- Il pavimento di un mondo piatto 1.12.2 stava a y 0, e questa versione dispone un mondo piatto dal suo fondo a y -64, quindi la conversione abbassa le altezze di conseguenza. Dove il `worldType` di un modello di mondo è `flat` o `superflat`, il suo `worldSpawn` e il suo `resetSendsTo` scendono di 64 (fino al suo `worldMinHeight` quando ne nomina uno), e così fanno le altezze di `spawn`, `standIn` `at` e `spawnBox` di una squadra e `opens.lobby` di un file di punteggio quando ogni modello di mondo fornito dal pack è piatto. Una dimensione del pack con terreno `flat` abbassa il suo `groundLevel`, e allo stesso modo qualsiasi posizione che nomini quella dimensione (in base al suo `minHeight` quando ne ha uno). Le funzioni non dicono dove girano, quindi quando l'Overworld del pack è piatto ogni y assoluta nelle sue funzioni scende di 64, compresa la `y` di un selettore, e il log lo dice una sola volta; le altezze `~` e `^` vengono lasciate stare. Un mondo con terreno normale mantiene ogni coordinata, dato che la sua superficie resta al livello del mare.
- Un oggetto derivato nomina campi e metodi con i nomi Mojang di questa versione, quindi `toolMaterial` diventa `tier`, `efficiency` diventa `speed`, `hasEffect` diventa `isFoil` e `getItemStackDisplayName` diventa `getName`. Vedi [Oggetti derivati](03-blocks-and-items-1.md#oggetti-derivati).
- File `soulbound`: `items` accetta su questa versione l'id semplice, perché le forme `:meta` e `:*` esistono solo su 1.12.2. La chiave `nbt` legge il tag radice dello stack, che da 1.21 in su è il suo custom data.

Il log contiene una riga di riepilogo per ogni pack convertito e una riga per ogni file che ha spostato, lasciato fuori o non potuto portare, e ogni chiave che questa versione non legge più viene comunque nominata dal parser che la incontra. La conversione è un lavoro al meglio delle possibilità, non un pack finito: leggi quelle righe e completa a mano ciò che nominano, a partire da qualsiasi riga di comando trasformata in commento e da qualsiasi texture per cui non ha trovato un nome. Fai quelle correzioni nella radice del pack o in uno zip separato, mai nella cartella `versions/` scritta dalla conversione: un'altra versione di RDPL riscrive quella cartella da capo.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](01-getting-started.md) · [Successivo →](03-blocks-and-items-1.md)
