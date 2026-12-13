[Indice](../../HOWTO.md#italiano) · [← Precedente](10-other-mods.md)

# Riferimento

## Elenchi di valori

*riferimento*

Questi sono i nomi che il parser accetta ovunque le tabelle qui sopra dicono «uno dei materiali», e così via. Tutto ciò che non viene riconosciuto viene registrato nel log e sostituito con il valore predefinito.

### Nomi accettati

*elenchi di valori*

**Materiali dei blocchi.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`.

**Tipi di suono.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Colori della mappa.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Strati di rendering.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Se lasciato vuoto, il blocco ne sceglie uno adatto al proprio tipo.

**Rarità.** `common`, `uncommon`, `rare`, `epic`.

**Particelle delle torce.** `none`, `flame`, `colored`. `colored` usa `particleColor`.

**Classi di strumenti.** `pickaxe`, `axe`, `shovel`, `sword`.

**Slot dell'armatura.** `head` o `helmet`, `chest` o `chestplate`, `legs` o `leggings`, `feet` o `boots`.

**Tinte.** `biome`, `none`, oppure un colore esadecimale a sei cifre. I colori in qualsiasi punto di una definizione sono esadecimali, con o senza `#` iniziale.

**Selettori di oggetti.** Ovunque un elenco accetta nomi di oggetti (un file di disattivazione o di blocco, `inputs` di un file di ricette, un elenco di tooltip), `"@tab:<label>"` indica ogni oggetto della scheda creativa con quell'etichetta, come `"@tab:buildingBlocks"` o `"@tab:tools"`. L'etichetta distingue maiuscole e minuscole. Un'etichetta sconosciuta registra un solo errore che nomina il selettore e le etichette note, e non seleziona nulla.

**Comportamenti** per `behavesAs`. `till`, `path`, `bush`, `animals`.

**Tipi di pianta** per `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`.

**Strutture** per un modello di mondo e per gli elenchi propri del gruppo `structures`. `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges`, `endcities`, `caves`, `ravines`, e `reccomplex`, che disattiva tutto ciò che Recurrent Complex genera da sé, le sue strutture naturali e le sue decorazioni sostitutive, lasciando intatto ciò che nel mondo è già in piedi. Altri otto indicano ciò che il passaggio di popolamento piazza e non un generatore di strutture: `dungeons`, `waterlakes`, `lavalakes`, `netherlava`, `fire`, `glowstone`, `ice` e `animals`.

**Tipi di creatura** per spawn e frequenze dei biomi. `creature`, `monster`, `ambient`, `water_creature`.

**Ruoli** per i `roles` di un modello di mondo. `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains`, `water`. Ciascuno indica un bioma che ricopre quel ruolo una volta che il blocco ha rimosso quelli che l'avrebbero fatto.

**Tipi di minerale** per `oreTypes`. `COAL`, `IRON`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `SILVERFISH`, `CUSTOM`.

### Voci della lista dei biomi

*elenchi di valori*

Ogni voce di `biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` è un nome semplice o uno di questi oggetti.

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| Forma                    | Corrisponde a                                                                                        |
| ------------------------ | ---------------------------------------------------------------------------------------------------- |
| `"name"`                 | Un nome leggibile, un nome completo del registro, un percorso semplice o un tipo di dizionario `#`   |
| `{"regex": "<pattern>"}` | I biomi il cui nome completo nel registro, come `minecraft:ocean`, corrisponde per intero al pattern |
| `{"and": [<voci>]}`      | I biomi a cui corrispondono tutte le voci contenute                                                  |
| `{"or": [<voci>]}`       | I biomi a cui corrisponde almeno una voce contenuta                                                  |

### Impostazioni del mondo

*elenchi di valori*

Le chiavi `terrain` qui sotto, insieme in un blocco `settings` di un modello di mondo:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldName": "Ruby World",
    "worldSpawn": "0,72,0",
    "worldBorder": 4096,
    "worldTime": 6000,
    "weatherCeiling": ["0=128"],
    "cloudHeight": ["0=384"]
  }
}
```

| Impostazione     | Tipo                    | Predefinito | Cosa fa                                                                                                                                                                                                                                                                      |
| ---------------- | ----------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldName`      | stringa                 | vuoto       | Precompila la casella del nome della schermata di creazione del mondo, e la cartella del salvataggio ne deriva. Riempie la casella solo finché contiene ancora il valore predefinito del gioco e, a differenza di seed e modalità di gioco, non viene riapplicato in seguito |
| `worldSpawn`     | `x,z` o `x,y,z`         | vuoto       | Dove compare ogni nuovo mondo, applicato solo alla creazione. Senza una y si usa la superficie al livello del suolo del tipo di mondo                                                                                                                                        |
| `worldBorder`    | intero, blocchi         | `0`         | Il diametro del bordo assegnato a ogni nuovo mondo, il valore che accetta `/worldborder set`. `0` lascia stare il bordo                                                                                                                                                      |
| `worldTime`      | intero, tick            | `-1`        | L'ora del giorno a cui è bloccato l'Overworld, in tick, il valore che prende /time set, quindi 18000 è mezzanotte. L'orologio si ferma e non si muove mai, nei mondi nuovi come in quelli esistenti. `-1` lascia scorrere il tempo                                           |
| `weatherCeiling` | elenco di `dimension=y` | nessuno     | La y più alta raggiunta da pioggia e neve. Un numero da solo copre ogni dimensione                                                                                                                                                                                           |
| `cloudHeight`    | elenco di `dimension=y` | nessuno     | La y a cui vengono disegnate le nuvole. Un numero da solo copre ogni dimensione, e vuoto mantiene l'altezza propria del gioco                                                                                                                                                |

**`worldName`** (gruppo `terrain`) precompila la casella del nome della schermata di creazione del mondo; la cartella del salvataggio ne deriva come di consueto. Riempie la casella solo finché contiene ancora il valore predefinito del gioco, quindi un nome digitato dal giocatore non viene mai sovrascritto, e a differenza di seed e modalità di gioco non viene riapplicato in seguito: qualunque cosa ci sia nella casella alla creazione è il nome.

**`worldSpawn`** (gruppo `terrain`): `x,z` o `x,y,z`. Applicato solo alla creazione. Senza una y si usa la superficie al livello del suolo del tipo di mondo. Le voci non intere vengono segnalate e ignorate. Particolarmente rilevante nel superpiatto: la ricerca dello spawn di vanilla cerca erba al livello del mare, non la trova mai su una pila di strati e può vagare per centinaia di blocchi; `worldSpawn` la blocca.

**`worldBorder`** (gruppo `terrain`): diametro del bordo in blocchi, il valore che accetta `/worldborder set`. Applicato alla creazione; `0` (predefinito) lascia stare il bordo; si può comunque spostare con un comando in seguito. `worldBorderLimit` nella configurazione limita ciò che un pack può richiedere: un pack che chiede di più viene rifiutato e registrato nel log, non ridotto, così un pack non può dare a un server un bordo su cui l'operatore non era d'accordo.

**`worldTime`** (gruppo `terrain`): un valore in tick come lo accetta `/time set` (`18000` mezzanotte, `6000` mezzogiorno). Blocca l'orologio dell'Overworld; tutto ciò che legge l'ora del giorno (spawn dei mob, dormire) vede il valore bloccato. `-1` (predefinito) lascia scorrere il tempo. L'analogo per l'Overworld del `fixedTime` di una dimensione personalizzata, e indipendente da `doDaylightCycle`.

**`cloudHeight`** (gruppo `terrain`): la y a cui vengono disegnate le nuvole. Un numero da solo copre ogni dimensione; le righe `dimension=y` (`0=384`) lo sostituiscono per dimensione. È ciò che imposta un pack con edifici alti perché lo skyline stia sotto le nuvole e non attraverso di esse, e in un mondo rubic è una y assoluta, quindi un soffitto rialzato è il posto sopra cui mettere le nuvole. Se vuoto (predefinito) mantiene l'altezza propria del gioco, 128 nell'Overworld, spostata verso l'alto con `terrainOffset` in un mondo rubic.

**`weatherCeiling`** (gruppo `terrain`): la y più alta raggiunta da pioggia e neve. Un numero da solo copre ogni dimensione; le righe `dimension=y` (`0=128`) lo sostituiscono per dimensione. Sopra di essa la pioggia non cade, la neve non si deposita, i calderoni non si riempiono, i fulmini non colpiscono e nessuna precipitazione viene disegnata; sotto, il meteo è invariato. Se vuoto (predefinito) significa nessun tetto. Il ghiaccio dipende dalla temperatura e non dalle precipitazioni, quindi si forma comunque sopra quella linea.

### Fisica del mondo

*elenchi di valori*

**Fisica del mondo**: quattro chiavi `terrain`, ciascuna un moltiplicatore di vanilla (`1.0` = invariato), ciascuna con un valore da solo per tutte le dimensioni oppure con sostituzioni `dimension=value`:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGravity": ["0.17", "0=1.0"],
    "worldFallDamage": ["0.17"],
    "worldJumpStrength": ["1.0"],
    "worldTerminalVelocity": ["1.0"]
  }
}
```

| Impostazione            | Cosa modifica                                                                                                                             | Note                                                                                                                                                                     |
| ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldGravity`          | Accelerazione di caduta di giocatori, mob, oggetti lasciati cadere, blocchi in caduta, frecce, entità lanciate, TNT e sfere di esperienza | `0.17` è simile alla Luna; archi dei salti e gittate dei proiettili seguono automaticamente                                                                              |
| `worldFallDamage`       | Danno da caduta                                                                                                                           | Una dimensione a bassa gravità di solito vuole questo valore adeguato                                                                                                    |
| `worldJumpStrength`     | Velocità di salto                                                                                                                         | Scala la forza del salto allo stesso modo. Moltiplica la velocità del salto, quindi l'altezza cresce più in fretta del valore: 1.5 raddoppia circa l'altezza di un salto |
| `worldTerminalVelocity` | Velocità massima di caduta, come quota del limite di vanilla                                                                              | Il volo con le elitre non viene toccato                                                                                                                                  |

Con tutte e quattro vuote (predefinito) la fisica resta quella di vanilla. Nelle dimensioni di Galacticraft la chiave della gravità moltiplica la gravità propria di Galacticraft.

### Giunture del mondo

*elenchi di valori*

**Giunture del mondo**: impilano le dimensioni in verticale: uscire da un mondo attraverso il suo pavimento o il suo soffitto porta l'entità nella dimensione sotto o sopra, alle stesse x e z.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldBelow": ["0=-1"],
    "worldAbove": ["-1=0"],
    "worldSeamEntities": true,
    "worldSeamBedrock": false
  }
}
```

| Impostazione        | Valore                                                             | Predefinito | Cosa fa                                                                                                                             |
| ------------------- | ------------------------------------------------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `worldBelow`        | righe `dimension=target`, oppure un id da solo per ogni dimensione | nessuno     | Dimensione in cui si entra cadendo oltre il fondo del mondo                                                                         |
| `worldAbove`        | lo stesso                                                          | nessuno     | Dimensione in cui si entra salendo oltre la sommità generata, cioè il tetto del Nether e non il suo limite di costruzione           |
| `worldSeamEntities` | booleano                                                           | `true`      | `true`: attraversano anche oggetti, mob e altre entità. `false`: attraversano solo i giocatori                                      |
| `worldSeamBedrock`  | booleano                                                           | `false`     | `true`: mantiene la roccia di fondo al confine di una giuntura. `false`: il confine non ne genera, così il passaggio si può scavare |

Con entrambi gli elenchi vuoti (il valore predefinito) ogni mondo resta chiuso. Lo strato di blocchi più esterno di un mondo è la sua porta: entrare nello strato inferiore ti porta giù, entrare in quello superiore ti riporta su. Gli arrivi atterrano lontano da essa, tre strati all'interno viaggiando verso il basso e uno viaggiando verso l'alto, così nulla rimbalza subito indietro. Scendere taglia anche gli strati sopra l'arrivo fino alla porta, così la via d'ingresso resta visibile da sotto e funge da via del ritorno.

Rompi un blocco nello strato della porta e il mondo dall'altra parte si vede attraverso di esso: il cielo della dimensione sotto appare sotto il pavimento, e il cielo di quella sopra appare sopra il soffitto. Questo viene disegnato solo sul client, entro la distanza di rendering, e non cambia nulla del mondo stesso. La quantità di moto si conserva nell'attraversamento.

Gli attraversamenti di un giocatore vengono ricordati. Scendere segna il buco, e risalire vicino a esso ti fa atterrare dove ti aveva messo quel buco l'ultima volta, così un pozzo che usi spesso ti riporta sempre nello stesso punto noto invece che in un posto nuovo. Il primo ritorno calcola l'atterraggio: quel punto se ha terreno sotto, altrimenti il più vicino spazio in cui stare in piedi spostandosi verso l'esterno dalla giuntura un'altezza alla volta, e altrimenti una tasca scavata nel bordo proprio accanto al buco, dato che un pozzo scavato dritto verso il basso non ha ancora una sporgenza propria. Salire in un punto senza un tuo buco nelle vicinanze crea semplicemente un nuovo atterraggio lì. Arrivare dal basso senza nulla di calpestabile nei dintorni ripiega sulla superficie di quella colonna. Piedi e testa vengono liberati se il punto è dentro la roccia, rompendo correttamente quei blocchi in modo che rilascino i loro drop, contenitori compresi.

Le catene si impilano dando a ogni dimensione le proprie righe, e cavalieri e cavalcature attraversano separatamente.

I varchi si applicano ai giocatori. Un giocatore che non ha sbloccato la destinazione riceve il messaggio di rifiuto del varco e viene rimesso sull'ultimo terreno su cui stava, o su una sporgenza vicino alla giuntura; le giunture non piazzano blocchi, quindi un pozzo bloccato non si può sfruttare cadendoci dentro. Oggetti e mob non portano con sé alcun varco: con `worldSeamEntities` a `true` attraversano a prescindere da chi li ha persi, e se `false` cadono oltre un pavimento aperto e si perdono come in qualsiasi buco. `worldSeamBedrock` sigilla invece il pavimento, e un pack che mantiene la propria roccia di fondo fornisce lui stesso il passaggio, di solito con un [override delle proprietà](03-blocks-and-items-2.md#override-delle-proprietà) che dà a `minecraft:bedrock` una `hardness` positiva. I chunk generati prima della giuntura mantengono la roccia di fondo che hanno già.

**Mondi Rubic**: `rubicWorld`, `worldMinHeight`, `worldMaxHeight`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist` e `terrainOffset` sono anch'esse chiavi `terrain`: vedi [Mondi Rubic](06-the-world-2.md#mondi-rubic).

## Chiavi di tasti, HUD ed eventi client

*riferimento*

Le chiavi dei quattro file del pacchetto che girano sul client. Ogni sezione ha le sue regole in [File dei tasti](09-control-1.md#file-dei-tasti), [File HUD](09-control-1.md#file-hud), [Eventi client](09-control-1.md#eventi-client) e [File di visualizzazione JEI](10-other-mods.md#file-di-visualizzazione-jei).

### Chiavi dei tasti

```json
{ "key": "key.keyboard.g", "name": "Apri la bacheca della gilda", "category": "Il mio pacchetto", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Chiave     | Obbligatorio | Valore             | Predefinito | Cosa fa                                                                                |
| ---------- | ------------ | ------------------ | ----------- | -------------------------------------------------------------------------------------- |
| `requires` | no           | elenco di stringhe | nessuno     | Mod, namespace o opzioni `config:` che devono essere presenti                          |
| `key`      | sì           | nome del tasto     | nessuno     | Il tasto premuto, come `key.keyboard.g`                                                |
| `name`     | sì           | testo              | nessuno     | L'etichetta nella schermata dei comandi; una chiave di lingua viene tradotta           |
| `category` | no           | testo              | `RDPL`      | Il gruppo nella schermata dei comandi                                                  |
| `runs`     | no           | testo              | nessuno     | Avviato per il giocatore alla pressione                                                |
| `cooldown` | no           | tick interi        | `0`         | Il tempo minimo tra due pressioni                                                      |
| `command`  | no           | nome minuscolo     | nessuno     | Un comando del pacchetto per la stessa azione; richiede un `runs` che sia una funzione |

### Chiavi HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Dove  | Chiave                                | Valore                                                                                             | Predefinito          | Cosa fa                                                          |
| ----- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ---------------------------------------------------------------- |
| file  | `requires`                            | elenco di stringhe                                                                                 | nessuno              | Mod, namespace o opzioni `config:` che devono essere presenti    |
| file  | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Dove sta la riga                                                 |
| file  | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Sposta la riga dal suo ancoraggio, in pixel                      |
| file  | `show`                                | oggetto                                                                                            | sempre               | Quando la riga si mostra                                         |
| file  | `parts`                               | elenco                                                                                             | nessuno              | Le parti, disegnate da sinistra a destra                         |
| show  | `synced`                              | nome di valore sincronizzato                                                                       | nessuno              | Il valore sincronizzato che le chiavi sotto verificano           |
| show  | `is`, `isNot`                         | testo, numero o vero/falso                                                                         | nessuno              | Uguale a, o diverso da                                           |
| show  | `atLeast`, `atMost`, `above`, `below` | numero                                                                                             | nessuno              | Limiti numerici; `above` e `below` sono stretti                  |
| show  | `set`                                 | booleano                                                                                           | `true`               | `false` mostra solo mentre il valore non è impostato             |
| show  | `data`                                | una verifica o un elenco                                                                           | nessuno              | Verifiche come nei dati sincronizzati                            |
| show  | `stage`, `notStage`                   | nome di fase o elenco                                                                              | nessuno              | Mostrata con, o senza, queste fasi                               |
| show  | `holds`                               | id di oggetto, tag `#` o `*`                                                                       | nessuno              | Mostrata mentre una mano tiene un oggetto che corrisponde        |
| show  | `screen`                              | `none`, `any`, o un nome di classe di schermata                                                    | any                  | Quale schermata può essere aperta                                |
| parte | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`                                     | nessuno              | La parte da disegnare                                            |
| parte | `text`                                | testo con `{nome}`                                                                                 | vuoto                | Testo di una parte di testo                                      |
| parte | `texture`                             | `namespace:percorso`                                                                               | nessuno              | Immagine di un'icona, o di un rettangolo                         |
| parte | `item`                                | id di oggetto                                                                                      | nessuno              | Oggetto di una parte di oggetto                                  |
| parte | `value`, `max`                        | numero o `{nome}`                                                                                  | `0`, `100`           | Riempimento della barra, rispetto a `max`                        |
| parte | `color`                               | colore esadecimale                                                                                 | `#FFFFFF`            | Colore del riempimento della barra, del rettangolo o della linea |
| parte | `back`                                | colore esadecimale                                                                                 | `#000000`            | Sfondo di una barra                                              |
| parte | `from`, `to`                          | colori esadecimali per un gradiente                                                                | `#FFFFFF`, `#000000` | Inizio e fine del gradiente                                      |
| parte | `to`                                  | `[x, y]` per una linea                                                                             | nessuno              | Punto finale di una linea, relativo alla parte                   |
| parte | `direction`                           | `vertical` o `horizontal`                                                                          | `vertical`           | Verso del gradiente                                              |
| parte | `width`, `height`                     | pixel interi                                                                                       | per tipo             | Dimensione della parte                                           |
| parte | `x`, `y`, `alpha`                     | pixel interi; da 0 a 1                                                                             | `0`, `1`             | Spostamento e livello di trasparenza                             |

### Chiavi dell'evento client

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| Chiave       | Obbligatorio                | Valore                                                                                                                                                 | Predefinito | Cosa fa                                                             |
| ------------ | --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------- | ------------------------------------------------------------------- |
| `requires`   | no                          | elenco di stringhe                                                                                                                                     | nessuno     | Mod, namespace o opzioni `config:` che devono essere presenti       |
| `event`      | sì                          | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | nessuno     | Il tipo                                                             |
| `every`      | no                          | tick interi, almeno 1                                                                                                                                  | `20`        | Solo per `client_tick`                                              |
| `filter`     | no                          | `dimension`; anche `item` per `tooltip`, `block` e `item` per `block_highlight`                                                                        | tutti       | Quali eventi contano                                                |
| `when`       | no                          | oggetto                                                                                                                                                | nessuno     | Condizioni che il client può verificare; le altre rifiutano la voce |
| `show`       | no                          | elenco di id di file HUD                                                                                                                               | nessuno     | Elementi HUD da mostrare                                            |
| `hide`       | no                          | elenco di id di file HUD                                                                                                                               | nessuno     | Elementi HUD da nascondere                                          |
| `sound`      | no                          | id di evento sonoro                                                                                                                                    | nessuno     | Suono da riprodurre                                                 |
| `volume`     | no                          | numero                                                                                                                                                 | `1.0`       | Volume del suono                                                    |
| `pitch`      | no                          | numero                                                                                                                                                 | `1.0`       | Intonazione del suono                                               |
| `line`       | `debug_text` obbligatoria   | testo con `{nome}`                                                                                                                                     | nessuno     | Riga F3 aggiunta                                                    |
| `side`       | no                          | `left` o `right`                                                                                                                                       | `left`      | Colonna F3 per la riga                                              |
| `color`      | no                          | colore esadecimale                                                                                                                                     | `#000000`   | Colore della scatola per `block_highlight`                          |
| `alpha`      | no                          | da 0 a 1                                                                                                                                               | `0.4`       | Livello di trasparenza della scatola per `block_highlight`          |
| `script`     | no                          | testo                                                                                                                                                  | nessuno     | JavaScript inline, non con `scriptFile`                             |
| `scriptFile` | no                          | percorso sotto `scripts/`, che termina in `.js`                                                                                                        | nessuno     | File di script dello stesso namespace                               |
| `key`        | `key_press` obbligatoria    | id di tasto                                                                                                                                            | nessuno     | Tasto a cui la voce si mette in ascolto                             |
| `class`      | `client_event` obbligatoria | nome completo della classe di evento                                                                                                                   | nessuno     | Classe di evento da ascoltare                                       |
| `bus`        | no                          | `forge`, `terrain_gen`, `ore_gen`                                                                                                                      | `forge`     | Bus della classe, solo per `client_event`                           |
| `subclasses` | no                          | booleano                                                                                                                                               | `false`     | Esegue anche per le classi che estendono `class`                    |

Le chiavi di `when` che il client non riesce a leggere rifiutano la voce: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, e le chiavi di squadra, punteggio e dieta. Un `when` con un `script` viene rifiutato anche lui. `hud_draw` è una parte `script` di un file HUD, non un tipo qui, e `screen_close` viene rifiutato al caricamento. Script: [Eventi client](09-control-1.md#eventi-client).

### Chiavi di visualizzazione

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Chiave         | Obbligatorio | Valore                                                   | Predefinito | Cosa fa                                                                                                       |
| -------------- | ------------ | -------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------- |
| `requires`     | no           | elenco di stringhe                                       | nessuno     | Mod, namespace o opzioni `config:` che devono essere presenti                                                 |
| `info`         | no           | elenco di oggetti con `items` e `text`                   | nessuno     | Una pagina di descrizione in JEI per gli oggetti elencati; `text` è una chiave di lingua                      |
| `hide_recipes` | no           | selettore di ricette, più `types` come id JEI            | nessuno     | Nasconde le ricette di crafting scelte dal selettore, e ogni categoria in `types`                             |
| `add_items`    | no           | elenco di id di oggetto, `{nbt}` ammesso                 | nessuno     | Pile di oggetti aggiunte all'elenco degli oggetti di JEI; una che differisce solo per NBT richiede `subtypes` |
| `hide_items`   | no           | elenco di nomi di blocchi e oggetti, `#minerale` ammesso | nessuno     | Oggetti nascosti dall'elenco degli oggetti di JEI                                                             |
| `hide_fluids`  | no           | elenco di nomi di fluidi                                 | nessuno     | Fluidi nascosti dall'elenco degli ingredienti di JEI                                                          |
| `subtypes`     | no           | oggetto, id di oggetto con elenco di chiavi NBT          | nessuno     | Chiavi NBT che fanno contare come voci diverse le pile di un oggetto                                          |
| `catalysts`    | no           | elenco di oggetti con `category` e `items`               | nessuno     | Oggetti mostrati come catalizzatori di una categoria di JEI                                                   |
| `groups`       | no           | elenco di oggetti                                        | nessuno     | Non supportato da JEI: segnalato nel log e non mostrato                                                       |

## Elenco delle cartelle

*riferimento*

Ogni cartella, con il suo percorso completo e un link alla sezione che la descrive, si trova in [Dove vanno i file](01-getting-started.md#dove-vanno-i-file).

## Comandi

*riferimento*

### I tuoi comandi

*comandi*

`/rdpl` viene eseguito sulla tua macchina e non richiede permessi, perché tutto ciò che tocca è tuo. Un ricaricamento riesamina la cartella che possiedi, riapplica i tuoi [override delle proprietà](03-blocks-and-items-2.md#override-delle-proprietà) alla tua copia di blocchi e oggetti e aggiorna le tue risorse; non raggiunge alcun server, quindi la copia del server si ricarica invece con `/rdplserver reload`. In giocatore singolo i due coincidono in una sola macchina, quindi `/rdpl reload` ricarica anche loot table, avanzamenti e funzioni del server integrato, come il ricaricamento di vanilla. Funziona su qualsiasi server, che il server abbia la mod o no.

| Comando                                                                                       | Livello           | Cosa fa                                                                                                                                                                                                                                        |
| --------------------------------------------------------------------------------------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                  | nessuno           | Ogni pack caricato, la sua priorità e cosa contiene. Clicca su un pack per cercare un file al suo interno                                                                                                                                      |
| `/rdpl which <namespace:path>`                                                                | nessuno           | Quale pack fornisce un dato file, e quali pack oscura                                                                                                                                                                                          |
| `/rdpl reload`                                                                                | nessuno           | Riesamina la cartella, riapplica le tue sovrascritture delle proprietà e aggiorna le tue risorse. Non raggiunge nessun server, quindi la copia del server si ricarica con `/rdplserver reload`; le ricette richiedono un riavvio               |
| `/rdpl reload <group>`                                                                        | nessuno           | Ricarica un solo tipo: `textures`, `models`, `languages`, `sounds` o `shaders`                                                                                                                                                                 |
| `/rdpl unused`                                                                                | nessuno           | File dei tuoi pack che nessuno ha ancora richiesto, di solito un errore di battitura in un percorso                                                                                                                                            |
| `/rdpl config unused`                                                                         | nessuno           | File di opzioni in `rdploader/config` che nessun pack installato definisce più                                                                                                                                                                 |
| `/rdpl config prune`                                                                          | nessuno           | Elimina quei file                                                                                                                                                                                                                              |
| `/rdpl pixelmap <namespace:path>`                                                             | nessuno           | Cosa è risultata una [mappa di pixel](03-blocks-and-items-1.md#texture-scritte-come-mappe-di-pixel), carattere per carattere                                                                                                                   |
| `/rdpl biome list`                                                                            | nessuno           | Ogni bioma che può generarsi, e il suo id                                                                                                                                                                                                      |
| `/rdpl biome list all`                                                                        | nessuno           | Lo stesso, compresi i biomi che nulla può generare                                                                                                                                                                                             |
| `/rdpl biome here`                                                                            | nessuno           | Il bioma in cui ti trovi                                                                                                                                                                                                                       |
| `/rdpl dumpregistry`                                                                          | quello del server | Collegato. Scrive ogni id di blocco e oggetto, con meta e NBT predefinito, in `rdpl-registry.txt` nella cartella del server                                                                                                                    |
| `/rdpl biome find <name>`                                                                     | quello del server | Collegato. Passato a `/rdplserver biome find`, l'unica parte che conosce il seed                                                                                                                                                               |
| `/rdpl team`                                                                                  | nessuno           | Le squadre schierate da un pack, ciascuna con il proprio colore, quale è la tua e chi guida ciascuna                                                                                                                                           |
| `/rdpl team join [name]`                                                                      | nessuno           | Entra in una squadra. Vengono offerte solo quelle che un pack lascia aperte; una squadra di mob non è una in cui si possa entrare. Senza il nome vieni messo nella squadra con meno giocatori tra quelle che accettano giocatori con `balance` |
| `/rdpl team leave`                                                                            | nessuno           | Lascia la squadra in cui sei                                                                                                                                                                                                                   |
| `/rdpl team vote <player>`                                                                    | nessuno           | Vota per chi guida la tua squadra, dove il pack sceglie il proprio capo con un voto. Un pareggio lascia la squadra senza guida                                                                                                                 |
| `/rdpl team claim`                                                                            | nessuno           | Prendi la guida della tua squadra, dove il pack permette di rivendicarla e nessuno in squadra la detiene                                                                                                                                       |
| `/rdpl round start`                                                                           | nessuno           | Avvia il round, dove il pack lo tiene in una lobby (`opens.by`). Per il capo di una squadra, o un operatore                                                                                                                                    |
| `/rdpl round reset`                                                                           | nessuno           | Reimposta il round in corso, o indice una votazione per farlo, come consente il `reset` del pack. Per il capo di una squadra, un giocatore di una squadra che il pack autorizza a indire una votazione, o un operatore                         |
| `/rdpl round vote yes`, `no`                                                                  | nessuno           | Vota in una votazione in corso per reimpostare il round. Per un giocatore in una squadra                                                                                                                                                       |
| `/rdpl team members [side]`                                                                   | nessuno           | Collegato. I giocatori di ogni lato, o di quello indicato                                                                                                                                                                                      |
| `/rdpl team join <side> <player>`                                                             | quello del server | Collegato. Mette subito un giocatore su un lato, attivando `team_join`. Per un operatore                                                                                                                                                       |
| `/rdpl round end`                                                                             | quello del server | Collegato. Conclude il round in corso con la normale fine, attivando `round_end`. Per un operatore                                                                                                                                             |
| `/rdpl round scores`                                                                          | nessuno           | Collegato. Il punteggio di ciascun lato in questo round                                                                                                                                                                                        |
| `/rdpl intro [player] [now]`                                                                  | nessuno           | Collegato. Fa rivedere l'introduzione al prossimo ingresso, o subito con `now`. Per un altro giocatore serve un operatore                                                                                                                      |
| `/rdpl oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `game` | quello del server | Collegato. Passato parola per parola a `/rdplserver`, che decide, quindi vedi la tabella qui sotto                                                                                                                                             |

**Quali sottocomandi del server sono collegati, e perché gli altri no.** Un sottocomando del server ottiene un passaggio diretto esattamente quando il client non ha un significato proprio per quel nome: `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` e `game` possono significare soltanto quelli del server, quindi `/rdpl` li passa. I sei che ha anche il client, `reload`, `list`, `which`, `unused`, `config` e `biome`, mantengono il loro significato riferito ai tuoi pack e al tuo client, e inoltrarli lo toglierebbe. `biome find` è comunque l'unica parte di un nome condiviso che spetta al server, dato che solo il server conosce il seed del mondo, quindi solo quella forma viene inoltrata mentre `biome list` e `biome here` restano con te. Questo risolve anche i permessi: decide il controllo operatore del server stesso, e un client non può né aggirarlo né ricevere una risposta inventata.

**`/rdpl` raggiunge anche il comando del server.** Tutto ciò che `/rdpl` non gestisce da sé, `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` e `game`, viene passato direttamente a `/rdplserver` e offerto nel completamento con Tab, così in giocatore singolo basta un solo comando da digitare. Viene passato parola per parola e il server decide come sempre, permessi compresi, quindi digitare il nome più corto non apre nulla. I sottocomandi che hanno entrambi, `reload`, `list`, `which`, `unused`, `biome` e `config`, restano a `/rdpl` e riguardano i pack del client. `biome find` è l'unica eccezione dentro un nome condiviso: solo il server conosce il seed del mondo, quindi quella forma viene inoltrata mentre `biome list` e `biome here` rispondono dal tuo client.

**Modifica quotidiana:** `/rdpl reload textures` è molto più veloce di F3+T in un grande modpack. F3+T funziona ancora e ricarica tutto. Usa un semplice `/rdpl reload` quando *aggiungi* o *elimini* un file, dato che cambia ciò che la cartella contiene.

### Comandi del server

*comandi*

Su un server dedicato, `/rdplserver` fa lo stesso per la copia della cartella del server. La colonna Livello è il livello di permesso necessario a chi invia: `3` è un operatore, `2` ammette anche i blocchi comandi, `0` è qualsiasi giocatore e `4` è sopra l'operatore e non raggiunge nessuno. Solo `intro`, `team`, `card`, `data` e le tre forme di `goto` sono aperte sotto l'operatore, e `goto` è quella che un pack può spostare.

#### Pack e file

*comandi del server*

| Comando                                                                       | Livello | Cosa fa                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver reload`                                                          | 3       | Riesamina la cartella del server e ricarica le cartelle della tabella qui sotto                                                                                                                                                                                                                                                                  |
| `/rdplserver list`                                                            | 3       | Ogni pack caricato dal server, la sua priorità e cosa contiene                                                                                                                                                                                                                                                                                   |
| `/rdplserver which <namespace:path>`                                          | 3       | Quale pack fornisce un dato file, e quali pack oscura                                                                                                                                                                                                                                                                                            |
| `/rdplserver unused`                                                          | 3       | File dei pack del server che nessuno ha richiesto                                                                                                                                                                                                                                                                                                |
| `/rdplserver config unused`                                                   | 3       | File di opzioni in `rdploader/config` che nessun pack installato definisce più                                                                                                                                                                                                                                                                   |
| `/rdplserver config prune`                                                    | 3       | Elimina quei file                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver dumpregistry`                                                    | 3       | Scrive ogni id di blocco e oggetto, con meta, varianti e NBT predefinito, in `rdpl-registry.txt` nella cartella del server, e risponde con il percorso e i totali                                                                                                                                                                                |
| `/rdplserver weight [player]`                                                 | 3       | Stampa il peso portato dal giocatore, il limite, il livello e la velocità di movimento, oppure segnala che i pesi degli oggetti sono disattivati                                                                                                                                                                                                 |
| `/rdplserver weight held`                                                     | 3       | Stampa il peso dell'oggetto nella mano principale: di ciascuno, dell'intera pila, e dell'oggetto da solo quando è un contenitore che conta il proprio contenuto                                                                                                                                                                                  |
| `/rdplserver locks [player]`                                                  | 3       | Stampa quali gruppi di [blocchi degli oggetti](04-crafting-loot-and-trade.md#blocchi-degli-oggetti) sono aperti per il giocatore e quante ricette gli precludono i [blocchi delle ricette](04-crafting-loot-and-trade.md#blocchi-delle-ricette) (le prime dieci per nome). Lo dice quando non è definito alcun blocco                            |
| `/rdplserver ender <player> list`                                             | 3       | Elenca gli slot del [deposito ender](03-blocks-and-items-1.md#contenitori) del giocatore, online o no                                                                                                                                                                                                                                            |
| `/rdplserver ender <player> give`                                             | 3       | Sposta la pila di oggetti nella mano principale nel deposito ender del giocatore, unendola prima alle pile uguali, e lo dice quando non c'è spazio                                                                                                                                                                                               |
| `/rdplserver ender <player> take <slot>`                                      | 3       | Sposta la pila in quello slot (contando da 1) nel tuo inventario; ciò che non ci sta resta nello slot                                                                                                                                                                                                                                            |
| `/rdplserver ender <player> clear [slot]`                                     | 3       | Svuota quello slot, o l'intero deposito senza uno slot                                                                                                                                                                                                                                                                                           |
| `/rdplserver scriptdata list world`                                           | 3       | Elenca le chiavi dei [dati di script](09-control-1.md#scripting) del mondo. Lo dice quando è vuoto                                                                                                                                                                                                                                               |
| `/rdplserver scriptdata list player <player>`                                 | 3       | Elenca le chiavi dei dati di script di quel giocatore online                                                                                                                                                                                                                                                                                     |
| `/rdplserver scriptdata list team <team>`                                     | 3       | Elenca le chiavi dei dati di script di quella squadra. La squadra deve essere una definita da un pack                                                                                                                                                                                                                                            |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3       | Stampa il valore di una chiave: testo, un numero o true o false. Rifiutato quando la chiave non è impostata                                                                                                                                                                                                                                      |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3       | Rimuove una chiave. Rifiutato quando la chiave non è impostata                                                                                                                                                                                                                                                                                   |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3       | Rimuove ogni chiave di quell'ambito                                                                                                                                                                                                                                                                                                              |
| `/rdplserver diet <player> [get]`                                             | 3       | Stampa quanti cibi diversi il giocatore ha nella memoria della dieta e quanti cibi ha mai mangiato. Rifiutato quando nessun pack definisce una [dieta](04-crafting-loot-and-trade.md#varietà-del-cibo)                                                                                                                                           |
| `/rdplserver diet <player> reset`                                             | 3       | Riporta i cibi mangiati dal giocatore allo stato iniziale, poi stampa i nuovi conteggi                                                                                                                                                                                                                                                           |
| `/rdplserver hearts <player> [get]`                                           | 3       | Stampa i cuori attuali del giocatore e la salute massima                                                                                                                                                                                                                                                                                         |
| `/rdplserver hearts <player> reset`                                           | 3       | Riporta i contatori dei cuori del giocatore ai cuori iniziali, come fa un reset di round: i contatori delle perdite restano, gli altri vengono azzerati. Poi stampa i nuovi cuori                                                                                                                                                                |
| `/rdplserver exposure <player> [get]`                                         | 3       | Stampa ogni [esposizione](05-creatures-and-hazards-2.md#esposizioni) con il livello attuale del giocatore e il suo livello più alto. Rifiutato quando nessun pack definisce un'esposizione                                                                                                                                                       |
| `/rdplserver exposure <player> reset`                                         | 3       | Azzera ogni livello di esposizione e i timer di danno del giocatore. Chi si trova ancora nella fonte riottiene il livello alla scansione successiva                                                                                                                                                                                              |
| `/rdplserver schedule list`                                                   | 3       | Elenca ogni [pianificazione](05-creatures-and-hazards-1.md#pianificazioni) con il suo id, la funzione che esegue e quando la eseguirà la prossima volta: tra quanti tick, poi ogni giorno per una pianificazione `at`, o mai più per una pianificazione una tantum già eseguita. L'id è l'`id` del file, o il nome del file quando non ne ha uno |
| `/rdplserver schedule run <id>`                                               | 3       | Esegue subito la funzione di quella pianificazione come server, qualunque cosa dicano le sue condizioni, e lascia il suo timer com'era                                                                                                                                                                                                           |

`/rdplserver reload` riesamina prima la cartella, poi ricarica le cartelle di questa tabella, e aggiunge, rimuove e riassegna il livello dei [comandi del pack](#comandi-del-pacchetto). Tutto il resto viene letto una sola volta all'avvio del server, quindi una modifica richiede un riavvio. Le cartelle delle ricette sono in quel secondo gruppo: `recipes`, `recipe_swaps`, `craft_rules` e `recipe_removals` vengono applicate mentre il gioco costruisce le sue ricette all'avvio, e un ricaricamento non lo ripete. `recipe_locks` è l'unica cartella di ricette che si ricarica.

| Cartelle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Si ricarica con `/rdplserver reload`                                                                                                                                                                               |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancements`, `loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Sì, il gioco ricarica le proprie copie                                                                                                                                                                             |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Sì, viene letto alla riscansione                                                                                                                                                                                   |
| `teams`, `scoring`, `dice`, `games`, `cards`, `dialogs`, `hearts`, `diets`, `scripts`, `syncdata`, `zones`, `hurt_rules`, `schedules`, `spawn_locks`, `spawn_swaps`, `item_locks`, `recipe_locks`, `weights`, `overrides`, `entity_overrides`, `brewing`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Sì, ciascuna viene caricata di nuovo dal ricaricamento                                                                                                                                                             |
| `loot_injections`, `loot_removals`, `block_drops`, `player_loot`, `soulbound`, `columns`, `veins`, `paired_doors`, `carries`, `harvests`, `flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Sì, ciascuna viene letta di nuovo dopo la riscansione                                                                                                                                                              |
| `blocks`, `items`, `fluids`, `fluid_rules`, `materials`, `tabs`, `sounds`, `potions`, `potion_types`, `enchantments`, `recipes`, `recipe_swaps`, `craft_rules`, `recipe_removals`, `furnace`, `fuels`, `functions`, `worldgen`, `worldtemplates`, `gates`, `exposures`, `caveregions`, `dimensions`, `celestial`, `portalframes`, `worldintro`, `structures`, `villages`, `structuremaps`, `citymaps`, `pathintersects`, `dungeons`, `dungeonthemes`, `blastplaster`, `gamerules`, `raids`, `biomes`, `entities`, `villagers`, `trades`, `tooltips`, `oredict`, `langgates`, `registry_remap`, `disabled`, `hardness`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `sleeping`, `leaf_decay`, `orders`, `ranks`, `commands`, `command_guards` | No, vengono lette all'avvio e richiedono un riavvio                                                                                                                                                                |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Sì, i generatori vengono eseguiti di nuovo. Una modifica ai file `items`, `blocks`, `recipes`, `furnace` o `oredict` che scrivono richiede un riavvio; vedi [Generatori](04-crafting-loot-and-trade.md#generatori) |

#### Mondo e generazione

*comandi del server*

| Comando                                   | Livello | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver oregen`                      | 3       | Totali progressivi della generazione di minerali bloccata, per mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver generators`                  | 3       | Totali progressivi dei generatori del mondo bloccati, per mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver biome`                       | 3       | Ogni bioma che può generarsi sul server                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver biome list [all]`            | 3       | Lo stesso con l'id di ciascun bioma, e `all` include quelli che nulla può generare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver biome here`                  | 3       | Il bioma in cui ti trovi, poi la regione di caverna (o `none`) e le strutture lì. La console non si trova da nessuna parte, quindi da lì chiede invece un giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver biome here <player>`         | 3       | Il bioma, la regione di caverna e le strutture di quel giocatore, che è la forma voluta dalla console e da uno script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver biome find <name>`           | 3       | Il luogo più vicino in cui si genera un bioma, senza generare chunk per cercarlo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver dimensions`                  | 3       | Ogni dimensione, comprese quelle aggiunte dai pack, ciascuna con una seconda riga con i suoi tratti (gravità, danno da caduta, gravità delle frecce, lunghezza del giorno, pioggia, neve), i suoi ambienti e quello in uso, la sua stagione e il suo giorno, e se il suo file sovrascrive una dimensione esistente o la dimensione è propria del pack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver vein <entry> [radius]`       | 3       | Dove una voce di worldgen di tipo `vein` ha i propri filoni disseminati entro quel numero di chunk (da 1 a 64, predefinito 8) da dove viene eseguito, i più vicini per primi, che quei chunk esistano già o no. `/rdpl vein` rimanda a questo comando                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3       | Senza `grow`, stampa l'albero in crescita a quella base o arboscello, o a un blocco qualsiasi piazzato da quell'albero: la sua regola o il suo arboscello, la forma scelta con la sua rotazione e il suo specchio, il passo raggiunto sul totale, altezza e larghezza della forma finale, fase, modalità, avanzamento verso il prossimo passo, età, l'ultimo motivo per cui non è cresciuto, quanti blocchi possiede e quanti ne ha persi, e quanti tronchi stanno staccati dal fusto (0 quando è integro). Un albero abbattuto dice quante foglie deve ancora rilasciare. Dice `no tree at x y z` quando non c'è nessun albero. `grow n` (1 di default, al massimo 64) fa n passi in una volta, prima le fasi dell'arboscello, senza test di probabilità, luce o condizioni; lo spazio viene comunque controllato. Su un arboscello abbinato con `trees` e senza ancora un albero, il primo `grow` lo avvia |

#### Comandi dei varchi

*comandi del server*

| Comando                                   | Livello | Cosa fa                               |
| ----------------------------------------- | ------- | ------------------------------------- |
| `/rdplserver gate list`                   | 3       | Ogni varco e se è aperto              |
| `/rdplserver gate check <player>`         | 3       | Quali varchi ha superato un giocatore |
| `/rdplserver gate grant <player> <gate>`  | 3       | Apre un varco per un giocatore        |
| `/rdplserver gate revoke <player> <gate>` | 3       | Lo richiude                           |

#### Comandi dei dati sincronizzati

*comandi del server*

`<target>` è `world`, oppure un giocatore: un nome, o un selettore che sceglie un giocatore. `<team>` è il nome di una squadra dello scoreboard. `<name>` è il nome del valore. Ogni comando risponde in chat, e un'impostazione che le regole rifiutano lo dice lì e nel log.

| Comando                                                  | Livello | Cosa fa                                                                                                                                                                                   |
| -------------------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`           | 2       | Imposta un valore dichiarato, del tipo con cui è stato dichiarato. Il testo può contenere spazi                                                                                           |
| `/rdplserver data set <target> <name> <type> <value>`    | 2       | Imposta un valore indicando il suo tipo, `text`, `number` o `bool`. Un nome senza file richiede il tipo, e uno con file richiede il proprio tipo. Un bool è `true`, `false`, `1` o `0`    |
| `/rdplserver data add <target> <name> <amount>`          | 2       | Aggiunge un numero a un valore numerico, partendo dal suo predefinito o da 0. Un valore che non è un numero viene rifiutato                                                               |
| `/rdplserver data remove <target> <name>`                | 2       | Rimuove il valore, così torna a vedersi il predefinito, o niente                                                                                                                          |
| `/rdplserver data get <target> <name>`                   | 2       | Dice cosa restituisce una lettura: per un giocatore il suo valore, poi quello della sua squadra, poi quello del mondo, poi il predefinito; per il mondo il suo valore, poi il predefinito |
| `/rdplserver data list [target]`                         | 2       | Elenca i valori impostati per un bersaglio, il mondo se omesso. I predefiniti non sono elencati                                                                                           |
| `/rdplserver data team <team> set <name> <value>`        | 2       | Imposta un valore dichiarato per una squadra, del tipo con cui è stato dichiarato. Una squadra che non esiste viene rifiutata                                                             |
| `/rdplserver data team <team> set <name> <type> <value>` | 2       | Imposta un valore di squadra indicandone il tipo, come per un giocatore                                                                                                                   |
| `/rdplserver data team <team> add <name> <amount>`       | 2       | Aggiunge un numero al valore numerico della squadra, partendo dal suo predefinito o da 0                                                                                                  |
| `/rdplserver data team <team> remove <name>`             | 2       | Rimuove il valore della squadra, così ai suoi membri tornano a vedersi il valore del mondo, il suo predefinito, o nulla. Funziona anche per una squadra che non esiste più                |
| `/rdplserver data team <team> get <name>`                | 2       | Dice il valore proprio della squadra, poi il predefinito                                                                                                                                  |
| `/rdplserver data team <team> list`                      | 2       | Elenca i valori impostati per una squadra. I predefiniti non vengono elencati                                                                                                             |

#### Comandi dei passaggi

*comandi del server*

| Comando                                                           | Livello | Cosa fa                                                                                                                                                                                                                                                             |
| ----------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <giocatore>`                            | 2       | Le tappe nell'elenco di un giocatore                                                                                                                                                                                                                                |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`      | 2       | Aggiunge alla lista indicata dal suo `scope` il passaggio in quella posizione: la lista globale per un passaggio globale, la lista di squadra del giocatore per uno `team`, altrimenti quella propria del giocatore. La dimensione è quella di chi invia, se omessa |
| `/rdplserver portway forget <giocatore> <x> <y> <z> [dimensione]` | 2       | Toglie una tappa dall'elenco di un giocatore                                                                                                                                                                                                                        |
| `/rdplserver portway forget <giocatore> all`                      | 2       | Svuota l'elenco di un giocatore                                                                                                                                                                                                                                     |
| `/rdplserver portway forget <giocatore> network <nome>`           | 2       | Toglie le tappe di una rete                                                                                                                                                                                                                                         |
| `/rdplserver portway global list`                                 | 2       | Le fermate che tutti i giocatori conoscono, i passaggi con `global` impostato                                                                                                                                                                                       |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`       | 2       | Rimuove una fermata dalla lista globale condivisa; `all` e `network <name>` funzionano al posto della posizione                                                                                                                                                     |
| `/rdplserver portway team <name> list`                            | 2       | Le fermate che una squadra condivide                                                                                                                                                                                                                                |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]`  | 2       | Rimuove una fermata dalla lista di una squadra; `all` e `network <name>` funzionano al posto della posizione                                                                                                                                                        |
| `/rdplserver portway send <giocatore> <x> <y> <z> [dimensione]`   | 2       | Manda un giocatore al passaggio in quella posizione, con ciò che porta con sé, suoni, particelle e la carta di arrivo, senza varco, prezzo né attesa                                                                                                                |
| `/rdplserver portway cooldown <giocatore> <secondi>`              | 2       | Imposta quanto deve aspettare un giocatore prima del viaggio successivo. `0` la cancella                                                                                                                                                                            |

#### Comandi di pregenerazione

*comandi del server*

| Comando                               | Livello | Cosa fa                                                                                                                                        |
| ------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3       | Genera ogni chunk entro quel numero di chunk dal punto in cui viene eseguito. Vedi [Pregenerazione](07-generating-the-world.md#pregenerazione) |
| `/rdplserver pregen <radius> relight` | 3       | Esegue solo il passaggio di illuminazione sul terreno già esistente                                                                            |
| `/rdplserver pregen status`           | 3       | A che punto è l'esecuzione                                                                                                                     |
| `/rdplserver pregen stop`             | 3       | La interrompe                                                                                                                                  |

#### Giocatori, squadre e round

*comandi del server*

| Comando                                                                                  | Livello | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------------------------------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player] [now]`                                                       | 0       | Fa rivedere l'introduzione al mondo al prossimo ingresso, oppure con `now` la fa partire subito, come fa la chiamata di script `rdpl.playIntro()`. Senza giocatore indicato vale per te, e qualsiasi giocatore può eseguirlo. Indicarne un altro richiede il livello 3. `now` non fa nulla per un giocatore su un client vanilla, per chi sta già leggendo l'introduzione, o per chi non ha una pagina                                                                                                                                                                                                                                          |
| `/rdplserver sneak [on\|off]`                                                            | 0       | Attiva o disattiva la crescita con accovacciamento per te dove l'ambiente ha `growth.sneak.toggle` (senza parola la inverte); altrove indica solo che l'effetto è disattivato. Qualsiasi giocatore può eseguirlo                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0       | Come le forme di `/rdpl team` descritte sopra, che vengono passate a questi comandi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver round start`                                                                | 0       | Come `/rdpl round start`, che viene passato a questo comando                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver round reset`, `round vote yes`, `round vote no`                             | 0       | Come le forme di `/rdpl round` descritte sopra, che vengono passate a questi comandi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver card <rule> [players]`                                                      | 2       | Mostra una [regola della carta](08-game-modes.md#carte) ai giocatori indicati, o a te stesso, tramite il suo id o il nome del file. `when`, `repeat` e `cooldown` vengono ignorati                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver card <rule> [players] key=value...`                                         | 2       | Come il comando sopra, e ogni `key=value` sostituisce `{key}` nel titolo e nelle righe della carta. Le parole dopo una coppia senza `=` appartengono al suo valore                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver talk <number>`                                                              | 0       | Sceglie una risposta per numero nel dialogo aperto. Le risposte cliccabili di un client vanilla lo eseguono. [Dialoghi](08-game-modes.md#dialoghi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2       | Apre un dialogo per i giocatori indicati, con l'entità indicata come interlocutore, tramite l'id del dialogo o il nome del file. L'interlocutore deve trovarsi nello stesso mondo e a non più di 8 blocchi. [Dialoghi](08-game-modes.md#dialoghi)                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver team members [side]`                                                        | 0       | I giocatori di ogni lato, o di quello indicato, nel colore del lato. Un lato senza nessuno lo dice. Uguale a `/rdpl team members`, a cui viene passato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver team join <side> <player>`                                                  | 3       | Mette subito quel giocatore sul lato, attraverso lo stesso ingresso che prende il `team join` del giocatore, così si attiva `team_join`. Entra subito anche mentre un round è in corso. Rifiutato per un lato sconosciuto o uno che un pack lascia chiuso                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver team set <player> [side]`                                                   | 3       | Sposta subito quel giocatore nel lato, tramite la stessa unione di `team join <side> <player>`, così scatta `team_leave` per il lato che lascia e `team_join` per il nuovo. Senza un lato il giocatore va nel lato più piccolo che bilancia. Rifiutato per un lato sconosciuto o per uno che un pacchetto lascia chiuso                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver team remove <player>`                                                       | 3       | Rimuove quel giocatore dal suo lato, così scatta `team_leave`. Lo segnala quando il giocatore non si trova in nessun lato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver round end`                                                                  | 3       | Termina il round in corso con la normale conclusione, così i punteggi vengono assegnati, i risultati vengono mostrati e scatta `round_end`. Rifiutato quando nessun round è in corso, o quando la lobby ne contiene uno                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver round scores`                                                               | 0       | Il punteggio di ogni lato in questo round, una riga per lato nel suo colore, con l'elenco di ogni obiettivo di punteggio del round. Uguale a `/rdpl round scores`, a cui viene passato                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver raid list`                                                                  | 3       | Ogni raid in corso in qualsiasi dimensione: il suo raid, il tipo di bersaglio, la dimensione, la posizione e l'ondata                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver raid stop [raid\|player]`                                                   | 3       | Ferma i raid in corso: senza nomi li ferma tutti, con un raid indicato quelli di quel raid, con un giocatore indicato i raid su quel giocatore o sulla sua base. Un raid fermato finisce senza vittoria né sconfitta                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver raid <raid> [giocatore o x y z]`                                            | 3       | Avvia l'[incursione](08-game-modes.md#incursioni) indicata su un giocatore, in una posizione o, senza nessuno dei due, su di te, senza villaggio. Viene rifiutato finché un'altra incursione è in corso entro `reach`                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver raid <raid> base [giocatore]`                                               | 3       | Avvia l'[incursione](08-game-modes.md#incursioni) indicata sulla base di un giocatore o, senza nessuno, sulla tua, come descritto in [Incursioni su basi e giocatori](08-game-modes.md#incursioni-su-basi-e-giocatori). Viene rifiutata quando nessuna base è idonea o quando un'incursione è già in corso sulla base di quel giocatore                                                                                                                                                                                                                                                                                                         |
| `/rdplserver raid <raid> player <giocatore>`                                             | 3       | Avvia l'[incursione](08-game-modes.md#incursioni) indicata su quel giocatore, ovunque si trovi. Viene rifiutata finché un'incursione è in corso su quel giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver environment [<dimension> <name>]`                                           | 2       | Porta una dimensione su uno dei suoi [ambienti](06-the-world-1.md#ambienti), o le ridà il suo aspetto con `default`. Da solo, elenca ogni dimensione che ha ambienti e quello che sta usando                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver season <dimension> [name]`                                                  | 2       | Mostra la [stagione](06-the-world-1.md#stagioni) attuale della dimensione con il suo giorno e il suo posto nell'anno. Con un nome sposta l'orologio della dimensione al primo giorno di quella stagione: una dimensione su `ownDay` cambia solo il proprio conteggio dei giorni, una su `worldTime` sposta il conteggio dei giorni dell'Overworld e quindi di ogni dimensione su quell'orologio, e una su `totalTime` viene rifiutata, perché quel tempo non può essere impostato. `/rdplserver environment` senza argomenti termina anche ogni riga con la stagione e il giorno della dimensione. Il cambio di ambiente segue entro un secondo |
| `/rdplserver portal list <player>`                                                       | 2       | Il portale che il giocatore ricorda per ogni dimensione, e i portali di ogni dimensione caricata che il giocatore ha acceso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2       | Fa dimenticare al giocatore il portale ricordato di quella dimensione, o di ogni dimensione senza argomento o con `all`, così il prossimo attraversamento ne trova o ne costruisce uno da zero. Il giocatore deve essere online                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver reset`                                                                      | 3       | Riporta la mappa come la lascia la fine di un round: tutti vengono trattenuti, le entità spazzate via, i punteggi azzerati, `resetRuns` eseguito, i giocatori portati a `resetSendsTo` e rilasciati, e si apre un round con il conteggio iniziale, come descrivono le impostazioni di reset in [Pregenerazione](07-generating-the-world.md#pregenerazione). Non viene passato da `/rdpl`                                                                                                                                                                                                                                                        |
| `/rdplserver ownership sweep [dimension]`                                                | 3       | Carica ogni chunk salvato, uno per tick, perché il rilascio o la rimozione dei blocchi delle squadre scomparse raggiunga anche i chunk che nessuno visita. Senza dimensione passa tutte le dimensioni, poi ricalcola quanti blocchi tiene ogni proprietario e dimentica i proprietari scomparsi che non ne tengono nessuno; con una dimensione passa solo quella e non ricalcola nulla. Un riavvio riprende da dove si era fermato                                                                                                                                                                                                              |
| `/rdplserver ownership status`                                                           | 3       | Fino a che punto è arrivata la scansione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver ownership cancel`                                                           | 3       | Ferma la scansione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver claim`                                                                      | 0       | Reclama il chunk in cui ti trovi, per la tua squadra o per te stesso, secondo `claimWho`. Richiede `command` in `methods`; il livello è `commandLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver claim <radius>`                                                             | 0       | Reclama ogni chunk libero in un quadrato di tanti chunk intorno a te, fino a `commandRadius`. I chunk già presi vengono saltati e contati nella risposta, e l'intero comando viene rifiutato se il quadrato supererebbe il limite                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver claim for <team or player>`                                                 | 2       | Reclama il chunk in cui ti trovi per un'altra squadra o un altro giocatore, saltando il limite, `mustTouch`, `minDistance` e `spawnRadius`. Richiede `opLevel` oltre al livello del comando                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver unclaim`                                                                    | 0       | Libera il chunk in cui ti trovi, se è tuo. Gli op possono liberare in questo modo il chunk di un altro proprietario                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver unclaim <radius>`                                                           | 0       | Libera i tuoi chunk in un quadrato di tanti chunk intorno a te                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver unclaim all`                                                                | 0       | Libera ogni chunk che la tua squadra, o tu, detenete                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver claims`                                                                     | 0       | Elenca i tuoi reclami per dimensione e chunk, raggruppati in serie, con il conteggio e il limite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver claims <team or player>`                                                    | 2       | Elenca i reclami di un altro proprietario. Richiede `opLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

#### Raggiungere i luoghi

*comandi del server*

| Comando                             | Livello              | Cosa fa                                                                                                                                                                                                                                                                         |
| ----------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Ti porta alla più vicina in cui nessuno è ancora stato, cercandola senza generare il terreno lungo il percorso                                                                                                                                                                  |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Ti porta oltre, alla più vicina in cui non sei ancora stato portato in questa sessione, che sia già stata visitata o meno                                                                                                                                                       |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Ti porta a quella precedente, tornando indietro tra i luoghi in cui ti ha mandato questa sessione                                                                                                                                                                               |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Ti porta al luogo più vicino in quel bioma, indicato con il suo id come `minecraft:river`, atterrando in superficie; `next` e `back` funzionano come per una struttura. Un blocco di comando o la console può sempre eseguire qualsiasi `goto`, qualunque cosa dicano i livelli |

#### Partite

*comandi del server*

| Comando                                                    | Livello      | Cosa fa                                                                                                                                                                          |
| ---------------------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0            | Lancia una moneta. Testa vale 1, croce vale 0                                                                                                                                    |
| `/rdplserver game die <sides>`                             | 0            | Lancia un dado da 2 a 1000 facce                                                                                                                                                 |
| `/rdplserver game die <name>`                              | 0            | Lancia un [dado del pack](08-game-modes.md#dadi-e-mazzi) secondo i suoi pesi                                                                                                     |
| `/rdplserver game dice <roll>`                             | 0            | Lancia fino a 100 dadi e ne somma i risultati, come `2d6`, `d20` o `3d8-2`. Ogni dado viene mostrato                                                                             |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0            | Tira due volte e tiene il totale più alto, o quello più basso. Il tiro è `1d20` se omesso                                                                                        |
| `/rdplserver game pick player`                             | 0            | Sceglie a caso un giocatore online                                                                                                                                               |
| `/rdplserver game pick team [team]`                        | 0            | Sceglie a caso una squadra dello scoreboard, o un membro online della squadra indicata                                                                                           |
| `/rdplserver game deck draw <name>`                        | 0            | Pesca una carta da ciò che resta di un mazzo del pack                                                                                                                            |
| `/rdplserver game deck left <name>`                        | 0            | Quante carte restano nel mazzo                                                                                                                                                   |
| `/rdplserver game deck shuffle <name>`                     | 2            | Rimette a posto ogni carta                                                                                                                                                       |
| `/rdplserver game teamroll [roll]`                         | 0            | Tutti dalla parte di chi esegue tirano e vince il più alto, il pareggio viene sorteggiato. Senza squadre tira solo chi esegue                                                    |
| `/rdplserver game tiebreak [objective]`                    | 2            | Sorteggia uno dei lati in parità in cima a un obiettivo: quello indicato, altrimenti il primo obiettivo di punteggio con `tiebreak`, altrimenti il primo                         |
| `/rdplserver game board list`                              | 0            | Ogni scacchiera del mondo, con il suo gioco, la posizione e lo stato                                                                                                             |
| `/rdplserver game board start <game> <board> [x y z]`      | 2            | Allestisce una scacchiera dove si trova chi esegue, o alla posizione indicata, e ne piazza i pezzi                                                                               |
| `/rdplserver game board end <board>`                       | 2            | Rimuove una scacchiera e i suoi pezzi                                                                                                                                            |
| `/rdplserver game board show <board>`                      | 0            | La posizione in lettere, traversa per traversa, con chi controlla ogni lato, il suo tempo e a chi tocca                                                                          |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0            | Muove un pezzo con i nomi delle caselle, come `e2 e4`, con il pezzo in cui si trasforma una promozione                                                                           |
| `/rdplserver game board resign <board>`                    | 0            | Abbandona la partita                                                                                                                                                             |
| `/rdplserver game board draw <board>`                      | 0            | Offre la patta, o accetta l'offerta dell'altro lato                                                                                                                              |
| `/rdplserver game board takeback <board>`                  | 0            | Chiede di annullare l'ultima mossa, o accetta la richiesta dell'altro lato                                                                                                       |
| `/rdplserver game board ai <board> <side> <level>`         | 2            | Fa giocare il computer da un lato a un livello da 1 a 4, oppure 0 per restituirlo                                                                                                |
| `/rdplserver game last [count]`                            | 0            | Gli ultimi tiri, dal più recente: 10, oppure il numero indicato fino a 50                                                                                                        |
| `/rdplserver game pass`                                    | 0            | Termina in anticipo il turno del lato di chi esegue dove un file di punteggio prevede i turni. Da un blocco di comando o dalla console termina il turno di chiunque sia di turno |
| `/rdplserver game <roll> store <objective>`                | come il tiro | Scrive il numero del tiro nel punteggio di chi esegue su quell'obiettivo                                                                                                         |
| `/rdplserver game <roll> audience <who>`                   | come il tiro | Sostituisce chi viene informato del tiro, come elencato sotto                                                                                                                    |

Qualsiasi tiro può terminare con `store <objective>`, che scrive il suo numero nel punteggio di chi esegue su quell'obiettivo, e `audience <who>`, che sostituisce il valore predefinito del pack: `self`, `team` (il lato di chi esegue, o solo chi esegue se non ci sono squadre), `all`, `radius <blocks>` (i giocatori nello stesso mondo entro quella distanza) oppure `silent`, che si limita a memorizzare. `/rdpl game` viene passato a questo comando.

### Chi può usare goto

*comandi*

**Aprire `goto`.** Ogni parte di `/rdplserver` richiede un operatore, livello 3, tranne `intro` e `team`, che sono comandi propri del giocatore e sempre di livello 0, e `card`, che è di livello 2 così che un blocco di comando possa mostrare una carta, e `game`, le cui parti hanno [livelli propri](#chi-può-usare-game). Le tre forme di `goto` sono l'unica cosa che decide un pack: ciascuna ha un proprio livello di permesso che un pack o la configurazione può abbassare, separatamente dalle altre due e dal resto del comando.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gotoLevel": 3,
    "gotoNextLevel": 2,
    "gotoBackLevel": 3,
    "gotoPlaceLevels": ["Crypt=2", "Stronghold=0", "Mansion=4"],
    "locateLevel": 3
  }
}
```

`locateLevel` si trova nello stesso gruppo e decide chi può eseguire il `/locate` vanilla. Il valore predefinito `2` è quello di vanilla, quindi nulla cambia finché un pack non lo imposta. `0` lo apre a qualsiasi giocatore, `3` lo riserva agli operatori e `4` lo limita agli operatori di livello 4.

| Impostazione      | Cosa regola                                |
| ----------------- | ------------------------------------------ |
| `locateLevel`     | Il `/locate` vanilla                       |
| `gotoLevel`       | `goto <structure>`                         |
| `gotoNextLevel`   | `goto <structure> next`                    |
| `gotoBackLevel`   | `goto <structure> back`                    |
| `gotoPlaceLevels` | Un luogo con nome, in tutte e tre le forme |

Il valore è il livello di permesso di cui chi esegue ha bisogno. `3` (operatore) è il valore predefinito. `2` lo apre anche ai moderatori, e `0` a qualsiasi giocatore. Un blocco di comando o la console può sempre eseguire `goto`, qualunque cosa dicano i livelli, così un pack può mettere un salto su un pulsante o una piastra a pressione senza esporre il resto di `/rdplserver`. Le tre impostazioni sono indipendenti: per esempio, `next` aperto ai moderatori per un giro dei villaggi mentre `back` resta riservato agli operatori.

Poiché `intro` è aperto a tutti, qualsiasi giocatore raggiunge `/rdplserver` stesso, perciò ogni altro sottocomando controlla da sé che chi esegue sia operatore e rifiuta con un messaggio. Il completamento con Tab è coerente: a chi non è operatore vengono proposti `intro`, `team` dove un pack prevede un lato, e anche `goto` una volta che un livello glielo consente.

`gotoPlaceLevels` sostituisce le tre impostazioni per singoli luoghi, come voci `name=level`, come nell'esempio sopra. Il nome è ciò che scriveresti dopo `goto`: uno vanilla come `Village` o `Mansion`, oppure un nome registrato con `locateAs` in una voce imprint. Il confronto ignora maiuscole e minuscole. Un livello `4` è sopra l'operatore e chiude quel luogo a tutti: il modo per nascondere un solo luogo mentre il resto di `goto` è aperto. I passaggi non sono luoghi per `goto`: il viaggio tra passaggi segue le chiavi proprie del passaggio, e `gotoPlaceLevels` non vi si applica.

Una voce imposta un solo livello per tutte e tre le forme di quel luogo. Un luogo non elencato ricade sulle tre impostazioni sopra, e un nome non registrato non corrisponde mai.

Il completamento con Tab segue le stesse regole, quindi dopo `goto` a chi esegue vengono proposti solo i luoghi in cui può davvero essere portato.

Queste stanno nel gruppo `commands`, quindi `control.commands` nella configurazione decide se un pack può impostarle, e `off` lì mantiene tutto a livello operatore qualunque cosa chieda un pack.

### Chi può usare game

*comandi*

Ogni parte di `game` ha un livello proprio: 0 per ogni tiro, e 2 per `deck shuffle`, `tiebreak`, `board start`, `board end` e `board ai`. `gameLevels` cambia uno qualsiasi di questi livelli, come voci `part=level` dove la parte è ciò che segue `game`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| Impostazione | Cosa regola                                                                                                                                                                                                         |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | Una parte di `game`: `coin`, `die`, `dice`, `advantage`, `disadvantage`, `pick`, `deck draw`, `deck shuffle`, `deck left`, `teamroll`, `tiebreak`, `last`, `pass` oppure `board` e la sua azione, come `board move` |

La scala è quella che usa `goto`, e `4` chiude una parte a tutti. Il completamento con Tab propone solo le parti che chi esegue può usare. `gameLevels` sta nel gruppo `commands` insieme alle impostazioni di `goto`.

### Comandi del pacchetto

*comandi*

`<namespace>/commands/*.json`

Il nome del file lo scegli tu e più file si sommano. Un file aggiunge un comando con barra che chiunque abbia il `permission` può digitare, con argomenti tipizzati, ed esegue una funzione quando viene usato. La funzione viene eseguita come il giocatore che ha digitato il comando, con livello di permesso 2 per i comandi al suo interno e senza output in chat, oppure come server quando il comando arriva dalla console o da un blocco comando. I comandi vengono aggiunti all'avvio del server, mentre `/rdplserver reload` li aggiunge, li modifica e li rimuove da quel momento, quindi un file nuovo, modificato o eliminato richiede solo un reload. Un comando il cui file non esiste più risponde `The command /<name> is no longer defined by any pack`.

```json
{
  "name": "giveruby",
  "permission": 2,
  "args": [
    { "name": "who", "type": "player", "optional": true },
    { "name": "count", "type": "int", "optional": true, "default": "1" },
    { "name": "note", "type": "text", "optional": true }
  ],
  "runs": "mypack:giveruby"
}
```

e la funzione `mypack/functions/giveruby.mcfunction`:

```
give $(who) mypack:ruby $(count)
say Gave $(count) ruby to $(who): $(note)
```

| Chiave       | Obbligatorio                          | Valore              | Predefinito      | Cosa fa                                                                                                                                                                                                     |
| ------------ | ------------------------------------- | ------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | no                                    | testo               | il nome del file | La parola digitata dopo la barra: lettere minuscole, cifre e trattini bassi. Qualsiasi altro carattere viene registrato nel log e il file ignorato. Lo stesso vale per un nome che usa già un altro comando |
| `runs`       | una di `runs`, `script`, `scriptFile` | id di funzione      | nessuno          | La funzione da eseguire. Un file senza nessuna delle tre viene ignorato e il log lo dice. Una funzione che nessun pacchetto fornisce viene registrata nel log ogni volta che il comando viene usato         |
| `permission` | no                                    | intero da `0` a `4` | `2`              | Il livello di permesso richiesto. `0` lascia usarlo a ogni giocatore, `2` ammette anche i blocchi comando, `3` è un operatore. Un numero fuori da `0` a `4` viene registrato nel log e si usa `2`           |
| `args`       | no                                    | lista di oggetti    | nessuno          | Gli argomenti, nell'ordine in cui vengono digitati. Vedi sotto                                                                                                                                              |
| `requires`   | no                                    | lista di id di mod  | nessuno          | Il file viene saltato a meno che ognuno sia caricato. Le voci `config:` e `file:` funzionano come in tutti gli altri punti                                                                                  |
| `script`     | una di `runs`, `script`, `scriptFile` | testo               | nessuno          | JavaScript inline da eseguire al posto di una funzione                                                                                                                                                      |
| `scriptFile` | una di `runs`, `script`, `scriptFile` | percorso            | nessuno          | Un percorso sotto `scripts/` nello stesso namespace, che termina in `.js`                                                                                                                                   |

Un file di comando deve avere esattamente uno tra `runs`, `script` e `scriptFile`. Un file senza nessuno dei tre viene ignorato, e lo stesso vale per uno con più di uno, e il log lo dice. Uno script di comando riceve ogni argomento come variabile con lo stesso nome: un intero per `int`, un numero decimale per `number`, testo per gli altri, e niente quando l'argomento è stato omesso o non è un numero. Nessun argomento può chiamarsi `rdpl` o `sender`, perché lo script riceve anche questi due. `sender.reply(text)` risponde a chi ha usato il comando, `sender.getName()` è il suo nome, `sender.isPlayer()` dice se è un giocatore e `sender.player()` è quel giocatore, oppure niente. Uno script che fallisce, non compila o supera il limite fa rispondere al comando `The command /<name> failed; the server log names the script`, e lo script non viene spento.

```json
{
  "name": "greet",
  "permission": 0,
  "args": [{ "name": "who", "type": "player", "optional": true }],
  "scriptFile": "scripts/greet.js"
}
```

```js
sender.reply("Hello " + who);
```

Ogni argomento:

| Chiave     | Obbligatorio | Valore                                      | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                           |
| ---------- | ------------ | ------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | sì           | testo                                       |             | Il nome che usa la funzione, `$(name)`, in lettere minuscole, cifre e trattini bassi. Un argomento senza un nome utilizzabile, o un secondo con lo stesso nome, viene registrato nel log ed escluso                                                                                                                                               |
| `type`     | no           | `player`, `int`, `number`, `string`, `text` | `string`    | `player` è il nome di un giocatore online, completato con Tab. `int` è un intero e `number` un numero qualsiasi. `string` è una parola sola. `text` è il resto della riga, spazi compresi, e può essere solo l'ultimo argomento, altrimenti il log lo dice e diventa una `string`. Un tipo sconosciuto viene registrato nel log e si usa `string` |
| `optional` | no           | booleano                                    | `false`     | `true`: il giocatore può ometterlo. Un argomento obbligatorio scritto dopo uno facoltativo viene registrato nel log e reso facoltativo anch'esso                                                                                                                                                                                                  |
| `default`  | no           | testo                                       | vuoto       | Ciò che riceve la funzione quando un argomento facoltativo viene omesso. Un argomento `player` omesso è il giocatore che ha digitato il comando, oppure un messaggio di uso errato per la console, e ignora `default`                                                                                                                             |

Digitando meno argomenti del necessario, o più argomenti quando l'ultimo non è `text`, appare la riga d'uso, come `/giveruby [who] [count] [note]`, con gli argomenti obbligatori tra parentesi angolari e quelli facoltativi tra parentesi quadre. Un valore `string` o `text` che inizia con `@` o contiene uno di `{ } " \` o un a capo viene rifiutato con la riga d'uso, così un giocatore non può infilare un selettore o testo di comando extra nella funzione. Un `number` viene passato scritto in cifre semplici. Prima che la funzione venga eseguita, ogni `$(name)` al suo interno viene sostituito dal valore dell'argomento, riga per riga, e una riga che inizia con `$` perde quel `$`. Un `$(name)` per cui il comando non ha un argomento resta com'è, e il log lo indica quando i comandi vengono caricati. Una funzione che non si legge più correttamente dopo che i valori sono inseriti viene registrata nel log e non viene eseguito nulla.

### Protezioni dei comandi

*comandi*

`<namespace>/command_guards/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Una protezione impedisce a un giocatore di usare un comando, dal gioco o da un altro mod, finché una condizione è vera. Viene letta all'avvio e di nuovo con `/rdplserver reload`.

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| Chiave    | Obbligatorio | Valore              | Predefinito                  | Cosa fa                                                                                                                                                                                                                           |
| --------- | ------------ | ------------------- | ---------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | sì           | nome del comando    |                              | Il comando da fermare, scritto senza barra, come `home` o `tp`. Vale anche un alias del comando. Un file senza nome viene ignorato. `rdpl` e `rdplserver` non si possono proteggere e il file viene ignorato con una riga nel log |
| `when`    | no           | oggetto             | sempre                       | La protezione blocca il comando solo finché queste condizioni sono vere. Le stesse chiavi di [Quando](08-game-modes.md#quando) di una card                                                                                        |
| `unless`  | no           | oggetto             | nessuna                      | La protezione lascia passare il comando finché queste condizioni sono vere, e altrimenti lo blocca. Le stesse chiavi di `when`                                                                                                    |
| `message` | no           | chiave lang o testo | l'errore di permesso vanilla | Mostrato in rosso al giocatore bloccato. Un testo senza spazi che contiene un punto viene letto come chiave lang, altrimenti viene mostrato così com'è                                                                            |

Un comando viene bloccato quando `when` è vero, o non è dato, e `unless` non è vero, o non è dato. Un file con nessuna delle due chiavi blocca il comando per tutti, e il log avvisa. Un `when` o `unless` vuoto viene registrato nel log e ignorato. Le protezioni valgono solo per i giocatori: la console e i blocchi comando non vengono mai bloccati, e il log annota ogni blocco con il file, il comando e il giocatore. La prima protezione che blocca un comando è l'unica che parla. Per `unless`, indica la condizione che il giocatore deve soddisfare per usare il comando; per `when`, la condizione in cui il comando è chiuso.

## Da sapere

*riferimento*

- CraftTweaker e GroovyScript vengono eseguiti dopo RDPL, quindi le loro modifiche prevalgono comunque.
- Le ricette si caricano solo all'avvio, quindi le modifiche alle ricette richiedono un riavvio anziché un ricaricamento.
- Le funzioni salvate nella cartella dati del mondo prevalgono ancora su una funzione di un pack, e lo stesso vale per i progressi del mondo.
- Una struttura già generata resta caricata finché non esci dal mondo.
- Le maiuscole e le minuscole nei nomi dei file contano. Se la capitalizzazione del tuo file non corrisponde a quanto richiesto dal gioco, RDPL lo carica comunque ma ti avvisa, perché su Linux non verrebbe trovato affatto. `warnOnCaseMismatch` nella categoria di configurazione `packs` disattiva l'avviso.
- Metti un `pack.png` in `rdploader` per dare un'icona al pack. Senza, viene mostrata l'icona di RDPL.
- La cartella può essere spostata o rinominata con l'opzione `rootDirectory` in `config/mct_resourcedatapackloader_mixin.cfg`. Funziona anche un percorso assoluto, e richiede un riavvio.
- I blockstate che nominano un modello vanilla semplice ereditano anche le texture di vanilla. I modelli genitore come `cube_all` e `cross` prendono le texture dal blockstate e vanno bene.
- `forge_marker: 1` non supporta il multipart, quindi i blockstate delle liane devono essere un multipart vanilla semplice con le texture incorporate nel modello.
- La schermata di caricamento di Forge è disegnata con colori scuri, con il logo di questa mod al posto di quello di Forge. `darkSplash` nella categoria di configurazione `client` ripristina i colori di Forge; i colori impostati a mano in `config/splash.properties` non vengono toccati in entrambi i casi, e serve un riavvio.

## Quando qualcosa non funziona

*riferimento*

**Controlla prima `logs/rdpl.log`.** Tutto ciò che fa RDPL finisce lì anziché nel log principale. Progressi, loot table, ricette, funzioni, strutture e ogni elemento di contenuto vengono registrati con il pack di provenienza, e tutto ciò che è malformato viene registrato con il motivo.

**Gli errori vengono segnalati agli operatori.** Quando un pack causa un errore durante il caricamento o l'esecuzione (un file che non si interpreta, uno script che fallisce, una ricetta o una loot table malformata), ogni operatore online (livello di permesso 2 o superiore) riceve una sola riga in chat: "<pack> ha avuto degli errori, controlla rdpl.log per maggiori informazioni". Un operatore offline la riceve al suo prossimo accesso. Ogni pack viene segnalato una volta per ricaricamento, e la stessa riga finisce in `logs/latest.log` poco dopo l'avvio del server. La riga indica quale pack controllare; `rdpl.log` spiega cosa non va.

**Texture e altre risorse sono diverse.** Vengono richieste troppo spesso per essere registrate una per una, quindi `/rdpl unused` elenca invece i file dei tuoi pack che nessuno ha richiesto. Eseguilo quando il gioco ha finito di caricarsi. Un file con il percorso giusto viene sempre richiesto, quindi ciò che compare in elenco è di solito un errore di battitura, ma tieni presente che alcuni file si caricano solo quando servono, come le lingue diverse da quella in cui giochi.

**Uno zip senza una cartella `assets` al suo interno viene ignorato,** e lo stesso vale per qualsiasi cartella in `rdploader`, e il log lo segnala.

**`/rdpl which minecraft:textures/blocks/stone.png`** ti dice esattamente quale pack serve un file e cosa sta oscurando.

**Per vedere cosa fornisce ogni pack,** imposta `logContents` a `true` nella categoria di configurazione `packs`. Il log nomina allora ogni pack trovato e quanti file di ciascun tipo fornisce. Il valore predefinito è `false`.

**Una richiesta di un file con un `#` nel nome** indica di solito una variabile di texture in un modello che nessuno ha compilato. `traceUnresolvedVariables` nella stessa categoria registra una stack trace la prima volta che ne viene richiesta una, nominando ciò che l'ha richiesta. Il valore predefinito è `false`.

**Se sospetti le ottimizzazioni della generazione,** `disableOptimizations` nella categoria di configurazione `worldgen`, impostato a `true`, mette da parte ogni ottimizzazione della pregenerazione e della generazione, così puoi vedere se una di esse è la causa. Il valore predefinito è `false` e richiede un riavvio.

## Bonus: ritocchi vanilla

*riferimento*

Piccole modifiche al comportamento di vanilla, ciascuna attivabile nella categoria di configurazione `tweaks`.

| Opzione                | Predefinito | Cosa fa                                                                                                                                                        |
| ---------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`      | `true`: le foglie che perdono il loro albero decadono entro un secondo. `false`: le foglie attendono i tick casuali                                            |
| `lenientPaths`         | `true`      | `true`: i sentieri d'erba si possono creare sotto un blocco e restano tali quando ne viene piazzato uno sopra. `false`: vale la regola vanilla                 |
| `unbreakableSpawners`  | `false`     | `true`: i generatori di mostri non possono essere estratti né fatti saltare in aria. `false`: possono essere estratti e fatti saltare in aria come di consueto |
| `modernChestPlacement` | `true`      | `true`: i bauli si uniscono in coppia come dalla 1.13 in poi. `false`: i bauli mantengono la collocazione della 1.12.2                                         |

Altre si trovano nella categoria `content` anziché in `tweaks`:

| Opzione                      | Predefinito | Cosa fa                                                                                                                                                          |
| ---------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`         | Quanto cresce in altezza il cactus vanilla                                                                                                                       |
| `caneMaxHeight`              | `3`         | Quanto cresce in altezza la canna da zucchero vanilla                                                                                                            |
| `fluidRules`                 | `true`      | `true`: legge `fluid_rules/*.json`, che collegano reazioni ad acqua e lava vanilla. `false`: quei file non vengono letti                                         |
| `fluidReactionsPerChunk`     | `16`        | Punti di reazione che un chunk può spendere per tick. Una modifica di blocco costa 1, una funzione 4 e un'esplosione 16                                          |
| `fluidReactionsPerDimension` | `256`       | Punti di reazione che una dimensione può spendere per tick, su tutti i suoi chunk                                                                                |
| `fluidWatched`               | `4096`      | Massimo di contatti di fluido tenuti sotto controllo per dimensione, per le reazioni trattenute dal budget o impostate a ricontrollare a un intervallo           |
| `shovelPaths`                | `true`      | `true`: una pala trasforma i blocchi contrassegnati con `behavesAs` path in un sentiero, e accovacciarsi ne ripristina uno. `false`: una pala non ne fa sentieri |
| `shovelPathBecomes`          | vuoto       | In cosa una pala trasforma quei blocchi, come nome di blocco. Se vuoto usa il sentiero d'erba                                                                    |
| `shovelPathReverts`          | vuoto       | In cosa torna un sentiero quando ci si accovaccia con una pala, come nome di blocco. Se vuoto usa la terra                                                       |
| `hoeTilling`                 | `true`      | `true`: una zappa ara i blocchi contrassegnati con `behavesAs` till. `false`: una zappa non li ara                                                               |
| `hoeTillsInto`               | vuoto       | In cosa una zappa trasforma quei blocchi, come nome di blocco. Se vuoto usa la terra zappata                                                                     |

Altre due si trovano in altre categorie:

| Opzione                 | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                       |
| ----------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hideRecipeBookButton`  | `false`     | Nella categoria `client`. `true` toglie il pulsante del ricettario dalle schermate dell'inventario e del banco da lavoro e tiene chiuso il pannello del ricettario, anche se era rimasto aperto. `false`: il pulsante resta                                                                                                                   |
| `loadingScreenPercent`  | `true`      | Nella categoria `client`. `true` aggiunge la percentuale dell'area di spawn alla schermata di caricamento del mondo, così un primo caricamento lento mostra l'avanzamento anziché un "Building terrain" immobile. `false`: non viene mostrata alcuna percentuale                                                                              |
| `fixTinkersModelErrors` | `false`     | Nella categoria `compat`. `true` silenzia gli errori "Could not load material model" e "Could not load multimodel" che Tinkers' Construct e Construct's Armory registrano per ogni strumento, parte e pezzo di armatura. Non cambia quale modello viene usato, e richiede un riavvio. `false`: gli errori vengono registrati come di consueto |

**Queste cedono il passo a Universal Tweaks**, che modifica gli stessi blocchi vanilla. Vedi [Universal Tweaks](10-other-mods.md#universal-tweaks) per sapere esattamente quando.

**Niente di tutto questo raggiunge un pack.** Queste opzioni cambiano solo il cactus, la canna, le foglie e i sentieri di Minecraft stesso. Un blocco che il tuo pack definisce con `"type": "cane"` ha una propria sezione `growth` e cresce all'altezza che gli hai dato, qualunque altra cosa sia installata. `lenientPaths` toglie la stessa restrizione anche ai blocchi dei pack che usano `behavesAs`, su cui Universal Tweaks non interviene, quindi quella metà resta attiva in ogni caso.

### Generatori di mostri infrangibili

*bonus: ritocchi vanilla*

`unbreakableSpawners` dà al blocco generatore di mostri i valori della roccia di fondo, una durezza infrangibile e una resistenza alle esplosioni che nulla supera. Un giocatore non può estrarne uno con qualunque piccone, e né i creeper, né il TNT, né un'entità del pack che `explodes` ne distruggeranno uno. La modalità Creativa continua a rimuoverli, esattamente come rimuove la roccia di fondo, così l'autore di un pack non resta mai escluso dalla propria costruzione. Richiede un riavvio, perché i valori vengono impostati una sola volta al termine del caricamento del gioco.

**È il blocco, non il generatore di mostri.** Non esiste un interruttore per singolo generatore di mostri. L'opzione cambia `minecraft:mob_spawner` stesso, quindi raggiunge tutti i generatori di mostri del mondo in una volta: le quattro strutture vanilla che ne piazzano uno, quelli piazzati da una mod e quelli piazzati dai tuoi pack.

Quest'ultimo caso è la risposta per una struttura personalizzata. Un generatore di mostri dentro uno dei tuoi modelli `.nbt`, piazzato da una voce `imprint`, è un normale blocco generatore di mostri con la propria entità blocco, quindi è coperto nel momento in cui l'opzione è `true`. Costruisci la struttura con un generatore di mostri dentro nel modo consueto, imposta cosa fa apparire nei dati dell'entità blocco del modello, imposta `unbreakableSpawners` a `true`, e quello nel tuo dungeon è infrangibile quanto quello di vanilla. Nel pack non serve nulla per questo, e non c'è modo di proteggere solo i tuoi lasciando rompibili quelli del resto del mondo.

### Posizionamento dei bauli

*bonus: ritocchi vanilla*

`modernChestPlacement` piazza bauli e bauli intrappolati come dalla 1.13 in poi.

- Un baule si unisce a un baule singolo direttamente alla sua sinistra o alla sua destra, e solo quando entrambi sono rivolti nella stessa direzione. Un baule davanti o dietro a un altro non vi si unisce mai.
- Accovacciarsi mantiene singolo il nuovo baule, a meno che si clicchi sul lato di un baule singolo: allora si unisce a quel baule e si gira nella stessa direzione.
- Un baule può stare accanto a un baule doppio, restando singolo, quindi una fila di bauli lungo un muro è possibile.

Ogni baule ricorda il proprio compagno, quindi ciò che è stato piazzato resta in coppia o singolo dopo un ricaricamento, una tramoggia o una pipe riempie solo il baule che tocca, e rompere una metà lascia l'altra singola. I bauli piazzati prima che l'opzione fosse impostata a `true`, o dal worldgen e dalle strutture, si uniscono come faceva sempre la 1.12. Un client senza RDPL disegna comunque due bauli singoli adiacenti come un unico baule doppio, anche se li apre separatamente.

## Bonus: correzione del conflitto con i plugin di JEI

*riferimento*

Alcune mod interrogano il registro delle ricette di JEI prima che le mod che lo forniscono abbiano finito di inizializzarsi, il che riempie i log di centinaia di errori innocui ma fastidiosi e può rompere in silenzio l'integrazione con JEI di una mod. RDPL lo rileva automaticamente e corregge l'ordine delle notifiche. Funziona con Just Enough Items e con Had Enough Items. Se nessuno dei due è installato, non succede nulla.

## Bonus: meno errori all'avvio

*riferimento*

- Le ricette che fanno riferimento a un oggetto che nessuna mod ha effettivamente registrato, di solito contenuto disattivato nella configurazione di una mod, vengono saltate anziché generare un errore di analisi. Il conteggio viene registrato una sola volta. (`skipMissingItems`)
- I progressi che premiano una ricetta rimossa nel frattempo da uno script vengono comunque caricati, anziché fallire. Semplicemente non sbloccano mai quella ricetta, e l'insieme viene riassunto in una sola riga. (`tolerateMissingInAdvancements`)

[Indice](../../HOWTO.md#italiano) · [← Precedente](10-other-mods.md)
