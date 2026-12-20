[Indice](../../HOWTO.md#italiano) · [← Precedente](09-control-2.md) · [Successivo →](11-reference.md)

# Altre mod

## Universal Tweaks

*altre mod*

Universal Tweaks si sovrappone a diversi ritocchi vanilla di questa mod. Dove si sovrappongono, questa mod si fa da parte (registrandolo ogni volta, con il nome di ciò che è stato saltato) invece di far modificare lo stesso metodo a due mod.

| Cosa si sovrappone             | Quando questa mod si fa da parte             |
| ------------------------------ | -------------------------------------------- |
| `promptLeafDecay`              | Universal Tweaks ha `Fast Leaf Decay` attivo |
| `lenientPaths`                 | Universal Tweaks ha `Lenient Paths` attivo   |
| `cactusMaxHeight`              | Universal Tweaks è installato                |
| `caneMaxHeight`                | Universal Tweaks è installato                |
| Ritorno dal portale del Nether | Universal Tweaks è installato                |

Le prime due leggono gli interruttori propri di Universal Tweaks da `config/Universal Tweaks - Tweaks.cfg`, quindi disattivarne uno lì restituisce il compito a questa mod. La coppia delle altezze non ha un interruttore del genere da leggere, solo `Cactus Size` e `Sugar Cane Size`, quindi questa mod si fa da parte ogni volta che Universal Tweaks è presente e l'altezza va impostata lì.

**Ritorno dal portale del Nether**: questa mod registra dove sei entrato nel Nether e ti riporta lì, invece della ricerca del portale più vicino di vanilla. Universal Tweaks ha una gestione propria, quindi viene saltata del tutto quando è installato.

**Nulla di tutto questo tocca un pack.** Tutto quanto sopra riguarda cactus, canne, foglie, sentieri e portali di Minecraft. I blocchi definiti dal tuo pack portano il proprio comportamento, e i portali dei pack in `portals/*.json` sono un sistema separato che Universal Tweaks non vede mai.

## Mo' Villages

*altre mod*

Mo' Villages aggiunge biomi dei villaggi e cambia i materiali dei villaggi, due cose che anche i pack possono impostare. A differenza delle sovrapposizioni con Universal Tweaks, qui l'ultima parola resta al pack.

| Cosa si sovrappone                | Cosa succede                                                                                                                                                                                                                |
| --------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing` per i villaggi | Mo' Villages imposta la propria spaziatura da `villageDistance` dopo che questa mod ha fatto la sua richiesta. Se un pack ha indicato una spaziatura, questa mod rimette il proprio numero e lo dice una volta sola nel log |
| `villageBlocks`                   | Mo' Villages cambia i materiali dei villaggi per bioma e segna il cambio come definitivo. La mappa di un pack viene applicata dopo, quindi vince il pack                                                                    |
| `structureBiomes` per i villaggi  | Mo' Villages aggiunge i propri biomi all'elenco del gioco. Una whitelist di un pack decide comunque cosa sopravvive                                                                                                         |

Qui non c'è nulla da attivare. Se un pack non indica né spaziatura né mappa dei blocchi, Mo' Villages viene lasciata libera di fare come vuole.

Due cose da sapere quando sono installate entrambe. Mo' Villages imposta anche `minTownSeparation`, che in 1.12 non fa assolutamente nulla: il campo viene scritto una volta e non è mai letto, né dal gioco né da questa mod. E i blocchi di un villaggio vengono decisi per bioma da Mo' Villages prima che `villageBlocks` venga eseguito, quindi mappare sia il blocco originale sia quello in cui Mo' Villages lo ha cambiato intercetta un villaggio in entrambi i casi, `minecraft:cobblestone=...` e `minecraft:brick_block=...` insieme.

## CoFH World

*altre mod*

Le mod che richiedono CoFH World si caricano anche senza, il requisito viene rimosso automaticamente, tranne per le mod che chiamano davvero la sua API e andrebbero in crash.

La loro generazione non avviene allora, perché è CoFH World a leggere i loro `assets/<modid>/world/*.json`. Si prevede che un pack la copra.

In mancanza di ciò, `readCofhWorldFiles` legge quei file direttamente dai jar delle mod e li genera tramite questa mod. È `false` per impostazione predefinita e si fa da parte quando è installato il vero CoFH World, che allora genera normalmente. Ogni generatore e distribuzione di CoFH che produce qualcosa viene convertito, associato alle forme e alle propagazioni descritte sopra. Le forme sono la geometria propria di questa mod, quindi un lago o una guglia non avranno un aspetto identico. Elenchi di strutture con peso, tabelle di rotazione e specchiatura, elenchi di blocchi ignorati e l'assottigliamento delle stalagmiti vengono tutti riportati. L'assottigliamento è ricostruito per forma e non per formula, quindi il profilo di una guglia è vicino ma non identico.

Tradurre i file in un pack è la strada supportata, e l'unico modo per cambiare ciò che generano.

## Lost Cities

*altre mod*

Lost Cities sostituisce il generatore dell'Overworld con uno proprio, quindi tutto ciò che è collegato al generatore ordinario smetterebbe di funzionare nei suoi mondi. Una compatibilità che si carica solo quando Lost Cities è installata riporta tre cose:

- `generatorOptions` plasma il terreno tra le città e sotto di esse. Lost Cities legge solo le impostazioni di rumore, quindi livello del suolo, livello dell'acqua, grotte, laghi e interruttori delle strutture derivano dai suoi profili, e `seaLevel` non fa nulla nei suoi mondi; il riepilogo nel log lo dice. `terrainWorldTypes` lo regola come qualsiasi altro tipo, con corrispondenza `lostcities`.
- Un mondo vuoto funziona, compreso quello che nasce da un elenco di biomi completamente bloccato. Città e terreno spariscono entrambi, e piattaforma e spawn si comportano come ovunque.
- Lo `stoneBlock` di un bioma del pack sostituisce la pietra sotto di esso, su ogni tipo di paesaggio di Lost Cities: normale, fluttuante, spaziale e caverna.

Le città stesse non spetta a questa mod modificarle. Quanto sono grandi e quanto sono comuni, di cosa sono fatti gli edifici, livello del suolo e dell'acqua, tutto vive nei file di profilo propri di Lost Cities in `config/lostcities`, e il suo JSON degli edifici passa dalla sua impostazione `assets` nello stesso posto. Un pack che distribuisce un mondo Lost Cities distribuisce quei file insieme a esso, come farebbe con la configurazione di qualsiasi altra mod.

`worldType` impostato su `lostcities` rende ogni nuovo mondo un mondo Lost Cities, come lo rende `biomesop` o `realistic`. Forzare un tipo scarta le impostazioni che il mondo avrebbe portato, quindi il mondo finisce sul profilo predefinito di Lost Cities, e `defaultProfile` in `config/lostcities/general.cfg` indica quale sia. All'inverso, un pack che forza un tipo diverso toglie Lost Cities a un giocatore che l'aveva scelta, quindi un pack che vuole lasciare quella scelta aperta aggiunge `lostcities` a `worldTypeExceptions`.

Tutto il resto non è mai passato dal generatore e funziona come ovunque: il worldgen del pack, il blocco di minerali e biomi, la spaziatura delle strutture e i generatori di mostri, la roccia di fondo piatta, il retrogen, la pregenerazione, e le sue due loot table dei bauli si sostituiscono e si iniettano come tutte le altre.

## Integrazione con Blast Plaster

*altre mod*

`<namespace>/blastplaster/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano.

Blast Plaster (una dipendenza di questa mod) gestisce il comportamento dopo l'esplosione: riparazione dei crateri blocco per blocco, abbattimento degli alberi consapevole della loro forma, controllo dei drop. Da solo legge una configurazione globale. Pilotato da un pack risponde **per dimensione**, e il pack consegna la decisione invece di chiedere ai giocatori di modificare una configurazione. Anche l'abbattimento degli alberi nei villaggi riusa la sua geometria degli alberi, ed è per questo che un albero sopra una strada nuova cade per intero. Senza file del pack, Blast Plaster si comporta esattamente come se fosse installato da solo.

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
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#logWood=minecraft:log:0@0.5"],
  "dimensions": {
    "-1": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "1": { "enableExplosionSmoke": false }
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
| `overrideBlocks`                                                                                            | true o false                         | `true`: la riparazione sovrascrive ciò che nel frattempo è stato costruito nel buco. `false`: la riparazione lascia com'è ciò che è stato costruito lì                                                                                                                                                                      |
| `enableFakeTossedBlocks`                                                                                    | true o false                         | `true`: i detriti che volano via dall'esplosione. `false`: nessun detrito vola via                                                                                                                                                                                                                                          |
| `enableExplosionFlash`                                                                                      | true o false                         | `true`: il lampo luminoso nell'istante dell'esplosione. `false`: nessun lampo                                                                                                                                                                                                                                               |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | numeri                               | Quanto dura il lampo, quanto è luminoso, quante particelle lancia e quante volte pulsa                                                                                                                                                                                                                                      |
| `enableExplosionSmoke`                                                                                      | true o false                         | `true`: la colonna di fumo che segue. `false`: nessun fumo                                                                                                                                                                                                                                                                  |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | numeri                               | Quanto il fumo persiste e quanto è fitto                                                                                                                                                                                                                                                                                    |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true o false                         | `playerTNTAlwaysDrops` `true`: il TNT di un giocatore fa sempre cadere oggetti reali e rimuove i blocchi, qualunque sia la modalità dell'esplosione; `false`: segue la modalità. `playerTNTDropFullBlocks` `true`: quei drop sono i blocchi interi, come con il tocco di seta; `false`: i normali drop dei blocchi          |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true o false                         | `enableDropSuppression` `true`: nelle modalità di riparazione e lancio nessun oggetto vagante (semi, bastoncini, liane) compare da un'esplosione; `false`: possono comparire. `dtSpecialDrops` `true`: i blocchi di Dynamic Trees fanno cadere il tronco semplice e i bastoncini; `false`: i drop completi di Dynamic Trees |
| `preventMobDrops`                                                                                           | true o false                         | `true`: i mob uccisi da un'esplosione non lasciano drop. `false`: lasciano comunque drop                                                                                                                                                                                                                                    |
| `blockConversions`                                                                                          | elenco di regole                     | In cosa si trasforma un blocco colpito invece di tornare com'era, così una costruzione si consuma di un passo a ogni esplosione                                                                                                                                                                                             |

`blockConversions` decide in cosa si trasforma un blocco colpito invece di tornare com'era. Una regola si scrive `<source>=<result>[@chance]`: l'origine è un id di blocco, un id di blocco con un meta (`minecraft:log:1`), oppure un nome del dizionario dei minerali preceduto da `#`; il risultato è un id di blocco, un id di blocco con un meta, oppure `nothing` per lasciare vuoto lo spazio; la probabilità va da 0.0 a 1.0 e vale 1.0 se omessa. Vince la prima regola corrispondente, quindi le regole specifiche vanno sopra quelle generiche, e un blocco che è già il risultato di una regola non viene mai convertito di nuovo: un muro cede un passo a ogni esplosione invece di consumarsi fino a sparire.

**Aspetto completamente vanilla:** `EJECT_DROPS` più `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` e `playerTNTAlwaysDrops` tutti disattivati. Ogni chiave può essere impostata per dimensione.

**I client vanilla** non vedono nulla di insolito. Il lampo è l'unica funzione che piazza un blocco, quindi con `vanillaClients` impostato a `true` viene forzato a `false`; tutto il resto sono particelle e oggetti che un client semplice comprende.

Non sono chiavi del pack: il logging di debug di Blast Plaster e l'abbinamento tra tronchi e foglie (l'identificazione degli alberi deve avere un'unica risposta in tutto il gioco). Entrambi restano nella configurazione di Blast Plaster.

## Materiali di Tinkers' Construct

*altre mod*

`<namespace>/tinker_materials/*.json`

Il nome del file lo scegli tu, si legge solo la cartella, e più file si sommano. Un file aggiunge materiali a Tinkers' Construct, o alla sua build Antique, ed è letto all'avvio prima che Tinkers finisca di caricarsi, così la colata delle parti e le ricette di fonderia che Tinkers costruisce dal fluido di un materiale lo includono. I file con un `requires` non soddisfatto vengono saltati.

```json
{
  "requires": ["tconstruct"],
  "removeMaterials": ["paper"],
  "materials": [
    {
      "id": "rubymetal",
      "color": "#E0115F",
      "displayName": "Ruby Metal",
      "craftable": true,
      "ore": "ingotRuby",
      "repair": [{ "ore": "ingotRuby", "needed": 1, "matched": 1 }],
      "shard": { "item": "minecraft:quartz" },
      "head": { "durability": 400, "speed": 5.0, "attack": 4.0, "level": 2 },
      "handle": { "modifier": 1.2, "durability": 30 },
      "extra": { "durability": 60 },
      "bowString": { "modifier": 1.3 },
      "arrowShaft": { "modifier": 0.8, "bonusAmmo": 5 },
      "fletching": { "accuracy": 0.9, "modifier": 1.1 },
      "traits": ["dense"]
    }
  ],
  "edits": [
    { "id": "flint", "head": { "durability": 999 } },
    { "id": "stone", "removeTraits": ["cheap"] }
  ]
}
```

Chiavi di primo livello:

| Chiave            | Significato                                                                                                                                              |
| ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | Id di mod che devono essere caricati, come in ogni file di contenuto                                                                                     |
| `removeMaterials` | Id di materiali da rimuovere da Tinkers. Viene eseguito per primo nel file, quindi un file può rimuovere un materiale e aggiungerne uno con lo stesso id |
| `materials`       | Nuovi materiali, sotto. Un id già esistente viene saltato con un errore; per quello usa `edits`                                                          |
| `edits`           | Modifiche a materiali già esistenti, sotto. Viene eseguito dopo `materials`                                                                              |

Chiavi di una voce di `materials`:

| Chiave                 | Significato                                                                                                                                                                                                    |
| ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                   | Minuscolo, senza spazi. Obbligatorio                                                                                                                                                                           |
| `color`                | Colore come `#RRGGBB`. Predefinito bianco                                                                                                                                                                      |
| `displayName`          | Nome mostrato in gioco. Senza di esso Tinkers cerca `material.<id>.name` in un file di lingua                                                                                                                  |
| `craftable`            | `true` permette di creare il materiale nel costruttore di parti a partire dai suoi oggetti. Predefinito `false`                                                                                                |
| `fluid`                | Nome di un fluido registrato; il materiale diventa colabile. Un fluido sconosciuto salta il materiale                                                                                                          |
| `ore`                  | Nome nel dizionario dei minerali del lingotto; è anche l'oggetto rappresentativo                                                                                                                               |
| `repair`               | Elenco di oggetti di riparazione. Ognuno ha `ore` oppure `item` (con `meta` facoltativo), `needed` (oggetti consumati, predefinito 1) e `matched` (lingotti di valore di riparazione che danno, predefinito 1) |
| `shard`                | `{"item": "mod:name", "meta": 0}`, l'oggetto restituito come frammento (vale mezzo lingotto)                                                                                                                   |
| `traits`               | Id di tratti esistenti, aggiunti come tratti predefiniti                                                                                                                                                       |
| Blocchi di statistiche | Elencati sotto                                                                                                                                                                                                 |

I blocchi di statistiche si usano in `materials` e in `edits`. In una modifica un campo omesso mantiene il valore attuale del materiale; in un materiale nuovo prende il predefinito.

| Chiave                   | Campi (predefinito)                                                                                                                                                                                                                     |
| ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `head`                   | `durability` (100), `speed` (1.0), `attack` (1.0), `level` (0)                                                                                                                                                                          |
| `handle`                 | `modifier` (1.0), `durability` (0)                                                                                                                                                                                                      |
| `extra`                  | `durability` (0)                                                                                                                                                                                                                        |
| `bow`                    | `drawSpeed` (1.0), `range` (1.0), `damage` (0.0)                                                                                                                                                                                        |
| `bowString`              | `modifier` (1.0)                                                                                                                                                                                                                        |
| `projectile`             | `{}`; segna il materiale come usabile per le punte dei proiettili. Una statistica di testa lo aggiunge da sola                                                                                                                          |
| `arrowShaft`             | `modifier` (1.0), `bonusAmmo` (0)                                                                                                                                                                                                       |
| `fletching`              | `accuracy` (1.0), `modifier` (1.0)                                                                                                                                                                                                      |
| `core`, `plates`, `trim` | Statistiche di Construct's Armory: `core` `durability` (1.0) e `defense` (0.0); `plates` `modifier` (1.0), `durability` (0.0), `toughness` (0.0); `trim` `durability` (0.0). Saltate con un errore se Construct's Armory non è caricato |

Chiavi di una voce di `edits`:

| Chiave                 | Significato                                                                                                         |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------- |
| `id`                   | Un materiale esistente. Un id sconosciuto salta la voce. Obbligatorio                                               |
| Blocchi di statistiche | Sostituisce quel blocco; i campi omessi restano come sono. Una statistica che il materiale non aveva viene aggiunta |
| `traits`               | Id di tratti esistenti da aggiungere come tratti predefiniti                                                        |
| `removeTraits`         | Id di tratti da togliere al materiale, da tutti i suoi elenchi di statistiche                                       |

Le modifiche vengono eseguite all'inizializzazione di RDPL. Construct's Armory aggiunge i suoi tratti di armatura ai materiali vanilla nella propria inizializzazione, quindi rimuoverne uno può non riuscire; le statistiche di armatura non sono toccate.

RDPL non aggiunge alcuna ricetta di fusione per il lingotto; Tinkers costruisce da solo la colata della parte a partire dal fluido. Con `vanillaClients` impostato su `true` non viene registrato nulla di qui, come per ogni altro contenuto che aggiunge al gioco.

Messaggi di log:

- `Loaded N Tinkers material(s)`, `Loaded N Tinkers material edit(s)` e `Loaded N Tinkers material removal(s)`, una volta lette tutte le file.
- `Tinkers material <id> in <file> cannot be removed, since it does not exist`
- `Tinkers edit in <file> names the material '<id>', which does not exist, skipping it`
- `Tinkers material <id> in <file> has no trait <trait> to remove`
- `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`
- `Tinkers material <id> in <file> has a repair item with no ore and no registered item '<item>', skipping it`
- `Tinkers material <id> in <file> names the shard item '<item>', which is not registered, skipping the shard`
- `Tinkers material <id> in <file> has armor stats, which need Construct's Armory, skipping them`

Esclusi:

| Voce                                        | Perché                                                                                                                                        |
| ------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| Definire un tratto nuovo                    | Un tratto di Tinkers è codice Java (una sottoclasse di `ModifierTrait`), quindi non può essere dato. Un materiale usa tratti che esistono già |
| Materiali nascosti                          | Tinkers elimina i materiali nascosti alla fine del post-init, a meno che un'integrazione di Tinkers non li mostri, e un'integrazione è codice |
| Funzione di localizzazione                  | È una funzione di script; `displayName` copre un nome fisso                                                                                   |
| Rimozione di un tratto dall'intero registro | Solo la rimozione da un materiale è dato                                                                                                      |

## Tipi di infusione di Mekanism

*altre mod*

`<namespace>/infusion_types/*.json`

Il nome del file lo scegli tu, si legge solo la cartella, e più file si sommano. Un file aggiunge tipi di infusione a Mekanism, i tipi che il Metallurgic Infuser accetta, e può rendere degli oggetti una fonte di uno di essi. I tipi vengono registrati all'avvio, prima che le texture dei blocchi vengano assemblate, quindi l'icona viene presa dal pacchetto senza altri passaggi. I ponti di ricetta della mod raggiungono poi il nuovo tipo con il suo nome, come `mekanism:metallurgic_infuser` fa tramite `infuse`.

```json
{
  "requires": ["mekanism"],
  "remove": ["fungi"],
  "types": [
    {
      "name": "sapphire",
      "texture": "mypack:blocks/infuse/sapphire",
      "items": [ { "item": "mypack:sapphire_dust", "amount": 10 } ]
    }
  ]
}
```

| Chiave     | Obbligatorio | Valore                  | Predefinito | Cosa fa                                                                                                                                                                                                                      |
| ---------- | ------------ | ----------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no           | elenco di testi         | nessuno     | Mod, namespace del pacchetto o opzioni `config:` che devono essere presenti                                                                                                                                                  |
| `remove`   | no           | elenco di testi         | nessuno     | Nomi di tipi di infusione esistenti da rimuovere, scritti esattamente come li chiama Mekanism. Viene eseguito prima di `types`, quindi un file può rimuovere un tipo e aggiungerne uno con lo stesso nome                    |
| `name`     | sì           | testo                   | nessuno     | Il nome del tipo. Un nome che Mekanism ha già viene registrato e saltato                                                                                                                                                     |
| `texture`  | sì           | posizione della risorsa | nessuno     | L'icona, come percorso sotto `textures/`. `mypack:blocks/infuse/sapphire` è `assets/mypack/textures/blocks/infuse/sapphire.png`, un'immagine 16 per 16. Serve solo al client                                                 |
| `items`    | no           | elenco di oggetti       | nessuno     | Oggetti che contano come questa infusione. Ognuno ha un `item`, scritto come nelle altre cartelle del pacchetto, e un `amount` di 1 o più. Un oggetto o una quantità errati vengono registrati e quell'oggetto viene saltato |

Il nome del tipo nel gioco è la chiave di lingua `infuse.<name>`, che il file lang del pacchetto fornisce. Anche un server ha bisogno del file, dato che un macchinario o un oggetto salvato nomina il suo tipo e Mekanism cerca quel nome al caricamento. Un errore in un tipo viene registrato e non ferma gli altri. Un nome in `remove` che Mekanism non ha viene registrato come `Mekanism infusion type {name} in {key} cannot be removed because no such type exists, skipping it`, e una rimozione fallita come `Mekanism infusion type {name} in {key}: could not remove it: {cause}`.

## Mod per le tombe

*altre mod*

Non serve alcuna configurazione. Gli oggetti di `player_loot` si aggiungono ai normali drop di morte prima che qualsiasi mod per le tombe li legga, quindi finiscono nella tomba insieme all'inventario: funziona con Gravestone, GraveStone Mod, Corail Tombstone e qualsiasi altra mod che legga l'elenco dei drop della morte. Per ogni voce, `dropLoose` aggira l'elenco dei drop così gli oggetti restano a terra per chi ha ucciso invece di finire nella tomba. Chiavi e riserva su `dropLoose`: [Bottino dei giocatori](04-crafting-loot-and-trade.md#bottino-dei-giocatori).

## File di visualizzazione JEI

*altre mod*

`<namespace>/viewer/*.json` (client RDPL)

Il nome del file lo scegli tu, si legge solo la cartella, e più file si sommano. Un file di visualizzazione controlla ciò che JEI mostra senza cambiare il gioco: aggiunge pagine di descrizione, nasconde oggetti, fluidi, ricette e intere categorie, aggiunge pile di oggetti, distingue le varianti di un oggetto e indica i catalizzatori. Senza JEI non fa nulla; Had Enough Items usa i plugin di JEI, quindi legge questi file a sua volta.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#ingotCopper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft.smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft.crafting", "minecraft.smelting"],
  "add_fluids": ["water"],
  "hide_ingredients": [ { "type": "mekanism.client.jei.MekanismJEI.TYPE_GAS", "entries": ["tritium"] } ]
}
```

| Chiave             | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`         | Mod, namespace o opzioni `config:` che devono essere presenti, come in ogni file del pacchetto                                                                                                                                                                                                                                                                                                                                                                                                   |
| `info`             | Ogni voce elenca `items` e un `text`. Il testo è una chiave di lingua, tradotta dalla cartella `assets/<namespace>/lang` del pacchetto quando la pagina viene disegnata. Un elemento scritto come `#nome` indica ogni oggetto registrato con quel nome nel dizionario dei minerali                                                                                                                                                                                                               |
| `hide_recipes`     | Le chiavi di un selettore di ricette (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `match`) nascondono le ricette di crafting per id; JEI porta l'id solo per le ricette di crafting, quindi le altre ricette vengono nascoste per categoria. `types` elenca qui gli id di categoria JEI come `minecraft.fuel`, e nasconde ogni categoria insieme alle sue ricette. Un id che nessun plugin caricato registra viene segnalato nel log e la categoria resta visibile come prima |
| `add_items`        | Pile di oggetti aggiunte all'elenco degli oggetti, scritte come id di oggetto con un `{nbt}` facoltativo, come `minecraft:diamond_sword{tier:2}`. JEI mostra una voce per oggetto, quindi una pila che differisce dall'oggetto semplice solo per il suo NBT compare soltanto se `subtypes` elenca le chiavi NBT di quell'oggetto. Un oggetto sconosciuto viene segnalato nel log e saltato                                                                                                       |
| `hide_items`       | Oggetti nascosti dall'elenco degli oggetti. I nomi si scrivono come nell'elenco `names` di un file disabilitato, e `#nome` indica un nome del dizionario dei minerali. Gli oggetti restano nel gioco                                                                                                                                                                                                                                                                                             |
| `hide_fluids`      | Fluidi nascosti da JEI, per nome del fluido come `lava`. Un nome che non è un fluido registrato viene segnalato nel log e saltato                                                                                                                                                                                                                                                                                                                                                                |
| `subtypes`         | Una mappa che associa un id di oggetto a un elenco di chiavi NBT di primo livello. Le pile di quell'oggetto che differiscono nei valori elencati compaiono in JEI come voci distinte, ciascuna con le sue ricerche di ricette                                                                                                                                                                                                                                                                    |
| `catalysts`        | Ogni voce indica un id di `category` di JEI e gli `items` mostrati come suoi catalizzatori, così la pagina ricette di quella categoria li mostra e una ricerca su di essi trova la categoria                                                                                                                                                                                                                                                                                                     |
| `remove_catalysts` | Ogni voce indica un id di `category` di JEI e gli `items` da togliere dai suoi catalizzatori, qualunque mod li abbia aggiunti; la categoria resta. I nomi si scrivono come in `hide_items`. Un id che nessun plugin registra non trova corrispondenze                                                                                                                                                                                                                                            |
| `hide_info`        | Oggetti scritti come in `hide_items`. Ogni pagina di descrizione della categoria `jei.information` di JEI che ne elenca uno viene nascosta, da qualunque mod sia stata aggiunta                                                                                                                                                                                                                                                                                                                  |
| `category_order`   | Id di categoria JEI. Le categorie elencate vengono prima, in quell'ordine, e le altre seguono nel loro ordine abituale. I file si sommano nell'ordine di caricamento                                                                                                                                                                                                                                                                                                                             |
| `add_fluids`       | Fluidi aggiunti all'elenco degli ingredienti di JEI, per nome del fluido, 1000 mB ciascuno. Un nome che non è un fluido registrato viene segnalato nel log e saltato                                                                                                                                                                                                                                                                                                                             |
| `add_ingredients`  | Per tipi di ingrediente diversi da oggetti e fluidi. Ogni voce ha un `type`, il campo statico `IIngredientType` di un mod scritto `package.Classe.CAMPO` (per esempio `mezz.jei.api.ingredients.VanillaTypes.ENCHANT`), e `entries`, gli id unici JEI degli ingredienti, con un `*` finale per un prefisso. Riporta gli ingredienti registrati che erano stati nascosti; non può creare quelli che JEI non ha mai registrato. Un tipo o una voce non trovati vengono segnalati nel log e saltati |
| `hide_ingredients` | Stesse voci di `add_ingredients`; gli ingredienti corrispondenti vengono nascosti da JEI. Gli ingredienti restano nel gioco. Nasconde anche i fluidi, con il tipo `mezz.jei.api.ingredients.VanillaTypes.FLUID` e l'id JEI di ogni fluido, `fluid:` e il suo nome, per esempio `fluid:lava`.                                                                                                                                                                                                     |
| `groups`           | JEI non ha un'API per i gruppi di oggetti, quindi un file che li elenca viene segnalato nel log una volta per ricaricamento e i gruppi non vengono mostrati                                                                                                                                                                                                                                                                                                                                      |

I file vengono riletti da `/rdpl reload`, perché JEI si riavvia da solo ogni volta che le risorse si ricaricano; F3+T fa lo stesso.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](09-control-2.md) · [Successivo →](11-reference.md)
