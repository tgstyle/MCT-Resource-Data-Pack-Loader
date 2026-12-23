[Indice](../../HOWTO.md#italiano) · [Successivo →](01-getting-started.md)

# Resource Data Pack Loader

**Una sola cartella che sovrascrive qualsiasi cosa fornita da Minecraft o da una mod, definisce nuovi contenuti da JSON e controlla cosa si genera, in ogni mondo, su client e server, senza nulla da attivare per i giocatori.**

Quattordici esempi funzionanti. Mettine uno qualsiasi direttamente in `rdploader` e guarda come è scritto ogni file.

- [RDPLExamplePack.zip](../../example/RDPLExamplePack.zip) usa quasi ogni tipo di file che il loader legge: blocchi, oggetti, un fluido, una scheda creativa, biomi, un modello di mondo, una dimensione dietro un varco, worldgen, una pozione e la sua preparazione, un villico e i suoi scambi, ricette, bottino, override di elementi vanilla, un suono, un progresso e una funzione. Il suo readme dice cosa controllare in gioco.
- [RDPLExampleOrePackVoid.zip](../../example/RDPLExampleOrePackVoid.zip) trasforma l'Overworld in un vuoto con il worldgen sospeso nell'aria, una forma per fascia di altezza, così ciascuna si vede bene da sola.
- [RDPLExampleVeinShapes.zip](../../example/RDPLExampleVeinShapes.zip) inserisce tre filoni di minerale in un normale Overworld, uno per ogni schema di filone (semplice, a bande e a tubo), ciascuno con livelli ricco, normale e povero e qualche blocco segnaposto in superficie sopra di esso per orientare la prospezione.
- [RDPLExampleVeinShapesVoid.zip](../../example/RDPLExampleVeinShapesVoid.zip) sospende gli stessi tre schemi di filone in un vuoto, così ogni forma si vede per intero.
- [RDPLExampleDeepWorld.zip](../../example/RDPLExampleDeepWorld.zip) abbassa il fondo dell'Overworld a -320, così 256 blocchi di mondo generato si trovano sotto quello vanilla: la miscela di pietra profonda, l'andesite che sfuma nell'ardesia profonda, le grotte di rumore del gioco portate fino in fondo e tre regioni di grotte da attraversare in discesa, ciascuna con la propria decorazione e atmosfera.
- [RDPLExampleContainers.zip](../../example/RDPLExampleContainers.zip) aggiunge blocchi e oggetti da portare con sé che contengono un inventario, in tutte le dimensioni, da tre slot fino al massimo consentito, con una loot table, il modello del baule colorato a partire dalla texture vanilla, ogni texture disegnata come mappa di pixel e una sacca e uno zaino che si possono indossare con Curios.
- [RDPLExampleMegaCity32.zip](../../example/RDPLExampleMegaCity32.zip) crea un mondo superpiatto coperto da bordo a bordo di quartieri cittadini, cresciuti fino a mille lotti e ancorati all'origine, con strade di cemento, fogne sotto di esse, due linee della metropolitana sotto le fogne e una ferrovia che attraversa la città, ed edifici a telaio alti fino a 123 blocchi.
- [RDPLExampleMegaCity64.zip](../../example/RDPLExampleMegaCity64.zip) è la stessa città con il mondo innalzato a 512 e le nuvole portate a 384, alberi lungo le strade e torri a telaio alte fino a 251 blocchi su lotti larghi 16, 32 e 64. La città non ha bordi: ogni quartiere del mondo è una città a sé, quindi le strade proseguono ovunque tu vada.
- [RDPLExampleCityCustomMap.zip](../../example/RDPLExampleCityCustomMap.zip) disegna quella stessa città a partire da una mappa invece di generarla a caso: una griglia di caratteri a 48 blocchi per cella, con una palette che nomina vie, piazze, vicoli e scelte di edifici con peso, così la pianta dei blocchi è composta a mano.
- [MCTKamikazeDemo.zip](../../example/MCTKamikazeDemo.zip) mette quattro fazioni l'una contro l'altra in un'arena di roccia di fondo sotto una notte perpetua: ogni fazione è una vera squadra dello scoreboard vanilla a cui i suoi mob si uniscono quando compaiono, una fazione segna un punto per ogni mob di un'altra fazione che uccide, un round finisce su una carta dopo due minuti e tre round formano una partita.
- [RDPLExampleRaid.zip](../../example/RDPLExampleRaid.zip) colloca un mondo piatto attorno a uno dei villaggi del gioco e consegna al giocatore un Cattivo presagio all'ingresso: cinque ondate di illager vanilla, una strega e i Predoni, i Capitani dell'incursione, i Lanciatori d'ascia e i Devastatori del pack, il Cattivo presagio e l'Eroe del villaggio come effetti propri del pack con icone a mappa di pixel, il blocco campana del pack, una bevanda che riporta il Cattivo presagio e le funzioni che chiudono l'incursione.
- [RDPLExampleGameHall.zip](../../example/RDPLExampleGameHall.zip) trasforma un mondo piatto in una sala giochi: dadi del pack con peso, un mazzo di mob che si rimescola da solo e un mazzo della fortuna che resta vuoto finché non viene mescolato, un Bussolotto che tira 2d6 con il clic destro, un Duello a dadi contro il Banco, giocato a turni, che risolve un pareggio di livello con una pescata di spareggio, e scacchi e dama giocati con i mob contro il computer.
- [RDPLExampleColony.zip](../../example/RDPLExampleColony.zip) costruisce da solo un cantiere quando chiudi l'introduzione e assegna ai villici ogni tipo di ordine di lavoro: un minatore la cui portata cresce con il piccone, un boscaiolo che tiene ciò che taglia, un contadino che mantiene una scorta fissa di grano e un facchino che trasporta pietrisco, ciascuno attivato da un cartello, uno strumento, un'assunzione o un baule di scorta.
- [RDPLExampleScripts.zip](../../example/RDPLExampleScripts.zip) mostra ogni forma di script su un piccolo santuario: voci di evento con script inline e da file per tutti e sei gli eventi, ogni filtro, `every`, gli eventi che uno script annulla, due oggetti che eseguono uno script all'uso e la maggior parte di ciò che `rdpl` raggiunge, dai dati salvati e dalle fasi fino a punteggi, carte e una struttura.

Questa guida è per le build 1.20.1 e 1.21.1. Leggono gli stessi pack; i pochi punti in cui le due differiscono sono contrassegnati **1.20.1** e **1.21.1**.

---

## Indice

**Per iniziare**
- [Cos'è](01-getting-started.md#cosè)
- [Dove vanno i file](01-getting-started.md#dove-vanno-i-file)
- [Come leggere le tabelle](01-getting-started.md#come-leggere-le-tabelle)
- [L'unica regola](01-getting-started.md#lunica-regola)
- [Organizzare i pack](01-getting-started.md#organizzare-i-pack)
  - [Cartelle tra parentesi](01-getting-started.md#cartelle-tra-parentesi)
- [Resource pack: chi vince](01-getting-started.md#resource-pack-chi-vince)
  - [La lista dei pack](01-getting-started.md#la-lista-dei-pack)

**Come funzionano i pack**
- [Come funzionano le definizioni](02-how-packs-work.md#come-funzionano-le-definizioni)
- [Cosa puoi sovrascrivere](02-how-packs-work.md#cosa-puoi-sovrascrivere)
- [Pack lato server](02-how-packs-work.md#pack-lato-server)
- [Ridenominazioni nel registro](02-how-packs-work.md#ridenominazioni-nel-registro)
- [Mod API](02-how-packs-work.md#mod-api)
- [Pack scritti per 1.12.2](02-how-packs-work.md#pack-scritti-per-1122)

**Blocchi e oggetti**
- [Blocchi](03-blocks-and-items-1.md#blocchi)
- [Piante alte](03-blocks-and-items-1.md#piante-alte)
- [Contenitori](03-blocks-and-items-1.md#contenitori)
- [Tipi di slot Curios](03-blocks-and-items-1.md#tipi-di-slot-curios)
- [Campane](03-blocks-and-items-1.md#campane)
- [Passaggi](03-blocks-and-items-1.md#passaggi)
- [Modelli, blockstate e texture](03-blocks-and-items-1.md#modelli-blockstate-e-texture)
- [Far sì che vanilla gestisca correttamente il tuo blocco](03-blocks-and-items-1.md#far-sì-che-vanilla-gestisca-correttamente-il-tuo-blocco)
- [Oggetti](03-blocks-and-items-1.md#oggetti)
  - [Oggetti derivati](03-blocks-and-items-1.md#oggetti-derivati)
- [Fuochi d'artificio](03-blocks-and-items-1.md#fuochi-dartificio)
- [Fluidi](03-blocks-and-items-2.md#fluidi)
- [Materiali, schede, suoni, tag](03-blocks-and-items-2.md#materiali-schede-suoni-tag)
- [Override delle proprietà](03-blocks-and-items-2.md#override-delle-proprietà)
- [Gruppi di durezza](03-blocks-and-items-2.md#gruppi-di-durezza)
- [Compostabili](03-blocks-and-items-2.md#compostabili)
- [Semi dell'erba](03-blocks-and-items-2.md#semi-dellerba)

**Crafting, bottino e scambi**
- [Blocchi e oggetti disattivati](04-crafting-loot-and-trade.md#blocchi-e-oggetti-disattivati)
- [Blocchi degli oggetti](04-crafting-loot-and-trade.md#blocchi-degli-oggetti)
- [Pesi degli oggetti](04-crafting-loot-and-trade.md#pesi-degli-oggetti)
- [Ricette e combustibili della fornace](04-crafting-loot-and-trade.md#ricette-e-combustibili-della-fornace)
- [Eliminazioni di ricette](04-crafting-loot-and-trade.md#eliminazioni-di-ricette)
- [Scambi di ricette](04-crafting-loot-and-trade.md#scambi-di-ricette)
- [Blocchi delle ricette](04-crafting-loot-and-trade.md#blocchi-delle-ricette)
- [Regole di creazione](04-crafting-loot-and-trade.md#regole-di-creazione)
- [Generatori](04-crafting-loot-and-trade.md#generatori)
- [Descrizioni comando](04-crafting-loot-and-trade.md#descrizioni-comando)
- [Voci di lingua condizionali](04-crafting-loot-and-trade.md#voci-di-lingua-condizionali)
- [Pozioni, tipi di pozione e preparazione](04-crafting-loot-and-trade.md#pozioni-tipi-di-pozione-e-preparazione)
- [Incantesimi](04-crafting-loot-and-trade.md#incantesimi)
- [Lavori all'incudine](04-crafting-loot-and-trade.md#lavori-allincudine)
- [Affissi e castoni](04-crafting-loot-and-trade.md#affissi-e-castoni)
- [Tavolo per incantesimi](04-crafting-loot-and-trade.md#tavolo-per-incantesimi)
- [Dormire](04-crafting-loot-and-trade.md#dormire)
- [Drop dei blocchi](04-crafting-loot-and-trade.md#drop-dei-blocchi)
- [Raccolta con clic destro](04-crafting-loot-and-trade.md#raccolta-con-clic-destro)
- [Estrazione di filoni](04-crafting-loot-and-trade.md#estrazione-di-filoni)
- [Colonne che cadono](04-crafting-loot-and-trade.md#colonne-che-cadono)
- [Decadimento delle foglie](04-crafting-loot-and-trade.md#decadimento-delle-foglie)
- [Regole di crescita degli alberi](04-crafting-loot-and-trade.md#regole-di-crescita-degli-alberi)
- [Diffusione dei fiori](04-crafting-loot-and-trade.md#diffusione-dei-fiori)
- [Trasporto](04-crafting-loot-and-trade.md#trasporto)
- [Porte accoppiate](04-crafting-loot-and-trade.md#porte-accoppiate)
- [Conversioni a pistone](04-crafting-loot-and-trade.md#conversioni-a-pistone)
- [Conversioni di oggetti nel mondo](04-crafting-loot-and-trade.md#conversioni-di-oggetti-nel-mondo)
- [Comportamenti dei dispenser](04-crafting-loot-and-trade.md#comportamenti-dei-dispenser)
- [Conversioni da esplosione](04-crafting-loot-and-trade.md#conversioni-da-esplosione)
- [Iniezioni di loot](04-crafting-loot-and-trade.md#iniezioni-di-loot)
- [Rimozioni di loot](04-crafting-loot-and-trade.md#rimozioni-di-loot)
- [Funzioni e condizioni di loot che RDPL aggiunge](04-crafting-loot-and-trade.md#funzioni-e-condizioni-di-loot-che-rdpl-aggiunge)
- [Cibi per l'allevamento](04-crafting-loot-and-trade.md#cibi-per-lallevamento)
- [Bottino dei mob](04-crafting-loot-and-trade.md#bottino-dei-mob)
- [Bottino dei giocatori](04-crafting-loot-and-trade.md#bottino-dei-giocatori)
- [Oggetti legati all'anima](04-crafting-loot-and-trade.md#oggetti-legati-allanima)
- [Varietà del cibo](04-crafting-loot-and-trade.md#varietà-del-cibo)
- [Villici e scambi](04-crafting-loot-and-trade.md#villici-e-scambi)
- [Mercante errante](04-crafting-loot-and-trade.md#mercante-errante)

**Creature e pericoli**
- [Varianti delle entità](05-creatures-and-hazards.md#varianti-delle-entità)
  - [Razzi di Ad Astra](05-creatures-and-hazards.md#razzi-di-ad-astra)
- [Modificare un mob esistente](05-creatures-and-hazards.md#modificare-un-mob-esistente)
- [Tipi di entità](05-creatures-and-hazards.md#tipi-di-entità)
- [Ranghi dei mob](05-creatures-and-hazards.md#ranghi-dei-mob)
- [Ricompense di salute massima](05-creatures-and-hazards.md#ricompense-di-salute-massima)
- [Ordini di lavoro](05-creatures-and-hazards.md#ordini-di-lavoro)
- [Esposizioni](05-creatures-and-hazards.md#esposizioni)

**Il mondo**
- [Modelli di mondo](06-the-world-1.md#modelli-di-mondo)
- [Regole di gioco](06-the-world-1.md#regole-di-gioco)
- [Biomi](06-the-world-1.md#biomi)
- [Dimensioni](06-the-world-1.md#dimensioni)
  - [Pianeti di Ad Astra](06-the-world-1.md#pianeti-di-ad-astra)
  - [Sistemi stellari di Ad Astra](06-the-world-1.md#sistemi-stellari-di-ad-astra)
  - [Chiavi della mappa (Ad Astra)](06-the-world-1.md#chiavi-della-mappa-ad-astra)
  - [Stazioni spaziali di Ad Astra](06-the-world-1.md#stazioni-spaziali-di-ad-astra)
- [Portali e varchi](06-the-world-1.md#portali-e-varchi)
- [Il mondo profondo](06-the-world-1.md#il-mondo-profondo)
- [Terra nel cielo](06-the-world-1.md#terra-nel-cielo)
- [Regioni di grotte](06-the-world-2.md#regioni-di-grotte)

**Generazione del mondo**
- [Voci di worldgen](07-generating-the-world.md#voci-di-worldgen)
- [Forme](07-generating-the-world.md#forme)
- [Propagazioni](07-generating-the-world.md#propagazioni)
- [Mappe delle strutture](07-generating-the-world.md#mappe-delle-strutture)
- [Strutture che ricompaiono](07-generating-the-world.md#strutture-che-ricompaiono)
- [Dungeon procedurali](07-generating-the-world.md#dungeon-procedurali)
- [Lotti dei villaggi](07-generating-the-world.md#lotti-dei-villaggi)
- [Mappe della disposizione delle città](07-generating-the-world.md#mappe-della-disposizione-delle-città)
- [Città continua](07-generating-the-world.md#città-continua)
- [Retrogen](07-generating-the-world.md#retrogen)
- [Pregenerazione](07-generating-the-world.md#pregenerazione)

**Modalità di gioco**
- [Introduzione al mondo](08-game-modes.md#introduzione-al-mondo)
- [Squadre](08-game-modes.md#squadre)
- [Punteggio](08-game-modes.md#punteggio)
- [Incursioni](08-game-modes.md#incursioni)
- [Carte](08-game-modes.md#carte)
- [Dialoghi](08-game-modes.md#dialoghi)
- [Dadi e mazzi](08-game-modes.md#dadi-e-mazzi)
- [Giochi da tavolo](08-game-modes.md#giochi-da-tavolo)

**Controllo**
- [Scripting](09-control-1.md#scripting)
- [Il livello di controllo](09-control-1.md#il-livello-di-controllo)
- [Cosa fa ogni gruppo](09-control-1.md#cosa-fa-ogni-gruppo)

**Altre mod**
- [Integrazione con Blast Plaster](10-other-mods.md#integrazione-con-blast-plaster)
- [File di visualizzazione delle ricette](10-other-mods.md#file-di-visualizzazione-delle-ricette)

**Riferimento**
- [Elenchi di valori](11-reference.md#elenchi-di-valori)
- [Chiavi di tasti, HUD ed eventi client](11-reference.md#chiavi-di-tasti-hud-ed-eventi-client)
- [Elenco delle cartelle](11-reference.md#elenco-delle-cartelle)
- [Comandi](11-reference.md#comandi)
- [Da sapere](11-reference.md#da-sapere)
- [Quando qualcosa non funziona](11-reference.md#quando-qualcosa-non-funziona)
- [Bonus: ritocchi vanilla](11-reference.md#bonus-ritocchi-vanilla)
- [Chiavi non riportate](11-reference.md#chiavi-non-riportate)

---

[Indice](../../HOWTO.md#italiano) · [Successivo →](01-getting-started.md)
