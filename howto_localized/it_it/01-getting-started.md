[Indice](../../HOWTO.md#italiano) · [← Precedente](00-resource-data-pack-loader.md) · [Successivo →](02-how-packs-work.md)

# Per iniziare

## Cos'è

*per iniziare*

Resource Data Pack Loader (RDPL) legge una sola cartella, `rdploader`, e svolge tre compiti:

- **Override.** Un file nella cartella sostituisce quello che il gioco o una mod avrebbe caricato. Nessun interruttore, nessuna configurazione per mondo, niente da attivare per i giocatori.
- **Nuovi contenuti.** Le definizioni JSON registrano blocchi, oggetti, fluidi, biomi, dimensioni, pozioni e villici. Niente Java, niente jar.
- **Controllo.** Blocca la generazione di minerali, biomi, strutture o ricette, appiattisci la roccia di fondo, imposta i tassi di spawn, svuota l'Overworld, definisci le impostazioni predefinite del mondo.

## Dove vanno i file

*per iniziare*

Ogni percorso in questa guida è scritto a partire da `assets/`, quindi `<namespace>/blocks/*.json` corrisponde a `assets/mypack/blocks/ruby_ore.json` su disco per un pack il cui namespace è `mypack`. Ogni sezione ripete il proprio percorso sotto il titolo, con una nota su cosa diventa quel percorso.

| Percorso                                                                                        | Cosa contiene                                                                                                                                                                                                                                                    |
| ----------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/blocks/*.json`                                                                     | Definizioni dei blocchi. [Blocchi](03-blocks-and-items-1.md#blocchi)                                                                                                                                                                                             |
| `<namespace>/items/*.json`                                                                      | Definizioni degli oggetti. [Oggetti](03-blocks-and-items-2.md#oggetti)                                                                                                                                                                                           |
| `<namespace>/fluids/*.json`                                                                     | Fluidi, con un blocco e un secchio. [Fluidi](03-blocks-and-items-2.md#fluidi)                                                                                                                                                                                    |
| `<namespace>/fluid_rules/*.json`                                                                | Reazioni sull'acqua e sulla lava vanilla. [Regole su acqua e lava](03-blocks-and-items-2.md#regole-su-acqua-e-lava)                                                                                                                                              |
| `<namespace>/materials/*.json`                                                                  | Materiali di strumenti e armature. [Materiali, schede, suoni, dizionario dei minerali](03-blocks-and-items-2.md#materiali-schede-suoni-dizionario-dei-minerali)                                                                                                  |
| `<namespace>/tabs/*.json`                                                                       | Schede creative. [Materiali, schede, suoni, dizionario dei minerali](03-blocks-and-items-2.md#materiali-schede-suoni-dizionario-dei-minerali)                                                                                                                    |
| `<namespace>/sounds/*.json`                                                                     | Eventi sonori. [Materiali, schede, suoni, dizionario dei minerali](03-blocks-and-items-2.md#materiali-schede-suoni-dizionario-dei-minerali)                                                                                                                      |
| `<namespace>/oredict/*.json`                                                                    | Nomi del dizionario dei minerali. [Materiali, schede, suoni, dizionario dei minerali](03-blocks-and-items-2.md#materiali-schede-suoni-dizionario-dei-minerali)                                                                                                   |
| `<namespace>/biomes/*.json`                                                                     | Definizioni dei biomi. [Biomi](06-the-world-1.md#biomi)                                                                                                                                                                                                          |
| `<namespace>/worldgen/*.json`                                                                   | Cosa si genera e dove. [Voci di worldgen](07-generating-the-world.md#voci-di-worldgen)                                                                                                                                                                           |
| `<namespace>/caveregions/*.json`                                                                | Regioni con nome dipinte sul sottosuolo. [Regioni di grotte](06-the-world-2.md#regioni-di-grotte)                                                                                                                                                                |
| `<namespace>/dimensions/*.json`                                                                 | Definizioni delle dimensioni. [Dimensioni](06-the-world-1.md#dimensioni)                                                                                                                                                                                         |
| `<namespace>/celestial/*.json`                                                                  | Sistemi stellari e corpi celesti per la mappa di Galacticraft. [Corpi celesti di Galacticraft](06-the-world-1.md#corpi-celesti-di-galacticraft)                                                                                                                  |
| `<namespace>/worldtemplates/*.json`                                                             | Le impostazioni di un intero mondo in un solo file. [Modelli di mondo](06-the-world-1.md#modelli-di-mondo)                                                                                                                                                       |
| `<namespace>/worldintro/*.json`                                                                 | Pagine mostrate quando un giocatore entra nel mondo. [Introduzione al mondo](08-game-modes.md#introduzione-al-mondo)                                                                                                                                             |
| `<namespace>/gates/*.json`                                                                      | Condizioni su portali e dimensioni. [Portali e varchi](06-the-world-2.md#portali-e-varchi)                                                                                                                                                                       |
| `<namespace>/gamerules/*.json`                                                                  | Regole di gioco per i nuovi mondi. [Regole di gioco](06-the-world-1.md#regole-di-gioco)                                                                                                                                                                          |
| `<namespace>/teams/*.json`                                                                      | Fazioni nello scoreboard vanilla e cosa vi si unisce. [Squadre](08-game-modes.md#squadre)                                                                                                                                                                        |
| `<namespace>/scoring/*.json`                                                                    | Obiettivi, punti e come finisce una partita. [Punteggio](08-game-modes.md#punteggio)                                                                                                                                                                             |
| `<namespace>/raids/*.json`                                                                      | Ondate che attaccano un villaggio quando un giocatore vi porta un Cattivo presagio. [Incursioni](08-game-modes.md#incursioni)                                                                                                                                    |
| `<namespace>/entities/*.json`                                                                   | Varianti di entità costruite su entità già esistenti. [Varianti delle entità](05-creatures-and-hazards-1.md#varianti-delle-entità)                                                                                                                               |
| `<namespace>/hardness/*.json`                                                                   | Tempo di estrazione e moltiplicatori di esplosione per gruppi di blocchi. [Gruppi di durezza](03-blocks-and-items-2.md#gruppi-di-durezza)                                                                                                                        |
| `<namespace>/ranks/*.json`                                                                      | Livelli casuali che un mob può estrarre quando compare: salute extra, danno, effetti, bottino e un'etichetta di nome. [Ranghi dei mob](05-creatures-and-hazards-1.md#ranghi-dei-mob)                                                                             |
| `<namespace>/hearts/*.json`                                                                     | Cuori in più che un giocatore guadagna con progressi, una dieta varia o il punteggio di una squadra, conservati insieme al giocatore, e i modi per perderli di nuovo. [Ricompense di salute massima](05-creatures-and-hazards-1.md#ricompense-di-salute-massima) |
| `<namespace>/orders/*.json`                                                                     | Lavori che le varianti di entità svolgono per un giocatore presso un baule. [Ordini di lavoro](05-creatures-and-hazards-2.md#ordini-di-lavoro)                                                                                                                   |
| `<namespace>/exposures/*.json`                                                                  | Pericoli che espongono i giocatori vicino a blocchi con nome, mentre portano oggetti con nome o in dimensioni, biomi, strutture, regioni di grotte o altezze con nome. [Esposizioni](05-creatures-and-hazards-2.md#esposizioni)                                  |
| `<namespace>/enchanting/*.json`                                                                 | Ciò che il tavolo per incantesimi offre, chiede e toglie: per incantesimo, per oggetto e in tutto. [Tavolo per incantesimi](04-crafting-loot-and-trade.md#tavolo-per-incantesimi)                                                                                |
| `<namespace>/sleeping/*.json`                                                                   | Se un letto imposta il punto di spawn, quanti giocatori devono dormire per saltare la notte e le righe che compaiono quando i giocatori dormono, si svegliano e arriva il mattino. [Dormire](04-crafting-loot-and-trade.md#dormire)                              |
| `<namespace>/overrides/<target>/<name>.json`                                                    | Proprietà di blocchi, oggetti e tipi di pozione esistenti, modificate sul posto. [Override delle proprietà](03-blocks-and-items-2.md#override-delle-proprietà)                                                                                                   |
| `<namespace>/villages/*.json`                                                                   | Lotti che i villaggi possono costruire. [Lotti dei villaggi](07-generating-the-world.md#lotti-dei-villaggi)                                                                                                                                                      |
| `<namespace>/pathintersects/*.json`                                                             | Disegni dipinti dove si incontrano le strade dei villaggi. [Strade dei villaggi](09-control-2.md#strade-dei-villaggi)                                                                                                                                            |
| `<namespace>/structuremaps/*.json`                                                              | Modelli composti in un unico grande edificio su una griglia. [Mappe delle strutture](07-generating-the-world.md#mappe-delle-strutture)                                                                                                                           |
| `<namespace>/citymaps/*.json`                                                                   | Una pianta stradale disegnata da cui viene tracciato un villaggio, anziché farlo crescere. [Mappe della disposizione delle città](07-generating-the-world.md#mappe-della-disposizione-delle-città)                                                               |
| `<namespace>/portalframes/*.json`                                                               | Telai che un giocatore può costruire e accendere. [Telai del portale](06-the-world-2.md#telai-del-portale)                                                                                                                                                       |
| `<namespace>/blastplaster/*.json`                                                               | Cosa fa Blast Plaster dopo un'esplosione, per dimensione. [Integrazione con Blast Plaster](10-other-mods.md#integrazione-con-blast-plaster)                                                                                                                      |
| `<namespace>/structures/*.nbt`                                                                  | Modelli, per arboscelli, `imprint` e override delle mod. [Cosa puoi sovrascrivere](02-how-packs-work.md#cosa-puoi-sovrascrivere)                                                                                                                                 |
| `<namespace>/recipes/*.json`                                                                    | Ricette di crafting, aggiunte o sostituite. [Cosa puoi sovrascrivere](02-how-packs-work.md#cosa-puoi-sovrascrivere)                                                                                                                                              |
| `<namespace>/recipe_removals/*.json`                                                            | Ricette eliminate per nome, namespace o risultato. [Cosa puoi sovrascrivere](02-how-packs-work.md#cosa-puoi-sovrascrivere)                                                                                                                                       |
| `<namespace>/recipe_swaps/*.json`                                                               | Un oggetto sostituito con un altro nelle ricette di creazione e di fornace. [Scambi di ricette](04-crafting-loot-and-trade.md#scambi-di-ricette)                                                                                                                 |
| `<namespace>/recipe_locks/*.json`                                                               | Ricette che restano chiuse finché un giocatore non ottiene un progresso. [Blocchi delle ricette](04-crafting-loot-and-trade.md#blocchi-delle-ricette)                                                                                                            |
| `<namespace>/craft_rules/*.json`                                                                | Cosa producono le ricette di crafting con nome, cosa lasciano nella griglia e chi può crearle. [Regole di creazione](04-crafting-loot-and-trade.md#regole-di-creazione)                                                                                          |
| `<namespace>/for_each/*.json`                                                                   | Generatori che scrivono file del pack da un modello, una volta per corrispondenza. [Generatori](04-crafting-loot-and-trade.md#generatori)                                                                                                                        |
| `<namespace>/spawn_locks/*.json`                                                                | Mob che non compaiono finché non valgono le condizioni. [Blocchi di spawn](05-creatures-and-hazards-1.md#blocchi-di-spawn)                                                                                                                                       |
| `<namespace>/spawn_swaps/*.json`                                                                | I mob che compaiono vengono sostituiti da altri, con copie in più. [Scambi di spawn](05-creatures-and-hazards-1.md#scambi-di-spawn)                                                                                                                              |
| `<namespace>/hurt_rules/*.json`                                                                 | I mob che colpiscono altri mob vengono annullati o eseguono una funzione. [Regole di danno](05-creatures-and-hazards-1.md#regole-di-danno)                                                                                                                       |
| `<namespace>/zones/*.json`                                                                      | Aree fisse in cui i giocatori non possono rompere, piazzare, usare, aprire o volare. [Regole delle zone](08-game-modes.md#regole-delle-zone)                                                                                                                     |
| `<namespace>/schedules/*.json`                                                                  | Una funzione eseguita a intervalli, una volta o in ripetizione, come server. [Pianificazioni](05-creatures-and-hazards-1.md#pianificazioni)                                                                                                                      |
| `<namespace>/scripts/events/*.json`                                                             | Uno script eseguito quando scatta un evento di gioco, come un blocco piazzato o un giocatore che entra. [Scripting](09-control-1.md#scripting)                                                                                                                   |
| `<namespace>/scripts/registries/*.json`                                                         | Uno script eseguito mentre il gioco registra le cose, per aggiungere oggetti a un registro. [Script dei registri](09-control-1.md#script-dei-registri)                                                                                                           |
| `<namespace>/commands/*.json`                                                                   | Comandi che un pacchetto aggiunge, eseguiti da una funzione o da uno script. [Comandi del pacchetto](11-reference.md#comandi-del-pacchetto)                                                                                                                      |
| `<namespace>/syncdata/*.json`                                                                   | Valori con nome conservati per ogni giocatore e per il mondo, impostati e mostrati da carte, dialoghi, comandi e script. [Dati sincronizzati](05-creatures-and-hazards-1.md#dati-sincronizzati)                                                                  |
| `<namespace>/command_guards/*.json`                                                             | Blocca un altro comando per i giocatori finché una condizione non vale. [Protezioni dei comandi](11-reference.md#protezioni-dei-comandi)                                                                                                                         |
| `<namespace>/item_locks/*.json`                                                                 | Oggetti nascosti nelle liste di un giocatore finché non ottiene un progresso. [Blocchi degli oggetti](04-crafting-loot-and-trade.md#blocchi-degli-oggetti)                                                                                                       |
| `<namespace>/weights/*.json`                                                                    | Pesi degli oggetti, un limite di carico e livelli di sovraccarico. [Pesi degli oggetti](04-crafting-loot-and-trade.md#pesi-degli-oggetti)                                                                                                                        |
| `<namespace>/disabled/*.json`                                                                   | Blocchi e oggetti tolti dal gioco. [Blocchi e oggetti disattivati](04-crafting-loot-and-trade.md#blocchi-e-oggetti-disattivati)                                                                                                                                  |
| `<namespace>/furnace/*.json`                                                                    | Ricette della fornace aggiunte e rimosse. [Ricette e combustibili della fornace](04-crafting-loot-and-trade.md#ricette-e-combustibili-della-fornace)                                                                                                             |
| `<namespace>/tooltips/*.json`                                                                   | Righe extra della descrizione comando. [Descrizioni comando](04-crafting-loot-and-trade.md#descrizioni-comando)                                                                                                                                                  |
| `<namespace>/fuels/*.json`                                                                      | Tempi di combustione. [Ricette e combustibili della fornace](04-crafting-loot-and-trade.md#ricette-e-combustibili-della-fornace)                                                                                                                                 |
| `<namespace>/brewing/*.json`                                                                    | Ricette dell'alambicco. [Pozioni, tipi di pozione e preparazione](04-crafting-loot-and-trade.md#pozioni-tipi-di-pozione-e-preparazione)                                                                                                                          |
| `<namespace>/potions/*.json`                                                                    | Effetti delle pozioni. [Pozioni, tipi di pozione e preparazione](04-crafting-loot-and-trade.md#pozioni-tipi-di-pozione-e-preparazione)                                                                                                                           |
| `<namespace>/potion_types/*.json`                                                               | Pozioni in bottiglia costruite con quegli effetti. [Pozioni, tipi di pozione e preparazione](04-crafting-loot-and-trade.md#pozioni-tipi-di-pozione-e-preparazione)                                                                                               |
| `<namespace>/enchantments/*.json`                                                               | Incantesimi personalizzati. [Incantesimi](04-crafting-loot-and-trade.md#incantesimi)                                                                                                                                                                             |
| `<namespace>/villagers/*.json`                                                                  | Professioni dei villici. [Villici e scambi](04-crafting-loot-and-trade.md#villici-e-scambi)                                                                                                                                                                      |
| `<namespace>/trades/*.json`                                                                     | Cosa comprano e vendono le carriere. [Villici e scambi](04-crafting-loot-and-trade.md#villici-e-scambi)                                                                                                                                                          |
| `<namespace>/loot_tables/*.json`                                                                | Loot table, sostituite. [Cosa puoi sovrascrivere](02-how-packs-work.md#cosa-puoi-sovrascrivere)                                                                                                                                                                  |
| `<namespace>/loot_injections/*.json`                                                            | Un pool aggiunto a una tabella già esistente. [Cosa puoi sovrascrivere](02-how-packs-work.md#cosa-puoi-sovrascrivere)                                                                                                                                            |
| `<namespace>/loot_removals/*.json`                                                              | Voci tolte da una tabella già esistente, oppure tabella intera svuotata. [Cosa puoi sovrascrivere](02-how-packs-work.md#cosa-puoi-sovrascrivere)                                                                                                                 |
| `<namespace>/block_drops/*.json`                                                                | Drop aggiuntivi o sostitutivi per blocchi che un pack non possiede. [Drop dei blocchi](04-crafting-loot-and-trade.md#drop-dei-blocchi)                                                                                                                           |
| `<namespace>/breeding/*.json`                                                                   | Cibi extra su cui gli animali si accoppiano. [Cibi per l'allevamento](04-crafting-loot-and-trade.md#cibi-per-lallevamento)                                                                                                                                       |
| `<namespace>/mob_drops/*.json`                                                                  | Oggetti tolti da ciò che lascia cadere un mob, e pile aggiunte. [Drop dei mob](04-crafting-loot-and-trade.md#drop-dei-mob)                                                                                                                                       |
| `<namespace>/anvils/*.json`                                                                     | Incantesimi che un'incudine applica a un oggetto con nome, un progresso che ne deriva e un blocco fino ad allora. [Lavori all'incudine](04-crafting-loot-and-trade.md#lavori-allincudine)                                                                        |
| `<namespace>/affixes/*.json`                                                                    | Bonus di attributo casuali e castoni che un oggetto tira la prima volta che un giocatore lo tiene. [Affissi e castoni](04-crafting-loot-and-trade.md#affissi-e-castoni)                                                                                          |
| `<namespace>/gems/*.json`                                                                       | Oggetti che un'incudine incastona in un castone per un bonus di attributo. [Affissi e castoni](04-crafting-loot-and-trade.md#affissi-e-castoni)                                                                                                                  |
| `<namespace>/cards/*.json`                                                                      | Carte a schermo mostrate da un attivatore e i messaggi che questa mod dice da sé. [Carte](08-game-modes.md#carte)                                                                                                                                                |
| `<namespace>/dialogs/*.json`                                                                    | Conversazione ramificata con una variante di entità: nodi di testo e risposte che proseguono, eseguono una funzione o mostrano una carta. [Dialoghi](08-game-modes.md#dialoghi)                                                                                  |
| `<namespace>/dice/*.json`                                                                       | Dadi del pack con facce con peso, mazzi di carte, chi sente un tiro e la formulazione dei risultati. [Dadi e mazzi](08-game-modes.md#dadi-e-mazzi)                                                                                                               |
| `<namespace>/games/*.json`                                                                      | Giochi da tavolo giocati con i mob come pezzi: la scacchiera, i pezzi e come si muovono, e cosa paga un risultato. [Giochi da tavolo](08-game-modes.md#giochi-da-tavolo)                                                                                         |
| `<namespace>/veins/*.json`                                                                      | Gruppi di blocchi che uno strumento estrae in un colpo solo, con un limite e un costo in fame. [Estrazione di filoni](04-crafting-loot-and-trade.md#estrazione-di-filoni)                                                                                        |
| `<namespace>/harvests/*.json`                                                                   | Colture che si raccolgono e si ripiantano con il clic destro. [Raccolta con clic destro](04-crafting-loot-and-trade.md#raccolta-con-clic-destro)                                                                                                                 |
| `<namespace>/carries/*.json`                                                                    | Blocchi e mob che un giocatore accovacciato raccoglie e rimette giù. [Trasporto](04-crafting-loot-and-trade.md#trasporto)                                                                                                                                        |
| `<namespace>/player_loot/*.json`                                                                | Una loot table tirata quando un giocatore muore. [Bottino dei giocatori](04-crafting-loot-and-trade.md#bottino-dei-giocatori)                                                                                                                                    |
| `<namespace>/soulbound/*.json`                                                                  | Oggetti che restano con il giocatore anche dopo la morte. [Oggetti legati all'anima](04-crafting-loot-and-trade.md#oggetti-legati-allanima)                                                                                                                      |
| `<namespace>/diets/*.json`                                                                      | Regole per cui un cibo ripetuto sazia meno e una dieta varia sazia di più. [Varietà del cibo](04-crafting-loot-and-trade.md#varietà-del-cibo)                                                                                                                    |
| `<namespace>/columns/*.json`                                                                    | Serie di blocchi che cadono e si rompono insieme a quelli sopra il blocco rotto dal giocatore. [Colonne che cadono](04-crafting-loot-and-trade.md#colonne-che-cadono)                                                                                            |
| `<namespace>/leaf_decay/*.json`                                                                 | Le foglie attorno a un tronco rimosso decadono con un breve timer. [Decadimento delle foglie](04-crafting-loot-and-trade.md#decadimento-delle-foglie)                                                                                                            |
| `<namespace>/tree_growth/*.json`                                                                | Gli arboscelli vanilla e di altre mod fanno crescere i loro alberi pochi blocchi alla volta. [Regole di crescita degli alberi](04-crafting-loot-and-trade.md#regole-di-crescita-degli-alberi)                                                                    |
| `<namespace>/flower_spreads/*.json`                                                             | Fiori extra piazzati intorno all'erba o a un altro blocco quando vi si usa la farina d'ossa. [Diffusione dei fiori](04-crafting-loot-and-trade.md#diffusione-dei-fiori)                                                                                          |
| `<namespace>/paired_doors/*.json`                                                               | Una porta accanto al suo vicino speculare si apre e si chiude insieme a lui. [Porte accoppiate](04-crafting-loot-and-trade.md#porte-accoppiate)                                                                                                                  |
| `<namespace>/grass_seeds/*.json`                                                                | Semi aggiunti o tolti da ciò che cade rompendo l'erba alta. [Semi dell'erba](03-blocks-and-items-2.md#semi-dellerba)                                                                                                                                             |
| `<namespace>/dispenser_behaviors/*.json`                                                        | Ciò che un distributore fa con un oggetto: lasciarlo cadere, piazzarlo, sparare, versarlo o niente. [Comportamenti dei distributori](04-crafting-loot-and-trade.md#comportamenti-dei-distributori)                                                               |
| `<namespace>/piston_conversions/*.json`                                                         | Blocchi che si trasformano in altri blocchi quando un pistone li spinge. [Conversioni dei pistoni](04-crafting-loot-and-trade.md#conversioni-dei-pistoni)                                                                                                        |
| `<namespace>/item_in_fluid/*.json`                                                              | Oggetti caduti che si trasformano in altri dopo essere rimasti in un fluido. [Conversioni di oggetti nel mondo](04-crafting-loot-and-trade.md#conversioni-di-oggetti-nel-mondo)                                                                                  |
| `<namespace>/burn_conversions/*.json`                                                           | Oggetti caduti che si trasformano in altri invece di bruciare nel fuoco o nella lava. [Conversioni di oggetti nel mondo](04-crafting-loot-and-trade.md#conversioni-di-oggetti-nel-mondo)                                                                         |
| `<namespace>/explosion_conversions/*.json`                                                      | Blocchi e oggetti caduti che un'esplosione trasforma in altri invece di distruggerli. [Conversioni delle esplosioni](04-crafting-loot-and-trade.md#conversioni-delle-esplosioni)                                                                                 |
| `<namespace>/advancements/*.json`                                                               | Progressi. [Cosa puoi sovrascrivere](02-how-packs-work.md#cosa-puoi-sovrascrivere)                                                                                                                                                                               |
| `<namespace>/functions/*.mcfunction`                                                            | File di funzione. [Cosa puoi sovrascrivere](02-how-packs-work.md#cosa-puoi-sovrascrivere)                                                                                                                                                                        |
| `<namespace>/registry_remap/*.json`                                                             | Vecchi nomi mappati sui nuovi. [Ridenominazioni nel registro](02-how-packs-work.md#ridenominazioni-nel-registro)                                                                                                                                                 |
| `<namespace>/texts/*.txt`                                                                       | File di testo semplice, usati dall'introduzione al mondo. [Introduzione al mondo](08-game-modes.md#introduzione-al-mondo)                                                                                                                                        |
| `<namespace>/langgates/<name>/gate.json`                                                        | Voci di lingua che un pack carica solo finché valgono i suoi requisiti. [Varchi di lingua](04-crafting-loot-and-trade.md#varchi-di-lingua)                                                                                                                       |
| `<namespace>/models/`, `<namespace>/blockstates/`, `<namespace>/textures/`, `<namespace>/lang/` | Le consuete cartelle degli asset. [Modelli, blockstate e texture](03-blocks-and-items-1.md#modelli-blockstate-e-texture)                                                                                                                                         |

## Come leggere le tabelle

*per iniziare*

Ogni file è in JSON standard. Una voce di worldgen rappresentativa:

```json
{
  "blocks": [
    { "block": "minecraft:wool", "weight": 80, "properties": { "color": "magenta" } },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": [0, -1]
}
```

Le tabelle delle chiavi in questo documento indicano se una chiave è obbligatoria, cosa contiene e il valore predefinito quando viene omessa. I valori non riconosciuti vengono registrati nel log e sostituiti con quello predefinito; non mandano in crash il gioco. I tipi di valore usati in tutto il documento:

| Quando una tabella indica                                        | Cosa scrivi                                                                                           |
| ---------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------- |
| intero                                                           | `8`                                                                                                   |
| intero, tick                                                     | `100` (20 tick = 1 secondo)                                                                           |
| intero o intervallo                                              | `8`, oppure `{ "min": 4, "max": 12 }` per estrarre un valore tra i due                                |
| da 0 a 15, da 1 a 100 e simili                                   | un intero entro quei limiti                                                                           |
| numero decimale                                                  | `0.5`                                                                                                 |
| booleano                                                         | `true` oppure `false`                                                                                 |
| stringa                                                          | `"parole tra virgolette"`                                                                             |
| nome di blocco, nome di oggetto                                  | `"minecraft:stone"`, con i metadati come terza parte: `"minecraft:stone:3"`                           |
| `namespace:name`                                                 | `"mypack:ruby_ore"`                                                                                   |
| nome di bioma, nome di suono, nome di scheda                     | la stessa forma `namespace:name` tra virgolette                                                       |
| colore esadecimale                                               | sei cifre esadecimali, `"A0C8FF"`, `#` facoltativo                                                    |
| percorso della texture                                           | `"mypack:blocks/ruby_ore"`                                                                            |
| elenco di interi                                                 | `[0, -1]`                                                                                             |
| elenco di nomi di blocco                                         | `["minecraft:stone", "minecraft:andesite"]`                                                           |
| elenco di nomi di bioma                                          | `["minecraft:extreme_hills", "mypack:ruby_hills"]`                                                    |
| elenco di tipi del dizionario                                    | `["MOUNTAIN", "FOREST"]`                                                                              |
| elenco di id di mod o namespace di pack                          | `["quark", "mypack"]`                                                                                 |
| elenco di oggetti JSON                                           | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`, chiavi secondo la tabella dell'oggetto stesso |
| oggetto JSON                                                     | `{ "type": "cluster" }`, chiavi secondo la sua tabella                                                |
| oggetto JSON da ruolo a bioma, da nome della variante a variante | le chiavi sono il primo elemento, i valori il secondo: `{ "ocean": "mypack:ruby_ocean" }`             |

La maggior parte delle definizioni accetta anche `requires`, un elenco di id di mod o namespace di pack che devono essere presenti, altrimenti il file viene saltato.

## L'unica regola

*per iniziare*

Apri il jar, trova il file che vuoi modificare e copia il suo percorso a partire da `assets`:

```
assets/minecraft/textures/blocks/iron_ore.png        (nel jar di Minecraft)
rdploader/assets/minecraft/textures/blocks/iron_ore.png    (il tuo override)
```

Il percorso dopo `assets` è sempre identico a quello all'interno del jar. Niente viene rinominato o spostato.

## Organizzare i pack

*per iniziare*

I file sciolti funzionano sotto `rdploader/assets/<namespace>/`. Funziona anche il raggruppamento, come zip. Una cartella in `rdploader` non è mai un pack: viene saltata con un avviso nel log, quindi comprimi un pack in uno zip prima di metterlo lì.

```
rdploader/assets/minecraft/textures/blocks/iron_ore.png
rdploader/MyTextures.zip
```

**Pack nella cartella sbagliata.** All'avvio, prima di leggere `rdploader`, RDPL esamina la cartella `resourcepacks` del gioco e sposta in `rdploader` ogni zip di pack RDPL che trova. Uno zip è un pack RDPL quando contiene file di definizione RDPL, come `assets/<namespace>/blocks/` o, da un pack moderno, `data/<namespace>/blocks/`. Un normale resource pack resta dov'è. Uno zip il cui nome è già presente in `rdploader` viene lasciato al suo posto, come anche un pack RDPL in una cartella; in entrambi i casi compare un avviso. Ogni spostamento viene scritto in `logs/rdpl.log`. Un pack spostato non compare più nell'elenco dei resource pack e da quel momento RDPL lo carica da `rdploader`.

**Priorità.** Quando due pack contengono lo stesso file, anteponi ai nomi `RDPL` e un numero; i numeri più alti si caricano dopo e vincono:

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

Senza distinzione tra maiuscole e minuscole; uno spazio, un trattino o un trattino basso dopo il numero è facoltativo; il prefisso non compare nel nome mostrato. Un pack senza prefisso si carica per primo e perde contro qualsiasi pack numerato. La priorità ordina anche le voci di worldgen, il che conta quando un pack posa blocchi che un altro sostituisce.

**All'interno di un singolo pack.** I namespace si caricano in ordine alfabetico; all'interno di ciascuno vengono prima i file della cartella della versione, poi quelli del resto del pack, ordinati per percorso. Due file non condividono mai lo stesso percorso, quindi la maggior parte dei contenuti non può entrare in conflitto all'interno di un pack. Può invece succedere con ciò che è nominato nel file: squadre, obiettivi di punteggio e dadi mantengono la prima definizione e registrano un errore, mentre regole di gioco, schede creative, regole di raccolta, impostazioni di Blast Plaster e ridenominazioni nel registro mantengono l'ultima. Un gioco è nominato solo dal suo percorso, quindi lo stesso percorso in due namespace mantiene il primo.

**Disattiva un pack** aggiungendo `.disabled` al suo nome.

**Un solo zip per ogni versione.** Uno zip può contenere una cartella `versions/<version>/` per ogni versione di Minecraft che supporta: `versions/1.12.2/`, `versions/1.20.1/`, `versions/1.21.1/` e, su 26.x, l'esatta versione in uso, `versions/26.1.2/`, `versions/26.2/` o `versions/26.3/`. Ognuna è organizzata come la radice di un pack per quella versione, `pack.mcmeta` incluso. Un file nella cartella della versione in esecuzione viene letto al posto del file della radice che rappresenta, nel percorso che questa versione legge: su 1.20.1, `assets/mypack/blocks/ruby_ore.json` di una radice 1.12.2 viene sostituito da `versions/1.20.1/data/mypack/blocks/ruby_ore.json`, e il suo `assets/mypack/textures/blocks/ruby_ore.png` da `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png`; su 1.21.1 e 26.x le cartelle dati di vanilla prendono il nome al singolare, quindi un file `recipes/` della radice viene sostituito da uno sotto `recipe/`. La radice è condivisa da ogni versione, e la cartella di un'altra versione non viene mai letta. Una volta che la cartella della versione in esecuzione c'è, scritta dalla conversione o dall'autore del pack, la radice non viene più convertita: i file della radice che questa versione legge così come sono, come i suoni, continuano a caricarsi, e ogni file della radice scritto per un'altra versione che dovrebbe essere spostato o riscritto viene ignorato, così ciò che lo sostituisce va nella cartella della versione. Metti nella radice ciò che tutte le versioni leggono allo stesso modo e in una cartella di versione solo ciò che differisce, e un solo zip si carica su tutte e quattro.

**I pack si convertono tra versioni.** Caricare un pack scritto per un'altra linea lo converte la prima volta, allo stesso modo, scrivendo ciò che è cambiato nella sua cartella `versions/<version>/` come sopra; questo avviene automaticamente al caricamento, compreso quello che innescano `/rdpl reload` o `/rdplserver reload`, e mai tramite un comando apposito. Ogni coppia di versioni si converte in entrambe le direzioni, quindi un pack 1.12.2, 1.20.1, 1.21.1 o 26.x si carica su qualsiasi altra. Anche un pack 26.3 si carica su ogni linea, letto attraverso il formato 26.2 sulle più vecchie, e un pack più vecchio si carica su 26.3. Ciò che un lato ha e l'altro non può contenere viene scartato e il log nomina ogni scarto: scendendo da 26.3, tra le altre cose, le funzioni di densità di debug, l'esclusione dell'acquifero e il livello della superficie propri di un pack, e i comandi che 26.2 non ha; salendo a 26.3, `depth` e `offset` di un bersaglio di spawn e le chiavi dei filoni di minerale del router del rumore. Su 1.12.2 vengono esclusi anche il worldgen vanilla di un pack moderno, come i suoi biomi, le feature e le impostazioni del rumore, e la sua cartella `neoforge`, poiché 1.12.2 non ha un equivalente per nessuno dei due.

### Cartelle tra parentesi

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

Una cartella tra parentesi ordina i file senza cambiarne gli id. Viene esclusa dal percorso dell'id o di ricerca, su qualsiasi percorso sotto `assets/` e anche sopra il namespace.

| Caso                                         | Cosa succede                                                                                                                                                                                                                        |
| -------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `(ores)`                                     | Esclusa dal percorso                                                                                                                                                                                                                |
| `(ores`, `a(b)`, `()`, `(a)(b)`              | Una cartella normale che resta nel percorso, con un avviso nel log; gli id che non ammettono parentesi fanno scartare il file                                                                                                       |
| Un file chiamato `(ruby).json`               | Contano solo le cartelle, quindi il nome resta                                                                                                                                                                                      |
| Due file che finiscono sullo stesso percorso | Nel log viene registrato un errore e si tiene il primo. I file sono ordinati per percorso scritto, e `(` precede cifre, lettere, `_`, `-` e `.`, quindi `blocks/(ores)/x.json` ha la precedenza su `blocks/x.json` e `(a)` su `(b)` |
| Un pack senza `pack_format`                  | Il suo formato si legge dai nomi delle cartelle, quindi le cartelle che ne indicano il formato vanno lasciate senza parentesi                                                                                                       |

## Resource pack: chi vince

*per iniziare*

Per impostazione predefinita i file RDPL stanno sopra i resource pack scelti dal giocatore, quindi un resource pack non può sovrascriverli. Aggiungi `O` oppure `N` dopo il prefisso `RDPL` per decidere pack per pack:

```
rdploader/RDPLO Branding        vince sempre; i resource pack non possono toccarlo
rdploader/RDPLN BaseTextures    un resource pack può sovrascriverlo
rdploader/RDPL1O Seasonal       priorità e override combinati
```

I pack senza lettera seguono l'opzione di configurazione `overrideResourcePacks`. `/rdpl list` segna i pack che sovrascrivono. La lettera deve chiudere il prefisso (seguita da uno spazio, un trattino, un trattino basso o da nulla), quindi `RDPLOverhaul` è un pack di nome `Overhaul`, non un flag `O`.

### La lista dei pack

Un file in `assets/<namespace>/packlist/` decide come la lista dei resource pack del gioco tratta ogni resource pack lato client, compresi quelli di RDPL. Senza file, la lista si comporta come sempre.

```json
{
  "defaultPacks": ["Faithful.zip"],
  "reloadFailures": 2,
  "packs": {
    "Faithful.zip": { "title": "Faithful", "description": "Shipped with this pack", "compatible": true, "position": "bottom" },
    "Branding.zip": { "hidden": true },
    "Core.zip": { "required": true, "fixedPosition": true, "position": "top" },
    "RDPL": { "title": "My Pack Content" }
  }
}
```

Un pack si indica con il suo id: il nome del file in `resourcepacks`, con o senza `file/`, poi `RDPL` e `RDPL (overriding)` per quelli di RDPL, e `vanilla` per quello del gioco. I pack si uniscono nell'ordine dei pack, quindi un pack successivo vince per ogni chiave e per ogni id, e un `defaultPacks` successivo sostituisce interamente quello precedente. Le modifiche si applicano al prossimo avvio del gioco.

| Chiave del file  | Tipo    | Predefinito | Cosa fa                                                                                                                                                                |
| ---------------- | ------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `defaultPacks`   | lista   | vuoto       | Pack attivati la prima volta che il gioco parte senza nulla selezionato. RDPL ricorda in `rdploader/config/packlist.seen` di aver già controllato.                     |
| `reloadFailures` | numero  | 0           | Dopo questo numero di ricaricamenti delle risorse falliti in una sessione, la selezione diventa `defaultPacks` invece di nulla. 0 mantiene il comportamento del gioco. |
| `packs`          | oggetto | vuoto       | Impostazioni per id di pack, più sotto.                                                                                                                                |

| Chiave del pack | Tipo                     | Predefinito | Cosa fa                                                                                                                                                                                                                            |
| --------------- | ------------------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`         | testo o chiave di lingua | -           | Sostituisce il nome che mostra la lista.                                                                                                                                                                                           |
| `description`   | testo o chiave di lingua | -           | Sostituisce la descrizione che mostra la lista.                                                                                                                                                                                    |
| `compatible`    | true o false             | false       | `true`: nessun avviso di incompatibilità, e il gioco non rimuove mai il pack dalla selezione per il suo formato. `false`: il gioco avvisa di un pack il cui formato non corrisponde e può rimuoverlo dalla selezione.              |
| `hidden`        | true o false             | false       | `true`: il pack resta attivo e non è elencato. Questo lo rende anche obbligatorio. `false`: il pack è elencato e può essere attivato e disattivato.                                                                                |
| `required`      | true o false             | false       | `true`: il pack è sempre incluso e non può essere escluso. `false`: il pack si può includere o escludere nel menu.                                                                                                                 |
| `position`      | `top` o `bottom`         | -           | Dove finisce il pack quando viene attivato. Con `fixedPosition`, dove resta.                                                                                                                                                       |
| `fixedPosition` | true o false             | false       | `true`: il pack non può essere spostato né superato. Questo lo rende anche obbligatorio, dato che il gioco non salva alcun pack fisso. `false`: il pack può essere spostato o superato, e `position` stabilisce solo dove finisce. |

I pack di RDPL e quelli del gioco restano sempre attivi; `required: false` non ne disattiva nessuno. Su 1.12.2 `vanilla` accetta solo `title`, `description` e `hidden`, perché il pack del gioco non è una scelta elencata lì. La posizione dei pack di RDPL dipende solo dai livelli `N` e `O`, quindi `position` su `RDPL` o `RDPL (overriding)` non fa nulla e viene registrato come errore.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](00-resource-data-pack-loader.md) · [Successivo →](02-how-packs-work.md)
