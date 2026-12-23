[Indice](../../HOWTO.md#italiano) · [← Precedente](10-other-mods.md)

# Riferimento

## Elenchi di valori

*riferimento*

### Nomi accettati

*elenchi di valori*

Questi sono i nomi che il parser accetta ovunque le tabelle qui sopra dicono «uno dei materiali», e così via. Tutto ciò che non viene riconosciuto viene registrato nel log e sostituito con il valore predefinito.

**Materiali dei blocchi.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`. Il gioco in sé non ha più i materiali; ogni nome fa ciò che faceva quel materiale nel 1.12.2: stabilisce il colore sulla mappa, se il blocco richiede uno strumento per lasciare qualcosa, come lo trattano i pistoni, se la lava lo incendia, se il liquido che scorre lo porta via e se un blocco posato lo sostituisce.

**Tipi di suono.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Colori della mappa.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Strati di rendering.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Se lasciato vuoto, il blocco ne sceglie uno adatto al proprio tipo.

**Rarità.** `common`, `uncommon`, `rare`, `epic`.

**Particelle delle torce.** `none`, `flame`, `colored`. `colored` usa `particleColor`.

**Classi di strumenti.** `pickaxe`, `axe`, `shovel`, `hoe`, `sword`.

**Slot dell'armatura.** `head` o `helmet`, `chest` o `chestplate`, `legs` o `leggings`, `feet` o `boots`.

**Tinte.** `biome`, `none`, oppure un colore esadecimale a sei cifre. I colori in qualsiasi punto di una definizione sono esadecimali, con o senza `#` iniziale.

**Selettori di oggetti.** Ovunque un elenco accetta nomi di oggetti (un file di disattivazione o di blocco, gli `inputs` di un file di ricetta, un elenco di descrizioni), `"@tab:<id>"` vale per ogni oggetto della scheda creativa con quell'id, come `"@tab:building_blocks"` o `"@tab:minecraft:tools_and_utilities"`. Senza namespace vale `minecraft`. Una scheda sconosciuta scrive nel log un solo errore, con il selettore e le schede note, e non seleziona nulla.

**Comportamenti** per `behavesAs`. `till`, `path`, `bush`, `animals`.

**Tipi di pianta** per `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`. Solo 1.20.1; 1.21.1 legge la chiave e la ignora.

**Tipi di bioma**, le parole che stanno per un tag di bioma ovunque una tabella dica "elenco di tipi di bioma", in `biomeTypes`, nei `types` di un bioma, nei `roles` di un template e in una sezione `biomes`: `ocean`, `deepocean`, `beach`, `river`, `mountain`, `mesa`, `hills`, `coniferous`, `jungle`, `forest`, `savanna`, `overworld`, `nether`, `end`, `hot`, `cold`, `sparse`, `dense`, `wet`, `dry`, `spooky`, `dead`, `lush`, `mushroom`, `magical`, `rare`, `plateau`, `modified`, `water`, `desert`, `plains`, `swamp`, `sandy`, `snowy`, `wasteland`, `void`. Le parole vanilla corrispondono ai tag `minecraft:is_*` e le altre ai tag di convenzione, `forge:is_*` in 1.20.1 e `c:is_*` in 1.21.1. Un tag scritto per esteso, `minecraft:is_forest` o `#minecraft:is_forest`, viene preso com'è. Maiuscole e minuscole non contano, quindi il `FOREST` del 1.12.2 si legge ancora.

**Ruoli** per i `roles` di un template del mondo. Qualsiasi parola di tipo di bioma qui sopra: ognuna indica un bioma che riempie i biomi con quel tag una volta che il blocco li ha rimossi, quindi `"ocean": "mypack:ruby_ocean"` mette l'oceano di rubino ovunque fosse stato bloccato un oceano.

**Strutture** per i `structures` di un template del mondo e per gli elenchi propri del gruppo `structures`: i nomi 1.12.2 `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges` ed `endcities`, oppure qualsiasi insieme di strutture che il gioco o una mod distribuisce, come `pillager_outposts`, `ancient_cities`, `trail_ruins`, `shipwrecks`, `ocean_ruins`, `ruined_portals`, `nether_fossils`, `buried_treasures`, `desert_pyramids`, `jungle_temples`, `igloos`, `swamp_huts`, `woodland_mansions`, `ocean_monuments`, `nether_complexes`, `end_cities`. Un nome 1.12.2 viene letto come gli insiemi che rappresentava, quindi `temples` sono le piramidi, i templi della giungla, gli igloo e le capanne delle streghe insieme. Vengono letti anche i nomi di popolamento del 1.12.2, come le parti del mondo di questa versione che rappresentano: `caves` gli scavatori delle grotte (le grotte a rumore sono `noiseCaves`), `ravines` i canyon, `dungeons` le stanze dei mostri, `lavalakes` i laghi di lava, `netherlava` le sorgenti di lava aperte del Nether, `fire` i fuochi del Nether, `glowstone` la sua pietraluce, `ice` lo strato superiore ghiacciato e `animals` gli animali posati mentre si crea un chunk. `waterlakes` è accettato e non fa nulla, perché questa versione non ha laghi d'acqua.

**Tipi di creatura** per gli spawn e le frequenze dei biomi. `creature`, `monster`, `ambient`, `water`. Lo spawn di una variante di entità prende anche per nome gli altri elenchi di questa versione, come `water_ambient` o `underground_water_creature`.

**Tipi di minerale** per `oreTypes`. `COAL`, `IRON`, `COPPER`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `TUFF`, `CLAY`, `SILVERFISH`, `CUSTOM` per qualsiasi altro minerale.

**Tipi di danno** per gli `immuneTo` di una variante di entità, in qualsiasi caso e con o senza trattini bassi. I nomi del 1.12.2, ciascuno con ciò che copriva allora: `inFire` (anche un fuoco da campo), `onFire` (anche una palla di fuoco che nessuno ha lanciato), `lava`, `hotFloor`, `inWall` (anche il bordo del mondo), `cramming`, `drown`, `starve`, `cactus`, `fall`, `flyIntoWall`, `outOfWorld` (anche `/kill`), `generic`, `magic`, `indirectMagic`, `wither`, `anvil`, `fallingBlock`, `dragonBreath`, `fireworks`, `lightningBolt`, `thorns`, `arrow`, `fireball`, `thrown`, `mob` per il colpo di una creatura, lo sputo di un lama, il proiettile di uno shulker o il teschio di un wither, `player` per il colpo di un giocatore, `explosion` per un'esplosione che nessuno ha causato, come quella di un letto, e `explosion.player` per un'esplosione causata da una creatura o da un giocatore, un creeper o un TNT acceso. Anche il danno proprio di questa versione ha i suoi nomi: `fire` per entrambi i tipi di bruciatura, `lightning`, `void`, `freeze`, `dryOut` e `sweetBerry`. Qualsiasi altra cosa viene letta come id di un tipo di danno, `minecraft:sonic_boom` o uno proprio di una mod.

**Nomi dei suoni** per i `sounds` di una variante di entità, l'`openSound` di un lockbox e il `sound` di un portale: qualsiasi evento sonoro registrato, del gioco, di una mod o aggiunto da un pack tramite `sounds`. Un nome 1.12.2 viene letto come il nome che quel suono ha adesso, quindi `entity.endermen.scream` riproduce `entity.enderman.scream`, `block.cloth.step` riproduce `block.wool.step`, `entity.small_slime.squish` riproduce `entity.slime.squish_small` e `record.cat` riproduce `music_disc.cat`. Le quattro imitazioni del pappagallo che questa versione ha eliminato, di enderman, orso polare, lupo e zombie pigman, non riproducono nulla.

### Voci della lista dei biomi

*elenchi di valori*

Ogni voce di `biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` è un nome semplice oppure uno di questi oggetti.

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| Forma                    | Corrisponde a                                                                                   |
| ------------------------ | ----------------------------------------------------------------------------------------------- |
| `"name"`                 | Un nome semplice o un nome completo del registro                                                |
| `"#tag"`                 | Biomi in un tag di bioma, come `#minecraft:is_ocean`, o una parola di tipo di bioma, `#ocean`   |
| `{"regex": "<pattern>"}` | Biomi il cui nome completo nel registro, come `minecraft:ocean`, corrisponde a tutto il pattern |
| `{"and": [<entries>]}`   | Biomi che corrispondono a ogni voce al loro interno                                             |
| `{"or": [<entries>]}`    | Biomi che corrispondono ad almeno una voce al loro interno                                      |

## Chiavi di tasti, HUD ed eventi client

*riferimento*

Le chiavi dei cinque file del pacchetto che girano sul client. Ogni sezione ha le sue regole in [File dei tasti](09-control-1.md#file-dei-tasti), [File dei nomi mod](09-control-1.md#file-dei-nomi-mod), [File HUD](09-control-1.md#file-hud), [Eventi client](09-control-1.md#eventi-client) e [File di visualizzazione delle ricette](10-other-mods.md#file-di-visualizzazione-delle-ricette).

### Chiavi dei tasti

```json
{ "key": "key.keyboard.g", "name": "Apri la bacheca della gilda", "category": "Il mio pacchetto", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Chiave     | Obbligatorio | Valore             | Predefinito | Cosa fa                                                                                                                                                                                                                                       |
| ---------- | ------------ | ------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no           | elenco di stringhe | nessuno     | Mod, namespace o opzioni `config:` che devono essere presenti                                                                                                                                                                                 |
| `key`      | sì           | nome del tasto     | nessuno     | Il tasto premuto, come `key.keyboard.g` o `key.mouse.left`                                                                                                                                                                                    |
| `name`     | sì           | testo              | nessuno     | L'etichetta nella schermata dei comandi; una chiave di lingua viene tradotta                                                                                                                                                                  |
| `category` | no           | testo              | `RDPL`      | Il gruppo nella schermata dei comandi                                                                                                                                                                                                         |
| `runs`     | no           | testo              | nessuno     | Avviato per il giocatore alla pressione                                                                                                                                                                                                       |
| `cooldown` | no           | tick interi        | `0`         | Il tempo minimo tra due pressioni                                                                                                                                                                                                             |
| `command`  | no           | nome minuscolo     | nessuno     | Un comando del pacchetto per la stessa azione; richiede un `runs` che sia una funzione. Appare dopo `/reload` o un riavvio                                                                                                                    |
| `when`     | no           | oggetto            | nessuno     | Condizioni che il client può verificare; finché non sono soddisfatte, una pressione non invia nulla. Una chiave che solo il server può verificare fa ignorare l'intero file. Le stesse chiavi di [When](08-game-modes.md#quando) di una carta |

Un ricaricamento applica un tasto o una categoria modificati e mantiene un tasto che il giocatore ha riassegnato. Un keybind nuovo o rinominato richiede un riavvio. Uno rimosso o rinominato resta nella schermata dei controlli finché il gioco non si riavvia e non fa nulla; il log lo segnala una sola volta.

### Chiavi dei nomi mod

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Chiave        | Obbligatorio | Valore             | Predefinito | Cosa fa                                                                   |
| ------------- | ------------ | ------------------ | ----------- | ------------------------------------------------------------------------- |
| `requires`    | no           | elenco di stringhe | nessuno     | Mod, namespace o opzioni `config:` che devono essere presenti             |
| `mod`         | sì           | id di mod          | nessuno     | Il mod caricato da rinominare; un mod non caricato viene ignorato         |
| `name`        | uno dei due  | testo              | nessuno     | Il nuovo nome nell'elenco dei mod e nella riga del tooltip di JEI e HWYLA |
| `description` | uno dei due  | testo              | nessuno     | La nuova descrizione nell'elenco dei mod                                  |

### Chiavi HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Dove  | Chiave                                | Valore                                                                                             | Predefinito          | Cosa fa                                                                                                                                            |
| ----- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| file  | `requires`                            | elenco di stringhe                                                                                 | nessuno              | Mod, namespace o opzioni `config:` che devono essere presenti                                                                                      |
| file  | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Dove sta la riga                                                                                                                                   |
| file  | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Sposta la riga dal suo ancoraggio, in pixel                                                                                                        |
| file  | `show`                                | oggetto                                                                                            | sempre               | Quando la riga si mostra                                                                                                                           |
| file  | `parts`                               | elenco                                                                                             | nessuno              | Le parti, disegnate da sinistra a destra                                                                                                           |
| show  | `synced`                              | nome di valore sincronizzato                                                                       | nessuno              | Il valore sincronizzato che le chiavi sotto verificano                                                                                             |
| show  | `is`, `isNot`                         | testo, numero o vero/falso                                                                         | nessuno              | Uguale a, o diverso da                                                                                                                             |
| show  | `atLeast`, `atMost`, `above`, `below` | numero                                                                                             | nessuno              | Limiti numerici; `above` e `below` sono stretti                                                                                                    |
| show  | `set`                                 | booleano                                                                                           | `true`               | `false` mostra solo mentre il valore non è impostato                                                                                               |
| show  | `data`                                | una verifica o un elenco                                                                           | nessuno              | Verifiche come nei dati sincronizzati                                                                                                              |
| show  | `stage`, `notStage`                   | nome di fase o elenco                                                                              | nessuno              | Mostrata con, o senza, queste fasi                                                                                                                 |
| show  | `holds`                               | id di oggetto, tag `#` o `*`                                                                       | nessuno              | Mostrata mentre una mano tiene un oggetto che corrisponde                                                                                          |
| show  | `screen`                              | `none`, `any`, o un nome di classe di schermata                                                    | qualsiasi            | Quale schermata può essere aperta                                                                                                                  |
| show  | `when`                                | oggetto                                                                                            | nessuno              | Le chiavi di [When](08-game-modes.md#quando) di una carta che il client può verificare; una chiave solo server viene registrata nel log e ignorata |
| parte | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`, `script`                           | nessuno              | La parte da disegnare                                                                                                                              |
| parte | `script`, `scriptFile`                | JavaScript, o un percorso sotto `scripts/`                                                         | nessuno              | Cosa esegue una parte `script`, vedi [Script HUD](09-control-1.md#script-hud)                                                                      |
| parte | `text`                                | testo con `{name}`                                                                                 | vuoto                | Testo di una parte di testo                                                                                                                        |
| parte | `texture`                             | `namespace:percorso`                                                                               | nessuno              | Immagine di un'icona, o di un rettangolo                                                                                                           |
| parte | `item`                                | id di oggetto                                                                                      | nessuno              | Oggetto di una parte di oggetto                                                                                                                    |
| parte | `value`, `max`                        | numero o `{name}`                                                                                  | `0`, `100`           | Riempimento della barra, rispetto a `max`                                                                                                          |
| parte | `color`                               | colore esadecimale                                                                                 | `#FFFFFF`            | Colore del riempimento della barra, del rettangolo o della linea                                                                                   |
| parte | `back`                                | colore esadecimale                                                                                 | `#000000`            | Sfondo di una barra                                                                                                                                |
| parte | `from`, `to`                          | colori esadecimali per un gradiente                                                                | `#FFFFFF`, `#000000` | Inizio e fine del gradiente                                                                                                                        |
| parte | `to`                                  | `[x, y]` per una linea                                                                             | nessuno              | Punto finale di una linea, relativo alla parte                                                                                                     |
| parte | `direction`                           | `vertical` o `horizontal`                                                                          | `vertical`           | Verso del gradiente                                                                                                                                |
| parte | `width`, `height`                     | pixel interi                                                                                       | per tipo             | Dimensione della parte                                                                                                                             |
| parte | `x`, `y`, `alpha`                     | pixel interi; da 0 a 1                                                                             | `0`, `1`             | Spostamento e livello di trasparenza                                                                                                               |

Una parte legge questi nomi integrati come valori sincronizzati: `screen_width`, `screen_height`, `mouse_x`, `mouse_y`, `weight` (ciò che trasporti), `weight_max`, `season` (testo), `day` e `hunger`. Un valore sincronizzato con lo stesso nome non si vede mai, e i controlli `synced` e `data` di `show` non vedono i valori integrati.

### Chiavi dell'evento client

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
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
| `sound`      | no                          | id di evento sonoro                                                                                                                                    | nessuno     | Suono da riprodurre, nella categoria UI, senza posizione            |
| `volume`     | no                          | numero                                                                                                                                                 | `1.0`       | Volume del suono                                                    |
| `pitch`      | no                          | numero                                                                                                                                                 | `1.0`       | Intonazione del suono                                               |
| `line`       | `debug_text` obbligatoria   | testo con `{name}`                                                                                                                                     | nessuno     | Riga F3 aggiunta                                                    |
| `side`       | no                          | `left` o `right`                                                                                                                                       | `left`      | Colonna F3 per la riga                                              |
| `color`      | no                          | colore esadecimale                                                                                                                                     | `#000000`   | Colore della scatola per `block_highlight`                          |
| `alpha`      | no                          | da 0 a 1                                                                                                                                               | `0.4`       | Livello di trasparenza della scatola per `block_highlight`          |
| `script`     | no                          | testo                                                                                                                                                  | nessuno     | JavaScript inline, non con `scriptFile`                             |
| `scriptFile` | no                          | percorso sotto `scripts/`, che termina in `.js`                                                                                                        | nessuno     | File di script dello stesso namespace                               |
| `key`        | `key_press` obbligatoria    | id di tasto                                                                                                                                            | nessuno     | Tasto a cui la voce si mette in ascolto                             |
| `class`      | `client_event` obbligatoria | nome completo della classe di evento                                                                                                                   | nessuno     | Classe di evento da ascoltare                                       |
| `bus`        | no                          | `forge`                                                                                                                                                | `forge`     | Bus della classe, solo per `client_event`; solo `forge` è accettato |
| `subclasses` | no                          | booleano                                                                                                                                               | `false`     | Esegue anche per le classi che estendono `class`                    |
| `priority`   | no                          | `highest`, `high`, `normal`, `low`, `lowest`                                                                                                           | `low`       | Dove si colloca il listener sul bus, solo per `client_event`        |

Le chiavi di `when` che il client non riesce a leggere rifiutano la voce: `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, e le chiavi di punteggio e fortuna. Un `when` con un `script` viene rifiutato anche lui. `hud_draw` è una parte `script` di un file HUD, non un tipo qui, e `screen_close` viene rifiutato al caricamento. Script: [Eventi client](09-control-1.md#eventi-client).

### Chiavi di visualizzazione

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Chiave           | Obbligatorio | Valore                                                                     | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                         |
| ---------------- | ------------ | -------------------------------------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | no           | elenco di stringhe                                                         | nessuno     | Mod, namespace o opzioni `config:` che devono essere presenti                                                                                                                                                                                                                                   |
| `info`           | no           | elenco di oggetti con `items` e `text`                                     | nessuno     | Una pagina di descrizione in JEI per gli oggetti elencati; `text` è una chiave di lingua. `*` non è accettato in `items`                                                                                                                                                                        |
| `hide_recipes`   | no           | selettore di ricette, più `types` come id di categoria JEI e `anyCategory` | nessuno     | Nasconde le ricette di crafting scelte dal selettore, e ogni categoria in `types`. `anyCategory`: `true` applica `inputs` e `outputs` alle ricette di ogni categoria JEI, valutando solo le pile di oggetti; `names`, `regex`, `namespaces` e `groups` scelgono ancora solo ricette di crafting |
| `anyCategory`    | no           | `true` o `false`, dentro `hide_recipes`                                    | `false`     | Vedi `hide_recipes`                                                                                                                                                                                                                                                                             |
| `add_items`      | no           | elenco di id di oggetto, `{nbt}` ammesso                                   | nessuno     | Pile di oggetti aggiunte all'elenco JEI; una che differisce solo per NBT richiede `subtypes`                                                                                                                                                                                                    |
| `hide_items`     | no           | elenco di nomi di blocchi e oggetti, `#tag` o `*` ammessi                  | nessuno     | Oggetti nascosti dall'elenco di oggetti JEI; `*` è ogni oggetto                                                                                                                                                                                                                                 |
| `withPlacedForm` | no           | `true` o `false`                                                           | `false`     | `true` nasconde anche, per ogni oggetto in `hide_items`, l'oggetto in cui viene piazzato                                                                                                                                                                                                        |
| `hide_fluids`    | no           | elenco di id di fluido                                                     | nessuno     | Fluidi nascosti dall'elenco degli ingredienti JEI                                                                                                                                                                                                                                               |
| `subtypes`       | no           | oggetto, da id di oggetto a elenco di chiavi NBT                           | nessuno     | Chiavi NBT che fanno contare le pile di un oggetto come voci diverse                                                                                                                                                                                                                            |
| `catalysts`      | no           | elenco di oggetti con `category` e `items`                                 | nessuno     | Oggetti mostrati come catalizzatori di una categoria JEI                                                                                                                                                                                                                                        |
| `groups`         | no           | elenco di oggetti                                                          | nessuno     | Non supportato con JEI: segnalato nel log una volta e non mostrato                                                                                                                                                                                                                              |
| `drops`          | no           | `true` o `false`                                                           | `false`     | `true` aggiunge una pagina di descrizione JEI a ogni oggetto che i file `mob_drops` o `block_drops` assegnano, elencando dove cade. Il giocatore di un server dedicato vede le pagine dai pack del proprio client                                                                               |
| `categories`     | no           | elenco di oggetti categoria                                                | nessuno     | Aggiunge categorie JEI proprie, vedi sotto                                                                                                                                                                                                                                                      |

Una categoria propria:

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| Dove      | Chiave      | Richiesto | Valore                   | Predefinito | Cosa fa                                                                                                               |
| --------- | ----------- | --------- | ------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------- |
| category  | `id`        | sì        | testo                    | nessuno     | Dà il nome alla categoria, `resourcedatapackloader:viewer_<id>` in JEI; lettere minuscole, cifre, `/`, `.`, `_` e `-` |
| categoria | `title`     | no        | chiave di lingua o testo | l'id        | Il titolo della scheda                                                                                                |
| categoria | `icon`      | no        | id di oggetto            | nessuno     | L'immagine della scheda                                                                                               |
| categoria | `rows`      | sì        | elenco di oggetti riga   | nessuno     | Una ricetta ciascuna                                                                                                  |
| categoria | `catalysts` | no        | elenco di id di oggetti  | nessuno     | Oggetti mostrati come catalizzatore della categoria                                                                   |
| riga      | `inputs`    | sì        | da 1 a 9 id di oggetti   | nessuno     | Cosa entra                                                                                                            |
| riga      | `outputs`   | sì        | da 1 a 9 id di oggetti   | nessuno     | Cosa esce                                                                                                             |
| riga      | `text`      | no        | chiave di lingua o testo | nessuno     | Una riga mostrata con la ricetta                                                                                      |

Una categoria senza `id` o una riga utilizzabile viene saltata, e così una riga senza input e output o con più di 9 dell'uno o dell'altro; il log ne dice il motivo. JEI riceve anche una categoria per ogni tipo di conversione nel mondo che un pack ha, `resourcedatapackloader:item_in_fluid`, `resourcedatapackloader:burn`, `resourcedatapackloader:explosion` e `resourcedatapackloader:piston`, senza bisogno di un file di visualizzazione. Una conversione con un `when` o uno script viene segnata come Condizionale.

## Elenco delle cartelle

*riferimento*

Ogni cartella, con il suo percorso completo e un link alla sezione che la descrive, si trova in [Dove vanno i file](01-getting-started.md#dove-vanno-i-file).

## Comandi

*riferimento*

### I tuoi comandi

*comandi*

`/rdpl` viene eseguito sulla tua macchina e non richiede permessi, perché tutto ciò che tocca è tuo. Un ricaricamento riesamina la cartella che possiedi e aggiorna le tue risorse; non raggiunge alcun server, quindi la copia del server si ricarica invece con `/rdplserver reload`. In giocatore singolo le due sono la stessa macchina, quindi `/rdpl reload` è anche ciò che riapplica i tuoi [override delle proprietà](03-blocks-and-items-2.md#override-delle-proprietà) e rischiera le tue squadre.

| Comando                                                                                                    | Livello           | Cosa fa                                                                                                                                                                                                                                        |
| ---------------------------------------------------------------------------------------------------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                               | nessuno           | Ogni pack caricato, la sua priorità e cosa contiene. Clicca un pack per cercare un file al suo interno                                                                                                                                         |
| `/rdpl which <namespace:path>`                                                                             | nessuno           | Quale pack fornisce un dato file, e quali pack oscura                                                                                                                                                                                          |
| `/rdpl reload`                                                                                             | nessuno           | Riesamina la cartella e ricarica tutto, compreso il ricaricamento delle risorse del gioco                                                                                                                                                      |
| `/rdpl reload <group>`                                                                                     | nessuno           | Ricarica un solo tipo: `textures`, `models`, `languages`, `sounds` o `shaders`                                                                                                                                                                 |
| `/rdpl unused`                                                                                             | nessuno           | File nei tuoi pack che nessuno ha ancora richiesto, di solito un errore di battitura in un percorso                                                                                                                                            |
| `/rdpl config unused`                                                                                      | nessuno           | File di opzioni in `rdploader/config` che nessun pack installato definisce più                                                                                                                                                                 |
| `/rdpl config prune`                                                                                       | nessuno           | Elimina quei file                                                                                                                                                                                                                              |
| `/rdpl pixelmap <namespace:path>`                                                                          | nessuno           | Cosa è risultata una [mappa di pixel](03-blocks-and-items-1.md#texture-scritte-come-mappe-di-pixel), carattere per carattere                                                                                                                   |
| `/rdpl biome`, `biome list`, `biome list all`                                                              | nessuno           | Ogni bioma che può generarsi, e il suo id; `all` include quelli che nulla può generare                                                                                                                                                         |
| `/rdpl biome here`                                                                                         | nessuno           | Il bioma in cui ti trovi: nome, id e numero                                                                                                                                                                                                    |
| `/rdpl dumpregistry`                                                                                       | quello del server | Collegato. Scrive ogni id di blocco e oggetto, con stati del blocco e NBT predefinito, in `rdpl-registry.txt` nella cartella del server                                                                                                        |
| `/rdpl biome find <name>`                                                                                  | quello del server | Collegato. Passato parola per parola a `/rdplserver`, che decide, quindi vedi la tabella qui sotto                                                                                                                                             |
| `/rdpl team`                                                                                               | nessuno           | Le squadre schierate da un pack, ciascuna con il proprio colore, quale è la tua e chi guida ciascuna                                                                                                                                           |
| `/rdpl team join [name]`                                                                                   | nessuno           | Entra in una squadra. Vengono offerte solo quelle che un pack lascia aperte; una squadra di mob non è una in cui si possa entrare. Senza il nome vieni messo nella squadra con meno giocatori tra quelle che accettano giocatori con `balance` |
| `/rdpl team leave`                                                                                         | nessuno           | Lascia la squadra in cui sei                                                                                                                                                                                                                   |
| `/rdpl team vote <player>`                                                                                 | nessuno           | Vota per chi guida la tua squadra, dove il pack sceglie il proprio capo con un voto. Un pareggio lascia la squadra senza guida                                                                                                                 |
| `/rdpl team claim`                                                                                         | nessuno           | Prendi la guida della tua squadra, dove il pack permette di rivendicarla e nessuno in squadra la detiene                                                                                                                                       |
| `/rdpl team members [side]`                                                                                | quello del server | Collegato. I giocatori di ciascun lato, o di quello indicato                                                                                                                                                                                   |
| `/rdpl round end`                                                                                          | quello del server | Collegato. Conclude il round in corso con la normale fine, attivando `round_end`. Per un operatore                                                                                                                                             |
| `/rdpl round scores`                                                                                       | quello del server | Collegato. Il punteggio di ciascun lato in questo round                                                                                                                                                                                        |
| `/rdpl intro [player] [now]`                                                                               | quello del server | Collegato. Riproduce di nuovo l'intro al prossimo ingresso, o subito con `now`. Un altro giocatore richiede un operatore                                                                                                                       |
| `/rdpl locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen`, `game` | quello del server | Collegato. Passato parola per parola a `/rdplserver`, che decide, quindi vedi la tabella qui sotto                                                                                                                                             |

**Quali sottocomandi del server sono collegati, e perché gli altri no.** `locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen` e `game` possono significare solo quelli del server, perché solo il server conosce il mondo, i suoi giocatori e i suoi round, quindi `/rdpl` glieli passa. In giocatore singolo, il completamento con Tab dopo uno di essi propone ciò che proporrebbe `/rdplserver`; su un server, `goto` propone i nomi delle strutture vanilla. Gli altri, `reload`, `list`, `which`, `unused`, `config`, `pixelmap` e `biome`, mantengono il proprio significato riferito ai tuoi pack e al tuo client. Il controllo dei permessi del server stesso decide un comando collegato, quindi un client non può né aggirarlo né ricevere una risposta inventata.

**Modifiche di ogni giorno:** F3+T ricarica texture, modelli e file di lingua, e `/reload` i dati del server. Usa `/rdpl reload` quando *aggiungi* o *elimini* un file, perché ciò cambia il contenuto della cartella.

### Comandi del server

*comandi*

Su un server dedicato, `/rdplserver` fa lo stesso per la copia della cartella del server. La colonna Livello è il livello di permesso che serve a chi esegue: `3` è un operatore, `2` ammette anche i blocchi di comando, `0` è qualsiasi giocatore e `4` sta sopra l'operatore e non raggiunge nessuno.

#### Pack e file

*comandi del server*

| Comando                                 | Livello | Cosa fa                                                                                                                                                                   |
| --------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                    | 3       | Riesamina la cartella del server e ricarica tutto, poi schiera di nuovo le squadre e gli obiettivi                                                                        |
| `/rdplserver list`                      | 3       | Ogni pack caricato dal server, la sua priorità e cosa contiene                                                                                                            |
| `/rdplserver which <namespace:path>`    | 3       | Quale pack fornisce un dato file, e quali pack oscura                                                                                                                     |
| `/rdplserver unused`                    | 3       | File nei pack del server che nessuno ha richiesto                                                                                                                         |
| `/rdplserver config unused`             | 3       | File di opzioni in `rdploader/config` che nessun pack installato definisce più                                                                                            |
| `/rdplserver config prune`              | 3       | Elimina quei file                                                                                                                                                         |
| `/rdplserver dumpregistry`              | 3       | Scrive ogni id di blocco e oggetto, con stati del blocco e NBT predefinito, in `rdpl-registry.txt` nella cartella del server, e risponde con il percorso e i totali       |
| `/rdplserver dump generated`            | 3       | Scrive ogni file creato dai [generatori](04-crafting-loot-and-trade.md#generatori) in `rdpl_generated/` nella cartella del server, e risponde con il numero e il percorso |
| `/rdplserver pixelmap <namespace:path>` | 3       | Cosa è risultata una mappa di pixel                                                                                                                                       |

`/rdplserver reload` ora ricarica anche i blocchi di spawn, i blocchi delle ricette e le [regole di creazione](04-crafting-loot-and-trade.md#regole-di-creazione), e riesegue i [generatori](04-crafting-loot-and-trade.md#generatori).

#### Mondo e generazione

*comandi del server*

| Comando                                   | Livello | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver oregen`                      | 3       | Totali progressivi della generazione di minerali che è stata bloccata, per mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver generators`                  | 3       | Totali progressivi dei generatori di mondo che sono stati bloccati, per mod e tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver biome list [all]`            | 3       | Ogni bioma che può generarsi sul server, con numero, id e nome; `all` include quelli che nulla può generare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver biome`                       | 3       | Il bioma in cui ti trovi e cosa ne fa il pack: id, numero e nome, se `blockBiomes` è `true` e quale template del mondo è attivo, e il terreno, il blocco sotto di esso e la pietra a y 40                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver biome here [player]`         | 3       | Il bioma in cui ti trovi tu, o il giocatore indicato: nome, id e numero. La console indica un giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver biome find <name>`           | 3       | Il posto più vicino entro 6400 blocchi in cui si genera un bioma che corrisponde a quell'id o nome mostrato: le sue coordinate e la distanza da dove viene eseguito. Lo dice quando nessuno è così vicino, o quando il nome non corrisponde ad alcun bioma. `/rdpl biome find` inoltra a questo comando                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver dimensions`                  | 3       | Ogni dimensione, comprese quelle aggiunte dai pack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver vein <entry> [radius]`       | 3       | Dove una voce worldgen di forma `vein` ha i suoi filoni seminati entro quel numero di chunk (da 1 a 64, 8 per impostazione predefinita) da dove viene eseguito, i più vicini per primi, esistano già o no quei chunk. `/rdpl vein` inoltra a questo comando                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3       | Senza `grow`, stampa l'albero in crescita a quella base o arboscello, o a un blocco qualsiasi piazzato da quell'albero: la sua regola o il suo arboscello, la forma scelta con la sua rotazione e il suo specchio, il passo raggiunto sul totale, altezza e larghezza della forma finale, fase, modalità, avanzamento verso il prossimo passo, età, l'ultimo motivo per cui non è cresciuto, quanti blocchi possiede e quanti ne ha persi, e quanti tronchi stanno staccati dal fusto (0 quando è integro). Un albero abbattuto dice quante foglie deve ancora rilasciare. Dice `no tree at x y z` quando non c'è nessun albero. `grow n` (1 di default, al massimo 64) fa n passi in una volta, prima le fasi dell'arboscello, senza test di probabilità, luce o condizioni; lo spazio viene comunque controllato. Su un arboscello abbinato con `trees` e senza ancora un albero, il primo `grow` lo avvia |

#### Comandi dei varchi

*comandi del server*

| Comando                                   | Livello | Cosa fa                                                    |
| ----------------------------------------- | ------- | ---------------------------------------------------------- |
| `/rdplserver gate`, `gate list`           | 3       | Ogni varco, la sua dimensione, il suo ambito e se è aperto |
| `/rdplserver gate check <player>`         | 3       | Quali varchi ha attraversato un giocatore                  |
| `/rdplserver gate grant <player> <gate>`  | 3       | Apre un varco per un giocatore                             |
| `/rdplserver gate revoke <player> <gate>` | 3       | Ne richiude uno                                            |

#### Comandi dei dati sincronizzati

*comandi del server*

`<target>` è `world`, oppure un giocatore: un nome, o un selettore che sceglie un giocatore. `<name>` è il nome del valore. Ogni comando risponde in chat, e un'impostazione che le regole rifiutano lo dice lì e nel log.

| Comando                                               | Livello | Cosa fa                                                                                                                                                                                |
| ----------------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`        | 2       | Imposta un valore dichiarato, del tipo con cui è stato dichiarato. Il testo può contenere spazi                                                                                        |
| `/rdplserver data set <target> <name> <type> <value>` | 2       | Imposta un valore indicando il suo tipo, `text`, `number` o `bool`. Un nome senza file richiede il tipo, e uno con file richiede il proprio tipo. Un bool è `true`, `false`, `1` o `0` |
| `/rdplserver data add <target> <name> <amount>`       | 2       | Aggiunge un numero a un valore numerico, partendo dal suo predefinito o da 0. Un valore che non è un numero viene rifiutato                                                            |
| `/rdplserver data remove <target> <name>`             | 2       | Rimuove il valore, così torna a vedersi il predefinito, o niente                                                                                                                       |
| `/rdplserver data get <target> <name>`                | 2       | Dice cosa dà una lettura: per un giocatore il suo valore, poi quello del mondo, poi il predefinito; per il mondo il suo valore, poi il predefinito                                     |
| `/rdplserver data list [target]`                      | 2       | Elenca i valori impostati per un bersaglio, il mondo se omesso. I predefiniti non sono elencati                                                                                        |
| `/rdplserver data team <team> set <name> <value>`     | 2       | Imposta un valore dichiarato per una squadra, del tipo con cui è stato dichiarato. Una squadra che non esiste viene rifiutata                                                          |

#### Comandi dei passaggi

*comandi del server*

| Comando                                                       | Livello | Cosa fa                                                                                                                                              |
| ------------------------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2       | Le tappe nell'elenco di un giocatore                                                                                                                 |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2       | Aggiunge all'elenco di un giocatore il passaggio in quella posizione. Senza dimensione si usa quella di chi invia                                    |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2       | Toglie una tappa dall'elenco di un giocatore                                                                                                         |
| `/rdplserver portway forget <player> all`                     | 2       | Svuota l'elenco di un giocatore                                                                                                                      |
| `/rdplserver portway forget <player> network <name>`          | 2       | Toglie le tappe di una rete                                                                                                                          |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2       | Manda un giocatore al passaggio in quella posizione, con ciò che porta con sé, suoni, particelle e la carta di arrivo, senza varco, prezzo né attesa |
| `/rdplserver portway cooldown <player> <seconds>`             | 2       | Imposta quanto deve aspettare un giocatore prima del viaggio successivo. `0` la cancella                                                             |

#### Comandi di pregenerazione

*comandi del server*

| Comando                       | Livello | Cosa fa                                                                                                                               |
| ----------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>` | 3       | Genera ogni chunk entro quel numero di chunk da dove viene eseguito. Vedi [Pregenerazione](07-generating-the-world.md#pregenerazione) |
| `/rdplserver pregen status`   | 3       | A che punto è un'esecuzione                                                                                                           |
| `/rdplserver pregen stop`     | 3       | La termina                                                                                                                            |

#### Giocatori, squadre e round

*comandi del server*

| Comando                                                                                  | Livello | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver intro [player]`, `intro now`, `intro <player> now`                          | 0       | Fa rivedere l'intro del mondo al prossimo ingresso, oppure con `now` la fa partire subito, come fa la chiamata di script `rdpl.playIntro()`. Senza giocatore si riferisce a te, e qualsiasi giocatore può eseguirlo. Indicare un altro giocatore richiede il livello 3. `now` non fa nulla per un giocatore con client vanilla, per chi sta già leggendo l'intro, o per chi non ha una pagina. Viene rifiutato quando nessun pack ha un'intro                                  |
| `/rdplserver sneak [on\|off]`                                                            | 0       | Attiva o disattiva la crescita con accovacciamento per te dove l'ambiente ha `growth.sneak.toggle` (senza parola la inverte); altrove indica solo che l'effetto è disattivato. Qualsiasi giocatore può eseguirlo                                                                                                                                                                                                                                                               |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0       | Le fazioni che un pack ha schierato e i modi per entrarvi e uscirne, offerto solo mentre un pack schiera fazioni, vedi [Squadre](08-game-modes.md#squadre)                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver round start`, `round reset`, `round vote yes`, `round vote no`              | 0       | Avvia un round che il pack tiene in una lobby, ripristina un round in corso o indice una votazione per farlo, e vota in una, come consente il punteggio del pack, e solo un giocatore ne avvia uno; offerto ai giocatori solo mentre un pack tiene il punteggio, vedi [Punteggio](08-game-modes.md#punteggio)                                                                                                                                                                  |
| `/rdplserver card <rule> [players]`                                                      | 2       | Mostra una [regola della carta](08-game-modes.md#carte) ai giocatori indicati, o a te stesso, tramite il suo id o il nome del file. `when`, `repeat` e `cooldown` vengono ignorati                                                                                                                                                                                                                                                                                             |
| `/rdplserver card <rule> [players] key=value...`                                         | 2       | Come il comando sopra, e ogni `key=value` sostituisce `{key}` nel titolo e nelle righe della carta. Le parole dopo una coppia senza `=` appartengono al suo valore                                                                                                                                                                                                                                                                                                             |
| `/rdplserver talk <number>`                                                              | 0       | Sceglie una risposta per numero nel dialogo aperto. Le risposte cliccabili di un client vanilla lo eseguono. [Dialoghi](08-game-modes.md#dialoghi)                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver talk open <targets> <dialog> <npc>`                                         | 2       | Apre un dialogo per i giocatori indicati, con l'entità indicata come interlocutore, tramite l'id del dialogo o il nome del file. L'interlocutore deve trovarsi nello stesso mondo e a non più di 8 blocchi. [Dialoghi](08-game-modes.md#dialoghi)                                                                                                                                                                                                                              |
| `/rdplserver raid <raid> [player or x y z]`                                              | 3       | Avvia l'[incursione](08-game-modes.md#incursioni) indicata su un giocatore, in una posizione o, senza nessuno dei due, su di te, senza villaggio. Viene rifiutato finché un'altra incursione è in corso entro `reach`                                                                                                                                                                                                                                                          |
| `/rdplserver raid <raid> base [player]`                                                  | 3       | Avvia l'[incursione](08-game-modes.md#incursioni) indicata sulla base di un giocatore o, senza nessuno, sulla tua, come descritto in [Incursioni su basi e giocatori](08-game-modes.md#incursioni-su-basi-e-giocatori). Viene rifiutata quando nessuna base è idonea o quando un'incursione è già in corso sulla base di quel giocatore                                                                                                                                        |
| `/rdplserver raid <raid> player <player>`                                                | 3       | Avvia l'[incursione](08-game-modes.md#incursioni) indicata su quel giocatore, ovunque si trovi. Viene rifiutata finché un'incursione è in corso su quel giocatore                                                                                                                                                                                                                                                                                                              |
| `/rdplserver season <dimension> [name]`                                                  | 2       | Mostra la [stagione](06-the-world-1.md#stagioni) attuale della dimensione con il suo giorno e il suo posto nell'anno. Con un nome sposta l'orologio della dimensione al primo giorno di quella stagione: una dimensione su `ownDay` cambia solo il proprio conteggio di giorni, una su `worldTime` sposta il conteggio di giorni dell'overworld e quindi di ogni dimensione su quell'orologio, e una su `totalTime` viene rifiutata, perché quell'orologio non si può spostare |
| `/rdplserver team members [side]`                                                        | 0       | I giocatori di ciascun lato, o di quello indicato, nel colore del lato. Un lato senza nessuno lo dice                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver round scores`                                                               | 0       | Il punteggio di ciascun lato in questo round, una riga per lato nel suo colore, con l'elenco di ogni obiettivo di punteggio del round                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver locks [player]`                                                             | 3       | Stampa quali gruppi di [blocchi degli oggetti](04-crafting-loot-and-trade.md#blocchi-degli-oggetti) sono aperti per il giocatore e quante ricette gli precludono i [blocchi delle ricette](04-crafting-loot-and-trade.md#blocchi-delle-ricette) (le prime dieci per nome). Lo dice quando non è definito alcun blocco                                                                                                                                                          |
| `/rdplserver weight [player]`                                                            | 3       | Stampa il peso trasportato dal giocatore, il limite, il livello e la velocità di movimento, o dice che i pesi degli oggetti sono disattivati                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver weight held`                                                                | 3       | Stampa il peso dell'oggetto nella mano principale: di ciascuno, dell'intera pila, e dell'oggetto da solo quando è un contenitore che conta il proprio contenuto                                                                                                                                                                                                                                                                                                                |
| `/rdplserver scriptdata list world`                                                      | 3       | Elenca le chiavi dei [dati di script](09-control-1.md#scripting) del mondo. Lo dice quando è vuoto                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata list player <player>`                                            | 3       | Elenca le chiavi dei dati di script di quel giocatore online                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver scriptdata list team <team>`                                                | 3       | Elenca le chiavi dei dati di script di quella squadra. La squadra deve essere una definita da un pack                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3       | Stampa il valore di una chiave: testo, un numero o true o false. Rifiutato quando la chiave non è impostata                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3       | Rimuove una chiave. Rifiutato quando la chiave non è impostata                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3       | Rimuove ogni chiave di quell'ambito                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver diet <player> [get]`                                                        | 3       | Stampa quanti cibi diversi il giocatore ha nella memoria della dieta e quanti cibi ha mai mangiato. Rifiutato quando nessun pack definisce una [dieta](04-crafting-loot-and-trade.md#varietà-del-cibo)                                                                                                                                                                                                                                                                         |
| `/rdplserver diet <player> reset`                                                        | 3       | Riporta i cibi mangiati dal giocatore allo stato iniziale, poi stampa i nuovi conteggi                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver hearts <player> [get]`                                                      | 3       | Stampa i cuori attuali del giocatore e la salute massima                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver hearts <player> reset`                                                      | 3       | Riporta i contatori dei cuori del giocatore ai cuori iniziali, come fa un reset di round: i contatori delle perdite restano, gli altri vengono azzerati. Poi stampa i nuovi cuori                                                                                                                                                                                                                                                                                              |
| `/rdplserver exposure <player> [get]`                                                    | 3       | Stampa ogni [esposizione](05-creatures-and-hazards.md#esposizioni) con il livello attuale del giocatore e il suo livello più alto. Rifiutato quando nessun pack definisce un'esposizione                                                                                                                                                                                                                                                                                       |
| `/rdplserver exposure <player> reset`                                                    | 3       | Azzera ogni livello di esposizione e i timer di danno del giocatore. Chi si trova ancora nella fonte riottiene il livello alla scansione successiva                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver schedule list`                                                              | 3       | Elenca ogni [pianificazione](05-creatures-and-hazards.md#pianificazioni) con il suo id, la funzione che esegue e quando la eseguirà la prossima volta: tra quanti tick, poi ogni giorno per una pianificazione `at`, o mai più per una pianificazione una tantum già eseguita. L'id è l'`id` del file, o il nome del file quando non ne ha uno                                                                                                                                 |
| `/rdplserver schedule run <id>`                                                          | 3       | Esegue subito la funzione di quella pianificazione come server, qualunque cosa dicano le sue condizioni, e lascia il suo timer com'era                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver portal list <player>`                                                       | 2       | Il portale che il giocatore ricorda per ogni dimensione, e i portali di ogni dimensione caricata che il giocatore ha acceso                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2       | Fa dimenticare al giocatore il portale ricordato di quella dimensione, o di ogni dimensione senza argomento o con `all`, così il prossimo attraversamento ne trova o ne costruisce uno da zero. Il giocatore deve essere online                                                                                                                                                                                                                                                |
| `/rdplserver portway global list`                                                        | 2       | Le fermate che tutti i giocatori conoscono, i passaggi con `global` impostato                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2       | Rimuove una fermata dalla lista globale condivisa; `all` e `network <name>` funzionano al posto della posizione                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver portway team <name> list`                                                   | 2       | Le fermate che una squadra condivide                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver environment [<dimension> <name>]`                                           | 2       | Porta una dimensione su uno dei suoi [ambienti](06-the-world-1.md#ambienti), o le ridà il suo aspetto con `default`. Da solo, elenca ogni dimensione che ha ambienti e quello che sta usando                                                                                                                                                                                                                                                                                   |
| `/rdplserver reset`                                                                      | 3       | Riporta la mappa come la lascia la fine di un round: tutti vengono trattenuti, le entità spazzate via, i punteggi azzerati, `resetRuns` eseguito, i giocatori portati a `resetSendsTo` e rilasciati, e si apre un round con il conteggio iniziale, come descrivono le impostazioni di reset in [Pregenerazione](07-generating-the-world.md#pregenerazione). Non viene passato da `/rdpl`                                                                                       |
| `/rdplserver ownership sweep [dimension]`                                                | 3       | Carica ogni chunk salvato, uno per tick, perché il rilascio o la rimozione dei blocchi delle squadre scomparse raggiunga anche i chunk che nessuno visita. Senza dimensione passa tutte le dimensioni, poi ricalcola quanti blocchi tiene ogni proprietario e dimentica i proprietari scomparsi che non ne tengono nessuno; con una dimensione passa solo quella e non ricalcola nulla. Un riavvio riprende da dove si era fermato                                             |
| `/rdplserver ownership status`                                                           | 3       | Fino a che punto è arrivata la scansione                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver ownership cancel`                                                           | 3       | Ferma la scansione                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver claim`                                                                      | 0       | Reclama il chunk in cui ti trovi, per la tua squadra o per te stesso, secondo `claimWho`. Richiede `command` in `methods`; il livello è `commandLevel`                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver claim <radius>`                                                             | 0       | Reclama ogni chunk libero in un quadrato di tanti chunk intorno a te, fino a `commandRadius`. I chunk già presi vengono saltati e contati nella risposta, e l'intero comando viene rifiutato se il quadrato supererebbe il limite                                                                                                                                                                                                                                              |
| `/rdplserver claim for <team or player>`                                                 | 2       | Reclama il chunk in cui ti trovi per un'altra squadra o un altro giocatore, saltando il limite, `mustTouch`, `minDistance` e `spawnRadius`. Richiede `opLevel` oltre al livello del comando                                                                                                                                                                                                                                                                                    |
| `/rdplserver unclaim`                                                                    | 0       | Libera il chunk in cui ti trovi, se è tuo. Gli op possono liberare in questo modo il chunk di un altro proprietario                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver unclaim <radius>`                                                           | 0       | Libera i tuoi chunk in un quadrato di tanti chunk intorno a te                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver unclaim all`                                                                | 0       | Libera ogni chunk che la tua squadra, o tu, detenete                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver claims`                                                                     | 0       | Elenca i tuoi reclami per dimensione e chunk, raggruppati in serie, con il conteggio e il limite                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver claims <team or player>`                                                    | 2       | Elenca i reclami di un altro proprietario. Richiede `opLevel`                                                                                                                                                                                                                                                                                                                                                                                                                  |

#### Raggiungere i luoghi

*comandi del server*

| Comando                             | Livello              | Cosa fa                                                                                                                                                                                                                                                                                                                                            |
| ----------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver locate <name>`         | 3                    | La struttura più vicina che un pack ha posto con quel nome `locateAs`                                                                                                                                                                                                                                                                              |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Ti porta alla più vicina in cui nessuno è ancora stato, cercando senza generare la terra lungo la strada. Un luogo che un pack ha registrato con `locateAs` è il più vicino posto, visitato o no. `temple` indica ogni feature sparsa: templi del deserto e della giungla, capanne delle streghe e igloo. Rifiutato mentre si sta creando la terra |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Ti porta oltre alla più vicina in cui non sei stato portato in questa sessione, sia o no già stata visitata. Una entro otto chunk da te viene saltata; per il luogo di un pack è la più vicina a più di 128 blocchi                                                                                                                                |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Ti porta a quella di prima, tornando indietro tra i luoghi in cui questa sessione ti ha mandato                                                                                                                                                                                                                                                    |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Ti porta al luogo più vicino in quel bioma, indicato dal suo id come `minecraft:river`, atterrando sulla sua superficie; `next` e `back` funzionano come per una struttura. Una funzione o un blocco di comando può eseguire qualsiasi `goto` al livello 2                                                                                         |

#### Partite

*comandi del server*

| Comando                                                    | Livello         | Cosa fa                                                                                                                                                                    |
| ---------------------------------------------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0               | Lancia una moneta. Testa vale 1, croce 0                                                                                                                                   |
| `/rdplserver game die <sides>`                             | 0               | Tira un dado da 2 a 1000 facce                                                                                                                                             |
| `/rdplserver game die <name>`                              | 0               | Tira un [dado del pack](08-game-modes.md#dadi-e-mazzi) secondo i suoi pesi                                                                                                 |
| `/rdplserver game dice <roll>`                             | 0               | Tira fino a 100 dadi e li somma, come `2d6`, `d20` o `3d8-2`. Ogni dado viene mostrato                                                                                     |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0               | Tira due volte e tiene il totale più alto, o quello più basso. Il tiro è `1d20` se omesso                                                                                  |
| `/rdplserver game pick player`                             | 0               | Sceglie a caso un giocatore online                                                                                                                                         |
| `/rdplserver game pick team [team]`                        | 0               | Sceglie a caso una squadra dello scoreboard, o un membro online della squadra indicata                                                                                     |
| `/rdplserver game deck draw <name>`                        | 0               | Pesca una carta da ciò che resta di un mazzo del pack                                                                                                                      |
| `/rdplserver game deck left <name>`                        | 0               | Quante carte restano nel mazzo                                                                                                                                             |
| `/rdplserver game deck shuffle <name>`                     | 2               | Rimette dentro ogni carta                                                                                                                                                  |
| `/rdplserver game teamroll [roll]`                         | 0               | Tutti quelli dalla parte di chi esegue tirano e vince il più alto, un pareggio viene sorteggiato. Senza squadre tira solo chi esegue                                       |
| `/rdplserver game tiebreak [objective]`                    | 2               | Sorteggia una delle fazioni a pari merito in cima a un obiettivo: quello indicato, altrimenti il primo obiettivo di punteggio con `tiebreak`, altrimenti il primo          |
| `/rdplserver game board list`                              | 0               | Ogni scacchiera nel mondo, con il suo gioco, posizione e stato                                                                                                             |
| `/rdplserver game board start <game> <board> [x y z]`      | 2               | Prepara una scacchiera dove si trova chi esegue, o nella posizione indicata, e ne posa i pezzi                                                                             |
| `/rdplserver game board end <board>`                       | 2               | Rimuove una scacchiera e i suoi pezzi                                                                                                                                      |
| `/rdplserver game board show <board>`                      | 0               | La posizione in lettere, traversa per traversa, con chi tiene ciascun lato, il suo tempo e a chi tocca                                                                     |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0               | Muove un pezzo per nomi di casella, come `e2 e4`, con il pezzo in cui si trasforma una promozione                                                                          |
| `/rdplserver game board resign <board>`                    | 0               | Abbandona la partita                                                                                                                                                       |
| `/rdplserver game board draw <board>`                      | 0               | Offre la patta, o accetta l'offerta dell'altra parte                                                                                                                       |
| `/rdplserver game board takeback <board>`                  | 0               | Chiede di annullare l'ultima mossa, o accetta la richiesta dell'altra parte                                                                                                |
| `/rdplserver game board ai <board> <side> <level>`         | 2               | Fa giocare il computer da una parte a un livello da 1 a 4, o 0 per restituirla                                                                                             |
| `/rdplserver game last [count]`                            | 0               | I tiri più recenti, il più nuovo per primo: 10, o la quantità indicata fino a 50                                                                                           |
| `/rdplserver game <roll> store <objective>`                | quello del tiro | Scrive il numero del tiro nel punteggio di chi esegue su quell'obiettivo                                                                                                   |
| `/rdplserver game <roll> audience <who>`                   | quello del tiro | Sostituisce il pubblico predefinito del pack per quel tiro, come descritto sotto la tabella                                                                                |
| `/rdplserver ender <player> list`                          | 3               | Elenca gli slot del [deposito ender](03-blocks-and-items-1.md#contenitori) del giocatore, online o no                                                                      |
| `/rdplserver ender <player> give`                          | 3               | Sposta la pila di oggetti nella mano principale nel deposito ender del giocatore, unendola prima alle pile uguali, e lo dice quando non c'è spazio                         |
| `/rdplserver ender <player> take <slot>`                   | 3               | Sposta la pila in quello slot (contando da 1) nel tuo inventario; ciò che non ci sta resta nello slot                                                                      |
| `/rdplserver ender <player> clear [slot]`                  | 3               | Svuota quello slot, o l'intero deposito senza uno slot                                                                                                                     |
| `/rdplserver game pass`                                    | 0               | Termina in anticipo il turno della parte di chi esegue dove un file di punteggio prevede i turni. Da un blocco di comando o dalla console termina il turno di chiunque sia |

Qualsiasi tiro può terminare con `store <objective>`, che scrive il suo numero nel punteggio di chi esegue su quell'obiettivo, e `audience <who>`, che sostituisce il valore predefinito del pack: `self`, `team` (il lato di chi esegue, o solo chi esegue se non ci sono squadre), `all`, `radius <blocks>` (i giocatori nello stesso mondo entro quella distanza) oppure `silent`, che si limita a memorizzare. `/rdpl game` viene passato a questo comando.

### Chi può usare goto

*comandi*

**Aprire `goto`.** Ogni parte di `/rdplserver` richiede un operatore, livello 3, tranne `intro`, `team` e `round`, che qualsiasi giocatore può eseguire, come li ha il 1.12.2, e `game`, le cui parti portano [livelli propri](#chi-può-usare-game). Le tre forme di `goto` sono l'unica cosa che decide un pack: ognuna porta un livello di permesso proprio che un pack può abbassare, separatamente dalle altre due e dal resto del comando. Un pack che vuole `reset` raggiungibile dai giocatori lo mette su un blocco di comando o in una funzione, che viene eseguita al livello 3.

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

Il valore è il livello di permesso che serve a chi esegue. `3` (operatore) è il predefinito. `2` ammette anche i blocchi di comando, così un pack può mettere un salto su un pulsante o una piastra a pressione senza esporre il resto di `/rdplserver`. `0` lo apre a qualsiasi giocatore. Le tre impostazioni sono indipendenti: ad esempio, `next` aperto ai blocchi di comando per un giro dei villaggi mentre `back` resta riservato agli operatori. Un valore sotto 0 vale 0 e uno sopra 4 vale 4, e a un operatore viene sempre offerto `goto` stesso, qualunque cosa dicano le impostazioni.

`gotoPlaceLevels` sostituisce le tre impostazioni per singoli luoghi, come voci `name=level`, come nell'esempio qui sopra. Il nome è ciò che digiteresti dopo `goto`: uno vanilla come `village` o `mansion`, o un nome registrato con `locateAs` in una voce `imprint`. Il confronto ignora maiuscole e minuscole. Un livello `4` sta sopra l'operatore e chiude quel luogo a tutti, il modo per nascondere un luogo mentre il resto di `goto` è aperto. I passaggi non sono luoghi per `goto`: il viaggio tra passaggi segue le chiavi proprie del passaggio, e `gotoPlaceLevels` non vi si applica.

Una voce imposta un solo livello per tutte e tre le forme di quel luogo. Un luogo non elencato ricade sulle tre impostazioni qui sopra, e un nome non registrato non corrisponde mai. Il completamento con Tab segue le stesse regole, quindi dopo `goto` a chi esegue vengono offerti solo i luoghi in cui può effettivamente essere portato.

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

Il nome del file lo scegli tu, e più file si sommano. Un file aggiunge un comando slash che chiunque sia autorizzato da `permission` può digitare, con argomenti tipizzati, ed esegue una funzione quando viene usato. La funzione viene eseguita come il giocatore che ha digitato il comando, con livello di permesso 2 per i comandi al suo interno e senza output in chat, oppure come server quando il comando arriva dalla console o da un blocco comandi. I comandi vengono aggiunti quando il server registra i suoi comandi.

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

| Chiave            | Obbligatorio                          | Valore                   | Predefinito      | Cosa fa                                                                                                                                                                                                     |
| ----------------- | ------------------------------------- | ------------------------ | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`            | no                                    | testo                    | il nome del file | La parola digitata dopo la barra: lettere minuscole, cifre e trattini bassi. Qualsiasi altro carattere viene registrato nel log e il file ignorato. Lo stesso vale per un nome che usa già un altro comando |
| `runs`            | una di `runs`, `script`, `scriptFile` | id di funzione           | nessuno          | La funzione da eseguire. Un file senza nessuna delle tre viene ignorato e il log lo dice. Una funzione che nessun pacchetto fornisce viene registrata nel log ogni volta che il comando viene usato         |
| `permission`      | no                                    | intero da `0` a `4`      | `2`              | Il livello di permesso richiesto. `0` lascia usarlo a ogni giocatore, `2` ammette anche i blocchi comando, `3` è un operatore. Un numero fuori da `0` a `4` viene registrato nel log e si usa `2`           |
| `args`            | no                                    | lista di oggetti         | nessuno          | Gli argomenti, nell'ordine in cui vengono digitati. Vedi sotto                                                                                                                                              |
| `requires`        | no                                    | lista di id di mod       | nessuno          | Il file viene saltato a meno che ognuno sia caricato. Le voci `config:` e `file:` funzionano come in tutti gli altri punti                                                                                  |
| `script`          | una di `runs`, `script`, `scriptFile` | testo                    | nessuno          | JavaScript inline da eseguire al posto di una funzione                                                                                                                                                      |
| `scriptFile`      | una di `runs`, `script`, `scriptFile` | percorso                 | nessuno          | Un percorso sotto `scripts/` nello stesso namespace, che termina in `.js`                                                                                                                                   |
| `side`            | no                                    | `server` o `client`      | `server`         | `client` crea un comando che gira sul gioco del giocatore, vedi sotto                                                                                                                                       |
| `show`, `hide`    | no                                    | elenco di id di file HUD | nessuno          | Solo `side` `client`: elementi HUD da mostrare o nascondere                                                                                                                                                 |
| `sound`           | no                                    | id dell'evento sonoro    | nessuno          | Solo `side` `client`: suono da riprodurre                                                                                                                                                                   |
| `volume`, `pitch` | no                                    | numero                   | `1.0`            | Solo `side` `client`: come viene riprodotto il suono                                                                                                                                                        |

Un file di comando deve avere esattamente uno tra `runs`, `script` e `scriptFile`, tranne un comando client con `show`, `hide` o `sound`, che non ne richiede nessuno. Un file senza nessuno dei tre viene altrimenti ignorato, e lo stesso vale per uno con più di uno, e il log lo dice. Uno script di comando riceve ogni argomento come variabile con lo stesso nome: un intero per `int`, un numero decimale per `number`, testo per gli altri, e niente quando l'argomento è stato omesso o non è un numero. Nessun argomento può chiamarsi `rdpl` o `sender`, perché lo script riceve anche questi due. `sender.reply(text)` risponde a chi ha usato il comando, `sender.getName()` è il suo nome, `sender.isPlayer()` dice se è un giocatore e `sender.player()` è quel giocatore, oppure niente. Uno script che fallisce, non compila o supera il limite fa rispondere al comando `The command /<name> failed; the server log names the script`, e lo script non viene spento.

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

Gli argomenti sono veri argomenti di comando, quindi il giocatore li vede mentre digita e un valore che non rientra viene rifiutato prima che la funzione venga eseguita. Se si digitano troppo pochi argomenti, o troppi quando l'ultimo non è `text`, appare la riga di uso, come `/giveruby [who] [count] [note]`, con gli argomenti obbligatori tra parentesi angolari e quelli facoltativi tra parentesi quadre. Un valore `string` o `text` che inizia con `@` o contiene uno di `{ } " \` o un a capo viene rifiutato con la riga di uso, così un giocatore non può infilare un selettore o testo di comando extra nella funzione. Un `number` viene passato scritto per esteso in cifre semplici. Prima che la funzione venga eseguita, ogni `$(name)` al suo interno viene sostituito dal valore dell'argomento, riga per riga, e una riga che inizia con `$` perde quel `$`. Un `$(name)` per cui il comando non ha un argomento resta com'è scritto, e il log lo indica quando i comandi vengono caricati. Una funzione che non viene più analizzata correttamente una volta inseriti i valori viene registrata nel log e non viene eseguito nulla.

Un comando client gira sul gioco del giocatore stesso, quindi chiunque può usarlo e `permission` non lo limita. Non può usare `runs`. Uno che condivide il nome di un comando del server scompare dal completamento con Tab dopo un reload, finché il server non invia di nuovo i suoi comandi.

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

Con uno script, lo script viene eseguito per primo, nell'oggetto script del client `rdpl` con `player` e gli argomenti, quindi può usare `rdpl.chat(text)`, `rdpl.stage(tag)`, `rdpl.season()` e `rdpl.weight()`. Un risultato `"cancel"` salta `show`, `hide` e `sound` del file. Un comando server che usa uno qualsiasi tra `show`, `hide`, `sound`, `volume` o `pitch` viene registrato e ignorato. Con `vanillaClients` non ci sono comandi client.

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

| Chiave    | Obbligatorio | Valore                   | Predefinito                                | Cosa fa                                                                                                                                                                                                                           |
| --------- | ------------ | ------------------------ | ------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | sì           | nome del comando         |                                            | Il comando da fermare, scritto senza barra, come `home` o `tp`. Vale anche un alias del comando. Un file senza nome viene ignorato. `rdpl` e `rdplserver` non si possono proteggere e il file viene ignorato con una riga nel log |
| `when`    | no           | oggetto                  | sempre                                     | La protezione blocca il comando solo finché queste condizioni sono vere. Le stesse chiavi di [Quando](08-game-modes.md#quando) di una card                                                                                        |
| `unless`  | no           | oggetto                  | nessuna                                    | La protezione lascia passare il comando finché queste condizioni sono vere, e altrimenti lo blocca. Le stesse chiavi di `when`                                                                                                    |
| `message` | no           | chiave di lingua o testo | il testo di comando sconosciuto di vanilla | Mostrato in rosso al giocatore che viene fermato. Un testo senza spazi che contiene un punto viene letto come chiave di lingua, tutto il resto viene mostrato così com'è                                                          |

Un comando viene bloccato quando `when` è vero, o non è dato, e `unless` non è vero, o non è dato. Un file con nessuna delle due chiavi blocca il comando per tutti, e il log avvisa. Un `when` o `unless` vuoto viene registrato nel log e ignorato. Le protezioni valgono solo per i giocatori: la console e i blocchi comando non vengono mai bloccati, e il log annota ogni blocco con il file, il comando e il giocatore. La prima protezione che blocca un comando è l'unica che parla. Per `unless`, indica la condizione che il giocatore deve soddisfare per usare il comando; per `when`, la condizione in cui il comando è chiuso.

## Da sapere

*riferimento*

- KubeJS e CraftTweaker vengono eseguiti dopo RDPL, quindi le loro modifiche prevalgono comunque.
- Ricette, loot table, progressi e funzioni sono qui i file di dati propri del gioco, quindi `/reload` recepisce una modifica e `/rdpl reload` un file nuovo.
- Quando due pack usano lo stesso nome per qualcosa, vince l'ultimo pack, e il log dice `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`.
- Una voce di script `mod_event` o `hook` che annulla ferma le voci che la seguono, come fa ogni altro evento di script. `stopOnCancel` nella categoria di config `scripts`: `false` le esegue tutte e annulla se una qualunque di esse ha annullato.
- Una struttura già generata resta caricata finché non esci dal mondo.
- Le maiuscole nei nomi dei file contano. Se le maiuscole del tuo file non corrispondono a ciò che il gioco ha chiesto, RDPL lo carica comunque ma ti avvisa, perché su Linux non verrebbe trovato affatto.
- Metti un `pack.png` in `rdploader` per dare un'icona al pack. Senza, viene mostrata l'icona di RDPL.
- La cartella si può spostare o rinominare con l'opzione `rootDirectory` in `config/resourcedatapackloader-common.toml`. Funziona anche un percorso assoluto, e serve un riavvio.
- Un modello che nomina un modello vanilla finito eredita anche le texture di vanilla. I modelli genitore come `cube_all` e `cross` prendono le loro texture dal modello che li nomina e vanno bene.
- La telemetria del gioco è disattivata finché `privacy` nella categoria `tweaks` è `true`, come lo è per impostazione predefinita: nessun evento di telemetria viene inviato o registrato. Con `privacy` a `false`, il gioco invia la telemetria come di consueto.
- L'avviso a comparsa della chat sicura è nascosto per impostazione predefinita tramite `hiddenToasts`, quindi unirsi a un server che non impone la chat sicura non mostra nulla. Il suo id, `unsecure_server_warning`, compare prima che arrivi l'elenco di un server, quindi decide l'impostazione `hiddenToasts` di ciascun giocatore.
- Un'opzione di pack modificata viene ricordata dal mondo che cambia; quando la modifica lascia non registrato un contenuto che il mondo possiede, il mondo viene salvato nella cartella `backups` del gioco prima di essere riaperto, e resta chiuso se quel backup fallisce.

## Quando qualcosa non funziona

*riferimento*

**Controlla prima `logs/rdpl.log`.** Tutto ciò che fa RDPL finisce lì anziché nel log principale. Progressi, loot table, ricette, funzioni, strutture e ogni elemento di contenuto vengono registrati con il pack di provenienza, e tutto ciò che è malformato viene registrato con il motivo.

**Gli errori vengono segnalati agli operatori.** Quando un pack causa un errore durante il caricamento o l'esecuzione (un file che non si interpreta, uno script che fallisce, una ricetta o una loot table malformata), ogni operatore online (livello di permesso 2 o superiore) riceve una sola riga in chat: "<pack> ha avuto degli errori, controlla rdpl.log per maggiori informazioni". Un operatore offline la riceve al suo prossimo accesso. Ogni pack viene segnalato una volta per ricaricamento, e la stessa riga finisce in `logs/latest.log` poco dopo l'avvio del server. La riga indica quale pack controllare; `rdpl.log` spiega cosa non va.

**Texture e altre risorse sono diverse.** Vengono richieste troppo spesso per essere registrate una per una, quindi `/rdpl unused` elenca invece i file dei tuoi pack che nessuno ha richiesto. Eseguilo quando il gioco ha finito di caricarsi. Un file con il percorso giusto viene sempre richiesto, quindi ciò che compare in elenco è di solito un errore di battitura, ma tieni presente che alcuni file si caricano solo quando servono, come le lingue diverse da quella in cui giochi.

**Uno zip senza una directory `assets` o `data` al suo interno viene saltato,** e lo stesso vale per qualsiasi cartella in `rdploader`, e il log lo dice. Uno zip il cui livello superiore è una sola cartella che le avvolge viene saltato allo stesso modo.

**`/rdpl which minecraft:textures/block/stone.png`** ti dice esattamente quale pack serve un file e cosa sta oscurando.

**Un pack scritto per 1.12.2 viene letto tramite il port in avanti.** Vedi [Pack scritti per 1.12.2](02-how-packs-work.md#pack-scritti-per-1122); il log nomina ogni file che ha spostato, omesso o non ha potuto portare.

## Bonus: ritocchi vanilla

*riferimento*

Piccole modifiche al comportamento di vanilla, ciascuna attivabile nella categoria di configurazione `tweaks`.

| Opzione                | Predefinito | Cosa fa                                                                                                                                                                                                                        |
| ---------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `promptLeafDecay`      | `true`      | `true`: le foglie che perdono il loro albero decadono entro un secondo. `false`: aspettano i tick casuali, come nel vanilla                                                                                                    |
| `lenientPaths`         | `true`      | `true`: i sentieri si possono creare sotto un blocco e restano lì quando ne viene posato uno sopra. `false`: un sentiero con un blocco posato sopra torna terra, come nel vanilla                                              |
| `unbreakableSpawners`  | `false`     | `true`: i generatori di mostri non si possono estrarre né far saltare. La modalità creativa continua a rimuoverli. Serve un riavvio. `false`: si estraggono e si fanno saltare come nel vanilla                                |
| `experimentalWarning`  | `false`     | `true`: mostra l'avviso delle impostazioni sperimentali del gioco quando un mondo viene creato o aperto. `false`: l'avviso riceve la risposta come se avessi cliccato su procedi                                               |
| `privacy`              | `true`      | `true`: disattiva la telemetria del gioco; vedi [Da sapere](#da-sapere). `false`: la telemetria resta com'è nel gioco                                                                                                          |
| `hideRecipeBookButton` | `false`     | `true`: toglie il pulsante del ricettario dalle schermate dell'inventario e del banco da lavoro e tiene lì chiuso il pannello del ricettario. `false`: il pulsante e il pannello funzionano come di consueto                   |
| `darkSplash`           | `true`      | `true`: schermata di caricamento scura con il logo del pack loader; l'opzione Logo monocromatico del gioco viene attivata per il prossimo avvio. `false`: la schermata di caricamento viene disegnata come la disegna il gioco |

Altre quattro stanno nella categoria `content` anziché in `tweaks`:

| Opzione                      | Predefinito | Cosa fa                                                                                                                                                             |
| ---------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`         | Quanto cresce in altezza il cactus vanilla                                                                                                                          |
| `caneMaxHeight`              | `3`         | Quanto cresce in altezza la canna da zucchero vanilla                                                                                                               |
| `fluidRules`                 | `true`      | `true`: legge `fluid_rules/*.json`, che collegano reazioni ad acqua e lava vanilla. `false`: quei file non vengono letti, e acqua e lava vanilla non hanno reazioni |
| `fluidReactionsPerChunk`     | `16`        | Punti di reazione che un chunk può spendere per tick. Una modifica di blocco costa 1, una funzione 4 e un'esplosione 16                                             |
| `fluidReactionsPerDimension` | `256`       | Punti di reazione che una dimensione può spendere per tick, su tutti i suoi chunk                                                                                   |
| `fluidWatched`               | `4096`      | Massimo di contatti di fluido tenuti sotto controllo per dimensione, per le reazioni trattenute dal budget o impostate a ricontrollare a un intervallo              |
| `shovelPaths`                | `true`      | `true`: una pala trasforma i blocchi contrassegnati con `behavesAs` path in un sentiero, e accovacciarsi ne ripristina uno. `false`: una pala non ne fa sentieri    |
| `hoeTilling`                 | `true`      | `true`: una zappa ara i blocchi contrassegnati con `behavesAs` till. `false`: una zappa non li ara                                                                  |

**Nulla di tutto ciò raggiunge un pack.** Queste opzioni cambiano soltanto il cactus, la canna, le foglie e i sentieri di Minecraft. Un blocco che il tuo pack definisce con `"type": "cane"` porta la propria sezione `growth` e cresce all'altezza che gli hai dato, qualunque altra cosa sia installata.

### Generatori di mostri infrangibili

*bonus: ritocchi vanilla*

`unbreakableSpawners` dà al blocco generatore di mostri i valori della roccia di fondo, una durezza infrangibile e una resistenza alle esplosioni che nulla sopravvive. Un giocatore non può estrarne uno per quanto buono sia il piccone, e né i creeper, né il TNT, né un'entità del pack che `explodes` ne porteranno via uno. La modalità creativa continua a rimuoverli, esattamente come rimuove ancora la roccia di fondo, così l'autore di un pack non resta mai chiuso fuori dalla propria costruzione. Richiede un riavvio, perché i valori del blocco sono impostati mentre si registra.

**È il blocco, non il generatore di mostri.** Non esiste un interruttore per singolo generatore di mostri. L'opzione cambia `minecraft:spawner` stesso, quindi riguarda tutti i generatori di mostri del mondo insieme: le strutture vanilla che ne posano uno, quelli che posa una mod e quelli che posano i tuoi pack. Un generatore di mostri dentro uno dei tuoi template `.nbt`, posato da una voce `imprint`, è un normale blocco generatore di mostri con la propria entità blocco, quindi è coperto nel momento in cui l'opzione è `true`.

## Chiavi non riportate

*riferimento*

Ciò che un pack 1.12.2 può scrivere e questa versione non legge, e perché. Un pack che ne scrive una si carica comunque; la chiave non fa nulla. Una riga che dice *non ancora riportata* è stata aggiunta al 1.12.2 dopo il port di quella parte ed è ancora da riportare. Ogni altra riga non può, o non deve, essere riportata su questo motore. La tabella viene tenuta aggiornata man mano che le linee avanzano.

`<namespace>/blocks/*.json`

```json
{
  "type": "basic",
  "meta": 0,
  "oreDict": "oreRuby",
  "modelMeta": 0,
  "variants": { "ruby_ore": { "hardness": 3.0 } }
}
```

`<namespace>/biomes/*.json`

```json
{
  "id": 5,
  "baseHeight": 0.2,
  "heightVariation": 0.1
}
```

`<namespace>/dimensions/*.json`

```json
{
  "id": 7,
  "suffix": "_ruby",
  "keepLoaded": true
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "rubicHeightLimit": 512,
    "regionCacheLimit": 64,
    "deepRavines": true,
    "oreVeins": true,
    "readCofhWorldFiles": true,
    "loadingScreenPercent": true,
    "disableOptimizations": true,
    "fixTinkersModelErrors": true,
    "modernChestPlacement": false
  }
}
```

`<namespace>/entities/*.json`

```json
{
  "entity": "minecraft:cow",
  "galacticraft": true
}
```

`<namespace>/overrides/<target>/<name>.json`

```json
{
  "harvestTool": "shears"
}
```

`<namespace>/villagers/*.json`

```json
{
  "careers": ["farmer"]
}
```

`<namespace>/trades/*.json`

```json
{
  "trades": [
    { "profession": "minecraft:farmer", "career": "farmer", "buy": { "item": "minecraft:wheat" }, "sell": { "item": "minecraft:emerald" } }
  ]
}
```

`<namespace>/gamerules/*.json`

```json
{
  "minecraft:overworld": { "gameLoopFunction": "mypack:tick" }
}
```

`<namespace>/biomes/*.json`

```json
{
  "placement": { "villageSpawn": true }
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "oreDictionary": true,
    "disableOverrides": false,
    "tolerateMissingInAdvancements": true,
    "terrainWorldTypes": ["default"],
    "terrainWorldTypesAreBlacklist": false,
    "pregenKeepLoaded": true,
    "pregenPauseAbove": 90,
    "pregenMillisPerRound": 50,
    "pregenRelightSays": "Relighting",
    "hurryWritesAbove": 100,
    "rubicWorldDimensions": ["minecraft:overworld"],
    "rubicWorldDimensionsAreBlacklist": false,
    "verticalCubeLoadDistance": 8,
    "cubeGCInterval": 20,
    "cubeGenMillisPerRound": 20,
    "cubesSentPerTick": 25
  }
}
```

| Chiave                                                                                                                                                              | Dove                                                                                              | Perché                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`                                                                                                                                                              | blocchi, oggetti, worldgen, drop dei blocchi                                                      | Gli id non portano metadati dopo la flattening. Il port fa passare ogni `name:meta` per i data fixer del gioco e scarta la chiave                                                                                                                                                                                                                                                                   |
| `oreDict`                                                                                                                                                           | blocchi, oggetti, fornace, combustibili, filtri di deposito delle entità                          | L'ore dictionary non esiste più. Il port lo trasforma in `tags` sui tag di convenzione, e quello di un combustibile o di una voce di filtro di deposito in `tag`                                                                                                                                                                                                                                    |
| `galacticraft`                                                                                                                                                      | varianti di entità                                                                                | Per questa versione non esiste Galacticraft. L'equivalente per Ad Astra è l'oggetto `adastra` di una variante e il blocco `adastra` di una dimensione, vedi Razzi di Ad Astra e Pianeti di Ad Astra                                                                                                                                                                                                 |
| `oreDictionary`                                                                                                                                                     | impostazioni                                                                                      | L'ore dictionary non esiste più, quindi non restano file dell'ore dictionary da disattivare. Ne fanno le veci i tag, e il port li scrive dall'`oreDict` di un pack                                                                                                                                                                                                                                  |
| `modelMeta`                                                                                                                                                         | blocchi                                                                                           | I modelli sono generati per variante, quindi non ci sono metadati con cui associarli                                                                                                                                                                                                                                                                                                                |
| `disableOverrides`, `tolerateMissingInAdvancements`                                                                                                                 | impostazioni                                                                                      | Un data pack sostituisce una ricetta o un progresso vanilla distribuendone uno con lo stesso nome                                                                                                                                                                                                                                                                                                   |
| `#CONSTANT` nomi di oggetti                                                                                                                                         | ricette                                                                                           | Le costanti delle ricette vivevano nel `_constants.json` di una mod 1.12.2, che nessun pack porta e nessuna mod di questa versione ha. Indica l'oggetto o il tag che la costante rappresentava                                                                                                                                                                                                      |
| `harvestTool` diverso da `pickaxe`, `axe`, `shovel`, `hoe` e `sword`                                                                                                | override delle proprietà                                                                          | Qui gli strumenti estraggono per tag dei blocchi, e solo quei cinque ne hanno uno. Una classe di strumento inventata da una mod 1.12.2 non ha alcun tag da scrivere, quindi gli strumenti del blocco vengono lasciati stare e il log lo dice                                                                                                                                                        |
| `careers`                                                                                                                                                           | villici                                                                                           | Dal 1.14 non esistono più le carriere, quindi ogni carriera diventa un file di villico a sé                                                                                                                                                                                                                                                                                                         |
| `career`                                                                                                                                                            | scambi, entità                                                                                    | Niente carriere; indica la professione stessa. Uno scambio che nomina una professione vanilla 1.12.2 con la sua carriera va alla professione in cui quella carriera si è trasformata                                                                                                                                                                                                                |
| `gameLoopFunction`                                                                                                                                                  | regole di gioco                                                                                   | La regola di gioco non esiste più; il tag di funzione `#minecraft:tick` esegue una funzione a ogni tick, e il port ne scrive una                                                                                                                                                                                                                                                                    |
| `id`                                                                                                                                                                | biomi, dimensioni                                                                                 | Biomi e dimensioni sono noti dalla loro resource location, mai da un numero                                                                                                                                                                                                                                                                                                                         |
| `suffix`, `keepLoaded`                                                                                                                                              | dimensioni                                                                                        | La cartella di salvataggio segue il nome della dimensione. Solo l'overworld ha chunk di spawn, quindi una dimensione che deve restare caricata prende un `forceload`                                                                                                                                                                                                                                |
| `baseHeight`, `heightVariation`                                                                                                                                     | biomi                                                                                             | L'altezza del terreno appartiene alle impostazioni del rumore, non al bioma                                                                                                                                                                                                                                                                                                                         |
| `placement.villageSpawn`                                                                                                                                            | biomi                                                                                             | I villici arrivano con la struttura del villaggio stessa                                                                                                                                                                                                                                                                                                                                            |
| `rubicWorld`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist`, `verticalCubeLoadDistance`, `cubeGCInterval`, `cubeGenMillisPerRound`, `cubesSentPerTick` | mondi rubic                                                                                       | Il mondo rubic era il modo del 1.12.2 per superare un mondo di 256 blocchi. Qui `minHeight` e `maxHeight` di una dimensione ne stabiliscono la dimensione e il sistema dei chunk la trasmette                                                                                                                                                                                                       |
| `rubicHeightLimit`                                                                                                                                                  | mondi rubic                                                                                       | Il tetto di altezza del mondo rubic se n'è andato con esso; `minHeight` e `maxHeight` di una dimensione ne stabiliscono invece la dimensione, senza un tetto separato da alzare                                                                                                                                                                                                                     |
| `regionCacheLimit`                                                                                                                                                  | mondi rubic                                                                                       | La sua cache dei file di regione aperti di un mondo rubic se n'è andata con il mondo rubic; il sistema dei chunk qui gestisce i propri file                                                                                                                                                                                                                                                         |
| `deepRavines`, `oreVeins`                                                                                                                                           | il mondo profondo                                                                                 | Il terreno proprio del motore scende già sotto y 0, con canyon e grandi filoni di minerale propri                                                                                                                                                                                                                                                                                                   |
| un `fixedBiome` numerato oltre 39 in un `generatorOptions` customized                                                                                               | impostazioni                                                                                      | Indica un bioma che questa versione non sa associare                                                                                                                                                                                                                                                                                                                                                |
| `terrainWorldTypes`, `terrainWorldTypesAreBlacklist`                                                                                                                | impostazioni                                                                                      | Qui i tipi di mondo sono preset di mondo, e un template del mondo nomina il proprio                                                                                                                                                                                                                                                                                                                 |
| `lake` e `dungeon` in un testo superpiatto                                                                                                                          | impostazioni, dimensioni                                                                          | Il gioco non ha laghi d'acqua dal 1.18, e solo waterLakeChance dell'overworld li riporta. I dungeon in un mondo piatto arrivano con `decoration` e non da soli                                                                                                                                                                                                                                      |
| `inherit` come sorgente `biomes` di una dimensione `flat` o `void`                                                                                                  | dimensioni                                                                                        | Un generatore piatto contiene un solo bioma, quindi una tale dimensione prende quello che il suo testo superpiatto nomina, o plains                                                                                                                                                                                                                                                                 |
| un'altra dimensione definita nel codice da un'altra mod in `flatBedrockDimensions` o `voidWorldDimensions`                                                          | impostazioni                                                                                      | Roccia di fondo e vuoto sono scritti nel preset di mondo generato, nei file di dimensione propri di un pack e, per una dimensione che un'altra mod definisce in un file di dimensione sotto `data/<namespace>/dimension`, in un override generato di quel file. Una dimensione che un'altra mod crea nel codice è fuori portata: RDPL registra un avviso che la nomina e ne lascia stare il terreno |
| il tipo di mondo di una mod, o `debug_all_block_states`, come `worldType`                                                                                           | impostazioni                                                                                      | I tipi di mondo ora sono preset di mondo, e il mondo modellato è costruito sul rumore predefinito del gioco, large biomes, amplified o flat. Un mondo debug non ha un terreno da modellare                                                                                                                                                                                                          |
| `pregenKeepLoaded`, `pregenPauseAbove`, `pregenMillisPerRound`, `pregenRelightSays`, `hurryWritesAbove`                                                             | pregenerazione                                                                                    | Regolavano lo scrittore di chunk e il passaggio di illuminazione del 1.12.2. Il sistema dei chunk qui illumina la terra mentre la crea e scrive con tempi propri                                                                                                                                                                                                                                    |
| `readCofhWorldFiles`                                                                                                                                                | impostazioni                                                                                      | CoFH World e il suo formato di file proprio non esistono su questo motore. Tradurre quei file in un pack, come il 1.12.2 già raccomandava, resta la via per passare                                                                                                                                                                                                                                 |
| `name:meta` in `villagePathLamp*`                                                                                                                                   | villaggi                                                                                          | Gli id non portano metadati, quindi un blocco lampione si scrive con il suo stato tra parentesi quadre, e i dati del blocco tra parentesi graffe si leggono ancora                                                                                                                                                                                                                                  |
| `harvestTool` che nomina `shears` o una classe di strumento di una mod                                                                                              | blocchi                                                                                           | Qui uno strumento legge i tag dei blocchi, non il nome di una classe, quindi nulla risponde a un nome simile. Indica il tag di blocco proprio dello strumento della mod sotto i `tags` della variante                                                                                                                                                                                               |
| l'etichetta di scheda di un'altra mod in `creativeTab`                                                                                                              | blocchi, oggetti, fluidi                                                                          | Una scheda ora è nota dal suo id, quindi un'etichetta semplice viene letta come una scheda del pack stesso. Indica la scheda della mod con il suo id, come `modid:main`                                                                                                                                                                                                                             |
| `modernChestPlacement`                                                                                                                                              | ritocchi vanilla                                                                                  | Il gioco accoppia i bauli così dal 1.13: un baule si unisce a un baule singolo accanto solo quando entrambi guardano nella stessa direzione, e stare accovacciati lo mantiene singolo                                                                                                                                                                                                               |
| `loadingScreenPercent`                                                                                                                                              | impostazioni                                                                                      | La schermata di caricamento del mondo del gioco mostra già quanta parte dell'area di spawn è pronta                                                                                                                                                                                                                                                                                                 |
| `disableOptimizations`                                                                                                                                              | impostazioni                                                                                      | Disattivava le ottimizzazioni di pregenerazione e generazione del 1.12.2, scritte per quel motore e senza controparte qui                                                                                                                                                                                                                                                                           |
| `fixTinkersModelErrors`                                                                                                                                             | impostazioni                                                                                      | Metteva a tacere gli errori di modello che le versioni 1.12.2 di Tinkers' Construct e Construct's Armory registravano per ogni strumento, parte e pezzo di armatura. La correzione arrivava dentro quelle versioni, quindi qui non c'è nulla su cui agire                                                                                                                                           |
| criteri `achievement.`                                                                                                                                              | punteggio, funzioni                                                                               | Gli achievement sono diventati progressi, che non tengono alcun punteggio da contare. Un criterio `stat.` viene letto come la statistica in cui si è trasformato                                                                                                                                                                                                                                    |
| `toggledownfall`, `stats`                                                                                                                                           | funzioni                                                                                          | I comandi non esistono più. `weather` indica il tempo da impostare, ed `execute store` conserva il risultato di un comando                                                                                                                                                                                                                                                                          |
| `gamerule gameLoopFunction`, e una regola di gioco inventata da un pack                                                                                             | funzioni                                                                                          | Il gioco decide quali regole di gioco esistono. Il port trasforma il `gameLoopFunction` di un file di regole di gioco nel tag `#minecraft:tick`, ma una riga di comando che lo imposta viene lasciata perché la rimuovi tu                                                                                                                                                                          |
| un nome con il valore di dati `-1` o `*` che è diventato più blocchi o oggetti                                                                                      | funzioni: `clear`, `testforblock`, `execute ... detect`, `fill ... replace`, `clone ... filtered` | Un test nomina ora un solo blocco o oggetto. Indica quello voluto, o un tag come `#minecraft:wool`                                                                                                                                                                                                                                                                                                  |
| uno stato di blocco scritto come coppie `name=value` che non è l'intero stato 1.12.2 del blocco, e un valore di dati su un blocco o oggetto di un'altra mod         | funzioni                                                                                          | I data fixer conoscono solo stati 1.12.2 interi, e i metadati di un'altra mod non hanno un nome flattened a cui andare                                                                                                                                                                                                                                                                              |
| le particelle `footstep` e `take`, `locate Temple`, `spreadplayers` con più di un bersaglio                                                                         | funzioni                                                                                          | Le particelle non esistono più, un tempio ora è quattro strutture, e `spreadplayers` prende un solo argomento bersaglio                                                                                                                                                                                                                                                                             |

[Indice](../../HOWTO.md#italiano) · [← Precedente](10-other-mods.md)
