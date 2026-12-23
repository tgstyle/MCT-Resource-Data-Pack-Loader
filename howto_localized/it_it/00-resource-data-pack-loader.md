[Indice](../../HOWTO.md#italiano) · [Successivo →](01-getting-started.md)

# Resource Data Pack Loader

**Una sola cartella che sovrascrive qualsiasi cosa fornita da Minecraft o da una mod, definisce nuovi contenuti da JSON e controlla cosa si genera, in ogni mondo, su client e server, senza nulla da attivare per i giocatori.**

Quindici esempi funzionanti. Trascinane uno qualsiasi direttamente in `rdploader` e guarda come è scritto ogni file.

- [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) copre la maggior parte delle funzioni: blocchi, oggetti, biomi, una dimensione, un modello di mondo e ogni forma di worldgen.
- [RDPLExampleOrePackVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleOrePackVoid.zip) trasforma l'Overworld in un vuoto con il worldgen sospeso nell'aria, una forma per fascia di altezza, così ognuna si vede bene da sola.
- [RDPLExampleVeinShapes.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapes.zip) inserisce tre filoni di minerale in un Overworld normale, uno per schema di filone (semplice, a bande e a tubo), ciascuno con livelli ricco, normale e povero e alcuni blocchi segnaletici in superficie sopra di esso per orientare la prospezione.
- [RDPLExampleVeinShapesVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapesVoid.zip) sospende gli stessi tre schemi di filone in un vuoto, così ogni forma si vede per intero.
- [RDPLExampleDeepWorld.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleDeepWorld.zip) trasforma l'Overworld in un mondo rubic con 256 blocchi di mondo generato sotto quello vanilla e 128 sopra: la miscela di pietra profonda, grotte a rumore moderne, burroni, filoni di minerale a bande, tre regioni di grotte da attraversare in discesa e isole fluttuanti in alto, scolpite dallo stesso rumore.
- [RDPLExampleContainers.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleContainers.zip) aggiunge blocchi e oggetti da portare con sé che contengono un inventario, in tutte le dimensioni, da tre slot fino al massimo consentito, con una loot table, il modello del baule colorato a partire dalla texture vanilla, ogni texture disegnata come mappa di pixel e due sacche indossabili con Baubles.
- [RDPLExampleMegaCity32.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity32.zip) crea un mondo superpiatto con un unico villaggio volutamente enorme, cresciuto fino a mille lotti e fissato all'origine, con le vie rivestite da strade di cemento, marciapiedi, linee centrali tratteggiate e lampioni, fogne sotto le vie, due linee della metropolitana con le relative stazioni più in basso e una ferrovia che attraversa la città; gli edifici sono composti da mappe delle strutture in quattro dimensioni e tre facciate, anziché da case vanilla.
- [RDPLExampleMegaCity64.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity64.zip) è la stessa città su un mondo rubic con il soffitto a 512 e le nuvole alzate a 384, così le torri si ergono 256 blocchi sopra la via, e ogni quartiere sceglie a sorte una profondità di blocco di 16, 32 o 64, in modo che una griglia grossolana si mescoli a una fine. La città non ha confini: ogni quartiere del mondo è una città a sé, quindi le vie proseguono ovunque tu vada.
- [RDPLExampleCityCustomMap.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleCityCustomMap.zip) disegna la stessa città a partire da una mappa della città anziché sceglierla a sorte: una griglia di caratteri a 48 blocchi per cella, con una palette che nomina vie, piazze, vicoli e scelte di edifici con peso, così la pianta dei blocchi è disegnata a mano.
- [MCTKamikazeDemo.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/MCTKamikazeDemo.zip) mette quattro fazioni l'una contro l'altra in un'arena di roccia di fondo sotto una notte perpetua: ogni fazione è una vera squadra dello scoreboard vanilla a cui i suoi mob si uniscono quando compaiono, una fazione segna un punto per ogni mob di un'altra fazione che uccide, un round finisce su una carta dopo due minuti e tre round formano una partita.
- [RDPLExampleRaid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleRaid.zip) costruisce un mondo piatto intorno a un villaggio il cui pozzo è un padiglione con una campana e consegna al giocatore un Cattivo presagio all'ingresso: cinque ondate di illager vanilla, una strega e i Predoni, i Capitani dell'incursione, i Lanciatori d'ascia e i Devastatori del pack, il Cattivo presagio e l'Eroe del villaggio come effetti propri del pack con icone a mappa di pixel, una bevanda che riporta il Cattivo presagio e le funzioni che concludono l'incursione.
- [RDPLExampleGalacticraft.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGalacticraft.zip) richiede Galacticraft e aggiunge alla mappa stellare un sistema stellare tutto suo, con un pianeta raggiunto da un razzo di livello 2 che ha cielo, gravità, durata del giorno, meteo e atmosfera propri, un pianeta da osservare ma su cui non si può mai atterrare e, con GalaxySpace, un pianeta di ghiaccio attorno a Tau Ceti.
- [RDPLExampleGameHall.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGameHall.zip) trasforma un mondo piatto in una sala giochi: dadi del pack con peso, un mazzo di mob che si rimescola da solo e un mazzo della fortuna che resta vuoto finché non viene mescolato, un Bussolotto che tira 2d6 con il clic destro, un Duello a dadi contro il Banco, giocato a turni, che risolve un pareggio di livello con una pescata di spareggio, e scacchi e dama giocati con i mob contro il computer.
- [RDPLExampleColony.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleColony.zip) costruisce da solo un cantiere quando chiudi l'introduzione e assegna ai villici ogni tipo di ordine di lavoro: un minatore la cui portata cresce con il piccone, un boscaiolo che tiene ciò che taglia, un contadino che mantiene una scorta fissa di grano e un facchino che trasporta pietrisco, ciascuno attivato da un cartello, uno strumento, un'assunzione o un baule di scorta.
- [RDPLExampleScripts.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleScripts.zip) mostra ogni forma di script su un piccolo santuario: voci di evento con script inline e da file per tutti e sei gli eventi, ogni filtro, `every`, gli eventi che uno script annulla, due oggetti che eseguono uno script all'uso e la maggior parte di ciò che `rdpl` raggiunge, dai dati salvati e dalle fasi fino a punteggi, carte e una struttura.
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
- [Pack scritti per 1.20.1, 1.21.1 e 26.x](02-how-packs-work.md#pack-scritti-per-1201-1211-e-26x)

**Blocchi e oggetti**
- [Blocchi](03-blocks-and-items-1.md#blocchi)
- [Piante alte](03-blocks-and-items-1.md#piante-alte)
- [Contenitori](03-blocks-and-items-1.md#contenitori)
- [Campane](03-blocks-and-items-1.md#campane)
- [Passaggi](03-blocks-and-items-1.md#passaggi)
- [Modelli, blockstate e texture](03-blocks-and-items-1.md#modelli-blockstate-e-texture)
- [Blockstate per tipo](03-blocks-and-items-1.md#blockstate-per-tipo)
- [Far sì che vanilla gestisca correttamente il tuo blocco](03-blocks-and-items-1.md#far-sì-che-vanilla-gestisca-correttamente-il-tuo-blocco)
- [Oggetti](03-blocks-and-items-2.md#oggetti)
  - [Oggetti derivati](03-blocks-and-items-2.md#oggetti-derivati)
- [Fuochi d'artificio](03-blocks-and-items-2.md#fuochi-dartificio)
- [Fluidi](03-blocks-and-items-2.md#fluidi)
- [Materiali, schede, suoni, dizionario dei minerali](03-blocks-and-items-2.md#materiali-schede-suoni-dizionario-dei-minerali)
- [Override delle proprietà](03-blocks-and-items-2.md#override-delle-proprietà)
- [Gruppi di durezza](03-blocks-and-items-2.md#gruppi-di-durezza)
- [Semi dell'erba](03-blocks-and-items-2.md#semi-dellerba)

**Crafting, bottino e scambi**
- [Blocchi e oggetti disattivati](04-crafting-loot-and-trade.md#blocchi-e-oggetti-disattivati)
- [Blocchi degli oggetti](04-crafting-loot-and-trade.md#blocchi-degli-oggetti)
- [Pesi degli oggetti](04-crafting-loot-and-trade.md#pesi-degli-oggetti)
- [Ricette e combustibili della fornace](04-crafting-loot-and-trade.md#ricette-e-combustibili-della-fornace)
- [Eliminazioni di ricette](04-crafting-loot-and-trade.md#eliminazioni-di-ricette)
- [Scambi di ricette](04-crafting-loot-and-trade.md#scambi-di-ricette)
- [Ricette delle macchine](04-crafting-loot-and-trade.md#ricette-delle-macchine)
- [Blocchi delle ricette](04-crafting-loot-and-trade.md#blocchi-delle-ricette)
- [Regole di creazione](04-crafting-loot-and-trade.md#regole-di-creazione)
- [Generatori](04-crafting-loot-and-trade.md#generatori)
- [Suggerimenti](04-crafting-loot-and-trade.md#descrizioni-comando)
- [Varchi di lingua](04-crafting-loot-and-trade.md#varchi-di-lingua)
- [Pozioni, tipi di pozione e preparazione](04-crafting-loot-and-trade.md#pozioni-tipi-di-pozione-e-preparazione)
- [Incantesimi](04-crafting-loot-and-trade.md#incantesimi)
- [Lavori all'incudine](04-crafting-loot-and-trade.md#lavori-allincudine)
- [Affissi e castoni](04-crafting-loot-and-trade.md#affissi-e-castoni)
- [Tavolo per incantesimi](04-crafting-loot-and-trade.md#tavolo-per-incantesimi)
- [Dormire](04-crafting-loot-and-trade.md#dormire)
- [Drop dei blocchi](04-crafting-loot-and-trade.md#drop-dei-blocchi)
- [Cibi per l'allevamento](04-crafting-loot-and-trade.md#cibi-per-lallevamento)
- [Raccolta con clic destro](04-crafting-loot-and-trade.md#raccolta-con-clic-destro)
- [Estrazione di filoni](04-crafting-loot-and-trade.md#estrazione-di-filoni)
- [Colonne che cadono](04-crafting-loot-and-trade.md#colonne-che-cadono)
- [Decadimento delle foglie](04-crafting-loot-and-trade.md#decadimento-delle-foglie)
- [Regole di crescita degli alberi](04-crafting-loot-and-trade.md#regole-di-crescita-degli-alberi)
- [Diffusione dei fiori](04-crafting-loot-and-trade.md#diffusione-dei-fiori)
- [Trasporto](04-crafting-loot-and-trade.md#trasporto)
- [Porte accoppiate](04-crafting-loot-and-trade.md#porte-accoppiate)
- [Comportamenti dei distributori](04-crafting-loot-and-trade.md#comportamenti-dei-distributori)
- [Conversioni dei pistoni](04-crafting-loot-and-trade.md#conversioni-dei-pistoni)
- [Conversioni di oggetti nel mondo](04-crafting-loot-and-trade.md#conversioni-di-oggetti-nel-mondo)
- [Conversioni delle esplosioni](04-crafting-loot-and-trade.md#conversioni-delle-esplosioni)
- [Iniezioni di loot](04-crafting-loot-and-trade.md#iniezioni-di-loot)
- [Rimozioni di loot](04-crafting-loot-and-trade.md#rimozioni-di-loot)
- [Nomi delle loot table moderne](04-crafting-loot-and-trade.md#nomi-delle-loot-table-moderne)
- [Drop dei mob](04-crafting-loot-and-trade.md#drop-dei-mob)
- [Bottino dei giocatori](04-crafting-loot-and-trade.md#bottino-dei-giocatori)
- [Oggetti legati all'anima](04-crafting-loot-and-trade.md#oggetti-legati-allanima)
- [Varietà del cibo](04-crafting-loot-and-trade.md#varietà-del-cibo)
- [Villici e scambi](04-crafting-loot-and-trade.md#villici-e-scambi)

**Creature e pericoli**
- [Varianti delle entità](05-creatures-and-hazards-1.md#varianti-delle-entità)
- [Modificare un mob esistente](05-creatures-and-hazards-1.md#modificare-un-mob-esistente)
- [Tipi di entità](05-creatures-and-hazards-1.md#tipi-di-entità)
- [Ranghi dei mob](05-creatures-and-hazards-1.md#ranghi-dei-mob)
- [Ricompense di salute massima](05-creatures-and-hazards-1.md#ricompense-di-salute-massima)
- [Ordini di lavoro](05-creatures-and-hazards-2.md#ordini-di-lavoro)
- [Esposizioni](05-creatures-and-hazards-2.md#esposizioni)

**Il mondo**
- [Modelli di mondo](06-the-world-1.md#modelli-di-mondo)
- [Regole di gioco](06-the-world-1.md#regole-di-gioco)
- [Biomi](06-the-world-1.md#biomi)
- [Dimensioni](06-the-world-1.md#dimensioni)
- [Corpi celesti di Galacticraft](06-the-world-1.md#corpi-celesti-di-galacticraft)
- [Portali e varchi](06-the-world-2.md#portali-e-varchi)
- [Mondi Rubic](06-the-world-2.md#mondi-rubic)
- [Il mondo profondo](06-the-world-2.md#il-mondo-profondo)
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
- [Cosa fa ogni gruppo](09-control-2.md#cosa-fa-ogni-gruppo)

**Altre mod**
- [Universal Tweaks](10-other-mods.md#universal-tweaks)
- [Mo' Villages](10-other-mods.md#mo-villages)
- [CoFH World](10-other-mods.md#cofh-world)
- [Lost Cities](10-other-mods.md#lost-cities)
- [Integrazione con Blast Plaster](10-other-mods.md#integrazione-con-blast-plaster)
- [Mod per le tombe](10-other-mods.md#mod-per-le-tombe)
- [Materiali di Tinkers' Construct](10-other-mods.md#materiali-di-tinkers-construct)
- [Tipi di infusione di Mekanism](10-other-mods.md#tipi-di-infusione-di-mekanism)
- [File di visualizzazione JEI](10-other-mods.md#file-di-visualizzazione-jei)

**Riferimento**
- [Elenchi di valori](11-reference.md#elenchi-di-valori)
- [Chiavi di tasti, HUD ed eventi client](11-reference.md#chiavi-di-tasti-hud-ed-eventi-client)
- [Ponti di ricette](11-reference.md#ponti-di-ricette)
- [Elenco delle cartelle](11-reference.md#elenco-delle-cartelle)
- [Comandi](11-reference.md#comandi)
- [Da sapere](11-reference.md#da-sapere)
- [Quando qualcosa non funziona](11-reference.md#quando-qualcosa-non-funziona)
- [Bonus: ritocchi vanilla](11-reference.md#bonus-ritocchi-vanilla)
- [Bonus: correzione del conflitto con i plugin di JEI](11-reference.md#bonus-correzione-del-conflitto-con-i-plugin-di-jei)
- [Bonus: meno errori all'avvio](11-reference.md#bonus-meno-errori-allavvio)

---

[Indice](../../HOWTO.md#italiano) · [Successivo →](01-getting-started.md)
