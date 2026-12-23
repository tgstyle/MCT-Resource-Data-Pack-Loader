[Indice](../../HOWTO.md#italiano) · [← Precedente](03-blocks-and-items-1.md) · [Successivo →](04-crafting-loot-and-trade.md)

## Fluidi

*blocchi e oggetti*

`<namespace>/fluids/*.json`

Il percorso del file è il nome di registro del blocco del fluido. `name` dà il nome al fluido stesso, al suo secchio e alle sue chiavi lang, ed è il percorso del file a meno che il file non lo imposti.

```json
{
  "name": "molten_ruby",
  "still": "mypack:block/molten_ruby_still",
  "flow": "mypack:block/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:block/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "requires": ["mypack"],
  "block": {
    "material": "lava",
    "flammability": 0,
    "fireSpread": 0,
    "quantaPerBlock": 8,
    "potions": ["minecraft:wither,200,0"]
  }
}
```

| Chiave        | Obbligatorio | Valore                                  | Predefinito                         | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------- | ------------ | --------------------------------------- | ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | no           | stringa                                 | il nome del file                    | Il nome di registro del fluido e del suo secchio (`<name>_bucket`); il blocco mantiene il percorso del file                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `still`       | no           | percorso della texture                  | acqua vanilla ferma                 | Texture per il fluido fermo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `flow`        | no           | percorso della texture                  | acqua vanilla in movimento          | Texture per il fluido in movimento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `color`       | no           | colore esadecimale                      | nessuno                             | Tinta applicata a quelle texture. Sulle texture predefinite dell'acqua viene moltiplicata per il blu dell'acqua di 1.12.2, quindi un colore scelto per 1.12.2 appare uguale qui                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `bucket`      | no           | booleano                                | `true`                              | `true`: registra un secchio per esso. `false`: non ne registra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `luminosity`  | no           | da 0 a 15                               | `0`                                 | Luce emessa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `density`     | no           | intero                                  | `1000`                              | Negativo galleggia verso l'alto, come un gas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `temperature` | no           | intero, kelvin                          | `300`                               | L'acqua è 300, la lava 1300                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `viscosity`   | no           | intero                                  | `1000`                              | Quanto lentamente scorre: il fluido avanza una volta ogni viscosity / 200 tick. L'acqua è 1000, la lava 6000                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `gaseous`     | no           | booleano                                | `false`                             | `true`: trattato come un gas. `false`: non lo è                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `creativeTab` | no           | nome di scheda                          | nessuno                             | La scheda in cui compare il secchio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `rarity`      | no           | `common`, `uncommon`, `rare`, `epic`    | `common`                            | La rarità del fluido. Un colore della chat non viene accettato qui: registra "Unknown rarity" e si usa `common`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `overlay`     | no           | percorso della texture                  | nessuno                             | Texture disegnata su un lato del fluido che poggia contro una faccia solida, come il vetro. RDPL non aggiunge una voce all'atlas per essa: tienila sotto `textures/block/`, oppure aggiungila all'atlas dei blocchi nel pack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `fillSound`   | no           | nome del suono                          | il suono di riempimento del secchio | Riprodotto quando il fluido viene raccolto. Un suono che non esiste viene registrato nel log e si usa quello predefinito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `emptySound`  | no           | nome del suono                          | il suono di svuotamento del secchio | Riprodotto quando il fluido viene versato, con lo stesso ripiego                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `isFinite`    | no           | booleano                                | nessuno                             | Non fa nulla su questa versione e registra un avviso nel log                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `block`       | no           | oggetto JSON                            |                                     | Il blocco del fluido. `material` (`water`): `water` si può nuotare e ci si può annegare, fa galleggiare le barche, spegne le creature in fiamme, mantiene umida la terra zappata e evapora se versata nel Nether; `lava` dà fuoco a ciò che vi sta dentro, non si può nuotare né annegarvi e usa i suoni del secchio di lava; qualsiasi altro materiale non fa nulla di tutto ciò. `flammability` (`0`) e `fireSpread` (`0`): con quanta facilità il fuoco consuma il blocco e si propaga da esso. `quantaPerBlock` (`0`, letto come 8): fin dove scorre da una sorgente, un blocco in meno del numero come in 1.12.2; i fluidi qui arrivano a 1, 2, 3 o 7 blocchi, quindi 4 e 5 scorrono per 3 blocchi e 6 e oltre per 7. `potions` (nessuno, un elenco di effetti dati a ciò che vi sta dentro, ciascuno scritto `potion,duration,amplifier` con una quarta parte facoltativa `true` per uno ambientale) |
| `requires`    | no           | elenco di id di mod o namespace di pack | nessuno                             | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

### Flusso

I tasti di flusso stanno in `block`, accanto a `material`. Una chiave omessa mantiene il valore del fluido, quindi un fluido senza nessuna di esse scorre come scorre oggi.

```json
{
  "name": "acid",
  "block": {
    "material": "lava",
    "flowTicks": 10,
    "spread": 5,
    "infinite": false,
    "byDimension": [
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true }
    ]
  }
}
```

| Chiave        | Obbligatorio | Valore            | Predefinito         | Cosa fa                                                                                                                                                                                |
| ------------- | ------------ | ----------------- | ------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | no           | intero, 1 o più   | da `viscosity`      | Tick tra un passo di flusso e il successivo. Ha la precedenza su `viscosity` solo per il flusso                                                                                        |
| `spread`      | no           | intero, da 1 a 15 | da `quantaPerBlock` | Blocchi che una sorgente raggiunge lateralmente. Ha la precedenza su `quantaPerBlock`. Le versioni moderne si fermano a 7 e registrano un avviso                                       |
| `infinite`    | no           | booleano          | `false`             | `true`: due sorgenti accanto a un blocco che scorre, con un solido o una sorgente oltre, creano una nuova sorgente. `false`: questo non accade                                         |
| `infiniteIn`  | no           | oggetto           | nessuno             | `biomes` e/o `dimensions`: dove due sorgenti accanto a un blocco che scorre creano una nuova sorgente anche quando `infinite` è `false`. Si aggiunge a `infinite`, non lo rimuove mai  |
| `byDimension` | no           | elenco di righe   | nessuno             | Vince la prima riga i cui `dimensions` corrispondono. Ogni riga richiede `dimensions` e può impostare `flowTicks`, `spread` e `infinite`. Una chiave omessa torna al valore del fluido |

### Creature

Le chiavi delle creature stanno in `block.creatures` e si applicano alle entità viventi nel fluido. Una chiave omessa mantiene ciò che il materiale del fluido fa oggi.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Chiave        | Obbligatorio | Valore             | Predefinito                                                        | Cosa fa                                                                                                                                                                                                                                                                     |
| ------------- | ------------ | ------------------ | ------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | no           | decimale           | nessuno, 4 sulla lava                                              | Danno a ogni tick `damageEvery`. Su un materiale lava, impostare `damage` o `fireSeconds` disattiva la bruciatura di lava integrata, quindi queste chiavi decidono da sole                                                                                                  |
| `damageEvery` | no           | intero, 1 o più    | `20`                                                               | Tick tra un colpo e l'altro, contati sul contatore di tick dell'entità                                                                                                                                                                                                      |
| `damageType`  | no           | stringa            | `generic`                                                          | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` o `generic`. Su 1.12.2 qualsiasi altro nome costruisce una fonte di danno con quel nome. Le versioni moderne accettano un id di tipo di danno, e un id sconosciuto registra un errore e usa `generic` |
| `fireSeconds` | no           | intero, 0 o più    | `0`, o 15 sulla lava                                               | Mette l'entità in fiamme per questo numero di secondi. Le entità immuni al fuoco lo saltano                                                                                                                                                                                 |
| `drown`       | no           | booleano           | `true` sull'acqua, altrimenti `false`                              | `true`: l'aria si esaurisce con la testa nel fluido, e compare la barra dell'aria. `false`: non succede                                                                                                                                                                     |
| `swim`        | no           | booleano           | `true` sull'acqua, altrimenti `false`                              | `true`: movimento di nuoto. Spegne anche il fuoco e azzera la distanza di caduta, come fa l'acqua. `false`: non succede                                                                                                                                                     |
| `push`        | no           | decimale, 0 o più  | la spinta del flusso dell'acqua sull'acqua, altrimenti disattivata | Spinge l'entità lungo il flusso con questa scala. `0` è disattivato                                                                                                                                                                                                         |
| `drag`        | no           | decimale, da 0 a 1 | nessuno                                                            | Moltiplica il movimento dell'entità a ogni tick. `0.6` dà una lentezza simile alla lava su ogni versione                                                                                                                                                                    |

### Oggetti a terra

Le chiavi degli oggetti stanno in `block.items` e si applicano agli oggetti a terra che giacciono nel fluido. Una chiave omessa mantiene ciò che il materiale del fluido fa oggi.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| Chiave     | Obbligatorio | Valore                  | Predefinito                           | Cosa fa                                                                                                        |
| ---------- | ------------ | ----------------------- | ------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| `burn`     | no           | booleano                | `true` sulla lava, altrimenti `false` | `true`: danno da bruciatura finché l'oggetto non viene distrutto. `false`: nessun danno da bruciatura          |
| `dissolve` | no           | decimale, da 0 a 1      | `0`                                   | Probabilità a ogni controllo che l'oggetto venga distrutto. Un controllo a ogni tick in cui l'oggetto si muove |
| `immune`   | no           | elenco di id di oggetti | nessuno                               | Oggetti che bruciatura e dissoluzione lasciano stare. Deriva e galleggiamento li muovono comunque              |
| `drift`    | no           | decimale                | nessuno                               | Spinta extra lungo il flusso. Un fluido fermo non ha flusso, quindi la deriva lì non fa nulla                  |
| `buoyancy` | no           | decimale                | nessuno                               | Aggiunto al movimento verso l'alto a ogni tick. `0.05` batte la gravità                                        |

Su 26.1.2, un oggetto a terra affonda in un fluido quando non è impostata nessuna chiave. Vedi Note sulla versione.

### Reazioni

Le reazioni stanno in `block.reactions` come elenco di regole. Una regola cerca un blocco o un fluido a contatto con il fluido e cambia qualcosa quando ne trova uno. Le regole vengono provate nell'ordine dell'elenco, e al massimo una regola scatta per controllo. Una regola che non supera la sua `chance` lascia provare la successiva.

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt" },
      { "touching": "minecraft:tnt", "explosion": { "power": 4, "fire": false, "grief": true, "at": "touching" }, "source": "minecraft:air", "flowing": "minecraft:air" },
      { "touching": ["#minecraft:logs", "minecraft:hay_block"], "becomes": "minecraft:air", "chance": 0.1, "interval": 200, "drops": false }
    ]
  }
}
```

Gli id dei blocchi in questi esempi sono nomi moderni.

```json
{
  "touching": "minecraft:water",
  "becomes": "minecraft:cobblestone",
  "function": {
    "runs": "mypack:steam_puff",
    "scriptFile": "scripts/steam.js",
    "args": { "volume": 0.4 }
  }
}
```

| Chiave         | Obbligatorio | Valore                                                         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                      |
| -------------- | ------------ | -------------------------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`     | sì           | id di blocco, id di fluido, `#tag`, oppure un elenco di questi | nessuno     | Il blocco o il fluido che la regola cerca. Un id di fluido corrisponde sia alla sua sorgente sia ai suoi blocchi che scorrono. Una voce che non indica nulla registra un errore, e una regola senza voce utilizzabile viene scartata                                                                                                                                                                                         |
| `faces`        | no           | elenco di `down`, `up`, `north`, `south`, `west`, `east`       | tutte e sei | Quali lati del fluido contano. Vince la prima corrispondenza in quell'ordine                                                                                                                                                                                                                                                                                                                                                 |
| `chance`       | no           | decimale, da 0 a 1                                             | `1`         | Tirata a ogni controllo. Un fallimento lascia provare la regola successiva                                                                                                                                                                                                                                                                                                                                                   |
| `interval`     | no           | intero, 20 o più                                               | disattivato | Ricontrolla un contatto stabile ogni tot tick. Senza, una pozza ferma non reagisce affatto; vedi le note sotto                                                                                                                                                                                                                                                                                                               |
| `becomes`      | no           | stato del blocco                                               | nessuno     | In cosa diventa il blocco toccato                                                                                                                                                                                                                                                                                                                                                                                            |
| `drops`        | no           | booleano                                                       | `false`     | `true`: il blocco toccato lascia cadere i suoi oggetti quando `becomes` lo sostituisce. `false`: non li lascia cadere                                                                                                                                                                                                                                                                                                        |
| `source`       | no           | stato del blocco                                               | nessuno     | In cosa diventa questo punto quando è una sorgente. `minecraft:air` consuma il fluido                                                                                                                                                                                                                                                                                                                                        |
| `flowing`      | no           | stato del blocco                                               | nessuno     | In cosa diventa questo punto quando scorre                                                                                                                                                                                                                                                                                                                                                                                   |
| `explosion`    | no           | oggetto JSON                                                   | nessuno     | Un'esplosione. `power` (un float sopra 0, obbligatorio), `fire` (`false`), `grief` (`true`), `at` (`touching` o `self`, predefinito `touching`). Con `grief` su `false` danneggia le entità e lascia intatti i blocchi                                                                                                                                                                                                       |
| `sound`        | no           | id di suono                                                    | nessuno     | Riprodotto nel punto                                                                                                                                                                                                                                                                                                                                                                                                         |
| `particles`    | no           | nome di particella                                             | nessuno     | Inviata dal server nel punto                                                                                                                                                                                                                                                                                                                                                                                                 |
| `function`     | no           | id di funzione o oggetto                                       | nessuno     | Eseguita nel punto, nella sua dimensione, con livello di permesso 2, senza output. La forma a oggetto accetta `runs`, `script` o `scriptFile`, `args` e `include`, tutti facoltativi. Prima parte la funzione, poi lo script, con `pos` e `state` associati, come in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Uno script che fallisce viene registrato nel log e non cambia nulla |
| `dimensions`   | no           | elenco di nomi di dimensione                                   | qualsiasi   | La regola viene provata solo in queste dimensioni. Gli stessi nomi di `byDimension`                                                                                                                                                                                                                                                                                                                                          |
| `environments` | no           | elenco di nomi di ambiente                                     | qualsiasi   | La regola viene provata solo dove uno di questi ambienti è attivo sul fluido. Quando è impostato anche `dimensions`, devono corrispondere entrambi                                                                                                                                                                                                                                                                           |

Una regola senza nessuno di `becomes`, `source`, `flowing`, `explosion`, `sound`, `particles` o `function` viene scartata con un errore.

Una pozza ferma non reagisce a meno che una regola non imposti `interval`. Senza, una regola viene controllata quando il fluido scorre, viene piazzato o un vicino cambia, il che basta per un blocco messo contro una pozza. Con `interval`, il server trova i contatti stabili con il tick casuale e li tiene in una lista di controllo, ricontrollando ciascuno ogni `interval` tick finché il contatto non scompare. Un contatto già presente quando il mondo si carica viene trovato dopo circa 1365 tick (68 secondi) in media. I tick casuali richiedono un giocatore vicino, e un `randomTickSpeed` di 0 blocca la ricerca. La lista di controllo non viene salvata, quindi la ricerca riparte dopo un riavvio.

Le reazioni attingono a un budget che si azzera a ogni tick: 16 punti per chunk e 256 per dimensione per impostazione predefinita, entrambi impostati nella config. Una modifica di blocco costa 1, una funzione 4 e un'esplosione 16. Un controllo oltre il budget viene riprovato al tick successivo. Una reazione il cui costo supera l'intero budget viene eseguita da sola in un chunk che non ha ancora speso nulla. Quando la lista di controllo è piena, al suo valore predefinito di 4096 per dimensione, il controllo viene scartato e viene registrato un avviso per sessione. La config può alzare o abbassare questi limiti.

I nomi che iniziano con `#` sono tag. Sulle versioni moderne corrispondono a un tag di blocco, come `#minecraft:logs`. La 1.12.2 non ha tag di blocco, quindi lì `#` legge invece un nome del dizionario dei minerali, e una piccola tabella associa i tag vanilla che ne hanno uno, come `#minecraft:logs`, a `logWood`. Un `#` sconosciuto registra un errore e non corrisponde a nulla.

### Regole su acqua e lava

`<namespace>/fluid_rules/*.json`

Un file qui collega reazioni all'acqua o alla lava vanilla, senza mixin. La sua chiave `fluid` indica il fluido, `minecraft:water` o `minecraft:lava`, e `reactions` accetta lo stesso elenco della tabella Reazioni qui sopra. Una regola su un fluido vanilla non ha `interval`, perché RDPL non ha un timer utilizzabile su quei fluidi. Una regola scatta quando si crea un contatto o questo cambia, e il mix di acqua e lava di vanilla gira per primo, cosa che un pack non può fermare.

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ],
  "infinite": {
    "biomes": ["minecraft:river", "#minecraft:is_ocean"],
    "dimensions": ["minecraft:overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#minecraft:is_river"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

Un fluido del pack non ha bisogno di questo file per i propri contatti. Le sue `reactions` indicano già il fluido vanilla che incontra.

Con `rain`, la pioggia trasforma l'acqua bassa in sorgenti. Ogni volta che vanilla sceglie una colonna per la neve o un calderone in un chunk caricato vicino a un giocatore e lì piove, l'acqua che scorre in cima a quella colonna, sotto il cielo aperto, può diventare una sorgente. Quando più file contengono `rain`, decide il primo che corrisponde alla colonna.

Queste regole funzionano con `vanillaClients`. Sono solo stato del server, quindi un client semplice non ha bisogno di nulla dal pack. Una regola che nomina un blocco che il server non registra viene scartata con il suo errore.

| Chiave                | Obbligatorio | Valore                 | Predefinito           | Cosa fa                                                                                                                                                                                                                                  |
| --------------------- | ------------ | ---------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | no           | oggetto                | nessuno (vanilla)     | `fluid` deve essere `minecraft:water`. Due sorgenti accanto a un blocco che scorre ne creano una terza solo nei punti elencati; altrove non accade mai. Chiave omessa: regola vanilla ovunque. I file di lava la ignorano con un errore. |
| `infinite.biomes`     | no           | lista di testi         | qualsiasi bioma       | ID di bioma, oppure `#` seguito da un tag di bioma.                                                                                                                                                                                      |
| `infinite.dimensions` | no           | lista di testi         | qualsiasi dimensione  | Stessi nomi di `byDimension`. Quando sono indicate entrambe le liste, il punto deve corrispondere a entrambe.                                                                                                                            |
| `rain`                | no           | oggetto                | nessuno (disattivato) | `fluid` deve essere `minecraft:water`. Trasforma l'acqua che scorre in sorgente mentre piove su di essa, come descritto sopra. I file di lava la ignorano con errore, e una chiave sconosciuta lì dentro scarta la voce con errore.      |
| `rain.biomes`         | no           | lista di testi         | qualsiasi bioma       | Uguale a `infinite.biomes`.                                                                                                                                                                                                              |
| `rain.dimensions`     | no           | lista di testi         | qualsiasi dimensione  | Uguale a `infinite.dimensions`.                                                                                                                                                                                                          |
| `rain.chance`         | no           | numero intero, 1 o più | 160                   | Una colonna ogni tot tra quelle scelte si converte. Più basso è più veloce; 1 converte ogni colonna scelta.                                                                                                                              |
| `rain.maxLevel`       | no           | numero intero, 1 a 7   | 4                     | L'acqua che scorre dal livello 1 fino a questo livello si converte. Il livello 1 sta accanto a una sorgente e il 7 è il bordo più sottile. L'acqua che cade non si converte mai.                                                         |
| `rain.minHeight`      | no           | numero intero          | nessuno               | Y più bassa a cui può trovarsi il blocco d'acqua.                                                                                                                                                                                        |
| `rain.maxHeight`      | no           | numero intero          | nessuno               | Y più alta a cui può trovarsi il blocco d'acqua.                                                                                                                                                                                         |
| `rain.seaLevel`       | no           | vero o falso           | falso                 | `true`: si converte solo l'acqua al livello del mare del mondo o sotto. `false`: l'acqua si converte a qualsiasi altezza.                                                                                                                |
| `rain.inClaims`       | no           | vero o falso           | vero                  | `true`: l'acqua dentro un claim si converte come qualsiasi altra. `false`: l'acqua dentro un claim non si converte mai.                                                                                                                  |

La regola di gioco `water_source_conversion` si applica ancora dove la lista lo consente. Il punto viene verificato a ogni sorgente vicina.

### Note sulla versione

- **Portata.** La 1.12.2 accetta uno `spread` fino a 15. Le versioni moderne si fermano a 7 e registrano un avviso, dato che il loro livello di fluido contiene solo 8 quantità.
- **Oggetti nella lava.** Su 1.12.2, un oggetto a terra in un fluido con materiale lava brucia e rimbalza con il suono della bruciatura. Sulle versioni moderne non rimbalza.
- **Oggetti che affondano.** Su 1.12.2 e 26.1.2, un oggetto a terra affonda in un fluido quando non è impostata nessuna chiave. Su 1.20.1, 1.21.1 e 26.2 galleggia lentamente. `buoyancy` rende uguali tutte le versioni.
- **Chiavi di movimento.** `drag`, `drift` e `buoyancy` sono applicate dalla mod su ogni versione, non dal codice dei fluidi del gioco. Anche `push` lo è su 1.12.2, e sulle versioni moderne imposta la corrente del fluido. Un client con un pack diverso fa rubber banding, come accadrebbe con qualsiasi contenuto non corrispondente.
- **Fluidi di lava e movimento.** Su 1.12.2 un fluido di lava muove le creature con la fisica della lava, oppure come sulla terraferma una volta che ha una chiave per creature o oggetti che sostituisce la sua bruciatura. Sulle versioni moderne le creature si muovono in qualsiasi fluido diverso dall'acqua con la fisica dell'acqua.
- **Vista nel fluido.** Con la testa in un fluido, un materiale lava annebbia la vista a circa un blocco e qualsiasi altro materiale a circa 20. La sovrapposizione subacquea si disegna quando `drown` è `true`, o su un materiale acqua quando `drown` è omesso.
- **Valori dei fluidi su 26.4.1.** Lì un fluido non ha temperatura, densità, viscosità né valore gassoso. In un file di fluido, una `temperature` o una `density` diverse dal predefinito registrano un avviso e resta solo il segno di `density`, mentre `viscosity` continua a impostare la velocità di flusso. In un [override](#proprietà-dei-fluidi) tutte e quattro non fanno nulla e registrano un avviso.

## Materiali, schede, suoni, tag

*blocchi e oggetti*

`<namespace>/materials/*.json`

Il percorso del file è il nome del materiale, che un oggetto strumento o armatura indica poi in `material`.

Su 26.x, solo un materiale chiamato `minecraft:leather`, `minecraft:chainmail`, `minecraft:iron`, `minecraft:gold`, `minecraft:diamond`, `minecraft:turtle`, `minecraft:netherite` o `minecraft:armadillo` prende in prestito i valori di un materiale di armatura esistente; qualsiasi altro nome, compreso uno che coincide con il materiale proprio di un'altra mod, costruisce invece da questo file un materiale personalizzato.

```json
{
  "harvestLevel": 3,
  "durability": 1200,
  "efficiency": 9.0,
  "damage": 3.5,
  "enchantability": 18,
  "repairItem": "mypack:ruby",
  "reduction": [3, 6, 8, 3],
  "toughness": 2.0,
  "equipSound": "item.armor.equip_diamond",
  "armorTexture": "mypack:ruby"
}
```

| Chiave           | Obbligatorio | Valore                   | Predefinito             | Cosa fa                                                                                                                                                                                 |
| ---------------- | ------------ | ------------------------ | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | no           | da 0 a 4                 | `1`                     | Livello dello strumento. 0 legno, 1 pietra, 2 ferro, 3 diamante, 4 netherite                                                                                                            |
| `durability`     | no           | intero                   | `250`                   | Usi prima che si rompa                                                                                                                                                                  |
| `efficiency`     | no           | decimale                 | `6.0`                   | Velocità di estrazione. Il diamante è 8                                                                                                                                                 |
| `damage`         | no           | decimale                 | `2.0`                   | Bonus al danno d'attacco                                                                                                                                                                |
| `enchantability` | no           | intero                   | `14`                    | Quanto sono buoni gli incantamenti. L'oro è 22                                                                                                                                          |
| `repairItem`     | no           | nome di oggetto o `#tag` | nessuno                 | Ciò che ripara in un'incudine uno strumento fatto con esso. Un valore con `#` è un tag di oggetto, come `#c:nether_stars`. L'armatura fatta con esso non si ripara così, come in 1.12.2 |
| `reduction`      | no           | elenco di quattro interi | `[2, 5, 6, 2]`          | Punti armatura, nell'ordine stivali, gambali, corazza, elmo                                                                                                                             |
| `toughness`      | no           | decimale                 | `0.0`                   | Resistenza dell'armatura, come ha il diamante                                                                                                                                           |
| `equipSound`     | no           | nome di suono            | `item.armor.equip_iron` | Suono quando si indossa l'armatura                                                                                                                                                      |
| `armorTexture`   | no           | prefisso della texture   | il nome del file        | La texture dell'armatura indossata, letta da `textures/models/armor/<name>_layer_1.png` e `_layer_2.png` sotto quel namespace                                                           |

### Schede creative

*materiali, schede, suoni, tag*

`<namespace>/tabs/*.json`

Blocchi, oggetti e secchi nominano la propria scheda in `creativeTab`. Un id completo, come `mypack:rubypack` o `minecraft:combat`, viene usato com'è scritto. Un nome semplice viene letto come 1.12.2 leggeva l'etichetta di una scheda: `buildingBlocks` va a `minecraft:building_blocks`, `decorations` a `minecraft:functional_blocks`, `redstone` a `minecraft:redstone_blocks`, `transportation` e `tools` a `minecraft:tools_and_utilities`, `misc` e `materials` a `minecraft:ingredients`, `food` e `brewing` a `minecraft:food_and_drinks`, e `combat` a `minecraft:combat`, e qualsiasi altro nome semplice è la scheda `<namespace>:<name>` nel namespace del file che la nomina. Una scheda che nessun file dichiara viene creata per te, con titolo da `itemGroup.<namespace>.<name>` e mostrando il primo oggetto al suo interno. Il percorso di un file di scheda è il nome della scheda a meno che `label` non lo sovrascriva.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Chiave     | Obbligatorio | Valore             | Predefinito      | Cosa fa                                                                                                                                      |
| ---------- | ------------ | ------------------ | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | no           | stringa            | il nome del file | L'id della scheda: blocchi e oggetti la nominano in `creativeTab`, e il nome mostrato viene da `itemGroup.<namespace>.<label>` nei file lang |
| `icon`     | no           | nome di oggetto    | nessuno          | L'oggetto mostrato sulla scheda                                                                                                              |
| `requires` | no           | elenco di stringhe | nessuno          | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti tutte, altrimenti il file viene saltato                          |

### Suoni

*materiali, schede, suoni, tag*

`<namespace>/sounds/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

Un file qui registra un evento sonoro con il nome del file, e il suo contenuto non viene letto. L'audio proviene dal `assets/<namespace>/sounds.json` del pack, nel formato vanilla, quindi includi entrambi, l'indice sotto `assets` e gli eventi sotto `data`.

### Tag

*materiali, schede, suoni, tag*

`<namespace>/tags/<kind>/*.json`

I tag sono il formato del gioco nella cartella del gioco, e un pack li include come farebbe in un data pack: `tags/items/ores/ruby.json` (1.21.1: `tags/item/`) che contiene `{ "values": ["mypack:ruby_ore"] }` mette il minerale in `mypack:ores/ruby`, e un file in `data/forge/tags/items/ores/ruby.json` (1.21.1: `data/c/...`) aggiunge al tag di convenzione condiviso che ogni mod legge. I blocchi e gli oggetti propri del pack nominano i loro nel `tags` della variante, e i file vengono scritti per te; `harvestTool` e `harvestToolLevel` scrivono allo stesso modo i tag `mineable` e `needs_*_tool`.

Il dizionario dei minerali di 1.12.2 è ciò che i tag hanno sostituito. I suoi nomi si mappano sui tag di convenzione: `oreRuby` è `forge:ores/ruby` in 1.20.1 e `c:ores/ruby` in 1.21.1, `ingotCopper` è `ingots/copper`, `gemRuby` è `gems/ruby`, `dustX` è `dusts/x`, `nuggetX` è `nuggets/x`, `blockX` è `storage_blocks/x`, e `logWood`, `plankWood` e `stickWood` sono `minecraft:logs` e `minecraft:planks` del gioco e il tag di convenzione `rods/wooden`. Il `"remove": [...]` di un file di tag toglie singole voci da un tag, e `"replace": true` con un `"values": []` vuoto lo svuota, così un tag di un pack inferiore o di una mod può essere ridotto o svuotato. Per togliere oggetti da ogni tag in una volta, e dal gioco, usa [Blocchi e oggetti disattivati](04-crafting-loot-and-trade.md#blocchi-e-oggetti-disattivati).

**Copia per pattern.** Un file in `<namespace>/tag_copies/item/*.json` per i tag di oggetti, o in `<namespace>/tag_copies/block/*.json` per i tag di blocchi (un file altrove sotto `tag_copies` viene saltato con una riga nel log; il nome del file lo scegli tu) non elenca nomi. Aggiunge a un unico tag ogni oggetto o blocco il cui id corrisponde a un pattern, così un pacchetto può riempire un tag senza elencare ogni membro. `tag` e `from` sono id di tag, `#` davanti è ammesso (`#mypack:rubies`), e un `from` che non è un id valido viene registrato nel log e il file saltato. Il log dice "Tag copy".

```json
{
  "tag": "mypack:all_logs",
  "matches": "^minecraft:(oak|birch)_log$",
  "from": "minecraft:logs"
}
```

| Chiave    | Obbligatorio | Valore               | Predefinito | Cosa fa                                                                                                                                                                                                                                                                           |
| --------- | ------------ | -------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`     | sì           | id di tag            |             | Il tag che riceve gli oggetti o i blocchi                                                                                                                                                                                                                                         |
| `matches` | sì           | espressione regolare |             | Un pattern Java verificato con una ricerca sull'id di ogni oggetto o blocco, scritto `namespace:path`, quindi corrisponde ovunque nell'id a meno che non inizi con `^` o finisca con `$`. Un file senza pattern, o con un'espressione non valida, viene ignorato e il log lo dice |
| `from`    | no           | id di tag            | nessuno     | Copia solo dai membri già presenti in questo tag. Se omesso, ogni oggetto o blocco del gioco viene testato e ogni corrispondenza entra in `tag`. Un tag `from` senza membri registra un errore e non copia nulla                                                                  |

La copia viene eseguita una sola volta, dopo che ogni mod ha registrato i propri oggetti e dopo che i file semplici sopra sono stati applicati. Un pattern che non corrisponde a nulla viene registrato come avviso, e il file non fa nulla.

## Override delle proprietà

*blocchi e oggetti*

`<namespace>/overrides/<target>/<name>.json`

Il percorso indica il bersaglio: tutto ciò che segue `overrides/` è il namespace e il nome del blocco, oggetto o tipo di pozione da modificare.

Ovunque altrove un pack sostituisce un file o ne aggiunge uno. Un override non fa né l'uno né l'altro: cambia le proprietà di un blocco, oggetto o tipo di pozione già esistente, vanilla o di una mod, senza toccare nessuno dei suoi file. Il percorso indica il bersaglio, quindi `overrides/minecraft/stone.json` modifica `minecraft:stone`, e `overrides/tconstruct/<name>.json` modifica allo stesso modo il blocco di quella mod.

Un file di override può prendere un selettore al posto di un percorso: `"items": [...]`, `"blocks": [...]` oppure `"fluids": [...]`. Con un selettore il percorso non indica più il bersaglio, serve solo a dare un nome al file. Le chiavi degli oggetti raggiungono allora ogni oggetto selezionato, le chiavi dei blocchi ogni blocco selezionato e [le chiavi dei fluidi](#proprietà-dei-fluidi) ogni fluido selezionato. Le voci di `items` e `blocks` sono nomi di oggetti o blocchi, `ns:*`, `#tag` e `@tab:<name>`; le voci di `fluids` sono id di fluido, percorsi o `*`. `effects` resta solo a percorso e viene ignorato con un errore in un file con selettore. `weight` si riferisce all'id di ogni oggetto, quindi funziona anche con i selettori.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono.

```json
{
  "requires": ["tconstruct"],
  "hardness": 0.1,
  "resistance": 3.0,
  "slipperiness": 0.98,
  "light": 10,
  "lightOpacity": 0,
  "soundType": "glass",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "flammability": 5,
  "fireSpread": 5,
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "enchantability": 22,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1, "ambient": false, "showParticles": true }
    ]
  },
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

### Proprietà dei blocchi

*override delle proprietà*

Ogni chiave è facoltativa e un file modifica solo ciò che indica, quindi un file in `overrides/minecraft/stone.json` che contiene solo `hardness`, `light` e `soundType` rende la pietra quasi istantanea da estrarre, luminosa e con il suono del vetro. Un file contiene insieme chiavi di blocco, oggetto e tipo di pozione. Queste valgono quando il bersaglio è un blocco:

| Chiave         | Valore                                      | Cosa fa                                                                                                                                                                                                                                                                                           |
| -------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`     | decimale                                    | Tempo di estrazione, la stessa cifra che accetta una definizione di blocco. Senza `resistance` alza anche la resistenza alle esplosioni almeno alla stessa cifra, come fa 1.12.2                                                                                                                  |
| `resistance`   | decimale                                    | Resistenza alle esplosioni come la legge 1.12.2: il blocco mantiene tre quinti della cifra, quindi `10` dà il `6` della pietra                                                                                                                                                                    |
| `slipperiness` | decimale                                    | `0.6` è il terreno normale, `0.98` è il ghiaccio                                                                                                                                                                                                                                                  |
| `light`        | da `0` a `15`                               | Luce emessa                                                                                                                                                                                                                                                                                       |
| `lightOpacity` | da `0` a `15`                               | Quanta luce ferma il blocco                                                                                                                                                                                                                                                                       |
| `soundType`    | uno dei tipi di suono                       | Suoni di passi, posa e rottura                                                                                                                                                                                                                                                                    |
| `harvestTool`  | `pickaxe`, `axe`, `shovel`, `hoe` o `sword` | Ciò che lo estrae in fretta, scritto nei tag degli strumenti; `harvestToolLevel`, predefinito `0`, imposta il livello: 1 pietra, 2 ferro, 3 diamante, 4 e oltre netherite. Se il blocco lascia cadere qualcosa senza lo strumento giusto resta com'è nel blocco                                   |
| `flammability` | intero                                      | Con quanta facilità brucia; `fireSpread`, predefinito `5`, con quanta facilità il fuoco lo raggiunge                                                                                                                                                                                              |
| `randomTick`   | oggetto                                     | Il blocco si trasforma in un altro blocco al suo tick casuale, con gli stessi `becomes`, `chance` e `sound` di una definizione di blocco: [`randomTick`](03-blocks-and-items-1.md#chiavi-del-file). Il tick casuale proprio del blocco, se ne ha uno, continua a essere eseguito per primo        |
| `collision`    | `false` o sei numeri, da 0 a 1              | Sostituisce ciò in cui le entità sbattono, scritto come la [`collision`](03-blocks-and-items-1.md#chiavi-del-file) di una definizione di blocco. `false` le lascia passare. Funziona sui blocchi che costruiscono da sé le proprie aree di collisione, come recinzioni, scale e pannelli di vetro |
| `speedFactor`  | numero, 0 o più                             | Ogni tick che un'entità passa sul blocco, la sua velocità viene moltiplicata per questo valore, come lo [`speedFactor`](03-blocks-and-items-1.md#chiavi-del-file) di una definizione di blocco. Sostituisce quello del blocco, come quello della sabbia delle anime                               |
| `jumpFactor`   | numero, 0 o più                             | Moltiplica il salto di un mob o di un giocatore che salta dal blocco, come il [`jumpFactor`](03-blocks-and-items-1.md#chiavi-del-file) di una definizione di blocco. Sostituisce quello del blocco, come quello del miele                                                                         |
| `creativeTab`  | nome della scheda                           | Sposta il blocco in quella scheda, indicata come in [Schede creative](#schede-creative)                                                                                                                                                                                                           |

### Proprietà degli oggetti

*override delle proprietà*

Un oggetto può ricevere una regola di strumento con `tool`, così `overrides/minecraft/iron_pickaxe.json` con quanto segue fa sì che un piccone di ferro estragga anche tutto ciò che sta nel tag dei picconi alla velocità 6 e ne faccia cadere il contenuto, oltre a ciò che già estrae:

```json
{
  "tool": { "speed": 6.0, "minesWith": "#minecraft:mineable/pickaxe" }
}
```

| Chiave           | Valore                                                                  | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                   |
| ---------------- | ----------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tool`           | oggetto                                                                 | Aggiunge una regola di estrazione davanti alle regole esistenti dell'oggetto: estrae i blocchi sotto il tag di blocchi `minesWith` alla velocità `speed` e conta come lo strumento giusto per il loro bottino. Ciò che l'oggetto estraeva già resta com'era, insieme alle sue altre impostazioni di strumento (danno per blocco, velocità predefinita). Servono entrambe le chiavi e il tag deve esistere |
| `maxStackSize`   | da `1` a `64`                                                           | Dimensione della pila                                                                                                                                                                                                                                                                                                                                                                                     |
| `maxDamage`      | intero                                                                  | Durabilità                                                                                                                                                                                                                                                                                                                                                                                                |
| `containerItem`  | nome di oggetto                                                         | Lasciato nella griglia di crafting, come fa un secchio                                                                                                                                                                                                                                                                                                                                                    |
| `food`           | oggetto JSON                                                            | Rende l'oggetto commestibile, vedi sotto                                                                                                                                                                                                                                                                                                                                                                  |
| `weight`         | numero da 0 in su                                                       | Peso portato di un oggetto (per un blocco, del suo oggetto), nell'unità dei file dei pesi. Prevale su ogni voce dei file dei pesi. Vedi [Pesi degli oggetti](04-crafting-loot-and-trade.md#pesi-degli-oggetti)                                                                                                                                                                                            |
| `fireResistant`  | `true` o `false`                                                        | L'oggetto caduto non brucia nel fuoco o nella lava. `false` toglie la resistenza ai danni da fuoco. Sostituisce il valore dell'oggetto solo per questa chiave                                                                                                                                                                                                                                             |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` o un colore della chat come `gold` | Sostituisce la rarità dell'oggetto solo per questa chiave. Prevale sulla `rarity` di ogni variante. Un colore della chat appare anche su un `item_name` colorato che l'oggetto porta con sé. Un nome sconosciuto registra un errore nel log e l'oggetto diventa `common`                                                                                                                                  |
| `rarityWhen`     | elenco di oggetti                                                       | Rarità in base ai dati o al danno dello stack. Ogni voce richiede un `rarity` (gli stessi valori) e `nbt` (SNBT che i dati personalizzati dello stack devono contenere), `damage` (il danno esatto), o entrambi. Vince la prima voce che corrisponde, e queste voci vengono provate prima di quella dell'oggetto del pack. Uno stack con un suo componente di rarità viene lasciato com'è                 |
| `glint`          | `true` o `false`                                                        | Forza il luccichio dell'incantesimo acceso o spento                                                                                                                                                                                                                                                                                                                                                       |
| `full3d`         | `true` o `false`                                                        | Non fa nulla in un override e registra un avviso nel log. In un file oggetto sceglie solo il genitore del modello generato, quando il pack non ha un modello proprio per l'oggetto                                                                                                                                                                                                                        |
| `enchantability` | int, 0 o più                                                            | Quanto sono buoni gli incantesimi che un tavolo gli dà, su qualunque oggetto. L'oro è 22. `0` rimuove l'incantabilità                                                                                                                                                                                                                                                                                     |
| `creativeTab`    | nome della scheda                                                       | Sposta l'oggetto in quella scheda, indicata come in [Schede creative](#schede-creative)                                                                                                                                                                                                                                                                                                                   |
| `harvestLevels`  | oggetto da classe di strumento a livello                                | Il livello di raccolta dell'oggetto per ogni strumento che nomina: `pickaxe`, `axe`, `shovel`, `hoe` o `sword`. I livelli contano come fa `harvestToolLevel`                                                                                                                                                                                                                                              |
| `attributes`     | oggetto                                                                 | Sostituisce gli `attributes` dell'oggetto del pack solo per questa chiave. Accetta le stesse forme di un file oggetto: `{"attackDamage": 4}`, oppure la forma lunga con `amount`, `operation` (da `0` a `2`) e `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` o `head`). Senza slot si usa lo slot naturale dell'oggetto                                                                          |
| `repair`         | `false`, oppure un id di oggetto, `#tag` o `*`                          | Sostituisce il `repair` dell'oggetto del pack solo per questa chiave. `false` toglie il componente riparabile, quindi la riparazione all'incudine è rifiutata. Ogni altro id di oggetto, `#tag` o `*` lo imposta. `true` o una stringa vuota registrano un errore nel log e lasciano la riparazione com'è                                                                                                 |
| `components`     | oggetto                                                                 | Componenti dell'oggetto per id, scritti come i `components` di un oggetto derivato, come `{"minecraft:max_stack_size": 16}`. Un valore `null` toglie il componente. Si applica dopo le altre chiavi dell'oggetto, quindi prevale su di esse. Un componente che non esiste o non si decodifica registra un errore nel log e viene saltato                                                                  |

Un nome che è sia un blocco sia un oggetto, e lo è l'oggetto di ogni blocco piazzabile, riceve entrambi i gruppi da un solo file:

```json
{
  "hardness": 0.2,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1 }
    ]
  }
}
```

In `overrides/minecraft/oak_planks.json` questo fa rompere le assi più o meno veloci come la terra e le rende commestibili. `food` accetta `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` permette di mangiare a barra della fame piena) ed `effects`, le cui voci sono scritte esattamente come quelle di un tipo di pozione. Un oggetto che è già cibo accetta nuovi `heal`, `saturation` e `alwaysEdible`; `effects` su uno di questi non è supportato, e il log lo dice. Quando l'oggetto commestibile piazza un blocco, mira al cielo per mangiare, dato che mirare a un blocco lo piazza: è l'ordine di utilizzo di vanilla, non un bug.

### Proprietà dei fluidi

*override delle proprietà*

Un file con una lista `fluids` modifica fluidi già esistenti. La lista contiene id di fluido, percorsi o `*` per ogni fluido, e queste chiavi valgono solo in un file del genere:

```json
{
  "fluids": ["water", "lava"],
  "temperature": 400,
  "density": 1200,
  "viscosity": 2000,
  "luminosity": 5,
  "gaseous": false,
  "color": "3366FF",
  "rarity": "uncommon",
  "unlocalizedName": "mypack.brine"
}
```

| Chiave            | Valore                               | Cosa fa                                                                                                                                                                                                                                                                        |
| ----------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `temperature`     | int, kelvin                          | La temperatura del fluido. Non fa nulla su 26.4.1 e registra un avviso nel log                                                                                                                                                                                                 |
| `density`         | int                                  | La densità del fluido, negativa per un gas. Non fa salire il flusso. Non fa nulla su 26.4.1 e registra un avviso nel log                                                                                                                                                       |
| `viscosity`       | int                                  | Quanto lentamente scorre. La velocità di flusso cambia solo su un fluido di un'altra mod, fino a una volta ogni viscosity / 200 tick; su un fluido del pack, acqua o lava, cambia solo il valore che leggono le altre mod. Non fa nulla su 26.4.1 e registra un avviso nel log |
| `luminosity`      | `0` a `15`                           | Luce emessa. I blocchi di acqua e lava vanilla mantengono la propria luce                                                                                                                                                                                                      |
| `gaseous`         | `true` o `false`                     | Imposta il segno della densità, negativo per `true`. Non fa nulla su 26.4.1 e registra un avviso nel log                                                                                                                                                                       |
| `color`           | colore esadecimale                   | Tinta del fluido. Non ridipinge mai acqua o lava nel mondo                                                                                                                                                                                                                     |
| `rarity`          | `common`, `uncommon`, `rare`, `epic` | La rarità del fluido. Un colore della chat registra "Unknown rarity" e si usa `common`                                                                                                                                                                                         |
| `unlocalizedName` | testo                                | Il nome mostrato, letto dalla chiave di lingua `fluid.<testo>`                                                                                                                                                                                                                 |

### Effetti dei tipi di pozione

*override delle proprietà*

`effects` al livello principale del file riscrive per intero l'elenco degli effetti di un tipo di pozione:

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

In `overrides/minecraft/swiftness.json` la Pozione di Rapidità ora concede Levitazione. Ogni voce accetta `potion` (obbligatorio), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) e `showParticles` (`true`), come in `potion_types/`, e l'elenco non può essere vuoto.

### Altre mod, ricaricamenti e limiti

*override delle proprietà*

Un bersaglio che appartiene a un'altra mod dovrebbe avere quella mod in `requires`, così il file viene saltato in silenzio quando la mod non è installata invece di essere segnalato come bersaglio mancante:

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

Gli override sono attivi. I valori originali vengono ricordati prima della prima modifica, quindi disattivare il pack ed eseguire `/rdplserver reload` riporta tutto a com'era, senza bisogno di riavviare; lo stesso avviene a ogni ingresso in un mondo. Un file per bersaglio: quando due pack sovrascrivono la stessa cosa, il file del pack successivo sostituisce per intero il precedente, e il log lo dice.

Vale anche per `randomTick`: una regola aggiunta o rimossa da un ricaricamento ha effetto subito, sia nei chunk già caricati sia in quelli nuovi.

Due limiti da conoscere. Un blocco o un oggetto il cui codice calcola una proprietà ignora il campo che ne sta alla base, quindi l'override si applica ma non cambia nulla; vanilla lo fa solo per la resistenza alle esplosioni delle scale, ma le mod sono libere di farlo ovunque. E gli oggetti resi commestibili funzionano solo su oggetti senza un comportamento proprio al clic destro: un oggetto che fa già qualcosa quando viene usato continua a farlo.

Gli override richiedono il pack sia sul client sia sul server, dato che velocità di estrazione, luce e mangiare avvengono tutti sullo schermo del giocatore, quindi non sono adatti ai pack lato server. `overrides` nella categoria di configurazione `content` disattiva del tutto la cartella.

## Gruppi di durezza

*blocchi e oggetti*

`<namespace>/hardness/*.json`

Il percorso del file dà il nome al gruppo nel log e nient'altro lo legge, quindi più file si sommano.

Dà a un gruppo di blocchi un moltiplicatore del tempo di estrazione, tirato per posizione del blocco. Il blocco in sé non viene mai modificato: nulla viene registrato, nulla viene scritto nel mondo, e un mondo aperto senza il pack è un normale vanilla.

```json
{
  "blocks": ["minecraft:stone"],
  "except": [{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": -64,
  "maxHeight": 319,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Estrazione e detonazione

*gruppi di durezza*

| Chiave            | Obbligatorio | Valore                                        | Predefinito        | Cosa fa                                                                                                                                                                                                                                                                               |
| ----------------- | ------------ | --------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | sì           | elenco di nomi di blocco o oggetti JSON       |                    | Il gruppo. Le stesse forme di un `replace` di worldgen                                                                                                                                                                                                                                |
| `except`          | no           | elenco di nomi di blocco o oggetti JSON       | nessuno            | Tolti dal gruppo, qualunque cosa dica `blocks`                                                                                                                                                                                                                                        |
| `miningTime`      | no           | numero, oppure oggetto JSON con `min` e `max` | `1.0`              | Quante volte più a lungo ci vuole a rompere il blocco, per un giocatore e per un mob `digs` allo stesso modo                                                                                                                                                                          |
| `blastResistance` | no           | numero, oppure oggetto JSON con `min` e `max` | `1.0`              | Moltiplica la resistenza alle esplosioni del blocco                                                                                                                                                                                                                                   |
| `buckets`         | no           | da 1 a 256                                    | `10`               | In quanti passi viene diviso l'intervallo                                                                                                                                                                                                                                             |
| `minHeight`       | no           | intero                                        | il fondo del mondo | Sotto questo il tiro è il passo più duro                                                                                                                                                                                                                                              |
| `maxHeight`       | no           | intero                                        | la cima del mondo  | Sopra questo il tiro è il passo più duro                                                                                                                                                                                                                                              |
| `unbreakable`     | no           | booleano                                      | `false`            | `true`: nessun giocatore in sopravvivenza o avventura e nessun mob `digs` può rompere i blocchi del gruppo, qualunque cosa dica `miningTime`. La creativa li rompe comunque, e le esplosioni seguono ancora `blastResistance`. `false`: si rompono al ritmo impostato da `miningTime` |
| `field`           | no           | oggetto JSON                                  | vedi sotto         | La forma in cui il tiro si raggruppa                                                                                                                                                                                                                                                  |
| `requires`        | no           | elenco di id di mod o namespace di pack       | nessuno            | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                                                 |

Un singolo numero dà a ogni blocco del gruppo lo stesso moltiplicatore, e nulla viene tirato. Un `min` e un `max` tirano per posizione: `max` dove il campo è vuoto, `min` al centro di un agglomerato, e i passi intermedi decisi da `buckets`.

### Estrazione in modalità Avventura e sblocchi

*gruppi di durezza*

| Chiave        | Obbligatorio | Valore           | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------- | ------------ | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `keeps`       | no           | booleano         | `false`     | `true`: il blocco resta dov'è quando viene estratto: i drop, l'esperienza, l'usura dello strumento e il suono di rottura avvengono tutti e il blocco c'è ancora da estrarre di nuovo, quindi il gruppo è un filone infinito al ritmo che `miningTime` stabilisce. `false`: il blocco viene rimosso quando viene estratto, come di consueto. La modalità creativa lo rimuove come sempre                                                                                              |
| `adventure`   | no           | oggetto JSON     | nessuno     | Chi può rompere il gruppo in modalità avventura, dove altrimenti nulla si rompe. `tools` elenca gli oggetti di cui uno deve essere in mano, vuoto per qualsiasi cosa tenuta; `teams`, `players` e `entities` dicono chi, una squadra col suo nome, un giocatore col suo nome, un mob con il suo id di entità per il compito `digs`, e tutti e tre vuoti significa chiunque abbia lo strumento. Sopravvivenza e creativa non sono toccate                                             |
| `advancement` | no           | `namespace:path` | nessuno     | Il gruppo vale per un giocatore solo quando ha quel progresso. Due gruppi possono indicare lo stesso blocco, uno con un progresso e uno senza, e vince quello sbloccato; un giocatore che non lo ha ottiene il gruppo semplice, o vanilla se non ce n'è. I mob non hanno progressi, quindi un gruppo vincolato non raggiunge mai un compito `digs`, e la resistenza alle esplosioni e il tiro della texture, che non appartengono a nessun giocatore, provengono dal gruppo semplice |
| `becomes`     | no           | oggetto JSON     | nessuno     | I blocchi del gruppo si trasformano in un altro blocco, in tutto il mondo, nel momento in cui un qualsiasi giocatore ottiene `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Ogni chunk caricato viene ripassato subito, e un chunk caricato o creato dopo viene ripassato quando entra, così il vecchio blocco sparisce per sempre. Dai al nuovo blocco un gruppo suo per cambiare il modo in cui si estrae                                    |

### Il campo

*gruppi di durezza*

Il tiro non viene fatto per ogni blocco del tutto per conto suo, altrimenti duro e morbido sarebbero puro rumore senza alcuna forma. `field` decide che forma prende, e `type` sceglie tra due modi per arrivarci.

```json
{
  "field": { "type": "speckle" }
}
```

| Chiave | Obbligatorio | Valore               | Predefinito | Cosa fa                         |
| ------ | ------------ | -------------------- | ----------- | ------------------------------- |
| `type` | no           | `speckle` o `seeded` | `speckle`   | Quale dei due sotto viene usato |

#### speckle

*il campo*

Ogni blocco tira il proprio passo, e un blocco a una faccia di distanza può trasmettergli un passo più debole. Questo dà puntini fitti e a grana fine, per lo più di un solo blocco, con qualche chiazza più grande dove si incontrano. È il più vicino dei due a come ci si sente a estrarre nella mod da cui questo prende spunto.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Chiave    | Obbligatorio | Valore                      | Predefinito                            | Cosa fa                                                                                                                |
| --------- | ------------ | --------------------------- | -------------------------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `chances` | no           | elenco di interi, per mille | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Con che frequenza un blocco parte da ciascun passo, il più morbido per ultimo. Tutto ciò che resta è il passo più duro |
| `spread`  | no           | da 0.0 a 1.0                | `0.15`                                 | Con che frequenza un passo si trasmette al blocco accanto, più debole di uno o di tre                                  |

L'elenco si legge dal più morbido in fondo, quindi l'ultima voce è il passo più morbido e la prima è un passo oltre il più duro. Le probabilità predefinite sommano 190 per mille, quindi circa otto blocchi su dieci tirano da soli il passo più duro, e `spread` ne ammorbidisce alcuni, il che lascia circa sette su dieci al passo più duro e gli altri sparsi lungo la scala.

#### seeded

*il campo*

I seed stanno su un reticolo ricavato dal mondo e dalla posizione, e il passo di un blocco dipende da quanto è vicino al più vicino. Questo dà chiazze più rade, più grandi e più rotonde che si fondono l'una nell'altra, e può far crescere dei bracci.

```json
{
  "field": {
    "type": "seeded",
    "cell": 8,
    "seeds": 1,
    "reach": 3.0,
    "arms": 0,
    "armReach": 0.0
  }
}
```

| Chiave     | Obbligatorio | Valore            | Predefinito | Cosa fa                                |
| ---------- | ------------ | ----------------- | ----------- | -------------------------------------- |
| `cell`     | no           | intero, blocchi   | `8`         | A che distanza stanno i seed           |
| `seeds`    | no           | da 1 a 4          | `1`         | Seed in ogni cella                     |
| `reach`    | no           | decimale, blocchi | `3.0`       | Fin dove arriva l'influenza di un seed |
| `arms`     | no           | da 0 a 6          | `0`         | Bracci che si irradiano da ogni seed   |
| `armReach` | no           | decimale, blocchi | `0.0`       | Fin dove arrivano i bracci             |

Se `arms` è omesso le chiazze sono rotonde. Dare dei bracci a un seed lo trasforma in un nodo con dei filamenti, e i bracci di nodi vicini si protendono l'uno verso l'altro, il che è un filone più che una macchia. Tieni `reach` sopra la metà di `cell` o le chiazze non possono toccarsi e ottieni palle separate senza nulla in mezzo.

### Mostrarlo

*gruppi di durezza*

Il moltiplicatore da solo è invisibile. Per far vedere al giocatore quali blocchi sono duri, dai al blocco un blockstate con una variante per ogni bucket, tutte con lo stesso peso, elencate dalla più dura:

```json
{
  "variants": {
    "": [
      { "model": "mypack:block/stone_step0", "weight": 1 },
      { "model": "mypack:block/stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft sceglie già una variante in base alla posizione del blocco, e un gruppo di durezza gli passa invece il bucket, così la texture e il moltiplicatore concordano sempre. Il pack di esempio fa esattamente questo per la sua pietra di rubino.

Tre cose devono essere giuste, e nessuna di esse si segnala da sola quando è sbagliata.

**Esattamente `buckets` voci, tutte dello stesso peso.** Il bucket viene usato come posizione nell'elenco, quindi un elenco di lunghezza diversa, o in cui i pesi differiscono, punta in silenzio alla texture sbagliata.

**Un nome di modello con `block/` davanti.** Su questa versione un blockstate indica il file del modello per intero, quindi `"model": "mypack:block/stone_step0"` legge `models/block/stone_step0.json`; un semplice `mypack:stone_step0` cerca `models/stone_step0.json`, che non esiste, e la voce viene scartata senza una parola.

**La stessa chiave che chiede il gioco.** Un blocco con un solo stato ha la chiave `""`, e la pietra vanilla è uno di questi. Un blocco con proprietà ha per chiave tutte quante, quindi una sovrascrittura per un tronco richiede `axis=x`, `axis=y` e `axis=z`, ciascuno con il proprio elenco.

Attiva `worldgenDebug` e ogni gruppo di durezza viene controllato rispetto al suo modello compilato quando si entra in un mondo, indicando il blockstate, quante varianti sono sopravvissute, quale texture ha ottenuto ciascuna e quali pack il gioco ha unito per arrivarci. È il modo più rapido per trovare uno qualsiasi dei tre problemi qui sopra, e avverte anche quando la sovrascrittura di un blockstate condiviso ha cambiato uno stato che il gruppo non aveva mai nominato.

### Cosa non raggiunge

*gruppi di durezza*

Viene modificato solo lo scavo del giocatore stesso. Le macchine che rompono blocchi leggono direttamente la durezza del blocco e non ne sono influenzate. I blocchi piazzati da un giocatore ricevono il loro tiro come tutti gli altri, dato che il tiro appartiene al luogo e non al blocco, e un blocco portato altrove assume ciò che dice il suo nuovo luogo.

## Compostabili

*blocchi e oggetti*

`<namespace>/compostables/*.json`

Il percorso del file lo indica nel log e nient'altro lo legge, quindi più file si sommano.

Cambia quali oggetti accetta una compostiera e quanto è probabile che ognuno alzi il livello. Un pack aggiunge i suoi oggetti o toglie quelli di vanilla. Il loader scrive il risultato come data map `neoforge:compostables`, quindi la compostiera e gli abitanti la leggono come leggono ogni altra data map.

```json
{
  "add": [
    { "item": "mypack:husk", "chance": 0.65 },
    { "item": "#minecraft:flowers", "chance": 0.65 }
  ],
  "remove": ["minecraft:poisonous_potato"],
  "requires": ["mypack"]
}
```

| Chiave         | Tipo              | Predefinito | Cosa fa                                                                                                                                                                                  |
| -------------- | ----------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | elenco            | nessuno     | Oggetti da rendere compostabili. Ogni voce è un oggetto con le chiavi qui sotto.                                                                                                         |
| `add[].item`   | id oggetto o tag  | nessuno     | L'oggetto come `namespace:name`, oppure un tag di oggetti come `#namespace:name`. Un oggetto sconosciuto registra una riga nel log con il nome del file e l'id, e la voce viene saltata. |
| `add[].chance` | numero            | nessuno     | La probabilità da 0 a 1 che un oggetto alzi la compostiera di un livello. Una voce senza probabilità, o fuori da 0 a 1, registra una riga nel log e viene saltata.                       |
| `remove`       | elenco di oggetti | nessuno     | Oggetti o tag `#` da togliere dalla tabella, anche quelli di vanilla. Un oggetto sconosciuto registra una riga nel log e viene saltato.                                                  |
| `requires`     | elenco            | nessuno     | Id di pack che devono essere tutti caricati perché il file si applichi.                                                                                                                  |

Quando due voci indicano lo stesso oggetto, vince quella letta per ultima. Un caricamento scrive nel log `Loaded N compostable(s) and M compostable removal(s)`. Togliere un file ne toglie le voci alla lettura successiva dei pack.

## Semi dell'erba

*blocchi e oggetti*

`<namespace>/grass_seeds/*.json`

Il percorso del file lo indica nel log e nient'altro lo legge, quindi più file si sommano.

Cambia i semi che può far cadere rompendo l'erba. Un pack aggiunge un proprio seme all'elenco o ne toglie uno di vanilla. Il loader modifica le tabelle di bottino `minecraft:blocks/short_grass` e `minecraft:blocks/tall_grass`: dove una tabella fa cadere semi di grano, ora ne sceglie uno da un elenco pesato, mentre la probabilità della tabella, il bonus della fortuna e le regole delle esplosioni restano applicati alla scelta.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Chiave         | Tipo                 | Predefinito | Cosa fa                                                                                                                                                  |
| -------------- | -------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | elenco               | nessuno     | Semi da aggiungere. Ogni voce è un oggetto con le chiavi qui sotto.                                                                                      |
| `add[].item`   | id oggetto           | nessuno     | L'oggetto seme, come `namespace:name`. Un oggetto sconosciuto registra una riga nel log con il nome del file e l'id, e la voce viene saltata.            |
| `add[].weight` | numero               | `10`        | Quanto è probabile il seme rispetto agli altri nell'elenco. I semi di grano vanilla pesano 10. Mai sotto 1.                                              |
| `remove`       | elenco di id oggetto | nessuno     | Semi da togliere dall'elenco. All'inizio ci sono solo i semi di grano; se `remove` non corrisponde a nulla, il log registra che non è stato tolto nulla. |
| `requires`     | elenco               | nessuno     | Id di pack che devono essere tutti caricati perché il file si applichi.                                                                                  |

Prima vengono applicate le rimozioni di tutti i file, poi tutte le aggiunte, così un seme tolto in un file e aggiunto in un altro è presente. Le tabelle vengono ricostruite da quelle del gioco ogni volta che si caricano, quindi togliendo un pack tornano i semi di grano. Un caricamento scrive nel log `Loaded N grass seed(s)`.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](03-blocks-and-items-1.md) · [Successivo →](04-crafting-loot-and-trade.md)
