[Indice](../../HOWTO.md#italiano) · [← Precedente](09-control-2.md) · [Successivo →](11-reference.md)

# Altre mod

## Integrazione con Blast Plaster

*altre mod*

`<namespace>/blastplaster/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

Blast Plaster gestisce il comportamento dopo le esplosioni: ripristino dei crateri blocco per blocco, abbattimento degli alberi che tiene conto dell'albero intero, controllo dei drop. Da solo legge un'unica configurazione globale. Pilotato da un pack risponde **per dimensione**, e il pack distribuisce la decisione anziché chiedere ai giocatori di modificare una configurazione. Senza file del pack, o senza Blast Plaster installato, nulla di tutto ciò fa qualcosa, e la cartella viene saltata con una riga nel log.

Le chiavi scritte in cima al file valgono ovunque; un blocco `dimensions` le sostituisce per una dimensione in base all'id. Tutto ciò che un pack non nomina mantiene quanto dice la configurazione di Blast Plaster, così un pack imposta le poche che gli interessano e lascia stare il resto.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono.

```json
{
  "explosionMode": "EJECT_DROPS",
  "healCreepers": true,
  "healNonPlayerTNT": true,
  "healWither": true,
  "healAll": false,
  "processPlayerIgnitedTNT": false,
  "customEntitiesToHeal": ["icbmclassic:missile"],
  "healFullTrees": true,
  "maxTreeSize": 400,
  "minimumTicksBeforeHeal": 200,
  "randomTickVar": 20,
  "overrideBlocks": false,
  "enableFakeTossedBlocks": true,
  "enableExplosionFlash": true,
  "explosionFlashDuration": 10,
  "explosionFlashLightLevel": 15,
  "explosionFlashParticleCount": 40,
  "explosionFlashPulses": 2,
  "enableExplosionSmoke": true,
  "explosionSmokeDuration": 100,
  "explosionSmokeParticleCount": 30,
  "playerTNTAlwaysDrops": false,
  "playerTNTDropFullBlocks": false,
  "enableDropSuppression": true,
  "dtSpecialDrops": true,
  "preventMobDrops": false,
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#minecraft:logs=minecraft:stripped_oak_log@0.5"],
  "dimensions": {
    "minecraft:the_nether": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "minecraft:the_end": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` è l'interruttore principale: `HEAL` ripristina il cratere nel tempo, `EJECT_DROPS` lascia il buco e fa cadere circa un terzo dei blocchi (comportamento di vanilla), `VISUAL_TOSS` lascia il buco e non fa cadere nulla. Quando è pilotato da un pack il valore predefinito è `EJECT_DROPS` (non il `HEAL` di Blast Plaster), così un'installazione non configurata si comporta come vanilla.

| Chiave                                                                                                      | Valore                               | Cosa fa                                                                                                                                                                                                                                                                                                                     |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | Cosa succede dopo il botto                                                                                                                                                                                                                                                                                                  |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true o false                         | `true`: queste esplosioni vengono gestite. `false`: non vengono toccate                                                                                                                                                                                                                                                     |
| `processPlayerIgnitedTNT`                                                                                   | true o false                         | `true`: il TNT acceso da un giocatore viene gestito insieme al resto. `false`: non viene toccato                                                                                                                                                                                                                            |
| `customEntitiesToHeal`                                                                                      | elenco di nomi di entità             | Esplosioni di altre mod, indicate come `modid:entity`                                                                                                                                                                                                                                                                       |
| `healFullTrees`                                                                                             | true o false                         | `true`: un albero colpito da un'esplosione viene portato via o ripristinato per intero. `false`: viene tranciato di netto                                                                                                                                                                                                   |
| `maxTreeSize`                                                                                               | numero                               | Il massimo di blocchi che un albero può rivendicare prima di essere lasciato stare                                                                                                                                                                                                                                          |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | numeri                               | Quanto tempo passa prima che inizi la riparazione, e quanto è irregolare il suo ritmo                                                                                                                                                                                                                                       |
| `overrideBlocks`                                                                                            | true o false                         | `true`: la riparazione sovrascrive ciò che nel frattempo è stato costruito nel buco. `false`: la riparazione lascia stare ciò che è stato costruito lì                                                                                                                                                                      |
| `enableFakeTossedBlocks`                                                                                    | true o false                         | `true`: i detriti volano via dall'esplosione. `false`: nessun detrito vola via                                                                                                                                                                                                                                              |
| `enableExplosionFlash`                                                                                      | true o false                         | `true`: il lampo luminoso nell'istante dell'esplosione. `false`: nessun lampo                                                                                                                                                                                                                                               |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | numeri                               | Quanto dura il lampo, quanto è luminoso, quante particelle lancia e quante volte pulsa                                                                                                                                                                                                                                      |
| `enableExplosionSmoke`                                                                                      | true o false                         | `true`: la colonna di fumo che segue. `false`: nessun fumo                                                                                                                                                                                                                                                                  |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | numeri                               | Quanto il fumo persiste e quanto è fitto                                                                                                                                                                                                                                                                                    |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true o false                         | `playerTNTAlwaysDrops` `true`: il TNT di un giocatore fa sempre cadere oggetti reali e rimuove i blocchi, qualunque sia la modalità dell'esplosione; `false`: segue la modalità. `playerTNTDropFullBlocks` `true`: quei drop sono i blocchi interi, come con il tocco di seta; `false`: i normali drop dei blocchi          |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true o false                         | `enableDropSuppression` `true`: nelle modalità di riparazione e lancio nessun oggetto vagante (semi, bastoncini, liane) compare da un'esplosione; `false`: possono comparire. `dtSpecialDrops` `true`: i blocchi di Dynamic Trees fanno cadere il tronco semplice e i bastoncini; `false`: i drop completi di Dynamic Trees |
| `preventMobDrops`                                                                                           | true o false                         | `true`: i mob uccisi da un'esplosione non lasciano drop. `false`: lasciano comunque drop                                                                                                                                                                                                                                    |
| `blockConversions`                                                                                          | elenco di regole                     | In cosa si trasforma un blocco colpito invece di tornare com'era, così una costruzione si consuma di un passo a ogni esplosione                                                                                                                                                                                             |

`blockConversions` decide in cosa si trasforma un blocco colpito invece di tornare com'era. Una regola si legge `<source>=<result>[@chance]`: l'origine è un id di blocco, o un tag di blocco con un `#` iniziale; il risultato è un id di blocco, o `nothing` per lasciare lo spazio vuoto; la probabilità va da 0.0 a 1.0 e vale 1.0 se omessa. Vale la prima regola che corrisponde, quindi le regole specifiche stanno sopra quelle generiche, e un blocco che è già il risultato di una regola non viene mai convertito di nuovo: un muro cede un passo a ogni esplosione anziché consumarsi del tutto.

**Aspetto completamente vanilla:** `EJECT_DROPS` più `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` e `playerTNTAlwaysDrops` tutti `false`. Ogni chiave può essere impostata per dimensione.

**I client vanilla** non vedono nulla di insolito. Il lampo è l'unica funzione che piazza un blocco, quindi con `vanillaClients` impostato a `true` viene forzato su `false`; tutto il resto sono particelle e oggetti che un client semplice comprende.

Non sono chiavi del pack: il logging di debug di Blast Plaster e l'abbinamento tra tronchi e foglie (l'identificazione degli alberi deve avere un'unica risposta in tutto il gioco). Entrambi restano nella configurazione di Blast Plaster.

## File di visualizzazione delle ricette

*altre mod*

`data/<namespace>/viewer/*.json` (client RDPL)

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Un file di visualizzazione modella ciò che il visualizzatore di ricette mostra senza cambiare il gioco: aggiunge pagine di descrizione, nasconde oggetti, fluidi, ricette e intere categorie, aggiunge pile di oggetti, distingue le varianti di un oggetto, indica i catalizzatori e raggruppa oggetti in gruppi. Funziona con JEI, REI ed EMI, e non fa nulla senza uno di loro; la tabella dopo le chiavi dice che cosa legge ciascun visualizzatore.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#c:ingots/copper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft:smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft:smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft:smelting", "minecraft:crafting"],
  "add_fluids": ["minecraft:water"],
  "hide_ingredients": [ { "type": "mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK", "entries": ["minecraft:lava"] } ],
  "groups": [ { "id": "mypack:runes", "name": "mypack.group.runes", "items": ["mypack:rune_blade"] } ]
}
```

| Chiave             | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mod, namespace o opzioni `config:` che devono essere presenti, come in ogni file del pacchetto                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `info`             | Ogni voce elenca `items` e un `text`. Il testo è una chiave di lingua, tradotta da `assets/<namespace>/lang` del pacchetto quando la pagina viene disegnata. Un oggetto scritto come `#nome` è ogni oggetto di quel tag di oggetti                                                                                                                                                                                                                                                                                        |
| `hide_recipes`     | Le chiavi di un selettore di ricette (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `paths`, `match`) nascondono le ricette di crafting per id; le altre ricette si nascondono per categoria. `types` elenca id come `minecraft:fuel` e nasconde ciascuno con le sue ricette; la tabella dopo le chiavi dice che tipo di id accetta ciascun visualizzatore. Un id che nessun plugin caricato registra viene segnalato nel log e la categoria resta visibile come prima                                   |
| `add_items`        | Pile di oggetti aggiunte all'elenco degli oggetti, scritte come id di oggetto con `{nbt}` facoltativo, come `minecraft:diamond_sword{tier:2}`; l'NBT diventa dato dell'oggetto, e le chiavi per cui il gioco non ha un componente restano come dati personalizzati. JEI mostra una voce per oggetto, quindi una pila che differisce dall'oggetto semplice solo per i dati personalizzati compare solo quando `subtypes` nomina quelle chiavi per il suo oggetto. Un oggetto sconosciuto viene segnalato nel log e saltato |
| `hide_items`       | Oggetti nascosti dall'elenco. I nomi si scrivono come nel `names` di un file disattivato, e `#nome` prende un tag di oggetti. Gli oggetti restano nel gioco                                                                                                                                                                                                                                                                                                                                                               |
| `hide_fluids`      | Fluidi nascosti in JEI, per id di fluido come `minecraft:lava`; un nome senza namespace è letto come `minecraft`. Un nome che non è un fluido registrato viene segnalato nel log e saltato                                                                                                                                                                                                                                                                                                                                |
| `subtypes`         | Una mappa da id di oggetto a un elenco di chiavi di dati personalizzati di primo livello. Le pile di quell'oggetto che differiscono nei valori elencati compaiono in JEI come voci distinte, ciascuna con le sue ricerche di ricette                                                                                                                                                                                                                                                                                      |
| `catalysts`        | Ogni voce nomina un id di `category` JEI e gli `items` mostrati come catalizzatori, così la pagina ricette di quella categoria li mostra e una ricerca su di essi trova la categoria                                                                                                                                                                                                                                                                                                                                      |
| `groups`           | Ogni voce ha un `id`, un `name` che è una chiave di lingua, e `items` scritti come in `hide_items`. REI le mostra come voci ripiegabili nell'elenco degli oggetti. JEI ed EMI non hanno un'API per i gruppi di oggetti, quindi un file che li elenca viene segnalato nel log e i gruppi non vengono mostrati                                                                                                                                                                                                              |
| `remove_catalysts` | Ogni voce indica un id di `category` di JEI, come `minecraft:smelting`, e gli `items` da togliere dai suoi catalizzatori, qualunque mod li abbia aggiunti; la categoria resta. I nomi si scrivono come in `hide_items`. Un id che nessun plugin registra non trova corrispondenze                                                                                                                                                                                                                                         |
| `hide_info`        | Oggetti scritti come in `hide_items`. Ogni pagina di descrizione della categoria informazioni di JEI che ne elenca uno viene nascosta, da qualunque mod sia stata aggiunta                                                                                                                                                                                                                                                                                                                                                |
| `category_order`   | Id di categoria del visualizzatore, come `minecraft:smelting`. Le categorie elencate vengono prima, in quell'ordine, e le altre seguono nel loro ordine abituale. I file si sommano nell'ordine di caricamento                                                                                                                                                                                                                                                                                                            |
| `add_fluids`       | Fluidi aggiunti all'elenco degli ingredienti per id del fluido, come `minecraft:water`, 1000 mB ciascuno. Un nome senza namespace è letto come `minecraft`. Un id che non è un fluido registrato viene segnalato nel log e saltato                                                                                                                                                                                                                                                                                        |
| `add_ingredients`  | Ogni voce ha un `type` e `entries`. Il tipo è un campo statico di JEI scritto `package.Classe.CAMPO`, come `mezz.jei.api.constants.VanillaTypes.ITEM_STACK`, oppure un id di tipo di REI o EMI come `minecraft:item` o `minecraft:fluid`. Le voci sono id di registro, con un `*` finale come jolly. Riporta solo ciò che un file del visualizzatore ha nascosto nello stesso caricamento, mai ciò che ha nascosto un altro mod; un tipo o una voce non trovati vengono saltati e segnalati nel log                       |
| `hide_ingredients` | Stesse voci di `add_ingredients`; gli ingredienti corrispondenti vengono nascosti nel visualizzatore. Gli ingredienti restano nel gioco. Un tipo fluido di JEI è `mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK` con l'id di ogni fluido, come `minecraft:lava`                                                                                                                                                                                                                                                         |

Che cosa legge ciascun visualizzatore:

| Chiave             | JEI                                     | REI                                                                                                                                                       | EMI                                                                                                                                    |
| ------------------ | --------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `info`             | sì                                      | sì                                                                                                                                                        | sì                                                                                                                                     |
| `hide_recipes`     | sì, `types` accetta id di categoria JEI | sì, `types` accetta id di tipo di ricetta o id di categoria REI; un id vanilla di JEI come `minecraft:fuel` corrisponde a `minecraft:plugins/fuel` di REI | sì, per le ricette del gestore ricette del gioco, tramite le chiavi del selettore o `types`; `types` accetta anche id di categoria EMI |
| `add_items`        | sì                                      | sì                                                                                                                                                        | sì                                                                                                                                     |
| `hide_items`       | sì                                      | sì                                                                                                                                                        | sì                                                                                                                                     |
| `hide_fluids`      | sì                                      | sì                                                                                                                                                        | sì                                                                                                                                     |
| `subtypes`         | sì                                      | sì                                                                                                                                                        | sì                                                                                                                                     |
| `catalysts`        | sì                                      | sì                                                                                                                                                        | sì, `category` accetta un id di categoria EMI                                                                                          |
| `groups`           | no                                      | sì, come voci ripiegabili                                                                                                                                 | no, segnalato come non supportato                                                                                                      |
| `remove_catalysts` | sì                                      | sì                                                                                                                                                        | sì, applicato dopo che tutti i plugin si sono registrati, quindi una postazione aggiunta più tardi da un mod resta                     |
| `hide_info`        | sì                                      | sì                                                                                                                                                        | sì                                                                                                                                     |
| `category_order`   | sì                                      | sì, messo per primo nell'ordine delle categorie di REI per la sessione; REI lo salva nella propria configurazione solo quando REI salva                   | sì                                                                                                                                     |
| `add_fluids`       | sì                                      | sì                                                                                                                                                        | sì                                                                                                                                     |
| `add_ingredients`  | come `hide_ingredients`                 | come `hide_ingredients`; un add vince su un hide della stessa voce                                                                                        | come `hide_ingredients`                                                                                                                |
| `hide_ingredients` | sì                                      | sì, tipo `minecraft:item` o `minecraft:fluid` o qualunque id di tipo di voce di REI                                                                       | sì per oggetti e fluidi; qualunque altro tipo viene segnalato nel log e saltato                                                        |

I file vengono letti ogni volta che il visualizzatore di ricette parte, quindi una modifica si vede dopo il suo riavvio.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](09-control-2.md) · [Successivo →](11-reference.md)
