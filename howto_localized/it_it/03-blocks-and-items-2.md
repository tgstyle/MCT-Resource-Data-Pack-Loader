[Indice](../../HOWTO.md#italiano) · [← Precedente](03-blocks-and-items-1.md) · [Successivo →](04-crafting-loot-and-trade.md)

## Oggetti

*blocchi e oggetti*

`<namespace>/items/*.json`

Il percorso del file è il nome di registro dell'oggetto, quindi `mypack/items/ruby.json` registra `mypack:ruby`. Le chiavi dentro `variants` indicano i valori di metadati di quel singolo oggetto, e il modello di ciascuna va in `models/item/ruby/<key>.json`.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono. Una chiave indicata per un tipo viene letta solo da quel tipo.

```json
{
  "inherits": "mypack:food_template",
  "type": "food",
  "creativeTab": "mypack:tab",
  "material": "mypack:ruby",
  "toolClass": "pickaxe",
  "slot": "head",
  "eat": true,
  "alwaysEdible": false,
  "useDuration": 32,
  "attackSpeed": -2.4,
  "cooldown": 40,
  "rolls": "d6",
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "rocket": "mypack:supply_rocket",
  "attackReach": 5.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": { "window": 40, "steps": [{ "damage": 1.0 }, { "damage": 1.5 }] },
  "fireSeconds": 10,
  "finisher": { "targets": ["minecraft:skeleton"], "health": 1.0, "damage": 150.0, "damageType": "fireworks", "push": { "horizontal": 2.0, "vertical": 4.0 } },
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" },
  "fallImmune": true,
  "explosionResistance": 0.1,
  "knockbackResistance": 0.6,
  "attractItems": { "radius": 6.0, "strength": 0.004 },
  "heldSound": "mypack:beam_hum",
  "onHit": [{ "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }],
  "unbreakable": false,
  "noBlockBreak": false,
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "bauble": "ring",
  "wornEffects": [{ "potion": "minecraft:night_vision", "amplifier": 0, "ambient": false, "showParticles": false }],
  "wornAttributes": [{ "attribute": "generic.maxHealth", "amount": 2.0, "operation": 0 }],
  "needs": { "advancement": "mypack:story/ruby", "team": "miners" },
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "meta": 0,
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "oreDict": ["foodRuby"],
      "potion": "minecraft:speed,600,1",
      "potions": [{ "potion": "minecraft:regeneration", "duration": 100, "amplifier": 0, "chance": 50 }]
    },
    "dried_ruby_apple": { "meta": 1, "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Tipi di oggetto

*oggetti*

| Tipo                | Cosa ottieni                                                                                                                                                                   |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `basic`             | Un oggetto semplice. Usato quando `type` manca                                                                                                                                 |
| `food`              | Si mangia, con fame e saturazione                                                                                                                                              |
| `drink`             | Si beve invece di mangiare, restituendo un contenitore vuoto                                                                                                                   |
| `tool`              | Piccone, ascia, pala o spada da un materiale                                                                                                                                   |
| `armor`             | Elmo, corazza, gambali o stivali da un materiale                                                                                                                               |
| `seed`              | Pianta una delle tue colture                                                                                                                                                   |
| `potion`            | Applica i tuoi effetti di pozione quando viene usato                                                                                                                           |
| `portway`           | Viaggia verso un passaggio: apre il menu di tutte le tappe o va a quello a cui è legato. Vedi [Passaggi](03-blocks-and-items-1.md#passaggi)                                    |
| `potion_bottle`     | Contiene i tuoi tipi di pozione e li mostra in una scheda creativa                                                                                                             |
| `container_upgrade` | Trasforma un contenitore piazzato in uno più grande, mantenendone il contenuto. Vedi [Potenziare un contenitore](03-blocks-and-items-1.md#potenziare-un-contenitore)           |
| `rocket`            | Piazza una delle tue varianti di razzo di Galacticraft su una rampa di lancio                                                                                                  |
| `record`            | Un disco musicale che suona in un jukebox. Le sue chiavi `jukebox` sono scritte qui sotto                                                                                      |
| `bow`               | Un arco con una propria durabilità, oggetto di riparazione, danno delle frecce, velocità delle frecce, tempo di tensione e dispersione. Le sue chiavi sono descritte più sotto |

Un `potion_bottle` elenca ciò che può contenere con `potionTypes`, un array di nomi di tipi di pozione come `["mypack:ruby_tonic"]`. Uno con un elenco vuoto non registra nulla, e il log lo segnala.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Chiave      | Significato                                                                                                                                                               |
| ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | Un nome di oggetto, come un altro `potion_bottle` o `minecraft:splash_potion`. La polvere da sparo nell'alambicco trasforma questa bottiglia in essa. Predefinito nessuno |
| `lingering` | Un nome di oggetto in cui il respiro di drago trasforma la forma `splash`, quindi richiede `splash`. Predefinito nessuno                                                  |

Un `rocket` indica con `rocket` la variante di entità che piazza. Richiede Galacticraft, e senza di esso o senza `rocket` non registra nulla, e il log lo segnala. Vedi i razzi di Galacticraft sotto Varianti delle entità.

Un `record` è un disco musicale. Il suo oggetto `jukebox` indica la canzone e come si comporta in un jukebox.

```json
{
  "type": "record",
  "jukebox": {
    "sound": "mypack:song_one",
    "ticks": 2400,
    "comparator": 7
  }
}
```

| Chiave               | Obbligatorio | Valore          | Predefinito                        | Cosa fa                                                                                                                                                                                                                         |
| -------------------- | ------------ | --------------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jukebox.sound`      | sì           | id del suono    | nessuno                            | La canzone che il jukebox riproduce. Senza di essa il log registra un errore e l'oggetto non viene registrato                                                                                                                   |
| `jukebox.ticks`      | no           | intero, 1 o più | la canzone non finisce mai da sola | La durata della canzone in tick. 1.12.2 la ignora, perché un jukebox di 1.12.2 non termina mai una canzone                                                                                                                      |
| `jukebox.comparator` | no           | da 0 a 15       | vedi sotto                         | Il livello che un comparatore legge da un jukebox che contiene il disco. Omesso, 1.12.2 mantiene il livello di vanilla e 1.20.1 e successive danno 1. Un valore fuori da 0 a 15 viene registrato nel log e trattato come omesso |

Un `bow` è un arco tutto tuo. Ogni chiave è facoltativa, e un arco senza nessuna di esse è l'arco vanilla.

```json
{
  "type": "bow",
  "durability": 2500,
  "repair": "mypack:tektite_gem_cluster",
  "damage": 1.35,
  "velocity": 1.5,
  "drawTime": 0.3,
  "inaccuracy": 0.5,
  "ammo": ["minecraft:arrow"]
}
```

| Chiave       | Obbligatorio | Valore                         | Predefinito       | Cosa fa                                                                                                                                                          |
| ------------ | ------------ | ------------------------------ | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | no           | intero, 0 o più                | `384`             | Colpi prima che si rompa. `0` non si consuma mai                                                                                                                 |
| `repair`     | no           | id di oggetto, o `#` e un nome | nessuno           | Ciò che lo ripara nell'incudine. Un nome di minerale come `#gemRuby` accetta qualsiasi oggetto con quel nome nel dizionario dei minerali                         |
| `damage`     | no           | decimale, 0 o più              | `1.0`             | Moltiplica il danno base della freccia. La forza si somma sopra, come nel vanilla                                                                                |
| `velocity`   | no           | decimale, 0 o più              | `1.0`             | Moltiplica la velocità della freccia. Una freccia più veloce colpisce anche più forte, come nel vanilla                                                          |
| `drawTime`   | no           | decimale, 0.05 o più           | `1.0`             | Scala i 20 tick che richiede una tensione piena. `0.5` tende in 10 tick. L'animazione di tensione la segue, quindi i valori `pull` del modello restano tra 0 e 1 |
| `inaccuracy` | no           | decimale, 0 o più              | `1.0`             | Quanto le frecce deviano. `0` vola dritto                                                                                                                        |
| `ammo`       | no           | elenco di id di oggetti        | qualsiasi freccia | Solo questi oggetti caricano l'arco. Uno che non è un oggetto freccia spara una freccia semplice, e viene raccolto come freccia semplice                         |

Le chiavi dell'arco su un oggetto di un altro tipo vengono registrate nel log e ignorate. Il modello è tuo: dagli le solite sostituzioni `pull` e `pulling`, come fa il modello dell'arco vanilla.

Un oggetto semplice con `locates` è una bussola localizzatrice. Un clic destro cerca il luogo più vicino con quel nome e punta l'oggetto verso di esso, e chi lo tiene in mano viene informato di dove si è fermato l'ago. Il nome è una struttura vanilla come `Village`, l'id di un bioma come `minecraft:river` o un nome registrato con `locateAs`. L'oggetto si impila a 1, e `cooldown` stabilisce per quanto tempo rifiuta un'altra ricerca.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "cooldown": 100,
  "variants": {
    "seeker": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

La destinazione è conservata nella pila, quindi l'oggetto continua a indicarla fino al clic destro successivo e gira su sé stesso in qualsiasi altra dimensione. L'ago è disegnato dal modello proprio dell'oggetto, che usa lo stesso override `angle` della bussola vanilla, una voce per fotogramma:

`assets/mypack/models/item/seeker/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:items/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

Un oggetto semplice con `sleepingBag` è un sacco a pelo. Con un clic destro sulla faccia superiore di un blocco solido, di notte, chi lo tiene si sdraia sul blocco sopra. Servono le stesse condizioni di un letto: notte, una dimensione in cui si può dormire e nessuna creatura ostile entro otto blocchi. La notte viene saltata quando tutti i giocatori dormono, come con i letti. Svegliarsi non cambia il punto di rigenerazione e il sacco resta nell'inventario. `cooldown` impedisce di riusarlo subito.

### Chiavi del file degli oggetti

*oggetti*

`<namespace>/items/*.json`

```json
{
  "runs": "mypack:ping",
  "cooldown": 100,
  "glint": true,
  "full3d": true,
  "rarity": "gold",
  "rarityWhen": [
    { "nbt": "{charged:1b}", "rarity": "epic" },
    { "damage": 2, "rarity": "dark_purple" }
  ]
}
```

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.endereye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Un nome di `locates` che inizia con `#` è un tag, e questa versione non ha tag di strutture: l'oggetto viene registrato senza `locates` e il log lo segnala.

| Chiave                | Obbligatorio      | Valore                                                       | Predefinito                        | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| --------------------- | ----------------- | ------------------------------------------------------------ | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | sì                | oggetto JSON di nome della variante e variante               |                                    | Una voce per valore di metadati. La chiave dà il nome a quel valore nel blockstate, nel percorso del modello e nella chiave lang. Il nome di registro deriva dal percorso del file stesso                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `type`                | no                | uno dei tipi qui sopra                                       | `basic`                            | Quale tipo assume l'oggetto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `creativeTab`         | no                | nome della scheda                                            | nessuno                            | La scheda in cui compare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `material`            | tool, armor       | nome del materiale                                           | nessuno                            | Da quale dei tuoi materiali è fatto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `toolClass`           | strumento         | `pickaxe`, `axe`, `shovel`, `sword`, `hoe`                   | nessuno                            | Quale strumento è. Un `hoe` è una zappa vanilla fatta del materiale: lavora il terreno come la zappa del gioco, e `attackSpeed` non si applica a essa                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `durability`          | arco              | intero, 0 o più                                              | `384`                              | Colpi prima che un arco si rompa. Vedi [Tipi di oggetto](#tipi-di-oggetto)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `repair`              | arco              | id di oggetto o nome `#` del dizionario dei minerali         | nessuno                            | Cosa ripara un arco. Vedi [Tipi di oggetto](#tipi-di-oggetto)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `damage`              | arco              | decimale                                                     | `1.0`                              | Moltiplica il danno di una freccia. Vedi [Tipi di oggetto](#tipi-di-oggetto)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `velocity`            | arco              | decimale                                                     | `1.0`                              | Moltiplica la velocità di una freccia. Vedi [Tipi di oggetto](#tipi-di-oggetto)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `drawTime`            | arco              | decimale                                                     | `1.0`                              | Scala il tempo di tiro pieno. Vedi [Tipi di oggetto](#tipi-di-oggetto)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `inaccuracy`          | arco              | decimale                                                     | `1.0`                              | Quanto le frecce deviano. Vedi [Tipi di oggetto](#tipi-di-oggetto)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `ammo`                | arco              | elenco di id di oggetti                                      | qualsiasi freccia                  | Cosa carica l'arco. Vedi [Tipi di oggetto](#tipi-di-oggetto)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `slot`                | armor             | `head`, `chest`, `legs`, `feet`                              | nessuno                            | Dove si indossa. Funzionano anche `helmet`, `chestplate`, `leggings` e `boots`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `eat`                 | food              | booleano                                                     | `false`                            | `true`: usa l'animazione del mangiare. `false`: no                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `alwaysEdible`        | food              | booleano                                                     | `false`                            | `true`: può essere mangiato a barra della fame piena. `false`: solo quando si ha fame, come in vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `finisher`            | no                | oggetto                                                      | nessuno                            | Un colpo di grazia contro i mob elencati, dato dopo il colpo alla fine del tick. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `useDuration`         | drink, potion     | intero, tick                                                 | `32`                               | Per `drink` e `potion`: quanto ci vuole a berlo, in tick (20 tick = 1 secondo). Gli altri tipi lo ignorano                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `attackReach`         | no                | decimale, blocchi                                            | `3.0`                              | Fin dove arriva un colpo con l'oggetto nella mano principale. Vale anche per il clic destro sulle creature. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `sweep`               | no                | oggetto JSON                                                 | nessuno                            | Ferisce anche altre creature intorno a un colpo a piena forza. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `combo`               | no                | oggetto JSON                                                 | nessuno                            | I colpi a non più di `window` tick l'uno dall'altro percorrono `steps`. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `fireSkips`           | no                | elenco di id o tipi di entità                                | nessuno                            | Mob che un colpo andato a segno non incendia mai, come quelli che `finisher` già gestisce. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `fireSeconds`         | no                | intero, 0 o più                                              | `0`                                | Un colpo andato a segno dà fuoco al bersaglio per questo numero di secondi. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `chargeLeap`          | no                | oggetto JSON                                                 | nessuno                            | Tieni premuto l'uso e rilascia per lanciare il giocatore. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `landingSlam`         | no                | oggetto JSON                                                 | nessuno                            | L'atterraggio dopo abbastanza tempo in aria fa danno e colpisce tutto ciò che è vicino. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `fallImmune`          | no                | booleano                                                     | `false`                            | Solo armatura. `true` su un pezzo `feet`: chi lo indossa non subisce danni da caduta. Un altro slot o un altro tipo registra un errore e la chiave viene ignorata                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `explosionResistance` | no                | decimale, da 0 a 1                                           | `0`                                | Solo armatura. La quota di danno da esplosione che viene tolta: `0.1` è il dieci per cento. Sommata sui pezzi indossati e limitata a `1`. Viene tolta prima che contino i punti armatura                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `knockbackResistance` | no                | decimale, da 0 a 1                                           | `0`                                | Solo armatura. Resistenza al rinculo aggiunta finché il pezzo è indossato nel suo slot: `0.6` è il sessanta per cento, e `1` è nessuna spinta. Si somma alla resistenza al rinculo generica di chi lo indossa e sparisce quando il pezzo viene tolto                                                                                                                                                                                                                                                                                                                                                          |
| `attractItems`        | no                | oggetto                                                      | nessuno                            | Attira verso chi lo tiene gli oggetti lasciati a terra a ogni tick: su un'armatura mentre è indossata, su qualsiasi altro oggetto mentre è nella mano principale. Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `heldSound`           | no                | nome di suono                                                | nessuno                            | Un suono in loop per il giocatore che tiene l'oggetto in una delle due mani, come il ronzio di una spada laser, che si ferma appena l'oggetto viene cambiato o messo via. Lo sente solo chi lo tiene, a volume pieno e senza direzione. Il suono non richiede altre voci in `sounds.json` oltre a quella che nomina il file                                                                                                                                                                                                                                                                                   |
| `onHit`               | no                | array di oggetti JSON                                        | nessuno                            | Ogni voce applica un effetto di pozione e/o danno ad area quando un colpo va a segno. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `unbreakable`         | no                | `true` o `false`                                             | `false`                            | L'oggetto non subisce usura e non mostra la barra di danno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `noBlockBreak`        | no                | `true` o `false`                                             | `false`                            | Un colpo con l'oggetto nella mano principale non rompe alcun blocco, come fa una spada creativa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `attackSpeed`         | no                | decimale                                                     | adatto alla classe dello strumento | Per `tool`, l'attributo velocità d'attacco, come per una spada `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `cooldown`            | no                | intero, tick                                                 | `0`                                | Per `food`, `drink` e `potion`, quanto l'oggetto rifiuta un nuovo uso dopo essere stato consumato, e `runs` e `script` vengono eseguiti una volta consumato; per un oggetto che `rolls`, quanto tempo passa tra un tiro e l'altro; per un oggetto che `runs`, quanto tempo passa prima del clic destro successivo, mostrato come lo spazzamento di ricarica vanilla dell'oggetto                                                                                                                                                                                                                              |
| `container`           | cibo, bevanda     | nome di oggetto                                              | nessuno                            | Ciò che resta, come una bottiglia o una ciotola, restituito quando si consuma l'ultimo oggetto di una pila                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `crop`                | seed              | nome di blocco                                               | nessuno                            | La coltura che pianta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `soil`                | seed              | nome di blocco                                               | `minecraft:farmland`               | Su cosa può essere piantato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `portway`             | portway           | oggetto JSON                                                 | nessuno                            | Le impostazioni di un oggetto da viaggio: le [chiavi del passaggio](03-blocks-and-items-1.md#passaggi) che valgono per un viaggio, più `consume` e `bind`. Vedi [Oggetti da viaggio](03-blocks-and-items-1.md#oggetti-da-viaggio)                                                                                                                                                                                                                                                                                                                                                                             |
| `upgrade`             | container_upgrade | oggetto                                                      | nessuno                            | Le impostazioni di un oggetto per potenziare i contenitori: `paths`, `consume` e `unopenedLoot`. Vedi [Potenziare un contenitore](03-blocks-and-items-1.md#potenziare-un-contenitore)                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `rocket`              | rocket            | `namespace:name`                                             | nessuno                            | La variante di entità che piazza                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `rolls`               | no                | `coin`, `d6`, `2d6+1`, un dado o un mazzo                    | nessuno                            | Per un oggetto semplice, un clic destro lo tira come farebbe `/rdplserver game` e lo comunica al pubblico predefinito del pack. Vedi [Dadi e mazzi](08-game-modes.md#dadi-e-mazzi)                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `rollStore`           | no                | nome di un obiettivo                                         | nessuno                            | Per un oggetto con `rolls`, l'obiettivo del tabellone che riceve il totale del lancio come punteggio di chi lo impugna a ogni utilizzo. Un obiettivo che non esiste fa rifiutare il lancio con una riga in chat                                                                                                                                                                                                                                                                                                                                                                                               |
| `bauble`              | no                | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | nessuno                            | Lo slot Baubles in cui l'oggetto può essere indossato, per qualsiasi tipo di oggetto. Viene ignorato se Baubles non è installato                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `wornEffects`         | no                | elenco di effetti                                            | nessuno                            | Effetti di pozione mantenuti su chi lo indossa finché l'oggetto è nel suo slot Baubles, come `potion`, `amplifier`, `ambient` e `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `wornAttributes`      | no                | elenco di modifiche agli attributi                           | nessuno                            | Modifiche agli attributi mantenute su chi lo indossa finché l'oggetto è nel suo slot Baubles, come `attribute`, `amount` e `operation`                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `locates`             | no                | `Village`, `minecraft:river`                                 | nessuno                            | Su un oggetto semplice, un clic destro cerca il luogo più vicino con quel nome e punta l'oggetto verso di esso, come una bussola. Il nome è una struttura o un bioma vanilla, oppure uno registrato con `locateAs`. L'oggetto si impila a 1. Vedi il paragrafo sulla bussola localizzatrice qui sopra                                                                                                                                                                                                                                                                                                         |
| `locatesEye`          | no                | booleano                                                     | `false`                            | `true`: per un oggetto che `locates`, un clic destro che trova il luogo lancia anche un occhio di Ender dal possessore verso di esso, volando come un normale occhio di Ender                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `locatesSound`        | no                | identificatore di suono                                      | nessuno                            | Per un oggetto che `locates`, un suono riprodotto al possessore a ogni clic destro, come `minecraft:entity.endereye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `locatesRange`        | no                | intero, in blocchi                                           | `0`                                | Per un oggetto che `locates`, quanto può essere lontano il luogo, misurato in piano dal possessore. Un luogo più lontano risulta non trovato. `0` non imposta alcun limite                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `passesTurn`          | no                | booleano                                                     | `false`                            | `true`: per un oggetto semplice, un clic destro passa il turno di chi lo tiene, come fa `/rdplserver game pass`. `false`: non lo fa. Vedi [A turno](08-game-modes.md#a-turno)                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `sleepingBag`         | no                | booleano                                                     | `false`                            | `true`: per un oggetto semplice, un clic destro sopra un blocco fa stendere il possessore a dormire, saltando la notte come fa un letto. Non imposta mai il punto di spawn e non si consuma. Funziona solo dove dormire è consentito. Ignorato con `locates`, `rolls` o `passesTurn`. `false`: un clic destro non fa stendere il possessore                                                                                                                                                                                                                                                                   |
| `firework`            | no                | oggetto                                                      | nessuno                            | Un clic destro lancia o fa esplodere un fuoco d'artificio, per qualsiasi tipo di oggetto. Vedi [Fuochi d'artificio](#fuochi-dartificio)                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `runs`                | no                | id di funzione                                               | nessuno                            | Un clic destro, in aria o su un blocco, esegue la funzione come e presso il possessore, sul server. Vale per gli oggetti semplici, ed esegue dopo l'uso fisso di `rolls`, `locates`, `passesTurn` o `sleepingBag` quando l'oggetto ne ha uno; gli oggetti strumento, armatura e contenitore mantengono il proprio clic destro. Un oggetto cibo, bevanda o pozione la esegue una volta consumato, e uno script che restituisce `"cancel"` salta il tempo di ricarica. Una funzione che nessun pack fornisce viene registrata nel log e non esegue nulla. Senza di essa, un clic destro fa ciò che faceva prima |
| `script`              | no                | testo                                                        | nessuno                            | Uno script da eseguire al clic destro, vedi [Scripting](09-control-1.md#scripting). Può essere impostato insieme a `runs`. Uno script il cui risultato è `"cancel"` salta il cooldown dell'oggetto                                                                                                                                                                                                                                                                                                                                                                                                            |
| `needs`               | no                | oggetto                                                      | nessuno                            | Ciò che un giocatore deve soddisfare per poter usare l'oggetto. Un giocatore che non lo soddisfa non può fare clic destro o colpire con l'oggetto, e riceve un messaggio che gli dice che non può ancora usarlo. Le chiavi sono `advancement` e le chiavi di stato dello `unlock` di un cancello: `team`, `notTeam`, `anyTeam`, `tag`, `objective` con `scoreAtLeast`, e `scoreOf`. Vedi l'esempio sopra                                                                                                                                                                                                      |
| `scriptFile`          | no                | percorso                                                     | nessuno                            | Lo stesso, come percorso sotto `scripts/` che termina in `.js`, vedi [Scripting](09-control-1.md#scripting)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `requires`            | no                | elenco di id di mod o namespace di pack                      | nessuno                            | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `weight`              | no                | numero da 0 in su                                            | nessuno                            | Peso portato di un oggetto (per un blocco, del suo oggetto), nell'unità dei file dei pesi. Prevale su ogni voce dei file dei pesi. Vedi [Pesi degli oggetti](04-crafting-loot-and-trade.md#pesi-degli-oggetti)                                                                                                                                                                                                                                                                                                                                                                                                |
| `fireResistant`       | no                | `true` o `false`                                             | `false`                            | `true`: l'oggetto caduto non brucia nel fuoco o nella lava                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `rarity`              | no                | `common`, `uncommon`, `rare`, `epic` o un colore della chat  | `common`                           | Imposta la rarità dell'oggetto, che colora il suo nome. Vale anche un colore come `gold` o `dark_purple`. Prevale su ogni `rarity` delle varianti. Un nome sconosciuto registra un errore e l'oggetto diventa `common`                                                                                                                                                                                                                                                                                                                                                                                        |
| `rarityWhen`          | no                | elenco di oggetti                                            | nessuno                            | Una rarità che dipende dallo stack. Ogni voce ha un `rarity`, scritto come sopra, e `nbt` (SNBT che i dati dello stack devono contenere), `damage` (i metadati dello stack), o entrambi. Vince la prima voce che corrisponde, su `rarity`                                                                                                                                                                                                                                                                                                                                                                     |
| `glint`               | no                | booleano                                                     | invariato                          | `true`: l'oggetto mostra sempre il luccichio dell'incantesimo. `false`: non lo mostra mai, anche se incantato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `enchantability`      | no                | int, 0 o più                                                 | invariato                          | Quanto sono buoni gli incantesimi che un tavolo dà all'oggetto, su qualunque tipo di oggetto. L'oro è 22                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `full3d`              | no                | booleano                                                     | invariato                          | `true`: tenuto come uno strumento o una spada. `false`: tenuto come un oggetto semplice                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `attributes`          | no                | oggetto                                                      | nessuno                            | Modificatori di attributo aggiunti a quelli dell'oggetto, come `{"generic.attackDamage": 4}`. La forma estesa, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, imposta anche `operation` (da `0` a `2`) e `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` o `head`. Senza slot si usa lo slot naturale dell'oggetto: quello dell'armatura per le armature, offhand per lo scudo, mainhand altrimenti. I modificatori si sommano a quelli dell'oggetto, quindi una spada di ferro con `+4` di danno mostra `1 + 5 + 4 = 10`                                                      |
| `repair`              | no                | `false`, oppure un id di oggetto, `ns:id:meta`, `#ore` o `*` | nessuno                            | `false` rifiuta la riparazione all'incudine, anche se due oggetti uguali si combinano ancora. Una stringa è ciò che ripara l'oggetto, al costo vanilla. `true` o una stringa vuota registrano un errore e lasciano invariata la riparazione. Il `repair` dell'oggetto prevale su ogni regola di file dell'incudine e funziona anche con le incudini disattivate. Su un `bow` una stringa resta il materiale di riparazione proprio dell'arco, come prima                                                                                                                                                      |

`attractItems` accetta `radius`, in blocchi (`4.0`, da 0.5 a 32), e `strength`, quanto forte a ogni tick spinge un oggetto verso di te, in blocchi per tick al quadrato (`0.004`, da 0.0001 a 0.2; la gravità è 0.04). Gli oggetti che non si possono ancora raccogliere vengono lasciati stare. Due pezzi con `attractItems` attirano ciascuno, quindi si sommano. Una chiave impostata su un valore fuori dal suo intervallo registra un errore nel log e usa il valore predefinito.

### Fuochi d'artificio

*oggetti*

Un oggetto `firework` su qualsiasi oggetto, qualunque sia il suo `type`, fa lanciare un razzo con il clic destro. Il razzo è un razzo vanilla, quindi volo, esplosione vanilla e danni funzionano come al solito, e le esplosioni di particelle proprie dell'oggetto si aggiungono sopra.

```json
{
  "type": "basic",
  "cooldown": 20,
  "firework": {
    "mode": "launch",
    "on": "both",
    "flight": 2,
    "consume": true,
    "explosions": [
      { "shape": "large_ball", "colors": ["FFD060", "FFFFFF"], "fade": ["806040"], "trail": false, "twinkle": true }
    ],
    "dispense": true,
    "detonate": "mypack:popcorn_burst",
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework.blast" },
      { "texture": "mypack:particle/popcorn", "count": 20, "pattern": "sphere" },
      { "particle": "mypack:kernel", "speed": 0.3, "delay": 4, "pattern": "points", "points": [[0, 1, 0], [0.7, 0.7, 0], [-0.7, 0.7, 0]] }
    ]
  }
}
```

```json
{
  "firework": {
    "mode": "launch",
    "explosions": [],
    "detonate": {
      "runs": "mypack:popcorn_burst",
      "scriptFile": "scripts/popcorn.js",
      "args": { "kernels": 12 },
      "include": ["scripts/lib/popcorn.js"]
    }
  }
}
```

| Chiave       | Richiesta | Valore                      | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | --------- | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `firework`   | no        | oggetto                     | nessuno     | Un clic destro con l'oggetto lancia o fa esplodere un fuoco d'artificio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `replaceUse` | no        | booleano                    | `false`     | `false`: un oggetto che ha già un clic destro suo (cibo, bevanda, strumento, `rolls`, `locates` e così via) lo mantiene, e il fuoco d'artificio parte solo stando accovacciati. Un oggetto senza un uso proprio spara con un clic normale. `true`: un clic normale spara sempre e l'uso proprio dell'oggetto va perso                                                                                                                                                                                                                                              |
| `mode`       | no        | `launch` o `burst`          | `launch`    | `launch`: un razzo sale per `flight` ed esplode. `burst`: il razzo esplode subito sul bersaglio                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `on`         | no        | `block`, `air` o `both`     | `block`     | `block`: clic destro su un blocco, e il razzo si pianta sulla faccia cliccata come uno vanilla. `air`: clic destro in aria, e parte 2 blocchi avanti nella direzione dello sguardo. `both`: l'uno o l'altro                                                                                                                                                                                                                                                                                                                                                        |
| `flight`     | no        | intero da `0` a `3`         | `1`         | Tempo di volo come in vanilla, dove `1` è circa un secondo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `consume`    | no        | booleano                    | `true`      | `true`: un oggetto viene usato a ogni lancio. In Creativa non se ne usa mai nessuno. `false`: nessun oggetto viene consumato                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `dispense`   | no        | booleano                    | `true`      | `true`: un distributore spara l'oggetto come un razzo: `launch` dal lato verso cui è rivolto, `burst` sul blocco davanti. `false`: il distributore lascia cadere l'oggetto come fa senza `firework`                                                                                                                                                                                                                                                                                                                                                                |
| `explosions` | no        | elenco                      | nessuno     | Le esplosioni vanilla, ciascuna con le chiavi qui sotto. Un elenco vuoto significa nessuna esplosione vanilla e nessun danno vanilla                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `detonate`   | no        | id di funzione o oggetto    | nessuno     | Una funzione eseguita nella posizione del razzo a ogni detonazione, sul server. L'evento di script `firework_burst` scatta nello stesso momento. Una funzione che nessun pack fornisce viene registrata nel log e non parte nulla. La forma a oggetto accetta `runs`, `script` o `scriptFile`, `args` e `include`, tutti facoltativi, come in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Prima parte la funzione, poi lo script, con `pos` associato. Uno script che fallisce viene registrato nel log e non cambia nulla |
| `burst`      | no        | oggetto o elenco di oggetti | nessuno     | Le esplosioni proprie dell'oggetto: particelle dell'oggetto lanciate dalla posizione del razzo quando detona. Un singolo oggetto vale come un elenco di uno                                                                                                                                                                                                                                                                                                                                                                                                        |

**Chiavi di una voce di `explosions`**

| Chiave             | Richiesta | Valore                                                  | Predefinito                     | Cosa fa                                                                             |
| ------------------ | --------- | ------------------------------------------------------- | ------------------------------- | ----------------------------------------------------------------------------------- |
| `shape`            | no        | `small_ball`, `large_ball`, `star`, `creeper` o `burst` | `small_ball`                    | La forma vanilla di quell'esplosione                                                |
| `colors`, `fade`   | no        | elenco di colori esadecimali                            | `colors` bianco, `fade` nessuno | I colori e i colori verso cui sfumano, come le tinture vanilla                      |
| `trail`, `twinkle` | no        | booleano                                                | `false`                         | `true`: la scia e lo scintillio di vanilla. `false`: nessuno dei due viene aggiunto |

**Chiavi di una voce di `burst`**

| Chiave     | Richiesta             | Valore                                  | Predefinito                                                  | Cosa fa                                                                                                                                                                                                                                                                                      |
| ---------- | --------------------- | --------------------------------------- | ------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | senza `texture`       | nome di oggetto                         | nessuno                                                      | L'oggetto di cui le particelle mostrano l'icona. Richiesto a meno che `texture` non sia impostato, altrimenti la voce viene scartata con un errore nel log                                                                                                                                   |
| `texture`  | no                    | percorso di texture                     | nessuno                                                      | Una particella disegnata da una texture invece che da un oggetto: `mypack:particle/popcorn` è `assets/mypack/textures/particle/popcorn.png`. Richiede RDPL sul client; un client senza di esso non vede alcuna particella da questa voce. Con sia `particle` sia `texture`, si usa `texture` |
| `count`    | no                    | intero da `1` a `200`                   | `40`                                                         | Quante particelle                                                                                                                                                                                                                                                                            |
| `speed`    | no                    | decimale                                | `0.3`                                                        | Velocità delle particelle, in blocchi per tick                                                                                                                                                                                                                                               |
| `pattern`  | no                    | `sphere`, `ring`, `fountain` o `points` | `sphere`                                                     | `sphere`: in ogni direzione. `ring`: un cerchio orizzontale piatto. `fountain`: un cono verso l'alto. `points`: l'elenco `points`                                                                                                                                                            |
| `points`   | con `pattern: points` | elenco di `[x, y, z]`                   | nessuno                                                      | Una particella per punto, lanciata in quella direzione scalata a `speed`. `count` viene ignorato. Senza un punto utilizzabile la voce viene scartata                                                                                                                                         |
| `spread`   | no                    | decimale da `0` a `1`                   | `0`                                                          | Variazione casuale aggiunta a ogni direzione                                                                                                                                                                                                                                                 |
| `delay`    | no                    | intero da `0` a `40`                    | `0`                                                          | Tick dopo la detonazione a cui parte questa voce, dal punto in cui il razzo è esploso                                                                                                                                                                                                        |
| `sound`    | no                    | nome di suono                           | l'esplosione quando `explosions` è vuoto, altrimenti nessuno | Un suono che il server riproduce alla detonazione. L'esplosione vanilla riproduce il proprio                                                                                                                                                                                                 |

**Qualsiasi forma è un dato.** Uno schema `points` prende le direzioni che scrivi, quindi un cuore, una lettera o un anello di chicchi non richiede alcun codice. Dagli tante voci quante ne servono alla forma, e usa `delay` per disegnarne una dopo l'altra.

```json
{
  "type": "basic",
  "firework": {
    "mode": "launch",
    "on": "block",
    "explosions": [],
    "burst": [
      { "particle": "mypack:kernel", "count": 30, "speed": 0.25, "pattern": "sphere" },
      {
        "particle": "mypack:corn_cob",
        "speed": 0.3,
        "delay": 10,
        "pattern": "points",
        "points": [[0, 0.6, 0], [0.35, 0.95, 0], [0.7, 0.85, 0], [0.85, 0.5, 0], [0.6, 0.05, 0], [0.3, -0.3, 0], [0, -0.6, 0], [-0.3, -0.3, 0], [-0.6, 0.05, 0], [-0.85, 0.5, 0], [-0.7, 0.85, 0], [-0.35, 0.95, 0]]
      }
    ]
  }
}
```

**Creare un fuoco d'artificio**

Un pack può creare un razzo e una stella come ricette proprie. Le ricette sono dinamiche, quindi nessuna delle due compare nel libro delle ricette né in JEI. Un razzo creato parte con il volo e gli scoppi vanilla dalla sua griglia, non con `flight` ed `explosions` dell'oggetto `firework`, e le sue voci `burst` provengono comunque da quell'oggetto. Un razzo creato senza stella non ha scoppi vanilla e non si aggiungono le `explosions`, come in vanilla.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "item": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "item": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Chiavi di una ricetta di razzo di fuochi d'artificio**

| Chiave      | Obbligatorio | Valore                                   | Predefinito                      | Cosa fa                                                                                                                                                    |
| ----------- | ------------ | ---------------------------------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | sì           | `resourcedatapackloader:firework_rocket` | nessuno                          | Il tipo di ricetta                                                                                                                                         |
| `result`    | no           | oggetto con `item` e `count`             | `minecraft:fireworks`, count `3` | Il razzo creato                                                                                                                                            |
| `paper`     | no           | oggetto                                  | `minecraft:paper`                | L'unica carta che la griglia accetta                                                                                                                       |
| `powder`    | no           | oggetto                                  | `minecraft:gunpowder`            | Il volo: il numero di polvere nella griglia, da `1` a `maxPowder`                                                                                          |
| `star`      | no           | oggetto                                  | `minecraft:firework_charge`      | Ogni stella nella griglia aggiunge il suo scoppio vanilla, dal suo `Explosion`. Una stella senza nessuno non aggiunge nulla. Un numero qualsiasi di stelle |
| `maxPowder` | no           | intero da `1` a `3`                      | `3`                              | La polvere massima che la griglia accetta                                                                                                                  |

**Chiavi di una ricetta di stella di fuochi d'artificio**

| Chiave                | Obbligatorio | Valore                                                  | Predefinito                                                                      | Cosa fa                                                                                                                                                          |
| --------------------- | ------------ | ------------------------------------------------------- | -------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | sì           | `resourcedatapackloader:firework_star`                  | nessuno                                                                          | Il tipo di ricetta                                                                                                                                               |
| `result`              | no           | oggetto con `item` e `count`                            | `minecraft:firework_charge`, count `1`                                           | La stella creata                                                                                                                                                 |
| `powder`              | no           | oggetto                                                 | `minecraft:gunpowder`                                                            | Esattamente una nella griglia crea una nuova stella. Senza, la griglia sfuma una stella dell'oggetto risultato: i suoi coloranti diventano i colori di sfumatura |
| `shapes`              | no           | elenco di oggetti con `ingredient` e `shape`            | palla di fuoco `large_ball`, pepita d'oro `star`, testa `creeper`, piuma `burst` | Le forme. Un `shapes` elencato sostituisce la lista vanilla. Al massimo un oggetto forma nella griglia                                                           |
| `shapes[].ingredient` | sì           | oggetto                                                 | nessuno                                                                          | L'oggetto che dà la forma                                                                                                                                        |
| `shapes[].shape`      | sì           | `small_ball`, `large_ball`, `star`, `creeper` o `burst` | nessuno                                                                          | La forma vanilla che dà                                                                                                                                          |
| `flicker`             | no           | oggetto                                                 | `minecraft:glowstone_dust`                                                       | Aggiunge lo scintillio vanilla. Al massimo uno nella griglia                                                                                                     |
| `trail`               | no           | oggetto                                                 | `minecraft:diamond`                                                              | Aggiunge la scia vanilla. Al massimo una nella griglia                                                                                                           |

I coloranti nella griglia danno i colori, come in vanilla. Un oggetto stella del pack mostra gli stessi colori e la stessa descrizione della forma di una stella vanilla. Un ingrediente che corrisponde a due chiavi, come una polvere che è anche una stella, corrisponde alla prima chiave controllata, quindi polveri e stelle sovrapposte non sono supportate.

**L'innesco è un clic destro.** Lanciare e colpire non sono inneschi, perché nessuna chiave dell'oggetto li descrive. `cooldown` è la normale chiave dell'oggetto e si applica dopo un lancio. Un razzo con `explosions` ferisce le creature vicine esattamente come un razzo vanilla, e con un elenco vuoto non fa alcun danno. La spinta dell'elitra non è coperta.

### Oggetti derivati

*oggetti*

`<namespace>/items/*.json`

Un oggetto derivato è un oggetto vero e proprio, con un nome suo, che funziona secondo il comportamento di un altro oggetto. Indica la base con `item`, come una variante di entità indica la sua `entity`, e il file ottiene una copia della classe e dei campi di quell'oggetto sotto il proprio nome di registro. L'oggetto base resta invariato. Da lì cambi i campi con `set`, fai restituire valori fissi ai metodi con `returns` e inserisci l'oggetto nella collezione di una mod con `addTo`. Un oggetto blocco come base viene registrato nel log e lasciato fuori: copia il suo blocco con un blocco derivato, vedi sotto. L'oggetto prende il suo modello da `assets/<ns>/models/item/<name>.json` come ogni altro oggetto.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "set": {
    "maxDamage": 2000,
    "efficiency": 9.0,
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true,
    "getRarity": "EPIC"
  }
}
```

| Chiave        | Obbligatorio | Valore                                          | Predefinito | Cosa fa                                                                                                                                  |
| ------------- | ------------ | ----------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | sì           | `<mod>:<item>`                                  |             | L'oggetto da copiare. Deve essere registrato quando l'oggetto derivato viene caricato, quindi usa `requires` per una mod che lo fornisce |
| `set`         | no           | oggetto da percorso di campo con punti a valore | nessuno     | Scrive i campi della copia. Vedi `set` più sotto                                                                                         |
| `returns`     | no           | oggetto da nome di metodo a costante            | nessuno     | Fa restituire una costante ai metodi della copia. Vedi `returns` più sotto                                                               |
| `calls`       | no           | oggetto da nome di metodo a script              | nessuno     | Esegue uno script quando viene chiamato un metodo. Vedi `calls` più sotto                                                                |
| `addTo`       | no           | `<fully.qualified.Class>.<member>`              | nessuno     | Aggiunge il nuovo oggetto a una collezione statica di un'altra classe. Vedi `addTo` più sotto                                            |
| `name`        | no           | testo                                           | nessuno     | Il nome visualizzato, come sulle varianti di entità. Una voce `returns` per `getItemStackDisplayName` ha la precedenza, e il log avvisa  |
| `creativeTab` | no           | nome della scheda                               | nessuno     | La scheda in cui compare                                                                                                                 |
| `requires`    | no           | elenco di id di mod                             | nessuno     | Lascia fuori l'oggetto quando una mod elencata non è caricata                                                                            |
| `inherits`    | no           | il file dell'oggetto padre                      | nessuno     | Prende le chiavi del padre. Il `set` del figlio sostituisce per intero quello del padre, non viene unito                                 |

Queste chiavi mantengono il loro significato abituale su un oggetto derivato: `bauble`, `wornEffects`, `wornAttributes`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` e `needs`. Un oggetto derivato con `cooldown`, `firework`, `runs`, `script`, `scriptFile` o `needs` le esegue con un clic destro, in aria o su un blocco, dopo l'uso proprio dell'oggetto base, e uno script che restituisce `"cancel"` salta il tempo di ricarica.

Queste chiavi non fanno nulla su un oggetto derivato, perché appartengono a una classe di oggetto RDPL che la copia non ha. Ognuna presente viene registrata nel log una volta e ignorata: `type`, `variants`, `rolls`, `rollStore`, `locates`, `sleepingBag`, `container`, `containerItem`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket` e `passesTurn`. Il loro effetto, dove c'è, è già nell'oggetto base, oppure lo scrivi con `set` e `returns`.

#### Nominare campi e metodi

I campi e i metodi si scrivono con i nomi vanilla leggibili, non con quelli offuscati: `maxDamage`, `efficiency`, `getRarity`. Il nome viene cercato prima nella classe dell'oggetto base, poi in ogni superclasse sopra di essa, e si usa la prima corrispondenza.

Un metodo che esiste con più liste di parametri va indicato con i tipi dei parametri tra parentesi, usando i nomi semplici delle classi e senza spazi: `getItemStackDisplayName(ItemStack)`, oppure `name(type,type)` per due parametri. Un nome semplice basta quando un solo metodo lo ha. Se il nome è ambiguo, il log elenca le scelte. Un nome che non corrisponde a niente viene registrato nel log e quella voce viene saltata.

#### `set`

`set` è un oggetto con percorsi di campi con punti che portano a valori. `"maxDamage": 2000` scrive il campo `maxDamage` sulla copia. `"toolMaterial.enchantability": 30` entra nell'oggetto contenuto in `toolMaterial` e scrive lì. I campi statici non vengono mai scritti, perché ogni oggetto condividerebbe la modifica.

| Valore JSON         | Tipo del campo                                      | Note                                                                                              |
| ------------------- | --------------------------------------------------- | ------------------------------------------------------------------------------------------------- |
| numero              | `int`, `long`, `short`, `byte`, `float`, `double`   | Solo numeri interi per i tipi interi, e il valore deve rientrare nel tipo                         |
| `true`, `false`     | `boolean`                                           |                                                                                                   |
| testo               | `String`, `char`                                    | Un `char` accetta un testo di un solo carattere                                                   |
| testo               | un enum                                             | Un nome di costante, maiuscolo o minuscolo                                                        |
| testo               | `ResourceLocation`                                  | `mod:name`                                                                                        |
| testo               | `ItemStack`                                         | Uno stack scritto come i file dei pack lo scrivono altrove. Non deve risultare vuoto              |
| testo               | una voce di registro come `Item`, `Block`, `Potion` | Il nome di registro. Deve essere registrata                                                       |
| array               | un array, o una `List`, `Set` o `Collection`        | Ogni elemento segue questa tabella. Un campo collezione viene sostituito per intero, mai aggiunto |
| oggetto             | qualsiasi altro oggetto                             | Un oggetto annidato, vedi sotto                                                                   |
| testo `<ns>:<item>` | qualsiasi altro oggetto                             | Riutilizza l'oggetto che quell'oggetto derivato ha costruito nello stesso percorso, vedi sotto    |

**Oggetti annidati.** Un oggetto JSON sotto `set` ha le stesse tre chiavi del file: `set`, `returns` e `addTo`. Cambia una copia dell'oggetto che il campo contiene, così l'oggetto base e tutto il resto che condivide quell'oggetto mantengono l'originale. È la copia alla scrittura: vengono copiati solo gli oggetti lungo un percorso che scrivi, e ogni altro campo continua a puntare allo stesso oggetto della base.

Un materiale di strumento o di armatura viene copiato come nuova costante di enum, con l'oggetto di riparazione mantenuto. Qualsiasi altro enum come oggetto annidato viene rifiutato, come un oggetto di un pacchetto `java.`. Array e collezioni non vengono attraversati: un percorso non può passarci attraverso, e un campo collezione viene sostituito per intero da un array JSON.

Un testo `"<ns>:<item>"` al posto di un oggetto riutilizza l'oggetto di quell'oggetto derivato nello stesso percorso. Due oggetti derivati possono così condividere un materiale, e quello nominato viene costruito per primo.

**Cosa avevano già copiato i costruttori.** `ItemTool`, `ItemSword` e `ItemArmor` leggono il materiale una volta nel costruttore e tengono i numeri nei propri campi. Cambiare il materiale annidato non cambia quelli. Impostali sull'oggetto: `maxDamage`, `efficiency`, `attackDamage`, `damageReduceAmount`, `toughness`, e il livello di raccolta dentro `toolClasses`. Un materiale annidato cambia solo ciò che viene letto da lui in seguito: l'incantabilità, l'oggetto di riparazione e il nome del materiale dello strumento.

#### `returns`

`returns` è un oggetto da nome di metodo alla costante che il metodo ora restituisce. La copia sovrascrive il metodo e restituisce quel valore. Numeri, booleani e testi si scrivono direttamente. Un enum prende il nome della sua costante, mentre uno stack di oggetti o una voce di registro prende il suo nome come testo, e vengono cercati dopo che tutti gli oggetti si sono registrati, quindi possono nominare un oggetto che si carica più tardi. Un nome che alla fine non risulta ancora registrato viene registrato nel log e resta il comportamento base.

Un metodo viene rifiutato, e la voce lasciata fuori, quando è statico, final, private, package-private fuori dal pacchetto della base, o non ha un valore di ritorno. Anche una costante del tipo sbagliato viene rifiutata. Un oggetto annidato sotto `returns` funziona solo per i metodi senza argomenti: è una copia di ciò che il metodo restituisce, corretta come un oggetto `set` annidato, e la copia è ciò che il metodo restituisce.

#### `calls`

`calls` esegue uno script quando il gioco chiama un metodo, invece di restituire una costante. Le chiavi indicano i metodi come fa `returns`, con i tipi dei parametri quando il nome è sovraccarico. Ogni valore è uno script scritto come ogni altro script RDPL: `script` per il codice in linea o `scriptFile` per un file sotto `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "onItemRightClick": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,IBlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Nome   | Cosa riceve lo script                                                                                                           |
| ------ | ------------------------------------------------------------------------------------------------------------------------------- |
| `self` | L'oggetto stesso                                                                                                                |
| `args` | Un array JavaScript degli argomenti del metodo, in ordine                                                                       |
| `rdpl` | L'API di script. Il mondo è quello tra gli argomenti, se c'è, altrimenti l'overworld, e il giocatore è quello tra gli argomenti |

Il valore con cui termina lo script diventa il risultato del metodo, convertito nel tipo di ritorno: un numero per un tipo numerico, `true` o `false` per un booleano, un oggetto della classe giusta, oppure un testo per una pila di oggetti, un enum o una voce di registro, come le leggono `returns`. Uno script che termina senza valore (`undefined`), che fallisce, o che restituisce un valore del tipo sbagliato lascia girare il metodo base, e il log lo dice una volta per metodo. Un metodo senza valore di ritorno è ammesso qui: lo script gira al suo posto, e il metodo base gira solo se lo script fallisce.

Lo script gira solo sul server logico. Dove un metodo viene chiamato su un client, gira il metodo base. Un metodo viene rifiutato, e la voce lasciata fuori, quando è statico, final, private, o package-private fuori dal pacchetto della base. Quando un metodo è nominato sia in `returns` sia in `calls`, vince `calls` e il log lo dice.

#### `addTo`

`addTo` è `<fully.qualified.Class>.<member>`. Il membro è un campo statico `Collection`, oppure un getter statico senza argomenti scritto con le parentesi vuote, come `com.example.Registry.items()`. Quando tutto si è registrato, il nuovo oggetto viene aggiunto a quella collezione se non ci è già, e solo se il tipo degli elementi della collezione accetta l'oggetto. Usalo per una mod che tiene una propria lista di oggetti, così la copia viene trattata come l'originale.

#### Cosa non riceve una copia

Una copia è un oggetto separato con i campi della base copiati, quindi questi non passano:

- Controlli di identità come `== ModItems.X`, e confronti `getClass`. Il codice che verifica l'oggetto base non riconosce la copia.
- Registrazioni legate all'oggetto base: il suo modello, il suo color handler, le sue voci del dizionario dei minerali, i suoi sottotipi JEI e le sue ricette. Dai alla copia le proprie.
- Effetti collaterali del costruttore, come una registrazione fatta dal costruttore della base.
- Campi non nominati in `set`. Quelli mutabili restano condivisi con la base, quindi una lista o una mappa in uno è la stessa lista o mappa nell'altro.

Una base con sottotipi li mantiene, con un modello per il metadato 0. Imposta `"hasSubtypes": false` in `set` se la copia è un oggetto singolo.

#### Ordine e requires

Un oggetto derivato la cui base è un altro oggetto derivato, o che riutilizza l'oggetto di un altro, viene costruito dopo di esso. Se gli oggetti derivati dipendono l'uno dall'altro in un ciclo, vengono tutti registrati nel log e lasciati fuori. Un oggetto derivato il cui `requires` non è soddisfatto viene saltato, quindi una base di un'altra mod ha bisogno dello stesso `requires`. Un nome di oggetto già registrato viene saltato.

Tre cose lasciano fuori l'intero oggetto: la base manca, la base è un oggetto blocco (per quello si usa un blocco derivato), oppure la classe base è final. Anche una classe caricata da un class loader che non vede RDPL viene lasciata fuori.

#### Esempio di un oggetto della mod che tiene le statistiche nei campi

Alcune mod tengono i numeri di un oggetto in campi semplici, oppure in un materiale che l'oggetto contiene. Un oggetto derivato copia l'oggetto con quei campi, quindi una variante non richiede codice. Copia l'oggetto e usa `set` per i campi che vuoi cambiare. I nomi qui sono un esempio: `othermod`, `power_blade` e i nomi dei campi stanno al posto dei nomi reali di una mod.

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "maxDamage": 3000,
    "attackDamage": 9.0,
    "toolMaterial": "DIAMOND",
    "repairStack": "othermod:steel_ingot:0"
  }
}
```

| Voce           | Cosa cambia                                                                                             |
| -------------- | ------------------------------------------------------------------------------------------------------- |
| `maxDamage`    | Un campo di numeri interi                                                                               |
| `attackDamage` | Un campo decimale                                                                                       |
| `toolMaterial` | Un campo che contiene un materiale da strumento. È un enum, quindi la stringa è il nome di una costante |
| `repairStack`  | Un campo `ItemStack`, scritto come `mod:item` oppure `mod:item:meta`                                    |

L'oggetto base mantiene i suoi numeri. Metti l'icona della copia in `assets/mypack/textures/items/power_blade_plus.png` e il suo modello in `assets/mypack/models/item/power_blade_plus.json`. Una copia non riceve nessuna ricetta né voce del dizionario dei minerali della base, quindi dagliene di proprie.

#### Blocchi derivati

`<namespace>/blocks/*.json`

Un blocco derivato è un blocco vero e proprio, con un nome suo, che funziona secondo il comportamento di un altro blocco. Funziona come un oggetto derivato, con `block` al posto di `item`: il file ottiene una copia della classe e dei campi del blocco base sotto il proprio nome di registro, e il blocco base resta invariato. Un file in `blocks/` con una chiave `block` viene letto come blocco derivato. Il blocco si disegna con i blockstate e i modelli del blocco base, e l'oggetto di un blocco derivato è una copia dell'oggetto blocco della base, sotto lo stesso nome di registro, che mostra il modello dell'oggetto base. Una base senza oggetto dà un blocco derivato senza oggetto.

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| Chiave        | Obbligatoria | Valore                                | Predefinito | Cosa fa                                                                                                                             |
| ------------- | ------------ | ------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | sì           | `<mod>:<block>`                       |             | Il blocco da copiare. Deve essere registrato quando il blocco derivato si carica, quindi usa `requires` per una mod che lo fornisce |
| `set`         | no           | oggetto da percorso di campo a valore | nessuno     | Scrive i campi della copia, come `set` su un oggetto derivato                                                                       |
| `returns`     | no           | oggetto da nome di metodo a costante  | nessuno     | Fa restituire una costante ai metodi della copia, come `returns` su un oggetto derivato                                             |
| `calls`       | no           | oggetto da nome di metodo a script    | nessuno     | Esegue uno script quando il gioco chiama un metodo della copia, come `calls` su un oggetto derivato                                 |
| `addTo`       | no           | `<fully.qualified.Class>.<member>`    | nessuno     | Aggiunge il nuovo blocco a una collezione statica di un'altra classe, come `addTo` su un oggetto derivato                           |
| `name`        | no           | testo                                 | nessuno     | Il nome visualizzato. Una voce `returns` per `getLocalizedName()` ha la precedenza                                                  |
| `creativeTab` | no           | nome della scheda                     | nessuno     | La scheda in cui compare                                                                                                            |
| `requires`    | no           | elenco di id di mod                   | nessuno     | Lascia fuori il blocco quando una mod elencata non è caricata                                                                       |
| `inherits`    | no           | il file del blocco padre              | nessuno     | Prende le chiavi del padre. Un `set` del figlio sostituisce quello del padre per intero, non viene unito                            |

Nomi dei campi e dei metodi, oggetti annidati e le regole su ciò che una copia non riceve sono quelli di un oggetto derivato sopra. Un nome di blocco già registrato viene saltato. Un blocco derivato non ha bisogno di file di modello propri, e una ricetta o una voce del dizionario dei minerali della base non viene copiata.

Una copia di un blocco `container` o rilevatore del pack si comporta come la sua base, ma i collegamenti del contenitore non vengono riportati: restano sulla base. Una copia del rilevatore fa scattare il nome del rilevatore della base. Il log avvisa per entrambi.

`calls` su un blocco derivato nomina i metodi della classe del blocco con i loro nomi a runtime, con i tipi dei parametri quando il nome è sovraccarico, e ogni valore è uno script, esattamente come su un oggetto derivato. Il blocco qui sotto risponde a un clic destro e imposta la propria durezza da uno script.

```json
{
  "block": "minecraft:stone",
  "name": "Script Stone",
  "calls": {
    "onBlockActivated": { "script": "rdpl.actionbar('Clicked'); true" },
    "getBlockHardness(IBlockState,World,BlockPos)": { "script": "4.5" }
  }
}
```

| Nome   | Cosa riceve lo script                                                                                                                                                           |
| ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | Il blocco derivato                                                                                                                                                              |
| `args` | Un array JavaScript degli argomenti del metodo, in ordine                                                                                                                       |
| `rdpl` | L'API di script. Il mondo è quello tra gli argomenti (un `World`, o un `IBlockAccess` che è un mondo) se c'è, altrimenti l'overworld, e il giocatore è quello tra gli argomenti |

Il risultato viene convertito nel tipo di ritorno del metodo, e uno script che restituisce `undefined`, fallisce o restituisce il tipo sbagliato lascia girare il metodo base, come su un oggetto derivato. Lo script gira solo sul server logico; una chiamata fatta su un client esegue il metodo base.

#### Messaggi del log

`{}` indica un nome o un valore che il log inserisce al suo posto. Per un blocco derivato le righe che dicono `Derived item {}` leggono invece `Derived block {}`.

| Messaggio                                                                                                                 | Cosa significa                                                                               |
| ------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` manca o non è un nome di oggetto                                                      |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` o `returns` non è un oggetto                                                           |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Una chiave dell'elenco sopra è su un oggetto derivato                                        |
| `An item named {} is already registered, skipping the pack definition`                                                    | Il nome di registro è già preso                                                              |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | L'oggetto base non esiste, aggiungi `requires` per la sua mod                                |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | La base è un oggetto blocco                                                                  |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | La classe base è final                                                                       |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | La classe base arriva da un class loader che RDPL non raggiunge                              |
| `Could not make a class for derived item {}`                                                                              | La classe della copia non si è definita, segue la stack trace                                |
| `Derived item {} could not be made, leaving it out`                                                                       | Un altro errore ha fermato l'oggetto, segue la stack trace                                   |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Un ciclo tra basi o oggetti riutilizzati, ogni oggetto del ciclo viene lasciato fuori        |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` e una voce `getItemStackDisplayName` in `returns` sono entrambi impostati             |
| `{} has no field named {}`                                                                                                | Un percorso in `set` non nomina nessun campo                                                 |
| `{} has no method named {}`                                                                                               | Un nome in `returns` o `calls` non corrisponde a nessun metodo                               |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Un metodo sovraccaricato richiede `name(type,type)`                                          |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Due chiavi `returns` nominano lo stesso metodo                                               |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | Il metodo è rifiutato: è statico, final, private, package-private, o non restituisce nulla   |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | La costante è del tipo sbagliato per il metodo                                               |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Uno stack o una voce di registro in `returns` nomina qualcosa che non è mai stato registrato |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Un oggetto annidato su un metodo con parametri                                               |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Non c'è un oggetto sorgente da copiare                                                       |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | Il metodo è rifiutato: è statico, final, private o package-private                           |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | Il valore di `calls` non è un oggetto con un solo `script` o `scriptFile`                    |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Un metodo è nominato in entrambe le chiavi, e gira solo lo script                            |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Due chiavi `calls` nominano lo stesso metodo                                                 |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | Lo script non si è compilato o ha lanciato un errore, registrato una volta per metodo        |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | Il valore non può diventare il tipo di ritorno del metodo, registrato una volta per metodo   |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | Il metodo ha restituito null sulla base                                                      |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | La chiamata del metodo sulla base non è riuscita                                             |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | La scrittura di un campo non è riuscita, segue la causa                                      |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Un percorso passa per un campo null                                                          |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | Il percorso termina su un campo statico                                                      |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Un oggetto annidato su un campo null                                                         |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | Il valore non rientra nel tipo del campo, vedi la tabella dei valori                         |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Un oggetto riutilizzato non esiste a quel percorso                                           |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Un percorso o un oggetto annidato entra in un array o in una collezione                      |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Un enum diverso da un materiale, o un oggetto `java.`, come oggetto annidato                 |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Un oggetto annidato ha una chiave diversa da `set`, `returns` e `addTo`                      |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Un `set` o `returns` annidato non è un oggetto                                               |
| `Could not make a material named {} for derived item {}`                                                                  | La copia del materiale di strumento o armatura non è riuscita                                |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` non ha classe e membro                                                               |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | Il membro non è stato trovato                                                                |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | Il membro non è una collezione                                                               |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | Il tipo degli elementi della collezione non accetta l'oggetto                                |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` non è riuscito, per esempio la classe non esiste                                     |
| `Registered {} derived item(s) from packs`                                                                                | La riga di riepilogo, con il numero di oggetti creati                                        |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | Il blocco base non esiste, aggiungi `requires` per la sua mod                                |
| `A block named {} is already registered, skipping the pack definition`                                                    | Il nome di registro del blocco è già preso                                                   |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | Il nome di registro di un blocco derivato è già preso da un oggetto                          |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | Il blocco base non ha un oggetto, quindi il blocco derivato non ne ottiene uno               |
| `Registered {} derived block(s) from packs`                                                                               | La riga di riepilogo, con il numero di blocchi creati                                        |

### Chiavi delle varianti degli oggetti

*oggetti*

| Chiave       | Obbligatorio  | Valore                                     | Predefinito | Cosa fa                                                                                                                                                                                                                     |
| ------------ | ------------- | ------------------------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`       | sì            | da 0 a 15                                  |             | Il valore di metadati che questa variante rivendica                                                                                                                                                                         |
| `maxSize`    | no            | da 1 a 64                                  | `64`        | Dimensione della pila                                                                                                                                                                                                       |
| `rarity`     | no            | `common`, `uncommon`, `rare`, `epic`       | `common`    | Colore del nome nel tooltip                                                                                                                                                                                                 |
| `healAmount` | cibo, bevanda | intero, mezzi cosciotti                    | `0`         | Fame ripristinata                                                                                                                                                                                                           |
| `saturation` | cibo, bevanda | decimale                                   | `0.0`       | Saturazione ripristinata                                                                                                                                                                                                    |
| `oreDict`    | no            | elenco di nomi del dizionario dei minerali | nessuno     | Nomi del dizionario dei minerali con cui è registrata questa variante                                                                                                                                                       |
| `potion`     | food, drink   | `potion,duration,amplifier`                | nessuno     | Un effetto applicato quando la variante viene mangiata o bevuta. Una quarta parte, `true`, lo rende ambientale. Un effetto benefico viene nominato nel tooltip                                                              |
| `potions`    | cibo, bevanda | elenco di oggetti                          | nessuno     | Più effetti applicati quando la variante viene mangiata o bevuta, ciascuno con `potion` (un nome di effetto), `duration` (tick, `200`), `amplifier` (`0`) e `chance` (percentuale, `100`; ogni voce tira per conto proprio) |

### Armi

*oggetti*

Un oggetto può arrivare più lontano dei `3.0` blocchi del gioco, ferire le creature intorno al suo bersaglio o percorrere una catena di colpi. Le chiavi vanno nel file dell'oggetto, accanto a `attackSpeed`. L'esempio omette le altre chiavi.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 6.0, "width": 1.5 } }
    ]
  }
}
```

`attackReach` è la distanza a cui arriva un colpo con l'oggetto nella mano principale, in blocchi, sopra `0` e al massimo `64`. Vale anche per il clic destro sulle creature. La modalità creativa mantiene la sua portata extra in più, e un blocco si raggiunge solo fin dove il gioco lo consente.

`sweep` ferisce le altre creature intorno al bersaglio quando un colpo va a segno a piena forza, cioè oltre il 90% del ricarico dell'attacco. Accetta queste chiavi:

| Chiave   | Obbligatorio | Valore                         | Predefinito | Cosa fa                                                |
| -------- | ------------ | ------------------------------ | ----------- | ------------------------------------------------------ |
| `shape`  | no           | `box`, `arc`, `line`, `circle` | `box`       | La forma che sceglie le creature. Vedi sotto           |
| `reach`  | no           | decimale, da 0.1 a 64          | `3.0`       | Fin dove arriva la forma, in blocchi                   |
| `angle`  | no           | decimale, da 1 a 360           | `90.0`      | Per `arc`, l'ampiezza del ventaglio in gradi           |
| `width`  | no           | decimale, da 0.1 a 64          | `1.0`       | Per `line`, la larghezza della striscia in blocchi     |
| `damage` | no           | decimale, da 0 a 10            | `0.5`       | La parte del danno del colpo che subisce ogni creatura |

- `box` è il colpo ad area del gioco stesso: le creature accanto al bersaglio, a non più di `attackReach` blocchi dal giocatore, quello dell'oggetto (`3.0` senza). Le altre chiavi vengono ignorate.
- `arc` è un ventaglio davanti al giocatore, largo `angle` gradi e lungo `reach` blocchi, per le creature all'incirca all'altezza del giocatore.
- `line` è una striscia larga `width` blocchi lungo la linea di vista del giocatore, lunga `reach` blocchi.
- `circle` sono tutte le creature a non più di `reach` blocchi dal giocatore, all'incirca alla sua altezza, davanti o dietro.

`combo` fa percorrere `steps` ai colpi dati a non più di `window` tick l'uno dall'altro, un passo per colpo, e ricomincia dopo l'ultimo:

| Chiave   | Obbligatorio | Valore                 | Predefinito | Cosa fa                                                         |
| -------- | ------------ | ---------------------- | ----------- | --------------------------------------------------------------- |
| `window` | no           | intero, tick, almeno 1 | `30`        | L'intervallo massimo tra due colpi che conta ancora come catena |
| `steps`  | sì           | elenco di passi        |             | Un passo per colpo. Almeno uno                                  |

Ogni passo accetta queste chiavi:

| Chiave   | Obbligatorio | Valore               | Predefinito             | Cosa fa                                                                             |
| -------- | ------------ | -------------------- | ----------------------- | ----------------------------------------------------------------------------------- |
| `damage` | no           | decimale, da 0 a 100 | `1.0`                   | Moltiplica il danno del colpo prima dell'armatura                                   |
| `sweep`  | no           | oggetto JSON         | lo `sweep` dell'oggetto | Sostituisce lo `sweep` dell'oggetto per questo colpo, con le stesse chiavi di sopra |

Solo un colpo a piena forza fa avanzare un combo o colpisce ad area. Un colpo più debole azzera il combo e non riceve né il danno del passo né un colpo ad area. L'avanzamento è tenuto per giocatore in memoria e non viene mai salvato. Uscire dal gioco, passare a un altro oggetto o lasciar scadere `window` lo azzera. Un colpo ad area non ferisce mai il giocatore, il bersaglio, gli alleati, gli spettatori né i supporti per armatura marcatori, e ogni creatura subisce `damage` volte il colpo dopo il moltiplicatore del passo. Un colpo il cui danno base non supera l'ultimo danno del bersaglio viene scartato dalla resistenza al danno prima che si applichi il moltiplicatore del passo, quindi un passo non può aumentarlo; riguarda solo velocità d'attacco pari o superiori a 2.

`fireSeconds` imposta il bersaglio in fiamme per quel numero di secondi a ogni colpo dell'oggetto che va a segno, in secondi interi, `0` o più. `fireSkips` elenca i mob che non incendia mai, per id o tipo (`"fireSkips": ["#skeleton"]` con un finisher sugli scheletri), scritto come `finisher.targets`; senza `fireSeconds` non fa nulla e il log lo segnala.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` elenca gli effetti che vengono tirati a ogni colpo andato a segno. Ogni voce tira la propria `chance` una volta per colpo. La pozione va al bersaglio; con un `radius` sopra 0 va anche a ogni creatura entro quel numero di blocchi dal bersaglio, mai al giocatore, ai compagni di squadra, agli spettatori o ai supporti per armatura marcatori. `extraDamage` si aggiunge al colpo sul bersaglio e viene inflitto separatamente a ciascuna di quelle creature, così il bersaglio non viene colpito due volte. Il danno ad area non fa scattare di nuovo l'oggetto. `swept` dà la pozione anche a ogni creatura che un `sweep` ha ferito.

| Chiave        | Obbligatorio | Valore                | Predefinito | Cosa fa                                                                                                           |
| ------------- | ------------ | --------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------- |
| `potion`      | no           | id di pozione         | nessuno     | L'effetto da applicare. Lascialo fuori per il solo danno; una voce con né `potion` né `extraDamage` viene saltata |
| `duration`    | no           | intero, tick, 1 o più | `100`       | Quanto dura l'effetto                                                                                             |
| `amplifier`   | no           | intero, 0 o più       | `0`         | Il livello dell'effetto meno uno                                                                                  |
| `chance`      | no           | decimale, da 0 a 1    | `1.0`       | Probabilità per colpo andato a segno                                                                              |
| `radius`      | no           | decimale, da 0 a 16   | `0`         | `0` significa solo il bersaglio                                                                                   |
| `extraDamage` | no           | decimale, da 0 a 100  | `0`         | Si aggiunge al colpo, e viene inflitto a ogni creatura nel raggio                                                 |
| `swept`       | no           | `true` o `false`      | `false`     | Applica la pozione anche alle creature che un `sweep` ha ferito                                                   |
| `particles`   | no           | nome di particella    | nessuno     | Particelle su ogni creatura colpita, visibili a tutti i client                                                    |
| `sound`       | no           | id di suono           | nessuno     | Riprodotto una volta sul bersaglio                                                                                |

`unbreakable` rimuove la durabilità dell'oggetto, quindi non si consuma mai e non mostra alcuna barra. `noBlockBreak` impedisce che un blocco si rompa mentre l'oggetto è tenuto nella mano principale, in sopravvivenza e in creativa. Entrambe funzionano sugli oggetti RDPL e sugli oggetti derivati.

`finisher` aggiunge un colpo di grazia dopo che il colpo del gioco è andato a segno. Il colpo del gioco resta intero: il suo contraccolpo, lo `sweep` e l'usura della durabilità restano, e l'uccisione accredita comunque il giocatore, quindi esperienza e drop da uccisione di giocatore arrivano come al solito. Alla fine del tick del server ogni bersaglio ancora vivo ha la sua invulnerabilità dopo un colpo azzerata, subisce la `health` e il `damage` del finisher, e viene spinto. Un bersaglio morto, scaricato o rimosso nel frattempo viene saltato.

```json
{
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Chiave       | Obbligatorio | Valore                                   | Predefinito | Cosa fa                                                                                                                                                                 |
| ------------ | ------------ | ---------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | sì           | elenco di id di entità                   |             | I mob che ricevono il colpo di grazia. Elenca ogni scheletro per id; anche le categorie `#monster`, `#creature`, `#ambient`, `#water_creature` e `#skeleton` funzionano |
| `health`     | no           | decimale sopra 0                         | nessuno     | Imposta prima la vita del bersaglio a questo valore                                                                                                                     |
| `damage`     | no           | decimale sopra 0                         | nessuno     | Poi infligge questo danno fisso senza un attaccante                                                                                                                     |
| `damageType` | no           | nome di fonte di danno                   | `generic`   | La fonte di quel danno: `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor`, `generic`, `fireworks`, o qualsiasi altro nome                           |
| `push`       | no           | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`, `0`    | Una spinta laterale casuale fino a `horizontal` in entrambe le direzioni e una spinta verso l'alto fino a `vertical`, ciascuna da 0 a 64                                |

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` funziona sugli oggetti `tool`. Tenendo premuto l'uso l'oggetto si carica, e rilasciando lancia il giocatore nella direzione in cui guarda, in proporzione a quanto a lungo ha tenuto premuto (fino a `maxTicks`); rilasciando prima di `minTicks` non succede nulla. Caricare rallenta il passo, come succede con l'arco. `landingSlam` funziona su ogni oggetto con chiavi di arma: mentre l'oggetto è tenuto nella mano principale si conta il tempo passato in aria, e atterrando dopo almeno `minAirTicks` ogni creatura entro `radius` blocchi, esclusi il giocatore, i compagni di squadra, gli spettatori e i supporti per armatura marcatori, subisce un danno pari a `damage` volte il tempo in aria diviso `fullAirTicks` (al massimo 1), riceve la pozione, viene spinta via e sollevata. Un semplice salto dura circa 12 tick in aria, quindi tieni `minAirTicks` sopra questo valore a meno che ogni salto debba essere uno schianto. Le due chiavi sono indipendenti.

| Chiave                     | Obbligatorio | Valore                | Predefinito | Cosa fa                                                                           |
| -------------------------- | ------------ | --------------------- | ----------- | --------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | no           | intero, tick, 0 o più | `10`        | Tick di pressione prima che un rilascio lanci                                     |
| `chargeLeap.maxTicks`      | no           | intero, tick, 1 o più | `40`        | Tick di pressione per il lancio pieno; sotto `minTicks` viene alzato a `minTicks` |
| `chargeLeap.upward`        | no           | decimale, da 0 a 8    | `1.25`      | Velocità verso l'alto a carica piena                                              |
| `chargeLeap.forward`       | no           | decimale, da 0 a 8    | `1.0`       | Velocità in avanti a carica piena                                                 |
| `chargeLeap.cooldown`      | no           | intero, tick, 0 o più | `0`         | Attesa sull'oggetto dopo un lancio                                                |
| `chargeLeap.onGround`      | no           | `true` o `false`      | `true`      | La carica inizia e il lancio avviene solo stando a terra                          |
| `landingSlam.radius`       | no           | decimale, da 0.5 a 32 | `6`         | Blocchi intorno al giocatore                                                      |
| `landingSlam.damage`       | no           | decimale, da 0 a 1000 | `0`         | Danno a piena aria                                                                |
| `landingSlam.minAirTicks`  | no           | intero, 1 o più       | `5`         | Tempo in aria necessario per uno schianto                                         |
| `landingSlam.fullAirTicks` | no           | intero, 1 o più       | `35`        | Tempo in aria per il danno pieno; sotto `minAirTicks` viene alzato a quello       |
| `landingSlam.potion`       | no           | id di pozione         | nessuno     | Effetto dato a ogni creatura colpita                                              |
| `landingSlam.duration`     | no           | intero, tick, 1 o più | `100`       | Durata dell'effetto                                                               |
| `landingSlam.amplifier`    | no           | intero, 0 o più       | `0`         | Il livello dell'effetto meno uno                                                  |
| `landingSlam.knockback`    | no           | decimale, da 0 a 16   | `0`         | Spinta via dal giocatore; la resistenza al contraccolpo la riduce                 |
| `landingSlam.lift`         | no           | decimale, da 0 a 4    | `0`         | Spinta verso l'alto su ogni creatura                                              |
| `landingSlam.particles`    | no           | nome di particella    | nessuno     | Particelle ai piedi del giocatore, visibili a tutti i client                      |
| `landingSlam.sound`        | no           | id di suono           | nessuno     | Riprodotto una volta ai piedi del giocatore                                       |

## Fluidi

*blocchi e oggetti*

`<namespace>/fluids/*.json`

Il percorso del file è il nome di registro del fluido, a meno che `name` non lo sovrascriva.

```json
{
  "name": "molten_ruby",
  "still": "mypack:blocks/molten_ruby_still",
  "flow": "mypack:blocks/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:blocks/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "isFinite": false,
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

| Chiave        | Obbligatorio | Valore                                  | Predefinito                         | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------- | ------------ | --------------------------------------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | no           | stringa                                 | il nome del file                    | Il nome di registro del fluido                                                                                                                                                                                                                                                                                                                                                                          |
| `still`       | no           | percorso della texture                  | acqua vanilla ferma                 | Texture del fluido fermo                                                                                                                                                                                                                                                                                                                                                                                |
| `flow`        | no           | percorso della texture                  | acqua vanilla che scorre            | Texture del fluido che scorre                                                                                                                                                                                                                                                                                                                                                                           |
| `color`       | no           | colore esadecimale                      | nessuno                             | Tinta applicata a quelle texture                                                                                                                                                                                                                                                                                                                                                                        |
| `bucket`      | no           | booleano                                | `true`                              | `true`: registra un secchio per esso. `false`: non ne viene registrato alcuno                                                                                                                                                                                                                                                                                                                           |
| `luminosity`  | no           | da 0 a 15                               | `0`                                 | Luce emessa                                                                                                                                                                                                                                                                                                                                                                                             |
| `density`     | no           | intero                                  | `1000`                              | Un valore negativo galleggia verso l'alto, come un gas                                                                                                                                                                                                                                                                                                                                                  |
| `temperature` | no           | intero, kelvin                          | `300`                               | L'acqua è 300, la lava 1300                                                                                                                                                                                                                                                                                                                                                                             |
| `viscosity`   | no           | intero                                  | `1000`                              | Quanto lentamente scorre. L'acqua è 1000, la lava 6000                                                                                                                                                                                                                                                                                                                                                  |
| `gaseous`     | no           | booleano                                | `false`                             | `true`: trattato come un gas. `false`: non lo è                                                                                                                                                                                                                                                                                                                                                         |
| `creativeTab` | no           | nome della scheda                       | nessuno                             | La scheda in cui compare il secchio. Il blocco del fluido va nella stessa scheda; una scheda indicata qui che nessun file definisce viene creata                                                                                                                                                                                                                                                        |
| `rarity`      | no           | `common`, `uncommon`, `rare`, `epic`    | `common`                            | La rarità del fluido                                                                                                                                                                                                                                                                                                                                                                                    |
| `overlay`     | no           | percorso della texture                  | nessuno                             | Texture disegnata su un lato del fluido che poggia contro una faccia solida, come il vetro                                                                                                                                                                                                                                                                                                              |
| `fillSound`   | no           | nome del suono                          | il suono di riempimento del secchio | Riprodotto quando il fluido viene raccolto. Un suono che non esiste viene segnalato nel log e si usa il predefinito                                                                                                                                                                                                                                                                                     |
| `emptySound`  | no           | nome del suono                          | il suono di svuotamento del secchio | Riprodotto quando il fluido viene versato, con lo stesso ripiego                                                                                                                                                                                                                                                                                                                                        |
| `isFinite`    | no           | booleano                                | `false`                             | `true`: il fluido nel mondo ha una quantità fissa che si diffonde e si assottiglia invece di scorrere da una sorgente. Delle impostazioni `block`, `potions`, `quantaPerBlock` e della velocità di flusso si applicano, ma le altre regole sotto [Flusso](#flusso), [Creature](#creature), [Oggetti a terra](#oggetti-a-terra) e [Reazioni](#reazioni) non lo raggiungono. `false`: un fluido ordinario |
| `block`       | no           | oggetto JSON o `false`                  |                                     | `false`: il fluido non ottiene un blocco nel mondo, vedi sotto. Un oggetto: il blocco del fluido. `material` (`water`), `flammability` (`0`), `fireSpread` (`0`), `quantaPerBlock` (`0`), `potions` (nessuno, un elenco di effetti dati a chiunque vi si trovi dentro, ciascuno scritto `potion,duration,amplifier` con una quarta parte facoltativa `true` per uno ambientale)                         |
| `requires`    | no           | elenco di id di mod o namespace di pack | nessuno                             | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                                                                                                                                                                   |

Un fluido con `"block": false` non ha alcun blocco nel mondo. Serve per serbatoi, ricette e secchi, e il suo secchio non può essere versato. Lasciare fuori `block`, o scrivere un oggetto, si comporta come prima.

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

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
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true },
      { "dimensions": ["overworld"], "environments": ["storm"], "flowTicks": 20 }
    ]
  }
}
```

| Chiave        | Obbligatorio | Valore            | Predefinito           | Cosa fa                                                                                                                                                                                                                                                                                                                                                                     |
| ------------- | ------------ | ----------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | no           | intero, 1 o più   | da `viscosity`        | Tick tra un passo di flusso e il successivo. Ha la precedenza su `viscosity` solo per il flusso                                                                                                                                                                                                                                                                             |
| `spread`      | no           | intero, da 1 a 15 | da `quantaPerBlock`   | Blocchi che una sorgente raggiunge lateralmente. Ha la precedenza su `quantaPerBlock`. Le versioni moderne si fermano a 7 e registrano un avviso                                                                                                                                                                                                                            |
| `infinite`    | no           | booleano          | `false`               | `true`: due sorgenti accanto a un blocco che scorre, con un solido o una sorgente oltre, creano una nuova sorgente. `false`: non ne crea mai una                                                                                                                                                                                                                            |
| `byDimension` | no           | elenco di righe   | nessuno               | Vince la prima riga i cui `dimensions` corrispondono, e i cui `environments` corrispondono quando li imposta. Ogni riga richiede `dimensions` e può impostare `environments`, `flowTicks`, `spread` e `infinite`. Una chiave omessa torna al valore del fluido                                                                                                              |
| `rain`        | no           | oggetto           | nessuno (disattivato) | Trasforma un blocco in flusso di questo fluido in una sorgente mentre piove su di esso, a cielo aperto, in un bioma piovoso. Stessi membri di `rain` in un file di regole dei fluidi (`biomes`, `dimensions`, `chance`, `maxLevel`, `minHeight`, `maxHeight`, `seaLevel`, `inClaims`), con `maxLevel` fino a 15. Funziona per i fluidi il cui `material` è `water` o `lava` |
| `infiniteIn`  | no           | oggetto           | nessuno               | `biomes` e/o `dimensions`: dove due sorgenti accanto a un blocco che scorre creano una nuova sorgente anche quando `infinite` è `false`. Si aggiunge a `infinite`, non lo rimuove mai                                                                                                                                                                                       |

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
| `drown`       | no           | booleano           | `true` sull'acqua, altrimenti `false`                              | `true`: l'aria si esaurisce con la testa nel fluido. Compare la barra dell'aria. `false`: l'aria non si esaurisce                                                                                                                                                           |
| `swim`        | no           | booleano           | `true` sull'acqua, altrimenti `false`                              | `true`: movimento di nuoto. Spegne anche il fuoco e azzera la distanza di caduta, come fa l'acqua. `false`: nessuno di questi                                                                                                                                               |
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
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt", "dimensions": ["the_nether"], "environments": ["storm"] },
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

| Chiave           | Obbligatorio | Valore                                                         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ---------------- | ------------ | -------------------------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`       | sì           | id di blocco, id di fluido, `#tag`, oppure un elenco di questi | nessuno     | Il blocco o il fluido che la regola cerca. Un id di fluido corrisponde sia alla sua sorgente sia ai suoi blocchi che scorrono. Una voce che non indica nulla registra un errore, e una regola senza voce utilizzabile viene scartata                                                                                                                                                                                         |
| `faces`          | no           | elenco di `down`, `up`, `north`, `south`, `west`, `east`       | tutte e sei | Quali lati del fluido contano. Vince la prima corrispondenza in quell'ordine                                                                                                                                                                                                                                                                                                                                                 |
| `chance`         | no           | decimale, da 0 a 1                                             | `1`         | Tirata a ogni controllo. Un fallimento lascia provare la regola successiva                                                                                                                                                                                                                                                                                                                                                   |
| `interval`       | no           | intero, 20 o più                                               | disattivato | Ricontrolla un contatto stabile ogni tot tick. Senza, una pozza ferma non reagisce affatto; vedi le note sotto                                                                                                                                                                                                                                                                                                               |
| `becomes`        | no           | stato del blocco                                               | nessuno     | In cosa diventa il blocco toccato                                                                                                                                                                                                                                                                                                                                                                                            |
| `drops`          | no           | booleano                                                       | `false`     | `true`: il blocco toccato lascia cadere i suoi oggetti quando `becomes` lo sostituisce. `false`: non li lascia cadere                                                                                                                                                                                                                                                                                                        |
| `source`         | no           | stato del blocco                                               | nessuno     | In cosa diventa questo punto quando è una sorgente. `minecraft:air` consuma il fluido                                                                                                                                                                                                                                                                                                                                        |
| `flowing`        | no           | stato del blocco                                               | nessuno     | In cosa diventa questo punto quando scorre                                                                                                                                                                                                                                                                                                                                                                                   |
| `explosion`      | no           | oggetto JSON                                                   | nessuno     | Un'esplosione. `power` (un float sopra 0, obbligatorio), `fire` (`false`), `grief` (`true`), `at` (`touching` o `self`, predefinito `touching`). Con `grief` a `false` danneggia le entità e lascia intatti i blocchi                                                                                                                                                                                                        |
| `sound`          | no           | id di suono                                                    | nessuno     | Riprodotto nel punto                                                                                                                                                                                                                                                                                                                                                                                                         |
| `particles`      | no           | nome di particella                                             | nessuno     | Inviata dal server nel punto                                                                                                                                                                                                                                                                                                                                                                                                 |
| `function`       | no           | id di funzione o oggetto                                       | nessuno     | Eseguita nel punto, nella sua dimensione, con livello di permesso 2, senza output. La forma a oggetto accetta `runs`, `script` o `scriptFile`, `args` e `include`, tutti facoltativi. Prima parte la funzione, poi lo script, con `pos` e `state` associati, come in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Uno script che fallisce viene registrato nel log e non cambia nulla |
| `dimensions`     | no           | elenco di nomi di dimensione                                   | qualsiasi   | La regola viene provata solo in queste dimensioni. Gli stessi nomi di `byDimension`                                                                                                                                                                                                                                                                                                                                          |
| `environments`   | no           | elenco di nomi di ambiente                                     | qualsiasi   | La regola viene provata solo dove uno di questi ambienti è attivo sul fluido. Quando è impostato anche `dimensions`, devono corrispondere entrambi                                                                                                                                                                                                                                                                           |
| `respectsClaims` | no           | booleano                                                       | `false`     | `true`: la reazione non piazza nulla in un chunk reclamato                                                                                                                                                                                                                                                                                                                                                                   |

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
    "biomes": ["minecraft:ocean", "#RIVER"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#RIVER"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

Un fluido del pack non ha bisogno di questo file per i propri contatti. Le sue `reactions` indicano già il fluido vanilla che incontra.

Con `rain`, la pioggia trasforma l'acqua bassa in sorgenti. Ogni volta che vanilla sceglie una colonna per la neve o un calderone in un chunk caricato vicino a un giocatore e lì piove, l'acqua che scorre in cima a quella colonna, a cielo aperto, può diventare una sorgente. Quando più file contengono `rain`, decide il primo che corrisponde alla colonna.

Queste regole funzionano con `vanillaClients`. Sono solo stato del server, quindi un client semplice non ha bisogno di nulla dal pack. Una regola che nomina un blocco che il server non registra viene scartata con il suo errore.

| Chiave                | Obbligatorio | Valore                  | Predefinito           | Cosa fa                                                                                                                                                                                                                                               |
| --------------------- | ------------ | ----------------------- | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | no           | oggetto                 | nessuno (vanilla)     | `fluid` deve essere `minecraft:water`. Due sorgenti accanto a un blocco che scorre ne creano una terza solo nei luoghi elencati; altrove mai. Chiave omessa: regola vanilla ovunque. I file della lava la ignorano con un errore.                     |
| `infinite.biomes`     | no           | elenco di testi         | qualsiasi bioma       | ID di bioma, oppure `#` seguito da un tipo di BiomeDictionary, come `#OCEAN`.                                                                                                                                                                         |
| `infinite.dimensions` | no           | elenco di testi         | qualsiasi dimensione  | Stessi nomi di `byDimension`. Se sono dati entrambi gli elenchi, il luogo deve corrispondere a entrambi.                                                                                                                                              |
| `rain`                | no           | oggetto                 | nessuno (disattivato) | `fluid` deve essere `minecraft:water`. Trasforma l'acqua che scorre in una sorgente mentre piove su di essa, come descritto sopra. I file della lava la ignorano con un errore, e una chiave sconosciuta al suo interno scarta la voce con un errore. |
| `rain.biomes`         | no           | elenco di testi         | qualsiasi bioma       | Come `infinite.biomes`.                                                                                                                                                                                                                               |
| `rain.dimensions`     | no           | elenco di testi         | qualsiasi dimensione  | Come `infinite.dimensions`.                                                                                                                                                                                                                           |
| `rain.chance`         | no           | numero intero, 1 o più  | 160                   | Una colonna ogni tot tra quelle scelte si converte. Un valore più basso è più veloce; 1 converte ogni colonna scelta.                                                                                                                                 |
| `rain.maxLevel`       | no           | numero intero, da 1 a 7 | 4                     | L'acqua che scorre dal livello 1 fino a questo livello si converte. Il livello 1 sta accanto a una sorgente e il 7 è il bordo più sottile. L'acqua che cade non si converte mai.                                                                      |
| `rain.minHeight`      | no           | numero intero           | nessuna               | Y più basso a cui può trovarsi il blocco d'acqua.                                                                                                                                                                                                     |
| `rain.maxHeight`      | no           | numero intero           | nessuna               | Y più alto a cui può trovarsi il blocco d'acqua.                                                                                                                                                                                                      |
| `rain.seaLevel`       | no           | true o false            | false                 | `true`: si converte solo l'acqua al livello del mare del mondo o sotto. `false`: l'acqua a qualsiasi altezza si converte.                                                                                                                             |
| `rain.inClaims`       | no           | true o false            | true                  | `true`: l'acqua dentro un claim si converte come qualsiasi altra. `false`: l'acqua dentro un claim non si converte mai.                                                                                                                               |

### Note sulla versione

- **Portata.** La 1.12.2 accetta uno `spread` fino a 15. Le versioni moderne si fermano a 7 e registrano un avviso, dato che il loro livello di fluido contiene solo 8 quantità.
- **Oggetti nella lava.** Su 1.12.2, un oggetto a terra in un fluido con materiale lava brucia e rimbalza con il suono della bruciatura. Sulle versioni moderne non rimbalza.
- **Oggetti che affondano.** Su 1.12.2 e 26.1.2, un oggetto a terra affonda in un fluido quando non è impostata nessuna chiave. Su 1.20.1, 1.21.1 e 26.2 galleggia lentamente. `buoyancy` rende uguali tutte le versioni.
- **Chiavi di movimento.** `drag`, `drift` e `buoyancy` sono applicate dalla mod su ogni versione, non dal codice dei fluidi del gioco. Anche `push` lo è su 1.12.2, e sulle versioni moderne imposta la corrente del fluido. Un client con un pack diverso fa rubber banding, come accadrebbe con qualsiasi contenuto non corrispondente.
- **Fluidi di lava e movimento.** Su 1.12.2 un fluido di lava muove le creature con la fisica della lava, oppure come sulla terraferma una volta che ha una chiave per creature o oggetti che sostituisce la sua bruciatura. Sulle versioni moderne le creature si muovono in qualsiasi fluido diverso dall'acqua con la fisica dell'acqua.
- **Vista nel fluido.** Con la testa in un fluido, un materiale lava annebbia la vista a circa un blocco e qualsiasi altro materiale a circa 20. La sovrapposizione subacquea si disegna quando `drown` è `true`, o su un materiale acqua quando `drown` è omesso.

## Materiali, schede, suoni, dizionario dei minerali

*blocchi e oggetti*

`<namespace>/materials/*.json`

Il percorso del file è il nome del materiale, che un oggetto strumento o armatura indica poi in `material`.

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

| Chiave           | Obbligatorio | Valore                        | Predefinito             | Cosa fa                                                                                                                                                                |
| ---------------- | ------------ | ----------------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | no           | intero, 0 o più               | `1`                     | Livello dello strumento. 0 legno, 1 pietra, 2 ferro, 3 diamante; i livelli più alti estraggono i blocchi di altre mod, o di pack, che ne richiedono di più             |
| `durability`     | no           | intero                        | `250`                   | Usi prima che si rompa                                                                                                                                                 |
| `efficiency`     | no           | decimale                      | `6.0`                   | Velocità di estrazione. Il diamante è 8                                                                                                                                |
| `damage`         | no           | decimale                      | `2.0`                   | Bonus al danno d'attacco                                                                                                                                               |
| `enchantability` | no           | intero                        | `14`                    | Quanto sono buoni gli incantesimi. L'oro è 22                                                                                                                          |
| `repairItem`     | no           | nome di oggetto, o `#nomeOre` | nessuno                 | Cosa lo ripara in un'incudine. Un valore che inizia con `#` è un nome del dizionario dei minerali, quindi ogni oggetto registrato con quel nome ripara (`#netherStar`) |
| `reduction`      | no           | elenco di quattro interi      |                         | Punti armatura, nell'ordine stivali, gambali, corazza, elmo                                                                                                            |
| `toughness`      | no           | decimale                      | `0.0`                   | Tenacia dell'armatura, come ha il diamante                                                                                                                             |
| `equipSound`     | no           | nome di suono                 | `item.armor.equip_iron` | Suono quando si indossa l'armatura                                                                                                                                     |
| `armorTexture`   | no           | prefisso della texture        | il nome del file        | La texture dell'armatura indossata                                                                                                                                     |
| `requires`       | no           | elenco di stringhe            | nessuno                 | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti tutte, altrimenti il file viene saltato                                                    |

### Schede creative

*materiali, schede, suoni, dizionario dei minerali*

`<namespace>/tabs/*.json`

Il percorso del file è il nome della scheda, a meno che `label` non lo sovrascriva, e blocchi, oggetti e fluidi la indicano in `creativeTab`.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Chiave     | Obbligatorio | Valore             | Predefinito      | Cosa fa                                                                                                                          |
| ---------- | ------------ | ------------------ | ---------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | no           | stringa            | il nome del file | L'id della scheda: blocchi e oggetti la indicano in `creativeTab`, e il nome mostrato viene da `itemGroup.<label>` nei file lang |
| `icon`     | no           | nome di oggetto    | nessuno          | L'oggetto mostrato sulla scheda                                                                                                  |
| `requires` | no           | elenco di stringhe | nessuno          | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti tutte, altrimenti il file viene saltato              |

Le schede vengono lette una volta all'avvio del server, quindi una modifica richiede un riavvio. Né `/rdpl reload` né `/rdplserver reload` le rileggono.

### Suoni

*materiali, schede, suoni, dizionario dei minerali*

`<namespace>/sounds/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

Un file qui registra un evento sonoro con il nome del file, e il suo contenuto non viene letto. L'audio proviene dal `assets/<namespace>/sounds.json` del pack, nel formato vanilla, quindi includi entrambi.

I suoni vengono letti una volta all'avvio del server, quindi una modifica richiede un riavvio. Né `/rdpl reload` né `/rdplserver reload` li rileggono.

### Dizionario dei minerali

*materiali, schede, suoni, dizionario dei minerali*

`<namespace>/oredict/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

Aggiunge nomi del dizionario dei minerali a oggetti già esistenti. Ogni chiave è un nome del dizionario dei minerali e il suo valore gli oggetti registrati sotto di esso, quindi un file non ha chiavi fisse proprie. I blocchi e gli oggetti di un pack indicano i propri in `oreDict` della variante.

Una chiave che inizia con `-` rimuove invece: `"-ingotCopper": ["thermalfoundation:material:128"]` toglie quell'oggetto dal nome, e `["*"]` svuota il nome. Le ricette che usavano il nome smettono subito di riconoscere l'oggetto, ed è questo lo scopo. Un nome che nulla registra viene rifiutato con un errore, e lo stesso vale per un oggetto che il nome non contiene. Una voce registrata per ogni metadato, come vanilla registra `plankWood`, viene rimossa per intero qualunque metadato indichi, e il log lo segnala; indicala con `:*` per dirlo in modo esplicito.

**Copia per schema.** Un file con una chiave `tag` non elenca nomi. Aggiunge ogni oggetto il cui nome di registro corrisponde a uno schema a un solo nome del dizionario dei minerali, così un pack può riempire un nome senza elencare ogni membro. Le altre chiavi di quel file non vengono lette come nomi del dizionario dei minerali.

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| Chiave     | Obbligatorio | Valore                           | Predefinito | Cosa fa                                                                                                                                                                                                                                                                         |
| ---------- | ------------ | -------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`      | sì           | nome del dizionario dei minerali |             | Il nome che riceve gli oggetti. Un nome con i due punti, come `forge:ingots/copper`, viene trasformato nel suo nome del dizionario dei minerali dove esiste. Altrimenti il log dice che su questa versione non ha un nome del dizionario dei minerali, e il file viene ignorato |
| `matches`  | sì           | espressione regolare             |             | Un pattern Java cercato con una ricerca in ogni nome di registro scritto `namespace:path`, quindi corrisponde ovunque nel nome a meno che non inizi con `^` o finisca con `$`. Un file senza pattern, o con un'espressione non valida, viene ignorato e il log lo dice          |
| `from`     | no           | nome del dizionario dei minerali | nessuno     | Copia solo dagli oggetti già registrati sotto questo nome, con i metadati che hanno lì. Omesso, ogni oggetto del gioco viene verificato e ogni corrispondenza entra in `tag` per ogni metadato. Un nome `from` senza membri registra un errore nel log e non copia nulla        |
| `requires` | no           | elenco di stringhe               | nessuno     | Id di mod, namespace di pack o opzioni `config:` che devono essere presenti tutte, altrimenti il file viene saltato                                                                                                                                                             |

La copia avviene una volta, dopo che ogni mod ha registrato i propri oggetti e dopo che i file semplici qui sopra sono stati applicati. Uno schema che non corrisponde a nulla viene registrato nel log come avviso, e il file non fa nulla. `content.oreDictionary` nella configurazione disattiva l'intera cartella.

```json
{
  "_note": "ruby equivalents",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| Chiave                              | Obbligatorio | Valore                    | Predefinito | Cosa fa                                                                            |
| ----------------------------------- | ------------ | ------------------------- | ----------- | ---------------------------------------------------------------------------------- |
| un nome del dizionario dei minerali | sì           | elenco di nomi di oggetto |             | Gli oggetti registrati sotto di esso. Metadati come terza parte, `"mypack:ruby:1"` |
| un nome che inizia con `_`          | no           | qualsiasi                 |             | Saltato, così un file può contenere una nota per sé                                |

Il dizionario dei minerali viene letto una volta all'avvio del server, quindi una modifica richiede un riavvio. Né `/rdpl reload` né `/rdplserver reload` lo rileggono.

## Override delle proprietà

*blocchi e oggetti*

`<namespace>/overrides/<target>/<name>.json`

Il percorso indica il bersaglio: tutto ciò che segue `overrides/` è il namespace e il nome del blocco, oggetto o tipo di pozione da modificare.

Ovunque altrove un pack sostituisce un file o ne aggiunge uno. Un override non fa né l'uno né l'altro: cambia le proprietà di un blocco, oggetto o tipo di pozione già esistente, vanilla o di una mod, senza toccare nessuno dei suoi file. Il percorso indica il bersaglio, quindi `overrides/minecraft/stone.json` modifica `minecraft:stone`, e `overrides/tconstruct/<name>.json` modifica allo stesso modo il blocco di quella mod.

Un file di override può usare un selettore al posto del percorso: `"items": [...]`, `"blocks": [...]` oppure `"fluids": [...]`. Con il selettore il percorso non indica più il bersaglio, indica solo il file. Le chiavi degli oggetti raggiungono poi ogni oggetto selezionato, le chiavi dei blocchi ogni blocco selezionato e [le chiavi dei fluidi](#proprietà-dei-fluidi) ogni fluido selezionato. Le voci di oggetti e blocchi usano le forme dei selettori di oggetti: id, `ns:*`, `ns:id:meta`, `#ore` e `@tab:<name>`. `effects` resta solo con il percorso e viene ignorato con un errore in un file con selettore. La chiave `weight` agisce sull'id di ciascun oggetto, quindi funziona anche con i selettori.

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
  "blocksSpawns": { "radius": 48, "mobs": "hostile" },
  "blocksWeather": { "radius": 32 },
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "full3d": true,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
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

| Chiave          | Valore                         | Cosa fa                                                                                                                                                                                                                                                                                                                        |
| --------------- | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hardness`      | decimale                       | Tempo di estrazione, la stessa cifra che accetta una definizione di blocco                                                                                                                                                                                                                                                     |
| `resistance`    | decimale                       | Resistenza alle esplosioni                                                                                                                                                                                                                                                                                                     |
| `slipperiness`  | decimale                       | `0.6` è il terreno normale, `0.98` è il ghiaccio                                                                                                                                                                                                                                                                               |
| `light`         | da `0` a `15`                  | Luce emessa                                                                                                                                                                                                                                                                                                                    |
| `lightOpacity`  | da `0` a `255`                 | Quanta luce blocca il blocco                                                                                                                                                                                                                                                                                                   |
| `soundType`     | uno dei tipi di suono          | Suoni di passo, piazzamento e rottura                                                                                                                                                                                                                                                                                          |
| `harvestTool`   | classe di strumento            | Cosa lo estrae; `harvestToolLevel`, predefinito `0`, imposta il livello                                                                                                                                                                                                                                                        |
| `flammability`  | intero                         | Quanto facilmente brucia; `fireSpread`, predefinito `5`, quanto facilmente il fuoco lo raggiunge                                                                                                                                                                                                                               |
| `blocksSpawns`  | oggetto                        | Fa sì che il blocco fermi la generazione naturale delle creature attorno a sé, con gli stessi `radius`, `mobs` ed `entities` dello [scudo dagli spawn](03-blocks-and-items-1.md#schermi-contro-spawn-e-meteo) di una definizione di blocco. Uno scudo impostato dalla definizione del blocco stesso viene sostituito da questo |
| `blocksWeather` | oggetto                        | Fa sì che il blocco trattenga pioggia e neve attorno a sé, con lo stesso `radius` dello [scudo meteo](03-blocks-and-items-1.md#schermi-contro-spawn-e-meteo) di una definizione di blocco. Uno scudo impostato dalla definizione del blocco stesso viene sostituito da questo                                                  |
| `randomTick`    | oggetto                        | Il blocco si trasforma in un altro blocco al suo tick casuale, con gli stessi `becomes`, `chance` e `sound` del [`randomTick`](03-blocks-and-items-1.md#chiavi-del-file) di una definizione di blocco. Il tick casuale proprio del blocco, se ne ha uno, viene eseguito per primo                                              |
| `collision`     | `false` o sei numeri, da 0 a 1 | Sostituisce ciò contro cui urtano le entità, scritto come il [`collision`](03-blocks-and-items-1.md#chiavi-del-file) di una definizione di blocco. `false` lascia che vi passino attraverso. Funziona sui blocchi che costruiscono i propri riquadri, come recinti, scale e vetrate                                            |
| `speedFactor`   | numero, 0 o più                | A ogni tick in cui un'entità sta sul blocco, la sua velocità viene moltiplicata per questo valore, come lo [`speedFactor`](03-blocks-and-items-1.md#chiavi-del-file) di una definizione di blocco                                                                                                                              |
| `jumpFactor`    | numero, 0 o più                | Moltiplica il salto di un mob o di un giocatore che salta dal blocco, come lo [`jumpFactor`](03-blocks-and-items-1.md#chiavi-del-file) di una definizione di blocco                                                                                                                                                            |
| `creativeTab`   | nome della scheda              | Sposta il blocco in quella scheda                                                                                                                                                                                                                                                                                              |

### Proprietà degli oggetti

*override delle proprietà*

E queste quando il bersaglio è un oggetto:

| Chiave           | Valore                                                       | Cosa fa                                                                                                                                                                                                                                                                                                                                      |
| ---------------- | ------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | da `1` a `64`                                                | Dimensione della pila                                                                                                                                                                                                                                                                                                                        |
| `maxDamage`      | intero                                                       | Durabilità                                                                                                                                                                                                                                                                                                                                   |
| `containerItem`  | nome di oggetto                                              | Lasciato nella griglia di crafting, come fa un secchio                                                                                                                                                                                                                                                                                       |
| `food`           | oggetto JSON                                                 | Rende l'oggetto commestibile, vedi sotto                                                                                                                                                                                                                                                                                                     |
| `weight`         | numero da 0 in su                                            | Peso portato di un oggetto (per un blocco, del suo oggetto), nell'unità dei file dei pesi. Prevale su ogni voce dei file dei pesi. Vedi [Pesi degli oggetti](04-crafting-loot-and-trade.md#pesi-degli-oggetti)                                                                                                                               |
| `fireResistant`  | `true` o `false`                                             | L'oggetto caduto non brucia nel fuoco o nella lava. Sostituisce il valore dell'oggetto del pack solo per questa chiave                                                                                                                                                                                                                       |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` o un colore della chat  | Sostituisce la `rarity` dell'oggetto del pack solo per questa chiave. Prevale su ogni `rarity` propria delle varianti. Un nome sconosciuto registra un errore e l'oggetto diventa `common`                                                                                                                                                   |
| `rarityWhen`     | elenco di oggetti                                            | Rarità in base ai dati o ai metadati dello stack, scritta come in un [file di oggetto](#chiavi-del-file-degli-oggetti). Queste voci vengono provate prima di quella dell'oggetto del pack                                                                                                                                                    |
| `glint`          | `true` o `false`                                             | Forza il luccichio dell'incantesimo acceso o spento                                                                                                                                                                                                                                                                                          |
| `full3d`         | `true` o `false`                                             | Tenuto come uno strumento (`true`) o come un oggetto semplice (`false`)                                                                                                                                                                                                                                                                      |
| `enchantability` | int, 0 o più                                                 | Quanto sono buoni gli incantesimi che un tavolo gli dà, su qualunque oggetto. L'oro è 22                                                                                                                                                                                                                                                     |
| `creativeTab`    | nome della scheda                                            | Sposta l'oggetto in quella scheda                                                                                                                                                                                                                                                                                                            |
| `harvestLevels`  | oggetto da classe di strumento a livello                     | Imposta il livello di raccolta dell'oggetto per ogni classe di strumento che nomina, come `pickaxe`                                                                                                                                                                                                                                          |
| `attributes`     | oggetto                                                      | Sostituisce gli `attributes` dell'oggetto del pack solo per questa chiave. Accetta le stesse forme di un file di oggetto: `{"generic.attackDamage": 4}`, oppure la forma estesa con `amount`, `operation` (da `0` a `2`) e `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` o `head`). Senza slot si usa lo slot naturale dell'oggetto |
| `repair`         | `false`, oppure un id di oggetto, `ns:id:meta`, `#ore` o `*` | Sostituisce il `repair` dell'oggetto del pack solo per questa chiave. `false` rifiuta la riparazione all'incudine. `true` o una stringa vuota registrano un errore e lasciano invariata la riparazione                                                                                                                                       |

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

In `overrides/minecraft/planks.json` questo fa rompere le assi quasi alla stessa velocità della terra e le rende commestibili. `food` accetta `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` permette di mangiare a barra della fame piena) e `effects`, le cui voci si scrivono esattamente come quelle di un tipo di pozione. Un oggetto che è già cibo accetta nuovi `heal`, `saturation` e `alwaysEdible`; `effects` su uno di questi non è supportato, e il log lo segnala. Quando l'oggetto commestibile piazza un blocco, mira al cielo per mangiare, dato che mirare a un blocco lo piazza: è l'ordine d'uso di vanilla, non un bug.

### Proprietà dei fluidi

*sovrascritture di proprietà*

Un file con una lista `fluids` modifica fluidi già esistenti. La lista contiene nomi di fluidi, o `*` per ogni fluido, e queste chiavi si applicano solo in un file del genere:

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

| Chiave            | Valore                                | Cosa fa                                                                               |
| ----------------- | ------------------------------------- | ------------------------------------------------------------------------------------- |
| `temperature`     | int, kelvin                           | La temperatura del fluido                                                             |
| `density`         | int                                   | Un valore negativo fa salire il fluido                                                |
| `viscosity`       | int                                   | Quanto lentamente scorre                                                              |
| `luminosity`      | `0` a `15`                            | Luce emessa                                                                           |
| `gaseous`         | `true` o `false`                      | Se viene trattato come un gas                                                         |
| `color`           | colore esadecimale                    | Tinta del fluido                                                                      |
| `rarity`          | `common`, `uncommon`, `rare` o `epic` | La rarità del fluido                                                                  |
| `unlocalizedName` | testo                                 | Il nome con cui il fluido viene mostrato, letto dalla chiave di lingua `fluid.<text>` |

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

Gli override sono attivi in tempo reale. I valori originali vengono memorizzati prima della prima modifica, quindi disattivando il pack ed eseguendo `/rdpl reload` tutto torna com'era, senza bisogno di riavviare; lo stesso accade a ogni ingresso in un mondo. Un file per bersaglio: quando due pack sovrascrivono la stessa cosa, il file del pack successivo sostituisce per intero quello precedente, e il log lo segnala.

Vale anche per `randomTick`: una regola aggiunta o rimossa da un ricaricamento ha effetto subito, nei chunk già caricati come in quelli nuovi.

Due limiti da conoscere. Un blocco o un oggetto il cui codice calcola una proprietà ignora il campo che ne sta alla base, quindi l'override si applica ma non cambia nulla; vanilla lo fa solo per la resistenza alle esplosioni delle scale, ma le mod sono libere di farlo ovunque. E gli oggetti resi commestibili funzionano solo su oggetti senza un comportamento proprio al clic destro: un oggetto che fa già qualcosa quando viene usato continua a farlo.

Gli override richiedono il pack sia sul client sia sul server, dato che velocità di estrazione, luce e mangiare avvengono tutti sullo schermo del giocatore, quindi non sono adatti ai pack lato server. `overrides` nella categoria di configurazione `content` disattiva del tutto la cartella.

**Cosa ricarica `/rdplserver reload`.** Queste cartelle vengono rilette in un mondo in esecuzione: `anvils`, `affixes`, `enchanting`, `sleeping`, `hardness` (i gruppi, non il passaggio di generazione del mondo che scambia i blocchi), `raids`, `ranks`, `fluids` (le regole dei fluidi vanilla), `orders`, `disabled` (quali oggetti e blocchi sono nascosti o bloccati, non le ricette già rimosse), `dungeons`, `dungeonthemes`, `structuremaps`, `exposures`, `gates`, `intro`, `weights` e i drop dei mob. Un gestore la cui condizione diventa vera solo con un cambio di pack viene registrato alla fine del ricaricamento. Svuotare `weights` cancella subito la visualizzazione dei pesi su ogni client.

**Cosa richiede ancora un riavvio.** `materials`, `tabs`, `sounds`, `oredict`, i file dei blocchi e degli oggetti contenitore, portway e upgrade, `entities` (varianti di entità), i dati dei cancelli di scambio, le sostituzioni di durezza dei blocchi nella generazione del mondo, le ricette che i file disabilitati hanno già rimosso e il generatore popolato, tutto ciò che sta sotto `worldgen`, e i file `celestial`, `dimensions` e delle stazioni. Modificare uno di questi e ricaricare non fa nulla finché il server non riparte.

## Gruppi di durezza

*blocchi e oggetti*

`<namespace>/hardness/*.json`

Il percorso del file dà il nome al gruppo nel log e nient'altro lo legge, quindi più file si sommano.

Dà a un gruppo di blocchi un moltiplicatore del tempo di estrazione, tirato per posizione del blocco. Il blocco in sé non viene mai modificato: nulla viene registrato, nulla viene scritto nel mondo, e un mondo aperto senza il pack è un normale vanilla.

```json
{
  "blocks": ["minecraft:stone:0"],
  "except": [{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": 0,
  "maxHeight": 255,
  "unbreakable": false,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "team": "red",
  "dimensions": ["overworld"], "dimensionsAreBlacklist": false,
  "environments": ["storm"],
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Estrazione e detonazione

*gruppi di durezza*

| Chiave            | Obbligatorio | Valore                                   | Predefinito | Cosa fa                                                                                                                                                                                                                                                                               |
| ----------------- | ------------ | ---------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | sì           | elenco di nomi di blocco o oggetti JSON  |             | Il gruppo. Le stesse tre forme di un `replace` di worldgen                                                                                                                                                                                                                            |
| `except`          | no           | elenco di nomi di blocco o oggetti JSON  | nessuno     | Tolti dal gruppo, qualunque cosa dica `blocks`                                                                                                                                                                                                                                        |
| `miningTime`      | no           | numero, o oggetto JSON con `min` e `max` | `1.0`       | Quante volte più a lungo il blocco ci mette a rompersi, sia per un giocatore sia per un mob `digs`                                                                                                                                                                                    |
| `blastResistance` | no           | numero, o oggetto JSON con `min` e `max` | `1.0`       | Moltiplica la resistenza alle esplosioni del blocco                                                                                                                                                                                                                                   |
| `buckets`         | no           | da 1 a 256                               | `10`        | In quanti passi viene diviso l'intervallo                                                                                                                                                                                                                                             |
| `minHeight`       | no           | intero                                   | `0`         | Sotto questo valore il tiro è il passo più duro                                                                                                                                                                                                                                       |
| `maxHeight`       | no           | intero                                   | `255`       | Sopra questo valore il tiro è il passo più duro                                                                                                                                                                                                                                       |
| `unbreakable`     | no           | booleano                                 | `false`     | `true`: nessun giocatore in sopravvivenza o avventura e nessun mob `digs` può rompere i blocchi del gruppo, qualunque cosa dica `miningTime`. La creativa li rompe comunque, e le esplosioni seguono ancora `blastResistance`. `false`: si rompono al ritmo impostato da `miningTime` |
| `field`           | no           | oggetto JSON                             | vedi sotto  | La forma in cui si raggruppa il tiro                                                                                                                                                                                                                                                  |
| `requires`        | no           | elenco di id di mod o namespace di pack  | nessuno     | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                                                 |

Un singolo numero dà a ogni blocco del gruppo lo stesso moltiplicatore, e nulla viene tirato. Un `min` e un `max` tirano per posizione: `max` dove il campo è vuoto, `min` al centro di un agglomerato, e i passi intermedi decisi da `buckets`.

### Estrazione in modalità Avventura e sblocchi

*gruppi di durezza*

| Chiave        | Obbligatorio | Valore           | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------- | ------------ | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | no           | booleano         | `false`     | `true`: il blocco resta dov'è quando viene estratto: i drop, l'esperienza, l'usura dello strumento e il suono di rottura avvengono tutti e il blocco c'è ancora da estrarre di nuovo, quindi il gruppo è un filone infinito al ritmo che `miningTime` stabilisce. La modalità creativa lo rimuove come sempre. `false`: il blocco viene estratto come di consueto                                                                                                                                                                           |
| `adventure`   | no           | oggetto JSON     | nessuno     | Chi può rompere il gruppo in modalità avventura, dove altrimenti nulla si rompe. `tools` elenca gli oggetti di cui uno deve essere in mano, vuoto per qualsiasi cosa tenuta; `teams`, `players` e `entities` dicono chi, una squadra col suo nome, un giocatore col suo nome, un mob con il suo id di entità per il compito `digs`, e tutti e tre vuoti significa chiunque abbia lo strumento. Sopravvivenza e creativa non sono toccate                                                                                                    |
| `advancement` | no           | `namespace:path` | nessuno     | Il gruppo vale per un giocatore solo quando ha quel progresso. Due gruppi possono indicare lo stesso blocco, uno con un progresso e uno senza, e vince quello sbloccato; un giocatore che non lo ha ottiene il gruppo semplice, o vanilla se non ce n'è. I mob non hanno progressi, quindi un gruppo vincolato non raggiunge mai un compito `digs`, e la resistenza alle esplosioni e il tiro della texture, che non appartengono a nessun giocatore, provengono dal gruppo semplice                                                        |
| `becomes`     | no           | oggetto JSON     | nessuno     | I blocchi del gruppo si trasformano in un altro blocco, in tutto il mondo, nel momento in cui un giocatore qualsiasi ottiene `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Ogni chunk caricato viene ripulito subito, un chunk caricato più tardi viene ripulito man mano che entra, e un chunk creato più tardi viene ripulito subito dopo il piazzamento del suo minerale, così il vecchio blocco sparisce per sempre. Dai al nuovo blocco un gruppo proprio per cambiare il modo in cui si estrae |

### Chi e dove

*gruppi di durezza*

| Chiave                                                                                                  | Obbligatorio | Valore                            | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                      |
| ------------------------------------------------------------------------------------------------------- | ------------ | --------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no           | come in un blocco di ricetta      | nessuno     | Lo stato che un giocatore deve avere perché il gruppo conti per lui, controllato come per un blocco di ricetta e insieme ad `advancement` quando sono impostati entrambi. I mob non hanno stato, quindi un gruppo così non raggiunge mai un compito `digs`                                                                                   |
| `dimensions`                                                                                            | no           | elenco di nomi o id di dimensioni | qualsiasi   | Il gruppo conta solo in queste dimensioni, o ovunque tranne in queste quando `dimensionsAreBlacklist` è `true`. Stessi nomi del `byDimension` di un fluido, e anche gli id numerici funzionano. La velocità di scavo, la resistenza alle esplosioni e il tiro della texture seguono anche questo, e altrove `becomes` lascia stare i blocchi |
| `dimensionsAreBlacklist`                                                                                | no           | booleano                          | `false`     | `true`: `dimensions` indica le dimensioni da evitare. `false`: indica le uniche dimensioni da usare                                                                                                                                                                                                                                          |
| `environments`                                                                                          | no           | elenco di nomi di ambienti        | qualsiasi   | Il gruppo conta solo dove uno di questi ambienti è attivo nel blocco. Quando è impostato anche `dimensions`, devono corrispondere entrambi. La velocità di scavo, la resistenza alle esplosioni e il tiro della texture seguono anche questo                                                                                                 |

La resistenza alle esplosioni e il tiro della texture non appartengono a nessun giocatore, quindi un gruppo con una posizione non li concede mai.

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

L'elenco si legge dal più morbido in fondo, quindi la voce finale è il passo più morbido e la prima è uno sopra il più duro. I numeri qui sopra sommano a 190 per mille, quindi circa otto blocchi su dieci non tirano alcun passo proprio e partono come il passo più duro. `spread` ne solleva poi alcuni, il che lascia poco più di sette su dieci al passo più duro, mentre gli altri sono sparsi tra quelli più morbidi.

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
    "normal": [
      { "model": "mypack:stone_step0", "weight": 1 },
      { "model": "mypack:stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft sceglie già una variante in base alla posizione di un blocco, e un gruppo di durezza gli passa invece il bucket, quindi la texture e il moltiplicatore concordano sempre.

Tre cose devono essere giuste, e nessuna di esse si segnala da sola quando è sbagliata.

**Esattamente `buckets` voci, tutte dello stesso peso.** Il bucket viene usato come posizione nell'elenco, quindi un elenco di lunghezza diversa, o in cui i pesi differiscono, punta in silenzio alla texture sbagliata.

**Un nome di modello senza `block/` davanti.** Un blockstate aggiunge `block/` da sé, quindi `"model": "mypack:step_stone"` legge il file in `models/block/step_stone.json`. Scrivere `mypack:block/step_stone` cerca `models/block/block/step_stone.json`, che non esiste, e la voce viene scartata senza una parola.

**La stessa chiave che chiede il gioco.** Non tutti i blocchi sono indicizzati nel modo in cui si leggono le loro proprietà. La pietra vanilla indicizza tutto sotto `normal`, non `variant=stone`, quindi un override che scrive solo `variant=stone` viene unito e poi mai consultato. Scrivere entrambe le chiavi è sicuro, dato che l'unione avviene per chiave e un pack ha la precedenza su ciò che veniva prima.

Imposta `worldgenDebug` su `true` e ogni gruppo di durezza viene controllato rispetto al suo modello compilato quando si entra in un mondo, indicando il blockstate, quante varianti sono sopravvissute, quale texture ha ottenuto ciascuna e quali pack il gioco ha unito per arrivarci. È il modo più rapido per trovare uno qualsiasi dei tre problemi qui sopra, e avverte anche quando la sovrascrittura di un blockstate condiviso ha cambiato uno stato che il gruppo non aveva mai nominato.

### Cosa non raggiunge

*gruppi di durezza*

Viene modificato solo lo scavo del giocatore stesso. Le macchine che rompono blocchi leggono direttamente la durezza del blocco e non ne sono influenzate. I blocchi piazzati da un giocatore ricevono il loro tiro come tutti gli altri, dato che il tiro appartiene al luogo e non al blocco, e un blocco portato altrove assume ciò che dice il suo nuovo luogo.

## Semi dell'erba

*blocchi e oggetti*

`<namespace>/grass_seeds/*.json`

Il nome del file nel percorso lo identifica nel log e nient'altro lo legge, quindi più file si sommano.

Modifica i semi che può far cadere la rottura dell'erba alta. Un pack aggiunge il proprio seme all'elenco oppure toglie uno dei semi vanilla.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Chiave         | Tipo                 | Predefinito | Cosa fa                                                                                                                                                               |
| -------------- | -------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | elenco               | nessuno     | Semi da aggiungere. Ogni voce è un oggetto con le chiavi qui sotto.                                                                                                   |
| `add[].item`   | id oggetto           | nessuno     | L'oggetto seme, come `namespace:name` o `namespace:name:meta`. Un oggetto sconosciuto registra una riga nel log con il nome del file e l'id, e la voce viene saltata. |
| `add[].weight` | numero               | `10`        | Quanto è probabile il seme rispetto agli altri nell'elenco. I semi di grano vanilla pesano 10. Mai sotto 1.                                                           |
| `remove`       | elenco di id oggetto | nessuno     | Semi da togliere dall'elenco, anche quelli vanilla. Una voce di `remove` che non corrisponde a nulla viene registrata nel log come non trovata.                       |
| `requires`     | elenco               | nessuno     | Id di pack che devono essere tutti caricati perché il file si applichi.                                                                                               |

Prima vengono applicate le rimozioni di tutti i file, poi tutte le aggiunte, così un seme tolto in un file e aggiunto in un altro è presente. L'elenco torna quello del gioco prima di ogni ricaricamento, quindi togliendo un pack tornano i semi di grano.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](03-blocks-and-items-1.md) · [Successivo →](04-crafting-loot-and-trade.md)
