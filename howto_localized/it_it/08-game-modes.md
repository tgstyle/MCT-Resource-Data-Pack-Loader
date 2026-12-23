[Indice](../../HOWTO.md#italiano) · [← Precedente](07-generating-the-world.md) · [Successivo →](09-control-1.md)

# Modalità di gioco

## Introduzione al mondo

*modalità di gioco*

`<namespace>/worldintro/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella. Ogni introduzione che un pack distribuisce viene eseguita, nell'ordine dei pack.

Mostra una serie di pagine quando un giocatore entra nel mondo, prima che ne prenda il controllo. Testo che scorre su un'immagine, una schermata del titolo, una presentazione, oppure tutte e tre di seguito.

```json
{
  "once": true,
  "music": "minecraft:music.credits",
  "requires": ["mypack"],
  "pages": [
    {
      "background": "mypack:textures/gui/sunrise.png",
      "text": "mypack:texts/opening.txt",
      "mode": "scroll",
      "time": 14.0,
      "direction": "up",
      "textScale": 3.0,
      "settle": true
    },
    {
      "backgrounds": [
        "mypack:textures/gui/logo_a.png",
        "mypack:textures/gui/logo_b.png"
      ],
      "interval": 4.0,
      "text": "mypack:texts/title.txt",
      "mode": "static",
      "textScale": 2.0
    }
  ]
}
```

| Chiave     | Obbligatorio | Valore                                  | Predefinito | Cosa fa                                                                                                                |
| ---------- | ------------ | --------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------- |
| `pages`    | sì           | elenco di pagine                        | nessuno     | Mostrate in ordine. Un file senza pagine viene rifiutato con un errore                                                 |
| `once`     | no           | booleano                                | `false`     | `true`: si riproduce una volta per giocatore per mondo invece che a ogni accesso. `false`: si riproduce a ogni accesso |
| `music`    | no           | nome dell'evento sonoro                 | nessuno     | Un solo brano per l'intera serie, avviato con la prima pagina                                                          |
| `requires` | no           | elenco di id di mod o namespace di pack | nessuno     | L'introduzione viene saltata a meno che siano presenti tutti                                                           |

### Pagine

*introduzione al mondo*

| Chiave        | Obbligatorio | Valore                        | Predefinito                   | Cosa fa                                                                                                                                                                                                                                                      |
| ------------- | ------------ | ----------------------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `mode`        | no           | `scroll` o `static`           | `scroll`                      | Testo che si muove, oppure testo che resta fermo finché il giocatore non va avanti                                                                                                                                                                           |
| `text`        | no           | percorso di un file `.txt`    | nessuno                       | Le parole. Omettilo per una pagina fatta solo di immagini                                                                                                                                                                                                    |
| `background`  | no           | percorso della texture        | lo sfondo di terra a tasselli | Uno sfondo                                                                                                                                                                                                                                                   |
| `backgrounds` | no           | elenco di percorsi di texture | nessuno                       | Più sfondi, alternati. Si aggiunge a `background` se indichi entrambi                                                                                                                                                                                        |
| `interval`    | no           | secondi                       | `5.0`                         | Per quanto tempo viene tenuto ogni sfondo, quando ce n'è più d'uno                                                                                                                                                                                           |
| `time`        | no           | secondi                       | calcolato dal testo           | Quanto dura una pagina a scorrimento, dall'inizio alla fine. Su una pagina fissa, o sull'ultima pagina di qualsiasi tipo, è il tempo prima che la pagina passi da sola alla successiva, e senza di esso aspettano il pulsante                                |
| `direction`   | no           | `up` o `down`                 | `up`                          | In che direzione viaggia il testo a scorrimento                                                                                                                                                                                                              |
| `textScale`   | no           | numero                        | `1.0`                         | Moltiplica la dimensione del font. Una pagina `static` manda a capo il testo alla larghezza dello schermo, meno un margine per lato, e quando andrebbe comunque sotto i pulsanti il suo testo viene disegnato più piccolo, fino alla metà, finché non ci sta |
| `settle`      | no           | booleano                      | `false`                       | `true`: termina con l'ultima riga centrata. `false`: l'ultima riga esce del tutto dallo schermo                                                                                                                                                              |

### Testo e tempi

*introduzione al mondo*

I file di testo vanno in `assets/<namespace>/texts/*.txt`. Testo semplice, un paragrafo per riga, e le righe vuote restano righe vuote. Un file `.md` viene letto allo stesso modo, e entrambi i tipi accettano la formattazione qui sotto. `PLAYERNAME` viene sostituito dal nome del giocatore, la stessa sostituzione che usa il poema finale di vanilla.

`time` stabilisce quanto dura la pagina, così la stessa pagina impiega lo stesso tempo che contenga una riga o venti. Regola la velocità di lettura in base a quanto metti nella pagina. Se ometti `time`, la pagina scorre alla stessa velocità dei titoli di coda di vanilla, dove più testo richiede semplicemente più tempo.

### Formattazione del testo

*introduzione al mondo*

I testi dell'introduzione accettano Markdown. Un file senza segni appare esattamente come testo semplice.

```
# The Long Night
## Chapter one
Welcome, **PLAYERNAME**. The *old roads* are ~~open~~ closed; type `/spawn` to go back.
- Find the **lighthouse**
- Keep the fire lit; a long item wraps under its own text, not under the bullet
  - A nested item
1. Gather wood
2. Build the gate
> The keeper wrote this before the storm.
---
![The lighthouse](mypack:textures/gui/lighthouse.png)
See [the map](https://example.com/map) for the way, and \*this\* stays plain.
```

| Elemento          | Si scrive                                             | Appare come                                                                                                                                                                                                                                                                                                           |
| ----------------- | ----------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Titolo            | `# `, `## `, `### ` a inizio riga                     | Grassetto e più grande: il doppio, una volta e mezza e una volta e un quarto la dimensione del testo, allineato come il testo del corpo                                                                                                                                                                               |
| Grassetto         | `**text**`                                            | Il taglio grassetto del font                                                                                                                                                                                                                                                                                          |
| Corsivo           | `*text*`                                              | Il taglio corsivo del font                                                                                                                                                                                                                                                                                            |
| Grassetto corsivo | `***text***`                                          | Il taglio grassetto, inclinato                                                                                                                                                                                                                                                                                        |
| Barrato           | `~~text~~`                                            | Barrato                                                                                                                                                                                                                                                                                                               |
| Codice            | `` `text` ``                                          | Colorato di acquamarina                                                                                                                                                                                                                                                                                               |
| Link              | `[text](url)`                                         | Solo il testo, sottolineato; non cliccabile                                                                                                                                                                                                                                                                           |
| Runico            | `{runic}text{/runic}`                                 | Il testo nel cifrario runico, `resourcedatapackloader:rdpl_runic`, mentre il resto della riga conserva il suo font; grassetto e corsivo al suo interno usano i tagli grassetto e corsivo del cifrario. Funziona nei titoli, negli elementi di elenco e nelle citazioni, e un `{runic}` non chiuso appare come scritto |
| Elenco puntato    | `- ` o `* ` a inizio riga                             | Un punto elenco, con le righe a capo rientrate sotto il testo; due spazi prima del segno lo annidano di un livello                                                                                                                                                                                                    |
| Elenco numerato   | `1. ` a inizio riga                                   | Il numero come scritto, rientrato allo stesso modo                                                                                                                                                                                                                                                                    |
| Citazione         | `> ` a inizio riga                                    | Rientrata e attenuata                                                                                                                                                                                                                                                                                                 |
| Linea             | `---` su una riga a sé                                | Una linea orizzontale lungo la larghezza del testo                                                                                                                                                                                                                                                                    |
| Immagine          | `![alt](namespace:textures/....png)` su una riga a sé | L'immagine, ridotta alla larghezza del testo mantenendo le proporzioni; il testo alt appare se non può essere letta                                                                                                                                                                                                   |
| Escape            | `\` prima di un segno, ad esempio `\*`                | Il segno come carattere normale                                                                                                                                                                                                                                                                                       |

Tabelle e blocchi di codice delimitati (tra righe ```) vengono disegnati come testo semplice, segni compresi. Il tempo calcolato di una pagina a scorrimento e il restringimento per adattarsi di una pagina fissa tengono entrambi conto dell'altezza disposta, immagini comprese. Titoli e righe delle carte, messaggi Says e note di benvenuto e di attesa accettano i segni in linea, dal grassetto al runico, una riga ciascuno.

### Come si gioca

*introduzione al mondo*

Una pagina a scorrimento passa alla successiva quando il suo tempo è scaduto. L'ultima pagina non avanza mai da sola, aspetta. In basso ci sono **Pagina successiva** e **Salta tutto**, oppure un solo **Continua nel mondo** sull'ultima pagina. Esc fa la stessa cosa di Salta tutto. Le pagine fisse centrano ogni riga. Le pagine a scorrimento restano in una colonna fissa, come fanno i titoli di coda.

In giocatore singolo il mondo va in pausa dietro l'introduzione, così nulla si avvicina di soppiatto al giocatore mentre legge. L'unica eccezione è il terreno ancora in creazione quando si apre l'introduzione: in quel caso la creazione prosegue dietro le pagine, e il giocatore resta trattenuto come spettatore finché non continua nel mondo, anche se l'esecuzione finisce prima. Su un server il mondo continua a funzionare, e un client vanilla non vede affatto l'introduzione ed entra normalmente. Il saluto di benvenuto aspetta che le pagine siano chiuse, così non si perde dietro di esse.

`once` viene ricordato nei dati salvati del giocatore e sopravvive alla morte. `/rdplserver intro` lo cancella per chi lo esegue, così l'introduzione si riproduce di nuovo al prossimo accesso. Non viene riprodotta di nuovo sul momento, il che impedisce che sia un modo per tornare alla sequenza d'ingresso nel mezzo di una partita.

Gli sfondi vengono stirati per riempire la finestra, quindi un'immagine 16:9 va bene per una finestra 16:9 e una quadrata appare schiacciata. Ritaglia l'immagine nella forma giusta invece di affidarti all'adattamento. `music` accetta qualsiasi evento sonoro registrato, vanilla o uno che il tuo pack aggiunge tramite `sounds`. Non va in loop, quindi un brano breve finisce e lascia dietro di sé il silenzio.

Se più di un pack distribuisce un'introduzione, le loro pagine si susseguono nell'ordine dei pack invece di far vincere una sola. Limitale con `requires` se ne vuoi una sola.

## Squadre

*modalità di gioco*

`<namespace>/teams/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Ogni file è un lato.

Un lato è una vera squadra sullo scoreboard del gioco, quindi `/team list` la vede, mantiene i suoi membri attraverso un salvataggio e un ricaricamento, e un client senza questa mod mostra i colori e i nomi sopra la testa come per qualsiasi squadra vanilla. L'appartenenza è per nome, quindi qualsiasi cosa con un nome o un UUID può stare in un lato: un giocatore, uno zombi, un villico, un reggi-armatura.

```json
{
  "name": "red",
  "displayName": "Red Team",
  "color": "red",
  "prefix": "[R] ",
  "suffix": "!",
  "scoreboard": true,
  "friendlyFire": false,
  "mobFriendlyFire": false,
  "seeFriendlyInvisibles": true,
  "nameTags": "always",
  "deathMessages": "always",
  "collision": "always",
  "joinable": false,
  "balance": false,
  "entities": ["mypack:zombie_a", "mypack:sapper_a"],
  "spawnBox": [0, 60, 0, 16, 80, 16],
  "picks": 0,
  "picksFrom": ["players"],
  "gives": ["minecraft:iron_pickaxe", { "item": "minecraft:bread", "count": 8 }, { "item": "minecraft:iron_sword", "unbreakable": true }],
  "standIn": { "entity": "mypack:herobrine", "at": "23,31,0" },
  "spawn": "0,64,0",
  "lead": "topScore",
  "leadOn": "kaboom",
  "leadIs": "Steve",
  "leadSays": "You are the current round leader",
  "leadRuns": "mypack:lead_chosen",
  "down": { "seconds": 30, "reviveSeconds": 5 }
}
```

### Il lato

*squadre*

| Impostazione  | Tipo     | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                  |
| ------------- | -------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | testo    | il nome del file | Il nome della squadra sullo scoreboard, da 1 a 16 caratteri. È ciò che usano `/team` e gli altri file                                                                                                                                                                                    |
| `displayName` | testo    | il nome          | Ciò che viene mostrato ai giocatori al posto del nome                                                                                                                                                                                                                                    |
| `color`       | testo    | `white`          | Uno dei sedici colori del testo. Colora il nome sopra la testa ed è la chiave da cui dipendono gli slot della barra laterale per squadra                                                                                                                                                 |
| `prefix`      | testo    | vuoto            | Messo davanti al nome di un membro, dopo il colore                                                                                                                                                                                                                                       |
| `suffix`      | testo    | vuoto            | Messo dopo il nome di un membro                                                                                                                                                                                                                                                          |
| `scoreboard`  | booleano | `true`           | `true`: il lato esiste come squadra sullo scoreboard del gioco. `false`: non viene schierata alcuna squadra: i suoi mob portano invece il colore del lato nel nome, nulla impedisce loro di combattersi tra loro e non gli vengono assegnati punti, dato che il punteggio va per squadra |

Un lato viene schierato solo dove un pack ne chiede uno: senza alcuna cartella `teams` da nessuna parte la mod non aggiunge squadre, non ascolta nulla e non offre il comando. Un operatore del server che modifica un file può eseguire `/rdplserver reload` per schierare la modifica nel mondo in esecuzione senza riavviare.

### Combattimento e visibilità

*squadre*

| Impostazione            | Tipo     | Predefinito    | Cosa fa                                                                                                                                                                                     |
| ----------------------- | -------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `friendlyFire`          | booleano | `false`        | `true`: i membri possono farsi male a vicenda. `false`: non possono. È anche il valore predefinito di `mobFriendlyFire`                                                                     |
| `mobFriendlyFire`       | booleano | `friendlyFire` | `true`: i mob di un lato possono ferire il proprio lato con esplosioni e TNT lanciato, cosa che il gioco da solo non impedisce mai, e il gioco resta così com'è. `false`: risparmia il lato |
| `seeFriendlyInvisibles` | booleano | `true`         | `true`: i membri si vedono a vicenda mentre sono invisibili. `false`: non si vedono                                                                                                         |
| `nameTags`              | testo    | `always`       | `always`, `never`, `hideForOtherTeams` o `hideForOwnTeam`, in qualsiasi combinazione di maiuscole e minuscole                                                                               |
| `deathMessages`         | testo    | `always`       | Le stesse quattro parole, per stabilire a chi viene comunicato quando muore un membro                                                                                                       |
| `collision`             | testo    | `always`       | `always`, `never`, `pushOtherTeams` o `pushOwnTeam`, in qualsiasi combinazione di maiuscole e minuscole                                                                                     |

### Chi entra

*squadre*

| Impostazione    | Tipo         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------- | ------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`      | elenco       | vuoto       | Id di entità i cui spawn entrano tutti in questo lato, come `minecraft:zombie` o una delle tue                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `players`       | elenco       | vuoto       | Nomi di giocatori che entrano in questo lato quando accedono                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `spawnBox`      | elenco       | nessuno     | Sei numeri interi, x y z a x y z. Chiunque compaia all'interno entra, e gli angoli possono essere indicati in qualsiasi ordine                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `joinable`      | booleano     | `true`      | `true`: un giocatore può entrare con `/rdplserver team join`. `false`: nessun giocatore può entrarci. Impostalo a `false` per un lato riservato ai mob                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `balance`       | booleano     | `false`     | `true`: `/rdplserver team join` senza nome può mettere qui un giocatore. Tra i lati che lo consentono, viene scelto quello con meno giocatori. `false`: non mette mai un giocatore qui                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `picks`         | numero       | `0`         | Quanti membri estrae a sorte questo lato. A ogni apertura di round il lato lascia tornare dove si trovavano le ultime estrazioni e ne estrae di nuove tra tutto ciò che nomina `picksFrom`; tra un'estrazione e l'altra un accesso o uno spawn da quel bacino riempie subito un posto vuoto. Serve per un giocatore scelto tra tutti, in un lato tutto suo                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `picksFrom`     | elenco       | vuoto       | Da cosa si fa l'estrazione: `players` per tutti gli online, e id di entità per ogni mob vivente di quel tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `standIn`       | oggetto JSON | nessuno     | Un mob che tiene il lato finché non c'è un giocatore: `{ "entity": "mypack:herobrine", "at": "23,31,0" }` mantiene vivo uno di quell'entità in quel punto dell'Overworld, evocandolo quando manca, e lo rimuove nel momento in cui un giocatore entra nel lato, così una partita si gioca contro l'IA finché un giocatore non prende il ruolo. Controllato ogni cinque secondi; il punto deve trovarsi in terreno caricato. In una partita con una lobby (`opens.by: leader`) un sostituto viene evocato solo mentre la lobby aspetta e all'apertura del round, quindi uno che cade resta assente per il resto del round e fino alla sua fine, finché tutti non sono tornati nella lobby; senza lobby, un sostituto caduto non viene rimpiazzato mentre è in corso un round che termina con `ends.lastStanding` |
| `adoptsOutside` | booleano     | `false`     | `true`: un membro messo su questo lato fuori da RDPL, con `/scoreboard teams join` o una funzione, viene notato entro un secondo e trattato come se fosse entrato tramite RDPL: riceve i `gives` del lato, prende il suo posto per una guida `first` e viene avvisato se guida. I membri già sul lato al caricamento del mondo non ricevono nulla di nuovo. `false`: solo un ingresso tramite RDPL fa tutto questo                                                                                                                                                                                                                                                                                                                                                                                              |

Tre modi per entrare, e un lato può usarli tutti. `entities` indica id di entità, e qualsiasi cosa di quel tipo entra nel momento in cui compare, ed è così che un pack dà un lato ai mob senza toccarli. `spawnBox` rivendica un angolo del mondo, e qualsiasi cosa compaia al suo interno entra, il che si adatta a un'arena dove entrambi i lati usano lo stesso mob. `players` indica direttamente i giocatori. Oltre a questi, un giocatore può entrare con `/rdplserver team join <name>` a meno che il lato imposti `joinable` a false, e uscire con `/rdplserver team leave`.

### Kit iniziale e spawn

*squadre*

| Impostazione        | Tipo     | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                       |
| ------------------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gives`             | elenco   | vuoto       | Oggetti messi nell'inventario di un giocatore quando entra nel lato, un nome di oggetto per uno oppure `{ "item", "count", "unbreakable" }` per più d'uno, o per uno che non si consuma mai, in qualsiasi slot libero e lasciati cadere ai suoi piedi quando non ce n'è. Distribuiti di nuovo dopo un reset che svuota gli inventari (`resetClearsInventory`) |
| `gives.unbreakable` | booleano | `false`     | `true`: nella forma oggetto di una voce di `gives`, fa sì che quell'oggetto non si consumi mai. `false`: l'oggetto si consuma come di consueto                                                                                                                                                                                                                |
| `spawn`             | testo    | nessuno     | `x,y,z` nell'Overworld dove vengono messi i giocatori del lato all'apertura di un round, così ogni lato parte dal proprio terreno; senza di esso restano dove li hanno lasciati il reset o la lobby                                                                                                                                                           |

### Il capo

*squadre*

`leadRuns` accetta anche la forma a oggetto. Il suo `runs` indica la funzione, e `scriptFile` o `script`, `args` e `include` stanno accanto nello stesso oggetto. Viene eseguita prima la funzione, poi lo script. I membri di script sono descritti in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

```json
{
  "leadRuns": {
    "runs": "mypack:lead_chosen",
    "scriptFile": "scripts/lead_chosen.js",
    "args": { "side": "red" }
  }
}
```

| Impostazione | Tipo  | Predefinito                        | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------ | ----- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `lead`       | testo | `none`                             | Come viene scelto il capo del lato: `none`, `first` per chi è entrato per primo nel lato tra gli online, così passa lungo l'ordine di ingresso mentre uno è assente e torna con lui; ne vengono informati quando arrivano, dopo l'introduzione e qualsiasi attesa, e di nuovo quando passa a loro, `topScore` per chi è più in alto sull'obiettivo indicato da `leadOn`, `appointed` per il giocatore indicato da `leadIs`, `vote` per chi votano i membri, oppure `claim` per chi lo rivendica per primo. Un capo è un'etichetta e un colore e nient'altro: non concede alcun potere, quindi un capo che esce non rompe nulla |
| `leadOn`     | testo | vuoto                              | Con `topScore`, l'obiettivo in base al quale vengono classificati i membri. Viene calcolato di nuovo ogni volta che viene letto, quindi segue il punteggio                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `leadIs`     | testo | vuoto                              | Con `appointed`, il giocatore che comanda                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `leadSays`   | testo | `You are the current round leader` | Comunicato a un giocatore quando il comando passa a lui: quando arriva in un lato che guida, quando lo rivendica, o quando passa a lui un capo `first`, nel qual caso indica chi se n'è andato. `{side}` è il nome visualizzato del lato; vuoto non comunica nulla                                                                                                                                                                                                                                                                                                                                                             |
| `leadRuns`   | testo | vuoto                              | Una funzione, `namespace:path`, eseguita una volta ogni volta che il comando passa a un giocatore: il primo capo e ogni passaggio successivo. Viene eseguita come il capo, alla sua posizione, con il permesso che ha una funzione ricompensa di un progresso, quindi `@s` è il capo. Controllata ogni secondo; un capo offline viene eseguito per quando sarà di nuovo online. Un riavvio decide il capo da capo                                                                                                                                                                                                              |

### Andare a terra

*squadre*

| Impostazione    | Tipo                   | Predefinito                                                                     | Cosa fa                                                                                                                                                                                                                                                                                                                                       |
| --------------- | ---------------------- | ------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seconds`       | numero                 | `0`                                                                             | Per quanti secondi un giocatore di questo lato resta a terra prima di morire dissanguato. `0`, o l'assenza dell'oggetto `down`, lo disattiva: i giocatori del lato muoiono come al solito e non si ascolta nulla. Il dissanguamento è una morte vera, quindi punteggio, eliminazione e bottino arrivano allora e non quando il giocatore cade |
| `reviveSeconds` | numero                 | `5`                                                                             | Per quanto tempo un compagno che non è a terra deve restare entro 2 blocchi dal giocatore a terra, accovacciato, per rianimarlo. Il progresso riparte da capo se smette di accovacciarsi o si allontana                                                                                                                                       |
| `says`          | testo                  | `You are down and bleed out in {seconds} seconds unless a teammate revives you` | Comunicato al giocatore quando cade. `{seconds}` è il tempo al dissanguamento. Vuoto non comunica nulla                                                                                                                                                                                                                                       |
| `revivedSays`   | testo                  | `You were revived`                                                              | Comunicato al giocatore quando un compagno lo rianima. Vuoto non comunica nulla                                                                                                                                                                                                                                                               |
| `bleedOutAs`    | `outOfWorld` o `cause` | `outOfWorld`                                                                    | Come muore un giocatore quando il tempo scade. `outOfWorld` è il semplice dissanguamento. `cause` uccide con il danno che lo ha abbattuto, così il messaggio di morte, i drop e ogni script `player_death` vedono il killer e il tipo di danno originali. La causa resta solo in memoria                                                      |

Un membro di un lato con `down` va a terra invece di morire: resta a 1 punto vita, non può muoversi né saltare (viene fatto scendere da ogni cavalcatura e rimesso dove è caduto se si sposta, e la Lentezza al massimo lo segnala), brilla, non subisce danni se non dal vuoto, da `/kill` e dal dissanguamento, e non può attaccare, usare oggetti né cliccare su blocchi o entità. Il vuoto e `/kill` uccidono subito un giocatore che non è a terra, e il dissanguamento conta come un'uccisione del nemico che lo ha messo a terra. Un giocatore rianimato torna con metà della salute massima. I giocatori senza lato muoiono come al solito e i mob non vengono toccati. Lo stato resta solo in memoria: un giocatore che esce mentre è a terra muore, e un server che si ferma mentre qualcuno è a terra lo riporta a 1 punto vita e senza gli effetti. I messaggi compaiono come le carte `rdpl:downed` e `rdpl:revived`

Quando un round finisce o viene azzerato, tutti quelli a terra vengono liberati subito: gli effetti spariscono e tornano a piena salute.

### Blocchi posseduti

*squadre*

Un blocco piazzato da un giocatore può appartenere alla squadra del giocatore o al giocatore stesso. I blocchi posseduti sono la base su cui poggiano rivendicazioni e incursioni; da soli non cambiano nulla che il giocatore veda. Le chiavi vanno nei `settings` di un modello di mondo, e `control.ownership` nella configurazione decide se vengono lette ([Il livello di controllo](09-control-1.md#il-livello-di-controllo)).

```json
{
  "settings": {
    "blocks": ["minecraft:chest", "mypack:*"],
    "who": "teamOrPlayer",
    "onDissolve": "release"
  }
}
```

| Impostazione       | Tipo   | Predefinito  | Cosa fa                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------ | ------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blocks`           | elenco | vuoto        | Blocchi posseduti da chi li piazza: `modid:name`, `modid:*` per ogni blocco di una mod, o `*` per ogni blocco. La corrispondenza avviene per nome, mai per meta. Vuoto non possiede nulla e la funzione non fa alcun lavoro                                                                                                                                              |
| `who`              | testo  | `team`       | `team` possiede un blocco solo quando chi lo piazza è in una squadra, e lo dà alla squadra; `teamOrPlayer` dà il blocco a chi lo piazza se non è in una squadra; `player` lo dà sempre a chi lo piazza                                                                                                                                                                   |
| `onJoinTeam`       | testo  | `keep`       | I blocchi propri di un giocatore quando entra in una squadra: `keep` glieli lascia, `move` li passa alla squadra                                                                                                                                                                                                                                                         |
| `onDissolve`       | testo  | `keep`       | I blocchi di una squadra quando viene rimossa dal tabellone: `keep` li lascia alla squadra scomparsa, quindi non appartengono a nessuno; `release` toglie il possesso; `remove` toglie i blocchi dal mondo                                                                                                                                                               |
| `removeAs`         | testo  | `drop`       | Con `remove`: `drop` rompe i blocchi con i loro drop, `vanish` li trasforma in aria                                                                                                                                                                                                                                                                                      |
| `dissolvePerTick`  | numero | `64`         | Blocchi posseduti rilasciati o rimossi a ogni tick, tutti i chunk insieme, scansione compresa (da 1 a 100000)                                                                                                                                                                                                                                                            |
| `checkTicks`       | numero | `20`         | Ogni quanti tick viene controllato il tabellone per le squadre rimosse (da 1 a 1200)                                                                                                                                                                                                                                                                                     |
| `teamSource`       | testo  | `scoreboard` | Da dove vengono le squadre: `scoreboard` prende le squadre del tabellone, `ftb` prende invece la squadra FTB Teams del giocatore. `ftb` richiede FTB Teams; senza, si usa il tabellone e una riga viene registrata all'avvio del server                                                                                                                                  |
| `onFtbTeamDeleted` | testo  | `follow`     | Letta solo con `teamSource` `ftb`: cosa succede ai blocchi di un party FTB eliminato. `follow` fa ciò che fa `onDissolve`; `keep`, `release` e `remove` hanno gli stessi valori di `onDissolve`, solo per i party FTB                                                                                                                                                    |
| `ftbMirror`        | testo  | `warn`       | Con `team_sync_enabled` attivo su `scoreboard_team` di FTB Teams, FTB sposta al login i giocatori fuori dai team scoreboard del pacchetto e li mette nei team `ftbteams-`. `warn` lo registra all'avvio del server quando il pacchetto definisce dei team; `packWins` inoltre rimette il giocatore nel suo team del pacchetto dopo la gestione del login da parte di FTB |

Un blocco resta posseduto solo finché lo stesso blocco è ancora lì. Un blocco che viene rotto, fatto esplodere, sostituito, spostato da un pistone o modificato da un comando perde il proprietario. Quando una squadra scompare, i suoi blocchi vengono rilasciati o rimossi un chunk alla volta, man mano che i chunk si caricano, quindi i blocchi nei chunk che nessuno visita aspettano di essere caricati; `/rdplserver ownership sweep` passa in rassegna ogni chunk salvato e completa il lavoro.

### Chunk reclamati

*squadre*

Una squadra o un giocatore può reclamare chunk di terreno. Un chunk reclamato resta al suo proprietario finché non viene liberato, e le protezioni qui sotto decidono cosa possono fare gli altri al suo interno. Con `methods` vuoto non si può reclamare nulla e niente di questo fa lavoro. Le chiavi vanno nei `settings` di un modello di mondo, e `control.claims` nella configurazione decide se vengono lette ([Il livello di controllo](09-control-1.md#il-livello-di-controllo)). Un reclamo protegge ogni blocco al suo interno, posseduto o no; i blocchi posseduti sono tracciati a parte.

```json
{
  "settings": {
    "methods": ["command", "item"],
    "claimWho": "team",
    "limitMode": "perMember",
    "limitPerMember": 4,
    "protectBreak": true,
    "protectPlace": true,
    "protectPvp": true,
    "message": true,
    "claimOnDissolve": "release",
    "ftbPolicy": "independent",
    "ftbAllies": "ally",
    "ftbClaimsOnRdpl": "deny",
    "dissolveOnFtbLand": "skip",
    "fakePlayers": "owner"
  }
}
```

| Impostazione             | Tipo     | Predefinito   | Cosa fa                                                                                                                                                                                                                                                                              |
| ------------------------ | -------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `methods`                | elenco   | vuoto         | Come si può fare un reclamo: `command` per le forme di `/rdplserver claim`, `item` per l'oggetto di reclamo, `block` per il blocco di reclamo. Una combinazione qualsiasi. Vuoto significa che non si può reclamare nulla                                                            |
| `claimWho`               | testo    | `team`        | A chi appartiene un reclamo. `team` lo dà alla squadra di chi reclama e richiede una squadra; `teamOrPlayer` dà il reclamo a chi reclama senza squadra, a se stesso; `player` lo dà sempre a chi reclama                                                                             |
| `commandRadius`          | numero   | `3`           | Il massimo di chunk, in ogni direzione, che `/rdplserver claim <radius>` può prendere (da 0 a 64)                                                                                                                                                                                    |
| `commandLevel`           | numero   | `0`           | Il livello di permesso che servono i comandi claim, unclaim e claims. 0 è per tutti (da 0 a 4)                                                                                                                                                                                       |
| `opLevel`                | numero   | `2`           | Il livello di permesso che può agire sui reclami di un altro proprietario, e salta i limiti sotto per `claim for` (da 0 a 4)                                                                                                                                                         |
| `item`                   | testo    | vuoto         | L'oggetto di reclamo, come `modid:name`. Vuoto significa nessun oggetto di reclamo                                                                                                                                                                                                   |
| `itemConsume`            | booleano | `false`       | `true`: ogni chunk reclamato consuma un oggetto di reclamo, e liberare un chunk non ne restituisce. `false`: reclamare non consuma alcun oggetto di reclamo                                                                                                                          |
| `block`                  | testo    | vuoto         | Il blocco di reclamo, come `modid:name`. Vuoto significa nessun blocco di reclamo                                                                                                                                                                                                    |
| `blockRadius`            | numero   | `0`           | Quanti chunk, in ogni direzione, prende un blocco di reclamo piazzato. 0 è solo il suo chunk (da 0 a 64)                                                                                                                                                                             |
| `blockOverlap`           | testo    | `refuse`      | Cosa fa un blocco di reclamo quando il suo quadrato incontra un chunk di un altro proprietario. `refuse` annulla il piazzamento; `skip` prende solo i chunk liberi                                                                                                                   |
| `claimCheckTicks`        | numero   | `100`         | Ogni quanti tick i blocchi di reclamo caricati vengono controllati per vedere se sono stati rotti o spostati (da 1 a 1200)                                                                                                                                                           |
| `limitMode`              | testo    | `flat`        | `flat` dà a tutti `limit`; `perMember` dà `limitPerMember` per ogni membro della squadra; `score` legge l'obiettivo del tabellone `limitScore`                                                                                                                                       |
| `limit`                  | numero   | `16`          | Il massimo di chunk che ogni reclamante può tenere in modalità `flat`. 0 significa nessun reclamo per quel proprietario                                                                                                                                                              |
| `limitPerMember`         | numero   | `4`           | I chunk che ogni membro della squadra aggiunge in modalità `perMember`. Un giocatore è un membro                                                                                                                                                                                     |
| `limitScore`             | testo    | vuoto         | L'obiettivo che tiene il limite di ogni reclamante in modalità `score`. Il limite di una squadra è la somma dei punteggi dei suoi membri                                                                                                                                             |
| `mustTouch`              | booleano | `false`       | `true`: un nuovo chunk deve condividere un bordo con un chunk che il proprietario già ha, tranne il primo reclamo del proprietario. `false`: un nuovo chunk può stare separato dai chunk del proprietario                                                                            |
| `minDistance`            | numero   | `0`           | Il minimo di chunk che un nuovo reclamo lascia tra sé e il reclamo di un altro proprietario. 0 permette di toccarsi                                                                                                                                                                  |
| `spawnRadius`            | numero   | `0`           | Nessun reclamo entro questo numero di chunk dal punto di spawn della dimensione (da 0 a 64)                                                                                                                                                                                          |
| `dimensions`             | elenco   | vuoto         | Gli id delle dimensioni in cui funzionano i reclami. Vuoto significa ogni dimensione                                                                                                                                                                                                 |
| `dimensionsAreBlacklist` | booleano | `false`       | `true`: i reclami non funzionano in `dimensions`. `false`: funzionano solo lì                                                                                                                                                                                                        |
| `orphanAccess`           | testo    | `locked`      | Terreno il cui proprietario non c'è più. `locked` tiene fuori tutti tranne gli op; `open` fa entrare tutti e ignora le protezioni lì, mentre il chunk resta occupato                                                                                                                 |
| `fakePlayers`            | testo    | `deny`        | Se i giocatori finti, come le macchine, possono agire nei reclami di altri. `deny` li blocca; `allow` li lascia; `owner` lascia agire un giocatore finto il cui UUID è membro del proprietario del reclamo. Un giocatore senza connessione conta come finto, come in FTB             |
| `fakePlayerBlocks`       | testo    | `source`      | Blocchi piazzati da un giocatore finto: `source` li possiede secondo la sorgente dei team (un party FTB per l'UUID di un membro); `none` non dà loro un proprietario su nessuna sorgente                                                                                             |
| `ftbAllies`              | testo    | `none`        | `ally` lascia agire gli alleati di un party FTB nei reclami che quel party possiede, come i suoi membri. Richiede `teamSource` `ftb`                                                                                                                                                 |
| `ftbClaimsOnRdpl`        | testo    | `allow`       | `deny` impedisce a FTB Chunks di reclamare un chunk che un reclamo RDPL detiene o sta ancora ripulendo, o un chunk in una dimensione dove i reclami RDPL non funzionano                                                                                                              |
| `dissolveOnFtbLand`      | testo    | `purge`       | Con `remove`, `skip` elimina una pulizia in attesa di un chunk che FTB Chunks ha reclamato nel frattempo, lasciando intatti i suoi blocchi                                                                                                                                           |
| `denyMessage`            | booleano | `true`        | `true`: un giocatore fermato da un reclamo viene avvisato, al massimo una volta al secondo. `false`: non viene inviato alcun messaggio                                                                                                                                               |
| `protectBreak`           | booleano | `false`       | `true`: gli altri non possono rompere blocchi, né colpire cornici, dipinti e armature, in un reclamo. `false`: possono                                                                                                                                                               |
| `protectPlace`           | booleano | `false`       | `true`: gli altri non possono piazzare blocchi, né riempire secchi, in un reclamo. `false`: possono                                                                                                                                                                                  |
| `protectUse`             | booleano | `false`       | `true`: gli altri non possono usare i blocchi che `useBlocks` indica, a meno che `useExceptions` non lo permetta, né aprire l'inventario di un'entità in un reclamo. `false`: possono usare quei blocchi e aprire gli inventari delle entità in un reclamo                           |
| `useBlocks`              | elenco   | `*`           | I blocchi che `protectUse` impedisce agli altri di usare, come `modid:name`, `modid:*`, o `*` per ogni blocco                                                                                                                                                                        |
| `useExceptions`          | elenco   | vuoto         | I blocchi che `protectUse` lascia comunque usare agli altri, scritti come `useBlocks`                                                                                                                                                                                                |
| `protectExplosions`      | booleano | `false`       | `true`: le esplosioni non distruggono blocchi in un reclamo. `false`: li distruggono                                                                                                                                                                                                 |
| `protectMobGriefing`     | booleano | `false`       | `true`: un mob che sta in un reclamo non può modificarne i blocchi, come un enderman che ne prende uno o uno zombie che rompe una porta. `false`: può                                                                                                                                |
| `protectFluids`          | booleano | `false`       | `true`: i fluidi non scorrono in un reclamo dal terreno tenuto da qualcun altro. `false`: scorrono                                                                                                                                                                                   |
| `protectPistons`         | booleano | `false`       | `true`: i pistoni non possono spingere blocchi dentro o fuori da un reclamo dall'esterno. `false`: possono                                                                                                                                                                           |
| `protectFire`            | booleano | `false`       | `true`: il fuoco non si propaga in un reclamo dall'esterno, né brucia i suoi blocchi. `false`: si propaga e brucia i blocchi                                                                                                                                                         |
| `mobGriefingAt`          | testo    | `mob`         | Dove guarda `protectMobGriefing`. `mob`: sul blocco in cui sta il mob. `block`: sul blocco su cui lavora, come fa un mob che scava o un predone che sfonda una porta. `either`: entrambi. Il lavoro sull'incudine e la raccolta di oggetti da parte dei mob seguono la stessa regola |
| `mobGriefingOwners`      | booleano | `false`       | `true`: un mob il cui team di scoreboard possiede il reclamo può comunque modificare i suoi blocchi. `false`: i mob del proprietario vengono respinti come tutti gli altri                                                                                                           |
| `protectGrowth`          | booleano | `false`       | `true`: un albero che cresce da una regola `tree_growth` salta ogni blocco che finirebbe in un reclamo tenuto da un altro, o che una regola `place` di zona rifiuta. `false`: gli alberi crescono in qualunque reclamo                                                               |
| `protectMobSpawning`     | booleano | `false`       | `true`: i mob ostili non spawnano in un reclamo. Uno spawner viene trattenuto solo quando `gateSpawners` è `true`. `false`: spawnano come prima                                                                                                                                      |
| `gateSpawners`           | booleano | `false`       | `true`: gli spawner rispettano le condizioni di spawn, i blocchi di spawn e anche `protectMobSpawning`. `false`: uno spawner le ignora                                                                                                                                               |
| `protectPvp`             | booleano | `false`       | `true`: i giocatori non possono ferirsi tra loro in un reclamo. I membri del proprietario non sono esenti tra loro. `false`: possono ferirsi a vicenda                                                                                                                               |
| `protectStorageMobs`     | booleano | `false`       | `true`: gli altri non possono aprire il deposito di un mob in un reclamo con un clic accovacciato, né versarvi un secchio. Passano i membri del proprietario e gli op. `false`: gli altri possono                                                                                    |
| `message`                | booleano | `false`       | `true`: un giocatore che attraversa il bordo di un reclamo viene informato di chi è il terreno. `false`: non viene informato di nulla                                                                                                                                                |
| `messageWilderness`      | booleano | `false`       | `true`: un giocatore che passa da un reclamo a terreno non reclamato viene informato anche di questo. `false`: non viene informato di nulla                                                                                                                                          |
| `claimOnDissolve`        | testo    | `keep`        | Cosa succede ai reclami di un proprietario sciolto. `keep` li lascia al proprietario scomparso; `release` li rende liberi; `remove` riprende il terreno e annulla ciò che vi è stato costruito                                                                                       |
| `restore`                | booleano | `false`       | `true`: con `remove`, un chunk viene prima rimesso dalla copia originale, dove la copia lo copre. `false`: nessun chunk viene rimesso dalla copia                                                                                                                                    |
| `regenerate`             | booleano | `false`       | `true`: con `remove`, un chunk che il ripristino non copre viene rigenerato dal seme del mondo. `false`: nessun chunk viene rigenerato                                                                                                                                               |
| `restorePerTick`         | numero   | `1`           | Quante sezioni vengono ripristinate o rigenerate a ogni tick, tutti i chunk insieme (1 e oltre)                                                                                                                                                                                      |
| `movePlayers`            | booleano | `true`        | `true`: i giocatori dentro un chunk in procinto di essere ripristinato o rigenerato vengono prima spostati fuori. `false`: non vengono spostati                                                                                                                                      |
| `entities`               | testo    | `keep`        | Cosa succede alle entità in un chunk ripristinato o rigenerato. `keep` le lascia; `remove` toglie ogni entità che non sia un giocatore                                                                                                                                               |
| `ftbPolicy`              | testo    | `independent` | Come i reclami stanno accanto ai reclami di FTB Chunks: `independent` li ignora; `yield` lascia i chunk di FTB a FTB; `exclusive` rifiuta i reclami RDPL mentre ci sono reclami FTB attivi                                                                                           |

**Reclamare.** `command` elenca le forme di `/rdplserver claim`, e solo se è in `methods`. `item` reclama il chunk su cui viene usato, o il chunk in cui il giocatore si trova quando lo si usa in aria, e farlo accovacciati lo libera. `block` reclama il chunk di un blocco di reclamo piazzato, o ogni chunk di un quadrato di `blockRadius` intorno ad esso, e rompere il blocco rilascia esattamente i chunk che ha creato. Qualsiasi membro di una squadra può reclamare e liberare per essa, dato che le squadre dello scoreboard non hanno un capo.

**Limiti.** Un nuovo reclamo viene controllato in quest'ordine, e il primo controllo che fallisce dà il suo unico messaggio: dimensione, raggio dello spawn, occupato da un altro proprietario, un chunk ancora in pulizia, il limite, `mustTouch`, `minDistance`. Gli op che reclamano con `claim for` saltano il limite, `mustTouch`, `minDistance` e `spawnRadius`. Un limite di 0 significa nessun reclamo per quel proprietario.

**Protezione.** Un membro del proprietario del reclamo passa, e così un op di `opLevel` o superiore. Ogni chiave `protect*` è un gestore a sé sull'evento del gioco, a priorità normale, quindi un rifiuto di FTB Chunks arriva per primo e compare un solo messaggio. `protectPlace` copre anche le forme con entità del piazzamento e dell'uso di secchi; `protectUse` copre anche cornici e armature. Tramogge, distributori e altre macchine che spostano oggetti senza un giocatore non vengono fermati, né una mod che cambia blocchi con una chiamata diretta. I mob fuori da un reclamo che vi irrompono non sono coperti da `protectMobGriefing`.

**Messaggi di ingresso e uscita.** Con `message`, un giocatore che attraversa il bordo di un reclamo verso un altro proprietario vede sulla barra delle azioni `Entering <owner>'s land` o `Leaving <owner>'s land`, in verde per un membro, rosso per gli altri e giallo per un terreno che non ha più proprietario. `messageWilderness` aggiunge `Wilderness` quando un giocatore passa da un reclamo a terreno non reclamato. Teletrasporti e rinascite contano come un attraversamento al controllo successivo.

**Dissoluzione.** Quando una squadra viene rimossa dallo scoreboard, o un party FTB viene eliminato con `onFtbTeamDeleted`, `claimOnDissolve` decide i suoi reclami. `keep` li lascia tenuti sotto il proprietario scomparso, quindi `orphanAccess` decide chi può entrare. `release` libera subito i reclami, e i blocchi posseduti del terreno seguono `onDissolve`. `remove` libera subito i reclami, poi lavora chunk per chunk in ordine: ripristino, se `restore` è su `true` e la copia originale copre il chunk; rigenerazione, se `regenerate` è su `true`; altrimenti vengono tolti solo i blocchi posseduti, come dice `removeAs`. Il ripristino legge la copia originale conservata in `rdpl-pristine/<world>` accanto al salvataggio. La rigenerazione ricostruisce la forma del terreno solo dal seme, senza alberi, minerali o strutture, quindi un risultato fedele richiede un ripristino su un'area pregenerata. Ripristino e rigenerazione sostituiscono ogni blocco del chunk, chiunque lo abbia piazzato. Il lavoro è differito: un chunk viene messo in coda quando si carica, le sezioni di `restorePerTick` vengono fatte a ogni tick, e un chunk con un giocatore dentro aspetta, a meno che `movePlayers` non sposti il giocatore nel punto sicuro più vicino fuori da ogni chunk in attesa. `entities` decide se i mob, gli oggetti e i veicoli in un chunk ripristinato restano.

**FTB Chunks e `no_wilderness`.** Con `no_wilderness=true` in FTB Chunks, FTB smette anche di costruire nei chunk che solo un reclamo RDPL detiene, perché FTB li vede come non reclamati. Impostala su `false`, oppure usa `ftbPolicy` `yield` e lascia che i giocatori reclamino con FTB Chunks.

**FTB Chunks.** `ftbPolicy` si legge da sola, e i reclami di RDPL e quelli di FTB Chunks sono registri separati. `independent` (il predefinito) ignora i reclami di FTB. `yield` rifiuta un reclamo su un chunk che FTB detiene e lascia la protezione lì a FTB, quindi un reclamo fatto prima che FTB prendesse il chunk smette di proteggere finché FTB lo tiene. `exclusive` rifiuta ogni reclamo RDPL, indica al giocatore il comando di reclamo di FTB e disattiva la protezione RDPL, mentre ci sono reclami FTB attivi. Senza reclami FTB attivi, `yield` e `exclusive` agiscono come `independent`, e una riga viene registrata all'avvio del server.

### Regole delle zone

*squadre*

`<namespace>/zones/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, una zona per file, e più file si sommano. Una zona è un'area fissa di una dimensione in cui i giocatori non possono rompere, piazzare, usare o aprire certe cose, o volare. È una regola statica e non richiede un reclamo.

```json
{
  "id": "rift_rules",
  "where": { "dimension": "ftb:rift", "box": [-256, -64, -207, 192, 320, 256], "claim": false },
  "except": { "creative": true, "tag": "builder" },
  "break": { "allow": ["#minecraft:logs"] },
  "place": { "deny": "all", "on": ["#mypack:altar_base"] },
  "use": { "deny": ["minecraft:ender_pearl"] },
  "open": { "allow": ["minecraft:chest"] },
  "fly": false,
  "message": "mypack.rift.nope"
}
```

`enter` e `leave` accettano la forma a oggetto, con `runs` e i membri di script accanto, e viene eseguita prima la funzione, poi lo script. `when` accetta un membro `script` accanto alle sue chiavi JSON: la zona si applica finché lo script restituisce `true`. Uno script `when` che fallisce vale come `false`, quindi la zona non si applica, e il log lo indica. I membri di script sono descritti in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

```json
{
  "id": "gate_rules",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "when": { "scriptFile": "scripts/gate_open.js" },
  "enter": { "runs": "mypack:gate_enter", "scriptFile": "scripts/gate_enter.js", "args": { "gate": "north" } },
  "leave": { "scriptFile": "scripts/gate_leave.js", "include": ["scripts/common.js"] }
}
```

Un secondo file di zona, che tiene gli strumenti e il danno fuori da un box per tutti tranne i giocatori in modalità creativa. I giocatori in modalità creativa possono ancora zappare e ferire gli animali lì:

```json
{
  "id": "farm_guard",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "except": { "creative": true },
  "denyToolActions": ["hoe_till", "axe_strip", "shovel_flatten"],
  "damage": { "entities": ["minecraft:cow", "minecraft:pig", "#creature"], "unlessAttackerInside": true },
  "open": { "allow": ["minecraft:chest"], "close": true }
}
```

| Chiave            | Obbligatorio | Valore         | Predefinito        | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ----------------- | ------------ | -------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`              | no           | testo          | il nome del file   | Il nome che il log usa per la zona                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `where`           | no           | oggetto        | l'intero mondo     | Dove si trova la zona. Un giocatore è nella zona quando valgono tutti gli ambiti indicati. Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `except`          | no           | oggetto        | nessuno            | I giocatori che la zona lascia in pace. Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `break`           | no           | oggetto        | nessuna regola     | Quali blocchi un giocatore può rompere. Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `place`           | no           | oggetto        | nessuna regola     | Quali blocchi un giocatore può piazzare, e su cosa possono stare. Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `use`             | no           | oggetto        | nessuna regola     | Quali oggetti un giocatore può usare con il clic destro                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `open`            | no           | oggetto        | nessuna regola     | Quali contenitori un giocatore può aprire                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `denyToolActions` | no           | testo o elenco | nessuno            | Azioni di strumento rifiutate nella zona: `hoe_till` (una zappa che trasforma terra o erba in terreno coltivato), `axe_strip` (un'ascia che scortecca un tronco) e `shovel_flatten` (una pala che trasforma l'erba in sentiero). I nomi non distinguono maiuscole. Il blocco lavorato deve essere dentro la zona, e il giocatore rifiutato vede il `message` della zona. Un valore che non è né testo né elenco, una voce che non è testo, e un nome che non è nessuno dei tre vengono ciascuno registrati e ignorati |
| `damage`          | no           | oggetto        | nessuno            | Protegge le creature dal danno dentro la zona. Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `mobs`            | no           | oggetto        | nessuno            | `{"deny": [id o categorie]}`: le creature viventi di questi id, o di categorie come `#monster`, vengono rimosse appena spawnano o vengono evocate nella zona, e gli spawn naturali vi sono rifiutati. I mob già nel mondo restano. Giocatori ed `except` non hanno importanza                                                                                                                                                                                                                                         |
| `fly`             | no           | booleano       | `true`             | `false`: una volta al secondo, un giocatore nella zona che sta volando viene riportato a terra e perde la capacità di volare, a meno che sia in modalità creativa o spettatore, nel qual caso si ferma solo il volo                                                                                                                                                                                                                                                                                                   |
| `message`         | no           | testo          | `rdpl.zone.denied` | Una chiave di lingua mostrata sopra la barra degli oggetti al giocatore respinto, al massimo ogni due secondi. Il predefinito dice `Qui non puoi farlo`                                                                                                                                                                                                                                                                                                                                                               |

| Chiave di `where` | Valore                       | Cosa fa                                                                                                                                                              |
| ----------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | nome di dimensione           | Solo questa dimensione, scritta come ovunque in RDPL, con o senza il suo namespace. Omesso: ogni dimensione                                                          |
| `dimensions`      | elenco di nomi di dimensione | Solo queste dimensioni, nominate allo stesso modo. Se omesso: ogni dimensione. Con anche `dimension`, devono corrispondere entrambi                                  |
| `environments`    | elenco di nomi               | Solo dove è attivo uno di questi ambienti nel blocco, come in [Ambienti](06-the-world.md#ambienti). Se omesso: qualsiasi                                             |
| `seasons`         | elenco di nomi               | Solo mentre la dimensione è in una di queste stagioni. Se omesso: qualsiasi                                                                                          |
| `biomes`          | elenco di nomi               | Solo in questi biomi, nominati come ovunque, con `#name` per un tipo di bioma. Se omesso: qualsiasi                                                                  |
| `structures`      | elenco di nomi               | Solo entro 32 blocchi da una di queste strutture, nominate come nel campo `structures` di una carta. Se omesso: qualsiasi                                            |
| `team`            | elenco di nomi di squadra    | Solo per i giocatori di una di queste squadre dello scoreboard. Una zona con `team` non si applica ai danni senza un attaccante giocatore. Se omesso: ogni giocatore |
| `box`             | sei numeri di blocco         | `[x1, y1, z1, x2, y2, z2]`, due angoli opposti in un ordine qualsiasi, entrambi inclusi. Il blocco lavorato deve trovarsi dentro. Omesso: nessun limite              |
| `claim`           | booleano                     | `true`: solo dentro i chunk reclamati in [Chunk reclamati](#chunk-reclamati). `false` o omesso: i reclami non contano                                                |

| Chiave di `except` | Valore                    | Cosa fa                                                                                                                                                                                       |
| ------------------ | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `creative`         | booleano                  | `true`: i giocatori in modalità creativa vengono saltati                                                                                                                                      |
| `tag`              | testo                     | I giocatori con questo tag dello scoreboard, impostato con `/tag`, vengono saltati                                                                                                            |
| `team`             | elenco di nomi di squadra | I giocatori di una di queste squadre dello scoreboard vengono saltati                                                                                                                         |
| `standing`         | oggetto                   | I giocatori che lo soddisfano vengono saltati. Usa le stesse chiavi dello standing di un gate: `team`, `notTeam`, `anyTeam`, `tag`, `objective` con `scoreAtLeast`, `scoreOf` e `dietAtLeast` |

`break`, `place`, `use` e `open` accettano ciascuna queste chiavi. Ognuna è facoltativa, e una regola senza nessuna viene ignorata e il log lo segnala.

| Chiave  | Valore                 | Cosa fa                                                                                                                                                                                           |
| ------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `allow` | elenco di id o tag     | Sono permessi solo questi, tutto il resto viene respinto                                                                                                                                          |
| `deny`  | elenco, oppure `"all"` | Questi vengono respinti. `"all"` respinge tutto                                                                                                                                                   |
| `on`    | elenco di id o tag     | Solo per `place`: un blocco può essere piazzato solo se il blocco sotto è uno di questi. Si applica oltre a `allow` e `deny`, quindi un piazzamento che le altre chiavi respingono resta respinto |
| `close` | booleano               | Solo `open`: chiude anche un contenitore già aperto. Predefinito `false`. Vedi sotto                                                                                                              |

Una voce è un id di blocco o oggetto come `minecraft:chest`, un id che termina con `*` per un intero namespace come `minecraft:*`, oppure `#nome` per un tag. `break`, `place`, `open` e `on` corrispondono ai blocchi e leggono i tag di blocchi, mentre `use` corrisponde all'oggetto nella mano del giocatore e legge i tag di oggetti. Un id o un tag che nulla registra viene segnalato nel log e non corrisponde a nulla.

**`open`** si applica solo a un blocco che apre un menu quando lo si usa: un blocco con un contenitore o una macchina (una cassa, una fornace, una tramoggia), un banco da lavoro o un'incudine. Indica il blocco che è stato cliccato. Qualsiasi altro blocco non viene mai respinto da `open`, qualunque cosa elenchi `allow`. Un clic respinto non fa nulla, quindi il menu non si apre mai.

**`use`** respinge solo l'oggetto. Un clic destro su un blocco con un oggetto respinto fa comunque funzionare il blocco, come premere un pulsante. Il blocco sotto il clic non fa parte della regola.

**`damage`** rifiuta i danni agli esseri viventi elencati mentre si trovano dentro la zona, ovunque sia l'attaccante. Ciò che viene verificato con `where` è il blocco dell'entità stessa. Una voce in `entities` è un id di entità come `minecraft:pig`, con o senza lo spazio dei nomi `minecraft:`, un tipo (`#monster`, `#creature`, `#ambient` o `#water_creature`), o un tag di tipo di entità con uno spazio dei nomi, come `#c:bosses`. I danni che aggirano l'invulnerabilità, come il vuoto o `/kill`, non vengono mai rifiutati. Un giocatore che attacca e corrisponde a `except` non viene mai rifiutato, quindi una zona che esclude i giocatori creativi lascia funzionare i loro attacchi. Un attaccante rifiutato che è un giocatore vede il `message` della zona; gli altri attaccanti vengono fermati senza messaggio. Un `damage` che non è un oggetto, un `entities` che non è un elenco, una voce `#` che non è né un tipo né un tag di entità, una voce che non è testo, o un elenco `entities` senza nulla di utilizzabile viene registrato e il `damage` ignorato.

| Chiave di `damage`     | Obbligatorio | Valore                  | Predefinito | Cosa fa                                                                                                                   |
| ---------------------- | ------------ | ----------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------- |
| `entities`             | sì           | elenco di id, tipi, tag | nessuno     | Gli esseri viventi che la zona protegge                                                                                   |
| `unlessAttackerInside` | no           | booleano                | `false`     | `true`: il danno da un attaccante che è anche dentro la zona è permesso, e viene rifiutato solo il danno da fuori         |
| `allowNoAttacker`      | no           | booleano                | `false`     | `true`: il danno senza attaccante, come una caduta, il fuoco o la lava, è permesso. `false`: viene rifiutato anche quello |

Un valore di `unlessAttackerInside` o `allowNoAttacker` che non è `true` o `false` viene registrato nel log e vale `false`.

**`close`** fa sì che `open` giudichi più del blocco che è stato cliccato. Con questa chiave, un contenitore che un giocatore ha aperto cliccando un blocco fuori dalla zona viene richiuso subito mentre il giocatore sta dentro la zona, se la regola `open` respinge quel blocco. Il giocatore vede il `message` della zona. Senza, decide solo il blocco cliccato. `close` viene letto solo in `open` e vale `false` a meno che non sia `true` o `false`, cosa che altrimenti viene registrata nel log. Chiude i contenitori aperti cliccando un blocco, non quelli aperti in altri modi.

Un file di zona senza nessuna di `break`, `place`, `use`, `open`, `damage`, `denyToolActions` o `fly: false` viene ignorato, e il log lo dice. Un `where.box` con un numero di valori diverso da sei viene registrato nel log come `gives a box of N numbers, it needs 6 (x1, y1, z1, x2, y2, z2), ignoring the zone`, e la zona non viene caricata.

**Chi è nella zona.** `break`, `place` e `open` guardano il blocco che viene rotto, piazzato o cliccato, quindi un giocatore fuori non può lavorare sui blocchi dentro la zona e uno dentro può lavorare su blocchi fuori. `use` su un blocco funziona allo stesso modo, mentre `use` in aria e `fly` guardano il blocco in cui il giocatore si trova. Una zona senza `where` copre tutti nel mondo. I giocatori che corrispondono a `except` non vengono mai respinti né riportati a terra.

**Volo.** `fly: false` si limita a togliere il volo. Un giocatore che lascia la zona tiene il volo tolto finché qualcosa non glielo concede di nuovo, come la modalità creativa o un comando.

Senza file non viene limitato nulla. Il log stampa `Loaded N zone(s)` quando i file vengono caricati, e `/rdplserver reload` li carica di nuovo.

## Punteggio

*modalità di gioco*

`<namespace>/scoring/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Ogni file è un obiettivo.

Un obiettivo è un vero obiettivo sullo scoreboard del gioco, quindi `/scoreboard players list` lo legge e mantiene i suoi punteggi attraverso un salvataggio. `criterion` è ciò che il gioco conta da solo: `dummy` per un punteggio che solo questo pack muove, oppure `deathCount`, `playerKillCount`, `totalKillCount`, `health`, `air`, `armor`, `food`, `level`, `xp`, `trigger`, o qualsiasi statistica scritta come la accetta `/scoreboard`, come `minecraft.custom:minecraft.jump`. Una statistica di 1.12.2 come `stat.jump` viene letta come quella in cui si è trasformata.

```json
{
  "name": "kaboom",
  "displayName": "Kills",
  "criterion": "dummy",
  "display": "sidebar",
  "render": "integer",
  "teamTotals": true,
  "individuals": false,
  "carries": false,
  "awardsTo": "totals",
  "tiebreak": true,
  "points": {
    "kill": { "mypack:zombie_a": 1, "mypack:zombie_b": 1 },
    "death": -1,
    "revive": 2,
    "raid": true,
    "order": true,
    "ownKill": -1
  },
  "opens": { "by": "leader", "lobby": "0,64,0", "says": "Waiting for {leader} to start the round", "leaderSays": "Type /rdpl round start", "lobbyJoins": true, "joinsSays": "Round is in progress, you can join after it ends" },
  "ends": {
    "afterMinutes": 10,
    "atScore": 100,
    "afterRounds": 3,
    "lastStanding": false,
    "outSays": "You are out until the round ends",
    "locksTeams": true,
    "resets": true,
    "intermissionSeconds": 10,
    "intermissionSays": "Round cooldown {seconds}",
    "startsSays": "Round starting in {seconds}"
  },
  "results": {
    "card": true,
    "title": "Final standings",
    "icon": "minecraft:tnt",
    "image": "mypack:textures/gui/results.png",
    "background": "1E2630",
    "seconds": 15
  }
}
```

### L'obiettivo

*punteggio*

| Impostazione  | Tipo     | Predefinito                 | Cosa fa                                                                                                                                                                                                                                                                                                                                         |
| ------------- | -------- | --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | testo    | il nome del file            | Il nome dell'obiettivo sullo scoreboard, da 1 a 16 caratteri                                                                                                                                                                                                                                                                                    |
| `displayName` | testo    | il nome                     | Ciò che viene mostrato ai giocatori al posto del nome                                                                                                                                                                                                                                                                                           |
| `criterion`   | testo    | `dummy`                     | Ciò che il gioco conta da solo. Uno sconosciuto viene rifiutato con una riga che lo dice                                                                                                                                                                                                                                                        |
| `display`     | testo    | vuoto                       | `sidebar`, `list`, `belowName` (anche `below_name` è accettato) o `sidebar.team.<color>`. Vuoto non lo mostra da nessuna parte; non c'è alcuna schermata scoreboard da aprire                                                                                                                                                                   |
| `render`      | testo    | quello proprio del criterio | `integer` o `hearts`                                                                                                                                                                                                                                                                                                                            |
| `teamTotals`  | booleano | `true`                      | `true`: i punti vanno su una riga con il nome della squadra del membro. `false`: nessun punto va su quella riga                                                                                                                                                                                                                                 |
| `individuals` | booleano | `false`                     | `true`: i punti vanno anche su una riga per il membro stesso. `false`: non vanno su una riga del membro                                                                                                                                                                                                                                         |
| `carries`     | booleano | `false`                     | `true`: l'obiettivo sopravvive a un reset della mappa invece di essere cancellato con essa. Il conteggio di una partita delle vittorie di round ne è un esempio. `false`: viene cancellato con la mappa                                                                                                                                         |
| `awardsTo`    | testo    | vuoto                       | Un altro obiettivo a cui questo assegna un punto quando termina, al lato che era in testa. Una classifica in parità non assegna nulla                                                                                                                                                                                                           |
| `tiebreak`    | booleano | `false`                     | `true`: un round che finisce in parità in testa sorteggia uno dei lati pari con il casuale del mondo, registra il sorteggio nel log e lo assegna come di consueto. Una partita, ossia un obiettivo senza `awardsTo`, sorteggia allo stesso modo e indica il lato sorteggiato in cima ai propri risultati. `false`: una parità non viene sciolta |

### Punti

*punteggio*

| Impostazione            | Tipo         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------------- | ------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `points.kill`           | oggetto JSON | vuoto       | Id di entità e punti, accreditati al lato di chi uccide. `minecraft:player` assegna punti per l'uccisione di un giocatore; `entity@rank`, come `minecraft:zombie@brute`, solo per quella di un mob di quel rango                                                                                                                                                                     |
| chiavi di `points.kill` | testo        | nessuno     | Oltre a `id` e `id@rank`, una chiave può essere una categoria (`#monster`, `#creature`, `#ambient` o `#water_creature`), che assegna punti a ogni mob di quella categoria, oppure `*`, che assegna punti a ogni entità. Un'uccisione prende la chiave più specifica che corrisponde: `id@rank`, poi `id`, poi la categoria, poi `*`. Se omesso, assegnano punti solo gli id e i rank |
| `points.dimensions`     | elenco       | tutte       | Id delle dimensioni che assegnano punti. I punti da un'uccisione, una morte, una rianimazione, un'incursione o un ordine di lavoro contano solo quando avvengono in una di esse. Se omesso o vuoto, ogni dimensione assegna punti                                                                                                                                                    |
| `points.death`          | intero       | `0`         | Punti ogni volta che muore un membro, comunque sia morto. Può essere negativo                                                                                                                                                                                                                                                                                                        |
| `points.revive`         | intero       | `0`         | Punti per il membro che rianima un compagno a terra, accreditati a chi rianima. Possono essere negativi                                                                                                                                                                                                                                                                              |
| `points.raid`           | booleano     | `false`     | `true`: raccoglie i `points` di ogni [incursione](#incursioni) vinta: ogni giocatore a portata ne riceve altrettanti, sulla riga del proprio lato e, con `individuals`, anche sulla propria. `false`: le incursioni non assegnano punti                                                                                                                                              |
| `points.order`          | booleano     | `false`     | `true`: assegna i `points` di ogni [ordine di lavoro](05-creatures-and-hazards.md#ordini-di-lavoro) completato: ogni giocatore premiato riceve quella quantità sulla riga della sua squadra e, con `individuals`, sulla propria. `false`: gli ordini di lavoro non assegnano punti                                                                                                   |
| `points.ownKill`        | intero       | `0`         | Punti per un'uccisione del lato dello stesso uccisore, al posto del valore di `kill`. 0 non assegna nulla; un numero negativo è una penalità                                                                                                                                                                                                                                         |

`points` è ciò che questa mod aggiunge a ciò che il gioco conta, inserito nello stesso obiettivo così `/scoreboard` lo legge ancora. `kill` vale tanti punti per id di entità uccisa, accreditati al lato di chi uccide; `death` vale tanti punti ogni volta che muore un membro di un lato, e può essere negativo. Con `teamTotals` i punti vanno su una riga con il nome della squadra, ed è ciò che permette alla barra laterale di mostrare quattro lati anziché una riga per ogni mob. `individuals` aggiunge anche una riga per membro, ed è `false` di default perché una riga per UUID di mob appare come rumore.

### Come finisce un round

*punteggio*

| Impostazione        | Tipo     | Predefinito                        | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------- | -------- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.atScore`      | intero   | `0`                                | La partita finisce nel momento in cui un lato raggiunge questo valore. 0 non finisce mai a punteggio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `ends.afterMinutes` | intero   | `0`                                | La partita finisce dopo questo numero di minuti. 0 non finisce mai a tempo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `ends.afterRounds`  | intero   | `0`                                | Per un obiettivo a cui un altro `awardsTo`: la partita finisce quando sono stati assegnati in tutto questo numero di round, chiunque li abbia vinti. 0 non finisce mai a round                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `ends.lastStanding` | booleano | `false`                            | `true`: il round finisce quando resta in piedi un solo lato. I lati in gioco sono quelli con un giocatore o un mob vivente all'apertura del round, almeno due; un giocatore che muore è fuori, di nuovo spettatore finché il round non è finito, e un lato i cui giocatori sono tutti fuori o andati via e i cui mob sono tutti morti è caduto. Il lato rimasto in piedi vince il round, e `awardsTo` lo registra per quel lato qualunque sia il punteggio. Con `resets` e `opens.by: leader` il gioco torna poi alla lobby. Il `standIn` di un lato non viene evocato di nuovo mentre un simile round è in corso. `false`: nessun round finisce quando resta in piedi un solo lato |
| `ends.outSays`      | testo    | `You are out until the round ends` | Cosa viene detto a un giocatore eliminato. Vuoto non dice nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `ends.watchesBoard` | booleano | `false`                            | `true`: l'obiettivo dello scoreboard è osservato, e il round finisce quando raggiunge `atScore`, comunque ci sia arrivato. Richiede `atScore` sopra 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `ends.locksTeams`   | booleano | `true`                             | `true`: entrare in un lato mentre un round è in corso attende la fine del round, così nessuno si infila a metà in un round con punteggio. `false`: si entra subito, anche a metà di un round                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

`ends` conclude la partita, sia nel momento in cui un lato raggiunge `atScore` sia una volta trascorsi `afterMinutes`. Viene poi mostrata la classifica, ordinata dal gioco stesso: come chat, o come carta se `results` ne richiede una. Un giocatore senza questa mod riceve la stessa classifica come righe di chat, così nessuno resta senza un risultato. Con `resets`, quella fine è la fine di un round: la classifica resta per `intermissionSeconds` mentre un conto alla rovescia scorre sulla barra delle azioni, la mappa si reimposta al benvenuto e il round successivo si apre dopo un conto di cinque secondi. `awardsTo` assegna il round al lato che era in testa, su un obiettivo che `carries` attraverso il reset. Un obiettivo riportato può terminare da solo -- `atScore` per un al meglio di, `afterRounds` per un numero fisso -- e la sua classifica viene azzerata al reset successivo, così si apre una nuova partita.

### Barra del boss del round

*punteggio*

```json
{
  "name": "kaboom",
  "criterion": "dummy",
  "ends": { "afterMinutes": 10 },
  "bossBar": {
    "name": "Kaboom",
    "color": "blue",
    "style": "notched_10",
    "background": { "texture": "mymod:textures/gui/boss_back.png", "width": 182, "height": 19, "x": 0, "y": 0 }
  }
}
```

| Impostazione         | Tipo         | Predefinito                     | Cosa fa                                                                                                                                                                                                                                                                         |
| -------------------- | ------------ | ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bossBar`            | oggetto JSON | nessuno                         | Mostra una barra del boss a tutti i giocatori mentre il round è in corso                                                                                                                                                                                                        |
| `bossBar.name`       | testo        | il `displayName` dell'obiettivo | Il titolo della barra                                                                                                                                                                                                                                                           |
| `bossBar.color`      | testo        | `purple`                        | `pink`, `blue`, `red`, `green`, `yellow`, `purple` o `white`                                                                                                                                                                                                                    |
| `bossBar.style`      | testo        | `progress`                      | `progress`, `notched_6`, `notched_10`, `notched_12` o `notched_20`                                                                                                                                                                                                              |
| `bossBar.background` | oggetto JSON | nessuno                         | Una texture disegnata dietro la barra e il suo titolo: `texture` (`namespace:percorso.png`, obbligatoria), `width` e `height` (predefiniti 182 e l'altezza della riga della barra), `x` e `y` (scostamento dall'angolo in alto a sinistra della riga del titolo, predefinito 0) |

La barra compare quando il round inizia e sparisce quando finisce. Con `ends.afterMinutes` si svuota man mano che il tempo scade. Altrimenti, con `ends.atScore`, si riempie man mano che il lato in testa si avvicina a quel punteggio. Con nessuno dei due resta piena. Un `color` o `style` sconosciuto viene registrato nel log e si usa il valore predefinito.

### Tra un round e l'altro

*punteggio*

| Impostazione               | Tipo     | Predefinito                   | Cosa fa                                                                                                                                                                                                                            |
| -------------------------- | -------- | ----------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.resets`              | booleano | `false`                       | `true`: terminare il round reimposta la mappa, come descrivono `resetSays` e le altre impostazioni di reset in [Modelli di mondo](06-the-world.md#modelli-di-mondo), poi si apre un nuovo round. `false`: la mappa viene mantenuta |
| `ends.intermissionSeconds` | intero   | `10`                          | Per quanto tempo la classifica resta tra la fine e il reset                                                                                                                                                                        |
| `ends.intermissionSays`    | testo    | `Round cooldown {seconds}`    | Mostrato sulla barra delle azioni a ogni secondo dell'intervallo dopo la fine di un round, con `{seconds}` che conta alla rovescia fino al reset. Vuoto non mostra nulla                                                           |
| `ends.startsSays`          | testo    | `Round starting in {seconds}` | Mostrato sulla barra delle azioni durante il conto di cinque secondi che apre il round successivo dopo il reset, con `{seconds}` che conta alla rovescia. Vuoto non mostra nulla                                                   |

### La lobby

*punteggio*

| Impostazione       | Tipo         | Predefinito                                        | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------ | ------------ | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `opens`            | oggetto JSON | vuoto                                              | Contiene le impostazioni della lobby qui sotto, ciascuna scritta al suo interno. Se omesso, ognuna mantiene il proprio valore predefinito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `opens.by`         | testo        | `auto`                                             | `auto` apre il round successivo da solo, cinque secondi dopo il reset. `leader` tiene invece la partita in una lobby: dopo il reset, e quando il mondo si carica per la prima volta, nulla viene conteggiato e nessun orologio corre, i lati si possono scegliere e lasciare liberamente, e il round si apre solo quando il capo di un lato, o un operatore, esegue `/rdplserver round start`, e non finché qualcuno sta ancora leggendo l'introduzione al mondo; poi parte il conto di cinque secondi, si fanno i sorteggi e ogni lato viene messo al proprio `spawn`. Mentre il mondo aspetta, fino alla fine del conto di cinque secondi, i giocatori restano dove sono e non possono rompere, piazzare, usare, colpire o lasciare cadere nulla né subiscono danni, ricevendo la riga di attesa quando ci provano, e ogni altra creatura vivente sta ferma: niente IA, niente movimento. I comandi funzionano ancora, quindi si possono scegliere i lati e avviare il round |
| `opens.says`       | testo        | `Waiting for {leader} to start the round`          | Mostrata a metà schermo, come il benvenuto, a ogni giocatore che non è capo: quando arriva nella lobby dopo l'introduzione, una volta mostrato il benvenuto; quando la lobby si riapre dopo un round; ogni volta che cambia, quando un capo arriva o se ne va; e quando prova qualcosa che la lobby rifiuta. `{leader}` sono i capi di ogni lato, oppure `a leader` finché nessuno è capo. Vuota non mostra nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `opens.leaderSays` | testo        | `Type /rdpl round start`                           | Mostrata nello stesso modo e negli stessi momenti a un giocatore che è capo di un lato, al posto di `opens.says`. Vuota non mostra nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `opens.lobby`      | testo        | nessuno                                            | `x,y,z` nell'Overworld, oppure `dimension:x,y,z` in un altro mondo, come `minecraft:the_nether:0,64,0`, dove tutti aspettano finché la lobby regge: ogni giocatore, e ogni creatura vivente di un lato, viene messo su un anello attorno a quel punto, ciascuno rivolto verso il centro, così si ritrovano a fissarsi a vicenda. A ciascuno viene dato un arco largo quanto è lui più due blocchi, così nessuno si sovrappone a un altro, e l'anello cresce man mano che ne arrivano altri; viene disposto di nuovo ogni volta che qualcuno vi entra o ne esce. L'altezza è il pavimento su cui stanno, trovato entro tre blocchi in su o in giù. Giocatori e mob passano in quel mondo e tornano direttamente, senza costruire alcun portale. All'apertura del round i giocatori vanno allo `spawn` del loro lato, e un mob ancora in piedi viene rimesso dov'era, nel proprio mondo                                                                                          |
| `opens.lobbyJoins` | booleano     | `false`                                            | `true`: mette in lobby come spettatore un giocatore che accede a round in corso, fino alla fine del round, invece che dove era uscito. Richiede `opens.lobby`. `false`: un giocatore che accede a round in corso va dove era uscito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `opens.joinsSays`  | testo        | `Round is in progress, you can join after it ends` | Cosa gli viene detto. Vuota non dice nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

### Reimpostare un round

*punteggio*

```json
{
  "name": "wall",
  "opens": { "by": "leader" },
  "ends": { "lastStanding": true, "resets": true },
  "reset": {
    "lead": "now",
    "players": "vote",
    "teams": ["miners", "raiders"],
    "passPercent": 51,
    "voteSeconds": 30,
    "cooldownSeconds": 60,
    "leadSays": "{player} reset the round",
    "voteSays": "{player} calls a vote to reset the round",
    "tallySays": "Reset the round? {yes} yes, {no} no, {seconds}",
    "passSays": "The vote passed, so the round is reset",
    "failSays": "The vote failed, so the round goes on"
  }
}
```

| Impostazione            | Tipo   | Predefinito                                                                               | Cosa fa                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------- | ------ | ----------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `reset.lead`            | testo  | `none`                                                                                    | Cosa fa `/rdplserver round reset` per il capo di un lato mentre un round è in corso. `now` termina subito il round e reimposta la mappa; `vote` indice invece una votazione; `none` non dà al capo alcuna voce in capitolo propria, quindi il capo indice una votazione come qualsiasi altro giocatore dove `players` lo consente. Un operatore reimposta sempre subito |
| `reset.players`         | testo  | `none`                                                                                    | `vote` permette a un giocatore di qualsiasi lato di indire una votazione con `/rdplserver round reset`. `none` lascia il reset al capo                                                                                                                                                                                                                                  |
| `reset.teams`           | elenco | vuoto                                                                                     | I lati i cui giocatori possono indire una votazione. Vuoto significa ogni lato                                                                                                                                                                                                                                                                                          |
| `reset.passPercent`     | intero | `51`                                                                                      | La quota di votanti, da 1 a 100, che deve votare sì perché il round venga reimpostato. `51` è più della metà, `100` è tutti                                                                                                                                                                                                                                             |
| `reset.voteSeconds`     | intero | `30`                                                                                      | Quanto dura una votazione, almeno cinque secondi. Si chiude in anticipo nel momento in cui il risultato è certo                                                                                                                                                                                                                                                         |
| `reset.cooldownSeconds` | intero | `60`                                                                                      | Quanto tempo dopo una votazione fallita se ne può indire un'altra. Un capo con `now` non ne è trattenuto                                                                                                                                                                                                                                                                |
| `reset.leadSays`        | testo  | `{player} reset the round`                                                                | Comunicato a tutti quando il round viene reimpostato subito, con `{player}` che è chi lo ha reimpostato. Vuoto non dice nulla                                                                                                                                                                                                                                           |
| `reset.voteSays`        | testo  | `{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds` | Comunicato a tutti quando viene indetta una votazione, con `{player}` che è chi l'ha indetta. Vuoto non dice nulla                                                                                                                                                                                                                                                      |
| `reset.tallySays`       | testo  | `Reset the round? {yes} yes, {no} no, {seconds}`                                          | Mostrato sulla barra delle azioni a ogni secondo di una votazione, con `{seconds}` che conta alla rovescia. Vuoto non mostra nulla                                                                                                                                                                                                                                      |
| `reset.passSays`        | testo  | `The vote passed, so the round is reset`                                                  | Comunicato a tutti quando una votazione passa. Vuoto non dice nulla                                                                                                                                                                                                                                                                                                     |
| `reset.failSays`        | testo  | `The vote failed, so the round goes on`                                                   | Comunicato a tutti quando una votazione fallisce. Vuoto non dice nulla                                                                                                                                                                                                                                                                                                  |

Un reset interrompe il round dov'è. La classifica viene mostrata sotto `The round was reset`, nessuno vince il round, l'intervallo scorre e la mappa si reimposta come se il round fosse finito con `ends.resets`, tornando alla lobby dove `opens.by` è `leader`. Funziona che il round sarebbe finito da solo oppure no, ma non nella lobby, durante il conto che apre un round, né quando un round è finito e il suo reset è in arrivo; una votazione ancora in corso allora viene scartata.

Ogni giocatore online in un lato vota, qualunque sia il suo lato, con `/rdplserver round vote yes` o `no`, e può cambiare il proprio voto mentre la votazione è in corso. Chi indice la votazione ha votato sì, e un giocatore che non ha votato allo scadere del tempo conta come no. In un pack con dei lati, un giocatore che non è in nessuno non indice né vota; in un pack senza lati, lo fa ogni giocatore online. Viene usato il primo file di punteggio il cui `reset` permette a qualcuno di reimpostare.

### Risultati

*punteggio*

| Impostazione         | Tipo     | Predefinito             | Cosa fa                                                                                 |
| -------------------- | -------- | ----------------------- | --------------------------------------------------------------------------------------- |
| `results.card`       | booleano | `false`                 | `true`: mostra la classifica come carta anziché come chat. `false`: la mostra come chat |
| `results.title`      | testo    | il nome e `results`     | Il titolo della carta                                                                   |
| `results.icon`       | testo    | vuoto                   | Un oggetto disegnato sulla carta, ad esempio `minecraft:tnt`                            |
| `results.image`      | testo    | vuoto                   | Un'immagine disegnata sulla carta al posto di un oggetto                                |
| `results.background` | testo    | un grigio ardesia scuro | Il colore di sfondo della carta                                                         |
| `results.seconds`    | intero   | `8`                     | Quanto resta la carta, almeno un secondo                                                |

### A turno

*punteggio*

```json
{
  "name": "duel",
  "displayName": "Duel",
  "turns": {
    "order": "lowestFirst",
    "seconds": 45,
    "gapSeconds": 3,
    "held": "frozen",
    "endsAtScore": 10,
    "cycles": 5,
    "mobTags": ["duelist"],
    "mobTypes": ["minecraft:zombie"]
  }
}
```

| Impostazione        | Tipo         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                   |
| ------------------- | ------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `turns.order`       | testo        | `fixed`     | Chi gioca quando, stabilito all'inizio di ogni ciclo. `fixed` mantiene l'ordine in cui i lati sono stati visti per la prima volta, `random` rimescola a ogni ciclo, `lowestFirst` parte dal punteggio più basso su questo obiettivo, e `lastWinner` parte dal lato che ha vinto l'ultimo round, gli altri in ordine fisso |
| `turns.seconds`     | intero       | `60`        | Quanto dura un turno, almeno un secondo                                                                                                                                                                                                                                                                                   |
| `turns.gapSeconds`  | intero       | `3`         | Una pausa tra i turni, mentre ogni lato aspetta. 0 prosegue subito                                                                                                                                                                                                                                                        |
| `turns.held`        | testo        | `frozen`    | Come un giocatore aspetta il proprio turno: `frozen` lo tiene fermo e gli impedisce di colpire, scavare, costruire, usare o lasciare cadere, come fa la lobby; `spectator` o `adventure` lo mette in quella modalità di gioco fino al suo turno e poi gli restituisce la sua                                              |
| `turns.endsAtScore` | intero       | `0`         | I turni finiscono, e con essi il round, quando un lato raggiunge questo valore sull'obiettivo. 0 non finisce mai a punteggio                                                                                                                                                                                              |
| `turns.cycles`      | intero       | `0`         | I turni finiscono, e con essi il round, dopo questo numero di cicli, dove un ciclo è un turno per ogni lato in gioco. 0 prosegue finché qualcos'altro non termina il round                                                                                                                                                |
| `turns.mobTags`     | elenco       | vuoto       | Tag dello scoreboard che portano nei turni un mob senza squadra, un gruppo per tag                                                                                                                                                                                                                                        |
| `turns.mobTypes`    | elenco       | vuoto       | Id di entità che portano nei turni un mob senza squadra, un gruppo per id                                                                                                                                                                                                                                                 |
| `skipDead`          | true o false | `false`     | `true`: un giocatore morto viene saltato quando arriva il suo turno                                                                                                                                                                                                                                                       |

`turns` fa giocare i lati a turno mentre un round è in corso. Ogni squadra è un lato; senza squadre ogni giocatore è un lato a sé, e un mob in una squadra va con essa. Mentre un lato ha il suo turno, tutti gli altri aspettano: i suoi giocatori come stabilisce `held`, i suoi mob fermi sul posto come li tiene la lobby. Un lato senza nessuno in gioco, o con tutti i giocatori eliminati, viene saltato.

Ogni turno viene annunciato in chat e il suo orologio scorre sulla barra delle azioni. Il lato di cui è il turno riceve un avviso in chat con un suono a 10 secondi dalla fine e di nuovo a 3. `/rdplserver game pass`, o un clic destro con un oggetto che ha `passesTurn`, termina un turno in anticipo: un giocatore passa solo il turno del proprio lato, e un blocco comandi o la console passa chiunque sia di turno.

Terminare con `endsAtScore` o `cycles` conclude il round come ogni altra fine: viene mostrata la classifica, si applicano `awardsTo` e `tiebreak`, e `ends.resets` reimposta la mappa. Solo il primo file di punteggio con `turns` fa giocare a turno. Il testo è dato dalle chiavi `turn`, `turnclock`, `turnwarn`, `turnout`, `turnpass`, `turngap`, `notturn` e `noturns`, che il `says` di un file dei dadi può cambiare.

## Incursioni

*modalità di gioco*

`<namespace>/raids/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Ogni file è un'incursione.

Un'incursione è del tipo che il gioco ha dalla 1.14, combattuta su uno dei villaggi del gioco. Inizia quando un giocatore con l'effetto `omen` si trova dentro un villaggio: l'effetto viene tolto, e compare una barra del boss per ogni giocatore entro `reach` dal centro del villaggio. Dopo `waveDelay` tick la prima ondata arriva su un anello attorno al villaggio e avanza verso il centro, attaccando giocatori, villici e golem di ferro lungo la strada. I predoni non si feriscono né si prendono mai di mira a vicenda, quindi una freccia o un colpo vagante tra due di loro non fa nulla. La barra mostra la salute rimasta all'ondata e conta i predoni quando ne restano due o meno. Quando un'ondata è finita, la successiva aspetta `waveDelay` tick. Quando l'ultima ondata è finita e per due secondi non è tornato nulla, l'incursione è vinta; quando ogni villico è morto o il villaggio stesso non c'è più dopo l'arrivo di un'ondata, è persa. In entrambi i casi la barra lo dice per trenta secondi, e la funzione corrispondente viene eseguita come ogni giocatore nel raggio.

Un'incursione in corso viene salvata con il mondo, e i suoi predoni riprendono la marcia dopo un ricaricamento. Si ferma senza un finale in pacifica, dopo `timeout` tick, o quando nessun punto attorno al villaggio può accogliere un'ondata. Un villaggio è dove il gioco tiene i propri punti del villaggio, i letti, le postazioni di lavoro e le campane che i villici rivendicano: il suo centro è il centro di quei punti, arriva ad almeno 32 blocchi attorno ad esso, e i suoi villici sono quelli entro quel raggio e a quattro blocchi dall'altezza del centro. Il `minecraft:bad_omen` del gioco avvia per primo l'incursione del gioco stesso, quindi un'incursione indica un effetto proprio del suo pack. Un [ambiente](06-the-world.md#ambienti) può anche avviare incursioni a tempo e cambiarne ondate e punti.

Mentre un'ondata è sul villaggio, i suoi villici corrono a casa e ci restano, come quando suona la campana del gioco. I predoni abbattono le porte di legno che trovano sul cammino per raggiungerli, dodici secondi a porta, a difficoltà normale e difficile finché `mobGriefing` è su `true`; le porte di ferro resistono. Un blocco di tipo `bell` è una campana del villaggio ovunque si trovi, e suona come descrive [Campane](03-blocks-and-items-1.md#campane); il `bell` dell'incursione indica qualsiasi altro blocco da far suonare come tale. Ogni campana del villaggio suona quando arriva un'ondata, e un blocco indicato suona anche quando un giocatore lo usa: i villici entro 48 blocchi si nascondono per quindici secondi e i predoni entro 48 blocchi brillano per tre. `minecraft:bell` si trova già nei villaggi del gioco e può essere indicata, e continua a suonare anche alla maniera del gioco; il blocco campana di un pack viene piazzato nel villaggio tramite una struttura NBT, come lotto o come fulcro della piazza.

```json
{
  "omen": "mypack:bad_omen",
  "bossBar": { "name": "Raid", "color": "red", "style": "notched_10" },
  "waveDelay": 300,
  "spawnDistance": 32,
  "reach": 96,
  "timeout": 48000,
  "sound": "mypack:raid_horn",
  "wins": "mypack:raid_won",
  "loses": "mypack:raid_lost",
  "points": 10,
  "loot": "mypack:raid_reward",
  "anywhere": true,
  "bell": "minecraft:bell",
  "waves": [
    [ { "entity": "minecraft:vindicator", "count": 2 }, { "entity": "mypack:raider", "count": { "min": 1, "max": 3 } } ],
    [ { "entity": "minecraft:evoker" }, { "entity": "minecraft:vindicator", "count": 4 } ]
  ]
}
```

### L'incursione

*incursioni*

`starts`, `onWave`, `wins` e `loses` accettano la forma a oggetto: `runs` indica la funzione, e `scriptFile` o `script`, `args` e `include` stanno accanto. Viene eseguita prima la funzione, poi lo script. I membri di script sono descritti in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

```json
{
  "starts": { "runs": "mypack:raid_begins", "scriptFile": "scripts/raid_begins.js", "args": { "tier": 2 } },
  "wins": { "scriptFile": "scripts/raid_won.js", "include": ["scripts/raid_common.js"] }
}
```

| Impostazione    | Tipo                     | Predefinito           | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| --------------- | ------------------------ | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `omen`          | nome dell'effetto        | nessuno, obbligatorio | L'effetto che avvia l'incursione quando chi lo ha si trova dentro un villaggio. Va bene qualsiasi effetto registrato, comprese le pozioni proprie di un pack                                                                                                                                                                                                                                                                                                                     |
| `name`          | testo                    | `Raid`                | Il titolo della barra del boss                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `color`         | testo                    | `red`                 | Il colore della barra: `pink`, `blue`, `red`, `green`, `yellow`, `purple` o `white`                                                                                                                                                                                                                                                                                                                                                                                              |
| `bossBar`       | oggetto                  | nessuno               | La barra del boss: `name`, `color`, `style` e `background`, come il `bossBar` di una creatura. Un `name` o un `color` omesso ripiega su `name` e `color` qui sopra, e uno `style` omesso è `notched_10`                                                                                                                                                                                                                                                                          |
| `waves`         | elenco di ondate         | nessuno, obbligatorio | Ogni ondata è un elenco di gruppi, e le ondate arrivano in ordine                                                                                                                                                                                                                                                                                                                                                                                                                |
| `anywhere`      | booleano                 | `false`               | Con `true`, il presagio avvia questa incursione anche su un giocatore lontano da ogni villaggio, con il giocatore al centro. Un'incursione così, come quella avviata con `/rdplserver raid`, non richiede un villaggio: non può essere persa, termina solo con la vittoria o dopo `timeout` e fa suonare ogni campana entro 32 blocchi dal centro. Punti e bottino vengono assegnati come per qualsiasi altra incursione. `false`: il presagio avvia incursioni solo ai villaggi |
| `waveDelay`     | intero                   | `300`                 | Tick prima della prima ondata, e tra la fine di un'ondata e la successiva                                                                                                                                                                                                                                                                                                                                                                                                        |
| `spawnDistance` | intero                   | `32`                  | A che distanza dal centro del villaggio arriva un'ondata. I primi tentativi sono al doppio di questa, poi a questa, poi dentro il villaggio                                                                                                                                                                                                                                                                                                                                      |
| `reach`         | intero                   | `96`                  | I giocatori entro questo numero di blocchi dal centro vedono la barra, e la funzione finale viene eseguita come loro. Un predone che si allontana di sedici blocchi oltre di esso lascia l'incursione                                                                                                                                                                                                                                                                            |
| `timeout`       | intero                   | `48000`               | Tick dopo i quali un'incursione non conclusa si ferma senza un finale. `0` non la ferma mai                                                                                                                                                                                                                                                                                                                                                                                      |
| `sound`         | nome del suono           | nessuno               | Riprodotto a ogni giocatore nel raggio, dal lato da cui arriva l'ondata, all'arrivo di ogni ondata                                                                                                                                                                                                                                                                                                                                                                               |
| `wins`          | funzione                 | nessuno               | Eseguita come ogni giocatore nel raggio quando l'incursione è vinta                                                                                                                                                                                                                                                                                                                                                                                                              |
| `loses`         | funzione                 | nessuno               | Eseguita come ogni giocatore nel raggio quando l'incursione è persa                                                                                                                                                                                                                                                                                                                                                                                                              |
| `points`        | intero                   | `0`                   | Punti accreditati a ogni giocatore a portata quando l'incursione è vinta, in ogni obiettivo che ha `points.raid` su `true`. Una sconfitta non paga nulla                                                                                                                                                                                                                                                                                                                         |
| `loot`          | tabella di loot          | nessuno               | Una loot table assegnata una volta a ogni giocatore a portata quando l'incursione è vinta. Gli oggetti vanno nel suo inventario, oppure cadono ai suoi piedi se è pieno                                                                                                                                                                                                                                                                                                          |
| `bell`          | nome del blocco o elenco | nessuno               | Altri blocchi che suonano come una campana, quando un giocatore li usa e ogni volta che arriva un'ondata. Un blocco di tipo `bell` suona senza essere indicato                                                                                                                                                                                                                                                                                                                   |
| `onWave`        | funzione                 | nessuno               | Eseguita per ogni giocatore in portata a ogni arrivo di un'ondata                                                                                                                                                                                                                                                                                                                                                                                                                |
| `waveLoot`      | tabella di loot          | nessuno               | Una loot table tirata una volta per ogni giocatore in portata a ogni arrivo di un'ondata. Gli oggetti vanno nel suo inventario, o cadono ai suoi piedi quando è pieno                                                                                                                                                                                                                                                                                                            |

### Un gruppo

*incursioni*

| Impostazione | Tipo                        | Predefinito           | Cosa fa                                                                                            |
| ------------ | --------------------------- | --------------------- | -------------------------------------------------------------------------------------------------- |
| `entity`     | nome dell'entità            | nessuno, obbligatorio | Cosa arriva. Una variante di entità conserva tutto il proprio comportamento e acquisisce la marcia |
| `count`      | intero o `{ "min", "max" }` | `1`                   | Quanti arrivano                                                                                    |

---

### Incursioni su basi e giocatori

*incursioni*

Un'incursione può colpire ciò che un giocatore ha costruito, oppure il giocatore stesso, non solo un villaggio. La lista `target` indica i tipi in ordine di priorità: il primo tipo che trova un bersaglio avvia l'incursione, e `anywhere` viene provata per ultima. Un file di incursione che non elenca `base` o `player` ignora l'oggetto `base` e si comporta come prima.

Una base viene trovata da ciò che il giocatore ha fatto, non solo dai claim. Il gioco tiene per ogni mondo un registro di letti e punti di spawn impostati, contenitori con nove slot o più aperti, blocchi piazzati dai giocatori e tempo trascorso, per colonna di chunk. Le colonne di chunk vicine che insieme fanno punteggio formano un cluster, e il cluster con il letto del proprietario o il tempo maggiore è la sua base. Il punteggio è la somma dei pesi qui sotto, sommati su tutto il cluster, quindi un letto della prima notte da solo (20) resta sotto il `minScore` predefinito di 40. I blocchi piazzati contano solo in un chunk dove il giocatore ha dormito, aperto un contenitore o passato un minuto. Dove un claim copre la base, da claim RDPL o FTB, la base risulta reclamata: un claim RDPL indica anche il proprietario e aggiunge punti `claim` per ogni chunk reclamato, fino a 100 chunk, mentre un claim FTB segna soltanto la base come reclamata e il giocatore che l'ha costruita resta il proprietario. Una base con claim RDPL viene trovata anche quando non è stato registrato nient'altro. Solo la base di un proprietario, o di un membro del suo team o del suo claim, può essere incursionata, a meno che `share` non sia `true`.

Un'incursione su base usa il centro e il raggio della base al posto del villaggio: i predoni arrivano su anelli al raggio della base più due volte `spawnDistance` e più `spawnDistance`, le campane entro l'anello del raggio, e `reach` decide ancora chi vede la barra. Un'incursione `player` si centra sul giocatore all'inizio e, con `follow`, si sposta dietro di lui. Una seconda incursione non parte mai su un proprietario la cui incursione è già in corso, né entro il raggio della base più 32 blocchi da un'altra incursione.

L'incursione si vince come ogni altra, quando l'ultima ondata è sparita. Si perde quando nessun difensore è entro `reach` per `loseGrace` tick dopo l'arrivo della prima ondata. I difensori sono il proprietario online e i membri online del team o del claim del proprietario, nella dimensione della base, e il giocatore bersaglio di un'incursione `player`. Gli abitanti non contano. Un'incursione persa esegue `loses` e mostra la scheda di incursione persa a ogni difensore online in quella dimensione, anche quando nessuno è entro `reach`. Solo un'incursione vinta paga `points` e `loot` ed esegue `wins`, e paga i difensori entro `reach`, oppure ogni giocatore entro `reach` con `rewardAll`. Quando il proprietario esce, `onLogoff` decide: l'incursione resta, con i predoni fermi, e si ferma senza esito dopo `logoffGrace` tick, oppure continua, o si ferma subito. Un difensore che torna entro il margine la riprende. Uscire dalla dimensione conta come essere lontano.

I predoni cercano prima i difensori, e con `hostileToAll` ogni altro giocatore che vedono. Abbattono le porte di legno non reclamate come in un'incursione su villaggio, dodici secondi ciascuna, finché `mobGriefing` è su `true`; le porte di ferro resistono. Una porta in terreno reclamato resta protetta, a meno che `breakClaimed` sia `allow` e il claim appartenga al proprietario dell'incursione; le porte FTB restano protette in ogni caso. Gli altri blocchi, botole incluse, si rompono solo se elencati in `breakable`, e una botola aperta viene attraversata.

```json
{
  "omen": "mypack:bad_omen",
  "target": ["base", "player", "village"],
  "waves": [ [ { "entity": "minecraft:vindicator", "count": 3 } ] ],
  "base": {
    "claims": "any",
    "minScore": 60,
    "fullScore": 200,
    "radius": 48,
    "weights": { "bed": 20, "chest": 3, "placed": 0.05, "minutes": 0.5 },
    "chance": 0.5,
    "rollEvery": 6000,
    "cooldown": 72000,
    "loss": "defenders",
    "loseGrace": 600,
    "onLogoff": "pause",
    "logoffGrace": 1200,
    "breakClaimed": "protect",
    "breakable": ["minecraft:trapdoor"]
  }
}
```

I comandi sono `/rdplserver raid <raid>` e `/rdplserver raid <raid> <player>`, che seguono la lista `target` per quel giocatore, `/rdplserver raid <raid> base [player]` e `/rdplserver raid <raid> player <player>`, che forzano il tipo, e `/rdplserver raid <raid> <x> <y> <z>`, un'incursione attorno a quel punto. I messaggi sono `rdpl.command.raidstarted` (inizia dal centro), `raidnotarget` (la lista `target` non trova nulla per il giocatore), `raidnobase` (nessuna base o giocatore incursionabile per il tipo forzato), `raidownerbusy` (un'incursione è già in corso sulla base di quel proprietario) e `raidbusy` (un'altra incursione è in corso vicino al punto).

### Chiavi del target dell'incursione

*incursioni*

| Impostazione | Tipo           | Predefinito         | Cosa fa                                                                                                                                               |
| ------------ | -------------- | ------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `target`     | lista di testi | `["village"]`       | I tipi da provare in ordine: `village`, `base` o `player`. Un nome che non è nessuno di questi viene scartato, e una lista vuota equivale a `village` |
| `base`       | oggetto        | tutti i predefiniti | Le regole per le incursioni `base` e `player`, sotto. Letto solo quando `target` ne nomina una                                                        |

### Chiavi della base

*incursioni*

| Impostazione      | Tipo                     | Predefinito | Cosa fa                                                                                                                                                                               |
| ----------------- | ------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `claims`          | testo                    | `any`       | Quali basi si possono incursionare: `any`, `unclaimed` o `claimed`                                                                                                                    |
| `minScore`        | numero, 0 o più          | `40`        | Una base con punteggio più basso non è incursionabile, e un target `base` non dà nulla                                                                                                |
| `fullScore`       | numero, 0 o più          | `0`         | Il punteggio a cui si usa l'intera lista di ondate. Un punteggio più basso riduce in proporzione il numero di predoni, fino ad almeno uno. `0` disattiva la scala                     |
| `radius`          | intero, da 16 a 128      | `48`        | La portata della base in blocchi. Un cluster grande può renderla più ampia                                                                                                            |
| `weights`         | oggetto                  | sotto       | I punti che ogni segnale dà al punteggio                                                                                                                                              |
| `weights.bed`     | numero, 0 o più          | `20`        | Un letto nel cluster                                                                                                                                                                  |
| `weights.spawn`   | numero, 0 o più          | `10`        | Un punto di spawn nel cluster. Un letto impostato come spawn dà entrambi                                                                                                              |
| `weights.chest`   | numero, 0 o più          | `3`         | Ogni contenitore aperto con nove slot o più, fino a 8 per colonna di chunk                                                                                                            |
| `weights.placed`  | numero, 0 o più          | `0.05`      | Ogni blocco piazzato da un giocatore, fino a 4000 per colonna di chunk                                                                                                                |
| `weights.minutes` | numero, 0 o più          | `0.5`       | Ogni minuto passato lì da un giocatore, fino a 60 per colonna di chunk. I giocatori in creativa o in spettatore non contano, vedi `creative`                                          |
| `weights.claim`   | numero, 0 o più          | `10`        | Ogni chunk che il proprietario ha reclamato con claim RDPL, fino a 100. Un peso di `0` disattiva questo segnale                                                                       |
| `decayDays`       | numero, 0 o più          | `0`         | Giorni in cui ciò che una colonna di chunk ha registrato svanisce fino a zero. `0` non svanisce mai                                                                                   |
| `cellFloor`       | numero                   | `1`         | Una colonna di chunk con questo punteggio o meno non entra mai in un cluster                                                                                                          |
| `cellCap`         | intero, 100 o più        | `20000`     | Quante colonne di chunk tiene il registro. Al limite vengono scartate le più vecchie e con punteggio più basso                                                                        |
| `creative`        | booleano                 | `false`     | `true`: il tempo passato dai giocatori in modalità creativa conta. `false`: non conta                                                                                                 |
| `chance`          | numero, da 0 a 1         | `1`         | La probabilità che un orologio di incursione dell'[ambiente](06-the-world.md#ambienti) avvii l'incursione quando è il momento. Un presagio o un comando la avviano sempre             |
| `rollEvery`       | intero, 20 o più         | `6000`      | Tick prima che un giocatore al cui tiro è andata male venga tirato di nuovo                                                                                                           |
| `cooldown`        | intero, 0 o più          | `0`         | Tick dopo la fine di un'incursione su un proprietario prima che se ne possa avviare un'altra. `0` vuol dire nessuno                                                                   |
| `onlineOnly`      | booleano                 | `true`      | `true`: un'incursione parte solo mentre il proprietario o un membro è online. `false`: può partire mentre nessuno della base è online                                                 |
| `share`           | booleano                 | `false`     | Con `false`, un giocatore può incursionare solo una base di cui è proprietario o membro. Con `true`, viene incursionata la base trovata vicino a lui, chiunque ne sia il proprietario |
| `loss`            | testo                    | `defenders` | `defenders` fa perdere l'incursione quando nessun difensore è in portata per `loseGrace`. `none` non la fa mai perdere, quindi finisce solo con la vittoria o con `timeout`           |
| `loseGrace`       | intero, 20 o più         | `600`       | Tick senza un difensore in portata, dopo la prima ondata, prima che l'incursione sia persa                                                                                            |
| `rewardAll`       | booleano                 | `false`     | Con `true`, `points` e `loot` vanno a ogni giocatore in portata e non solo ai difensori. `false`: vanno solo ai difensori                                                             |
| `onLogoff`        | testo                    | `pause`     | Quando nessun difensore è online: `pause` tiene l'incursione per `logoffGrace`, `continue` la lascia correre, `end` la ferma subito. Una fine paga e non esegue nulla                 |
| `logoffGrace`     | intero, 20 o più         | `1200`      | Tick che un'incursione in pausa aspetta un difensore prima di fermarsi                                                                                                                |
| `follow`          | booleano                 | `true`      | `true`: per un'incursione `player`, il centro si sposta dietro il giocatore. `false`: il centro resta dov'era stato impostato                                                         |
| `hostileToAll`    | booleano                 | `true`      | `true`: i predoni attaccano anche i giocatori che non sono difensori, quando li vedono. `false`: attaccano solo i difensori                                                           |
| `insideSpawn`     | booleano                 | `false`     | `true`: aggiunge un ultimo tentativo di far comparire un'ondata al centro quando i due anelli non trovano posto. `false`: non viene fatto alcun ultimo tentativo                      |
| `breakClaimed`    | testo                    | `protect`   | `protect` lascia in piedi le porte in terreno reclamato. `allow` le fa abbattere dai predoni dove il claim è del proprietario dell'incursione, sempre con `mobGriefing` attivo        |
| `breakable`       | lista di nomi di blocchi | nessuno     | Blocchi che i predoni abbattono oltre alle porte di legno. Una botola aperta non viene abbattuta. Un nome che nulla registra viene scartato                                           |

---

## Carte

*modalità di gioco*

`<namespace>/cards/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Ogni file è una regola, e il suo id è `<namespace>:<file name>`. Una regola aspetta un attivatore, controlla il proprio `when` e mostra una carta al suo pubblico; può anche eseguire una funzione. Non serve nulla sul client: un giocatore senza la mod riceve una carta d'angolo come righe di chat e una carta centrale come titolo.

Ogni messaggio che questa mod dice da sé è una regola integrata, elencata più sotto. Un pack ne cambia una scrivendo un file con quell'id, `rdpl/cards/<name>.json`, che non richiede alcun attivatore: ciò che omette resta com'è oggi, e `{text}` sta per il messaggio che la mod avrebbe detto. Un pack che non ne scrive nessuna vede ogni messaggio come prima.

```json
{
  "trigger": "biome_enter",
  "biomes": ["minecraft:desert", "#minecraft:is_badlands"],
  "title": "The Dry Lands",
  "lines": ["Day {day}, {player}.", "Water is scarce from here on."],
  "style": "center",
  "image": "mypack:textures/gui/desert_card.png",
  "color": "3A2A10",
  "ticks": 120,
  "when": { "timeFrom": 0, "timeTo": 12000, "biomes": ["minecraft:desert"], "dayAtLeast": 3, "advancement": "minecraft:story/mine_stone", "gameMode": "survival", "team": "red", "objective": "kills", "scoreAtLeast": 5 },
  "repeat": "once_per_player"
}
```

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "icon": "minecraft:ender_eye",
  "cooldown": 30,
  "audience": "player",
  "runs": "mypack:card_shown"
}
```

Il secondo file, salvato come `rdpl/cards/gate_blocked.json`, trasforma la riga rossa della barra delle azioni che mostra un varco chiuso in una carta con un'icona e una seconda riga, e la mostra al massimo una volta ogni trenta secondi.

```json
{
  "trigger": "first_join",
  "title": "Ruby World",
  "lines": ["Welcome, {player}."],
  "style": "center",
  "background": false,
  "font": "mypack:runes"
}
```

Il terzo saluta un giocatore al primo accesso con una carta centrale senza pannello dietro, solo il testo e la sua ombra, disegnati nel font proprio del pack.

### Attivatori

*carte*

`<namespace>/cards/*.json`

```json
{
  "trigger": "login",
  "title": "Welcome back, {player}",
  "sound": "minecraft:entity.player.levelup",
  "runs": "mypack:login_news"
}
```

```json
{
  "trigger": "command",
  "title": "{player} found {item}",
  "lines": ["Worth {value} coins."]
}
```

`login` scatta a ogni accesso, `first_join` solo al primo. Il comando `/rdplserver card mypack:found Steve item=Ruby value=50` mostra la seconda carta, con `{item}` e `{value}` sostituiti dai valori delle coppie `key=value`.

| Attivatore           | Richiede                       | Scatta quando                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| -------------------- | ------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `command`            | nulla                          | Viene eseguito `/rdplserver card <rule> [players]`. Il comando salta `when`, `repeat` e `cooldown`, ed esegue comunque `runs`. Qualsiasi regola può essere mostrata così, qualunque sia il suo attivatore                                                                                                                                                                                                                                                                                                                     |
| `first_join`         | nulla                          | Un giocatore entra nel mondo per la prima volta                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `login`              | nulla                          | Un giocatore accede, ogni volta e non solo la prima. `runs` viene eseguito come per ogni altro attivatore                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `dimension_enter`    | `dimension`                    | Un giocatore arriva in quella dimensione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `biome_enter`        | `biomes`                       | Un giocatore entra in uno di quei biomi da un altro punto                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `structure_enter`    | `structures`                   | Un giocatore entra in una di quelle strutture dall'esterno                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `advancement`        | `advancement`                  | Un giocatore ottiene quel progresso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `time_of_day`        | `time`                         | L'orologio del giorno passa quel tick, da `0` a `23999` sulla stessa scala di `time.windows`, riportata alla `dayLength` della dimensione, mentre i giocatori sono nella dimensione. Una dimensione con `fixedTime` non lo attiva mai. Un orologio impostato da un comando o da un letto non conta                                                                                                                                                                                                                            |
| `day`                | nulla, oppure `day`            | Inizia un nuovo giorno nella dimensione; con `day`, solo quel giorno                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `craft`              | `item`                         | Un giocatore fabbrica quell'oggetto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `pickup`             | `item`                         | Un giocatore raccoglie quell'oggetto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `kill`               | `entity`                       | Un giocatore uccide quell'entità, oppure la `count`-esima di essa                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `raid_won`           | niente, oppure `raid`          | Un'incursione viene vinta, una volta per ogni giocatore nel raggio. Con `raid`, la fa scattare solo quell'incursione                                                                                                                                                                                                                                                                                                                                                                                                          |
| `raid_lost`          | niente, oppure `raid`          | Un'incursione viene persa, una volta per ogni giocatore nel raggio. Con `raid`, la fa scattare solo quell'incursione                                                                                                                                                                                                                                                                                                                                                                                                          |
| `respawn`            | nulla                          | Un giocatore rinasce dopo essere morto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `death`              | nulla                          | Un giocatore muore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `y_level`            | `below` o `above`              | Un giocatore scende sotto o sale sopra quell'altezza                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `play_time`          | `minutes`                      | Il tempo di un giocatore nel mondo raggiunge quel numero di minuti, contati da quando si chiude l'introduzione al mondo, o dall'accesso quando non gli viene mostrata alcuna introduzione                                                                                                                                                                                                                                                                                                                                     |
| `roll`               | nulla, oppure `roll`           | Un giocatore tira con `/rdplserver game` o con un oggetto con `rolls`. Con `roll`, solo quel lancio la fa scattare, e `atLeast` e `atMost` limitano il totale                                                                                                                                                                                                                                                                                                                                                                 |
| `order_done`         | nulla, oppure `order`          | Un ordine di lavoro viene completato, una volta per ogni giocatore che premia. Con `order`, la attiva solo un ordine con quella parola di `sign`                                                                                                                                                                                                                                                                                                                                                                              |
| `downed`             | nulla                          | Un membro di una squadra con `down` va a terra invece di morire                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `revived`            | nulla                          | Un compagno rianima un giocatore a terra. La carta va al giocatore rianimato                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environment_change` | nulla, oppure `environment`    | Un ambiente si attiva in una dimensione, con un comando o una stagione, oppure torna `default`: una volta per ogni giocatore lì, o una volta per l'`audience`. Con `environment`, solo quell'ambiente. Con `change` impostato su `leave`, si attiva invece quando un ambiente si disattiva, e `both` si attiva in entrambi i casi. Caricare un mondo salvato non la attiva mai                                                                                                                                                |
| `worn`               | `when.worn`                    | Non un momento ma un contatore: finché un giocatore indossa l'oggetto di `when.worn`, la carta gli viene mostrata di nuovo ogni `every` tick. Vedi sotto. Una regola senza `when.worn` viene saltata e il log lo dice                                                                                                                                                                                                                                                                                                         |
| `portway_activate`   | nulla                          | Un giocatore attiva un passaggio con il tasto destro. `portway` o `network` la limita a uno                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `portway_travel`     | nulla                          | Un viaggio ha superato tutti i controlli ed è sul punto di avvenire, prima che il giocatore si muova                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `portway_arrive`     | nulla                          | Un giocatore è arrivato tramite un passaggio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `portway_refused`    | nulla                          | Un passaggio o un oggetto da viaggio respinge un giocatore. `reason` dice perché                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `portway_paid`       | nulla                          | Un viaggio ha prelevato un prezzo diverso da zero                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `portway_forget`     | nulla                          | Una tappa esce dall'elenco di un giocatore, perché l'ha dimenticata, un comando l'ha tolta o il passaggio non c'era più                                                                                                                                                                                                                                                                                                                                                                                                       |
| `portway_bind`       | nulla                          | Un giocatore lega un oggetto da viaggio a un passaggio                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `score`              | `objective`                    | Il punteggio di un giocatore in quell'obiettivo raggiunge `score`                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `exposure_level`     | nulla, oppure `exposure`       | Il livello di un giocatore in un pericolo cambia, in salita o in discesa. Con `exposure`, solo quel pericolo; con `level`, solo un cambio che raggiunge quel livello. Il primo controllo dopo l'accesso non la attiva mai                                                                                                                                                                                                                                                                                                     |
| `round_start`        | nulla                          | Si apre un round, dopo il conto alla rovescia: una volta per ogni giocatore, oppure una volta per l'`audience`. Segue un reset come `/rdplserver round start`                                                                                                                                                                                                                                                                                                                                                                 |
| `cave_region_enter`  | `caveRegions`                  | Un giocatore entra in una di quelle regioni di caverna dall'esterno                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `consume`            | `item`                         | Un giocatore finisce di usare quell'oggetto, ad esempio mangiando, bevendo o terminando una pozione                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `smelt`              | `item`                         | Un giocatore prende quell'oggetto da una fornace                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `toss`               | `item`                         | Un giocatore lascia cadere quell'oggetto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `harvest`            | nulla, oppure `item`           | Un giocatore raccoglie una coltura matura con il clic destro, vedi Raccolta con clic destro. Con `item`, solo l'oggetto di quella coltura, ad esempio `minecraft:wheat`                                                                                                                                                                                                                                                                                                                                                       |
| `trade`              | nulla, oppure `item`           | Un giocatore completa uno scambio con un abitante. Con `item`, solo uno scambio che dà quell'oggetto                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `eat`                | nulla, oppure `item`           | Un giocatore finisce di mangiare un cibo. Con `item`, solo quel cibo                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `carry`              | nulla, oppure `item`           | Un giocatore raccoglie un blocco o un mob con le regole di trasporto, oppure lo posa. `change` indica quale: `enter` (il valore predefinito) per raccogliere, `leave` per posare, `both` per entrambi. Con `item`, solo un blocco di quell'oggetto; un mob trasportato non ne ha                                                                                                                                                                                                                                              |
| `player_hurt_entity` | nulla, oppure `entity`, `rank` | Un giocatore ferisce un'entità vivente, mostrato a quel giocatore. Con `entity`, solo quell'entità o quel tipo; con `rank`, solo un mob di quel rango. Si attiva per ogni attacco non bloccato dall'invulnerabilità, quindi usa `cooldown` o `repeat` per evitare che si ripeta                                                                                                                                                                                                                                               |
| `entity_hurt_player` | nulla, oppure `entity`, `rank` | Un'entità ferisce un giocatore, mostrato al giocatore ferito. `entity` e `rank` descrivono l'aggressore. Valgono le stesse regole sulle ripetizioni                                                                                                                                                                                                                                                                                                                                                                           |
| `raid_start`         | nulla, oppure `raid`           | Un raid inizia, una volta per ogni giocatore nel raggio. Con `raid`, solo quel raid lo attiva                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `raid_wave`          | nulla, oppure `raid`           | Un'ondata di un raid arriva, una volta per ogni giocatore nel raggio. Con `raid`, solo quel raid lo attiva                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `dialog_pick`        | nulla, oppure `dialog`         | Un giocatore sceglie una risposta in un dialogo, mostrato a quel giocatore. Con `dialog`, solo una scelta in quel dialogo lo attiva                                                                                                                                                                                                                                                                                                                                                                                           |
| `data_change`        | nulla, oppure `data`           | Un valore sincronizzato cambia, mostrato a ogni giocatore online che raggiunge: quel giocatore per il valore di un giocatore, i membri online di una squadra per il valore di una squadra, ogni giocatore online per quello del mondo. Con `data`, solo un cambiamento di quel valore lo attiva. Si attiva alla fine del tick in cui avviene il cambiamento, dopo il resto del lavoro di quel tick, quindi una regola il cui `sets` cambia il valore che osserva si attiva di nuovo al tick successivo, mai nello stesso tick |
| `portal_lit`         | nulla, oppure `portal`         | Un giocatore accende una cornice di portale per dimensioni con il suo accendino. `portal` limita l'effetto al blocco portale con quell'id. Un'accensione con un fluido non ha giocatore, quindi non mostra alcuna scheda                                                                                                                                                                                                                                                                                                      |
| `portal_travel`      | nulla, oppure `portal`         | Un giocatore sta per attraversare un blocco portale per dimensioni, prima che la dimensione cambi                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `gate_unlock`        | nulla, oppure `gate`           | Un cancello si apre per un giocatore, tramite una carta, un comando, un oggetto o uno script. `gate` lo limita a un solo cancello, per chiave o per nome file                                                                                                                                                                                                                                                                                                                                                                 |
| `gate_refused`       | nulla, oppure `gate`           | Un cancello respinge un giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `gate_spent`         | nulla, oppure `gate`           | Il tempo a disposizione di un giocatore in un cancello è esaurito, oppure prova a entrare dopo che lo è stato. Vedi `stayMinutes`                                                                                                                                                                                                                                                                                                                                                                                             |
| `hearts_change`      | nulla, `reward` o `loss`       | Un premio o una perdita di cuori viene concesso a un giocatore. `reward` corrisponde all'`id` della voce, `loss` è `true` per una perdita e `false` per un premio                                                                                                                                                                                                                                                                                                                                                             |
| `round_end`          | nulla                          | Un round termina, per qualsiasi motivo, dopo che le classifiche sono state stabilite: una volta per ogni giocatore online, oppure una volta per l'`audience`. `objective` limita l'evento al round di un file di punteggio. `{winner}` contiene il nome visualizzato della squadra o del giocatore da solo in testa all'obiettivo di quel file di punteggio, ed è vuoto quando il punteggio più alto è in parità (un pareggio `tiebreak` non lo riempie), quando nessuno ha segnato o quando il round è stato azzerato        |
| `team_joined`        | nulla, oppure `team`           | Un giocatore entra in una squadra del pack, tramite una scelta (incluso un sorteggio), una votazione o un comando. `team` lo limita a un id di squadra. `{team}` e `{teamName}` contengono la squadra in cui è entrato                                                                                                                                                                                                                                                                                                        |
| `team_left`          | nulla, oppure `team`           | Un giocatore lascia una squadra, passa a un'altra, oppure viene rilasciato da una squadra sorteggiata quando il sorteggio viene rifatto. `team` lo limita alla squadra lasciata. `{team}` e `{teamName}` contengono la squadra lasciata                                                                                                                                                                                                                                                                                       |
| `turn_start`         | nulla, `group` o `team`        | Un turno inizia, mostrato a ogni giocatore del gruppo a cui tocca. `group` lo limita a un gruppo (un id di squadra, un tag di mob o un id di entità mob), `team` ai giocatori di una squadra dello scoreboard                                                                                                                                                                                                                                                                                                                 |
| `board_won`          | nulla, oppure `game`           | Una partita di gioco da tavolo finisce con un vincitore, mostrata a ogni giocatore online che detiene la parte vincente. Con `game`, solo quel file di partita la attiva                                                                                                                                                                                                                                                                                                                                                      |
| `board_lost`         | nulla, oppure `game`           | Una partita di gioco da tavolo finisce con un vincitore, mostrata a ogni giocatore online che detiene la parte perdente. Con `game`, solo quel file di partita la attiva                                                                                                                                                                                                                                                                                                                                                      |
| `board_drawn`        | nulla, oppure `game`           | Una partita di gioco da tavolo finisce in pareggio, mostrata a ogni giocatore online che detiene una delle due parti. Con `game`, solo quel file di partita la attiva                                                                                                                                                                                                                                                                                                                                                         |
| `board_move`         | nulla, oppure `game`           | Una mossa viene giocata in una partita di gioco da tavolo, mostrata a ogni giocatore online che detiene la parte che ha mosso. Una mossa del computer non viene mostrata a nessuno. Con `game`, solo quel file di partita la attiva                                                                                                                                                                                                                                                                                           |
| `turn_end`           | nulla, `group` o `team`        | Un turno termina, sia che sia scaduto, sia che sia stato passato o abbia lasciato il gruppo vuoto, mostrato a ogni giocatore del gruppo a cui spettava. Filtra come `turn_start`                                                                                                                                                                                                                                                                                                                                              |
| `structure_respawn`  | nulla, oppure `structures`     | Una struttura che si rigenera viene ripristinata. Mostrato a ogni giocatore entro `radius` blocchi dalla sua origine, `32` per impostazione predefinita. Con `structures`, solo quelle strutture, per chiave                                                                                                                                                                                                                                                                                                                  |

I livelli dei pericoli vengono letti a ogni scansione, quindi una carta `exposure_level` si attiva entro lo `scanInterval` del pericolo dalla variazione.

Bioma, struttura, altezza, tempo di gioco e punteggio vengono controllati una volta al secondo per ogni giocatore e scattano al passaggio da fuori a dentro, mai al primo controllo dopo un accesso. Una regola `time_of_day` o `day` il cui pubblico non è `player` scatta una volta per la dimensione invece che una volta per ogni giocatore al suo interno.

Una carta che scatta mentre un giocatore ha ancora aperta l'introduzione al mondo aspetta e viene mostrata quando l'introduzione si chiude, qualunque sia il suo attivatore, compreso `command`. Viene scartata se il giocatore esce prima.

Una regola `worn` è un contatore dal vivo, per una barra di durabilità o una riga di stato. Ogni `every` tick controlla ogni giocatore e, per quello che indossa l'oggetto `when.worn`, mostra la scheda solo a quel giocatore, qualunque sia `audience`. Non si mostra mentre il giocatore ha aperta l'introduzione del mondo. Il resto di `when` e `dimension` deve comunque valere. `repeat` e `cooldown` non hanno senso per un contatore e il log avvisa quando sono impostati; `sets` e `runs` vengono eseguiti a ogni aggiornamento. Indossato significa in uno slot d'armatura, o in uno slot Curios quando Curios è installato. Il testo della scheda può usare `{worn}`, il nome dell'oggetto, `{percent}`, la durabilità rimasta da 0 a 100, `{left}`, gli usi rimasti, `{max}`, la durabilità piena, e `{bar}`, un indicatore di dieci caratteri `|` per ciò che resta e `.` per ciò che è usato. Un oggetto senza durabilità mostra 100 percento, 0 per `{left}` e `{max}`, e una barra piena. Con `style` `bar` la riga si sostituisce da sola sulla barra delle azioni.

```json
{
  "trigger": "worn",
  "when": { "worn": "minecraft:iron_helmet" },
  "every": 40,
  "style": "bar",
  "lines": ["{worn} {bar} {percent}%"]
}
```

### Impostazioni degli attivatori

*carte*

```json
{
  "trigger": "kill",
  "dimension": "minecraft:the_nether",
  "biomes": ["minecraft:desert"],
  "structures": ["minecraft:village_plains"],
  "radius": 32,
  "advancement": "minecraft:story/mine_stone",
  "item": "minecraft:diamond_sword",
  "entity": "minecraft:zombie",
  "count": 3,
  "rank": "brute",
  "raid": "mypack:siege",
  "below": 0,
  "above": 64,
  "time": 13000,
  "day": 5,
  "minutes": 30,
  "roll": "2d6",
  "order": "Mine",
  "exposure": "heat",
  "level": 2,
  "atLeast": 10,
  "atMost": 12,
  "objective": "kills",
  "score": 5,
  "every": 40,
  "requires": ["mypack"]
}
```

| Impostazione         | Tipo                                    | Predefinito           | Cosa fa                                                                                                                                                                                                                                                                                                        |
| -------------------- | --------------------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trigger`            | testo                                   | nessuno, obbligatorio | Uno degli attivatori sopra. Una regola integrata non ne ha                                                                                                                                                                                                                                                     |
| `dimension`          | testo                                   | nessuno               | Un id di dimensione come `minecraft:the_nether`; un id senza namespace viene letto come `minecraft:`. Per `dimension_enter` è quella in cui si entra; per ogni altro attivatore limita la regola ai giocatori in quella dimensione                                                                             |
| `biomes`             | elenco                                  | nessuno               | Id di biomi come `minecraft:desert`, oppure `#tag` per un tag di bioma come `#minecraft:is_ocean`                                                                                                                                                                                                              |
| `structures`         | elenco                                  | nessuno               | Id di strutture come `minecraft:village_plains`, oppure `#tag` per un tag di struttura come `#minecraft:village`, che contano mentre il giocatore è dentro un pezzo di una di esse; oppure il nome di una struttura che un pack piazza tramite `structures`, che conta entro `radius` da dove è stata piazzata |
| `radius`             | intero                                  | `32`                  | Quanto vicino conta come dentro una struttura propria di un pack                                                                                                                                                                                                                                               |
| `caveRegions`        | elenco                                  | nessuno               | Nomi di regioni di caverna come `mypack:glowdeep`, per `cave_region_enter`. Un nome senza namespace prende quello della regola                                                                                                                                                                                 |
| `advancement`        | testo                                   | nessuno               | L'id del progresso                                                                                                                                                                                                                                                                                             |
| `item`               | testo                                   | nessuno               | L'oggetto, scritto come altrove in un pack, ad esempio `minecraft:diamond_sword`                                                                                                                                                                                                                               |
| `entity`             | testo                                   | nessuno               | L'id dell'entità, ad esempio `minecraft:zombie`                                                                                                                                                                                                                                                                |
| `count`              | intero                                  | `1`                   | Per `kill`: quante uccisioni servono. Il conteggio riparte dopo che la regola è scattata                                                                                                                                                                                                                       |
| `killedBy`           | testo o elenco                          | nessuno               | Per `death`: l'uccisore deve essere uno di questi, scritto come `entities`. Una regola che lo nomina ma non dà niente di utilizzabile viene saltata e il log lo dice                                                                                                                                           |
| `includeVariants`    | booleano                                | `false`               | `true`: una variante di entità conta come l'entità vanilla o del mod su cui è basata, in `entity`, `entities` e `killedBy`. `false`: conta solo l'id esatto                                                                                                                                                    |
| `at`                 | testo                                   | `killer`              | Per `kill`: `killer` valuta `when` dove si trova il giocatore, `victim` dove è morto il mob                                                                                                                                                                                                                    |
| `damageType`         | testo o elenco                          | nessuno               | Per `kill`: conta solo un'uccisione da una di queste fonti di danno, ad esempio `arrow` o `fireworks`                                                                                                                                                                                                          |
| `rank`               | testo                                   | nessuno               | Per `kill`: conta solo un mob che ha tirato questo rango di mob. Un nome semplice riceve il namespace della scheda                                                                                                                                                                                             |
| `raid`               | testo                                   | nessuno               | Per `raid_won` e `raid_lost`: la chiave di registro dell'incursione. Vuoto significa qualsiasi incursione                                                                                                                                                                                                      |
| `below`, `above`     | intero                                  | nessuno               | Per `y_level`: l'altezza sotto o sopra cui andare                                                                                                                                                                                                                                                              |
| `change`             | testo                                   | `enter`               | Per `environment_change`: `enter` scatta quando un ambiente si attiva, `leave` quando se ne disattiva uno, `both` in entrambi i casi                                                                                                                                                                           |
| `time`               | intero                                  | `0`                   | Per `time_of_day`: il tick del giorno                                                                                                                                                                                                                                                                          |
| `day`                | intero                                  | nessuno               | Per `day`: l'unico giorno in cui scattare. Senza, ogni giorno                                                                                                                                                                                                                                                  |
| `minutes`            | intero                                  | nessuno               | Per `play_time`                                                                                                                                                                                                                                                                                                |
| `roll`               | testo                                   | nessuno               | Per `roll`: `coin`, una notazione come `2d6` (`d6` e `1d6` sono lo stesso) o il nome di un dado o di un mazzo di un pack. Senza, ogni lancio fa scattare la regola                                                                                                                                             |
| `order`              | testo                                   | nessuno               | Per `order_done`: la parola di `sign` dell'ordine. Senza, ogni ordine completato attiva la regola                                                                                                                                                                                                              |
| `drew`               | testo                                   | nessuno               | Per `roll`: il testo della carta che una pescata dal mazzo deve aver tirato, esattamente come la elenca il mazzo. Senza, scatta qualsiasi carta, e qualsiasi lancio che non è una pescata dal mazzo. Con, scatta solo la pescata di quella carta                                                               |
| `exposure`           | testo                                   | nessuno               | Per `exposure_level`: il nome del file del pericolo sotto `exposures`. Senza, ogni pericolo attiva la regola                                                                                                                                                                                                   |
| `reward`             | testo                                   | nessuno               | Per `hearts_change`: l'`id` della ricompensa o della perdita di cuori. Senza, ogni assegnazione attiva la regola                                                                                                                                                                                               |
| `level`              | intero                                  | nessuno               | Per `exposure_level`: si attiva solo quando il livello del giocatore diventa questo; `0` significa che non è più esposto. Senza, ogni cambio la attiva                                                                                                                                                         |
| `environment`        | testo                                   | nessuno               | Per `environment_change`: il nome dell'ambiente che si è attivato, come `night`, o `default`. Senza, ogni ambiente che si attiva attiva la regola                                                                                                                                                              |
| `atLeast`, `atMost`  | intero                                  | nessuno               | Per `roll`: il totale più basso e quello più alto che fanno scattare la regola. Una moneta vale 1 per testa e 0 per croce, un dado o un mazzo di un pack la posizione del risultato nel suo file, da 1                                                                                                         |
| `objective`, `score` | testo, intero                           | nessuno, `1`          | Per `score`: l'obiettivo e il valore da raggiungere                                                                                                                                                                                                                                                            |
| `scoreOf`            | testo                                   | `player`              | Per `score`: `team` legge la riga della squadra del giocatore invece della riga del giocatore stesso                                                                                                                                                                                                           |
| `every`              | intero, tick                            | `40`                  | Per `worn`: tick tra un aggiornamento e l'altro del contatore. Un valore che non è un multiplo di 20 viene arrotondato al successivo, e il log lo dice. Il minimo è `20`                                                                                                                                       |
| `portway`            | testo                                   | nessuno               | Per i trigger `portway_*`: l'id di blocco del passaggio, come `mypack:northgate`. Senza, vale qualsiasi passaggio                                                                                                                                                                                              |
| `portal`             | testo                                   | nessuno               | Per `portal_lit` e `portal_travel`: l'id del blocco portale, ad esempio `mypack:ember_portal`. Senza di esso, qualsiasi portale                                                                                                                                                                                |
| `gate`               | testo                                   | nessuno               | Per `gate_unlock`, `gate_refused` e `gate_spent`: la chiave del cancello, ad esempio `mypack:ember`, o il suo nome file. Senza di essa, qualsiasi cancello                                                                                                                                                     |
| `group`              | testo                                   | nessuno               | Per `turn_start` e `turn_end`: il gruppo di turno, un id di squadra, un tag di mob o un id di entità mob. Senza di esso, ogni gruppo attiva la regola                                                                                                                                                          |
| `network`            | testo                                   | nessuno               | Per i trigger `portway_*`: la rete del passaggio. Senza, vale qualsiasi rete                                                                                                                                                                                                                                   |
| `reason`             | testo                                   | nessuno               | Per `portway_refused`: `gate`, `dimension`, `cost`, `cooldown`, `nowhere`, `network`, `travel` o `item`. Per `portway_forget`: `gone`, `player` o `command`. Senza, vale qualsiasi motivo                                                                                                                      |
| `requires`           | elenco di id di mod o namespace di pack | nessuno               | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                                                                          |

### Quando

*carte*

`when` contiene condizioni che devono essere tutte vere nel momento in cui scatta l'attivatore.

```json
{ "when": { "season": ["winter", "spring"], "dimension": "minecraft:overworld", "worn": "mypack:miner_helmet", "data": { "name": "quest.stage", "atLeast": 2 } } }
```

| Impostazione                | Tipo             | Cosa controlla                                                                                                                                                                                                              |
| --------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomes`                    | elenco           | Il giocatore si trova in uno di questi biomi, scritti come per l'attivatore                                                                                                                                                 |
| `environments`              | elenco           | Uno di questi ambienti è attivo nella dimensione del giocatore, `default` compreso                                                                                                                                          |
| `season`                    | elenco           | La dimensione è in una di queste stagioni secondo l'orologio delle stagioni, anche se un ambiente è stato cambiato a mano. Il nome di una stagione è il primo nome di ambiente di una voce di `order` delle stagioni        |
| `dimension`                 | testo            | La dimensione di cui `season` legge la stagione, un id di dimensione come `minecraft:overworld`. Senza, vale la dimensione del giocatore                                                                                    |
| `dimensionIs`               | lista            | Il giocatore si trova in una di queste dimensioni, ciascuna un id di dimensione come `minecraft:the_nether`. `dimension` sceglie solo l'orologio della stagione, quindi questo è il controllo su dove si trova il giocatore |
| `structures`, `radius`      | elenco, intero   | Il giocatore si trova dentro una di queste strutture, scritte come per l'impostazione `structures` di una carta. `radius` (predefinito `32`) è quanto vicino conta come dentro la struttura propria di un pack              |
| `caveRegions`               | elenco           | Il giocatore si trova in una di queste regioni di caverna, ad esempio `mypack:glowdeep`. Un nome senza namespace prende quello del file                                                                                     |
| `gate`                      | elenco           | Ogni cancello nominato, per chiave o nome file, è aperto per il giocatore. Un cancello che non esiste conta come chiuso                                                                                                     |
| `tag`                       | elenco           | Il giocatore ha tutti questi tag dello scoreboard, impostati con `/tag`                                                                                                                                                     |
| `noTag`                     | elenco           | Il giocatore non ha nessuno di questi tag dello scoreboard                                                                                                                                                                  |
| `holds`                     | oggetto          | Il giocatore tiene l'oggetto in una delle due mani: `{ "item": "minecraft:diamond", "count": 2 }`. `item` si scrive come altrove in un pack, `count` vale `1` di default ed è quanti ne servono nella pila                  |
| `timeFrom`, `timeTo`        | intero           | L'orologio del giorno è dentro questa finestra, che può superare la mezzanotte, ad esempio da `13000` a `1000`                                                                                                              |
| `dayAtLeast`                | intero           | Il numero del giorno è almeno questo                                                                                                                                                                                        |
| `advancement`               | testo            | Il giocatore ha questo progresso                                                                                                                                                                                            |
| `portway`, `network`        | testo            | Il giocatore ha nel proprio elenco, o tra quelli globali, un passaggio di quell'id di blocco o di quella rete. Si può omettere l'uno o l'altro                                                                              |
| `via`                       | testo            | Solo per una regola `dimension_enter`: come il giocatore è arrivato, `portal`, `portway` o `command`. Un cambio di dimensione che nient'altro riconosce, come `/tp`, conta come `command`. Senza, conta qualsiasi modo      |
| `gameMode`                  | testo            | Il giocatore è in questa modalità di gioco: `survival`, `creative`, `adventure` o `spectator`                                                                                                                               |
| `notTeam`                   | testo o elenco   | Il giocatore non è in nessuna di queste squadre dello scoreboard                                                                                                                                                            |
| `anyTeam`                   | booleano         | `true`: il giocatore è in una squadra dello scoreboard                                                                                                                                                                      |
| `team`                      | testo            | Il giocatore è in questa squadra dello scoreboard                                                                                                                                                                           |
| `dietAtLeast`               | intero           | I pasti ricordati del giocatore contengono almeno altrettanti cibi diversi, oppure con `dietCount` `lifetime` ogni cibo che il giocatore ha mai mangiato (richiede un file di Varietà del cibo)                             |
| `dietCount`                 | testo            | `memory` (predefinito) o `lifetime`: cosa conta `dietAtLeast`                                                                                                                                                               |
| `scoreOf`                   | testo            | `player` (predefinito) o `team`: di chi è la riga dell'obiettivo che legge `scoreAtLeast`                                                                                                                                   |
| `objective`, `scoreAtLeast` | testo, intero    | Il punteggio del giocatore nell'obiettivo è almeno questo                                                                                                                                                                   |
| `worn`                      | testo            | Il giocatore indossa questo oggetto in uno slot d'armatura, o in uno slot Curios quando Curios è installato. Scritto come un oggetto altrove in un pacchetto, come `minecraft:iron_helmet`. Il trigger `worn` ne ha bisogno |
| `data`                      | oggetto o elenco | Ognuno di questi controlli di valore sincronizzato deve essere vero. Vedi [Dati sincronizzati](05-creatures-and-hazards.md#dati-sincronizzati)                                                                              |

### La carta

*carte*

`<namespace>/cards/*.json`

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "sound": "minecraft:block.note_block.chime"
}
```

Una carta riceve i membri di script accanto al suo `runs`, nello stesso oggetto: `scriptFile` o `script`, `args` e `include`. Uno script di carta che restituisce `"cancel"` ferma la carta, e la sua funzione non viene eseguita, perché sulla carta lo script viene prima della funzione. Anche il `when` della carta accetta un membro `script`. I membri di script sono descritti in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "runs": "mypack:gate_card",
  "scriptFile": "scripts/gate_card.js",
  "args": { "tier": 2 },
  "when": { "scriptFile": "scripts/gate_card_when.js" }
}
```

| Impostazione | Tipo     | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                                                                     |
| ------------ | -------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`      | testo    | nessuno          | La prima riga, disegnata più grande su una carta centrale                                                                                                                                                                                                                                                                                   |
| `lines`      | elenco   | nessuno          | Fino a sedici righe. Una regola ha bisogno di un titolo o di righe, a parte una integrata. `{player}`, `{dim}`, `{biome}` e `{day}` vengono compilati; `{text}` è il messaggio integrato e, su una riga a sé, dà tutte le sue righe                                                                                                         |
| `style`      | testo    | `corner`         | `corner` è la carta in basso a destra che mostra `saysCard`; `center` è una carta al centro dello schermo; `chat` sono righe di chat; `bar` è la barra delle azioni                                                                                                                                                                         |
| `icon`       | testo    | `saysIcon`       | Un oggetto disegnato su una carta d'angolo. Vuoto non ne disegna nessuno                                                                                                                                                                                                                                                                    |
| `color`      | testo    | `saysColor`      | Il colore di sfondo della carta in esadecimale                                                                                                                                                                                                                                                                                              |
| `image`      | testo    | `saysImage`      | Un PNG dagli asset client del pack, steso sulla carta come sfondo                                                                                                                                                                                                                                                                           |
| `background` | booleano | `saysBackground` | `true`: il pannello, il suo bordo e la striscia colorata vengono disegnati. `false` elimina il pannello, il suo bordo e la striscia colorata; il testo conserva la sua ombra e un `image` viene comunque disegnato                                                                                                                          |
| `font`       | testo    | `saysFont`       | Il font con cui viene disegnato il testo della carta, come `namespace:name`. Vuoto usa il font RDPL                                                                                                                                                                                                                                         |
| `ticks`      | intero   | `0`              | Per quanto resta la carta, dissolvenza compresa. `0` mantiene lo standard di 160                                                                                                                                                                                                                                                            |
| `sound`      | testo    | nessuno          | Identificatore di un suono, come `minecraft:entity.player.levelup`, riprodotto a ogni giocatore a cui viene mostrata la carta. Vuoto non riproduce nulla                                                                                                                                                                                    |
| `audience`   | testo    | `player`         | Chi la vede: `player`, `everyone`, `dimension` (tutti nella dimensione del giocatore) o `team` (la squadra dello scoreboard del giocatore)                                                                                                                                                                                                  |
| `repeat`     | testo    | `always`         | `always`, `once_per_player`, `once_per_world` o `once_per_session` (di nuovo dopo che il giocatore rientra)                                                                                                                                                                                                                                 |
| `cooldown`   | intero   | `0`              | Secondi prima che la regola scatti di nuovo per lo stesso giocatore                                                                                                                                                                                                                                                                         |
| `runs`       | testo    | nessuno          | Una funzione eseguita come il giocatore quando scatta la regola                                                                                                                                                                                                                                                                             |
| `sets`       | oggetto  | nessuno          | Valori sincronizzati da impostare per il giocatore a cui scatta la regola, come `name: value`. Vedi [Dati sincronizzati](05-creatures-and-hazards.md#dati-sincronizzati)                                                                                                                                                                    |
| `worldSets`  | oggetto  | nessuno          | Valori sincronizzati da impostare per l'intero mondo, nella stessa forma                                                                                                                                                                                                                                                                    |
| `teamSets`   | oggetto  | nessuno          | Valori sincronizzati da impostare per la squadra del giocatore per cui la regola si attiva, nella stessa forma                                                                                                                                                                                                                              |
| `points`     | oggetto  | nessuno          | `objective` e `amount` (predefinito `1`): ogni volta che la regola si attiva, al giocatore viene accreditato `amount` sull'obiettivo di quel file di punteggio, come accade per un'uccisione, quindi i totali di squadra, `endsAtScore` e un round concluso si applicano. Un obiettivo che nessun file di punteggio mantiene non paga nulla |
| `loot`       | testo    | nessuno          | Una tabella di bottino tirata per il giocatore a cui è mostrata la carta, ogni volta che si attiva. Vuota non tira nulla                                                                                                                                                                                                                    |
| `dialog`     | testo    | nessuno          | Per una regola `dialog_pick`, un id di dialogo: solo una scelta in quel dialogo la attiva                                                                                                                                                                                                                                                   |

Una carta d'angolo va in chat quando `saysCard` è `false`. Ciò che è stato mostrato a un giocatore viene conservato con il giocatore, così sopravvive alla morte e al passaggio tra dimensioni; `once_per_world` viene conservato con il mondo.

`sets` e `worldSets` vengono applicati quando la regola scatta, dopo che i suoi controlli passano e prima che la carta venga costruita, quindi il testo della carta stessa mostra già i nuovi valori. `title` e `lines` possono mostrare un valore sincronizzato con `{data:name|fallback}`, vedi [Dati sincronizzati](05-creatures-and-hazards.md#dati-sincronizzati).

Il font RDPL, `resourcedatapackloader:rdpl`, è quello predefinito per tutto il testo: carte, messaggi Says, note di benvenuto e di attesa, introduzione al mondo e i menu, la chat, l'HUD e i tooltip del gioco. I suoi tagli grassetto e corsivo sono `resourcedatapackloader:rdpl_bold` e `resourcedatapackloader:rdpl_italic`. La scrittura del tavolo degli incantesimi resta quella del gioco.

RDPL include questi font e caratteri. Il `font` di una carta, di una nota o di un'introduzione può indicare un font RDPL con il suo nome breve o con l'id completo:

| Nome                                                 | Cosa disegna                                                                                                                                                                                                                                    |
| ---------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl` (o `resourcedatapackloader:rdpl`)             | Il font RDPL, con il cirillico (da U+0400 a U+04FF) e l'alfabeto runico (da U+16A0 a U+16F8)                                                                                                                                                    |
| `rdpl_runic` (o `resourcedatapackloader:rdpl_runic`) | Un cifrario runico: le lettere da A a Z e da a a z vengono disegnate come rune, e ogni altro carattere viene disegnato nel font RDPL. Un tratto in grassetto viene disegnato in `rdpl_runic_bold` e un tratto in corsivo in `rdpl_runic_italic` |
| Rune, da U+16A0 a U+16F8                             | Scritte come i caratteri runici stessi (ᚠ ᚢ ᚦ ᚨ ᚱ ᚲ), in qualsiasi testo disegnato dal font RDPL, chat compresa; i tratti in grassetto e corsivo mantengono il proprio taglio                                                                   |

Il font di una carta è una definizione di font in `assets/<namespace>/font/<name>.json`, nello stesso formato dei font del gioco, e la carta viene dimensionata sulle larghezze di quel font. Un provider `bitmap` il cui `file` è `<namespace>:font/<name>.png` e i cui `chars` sono le sedici righe di `ascii.png` del gioco legge lo stesso PNG che la build 1.12.2 usa in `assets/<namespace>/textures/font/<name>.png`, così un solo pack disegna la stessa scrittura su tutte e tre le versioni. `minecraft:default` indica il font del gioco. Un font che nessun pack contiene ripiega sul font del gioco, con un avviso in `rdpl.log`.

Un pack cambia il font RDPL distribuendo il proprio `assets/resourcedatapackloader/font/rdpl.json`, oppure i PNG sotto `assets/resourcedatapackloader/textures/font/` da cui attinge; entrambi lo sostituiscono ovunque, testo del gioco compreso. Il testo del gioco usa il font RDPL perché la mod distribuisce `assets/minecraft/font/default.json` con il font RDPL per primo e i font del gioco dopo di esso per ogni altro carattere. Il `assets/minecraft/font/default.json` di un pack viene letto prima di quello della mod, quindi una copia di quello di vanilla restituisce al testo del gioco il suo font; il testo proprio di RDPL mantiene il font RDPL a meno che `saysFont` sia `minecraft:default`.

Titoli e righe delle carte, messaggi Says e note di benvenuto e di attesa accettano i segni in linea della tabella in Introduzione al mondo, Formattazione del testo: grassetto, corsivo, grassetto corsivo, barrato, codice, link e tratti runici. Un tratto in grassetto viene disegnato nel taglio `_bold` del font e uno in corsivo nel suo taglio `_italic`; per un font senza quel taglio il tratto prende lo stile grassetto o corsivo del gioco, e la carta viene dimensionata sui tratti come disegnati. I giocatori senza la mod ricevono gli stessi segni come formattazione della chat, e un tratto runico come le sue lettere semplici.

### Regole integrate

*carte*

| Id                       | Il messaggio                                                                           | Il testo viene da                                                                                                                    |
| ------------------------ | -------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `rdpl:gate_unlocked`     | Un varco si apre                                                                       | `unlockedMessage` in [Varchi](06-the-world.md#varchi)                                                                                |
| `rdpl:gate_blocked`      | Un varco chiuso respinge un giocatore, sulla barra delle azioni                        | `blockedMessage` in [Varchi](06-the-world.md#varchi)                                                                                 |
| `rdpl:gate_stay`         | Il tempo rimasto nella dimensione di un varco, sulla barra delle azioni                | `stayMessage` in [Varchi](06-the-world.md#varchi)                                                                                    |
| `rdpl:gate_expired`      | Il tempo di un varco è finito, o un giocatore viene respinto per questo                | `onExpire.message` in [Varchi](06-the-world.md#varchi)                                                                               |
| `rdpl:gate_loot_left`    | Il bottino marcato resta indietro quando un giocatore lascia la dimensione di un varco | `dropOnLeave.message` in [Varchi](06-the-world.md#varchi)                                                                            |
| `rdpl:portway_activated` | Un giocatore aggiunge un passaggio al proprio elenco, sulla barra delle azioni         | il file di lingua                                                                                                                    |
| `rdpl:portway_refused`   | Un passaggio respinge un giocatore, sulla barra delle azioni                           | il file di lingua                                                                                                                    |
| `rdpl:portway_forgot`    | Una tappa esce dall'elenco di un giocatore, sulla barra delle azioni                   | il file di lingua                                                                                                                    |
| `rdpl:team_joined`       | Un giocatore entra in un lato                                                          | il `displayName` del lato                                                                                                            |
| `rdpl:team_lead`         | Il capo di un lato passa a un giocatore                                                | `leadSays` in [Squadre](#squadre)                                                                                                    |
| `rdpl:team_picked`       | Un giocatore viene estratto per un lato                                                | il `displayName` del lato                                                                                                            |
| `rdpl:team_round_ended`  | Il round è finito, quindi un giocatore viene spostato in un lato                       | il `displayName` del lato                                                                                                            |
| `rdpl:downed`            | Un giocatore va a terra invece di morire                                               | `down.says` in [Squadre](#squadre)                                                                                                   |
| `rdpl:revived`           | Un compagno rianima un giocatore a terra                                               | `down.revivedSays` in [Squadre](#squadre)                                                                                            |
| `rdpl:lobby_joins`       | Un giocatore che accede a round in corso viene mandato nella lobby                     | `opens.joinsSays` in [La lobby](#la-lobby)                                                                                           |
| `rdpl:lobby_note`        | La riga della lobby a metà schermo                                                     | `opens.says`, `opens.leaderSays` in [La lobby](#la-lobby)                                                                            |
| `rdpl:scoring_results`   | La classifica alla fine di un round, a ogni giocatore                                  | `results.card`, `results.title`, `results.icon`, `results.image`, `results.background`, `results.seconds` in [Risultati](#risultati) |
| `rdpl:scoring_out`       | Un giocatore eliminato                                                                 | `ends.outSays` in [Come finisce un round](#come-finisce-un-round)                                                                    |
| `rdpl:reset_lead`        | Il capo reimposta il round                                                             | `reset.leadSays` in [Reimpostare un round](#reimpostare-un-round)                                                                    |
| `rdpl:reset_vote`        | Viene indetta una votazione di reset                                                   | `reset.voteSays`                                                                                                                     |
| `rdpl:reset_pass`        | La votazione passa                                                                     | `reset.passSays`                                                                                                                     |
| `rdpl:reset_fail`        | La votazione fallisce                                                                  | `reset.failSays`                                                                                                                     |
| `rdpl:anvil_waits`       | Il lavoro di un'incudine attende un progresso                                          | [Lavori all'incudine](04-crafting-loot-and-trade.md#lavori-allincudine)                                                              |
| `rdpl:threat`            | Cambia la fascia di minaccia di un giocatore                                           | `threatSays`                                                                                                                         |
| `rdpl:prospect`          | Ogni riga riportata da un ritrovamento di prospezione                                  | il ritrovamento                                                                                                                      |
| `rdpl:prospect_none`     | La prospezione non ha trovato nulla                                                    | il file di lingua                                                                                                                    |
| `rdpl:board_result`      | Una partita a un gioco da tavolo finisce                                               | il file di lingua                                                                                                                    |
| `rdpl:pregen_ended`      | La pregenerazione finisce o si ferma                                                   | `pregenFinishedSays`, `pregenStoppedSays` in [Pregenerazione](07-generating-the-world.md#pregenerazione)                             |
| `rdpl:pregen_running`    | La riga di avanzamento che un giocatore vede entrando durante la pregenerazione        | `pregenRunningSays`                                                                                                                  |

`welcomeSays` non è una regola e conserva il suo logo; una regola `first_join` o `dimension_enter` vi si aggiunge. I conti alla rovescia e i conteggi della barra delle azioni di un round restano come stabilito dalle loro impostazioni.

## Dialoghi

*modalità di gioco*

`<namespace>/dialogs/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Ogni file è un dialogo, e il suo id è `<namespace>:<file name>`. Una variante di entità apre un dialogo tramite la chiave `dialog`: un clic destro su quell'entità mostra allora il nodo `start` del dialogo, al posto di ciò che l'entità fa normalmente con un clic destro, come la schermata di scambio di un abitante.

```json
{
  "start": "hello",
  "title": "{npc}",
  "icon": "minecraft:emerald",
  "color": "3A2A10",
  "font": "mypack:runes",
  "nodes": {
    "hello": {
      "lines": ["Welcome, {player}.", "What brings you to {biome}?"],
      "replies": [
        { "text": "Who are you?", "goto": "who" },
        { "text": "I want work.", "runs": "mypack:give_work", "card": "mypack:work_card" },
        { "text": "Adventure only.", "when": { "gameMode": "adventure" } },
        { "text": "Goodbye." }
      ]
    },
    "who": { "title": "The Guide", "lines": ["I keep the road."], "replies": [{ "text": "Back.", "goto": "hello" }] }
  }
}
```

La prima risposta porta al nodo `who`, che ha un proprio `title` e una risposta per tornare indietro. La seconda esegue una funzione e mostra una carta. La terza resta nascosta se il giocatore non è in modalità avventura, e l'ultima non ha `goto`, quindi chiude la conversazione.

### Chiavi del dialogo

*dialoghi*

`opens` e `closes` accettano la forma a oggetto, con `runs` e i membri di script accanto. Una risposta riceve i membri di script direttamente, accanto al suo `runs`. Una risposta il cui script restituisce `"cancel"` rifiuta la scelta e ridisegna il nodo, e la sua funzione non viene eseguita. Anche il `when` di un avvio e il `when` di una risposta accettano un membro `script`. I membri di script sono descritti in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

```json
{
  "start": "hello",
  "opens": { "runs": "mypack:talk_opened", "scriptFile": "scripts/talk_opened.js" },
  "closes": { "scriptFile": "scripts/talk_closed.js", "args": { "npc": "smith" } }
}
```

Una risposta in un nodo può avere un proprio script allo stesso modo:

```json
{ "text": "I want work.", "runs": "mypack:give_work", "scriptFile": "scripts/work_pick.js", "args": { "pay": 5 } }
```

| Impostazione      | Tipo                                    | Predefinito            | Cosa fa                                                                                                                                                                                                                                                          |
| ----------------- | --------------------------------------- | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `start`           | testo                                   | nessuno, obbligatorio  | Il nome del nodo da cui parte una conversazione. Un dialogo il cui `start` non è uno dei suoi nodi viene scartato                                                                                                                                                |
| `nodes`           | oggetto JSON                            | nessuno, obbligatorio  | I nodi, ciascuno con il proprio nome. Fino a 64                                                                                                                                                                                                                  |
| `title`           | testo                                   | il nome della variante | La prima riga del pannello. `{npc}` è il nome dell'entità                                                                                                                                                                                                        |
| `icon`            | testo                                   | `saysIcon`             | Come su una carta, vedi [La carta](#la-carta)                                                                                                                                                                                                                    |
| `color`           | testo                                   | `saysColor`            | Come su una carta, vedi [La carta](#la-carta)                                                                                                                                                                                                                    |
| `image`           | testo                                   | `saysImage`            | Come su una carta, vedi [La carta](#la-carta)                                                                                                                                                                                                                    |
| `background`      | booleano                                | `saysBackground`       | `true`: come su una carta, vedi [La carta](#la-carta). `false`: non viene disegnato alcun pannello, bordo o striscia colorata                                                                                                                                    |
| `font`            | testo                                   | `saysFont`             | Come su una carta, vedi [La carta](#la-carta)                                                                                                                                                                                                                    |
| `titleColor`      | testo                                   | `FFFFFF`               | Il colore del titolo, in esadecimale                                                                                                                                                                                                                             |
| `textColor`       | testo                                   | `E8E8E8`               | Il colore delle righe di testo, in esadecimale                                                                                                                                                                                                                   |
| `replyColor`      | testo                                   | `FFFFFF`               | Il colore delle risposte, in esadecimale                                                                                                                                                                                                                         |
| `hoverColor`      | testo                                   | `FFFF55`               | Il colore della risposta sotto il puntatore, in esadecimale                                                                                                                                                                                                      |
| `hoverBackground` | testo                                   | `FFFFFF`               | Il colore della fascia dietro la risposta sotto il puntatore, in esadecimale. Viene disegnata traslucida                                                                                                                                                         |
| `history`         | booleano                                | `true`                 | `true` mostra i pulsanti `<` e `>` per tornare alle righe già mostrate in questo dialogo. `false` li toglie                                                                                                                                                      |
| `requires`        | elenco di id di mod o namespace di pack | nessuno                | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                            |
| `starts`          | elenco di oggetti                       | nessuno                | Ogni voce è `{ "node", "when" }`, con `when` come in [Quando](#quando). La prima voce il cui `when` vale, o che non ne ha uno, sceglie il nodo da cui si apre il dialogo. `node` deve nominare uno dei nodi. Se nessuna voce vale, il dialogo si apre da `start` |
| `closes`          | id di funzione                          | nessuno                | Eseguita come il giocatore quando il dialogo finisce, comunque finisca                                                                                                                                                                                           |

### Chiavi del nodo

*dialoghi*

| Impostazione | Tipo   | Predefinito           | Cosa fa                                                                                                                             |
| ------------ | ------ | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `title`      | testo  | il titolo del dialogo | Sostituisce il `title` del dialogo finché questo nodo è mostrato                                                                    |
| `lines`      | elenco | nessuno               | Fino a sedici righe. `{player}`, `{npc}`, `{dim}`, `{biome}` e `{day}` vengono compilati                                            |
| `replies`    | elenco | nessuno               | Fino a otto risposte, mostrate come elenco numerato. Un nodo senza risposte mostra solo le sue righe, e la conversazione finisce lì |

### Chiavi della risposta

*dialoghi*

| Impostazione | Tipo         | Predefinito           | Cosa fa                                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | ------------ | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `text`       | testo        | nessuno, obbligatorio | La risposta come la legge il giocatore. Una risposta senza `text` viene scartata                                                                                                                                                                                                                                                                                                   |
| `goto`       | testo        | nessuno               | Il nodo a cui passare, per nome. Una risposta il cui `goto` non nomina alcun nodo viene scartata                                                                                                                                                                                                                                                                                   |
| `card`       | testo        | nessuno               | L'id di una regola di [Carte](#carte), mostrata quando si sceglie la risposta. Il suo `when`, `repeat` e `cooldown` vengono saltati, e il suo `runs` viene eseguito comunque                                                                                                                                                                                                       |
| `runs`       | testo        | nessuno               | Una funzione eseguita come il giocatore quando si sceglie la risposta. È così che una risposta esegue comandi                                                                                                                                                                                                                                                                      |
| `takes`      | oggetto      | nessuno               | Un oggetto che la risposta prende, come `{ "item", "count" }`, con `count` che vale 1 di default. La risposta è nascosta a un giocatore che non ce l'ha. Alla scelta il giocatore viene ricontrollato, e se non ce l'ha il nodo viene ridisegnato, altrimenti l'oggetto viene preso. Un oggetto che non nomina niente di utilizzabile salta la risposta e scrive un errore nel log |
| `loot`       | testo        | nessuno               | Una tabella di loot estratta per il giocatore che ha scelto, dopo `runs` e `card` della scelta                                                                                                                                                                                                                                                                                     |
| `when`       | oggetto JSON | nessuno               | Le condizioni di [Quando](#quando). Una risposta che non le soddisfa resta nascosta                                                                                                                                                                                                                                                                                                |
| `close`      | booleano     | `true` senza `goto`   | `true`: chiude la conversazione dopo la scelta. Non fa nulla se `goto` è impostato. `false`: la conversazione resta aperta dopo la scelta                                                                                                                                                                                                                                          |
| `trade`      | booleano     | `false`               | `true`: dopo la scelta apre gli scambi dell'interlocutore e chiude il dialogo, quindi `goto` viene ignorato. Un interlocutore che non è un mercante o è già impegnato in uno scambio non apre nulla, e il dialogo si chiude comunque. `false`: non viene aperto alcuno scambio                                                                                                     |
| `sets`       | oggetto      | nessuno               | Valori sincronizzati da impostare per il giocatore che ha scelto, come `name: value`. Vedi [Dati sincronizzati](05-creatures-and-hazards.md#dati-sincronizzati)                                                                                                                                                                                                                    |
| `worldSets`  | oggetto      | nessuno               | Valori sincronizzati da impostare per l'intero mondo, nella stessa forma                                                                                                                                                                                                                                                                                                           |
| `teamSets`   | oggetto JSON | nessuno               | Valori sincronizzati da impostare per la squadra del giocatore per cui scatta la regola, nella stessa forma                                                                                                                                                                                                                                                                        |

Una scelta esegue prima `runs`, poi mostra `card`, quindi passa a `goto` o chiude la conversazione. Un dialogo non conserva uno stato proprio: non viene salvato, e una conversazione chiusa, o interrotta quando il giocatore si disconnette, non può essere ripresa. Un ramo che deve ricordare qualcosa imposta un punteggio o un tag nella sua funzione.

Una scelta imposta prima `sets` e `worldSets`, poi esegue `runs`. Il `title` di un dialogo, il `title` e le `lines` di un nodo, e il `text` di una risposta possono mostrare un valore sincronizzato con `{data:name|fallback}`, e `when` su una risposta può verificarne uno con `data`, vedi [Dati sincronizzati](05-creatures-and-hazards.md#dati-sincronizzati). Un nodo mostra i valori così come sono quando viene disegnato, quindi una risposta che ne imposta uno e passa a un altro nodo mostra lì il nuovo valore.

Un client con la mod mostra un dialogo come un pannello vicino al bordo inferiore dello schermo, con una riga per ogni risposta. Fai clic su una riga o premi il suo numero, da 1 a 8; Esc o il tasto dell'inventario chiude la conversazione. Un client vanilla riceve lo stesso testo come righe di chat, in cui ogni risposta è un `[n]` cliccabile che esegue `/rdplserver talk n`. Il server accetta una scelta solo finché l'entità è viva e a non più di 8 blocchi dal giocatore, e ignora un numero che il nodo attuale non ha; lo schermo si chiude da solo quando il giocatore si allontana di più di 8 blocchi. Uno `start` mancante, una risposta senza `text` e un `goto` sconosciuto vengono scritti nel log e scartano il dialogo o la risposta; una variante di entità il cui `dialog` nessun pack fornisce viene scritta nel log e resta senza dialogo. Un pannello alto ha una barra di scorrimento a destra e scorre anche con la rotellina del mouse sopra il pannello.

## Dadi e mazzi

*modalità di gioco*

`<namespace>/dice/*.json`

Il nome del file lo scegli tu, e più file si sommano. Un file indica dadi le cui facce hanno un peso, mazzi di carte che si pescano senza rimetterle nel mazzo, chi sente un tiro per impostazione predefinita e il testo dei risultati. I tiri veri e propri si fanno con [`/rdplserver game`](11-reference.md#partite) e con qualsiasi oggetto con [`rolls`](03-blocks-and-items-1.md#chiavi-del-file-degli-oggetti).

```json
{
  "audience": "all",
  "dice": {
    "fate": { "plus": 1, "blank": 2, "minus": 1 }
  },
  "decks": {
    "mobs": ["Creeper", "Zombie", "Skeleton", "Enderman"]
  },
  "says": {
    "coin": "{player} tosses the old coin: {result}",
    "pickplayer": "{player} picks a player: {result}",
    "pickteam": "{player} picks a team: {result}",
    "heads": "heads",
    "tails": "tails",
    "lastnone": "No rolls yet",
    "nobody": "There is nobody to pick from",
    "notallowed": "You are not allowed to run that part of /rdplserver game",
    "usage": "/rdplserver game <coin|die|dice|deck|teamroll|tiebreak>",
    "die": "{player} rolls {dice}: {result}",
    "packdie": "{player} rolls {die}: {result}",
    "dice": "{player} rolls {dice}: {rolls} = {result}",
    "advantage": "{player} rolls {dice} with advantage: {first} and {second}, keeps {result}",
    "disadvantage": "{player} rolls {dice} with disadvantage: {first} and {second}, keeps {result}",
    "pickmember": "{player} picks from {team}: {result}",
    "draw": "{player} draws from {deck}: {result} ({left} left)",
    "reshuffled": "{deck} was empty, so it is reshuffled: {player} draws {result} ({left} left)",
    "shuffle": "{player} shuffles {deck}: {left} cards",
    "left": "{deck} has {left} card(s) left",
    "empty": "{deck} is empty, so shuffle it first",
    "nodeck": "There is no deck called {deck}",
    "teamroll": "{member} rolls {dice}: {result}",
    "teamrollwin": "{result} wins the team roll with {score}",
    "tiebreak": "The tie in {objective} between {sides} goes to {result}",
    "notie": "{objective} has no tie at the top",
    "noobjective": "There is no objective called {objective}",
    "turn": "{group}'s turn: {seconds} seconds",
    "turnclock": "{group}'s turn: {seconds}",
    "turnwarn": "{group}: {seconds} seconds left",
    "turnout": "{group} ran out of time",
    "turnpass": "{group} passes the turn",
    "turngap": "Next turn in {seconds}",
    "notturn": "It is not your turn",
    "noturns": "No turns are running",
    "badsides": "A die has 2 to 1000 sides, not {sides}",
    "badroll": "'{roll}' is not a roll such as 2d6+1, with 1 to 100 dice of 2 to 1000 sides",
    "badaudience": "'{audience}' is not self, team, all, radius <blocks> or silent",
    "nodie": "There is no die called {name}",
    "noteam": "There is no team called {team}"
  }
}
```

I valori `runs` per carta di un mazzo accettano la forma a oggetto, così la funzione di una carta può avere membri di script accanto a `runs`. Viene eseguita prima la funzione, poi lo script. I membri di script sono descritti in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

```json
{
  "decks": {
    "fortune": {
      "cards": ["Gold", "Curse"],
      "runs": { "Curse": { "runs": "mypack:bad_luck", "scriptFile": "scripts/curse.js", "args": { "power": 2 } } }
    }
  }
}
```

| Chiave del mazzo | Tipo                     | Predefinito | Cosa fa                                                                                                                                                                 |
| ---------------- | ------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `runs`           | oggetto da testo a testo | vuoto       | Testo della carta verso la funzione che viene eseguita quando la carta viene pescata, dopo il loot. Il giocatore che pesca è quello come cui viene eseguita la funzione |
| `loot`           | oggetto da testo a testo | vuoto       | Testo della carta verso la tabella di loot estratta nell'inventario del giocatore che pesca quando la carta viene pescata, prima che la funzione venga eseguita         |

Una carta `roll` può far corrispondere una carta pescata con `drew`, e uno script può ascoltare ogni tiro con `dice_roll`.

| Chiave     | Tipo         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                     |
| ---------- | ------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `audience` | testo        | `all`       | Chi sente un tiro che non indica il proprio pubblico: `self`, `team`, `all`, `radius <blocks>` o `silent`. Vince il primo pack che lo imposta; uno successivo viene registrato nel log                                                                                                      |
| `dice`     | oggetto JSON | vuoto       | Nome del dado associato a un oggetto di faccia e peso. Una faccia di peso 2 esce il doppio delle volte di una di peso 1. I pesi sono numeri interi pari o superiori a 1                                                                                                                     |
| `decks`    | oggetto JSON | vuoto       | Nome del mazzo associato al suo elenco di carte, oppure a un oggetto `{ "cards": [...], "reshuffle": false }`. `reshuffle` è `true` se non impostato: una pescata da un mazzo vuoto rimescola ogni carta e pesca. Con `false` il mazzo resta vuoto finché non si esegue `game deck shuffle` |
| `says`     | oggetto JSON | vuoto       | Chiave del testo associata al testo, usato al posto del testo proprio della mod in ogni lingua. Le chiavi e i loro segnaposto sono qui sotto                                                                                                                                                |

Il nome di un dado o di un mazzo appartiene al primo pack che lo carica. Un altro pack che usa lo stesso nome, o il nome `coin`, viene escluso con un errore nel log. Un dado di un pack si tira con `game die <name>` e mostra la sua faccia; salvato come punteggio, vale la posizione della faccia nel file, a partire da 1.

Un mazzo è una pila che si consuma. `game deck draw <name>` prende una carta a caso tra quelle rimaste, e nulla torna nel mazzo finché il mazzo vuoto non si rimescola alla pescata successiva, oppure finché `game deck shuffle <name>` non rimette tutte le carte. La pila viene salvata con il mondo, quindi un riavvio non la rimescola.

Ogni tiro usa il generatore casuale del mondo e viene scritto nel log insieme a chi l'ha lanciato, a cosa ha lanciato e a cosa è uscito. `game last` mostra i più recenti. I risultati escono come normali righe di chat costruite sul server, quindi li legge anche un giocatore senza la mod. La notazione dei dadi si legge come numero di dadi, `d`, facce e un modificatore facoltativo: `3d8-2` sono tre dadi a otto facce sommati, meno 2, e `d20` è un solo dado a venti facce. Chat e log descrivono il tiro per esteso, come in «Boss tira 3 dadi a otto facce, meno 2: [2, 6, 7] = 13», e `{dice}` contiene questa dicitura.

Un oggetto può memorizzare ciò che tira, e una carta può rispondere a un lancio. L'oggetto qui sotto, quando viene usato, tira `2d6`, lo comunica al pubblico e scrive il totale come punteggio di chi lo impugna nell'obiettivo `dice_total`. La carta compare quando qualcuno tira `2d6` e ottiene 10 o più, ed esegue una funzione che può leggere quel punteggio.

```json
{
  "type": "basic",
  "rolls": "2d6",
  "rollStore": "dice_total",
  "cooldown": 20,
  "variants": { "dice_pair": { "maxSize": 16 } }
}
```

```json
{
  "trigger": "roll",
  "roll": "2d6",
  "atLeast": 10,
  "title": "Un tiro fortunato",
  "lines": ["{player} ha ottenuto un tiro alto."],
  "runs": "mypack:lucky_throw"
}
```

Sia `/rdplserver game` sia il lancio di un oggetto fanno scattare la carta, dopo che il punteggio è stato memorizzato. Un lancio dalla console o da un blocco comandi non ha un giocatore, quindi non fa scattare alcuna carta. Senza `rollStore` e `roll`, oggetto e carta si comportano come prima.

| Chiave del testo                                              | Segnaposto                                                            |
| ------------------------------------------------------------- | --------------------------------------------------------------------- |
| `coin`, `pickplayer`, `pickteam`                              | `{player}`, `{result}`                                                |
| `heads`, `tails`, `lastnone`, `nobody`, `notallowed`, `usage` | nessuno                                                               |
| `die`                                                         | `{player}`, `{dice}`, `{sides}`, `{result}`                           |
| `packdie`                                                     | `{player}`, `{die}`, `{result}`                                       |
| `dice`                                                        | `{player}`, `{dice}`, `{rolls}`, `{result}`                           |
| `advantage`, `disadvantage`                                   | `{player}`, `{dice}`, `{first}`, `{second}`, `{result}`               |
| `pickmember`                                                  | `{player}`, `{team}`, `{result}`                                      |
| `draw`, `reshuffled`                                          | `{player}`, `{deck}`, `{result}`, `{left}`                            |
| `shuffle`                                                     | `{player}`, `{deck}`, `{left}`                                        |
| `left`, `empty`, `nodeck`                                     | `{deck}`, e `{left}` per `left`                                       |
| `teamroll`                                                    | `{member}`, `{dice}`, `{result}`                                      |
| `teamrollwin`                                                 | `{result}`, `{score}`                                                 |
| `tiebreak`                                                    | `{objective}`, `{sides}`, `{result}`                                  |
| `notie`, `noobjective`                                        | `{objective}`                                                         |
| `turn`, `turnclock`, `turnwarn`                               | `{group}`, `{seconds}`                                                |
| `turnout`, `turnpass`                                         | `{group}`                                                             |
| `turngap`                                                     | `{seconds}`                                                           |
| `notturn`, `noturns`                                          | nessuno                                                               |
| `badsides`, `badroll`, `badaudience`, `nodie`, `noteam`       | `{sides}`, `{roll}`, `{audience}`, `{name}`, `{team}` rispettivamente |

Il testo della mod si trova nei suoi file di lingua come `rdpl.game.<key>`, quindi anche un resource pack può modificarlo, una lingua alla volta.

## Giochi da tavolo

*modalità di gioco*

`<namespace>/games/*.json`

Un file è un gioco da tavolo, e prende il nome dal file. Imposta la scacchiera, i due lati, i pezzi e come si muovono, la posizione iniziale e cosa paga un risultato. `game board start <game> <board>` prepara una scacchiera dove si trova chi lo esegue, oppure alla posizione indicata: le caselle sono posate un blocco più in basso, con le colonne che vanno verso est e le traverse verso sud, e ogni pezzo è un mob scelto dal pack, tenuto fermo, silenzioso e illeso, con il nome del proprio lato. Un pezzo catturato resta accanto alla scacchiera.

```json
{
  "name": "Chess",
  "board": { "files": 8, "ranks": 8, "light": "minecraft:quartz_block", "dark": "minecraft:coal_block" },
  "sides": [
    { "name": "White", "color": "white" },
    { "name": "Black", "color": "dark_gray" }
  ],
  "pieces": {
    "pawn": {
      "letter": "p", "value": 1, "mobs": ["minecraft:snow_golem", "minecraft:zombie"],
      "moves": [
        { "steps": [[0, 1]], "captures": "never", "firstRange": 2 },
        { "steps": [[-1, 1], [1, 1]], "captures": "only" }
      ],
      "enPassant": true, "promotes": ["queen", "rook", "bishop", "knight"]
    },
    "knight": {
      "letter": "n", "value": 3, "mobs": ["minecraft:horse", "minecraft:skeleton_horse"],
      "moves": [{ "steps": [[1, 2], [2, 1], [2, -1], [1, -2], [-1, -2], [-2, -1], [-2, 1], [-1, 2]] }]
    },
    "bishop": {
      "letter": "b", "value": 3, "mobs": ["minecraft:villager", "minecraft:witch"],
      "moves": [{ "steps": [[1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "rook": {
      "letter": "r", "value": 5, "mobs": ["minecraft:iron_golem", "minecraft:wither_skeleton"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1]], "slides": true }]
    },
    "queen": {
      "letter": "q", "value": 9, "mobs": ["minecraft:polar_bear", "minecraft:blaze"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "king": {
      "letter": "k", "value": 0, "royal": true, "castles": "rook", "mobs": ["minecraft:evoker", "minecraft:vindicator"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]] }]
    }
  },
  "setup": ["RNBQKBNR", "PPPPPPPP", "........", "........", "........", "........", "pppppppp", "rnbqkbnr"],
  "rules": { "quietDraw": 100, "repeatDraw": 3 },
  "clock": { "minutes": 10, "addSeconds": 2 },
  "ai": 2,
  "quiet": false,
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1 }
}
```

Le chiavi di `result` `wins`, `loses` e `draws` accettano la forma a oggetto, con `runs` e i membri di script accanto. Viene eseguita prima la funzione, poi lo script. I membri di script sono descritti in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

```json
{
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": { "runs": "mypack:chess_won", "scriptFile": "scripts/chess_won.js" } }
}
```

| Chiave               | Tipo         | Predefinito      | Cosa fa                                                                                                                                                                                                                                             |
| -------------------- | ------------ | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`               | testo        | il nome del file | Il nome mostrato in chat e nel risultato                                                                                                                                                                                                            |
| `board`              | oggetto JSON | 8 per 8          | `files` e `ranks`, da 2 a 16 ciascuno, e gli stati di blocco `light` e `dark` posati sotto le caselle. Se omesso, il terreno resta com'è                                                                                                            |
| `sides`              | elenco       | `White`, `Black` | Due oggetti con `name` e `color`, un colore della chat. Il primo lato muove per primo e si dispone dalle lettere maiuscole                                                                                                                          |
| `pieces`             | oggetto JSON | nessuno          | Nome del pezzo associato a un oggetto con le chiavi del pezzo qui sotto                                                                                                                                                                             |
| `setup`              | elenco       | nessuno          | Un testo per traversa, a partire dalla traversa 1. La lettera di un pezzo lo piazza, maiuscola per il primo lato e minuscola per il secondo, e `.` lascia la casella vuota                                                                          |
| `rules`              | oggetto JSON | nessuno          | `mustCapture`, `chainCaptures`, `quietDraw`, `repeatDraw` e `respectsClaims`, qui sotto                                                                                                                                                             |
| `clock`              | oggetto JSON | nessuno          | `minutes` per ogni lato e `addSeconds` aggiunti dopo ogni mossa. Un lato che esaurisce il tempo perde                                                                                                                                               |
| `ai`                 | numero       | `2`              | Il livello del computer, da 1 a 4, per un lato che nessuno controlla                                                                                                                                                                                |
| `result`             | oggetto JSON | nessuno          | L'`objective` pagato quando la partita finisce, con i punti `win`, `draw` e `loss`, 1, 0 e 0 se omessi                                                                                                                                              |
| `result.paysSelf`    | true o false | `true`           | `true`: un giocatore che tiene entrambi i lati viene pagato per entrambi. `false`: non si paga nulla quando un giocatore tiene entrambi i lati                                                                                                      |
| `result.paysClosed`  | true o false | `true`           | `true`: i punti vengono pagati mentre il punteggio è chiuso, come durante un'attesa nella lobby. `false`: non si paga nulla mentre il punteggio è chiuso. I punti non vengono mai pagati in un round già finito                                     |
| `result.paysMembers` | true o false | `false`          | `true`: i punti vanno a ogni membro online della squadra di chi tiene il lato, come dicono `individuals` e `teamTotals` dell'obiettivo. `false`: viene pagata la riga di chi tiene il lato                                                          |
| `result.draws`       | testo        | nessuno          | Una funzione eseguita come ogni giocatore online che tiene uno dei due lati, quando una partita finisce in pareggio. Stessa regola per un giocatore che tiene entrambi i lati                                                                       |
| `result.loot`        | testo        | nessuno          | Una tabella di loot estratta per ogni giocatore online che detiene il lato vincente, con gli stack che vanno nell'inventario del giocatore. In caso di pareggio non viene estratto nulla                                                            |
| `seat`               | oggetto      | nessuno          | Una condizione `when`, come in una carta, che un giocatore deve soddisfare per prendere un posto libero. Un giocatore che non la soddisfa viene respinto con una riga in chat e non prende il posto. Un posto già occupato non viene ricontrollato  |
| `quiet`              | true o false | `false`          | `true`: lascia fuori dalla chat le righe di mossa, scelta e scacco. I rifiuti e il risultato vengono comunque inviati, e ogni mossa viene comunque scritta in `logs/rdpl.log`. `false`: le righe di mossa, scelta e scacco vanno in chat anche loro |

| Chiave del pezzo | Tipo         | Cosa fa                                                                                                                                                                                                                                                                                                                                                               |
| ---------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `letter`         | testo        | La lettera usata in `setup` e in `game board show`                                                                                                                                                                                                                                                                                                                    |
| `value`          | numero       | Il suo valore per il computer                                                                                                                                                                                                                                                                                                                                         |
| `mobs`           | elenco       | Il mob per ogni lato, primo lato per primo. `mob` ne indica uno per entrambi                                                                                                                                                                                                                                                                                          |
| `moves`          | elenco       | Passi come oggetti: `steps`, un elenco di scostamenti `[file, rank]` visti dall'estremità del lato stesso; `slides`, per proseguire finché non si è bloccati; `captures`, `both` (il predefinito), `never`, `only` o `hop`, che salta un pezzo dell'altro lato sulla casella vuota dietro di esso e lo prende; e `firstRange`, quanti passi può fare alla prima mossa |
| `royal`          | true o false | `true`: il lato perde quando questo pezzo è in scacco matto, e nessuna mossa può lasciarlo sotto attacco. Senza pezzo reale, un lato rimasto senza mosse perde. `false`: lo scacco matto non chiude la partita per questo pezzo                                                                                                                                       |
| `enPassant`      | true o false | `true`: può prendere un pezzo che ha appena superato due caselle. `false`: non può prendere en passant                                                                                                                                                                                                                                                                |
| `castles`        | testo        | Un pezzo partner: questo pezzo si sposta di due caselle verso un partner non mosso, che gli salta sopra                                                                                                                                                                                                                                                               |
| `promotes`       | elenco       | Cosa può diventare sull'ultima traversa. Si usa il primo a meno che la mossa ne indichi un altro                                                                                                                                                                                                                                                                      |

| Regola           | Cosa fa                                                                                                                                                                                                                                                                                                                            |
| ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mustCapture`    | Un lato che può prendere deve prendere                                                                                                                                                                                                                                                                                             |
| `chainCaptures`  | Dopo un salto che prende, lo stesso pezzo continua a prendere finché può                                                                                                                                                                                                                                                           |
| `quietDraw`      | Quante mosse di fila, di entrambi i lati, possono passare senza una presa o una mossa di un pezzo che può promuovere prima che la partita sia patta. 0 non è mai patta                                                                                                                                                             |
| `repeatDraw`     | La partita è patta quando la stessa posizione, con lo stesso lato al tratto, si presenta tante volte; 3 è la triplice ripetizione degli scacchi. Contano solo le posizioni dall'ultima presa o mossa di un pezzo che può promuovere. 0 non è mai patta                                                                             |
| `respectsClaims` | `true`: un giocatore ha bisogno del permesso del claim sulla casella (il blocco della casella per un clic sulla casella o su un pezzo, la casella di partenza per `game board move`) per scegliere, muovere o prendere un posto; un giocatore respinto riceve una riga in chat. `false` (predefinito): i claim non vengono chiesti |
| `fakePlayers`    | `false`: un giocatore finto, come una macchina o un distributore, viene respinto a ogni clic e spostamento. `true` (il predefinito): gioca come chiunque altro                                                                                                                                                                     |
| `reach`          | Quanti blocchi dalla posizione di partenza della scacchiera un giocatore può trovarsi, nella dimensione della scacchiera, per cliccare un pezzo o una casella o usare `game board move`. 0 (il predefinito) non imposta alcun limite                                                                                               |

Un lato appartiene al primo giocatore che fa clic destro su uno dei suoi pezzi, oppure alla squadra dello scoreboard di quel giocatore se ne ha una, così qualsiasi membro può poi giocarlo. Un lato che nessuno controlla viene giocato dal computer una volta che l'altro lato ha mosso, oppure subito quando `game board ai` gli imposta un livello; il computer ragiona lontano dal thread del server, e la sua mossa viene eseguita su di esso. Fai clic destro su un pezzo per vedere dove può andare, poi fai clic destro su una casella o su un pezzo dell'altro lato per muoverlo lì. `game board move` fa lo stesso tramite i nomi delle caselle, come `e2 e4`, con il nome di un pezzo in fondo per una promozione. Quando una mossa promuove e `promotes` elenca più di un pezzo, il giocatore ne sceglie uno tra le opzioni cliccabili in chat; se entro 10 secondi non arriva nessuna scelta, o se il giocatore fa clic sulla scacchiera, si gioca il primo. Il computer sceglie quello che ritiene migliore. Un pezzo che cattura colpisce prima quello catturato, con un fendente, un lampo di dolore e un suono di colpo ma senza danni, e poi il pezzo catturato si sposta nella sua fila accanto alla scacchiera.

`game board resign` abbandona la partita. `game board draw` offre la patta, che l'altro lato accetta con lo stesso comando; il computer la rifiuta quando sta meglio. `game board takeback` chiede di annullare l'ultima mossa di chi lo esegue, e l'altro lato acconsente con lo stesso comando; contro il computer l'annullamento è immediato.

Una scacchiera viene conservata nei dati salvati del mondo come elenco delle sue mosse. Quando il mondo si carica o il pack si ricarica, la posizione viene rigiocata da quell'elenco, i pezzi vengono rimessi in modo che corrispondano, e ogni pezzo più vecchio della scacchiera viene rimosso.

Alla fine, `result` paga chi controlla ciascun lato nel suo obiettivo, come riga di giocatore o di squadra. Il risultato va ai giocatori vicini alla scacchiera e a chi controlla un lato, come carta `rdpl:board_result` quando un file di carte imposta quell'id e come riga di chat altrimenti. Il testo si trova nei file di lingua della mod come `rdpl.game.board.<key>`.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](07-generating-the-world.md) · [Successivo →](09-control-1.md)
