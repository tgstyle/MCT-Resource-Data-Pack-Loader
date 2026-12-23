[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](03-blocks-and-items-1.md) · [Weiter →](04-crafting-loot-and-trade.md)

## Flüssigkeiten

*blöcke und items*

`<namespace>/fluids/*.json`

Der Pfad der Datei ist der Registry-Name des Flüssigkeitsblocks. `name` benennt die Flüssigkeit selbst, ihren Eimer und ihre Sprachschlüssel und ist der Pfad der Datei, sofern die Datei ihn nicht setzt.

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

| Schlüssel     | Pflicht | Wert                                   | Standard                     | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------- | ------- | -------------------------------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | nein    | Text                                   | der Dateiname                | Der Registry-Name der Flüssigkeit und ihres Eimers (`<name>_bucket`); der Block behält den Pfad der Datei                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `still`       | nein    | Texturpfad                             | Vanilla-Wasser, stehend      | Textur für die stehende Flüssigkeit                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `flow`        | nein    | Texturpfad                             | Vanilla-Wasser, fließend     | Textur für die fließende Flüssigkeit                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `color`       | nein    | Hex-Farbe                              | keine                        | Färbung, die auf diese Texturen gelegt wird. Auf den Standard-Wassertexturen wird sie mit dem Blau des Wassers aus 1.12.2 multipliziert, sodass eine für 1.12.2 gewählte Farbe hier gleich aussieht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `bucket`      | nein    | boolean                                | `true`                       | `true`: registriert einen Eimer dafür. `false`: tut es nicht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `luminosity`  | nein    | 0 bis 15                               | `0`                          | Abgegebenes Licht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `density`     | nein    | int                                    | `1000`                       | Negativ steigt nach oben, wie ein Gas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `temperature` | nein    | int, Kelvin                            | `300`                        | Wasser ist 300, Lava 1300                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `viscosity`   | nein    | int                                    | `1000`                       | Wie träge sie fließt: Die Flüssigkeit rückt alle viscosity / 200 Ticks weiter. Wasser ist 1000, Lava 6000                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `gaseous`     | nein    | boolean                                | `false`                      | `true`: wird als Gas behandelt. `false`: tut es nicht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `creativeTab` | nein    | Tab-Name                               | keiner                       | Der Tab, in dem der Eimer auftaucht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `rarity`      | nein    | `common`, `uncommon`, `rare`, `epic`   | `common`                     | Die Seltenheit der Flüssigkeit. Eine Chatfarbe wird hier nicht übernommen: sie meldet "Unknown rarity" im Log, und `common` wird verwendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `overlay`     | nein    | Texturpfad                             | keine                        | Textur, die auf einer Seite der Flüssigkeit gezeichnet wird, die an einer festen Fläche anliegt, etwa Glas. RDPL fügt dafür keinen Atlas-Eintrag hinzu: halte sie unter `textures/block/`, oder füge sie im Pack dem Blocks-Atlas hinzu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `fillSound`   | nein    | Soundname                              | der Füllsound des Eimers     | Wird abgespielt, wenn die Flüssigkeit aufgeschöpft wird. Ein Sound, den es nicht gibt, wird im Log gemeldet, und der Standard wird genutzt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `emptySound`  | nein    | Soundname                              | der Leerungssound des Eimers | Wird abgespielt, wenn die Flüssigkeit ausgegossen wird, mit demselben Standard                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `isFinite`    | nein    | boolean                                | keine                        | Hat auf dieser Version keine Wirkung und meldet eine Warnung im Log                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `block`       | nein    | Objekt                                 |                              | Der Flüssigkeitsblock. `material` (`water`): In `water` kann man schwimmen und ertrinken, Boote schwimmen darauf, brennende Wesen werden gelöscht, Ackerland bleibt feucht, und im Nether verdampft sie beim Ausgießen; `lava` setzt alles in Brand, was darin steht, lässt weder Schwimmen noch Ertrinken zu und klingt im Eimer wie Lava; jedes andere Material tut nichts davon. `flammability` (`0`) und `fireSpread` (`0`): wie bereitwillig Feuer den Block verzehrt und sich von ihm ausbreitet. `quantaPerBlock` (`0`, gelesen als 8): wie weit sie von einer Quelle aus fließt, wie auf 1.12.2 einen Block weniger als diese Zahl; Flüssigkeiten reichen hier 1, 2, 3 oder 7 Blöcke weit, 4 und 5 fließen also 3 Blöcke und 6 und mehr 7. `potions` (keine, eine Liste von Effekten für alles, was darin steht, je geschrieben als `potion,duration,amplifier`, mit einem optionalen vierten Teil `true` für einen Umgebungseffekt) |
| `requires`    | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine                        | Die Datei wird übersprungen, wenn nicht alle da sind                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

### Fluss

Die Fluss-Schlüssel stehen in `block`, neben `material`. Ein weggelassener Schlüssel behält den eigenen Wert der Flüssigkeit, eine Flüssigkeit ganz ohne sie fließt also wie bisher.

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

| Schlüssel     | Pflicht | Wert             | Standard             | Was er macht                                                                                                                                                                                                    |
| ------------- | ------- | ---------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | nein    | int, 1 oder mehr | aus `viscosity`      | Ticks zwischen den Fließschritten. Hat für den Fluss Vorrang vor `viscosity`                                                                                                                                    |
| `spread`      | nein    | int, 1 bis 15    | aus `quantaPerBlock` | Blöcke, die eine Quelle seitlich erreicht. Hat Vorrang vor `quantaPerBlock`. Moderne Versionen bleiben bei 7 stehen und schreiben eine Warnung ins Log                                                          |
| `infinite`    | nein    | boolean          | `false`              | `true`: zwei Quellen neben einem fließenden Block, mit fester Fläche oder einer Quelle dahinter, machen eine neue Quelle. `false`: das passiert nicht                                                           |
| `infiniteIn`  | nein    | Objekt           | keine                | `biomes` und/oder `dimensions`: wo zwei Quellen neben einem fließenden Block eine neue Quelle machen, auch wenn `infinite` `false` ist. Es ergänzt `infinite`, nimmt es nie weg                                 |
| `byDimension` | nein    | Liste von Zeilen | keine                | Die erste Zeile, deren `dimensions` passt, gewinnt. Jede Zeile braucht `dimensions` und kann `flowTicks`, `spread` und `infinite` setzen. Ein weggelassener Schlüssel fällt auf den Wert der Flüssigkeit zurück |

### Kreaturen

Die Kreatur-Schlüssel stehen in `block.creatures` und wirken auf Lebewesen in der Flüssigkeit. Ein weggelassener Schlüssel behält, was das Material der Flüssigkeit heute bewirkt.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Schlüssel     | Pflicht | Wert               | Standard                              | Was er macht                                                                                                                                                                                                                                                                      |
| ------------- | ------- | ------------------ | ------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | nein    | float              | keiner, auf Lava 4                    | Schaden bei jedem `damageEvery`-Tick. Auf einem Lava-Material schaltet das Setzen von `damage` oder `fireSeconds` den eingebauten Lava-Brand ab, dann entscheiden nur diese Schlüssel                                                                                             |
| `damageEvery` | nein    | int, 1 oder mehr   | `20`                                  | Ticks zwischen den Treffern, gezählt auf dem eigenen Tick-Zähler des Lebewesens                                                                                                                                                                                                   |
| `damageType`  | nein    | Text               | `generic`                             | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` oder `generic`. Auf 1.12.2 baut jeder andere Name eine Schadensquelle dieses Namens. Moderne Versionen nehmen eine Schadensart-ID, und eine unbekannte ID schreibt einen Fehler ins Log und nutzt `generic` |
| `fireSeconds` | nein    | int, 0 oder mehr   | `0`, auf Lava 15                      | Setzt das Lebewesen für so viele Sekunden in Brand. Feuerfeste Lebewesen überspringen es                                                                                                                                                                                          |
| `drown`       | nein    | boolean            | `true` auf Wasser, sonst `false`      | `true`: Die Luft geht aus, wenn der Kopf in der Flüssigkeit ist. Die Luftleiste wird angezeigt. `false`: tut es nicht                                                                                                                                                             |
| `swim`        | nein    | boolean            | `true` auf Wasser, sonst `false`      | `true`: Schwimmbewegung. Löscht außerdem Feuer und setzt die Fallhöhe zurück, wie Wasser es tut. `false`: tut es nicht                                                                                                                                                            |
| `push`        | nein    | float, 0 oder mehr | der Wasserstrom auf Wasser, sonst aus | Schiebt das Lebewesen mit diesem Faktor entlang des Stroms. `0` ist aus                                                                                                                                                                                                           |
| `drag`        | nein    | float, 0 bis 1     | keiner                                | Multipliziert die Bewegung des Lebewesens in jedem Tick. `0.6` ergibt Lava-artige Trägheit auf jeder Linie                                                                                                                                                                        |

### Gedroppte Items

Die Item-Schlüssel stehen in `block.items` und wirken auf liegende Items in der Flüssigkeit. Ein weggelassener Schlüssel behält, was das Material der Flüssigkeit heute bewirkt.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| Schlüssel  | Pflicht | Wert               | Standard                       | Was er macht                                                                                                   |
| ---------- | ------- | ------------------ | ------------------------------ | -------------------------------------------------------------------------------------------------------------- |
| `burn`     | nein    | boolean            | `true` auf Lava, sonst `false` | `true`: Brandschaden, bis das Item zerstört ist. `false`: kein Brandschaden                                    |
| `dissolve` | nein    | float, 0 bis 1     | `0`                            | Chance pro Prüfung, dass das Item zerstört wird. Eine Prüfung bei jedem Tick, in dem sich das Item bewegt      |
| `immune`   | nein    | Liste von Item-IDs | keine                          | Items, die weder brennen noch sich auflösen. Drift und Auftrieb bewegen sie weiterhin                          |
| `drift`    | nein    | float              | keiner                         | Zusätzlicher Schub entlang des Stroms. Eine stehende Flüssigkeit hat keinen Strom, daher tut Drift dort nichts |
| `buoyancy` | nein    | float              | keiner                         | Wird in jedem Tick zur Aufwärtsbewegung addiert. `0.05` schlägt die Schwerkraft                                |

Auf 26.1.2 sinkt ein gedropptes Item in einer Flüssigkeit, wenn keine Schlüssel gesetzt sind. Siehe Hinweise zu Versionen.

### Reaktionen

Reaktionen stehen in `block.reactions` als Liste von Regeln. Eine Regel sucht einen Block oder eine Flüssigkeit, die die Flüssigkeit berührt, und ändert etwas, wenn sie einen findet. Die Regeln werden in Listenreihenfolge geprüft, und pro Prüfung feuert höchstens eine Regel. Eine Regel, die ihre `chance` verfehlt, lässt die nächste Regel prüfen.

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

Die Block-IDs in diesen Beispielen sind moderne Namen.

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

| Schlüssel      | Pflicht | Wert                                                     | Standard   | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                             |
| -------------- | ------- | -------------------------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `touching`     | ja      | Block-ID, Flüssigkeits-ID, `#tag` oder eine Liste davon  | keiner     | Der Block oder die Flüssigkeit, nach der die Regel sucht. Eine Flüssigkeits-ID trifft sowohl ihre Quelle als auch ihre fließenden Blöcke. Ein Eintrag, der nichts benennt, schreibt einen Fehler ins Log, und eine Regel ohne brauchbaren Eintrag wird verworfen                                                                                                                                                         |
| `faces`        | nein    | Liste aus `down`, `up`, `north`, `south`, `west`, `east` | alle sechs | Welche Seiten der Flüssigkeit zählen. Der erste Treffer in dieser Reihenfolge wird genutzt                                                                                                                                                                                                                                                                                                                               |
| `chance`       | nein    | float, 0 bis 1                                           | `1`        | Wird bei jeder Prüfung gewürfelt. Ein Fehlschlag lässt die nächste Regel prüfen                                                                                                                                                                                                                                                                                                                                          |
| `interval`     | nein    | int, 20 oder mehr                                        | aus        | Prüft einen stehenden Kontakt alle so viele Ticks neu. Ohne sie reagiert ein stehender Teich gar nicht; siehe die Hinweise unten                                                                                                                                                                                                                                                                                         |
| `becomes`      | nein    | Blockzustand                                             | keiner     | Wozu der berührte Block wird                                                                                                                                                                                                                                                                                                                                                                                             |
| `drops`        | nein    | boolean                                                  | `false`    | `true`: Der berührte Block lässt seine Items fallen, wenn `becomes` ihn ersetzt. `false`: tut er nicht                                                                                                                                                                                                                                                                                                                   |
| `source`       | nein    | Blockzustand                                             | keiner     | Wozu diese Stelle wird, wenn sie eine Quelle ist. `minecraft:air` verbraucht die Flüssigkeit                                                                                                                                                                                                                                                                                                                             |
| `flowing`      | nein    | Blockzustand                                             | keiner     | Wozu diese Stelle wird, wenn sie fließt                                                                                                                                                                                                                                                                                                                                                                                  |
| `explosion`    | nein    | Objekt                                                   | keine      | Eine Explosion. `power` (ein float über 0, Pflicht), `fire` (`false`), `grief` (`true`), `at` (`touching` oder `self`, Standard `touching`). Steht `grief` auf `false`, verletzt sie Lebewesen und lässt Blöcke stehen                                                                                                                                                                                                   |
| `sound`        | nein    | Sound-ID                                                 | keiner     | Wird an der Stelle abgespielt                                                                                                                                                                                                                                                                                                                                                                                            |
| `particles`    | nein    | Partikelname                                             | keiner     | Wird vom Server an der Stelle gesendet                                                                                                                                                                                                                                                                                                                                                                                   |
| `function`     | nein    | Funktions-ID oder Objekt                                 | keiner     | Läuft an der Stelle, in ihrer Dimension, mit Berechtigungsstufe 2 und ohne Ausgabe. Die Objektform nimmt `runs`, `script` oder `scriptFile`, `args` und `include`, alle optional. Zuerst läuft die Funktion, dann das Skript, mit gebundenen `pos` und `state`, wie in [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition). Ein fehlschlagendes Skript wird ins Log geschrieben und ändert nichts |
| `dimensions`   | nein    | Liste von Dimensionsnamen                                | beliebig   | Die Regel wird nur in diesen Dimensionen versucht. Gleiche Namen wie bei `byDimension`                                                                                                                                                                                                                                                                                                                                   |
| `environments` | nein    | Liste von Umgebungsnamen                                 | beliebig   | Die Regel wird nur dort versucht, wo eine dieser Umgebungen an der Flüssigkeit aktiv ist. Ist auch `dimensions` gesetzt, müssen beide passen                                                                                                                                                                                                                                                                             |

Eine Regel ohne `becomes`, `source`, `flowing`, `explosion`, `sound`, `particles` oder `function` wird mit einem Fehler verworfen.

Ein stehender Teich reagiert nur, wenn eine Regel `interval` setzt. Ohne sie wird eine Regel geprüft, wenn die Flüssigkeit fließt, platziert wird oder ein Nachbar sich ändert, was für einen Block am Teich genügt. Mit `interval` findet der Server stehende Kontakte per Zufallstick und hält sie auf einer Beobachtungsliste, die jeden davon alle `interval` Ticks neu prüft, bis der Kontakt weg ist. Ein Kontakt, der schon beim Laden der Welt besteht, wird im Mittel nach etwa 1365 Ticks (68 Sekunden) gefunden. Zufallsticks brauchen einen Spieler in der Nähe, und ein `randomTickSpeed` von 0 stoppt das Finden. Die Beobachtungsliste wird nicht gespeichert, daher beginnt das Finden nach einem Neustart von vorn.

Reaktionen zehren von einem Budget, das jeden Tick zurückgesetzt wird: standardmäßig 16 Punkte pro Chunk und 256 pro Dimension, beides in der Konfiguration eingestellt. Eine Blockänderung kostet 1, eine Funktion 4 und eine Explosion 16. Eine Prüfung über dem Budget wird im nächsten Tick erneut versucht. Eine Reaktion, deren Kosten das ganze Budget übersteigen, läuft allein in einem Chunk, der noch nichts ausgegeben hat. Ist die Beobachtungsliste voll, standardmäßig 4096 pro Dimension, wird die Prüfung verworfen, und eine Warnung wird pro Sitzung einmal ins Log geschrieben. Die Konfiguration kann diese Grenzen anheben oder senken.

Namen, die mit `#` beginnen, sind Tags. Auf modernen Versionen treffen sie einen Block-Tag, etwa `#minecraft:logs`. 1.12.2 hat keine Block-Tags, dort liest `#` stattdessen einen Ore-Dictionary-Namen, und eine kleine Tabelle ordnet die Vanilla-Tags zu, die einen haben, etwa `#minecraft:logs` zu `logWood`. Ein unbekanntes `#` schreibt einen Fehler ins Log und trifft nichts.

### Regeln für Wasser und Lava

`<namespace>/fluid_rules/*.json`

Eine Datei hier hängt Reaktionen an Vanilla-Wasser oder -Lava, ohne Mixin. Ihr Schlüssel `fluid` nennt die Flüssigkeit, `minecraft:water` oder `minecraft:lava`, und `reactions` nimmt dieselbe Liste wie die Tabelle Reaktionen oben. Eine Regel auf einer Vanilla-Flüssigkeit hat kein `interval`, da RDPL dafür keinen Timer hat, den es nutzen könnte. Eine Regel feuert, wenn ein Kontakt entsteht oder sich ändert, und die eigene Mischung von Wasser und Lava aus Vanilla läuft zuerst, was ein Pack nicht abstellen kann.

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

Eine Pack-Flüssigkeit braucht diese Datei nicht für ihre eigenen Kontakte. Ihre eigenen `reactions` nennen bereits die Vanilla-Flüssigkeit, auf die sie trifft.

Mit `rain` macht Regen flaches Wasser zu Quellen. Jedes Mal, wenn Vanilla in einem geladenen Chunk nahe einem Spieler eine Spalte für Schnee oder einen Kessel auswählt und es dort gerade regnet, kann fließendes Wasser ganz oben in dieser Spalte unter freiem Himmel zu einer Quelle werden. Wenn mehrere Dateien `rain` enthalten, entscheidet die erste, die zur Spalte passt.

Diese Regeln funktionieren mit `vanillaClients`. Sie sind nur Serverzustand, daher braucht ein einfacher Client nichts aus dem Pack. Eine Regel, die einen Block nennt, den der Server nicht registriert, wird mit ihrem Fehler verworfen.

| Schlüssel             | Pflicht | Wert                    | Standard         | Was er macht                                                                                                                                                                                                                               |
| --------------------- | ------- | ----------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `infinite`            | nein    | Objekt                  | keiner (Vanilla) | `fluid` muss `minecraft:water` sein. Zwei Quellen neben einem fließenden Block erzeugen nur an den aufgelisteten Orten eine dritte; sonst nie. Schlüssel weggelassen: Vanilla-Regel überall. Lava-Dateien ignorieren ihn mit einem Fehler. |
| `infinite.biomes`     | nein    | Liste aus Text          | jedes Biom       | Biom-IDs oder `#` gefolgt von einem Biom-Tag.                                                                                                                                                                                              |
| `infinite.dimensions` | nein    | Liste aus Text          | jede Dimension   | Gleiche Namen wie bei `byDimension`. Wenn beide Listen angegeben sind, muss der Ort auf beide passen.                                                                                                                                      |
| `rain`                | nein    | Objekt                  | keiner (aus)     | `fluid` muss `minecraft:water` sein. Macht fließendes Wasser zur Quelle, während es darauf regnet, wie oben beschrieben. Lava-Dateien ignorieren ihn mit einem Fehler, unbekannte Schlüssel darin verwerfen den Eintrag mit einem Fehler.  |
| `rain.biomes`         | nein    | Liste aus Text          | jedes Biom       | Gleich wie `infinite.biomes`.                                                                                                                                                                                                              |
| `rain.dimensions`     | nein    | Liste aus Text          | jede Dimension   | Gleich wie `infinite.dimensions`.                                                                                                                                                                                                          |
| `rain.chance`         | nein    | ganze Zahl, 1 oder mehr | 160              | Eine von so vielen ausgewählten Spalten wird umgewandelt. Kleiner ist schneller; 1 wandelt jede ausgewählte Spalte um.                                                                                                                     |
| `rain.maxLevel`       | nein    | ganze Zahl, 1 bis 7     | 4                | Fließendes Wasser von Stufe 1 bis zu dieser Stufe wird umgewandelt. Stufe 1 liegt neben einer Quelle, 7 ist die dünnste Kante. Fallendes Wasser wird nie umgewandelt.                                                                      |
| `rain.minHeight`      | nein    | ganze Zahl              | keiner           | Niedrigstes Y, auf dem der Wasserblock liegen darf.                                                                                                                                                                                        |
| `rain.maxHeight`      | nein    | ganze Zahl              | keiner           | Höchstes Y, auf dem der Wasserblock liegen darf.                                                                                                                                                                                           |
| `rain.seaLevel`       | nein    | wahr oder falsch        | falsch           | `true`: nur Wasser auf oder unter dem Meeresspiegel der Welt wird umgewandelt. `false`: Wasser wird in jeder Höhe umgewandelt.                                                                                                             |
| `rain.inClaims`       | nein    | wahr oder falsch        | wahr             | `true`: Wasser innerhalb eines Claims wird wie jedes andere umgewandelt. `false`: Wasser innerhalb eines Claims wird nie umgewandelt.                                                                                                      |

Die Spielregel `water_source_conversion` gilt weiterhin, wo die Liste es erlaubt. Der Ort wird bei jeder benachbarten Quelle geprüft.

### Hinweise zu Versionen

- **Reichweite.** 1.12.2 nimmt ein `spread` bis 15. Moderne Versionen bleiben bei 7 stehen und schreiben eine Warnung, da ihr Flüssigkeitsstand nur 8 Mengen hält.
- **Items in Lava.** Auf 1.12.2 brennt ein gedropptes Item in einer Flüssigkeit mit Lava-Material und springt mit dem Brandgeräusch. Auf modernen Versionen springt es nicht.
- **Sinkende Items.** Auf 1.12.2 und 26.1.2 sinkt ein gedropptes Item in einer Flüssigkeit, wenn keine Schlüssel gesetzt sind. Auf 1.20.1, 1.21.1 und 26.2 schwebt es langsam. `buoyancy` macht jede Linie gleich.
- **Bewegungsschlüssel.** `drag`, `drift` und `buoyancy` wendet der Mod auf jeder Linie an, nicht der eigene Flüssigkeitscode des Spiels. `push` gilt auf 1.12.2 ebenfalls und setzt auf modernen Versionen die Strömung der Flüssigkeit. Ein Client mit einem anderen Pack ruckelt, wie bei jedem nicht passenden Inhalt.
- **Lava-Flüssigkeiten und Bewegung.** Auf 1.12.2 bewegt eine Lava-Flüssigkeit Lebewesen mit der Lava-Physik, oder wie an Land, sobald ein Kreatur- oder Item-Schlüssel ihr Brennen ersetzt. Auf modernen Versionen bewegen sich Lebewesen in jeder Flüssigkeit außer Wasser mit der Wasser-Physik.
- **Sicht in der Flüssigkeit.** Mit dem Kopf in einer Flüssigkeit verschleiert ein Lava-Material die Sicht auf etwa einen Block, jedes andere Material auf etwa 20. Das Unterwasser-Overlay erscheint, wenn `drown` auf `true` steht, oder auf einem Wasser-Material, wenn `drown` weggelassen wird.
- **Flüssigkeitswerte auf 26.4.1.** Eine Flüssigkeit hat dort keinen Wert für Temperatur, Dichte, Viskosität oder Gasförmigkeit. In einer Flüssigkeitsdatei meldet eine `temperature` oder `density` ungleich dem Standard eine Warnung im Log, und nur das Vorzeichen von `density` bleibt erhalten, während `viscosity` weiterhin die Fließgeschwindigkeit setzt. In einem [Override](#flüssigkeitseigenschaften) tun alle vier nichts und melden eine Warnung im Log.

## Materialien, Tabs, Sounds, Tags

*blöcke und items*

`<namespace>/materials/*.json`

Der Pfad der Datei ist der Name des Materials, das ein Werkzeug- oder Rüstungsitem dann in `material` nennt.

Auf 26.x übernimmt nur ein Material namens `minecraft:leather`, `minecraft:chainmail`, `minecraft:iron`, `minecraft:gold`, `minecraft:diamond`, `minecraft:turtle`, `minecraft:netherite` oder `minecraft:armadillo` die Werte eines vorhandenen Rüstungsmaterials; jeder andere Name, auch einer, der zum eigenen Material eines anderen Mods passt, baut stattdessen ein eigenes Material aus dieser Datei.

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

| Schlüssel        | Pflicht | Wert                 | Standard                | Was er macht                                                                                                                                                                 |
| ---------------- | ------- | -------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | nein    | 0 bis 4              | `1`                     | Werkzeugstufe. 0 Holz, 1 Stein, 2 Eisen, 3 Diamant, 4 Netherit                                                                                                               |
| `durability`     | nein    | int                  | `250`                   | Benutzungen, bis es kaputtgeht                                                                                                                                               |
| `efficiency`     | nein    | float                | `6.0`                   | Abbaugeschwindigkeit. Diamant ist 8                                                                                                                                          |
| `damage`         | nein    | float                | `2.0`                   | Bonus auf den Angriffsschaden                                                                                                                                                |
| `enchantability` | nein    | int                  | `14`                    | Wie gut die Verzauberungen ausfallen. Gold ist 22                                                                                                                            |
| `repairItem`     | nein    | Itemname oder `#tag` | keiner                  | Was ein daraus gefertigtes Werkzeug im Amboss repariert. Ein `#`-Wert ist ein Item-Tag, etwa `#c:nether_stars`. Rüstung daraus lässt sich so nicht reparieren, wie in 1.12.2 |
| `reduction`      | nein    | Liste aus vier Ints  | `[2, 5, 6, 2]`          | Rüstungspunkte, in der Reihenfolge Füße, Beine, Brust, Kopf                                                                                                                  |
| `toughness`      | nein    | float                | `0.0`                   | Rüstungshärte, wie Diamant sie hat                                                                                                                                           |
| `equipSound`     | nein    | Soundname            | `item.armor.equip_iron` | Sound beim Anlegen der Rüstung                                                                                                                                               |
| `armorTexture`   | nein    | Texturpräfix         | der Dateiname           | Die Textur der getragenen Rüstung, gelesen aus `textures/models/armor/<name>_layer_1.png` und `_layer_2.png` unter diesem Namespace                                          |

### Kreativ-Tabs

*materialien, tabs, sounds, tags*

`<namespace>/tabs/*.json`

Blöcke, Items und Eimer nennen ihren Tab in `creativeTab`. Eine vollständige ID wie `mypack:rubypack` oder `minecraft:combat` gilt so, wie sie dasteht. Ein bloßer Name wird gelesen, wie 1.12.2 ein Tab-Label las: `buildingBlocks` landet in `minecraft:building_blocks`, `decorations` in `minecraft:functional_blocks`, `redstone` in `minecraft:redstone_blocks`, `transportation` und `tools` in `minecraft:tools_and_utilities`, `misc` und `materials` in `minecraft:ingredients`, `food` und `brewing` in `minecraft:food_and_drinks` und `combat` in `minecraft:combat`, und jeder andere bloße Name ist der Tab `<namespace>:<name>` im Namespace der Datei, die ihn nennt. Ein Tab, den keine Datei deklariert, wird für dich angelegt, betitelt über `itemGroup.<namespace>.<name>` und mit dem ersten Item darin als Symbol. Der Pfad einer Tab-Datei ist der Name des Tabs, sofern `label` ihn nicht überschreibt.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Schlüssel  | Pflicht | Wert                    | Standard      | Was er macht                                                                                                                                      |
| ---------- | ------- | ----------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | nein    | Text                    | der Dateiname | Die ID des Tabs: Blöcke und Items nennen sie in `creativeTab`, der angezeigte Name kommt aus `itemGroup.<namespace>.<label>` in den Sprachdateien |
| `icon`     | nein    | Itemname                | keiner        | Das Item, das auf dem Tab abgebildet ist                                                                                                          |
| `requires` | nein    | Liste von Zeichenketten | keine         | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die alle vorhanden sein müssen, sonst wird die Datei übersprungen                               |

### Sounds

*materialien, tabs, sounds, tags*

`<namespace>/sounds/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Eine Datei hier registriert ein Sound-Event mit dem Namen der Datei, ihr Inhalt wird nicht gelesen. Das Audio kommt aus der packeigenen `assets/<namespace>/sounds.json` im Vanilla-Format, liefere also beides, den Index unter `assets` und die Events unter `data`.

### Tags

*materialien, tabs, sounds, tags*

`<namespace>/tags/<kind>/*.json`

Tags sind das Format des Spiels im Ordner des Spiels, und ein Pack liefert sie wie in einem Datenpaket: `tags/items/ores/ruby.json` (1.21.1: `tags/item/`) mit `{ "values": ["mypack:ruby_ore"] }` steckt das Erz in `mypack:ores/ruby`, und eine Datei unter `data/forge/tags/items/ores/ruby.json` (1.21.1: `data/c/...`) ergänzt den gemeinsamen Konventions-Tag, den jeder Mod liest. Eigene Blöcke und Items eines Packs nennen ihre Tags stattdessen im `tags` der Variante, und die Dateien werden für dich geschrieben; ein `harvestTool` und `harvestToolLevel` schreiben die Tags `mineable` und `needs_*_tool` auf dieselbe Weise.

Das Ore Dictionary von 1.12.2 ist das, was Tags abgelöst haben. Seine Namen bilden sich auf die Konventions-Tags ab: `oreRuby` ist `forge:ores/ruby` auf 1.20.1 und `c:ores/ruby` auf 1.21.1, `ingotCopper` ist `ingots/copper`, `gemRuby` ist `gems/ruby`, `dustX` ist `dusts/x`, `nuggetX` ist `nuggets/x`, `blockX` ist `storage_blocks/x`, und `logWood`, `plankWood` und `stickWood` sind die spieleigenen `minecraft:logs`, `minecraft:planks` und das Konventions-`rods/wooden`. `"remove": [...]` in einer Tag-Datei nimmt einzelne Einträge aus einem Tag, und `"replace": true` mit leerem `"values": []` leert ihn, sodass sich ein Tag aus einem tieferen Pack oder einem Mod kürzen oder leeren lässt. Um Items auf einen Schlag aus jedem Tag und aus dem Spiel zu nehmen, nimm [Deaktivierte Blöcke und Items](04-crafting-loot-and-trade.md#deaktivierte-blöcke-und-items).

**Kopieren nach Muster.** Eine Datei in `<namespace>/tag_copies/item/*.json` für Item-Tags oder `<namespace>/tag_copies/block/*.json` für Block-Tags (eine Datei an einer anderen Stelle unter `tag_copies` wird mit einer Logzeile übersprungen, den Dateinamen wählst du frei) listet keine Namen auf. Sie fügt jedem Item oder Block, dessen ID einem Muster entspricht, einen Tag hinzu, sodass ein Pack einen Tag füllen kann, ohne jedes Mitglied aufzulisten. `tag` und `from` sind Tag-IDs, ein `#` davor ist erlaubt (`#mypack:rubies`), und ein `from`, das keine gültige ID ist, wird protokolliert und die Datei übersprungen. Das Log schreibt „Tag copy“.

```json
{
  "tag": "mypack:all_logs",
  "matches": "^minecraft:(oak|birch)_log$",
  "from": "minecraft:logs"
}
```

| Schlüssel | Pflicht | Wert               | Standard | Was er tut                                                                                                                                                                                                                                                                                      |
| --------- | ------- | ------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`     | ja      | Tag-ID             |          | Der Tag, der die Items oder Blöcke erhält                                                                                                                                                                                                                                                       |
| `matches` | ja      | regulärer Ausdruck |          | Ein Java-Muster, das gegen die ID jedes Items oder Blocks gesucht wird, geschrieben als `namespace:path`, sodass es überall in der ID zutrifft, außer wenn es mit `^` beginnt oder mit `$` endet. Eine Datei ohne Muster oder mit einem ungültigen Ausdruck wird ignoriert, und das Log sagt es |
| `from`    | nein    | Tag-ID             | keiner   | Kopiert nur aus den Mitgliedern, die schon in diesem Tag sind. Wird es weggelassen, wird jedes Item und jeder Block im Spiel geprüft und jeder Treffer kommt in `tag`. Ein `from`-Tag ohne Mitglieder protokolliert einen Fehler und kopiert nichts                                             |

Das Kopieren läuft einmal, nachdem jeder Mod seine Items registriert hat und nachdem die einfachen Dateien oben angewendet wurden. Ein Muster ohne Treffer wird als Warnung protokolliert, und die Datei tut nichts.

## Eigenschaften überschreiben

*blöcke und items*

`<namespace>/overrides/<target>/<name>.json`

Der Pfad benennt das Ziel: Alles nach `overrides/` ist Namespace und Name des Blocks, Items oder Tranktyps, der geändert wird.

Alles andere in diesem Kapitel ersetzt eine Datei oder fügt eine hinzu. Ein Override tut keins von beidem: Es ändert die Eigenschaften eines Blocks, Items oder Tranktyps, den es schon gibt, Vanilla oder Mod, ohne eine seiner Dateien anzufassen. Der Pfad benennt das Ziel: `overrides/minecraft/stone.json` ändert `minecraft:stone`, und `overrides/tconstruct/<name>.json` ändert den Block dieses Mods auf dieselbe Weise.

Eine Override-Datei kann statt eines Pfads einen Selektor nehmen: `"items": [...]`, `"blocks": [...]` oder `"fluids": [...]`. Mit einem Selektor benennt der Pfad nur noch die Datei, nicht mehr das Ziel. Item-Schlüssel erreichen dann jedes ausgewählte Item, Block-Schlüssel jeden ausgewählten Block und [Flüssigkeitsschlüssel](#flüssigkeitseigenschaften) jede ausgewählte Flüssigkeit. `items` und `blocks` nehmen Item- oder Blocknamen, `ns:*`, `#tag` und `@tab:<name>`; `fluids` nimmt Flüssigkeits-IDs, Pfade oder `*`. `effects` bleibt pfadgebunden und wird in einer Selektordatei mit einem Fehler ignoriert. `weight` bezieht sich auf die eigene ID jedes Items und funktioniert daher auch mit Selektoren.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht.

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

### Blockeigenschaften

*eigenschaften überschreiben*

Jeder Schlüssel ist optional und eine Datei ändert nur, was sie benennt: Eine Datei unter `overrides/minecraft/stone.json` mit `hardness`, `light` und `soundType` allein lässt Stein fast sofort abbauen, leuchten und wie Glas klingen. Eine Datei trägt Block-, Item- und Trankschlüssel zusammen. Diese gelten, wenn das Ziel ein Block ist:

| Schlüssel      | Wert                                           | Was er macht                                                                                                                                                                                                                                                              |
| -------------- | ---------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`     | float                                          | Abbauzeit, dieselbe Zahl wie in einer Blockdefinition. Ohne `resistance` hebt sie auch den Explosionswiderstand auf mindestens dieselbe Zahl, wie in 1.12.2                                                                                                               |
| `resistance`   | float                                          | Explosionswiderstand, so wie 1.12.2 ihn liest: Der Block behält drei Fünftel der Zahl, `10` ergibt also die `6` von Stein                                                                                                                                                 |
| `slipperiness` | float                                          | `0.6` ist normaler Boden, `0.98` ist Eis                                                                                                                                                                                                                                  |
| `light`        | `0` bis `15`                                   | Abgegebenes Licht                                                                                                                                                                                                                                                         |
| `lightOpacity` | `0` bis `15`                                   | Wie viel Licht der Block schluckt                                                                                                                                                                                                                                         |
| `soundType`    | einer der Sound-Typen                          | Schritt-, Setz- und Abbaugeräusche                                                                                                                                                                                                                                        |
| `harvestTool`  | `pickaxe`, `axe`, `shovel`, `hoe` oder `sword` | Womit er schnell abgebaut wird, in die Werkzeug-Tags geschrieben; `harvestToolLevel`, Standard `0`, setzt die Stufe: 1 Stein, 2 Eisen, 3 Diamant, ab 4 Netherit. Ob der Block ohne das richtige Werkzeug etwas fallen lässt, bleibt, wie der Block es festlegt            |
| `flammability` | int                                            | Wie bereitwillig er verbrennt; `fireSpread`, Standard `5`, wie bereitwillig Feuer ihn erreicht                                                                                                                                                                            |
| `randomTick`   | Objekt                                         | Der Block wird bei seinem Zufallstick zu einem anderen Block, mit denselben `becomes`, `chance` und `sound` wie bei [`randomTick`](03-blocks-and-items-1.md#dateischlüssel) in einer Blockdefinition. Der eigene Zufallstick des Blocks, falls er einen hat, läuft zuerst |
| `collision`    | `false` oder sechs Zahlen, 0 bis 1             | Ersetzt, woran Wesen stoßen, geschrieben wie das [`collision`](03-blocks-and-items-1.md#dateischlüssel) einer Blockdefinition. `false` lässt sie hindurchgehen. Funktioniert bei Blöcken, die ihre Boxen selbst bauen, etwa Zäune, Treppen und Scheiben                   |
| `speedFactor`  | Zahl, 0 oder mehr                              | Bei jedem Tick, den ein Wesen auf dem Block verbringt, wird seine Geschwindigkeit damit multipliziert, wie beim [`speedFactor`](03-blocks-and-items-1.md#dateischlüssel) einer Blockdefinition. Ersetzt den eigenen Wert des Blocks, etwa den von Seelensand              |
| `jumpFactor`   | Zahl, 0 oder mehr                              | Multipliziert den Sprung eines Mobs oder Spielers, der vom Block springt, wie beim [`jumpFactor`](03-blocks-and-items-1.md#dateischlüssel) einer Blockdefinition. Ersetzt den eigenen Wert des Blocks, etwa den von Honig                                                 |
| `creativeTab`  | Tab-Name                                       | Verschiebt den Block in diesen Tab, benannt wie unter [Kreativ-Tabs](#kreativ-tabs)                                                                                                                                                                                       |

### Item-Eigenschaften

*eigenschaften überschreiben*

Ein Item bekommt mit `tool` eine Werkzeugregel: Die Datei `overrides/minecraft/iron_pickaxe.json` mit dem folgenden Inhalt lässt eine Eisenspitzhacke außerdem alles unter dem Spitzhacken-Tag mit Tempo 6 abbauen und dabei ihre Beute fallen lassen, zusätzlich zu dem, was sie schon abbaut:

```json
{
  "tool": { "speed": 6.0, "minesWith": "#minecraft:mineable/pickaxe" }
}
```

| Schlüssel        | Wert                                                                | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------- | ------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `tool`           | Objekt                                                              | Fügt eine Abbauregel vor den vorhandenen Werkzeugregeln des Items hinzu: Es baut die Blöcke unter dem Block-Tag `minesWith` mit `speed` ab und gilt als das richtige Werkzeug für deren Beute. Was das Item schon abbaute, bleibt samt seinen anderen Werkzeugeinstellungen (Schaden pro Block, Standardtempo). Beide Schlüssel sind nötig, und das Tag muss existieren                                      |
| `maxStackSize`   | `1` bis `64`                                                        | Stapelgröße                                                                                                                                                                                                                                                                                                                                                                                                  |
| `maxDamage`      | int                                                                 | Haltbarkeit                                                                                                                                                                                                                                                                                                                                                                                                  |
| `containerItem`  | Itemname                                                            | Bleibt im Handwerksfeld zurück, wie ein Eimer                                                                                                                                                                                                                                                                                                                                                                |
| `food`           | Objekt                                                              | Macht das Item essbar, siehe unten                                                                                                                                                                                                                                                                                                                                                                           |
| `weight`         | Zahl ab 0                                                           | Traggewicht eines dieser Items (bei einem Block das seines Items), in der Einheit der Gewichtsdateien. Schlägt jeden Eintrag in den Gewichtsdateien. Siehe [Item-Gewichte](04-crafting-loot-and-trade.md#item-gewichte)                                                                                                                                                                                      |
| `fireResistant`  | `true` oder `false`                                                 | Das abgelegte Item brennt nicht in Feuer oder Lava. `false` entfernt die Feuerschadensresistenz. Ersetzt den Wert des Items für diesen einen Schlüssel.                                                                                                                                                                                                                                                      |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` oder eine Chatfarbe wie `gold` | Ersetzt die Seltenheit des Items für diesen einen Schlüssel. Schlägt die eigene `rarity` jeder Variante. Eine Chatfarbe zeigt sich auch über einem gefärbten `item_name`, den das Item mitbringt. Ein unbekannter Name meldet einen Fehler im Log, und das Item wird `common`                                                                                                                                |
| `rarityWhen`     | Liste von Objekten                                                  | Seltenheit nach den Daten oder dem Schaden des Stacks. Jeder Eintrag braucht eine `rarity` (dieselben Werte) und `nbt` (SNBT, die die Custom-Daten des Stacks enthalten müssen), `damage` (der genaue Schaden) oder beides. Der erste Treffer gewinnt, und diese Einträge werden vor denen des Pack-Items geprüft. Ein Stack mit eigener Seltenheitskomponente bleibt unberührt                              |
| `glint`          | `true` oder `false`                                                 | Erzwingt den Verzauberungsglanz an oder aus                                                                                                                                                                                                                                                                                                                                                                  |
| `full3d`         | `true` oder `false`                                                 | Hat in einer Überschreibung keine Wirkung und meldet eine Warnung im Log. In einer Item-Datei wählt es nur den Elternteil des generierten Modells, wenn das Pack für das Item kein eigenes Modell hat                                                                                                                                                                                                        |
| `enchantability` | int, 0 oder mehr                                                    | Wie gut die Verzauberungen sind, die ein Verzauberungstisch ihm gibt, bei jedem Item. Gold ist 22. `0` entfernt die Verzauberbarkeit                                                                                                                                                                                                                                                                         |
| `creativeTab`    | Tab-Name                                                            | Verschiebt das Item in diesen Tab, benannt wie unter [Kreativ-Tabs](#kreativ-tabs)                                                                                                                                                                                                                                                                                                                           |
| `harvestLevels`  | Objekt von Werkzeug zu Stufe                                        | Setzt die Erntestufe des Items für jedes Werkzeug, das es nennt: `pickaxe`, `axe`, `shovel`, `hoe` oder `sword`. Die Stufen zählen wie bei `harvestToolLevel`                                                                                                                                                                                                                                                |
| `attributes`     | Objekt                                                              | Ersetzt die `attributes` des Pack-Items für diesen einen Schlüssel. Nimmt dieselben Formen wie eine Item-Datei: `{"attackDamage": 4}`, oder die lange Form mit `amount`, `operation` (`0` bis `2`) und `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` oder `head`). Ohne Slot gilt der natürliche Slot des Items                                                                                     |
| `repair`         | `false`, oder eine Item-ID, `#tag` oder `*`                         | Ersetzt die `repair` des Pack-Items für diesen einen Schlüssel. `false` entfernt die reparierbare Komponente, sodass die Reparatur am Amboss verweigert wird. Jede andere Item-ID, `#tag` oder `*` setzt sie. `true` oder ein leerer Text meldet einen Fehler im Log und lässt die Reparatur unberührt.                                                                                                      |
| `components`     | Objekt                                                              | Item-Komponenten nach ID, so geschrieben, wie die `components` eines abgeleiteten Items geschrieben werden, etwa `{"minecraft:max_stack_size": 16}`. Ein `null`-Wert entfernt die Komponente. Sie wird nach den anderen Item-Schlüsseln angewendet und gewinnt daher gegen sie. Eine Komponente, die es nicht gibt oder die sich nicht dekodieren lässt, schreibt einen Fehler ins Log und wird ausgelassen. |

Ein Name, der zugleich Block und Item ist, und das ist das Item jedes setzbaren Blocks, nimmt beide Gruppen aus einer Datei:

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

Unter `overrides/minecraft/oak_planks.json` brechen Bretter damit ungefähr so schnell wie Erde und lassen sich essen. `food` nimmt `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` erlaubt Essen bei voller Hungerleiste) und `effects`, dessen Einträge genauso geschrieben werden wie bei einem Tranktyp. Ein Item, das schon Essen ist, nimmt neue `heal`, `saturation` und `alwaysEdible`; `effects` darauf wird nicht unterstützt, und das Log sagt es. Setzt das essbare Item einen Block, ziel zum Essen in den Himmel, denn Zielen auf einen Block setzt ihn: Das ist Vanillas Benutzungsreihenfolge, kein Fehler.

### Flüssigkeitseigenschaften

*eigenschaften überschreiben*

Eine Datei mit einer `fluids`-Liste ändert bereits vorhandene Flüssigkeiten. Die Liste enthält Flüssigkeits-IDs, Pfade oder `*` für jede Flüssigkeit, und diese Schlüssel gelten nur in einer solchen Datei:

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

| Schlüssel         | Wert                                 | Was er macht                                                                                                                                                                                                                                                                                            |
| ----------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature`     | int, Kelvin                          | Die Temperatur der Flüssigkeit. Auf 26.4.1 ohne Wirkung und meldet eine Warnung im Log                                                                                                                                                                                                                  |
| `density`         | int                                  | Die Dichte der Flüssigkeit, negativ für ein Gas. Sie dreht den Fluss nicht nach oben. Auf 26.4.1 ohne Wirkung und meldet eine Warnung im Log                                                                                                                                                            |
| `viscosity`       | int                                  | Wie langsam sie fließt. Die Fließgeschwindigkeit ändert sich nur bei der Flüssigkeit eines anderen Mods, auf einmal alle viscosity / 200 Ticks; bei einer Pack-Flüssigkeit, Wasser oder Lava ändert sich nur der Wert, den andere Mods auslesen. Auf 26.4.1 ohne Wirkung und meldet eine Warnung im Log |
| `luminosity`      | `0` bis `15`                         | Abgegebenes Licht. Die Blöcke von Vanilla-Wasser und -Lava behalten ihr eigenes Licht                                                                                                                                                                                                                   |
| `gaseous`         | `true` oder `false`                  | Legt das Vorzeichen der Dichte fest, negativ bei `true`. Auf 26.4.1 ohne Wirkung und meldet eine Warnung im Log                                                                                                                                                                                         |
| `color`           | Hex-Farbe                            | Farbton der Flüssigkeit. Sie färbt Wasser oder Lava in der Welt nie um                                                                                                                                                                                                                                  |
| `rarity`          | `common`, `uncommon`, `rare`, `epic` | Die Seltenheit der Flüssigkeit. Eine Chatfarbe meldet "Unknown rarity" im Log, und `common` wird verwendet                                                                                                                                                                                              |
| `unlocalizedName` | Text                                 | Der Name, unter dem die Flüssigkeit angezeigt wird, gelesen aus dem Lang-Schlüssel `fluid.<text>`                                                                                                                                                                                                       |

### Wirkungen von Trankarten

*eigenschaften überschreiben*

`effects` auf der obersten Ebene der Datei schreibt die Effektliste eines Tranktyps komplett neu:

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

Mit `overrides/minecraft/swiftness.json` gibt der Trank der Schnelligkeit jetzt Schwebekraft. Jeder Eintrag nimmt `potion` (Pflicht), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) und `showParticles` (`true`), genau wie in `potion_types/`, und die Liste darf nicht leer sein.

### Andere Mods, Neuladen und Grenzen

*eigenschaften überschreiben*

Ein Ziel, das einem anderen Mod gehört, sollte diesen Mod in `requires` tragen, dann wird die Datei ohne ihn still übersprungen, statt als fehlendes Ziel gemeldet zu werden:

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

Overrides sind live. Die ursprünglichen Werte werden vor der ersten Änderung festgehalten, also springt nach dem Deaktivieren des Packs und `/rdplserver reload` alles auf den alten Stand zurück, ganz ohne Neustart; dasselbe passiert bei jedem Betreten einer Welt. Eine Datei pro Ziel: Überschreiben zwei Packs dasselbe, ersetzt die Datei des späteren Packs die frühere komplett, und das Log sagt es.

Das gilt auch für `randomTick`: Eine Regel, die ein Reload hinzufügt oder entfernt, wirkt sofort, in bereits geladenen Chunks ebenso wie in neuen.

Zwei Grenzen, die man kennen sollte. Ein Block oder Item, dessen eigener Code eine Eigenschaft berechnet, ignoriert das Feld dahinter: Das Override greift, ändert aber nichts; Vanilla macht das nur beim Explosionswiderstand von Treppen, Mods dürfen es überall. Und essbar gemachte Items funktionieren nur bei Items ohne eigenes Rechtsklick-Verhalten: Ein Item, das beim Benutzen schon etwas tut, tut das weiterhin.

Overrides brauchen das Pack auf Client und Server, denn Abbaugeschwindigkeit, Licht und Essen laufen auf dem Client des Spielers; für rein serverseitige Packs taugen sie nicht. `overrides` in der Config-Kategorie `content` schaltet den Ordner komplett ab.

## Härtegruppen

*blöcke und items*

`<namespace>/hardness/*.json`

Der Pfad der Datei benennt die Gruppe im Log, sonst liest ihn nichts, mehrere Dateien addieren sich also.

Gibt einer Gruppe von Blöcken einen Faktor für die Abbauzeit, der pro Blockposition gewürfelt wird. Der Block selbst wird nie verändert: Nichts wird registriert, nichts in die Welt geschrieben, und eine Welt ohne das Pack ist ganz gewöhnliches Vanilla.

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

### Abbauen und Sprengen

*härtegruppen*

| Schlüssel         | Pflicht | Wert                                   | Standard                | Was er macht                                                                                                                                                                                                                                                                             |
| ----------------- | ------- | -------------------------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | ja      | Liste von Blocknamen oder Objekten     |                         | Die Gruppe. Dieselben Formen wie `replace` bei der Weltgenerierung                                                                                                                                                                                                                       |
| `except`          | nein    | Liste von Blocknamen oder Objekten     | keine                   | Wieder aus der Gruppe genommen, was auch immer `blocks` sagt                                                                                                                                                                                                                             |
| `miningTime`      | nein    | Zahl oder Objekt mit `min` und `max`   | `1.0`                   | Um das Wievielfache der Block länger zum Abbauen braucht, für einen Spieler und für einen `digs`-Mob gleichermaßen                                                                                                                                                                       |
| `blastResistance` | nein    | Zahl oder Objekt mit `min` und `max`   | `1.0`                   | Multipliziert den Explosionswiderstand des Blocks                                                                                                                                                                                                                                        |
| `buckets`         | nein    | 1 bis 256                              | `10`                    | In wie viele Stufen die Spanne geteilt wird                                                                                                                                                                                                                                              |
| `minHeight`       | nein    | int                                    | der Boden der Welt      | Darunter ist der Wurf die härteste Stufe                                                                                                                                                                                                                                                 |
| `maxHeight`       | nein    | int                                    | die Obergrenze der Welt | Darüber ist der Wurf die härteste Stufe                                                                                                                                                                                                                                                  |
| `unbreakable`     | nein    | Wahrheitswert                          | `false`                 | `true`: Kein Spieler im Überleben oder Abenteuer und kein `digs`-Mob kann die Blöcke der Gruppe abbauen, egal was `miningTime` sagt. Kreativ bricht sie weiterhin, und Sprengungen richten sich weiter nach `blastResistance`. `false`: Sie brechen in dem Tempo, das `miningTime` setzt |
| `field`           | nein    | Objekt                                 | siehe unten             | Die Form, zu der sich der Wurf zusammenballt                                                                                                                                                                                                                                             |
| `requires`        | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine                   | Die Datei wird übersprungen, wenn nicht alle da sind                                                                                                                                                                                                                                     |

Eine einzelne Zahl gibt jedem Block der Gruppe denselben Faktor, und nichts wird gewürfelt. Ein `min` und ein `max` würfeln pro Position: `max`, wo das Feld leer ist, `min` in der Mitte eines Nestes, und die Stufen dazwischen entscheidet `buckets`.

### Abbauen im Abenteuermodus und Freischaltungen

*härtegruppen*

| Schlüssel     | Pflicht | Wert             | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------- | ------- | ---------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | nein    | boolean          | `false`  | `true`: Der Block bleibt stehen, wenn er abgebaut ist: Drops, Erfahrung, Werkzeugverschleiß und Bruchgeräusch geschehen alle, und der Block ist noch da, um ihn erneut abzubauen, sodass die Gruppe eine unerschöpfliche Ader ist, in dem Tempo, das `miningTime` vorgibt. `false`: Der Block wird beim Abbauen entfernt, so wie sonst. Kreativ entfernt ihn wie immer                                                                                                              |
| `adventure`   | nein    | Objekt           | keins    | Wer die Gruppe im Abenteuermodus abbauen darf, wo sonst nichts bricht. `tools` nennt die Items, von denen eines in der Hand sein muss, leer für alles, was gehalten wird; `teams`, `players` und `entities` sagen, wer, ein Team über seinen Namen, ein Spieler über seinen Namen, ein Mob über seine Entity-ID für die `digs`-Aufgabe, und alle drei leer heißt jeder mit dem Werkzeug. Überleben und Kreativ bleiben unberührt                                                    |
| `advancement` | nein    | `namespace:pfad` | keins    | Die Gruppe gilt für einen Spieler erst, wenn er diesen Fortschritt hat. Zwei Gruppen dürfen denselben Block nennen, eine mit Fortschritt und eine ohne, und die freigeschaltete gewinnt; ein Spieler ohne ihn bekommt die schlichte Gruppe, oder Vanilla, wenn es keine gibt. Mobs haben keine Fortschritte, also erreicht eine gesperrte Gruppe nie eine `digs`-Aufgabe, und Explosionswiderstand und der Texturwurf, die keinem Spieler gehören, kommen aus der schlichten Gruppe |
| `becomes`     | nein    | Objekt           | keins    | Die Blöcke der Gruppe werden weltweit zu einem anderen Block, sobald irgendein Spieler `advancement` erreicht: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Jeder geladene Chunk wird sofort durchgegangen, ein später geladener oder erzeugter, sobald er hereinkommt, sodass der alte Block für immer weg ist. Gib dem neuen Block eine eigene Gruppe, um sein Abbauen zu ändern                                                                         |

### Das Feld

*härtegruppen*

Der Wurf geschieht nicht für jeden Block ganz allein, sonst wären hart und weich reines Rauschen ohne jede Form. `field` bestimmt, welche Form dabei herauskommt, und `type` wählt zwischen zwei Wegen dorthin.

```json
{
  "field": { "type": "speckle" }
}
```

| Schlüssel | Pflicht | Wert                    | Standard  | Was er macht                           |
| --------- | ------- | ----------------------- | --------- | -------------------------------------- |
| `type`    | nein    | `speckle` oder `seeded` | `speckle` | Welches der beiden unten genommen wird |

#### speckle

*das feld*

Jeder Block zieht seine eigene Stufe, und ein Block eine Fläche weiter kann eine schwächere Stufe an ihn weitergeben. Das gibt dichte, feine Sprenkel, meist einzelne Blöcke, mit hier und da einem größeren Nest, wo sie zusammentreffen. Von den beiden kommt es dem Abbaugefühl in dem Mod am nächsten, bei dem sich dieses Feature bedient.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Schlüssel | Pflicht | Wert                       | Standard                               | Was er macht                                                                                            |
| --------- | ------- | -------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `chances` | nein    | Liste von Ints, je Tausend | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Wie oft ein Block auf welcher Stufe anfängt, weichste zuletzt. Was übrig bleibt, ist die härteste Stufe |
| `spread`  | nein    | 0.0 bis 1.0                | `0.15`                                 | Wie oft eine Stufe an den Nachbarblock weitergeht, eine Stufe schwächer oder drei                       |

Die Liste ist von hart nach weich geordnet, der letzte Eintrag ist also die weichste Stufe und der erste liegt eine über der härtesten. Die Standardwahrscheinlichkeiten ergeben zusammen 190 Promille, daher würfeln etwa acht von zehn Blöcken von allein die härteste Stufe, und `spread` macht einen Teil davon weicher, sodass etwa sieben von zehn bei der härtesten Stufe bleiben und der Rest verstreut dazwischen liegt.

#### seeded

*das feld*

Saatpunkte sitzen auf einem Gitter, das sich aus der Welt und der Position ergibt, und die Stufe eines Blocks kommt daher, wie nah er am nächsten liegt. Das gibt weniger, größere, rundere Nester, die ineinanderlaufen, und es kann Arme treiben.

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

| Schlüssel  | Pflicht | Wert          | Standard | Was er macht                              |
| ---------- | ------- | ------------- | -------- | ----------------------------------------- |
| `cell`     | nein    | int, Blöcke   | `8`      | Wie weit die Saatpunkte auseinanderliegen |
| `seeds`    | nein    | 1 bis 4       | `1`      | Saatpunkte je Zelle                       |
| `reach`    | nein    | float, Blöcke | `3.0`    | Wie weit ein Saatpunkt wirkt              |
| `arms`     | nein    | 0 bis 6       | `0`      | Arme, die von jedem Saatpunkt ausgehen    |
| `armReach` | nein    | float, Blöcke | `0.0`    | Wie weit die Arme reichen                 |

Ohne `arms` sind die Nester rund. Gibt man einem Saatpunkt Arme, wird er zu einem Knoten mit Ranken, und Arme benachbarter Knoten strecken sich einander entgegen, das ist dann eine Ader statt eines Klumpens. Halte `reach` über der Hälfte von `cell`, sonst können die Nester einander nicht berühren und es bleiben einzelne Kugeln mit nichts dazwischen.

### Sichtbar machen

*härtegruppen*

Der Faktor allein ist unsichtbar. Damit ein Spieler sieht, welche Blöcke zäh sind, gib dem Block einen Blockstate mit einer Variante je Stufe, alle mit gleichem Gewicht, die härteste zuerst:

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

Minecraft wählt eine Variante ohnehin schon anhand der Position eines Blocks, und eine Härtegruppe gibt ihm stattdessen die Stufe, so passen Textur und Faktor immer zusammen. Das Beispielpack macht genau das für seinen Rubinstein.

Drei Dinge müssen stimmen, und keines davon meldet sich, wenn es falsch ist.

**Genau `buckets` Einträge, alle gleich schwer.** Die Stufe wird als Platz in der Liste genommen, eine Liste anderer Länge oder mit unterschiedlichen Gewichten zeigt also stillschweigend auf die falsche Textur.

**Ein Modellname mit `block/` davor.** Ein Blockstate nennt in dieser Version die Modelldatei vollständig, `"model": "mypack:block/stone_step0"` liest also `models/block/stone_step0.json`; ein bloßes `mypack:stone_step0` sucht nach `models/stone_step0.json`, was es nicht gibt, und der Eintrag fällt kommentarlos weg.

**Derselbe Schlüssel, nach dem das Spiel fragt.** Ein Block mit einem einzigen Zustand hat den Schlüssel `""`, und Vanilla-Stein ist einer davon. Ein Block mit Eigenschaften hat als Schlüssel alle davon, eine Ersetzung für einen Stamm will also `axis=x`, `axis=y` und `axis=z`, jedes mit einer eigenen Liste.

Schalte `worldgenDebug` ein, dann wird jede Härtegruppe beim Betreten einer Welt gegen ihr gebackenes Modell geprüft: welcher Blockstate, wie viele Varianten übrig blieben, welche Textur jede davon bekam und welche Packs das Spiel dafür zusammengeführt hat. Das ist der schnellste Weg zu allen drei Punkten oben, und es warnt auch, wenn das Ersetzen eines geteilten Blockstates einen Zustand verändert hat, den die Gruppe nie genannt hat.

### Was nicht erreicht wird

*härtegruppen*

Nur das Abbauen durch einen Spieler wird verändert. Maschinen, die Blöcke abbauen, lesen die Härte des Blocks direkt und merken nichts davon. Blöcke, die ein Spieler setzt, werden wie alle anderen gewürfelt, denn der Wurf gehört zum Ort und nicht zum Block, und ein anderswohin getragener Block nimmt an, was sein neuer Ort sagt.

## Kompostierbare Items

*blöcke und items*

`<namespace>/compostables/*.json`

Der Dateiname steht nur im Log, sonst liest ihn niemand, daher stapeln sich mehrere Dateien.

Ändert, welche Items ein Komposter annimmt und wie wahrscheinlich jedes davon ihn um eine Stufe füllt. Ein Pack fügt eigene Items hinzu oder nimmt die von Vanilla heraus. Der Loader schreibt das Ergebnis als Datamap `neoforge:compostables`, sodass der Komposter und die Dorfbewohner sie so lesen, wie sie jede Datamap lesen.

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

| Schlüssel      | Typ              | Standard | Was er macht                                                                                                                                                                                   |
| -------------- | ---------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | Liste            | keine    | Items, die kompostierbar werden. Jeder Eintrag ist ein Objekt mit den Schlüsseln unten.                                                                                                        |
| `add[].item`   | Item-ID oder Tag | keine    | Das Item als `namespace:name`, oder ein Item-Tag als `#namespace:name`. Ein unbekanntes Item schreibt eine Zeile ins Log, die Datei und ID nennt, und der Eintrag wird übersprungen.           |
| `add[].chance` | Zahl             | keine    | Die Chance von 0 bis 1, dass ein Item den Komposter um eine Stufe hebt. Ein Eintrag ohne Chance oder mit einer Chance außerhalb von 0 bis 1 schreibt eine Zeile ins Log und wird übersprungen. |
| `remove`       | Liste von Items  | keine    | Items oder `#`-Tags, die aus der Tabelle genommen werden, auch die von Vanilla. Ein unbekanntes Item schreibt eine Zeile ins Log und wird übersprungen.                                        |
| `requires`     | Liste            | keine    | Pack-IDs, die alle geladen sein müssen, damit die Datei gilt.                                                                                                                                  |

Wenn zwei Einträge dasselbe Item nennen, gewinnt der, der zuletzt gelesen wird. Beim Laden schreibt das Log `Loaded N compostable(s) and M compostable removal(s)`. Wird eine Datei entfernt, verschwinden ihre Einträge beim nächsten Lesen der Packs.

## Grassamen

*blöcke und items*

`<namespace>/grass_seeds/*.json`

Der Dateiname steht nur im Log, sonst liest ihn niemand, daher stapeln sich mehrere Dateien.

Ändert die Samen, die beim Abbauen von Gras fallen können. Ein Pack fügt seinen eigenen Samen zur Liste hinzu oder nimmt einen Vanilla-Samen heraus. Der Loader bearbeitet die Beutetabellen `minecraft:blocks/short_grass` und `minecraft:blocks/tall_grass`: Wo eine Tabelle Weizensamen fallen lässt, wählt sie nun einen Samen aus einer gewichteten Liste, wobei die eigene Chance der Tabelle, der Glücksbonus und die Explosionsregeln weiterhin auf die Auswahl angewendet werden.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Schlüssel      | Typ                | Standard | Was er macht                                                                                                                                                                                            |
| -------------- | ------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | Liste              | keine    | Hinzuzufügende Samen. Jeder Eintrag ist ein Objekt mit den Schlüsseln unten.                                                                                                                            |
| `add[].item`   | Item-ID            | keine    | Das Samen-Item als `namespace:name`. Ein unbekanntes Item schreibt eine Zeile ins Log, die Datei und ID nennt, und der Eintrag wird übersprungen.                                                       |
| `add[].weight` | Zahl               | `10`     | Wie wahrscheinlich der Samen gegenüber den anderen in der Liste ist. Vanilla-Weizensamen wiegen 10. Nie unter 1.                                                                                        |
| `remove`       | Liste von Item-IDs | keine    | Samen-Items, die aus der Liste genommen werden, auch Vanilla-Samen. Nur Weizensamen stehen von Anfang an darin; ein `remove`, das keinen Eintrag trifft, schreibt ins Log, dass nichts getroffen wurde. |
| `requires`     | Liste              | keine    | Pack-IDs, die alle geladen sein müssen, damit die Datei gilt.                                                                                                                                           |

Alle Entfernungen einer Datei laufen zuerst, danach alle Hinzufügungen, daher ist ein Samen, der in einer Datei entfernt und in einer anderen hinzugefügt wird, vorhanden. Die Tabellen werden bei jedem Laden aus denen des Spiels neu aufgebaut, sodass das Entfernen eines Packs Weizensamen wiederherstellt. Ein Laden schreibt `Loaded N grass seed(s)` ins Log.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](03-blocks-and-items-1.md) · [Weiter →](04-crafting-loot-and-trade.md)
