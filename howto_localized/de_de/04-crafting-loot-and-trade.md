[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](03-blocks-and-items-2.md) · [Weiter →](05-creatures-and-hazards.md)

# Herstellung, Beute und Handel

## Deaktivierte Blöcke und Items

*herstellung, beute und handel*

`<namespace>/disabled/*.json`

Den Dateinamen wählst du selbst, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Nimmt Blöcke und Items aus dem Spiel, ohne ihre Registrierung aufzuheben. Welten behalten also ihre IDs, und wer die Datei löscht, bekommt alles zurück. Vanilla-, Mod- und Pack-Inhalte werden gleich behandelt, auch die eigenen Blöcke und Items des Packs, und ein deaktivierter Block deaktiviert sein Item genauso wie ein deaktiviertes Item seinen Block.

```json
{
  "requires": ["thermal"],
  "names": ["thermal:tin_ore", "thermal:deepslate_tin_ore", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "tags": ["forge:ores/tin"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "fluids": ["minecraft:water"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Schlüssel        | Pflicht | Wert                            | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------- | ------- | ------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | nein    | Liste von Block- und Item-Namen | keine    | Was deaktiviert wird. Ein Name, der auf `*` endet, trifft jeden Namen, der mit dem Rest beginnt. `"@tab:building_blocks"` trifft jedes Item dieses Kreativtabs, geschrieben mit der ID des Tabs nach `@tab:` (ohne Namensraum gilt `minecraft`); ein unbekannter Tab schreibt einen Fehler ins Log, der die bekannten Tabs auflistet, und trifft nichts. `"*"` allein heißt alles                                                                                                                                                                                                                                                                                                                   |
| `namespaces`     | nein    | Liste von Mod-IDs               | keine    | Jeden Block und jedes Item des Mods                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `tags`           | nein    | Liste von Tag-Namen             | keine    | Jedes Item im Item-Tag und jeden Block im Block-Tag dieses Namens; beide Tags bleiben danach leer. Ein vorangestelltes `#` ist erlaubt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `hideOnly`       | nein    | `true` oder `false`             | `false`  | `true` lässt diese Datei alles, was sie aufführt, nur in JEI verstecken. Diese Blöcke und Items bleiben herstellbar, platzierbar und benutzbar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `untag`          | nein    | Liste von Block- und Item-Namen | keine    | Nimmt die aufgeführten Items beim Laden aus jedem Item-Tag. Sie bleiben im Spiel, anders als deaktivierte. Namen werden wie in `names` geschrieben                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `hideCategories` | nein    | Liste von JEI-Rezepttyp-IDs     | keiner   | JEI-Rezeptkategorien, die ausgeblendet werden, anhand der ID, die JEI der Kategorie gibt, zum Beispiel `minecraft:smelting` für Ofenrezepte. Jede aufgelistete Kategorie verschwindet samt ihren Rezepten aus JEI und HEI. Sie wird aus jeder Datei gelesen, unabhängig von `hideOnly`, und ändert für das Spiel selbst nichts. Eine ID, die nicht gültig ist oder die kein geladenes Plugin registriert, wird als Fehler protokolliert („Disabled file hides JEI category“), und die Kategorie wird wie zuvor angezeigt. Ohne JEI oder HEI bewirkt es nichts. Ein Pack, das Kategorien ohne deaktivierte Datei ausblendet, tut das in einer [Viewer-Datei](10-other-mods.md#rezept-viewer-dateien) |
| `fluids`         | nein    | Liste von Flüssigkeitsnamen     | keine    | Nimmt die aufgeführten Flüssigkeiten beim Laden aus jedem Flüssigkeits-Tag. Sie bleiben im Spiel                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `requires`       | nein    | Liste von Mod-IDs               | keine    | Die Datei wird übersprungen, solange nicht jede davon geladen ist. Einträge mit `config:` und `file:` funktionieren wie überall sonst                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `withPlacedForm` | nein    | `true` oder `false`             | `false`  | `true` deaktiviert zusätzlich, für jedes Item, das diese Datei auswählt, das Item, als das es platziert wird. Ein platzierter Block, der nur über ein Item-Tag gewählt wird, steht nicht im Block-Tag der Deaktivierung                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `bridges`        | nein    | `true` oder `false`             | `false`  | `true` entfernt außerdem jedes Rezept, dessen Daten ein deaktiviertes Item als Ergebnis oder in einem Slot nur deaktivierte Items nennen; das erreicht auch die Rezepttypen anderer Mods. Eine Datei, die es setzt, schaltet es für jede deaktivierte Datei ein                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `dimensions`     | nein    | Liste von Dimensionen           | keine    | Begrenzt, für welche Dimensionen die Datei das Benutzen, Platzieren, Aufheben und die Bereinigung deaktiviert, per Name wie `the_nether` oder per voller ID wie `minecraft:the_nether`. Rezepte, Beute und Handel bleiben überall deaktiviert. Eine Datei ohne diesen Schlüssel deaktiviert überall                                                                                                                                                                                                                                                                                                                                                                                                 |

Ein deaktivierter Block oder ein deaktiviertes Item:

- verschwindet aus jedem Kreativ-Tab und dem Such-Tab und wird in JEI ausgeblendet
- hat kein Rezept mehr, das es herstellt oder verwendet: Jedes Rezept jeder Art mit ihm als Ergebnis fällt weg, ob Handwerk, Ofen, Steinsäge oder Schmiedetisch, ebenso jedes Rezept mit einem Feld, das nur es füllen kann. Ein Feld, das auch etwas anderes annimmt, behält sein Rezept, und ein Tag-Feld verliert es einfach mit dem Tag
- wird aus jedem Item- und Block-Tag ausgetragen und stattdessen in `resourcedatapackloader:disabled` geführt
- wird aus jedem Beutewurf entfernt, ob Truhe, Mob oder Angeln, aus Blockdrops und aus den Handelsangeboten von Dorfbewohnern und fahrenden Händlern, und ein fallengelassener Stapel verschwindet
- lässt sich nicht platzieren, benutzen, schwingen oder aufheben, und der Stapel in der Hand wird gelöscht, sobald ein Spieler es versucht
- wird überall gelöscht, wo ein Stapel davon auftaucht: aus dem Inventar und der Endertruhe eines Spielers beim Einloggen und danach jede Sekunde, aus jedem Behälter, sobald ein Spieler ihn öffnet, und aus Truhen und anderen Inventaren, sobald ihr Chunk lädt
- wird aus der Welt entfernt, wo er platziert ist: Jeder Block davon wird samt Blockentity zu Luft, sobald sein Chunk lädt

Um platzierte Blöcke gegen etwas anderes zu tauschen, statt sie zu entfernen, gib ihnen in der Weltvorlage eine `blockReplacements`-Zeile wie `thermal:tin_ore=minecraft:stone`, siehe [Ersetzungen](09-control-1.md#ersetzungen). Einen Block, den die Ersetzung tauscht, überlässt die Deaktivierung ihr. Rezepte, die ein anderer Mod in seinen eigenen Maschinen führt, gehören diesem Mod und werden nicht erreicht. Das Ausblenden aus den Kreativ-Tabs und JEI geschieht auf dem Client, ein Vanilla-Client listet das Item also weiter. `content.disabled` in der Config schaltet den Ordner ab.

Um einen Tag zu leeren, während seine Items im Spiel bleiben, nimm stattdessen eine Tag-Datei mit `"replace": true` und leerem `"values": []`, siehe [Tags](03-blocks-and-items-2.md#tags).

## Item-Sperren

*herstellung, beute und handel*

`<namespace>/item_locks/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Blendet Items in den Kreativ-Tabs, der Kreativ-Suche und in JEI eines Spielers aus, bis er einen Fortschritt erreicht.

```json
{
  "advancement": "mypack:deep_miner",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "tags": ["forge:ingots/tin"],
  "recipes": true,
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Schlüssel                                                                                               | Pflicht | Wert                           | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------------------------------------------------------------------------------- | ------- | ------------------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | ja      | `namespace:path`               | keiner   | Der Fortschritt, den ein Spieler erreicht haben muss, bevor ihm diese Items angezeigt werden. Eine Datei ohne Fortschritt bleibt für alle gesperrt, ebenso eine, die einen Fortschritt nennt, den kein Pack definiert; das Log sagt es beim Serverstart                                                                                                                                                   |
| `names`                                                                                                 | nein    | Liste von Itemnamen            | keine    | Was gesperrt wird. Ein Name, der auf `*` endet, trifft jeden Namen, der mit dem Rest beginnt. `"@tab:building_blocks"` trifft jedes Item dieses Kreativtabs, wie in einer Deaktivierungsdatei. `"*"` allein heißt alles                                                                                                                                                                                   |
| `namespaces`                                                                                            | nein    | Liste von Mod-IDs              | keine    | Jedes Item des Mods                                                                                                                                                                                                                                                                                                                                                                                       |
| `tags`                                                                                                  | nein    | Liste von Item-Tags            | keine    | Jedes Item im Tag                                                                                                                                                                                                                                                                                                                                                                                         |
| `requires`                                                                                              | nein    | Liste von Mod-IDs              | keine    | Die Datei wird übersprungen, solange nicht jede davon geladen ist. Einträge mit `config:` und `file:` funktionieren wie überall sonst                                                                                                                                                                                                                                                                     |
| `recipes`                                                                                               | nein    | `true` oder `false`            | `false`  | `true` sperrt auch das Craften: Ein Handwerksrezept, dessen Ergebnis eines dieser Items ist, zeigt einen leeren Ergebnisplatz, solange die Sperre für diesen Spieler geschlossen ist, so wie eine [Rezeptsperre](#rezeptsperren) es tut. Ein Spieler, der die Sperre erfüllt, craftet wie gewohnt                                                                                                         |
| `message`                                                                                               | nein    | Text oder `card:<id>`          | keine    | Einfacher Text, kein Lang-Schlüssel, der in Rot mit den üblichen Textauszeichnungen (fett, kursiv, Code) über der Hotbar angezeigt wird, wenn die Sperre ein Handwerk blockiert, daher nur mit `recipes` auf `true`, höchstens einmal alle 2 Sekunden. `card:<id>` zeigt stattdessen diese Karte                                                                                                          |
| `withPlacedForm`                                                                                        | nein    | `true` oder `false`            | `false`  | `true` sperrt zusätzlich für jedes Item, das diese Datei auswählt, das Item, als das es platziert wird                                                                                                                                                                                                                                                                                                    |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein    | wie bei einer Rezeptsperre     | keine    | Der Stand, den ein Spieler braucht, geprüft wie bei einer Rezeptsperre. Mit gesetztem `advancement` braucht ein Spieler beides                                                                                                                                                                                                                                                                            |
| `data`                                                                                                  | nein    | Objekt oder Liste von Objekten | keine    | Prüfungen auf synchronisierte Daten, die der Spieler erfüllen muss, geschrieben wie das `data` eines Spawn-Gates. Jede Prüfung muss gelten                                                                                                                                                                                                                                                                |
| `worn`                                                                                                  | nein    | Itemname                       | keiner   | Ein Item, das der Spieler in einem Rüstungsslot tragen muss, oder in einem Curios-Slot, wenn Curios installiert ist                                                                                                                                                                                                                                                                                       |
| `gate`                                                                                                  | nein    | Gate-ID                        | keiner   | Ein [Gate](06-the-world-1.md#portale-und-tore), das der Spieler freigeschaltet haben muss. Ein Gate, das niemand definiert, öffnet sich nie                                                                                                                                                                                                                                                               |
| `fluids`                                                                                                | nein    | Liste von Flüssigkeitsnamen    | keine    | Jeder Gegenstand, der eine dieser Flüssigkeiten hält, etwa ein gefüllter Eimer oder ein Tankitem. Namen sind volle Flüssigkeits-IDs wie `minecraft:lava`                                                                                                                                                                                                                                                  |
| `tooltip`                                                                                               | nein    | Text                           | keiner   | Eine Zeile, die dem Tooltip eines gesperrten Items angefügt wird, solange die Bedingung für `team`, `notTeam`, `anyTeam` oder den Punktestand des Spielers nicht erfüllt ist. Der Client kennt Teams immer, einen Punktestand nur, wenn das Scoreboard dieses Ziel gesendet hat; daher zeigt eine Sperre, die auf `tag`, `dietAtLeast`, `data`, `worn`, `gate` oder einen Fortschritt wartet, keine Zeile |

Ein gesperrtes Item bleibt in den Kreativ-Tabs, der Kreativ-Suche und in JEI eines Spielers ausgeblendet, bis dieser den Fortschritt erreicht hat. Das gilt pro Spieler, und der Server teilt jedem Client mit, welche Sperren für diesen Spieler offen sind.  Eine Sperre ändert nur, was die Listen zeigen: die Nutzung halten [Rezeptsperren](#rezeptsperren) und `anvils` zurück, und [Deaktivierte Blöcke und Items](#deaktivierte-blöcke-und-items) nimmt ein Item für alle aus dem Spiel. Mehrere Dateien addieren sich, und ein Item, das auf zwei Dateien passt, braucht beide Fortschritte. Eine Datei, die kein Item auswählt, wird übersprungen, und das Log sagt es. `content.itemLocks` in der Config schaltet den Ordner ab.

## Item-Gewichte

*herstellung, beute und handel*

`<namespace>/weights/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Gibt Items ein Traggewicht und eine Tragegrenze und verlangsamt den Spieler stufenweise, sobald die Last diese Grenze überschreitet. Ohne geladene Gewichte wird nichts gewogen. `content.weights` in der Config: `true` wiegt, was die Packs laden; `false` wiegt nichts, egal was die Packs laden.

```json
{
  "requires": ["thermalfoundation"],
  "unit": "kg",
  "default": 0.5,
  "limit": 120,
  "hardLimit": 1.25,
  "stackBudget": 64,
  "bonuses": [
    { "advancement": "mypack:pack_mule", "add": 40 },
    { "worn": ["mypack:strap_belt"], "add": 25 }
  ],
  "tiers": [
    { "above": 0.75, "speed": -0.10, "color": "FFFF00" },
    { "above": 1.0, "speed": -0.25, "sprint": false, "exhaustion": 0.01, "message": "mypack.weight.heavy",
      "effects": [ { "potion": "minecraft:mining_fatigue", "amplifier": 0 } ] },
    { "above": 1.25, "speed": -0.60, "sprint": false, "jump": false }
  ],
  "containerFactor": 1.0,
  "countContents": "rdpl",
  "wornFactor": 1.0,
  "creative": false,
  "tooltip": true,
  "hud": { "show": "tiers", "anchor": "hotbar", "x": 0, "y": 0, "inventory": true },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone*"], "weight": 1.5 },
    { "tags": ["forge:storage_blocks/iron"], "weight": 8 },
    { "namespaces": ["mypack"], "weight": 1 },
    { "names": ["minecraft:feather"], "weight": 0 }
  ]
}
```

| Schlüssel         | Pflicht | Wert                         | Standard    | Was er macht                                                                                                                          |
| ----------------- | ------- | ---------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | nein    | Liste von Mod-IDs            | keine       | Die Datei wird übersprungen, solange nicht jede davon geladen ist. Einträge mit `config:` und `file:` funktionieren wie überall sonst |
| `unit`            | nein    | Text                         | `""`        | Bezeichnung für die Zahlen, etwa `kg`. Die zuletzt geladene Datei, die sie setzt, gewinnt                                             |
| `default`         | nein    | Zahl ab 0                    | `0`         | Gewicht jedes Items, das kein Eintrag nennt. `0` lässt unbenannte Items frei                                                          |
| `limit`           | nein    | Zahl über 0                  | keine       | Die Tragegrenze. Ohne sie werden Gewichte gezählt, aber nichts erzwungen                                                              |
| `hardLimit`       | nein    | Zahl über 0                  | keine       | Eine harte Obergrenze als Vielfaches von `limit` (`1.1` heißt 110 Prozent). Darüber wird abgelehnt, was `hardLimitMode` nennt         |
| `hardLimitMode`   | nein    | `pickup`, `take` oder `both` | `both`      | Welche Art, Items zu erhalten, die harte Grenze ablehnt, siehe unten                                                                  |
| `stackBudget`     | nein    | Zahl über 0                  | keine       | Senkt die maximale Stapelgröße jedes gewichteten Items auf diesen Wert geteilt durch das Gewicht des Items, siehe unten               |
| `stackBudgetMin`  | nein    | ganze Zahl von 1 bis 64      | `1`         | Die niedrigste maximale Stapelgröße, die `stackBudget` setzt                                                                          |
| `bonuses`         | nein    | Liste von Bonuseinträgen     | keine       | Jeder addiert `add` zur Grenze, solange seine Bedingung gilt, siehe unten                                                             |
| `tiers`           | nein    | Liste von Stufeneinträgen    | keine       | Belastungsstufen, siehe unten                                                                                                         |
| `containerFactor` | nein    | Zahl ab 0                    | `1.0`       | Anteil des Inhalts eines getragenen Behälters, der zählt. Das Eigengewicht des Behälters zählt immer voll                             |
| `countContents`   | nein    | `none`, `rdpl` oder `all`    | `rdpl`      | Welche getragenen Behälter ihren Inhalt zählen, siehe unten                                                                           |
| `wornFactor`      | nein    | Zahl ab 0                    | `1.0`       | Anteil der Rüstungs- und Curios-Slots, der zählt                                                                                      |
| `creative`        | nein    | Boolean                      | `false`     | `true`: Kreativ-Spieler werden belastet. `false`: Sie werden nicht belastet. Zuschauer nie                                            |
| `tooltip`         | nein    | Boolean                      | `true`      | `true`: Item-Tooltips zeigen Gewichte, siehe unten. `false`: Sie tun es nicht                                                         |
| `hud`             | nein    | Objekt                       | siehe unten | Der Gewichtsbalken und die Inventarzeile, siehe unten                                                                                 |
| `items`           | nein    | Liste von Item-Einträgen     | keine       | Das Gewicht jedes Items oder jeder Gruppe, siehe unten                                                                                |

`items` ist eine Liste von Einträgen. Jeder nimmt `weight` (eine Zahl ab 0, Pflicht; ein Eintrag ohne sie wird übersprungen und im Log vermerkt) und mindestens eine Art, die Items auszuwählen: `names` (dieselben Formen wie überall sonst: `namespace:name`, und ein nachgestelltes `*` für jeden Namen, der mit dem Rest beginnt; ein Blockname wiegt sein Item), `namespaces` (jedes Item des Mods) oder `tags` (jedes Item im Item-Tag, geschrieben als `namespace:path` ohne `#`). Passen mehrere Regeln auf ein Item, gewinnt die spezifischste, in dieser Reihenfolge: der Schlüssel `weight` in der eigenen Datei des Items, des Blocks oder einer Überschreibung; ein `names`-Eintrag; `tags`; `namespaces` oder ein nachgestelltes `*`-Präfix; und `default`. Ein Schlüssel `oreDict` wird auf dieser Zeile nicht gelesen und schreibt eine Warnung ins Log.

`bonuses` ist eine Liste von Einträgen, die jeweils `add` zur Grenze addieren, solange eine Bedingung gilt. `add` ist eine Zahl, Pflicht, und darf negativ sein. `advancement` (`namespace:path`) gilt, sobald der Spieler den Fortschritt erreicht hat, und `worn` (eine Liste von Itemnamen) gilt, solange eines davon in einem Rüstungs-, Nebenhand- oder Curios-Slot getragen wird. Ein Eintrag ohne eine der beiden Bedingungen wird übersprungen, und das Log sagt es.

`tiers` ist eine Liste von Stufen, sortiert nach `above`, das ein Vielfaches von `limit` ist (`0.75` heißt 75 Prozent). Die höchste erreichte Stufe gilt, und Stufen addieren sich nicht. Jede Stufe nimmt `above` (eine Zahl über 0, Pflicht), `speed` (-1 bis 0, Standard `0`, die Änderung der Bewegungsgeschwindigkeit, also heißt `-0.25` 25 Prozent langsamer), `sprint` (Boolean, Standard `true`, `false` stoppt das Sprinten), `jump` (Boolean, Standard `true`, `false` stoppt das Springen), `exhaustion` (eine Zahl ab 0, Standard `0`, zusätzliche Hungererschöpfung pro Sekunde), `effects` (eine Liste derselben Objekte, die Nahrungseffekte annehmen, gehalten, solange der Spieler in der Stufe ist, und alle 2 Sekunden erneuert, mit ausgeblendeten Partikeln) `color` (eine Hexfarbe wie `FF8800`, Standard `FFFFFF`, die Farbe des Gewichtsbalkens, solange der Spieler in der Stufe ist), und `message` (Text oder ein Lang-Schlüssel, der in der Aktionsleiste erscheint, wenn der Spieler die Stufe betritt).

Was der Spieler sieht: Mit `tooltip` `true` endet der Tooltip eines Items mit einer grauen Zeile mit seinem Gewicht, dazu das Gewicht des ganzen Stapels, wenn es mehr als einer ist, und ein getragener Behälter fügt eine Zeile mit dem Gewicht seines Inhalts hinzu. `hud` nimmt `show` (`never`, `tiers` oder `always`, Standard `tiers`, was den Balken erst zeigt, wenn die erste Stufe erreicht ist) und `inventory` (Boolean, Standard `true`, eine Zeile mit der Summe und der Grenze unter dem Inventarfenster). `anchor` legt fest, wo der Balken sitzt: `hotbar` (Standard, rechts neben der Hotbar), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` oder `bottom_right`. `x` und `y` (ganze Zahlen, Standard `0`) verschieben ihn dann in GUI-Pixeln, `x` nach rechts und `y` nach unten; es wird nichts begrenzt, ein vom Bildschirm geschobener Balken ist also nicht zu sehen. Der Balken ist bei `limit` mal `hardLimit` voll (bei `limit` ohne `hardLimit`) und nimmt die `color` der aktuellen Stufe an. Nichts davon wird gezeichnet, solange die Config-Option `vanillaClients` `true` ist.

| Schlüssel       | Typ     | Standard | Was er macht                                                                                                                                  |
| --------------- | ------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `hud.actionBar` | boolean | `false`  | `true`: Jedes Mal, wenn ein Spieler in eine neue Stufe kommt, zeigt die Aktionsleiste sein Gewicht, Limit, Stufe und Bewegungsgeschwindigkeit |

`hardLimit` lehnt Items ab, die den Spieler über `limit` mal `hardLimit` bringen würden. Bei `pickup` oder `both` nimmt ein Spieler von einem fallen gelassenen Stapel nur so viel auf, wie passt, der Rest bleibt auf dem Boden, und die Aktionsleiste meldet, dass es zu schwer ist. Mit `take` oder `both` wird ein Klick, der den Spieler über die Obergrenze bringen würde, abgelehnt, und nichts bewegt sich: Entnehmen aus einer Truhe oder einem anderen Behälter, die Ausgabe eines Handwerks- oder Schmelzvorgangs, oder ein geöffneter getragener Behälter (anteilig zu `containerFactor`, also nie bei `1`). Ein Linksklick oder Shift-Klick wiegt den ganzen Stapel, ein Rechtsklick die Hälfte davon aufgerundet, und die Aktionsleiste meldet, dass es zu schwer ist. Nicht geprüft: ein Shift-Klick auf eine Handwerksausgabe wiegt nur das erste Herstellen, und ein Slot eines anderen Mods, der `mayPickup` überschreibt, ohne das Original aufzurufen, etwa Forges `SlotItemHandler`, den viele Mods für Lagerblöcke nutzen. `stackBudget` setzt die maximale Stapelgröße jedes Items auf `stackBudget` geteilt durch sein Gewicht, abgerundet, nie unter `stackBudgetMin` und nie über der eigenen maximalen Stapelgröße des Items. Ein Item mit mehreren Gewichten nach Metadaten nimmt das schwerste; beschädigbare Items, Items, die schon auf 1 stapeln, und Items mit Gewicht 0 behalten ihre maximale Stapelgröße. `/give` und andere Befehle lehnen dann eine Anzahl über der neuen maximalen Stapelgröße ab.

Was als getragen zählt: das Haupt-Inventar und die Hotbar, die Nebenhand, der Stapel auf dem Cursor, Rüstungs- und Curios-Slots (mal `wornFactor`), ein Block, der mit RDPLs Trage-Funktion getragen wird, und getragene Behälter, soweit `countContents` es erlaubt. Eine offene Kiste, die Enderkiste und Items auf dem Boden zählen nicht. `countContents` nimmt `none` (nur das Behälter-Item selbst), `rdpl` (RDPL-Beutel und Behälter-Items) oder `all` (auch jedes andere getragene Item, das Items enthält, etwa eine Shulker-Box oder den Rucksack eines anderen Mods, über einen Item-Handler oder die Blockentitäts-Daten des Items mit einer Liste `Items`, verschachtelt bis 3 Ebenen tief). `containerFactor` legt den Anteil des Inhalts eines Behälters fest, der zählt.

Werte werden in Tausendsteln gespeichert. Die Summe wird beim Aufheben, Wegwerfen, Herstellen, Schmelzen, Benutzen, Platzieren, beim Öffnen und Schließen eines Behälters, beim Einloggen, Wiederbeleben, Dimensionswechsel und bei Fortschritten aktualisiert, und zusätzlich alle halbe Sekunde geprüft. Ein fehlerhafter Wert schreibt einen Fehler mit dem Dateinamen ins Log und wird ignoriert. Operatoren können die Summe eines Spielers mit `/rdplserver weight [player]` abfragen. Die Geschwindigkeit ist ein Attributmodifikator und braucht keinen Client-Mod, daher funktionieren Gewichte mit Vanilla-Clients.

## Ofenrezepte und Brennstoffe

*herstellung, beute und handel*

`<namespace>/furnace/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Fügt Ofenrezepte hinzu und entfernt sie. Eine Entfernung trifft auch die passenden Schmelzofen-, Räucherofen- und Lagerfeuerrezepte, da 1.12.2 alle Kochrezepte in der einen Ofenliste führte; eine Hinzufügung ist nur ein Ofenrezept.

```json
{
  "remove": [
    "minecraft:iron_ingot",
    { "input": "minecraft:gold_ore" },
    { "input": "minecraft:iron_ore", "result": "minecraft:iron_ingot" }
  ],
  "add": [
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0, "time": 100 }
  ],
  "fuel_conversions": [
    { "smelted": "minecraft:wet_sponge", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
  ]
}
```

Einträge unter `add`:

| Schlüssel    | Pflicht | Wert       | Standard | Was er macht                                                                                                                                               |
| ------------ | ------- | ---------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | ja      | Itemname   | keiner   | Was hineinkommt                                                                                                                                            |
| `output`     | ja      | Itemname   | keiner   | Was herauskommt                                                                                                                                            |
| `count`      | nein    | int        | `1`      | Wie viele herauskommen                                                                                                                                     |
| `experience` | nein    | Zahl       | `0.0`    | Erfahrung je geschmolzenem Item, höchstens eins: ab 1.0 gibt es einen Punkt für jedes entnommene Item, ein `count` von 2 gibt also zwei. Eisenerz gibt 0.7 |
| `time`       | nein    | int, Ticks | `200`    | Wie lange ein Schmelzvorgang dauert, mindestens 1                                                                                                          |

Ein Zusatz, dessen Eingabe schon etwas schmilzt, wird ignoriert, und das Log nennt das Rezept, das im Weg steht, wie auf 1.12.2; entferne dieses Rezept in derselben oder einer früheren Datei, um es zu ersetzen. Die Ausnahme ist ein Zusatz mit derselben Eingabe und Ausgabe wie ein vorhandenes Rezept und einer `time` ungleich 200; der setzt nur die Zeit dieses Rezepts. Rezeptanzeigen und Mod-Öfen, die die eigene Zeit eines Rezepts lesen, zeigen weiter die alte Zeit.

Einträge unter `remove` sind entweder ein bloßer Itemname, der jedes Rezept entfernt, das ihn herstellt, oder ein Objekt, das mit `input`, `result` oder beidem eingrenzt. Eine Entfernung, die weder das eine noch das andere nennt, wird übersprungen, und das Log sagt es.

`fuel_conversions` ist eine Liste von Regeln für den Brennstoffplatz: Beendet ein Ofen das Schmelzen eines `smelted`-Items mit `fuel` in diesem Platz, wird der ganze Inhalt des Platzes durch ein Item `leaves` ersetzt, so wie ein nasser Schwamm mit einem leeren Eimer einen Wassereimer hinterlässt. Eine spätere Regel gewinnt. Hochöfen und Räucheröfen machen dasselbe.

| Schlüssel | Pflicht | Wert                        | Standard | Was er macht                                                                                                                                                         |
| --------- | ------- | --------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `smelted` | ja      | Itemname, `#`-Name oder `*` | keine    | Was geschmolzen werden muss                                                                                                                                          |
| `fuel`    | ja      | Itemname, `#`-Name oder `*` | keine    | Was im Brennstoffslot liegen muss                                                                                                                                    |
| `leaves`  | ja      | Itemname                    | keiner   | Was der Brennstoffplatz danach enthält. NBT in geschweiften Klammern darf auf den Namen folgen; NBT, das nicht geparst werden kann, wird bei jedem Schmelzen geloggt |

Die Dateien gelten in Ladereihenfolge, bei jeder Datei die Entfernungen vor den Zusätzen. Eine Entfernung in einer späteren Datei nimmt also auch einen Zusatz einer früheren Datei heraus, erreicht aber nie einen Zusatz, der nach ihr kommt. Ein Zusatz zählt als Ofenrezept des Mods, dem sein Ergebnis gehört, `blockFurnaceRecipes` und `blockedFurnaceMods` sperren ihn also wie jedes andere.

`<namespace>/fuels/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "tag": "forge:gems/ruby", "burnTime": 800 }
  ]
}
```

| Schlüssel  | Pflicht          | Wert       | Standard | Was er macht                  |
| ---------- | ---------------- | ---------- | -------- | ----------------------------- |
| `item`     | eines von beiden | Itemname   | keiner   | Das Item, das brennt          |
| `tag`      | eines von beiden | Tag-ID     | keiner   | Alles in diesem Tag brennt    |
| `burnTime` | ja               | int, Ticks | `0`      | Kohle ist 1600, ein Brett 300 |

## Rezept-Entfernungen

*herstellung, beute und handel*

`<namespace>/recipe_removals/*.json`

Der Dateiname ist frei wählbar, nur der Ordner wird gelesen, und mehrere Dateien addieren sich. Löscht Rezepte. Ein Rezept verschwindet, sobald eine Auswahl darauf passt, oder, mit `match` auf `all`, wenn jeder Schlüssel der Datei darauf passt.

```json
{
  "names": ["minecraft:bow", "thermal:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "inputs": ["minecraft:string", "#minecraft:planks"],
  "regex": ["^minecraft:.*_slab$"],
  "types": ["minecraft:smelting", "create:milling"],
  "includeScripted": true
}
```

Mit `match` auf `all` entfernt eine Datei nur die Rezepte, die jeden Schlüssel erfüllen, den sie aufführt. Diese entfernt nur die Bögen, die Faden nehmen:

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

Mit `match` auf `all` sind die aufgelisteten `types` die Typen, nach denen die übrigen Schlüssel beurteilt werden. Dieser entfernt die genannten Rezepte jedes Typs:

```json
{
  "match": "all",
  "types": ["*"],
  "names": ["minecraft:iron_ingot_from_blasting_iron_ore", "minecraft:iron_ingot_from_smelting_iron_ore"]
}
```

`outputNbt` wählt ein Rezept nach dem NBT seines Ergebnisses, und `grid` nach dem Raster, in dem es hergestellt wird. Diese Datei entfernt das Rezept für die geformte Fackel:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "#minecraft:coals", "S": "#forge:rods/wooden" } }
}
```

Dieses Beispiel entfernt Rezepte, deren Ergebnis den Tag trägt:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Schlüssel         | Pflicht | Wert                    | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------- | ------- | ----------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | nein    | Liste von Zeichenketten | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `includeScripted` | nein    | Boolean                 | `false`  | `true`: diese Datei entfernt auch die unten genannten verschonten Rezepte und beurteilt jeden Schlüssel bei jedem Rezepttyp; `false`: sie bleiben                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `names`           | nein    | Liste                   | keine    | Rezeptnamen zum Entfernen. Ein abschließendes `*` passt auf jeden Namen, der mit diesem Text beginnt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `namespaces`      | nein    | Liste                   | keine    | Jedes Rezept dieser Namespaces                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `outputs`         | nein    | Liste von Itemnamen     | keine    | Jedes Rezept, das eines dieser Items herstellt. Ein Name mit `#` am Anfang ist ein Item-Tag und passt auf jedes Rezept, dessen Ergebnis darin liegt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `inputs`          | nein    | Liste von Itemnamen     | keine    | Jedes Rezept mit einer Zutat, auf die eines dieser Items passt. Ein Name mit `#` am Anfang ist ein Item-Tag. `"@tab:building_blocks"` steht für jedes Item in diesem Kreativ-Tab (`outputs` nimmt es nicht)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `regex`           | nein    | Liste von Text          | keine    | Ein Java-Regex, der auf einen beliebigen Teil des Rezeptnamens passt (gefunden, nicht vollständig passend; mit `^` und `$` verankern), etwa `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `types`           | nein    | Liste                   | keiner   | Rezepttyp-IDs, etwa `minecraft:smelting`, nie eine Serializer-ID wie `minecraft:crafting_shaped`. Jedes Rezept dieser Typen verschwindet, egal welcher Mod den Typ registriert hat. Ein abschließendes `*` trifft jeden Typ, der mit dem Text davor beginnt: `create:*` ist jeder Create-Typ und `*` allein jeder Typ. Mit `match` auf `all` sind die aufgelisteten `types` die Typen, nach denen die übrigen Schlüssel beurteilt werden. `minecraft:brewing` (Brauen-Rezepte und die Vanilla-Mischungen) und `minecraft:anvil` (Amboss-Arbeit des Packs) zählen ebenfalls als Typen; `*` und `minecraft:*` erreichen Brauen und Amboss nie, also muss man sie nennen |
| `groups`          | nein    | Liste von Text          | keine    | Jedes Rezept, dessen `group`-Zeichenkette einer dieser Werte ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `paths`           | nein    | Liste von Pfaden        | keiner   | Für einen Rezepttyp, dessen Zutaten oder Ergebnisse unter ungewöhnlichen JSON-Schlüsseln stehen. Jeder Pfad ist punktgetrennt vom Anfang des JSON-Rezepts, etwa `ingredients.0.item` oder `results.0.id`, und wird von `inputs` und `outputs` gelesen, wenn das Rezept sonst nichts zum Lesen liefert. Ein Pfad, der in einem Rezept fehlt, wird stillschweigend übersprungen. Ein Pfad mit einem leeren Teil wird protokolliert und übersprungen                                                                                                                                                                                                                     |
| `match`           | nein    | `any` oder `all`        | `any`    | `any`: ein Rezept wird ausgewählt, wenn ein aufgelisteter Schlüssel trifft. `all`: nur wenn jeder aufgelistete Schlüssel trifft; innerhalb eines Schlüssels genügt irgendeiner seiner Werte. Jeder andere Wert protokolliert einen Fehler und wählt nichts aus. Jede Datei behält ihr eigenes `match`                                                                                                                                                                                                                                                                                                                                                                 |
| `outputNbt`       | nein    | SNBT-Text               | keine    | Rezepte, deren Ergebnis dieses NBT enthält. Die Übereinstimmung ist teilweise, das Ergebnis darf also mehr enthalten. Wirkt allein, bei Handwerksrezepten; zusammen mit anderen Schlüsseln müssen alle zutreffen                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `grid`            | nein    | Objekt oder Liste       | keiner   | Rezepte, die so hergestellt werden. Ein Objekt mit `pattern` und `key` ist ein geformtes Layout derselben Größe, die gespiegelte Form ist erlaubt, und ein Leerzeichen ist ein leerer Platz. Eine Liste ist ein ungeordnetes Layout mit derselben Anzahl. Jede Zelle ist ein Itemname oder ein `#`-Item-Tag und muss dem entsprechen, was der Platz annimmt. Trifft nie Koch-, Brau- oder Amboss-Einträge. Wirkt allein; mit anderen Schlüsseln daneben müssen alle zutreffen                                                                                                                                                                                         |

`names`, `namespaces`, `regex`, `outputs`, `inputs`, `groups` und `paths` beurteilen nur Handwerksrezepte. `types` beurteilt jeden Rezepttyp nach seiner Rezepttyp-ID. Eine Datei mit `includeScripted` beurteilt jeden Schlüssel bei jedem Typ. `outputNbt` und `grid` werden beurteilt, sobald die Tags ebenfalls geladen sind. Ein Rezept, das die Auswahl nicht lesen kann, etwa das Rezept eines anderen Mods, das beim Lesen einen Fehler wirft, wird mit einer Logzeile übersprungen und nicht ausgewählt. Hat ein Rezepttyp kein Item, kein Tag und keine ID, die die Auswahl lesen kann, steht einmal im Log `Recipe type {} has no item, tag or id a recipe selector can read, so a recipe of it is not selected by inputs or outputs; list paths in the selector to read it`. `inputs` und eine Auswahl, die ein Item-Tag nennt, werden beurteilt, sobald die Tags geladen sind, einen Moment nach den Rezepten; so zeigt sich eine solche Entfernung in der zweiten Log-Zeile `Removed N more recipe(s) by an item tag or an input, once the tags were bound`. Rezepte, die ein Skript wie KubeJS erzeugt, bleiben verschont, außer die Datei setzt `includeScripted`.

## Rezepttausch

*herstellung, beute und handel*

`<namespace>/recipe_swaps/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Ersetzt ein Item durch ein anderes in Handwerks- und Kochrezepten, ohne jedes Rezept von Hand umzuschreiben.

```json
{
  "requires": ["thermal"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermal:tin_ingot"], "tags": ["forge:ingots/tin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermal:cured_rubber",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermal:*"], "namespaces": ["tconstruct"] }
    }
  ]
}
```

Eine Datei, die statt Tausch Reste setzt:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle" },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Schlüssel   | Pflicht                                                                                         | Wert              | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------- | ----------------------------------------------------------------------------------------------- | ----------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | nein                                                                                            | Liste von Mod-IDs | keiner   | Die Datei wird nur gelesen, wenn alle diese Mods geladen sind                                                                                                                                                                                                                                                                                                                                                         |
| `swaps`     | ja, außer die Datei hat `remainder`, `transfer`, `template`, `edit`, `script` oder `scriptFile` | Liste             | keiner   | Die Tauschvorgänge, der Reihe nach angewendet                                                                                                                                                                                                                                                                                                                                                                         |
| `transfer`  | nein                                                                                            | Objekt            | keiner   | Eine Datei mit `transfer` und einem Objekt `recipes` und ohne `swaps` lässt die benannten Handwerksrezepte Daten aus dem Raster ins Ergebnis übernehmen, wie unter Übertragung beschrieben                                                                                                                                                                                                                            |
| `remainder` | nein                                                                                            | Liste             | keiner   | Eine Datei mit `remainder` und einem Objekt `recipes` ohne `swaps` legt fest, was die benannten Handwerksrezepte im Raster zurücklassen, anstelle dessen, was sie vorher zurückließen; die Einträge werden unten beschrieben. `recipes` nimmt die Auswahlen aus [Rezept-Entfernungen](#rezept-entfernungen). Rezepte, die ein Skript erzeugt, werden nur angefasst, wenn die Datei `includeScripted` auf `true` setzt |

Einträge unter `remainder`:

| Schlüssel    | Pflicht          | Wert                                              | Standard   | Was er tut                                                                                                                                                   |
| ------------ | ---------------- | ------------------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `ingredient` | ja               | Itemname oder `#`-Name                            | keine      | Die verbrauchte Zutat, auf die der Eintrag wirkt                                                                                                             |
| `returns`    | im Modus `fixed` | Itemname, `"self"` oder `"none"`                  | keiner     | Was er zurücklässt. `"self"` ist dasselbe wie `reuse` und `"none"` dasselbe wie `none`; beide zählen nur im Modus `fixed`                                    |
| `slot`       | nein             | int                                               | jeder Slot | Der nullbasierte Rasterindex, wie unter Herstellungsregeln                                                                                                   |
| `mode`       | nein             | `fixed`, `reuse`, `damage`, `none` oder `destroy` | `fixed`    | `fixed` lässt `returns` zurück; `reuse` lässt die Zutat selbst zurück; `damage` lässt sie beschädigt zurück; `none` und `destroy` lassen den Slot beide leer |
| `amount`     | nein             | int                                               | `1`        | Wie viele zurückgegeben werden, in den Modi `fixed`, `reuse` und `damage`                                                                                    |
| `damage`     | nein             | int                                               | `1`        | Schaden, der im `damage`-Modus hinzugefügt wird. Ein Item über seinem Maximum bricht, und eines ohne Haltbarkeit bleibt unverändert                          |
| `nbt`        | nein             | SNBT-Text                                         | keine      | Wird in das NBT des zurückgegebenen Ergebnisses gemischt                                                                                                     |

Einträge unter `swaps`:

| Schlüssel  | Pflicht | Wert                  | Standard     | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------- | ------- | --------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`     | ja      | Objekt                | keiner       | Was ersetzt wird: `names` (ein abschließendes `*` trifft jeden Namen, der mit diesem Text beginnt), `namespaces` und `tags`, die Schlüssel von [Deaktivierte Blöcke und Items](#deaktivierte-blöcke-und-items)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `to`       | ja      | Itemname oder `#Tag`  | keiner       | Was an seine Stelle tritt, etwa `minecraft:iron_ingot`, oder ein Item-Tag mit `#`, etwa `#c:ingots/iron`. Bei einem Tag wird jeder Slot eines Rezepts, der ein ersetztes Item enthielt, zu diesem Tag, sodass jedes Mitglied passt. Ein Tag kann nicht das Ergebnis eines Rezepts sein: Würde `output` oder ein Ergebnispfad das Ergebnis durch den Tag ersetzen, bleibt das Ergebnis unberührt, und das Log sagt es. Ein `to`, das kein gültiger Item- oder Tag-Name ist, überspringt den Eintrag, ebenso ein Tag, den es nicht gibt                                                                                                                                                                  |
| `output`   | nein    | Boolean               | `false`      | `true` ersetzt `from` auch dort, wo es das ist, was ein Rezept herstellt. Die Anzahl bleibt, und das NBT des alten Ergebnisses fällt weg. `false`: `from` wird nur dort ersetzt, wo es eine Zutat ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `recipes`  | nein    | Objekt                | jedes Rezept | Begrenzt den Tausch auf die Rezepte, die seine Auswahl trifft, mit denselben Schlüsseln und `match` wie bei [Rezept-Entfernungen](#rezept-entfernungen). `recipes.types` ist die Rezepttyp-ID, etwa `minecraft:smelting`. Ein Umfang, der `types` nennt, erfasst auch Rezepte dieser Typen, die über ihr JSON durchsucht werden. Ein Eintrag mit `recipes` lässt Kochrezepte in Ruhe, es sei denn, sein Umfang nennt deren Typ. Brau- und Amboss-Arbeiten werden nur getauscht, wenn `recipes.types` sie nennt                                                                                                                                                                                         |
| `types`    | nein    | Liste von Rezepttypen | keiner       | Rezepttypen, die der Tausch ebenfalls erreicht, nach dem JSON-`type`-String des Rezepts, etwa `minecraft:smoking` oder der eigene Typ eines Mods. Ein abschließendes `*` trifft jeden Typ, der mit dem Text davor beginnt, also ist `create:*` jeder Create-Typ und `*` allein jeder Typ. Ein `*` an anderer Stelle oder ein ungültiger Name wird protokolliert und übersprungen. Ein Rezept eines aufgelisteten Typs wird über sein JSON durchsucht, nicht nach Typ geparst                                                                                                                                                                                                                           |
| `except`   | nein    | Objekt                | keiner       | Lässt die ausgewählten Rezepte aus. Nimmt dieselben Schlüssel und `match` wie `recipes`, auch `types`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `to` + NBT | nein    | Text                  | keiner       | `to` darf hinter dem Namen NBT tragen, etwa `mod:sword{Tier:2}`. Ein getauschter Slot nimmt dann nur Gegenstände mit diesem NBT, und ein getauschtes Ergebnis trägt es. 1.12.2 lässt Ofeneingaben damit unverändert. Auf 1.21.1 und 26.x muss jede Komponente genau übereinstimmen                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `paths`    | nein    | Liste von Pfaden      | keiner       | Benötigt `types`. Begrenzt die Suche in Rezepten dieser Typen auf diese Stellen, jeweils als Punktpfad von der Spitze des Rezept-JSON, etwa `ingredients.0.item` oder `results.0.id`. Ein Pfad, der in einem Rezept fehlt, wird still übersprungen. Ein Pfad mit einem leeren Teil wird protokolliert und übersprungen. Pfade ohne `types` werden als `has paths but no types, ignoring its paths` protokolliert. Ein Pfad, der in einem seiner Teile `result` oder `output` hat, gilt als Ergebnis und wird auch dann ersetzt, wenn `output` `false` ist. Wird er weggelassen, wird jeder Teil des Rezepts durchsucht, und die Teile, deren Schlüssel `result` oder `output` enthält, folgen `output` |

Ein Rezept, dessen getauschte Form nicht mehr geparst werden kann, bleibt unverändert, und das Log sagt `Left <recipe> alone, its swapped form does not parse`. `recipes` und `except` eines Tauschs nehmen jeden Schlüssel von [Rezept-Entfernungen](#rezept-entfernungen). Dabei kommt `types` auf zwei Ebenen vor: Innerhalb von `recipes` oder `except` ist es die Rezepttyp-ID, etwa `minecraft:smelting`, während die `types` eines Tausch-Eintrags und die `types` auf oberster Ebene einer Umschreibedatei mit dem JSON-`type`-String des Rezepts verglichen werden, etwa `minecraft:crafting_shaped`.

Ein Slot, der nur `from`-Items annimmt, wird zu `to`. Ein Slot, der auch andere Items annimmt, behält sie und nimmt `to` ebenfalls auf, verliert aber seinen Tag, sodass ein Item, das später in diesen Tag kommt, dort nicht genommen wird. Ein `from`-Item erreicht jeden Slot, der als Tag geschrieben ist und es enthält, und ein `from`-Tag erreicht jeden Slot, der eines seiner Items nennt.

Ein `to`, das als `#tag` geschrieben ist, ist ein Tag-Tausch und kein Item-Tausch. Jeder Slot, der ein ersetztes Item enthielt, enthält stattdessen den Tag, und ein Slot, der auch andere Items enthielt, behält diese und bekommt den Tag hinzu. Ein Slot, der selbst als Tag geschrieben ist, bleibt unverändert, und das Log sagt es.

Brauen und Amboss-Arbeit werden nur berührt, wenn `recipes.types` `minecraft:brewing` oder `minecraft:anvil` nennt, und `output` tauscht dann auch deren Ergebnisse. Trankmischungen bleiben, wie sie sind.

Ein `to`, das sein eigenes `from` trifft, bleibt erhalten: Die anderen Items aus `from` werden ersetzt, und ein Slot, der nur `to` enthält, bleibt unverändert. Eine Kochzutat wird nicht getauscht, wenn `to` schon die Eingabe eines anderen Rezepts derselben Art ist, Schmelzen, Hochofen, Räuchern oder Lagerfeuer, und das Log nennt dieses Rezept.

Der Tausch schreibt die Rezeptdateien beim Laden um und läuft deshalb bei jedem `/reload` erneut. Rezept-Entfernungen und das Blockieren von Rezepten beurteilen ein Rezept nach dem, was es vor dem Tausch herstellte, wie auf 1.12.2; [Deaktivierte Blöcke und Items](#deaktivierte-blöcke-und-items), die [Ofendateien](#ofenrezepte-und-brennstoffe) und [Rezeptsperren](#rezeptsperren) sehen das getauschte Rezept.

Handwerksrezepte und Kochrezepte sowie jeder Rezepttyp, der in `types` genannt ist, werden umgeschrieben, ebenso Brauen und Amboss-Arbeit, wenn sie genannt sind. Ein Rezept eines anderen Typs, das ein ersetztes Item nennt, bleibt, wie es ist, und das Log nennt seinen Typ einmal mit einem Beispielrezept. Das Log fasst es dann zusammen: `Replaced N ingredient(s) and N result(s) in N recipe(s)`, und `Left N recipe(s) alone`, wenn welche übrig blieben. Rezepte, die ein Skript-Mod erzeugt, werden nicht umgeschrieben, und das Log sagt es.

Übertragung: eine Datei, die dem Ergebnis die Daten einer Zutat gibt und Teile einer anderen übernimmt:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Schlüssel | Pflicht | Wert                                        | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                              |
| --------- | ------- | ------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | ja      | `armor`, `tool`, `weapon`, Item oder `#tag` | keiner   | Die Zutat, deren Daten das Ergebnis ganz behält, Haltbarkeitsschaden eingeschlossen. `armor`, `tool` und `weapon` passen nach der Art des Items; ein Itemname oder ein `#`-Item-Tag passt auf dieses                                                                                                                                                                                      |
| `source`  | ja      | `book`, Item oder `#tag`                    | keiner   | Die Zutat, aus der die Teile von `take` stammen. `book` ist ein verzaubertes Buch, dessen gespeicherte Verzauberungen als seine Verzauberungen zählen                                                                                                                                                                                                                                     |
| `take`    | ja      | Liste                                       | keiner   | Die Teile, die aus `source` übernommen werden: `enchantments` werden auf das Ergebnis gemischt, wobei die höhere Stufe gewinnt und eine Verzauberung, die das Ergebnis nicht annehmen kann oder die mit einer vorhandenen kollidiert, übersprungen wird, wie im Amboss; `name` setzt den eigenen Namen; `damage` setzt den Schaden; `nbt` mischt die NBT-Tags des Wurzel-Tags des Stapels |

Die erste passende Zutat im Raster wird für jedes Teil genommen, und die beiden müssen verschiedene Felder sein. Nur ein einfaches geformtes oder ungeformtes Handwerksrezept nimmt eine Übertragung an; jede andere Rezeptart wird übersprungen, und das Log sagt es. Die Vorschau im Ergebnisfeld, ein normaler Klick und ein Shift-Klick ergeben dasselbe Ergebnis, und ein Vanilla-Client sieht es am Slot-Update. Das Log fasst es zusammen: `Gave N crafting recipe(s) a transfer`.

Rezeptumschreibungen: Eine Datei in `recipe_swaps`, die `template`, `edit`, `script` oder mehrere davon hat und kein `swaps` braucht, ändert Rezepte anhand ihres JSON. Sie betrifft die Rezepte, die ihr Limit `recipes` und ihre Liste `types` nennen, und wenn beide angegeben sind, muss ein Rezept auf beide passen.

```json
{
  "types": ["minecraft:smelting", "minecraft:blasting"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_ore$"] },
  "edit": [
    { "op": "multiply", "path": "cookingtime", "by": 0.5, "round": "down" },
    { "op": "set", "path": "experience", "value": 1.0 }
  ]
}
```

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.id}" }],
    "result": { "id": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Schlüssel      | Pflicht                   | Wert     | Standard | Was er tut                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| -------------- | ------------------------- | -------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | nein                      | Mod-IDs  | keiner   | Die Datei wird nur gelesen, wenn alle diese Mods geladen sind                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `recipes`      | eines davon und `types`   | Objekt   | keiner   | Welche Rezepte: die Schlüssel von [Rezept-Entfernungen](#rezept-entfernungen) mit demselben `match`. `names` (ein nachgestelltes `*` trifft jeden Namen, der mit diesem Text beginnt), `namespaces`, `regex`, `outputs`, `inputs`, `groups`, `types` und `paths`. `types` hier ist die Rezepttyp-ID, während die `types` der Datei unten der JSON-`type`-String sind. Ein ungültiges `regex` wird protokolliert, und die Datei wird übersprungen                                                                                                                                                                                                                       |
| `types`        | eines davon und `recipes` | Liste    | keiner   | Der JSON-`type`-String des Rezepts, mit abschließendem `*` für ein Präfix, wie bei `types` eines Tauschs                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `template`     | nein                      | Objekt   | keiner   | Das Rezept wird zu diesem Objekt. In jeder Zeichenkette wird `{path}` durch das ersetzt, was das alte Rezept an diesem Punktpfad hat, etwa `{result.id}` oder `{ingredients.0.item}`. Eine Zeichenkette, die nur ein Platzhalter ist, übernimmt den Wert unverändert, sei es eine Zahl, Text, ein Objekt oder eine Liste. Ein Platzhalter in längerem Text braucht genau einen Wert, sonst bleibt das Rezept unverändert, und das Log sagt warum. Ein Pfad, den das alte Rezept nicht hat, lässt das Rezept unverändert. Eine Vorlage, die kein Objekt ist, wird protokolliert und ignoriert. Die Bedingungen des Rezepts bleiben erhalten, wenn die Vorlage keine hat |
| `edit`         | nein                      | Liste    | keiner   | Änderungen am Rezept, in der Reihenfolge. Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `script`       | nein                      | Text     | keiner   | JavaScript, das jedes passende Rezept ändert, siehe unten. Nicht zusammen mit `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `scriptFile`   | nein                      | Pfad     | keiner   | Dasselbe als Pfad unter `scripts/` im selben Namensraum, der auf `.js` endet, siehe [Skripte](09-control-1.md#skripte)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `before_swaps` | nein                      | Boolesch | `false`  | `true`: die Umschreibung läuft vor den Item-Tauschen. `false`: danach                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

| Schlüssel `edit` | Pflicht                 | Wert            | Standard  | Was er macht                                                                                                                                                                                                                              |
| ---------------- | ----------------------- | --------------- | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`             | ja                      | Text            | keiner    | `set` setzt `value` bei `path` und fügt ihn hinzu, wenn er fehlt, solange der Teil darüber existiert. `replace` setzt `value` bei `path` und verlangt, dass der Pfad existiert. `multiply` multipliziert die Zahl bei `path` mit `by`     |
| `path`           | ja                      | Punktpfad       | keiner    | Wo im JSON des Rezepts, etwa `cookingtime`, `result.count` oder `ingredients.0.item`. Ein Pfad mit einem leeren Teil wird protokolliert, und die Änderung wird übersprungen                                                               |
| `value`          | für `set` und `replace` | beliebiges JSON | keiner    | Was dort hinkommt. Ein fehlendes `value` wird protokolliert, und die Änderung wird übersprungen                                                                                                                                           |
| `by`             | für `multiply`          | Zahl            | keiner    | Der Faktor. Ein fehlendes oder nicht numerisches `by` wird protokolliert, und die Änderung wird übersprungen                                                                                                                              |
| `round`          | nein                    | Text            | `nearest` | Für `multiply` bei einer ganzen Zahl: `nearest`, `down` oder `up`. Eine positive Zahl wird nie zu 0, sondern zu 1. Eine Zahl mit Dezimalpunkt bleibt eine Dezimalzahl. Jeder andere Wert wird protokolliert, und `nearest` wird verwendet |

Ein Umschreibeskript läuft einmal für jedes passende Rezept, nach der Liste `edit` und `template` der Datei. Das Skript muss zu einer Funktion auswerten, deshalb steht es wie im Beispiel in Klammern. Die Funktion bekommt das JSON des Rezepts als Text, sonst nichts, und gibt JSON-Text oder ein Objekt zurück, das zum Rezept wird. Ein Rezept bleibt so, wie es vor dem Skript war, wenn die Funktion null oder nichts zurückgibt, etwas zurückgibt, das kein JSON-Objekt ist, ein Rezept zurückgibt, das sich nicht parsen lässt, oder fehlschlägt. Ein Skript, das fehlschlägt oder länger als 50 ms läuft, wird bis zum nächsten Neuladen nicht mehr aufgerufen, sodass die übrigen Rezepte der Datei so bleiben, wie sie waren. Das Log schreibt jeden Fall einmal pro Datei und Neuladen: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, wobei `<why>` einer von `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` oder `returned a recipe that does not parse` ist. Eine Datei mit `script` und `scriptFile` wird als `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both` protokolliert; ihre Liste `edit` und `template` gelten weiter.

Eine Änderung, die nicht angewendet werden kann, weil der Pfad für `replace` oder `multiply` fehlt oder die Zahl keine Zahl ist, lässt dieses Rezept unverändert, und das Log sagt, welches. Ein Rezept, dessen umgeschriebene Form sich nicht parsen lässt, bleibt unverändert, und das Log sagt `Left <recipe> alone, its rewritten form from <file> does not parse`. Eine Änderung mit einem `op` außer diesen drei oder ohne `path` wird protokolliert und übersprungen. Das Log fasst mit `Edited N recipe(s) and rewrote N recipe(s) from a template` zusammen. Eine Datei in `recipe_swaps`, die weder `swaps`, `template`, `edit`, `remainder` noch `transfer` hat, wird als Datei ohne swaps-Array protokolliert. Ein `swaps` mit `false` in der Konfiguration `recipes` schaltet Umschreibungen zusammen mit Tauschen ab. Rezepte, die ein Skript-Mod erzeugt, werden nicht umgeschrieben, und das Log sagt es.

## Rezeptsperren

*herstellung, beute und handel*

`<namespace>/recipe_locks/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Hält Crafting-Rezepte für einen Spieler gesperrt, bis er einen Fortschritt erreicht.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5,
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "regex": ["^tconstruct:.*_pickaxe$"]
}
```

| Schlüssel                   | Pflicht | Wert                    | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| --------------------------- | ------- | ----------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | nein    | `namespace:path`        | keiner   | Der Fortschritt, den ein Spieler braucht, damit diese Rezepte funktionieren. Eine Sperre braucht ihn oder eine Bedingung an Team und Punktzahl (`team`, oder `objective` mit `scoreAtLeast`); sind beide gesetzt, braucht der Spieler beides. Eine Datei mit keinem von beiden wird übersprungen, und das Log sagt es                                                                                                                                                 |
| `team`, `notTeam`           | nein    | Text oder Liste         | keine    | Das Scoreboard-Team, in dem der Spieler sein muss (eines davon bei einer Liste), oder in dem er nicht sein darf. `anyTeam` (`true`) verlangt, dass der Spieler in irgendeinem Team ist, und `tag` verlangt alle angegebenen Scoreboard-Tags, wie sie mit `/tag` gesetzt werden, damit eine `RdplApi`-Stufe die Sperre öffnen kann                                                                                                                                     |
| `scoreOf`                   | nein    | `player` oder `team`    | `player` | Wessen Zeile `objective` liest: die eigene des Spielers oder die Zeile seines Teams, wo Punkte-Dateien die Team-Summen schreiben                                                                                                                                                                                                                                                                                                                                      |
| `anyTeam`, `tag`            | nein    | Boolean, Liste          | keine    | Siehe Zeile `team`                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `objective`, `scoreAtLeast` | nein    | Text, int               | keine    | Die Punktzahl des Spielers im Ziel muss mindestens so hoch sein. Beide werden gebraucht                                                                                                                                                                                                                                                                                                                                                                               |
| `dietAtLeast`               | nein    | ganze Zahl, 1 oder mehr | keine    | Die gemerkten Mahlzeiten des Spielers enthalten mindestens so viele verschiedene Speisen, oder mit `dietCount` `lifetime` jede Speise, die der Spieler je gegessen hat. Braucht eine Datei zur Nahrungsvielfalt, sonst wird sie nie erfüllt                                                                                                                                                                                                                           |
| `dietCount`                 | nein    | `memory`, `lifetime`    | `memory` | Was `dietAtLeast` zählt: die gemerkten Mahlzeiten oder jede verschiedene Speise, die der Spieler je gegessen hat                                                                                                                                                                                                                                                                                                                                                      |
| `data`                      | nein    | Objekt oder Liste       | keine    | Prüfungen auf synchronisierte Daten, die der Spieler erfüllen muss, geschrieben wie das `data` eines Spawn-Gates. Jede Prüfung muss gelten. Eines von `data`, `worn` und `gate` zählt auch als Stand für eine Sperre ohne `advancement`                                                                                                                                                                                                                               |
| `worn`                      | nein    | Itemname                | keiner   | Ein Item, das der Spieler in einem Rüstungsslot tragen muss, oder, wenn Curios installiert ist, in einem Curios-Slot                                                                                                                                                                                                                                                                                                                                                  |
| `gate`                      | nein    | Gate-ID                 | keine    | Ein [Gate](06-the-world-1.md#portale-und-tore), das der Spieler freigeschaltet haben muss. Ein Gate, das niemand definiert, öffnet sich nie                                                                                                                                                                                                                                                                                                                           |
| `names`                     | nein    | Liste                   | keine    | Rezeptnamen, die zurückgehalten werden. Ein abschließendes `*` passt auf jeden Namen, der mit diesem Text beginnt, etwa `thermalfoundation:*`. Ein einzelnes `*` passt auf jedes Rezept                                                                                                                                                                                                                                                                               |
| `namespaces`                | nein    | Liste                   | keine    | Jedes Rezept dieser Namespaces                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `outputs`                   | nein    | Liste von Itemnamen     | keine    | Jedes Rezept, das eines dieser Items herstellt. Ein Name mit `#` am Anfang ist ein Item-Tag und passt auf jedes Rezept, dessen Ergebnis darin liegt                                                                                                                                                                                                                                                                                                                   |
| `inputs`                    | nein    | Liste von Item-Namen    | keiner   | Jedes Rezept mit einer Zutat, auf die eines dieser Items passt. Ein Name, der mit `#` beginnt, ist ein Item-Tag. `"@tab:building_blocks"` steht für jedes Item dieses Kreativtabs. `*` trifft jedes Rezept                                                                                                                                                                                                                                                            |
| `groups`                    | nein    | Liste von Text          | keine    | Jedes Rezept, dessen `group`-Zeichenkette einer dieser Werte ist                                                                                                                                                                                                                                                                                                                                                                                                      |
| `regex`                     | nein    | Liste von Text          | keine    | Ein Java-Regex, der auf einen beliebigen Teil des Rezeptnamens passt (gefunden, nicht vollständig passend; mit `^` und `$` verankern).                                                                                                                                                                                                                                                                                                                                |
| `types`                     | nein    | Liste                   | keiner   | Rezepttyp-IDs, etwa `minecraft:smelting`, mit abschließendem `*` für ein Präfix, wie bei [Rezept-Entfernungen](#rezept-entfernungen)                                                                                                                                                                                                                                                                                                                                  |
| `paths`                     | nein    | Liste von Pfaden        | keiner   | Für einen Rezepttyp, dessen Zutaten oder Ergebnisse unter ungewöhnlichen JSON-Schlüsseln stehen, wie bei [Rezept-Entfernungen](#rezept-entfernungen)                                                                                                                                                                                                                                                                                                                  |
| `match`                     | nein    | `any` oder `all`        | `any`    | `any`: ein Rezept ist gesperrt, wenn ein aufgelisteter Schlüssel trifft. `all`: nur wenn jeder aufgelistete Schlüssel trifft; innerhalb eines Schlüssels genügt irgendeiner seiner Werte. Jeder andere Wert protokolliert einen Fehler und wählt nichts aus                                                                                                                                                                                                           |
| `message`                   | nein    | Text oder `card:<id>`   | keine    | Wird über der Hotbar einem Spieler angezeigt, dessen Crafting diese Sperre blockiert. `card:<id>` zeigt stattdessen diese Karte. Höchstens einmal alle 2 Sekunden pro Spieler und Datei. Eine Sperre ohne diesen Schlüssel blockiert wie bisher stumm                                                                                                                                                                                                                 |
| `tooltip`                   | nein    | Text                    | keiner   | Eine Zeile, die dem Tooltip eines Items angefügt wird, das diese Datei über `outputs` auswählt, solange die Sperre für den Spieler gilt. Sperren, die über `names`, `namespaces`, `regex`, `types`, `inputs` oder `groups` auswählen, zeigen keinen Tooltip, da ein Tooltip das Item kennt, nicht das Rezept. Mit `match` auf `all` zeigt auch eine Sperre, die `outputs` mit einem anderen Schlüssel auflistet, keinen, obwohl das Herstellen weiterhin gesperrt ist |

Ein Spieler ohne den Fortschritt sieht bei einem passenden Rezept einen leeren Ergebnisplatz, an der Werkbank, im 2x2-Raster des Inventars und wenn das Rezeptbuch das Raster füllt; wer ihn hat, craftet wie gewohnt. Öfen, Ambosse und automatische Crafter werden nicht zurückgehalten. Mehrere Dateien addieren sich, und ein Rezept, das auf zwei Dateien passt, braucht beide Fortschritte. Eine Datei, die kein Rezept auswählt, wird übersprungen, und das Log sagt es.

## Herstellungsregeln

*herstellung, beute und handel*

`<namespace>/craft_rules/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Ändert, was die benannten Crafting-Rezepte herstellen, was sie im Raster zurücklassen und wer sie craften darf, jeweils pro Spieler.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": { "minecraft:stick": "minecraft:coal" },
  "deny": "Nur Schmiede können das herstellen",
  "scriptFile": "scripts/rune_craft.js"
}
```

Eine Regel kann ein Skript allein ausführen, und auch `when` kann eines enthalten. Hier bekommt das `when`-Skript ein Argument `rank`, und das Ergebnisskript bindet zuerst eine gemeinsame Datei ein:

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| Schlüssel         | Pflicht | Wert                                      | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------- | ------- | ----------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | nein    | Liste von Zeichenketten                   | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `recipes`         | ja      | Objekt                                    | keine    | Die Crafting-Rezepte, die die Regel abdeckt, mit denselben Schlüsseln und `match` wie bei [Rezept-Entfernungen](#rezept-entfernungen). Eine Datei, die kein Rezept auswählt, wird übersprungen, und das Log sagt es                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `when`            | nein    | Objekt                                    | keine    | Was der Crafter erfüllen muss, jeder aufgeführte Schlüssel: dieselben Spielerbedingungen wie bei [Rezeptsperren](#rezeptsperren) (`tag`, `objective` mit `scoreAtLeast`, `gate` und die übrigen), dazu `advancement` und `dimensions` (ein Name wie `minecraft:the_nether` oder eine Liste, von der einer genügt)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `includeScripted` | nein    | boolean                                   | `false`  | `true`: Diese Datei erreicht auch Rezepte, die Skripte spät hinzufügen. `false`: Sie lässt sie in Ruhe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `result`          | nein    | Objekt                                    | keine    | Änderungen am Ergebnis: `count` (1 oder mehr, nie über dem Stapellimit), `copy` (eine Liste aus `damage`, `enchantments`, `name`, `nbt`) mit `from` (die Zutat, aus der sie stammen: `armor`, `tool`, `weapon`, `book`, ein Item oder ein `#`-Item-Tag, wie bei `transfer` in [Rezepttausch](#rezepttausch)) und `set` (NBT in Textform, das in das Ergebnis gemischt wird)                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `remainders`      | nein    | Objekt                                    | keiner   | Was eine Zutat im Raster zurücklässt. Entweder ein Objekt, dessen Schlüssel je ein Itemname oder `#`-Item-Tag sind und dessen Werte das Item, das übrig bleibt, oder eine Liste von Einträgen mit `ingredient`, einem Item `returns` und optionalem `slot`, `mode`, `amount`, `damage` und `nbt`, wie es die Tabelle nach den Regeln beschreibt. `slot` ist der nullbasierte Rasterindex, Reihe für Reihe, also der eigene Platzindex des Herstellungsinventars: 0 bis 8 im Werktisch und 0 bis 3 im 2x2-Inventarraster, Platz 5 gibt es dort also nicht. Der Eintrag gilt dann nur für diesen Platz. Ohne `slot` gilt er für jeden Platz. Ein Platz außerhalb des Rasters, in dem gecraftet wird, schreibt eine Zeile ins Log, die die Regel und den Platz nennt, und dieser Eintrag wird ignoriert |
| `ingredients`     | nein    | Liste von Objekten                        | keine    | Was das Raster enthalten muss, damit das Rezept passt. Jeder Eintrag braucht mindestens einen passenden Stapel, und alle müssen gelten. Sonst passt das Rezept für niemanden, auch nicht für Automatisierung, und kein `deny`-Text erscheint. Die Schlüssel der Einträge stehen in der Tabelle nach den Regeln                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `hideInViewer`    | nein    | boolean                                   | `false`  | `true`: Die Rezepte, die diese Datei abdeckt, sind in JEI für einen Spieler ausgeblendet, dessen `when` nicht zutrifft, und kommen wieder, sobald es erfüllt ist. `false`: Sie bleiben gelistet. Ein `script` in `when` lässt sich vor einem Craften nicht beurteilen, also blendet es nichts aus                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `hide`            | nein    | boolean                                   | `false`  | `true`: dasselbe, und die Items, die diese Rezepte herstellen, sind ebenfalls ausgeblendet, in JEI und den Kreativtabs. `false`: Die Items bleiben gelistet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `tooltip`         | nein    | Text                                      | keiner   | Eine Zeile, die dem Tooltip eines Items angefügt wird, das diese Datei über `outputs` auswählt, solange der Spieler außerhalb von `dimensions` ist oder das Team oder einen Punktestand nicht erfüllt, den der Client kennt. Die anderen Schlüssel von `when` zeigen keine Zeile                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `deny`            | nein    | Text                                      | keine    | Wird über der Hotbar einem Spieler angezeigt, dessen `when` fehlschlägt, höchstens einmal alle 2 Sekunden pro Spieler und Datei. `card:<id>` zeigt stattdessen diese Karte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `script`          | nein    | Text                                      | keine    | Inline-Skripttext anstelle von `scriptFile`, nie beides. Er läuft und liefert sein Ergebnis wie bei `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `args`            | nein    | Objekt                                    | keine    | Die Werte, die das Skript als `args` liest. Ein Wert, der kein Objekt ist, wird ins Log geschrieben und ignoriert                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `include`         | nein    | `scripts/<name>.js` oder eine Liste davon | keine    | Skriptdateien, die zuerst laufen, im selben Gültigkeitsbereich wie das Skript                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `scriptFile`      | nein    | `scripts/<name>.js`                       | keine    | Ein Skript, das für einen Spieler läuft, der `when` erfüllt. Es sieht `rdpl`, `player`, `result` (eine Kopie des Ergebnisstapels) und `inputs` (die Stapel im Raster, ein Array aus Kopien). Gibt es einen Item-Stapel zurück, wird er das Ergebnis; gibt es `"cancel"` zurück, bleibt der Ergebnisplatz leer, und alles andere lässt das Ergebnis stehen und schreibt einen Fehler ins Log                                                                                                                                                                                                                                                                                                                                                                                                          |

Eine Regel darf ein Skript allein neben `recipes` halten, ohne anderen Schlüssel. Ein `when` nimmt dieselben Skriptschlüssel, und ein Skript einer Craft-Regel, das `"cancel"` zurückgibt, verweigert das Crafting. Der ganze Skriptvertrag steht unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition).

Ein Spieler, der `when` nicht erfüllt, sieht bei einem passenden Rezept einen leeren Ergebnisplatz, an der Werkbank, im 2x2-Raster des Inventars und dann, wenn das Rezeptbuch das Raster füllt, und `deny` wird angezeigt; wer die Bedingung erfüllt, craftet wie gewohnt. Ein normaler Klick und ein Shift-Klick geben dasselbe Ergebnis, und ein Vanilla-Client sieht es am Slot-Update. Ein Rezept, das keine Regel auswählt, bleibt unangetastet. `result` wirkt nur auf ein einfaches geformtes oder ungeformtes Handwerksrezept; bei jedem anderen Rezept protokolliert das Log es, und das Ergebnis bleibt unberührt, während `when`, `deny`, `remainders` und das Skript weiterhin gelten. Wählen mehrere Regeln ein Rezept aus, werden sie in Dateireihenfolge angewendet, und die erste, deren `when` fehlschlägt, beendet die Prüfung. Crafting über das eigene Raster eines anderen Mods, JEI und Automatisierung bekommen das geänderte Ergebnis und die Reste, aber kein `when`, `deny` oder Skript. Eine Werkbank eines Mods, die das Vanilla-Raster nicht aktualisiert, überspringt `when`, `deny` und das Skript ebenfalls, sodass sie das Rezept für jeden herstellen lässt. Die Regeln werden bei jedem Laden der Serverdaten gelesen, beim Start, bei `/reload` und bei `/rdplserver reload`, und `config` `recipes.swaps` auf `false` schaltet den Ordner ab. Das Log fasst es zusammen: `Gave N crafting recipe(s) a craft rule`.

Jeder Eintrag der `remainders`-Liste nimmt diese Schlüssel.

```json
{
  "remainders": [
    { "ingredient": "minecraft:iron_sword", "returns": "self", "mode": "damage", "damage": 2 },
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal", "mode": "fixed", "amount": 1 },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1, "nbt": "{Tag:1b}" }
  ]
}
```

| Schlüssel    | Pflicht          | Wert                                              | Standard | Was er macht                                                                                                                                                                                                                                                                                          |
| ------------ | ---------------- | ------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | ja               | Itemname oder `#`-Item-Tag                        | keiner   | Die Zutat, für die der Eintrag gilt                                                                                                                                                                                                                                                                   |
| `returns`    | im `fixed`-Modus | Itemname, `self` oder `none`                      | keine    | Was im Raster bleibt: ein Item, `self`, um die Zutat wiederzuverwenden, oder `none` für nichts                                                                                                                                                                                                        |
| `slot`       | nein             | int, 0 oder mehr                                  | keine    | Der Rasterslot, wie in der `remainders`-Zeile der Regeltabelle. Ohne ihn jeder Slot                                                                                                                                                                                                                   |
| `mode`       | nein             | `fixed`, `reuse`, `damage`, `none` oder `destroy` | `fixed`  | `fixed` lässt `returns` wie es ist. `reuse` lässt die Zutat zurück. `damage` lässt sie mit abgezogener Haltbarkeit `damage` zurück, und das Item bricht nach seiner letzten Nutzung. `none` und `destroy` lassen nichts übrig. Ein unbekannter Modus meldet einen Fehler im Log und zählt als `fixed` |
| `amount`     | nein             | int, 1 oder mehr                                  | `1`      | Wie viele übrig bleiben                                                                                                                                                                                                                                                                               |
| `damage`     | nein             | int, 0 oder mehr                                  | `1`      | Wie viel Haltbarkeit jeder Craft kostet, für den `damage`-Modus                                                                                                                                                                                                                                       |
| `nbt`        | nein             | SNBT-Text                                         | keine    | Wird mit dem Übrigen zusammengeführt                                                                                                                                                                                                                                                                  |

Jeder `ingredients`-Eintrag nimmt diese Schlüssel.

```json
{
  "ingredients": [
    { "ingredient": "mypack:rune_blade", "slot": 4, "damaged": false, "tag": "{RuneMark:1b}", "count": 1 },
    { "ingredient": "minecraft:water_bucket", "slot": 1, "contains": "water" },
    { "ingredient": "minecraft:coal", "count": 2, "consume": 2 }
  ]
}
```

| Schlüssel    | Pflicht | Wert                            | Standard | Was er macht                                                                                   |
| ------------ | ------- | ------------------------------- | -------- | ---------------------------------------------------------------------------------------------- |
| `ingredient` | ja      | Itemname, `#`-Item-Tag oder `*` | keiner   | Das Item, das der Rasterplatz halten muss, `*` für jedes Item                                  |
| `slot`       | nein    | int, 0 oder mehr                | keine    | Der Rasterslot, wie bei `remainders`                                                           |
| `damaged`    | nein    | boolean                         | `false`  | `true`: Nur ein beschädigtes Item zählt                                                        |
| `tag`        | nein    | SNBT-Text                       | keine    | NBT, das das Item haben muss                                                                   |
| `contains`   | nein    | Flüssigkeitsname                | keine    | Eine Flüssigkeit, die das Item enthalten muss                                                  |
| `count`      | nein    | int, 0 oder mehr                | `0`      | Die kleinste Stapelgröße, die zählt                                                            |
| `consume`    | nein    | int, 1 oder mehr                | `1`      | Wie viele durch den Craft verbraucht werden                                                    |
| `nbtMatch`   | nein    | `subset` oder `exact`           | `subset` | Wie `tag` mit dem NBT des Items verglichen wird, als Teilmenge oder als genaue Übereinstimmung |

## Generatoren

*herstellung, beute und handel*

`<namespace>/for_each/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Ein Generator schreibt Pack-Dateien aus einer Vorlage, einmal für jedes Item, jeden Block, jede Entität, jeden Wert oder jedes Rezept, auf das er passt, sodass eine Familie von Barren eine Datei statt einem Dutzend braucht. Das erste Beispiel macht für zwei Barren ein Staub-Item, sein Rezept und sein Modell. Das zweite macht aus jedem Rezept, das die Auswahl findet, ein Rezept.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "data/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": {} }
    },
    "data/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}" }, { "item": "minecraft:redstone" }],
      "result": { "item": "mypack:{ingot.path}_dust" }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "minecraft:item/generated",
      "textures": { "layer0": "{ingot.namespace}:item/{ingot.path}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_iron_block"] }, "as": "r" },
  "files": {
    "data/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}" },
        { "item": "{r.result.id}" }
      ],
      "result": { "item": "minecraft:diamond" }
    }
  }
}
```

Ein Generator kann seine Dateien mit einem Skript statt mit einer Vorlage bauen. Das Skript läuft einmal pro Treffer und liest ihn als `match`, mit den Schlüsseln, die die Platzhalter verwenden, sodass `{ingot.name}` gleich `match.name` ist. Es liefert die Pfade und ihr JSON, und `args` und `include` wirken wie bei jeder Definition. Ein Generator, der nur ein Skript hat, ohne `#`-Auswahl und ohne `recipes`, schreibt nur Asset-Ordner, und `files` darf weggelassen werden:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Schlüssel                                | Pflicht                | Wert                                      | Standard | Was er macht                                                                                                                                                                                                                                                                                                   |
| ---------------------------------------- | ---------------------- | ----------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | nein                   | Liste von Zeichenketten                   | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                          |
| `for_each`                               | ja                     | Objekt                                    | keine    | Was durchlaufen wird, mit genau einem von `items`, `blocks`, `entities`, `values` oder `recipes`, und `as`, dem Präfix der Platzhalter                                                                                                                                                                         |
| `for_each.items`, `.blocks`, `.entities` | nein                   | Liste von Text                            | keine    | Die IDs, die durchlaufen werden. Jeder Eintrag ist eine ID, ein regulärer Ausdruck, `namespace:*` oder, nur bei `items`, `#namespace:tag` für einen Item-Tag. Ein `#`-Eintrag unter `blocks` oder `entities` schreibt einen Fehler ins Log und wird übersprungen                                               |
| `for_each.values`                        | nein                   | Liste von Objekten                        | keine    | Ein Treffer pro Objekt. `{as.<key>}` liest diesen Schlüssel des Objekts, mit Punkten für verschachtelte Schlüssel                                                                                                                                                                                              |
| `for_each.recipes`                       | nein                   | Rezeptauswahl                             | keine    | Wählt Rezepte mit denselben Schlüsseln wie [Rezept-Entfernungen](#rezept-entfernungen) und [Rezeptsperren](#rezeptsperren). Die Auswahl trifft nie ein Rezept, das ein Generator erzeugt hat                                                                                                                   |
| `for_each.as`                            | ja                     | Text                                      | keine    | Das Präfix der Platzhalter, `ingot` in `{ingot.id}`                                                                                                                                                                                                                                                            |
| `files`                                  | nein, mit einem Skript | Objekt                                    | keine    | Jeder Schlüssel ist ein voller Pack-Pfad, und jeder Wert ist die JSON-Vorlage, die dort geschrieben wird. Ein Schlüssel mit `data/` am Anfang steht für Serverdaten, `data/<namespace>/<folder>/<name>.json`; ein Schlüssel mit `assets/` am Anfang für Clientdaten, `assets/<namespace>/<folder>/<name>.json` |
| `script`                                 | nein                   | Text                                      | keine    | Inline-Skripttext anstelle von `scriptFile`, nie beides. Er liefert ein Objekt aus Ausgabepfad zu JSON, wie im Beispiel oben                                                                                                                                                                                   |
| `args`                                   | nein                   | Objekt                                    | keine    | Die Werte, die das Skript als `args` liest. Ein Wert, der kein Objekt ist, wird ins Log geschrieben und ignoriert                                                                                                                                                                                              |
| `include`                                | nein                   | `scripts/<name>.js` oder eine Liste davon | keine    | Skriptdateien, die zuerst laufen, im selben Gültigkeitsbereich wie das Skript                                                                                                                                                                                                                                  |
| `scriptFile`                             | nein                   | Pfad                                      | keine    | Eine Skriptdatei, die wie `script` läuft, an seiner Stelle, nie beides. Sie liefert ein Objekt aus Ausgabepfad zu JSON, wie im Beispiel oben                                                                                                                                                                   |

Platzhalter werden in jedem Textwert und jedem Objektschlüssel gefüllt, sodass sie in Dateipfaden und in Namen innerhalb einer Vorlage funktionieren.

| Platzhalter                                                    | Verfügbar für            | Was er enthält                                                                                                            |
| -------------------------------------------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | Items, Blöcke, Entitäten | Die volle ID, `minecraft:iron_ingot`                                                                                      |
| `{as.namespace}`, `{as.path}`                                  | Items, Blöcke, Entitäten | Die beiden Hälften der ID                                                                                                 |
| `{as.name}`                                                    | Items, Blöcke, Entitäten | Der Namensteil der ID                                                                                                     |
| `{as.<key>}`                                                   | Werte                    | Dieser Schlüssel des Objekts, mit Punkten für verschachtelte Schlüssel                                                    |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | Rezepte                  | Der Name des Rezepts, seine ID, die beiden Hälften der ID und seine Gruppe. Hier steht `r` für dein `as`                  |
| `{r.result.id}`, `{r.result.count}`                            | Rezepte                  | Das Ergebnis des Rezepts                                                                                                  |
| `{r.ingredient}`, `{r.ingredients.N}`                          | Rezepte                  | Die erste Zutat und Zutat Nummer `N`. Eine Zutat schreibt sich `namespace:item`, oder `#namespace:tag` für eine Tag-Zutat |

Ein unbekannter Platzhalter überspringt diesen Treffer mit einem Logeintrag, der ihn nennt; die übrigen Treffer werden trotzdem geschrieben. Ein Rezept, dessen Zutat eine Menge unverbundener Items ist, lässt dieses Feld aus, sodass eine Vorlage, die es benutzt, dieses Rezept überspringt.

Generatoren laufen in vier Durchgängen, in dieser Reihenfolge:

| Durchgang | Wann er läuft                                                           | Was er ausführt                                                                                                                                                            |
| --------- | ----------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| registry  | Wenn der Mod konstruiert wird                                           | Generatoren, die über ID, regulären Ausdruck oder `values` passen. Dies ist der einzige Durchgang, der Definitionen in `items/`, `blocks/` oder `entities/` schreiben darf |
| tags      | Bei jedem Daten-Reload, wenn die Rezepte laden, vor dem Rezeptdurchgang | Generatoren mit einer `#`-Auswahl. Sie sehen die Item-Tags dieses Reloads, einschließlich der Dateien `tags/` des Packs                                                    |
| recipes   | Bei jedem Daten-Reload, wenn die Rezepte laden, nach dem Tags-Durchgang | Generatoren mit `for_each.recipes`                                                                                                                                         |
| assets    | Wenn Ressourcen laden, nur auf dem Client                               | Generatoren, deren Dateien alle Modelle, Texturen, Blockstates, Lang- oder Sounddateien sind. Sie laufen bei jedem Client-Reload erneut                                    |

Ein Tags- oder Rezept-Generator, der Dateien in `items/`, `blocks/` oder `entities/` schreibt, wird ganz abgelehnt: Das Log nennt die Datei und sagt, dass Item-Definitionen nur vor Registry-Events existieren. Ein Registry-Generator ist der einzige, der ein neues Item, einen neuen Block oder eine neue Entität erzeugen kann. Auf 1.20.1 sieht ein regulärer Ausdruck oder `namespace:*` in einem Registry-Generator nur Vanilla-IDs, weil der Registry-Durchgang läuft, wenn der Mod konstruiert wird, bevor andere Mods ihre registrieren; nenne IDs anderer Mods daher in einer Liste. Ein reiner Asset-Generator sieht die IDs jedes Mods.

Jeder Rezepttyp ist auf dieser Version JSON, daher kann ein Generator ein Rezept jedes Typs schreiben, den das Spiel kennt, auch den eines anderen Mods. Ein Typ, den nichts registriert hat, scheitert, wenn das Spiel das Rezept lädt, und das Spiel protokolliert es wie jedes andere Rezept, das sich nicht parsen lässt.

Die Rezepte der Tags- und Rezept-Durchgänge entstehen im selben Daten-Reload, der sie braucht, daher sehen Entfernungen, Tausch und Sperren sie als gewöhnliche Pack-Rezepte. Die anderen Dateien, die diese beiden Durchgänge schreiben, etwa ein Modell oder eine Beutetabelle, wirken erst beim nächsten Reload. Erzeugte Dateien wirken wie gewöhnliche Pack-Dateien für Entfernungen, Tausch, Sperren und alles Übrige. Eine Datei, die das Pack unter demselben Pfad von Hand mitliefert, gewinnt, und das Log sagt es. `/rdplserver dump generated` schreibt jede erzeugte Datei nach `rdpl_generated/` im Serverordner, der schnellste Weg, eine Vorlage zu prüfen.

Ein Skriptpfad, den der Durchlauf nicht schreiben kann, weil er nicht unter `data/<namespace>/<folder>/<name>.json` oder `assets/<namespace>/<folder>/<name>.json` liegt oder sein Ordner in diesem Durchlauf nicht gelesen wird, wird protokolliert, und nur dieser Pfad wird übersprungen; die anderen Pfade werden trotzdem geschrieben.

`/rdplserver reload` führt die Generatoren erneut aus, gleich nach dem Pack-Scan, und ebenso `/reload`; ein Client-Reload führt den Assets-Durchgang erneut aus. Eine Änderung der Ausgabe in `items/`, `blocks/` oder `entities/` braucht einen Neustart, und die Logzeile `Generators reload: <n> file(s) differ from startup, restart needed` sagt, wie viele Dateien sich unterscheiden; wenn keine davon sich geändert hat, lautet die Zeile `Generators reload: <n> file(s) differ from startup`. Zwei weitere Zeilen in `logs/rdpl.log` zeigen, was lief: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` und `Generators <file id>: for_each.recipes matched <n>`.

## Tooltips

*items, blöcke und verzauberungen*

`<namespace>/tooltips/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Jede Zeile ist ein Sprachschlüssel, wenn die geladenen Sprachdateien ihn enthalten, sonst Klartext. Item-Zeilen kommen zuletzt und in Grau; die Zeilen einer Verzauberung stehen direkt unter ihrem Namen, auf einem verzauberten Buch wie auf einem verzauberten Item. `content.tooltips` in der Konfiguration schaltet den Ordner ab.

```json
{
  "items": [
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" },
    { "item": "mypack:ruby", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } }
  ],
  "enchantments": [
    { "enchantment": "minecraft:sharpness", "lines": ["Extra damage to every mob."] }
  ]
}
```

| Schlüssel      | Pflicht | Wert               | Standard | Was er macht                                          |
| -------------- | ------- | ------------------ | -------- | ----------------------------------------------------- |
| `items`        | nein    | Liste von Objekten | keiner   | Zeilen, die Items und Blöcken hinzugefügt werden      |
| `enchantments` | nein    | Liste von Objekten | keiner   | Zeilen, die unter dem Namen einer Verzauberung stehen |

Ein Eintrag in `items` oder `enchantments` nimmt diese Schlüssel.

| Schlüssel     | Pflicht                     | Wert              | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------- | --------------------------- | ----------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | ja, außer `food` ist `true` | Itemname          | keiner   | Das Item oder das Item eines Blocks. `#name` trifft jedes Item dieses Item-Tags, `*` jedes Item. Nur ein Eintrag in `items` nimmt es, und ein genauerer Eintrag verdeckt nie einen allgemeinen: Jeder passende Eintrag fügt seine Zeilen hinzu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `food`        | nein                        | Wahrheitswert     | `false`  | Nur ein `items`-Eintrag. `true`: Der Eintrag trifft nur Lebensmittel, und `item` darf dann weggelassen werden, um jedes Lebensmittel zu treffen. `false`: `item` allein wählt die Items                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `potion`      | nein                        | Trankart-Name     | keiner   | Nur ein `items`-Eintrag: Die Zeilen zeigen sich nur an einem Stapel dieser Trankart, etwa `minecraft:strong_healing` oder `minecraft:water`, sodass ein Trank, ein Spritz- oder ein Verweiltrank je Art eigene Zeilen tragen kann. Fehlt er, trifft der Eintrag, was sein `item` trifft. Ein Name, der keine Trankart ist, überspringt den Eintrag und wird geloggt                                                                                                                                                                                                                                                                                                                                                                  |
| `enchantment` | ja                          | Verzauberungsname | keiner   | Die Verzauberung, die die Zeilen bekommt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `lines`       | ja                          | Liste von Texten  | keiner   | Sprachschlüssel oder Klartext, in dieser Reihenfolge. Ein `items`-Eintrag mit `clear` oder `regex` darf es weglassen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `shift`       | nein                        | Wahrheitswert     | `false`  | `true`: Die Zeilen zeigen sich nur, solange der Spieler Umschalt hält, damit ein Item einen kurzen Hinweis tragen kann und der Rest auf Abruf. `false`: Sie zeigen sich immer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `position`    | nein                        | int, 0 oder mehr  | keiner   | Wo die Zeilen stehen. `0` setzt sie direkt unter den Namen des Items, bei einem Verzauberungseintrag direkt unter den Namen der Verzauberung; `1` setzt sie eine Zeile weiter unten. Eine Zahl hinter dem Ende des Tooltips hängt sie am Ende an. Ohne Angabe kommen Item-Zeilen zuletzt und Verzauberungszeilen direkt nach dem Namen. Eine negative Zahl wird geloggt und der Eintrag übersprungen                                                                                                                                                                                                                                                                                                                                 |
| `replace`     | nein                        | Wahrheitswert     | `false`  | `true`: Die erste Zeile des Eintrags nimmt den Platz der Zeile ein, die schon bei `position` steht, und weitere Zeilen werden danach angehängt. `false`: Die Zeilen werden ohne etwas zu entfernen hinzugefügt. Braucht `position`: Ohne es sagt das Log es, und die Zeilen werden am Ende angehängt. Nichts wird ersetzt, wenn `position` hinter dem Ende des Tooltips liegt                                                                                                                                                                                                                                                                                                                                                        |
| `when`        | nein                        | Objekt            | keiner   | Zeigt die Zeilen nur, solange die Prüfungen gelten. `tag` und `noTag`: Stage-Tags, wie unter [Rezeptsperren](#rezeptsperren). `data`: eine Prüfung oder eine Liste, wie unter [Synchronisierte Daten](05-creatures-and-hazards.md#synchronisierte-daten). `worn`: ein Itemname, den der betrachtende Spieler in einem Rüstungsslot trägt oder, mit Curios, in einem Curios-Slot. `holds`: ein Item in einer der beiden Hände, ein Itemname allein oder mit `{...}`-NBT-Text. `advancement`: eine Fortschritts-ID, die der Spieler abgeschlossen hat. Außerdem `biomes`, `dimension`, die Uhr-Schlüssel, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` und `dietAtLeast`. Jeder angegebene Schlüssel muss gelten |
| `clear`       | nein                        | Wahrheitswert     | `false`  | Nur bei einem `items`-Eintrag. `true`: Jede Zeile des Tooltips außer dem Namen des Items wird zuerst entfernt, danach werden die Zeilen des Eintrags wie üblich hinzugefügt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `regex`       | nein                        | Text              | keiner   | Nur bei einem `items`-Eintrag. Ein regulärer Ausdruck (Java-Syntax). Jede Zeile, in der er einen Treffer findet, wird entfernt, nie der Name des Items. Mit `replace` auf `true` nimmt der Eintrag stattdessen den Platz der ersten passenden Zeile ein, und wenn keine Zeile passt, wird nichts hinzugefügt. Bei `regex` braucht es kein `position`. Ein ungültiges Muster wird mit Datei, Item und Muster geloggt, und der Schlüssel wird ignoriert                                                                                                                                                                                                                                                                                |

**Bedingungen, die der Client nicht prüfen kann.** Ein `when`, das `structures`, `caveRegions`, `gate`, `portway`, `network`, `via` oder `objective` mit `scoreAtLeast`, `luckAtLeast` oder `luckAtMost` enthält, ist auf dem Client nicht prüfbar, daher wird dieser Eintrag mit einem Fehler übersprungen.

**Leeren und Treffen.** `lines` darf bei einem `items`-Eintrag mit `clear` oder `regex` fehlen. Vorhandene Zeilen werden ohne ihre Formatcodes abgeglichen, `regex` sieht also `Attack Damage` und nie `+7 Attack Damage` mit Farbcodes, und das Muster darf an jeder Stelle einer Zeile treffen. Die Liste enthält jede Zeile, auch Attribut- und Verzauberungszeilen. Ein Eintrag mit `clear` oder `regex` läuft nach jedem anderen Handler auf dem Client, der mit normaler oder höherer Priorität gelaufen ist, entfernt also auch Zeilen, die andere Mods so hinzufügen, und die eigenen Zeilen des Packs: Gewichts-, Ernährungs-, Sperr-, Affix- und Fassungszeilen sowie die Zeilen anderer Einträge für dasselbe Item. Die eigenen Zeilen des Eintrags werden nach dem Entfernen hinzugefügt. Andere Einträge behalten ihren Platz wie bisher. Ein Mod, der seine Zeilen mit der niedrigsten Priorität hinzufügt, kann danach laufen, und seine Zeilen bleiben stehen. `clear` und `regex` wirken nur auf einem Client, der das Pack hat, und nicht bei eingeschaltetem `vanillaClients`.

Eine Zeile kann einen synchronisierten Wert mit `{data:name|fallback}` zeigen. Der Client liest die synchronisierten Werte, die der Server ihm geschickt hat, daher zeigt ein Client ohne den Mod oder ein Server mit `vanillaClients` an nie einen Eintrag mit `when`, und in einer Zeile zeigt er den Fallback.

**Werte aus dem Item.** Eine Zeile kann einen Wert zeigen, der im angesehenen Item gespeichert ist. `{nbt:path}` wird durch den Wert ersetzt, der an diesem Pfad in den eigenen NBT-Daten des Items steht, und `{item:path}` tut dasselbe. Der Pfad wird als durch Punkte getrennte Namen geschrieben, und ein Teil, der eine ganze Zahl ist, wählt diese Stelle einer Liste, gezählt ab 0. Das funktioniert in Sprachschlüsseln und im Klartext gleichermaßen.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Eine Zahl zeigt sich als ganze Zahl, wenn sie keinen Bruch hat, und ein Textwert zeigt sich ohne seine Farbcodes. Etwas, das nicht da ist, eine Stelle hinter dem Ende einer Liste, oder ein Teil, der mehr Werte statt einer Zahl oder eines Textes enthält, zeigt nichts. Ein `{nbt:}` ohne Pfad und ein öffnendes `{nbt:`, das nie mit `}` geschlossen wird, bleiben wie geschrieben in der Zeile, und das leere wird geloggt.

## Bedingte Sprachdateien

*Sprachdateien, die von einer Bedingung abhängen*

`<namespace>/langgates/<name>/*.json`

Ein Bedingungsordner enthält Spracheinträge, die ein Pack nur lädt, solange seine Bedingungen gelten, etwa weil eine Pack-Option eingeschaltet ist. Den Ordnernamen wählst du selbst. `gate.json` nennt die Bedingungen, und jede `<code>.json` daneben, benannt wie eine Datei in `lang/`, zum Beispiel `en_us.json`, enthält nur die Einträge, die der Bedingungsordner ändert.

`assets/mypack/langgates/stupid_names/gate.json` schaltet den Bedingungsordner über eine Pack-Option ein.

```json
{
  "requires": ["config:stupidNames"]
}
```

`assets/mypack/langgates/stupid_names/en_us.json` enthält die Einträge, die er ändert.

```json
{
  "block.mypack.block_a": "Stupid Block!"
}
```

| Schlüssel  | Pflicht | Wert             | Standard   | Was er macht                                                                                                                                             |
| ---------- | ------- | ---------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | nein    | Liste von Texten | gilt immer | Was das `requires` jeder Definition annimmt: Mod-IDs, Pack-Namespaces, `config:`-Optionen und `file:`-Pfade. Der Ordner gilt nur, solange alle zutreffen |

Die Einträge eines Bedingungsordners ersetzen denselben Schlüssel in der Sprachdatei und fügen die Schlüssel hinzu, die ihr fehlen, auch einen, den keine Sprachdatei hat. Gilt kein Bedingungsordner, wird die Sprachdatei unverändert verwendet.

Bedingungsordner werden bei jedem Laden der Sprache gelesen, daher übernimmt F3+T eine Änderung an den Dateien. Wer in den Pack-Optionen eine `config:`-Option umlegt, die ein Bedingungsordner nutzt, lädt mit Fertig die Sprachen neu, ohne Neustart.

Mehrere Bedingungsordner addieren sich. Sie greifen in Pack-Reihenfolge, der niedrigste zuerst, und innerhalb eines Packs nach Ordnername ohne Beachtung der Groß- und Kleinschreibung; wer einen Schlüssel zuletzt setzt, gewinnt. Alle `requires` eines Bedingungsordners müssen zutreffen, zwei Ordner mit verschiedenen Bedingungen wirken also als Entweder-oder. Ein Bedingungsordner wirkt über der Sprachdatei, egal welches Pack beides enthält, aber eine `lang/`-Datei in einem Pack der überschreibenden Ebene ([Ressourcenpakete: wer gewinnt](01-getting-started.md#ressourcenpakete-wer-gewinnt)) schlägt weiterhin einen Bedingungsordner in einem Pack, das nicht dazugehört.

Ein Bedingungsordner für Schlüssel von Vanilla oder einer anderen Mod liegt unter deren Namespace, `assets/minecraft/langgates/<name>/`, und liegt über dem eigenen Jar der Mod. Soll er nur gelten, wenn eine Mod installiert ist, nimm einen `file:`-Eintrag oder einen Pack-Namespace: Eine Mod-ID in `requires`, die nicht installiert ist, hält das Spiel an und listet die Mods, die die Packs brauchen. Ein für 1.12.2 geschriebenes Pack legt `<code>.lang`-Dateien in dieselben Ordner ([Packs für 1.12.2](02-how-packs-work.md#packs-für-1122)).

## Tränke, Trankarten und Brauen

*herstellung, beute und handel*

`<namespace>/potions/*.json`

Der Pfad der Datei ist der Registry-Name des Effekts, `mypack/potions/ruby_sight.json` registriert also `mypack:ruby_sight`, den ein Tranktyp dann nennt.

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "iconTexture": "mypack:textures/effect/ruby_sight.png",
  "attributes": [
    { "attribute": "minecraft:generic.movement_speed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

`<namespace>/potions/*.json`

```json
{
  "color": "C0304A",
  "icon": { "x": 2, "y": 1 }
}
```

| Schlüssel       | Pflicht | Wert                  | Standard                                             | Was er macht                                                                                                                       |
| --------------- | ------- | --------------------- | ---------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `name`          | nein    | Übersetzungsschlüssel | `effect.<namespace>.<name>`                          | Was der Spieler sieht                                                                                                              |
| `color`         | nein    | Hex-Farbe             | `FFFFFF`                                             | Farbe der Partikel                                                                                                                 |
| `badEffect`     | nein    | boolean               | `false`                                              | `true`: Gilt als schädlich, ein fermentiertes Spinnenauge kehrt ihn also um. `false`: Gilt nicht als schädlich                     |
| `beneficial`    | nein    | boolean               | `false`                                              | `true`: Wird als guter Effekt angezeigt. `false`: Wird nicht als guter Effekt angezeigt                                            |
| `instant`       | nein    | boolean               | `false`                                              | `true`: Wirkt einmalig statt über die Zeit. `false`: Wirkt über die Zeit                                                           |
| `effectiveness` | nein    | float                 | `0.5`                                                | Wird angenommen, damit eine Datei aus 1.12.2 lädt, und bewirkt auf keiner Linie etwas: Vanilla 1.12.2 liest es ebenfalls nie       |
| `attributes`    | nein    | Liste von Objekten    | keine                                                | `attribute` (die Id des Spiels, etwa `minecraft:generic.movement_speed`), `uuid`, `amount` (`0.0`), `operation` (`0`)              |
| `icon`          | nein    | Objekt                | keins                                                | `x` und `y`, Spalte und Zeile des Symbols auf dem Statusblatt von 1.12.2, je `0`, wenn weggelassen. Nur ohne `iconTexture` gelesen |
| `iconTexture`   | nein    | Texturpfad            | das RDPL-Symbol, oder keins, wenn `icon` gesetzt ist | Ein Bild, das ein Pack mitbringt, etwa `mypack:textures/effect/rage.png`, ganz als Symbol gezeichnet                               |
| `noAI`          | nein    | Boolean               | `false`                                              | `true`: Ein Mob mit dem Effekt hat seine KI aus, bis der Effekt endet                                                              |

Das Symbol des Effekts ist die Textur `assets/<namespace>/textures/mob_effect/<name>.png`, 18 mal 18 wie die des Spiels, und ein Pack, das sie dort mitbringt, hat immer Vorrang. Sonst nennt `iconTexture` ein Bild, das ein Pack mitbringt, und es wird ganz dorthin kopiert; `icon` allein wählt das Symbol eines Vanilla-Effekts nach seinem Platz auf dem Statusblatt von 1.12.2, `x` nach rechts und `y` nach unten ab 0, etwa `{ "x": 2, "y": 1 }` für Sprungkraft; ein Effekt, der keins von beiden nennt, zeigt das RDPL-Symbol.

### Trankverhalten

*tränke*

| Einstellung                       | Typ               | Standard | Was sie macht                                                                                                                                                     |
| --------------------------------- | ----------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breakSpeed`                      | float, 0 bis 16   | `1.0`    | Multiplikator der Abbaugeschwindigkeit pro Stufe; `0` stoppt das Abbauen                                                                                          |
| `jump`                            | float, 0 bis 16   | `1.0`    | Sprungstärke-Multiplikator pro Stufe; `0` stoppt das Springen                                                                                                     |
| `blocksSprint`                    | boolean           | `false`  | `true`: Ein Spieler mit dem Effekt kann nicht sprinten                                                                                                            |
| `noAI`                            | Boolean           | `false`  | `true`: Ein Mob mit dem Effekt steht still, mit ausgeschalteter KI                                                                                                |
| `tickDamage`                      | Objekt            | keiner   | Verletzt das Lebewesen in festem Takt, solange der Effekt wirkt, mit `amount` (`1.0`), `every` (`20` Ticks) und `damageType` (`magic`) sowie den Schlüsseln unten |
| `tickDamage.perAmplifier`         | float, 0 bis 1000 | `0.0`    | Schaden, der für jede Stufe über I addiert wird                                                                                                                   |
| `tickDamage.halvesPerAmplifier`   | boolean           | `false`  | `true`: Jede Stufe über I halbiert `every`; bei 0 trifft es jeden Tick                                                                                            |
| `tickDamage.fireImmuneMultiplier` | float, 0 bis 100  | `1.0`    | Schadensmultiplikator bei Lebewesen, denen Feuer nichts anhaben kann                                                                                              |
| `tickDamage.ignoresHurtTime`      | boolean           | `false`  | `true`: Jeder Treffer landet voll, auch direkt nach einem anderen                                                                                                 |

### Trankarten

*tränke, trankarten und brauen*

`<namespace>/potion_types/*.json`

Der Pfad der Datei ist der Registry-Name des Tranktyps, den ein `potion_bottle`-Item dann in `potionTypes` nennt.

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| Schlüssel  | Pflicht | Wert               | Standard           | Was er macht                                                                                                                                                                                                                                                                                                                              |
| ---------- | ------- | ------------------ | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `baseName` | nein    | Text               | Namespace und Name | Benennt den Trank: der Sprachschlüssel `item.minecraft.potion.effect.<baseName>`, für die anderen Formen mit `splash_potion`, `lingering_potion` oder `tipped_arrow` statt `potion`. Eine `potion_bottle`, die ihn enthält, zeigt denselben Namen, und die Schlüssel `potion.effect.<baseName>` eines Packs für 1.12.2 werden umgewandelt |
| `effects`  | ja      | Liste von Objekten |                    | Siehe unten                                                                                                                                                                                                                                                                                                                               |

Jeder Effekt nimmt `potion` (Pflicht), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) und `showParticles` (`true`).

### Brauen

*tränke, trankarten und brauen*

`<namespace>/brewing/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" }
  ]
}
```

Jeder Eintrag ist entweder `input`, `ingredient` und `output`, was ein Item zu einem anderen braut, oder `from`, `ingredient` und `to`, was einen Tranktyp in einen anderen verwandelt. `ingredient` ist in beiden Fällen Pflicht, und ein Eintrag nimmt auch `requires`, sodass ein einzelnes Rezept übersprungen werden kann, ohne dass es die Datei wird. `remove` (Standard `false`) nimmt das beschriebene Rezept weg, statt es hinzuzufügen, auch die eigenen Rezepte des Spiels.

## Verzauberungen

*herstellung, beute und handel*

`<namespace>/enchantments/*.json`

Der Pfad der Datei ist der Registrierungsname der Verzauberung, also registriert `mypack/enchantments/venom_edge.json` den Namen `mypack:venom_edge`. Sie sitzt auf den Gegenständen ihrer `category` und auf jedem Gegenstand, der in `items` steht; der Zaubertisch bietet sie an, Beute trägt sie und Dorfbewohner handeln damit wie mit jeder anderen. Mit einer [seelengebundenen](#seelengebundene-gegenstände)-Datei kann eine Verzauberung außerdem zu einer Markierung werden, siehe [Seelengebundene Gegenstände](#seelengebundene-gegenstände).

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 } }
  ],
  "requires": ["mypack"]
}
```

| Schlüssel      | Pflicht | Wert                                                                                                                                | Standard                                          | Was er macht                                                                                                                                                            |
| -------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | nein    | Übersetzungsschlüssel                                                                                                               | `enchantment.<namespace>.<name>`                  | Was der Spieler sieht                                                                                                                                                   |
| `maxLevel`     | nein    | ganze Zahl von 1 bis 255                                                                                                            | `1`                                               | Die höchste Stufe. Ein Wert außerhalb des Bereichs wird begrenzt, mit einer Fehlerzeile                                                                                 |
| `rarity`       | nein    | `common`, `uncommon`, `rare`, `very_rare`                                                                                           | `common`                                          | Wie oft Zaubertisch und Beute sie wählen: Gewicht 10, 5, 2 oder 1                                                                                                       |
| `slots`        | nein    | Liste aus `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`                                                                    | `["mainhand"]`                                    | Wo der Gegenstand gehalten oder getragen werden muss, damit die Verzauberung zählt                                                                                      |
| `category`     | nein    | `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | keine                                             | Die Gegenstandsarten, die sie aufnehmen. `weapon` sind Schwerter, `digger` sind Äxte, Spitzhacken und Schaufeln                                                         |
| `items`        | nein    | Liste von Gegenstands-IDs                                                                                                           | keine                                             | Weitere Gegenstände, die sie aufnehmen, oder die einzigen, wenn es keine `category` gibt                                                                                |
| `treasure`     | nein    | boolean                                                                                                                             | `false`                                           | `true`: Nur als Beute oder im Handel zu finden, der Zaubertisch bietet sie nie an. `false`: Der Zaubertisch kann sie anbieten                                           |
| `minCost`      | nein    | Objekt mit `base` und `perLevel`                                                                                                    | `11` und `10`                                     | Die Verzauberungskraft, die die Stufe braucht                                                                                                                           |
| `maxCost`      | nein    | Objekt mit `base` und `perLevel`                                                                                                    | `base` von `minCost` plus 5 und dessen `perLevel` | Die höchste Verzauberungskraft, bei der die Stufe noch erscheint                                                                                                        |
| `incompatible` | nein    | Liste von Verzauberungs-IDs                                                                                                         | keiner                                            | Verzauberungen, die sich mit dieser nicht auf einem Gegenstand vertragen, am Verzauberungstisch, am Amboss und bei `/enchant`. Es genügt, sie auf einer Seite zu nennen |
| `effects`      | nein    | Liste von Objekten                                                                                                                  | keine                                             | Was die Verzauberung tut, siehe unten                                                                                                                                   |
| `requires`     | nein    | Liste von Mod-IDs                                                                                                                   | keine                                             | Überspringt die Datei, wenn einer dieser Mods fehlt                                                                                                                     |

Eine Datei ohne `category` und ohne `items` wird mit einer Fehlerzeile im Log übersprungen, ebenso eine ohne brauchbaren Slot. Eine ID in `items`, die kein installierter Mod liefert, schadet nicht. Die Kosten folgen `base + perLevel * (level - 1)`.

Jeder Eintrag in `effects` hat einen `type`:

| Typ            | Schlüssel                               | Was er macht                                                                                                                                                                                                                                                     |
| -------------- | --------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`   | `from`, `amount`                        | Zählt als Schutzpunkte auf getragener Rüstung, so wie die Schutzverzauberungen von Vanilla. `from` listet `all`, `fire`, `fall`, `explosion` und `projectile` auf (ohne Angabe gilt `all`, das Schaden ausnimmt, der Schutz ignoriert)                           |
| `damage`       | `mob`, `amount`                         | Zusätzlicher Schaden mit der Waffe, gegen Mobs vom Typ `any` (Standard), `undead`, `arthropod` oder `illager`                                                                                                                                                    |
| `apply_effect` | `on`, `potion`, `duration`, `amplifier` | Gibt einen Trankeffekt. `on` ist `attack` (der getroffene Mob bekommt ihn, Standard) oder `hurt` (der Angreifer bekommt ihn, wenn der Träger getroffen wird). `potion` ist Pflicht, `duration` zählt in Ticks (`100`) und `amplifier` reicht von 0 bis 255 (`0`) |

`amount` und `duration` nutzen dasselbe Paar `base` und `perLevel` wie die Kosten, und `protection` rundet beide auf ganze Punkte ab. Ein `protection`-Effekt auf einem Slot, der keine Rüstung ist, und ein `apply_effect` mit unbekanntem Trank werden mit einer Fehlerzeile übersprungen.

Das Verzauberungsregister wird mit der Welt gespeichert, wie bei eigenen Tränken. Wird das Pack entfernt, schickt der Server die Welt durch die Abfrage von Forge zu fehlenden Einträgen, die eine Bestätigung verlangt und zuerst ein Backup der Welt anlegt; ein dedizierter Server wartet darauf, wenn er nicht mit `-Dfml.queryResult=confirm` gestartet wird. Die ID bleibt reserviert, damit keine andere Verzauberung sie übernimmt, Gegenstände behalten sie in ihrem Tag als Zeichenketten-ID, Vanilla ignoriert sie, solange das Pack fehlt, und mit dem Pack ist sie wieder da.

## Ambosswerk

*herstellung, beute und handel*

`<namespace>/anvils/*.json`

Der Dateiname ist deine Sache, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich. Jede Datei ist ein Stück Arbeit.

Lege das genannte Item in den linken Platz eines Ambosses und sein `with`-Item in den rechten, und der Amboss bietet das linke mit den aufgeführten Verzauberungen zurück, oder sein `result`, für die genannten Stufen; von beiden wird je eines verbraucht, sofern keine Anzahl mehr verlangt, und der Rest jedes Stapels bleibt im Amboss. Das Herausnehmen kann zugleich einen Fortschritt einbringen, und das Item kann bis zu diesem Fortschritt vom Gebrauch zurückgehalten werden: ein Schwert, das erst schwingt, wenn es bearbeitet wurde.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "result": "minecraft:golden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "grants": "mypack:sword_rite",
  "locks": true
}
```

| Schlüssel                                                                   | Pflicht | Wert                                                  | Standard       | Was er macht                                                                                                                                                                                                                                                                                                          |
| --------------------------------------------------------------------------- | ------- | ----------------------------------------------------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                                                      | ja      | Itemname, eine Liste davon oder `{ "item", "count" }` |                | Was in den linken Platz kommt, bei einer Liste jedes ihrer Items, und wie viele davon eine Arbeit nimmt, standardmäßig einer; der Rest des Stapels bleibt für die nächste liegen. `{ "item": "minecraft:coal", "count": 8 }` mit einem Diamanten als `result` macht aus acht Kohle einen Diamanten                    |
| `with`                                                                      | ja      | Itemname, eine Liste davon oder `{ "item", "count" }` |                | Was in den rechten Platz kommt, bei einer Liste jedes ihrer Items, und wie viele davon verbraucht werden, standardmäßig einer: `{ "item": "minecraft:coal", "count": 10 }` verlangt einen Stapel von mindestens zehn und nimmt zehn. Ein Amboss meldet sich nie für ein einzelnes Item, also ist jede Arbeit ein Paar |
| `result`                                                                    | nein    | Itemname oder `{ "item", "count" }`                   | das linke Item | Was statt des linken Items herauskommt und wie viele, standardmäßig einer, mit dessen Tags, sodass eine unzerbrechliche Eisenspitzhacke und zehn Kohle als unzerbrechliche Diamantspitzhacke zurückkommen können. Die Verzauberungen landen auf dem, was herauskommt                                                  |
| `levels`                                                                    | nein    | int                                                   | `1`            | Die Erfahrungsstufen, die die Arbeit kostet, mindestens 1                                                                                                                                                                                                                                                             |
| `enchantments`                                                              | nein    | Objekt von Verzauberungsname zu Stufe                 | keine          | Womit das Item zurückkommt. Eine Stufe, die er schon in dieser Höhe oder darüber hat, bleibt unberührt, und gibt es nichts zu erhöhen, bietet der Amboss nichts an, es sei denn, `grants` ist gesetzt                                                                                                                 |
| `grants`                                                                    | nein    | `namespace:pfad`                                      | keiner         | Ein Fortschritt, der beim Herausnehmen der Arbeit erreicht wird. Liefere ihn unter `advancements/` mit einem `impossible`-Kriterium, damit nichts anderes ihn erreicht                                                                                                                                                |
| `locks`                                                                     | nein    | boolean                                               | `false`        | `true`: Bis der Spieler `grants` hat, kann das Item nicht geschwungen, benutzt oder zum Graben genommen werden; ihm wird gesagt, worauf er wartet, sobald er ihn in die Hand nimmt. In den Amboss legen bleibt erlaubt, und so wird er freigeschaltet. `false`: Es gibt keine Sperre                                  |
| `advancement`                                                               | nein    | `namespace:path`                                      | keiner         | Ein Fortschritt, den der Spieler haben muss, bevor die Arbeit überhaupt angeboten wird, sodass ohne ihn der Ergebnisplatz leer bleibt. Anders als `grants`, das die Arbeit verdient, wird er von ihr verlangt                                                                                                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | nein    | wie die `needs`-Schlüssel eines Items                 | keine          | Die Stand-Schlüssel, wie bei `needs` eines Items: Die Arbeit wird nur einem Spieler angeboten, der sie erfüllt                                                                                                                                                                                                        |

Die eigenen Reparaturen und Kombinationen des Ambosses bleiben unberührt: Das hier antwortet nur, wenn links ein genanntes Item liegt und rechts sein `with`.

Ein Mob mit `collectsExperience` gibt hier ebenfalls seine Stufen aus. Solange er `item` in der Haupthand und `with` in der Nebenhand hält und `levels` bezahlen kann, geht er zu einem Amboss, einem angeschlagenen Amboss oder einem beschädigten Amboss im Umkreis von 16 Blöcken waagerecht und 4 nach oben oder unten und benutzt ihn, sobald er höchstens 3 Blöcke entfernt ist: Die Stufen gehen von seinen eigenen ab wie bei einem Spieler, `with` wird verbraucht, der Amboss nutzt sich ab wie unter einem Spieler, und das Ergebnis landet in seiner Haupthand. Läuft er über ein fallengelassenes Item, das ein Ambosswerk unter `with` nennt, hebt er es in die Nebenhand auf. `grants` und `locks` betreffen nur Spieler, also bringt `grants` einem Mob nichts ein, und keine Sperre hält ihn auf.

Die Ambossarbeit eines Mobs ignoriert `advancement` und die Stand-Schlüssel, da ein Mob weder Fortschritt noch Teamstand hat.

### Zu teuer

Eine Datei mit `tooExpensive` verschiebt die Grenze, an der der Amboss aufgibt. Arbeit, die so viele Stufen oder mehr kostet, zeigt „Zu teuer!“ und lässt sich außer im Kreativmodus nicht herausnehmen, und ein reines Umbenennen kostet weiterhin höchstens eine Stufe weniger. Der Schlüssel kann in einer eigenen Datei oder neben einer Arbeit stehen, und die zuletzt geladene Datei gewinnt.

```json
{
  "tooExpensive": 60
}
```

| Schlüssel      | Pflicht | Wert             | Standard | Was er macht                                         |
| -------------- | ------- | ---------------- | -------- | ---------------------------------------------------- |
| `tooExpensive` | ja      | int, 1 bis 32767 | `40`     | Die Stufenkosten, ab denen Ambossarbeit zu teuer ist |

### Ambossregeln

Eine Datei mit `match` ändert, wie der Amboss das genannte Item repariert und kombiniert. Ein fehlender Schlüssel behält den Vanilla-Weg bei, eine Datei nur mit `match` arbeitet also genau wie Vanilla. Das Umbenennen bleibt unberührt: seine eine Stufe und die Kosten früherer Arbeit, die die Items tragen, kommen weiterhin auf jeden hier gesetzten Preis.

```json
{
  "match": "minecraft:iron_sword",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Schlüssel                                                                   | Pflicht | Wert                                           | Standard                               | Was er macht                                                                                                                                                                                           |
| --------------------------------------------------------------------------- | ------- | ---------------------------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `match`                                                                     | ja      | Itemname, `#tag` oder `*`                      |                                        | Das Item im linken Platz, für das die Regel gilt. Ein Itemname geht vor einem Tag und ein Tag vor `*`; bei zwei Gleichrangigen gewinnt die zuletzt geladene Datei                                      |
| `advancement`                                                               | nein    | `namespace:path`                               |                                        | Ein Fortschritt, den der Spieler haben muss, bevor die Regel greift. Ist er nicht erfüllt, antwortet der Amboss wie Vanilla                                                                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | nein    | wie die `needs`-Schlüssel eines Items          |                                        | Die Stand-Schlüssel, wie bei `needs` eines Items. Ist er nicht erfüllt, antwortet der Amboss wie Vanilla                                                                                               |
| `repairWith`                                                                | nein    | Itemname, `#tag` oder `*`                      | das eigene Reparaturmaterial des Items | Was es vom rechten Platz aus repariert                                                                                                                                                                 |
| `repairPerUnit`                                                             | nein    | Zahl über 0 bis 1                              | `0.25`                                 | Der Anteil der vollen Haltbarkeit, den jedes Reparaturitem zurückgibt                                                                                                                                  |
| `repairCost`                                                                | nein    | int von 1 bis 32767 oder `{ "multiplier": n }` | Vanilla                                | Die Stufen, die eine Reparatur kostet. Eine Zahl ersetzt den Vanilla-Preis, ein Multiplikator über 0 bis 100 skaliert ihn, gerundet und mindestens 1                                                   |
| `combineCost`                                                               | nein    | wie `repairCost`                               | Vanilla                                | Dasselbe für das Vereinen zweier dieser Items                                                                                                                                                          |
| `bookCost`                                                                  | nein    | wie `repairCost`                               | Vanilla                                | Dasselbe für ein verzaubertes Buch im rechten Platz                                                                                                                                                    |
| `penalty`                                                                   | nein    | `"vanilla"`, `"none"` oder `{ "factor": n }`   | `"vanilla"`                            | Wie die Kosten früherer Arbeit mit jeder Nutzung wachsen. Vanilla verdoppelt sie und zählt eins dazu, `none` lässt sie, wo sie sind, und ein Faktor von 0 bis 16 multipliziert sie und zählt eins dazu |
| `repair`                                                                    | nein    | boolean                                        | `true`                                 | `true`: Der Amboss repariert es. `false`: Der Amboss repariert es nicht                                                                                                                                |
| `combine`                                                                   | nein    | boolean                                        | `true`                                 | `true`: Der Amboss vereint zwei davon. `false`: Der Amboss vereint keine zwei davon; verzauberte Bücher wirken weiterhin                                                                               |

## Affixe und Fassungen

*herstellung, beute und handel*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Die Dateinamen sind deine Sache, nur die Ordner werden gelesen, und mehrere Dateien stapeln sich. Eine Affix-Datei nennt einen Gegenstand und die Boni, die er auswürfeln kann, eine Edelstein-Datei nennt einen Gegenstand, der in eine Fassung passt.

Ein passender Gegenstand wird einmal ausgewürfelt, wenn ein Spieler ihn zum ersten Mal hält, und behält, was er bekommen hat. Edelsteine kommen am Amboss für die Stufen des Edelsteins in seine Fassungen. Der Gegenstand darf sich nicht stapeln. Ein entferntes Paket lässt die ausgewürfelten Werte auf dem Stapel zurück.

Liegt ein ausgewürfelter Gegenstand mit einer leeren Fassung im linken Slot eines Ambosses und ein Edelstein im rechten, bietet der Amboss den Gegenstand zurück an, mit dem Edelstein in der ersten leeren Fassung und dem Bonus des Edelsteins dazu, und verbraucht einen Edelstein. Ein Gegenstand ohne leere Fassung bekommt nichts angeboten, und ein Edelstein wird nie wieder herausgenommen. Der Tooltip des Gegenstands zeigt jedes Affix mit seinem `name`, dann jede Fassung, leer oder mit ihrem Edelstein.

```json
{
  "item": "minecraft:diamond_sword",
  "rolls": { "min": 1, "max": 2 },
  "sockets": { "min": 0, "max": 3 },
  "affixes": [
    { "name": "Keen", "attribute": "generic.attackDamage", "min": 1.0, "max": 3.0, "operation": 0, "slot": "mainhand", "weight": 3 }
  ]
}
```

| Schlüssel | Pflicht | Wert               | Standard | Was er macht                                                                                                                          |
| --------- | ------- | ------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `item`    | ja      | Gegenstandsname    |          | Der Gegenstand, der auswürfelt. Er darf sich nicht stapeln: ein stapelbarer Gegenstand ist ein Fehler und die Datei wird übersprungen |
| `rolls`   | nein    | `{ "min", "max" }` | `1`      | Wie viele verschiedene Affixe er auswürfelt                                                                                           |
| `sockets` | nein    | `{ "min", "max" }` | `0`      | Wie viele Edelstein-Fassungen er auswürfelt                                                                                           |
| `affixes` | ja      | Liste von Objekten |          | Was er auswürfeln kann, jeder Eintrag wie unten. Ein Eintrag mit unbekanntem Attribut wird übersprungen                               |

Jeder Eintrag in `affixes` kennt:

| Schlüssel   | Pflicht | Wert                                                              | Standard | Was er macht                                                                                                                 |
| ----------- | ------- | ----------------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `name`      | nein    | Text oder Sprachschlüssel                                         | keiner   | Die Zeile, die der Tooltip des Gegenstands dafür zeigt                                                                       |
| `attribute` | ja      | Attributname                                                      |          | Was er ändert, etwa `generic.attackDamage` oder `generic.maxHealth`                                                          |
| `min`       | nein    | Zahl                                                              | `0`      | Das Mindeste, das er addiert                                                                                                 |
| `max`       | nein    | Zahl                                                              | `min`    | Das Meiste, das er addiert. Gleiche Werte geben einen genauen Bonus, sonst wird zwischen beiden gewürfelt                    |
| `operation` | nein    | `0`, `1` oder `2`                                                 | `0`      | `0` addiert zum Attribut, `1` multipliziert seinen Grundwert, `2` die Summe                                                  |
| `slot`      | nein    | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` oder `any` | `any`    | In welchem Slot der Gegenstand sein muss, damit der Bonus zählt                                                              |
| `weight`    | nein    | int                                                               | `1`      | Wie wahrscheinlich er neben den anderen ist. Die Affixe eines Gegenstands sind voneinander verschieden, nach Gewicht gezogen |

```json
{
  "item": "minecraft:emerald",
  "name": "Emerald",
  "attribute": "generic.maxHealth",
  "amount": 2.0,
  "operation": 0,
  "slot": "any",
  "levels": 1
}
```

| Schlüssel   | Pflicht | Wert                                                              | Standard       | Was er macht                                                                                               |
| ----------- | ------- | ----------------------------------------------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------- |
| `item`      | ja      | Gegenstandsname                                                   |                | Der Edelstein, der in den rechten Slot des Ambosses kommt                                                  |
| `name`      | nein    | Text oder Sprachschlüssel                                         | der Gegenstand | Was der Tooltip zeigt, sobald der Edelstein in einer Fassung sitzt                                         |
| `attribute` | ja      | Attributname                                                      |                | Was der Edelstein ändert                                                                                   |
| `amount`    | nein    | Zahl                                                              | `0`            | Was er addiert                                                                                             |
| `operation` | nein    | `0`, `1` oder `2`                                                 | `0`            | Wie bei einem Affix                                                                                        |
| `slot`      | nein    | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` oder `any` | `any`          | Wie bei einem Affix                                                                                        |
| `levels`    | nein    | int                                                               | `1`            | Die Erfahrungsstufen, die das Einsetzen kostet, mindestens 1 und immer unter der Teuer-Grenze des Ambosses |

## Zaubertisch

*herstellung, beute und handel*

`<namespace>/enchanting/*.json`

Der Dateiname ist frei wählbar, nur der Ordner wird gelesen, und mehrere Dateien ergänzen sich. Eine Datei mit `enchantment` formt eine Verzauberung, eine Datei mit `match` ein Item, und jede andere Datei stellt den Tisch als Ganzes ein. Ein fehlender Schlüssel behält den Vanilla-Weg bei, eine Datei nur mit `enchantment` oder `match` ändert also nichts. Die Einstellung `enchanting` in der Konfigurationskategorie `data` schaltet den ganzen Ordner ab.

### Jede Verzauberung

```json
{
  "enchantment": "minecraft:sharpness",
  "weight": 30,
  "minLevel": 2,
  "maxLevel": 4
}
```

| Schlüssel     | Pflicht | Wert              | Standard    | Was er macht                                                                                                             |
| ------------- | ------- | ----------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------ |
| `enchantment` | ja      | Verzauberungsname |             | Für welche Verzauberung die Datei gilt                                                                                   |
| `off`         | nein    | boolean           | `false`     | `true`: Der Tisch bietet sie nie an; Beute, Handel und Ambosse können es weiterhin. `false`: Der Tisch kann sie anbieten |
| `weight`      | nein    | int, 1 oder mehr  | ihr eigenes | Wie oft sie gegenüber den anderen gewählt wird; in Vanilla reicht das von 1 für die seltensten bis 10                    |
| `minLevel`    | nein    | int, 1 oder mehr  | ihre eigene | Die niedrigste Stufe, die der Tisch anbietet                                                                             |
| `maxLevel`    | nein    | int, 1 oder mehr  | ihre eigene | Die höchste Stufe, die der Tisch anbietet; sie darf über die eigene Höchststufe der Verzauberung hinausgehen             |

### Jedes Item

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Schlüssel        | Pflicht | Wert                         | Standard                  | Was er macht                                                                                                                                                   |
| ---------------- | ------- | ---------------------------- | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | ja      | Itemname, `#tag` oder `*`    |                           | Das Item im Tisch. Ein Itemname geht vor einem Tag und ein Tag vor `*`; bei zwei Gleichrangigen gewinnt die zuletzt geladene Datei                             |
| `enchantable`    | nein    | boolean                      | Vanilla                   | `true` lässt den Tisch ein Item annehmen, das Vanilla abweist, und `false` weist eines ab, das er annehmen würde                                               |
| `enchantability` | nein    | int, 1 oder mehr             | der eigene Wert des Items | Wie gut es Verzauberungen annimmt: ein höherer Wert würfelt stärkere und mehr davon. In Vanilla reicht das von 1 bis 25; Diamantwerkzeuge haben 10, goldene 22 |
| `enchantments`   | nein    | Liste von Verzauberungsnamen | was zum Item passt        | Die einzigen Verzauberungen, die der Tisch dafür würfeln darf, ob sie sonst passen würden oder nicht                                                           |

Ein verzauberbar gemachtes Item ohne eigene Verzauberbarkeit braucht auch `enchantability`, sonst wird nie etwas dafür gewürfelt.

### Der ganze Tisch

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "keepLapis": true
}
```

| Schlüssel       | Pflicht | Wert                             | Standard    | Was er macht                                                                                                                                                                                                                                                                                                                                                                               |
| --------------- | ------- | -------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `enchantLevels` | nein    | Liste von 3 ints, je 1 oder mehr | gewürfelt   | Die Stufe, die jeder Platz von oben nach unten statt der gewürfelten verlangt; auch seine Verzauberungen werden auf dieser Stufe gewürfelt                                                                                                                                                                                                                                                 |
| `enchantCosts`  | nein    | Liste von 3 ints, je 0 oder mehr | `[1, 2, 3]` | Die Stufen, die jeder Platz bei der Wahl abzieht                                                                                                                                                                                                                                                                                                                                           |
| `lapisCosts`    | nein    | Liste von 3 ints, je 1 oder mehr | `[1, 2, 3]` | Der Lapislazuli, den jeder Platz bei der Wahl nimmt und der im Tisch liegen muss                                                                                                                                                                                                                                                                                                           |
| `shelfCap`      | nein    | int, 0 oder mehr                 | `15`        | Wie viele Bücherregale höchstens zählen                                                                                                                                                                                                                                                                                                                                                    |
| `shelfPower`    | nein    | Zahl von 0 bis 16                | `1`         | Wie viel jedes Bücherregal zählt, über alle zusammen gerundet                                                                                                                                                                                                                                                                                                                              |
| `keepLapis`     | nein    | boolean                          | `false`     | `true`: Lapislazuli, der in den Tisch gelegt wird, bleibt beim Schließen des Bildschirms dort, dem nächsten Spieler, der den Tisch öffnet, angezeigt wird und beim Abbau des Tisches herausfällt. Ein zweiter Spieler, der den Tisch öffnet, während ein anderer ihn offen hat, findet den Platz leer. `false`: Der Lapislazuli geht beim Schließen des Bildschirms an den Spieler zurück. |

Der Bildschirm zeigt neben den Plätzen und in ihren Tooltips weiter die Vanilla-Werte eins, zwei und drei; was der Tisch prüft und nimmt, folgt der Datei.

## Schlafen

`<namespace>/sleeping/*.json` legt fest, wie Betten und das Überspringen der Nacht auf dem ganzen Server funktionieren. Den Dateinamen wählt das Pack selbst; mehrere Dateien werden gestapelt, ein Schlüssel, den eine spätere Datei setzt, gewinnt, und ein weggelassener Schlüssel behält den Vanilla-Wert.

```json
{
  "bedSetsSpawn": false,
  "bedSpawnByDay": true,
  "sleepShare": 50,
  "sleepLeavesOutBelow": 54,
  "sleepSays": "rdpl.sleep.asleep",
  "wakeSays": "rdpl.sleep.awake",
  "morningSays": "rdpl.sleep.morning",
  "sleepSaysIn": "chat"
}
```

| Schlüssel             | Pflicht | Wert                      | Standard | Was er tut                                                                                                                                                                                                                                                                                                    |
| --------------------- | ------- | ------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | nein    | Wahrheitswert             | `true`   | `true`: Schlafen in einem Bett verschiebt den Spawnpunkt. `false`: Schlafen in einem Bett verschiebt einen Spawnpunkt, den der Spieler schon hat, nicht mehr; der Bettbildschirm bekommt stattdessen einen Button „Spawnpunkt setzen“. Ein Spieler ohne funktionierenden Spawnpunkt bekommt trotzdem das Bett |
| `bedSpawnByDay`       | nein    | Wahrheitswert             | `false`  | `true`: Das Benutzen eines Bettes am Tag setzt dort den Spawnpunkt, außer der Spieler schleicht. `false`: Ein Bett, das am Tag benutzt wird, setzt dort keinen Spawnpunkt. Wird nur gelesen, wenn `bedSetsSpawn` `false` ist                                                                                  |
| `sleepShare`          | nein    | ganze Zahl von 0 bis 100  | `100`    | Prozent der gezählten Spieler, die schlafen müssen, um die Nacht zu überspringen; `0` heißt, ein Schläfer genügt                                                                                                                                                                                              |
| `sleepLeavesOutBelow` | nein    | ganze Zahl (Y)            | keiner   | Wache Spieler unter diesem Y werden aus der Zählung ausgelassen                                                                                                                                                                                                                                               |
| `sleepSays`           | nein    | Sprachschlüssel oder Text | keiner   | Zeile an die Spieler dieser Dimension, wenn jemand einschläft                                                                                                                                                                                                                                                 |
| `wakeSays`            | nein    | Sprachschlüssel oder Text | keiner   | Zeile, wenn jemand aufsteht, während es noch Nacht ist                                                                                                                                                                                                                                                        |
| `morningSays`         | nein    | Sprachschlüssel oder Text | keiner   | Zeile, wenn Schlafen die Nacht überspringt                                                                                                                                                                                                                                                                    |
| `sleepSaysIn`         | nein    | `chat` oder `bar`         | `chat`   | Wo die drei Zeilen erscheinen: im Chat oder in der Aktionsleiste                                                                                                                                                                                                                                              |

Die Zeilen nehmen `%1$s` den Namen des Spielers, `%2$s` die schlafenden Spieler, `%3$s` die gezählten Spieler und `%4$s` die ausgelassenen Spieler; die Morgenzeile nennt einen der zuletzt schlafenden Spieler. Ein Wert ist einer der fertigen RDPL-Schlüssel (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), ein Schlüssel aus der eigenen Sprachdatei des Packs oder Klartext, der so angezeigt wird, wie er geschrieben ist.

Bei `bedSetsSpawn` auf `false` zeigt der Bettbildschirm den Button Spawnpunkt setzen, wenn das Bett nicht der Spawnpunkt des Spielers ist, eine blaue Zeile, wenn es das ist, eine rote Zeile, wenn der Spieler noch keinen Spawnpunkt hat und dieses Bett ihn wird, und eine grüne Zeile, sobald der Button ihn verschoben hat. Ein mit `/spawnpoint` gesetzter Spawnpunkt zählt als einer, den der Spieler hat. Bei `bedSpawnByDay` sagt die eigene Zeile von Vanilla, dass der Spawnpunkt gesetzt wurde. Ein Spieler ohne RDPL auf dem Client bekommt keinen Button, und der Spawnpunkt bleibt, wo er war.

`sleepShare` setzt beim Serverstart die Spielregel `playersSleepingPercentage` in jeder Dimension; eine Dimension, deren eigene `gamerules`-Datei diese Regel nennt, behält ihren Wert, und ein `/gamerule` eines Operators wird beim nächsten Start zurückgesetzt, solange der Schlüssel gesetzt ist. `sleepLeavesOutBelow` ist die eigene Zählung von RDPL, daher zeigt die Anzeige der Schlafenden in der Aktionsleiste von Vanilla weiterhin die Zahlen von Vanilla.

Steht `rules.sleep` einer Umgebung auf `false`, kann in dieser Dimension gar nicht geschlafen werden ([Umgebungen](06-the-world-1.md#umgebungen)).

## Blockdrops

*herstellung, beute und handel*

`<namespace>/block_drops/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Die Beutetabelle eines Blocks bestimmt, was er fallen lässt, doch wer eine liefert, übernimmt die ganze Tabelle, und eine Beutetabelle kann keine Erfahrung geben. Eine Regel hier nennt einen Block und das, was beim Abbau zusätzlich zu den üblichen Drops fällt, oder an deren Stelle, Erfahrung eingeschlossen, und lässt die Tabelle des Blocks unangetastet.

```json
{
  "block": "minecraft:stone",
  "replace": false,
  "advancement": "mypack:deep_miner",
  "luckAtLeast": 1,
  "drops": [
    { "item": "minecraft:diamond", "count": "1-2", "chance": 0.05, "fortune": 1, "silkTouch": "never" },
    { "item": "minecraft:emerald", "silkTouch": "only" },
    { "experience": "2-4", "chance": 0.5 }
  ]
}
```

`<namespace>/block_drops/*.json`

```json
{
  "block": "minecraft:wheat",
  "properties": { "age": "7" },
  "drops": [
    { "item": "minecraft:gold_nugget", "chance": 0.1 }
  ]
}
```

Eine Regel kann ein Skript anstelle ihrer Drops oder neben ihnen ausführen. Diese hier führt eine Skriptdatei mit einem Argument und einem gemeinsamen Include aus und lässt selbst nichts fallen:

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Schlüssel                                                                                               | Pflicht                | Wert                                      | Standard | Was er macht                                                                                                                                                                                                                                                             |
| ------------------------------------------------------------------------------------------------------- | ---------------------- | ----------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`                                                                                                 | ja                     | Block-ID                                  |          | Der Block, den die Regel beobachtet                                                                                                                                                                                                                                      |
| `properties`                                                                                            | nein                   | Objekt aus Eigenschaft zu Wert            | keines   | Nur die Zustände mit diesen Werten, etwa `{ "axis": "x" }` bei einem Stamm; ohne es jeder Zustand. Ein `meta` aus 1.12.2 wird nicht gelesen                                                                                                                              |
| `replace`                                                                                               | nein                   | boolean                                   | `false`  | Ob die üblichen Drops verworfen werden, bevor diese gewürfelt werden. `true`: Sie werden verworfen. `false`: Sie bleiben erhalten                                                                                                                                        |
| `advancement`                                                                                           | nein                   | `namespace:pfad`                          | keins    | Die Regel gilt nur für einen Spieler, der diesen Fortschritt hat, sodass derselbe Block vorher das eine und nachher das andere fallen lassen kann                                                                                                                        |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein                   | wie in einer Rezeptsperre                 | keine    | Der Stand, den der Spieler braucht, der den Block abbaut, geprüft wie bei einer Rezeptsperre. Ein Abbau ohne Spieler erfüllt nie einen                                                                                                                                   |
| `luckAtLeast`, `luckAtMost`                                                                             | nein                   | Fließkommazahl                            | keiner   | Das Glücksattribut des Spielers muss mindestens oder höchstens diesen Wert haben. Ein Abbau ohne Spieler trifft nie eine solche Regel                                                                                                                                    |
| `once`                                                                                                  | nein                   | Objekt                                    | keiner   | Die Regel greift für jeden Spieler nur einmal. `per` muss `player` sein und `grant` die ID eines Fortschritts. Die Regel gilt für einen Spieler, der diesen Fortschritt noch nicht hat, und der Fortschritt wird ihm gegeben, sobald die Regel gelaufen ist. Siehe unten |
| `runs`                                                                                                  | nein                   | Funktions-ID                              | keiner   | Eine Funktion, die jedes Mal läuft, wenn die Regel gilt, als der Spieler, der den Block abgebaut hat, oder am Block, wenn kein Spieler ihn abgebaut hat. Eine Funktion, die kein Pack liefert, wird geloggt                                                              |
| `where`                                                                                                 | nein                   | Objekt                                    | keine    | `dimensions`, `environments`, `seasons`, `biomes` und `structures`, geprüft am Block. Fehlt es, gilt überall                                                                                                                                                             |
| `when`                                                                                                  | nein                   | Objekt                                    | keiner   | Prüft den Bruch mit denselben Schlüsseln wie das `when` einer Karte. Fehlt er, findet keine Prüfung statt                                                                                                                                                                |
| `script`                                                                                                | nein                   | Text                                      | keiner   | Inline-Skripttext anstelle von `scriptFile`, niemals beides. Es sieht `pos`, die Position des Blocks, und daneben `drops` und `state`. Ein Rückgabewert `"cancel"` leert die Drops                                                                                       |
| `scriptFile`                                                                                            | nein                   | `scripts/<name>.js`                       | keiner   | Eine Skriptdatei, die wie `script` läuft, anstelle von ihm                                                                                                                                                                                                               |
| `args`                                                                                                  | nein                   | Objekt                                    | keiner   | Die Werte, die das Skript als `args` liest. Ein Wert, der kein Objekt ist, wird protokolliert und ignoriert                                                                                                                                                              |
| `include`                                                                                               | nein                   | `scripts/<name>.js` oder eine Liste davon | keiner   | Skriptdateien, die zuerst laufen, im selben Gültigkeitsbereich wie das Skript                                                                                                                                                                                            |
| `drops`                                                                                                 | nein, mit einem Skript | Liste von Drops                           |          | Jeder wird für sich gewürfelt, wenn der Block abgebaut wird                                                                                                                                                                                                              |

Jeder Drop:

| Schlüssel    | Pflicht                    | Wert                          | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                             |
| ------------ | -------------------------- | ----------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | ja, außer mit `experience` | Item-ID                       |          | Was fällt                                                                                                                                                                                                                                                                                                                                                |
| `experience` | nein                       | Zahl oder `niedrig-hoch`      |          | Statt eines Items so viel Erfahrung als Kugeln, gleichmäßig innerhalb der Spanne gewürfelt. `chance` und `silkTouch` gelten wie bei einem Item                                                                                                                                                                                                           |
| `count`      | nein                       | Zahl oder `niedrig-hoch`      | `1`      | Wie viele, gleichmäßig innerhalb des Bereichs gewürfelt                                                                                                                                                                                                                                                                                                  |
| `chance`     | nein                       | float                         | `1.0`    | Die Wahrscheinlichkeit, dass der Drop überhaupt fällt, `0.05` ist ein Abbau von zwanzig                                                                                                                                                                                                                                                                  |
| `fortune`    | nein                       | int                           | `0`      | Bis zu so viele extra pro Stufe Glück auf dem Werkzeug                                                                                                                                                                                                                                                                                                   |
| `silkTouch`  | nein                       | `either`, `only` oder `never` | `either` | Ob der Drop einen Abbau mit Behutsamkeit braucht, einen ablehnt oder sich nicht darum kümmert. Als solcher gilt ein Abbau, bei dem ein Spieler mit einem Werkzeug mit Behutsamkeit einen Block abbaut, der sich so ernten lässt, wie 1.12.2 es entschied: ein voller Block ohne Block-Entity, oder Glasscheiben, Eisengitter, Spinnweben und Endertruhen |

Regeln sehen jeden Abbau, bei dem der Block seine Beute fallen lässt, wie in 1.12.2: den durch einen Spieler, und Explosionen, Kolben, fließendes Wasser, Mobs und einen Pack-Mob, der sich durch den Block gräbt, die jede Regel ohne `advancement` würfeln. Dünnt eine Explosion die eigenen Drops des Blocks aus, übersteht jedes gewürfelte Item sie mit derselben Chance; Erfahrung wird nicht ausgedünnt. Mehrere Regeln für einen Block gelten alle, ein `replace` auf irgendeiner davon leert zuerst die üblichen Drops.

Ein `when` nimmt auch ein `script`-Element an. Eine Regel mit einem Skript und ohne Drops ist gültig. Das Skript läuft nach der `runs`-Funktion, und ein Skript, das `"cancel"` zurückgibt, leert die Drops dieses Abbaus. Der gesamte Skriptvertrag steht unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition).

**Tag in `block`.** `block` kann auch ein mit `#` geschriebener Block-Tag sein, etwa `"#minecraft:logs"`, und eine Regel auf einem Tag nimmt ein optionales Objekt `properties`, das sie auf Blöcke mit diesen Blockzustandswerten begrenzt, wie eine Regel auf einem einzelnen Block. Eine Tag-ID, die nicht gültig ist, wird protokolliert, und die Datei wird ignoriert. Die Mitglieder werden beim ersten Bedarf der Regel ermittelt und nach einem Neuladen erneut.

**Einmal pro Spieler.** `once` gibt eine Belohnung genau einmal an jeden Spieler, und ein Fortschritt merkt sich, wer sie schon hatte. Sowohl `per` (das `player` sein muss) als auch `grant` sind Pflicht; fehlt eines davon oder ist `once` kein Objekt, wird die Datei ignoriert, und das Log sagt es. Die Regel zählt nur für einen echten Spieler auf einem Server, nie für eine Explosion, eine Maschine oder einen Fake-Spieler, und nur solange dieser Spieler den Fortschritt `grant` nicht hat. Nachdem die Regel ihre Gegenstände fallen gelassen und ihre Funktion ausgeführt hat, bekommt der Spieler den Fortschritt, sodass der nächste Abbau nichts tut. Liefert kein Pack den Fortschritt, sagt das Log, dass die Regel übersprungen wird, und sie greift nie. `once` lässt sich mit `advancement` kombinieren, das ebenfalls gelten muss.

```json
{
  "block": "minecraft:dirt",
  "replace": true,
  "once": { "per": "player", "grant": "mypack:first_dirt" },
  "runs": "mypack:first_dirt",
  "drops": [ { "item": "minecraft:diamond" } ]
}
```

## Ernten per Rechtsklick

*herstellung, beute und handel*

`<namespace>/harvests/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Ein Rechtsklick auf eine reife Pflanze bewirkt normalerweise nichts. Eine Datei hier sorgt dafür, dass die genannten Pflanzen geerntet werden, wenn ein Spieler sie reif mit Rechtsklick anklickt: Die Pflanze gibt ihre üblichen Drops und wird an Ort und Stelle mit Alter 0 neu gepflanzt, sodass ein Klick das Abbauen und das Säen eines Samens erledigt. Ohne Datei ändert sich nichts, und ein Pack, das die Wahl dem Spieler überlassen will, setzt einen `config:`-Eintrag in `requires`, wie unter Pack-Optionen beschrieben.

```json
{
  "requires": ["config:enableRightClickHarvest"],
  "crops": ["minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots", "minecraft:nether_wart"],
  "replant": true
}
```

`<namespace>/harvests/*.json`

```json
{
  "crops": ["minecraft:beetroots", "minecraft:nether_wart"],
  "age": 3,
  "replant": true
}
```

| Schlüssel                                                                                               | Pflicht | Wert                        | Standard                                 | Was er macht                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | ------- | --------------------------- | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crops`                                                                                                 | ja      | Liste von Block-IDs         |                                          | Die Pflanzenblöcke, die per Rechtsklick geerntet werden, aus Vanilla oder einem Pack. Ein Block, den nichts registriert, wird mit einer Logzeile übersprungen |
| `age`                                                                                                   | nein    | int                         | das höchste `age`, das der Block erlaubt | Das Alter, ab dem eine Pflanze als reif gilt, für jede Pflanze in der Datei                                                                                   |
| `replant`                                                                                               | nein    | boolean                     | `true`                                   | Ob die Pflanze an Ort und Stelle auf Alter 0 zurückgeht. `true`: Sie geht zurück. `false`: Sie wird entfernt, sobald ihre Drops draußen sind                  |
| `requires`                                                                                              | nein    | Liste von Strings           | keine                                    | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                        |
| `advancement`                                                                                           | nein    | Text                        | keiner                                   | Ein Fortschritt, den der Spieler haben muss, damit diese Datei für ihn wirkt. Ohne ihn gilt die Datei für alle                                                |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein    | wie bei einem Rezeptschloss | keine                                    | Der Stand, den ein Spieler braucht, damit diese Datei für ihn wirkt, geprüft wie bei einem Rezeptschloss                                                      |

Genannt werden kann jeder Block mit einer ganzzahligen Eigenschaft `age`. Eine unreife Pflanze, ein schleichender Spieler und ein Zuschauer bleiben beim üblichen Rechtsklick. Die Drops sind die, die das Abbauen der Pflanze ergäbe, mit dem Glück des gehaltenen Werkzeugs und allen Regeln unter Blockdrops, und beim Neupflanzen wird ihnen ein Samen der Pflanze entnommen, wenn sie einen enthalten. Die Aufgabe `harvestFarmland` eines Dorfbewohners ist davon getrennt und unverändert.

## Adernabbau

*herstellung, beute und handel*

`<namespace>/veins/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Wer ein Erz mit einer Spitzhacke abbaut, bricht normalerweise nur diesen einen Block. Eine Datei hier benennt eine Gruppe von Blöcken und die Werkzeuge, die sie in einem Zug abbauen: Bricht ein Spieler im Überlebensmodus einen Block der Gruppe mit einem dieser Werkzeuge in der Haupthand, brechen auch die angrenzenden Blöcke derselben Art, die nächsten zuerst, bis zu einem Limit. Ohne Datei ändert sich nichts, und ein Pack, das die Wahl dem Spieler überlassen will, setzt einen `config:`-Eintrag in `requires`, wie unter Pack-Optionen beschrieben.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| Schlüssel                                                                                               | Pflicht | Wert                                                                                                    | Standard | Was er macht                                                                                                                                   |
| ------------------------------------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | ja      | Liste von Block-IDs, mit `meta` (1.12.2) oder `properties` (1.20.1 und neuer) wie bei einer Härtegruppe |          | Die Gruppe. Nur Blöcke einer Art bilden eine Ader, nie zwei verschiedene Blöcke der Gruppe                                                     |
| `tools`                                                                                                 | ja      | Liste von Item-IDs, in 1.12.2 `modid:item:meta`                                                         |          | In der Haupthand gehalten, wenn der erste Block bricht. Ein Item, das es nicht gibt, wird mit einer Logzeile übersprungen                      |
| `limit`                                                                                                 | nein    | int, 1 bis 256                                                                                          | `16`     | Höchstzahl der Blöcke, die außer dem ersten gebrochen werden                                                                                   |
| `hunger`                                                                                                | nein    | float, 0 oder mehr                                                                                      | `0.1`    | Hungerpunkte pro zusätzlichem Block. 1 Punkt entspricht 4 Erschöpfung. Der erste Block kostet den üblichen Vanilla-Betrag                      |
| `advancement`                                                                                           | nein    | Text                                                                                                    | keiner   | Ein Fortschritt, den der Spieler haben muss, damit diese Gruppe für ihn wirkt. Ohne ihn gilt die Gruppe für alle                               |
| `requires`                                                                                              | nein    | Liste von Strings                                                                                       | keine    | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein    | wie bei einem Rezeptschloss                                                                             | keine    | Der Stand, den ein Spieler braucht, damit diese Gruppe für ihn wirkt, geprüft wie bei einem Rezeptschloss. Ein Fake-Spieler löst nie Adern aus |

Angrenzend heißt, sich an einer Fläche, Kante oder Ecke zu berühren, ein Block hat also 26 Nachbarn. Nur im Überlebensmodus: Spieler im Kreativ- oder Zuschauermodus brechen wie gewohnt einen Block. Es endet, wenn das Werkzeug kaputtgeht oder der Nahrungswert des Spielers 0 erreicht. Jeder zusätzliche Block gibt seine üblichen Drops, mit dem Glück des gehaltenen Werkzeugs und allen Regeln unter Blockdrops, und nutzt das Werkzeug um eine Verwendung ab. Auf einem Block, den eine Härtegruppe behält, läuft es nicht. Es sind reine Server-Packdaten, auf dem Client wird nichts gebraucht. Eine Datei ohne gültige Blöcke oder Werkzeuge wird mit einer Fehlerzeile ignoriert.

## Fallende Säulen

*herstellung, beute und handel*

`<namespace>/columns/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Bricht ein Spieler einen Block, bricht auch die Reihe gelisteter fallender Blöcke (Kies, Sand) direkt darüber mit, bis zu einer Grenze. Jeder Block löst sein eigenes Bruch-Ereignis aus, sodass Claims und Schutz es stoppen können, und die Säule nimmt keine Werkzeugabnutzung, kein Glück, keine Behutsamkeit, kein Schmelzen und keinen Hunger, egal was in der Hand liegt.

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand"}, "minecraft:red_sand"],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1}
}
```

| Schlüssel                                                                                               | Pflicht | Wert                                                                                                    | Standard | Was er macht                                                                                                                                                         |
| ------------------------------------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | nein    | Liste von Strings                                                                                       | keine    | Mod-IDs, die geladen sein müssen, wie überall sonst.                                                                                                                 |
| `blocks`                                                                                                | ja      | Liste von Block-IDs, mit `meta` (1.12.2) oder `properties` (1.20.1 und neuer) wie bei einer Härtegruppe |          | Blockangaben, in derselben Form wie `blocks` beim Adernabbau.                                                                                                        |
| `limit`                                                                                                 | nein    | int, 1 bis 256                                                                                          | `256`    | Höchstzahl der Blöcke, die über dem gebrochenen Block entfernt werden.                                                                                               |
| `includeSelf`                                                                                           | nein    | bool                                                                                                    | `false`  | `true`: Das Brechen eines gelisteten Blocks entfernt auch die gelisteten Blöcke darüber. `false`: Es entfernt nur den gebrochenen Block.                             |
| `unlessSneaking`                                                                                        | nein    | bool                                                                                                    | `false`  | `true`: Ein schleichender Spieler bricht nur den einen Block. `false`: Schleichen macht keinen Unterschied.                                                          |
| `dropRules`                                                                                             | nein    | bool                                                                                                    | `false`  | `true`: Die Drops jedes Säulenblocks laufen durch jede Regel unter Block-Drops, wie es bei einer Ernte geschieht. `false`: Diese Regeln erfassen keine Säulen-Drops. |
| `alternate`                                                                                             | nein    | Objekt mit `item` und `chance` (0 bis 1)                                                                | keine    | Jeder Säulenblock droppt `item` bei einem erfolgreichen Wurf, sonst seinen eigenen Blockgegenstand. Ohne ihn droppt jeder Block seine normale Beute bei Glück 0.     |
| `advancement`                                                                                           | nein    | Text                                                                                                    | keiner   | Ein Fortschritt, den der Spieler haben muss, damit diese Datei für ihn wirkt. Ohne ihn gilt die Datei für alle.                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein    | wie bei einem Rezeptschloss                                                                             | keine    | Der Stand, den ein Spieler braucht, damit diese Datei für ihn wirkt, geprüft wie bei einem Rezeptschloss.                                                            |

Fake-Spieler lösen nie eine Säule aus, und Spieler im Kreativmodus erhalten keine Drops. Dateien stapeln sich; benutzt wird die erste Datei, deren Blöcke den Block über dem gebrochenen halten. Beim Laden steht im Log `Loaded N falling column group(s)`, und eine Datei, die keinen registrierten Block nennt oder ein fehlerhaftes `alternate` hat, meldet einen Fehler.

## Laubzerfall

*herstellung, beute und handel*

`<namespace>/leaf_decay/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, eine Datei enthält eine Regel, und mehrere Dateien stapeln sich. Eine erste Datei braucht einen Neustart, denn die Zerfalls-Hooks werden beim Start nur registriert, wenn dann eine Datei existiert.

Wenn sich ein Block neben Laub ändert, wird jedes Blatt, das das Update erreicht und das Vanilla zerfallen lassen würde, nach einer zufälligen Verzögerung zwischen `minTicks` und `maxTicks` für einen Zerfalls-Tick eingeplant, statt auf die zufälligen Ticks von Vanilla zu warten. Ob ein Blatt wirklich fällt, entscheidet dann der Vanilla-Zerfall selbst: Laub, das noch mit einem Stamm verbunden ist, bleibt, und vom Spieler gesetztes Laub wird nie angetastet.

```json
{
  "blocks": ["minecraft:oak_leaves", {"block": "minecraft:birch_leaves"}],
  "tag": ["minecraft:leaves"],
  "except": {"blocks": ["minecraft:azalea_leaves"]},
  "dimensions": ["minecraft:overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Schlüssel    | Pflicht         | Wert                                                                                                           | Standard       | Was er macht                                                                                                                                           |
| ------------ | --------------- | -------------------------------------------------------------------------------------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | nein            | Liste von Strings                                                                                              | keine          | Mod-IDs, die geladen sein müssen, wie überall sonst.                                                                                                   |
| `blocks`     | eins von dreien | Liste von Block-IDs oder Objekte mit `block` und einer optionalen `properties`-Map von Zustandsnamen zu Werten |                | Laubblöcke, die die Regel abdeckt.                                                                                                                     |
| `tag`        | eins von dreien | Liste von Block-Tag-IDs                                                                                        |                | Block-Tags, deren Blöcke die Regel abdeckt, etwa `minecraft:leaves`.                                                                                   |
| `all`        | eins von dreien | bool                                                                                                           | `false`        | `true`: Jeder Laubblock wird abgedeckt, den Vanilla zerfallen lässt. `false`: Die beiden anderen Schlüssel entscheiden, welche Blätter abgedeckt sind. |
| `except`     | nein            | Objekt mit `blocks` und `tag`                                                                                  | keine          | Laub, das die Regel nicht abdeckt, auch wenn die Schlüssel oben es nennen, in denselben Formen.                                                        |
| `dimensions` | nein            | Liste von Dimensions-IDs, etwa `minecraft:overworld` oder `minecraft:the_nether`                               | jede Dimension | Die Dimensionen, in denen die Regel gilt. Namen und Zahlen werden nicht gleichgesetzt.                                                                 |
| `minTicks`   | nein            | int, 1 bis 1200                                                                                                | `10`           | Kürzeste Verzögerung bis zum Zerfalls-Tick eines Blatts.                                                                                               |
| `maxTicks`   | nein            | int, 1 bis 1200                                                                                                | `60`           | Längste Verzögerung. Sie darf nicht unter `minTicks` liegen.                                                                                           |

Eine Regel braucht mindestens eines von `blocks`, `tag` oder `all`; eine Datei ohne eines davon wird mit einer Fehlerzeile ignoriert, ebenso eine, deren `maxTicks` unter `minTicks` liegt. Die erste Regel in der Dateireihenfolge, die Blatt und Dimension abdeckt und es nicht ausnimmt, bestimmt die Verzögerung. Abgedeckt werden nur Blätter, die Vanilla zerfallen lässt. Laub aus Dynamic Trees wird nie angefasst, auch wenn eine Datei es auflistet. Das sind Server-Paketdaten und brauchen nichts auf dem Client; ohne Datei entsteht keine zusätzliche Arbeit, und Laub verhält sich wie bisher. Beim Laden steht im Log `Loaded N leaf decay rule(s)`, und eine Datei, die weder einen registrierten Block noch einen Tag nennt, meldet `Leaf decay <key> names no registered blocks, ignoring it`.

## Regeln für Baumwachstum

*herstellung, beute und handel*

`<namespace>/tree_growth/*.json`

Eine Regel gibt Setzlingen, die nicht deine sind, wachsende Bäume: den Vanilla-Setzlingen oder denen anderer Mods. Sie hat dieselben Wachstumsschlüssel wie der `sapling`-Block unter [Setzlinge](03-blocks-and-items-1.md#setzlinge), und sie registriert nichts. Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

```json
{
  "saplings": ["minecraft:oak_sapling", { "block": "minecraft:birch_sapling" }, "#minecraft:saplings"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:birch_sapling", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Schlüssel                                     | Pflicht | Wert                          | Standard                                             | Was er macht                                                                                                                                                                                                                                                                               |
| --------------------------------------------- | ------- | ----------------------------- | ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `saplings`                                    | ja      | ein Ziel oder eine Liste      |                                                      | Die Setzlingszustände, die die Regel nimmt. Ein Ziel ist `"minecraft:oak_sapling"`, `{"block": "minecraft:birch_sapling"}` oder ein Blocktag `"#minecraft:saplings"`. Treffen zwei Regeln auf denselben Zustand, gewinnt die zuerst geladene, und die andere schreibt eine Warnung ins Log |
| `chance`                                      | nein    | Zahl von `0` bis `1`          | keine: der eigene Zufallstick des Blocks entscheidet | Odds, dass ein Zufalls- oder Wachstumstick zählt, `0.2` für eins zu fünf. Ist sie gesetzt, entscheidet RDPL den Zufallstick des Setzlings statt des Blocks                                                                                                                                 |
| `light`                                       | nein    | ganze Zahl, wie bei Setzlinge | keine: der eigene Zufallstick des Blocks entscheidet | Ist er gesetzt, entscheidet RDPL den Zufallstick des Setzlings statt des Blocks                                                                                                                                                                                                            |
| jeder andere Wachstumsschlüssel bei Setzlinge | nein    | wie bei Setzlinge             | wie bei Setzlinge                                    | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` und `waterRange` funktionieren hier genauso                                                                               |

Ohne `trees` ändert eine Regel nur, was ihre anderen Schlüssel ändern. Eine Regel ohne Schlüssel außer `saplings` schreibt eine Warnung ins Log und tut nichts.

Eine Regel liest nie `stages`, `soil`, `log`, `leaves`, `height`, `structure` oder `structures`: die eigene Stufe des Blocks, sein Überlebenstest und sein eigener Baum entscheiden das. Eine Regel, die einen deiner RDPL-`sapling`-Blöcke nennt, wird mit einer Warnung übersprungen, weil dessen eigenes JSON seine Regel ist. Ein passender Block, der kein Knochenmehl annimmt und keine Zufallsticks bekommt, wird mit einer Warnung übersprungen, da RDPL ihn nicht starten kann.

Dynamic-Trees-Setzlinge bleiben immer Dynamic Trees überlassen. Eine Regel, die einen nennt, wird übersprungen, und das Log sagt es.

Wachstum durch Chance und durch Zufallstick braucht randomTickSpeed über 0; bei 0 wächst nichts dieser Art. Ein Setzling, den Weltgenerierung oder eine Struktur unter einer `time`-Regel gesetzt hat, startet nur durch einen Zufallstick, also wartet er bei randomTickSpeed 0, während ein Setzling, den ein Spieler gesetzt hat, wächst.

## Blumenausbreitung

*herstellung, beute und handel*

`<namespace>/flower_spreads/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Knochenmehl auf Gras lässt hohes Gras und die eigenen Blumen des Bioms wachsen. Eine Datei hier fügt um den Block Blumen deiner Wahl aus einem beliebigen Mod hinzu, egal ob ein Spieler oder ein Spender das Knochenmehl benutzt. Das Vanilla-Wachstum läuft weiter, also kommen diese Blumen zusätzlich dazu. Ohne Datei ändert sich nichts; ein Paket, das die Wahl dem Spieler überlassen will, setzt einen `config:`-Eintrag in `requires`, wie unter Pack-Optionen beschrieben.

```json
{
  "on": ["minecraft:grass_block"],
  "flowers": ["minecraft:blue_orchid", {"block": "minecraft:dandelion"}],
  "tag": ["minecraft:small_flowers"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Schlüssel  | Pflicht | Wert                                                                                                    | Standard                                                               | Was er macht                                                                                                                                         |
| ---------- | ------- | ------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | nein    | Liste von Strings                                                                                       | keine                                                                  | Mod-IDs, die geladen sein müssen, oder `config:`-Optionen, wie überall sonst.                                                                        |
| `on`       | nein    | Liste von Block-IDs, mit `meta` (1.12.2) oder `properties` (1.20.1 und neuer) wie bei einer Härtegruppe | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 und neuer) | Blöcke, auf denen Knochenmehl benutzt wird. Jeder Block, den Knochenmehl wachsen lassen kann, etwa eine Feldfrucht, funktioniert.                    |
| `flowers`  | nein    | Liste von Block-IDs, mit `meta` oder `properties`                                                       | keine                                                                  | Zu setzende Blumen. Ein Block ohne `meta` oder `properties` setzt jeden seiner Zustände.                                                             |
| `oreDict`  | nein    | Liste von Erznamen (nur 1.12.2)                                                                         | keine                                                                  | Jeder Block, der unter diesen Erznamen registriert ist, kommt zu den Blumen hinzu.                                                                   |
| `tag`      | nein    | Liste von Block-Tags (1.20.1 und neuer)                                                                 | keine                                                                  | Jeder Block mit diesen Tags kommt zu den Blumen hinzu.                                                                                               |
| `everyMod` | nein    | bool                                                                                                    | `false`                                                                | `true`: Jede Blume jedes Mods kommt hinzu: auf 1.12.2 jeder Blumenblock, auf 1.20.1 und neuer der Tag `minecraft:small_flowers` ohne Verwelkte Rose. |
| `radius`   | nein    | int, 1 bis 8                                                                                            | `3`                                                                    | Wie weit vom Block entfernt Blumen im Kreis liegen dürfen.                                                                                           |
| `count`    | nein    | int, 1 bis 64                                                                                           | `4`                                                                    | Höchstzahl der Blumen, die pro Verwendung von Knochenmehl gesetzt werden.                                                                            |

Eine Blume kommt nur in Luft, eine Ebene über dem Bodenniveau des benutzten Blocks oder einen Block höher oder tiefer, und nur dort, wo diese Blume bleiben kann, nie in den Block direkt über dem benutzten. Die Blumenliste wird bei jeder Verwendung gelesen, sodass Tags und Erznamen, die andere Mods spät füllen, trotzdem zählen. Dateien stapeln sich; benutzt wird die erste Datei, deren `on` den Block enthält. Eine Datei braucht mindestens eines von `flowers`, `oreDict`, `tag` oder `everyMod`. Beim Laden steht im Log `Loaded N flower spread rule(s)`, und eine Datei ohne registrierten `on`-Block oder ohne Blumenquelle erzeugt einen Fehler im Log und wird ignoriert. Auf 1.20.1 und neuer warnt eine Datei mit `oreDict` im Log, `tag` zu verwenden. Sie ist Serverdaten und braucht auf dem Client nichts.

## Tragen

*herstellung, beute und handel*

`<namespace>/carries/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Wer schleicht und mit leerer Haupthand rechtsklickt, hebt einen aufgeführten Block oder ein aufgeführtes Mob auf; schleichend auf einen Block rechtszuklicken setzt es an der angeklickten Seite wieder ab. Ein getragener Block behält seine Blockentitätsdaten, ein getragenes Mob alle seine Entitätsdaten. Der Träger bewegt sich mit halber Geschwindigkeit, eine Zeile über der Schnellleiste nennt das Getragene, und das Getragene bleibt in den Spielerdaten über Tod und erneutes Verbinden erhalten.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "properties": { "facing": "north" } }],
  "mobs": ["minecraft:cow", "minecraft:sheep"]
}
```

| Schlüssel                                                                                               | Pflicht | Wert                                    | Standard | Was er macht                                                                                                                                                                                                                                                                                                         |
| ------------------------------------------------------------------------------------------------------- | ------- | --------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | nein    | Liste von Block-IDs oder Match-Objekten | keine    | Die Blöcke, die getragen werden können, aus Vanilla oder aus einem Pack. Jeder Eintrag ist geschrieben wie ein `blocks`-Eintrag beim Adernabbau: eine ID oder ein Objekt mit `block` und `properties`. Ein Block, den nichts registriert, wird mit einer Logzeile übersprungen                                       |
| `mobs`                                                                                                  | nein    | Liste von Entitäts-IDs                  | keine    | Die Mobs, die getragen werden können, nach Entitäts-ID, vanilla oder aus einem Pack. Eine ID, die nichts registriert, wird mit einer Logzeile übersprungen                                                                                                                                                           |
| `onDeath`                                                                                               | nein    | `keep`, `drop`, `release`               | `keep`   | Was mit einem Getragenen passiert, wenn der Träger stirbt. `keep`: es bleibt in den Daten des Spielers. `drop`: ein Block fällt als Item, ein Mob wird freigelassen. `release`: ein Block wird dort abgelegt, wo der Spieler starb, oder fällt als Item, wenn dieser Platz belegt ist, und ein Mob wird freigelassen |
| `includeVariants`                                                                                       | nein    | Boolean                                 | `false`  | `true`: Die Mobs, die diese Datei nennt, decken auch die darauf basierenden Entity-Varianten ab. `false`: Nur die genauen IDs werden getragen                                                                                                                                                                        |
| `requires`                                                                                              | nein    | Liste von Strings                       | keine    | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                               |
| `advancement`                                                                                           | nein    | Text                                    | keiner   | Ein Fortschritt, den der Spieler haben muss, um aufzuheben, was diese Datei auflistet. Ohne ihn gilt die Datei für alle                                                                                                                                                                                              |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein    | wie bei einem Rezeptschloss             | keine    | Der Stand, den ein Spieler braucht, um aufzuheben, was diese Datei auflistet, geprüft wie bei einem Rezeptschloss. Ein Spieler, dem er fehlt, bekommt die übliche Ablehnungszeile                                                                                                                                    |

Nur IDs, keine Tags. Zweiteilige Strukturen wie Türen, hohe Pflanzen und Betten lassen sich nicht tragen, ebenso wenig geschützte Blöcke oder Blöcke mit einer Härte unter 0. Passagiere eines Mobs werden beim Aufheben abgesetzt, eine Leine wird nicht gesondert behandelt, und am Träger wird nichts gezeichnet. Getragene Daten werden bei Spiel-Upgrades nicht per Data Fixer angepasst, und ein Getragenes, dessen Block oder Mob sich nicht mehr auflösen lässt, wird mit einer Fehlerzeile im Log gelöscht. Ein schleichendes Pack-Mob mit Lager-GUI wird aufgehoben, statt dass die GUI öffnet.

## Gepaarte Türen

*herstellung, beute und handel*

`<namespace>/paired_doors/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Eine Tür, die neben einer anderen Tür mit gespiegelten Scharnieren steht, bewegt sich mit ihr. Benutzt ein Spieler eine davon, ändert ein Redstone-Signal sie oder öffnet bzw. schließt ein Mob sie, öffnet oder schließt ihr Partner sich passend, so dass sich eine Doppeltür wie eine einzige Tür verhält. Ohne Datei ändert sich nichts; ein Pack, das die Paarung zur Wahl des Spielers machen will, setzt einen `config:`-Eintrag in `requires`, wie unter Pack-Optionen beschrieben.

```json
{
  "requires": [],
  "blocks": ["minecraft:oak_door", {"block": "mypack:gate_door"}],
  "tag": ["minecraft:wooden_doors"],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Schlüssel        | Pflicht | Wert                                          | Standard | Was er macht                                                                                                                                                                                                                                                                                              |
| ---------------- | ------- | --------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | nein    | Liste von Strings                             | keine    | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie überall.                                                                                                                                                                                                                |
| `blocks`         | nein    | Liste von Block-IDs oder Objekten mit `block` | keine    | Die Türen, die diese Regel abdeckt. Nur IDs schreiben: der Blockzustand einer Tür speichert Ausrichtung, Scharnier und Offen-Zustand, nicht die Art, also lässt sich damit keine Tür herausgreifen. Eine Regel braucht `blocks`, `tag` oder `all`, sonst wird eine Fehlerzeile geloggt und sie ignoriert. |
| `tag`            | nein    | Liste von Block-Tag-IDs                       | keine    | Block-Tags, deren Türen diese Regel abdeckt. Ein Tag, das keine gültige Tag-ID ist, meldet eine Fehlerzeile und wird ausgelassen.                                                                                                                                                                         |
| `all`            | nein    | bool                                          | `false`  | `true`: jede Tür jedes Mods zählt, ohne Liste. `false`: nur die Türen auf der Liste zählen.                                                                                                                                                                                                               |
| `unlessSneaking` | nein    | bool                                          | `true`   | `true`: ein schleichender Spieler bewegt nur die Tür, die er benutzt hat. `false`: Schleichen macht keinen Unterschied.                                                                                                                                                                                   |
| `mobs`           | nein    | bool                                          | `false`  | `true`: Eine Tür, die ein Mob, ein Befehl oder fremder Modcode verändert, bewegt auch ihren Partner. `false`: Das heutige Verhalten, die Tür bewegt sich allein.                                                                                                                                          |

Zwei Türen paaren sich, wenn der Partner direkt neben der Tür steht, das gespiegelte Scharnier und dieselbe Ausrichtung hat, von derselben Regel abgedeckt wird, vor der Änderung im selben Offen-Zustand war wie die Tür und sich per Hand gleich öffnen lässt. Eine Tür, die sich nicht per Hand öffnen lässt, etwa die Eisentür, paart sich nur mit einer Tür derselben Art und folgt Redstone und Mobs, aber ein Handklick bewegt nie eine. Ein Redstone-Signal an einer der beiden bewegt beide, und ein Partner, den Redstone eingeschaltet hält, wird durch das Paar nie geschlossen. Alles, was kein Spielerklick und kein Redstone ist, gilt als Mob-Änderung, und der Partner folgt nur, wenn `mobs` wahr ist. Ein Klick bewegt den Partner nur, wenn der Spieler beide Türen nach den Claim-Regeln benutzen darf, und eine Redstone- oder Mob-Änderung nur, wenn beide Türen denselben Claim-Besitzer haben. Fake-Spieler bewegen nie ein Paar, und Falltüren und Zauntore sind nicht enthalten. Ein Laden meldet `Loaded N paired door rule(s)`, und eine Datei, die keinen registrierten Block und keinen gültigen Tag nennt, meldet eine Fehlerzeile und wird ignoriert.

## Kolbenumwandlungen

*herstellung, beute und handel*

`<namespace>/piston_conversions/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Verwandelt einen Block in einen anderen, wenn ein Kolben ihn schiebt: Der Block bewegt sich einen Schritt und landet als neuer Block. Ein Eintrag kann auch ein abgelegtes Item in ein anderes verwandeln, wenn ein geschobener Block in dessen Feld rückt. Eine Datei enthält ein Objekt oder eine Liste von Objekten, jeweils mit entweder `block` oder `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]", "maxPerPush": 1 },
  { "item": "minecraft:sugar_cane", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Schlüssel                                 | Wert                                              | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                               |
| ----------------------------------------- | ------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`                                   | Block-ID oder Objekt mit `block` und `properties` | keiner   | Der Block, den ein Schub umwandelt. Eine ID deckt jeden Zustand dieses Blocks ab; ein Objekt mit `properties` nur die Zustände mit diesen Werten. Ein unbekannter Block schreibt eine Zeile ins Log und überspringt den Eintrag. Eine 1.12.2-ID `namespace:name:meta` schreibt eine Warnung ins Log und deckt jeden Zustand des Blocks ab. Gib entweder `block` oder `item` an, nie beide. |
| `item`                                    | Item-ID                                           | keiner   | Das abgelegte Item, das ein Schub umwandelt, als `namespace:name`, mit Komponenten danach, falls nötig.                                                                                                                                                                                                                                                                                    |
| `becomes`                                 | Block-ID oder Objekt                              | keiner   | Pflicht. Bei einem `block` das, wozu er wird, mit `[property=value,...]` wenn nötig; nicht genannte Eigenschaften behalten die Standardwerte des Blocks. Bei einem `item` ein Objekt mit den Schlüsseln `item` und `count` aus [Explosionsumwandlungen](#explosionsumwandlungen).                                                                                                          |
| `minHarvestLevel`                         | Zahl                                              | keine    | Nur `block`-Einträge. Der geschobene Block muss mindestens diese Abbaustufe brauchen.                                                                                                                                                                                                                                                                                                      |
| `maxPerPush`                              | Zahl                                              | `0`      | Die höchste Anzahl Umwandlungen, die dieser Eintrag bei einem Schub macht. `0` heißt kein Limit.                                                                                                                                                                                                                                                                                           |
| `when`                                    | Objekt                                            | keine    | Die Schlüssel des [When](08-game-modes.md#when) einer Karte, geprüft dort, wo der geschobene Block landet.                                                                                                                                                                                                                                                                                 |
| `script`, `scriptFile`, `args`, `include` | wie üblich                                        | keine    | [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition). Ein wahrer Wert wandelt um; `false` oder ein Fehler lässt alles, wie es ist, und ein Fehler schreibt eine Zeile ins Log.                                                                                                                                                                                       |
| `requires`                                | Liste von Texten                                  | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie überall sonst.                                                                                                                                                                                                                                                                                            |

`item`-Einträge sowie Einträge mit `maxPerPush`, `when` oder einem Skript laufen nur auf dem Server, sodass ein Client den alten Block wandern und den neuen sieht, sobald er landet.

Nur ein Schub wandelt um: Zieht ein klebriger Kolben einen Block zurück, bleibt er, wie er ist. Eine Regel mit `properties` gewinnt gegen eine Regel für den ganzen Block, und wenn zwei Einträge denselben Block oder Zustand nennen, gewinnt der, der zuletzt gelesen wird. Wenn zwei Einträge dasselbe Item nennen, gewinnt der, der zuerst gelesen wird. Blöcke, die der Kolben bricht statt zu bewegen, etwa Blumen, werden nicht umgewandelt, und ein abgelegtes Item wandelt sich nur über einen `item`-Eintrag um. Der Block zeigt sein neues Aussehen schon beim Bewegen, und eine Welt, die mitten im Schub gespeichert wird, behält den neuen Block. Auf einem Server, dessen Spieler das Pack nicht haben, sehen sie den alten Block wandern und den neuen, sobald er landet. Jedes Neuladen beginnt ohne Regeln, sodass das Entfernen einer Datei die Umwandlung beendet. Ein Laden schreibt `Loaded N piston conversion(s)` ins Log, wobei N jeden ganzen Block und jeden einzelnen Blockzustand zählt, den die Regeln abdecken.

## Gegenstandsumwandlungen in der Welt

*herstellung, beute und handel*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

Der Pfad der Datei nennt sie nur im Log, sonst liest sie niemand, daher stapeln sich mehrere Dateien.

Ein abgelegtes Item verwandelt sich in ein anderes, entweder nachdem es eine Zeit in einer Flüssigkeit gelegen hat oder sobald Feuer ihm Schaden zufügt. Jede Datei enthält eine Umwandlung.

Eine `item_in_fluid`-Datei:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

Eine `item_in_fluid`-Datei mit mehreren Eingaben:

```json
{
  "inputs": [
    { "item": "minecraft:sand", "count": 4 },
    { "item": "minecraft:bucket", "consume": false }
  ],
  "fluid": "lava",
  "fluidConsume": true,
  "ticks": 1,
  "becomes": { "block": "minecraft:glass" }
}
```

Eine `burn_conversions`-Datei:

```json
{ "item": "minecraft:oak_log", "becomes": { "item": "minecraft:charcoal" }, "ticks": 40, "requires": ["mypack"] }
```

| Schlüssel                                 | Typ              | Standard   | Was er macht                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------- | ---------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | Item-ID          | keine      | Das abgelegte Item, das sich umwandelt, als `namespace:name`, mit NBT in geschweiften Klammern danach, falls nötig. Ein unbekanntes Item schreibt eine Zeile ins Log mit Datei und ID, und die Datei wird übersprungen. Pflicht, sofern nicht `inputs` angegeben ist.                                                |
| `inputs`                                  | Liste            | keine      | Nur `item_in_fluid`, an Stelle von `item`. Objekte mit `item`, `count` (`1`) und `consume` (`true`: die Items werden verbraucht; `false`: sie müssen nur da sein). Alle müssen im selben Blockfeld liegen.                                                                                                           |
| `fluid`                                   | Flüssigkeitsname | keine      | Nur `item_in_fluid`, Pflicht. Die Flüssigkeit, in der das Item liegen muss: `water`, `lava`, der Name der Flüssigkeit eines anderen Mods oder die ID ihres Blocks. Fließende und stehende Flüssigkeit zählen gleich. Ein Name, der zu keiner setzbaren Flüssigkeit passt, überspringt die Datei.                     |
| `fluidConsume`                            | Boolean          | `false`    | Nur `item_in_fluid`. `true`: der Flüssigkeitsblock wird durch die Umwandlung entfernt.                                                                                                                                                                                                                               |
| `ticks`                                   | Zahl             | `20` / `0` | Bei `item_in_fluid`: wie viele Spiel-Ticks (20 pro Sekunde) das Item in der Flüssigkeit bleiben muss. Verlässt es die Flüssigkeit, beginnt die Zählung von vorn. Bei `burn_conversions`: wie lange das Item Feuerschaden nehmen muss, bevor es sich umwandelt, `0` heißt sofort; es bleibt währenddessen unversehrt. |
| `becomes`                                 | Objekt           | keine      | Pflicht. Was das Item wird, mit den Schlüsseln unten.                                                                                                                                                                                                                                                                |
| `when`                                    | Objekt           | keine      | Die Schlüssel des [When](08-game-modes.md#when) einer Karte, geprüft dort, wo das Item liegt.                                                                                                                                                                                                                        |
| `script`, `scriptFile`, `args`, `include` | wie üblich       | keine      | [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition). Das Skript sieht das abgelegte Item als `entity`. Ein wahrer Wert wandelt um; `false` oder ein Fehler lässt es, wie es ist, und ein Fehler schreibt eine Zeile ins Log.                                                                  |
| `requires`                                | Liste            | keine      | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie überall sonst.                                                                                                                                                                                                                      |

| Schlüssel von `becomes` | Typ         | Standard | Was er macht                                                                                                                                         |
| ----------------------- | ----------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                  | Item-ID     | keine    | Das Ergebnis als `namespace:name`, mit NBT in geschweiften Klammern danach, wenn nötig, etwa `mod:sword{Tier:2}`. Optional mit `block` oder `fluid`. |
| `count`                 | Zahl        | `1`      | Wie viele Ergebnisse jedes eingehende Item bzw. jeder Satz von `inputs` liefert.                                                                     |
| `block`                 | Block-ID    | keine    | Nur `item_in_fluid`. Der Block, der an die Stelle der Flüssigkeit tritt. Nicht zusammen mit `fluid`.                                                 |
| `fluid`                 | Flüssigkeit | keine    | Nur `item_in_fluid`. Die Flüssigkeit, die an die Stelle der bisherigen Flüssigkeit tritt. Nicht zusammen mit `block`.                                |

Bei `block`, `fluid` oder `fluidConsume` findet jeweils eine Umwandlung statt, die je ein Exemplar jedes Eingabe-Items verbraucht, bei `inputs` jeweils `count` von jedem.

Jedes Item eines abgelegten Stapels wird umgewandelt: 16 Sand mit `count` 2 ergeben 32 Tonkugeln. Das Ergebnis nimmt den Platz des abgelegten Items ein, und was nicht in einen Stapel passt, fällt daneben als weitere Stapel. Wenn zwei Dateien dasselbe Item (in derselben Flüssigkeit) umwandeln, gewinnt die zuerst gelesene.

Eine Brandumwandlung geschieht bei jedem Feuerschaden: Lava, ein Feuerblock, eine brennende Flüssigkeit oder ein Item, das schon brennt. Das Ergebnis brennt nicht. Es liegt unbeschadet in der Lava oder im Feuer, bis es aufgehoben wird oder verschwindet, und bleibt auch nach einem Speichern und Neuladen vom Feuer unversehrt. Ein Item, dem Feuer nichts anhaben kann (etwa Netherit-Ausrüstung), wird nie brandumgewandelt, da weder Lava noch ein Feuerblock ihm schadet.

Lava zerstört ein Item innerhalb von zwei Ticks, daher braucht eine `item_in_fluid`-Datei für `lava` ein `ticks` von 1, ein Eingangsitem mit Feuerresistenz oder stattdessen eine Brandumwandlung.

Die Zeit, die ein Item in einer Flüssigkeit verbracht hat, wird mit ihm gespeichert. Beide Ordner werden bei jedem Neuladen neu gelesen. Ein Laden schreibt `Loaded N item in fluid conversion(s)` und `Loaded N burn conversion(s)` für jeden Ordner, der welche enthält, ins Log.

## Spenderverhalten

*herstellung, beute und handel*

`<namespace>/dispenser_behaviors/*.json`

Der Dateiname steht nur im Log, sonst liest ihn niemand, daher stapeln sich mehrere Dateien.

Legt fest, was ein Spender mit einem Item tut. Eine Datei enthält ein Objekt oder eine Liste von Objekten.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:oak_sapling" },
  { "item": ["mypack:dust", "#forge:dusts/redstone"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Schlüssel                                 | Typ             | Standard                   | Was er macht                                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | --------------- | -------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | Text oder Liste | keine                      | Die Items, die der Spender behandelt. Jedes ist `namespace:name`, mit NBT in geschweiften Klammern danach, falls nötig, oder `#` und ein Item-Tag. `*` wird nicht akzeptiert. Ein unbekanntes Item schreibt eine Zeile ins Log.                                                                                                                                       |
| `food`                                    | Boolean         | `false`                    | `true`: Nur Nahrungsmittel passen, und ohne `item` passt jedes Nahrungsmittel.                                                                                                                                                                                                                                                                                        |
| `action`                                  | Text            | keine                      | Eine der Aktionen unten. Eine unbekannte schreibt eine Zeile ins Log mit Datei und überspringt den Eintrag. Kann entfallen, wenn ein Skript vorhanden ist.                                                                                                                                                                                                            |
| `when`                                    | Objekt          | keine                      | Die Schlüssel des [When](08-game-modes.md#when) einer Karte, geprüft am Spender. Schlägt er fehl, wird die nächste Regel für das Item probiert, danach das Verhalten, das das Item vorher hatte.                                                                                                                                                                      |
| `script`, `scriptFile`, `args`, `include` | wie üblich      | keine                      | [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition). Das Skript sieht `world`, `pos`, `facing` (ein Name), `stack` und `rdpl`. Ein wahrer Wert heißt, dass es das Item behandelt hat und den Stapel selbst verkleinern muss. `false` oder `null` führt `action` aus. Ein fehlschlagendes Skript ändert nichts und schreibt eine Zeile ins Log. |
| `block`                                   | Block-ID        | der eigene Block des Items | Nur `place`. Der Block, der vor dem Spender platziert wird, als `namespace:name`, mit `[property=value,...]` wenn nötig. Ein unbekannter Block überspringt den Eintrag.                                                                                                                                                                                               |
| `entity`                                  | Wesen-ID        | keine                      | Nur `shoot`, Pflicht. Das Wesen, das vor dem Spender entsteht. Eine unbekannte ID oder keine überspringt den Eintrag.                                                                                                                                                                                                                                                 |
| `speed`                                   | Zahl            | `1.1`                      | Nur `shoot`. Wie schnell das Wesen den Spender verlässt.                                                                                                                                                                                                                                                                                                              |
| `inaccuracy`                              | Zahl            | `6.0`                      | Nur `shoot`. Wie weit der Schuss von geradeaus abweichen darf. `0` fliegt gerade.                                                                                                                                                                                                                                                                                     |
| `requires`                                | Liste           | keine                      | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie überall sonst.                                                                                                                                                                                                                                                                       |

| Aktion  | Was der Spender tut                                                                                                                                                                       |
| ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Wirft ein Item aus, wie Vanilla es für ein Item tut, für das es kein Verhalten hat.                                                                                                       |
| `place` | Setzt den Block vor den Spender, wenn dieser Platz ersetzbar ist, etwa Luft, und verbraucht ein Item. Sonst wirft er das Item ab.                                                         |
| `shoot` | Lässt das Wesen vor dem Spender entstehen, das in die Richtung fliegt, in die der Spender zeigt, und verbraucht ein Item.                                                                 |
| `fluid` | Setzt die Flüssigkeit des Items vor den Spender, wie bei einem gefüllten Eimer, und lässt den leeren Behälter im Slot. Ohne Flüssigkeit oder ohne ersetzbaren Platz wirft er das Item ab. |
| `none`  | Tut nichts und behält den Stapel. Der Spender spielt seinen Fehlklang.                                                                                                                    |

Der Eintrag ersetzt jedes Verhalten, das das Item hatte, auch das eigene eines Pack-Items. Passen zwei Einträge auf denselben Stapel, wird der zuletzt gelesene zuerst versucht. Eine Regel, deren Skript `false` oder `null` zurückgibt und keine `action` hat, geht an die nächste Regel weiter und dann an das Verhalten, das das Item vorher hatte. Die Regeln werden beim Serverstart geladen, und jedes Laden stellt zuerst die Verhalten des Spiels wieder her, sodass das Entfernen einer Datei sie zurückbringt. Ein Laden schreibt `Loaded N dispenser behavior(s)` ins Log.

## Explosionsumwandlungen

*herstellung, beute und handel*

`<namespace>/explosion_conversions/*.json`

Der Dateiname steht nur im Log, sonst liest ihn niemand, daher stapeln sich mehrere Dateien.

Verwandelt einen Block oder ein abgelegtes Item in ein anderes, wenn eine Explosion es erfasst. Eine Datei enthält ein Objekt oder eine Liste von Objekten, jeweils mit entweder `block` oder `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]" },
  { "item": "minecraft:raw_iron", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Schlüssel                                 | Typ                                               | Standard | Was er macht                                                                                                                                                                                                                                                                       |
| ----------------------------------------- | ------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | Block-ID oder Objekt mit `block` und `properties` | keine    | Ein Block, den die Explosion brechen würde. Eine ID deckt jeden Zustand dieses Blocks ab; ein Objekt mit `properties` nur die Zustände mit diesen Werten. Ein unbekannter Block schreibt eine Zeile ins Log und überspringt den Eintrag. Entweder `block` oder `item`, nie beides. |
| `item`                                    | Item-ID                                           | keine    | Ein abgelegtes Item, das die Explosion erfasst, als `namespace:name`, mit NBT in geschweiften Klammern danach, falls nötig. Ein unbekanntes Item schreibt eine Zeile ins Log und überspringt den Eintrag.                                                                          |
| `becomes`                                 | Block-ID/Objekt                                   | keine    | Pflicht. Bei einem `block` der Block, der an seiner Stelle bleibt, als `namespace:name`, mit `[property=value,...]` wenn nötig. Bei einem `item` ein Objekt mit den Schlüsseln unten.                                                                                              |
| `chance`                                  | Zahl                                              | `1.0`    | 0 bis 1. Die Chance, dass jeder erfasste Block oder Stapel abgelegter Items umgewandelt wird.                                                                                                                                                                                      |
| `when`                                    | Objekt                                            | keine    | Die Schlüssel des [When](08-game-modes.md#when) einer Karte, geprüft am Block oder Item.                                                                                                                                                                                           |
| `script`, `scriptFile`, `args`, `include` | wie üblich                                        | keine    | [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition). Ein wahrer Wert wandelt um; `false` oder ein Fehler lässt alles, wie es ist, und ein Fehler schreibt eine Zeile ins Log. Das Skript eines Item-Eintrags sieht das Item als `entity`.                   |
| `requires`                                | Liste                                             | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie überall sonst.                                                                                                                                                                                    |

| Schlüssel von `becomes` | Typ     | Standard | Was er macht                                                                             |
| ----------------------- | ------- | -------- | ---------------------------------------------------------------------------------------- |
| `item`                  | Item-ID | keine    | Das Ergebnis als `namespace:name`, mit NBT in geschweiften Klammern danach, falls nötig. |
| `count`                 | Zahl    | `1`      | Wie viele Ergebnisse jedes eingehende Item liefert.                                      |

Ein umgewandelter Block wird nicht gebrochen und lässt nichts fallen: Er wird an seiner Stelle zum neuen Block. Eine Regel mit `properties` gewinnt gegen eine Regel für den ganzen Block, und wenn zwei Einträge denselben Block oder Zustand nennen, gewinnt der, der zuletzt gelesen wird. Ein umgewandeltes Item nimmt den Platz des abgelegten Items ein, und die Explosion schadet ihm nicht. Jedes Item eines Stapels wird umgewandelt, und was nicht in einen Stapel passt, fällt daneben als weitere Stapel. Wenn zwei Einträge dasselbe Item nennen, gewinnt der zuerst gelesene. Nur Explosionen auf dem Server wandeln um. Jedes Neuladen beginnt ohne Regeln, sodass das Entfernen einer Datei die Umwandlung beendet. Ein Laden schreibt `Loaded N explosion conversion(s)` ins Log.

## Beute-Injektionen

*herstellung, beute und handel*

`data/<namespace>/loot_injections/*.json`

Eine Datei hier fügt Pools zu einer bestehenden Beutetabelle hinzu, ob aus Vanilla oder von einem Mod, ohne sie zu ersetzen, wie es eine Datei in `loot_tables/` tut. Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Ein injizierter Pool wird nach den Entfernungen aus [Beute entfernen](#beute-entfernen) hinzugefügt, sodass eine Entfernung ihn nie herausnimmt.

```json
{
  "target": ["minecraft:chests/simple_dungeon", "@mymod", "/minecraft:chests/village/.*/"],
  "targetType": "chest",
  "where": { "dimensions": ["overworld"] },
  "pools": [
    {
      "name": "mypack_extra",
      "rolls": 1,
      "entries": [
        { "type": "item", "name": "mypack:turnip", "weight": 3 }
      ]
    }
  ]
}
```

| Schlüssel    | Pflicht                              | Wert                       | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                   |
| ------------ | ------------------------------------ | -------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | nein                                 | Liste von Texten           | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                                                                                          |
| `target`     | ja, außer `targetType` ist angegeben | Text oder Liste von Texten | keine    | Die Tabellen, zu denen die Datei hinzufügt. Jedes Wort ist eine Tabellen-ID (ein Name ohne Namensraum bekommt `minecraft:`), `@namespace` für jede Tabelle dieses Namensraums oder `/regex/`, der gegen das ganze `namespace:path` passen muss                                                                                                                                 |
| `targetType` | ja, außer `target` ist angegeben     | Text                       | keine    | Schränkt die Tabellen nach Art ein: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`), `fishing` (`gameplay/fishing`), `gift` (`gameplay/hero_of_the_village/` und `gameplay/cat_morning_gift`), `barter` (`gameplay/piglin_bartering`) oder `archaeology` (`archaeology/`). Mit `target` zusätzlich müssen beide passen. Jeder andere Wert ignoriert die Datei |
| `pools`      | ja                                   | Liste von Pool-Objekten    | keine    | Gewöhnliche Beutetabellen-Pools, so geschrieben wie in einer Datei in `data/<namespace>/loot_tables/`. Jeder wird zu jeder Tabelle hinzugefügt, die die Datei nennt. Gib jedem injizierten Pool einen eigenen `name`, denn ein Pool, dessen Name schon in der Tabelle steht, wird geloggt und übersprungen                                                                     |
| `where`      | nein                                 | Objekt                     | keine    | `dimensions`, `environments`, `seasons`, `biomes` und `structures`. Wird jedem Pool der Datei als Bedingung hinzugefügt, sodass der Pool nur dort würfelt. Fehlt es, gilt überall                                                                                                                                                                                              |

Jede Beutetabelle kann außerdem das eigene Skript-Kriterium und die Skript-Funktion von RDPL verwenden, in einem eingefügten Pool oder überall sonst.

Das Kriterium `rdpl:script` nimmt die Schlüssel des [When](08-game-modes.md#when) einer Karte und die Skript-Schlüssel, direkt im Kriterium geschrieben. Beurteilt wird der Spieler als Töter, sonst das geplünderte Mob, sonst die Position. Ein Fehler zählt als falsch.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

Die Bedingung `rdpl:standing` nimmt `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` und `dietCount`, geprüft wie bei den Item-Sperren. Der Spieler ist der Töter, sonst der Spieler, für den die Tabelle gewürfelt wird, etwa der, der eine Truhe öffnet. Ohne Spieler schlägt die Bedingung fehl.

Die Bedingung `rdpl:where` nimmt `dimensions`, `environments`, `seasons`, `biomes` und `structures` und gilt, wenn der Ort des Drops in jedem angegebenen Schlüssel liegt. Ohne Position schlägt ein Schlüssel fehl, der eine braucht, `dimensions` und `seasons` werden aber trotzdem geprüft.

Die Funktion `rdpl:script` führt ein Skript auf dem abgelegten Stapel aus. Sie sieht `item`, `entity` (das geplünderte Mob), `player` (den Töter), `pos` und `rdpl`. Ein Item-Stapel, den sie zurückgibt, ersetzt die Beute; `false`, `null` oder ein Fehler behält sie. Sie braucht `script` oder `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Beide nehmen [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition).

- Steht `lootInjections` in der Kategorie `data` der Config auf `false`, ist der Ordner abgeschaltet. Beutetabellen sind Serverdaten, daher reicht der Server allein.
- Die Schlüssel `target` und `targetType` funktionieren bei [Beute entfernen](#beute-entfernen) genauso.
- [Beutefunktionen und -bedingungen, die RDPL hinzufügt](#beutefunktionen-und--bedingungen-die-rdpl-hinzufügt) lassen sich in einem injizierten Pool verwenden.

## Beute entfernen

*herstellung, beute und handel*

`data/<namespace>/loot_removals/*.json`

Eine Datei hier bearbeitet eine bestehende Beutetabelle, ob aus Vanilla oder von einem Mod: Sie nimmt Einträge heraus, ändert Gewicht, Anzahl oder Item eines Eintrags, passt einen Pool an oder leert die Tabelle, ohne die Tabelle zu ersetzen, wie es eine Datei in `data/<namespace>/loot_tables/` tut. Eine Datei kann mit `target` und `targetType` (dieselben Schlüssel wie bei [Beute-Injektionen](#beute-injektionen)) mehrere Tabellen nennen, und mehrere Dateien für dieselbe Tabelle werden alle angewendet.

```json
{
  "target": "minecraft:chests/simple_dungeon",
  "entries": [
    { "pool": "main", "entry": "minecraft:saddle" },
    { "pool": "main", "item": "minecraft:golden_apple", "set": { "weight": 1, "quality": 0, "count": { "min": 1, "max": 2 } } }
  ],
  "items": [
    "minecraft:golden_apple",
    { "id": "minecraft:diamond_sword", "enchanted": true, "not": { "nbt": { "display": { "Name": "Keepsake" } } } }
  ],
  "pools": [
    { "pool": "main", "rolls": { "min": 1, "max": 3 }, "bonusRolls": 0, "conditions": [], "functions": [] }
  ],
  "replace": { "minecraft:saddle": "minecraft:lead" }
}
```

```json
{ "targetType": "entity", "target": "@nyx", "clear": true }
```

| Schlüssel    | Typ                                                           | Bedeutung                                                                                                                                                                                                                                                       |
| ------------ | ------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | Liste von Texten                                              | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                           |
| `target`     | Text oder Liste von Texten                                    | Die Tabellen, die die Datei bearbeitet: eine Tabellen-ID (ein Name ohne Namensraum bekommt `minecraft:`), `@namespace` für jede Tabelle dieses Namensraums oder `/regex/`, der gegen das ganze `namespace:path` passt. Nötig, außer `targetType` ist angegeben. |
| `targetType` | Text                                                          | `chest`, `block`, `entity`, `fishing`, `gift`, `barter` oder `archaeology`: nur Tabellen dieser Art. Mit `target` zusätzlich müssen beide passen. Jeder andere Wert ignoriert die Datei.                                                                        |
| `clear`      | boolean, Standard `false`                                     | `true` entfernt jeden Pool. Die Tabelle bleibt leer, und jeder andere Schlüssel wird ignoriert. `false`: Die Pools bleiben, wie sie geschrieben sind.                                                                                                           |
| `entries`    | Array aus `{pool, entry}` oder `{pool, item oder entry, set}` | `{pool, entry}` entfernt den Eintrag namens `entry` aus dem Pool namens `pool`. Ein Objekt mit `set` bearbeitet stattdessen Einträge, siehe unten.                                                                                                              |
| `items`      | Array aus Item-IDs oder Item-Objekten                         | Entfernt jeden Eintrag dieses Items in jedem Pool, auch innerhalb von `alternatives`, `group` und `sequence`. Ein Objekt prüft das Item genauer, siehe unten.                                                                                                   |
| `pools`      | Array aus Objekten                                            | Ändert einen Pool an Ort und Stelle, siehe unten.                                                                                                                                                                                                               |
| `replace`    | Objekt, Item-ID zu Item-ID                                    | Jeder oberste Item-Eintrag des ersten Items gibt in jedem Pool stattdessen das zweite. Gewicht, Qualität, Funktionen und Bedingungen bleiben.                                                                                                                   |

Ein `items`-Objekt nimmt diese Schlüssel, und ein Eintrag, der keinen davon prüft, wird ignoriert:

| Schlüssel              | Wert                              | Was geprüft wird                                                                                                                                                                           |
| ---------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `id`                   | Item-ID                           | Das Item ist dieses                                                                                                                                                                        |
| `enchanted`, `damaged` | Wahrheitswert                     | Der Stapel ist verzaubert oder beschädigt, oder er ist es nicht                                                                                                                            |
| `nbt` oder `component` | Objekt oder NBT-Text              | Der Stapel trägt diese Tags, als Teiltreffer. `component` ist ein Alias von `nbt`: Beide Schlüssel bedeuten auf dieser Version dasselbe, und wenn beide stehen, wird der Eintrag ignoriert |
| `allOf`, `anyOf`       | nicht leere Liste von Item-Formen | Alle bzw. mindestens eine der Formen trifft zu. Eine Form ist eine Item-ID oder ein Objekt mit diesen Schlüsseln                                                                           |
| `not`                  | eine Item-Form                    | Die Form trifft nicht zu                                                                                                                                                                   |

Ein `entries`-Objekt mit `set` ändert die Einträge, die es findet, und entfernt nichts. Es braucht genau eines von `item` (jeder Item-Eintrag dieses Items) oder `entry` (der Eintrag dieses Namens), und `pool` ist optional; fehlt es, gilt jeder Pool:

| Schlüssel (in `set`) | Wert                             | Was er macht                                                                                                                                                      |
| -------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`             | ganze Zahl, 0 bis 1000000        | Das Gewicht des Eintrags                                                                                                                                          |
| `quality`            | ganze Zahl, -1000000 bis 1000000 | Die Qualität des Eintrags                                                                                                                                         |
| `count`              | Zahl oder `{min, max}`           | Eine Funktion `set_count`, die nach den eigenen Funktionen des Eintrags hinzugefügt wird. Ein Eintrag, der kein Item-Eintrag ist, ignoriert sie mit einer Warnung |

Ein `pools`-Objekt braucht `pool` und mindestens einen der anderen Schlüssel:

| Schlüssel    | Wert                       | Was er macht                                                                                          |
| ------------ | -------------------------- | ----------------------------------------------------------------------------------------------------- |
| `pool`       | Pool-Name                  | Der zu ändernde Pool, gefunden wie bei `entries`                                                      |
| `rolls`      | Zahl oder `{min, max}`     | Ersetzt die Würfe des Pools                                                                           |
| `bonusRolls` | Zahl oder `{min, max}`     | Ersetzt die Bonuswürfe des Pools                                                                      |
| `conditions` | Liste von Beutebedingungen | Ersetzt jede Bedingung des Pools, sodass `[]` ihn ohne lässt                                          |
| `functions`  | Liste von Beutefunktionen  | Wird an die eigenen Funktionen des Pools angehängt, nach den Funktionen jedes Item-Eintrags des Pools |

- `pool` passt zuerst auf den Namen eines Pools. Hat kein Pool diesen Namen, bezeichnet `main` den ersten Pool und `pool<N>` den Pool am Index N, gezählt ab 0.
- Einträge haben keine Namen, daher passt `entry` auf das, was ein Eintrag ergibt: eine Item-ID, eine Tag-ID oder eine Loot-Table-ID. Ein Pack, das einen Eintrag über einen eigenen `entryName` benennt, muss stattdessen die Item-ID nutzen.
- Eine einfache `items`-ID ignoriert die Funktionen eines Eintrags und entfernt ihn daher unabhängig von Anzahl, Schaden oder NBT, die er ergeben würde. Ein `items`-Objekt, das `enchanted`, `damaged` oder `nbt` prüft, kann nur am Stapel beurteilt werden, den eine Tabelle würfelt; es entfernt daher passende Stapel aus dem, was die Tabelle liefert, statt den Eintrag zu entfernen. Ein `tag`-Eintrag, der das Item ergeben würde, bleibt, also den Tag in `entry` nennen.
- `replace` behält die Funktionen jedes Eintrags.
- In einer Datei ist die Reihenfolge `entries`-Entfernungen, `items`, `replace`, `entries` mit `set`, dann `pools`.
- Ein `alternatives`-, `group`- oder `sequence`-Eintrag ohne Kinder wird ebenfalls entfernt.
- Entfernungen laufen vor `loot_injections`, daher wird ein eingefügter Pool nie entfernt. Ein Mod, der nach RDPL zur Tabelle hinzufügt, behält, was er hinzugefügt hat.
- Ein Pool, Eintrag oder Item ohne Treffer ist eine Warnung in `rdpl.log`, damit ein Pack weiterläuft, wenn ein Mod entfernt wird.
- Steht `lootRemovals` in der Config auf `false`, sind sie abgeschaltet. Beutetabellen sind Serverdaten, daher reicht der Server allein.
- Eine Tabelle kann nicht entfernen, was ein Mob aus seiner Ausrüstung fallen lässt (Bogen oder Schwert eines Skeletts); [Mob-Beute](#mob-beute) entfernt nach Item, egal woher es kommt.

## Beutefunktionen und -bedingungen, die RDPL hinzufügt

*herstellung, beute und handel*

Neben den eigenen Beutefunktionen und -bedingungen von Vanilla stellt RDPL zwei weitere bereit. Sie sind in einer Beutetabelle unter `data/<namespace>/loot_tables/` nutzbar oder in einem Pool einer Datei `loot_injections/` oder `loot_removals/`.

```json
{
  "pools": [
    {
      "name": "mypack_bow_only",
      "rolls": 1,
      "conditions": [
        { "condition": "minecraft:entity_properties", "entity": "this", "predicate": { "slots": { "weapon.mainhand": { "items": ["minecraft:bow"] } } } }
      ],
      "entries": [
        { "type": "minecraft:item", "name": "mypack:turnip",
          "functions": [ { "function": "minecraft:toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
      ]
    }
  ]
}
```

| Name                        | Schlüssel                             | Wert                                   | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| --------------------------- | ------------------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minecraft:toggle_tooltips` | `toggles`                             | Objekt aus Tooltip-ID zu Wahrheitswert | Eine Beutefunktion. `true` zeigt diesen Teil des Item-Tooltips, `false` blendet ihn aus, indem sie die `HideFlags` des Items ändert. Die IDs sind `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents` und `minecraft:jukebox_playable`, die sich eine Markierung teilen. Eine andere ID wird ignoriert, mit einer Warnung |
| `slots`                     | Objekt aus Slot-Name zu Item-Prädikat | Objekt                                 | Ein Teil des `predicate` einer `entity_properties`-Bedingung. Erfüllt, wenn für jeden genannten Slot-Namen mindestens ein Slot dieses Namens ein Item hält, das zum Prädikat passt. Ein unbekannter oder nicht unterstützter Slot-Name lässt die Tabelle nicht lesbar werden                                                                                                                                                                                                                      |

## Zuchtnahrung

*kreaturen und gefahren*

`<namespace>/breeding/*.json`

Der Dateiname ist frei wählbar, nur der Ordner wird gelesen, und mehrere Dateien addieren sich.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye"], "temptSpeed": 1.2 }
  ]
}
```

| Schlüssel    | Pflicht | Wert               | Standard | Was er macht                                                                |
| ------------ | ------- | ------------------ | -------- | --------------------------------------------------------------------------- |
| `entity`     | ja      | Entity-ID          | keine    | Das Tier, über seine genaue ID. Unterklassen werden nicht erkannt           |
| `items`      | ja      | Liste von Item-IDs | keine    | Die Futtermittel                                                            |
| `temptSpeed` | nein    | Zahl               | `1.0`    | Wie schnell das Tier einem Spieler folgt, der einen dieser Gegenstände hält |

Diese kommen zu dem hinzu, was das Tier schon annimmt. Sie füttern das Tier so, wie sein eigenes Futter es tut: Ein Rechtsklick bringt ein erwachsenes Tier in Liebe und beschleunigt ein Jungtier. Pferde, Esel, Maultiere und Lamas müssen gezähmt und ausgewachsen sein, wie bei einer goldenen Karotte, und das Futter heilt oder lässt kein Fohlen wachsen. Ein Tier, das schon seinem eigenen Futter folgt, folgt auch einem Spieler, der diese Gegenstände hält, mit `temptSpeed`; andere beginnen nicht, zu folgen. Ein modifiziertes Tier funktioniert über seine ID, sofern seine eigene Klasse sein Futter nicht selbst bestimmt.

## Mob-Beute

*herstellung, beute und handel*

`<namespace>/mob_drops/*.json`

Eine Datei hier ändert, was benannte Mobs beim Sterben fallen lassen: Sie nimmt Items aus den Drops, egal wie sie dorthin kamen (die Beutetabelle oder getragene und gehaltene Ausrüstung), und fügt Stapel hinzu, optional abhängig davon, was der Killer hält oder welcher Schaden den Mob getötet hat. Sie wirkt auf jeden Mob, vanilla oder aus einem anderen Mod, was das `dropChance` einer Entity-Variante nicht kann. Mehrere Dateien stapeln sich. Zuerst laufen alle Entfernungen, dann jedes Hinzufügen in Dateireihenfolge, sodass eine `unlessDropped`-Prüfung die Hinzufügungen davor sieht.

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:wither_skeleton_skull", "killerHolds": ["mypack:blade"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:wither_skeleton_skull"] },
    { "item": "mypack:fragment", "count": { "min": 1, "max": 2 }, "chance": 0.5, "unlessDropped": ["minecraft:wither_skeleton_skull"] }
  ]
}
```

Ein Eintrag kann einen Drop gegen einen anderen tauschen, und ein Hinzufügen kann von einem schon vorhandenen Drop abhängen, Erfahrung geben oder das Glück des Killers verlangen:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow": "mypack:flint_arrow" },
  "adds": [
    { "item": "mypack:marrow", "ifDropped": ["mypack:old_bone"], "luckAtLeast": 1 },
    { "experience": "3-6", "playerOnly": true, "luckAtMost": 0 }
  ]
}
```

Eine Mob-Datei kann den Mob mit einem `when`-Skript beurteilen, und ein Eintrag kann ein eigenes Skript mit einem Argument ausführen:

```json
{
  "entities": ["minecraft:zombie"],
  "when": { "dimensions": ["overworld"], "scriptFile": "scripts/night_only.js" },
  "adds": [
    { "item": "mypack:coin", "count": 1, "scriptFile": "scripts/coin.js", "args": { "value": 5 }, "include": ["scripts/common.js"] }
  ]
}
```

| Schlüssel                                                                                                      | Pflicht                    | Wert                                            | Standard | Was er macht                                                                                                                                                                                                                                                                                          |
| -------------------------------------------------------------------------------------------------------------- | -------------------------- | ----------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                     | ja                         | Liste von Entity-IDs oder Arten                 |          | Die Mobs, für die die Datei gilt, per Registry-ID oder per Art (`#monster`, `#creature`, `#ambient`, `#water_creature`)                                                                                                                                                                               |
| `strip`                                                                                                        | nein                       | Liste von Item-IDs oder `#tag`                  | keiner   | Wird aus den Drops dieser Mobs entfernt                                                                                                                                                                                                                                                               |
| `stripTagged`                                                                                                  | nein                       | Wahrheitswert                                   | `false`  | `true`: Ein Stapel mit anderem NBT als Schaden (verzaubert, benannt) wird wie bei `strip` aus den Drops entfernt. `false`: Er bleibt erhalten                                                                                                                                                         |
| `except`                                                                                                       | nein                       | Liste von Entitätsnamen, Arten, Teams oder Tags | keine    | Mobs, die die Datei auslässt, auch wenn `entities` sie nennt, in denselben Formen                                                                                                                                                                                                                     |
| `requires`                                                                                                     | nein                       | Liste von Texten                                | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                 |
| `includeVariants`                                                                                              | nein                       | boolean                                         | `false`  | `true`: Eine Entitätsvariante zählt auch als die Entität, auf der sie beruht, sodass eine Variante von `minecraft:zombie` die Regel nimmt, die für den Zombie aufgeführt ist. `false`: Nur die genaue ID zählt                                                                                        |
| `replace`                                                                                                      | nein                       | Objekt, Item-ID zu Item-ID                      | keiner   | Jeder Drop des ersten Items wird zum zweiten Item und behält seine Anzahl, aber nicht das NBT des alten Stapels. Läuft nach `strip` und vor `adds`. Eine Datei mit `replace` allein ist gültig                                                                                                        |
| `when`                                                                                                         | nein                       | Objekt                                          | keine    | Beurteilt den Mob dort, wo er steht: die Welt-Schlüssel wie bei `where`, dazu `script`, das den Mob als `entity` sieht. Schlüssel, die einen Spieler brauchen, etwa `advancement` oder ein Stand, werden bei einem Mob nicht geprüft. Ein Mob, der sie nicht erfüllt, wird von der Datei übersprungen |
| `ranks`                                                                                                        | nein                       | Liste von Rangnamen                             | beliebig | Die Datei gilt nur für einen Mob eines dieser [Ränge](05-creatures-and-hazards.md#mob-ränge). Fehlt die Angabe, gilt sie für jeden Mob, mit oder ohne Rang                                                                                                                                            |
| `where`                                                                                                        | nein                       | Objekt                                          | keine    | `dimensions`, `environments`, `seasons`, `biomes` und `structures`, geprüft am Mob. Fehlt die Angabe, gilt es überall. Auch in einem Eintrag erlaubt                                                                                                                                                  |
| `adds`                                                                                                         | nein                       | Liste von Objekten                              | keiner   | Stapel, die zu den Drops hinzukommen                                                                                                                                                                                                                                                                  |
| `adds[].item`                                                                                                  | ja, außer bei `experience` | Item-ID                                         |          | Was hinzukommt                                                                                                                                                                                                                                                                                        |
| `adds[].count`                                                                                                 | nein                       | ganze Zahl oder `{min, max}`                    | `1`      | Stapelgröße                                                                                                                                                                                                                                                                                           |
| `adds[].chance`                                                                                                | nein                       | Zahl von 0 bis 1                                | `1.0`    | Wird einmal pro Kill gewürfelt                                                                                                                                                                                                                                                                        |
| `adds[].killerHolds`                                                                                           | nein                       | Liste von Item-IDs oder `#tag`                  | keiner   | Die Haupthand des Killers hält eines davon                                                                                                                                                                                                                                                            |
| `adds[].damageTypes`                                                                                           | nein                       | Liste von Schadenstyp-IDs                       | keiner   | Der tödliche Schaden ist einer davon. Ein Name ohne Namensraum heißt `minecraft:`, also ist `fireworks` Feuerwerksschaden, und Schadenstypen aus Mods passen auch                                                                                                                                     |
| `adds[].requireAll`                                                                                            | nein                       | boolean                                         | `false`  | `true`: Jeder angegebene Eintrag muss zutreffen. `false`: Es reicht entweder `killerHolds` oder `damageTypes`. Ohne beides gilt das Hinzufügen immer                                                                                                                                                  |
| `adds[].unlessDropped`                                                                                         | nein                       | Liste von Item-IDs oder `#tag`                  | keiner   | Überspringt das Hinzufügen, wenn die Drops, auch frühere Hinzufügungen, schon eines davon enthalten                                                                                                                                                                                                   |
| `adds[].killerWears`                                                                                           | nein                       | Liste von Item-IDs oder `#tag`                  | keine    | Der Tötende, ein Spieler, trägt eines davon in einem Rüstungsslot oder einem Curios-Slot. Kommt zu `killerHolds` hinzu: beides muss zutreffen                                                                                                                                                         |
| `adds[].advancement`                                                                                           | nein                       | `namespace:path`                                | keine    | Der Eintrag gilt nur, wenn ein Spieler den Mob getötet hat und diesen Fortschritt besitzt                                                                                                                                                                                                             |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein                       | wie bei einem Rezeptschloss                     | keine    | Der Stand, den der tötende Spieler braucht, geprüft wie bei einem Rezeptschloss. Ein Tod durch etwas anderes als einen Spieler trifft nie darauf                                                                                                                                                      |
| `adds[].ifDropped`                                                                                             | nein                       | Liste von Item-IDs                              | keiner   | Der Eintrag gilt nur, wenn die Drops, auch frühere Hinzufügungen, mindestens eines davon enthalten                                                                                                                                                                                                    |
| `adds[].experience`                                                                                            | nein                       | Zahl oder `niedrig-hoch`                        | keiner   | Erfahrungskugeln, die beim Mob entstehen, wenn der Eintrag gilt, gleichmäßig innerhalb der Spanne gewürfelt. Ohne `item` gibt der Eintrag nur die Erfahrung. `chance`, die Tod-Bedingungen und `runs` gelten wie bei einem Item. `count` und `looting` ändern nur das Item                            |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | nein                       | Fließkommazahl                                  | keiner   | Das Glücksattribut des tötenden Spielers muss mindestens oder höchstens diesen Wert haben. Ein Tod durch etwas anderes als einen Spieler trifft nie darauf                                                                                                                                            |
| `adds[].runs`                                                                                                  | nein                       | Funktions-ID                                    | keine    | Eine Funktion, die jedes Mal läuft, wenn der Eintrag gilt, als der tötende Spieler, oder am Mob, wenn kein Spieler ihn getötet hat                                                                                                                                                                    |
| `adds[].script`                                                                                                | nein                       | Text                                            | keine    | Inline-Skripttext anstelle von `adds[].scriptFile`, nie beides. Er sieht `entity`, den Mob, mit `drops` daneben. `"cancel"` als Rückgabe leert die Drops des Mobs                                                                                                                                     |
| `adds[].scriptFile`                                                                                            | nein                       | `scripts/<name>.js`                             | keine    | Eine Skriptdatei, die wie `adds[].script` läuft, an seiner Stelle                                                                                                                                                                                                                                     |
| `adds[].args`                                                                                                  | nein                       | Objekt                                          | keine    | Die Werte, die das Skript als `args` liest. Ein Wert, der kein Objekt ist, wird ins Log geschrieben und ignoriert                                                                                                                                                                                     |
| `adds[].include`                                                                                               | nein                       | `scripts/<name>.js` oder eine Liste davon       | keine    | Skriptdateien, die zuerst laufen, im selben Gültigkeitsbereich wie das Skript                                                                                                                                                                                                                         |
| `adds[].looting`                                                                                               | nein                       | int                                             | `0`      | Zusätzliche Items für jede Stufe der Plünderung an der Waffe des Tötenden                                                                                                                                                                                                                             |
| `adds[].playerOnly`                                                                                            | nein                       | boolean                                         | `false`  | `true`: Der Eintrag gilt nur, wenn ein Spieler den Mob getötet hat, sodass ein Tod durch `/kill`, Feuer oder einen anderen Mob nichts hinzufügt                                                                                                                                                       |

Mobs lassen getragene und gehaltene Ausrüstung nur fallen, wenn ein Spieler sie getötet hat oder die Drop-Chance des Items über 1 liegt, daher zeigt sich eine Entfernung von Ausrüstung nur bei einem solchen Kill. `mobDrops` in der Config-Kategorie `data` schaltet den Ordner ab. Drops sind Serverdaten, daher reicht der Server allein.

Eine Datei kann außerdem ein eigenes `script` oder `scriptFile` tragen, das nach dem Entfernen und Hinzufügen läuft. Ein Skript dort, das `"cancel"` zurückgibt, leert alle Drops dieses Mobs. Der gesamte Skriptvertrag steht unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition).

## Spielerbeute

*herstellung, beute und handel*

`<namespace>/player_loot/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Das Spiel gibt Spielern keine eigene Beutetabelle: Beim Tod fällt nur das Inventar, und es gibt keinen Tabellennamen, den ein Pack überschreiben könnte. RDPL ergänzt eine, die beim Tod eines Spielers ausgewürfelt wird:

```json
{
  "table": "mypack:entities/player",
  "mode": "add",
  "rollOnKeepInventory": false,
  "dropLoose": false
}
```

Ein Eintrag kann ein Skript allein sein, ohne Tabelle, und er bekommt seine Argumente und Einbindungen wie jedes andere Skript:

```json
{
  "scriptFile": "scripts/death_toll.js",
  "args": { "toll": 5 },
  "include": ["scripts/common.js"]
}
```

| Schlüssel             | Pflicht                | Wert                                      | Standard | Was er macht                                                                                                                                                                                 |
| --------------------- | ---------------------- | ----------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `table`               | nein, mit einem Skript | Tabellenname                              |          | Die Beutetabelle, die beim Tod eines Spielers ausgewürfelt wird                                                                                                                              |
| `mode`                | nein                   | `add` oder `replace`                      | `add`    | Ob die Items der Tabelle zum Inventar dazukommen oder an dessen Stelle treten                                                                                                                |
| `rollOnKeepInventory` | nein                   | boolean                                   | `false`  | Ob die Tabelle bei einem Tod überhaupt ausgewürfelt wird, der das Inventar behalten hat: `true` wird sie ausgewürfelt, `false` nicht                                                         |
| `script`              | nein                   | Text                                      | keine    | Inline-Skripttext anstelle von `scriptFile`, nie beides. Er sieht den sterbenden Spieler als `entity`, mit `drops` daneben. `"cancel"` als Rückgabe leert die Drops dieses Todes             |
| `scriptFile`          | nein                   | `scripts/<name>.js`                       | keine    | Eine Skriptdatei, die wie `script` läuft, an seiner Stelle                                                                                                                                   |
| `args`                | nein                   | Objekt                                    | keine    | Die Werte, die das Skript als `args` liest. Ein Wert, der kein Objekt ist, wird ins Log geschrieben und ignoriert                                                                            |
| `include`             | nein                   | `scripts/<name>.js` oder eine Liste davon | keine    | Skriptdateien, die zuerst laufen, im selben Gültigkeitsbereich wie das Skript                                                                                                                |
| `when`                | nein                   | Objekt                                    | keine    | Beurteilt den sterbenden Spieler: dieselben Schlüssel wie das `when` einer Karte, dazu `script`, das den sterbenden Spieler als `player` sieht. Hält den Eintrag zurück, wenn es fehlschlägt |
| `dropLoose`           | nein                   | boolean                                   | `false`  | Ob die Items direkt auf den Boden gelegt werden, statt zu den Todesdrops zu kommen. `true`: Sie werden direkt abgelegt. `false`: Sie kommen zu den Todesdrops                                |
| `where`               | nein                   | Objekt                                    | keine    | `dimensions`, `environments`, `seasons`, `biomes` und `structures` wie bei der Bedingung `rdpl:where` unten, geprüft dort, wo der Spieler starb. Fehlt die Angabe, gilt es überall           |

`add` legt die Items der Tabelle neben die Inventardrops, die Wahl für Kopfgelder auf einen Kill. `replace` verwirft das Inventar, und es fällt nur, was die Tabelle auswürfelt. Er verwirft aber nie einen [seelengebundenen](#seelengebundene-gegenstände) Gegenstand.

Steht `rollOnKeepInventory` auf `false`, würfeln Tode unter `keepInventory` (und Tode im Zuschauermodus, die das Inventar immer behalten) nichts. Auf `true` gesetzt hält es den Tod auch auf Keep-Inventory-Welten teuer.

Mehrere Dateien stapeln sich, jede wird für sich entschieden. Ist ein zutreffender Eintrag `replace`, wird das Inventar einmal geleert, bevor gewürfelt wird, ein `add`-Eintrag daneben landet trotzdem.

Die Tabelle ist eine gewöhnliche Beutetabelle, über ihren Namen gesucht: Sie kann im Pack unter `loot_tables/entities/player.json` liegen, eine beliebige Vanilla- oder Mod-Tabelle sein und wird von `loot_injections` erreicht. Beutekontext: Der sterbende Spieler ist die erbeutete Entity, der Täter (falls vorhanden) der tötende Spieler, die Schadensquelle ist gesetzt, `killed_by_player`, `entity_properties`, `random_chance_with_looting` und der Rest verhalten sich also normal.

Eine Beutefunktion bringt RDPL selbst mit, nutzbar in jeder Tabelle mit einem geplünderten Wesen: `rdpl:killed_name` benennt das Item nach dem Opfer. `format` formt den Anzeigenamen (`%s` ist das Opfer, ohne Angabe nur der Name), `tag` schreibt stattdessen den bloßen Namen in einen NBT-Schlüssel für Items, die ihn selbst auslesen.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

**Grab-Mods.** Die gewürfelten Items kommen zu den normalen Todesdrops, bevor ein Grab-Mod sie liest, und landen darum mit allem anderen im Grab (`replace` legt den Tabelleninhalt statt des Inventars ins Grab). Keine Einrichtung nötig.

`dropLoose` umgeht die Dropliste vollständig: Die Items werden direkt in die Welt gesetzt, Grab-Mods sehen sie nie; das Inventar wandert ins Grab, die Items der Tabelle liegen für den Täter auf dem Boden. Die Einstellung für Beute, die dem Täter gehört statt dem Grab des Opfers. Ohne Grab-Mod ändert sie wenig. Vorbehalt: Die Items existieren, bevor irgendetwas nachgelagert die Drops noch abbrechen könnte, ein Eintrag, der einen abgebrochenen Tod nicht überleben darf, lässt sie besser aus.

Ein Skripteintrag läuft nach seiner Tabelle, sofern er eine hat, und ein Skript, das `"cancel"` zurückgibt, leert die Drops dieses Todes, wie bei einem Mob-Drop. Der ganze Skriptvertrag steht unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition).

Setz `playerLoot` in der Config-Kategorie `data` auf `false`, um den Ordner ganz abzuschalten.

## Seelengebundene Gegenstände

*herstellung, beute und handel*

`<namespace>/soulbound/*.json`

Den Dateinamen wählst du frei, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich. Jede Datei setzt eine Markierung: genau eines von `enchantment`, `items` oder `nbt` gehört hinein, und eine Datei ohne oder mit mehr als einem wird protokolliert und übersprungen. Ein markierter Stapel bleibt nach den unten stehenden Schlüsseln über Tod und Respawn beim Spieler.

```json
{
  "enchantment": "mypack:binding_soul",
  "loseChance": 0.25,
  "rollOnKeepInventory": false,
  "graves": "player",
  "loseFirst": false,
  "keepVanishing": false,
  "tooltip": "Soulbound"
}
```

```json
{ "items": ["minecraft:elytra", "mypack:ruby_blade"], "tooltip": "mypack.tooltip.bound" }
```

```json
{ "nbt": "mypack_soulbound", "loseChance": 0.1 }
```

| Schlüssel                                                                   | Pflicht          | Wert                         | Standard                                          | Was es tut                                                                                                                                                                                                                                                                                                          |
| --------------------------------------------------------------------------- | ---------------- | ---------------------------- | ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment`                                                               | eines von dreien | Verzauberungs-ID             |                                                   | Jede registrierte Verzauberung: eine aus dem Pack, aus Vanilla oder von einem anderen Mod. Ein Stapel mit der Verzauberung ab Stufe 1 wird markiert. Eine unbekannte ID wird einmal protokolliert, und die Datei wird zur Nutzungszeit übersprungen                                                                 |
| `items`                                                                     | eines von dreien | Liste von Item-IDs           |                                                   | Markiert, egal welche Tags er trägt. Auf 1.12.2 funktionieren `:meta` und `:*` nach der ID, wie bei `tooltips`; auf den modernen Versionen die nackte ID                                                                                                                                                            |
| `nbt`                                                                       | eines von dreien | Tag-Name                     |                                                   | Markiert, wenn der eigene Root-Tag des Stapels diesen Boolean als wahr enthält. Auf 1.21 und höher ist das die Custom Data des Stapels                                                                                                                                                                              |
| `loseChance`                                                                | nein             | 0 bis 1                      | `0`                                               | Chance pro Tod, dass die Markierung verloren geht: eine Stufe bei `enchantment` (die letzte Stufe entfernt die Verzauberung), das Flag bei `nbt`. `items`-Markierungen können nicht verloren gehen, der Schlüssel wird dort mit einer Logzeile ignoriert. 0 heißt nie, 1 immer, Zwischenwerte werden nicht gerundet |
| `rollOnKeepInventory`                                                       | nein             | Boolean                      | `false`                                           | Ob die Chance bei einem Tod gewürfelt wird, der das Inventar behalten hat (Regel keepInventory oder Zuschauer): `true` würfelt sie, `false` überspringt sie. Gleicher Name und gleicher Standard wie bei `player_loot`                                                                                              |
| `graves`                                                                    | nein             | `player` oder `grave`        | `player`                                          | `player`: Der Gegenstand kommt nie in die Dropliste, also sieht ihn kein Grab-Mod. `grave`: Er wandert mit den Drops; ein Grab-Mod, der ihn nimmt oder entfernt, behält ihn, sonst kommt er zum Spieler zurück                                                                                                      |
| `loseFirst`                                                                 | nein             | Boolean                      | `false`                                           | `false`: Der Gegenstand kehrt bei diesem Tod zurück und kommt ohne die verlorene Markierung wieder. `true`: Der Wurf kommt zuerst, und ein Gegenstand, der seine ganze Markierung verloren hat, fällt wie jeder andere Gegenstand                                                                                   |
| `keepVanishing`                                                             | nein             | Boolean                      | `false`                                           | `false`: Ein Gegenstand mit Fluch der Vergänglichkeit verschwindet weiterhin wie in Vanilla. `true`: Die Markierung gewinnt                                                                                                                                                                                         |
| `baubles`                                                                   | nein             | Boolean                      | `false`                                           | `true`: Ein markierter Gegenstand, der in einem Curios-Slot getragen wird, bleibt ebenfalls erhalten und kehrt beim Respawn in denselben Slot zurück, wenn er frei ist. Auf dieser Version heißen die Slots Curios-Slots, die 1.12.2 Baubles nennt. Braucht Curios; ohne es bewirkt der Schlüssel nichts            |
| `tooltip`                                                                   | nein             | Lang-Schlüssel oder Klartext | `rdpl.tooltip.soulbound` (liest „Seelengebunden“) | Die angezeigte Zeile. Ein leerer String zeigt keine. Ein Lang-Schlüssel, wenn eine geladene Lang-Datei ihn hat, sonst Klartext, wie bei `tooltips`                                                                                                                                                                  |
| `advancement`                                                               | nein             | `namespace:path`             | keine                                             | Der Fortschritt, den der sterbende Spieler braucht, damit diese Markierung etwas behält. Ohne ihn gilt die Markierung nicht für diesen Spieler                                                                                                                                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | nein             | wie bei einem Rezeptschloss  | keine                                             | Der Stand, den der sterbende Spieler braucht, damit diese Markierung etwas behält, geprüft wie bei einem Rezeptschloss. `tag` nimmt einen Namen oder eine Liste. Eine Markierung, die für den Spieler nicht gilt, markiert bei diesem Tod nichts                                                                    |

Ein Stapel, der mehrere Einträge trifft, ist markiert, sobald einer davon passt. `graves` ist `player`, wenn ein passender Eintrag das so sagt; jeder passende Eintrag `enchantment` oder `nbt` würfelt seine eigene Chance, und pro verschiedenem, nicht leerem `tooltip` erscheint eine Zeile.

**Beim Tod.** Ein markierter Gegenstand wird zu Beginn des Todes aus dem Inventar genommen, bevor ein anderer Mod oder die Dropliste ihn liest. Im Modus `player` bleibt er aus den Drops heraus, sieht also kein Grab-Mod, und kehrt beim Respawn zum Spieler zurück. Im Modus `grave` geht er mit den Drops: Ein Grab-Mod, der ihn nimmt, behält ihn, und sonst kommt er beim Respawn zurück. Bricht ein anderer Mod den Tod ab, wie ein Totem-Effekt es tut, kommen alle herausgenommenen Gegenstände zurück ins Inventar.

**keepInventory und Zuschauer.** Vanilla behält bei diesen Toden das ganze Inventar, also wird nichts herausgenommen. Eine Chance wird nur gewürfelt, wenn `rollOnKeepInventory` true ist, dieselbe Regel, der `player_loot` folgt.

**Ersetzen.** Eine Tabelle aus `player_loot` im Modus `replace` verwirft nie einen seelengebundenen Gegenstand.

**Vanishing.** Vanilla zerstört einen Gegenstand mit Fluch der Vergänglichkeit, bevor die Drops existieren. Darum nimmt ein Gegenstand mit diesem Fluch und `keepVanishing` true immer den Modus `player`. Bei `keepVanishing` false verschwindet er wie in Vanilla.

**Was nicht erreicht wird.** Nur das Vanilla-Inventar wird gelesen. Gegenstände in Curios-Slots und anderen Mod-Slots werden nicht erreicht.

**Config.** Setz `soulbound` in der Config-Kategorie `data` auf `false`, um das Feature abzuschalten: Keine Datei wird gelesen, nichts wird behalten und kein Tooltip angezeigt. Der Tooltip ist auch aus, wenn `vanillaClients` auf `true` steht. Markierungen funktionieren auch allein auf dem Server mit reinen Vanilla-Clients; der Tooltip braucht den Mod auf dem Client.

## Nahrungsvielfalt

*herstellung, beute und handel*

`<namespace>/diets/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und es zählt nur eine Datei: Gibt es mehrere, wird die zuerst geladene verwendet, die übrigen werden geloggt und ignoriert.

Normalerweise sättigt ein Essen immer gleich, egal wie oft du es isst. Eine Datei hier sorgt dafür, dass ein Essen, das schon zu den letzten Mahlzeiten eines Spielers gehört, weniger sättigt und eine abwechslungsreiche Ernährung mehr. Ohne Datei ändert sich nichts und nichts wird mitgezählt.

```json
{
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#forge:raw_meats"],
  "variety": [ { "distinct": 4, "multiplier": 1.25, "effects": [ { "potion": "minecraft:regeneration", "duration": 200 } ] },
               { "distinct": 7, "multiplier": 1.5, "effects": [ { "potion": "minecraft:resistance" } ], "runs": "mypack:diet/well_fed" } ],
  "keepOnDeath": { "hunger": [4, 20], "saturation": [0, 20] }
}
```

| Schlüssel     | Pflicht | Wert                                      | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------- | ------- | ----------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | nein    | int ≥ 1                                   | `10`     | Wie viele Mahlzeiten sich jeder Spieler merkt; die älteste wird zuerst vergessen                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `repeat`      | nein    | Liste von float ≥ 0                       | `[1.0]`  | Der Multiplikator für das 1., 2., 3. Mal, dass dasselbe Essen unter den gemerkten Mahlzeiten ist; der letzte Eintrag wiederholt sich                                                                                                                                                                                                                                                                                                                                                               |
| `variety`     | nein    | Liste von Objekten                        | keine    | Jedes Objekt hat `distinct` (int ≥ 1) und `multiplier` (float ≥ 0): Sobald die gemerkten Mahlzeiten so viele verschiedene Speisen enthalten, wird der Zugewinn mit `multiplier` multipliziert                                                                                                                                                                                                                                                                                                      |
| `groups`      | nein    | Liste von Text                            | keine    | Item-IDs oder Item-Tags mit führendem `#`; ein passendes Essen zählt als dieser Eintrag, ein Tag ist also ein Essen; der erste Treffer gilt                                                                                                                                                                                                                                                                                                                                                        |
| `exempt`      | nein    | Liste von Text                            | keine    | Item-IDs oder Item-Tags mit führendem `#`; eine Speise, die zu einem Eintrag passt, bleibt unberührt: Sie wird nicht gemerkt, nicht gezählt, und ihr Gewinn wird nie verändert. Hat Vorrang vor `groups`                                                                                                                                                                                                                                                                                           |
| `effects`     | nein    | Liste von Objekten                        | keine    | In einem `variety`-Objekt: Trankeffekte, die nach jeder Mahlzeit gegeben werden, solange diese Stufe die höchste ist, die der Spieler erreicht hat. Jeder hat `potion`, `duration` in Ticks (Standard `1200`), `amplifier`, `ambient` und `showParticles` (Standard `false`)                                                                                                                                                                                                                       |
| `runs`        | nein    | Funktions-ID                              | keine    | In einem `variety`-Objekt: eine Funktion, die als der Spieler läuft, und zwar bei der Mahlzeit, die ihn von unten in diese Stufe hebt, einmal pro Überschreitung                                                                                                                                                                                                                                                                                                                                   |
| `script`      | nein    | Text                                      | keine    | In einem `variety`-Objekt: Inline-Skripttext, der mit `runs` beim selben Essen läuft, einmal pro Übergang. Nie zusammen mit `scriptFile` in derselben Stufe                                                                                                                                                                                                                                                                                                                                        |
| `scriptFile`  | nein    | `scripts/<name>.js`                       | keine    | In einem `variety`-Objekt: eine Skriptdatei, die wie `script` läuft                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `args`        | nein    | Objekt                                    | keine    | In einem `variety`-Objekt: die Werte, die das Skript als `args` liest. Ein Wert, der kein Objekt ist, wird ins Log geschrieben und ignoriert                                                                                                                                                                                                                                                                                                                                                       |
| `include`     | nein    | `scripts/<name>.js` oder eine Liste davon | keine    | In einem `variety`-Objekt: Skriptdateien, die zuerst laufen, im selben Gültigkeitsbereich wie das Skript                                                                                                                                                                                                                                                                                                                                                                                           |
| `keepOnDeath` | nein    | Objekt                                    | keine    | Nach dem Respawn nach einem Tod bekommt der neue Spieler Hunger und Sättigung des alten Spielers, jeweils auf den Bereich `hunger` bzw. `saturation` begrenzt, ein Paar `[min, max]` zwischen 0 und 20, Standard `[0, 20]`. Ohne den Schlüssel bleibt das Zurücksetzen von Vanilla bestehen. Eine Datei, die nur diesen Schlüssel enthält, ist keine Ernährungsdatei: Sie legt keine Ernährung fest und zählt nicht als die eine Ernährungsdatei. Es gilt die erste Datei, die den Schlüssel setzt |
| `tooltip`     | nein    | true oder false                           | `false`  | `true`: Jede Speise zeigt in ihrem Tooltip eine weitere Zeile: ob der Spieler sie schon einmal gegessen hat, nie gegessen hat, oder sie nicht zählt. Braucht das Pack auch auf dem Client. `false`: Die Tooltips der Speisen bleiben unverändert                                                                                                                                                                                                                                                   |
| `messages`    | nein    | Objekt                                    | —        | Zeile in der Aktionsleiste nach einer Mahlzeit: `repeat` bei Wiederholungs-Multiplikator unter 1, `variety` darüber; Text, Sprachschlüssel oder `""`; Standard `rdpl.diet.*`                                                                                                                                                                                                                                                                                                                       |

Ein fehlerhafter Wert loggt einen Fehler mit dem Dateinamen, und die Datei wird übersprungen. Ein Trank, den es nicht gibt, wird beim Vergeben des Effekts übersprungen. `runs` läuft erneut, wenn Mahlzeiten aus dem Gedächtnis fallen, der Spieler unter die Stufe sinkt und wieder zu ihr aufsteigt. Ein `exempt`-Eintrag, der auf nichts passt, loggt eine Warnung mit Dateinamen und Eintrag und wird allein übersprungen; der Rest der Datei wird geladen.

Überall, wo eine Team- oder Punktebedingung gelesen wird, etwa im `when` einer Karte, bei einem Tor oder bei einer Belohnung mit verdienten Herzen, gilt daneben auch `dietAtLeast` (int ≥ 1): Sie trifft zu, solange die gemerkten Mahlzeiten des Spielers mindestens so viele verschiedene Speisen enthalten, mit angewandten `groups`. Füge `"dietCount": "lifetime"` daneben hinzu, um jede verschiedene Speise zu zählen, die der Spieler je gegessen hat, statt nur die gemerkten Mahlzeiten; `"dietCount": "memory"` ist der Standard und das alte Verhalten. Ohne Datei zur Nahrungsvielfalt ist sie nie erfüllt, und das Log gibt einen Fehler aus.

Wenn ein Spieler aufgegessen hat, werden Hunger und Sättigung, die das Essen tatsächlich wiederhergestellt hat (nach Vanillas eigener Obergrenze), mit einer einzigen Zahl multipliziert: dem `repeat`-Eintrag dafür, wie oft das Essen schon unter den gemerkten Mahlzeiten ist (noch nie ist der 1. Eintrag), mal der `variety`-Stufe mit dem größten erreichten `distinct`, egal wo sie in der Datei steht. `distinct` zählt die verschiedenen Speisen unter den gemerkten Mahlzeiten einschließlich dieser, nachdem die Liste auf `memory` gekürzt wurde. Der Hungerzuwachs wird auf ganze halbe Keulen gerundet, und der neue Hungerwert bleibt zwischen 0 und 20; die Sättigung wird genauso skaliert und steigt nie über den neuen Hungerwert. Beim Beispiel oben sättigt ein zweiter Apfel in Folge nur halb so viel, und die vierte verschiedene Speise im Gedächtnis sättigt 1,25-mal so viel.

Jedes Essen zählt, aus Vanilla, aus einem Mod oder aus einem Pack, auch eines, das über `overrides` gesetzt wurde. Ein Essen, das 1 oder mehr Hungerpunkte gibt, wird immer gemerkt, auch wenn der Spieler schon satt ist und nichts wiederhergestellt wird, daher zählt ein goldener Apfel, der bei vollem Hunger gegessen wird. Ein Essen ohne Hungerpunkte zählt nur, wenn die Mahlzeit Hunger oder Sättigung erhöht; Tränke und Milch zählen nie. Kuchen und alles, was nicht durch Benutzen eines Items gegessen wird, ist nicht abgedeckt. Die Mahlzeiten werden pro Spieler gespeichert und überstehen Tod und Neustart.

Neben den gemerkten Mahlzeiten hat jeder Spieler eine Liste für das ganze Leben: jede verschiedene Speise, die der Spieler je gegessen hat, mit angewandten `groups` und `exempt`, nie gekürzt durch `memory`. Sie überlebt Tod und Neustart. Ein Spieler, dessen Spielstand älter als die Liste ist, bekommt sie einmal aus den gemerkten Mahlzeiten gefüllt. Die Liste wird nur dort gelesen, wo ein Pack `dietCount` `lifetime` verlangt: in einer Belohnung oder einem Verlust an Herzen und in jedem `dietAtLeast`; `repeat` und `variety` nutzen immer die gemerkten Mahlzeiten.

## Dorfbewohner und Handel

*herstellung, beute und handel*

`<namespace>/villagers/*.json`

Der Pfad der Datei ist der Registry-Name des Berufs, `mypack/villagers/jeweller.json` registriert also `mypack:jeweller`, den ein Handel dann in `profession` nennt.

```json
{
  "jobSite": "mypack:gem_bench",
  "workSound": "minecraft:entity.villager.work_toolsmith"
}
```

| Schlüssel   | Pflicht | Wert      | Standard | Was er macht                                                                                                                                                                                                                                                                                                                              |
| ----------- | ------- | --------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jobSite`   | nein    | Blockname | keiner   | Der Block, den ein Dorfbewohner beansprucht, um diesen Beruf zu ergreifen, so wie ein Schmiedetisch einen Werkzeugschmied macht. Ohne ihn vergibt kein Block den Beruf: Wie auf 1.12.2 bekommt ihn ein gespawnter oder gezüchteter Dorfbewohner per Zufall, behält ihn und füllt seine Angebote nie auf, weil er an keinem Block arbeitet |
| `workSound` | nein    | Soundname | keiner   | Was er beim Arbeiten an diesem Block abspielt                                                                                                                                                                                                                                                                                             |

Laufbahnen sind eine Idee aus 1.12.2, die das Spiel nicht mehr kennt: Ein Beruf ist ein Handelssatz, ein Pack mit zwei Laufbahnen liefert also zwei Dorfbewohner-Dateien. Wie der Dorfbewohner aussieht, ist eine gewöhnliche Textur, geliefert unter `assets/<namespace>/textures/entity/villager/profession/<name>.png` und `textures/entity/zombie_villager/profession/<name>.png`, genau dort, wo das Spiel seine eigenen hat. Ein Handel, der einen Vanilla-Beruf aus 1.12.2 zusammen mit seiner `career` nennt, etwa `minecraft:smith` mit `armor`, geht an den Beruf, zu dem diese Laufbahn geworden ist, hier `minecraft:armorer`. `texture` und `zombieTexture` einer 1.12.2-Datei, eine ganze Haut aus einem Pack, werden an diese beiden Pfade kopiert, wenn das Pack dort nichts hat, und die Haut wird über die eigene des Dorfbewohners gezeichnet.

### Handel

*dorfbewohner und handel*

`<namespace>/trades/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "level": 1,
      "maxUses": 12,
      "xp": 2,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:paper", "min": 1 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Schlüssel      | Pflicht | Wert       | Standard | Was er macht                                                                                                                      |
| -------------- | ------- | ---------- | -------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `profession`   | ja      | Berufsname |          | Wessen Handel das ist. Ein Vanilla-Name aus 1.12.2 mit seiner `career` wird ebenfalls gelesen, siehe oben                         |
| `level`        | nein    | int        | `1`      | Auf welcher Handelsstufe er auftaucht, 1 bis 5. Eine höhere Stufe landet auf Stufe 5, der höchsten, die ein Dorfbewohner erreicht |
| `buy`          | ja      | Stack      | keiner   | Was der Dorfbewohner annimmt, als Stack geschrieben (siehe unten). Ein Handel ohne Kauf- oder Verkaufsitem wird übersprungen      |
| `buySecondary` | nein    | Stack      | keiner   | Ein zweites Item, das der Dorfbewohner zusätzlich zu `buy` annimmt, genauso geschrieben                                           |
| `sell`         | ja      | Stack      | keiner   | Was der Dorfbewohner herausgibt, als Stack geschrieben (siehe unten)                                                              |
| `maxUses`      | nein    | int        | `12`     | Wie oft er genutzt werden kann, bevor er sperrt                                                                                   |
| `xp`           | nein    | int        | `2`      | Erfahrung, die der Dorfbewohner pro Handel auf seine nächste Stufe hin sammelt                                                    |

Eine Datei kann außerdem Handel entfernen, bevor sie ihren eigenen hinzufügt.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "fisherman", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#minecraft:crops"] }
  ]
}
```

| Schlüssel            | Pflicht | Wert                                     | Standard | Was er macht                                                                                                                  |
| -------------------- | ------- | ---------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `clear`              | nein    | Liste                                    | keiner   | Einträge, die Handel entfernen, neben `trades` oder anstelle von `trades`                                                     |
| `clear[].profession` | ja      | Berufsname                               |          | Wessen Handel entfernt wird. Ein Vanilla-Name aus 1.12.2 wird ebenfalls gelesen                                               |
| `clear[].career`     | nein    | Karrierename                             | alle     | Begrenzt einen Beruf aus 1.12.2 auf eine Karriere                                                                             |
| `clear[].level`      | nein    | int                                      | alle     | Welche Stufe geleert wird, `1` bis `5`. Jede andere Zahl protokolliert einen Fehler und überspringt den Eintrag               |
| `clear[].requires`   | nein    | Liste von Mod-IDs oder Pack-Namensräumen | keiner   | Der Eintrag wird übersprungen, solange nicht alle vorhanden sind                                                              |
| `clear[].sells`      | nein    | Item-Selektoren                          | keiner   | Entfernt nur die Handel, deren Ergebnisitem passt; die übrigen Handel des Berufs bleiben                                      |
| `clear[].buys`       | nein    | Item-Selektoren                          | keiner   | Entfernt nur die Handel mit einem Preisitem, das in einem der beiden Preisplätze passt; die übrigen Handel des Berufs bleiben |

`sells` und `buys` nehmen einen Namen oder eine Liste davon: `mod:item`, `mod:*` für eine ganze Mod, `#tag` und `@tab:Label`. Stehen beide Schlüssel da, wird ein Handel nur entfernt, wenn er auf beide passt. Ein Entfernen mit `sells` oder `buys` nimmt die passenden Handel aus den Listen, die der Beruf schon hat, innerhalb der angegebenen `level`, und lässt den Rest. Ein Selektor, der kein Item trifft, loggt eine Zeile mit Datei und Selektor, und dieser Eintrag entfernt nichts.

Das Entfernen nimmt den Handel weg, den Vanilla und andere Mods gegeben haben, nachdem jeder Mod seinen eigenen hinzugefügt hat, und bevor der Handel deines Packs kommt. Ein Beruf aus 1.12.2 ohne Karriere umfasst alle Berufe, zu denen seine Karrieren wurden, daher leert `minecraft:farmer` den Bauern, Fischer, Schäfer und Bogenbauer. Dorfbewohner, die schon Handel haben, behalten ihn. Das Leeren von Stufe 1 ohne etwas Hinzugefügtes lässt einen Dorfbewohner zurück, der nicht handeln kann. Handel aus dem Pack kommt nun nach dem anderer Mods auf derselben Stufe.

Ein Stapel ist `item` mit `min` (`1`) und `max` (`min`), ein fester Preis ist also einfach nur `min`. Ein optionales `nbt` hält Item-Daten als Text, in derselben Form wie in 1.12.2.

Ein Handel kann auch von dem Spieler abhängen, der das Fenster öffnet. Wer eine Bedingung nicht erfüllt, sieht den Handel nicht, andere Spieler bleiben unberührt. Mehrere Bedingungen müssen alle zutreffen, und sie werden bei jedem Öffnen des Fensters geprüft.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "level": 1,
      "advancement": "mypack:ready",
      "team": "red",
      "objective": "rep",
      "scoreAtLeast": 5,
      "priceScale": { "objective": "rep", "perPoint": -0.1, "min": 0.5, "max": 2.0 },
      "buy": { "item": "minecraft:clay_ball", "min": 10 },
      "sell": { "item": "minecraft:emerald" }
    }
  ]
}
```

| Schlüssel                   | Pflicht | Wert                                 | Standard | Was er macht                                                                                                                                                                                                                                                              |
| --------------------------- | ------- | ------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | nein    | `namespace:path`                     | keiner   | Nur ein Spieler mit diesem Fortschritt sieht den Handel                                                                                                                                                                                                                   |
| `notTeam`                   | nein    | Text oder Liste                      | keiner   | Der Handel ist vor einem Mitglied dieser Scoreboard-Teams verborgen                                                                                                                                                                                                       |
| `anyTeam`                   | nein    | Boolean                              | `false`  | `true`: Nur ein Spieler in einem Scoreboard-Team sieht den Handel                                                                                                                                                                                                         |
| `team`                      | nein    | Teamname                             | keiner   | Nur ein Mitglied dieses Scoreboard-Teams sieht den Handel                                                                                                                                                                                                                 |
| `scoreOf`                   | nein    | `player` oder `team`                 | `player` | Dessen Zeile `objective` liest: die des Spielers oder die Zeile des Teams des Spielers                                                                                                                                                                                    |
| `objective`, `scoreAtLeast` | nein    | Text, int                            | keiner   | Nur ein Spieler, dessen Punktestand im Ziel mindestens diesen Wert hat, sieht den Handel. Beide werden gebraucht, und ein Spieler ohne Punktestand scheitert                                                                                                              |
| `priceScale`                | nein    | Objekt                               | keiner   | Multipliziert die Anzahl in `buy` mit `clamp(1 + score * perPoint, min, max)`, gerundet, mindestens 1 und höchstens die Stackgröße. `objective` und `perPoint` sind Pflicht, `min` ist standardmäßig `0.0` und `max` `10.0`, und ein Spieler ohne Punktestand zählt als 0 |
| `dimensions`                | nein    | Liste von Dimensions-IDs oder -Namen | keine    | Nur angeboten, solange der Dorfbewohner in einer dieser Dimensionen steht, per Name, etwa `the_nether`, oder per voller ID, etwa `minecraft:the_nether`                                                                                                                   |
| `environments`              | nein    | Liste von Umgebungsnamen             | keine    | Nur angeboten, solange eine dieser Umgebungen an der Position des Dorfbewohners aktiv ist. Das ist eine Bedingung des Handels; die Liste `trades` einer Umgebung ist ein eigener Weg, einem Dorfbewohner andere Handel zu geben                                           |
| `seasons`                   | nein    | Liste von Jahreszeitnamen            | keine    | Nur angeboten, solange die Dimension des Dorfbewohners in einer dieser Jahreszeiten ist                                                                                                                                                                                   |

`priceScale` ändert nur `buy`, nie `buySecondary`, und auf den skalierten Preis wirken zusätzlich Nachfrage und Ansehen des Spiels. Einen bedingten Handel unterscheidet das Spiel von den übrigen Handeln des Dorfbewohners anhand von Beruf und Items (`buy`, `buySecondary` und `sell`), gib ihm also Items, die kein anderer Handel dieses Berufs benutzt. Zwei Handel aus dem Pack mit denselben Items: Der spätere wird übersprungen und protokolliert. Dorfbewohner, deren Handel schon erzeugt wurden, behalten sie.

---

## Wanderhändler

*herstellung, beute und handel*

`<namespace>/wandering_traders/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Der fahrende Händler hat zwei Handelspools, einen allgemeinen und einen seltenen. Eine Datei fügt Handel zu einem der beiden hinzu und kann vorher Handel entfernen, wie eine Datei für Dorfbewohnerhandel.

```json
{
  "clear": [
    { "sells": "minecraft:sea_pickle" },
    { "rare": true, "buys": "minecraft:emerald" }
  ],
  "trades": [
    { "sell": { "item": "minecraft:diamond" }, "buy": { "item": "minecraft:emerald", "min": 8, "max": 12 }, "maxUses": 4, "rare": true },
    { "sell": { "item": "minecraft:bread", "min": 2 }, "buy": { "item": "minecraft:wheat", "min": 6 } }
  ]
}
```

| Schlüssel               | Pflicht | Wert            | Standard | Was er macht                                                                           |
| ----------------------- | ------- | --------------- | -------- | -------------------------------------------------------------------------------------- |
| `trades`                | nein    | Liste           | keine    | Handel, die dem fahrenden Händler hinzugefügt werden                                   |
| `trades[].sell`         | ja      | Stack           |          | Was der Händler gibt: `item`, `min`, `max`, `nbt`, wie bei einem Dorfbewohnerhandel    |
| `trades[].buy`          | ja      | Stack           |          | Das erste Preisitem, geschrieben wie `sell`                                            |
| `trades[].buySecondary` | nein    | Stack           | keiner   | Das zweite Preisitem, geschrieben wie `sell`                                           |
| `trades[].maxUses`      | nein    | int             | `12`     | Wie oft er genutzt werden kann, bevor er sperrt                                        |
| `trades[].xp`           | nein    | int             | `2`      | Erfahrung, die der Spieler pro Handel sammelt                                          |
| `trades[].rare`         | nein    | Wahrheitswert   | `false`  | `true`: Der Handel kommt in den seltenen Pool; `false`: in den allgemeinen Pool        |
| `trades[].requires`     | nein    | Liste von Mods  | keine    | Der Handel wird übersprungen, solange nicht alle geladen sind                          |
| `clear`                 | nein    | Liste           | keine    | Einträge, die Handel entfernen, neben `trades` oder anstelle von `trades`              |
| `clear[].rare`          | nein    | Wahrheitswert   | beide    | `true`: nur der seltene Pool; `false`: nur der allgemeine Pool; weggelassen: beide     |
| `clear[].requires`      | nein    | Liste von Mods  | keine    | Der Eintrag wird übersprungen, solange nicht alle vorhanden sind                       |
| `clear[].sells`         | nein    | Item-Selektoren | keine    | Entfernt nur die Handel, deren Ergebnisitem passt; die übrigen bleiben                 |
| `clear[].buys`          | nein    | Item-Selektoren | keine    | Entfernt nur die Handel mit einem Preisitem, das in einem der beiden Preisplätze passt |

Das Entfernen nimmt den Handel weg, den Vanilla und andere Mods gegeben haben, nachdem jeder Mod seinen eigenen hinzugefügt hat, und bevor der Handel deines Packs kommt. `sells` und `buys` nehmen einen Namen oder eine Liste davon, wie beim Entfernen bei Dorfbewohnern, und ein Selektor, der kein Item trifft, loggt eine Zeile, und dieser Eintrag entfernt nichts. Bedingungen für Dorfbewohner wie `advancement` oder `team` gelten für einen fahrenden Händler nicht. Das Spiel kann einen seltenen Handel aus einem leeren Pool nicht auswählen. Wenn das Entfernen den seltenen Pool leer ließe und kein seltener Handel hinzukommt, bleiben die seltenen Handel stehen, und eine Fehlerzeile nennt die Dateien. Der allgemeine Pool darf leer bleiben.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](03-blocks-and-items-2.md) · [Weiter →](05-creatures-and-hazards.md)
