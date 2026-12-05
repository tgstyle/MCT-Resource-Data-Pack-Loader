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
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true o false                         | `true`: queste esplosioni vengono gestite in assoluto. `false`: vengono lasciate al botto proprio del gioco                                                                                                                                                                                                                 |
| `processPlayerIgnitedTNT`                                                                                   | true o false                         | `true`: il TNT acceso da un giocatore viene gestito insieme al resto. `false`: viene lasciato al botto proprio del gioco                                                                                                                                                                                                    |
| `customEntitiesToHeal`                                                                                      | elenco di nomi di entità             | Esplosioni di altre mod, indicate come `modid:entity`                                                                                                                                                                                                                                                                       |
| `healFullTrees`                                                                                             | true o false                         | `true`: un albero colpito da un'esplosione viene portato via o ripristinato per intero, invece di essere tranciato. `false`: un albero colpito viene tranciato                                                                                                                                                              |
| `maxTreeSize`                                                                                               | numero                               | Il massimo di blocchi che un albero può rivendicare prima di essere lasciato stare                                                                                                                                                                                                                                          |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | numeri                               | Quanto tempo passa prima che inizi la riparazione, e quanto è irregolare il suo ritmo                                                                                                                                                                                                                                       |
| `overrideBlocks`                                                                                            | true o false                         | `true`: la riparazione sovrascrive ciò che nel frattempo è stato costruito nel buco. `false`: la riparazione lascia ciò che nel frattempo è stato costruito lì                                                                                                                                                              |
| `enableFakeTossedBlocks`                                                                                    | true o false                         | `true`: i detriti che volano via dall'esplosione. `false`: nessun detrito vola via                                                                                                                                                                                                                                          |
| `enableExplosionFlash`                                                                                      | true o false                         | `true`: il lampo luminoso nell'istante dell'esplosione. `false`: nessun lampo                                                                                                                                                                                                                                               |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | numeri                               | Quanto dura il lampo, quanto è luminoso, quante particelle lancia e quante volte pulsa                                                                                                                                                                                                                                      |
| `enableExplosionSmoke`                                                                                      | true o false                         | `true`: la colonna di fumo che segue. `false`: nessun fumo                                                                                                                                                                                                                                                                  |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | numeri                               | Quanto il fumo persiste e quanto è fitto                                                                                                                                                                                                                                                                                    |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true o false                         | `playerTNTAlwaysDrops` `true`: il TNT di un giocatore fa sempre cadere oggetti reali e rimuove i blocchi, qualunque sia la modalità dell'esplosione; `false`: segue la modalità. `playerTNTDropFullBlocks` `true`: quei drop sono i blocchi interi, come con il tocco di seta; `false`: i normali drop dei blocchi          |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true o false                         | `enableDropSuppression` `true`: nelle modalità di riparazione e lancio nessun oggetto vagante (semi, bastoncini, liane) compare da un'esplosione; `false`: possono comparire. `dtSpecialDrops` `true`: i blocchi di Dynamic Trees fanno cadere il tronco semplice e i bastoncini; `false`: i drop completi di Dynamic Trees |
| `preventMobDrops`                                                                                           | true o false                         | `true`: i mob uccisi da un'esplosione non lasciano drop. `false`: lasciano comunque drop, come in vanilla                                                                                                                                                                                                                   |
| `blockConversions`                                                                                          | elenco di regole                     | In cosa si trasforma un blocco colpito invece di tornare com'era, così una costruzione si consuma di un passo a ogni esplosione                                                                                                                                                                                             |

`blockConversions` decide in cosa si trasforma un blocco colpito invece di tornare com'era. Una regola si legge `<source>=<result>[@chance]`: l'origine è un id di blocco, o un tag di blocco con un `#` iniziale; il risultato è un id di blocco, o `nothing` per lasciare lo spazio vuoto; la probabilità va da 0.0 a 1.0 e vale 1.0 se omessa. Vale la prima regola che corrisponde, quindi le regole specifiche stanno sopra quelle generiche, e un blocco che è già il risultato di una regola non viene mai convertito di nuovo: un muro cede un passo a ogni esplosione anziché consumarsi del tutto.

**Aspetto completamente vanilla:** `EJECT_DROPS` più `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` e `playerTNTAlwaysDrops` tutti `false`. Ogni chiave può essere impostata per dimensione.

**I client vanilla** non vedono nulla di insolito. Il lampo è l'unica funzione che piazza un blocco, quindi con `vanillaClients` impostato a `true` viene forzato su disattivato; tutto il resto sono particelle e oggetti che un client semplice comprende.

Non sono chiavi del pack: il logging di debug di Blast Plaster e l'abbinamento tra tronchi e foglie (l'identificazione degli alberi deve avere un'unica risposta in tutto il gioco). Entrambi restano nella configurazione di Blast Plaster.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](09-control-2.md) · [Successivo →](11-reference.md)
