[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](03-blocks-and-items-2.md) · [Weiter →](05-creatures-and-hazards-1.md)

# Herstellung, Beute und Handel

## Deaktivierte Blöcke und Items

*herstellung, beute und handel*

`<namespace>/disabled/*.json`

Den Dateinamen wählst du selbst, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Nimmt Blöcke und Items aus dem Spiel, ohne ihre Registrierung aufzuheben. Welten behalten also ihre IDs, und wer die Datei löscht, bekommt alles zurück. Vanilla-, Mod- und Pack-Inhalte werden gleich behandelt, auch die eigenen Blöcke und Items des Packs, und ein deaktivierter Block deaktiviert sein Item genauso wie ein deaktiviertes Item seinen Block.

```json
{
  "requires": ["thermalfoundation"],
  "names": ["thermalfoundation:ore", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "dimensions": ["the_nether"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Schlüssel        | Pflicht | Wert                            | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------- | ------- | ------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | nein    | Liste von Block- und Item-Namen | keine    | Was deaktiviert wird. Metadaten als dritter Teil, `"thermalfoundation:material:128"`, deaktivieren genau dieses Item, `:*` alle Metadaten. Ein Name, der auf `*` endet, trifft jeden Namen, der mit dem Rest beginnt. `"@tab:buildingBlocks"` trifft jedes Item in diesem Kreativ-Tab, geschrieben mit der Bezeichnung des Tabs als groß- und kleinschreibungsabhängiger Text nach `@tab:`; eine unbekannte Bezeichnung schreibt einen Fehler ins Log, der die bekannten Bezeichnungen nennt, und trifft nichts. `"*"` allein bedeutet alles                                                                    |
| `namespaces`     | nein    | Liste von Mod-IDs               | keine    | Jeden Block und jedes Item des Mods                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `oreDict`        | nein    | Liste von Ore-Dictionary-Namen  | keine    | Jedes Item, das unter dem Namen eingetragen ist; der Name bleibt danach leer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `hideOnly`       | nein    | `true` oder `false`             | `false`  | Bei `true` blendet die Datei, was sie auflistet, nur in JEI und HEI aus. Diese Blöcke und Items bleiben herstellbar, setzbar und benutzbar                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `untag`          | nein    | Liste von Block- und Item-Namen | keine    | Entfernt die aufgelisteten Items auf einmal aus jedem Ore-Dictionary-Namen. Sie bleiben im Spiel, anders als deaktivierte. Namen werden wie bei `names` geschrieben                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `hideCategories` | nein    | Liste von JEI-Kategorie-IDs     | keine    | JEI-Rezeptkategorien, die ausgeblendet werden, mit der ID, die JEI der Kategorie gibt, etwa `minecraft.smelting` für Ofenrezepte. Jede aufgeführte Kategorie verschwindet aus JEI und HEI, mit ihren Rezepten. Sie wird aus jeder Datei gelesen, egal was `hideOnly` sagt, und ändert für das Spiel selbst nichts. Eine ID, die kein geladenes Plugin registriert, wird als Fehler geloggt, und die Kategorie wird wie vorher angezeigt. Ohne JEI oder HEI tut es nichts. Ein Pack, das Kategorien ohne deaktivierte Datei ausblendet, tut das in einer [Viewer-Datei](10-other-mods.md#rezept-viewer-dateien). |
| `fluids`         | nein    | Liste von Flüssigkeitsnamen     | keine    | Jeder Gegenstand, der eine dieser Flüssigkeiten hält, etwa ein gefüllter Eimer, ein Tankitem oder ein Kanister, wird wie ein aufgeführtes Item deaktiviert: Er lässt sich nicht benutzen, platzieren oder aufheben, und die Flüssigkeit lässt sich nicht aus ihm ausgießen. Namen sind 1.12.2-Flüssigkeitsnamen wie `lava`; einer, der keine registrierte Flüssigkeit ist, wird im Log als Fehler vermerkt                                                                                                                                                                                                      |
| `dimensions`     | nein    | Liste von Dimensionen           | keine    | Begrenzt, für welche Dimensionen die Datei das Benutzen, Platzieren, Aufheben und die Bereinigung deaktiviert, per ID wie `-1` oder per Name wie `the_nether`. Rezepte, Beute und Handel bleiben überall deaktiviert. Eine Datei ohne diesen Schlüssel deaktiviert überall                                                                                                                                                                                                                                                                                                                                      |
| `requires`       | nein    | Liste von Mod-IDs               | keine    | Die Datei wird übersprungen, solange nicht jede davon geladen ist. Einträge mit `config:` und `file:` funktionieren wie überall sonst                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `withPlacedForm` | nein    | `true` oder `false`             | `false`  | `true` deaktiviert zusätzlich für jedes Item, das diese Datei auswählt, das Item, als das es platziert wird                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `bridges`        | nein    | `true` oder `false`             | `false`  | `true` entfernt zusätzlich deaktivierte Einträge aus den Maschinen, die über eine [Rezeptbrücke](#maschinenrezepte) erreicht werden. Eine Datei, die es setzt, schaltet es für jede deaktivierte Datei ein                                                                                                                                                                                                                                                                                                                                                                                                      |

Ein deaktivierter Block oder ein deaktiviertes Item:

- fehlt in jedem Kreativ-Tab und im Such-Tab und ist in JEI und HEI ausgeblendet
- hat kein Rezept, das es herstellt oder verwendet: Jedes Handwerksrezept mit ihm als Ergebnis fällt weg, ebenso jedes Handwerksrezept mit einem Feld, das nur es füllen kann, und jedes Ofenrezept, das es schmilzt oder zu ihm schmilzt. Ein Feld, das auch etwas anderes annimmt, behält sein Rezept; ein Ore-Dictionary-Feld verliert es mit dem Namen einfach
- wird aus jedem Ore-Dictionary-Namen ausgetragen
- wird aus jedem Beutewurf entfernt, ob Truhe, Mob oder Angeln, aus Blockdrops und aus Dorfbewohner-Handeln, und ein fallengelassener Stapel verschwindet
- lässt sich nicht platzieren, benutzen, schwingen oder aufheben, und der Stapel in der Hand wird gelöscht, sobald ein Spieler es versucht
- wird überall gelöscht, wo ein Stapel davon auftaucht: aus dem Inventar und der Endertruhe eines Spielers beim Einloggen und danach jede Sekunde, aus jedem Behälter, sobald ein Spieler ihn öffnet, aus Truhen und anderen Inventaren, sobald ihr Chunk lädt, und aus dem Endertruhen-Speicher des Packs beim Einloggen, wann immer er geöffnet wird oder Automatisierung ihn erreicht. Die Bereinigung erfasst auch, was Mobs und Entitäten halten, geprüft beim Betreten der Welt oder wenn ihr Chunk lädt: Item-Rahmen, Rüstungsständer und Mob-Ausrüstung, Lorentruhen, Inventare von Pferden und Dorfbewohnern und der Entitätsspeicher des Packs, der auch keinen deaktivierten Stapel aus der Automatisierung annimmt
- wird aus der Welt entfernt, wo er platziert ist: Jeder Block davon wird samt seiner Blockentity zu Luft, sobald sein Chunk lädt, und noch einmal, sobald der Chunk und seine Nachbarn fertig generiert sind, sodass auch ein Block, mit dem die Weltgenerierung ausschmückt, mit entfernt wird
- wird nie durch eine Flüssigkeitsreaktion oder einen Härte-`becomes`-Tausch platziert: Eine Reaktion oder ein Tausch, der einen deaktivierten Block platzieren würde, platziert nichts, und das Log nennt ihn beim Start

Um platzierte Blöcke gegen etwas anderes zu tauschen, statt sie zu entfernen, gib ihnen in der Weltvorlage eine `blockReplacements`-Zeile wie `thermalfoundation:ore=minecraft:stone`, siehe [Ersetzungen](09-control-2.md#ersetzungen). Einen Block, den die Ersetzung tauscht, überlässt die Deaktivierung ihr. Rezepte, die ein anderer Mod in seinen eigenen Maschinen führt, gehören diesem Mod und werden nicht erreicht, außer denen, die eine Rezeptbrücke erreicht, wenn `bridges` auf `true` steht. Die Dateien werden einmal beim Start gelesen, und `content.disabled` in der Config schaltet den Ordner ab, was einen Neustart braucht.

Um einen Ore-Dictionary-Namen zu leeren, während seine Items im Spiel bleiben, nimm stattdessen `"-name": ["*"]` in einer [Ore-Dictionary](03-blocks-and-items-2.md#ore-dictionary)-Datei.

## Item-Sperren

*herstellung, beute und handel*

`<namespace>/item_locks/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Blendet Items in den Kreativ-Tabs, der Kreativ-Suche und in JEI eines Spielers aus, bis er einen Fortschritt erreicht.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "recipes": true,
  "tooltip": "Reserved for the miners team",
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Schlüssel                                                                                               | Pflicht | Wert                           | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------------------------------------------------------------------------------- | ------- | ------------------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | nein    | `namespace:path`               | keiner   | Der Fortschritt, den ein Spieler erreicht haben muss, bevor ihm diese Items angezeigt werden. Eine Datei ohne diesen Schlüssel und ohne eine der Bedingungen unten bleibt für alle gesperrt, ebenso eine, die einen Fortschritt nennt, den kein Pack definiert; das Log sagt es beim Serverstart                                                                                                          |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein    | wie bei einer Rezeptsperre     | keine    | Der Stand, den ein Spieler braucht, geprüft wie bei einer Rezeptsperre. Mit gesetztem `advancement` braucht ein Spieler beides                                                                                                                                                                                                                                                                            |
| `data`                                                                                                  | nein    | Objekt oder Liste von Objekten | keine    | Prüfungen auf synchronisierte Daten, die der Spieler erfüllen muss, geschrieben wie das `data` eines Spawn-Gates. Jede Prüfung muss gelten                                                                                                                                                                                                                                                                |
| `worn`                                                                                                  | nein    | Itemname                       | keiner   | Ein Item, das der Spieler in einem Rüstungsslot tragen muss, oder in einem Baubles-Slot, wenn Baubles installiert ist                                                                                                                                                                                                                                                                                     |
| `gate`                                                                                                  | nein    | Gate-ID                        | keiner   | Ein [Gate](06-the-world-2.md#portale-und-tore), das der Spieler freigeschaltet haben muss. Ein Gate, das niemand definiert, öffnet sich nie                                                                                                                                                                                                                                                               |
| `names`                                                                                                 | nein    | Liste von Itemnamen            | keine    | Was gesperrt wird. Metadaten als dritter Teil, `"thermalfoundation:material:128"`, sperren genau dieses Item, `:*` alle Metadaten. Ein Name, der auf `*` endet, trifft jeden Namen, der mit dem Rest beginnt. `"@tab:buildingBlocks"` trifft jedes Item in diesem Kreativ-Tab, wie in einer Deaktivierungsdatei. `"*"` allein bedeutet alles                                                              |
| `namespaces`                                                                                            | nein    | Liste von Mod-IDs              | keine    | Jedes Item des Mods                                                                                                                                                                                                                                                                                                                                                                                       |
| `oreDict`                                                                                               | nein    | Liste von Ore-Dictionary-Namen | keine    | Jedes Item, das unter dem Namen eingetragen ist                                                                                                                                                                                                                                                                                                                                                           |
| `fluids`                                                                                                | nein    | Liste von Flüssigkeitsnamen    | keine    | Jeder Gegenstand, der eine dieser Flüssigkeiten hält, etwa ein gefüllter Eimer oder ein Tankitem. Namen sind 1.12.2-Flüssigkeitsnamen wie `lava`                                                                                                                                                                                                                                                          |
| `recipes`                                                                                               | nein    | `true` oder `false`            | `false`  | `true` sperrt auch das Craften: Ein Handwerksrezept, dessen Ergebnis eines dieser Items ist, zeigt einen leeren Ergebnisplatz, solange die Sperre für diesen Spieler geschlossen ist, so wie eine [Rezeptsperre](#rezeptsperren) es tut. Ein Spieler, der die Sperre erfüllt, craftet wie gewohnt                                                                                                         |
| `tooltip`                                                                                               | nein    | Text                           | keiner   | Eine Zeile, die dem Tooltip eines gesperrten Items angefügt wird, solange die Bedingung für `team`, `notTeam`, `anyTeam` oder den Punktestand des Spielers nicht erfüllt ist. Der Client kennt Teams immer, einen Punktestand nur, wenn das Scoreboard dieses Ziel gesendet hat; daher zeigt eine Sperre, die auf `tag`, `dietAtLeast`, `data`, `worn`, `gate` oder einen Fortschritt wartet, keine Zeile |
| `requires`                                                                                              | nein    | Liste von Mod-IDs              | keine    | Die Datei wird übersprungen, solange nicht jede davon geladen ist. Einträge mit `config:` und `file:` funktionieren wie überall sonst                                                                                                                                                                                                                                                                     |
| `message`                                                                                               | nein    | Text oder `card:<id>`          | keine    | Einfacher Text, kein Lang-Schlüssel, der in Rot mit den üblichen Textauszeichnungen (fett, kursiv, Code) über der Hotbar angezeigt wird, wenn die Sperre ein Handwerk blockiert, daher nur mit `recipes` auf `true`, höchstens einmal alle 2 Sekunden. `card:<id>` zeigt stattdessen diese Karte                                                                                                          |
| `withPlacedForm`                                                                                        | nein    | `true` oder `false`            | `false`  | `true` sperrt zusätzlich für jedes Item, das diese Datei auswählt, das Item, als das es platziert wird                                                                                                                                                                                                                                                                                                    |

Ein gesperrtes Item ist in den Kreativ-Tabs, der Kreativ-Suche und in JEI für einen Spieler ausgeblendet, bis dieser den Fortschritt erreicht hat und jede Bedingung erfüllt, die die Datei setzt. Eine Datei mit Bedingungen und ohne Fortschritt öffnet sich, sobald diese gelten. Das wirkt pro Spieler, und der Server teilt jedem Client mit, welche Sperren für diesen Spieler offen sind. Eine geöffnete JEI-Liste aktualisiert sich beim nächsten Bildschirmwechsel. Eine Sperre ändert nur, was die Listen zeigen: die Nutzung halten [Rezeptsperren](#rezeptsperren) und `anvils` zurück, und [Deaktivierte Blöcke und Items](#deaktivierte-blöcke-und-items) nimmt ein Item für alle aus dem Spiel. Mehrere Dateien addieren sich, und ein Item, das auf zwei Dateien passt, braucht beide Fortschritte. Eine Datei, die kein Item auswählt, wird übersprungen, und das Log sagt es. `content.itemLocks` in der Config schaltet den Ordner ab. Der Tooltip zeigt, wo das Item sichtbar ist, etwa im Inventar eines Spielers; ein geschlossenes Item bleibt in Kreativ-Tabs, Suche und JEI ausgeblendet.

## Item-Gewichte

*herstellung, beute und handel*

`<namespace>/weights/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Gibt Items ein Traggewicht und eine Tragegrenze und verlangsamt den Spieler stufenweise, sobald die Last diese Grenze überschreitet. Die Funktion ist aus, solange keine Gewichte geladen sind, und `content.weights` in der Config auf `false` gesetzt schaltet sie ebenfalls ab.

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
    { "worn": ["mypack:strap_belt", "mypack:pack_frame:*", "#itemBelt"], "add": 25 },
    { "team": "porters", "data": { "name": "quest.stage", "atLeast": 2 }, "add": 10 }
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
  "hud": { "show": "tiers", "inventory": true, "anchor": "hotbar", "x": 0, "y": 0, "actionBar": false },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone:*"], "weight": 1.5 },
    { "oreDict": ["blockIron"], "weight": 8 },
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
| `wornFactor`      | nein    | Zahl ab 0                    | `1.0`       | Anteil der Rüstungs- und Baubles-Slots, der zählt                                                                                     |
| `creative`        | nein    | Boolean                      | `false`     | `true`: Kreativ-Spieler werden belastet. `false`: Sie werden nicht belastet. Zuschauer nie                                            |
| `tooltip`         | nein    | Boolean                      | `true`      | `true`: Item-Tooltips zeigen Gewichte, siehe unten. `false`: Sie tun es nicht                                                         |
| `hud`             | nein    | Objekt                       | siehe unten | Der Gewichtsbalken und die Inventarzeile, siehe unten                                                                                 |
| `items`           | nein    | Liste von Item-Einträgen     | keine       | Das Gewicht jedes Items oder jeder Gruppe, siehe unten                                                                                |

`items` ist eine Liste von Einträgen. Jeder nimmt `weight` (eine Zahl ab 0, Pflicht; ein Eintrag ohne sie wird übersprungen und im Log vermerkt) und mindestens eine Art, die Items auszuwählen: `names` (dieselben Formen wie überall sonst: `namespace:name`, `namespace:name:meta`, `namespace:name:*` für alle Metadaten, und ein nachgestelltes `*` für jeden Namen, der mit dem Rest beginnt; ein Blockname wiegt sein Item), `namespaces` (jedes Item des Mods) oder `oreDict` (jedes Item, das unter dem Namen eingetragen ist). Passen mehrere Regeln auf ein Item, gewinnt die spezifischste, in dieser Reihenfolge: der Schlüssel `weight` in der eigenen Datei des Items, des Blocks oder einer Überschreibung; ein `names`-Eintrag mit Metadaten; ein `names`-Eintrag; `oreDict`; `namespaces` oder ein nachgestelltes `*`-Präfix; und `default`.

`bonuses` ist eine Liste von Einträgen, die jeweils `add` zur Grenze addieren, solange eine Bedingung gilt. `add` ist eine Zahl, Pflicht, und darf negativ sein. `advancement` (`namespace:path`) gilt, sobald der Spieler den Fortschritt erreicht hat, und `worn` (eine Liste von Itemnamen) gilt, solange eines davon in einem Rüstungs-, Nebenhand- oder Baubles-Slot getragen wird; es nimmt dieselben Formen wie `names` unter `items`: `namespace:name:meta`, `namespace:name:*`, ein abschließendes `*` und `#oreName` für einen Ore-Dictionary-Namen. Ein Eintrag, der `advancement` und `worn` setzt, zählt, sobald eines davon gilt. `data` (Prüfungen auf synchronisierte Daten, geschrieben wie das `data` eines Spawn-Gates) und die Stand-Schlüssel `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` und `dietCount` (wie bei einer Rezeptsperre) müssen ebenfalls gelten; ein Eintrag, der nur diese setzt, zählt, solange sie gelten. Ein Eintrag ohne eine dieser Bedingungen wird übersprungen, und das Log sagt es. Ein `advancement`, den kein Pack definiert, wird beim Serverstart und nach einem Refield im Log genannt, und dieser Bonus greift nie.

`tiers` ist eine Liste von Stufen, sortiert nach `above`, das ein Vielfaches von `limit` ist (`0.75` heißt 75 Prozent). Die höchste erreichte Stufe gilt, und Stufen addieren sich nicht. Jede Stufe nimmt `above` (eine Zahl über 0, Pflicht), `speed` (-1 bis 0, Standard `0`, die Änderung der Bewegungsgeschwindigkeit, also heißt `-0.25` 25 Prozent langsamer), `sprint` (Boolean, Standard `true`, `false` stoppt das Sprinten), `jump` (Boolean, Standard `true`, `false` stoppt das Springen), `exhaustion` (eine Zahl ab 0, Standard `0`, zusätzliche Hungererschöpfung pro Sekunde), `effects` (eine Liste derselben Objekte, die Nahrungseffekte annehmen, gehalten, solange der Spieler in der Stufe ist, und alle 2 Sekunden erneuert, mit ausgeblendeten Partikeln) `color` (eine Hexfarbe wie `FF8800`, Standard `FFFFFF`, die Farbe des Gewichtsbalkens, solange der Spieler in der Stufe ist), und `message` (Text oder ein Lang-Schlüssel, der in der Aktionsleiste erscheint, wenn der Spieler die Stufe betritt).

Was der Spieler sieht: Mit `tooltip` auf `true` endet der Tooltip eines Items mit einer grauen Zeile mit seinem Gewicht, dazu das Gewicht des ganzen Stapels, wenn es mehr als einer ist, und ein getragener Behälter fügt eine Zeile mit dem Gewicht seines Inhalts hinzu. `hud` nimmt `show` (`never`, `tiers` oder `always`, Standard `tiers`, was den Balken erst zeigt, wenn die erste Stufe erreicht ist) und `inventory` (Boolean, Standard `true`, eine Zeile mit der Summe und der Grenze unter dem Inventarfenster). `anchor` legt fest, wo der Balken sitzt: `hotbar` (der Standard, rechts neben der Hotbar), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` oder `bottom_right`. `x` und `y` (ganze Zahlen, Standard `0`) verschieben ihn dann in GUI-Pixeln, `x` nach rechts und `y` nach unten; nichts wird begrenzt, daher ist ein Balken, der aus dem Bildschirm geschoben wurde, nicht zu sehen. Er ist bei `limit` mal `hardLimit` voll (bei `limit` ohne `hardLimit`) und nimmt die `color` der aktuellen Stufe an. Nichts davon wird gezeichnet, solange die Config-Option `vanillaClients` auf `true` steht. `actionBar` (Boolean, Standard `false`) ist der einzige `hud`-Schlüssel, den Vanilla-Clients sehen: Mit `true` schreibt der Server bei jedem Stufenwechsel des Spielers eine Zeile in die Aktionsleiste, etwa `Steve carries 62.500 of 50.000, tier 2, speed 0.0750`, die Zeile, die `/rdplserver weight` ausgibt.

`hardLimit` lehnt Items ab, die den Spieler über `limit` mal `hardLimit` bringen würden. Bei `pickup` oder `both` nimmt ein Spieler von einem fallen gelassenen Stapel nur so viel auf, wie passt, der Rest bleibt auf dem Boden, und die Aktionsleiste meldet, dass es zu schwer ist. Mit `take` oder `both` wird ein Klick, der den Spieler über die Obergrenze bringen würde, abgelehnt, und nichts bewegt sich: Entnehmen aus einer Truhe oder einem anderen Behälter, die Ausgabe eines Handwerks- oder Schmelzvorgangs, oder ein geöffneter getragener Behälter (anteilig zu `containerFactor`, also nie bei `1`). Ein Linksklick oder Shift-Klick wiegt den ganzen Stapel, ein Rechtsklick die Hälfte davon aufgerundet, und die Aktionsleiste meldet, dass es zu schwer ist. Nicht geprüft: ein Shift-Klick auf eine Handwerksausgabe wiegt nur das erste Herstellen, und ein Slot eines anderen Mods, der `canTakeStack` überschreibt, ohne das Original aufzurufen, etwa Forges `SlotItemHandler`, den viele Mods für Lagerblöcke nutzen, oder ein Baubles-Slot. `stackBudget` setzt die maximale Stapelgröße jedes Items auf `stackBudget` geteilt durch sein Gewicht, abgerundet, nie unter `stackBudgetMin` und nie über der eigenen maximalen Stapelgröße des Items. Ein Item mit mehreren Gewichten nach Metadaten nimmt das schwerste; beschädigbare Items, Items, die schon auf 1 stapeln, und Items mit Gewicht 0 behalten ihre maximale Stapelgröße. `/give` und andere Befehle lehnen dann eine Anzahl über der neuen maximalen Stapelgröße ab.

Was als getragen zählt: das Haupt-Inventar und die Hotbar, die Nebenhand, der Stapel auf dem Cursor, Rüstungs- und Baubles-Slots (mal `wornFactor`), ein Block, der mit RDPLs Trage-Funktion getragen wird, und getragene Behälter, soweit `countContents` es erlaubt. Eine offene Kiste, die Enderkiste und Items auf dem Boden zählen nicht. `countContents` nimmt `none` (nur das Behälter-Item selbst), `rdpl` (RDPL-Beutel und Behälter-Items) oder `all` (auch jedes andere getragene Item, das Items enthält, etwa eine Shulker-Box oder den Rucksack eines anderen Mods, über einen Item-Handler oder ein `BlockEntityTag` mit einer Liste `Items`, verschachtelt bis 3 Ebenen tief). `containerFactor` legt den Anteil des Inhalts eines Behälters fest, der zählt.

Werte werden in Tausendsteln gespeichert. Die Summe wird beim Aufheben, Wegwerfen, Herstellen, Schmelzen, Benutzen, Platzieren, beim Öffnen und Schließen eines Behälters, beim Einloggen, Wiederbeleben, Dimensionswechsel und bei Fortschritten aktualisiert, und zusätzlich alle halbe Sekunde geprüft. Ein fehlerhafter Wert schreibt einen Fehler mit dem Dateinamen ins Log und wird ignoriert. Operatoren können die Summe eines Spielers mit `/rdplserver weight [player]` abfragen. Die Geschwindigkeit ist ein Attributmodifikator und braucht keinen Client-Mod, daher funktionieren Gewichte mit Vanilla-Clients.

## Ofenrezepte und Brennstoffe

*herstellung, beute und handel*

`<namespace>/furnace/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Fügt Schmelzrezepte hinzu und entfernt sie.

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
    { "smelted": "minecraft:sponge:1", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
  ]
}
```

Eine Datei kann `requires` tragen, eine Liste von Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen; sonst wird die Datei übersprungen.

Einträge unter `add`:

| Schlüssel    | Pflicht | Wert       | Standard | Was er macht                                                                                                                  |
| ------------ | ------- | ---------- | -------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `input`      | ja      | Itemname   | keiner   | Was hineinkommt. Ein Name, der mit `#` beginnt, ist ein Ore-Dictionary-Name und fügt für jedes Item darunter ein Rezept hinzu |
| `output`     | ja      | Itemname   | keiner   | Was herauskommt                                                                                                               |
| `count`      | nein    | int        | `1`      | Wie viele herauskommen                                                                                                        |
| `experience` | nein    | Zahl       | `0.0`    | Erfahrung pro Schmelzvorgang. Eisenerz gibt 0,7                                                                               |
| `time`       | nein    | int, Ticks | `200`    | Wie lange ein Schmelzvorgang dauert, mindestens 1                                                                             |

Eine Ergänzung, deren Eingabe bereits etwas schmilzt, wird ignoriert, und das Log nennt, woraus diese Eingabe jetzt schmilzt; entferne dieses Rezept in derselben Datei, um es zu ersetzen. Die Ausnahme ist eine Ergänzung mit derselben Eingabe und Ausgabe wie ein bestehendes Rezept und einer `time` ungleich 200, die nur die Zeit dieses Rezepts setzt.

Einträge unter `remove` sind entweder ein bloßer Itemname, der jedes Rezept entfernt, das ihn herstellt, oder ein Objekt, das mit `input`, `result` oder beidem eingrenzt. Ein `input`, der mit `#` beginnt, ist ein Ore-Dictionary-Name und entfernt die Rezepte jedes Items darunter. Eine Entfernung, die weder das eine noch das andere nennt, wird übersprungen, und das Log sagt es.

`fuel_conversions` ist eine Liste von Regeln für den Brennstoffslot: Wenn ein Ofen das Schmelzen eines `smelted` mit `fuel` in diesem Slot beendet, wird der gesamte Inhalt des Slots durch ein Item `leaves` ersetzt, so wie ein nasser Schwamm mit einem leeren Eimer einen Wassereimer hinterlässt. Eine spätere Regel gewinnt.

| Schlüssel | Pflicht | Wert                        | Standard | Was er bewirkt                        |
| --------- | ------- | --------------------------- | -------- | ------------------------------------- |
| `smelted` | ja      | Itemname, `#`-Name oder `*` | keine    | Was geschmolzen werden muss           |
| `fuel`    | ja      | Itemname, `#`-Name oder `*` | keine    | Was im Brennstoffslot liegen muss     |
| `leaves`  | ja      | Itemname                    | keine    | Was der Brennstoffslot danach enthält |

`<namespace>/fuels/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "oreDict": "gemRuby", "burnTime": 800 }
  ]
}
```

| Schlüssel  | Pflicht          | Wert                | Standard | Was er macht                    |
| ---------- | ---------------- | ------------------- | -------- | ------------------------------- |
| `item`     | eines von beiden | Itemname            | keiner   | Das Item, das brennt            |
| `oreDict`  | eines von beiden | Ore-Dictionary-Name | keiner   | Alles unter diesem Namen brennt |
| `burnTime` | ja               | int, Ticks          | `0`      | Kohle ist 1600, ein Brett 300   |

## Rezept-Entfernungen

*herstellung, beute und handel*

`<namespace>/recipe_removals/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Löscht Handwerksrezepte und andere Rezeptarten, wie `types` und die Schlüssel unten sie beschreiben. Ein Rezept geht, sobald eine dieser Auswahlen passt, oder, mit `match` auf `all`, wenn jeder Schlüssel der Datei passt.

```json
{
  "names": ["minecraft:bow", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "inputs": ["minecraft:string", "#plankWood"],
  "regex": ["^minecraft:.*_slab$"],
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

Ein Item-Name in `inputs` darf auch `@tab:` und eine Bezeichnung eines Kreativ-Tabs sein und steht dann für jedes Item dieses Tabs (`outputs` nimmt das nicht). Das entfernt jedes Rezept, das ein Item aus dem Tab „Bausteine“ benutzt:

```json
{
  "inputs": ["@tab:buildingBlocks"]
}
```

`outputNbt` wählt ein Rezept nach dem NBT seines Ergebnisses, und `grid` nach dem Raster, in dem es hergestellt wird. Diese Datei entfernt das Rezept für die geformte Fackel:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "minecraft:coal", "S": "#stickWood" } }
}
```

Dieses Beispiel entfernt Rezepte, deren Ergebnis den Tag trägt:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Schlüssel         | Pflicht | Wert                    | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------------- | ------- | ----------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`        | nein    | Liste von Zeichenketten | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                                                                                                                                                                                                            |
| `includeScripted` | nein    | boolesch                | `false`  | `true`: diese Datei entfernt auch die unten genannten verschonten Rezepte; `false`: sie bleiben                                                                                                                                                                                                                                                                                                                                                                                                  |
| `names`           | nein    | Liste                   | keine    | Rezeptnamen zum Entfernen. Ein abschließendes `*` passt auf jeden Namen, der mit diesem Text beginnt                                                                                                                                                                                                                                                                                                                                                                                             |
| `namespaces`      | nein    | Liste                   | keine    | Jedes Rezept dieser Namespaces                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `outputs`         | nein    | Liste von Itemnamen     | keine    | Jedes Rezept, das eines dieser Items herstellt. Ein Name, der mit `#` beginnt, ist ein Ore-Dictionary-Name und passt auf jedes Rezept, dessen Ergebnis darin liegt                                                                                                                                                                                                                                                                                                                               |
| `inputs`          | nein    | Liste von Itemnamen     | keine    | Jedes Rezept mit einer Zutat, auf die eines dieser Items passt. Ein Name, der mit `#` beginnt, ist ein Ore-Dictionary-Name                                                                                                                                                                                                                                                                                                                                                                       |
| `regex`           | nein    | Liste von Text          | keine    | Ein Java-Regex, der auf einen beliebigen Teil des Rezeptnamens passt (gefunden, nicht vollständig passend; mit `^` und `$` verankern), etwa `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                                                   |
| `types`           | nein    | Liste                   | keine    | Auf 1.12.2 benennt er Rezepttypen: `minecraft:crafting` (mit und ohne feste Form), `minecraft:smelting`, `minecraft:brewing` (Forge-Braurezepte und die Vanilla-Mischungen), `minecraft:anvil` (Amboss-Arbeit des Packs), eine Brücken-ID wie `ie:crusher` oder ein Muster wie `ie:*`. `*` und `minecraft:*` erreichen nie Schmelzen, Brauen oder Amboss, daher nenne diese. Mit `match` auf `any` wählt er ganze Typen aus, mit `all` engt er die übrigen Schlüssel auf die genannten Typen ein |
| `paths`           | nein    | Liste                   | keine    | Auf 1.12.2 nicht verfügbar, da dort Zutaten aus dem Rezeptobjekt gelesen werden. Das Log sagt es einmal pro Datei, und der Schlüssel wird ignoriert                                                                                                                                                                                                                                                                                                                                              |
| `groups`          | nein    | Liste von Text          | keine    | Jedes Rezept, dessen `group`-Zeichenkette einer dieser Werte ist                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `match`           | nein    | `any` oder `all`        | `any`    | `any`: ein Rezept wird ausgewählt, wenn irgendein aufgeführter Schlüssel trifft. `all`: nur wenn jeder aufgeführte Schlüssel trifft; innerhalb eines Schlüssels genügt einer seiner Werte. Jeder andere Wert schreibt eine Logzeile und wählt nichts aus. Jede Datei behält ihr eigenes `match`                                                                                                                                                                                                  |
| `outputNbt`       | nein    | SNBT-Text               | keine    | Rezepte, deren Ergebnis dieses NBT enthält. Ein Teiltreffer, das Ergebnis darf also mehr enthalten. Wirkt allein; mit anderen Schlüsseln daneben müssen alle gelten                                                                                                                                                                                                                                                                                                                              |
| `grid`            | nein    | Objekt oder Liste       | keine    | Rezepte, die so hergestellt werden. Ein Objekt mit `pattern` und `key` ist ein geformtes Raster derselben Größe, die gespiegelte Form ist ebenfalls erlaubt, ein Leerzeichen ist ein leerer Slot. Eine Liste ist ein formloses Raster mit gleicher Anzahl. Jede Zelle ist `mod:item`, `mod:item:meta` oder `#ore` und muss dem entsprechen, was der Slot annimmt. Trifft nie Ofen-, Brau-, Amboss- oder Brückeneinträge. Wirkt allein; mit anderen Schlüsseln daneben müssen alle gelten         |

Eine Auswahl, die nur `types` nennt, wirkt in `recipe_removals`, im Bereich eines Tauschs, bei Rezeptumschreibungen und bei den Tooltips der Rezeptsperren. Ein Pack, das auf 1.12.2 schon `types` angab, hatte den Schlüssel ignoriert; jetzt wählt er unter `any` ganze Typen aus und unter `all` engt er ein. Bei einer Maschinenbrücke ist ein Eingabe- oder Ausgabetext ohne `:` ein Flüssigkeitsname, und `gas:<name>` nennt ein Mekanism-Gas. Ein Block in einem Rezept, etwa die Eingabe des Reinen Gänseblümchens, passt als sein Gegenstand oder über seinen Flüssigkeitsnamen, wenn es eine Flüssigkeit wie Wasser ist. Eine Auswahl, die eine Brücken-ID in `types` nennt, entfernt auch die Maschinenrezepte dieser Brücke, und die Zusammenfassung zählt sie getrennt von den Handwerksrezepten.

Rezepte, die ein anderer Mod nach diesem Mod registriert hat, sowie die von CraftTweaker, KubeJS und GroovyScript, werden von der Entfernung und der Rezeptsperre verschont. Eine Datei mit `includeScripted` auf `true` entfernt auch sie; die Rezeptsperre verschont sie weiterhin. Eine Auswahl kann ein Rezept nicht lesen, etwa das Rezept eines anderen Mods, das beim Lesen einen Fehler wirft; es wird mit einer Logzeile übersprungen und nicht ausgewählt.

## Rezepttausch

*herstellung, beute und handel*

`<namespace>/recipe_swaps/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Ersetzt ein Item durch ein anderes in Handwerks- und Ofenrezepten, ohne jedes Rezept von Hand umzuschreiben.

```json
{
  "requires": ["thermalfoundation"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermalfoundation:material:128"], "oreDict": ["ingotTin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermalfoundation:material:801",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermalfoundation:*"], "namespaces": ["tconstruct"], "regex": ["^minecraft:.*_bow$"], "inputs": ["#plankWood"] }
    }
  ]
}
```

Eine Datei, die statt Tauschvorgängen Reste setzt:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Schlüssel   | Pflicht                                                                                         | Wert              | Standard | Was er macht                                                                                                                                                                                                                                                                                                    |
| ----------- | ----------------------------------------------------------------------------------------------- | ----------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | nein                                                                                            | Liste von Mod-IDs | keiner   | Die Datei wird nur gelesen, wenn alle diese Mods geladen sind                                                                                                                                                                                                                                                   |
| `swaps`     | ja, außer die Datei hat `remainder`, `transfer`, `template`, `edit`, `script` oder `scriptFile` | Liste             | keiner   | Die Tauschvorgänge, der Reihe nach angewendet                                                                                                                                                                                                                                                                   |
| `transfer`  | nein                                                                                            | Objekt            | keine    | Eine Datei mit `transfer` und einem Objekt `recipes` und ohne `swaps` lässt die benannten Handwerksrezepte Daten vom Raster in das Ergebnis tragen, wie unter Übertragung unten beschrieben                                                                                                                     |
| `remainder` | nein                                                                                            | Liste             | keine    | Eine Datei mit `remainder` und einem Objekt `recipes` und ohne `swaps` legt fest, was die benannten Handwerksrezepte im Raster zurücklassen, anstelle dessen, was sie vorher zurückließen; die Einträge werden unten beschrieben. `recipes` nimmt die Auswahlen aus [Rezept-Entfernungen](#rezept-entfernungen) |

Einträge unter `remainder`:

| Schlüssel    | Pflicht          | Wert                                              | Standard   | Was er bewirkt                                                                                                                                               |
| ------------ | ---------------- | ------------------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `ingredient` | ja               | Itemname oder `#`-Name                            | keine      | Die verbrauchte Zutat, auf die der Eintrag wirkt                                                                                                             |
| `returns`    | im `fixed`-Modus | Itemname, `"self"`, `"none"` oder Objekt          | keine      | Was er zurücklässt. `"self"` ist dasselbe wie `reuse` und `"none"` dasselbe wie `none`; beide sowie die Objektform zählen nur im `fixed`-Modus               |
| `slot`       | nein             | int                                               | jeder Slot | Der nullbasierte Rasterindex, wie unter Herstellungsregeln                                                                                                   |
| `mode`       | nein             | `fixed`, `reuse`, `damage`, `none` oder `destroy` | `fixed`    | `fixed` lässt `returns` zurück; `reuse` lässt die Zutat selbst zurück; `damage` lässt sie beschädigt zurück; `none` und `destroy` lassen den Slot beide leer |
| `amount`     | nein             | int                                               | `1`        | Wie viele zurückgegeben werden, in den Modi `fixed`, `reuse` und `damage`. Im `fixed`-Modus ohne ihn gilt die Anzahl, die in `returns` steht                 |
| `damage`     | nein             | int                                               | `1`        | Schaden, der im `damage`-Modus hinzugefügt wird. Ein Item über seinem Maximum bricht, und eines ohne Haltbarkeit bleibt unverändert                          |
| `nbt`        | nein             | SNBT-Text                                         | keine      | Wird mit dem zurückgegebenen Item zusammengeführt                                                                                                            |

Einträge unter `swaps`:

| Schlüssel  | Pflicht | Wert     | Standard     | Was er macht                                                                                                                                                                                                                                                                                                                     |
| ---------- | ------- | -------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | ja      | Objekt   | keiner       | Was ersetzt wird: `names` (mit einem Metadatenwert als drittem Teil, `:*` für jeden oder ein abschließendes `*`), `namespaces` und `oreDict`, die Schlüssel von [Deaktivierte Blöcke und Items](#deaktivierte-blöcke-und-items)                                                                                                  |
| `to`       | ja      | Itemname | keiner       | Was an seine Stelle tritt, mit optionalem Metadatenwert wie `thermalfoundation:material:128`. Ein Platzhalter oder ein unbekanntes Item überspringt den Eintrag, und das Log sagt es                                                                                                                                             |
| `output`   | nein    | Boolean  | `false`      | `true`: Ersetzt `from` auch dort, wo es das ist, was ein Rezept herstellt. Die Anzahl bleibt. `false`: Ausgaben bleiben unverändert                                                                                                                                                                                              |
| `recipes`  | nein    | Objekt   | jedes Rezept | Begrenzt den Tausch auf die Handwerksrezepte, die seine Auswahl trifft, mit denselben Schlüsseln und `match` wie unter [Rezept-Entfernungen](#rezept-entfernungen). Ein Eintrag mit `recipes` lässt Ofenrezepte in Ruhe, da sie keine Namen haben. Brauen und Amboss-Arbeit werden nur getauscht, wenn `recipes.types` sie nennt |
| `types`    | nein    | Liste    | keine        | Auf 1.12.2 wird es nicht direkt an einem Tauscheintrag gelesen; nenne Typen in `recipes.types`. Der Eintrag funktioniert trotzdem für Handwerks- und Ofenrezepte, und das Log sagt `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                                                         |
| `except`   | nein    | Objekt   | keiner       | Lässt die ausgewählten Rezepte aus: die Schlüssel von `recipes` und dazu `outputs`, die Gegenstandsnamen oder `#`-Namen dessen, was ein Rezept herstellt                                                                                                                                                                         |
| `to` + NBT | nein    | String   | keiner       | `to` darf hinter dem Namen NBT tragen, etwa `mod:sword{Tier:2}`. Ein getauschter Slot nimmt dann nur Gegenstände mit diesem NBT, und ein getauschtes Ergebnis trägt es. 1.12.2 lässt Ofeneingaben damit unverändert. Auf 1.21.1 und 26.x muss jede Komponente genau übereinstimmen                                               |
| `paths`    | nein    | Liste    | keiner       | Auf 1.12.2 nicht gelesen. Der Eintrag funktioniert trotzdem für Handwerks- und Ofenrezepte, und das Log sagt `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                                                                                                               |

Ein Slot, der nur `from`-Items annimmt, wird zu `to`. Ein Slot, der auch andere Items annimmt, behält sie und nimmt `to` ebenfalls auf, verliert aber seine Verbindung zu den Ore-Dictionary-Namen, sodass ein Item, das später unter diesem Namen hinzukommt, dort nicht genommen wird. Ein Item, das in den Kreativ-Tabs versteckt ist, fällt aus einem solchen Slot ebenfalls heraus.

Auf 1.12.2 ist ein `to`, das mit `#` beginnt, ein Ore-Dictionary-Name, sodass ein getauschter Slot jeden Gegenstand darunter nimmt. Ofeneingaben bleiben unverändert, und `output` wird damit geloggt und ignoriert. Es kann auch kein Brau-Ergebnis ersetzen, oder ein Brau-Reagenz, das kein Item ist.

Brauen und Amboss-Arbeit werden nur berührt, wenn `recipes.types` `minecraft:brewing` oder `minecraft:anvil` nennt, und `output` tauscht dann auch deren Ergebnisse. Trankmischungen bleiben, wie sie sind.

Ein `to`, das sein eigenes `from` trifft, bleibt erhalten: Die anderen Items aus `from` werden ersetzt, und ein Slot, der nur `to` enthält, bleibt unverändert. Ein Ofeneingang wird nicht getauscht, wenn `to` schon etwas anderes verschmilzt, und das Log nennt dieses Rezept.

Der Tausch läuft, wenn das Laden abgeschlossen ist, nach Rezept-Entfernungen und dem Blockieren von Rezepten, die ihre Rezepte schon gewählt haben, sodass diese ein Rezept noch nach dem beurteilen, was es vor dem Tausch herstellte. [Deaktivierte Blöcke und Items](#deaktivierte-blöcke-und-items) und [Rezeptsperren](#rezeptsperren) sehen das getauschte Rezept.

Handwerksrezepte der Vanilla- und Forge-Typen mit und ohne feste Form werden umgeschrieben, dazu der Ofen, die über Brücken angebundenen Maschinen sowie Brauen und Amboss-Arbeit, wenn sie genannt werden. Ein Rezept eines anderen Mods mit eigenem Typ, das ein ersetztes Item nennt, bleibt unverändert, und das Log nennt seinen Typ einmal mit einem Beispielrezept. Das Log fasst es dann zusammen: `Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`, und `Left N recipe(s) of N type(s) alone`, wenn welche übrig blieben.

Tauschvorgänge schreiben auch die Maschinenrezepte einer Brücke um ([Maschinenrezepte](#maschinenrezepte)). Ein begrenzter Tauschvorgang, einer mit `recipes`, erreicht eine Brücke nur, wenn seine `recipes.types` deren ID nennen, und ein unbegrenzter erreicht jede Brücke. Ore-Dictionary-Namen bleiben unverändert und werden protokolliert: ein Eintrag, der einen nennt, wird übersprungen, und das Log sagt `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`. Flüssigkeiten und Gase werden nie umgeschrieben und nicht protokolliert. Die Zusammenfassung zählt, was geändert wurde, als `Replaced <n> item(s) in <n> entry(ies) of bridge <id>`.

Eine Rezeptumschreibung kann auch die Maschineneinträge einer Brücke ändern, nur mit `edit`. Jeder `path` ist ein Mitglied des Maschineneintrags; eine vorhandene Zahl, ein Text oder ein Wahrheitswert kann gesetzt oder durch einen Wert derselben Art ersetzt werden, nichts wird hinzugefügt, und `multiply` skaliert außerdem Stapelmengen. Ein `template` oder `script`, das auf eine Brücke zielt, meldet einen Fehler im Log und wird ignoriert.

Übertragung: eine Datei, damit das Ergebnis die Daten einer Zutat behält und Teile einer anderen übernimmt:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Schlüssel | Pflicht | Wert                                        | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                               |
| --------- | ------- | ------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | ja      | `armor`, `tool`, `weapon`, Item oder `#ore` | keiner   | Die Zutat, deren Daten das Ergebnis ganz behält, Schaden eingeschlossen. `armor`, `tool` und `weapon` treffen nach der Art des Items; ein Itemname oder ein `#`-Name aus dem Ore-Dictionary trifft diesen                                                                                                                                                                  |
| `source`  | ja      | `book`, Item oder `#ore`                    | keiner   | Die Zutat, aus der die Teile von `take` kommen. `book` ist ein verzaubertes Buch, dessen gespeicherte Verzauberungen als seine Verzauberungen zählen                                                                                                                                                                                                                       |
| `take`    | ja      | Liste                                       | keiner   | Die Teile aus `source`: `enchantments` werden auf das Ergebnis gelegt, wobei die höhere Stufe gewinnt; eine Verzauberung, die das Ergebnis nicht annehmen kann oder die mit einer vorhandenen kollidiert, wird übersprungen, wie es ein Amboss tut; `name` setzt den eigenen Namen; `damage` setzt den Schaden; `nbt` übernimmt den Rest des Tags, ohne die Verzauberungen |

Die erste passende Zutat im Raster wird für jedes davon genommen, und die beiden müssen verschiedene Felder sein. Das Rezept wird eingehüllt, so dass die Vorschau des Ergebnisfelds, ein normaler Klick und ein Shift-Klick alle dasselbe Ergebnis geben, und ein Vanilla-Client sieht es am Slot-Update. Das Log fasst es zusammen: `Gave N crafting recipe(s) a transfer`.

Rezeptumschreibungen: Eine Datei in `recipe_swaps`, die `template`, `edit`, `script` oder mehrere davon hat und kein `swaps` braucht, ändert Rezepte anhand ihres JSON. Sie betrifft die Rezepte, die ihr Limit `recipes` und ihre Liste `types` nennen, und wenn beide angegeben sind, muss ein Rezept auf beide passen. Auf 1.12.2 erreicht eine Umschreibung die Handwerksrezepte, die aus einer Rezeptdatei kommen: die aus Vanilla, die Dateien `assets/<mod>/recipes` eines Mods und den eigenen Ordner `recipes` des Packs. Das JSON ist das Rezept-JSON von 1.12.2, ein Ergebnis ist also `result.item`, `result.data` und `result.count`, und ein Ore-Dictionary-Slot ist `{ "type": "forge:ore_dict", "ore": "ingotIron" }`. Ein Gegenstand mit Untertypen, etwa Farbstoff, braucht `data` bei jedem Gegenstand, den eine Vorlage schreibt, etwa `"data": 0`; ohne das lässt sich die umgeschriebene Form nicht lesen, und das Rezept bleibt unverändert.

Edit: Eine Datei, die die Anzahl des Ergebnisses jedes Rezepts für Holzbretter verdoppelt und seine Gruppe setzt.

```json
{
  "types": ["minecraft:crafting_shaped", "minecraft:crafting_shapeless"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_planks$"] },
  "edit": [
    { "op": "multiply", "path": "result.count", "by": 2 },
    { "op": "set", "path": "group", "value": "boards" }
  ]
}
```

Template: Eine Datei, die jedes genannte Rezept durch ein ungeformtes Rezept ersetzt, das seine Ergebnisanzahl behält.

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.item}" }],
    "result": { "item": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

Skript: Eine Datei, bei der jedes genannte Stab-Rezept 8 Stück ergibt.

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Schlüssel    | Pflicht                   | Wert           | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------ | ------------------------- | -------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | nein                      | Liste von Mods | keiner   | Die Datei wird nur gelesen, wenn alle diese Mods geladen sind                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `recipes`    | eines davon und `types`   | Objekt         | keiner   | Welche Rezepte, mit denselben Schlüsseln und `match` wie bei [Rezept-Entfernungen](#rezept-entfernungen): `names` (ein abschließendes `*` trifft jeden Namen, der mit diesem Text beginnt), `namespaces`, `regex`, eine Liste von Ausdrücken, die gegen die ganze Rezept-ID geprüft werden, etwa `minecraft:iron_ingot`, wobei ein Treffer irgendwo darin zählt, dazu `outputs`, `inputs`, `groups` und `types`. Auf 1.12.2 lesen `inputs`, `outputs` und `groups` das Rezept, `types` wie unter [Rezept-Entfernungen](#rezept-entfernungen)  . Ein `regex`, das nicht gültig ist, wird protokolliert, und die Datei wird übersprungen                                   |
| `types`      | eines davon und `recipes` | Liste          | keiner   | Der JSON-`type`-String des Rezepts, mit abschließendem `*` für ein Präfix, wie bei `types` eines Tauschs. Ein Typ ohne Namensraum, wie Vanilla ihn schreibt, zählt im Namensraum des Rezepts, also ist `crafting_shaped` in einer Vanilla-Datei `minecraft:crafting_shaped`                                                                                                                                                                                                                                                                                                                                                                                              |
| `template`   | nein                      | Objekt         | keiner   | Das Rezept wird zu diesem Objekt. In jeder Zeichenkette wird `{path}` durch das ersetzt, was das alte Rezept an diesem Punktpfad hat, etwa `{result.item}` oder `{ingredients.0.item}`. Eine Zeichenkette, die nur ein Platzhalter ist, übernimmt den Wert unverändert, sei es eine Zahl, Text, ein Objekt oder eine Liste. Ein Platzhalter in längerem Text braucht genau einen Wert, sonst bleibt das Rezept unverändert, und das Log sagt warum. Ein Pfad, den das alte Rezept nicht hat, lässt das Rezept unverändert. Eine Vorlage, die kein Objekt ist, wird protokolliert und ignoriert. Die Bedingungen des Rezepts bleiben erhalten, wenn die Vorlage keine hat |
| `edit`       | nein                      | Liste          | keiner   | Änderungen am Rezept, in der Reihenfolge. Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `script`     | nein                      | Text           | keiner   | JavaScript, das jedes passende Rezept ändert, siehe unten. Nicht zusammen mit `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `scriptFile` | nein                      | Pfad           | keiner   | Dasselbe als Pfad unter `scripts/` im selben Namensraum, der auf `.js` endet, siehe [Skripte](09-control-1.md#skripte)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

| Schlüssel `edit` | Pflicht                 | Wert            | Standard  | Was er macht                                                                                                                                                                                                                              |
| ---------------- | ----------------------- | --------------- | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`             | ja                      | Text            | keiner    | `set` setzt `value` bei `path` und fügt ihn hinzu, wenn er fehlt, solange der Teil darüber existiert. `replace` setzt `value` bei `path` und verlangt, dass der Pfad existiert. `multiply` multipliziert die Zahl bei `path` mit `by`     |
| `path`           | ja                      | Punktpfad       | keiner    | Wo im JSON des Rezepts, etwa `cookingtime`, `result.count` oder `ingredients.0.item`. Ein Pfad mit einem leeren Teil wird protokolliert, und die Änderung wird übersprungen                                                               |
| `value`          | für `set` und `replace` | beliebiges JSON | keiner    | Was dort hinkommt. Ein fehlendes `value` wird protokolliert, und die Änderung wird übersprungen                                                                                                                                           |
| `by`             | für `multiply`          | Zahl            | keiner    | Der Faktor. Ein fehlendes oder nicht numerisches `by` wird protokolliert, und die Änderung wird übersprungen                                                                                                                              |
| `round`          | nein                    | Text            | `nearest` | Für `multiply` bei einer ganzen Zahl: `nearest`, `down` oder `up`. Eine positive Zahl wird nie zu 0, sondern zu 1. Eine Zahl mit Dezimalpunkt bleibt eine Dezimalzahl. Jeder andere Wert wird protokolliert, und `nearest` wird verwendet |

Ein Umschreibeskript läuft einmal für jedes passende Rezept, nach der Liste `edit` und `template` der Datei. Das Skript muss zu einer Funktion auswerten, deshalb steht es wie im Beispiel in Klammern. Die Funktion bekommt das JSON des Rezepts als Text, sonst nichts, und gibt JSON-Text oder ein Objekt zurück, das zum Rezept wird. Ein Rezept bleibt so, wie es vor dem Skript war, wenn die Funktion null oder nichts zurückgibt, etwas zurückgibt, das kein JSON-Objekt ist, ein Rezept zurückgibt, das sich nicht parsen lässt, oder fehlschlägt. Ein Skript, das fehlschlägt oder länger als 50 ms läuft, wird bis zum nächsten Neuladen nicht mehr aufgerufen, sodass die übrigen Rezepte der Datei so bleiben, wie sie waren. Das Log schreibt jeden Fall einmal pro Datei und Neuladen: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, wobei `<why>` einer von `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` oder `returned a recipe that does not parse` ist. Eine Datei mit `script` und `scriptFile` wird als `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both` protokolliert; ihre Liste `edit` und `template` gelten weiter.

Eine Änderung, die nicht angewendet werden kann, weil der Pfad für `replace` oder `multiply` fehlt oder die Zahl keine Zahl ist, lässt dieses Rezept unverändert, und das Log sagt, welches. Ein Rezept, dessen umgeschriebene Form sich nicht parsen lässt, bleibt unverändert, und das Log sagt `Left <recipe> alone, its rewritten form from <file> does not parse`. Eine Änderung mit einem `op` außer diesen drei oder ohne `path` wird protokolliert und übersprungen. Das Log fasst mit `Edited N recipe(s) and rewrote N recipe(s) from a template` zusammen. Eine Datei in `recipe_swaps`, die weder `swaps`, `template`, `edit`, `remainder` noch `transfer` hat, wird als Datei ohne swaps-Array protokolliert. Setzt man `swaps` in der Konfiguration `recipes` auf `false`, schaltet das Umschreibungen zusammen mit Tauschen ab. Ein Rezept, das keine Rezeptdatei erzeugt hat, etwa ein Rezept, das ein Mod im Code registriert, das Rezept eines Skript-Mods oder eines der Sonderrezepte von Vanilla (Rüstung färben, Feuerwerk, Kopieren von Karten und Büchern, Banner, Schildverzierung, Pfeile mit Trank, Reparatur, Shulkerbox färben), bleibt unverändert, und das Log sagt `Left <recipe> alone, no recipe file made it` für jedes, das ein Limit `recipes` nennt. Umschreibungen laufen beim Registrieren der Rezepte vor Tauschen und vor Entfernungen, und jede Umschreibungsdatei läuft einmal beim Start, daher wird `before_swaps` nicht gelesen.

## Maschinenrezepte

*herstellung, beute und handel*

Eine Rezeptbrücke sagt RDPL, wie es die Rezeptliste der Maschine eines anderen Mods erreicht. Sie ist eine JSON-Datei in `<namespace>/recipe_bridges/`; RDPL liest die Liste und ruft die Add-Methode des Mods per Reflection auf. Eine Datei `machine_recipes` fügt dann Einträge über eine Brücke hinzu oder entfernt sie, und zwar über deren ID.

`<namespace>/machine_recipes/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Die Einträge landen in der eigenen Liste der Maschine; so ändert ein Pack die Maschinenrezepte eines Mods, etwa den Brecher von Immersive Engineering.

```json
{
  "bridge": "ie:crusher",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    { "output": "mypack:ruby_dust", "input": "mypack:ruby_ore", "energy": 6400 }
  ]
}
```

| Schlüssel  | Pflicht | Wert               | Standard | Was er macht                                                                                                                                                                                                                                                                              |
| ---------- | ------- | ------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bridge`   | ja      | Brücken-ID         | keiner   | Die ID der Rezeptbrücke, etwa `ie:crusher`. Eine Datei ohne sie wird protokolliert und ignoriert                                                                                                                                                                                          |
| `add`      | nein    | Liste von Objekten | keiner   | Ein Rezept pro Objekt. Jeder Schlüssel ist ein Argumentname des `add`-Aufrufs der Brücke, etwa `output`, `input` und `energy` für `ie:crusher`. Ein optionales Argument darf fehlen                                                                                                       |
| `remove`   | nein    | Liste von Objekten | keiner   | Einträge, die aus der Liste der Maschine entfernt werden. Jedes Objekt nennt `input`, `output` oder beides, mit `shape` (`shaped` oder `shapeless`) und `exact` daneben, oder ist `{ "all": true }`, was die Liste leert. Ein Objekt mit keinem davon wird protokolliert und übersprungen |
| `requires` | nein    | Liste von Text     | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                     |

Ein `remove` braucht keine Methode des Mods: passende Einträge werden aus der Liste genommen. `{ "all": true }` leert die ganze Liste, bevor die übrigen `remove`-Einträge der Datei und vor jedem `add` laufen, damit eine Datei eine Maschine leeren und dann nur ihre eigenen Rezepte hinzufügen kann. Ein Neuladen setzt jeden entfernten Eintrag wieder ein. Auch bei einer Brücke mit Adapter leert `{ "all": true }` die Liste, etwa die Tabelle einer Maschine von Thermal Expansion. Eine Datei, die eine Brücke nennt, deren Mod fehlt, wird mit einer Infozeile übersprungen.

```json
{
  "bridge": "mekanism:sawmill",
  "remove": [
    { "all": true }
  ],
  "add": [
    { "input": "minecraft:log", "primary": "minecraft:planks 0*6" }
  ]
}
```

Ein `remove`-Eintrag kann mehrere Texte für `input` oder `output` nennen, und `exact` macht den Abgleich vollständig. Dieses Beispiel entfernt nur die Apothekenrezepte, deren Zutaten genau diese zwei Blütenblätter sind:

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "input": ["#petalYellow", "#petalBrown"], "exact": true }
  ]
}
```

In `input` und `output` ist ein Text oder eine Liste von Texten erlaubt, und jeder Text einer Liste muss das Rezept treffen. Steht `exact: true` daneben, muss jeder Selektor einen Slot treffen und jeder Slot des Rezepts von einem Selektor getroffen werden. `shape` beschränkt den Treffer auf Rezepte dieser Form. Ein Gas wird als `#gas:<Name>` oder über seinen bloßen Namen getroffen, eine Flüssigkeit über ihren bloßen Namen und eine Entity-Klasse über ihre Entity-Registry-ID, etwa `minecraft:zombie`. Rollen-Token `#<Rolle>:<ID>[:meta]` wie `#catalyst:`, `#additive:` oder `#no_additive` und Namens-Token `#<Name>` greifen dort, wo eine Brücke sie anbietet; der Abschnitt jedes Mods nennt seine Token. `exact` schlägt bei einer Brücke fehl, deren Einträge Namens- oder Rollen-Token anbieten, da ein Token einen Slot belegt, den kein Item-Selektor trifft; nimm dort die Listenform.

Einige Immersive-Engineering-Brücken nehmen zusätzliche Argumente oder beantworten ein `remove` auf eine Weise, die es wert ist, ausgeschrieben zu werden. Diese Datei fügt ein Rezept des Lichtbogenofens vom Typ `Alloying` hinzu, ein Rezept der Metallpresse, das 2 Eingabe-Items braucht, und ein Mineral des Baggers, das nur in der Oberwelt und im Nether funktioniert:

```json
{
  "bridge": "ie:arc_furnace",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore", "time": 200, "energy": 512, "additives": [], "specialRecipeType": "Alloying" }
  ]
}
```

```json
{
  "bridge": "ie:metal_press",
  "remove": [{ "input": "immersiveengineering:mold:4" }],
  "add": [
    { "output": "minecraft:stick 0*4", "input": "minecraft:planks", "mold": "immersiveengineering:mold:2", "energy": 2400, "inputSize": 2 }
  ]
}
```

```json
{
  "bridge": "ie:excavator",
  "add": [
    { "name": "mypack_gold", "weight": 20, "failChance": 0.1, "ores": ["oreGold"], "chances": [1.0], "whitelist": [0, -1] }
  ]
}
```

`specialRecipeType` ist der Text, den das Handbuch und die Skripte von Immersive Engineering für den Reiter des Lichtbogenofens nutzen: `Alloying`, `Ores` oder `Recycling`. `inputSize` ist die Anzahl der Items, die die Presse aus der Eingabe nimmt. Bei `ie:excavator` listet `whitelist` die Dimensions-IDs auf, in denen das Mineral entstehen darf, und `blacklist` die, in denen es nicht darf; ohne beides gilt die Standard-Blacklist des Mods. Ein `remove` auf `ie:metal_press`, das ein Form-Item nennt, entfernt jedes Rezept, das mit dieser Form gemacht wird, und ein `remove` auf `ie:blueprint`, dessen `input` ein Kategoriename wie `components` ist, entfernt jedes Rezept dieses Blueprints. Die Brennstoffe der Dieselgeneratoren, die Bohrer-Brennstoffe und die thermoelektrischen Wärmequellen sind eigene Brücken:

```json
{
  "bridge": "ie:diesel_fuel",
  "remove": [{ "input": "biodiesel" }],
  "add": [{ "fuel": "lava", "burnTime": 100 }]
}
```

```json
{
  "bridge": "ie:thermoelectric",
  "add": [{ "source": "blockGold", "kelvin": 900 }]
}
```

`ie:diesel_fuel` nimmt den Flüssigkeitsnamen und die Brenndauer für 1000 mB, `ie:drill_fuel` nur `fuel`, `ie:thermoelectric` einen Namen aus dem Ore Dictionary und eine Temperatur in Kelvin, und `ie:thermoelectric_item` schreibt die Quelle als Objekt, etwa `{ "item": "minecraft:magma" }`. Ein `remove` nennt den Flüssigkeitsnamen, den Erznamen oder das Item auf dieselbe Weise.

Immersive Petroleum und Immersive Technology haben ein paar weitere Brücken, die nur aus einer Flüssigkeit und einer oder zwei Zahlen bestehen. Diese Datei fügt ein Reservoir hinzu, das nur im Nether und außerhalb der kalten Biome entsteht, einen Brennstoff für tragbare Generatoren, ein Schmiermittel, einen Motorboot-Brennstoff und eine Flüssigkeit, die die Rohre von Immersive Technology als natürlich unter Druck stehend behandeln:

```json
{
  "bridge": "immersivepetroleum:reservoir",
  "add": [
    { "name": "mypack_lava", "fluid": "lava", "minSize": 1000, "maxSize": 5000, "replenishRate": 100, "weight": 20, "dimensionWhitelist": [-1], "biomeBlacklist": ["cold"] }
  ]
}
```

```json
{
  "bridge": "immersivepetroleum:portable_generator_fuel",
  "add": [{ "fuel": "lava", "fluxPerTick": 150, "mbPerTick": 2 }]
}
```

```json
{
  "bridge": "immersivetech:pressurized_fluid",
  "remove": [{ "input": "fluegas" }],
  "add": [{ "fluid": "lava" }]
}
```

Bei `immersivepetroleum:reservoir` sind `dimensionWhitelist` und `dimensionBlacklist` Listen von Dimensions-IDs und `biomeWhitelist` und `biomeBlacklist` Listen von Biom-Typnamen wie `cold` oder `hot`; eine Whitelist gewinnt über die Blacklist derselben Art, und ohne eine davon entsteht das Reservoir überall. `immersivepetroleum:portable_generator_fuel` nimmt die Flüssigkeit, den pro Tick erzeugten Flux und die pro Tick verbrauchten Millibuckets, `immersivepetroleum:motorboat_fuel` die Flüssigkeit (`fuel`) und `mbPerTick`, und `immersivepetroleum:lubricant` die Flüssigkeit (`lubricant`) und seine `amount`, die Zahl, die Immersive Petroleum dafür behält. `immersivetech:pressurized_fluid` nimmt nur `fluid`. Ein `remove` auf diesen vier nennt die Flüssigkeit in `input`; bei einem Brennstoff für tragbare Generatoren entfernt es den Brennstoff aus der Liste der gültigen Brennstoffe.

Eine Brücke ist selbst eine JSON-Datei. Dieses erfundene Beispiel erreicht die Rezeptliste eines Mühlen-Mods:

```json
{
  "id": "mypack:mill",
  "requires": ["mypack"],
  "class": "com.example.mill.MillRecipes",
  "list": { "field": "RECIPES", "input": "input", "output": "output" },
  "add": { "method": "addRecipe", "args": ["output:stack", "input:ingredient", "energy:int?"] }
}
```

Eine Brücke mit `inherit` kann nach dem Hinzufügen eines Pack-Rezepts ein passendes Rezept in einer anderen Maschine erzeugen, so wie der Mod selbst es tut, wenn sein eigenes Rezept mit Vererbung hinzugefügt wird. Die mitgelieferte Pyrotech-Amboss-Brücke hat diesen Schlüssel:

```json
{
  "inherit": [
    {
      "when": "inherit",
      "into": "pyrotech:anvil",
      "from": "add",
      "transform": {
        "class": "com.codetaylor.mc.pyrotech.modules.tech.basic.init.recipe.AnvilIroncladRecipesAdd",
        "field": "INHERIT_TRANSFORMER"
      },
      "prefix": "granite_anvil",
      "if": { "tier": ["granite"] }
    }
  ]
}
```

| Schlüssel      | Pflicht       | Wert                           | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| -------------- | ------------- | ------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`           | ja            | `mod:name`-Text                | keiner   | Die ID, die `machine_recipes`-Dateien nennen. Zwei Packs dürfen keine ID doppelt definieren; eine Pack-Datei mit der ID einer in RDPL mitgelieferten Brücke ersetzt die mitgelieferte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `requires`     | nein          | Liste von Text                 | keiner   | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen. Die Brücke wird sonst übersprungen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `class`        | ja            | Klassenname                    | keiner   | Die Klasse, die das Listenfeld und den Add-Aufruf hält, mit vollem Namen. Fehlt die Klasse oder kann sie auf dieser Seite nicht genutzt werden, wird sie protokolliert und die Brücke übersprungen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `add`          | nein          | Objekt                         | keiner   | Der Aufruf, der ein Rezept hinzufügt. Er hat `method` (eine Methode von `class`) oder `new` (ein Konstruktor), genau eins, dazu `args`, die Argumentliste, und `then`, Aufrufe, die auf dem Objekt laufen, das der Aufruf zurückgibt. Jeder `then`-Aufruf hat eine `method` und seine eigenen `args`, oder ein `set`, das ein öffentliches Feld dieses Objekts nennt und genau ein Argument nimmt, das in das Feld geschrieben wird. Ein `then`-Aufruf, dessen optionale Argumente alle fehlen, wird übersprungen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `list`         | ja            | Objekt                         | keiner   | Wo die Rezepte liegen. `field` ist ein statisches Feld von `class`. `get` ist eine Methode ohne Argumente, die auf diesem Feld aufgerufen wird, wenn die Liste einen Schritt weiter liegt. `input` und `output` nennen die Felder jedes Eintrags, die seine Zutaten und Ergebnisse halten, als Text oder Liste von Text. `key` ist `input` oder `field:<name>` und ist der Schlüssel eines Map-Speichers, bei `new` nötig. `roles` gibt Rollen-Token an, als `{ "<role>": ["<path>", ...] }`: jeder Pfad wird wie `input` gelesen, und jeder Wert, den er erreicht, wird zu einem `<role>:<id>`-Eingabe-Token, das ein `remove` als `#<role>:<id>[:meta]` auswählt, sodass eine JSON-Brücke Teile zeigen kann, die keinen eigenen Slot haben. `by`, `kind` und `sort` werden unter dieser Tabelle beschrieben                                                                                                                                                                                                                                                                                                                                                                                      |
| `refresh`      | nein          | Objekt oder Liste von Objekten | keiner   | Ein Aufruf mit `method` oder `new` und `args`, der nach einer Änderung der Liste durch die Brücke läuft, oder eine Liste solcher Aufrufe, die der Reihe nach laufen. Ein Fehler wird protokolliert, und der nächste Aufruf läuft trotzdem. Ein Aufruf kann auch `each` haben, das unter dieser Tabelle beschrieben wird                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `refresh_with` | nein          | Objekt                         | keiner   | Werte für die Argumente des `refresh`-Aufrufs, genannt wie in einem Eintrag von `machine_recipes`. Braucht `refresh`; ohne es wird der Schlüssel protokolliert und ignoriert. `{ "refresh": { "method": "recalculateChances", "args": ["mute:boolean"] }, "refresh_with": { "mute": false } }` ist die Art, wie eine Brücke ihrem Refresh-Aufruf einen Boolean gibt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `adapter`      | nein          | Text                           | keiner   | Ein eingebauter Adapter nach Name, an Stelle von `class`, `add`, `list` und `refresh`. Die Adapter sind `enderio_xml` (siehe Abschnitt Ender-IO-Maschinen unten), `thermalexpansion_native` (Maschinen von Thermal Expansion), `chisel_native`, `draconicevolution_native` und `industrialforegoing_native` (die drei Abschnitte nach Thermal Expansion), `appliedenergistics2_native` (Maschinen von Applied Energistics 2), `ic2classic_native` (Maschinen von IndustrialCraft 2 Classic), `extrautils2_native` (Maschinen von Extra Utilities 2), `botania_native` (Botania), `astralsorcery_native` (Astral Sorcery), `armorplus_native` (ArmorPlus-Werkbänke), `avaritia_native` (Avaritia Extreme Crafting Table), `extendedcrafting_native` (Extended-Crafting-Tische und Ender Crafter), `betterwithmods_native` (Better-With-Mods-Amboss), `pyrotech_native` (Pyrotech-Einstellungen), `quarryplus_native` (Quarry Plus), `advancedmortars_native` (Advanced Mortars), `advancedrocketry_native` (Advanced Rocketry) und `alchemistry_native` (Alchemistry-Elektrolyseur); ein unbekannter Name, oder einer, dessen Mod nicht geladen ist, wird protokolliert und die Brücke übersprungen |
| `machine`      | mit `adapter` | Text                           | keiner   | Die Maschine, die der Adapter speist. Bei `enderio_xml` sind es `alloying`, `sagmilling`, `enchanting`, `slicing`, `fermenting`, `grinding`, `soulbinding`, `tanking`, `fuel` oder `coolant`; die anderen Adapter nennen ihre Maschinen in ihrem eigenen Abschnitt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

`inherit` ist ein weiterer Brückenschlüssel: eine Liste von Schritten. Er ist nicht für Adapterbrücken gedacht.

| Schlüssel   | Pflicht                         | Wert                           | Standard | Was er bewirkt                                                                                                                                                          |
| ----------- | ------------------------------- | ------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `when`      | ja                              | Mitgliedsname                  | keine    | Ein `true`- oder `false`-Mitglied des Rezepteintrags des Packs. Ist es `false` oder fehlt es, wird der Schritt übersprungen                                             |
| `into`      | ja                              | Brücken-ID                     | keine    | Die Brücke, die die Kopie erhält                                                                                                                                        |
| `from`      | nein                            | `add` oder `previous`          | `add`    | Womit der Schritt beginnt: mit dem eben hinzugefügten Rezept oder mit dem, was der letzte gelaufene Schritt erzeugt hat                                                 |
| `transform` | eins von diesem und `native`    | Objekt mit `class` und `field` | keine    | Eine statische `Function` im Code des Mods, die das Quellrezept entgegennimmt und das neue zurückgibt                                                                   |
| `prefix`    | mit `transform`                 | Text                           | keine    | Die Kopie wird als `<namespace>:<prefix>/<path>` der Quelle registriert, daher braucht die Quelle einen Registrierungsnamen                                             |
| `native`    | eins von diesem und `transform` | Name                           | keine    | Ein Schritt, der in RDPL eingebaut ist, ohne `prefix`. Er dient den Brücken, die RDPL mitliefert; ein Pack nutzt normalerweise `transform`                              |
| `if`        | nein                            | Objekt                         | keine    | Weitere Mitgliedsangaben, jede mit einem Wert oder einer Liste erlaubter Werte, Groß- und Kleinschreibung egal. Alle müssen passen, sonst wird der Schritt übersprungen |

Ist die Maschine, in die ein Schritt geht, nicht geladen, oder erzeugt ein Schritt nichts, laufen die übrigen Schritte nicht.

Ein Mod, der neben seiner Rezeptliste einen Suchcache führt, braucht den Cache neu aufgebaut, nachdem RDPL die Liste geändert hat, sonst funktioniert ein entferntes Rezept weiter. Eine `refresh`-Liste kann das leisten. Ein Aufruf mit `each` nennt einen Pfad, so geschrieben wie ein `list`-Feld, der eine Sammlung liefert, und seine `method` läuft einmal für jedes Element davon. Jedes Argument eines solchen Aufrufs ist `name:each`, was das Element selbst übergibt, und `then` ist dabei nicht erlaubt. Die mitgelieferten IC2-Maschinenbrücken leeren die beiden Caches des Managers und fügen danach jedes übrige Rezept wieder hinzu:

```json
{
  "refresh": [
    { "method": "macerator.recipeCache#clear" },
    { "method": "macerator.uncacheableRecipes#clear" },
    { "each": "macerator.recipes.values()", "method": "macerator#addToCache", "args": ["recipe:each"] }
  ]
}
```

Vier Schlüssel von `list` verändern, wie der Speicher gelesen wird. Sie stehen neben `field`; `field`, `input` und `output` der Liste nennen weiterhin den Speicher und seine Einträge.

```json
{
  "id": "mypack:reservoir",
  "requires": ["mypack"],
  "class": "com.example.oil.Reservoirs",
  "list": { "field": "reservoirList", "by": "key", "input": ["name"], "output": ["fluid"] },
  "add": { "method": "addReservoir", "args": ["name:string", "fluid:string", "weight:int"] }
}
```

| Schlüssel | Wert                               | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| --------- | ---------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `by`      | `key`                              | Der Speicher ist eine Map, deren Schlüssel die Rezepte sind und deren Werte nur ein Gewicht oder eine Menge sind. Einträge werden über den Schlüssel gelesen, zugeordnet und entfernt, und ein entferntes Paar wird beim Neuladen ganz zurückgesetzt. Ein Hinzufügen muss über `method` laufen, und diese Methode muss das Paar selbst setzen; `new` in eine solche Map wird nicht unterstützt. Ein Feld, das keine Map ist, wird protokolliert und der Schlüssel ignoriert                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `entries` | Klassenname                        | Nur Einträge dieser Klasse werden gelesen, zugeordnet und entfernt; jeder andere Eintrag im Speicher bleibt unberührt. Man nutzt das, wenn ein Mod mehrere Arten von Rezepten in einer Liste führt. Eine Klasse, die nicht gefunden wird, wird protokolliert, und jeder Eintrag wird gelesen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `kind`    | `forge_registry`                   | `field` ist eine statische Forge-Registry. RDPL hebt deren Einfrieren auf, registriert jedes hinzugefügte Objekt und entfernt über die eigenen Tabellen der Registry, und friert sie danach wieder ein, falls sie eingefroren war. Das hinzugefügte Objekt braucht einen Registrynamen, daher setzt sein `add` ihn mit einem `then`-Aufruf von `setRegistryName`. Ein Neuladen setzt entfernte Einträge zurück und verwirft hinzugefügte. Der Name ist ein vollständiger Text `namespace:name`, und ein Hinzufügen, dessen Name schon registriert ist, wird protokolliert und übersprungen. Varianten, die ein Mod selbst ableitet, etwa die Ziegel- und mechanischen Kopien von Pyrotech, sind eigene Hinzufügungen. Eine Registry, die mit der Welt gespeichert und an Spieler gesendet wird, behält die hinzugefügten Einträge: jeder Client braucht dasselbe Pack, und wer das Pack aus einer bestehenden Welt entfernt, bekommt von Forge eine Rückfrage zu den fehlenden Einträgen. Es kann nicht zusammen mit `by` gesetzt werden |
| `sort`    | Pfad, mit `-` davor für absteigend | Ein Pfad, geschrieben wie bei `input` und `output`, zu einer Zahl an jedem Eintrag eines Listenspeichers. Nach den Hinzufügungen wird die Liste danach sortiert, wobei die Reihenfolge gleicher Einträge bleibt. Ein Pfad, der keine Zahl ergibt, wird protokolliert und die Reihenfolge bleibt. Ein Neuladen macht die Sortierung rückgängig, bevor die übrigen Einträge zurückgesetzt werden                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

In einem `input`- oder `output`-Pfad kann ein Segment mehrere Namen nennen, durch `|` getrennt, etwa `getMatchingStacks|func_193365_a()`. RDPL probiert sie der Reihe nach am Eintrag und nimmt den ersten, der existiert, als Feld oder als Methode; so funktioniert eine Brückendatei sowohl mit einer Entwicklungs- als auch mit einer veröffentlichten Kopie eines Mods. Das `()` am Ende markiert das ganze Segment als Methodenaufruf. Dasselbe gilt für eine Art `lookup`, geschrieben `lookup:<class>.<name>|<name>`, die die erste öffentliche statische Methode dieses Namens mit einem Text als Argument nimmt. Nichts wird protokolliert, außer wenn kein Name existiert.

Die Arten `pattern` und `map` nehmen JSON-Strukturen. Dieser `machine_recipes`-Eintrag für die mitgelieferten Brücken `forestry:carpenter` und `forestry:centrifuge` schreibt ein Raster in fester Form und eine Map von Ergebnissen zu Chancen:

```json
{
  "bridge": "forestry:carpenter",
  "add": [
    {
      "packagingTime": 50,
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

```json
{
  "bridge": "forestry:centrifuge",
  "add": [
    {
      "timePerItem": 20,
      "resource": "minecraft:string",
      "products": { "minecraft:wool 0": 0.5, "minecraft:feather": 0.25 }
    }
  ]
}
```

Jeder Eintrag von `args` ist `name:kind`, etwa `output:stack`. Ein `?` nach der Art, wie in `energy:int?`, markiert ein optionales Argument; es fehlt, wenn der Eintrag von `machine_recipes` es nicht nennt. Ein `?=<literal>` nach der Art, wie in `chance:int?=0`, gibt den Wert an, der verwendet wird, wenn der Eintrag ihn nicht nennt. Ein Standard für eine Liste ist ein JSON-Array, etwa `output:list:stack?=[]`. Ein Standard für den Wert einer Map folgt der Art des Werts nach einem `=`, etwa `products:map:stack:float=1.0`, und gilt für einen Schlüssel, dessen Wert `null` ist oder fehlt. Ein Bereich kommt ganz ans Ende, nach einem Standard, etwa `chance:int?=0@0..100`; er ist inklusiv, ein Ende darf fehlen (`int@1..`), und er wird nur bei `int`-, `long`- und `float`-Argumenten geprüft. Ein Wert außerhalb wird als `<name> is X, which is outside the range a..b, skipping it` protokolliert, und dieser Eintrag wird übersprungen. Ein optionales Argument, das im Eintrag von `machine_recipes` als `null` steht, übergibt `null` an den Aufruf, für einen Mod, der dort keinen Wert erlaubt; ein Listenargument kann kein `null` annehmen. Wenn die Konstruktoren eines Mods nur die kurze oder nur die volle Form haben, werden die optionalen Argumente gemeinsam oder gar nicht angegeben: `chops` und `quantities` von `pyrotech:chopping_block` werden beide genannt oder beide weggelassen.

```json
{
  "add": { "method": "addRecipe", "args": ["output:list:stack?=[]", "products:map:stack:float=1.0", "chance:int?=0@0..100", "energy:int@1.."] }
}
```

| Art                | Nimmt                                                                                                                                                                                                                                                                                                                                                                                                                              | Beispiel                                                                                                     |
| ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `stack`            | Ein Itemname, mit optionalem Metadatenwert und Anzahl nach einem Leerzeichen: `4*2` ist Metadatenwert 4 und Anzahl 2. Ein Ore-Dictionary-Name, der als `#ore` geschrieben wird und unter der Tabelle beschrieben wird, wie er sich ausklappt. Geschweifte Klammern nach der Anzahl enthalten SNBT, den der Stapel behält, etwa `minecraft:stick 0*1 {Unbreakable:1b}`. Der Text `empty` ergibt einen leeren Stapel                 | `minecraft:dye 4*2`                                                                                          |
| `ingredient`       | Ein Item wie bei `stack`, ein Ore-Dictionary-Name oder mehrere Items, getrennt durch `\|`, die zusammen als eine Zutat passen. Wo der Konstruktor Minecrafts Ingredient nimmt, macht ein Ore-Dictionary-Name eine Ore-Zutat, und mit `\|` verbundene Items ergeben eine, die jedes davon annimmt                                                                                                                                   | `#ingotIron` oder `minecraft:coal\|minecraft:charcoal`                                                       |
| `fluid`            | Ein Flüssigkeitsname, mit optionaler Menge in Millibuckets nach einem Leerzeichen. Fehlt die Menge, ist sie 1000                                                                                                                                                                                                                                                                                                                   | `water 250`                                                                                                  |
| `int`              | Eine ganze Zahl. Sie füllt auch einen Byte- oder Short-Parameter, und ein Wert außerhalb dieses Bereichs ist ein Fehler                                                                                                                                                                                                                                                                                                            | `6400`                                                                                                       |
| `long`             | Eine ganze Zahl bis zum Bereich eines Long. Sie füllt auch einen int-Parameter, der auf den Bereich geprüft wird. Ein Wert, der kein Long ist, wird protokolliert und der Eintrag übersprungen                                                                                                                                                                                                                                     | `9000000000`                                                                                                 |
| `float`            | Zahl, Dezimalstellen erlaubt                                                                                                                                                                                                                                                                                                                                                                                                       | `0.5`                                                                                                        |
| `block`            | Ein Blockname. Das Argument ist der Block, nicht ein Zustand; einen Metadatenwert gibt man als eigenes `int`-Argument an                                                                                                                                                                                                                                                                                                           | `minecraft:log`                                                                                              |
| `registry`         | Ein Name, der in der Forge-Registry nachgeschlagen wird, die die Klasse hält, geschrieben als `registry:<class>`; die Klasse ist der Eintragstyp der Registry. Ein unbekannter Name wird protokolliert und der Eintrag übersprungen. Das Rezept muss vorher hinzugefügt sein, daher muss eine Brücke, die Einträge einer anderen Brücke nennt, nach dieser einsortiert sein                                                        | `"name:registry:<class>"`                                                                                    |
| `crafting`         | Ein Vanilla-Rezept für ein 3 x 3 Raster, als Objekt im gemeinsamen Tabellenformat geschrieben: `pattern` und `key` für ein geformtes Rezept oder `ingredients` für ein ungeformtes, dazu `output` (`mod:item meta*count`). Das Argument ist das Rezept, für einen Parameter, der `IRecipe` nimmt                                                                                                                                   | `{ "pattern": ["XX", "XX"], "key": { "X": "minecraft:cobblestone" }, "output": "minecraft:stonebrick 0*4" }` |
| `string`           | Ein Text. Ein Parameter, der eine ResourceLocation nimmt, bekommt den Text als eine solche gelesen                                                                                                                                                                                                                                                                                                                                 | `"metal"`                                                                                                    |
| `boolean`          | `true` oder `false`                                                                                                                                                                                                                                                                                                                                                                                                                | `true`                                                                                                       |
| `enum`             | Der Name einer Konstante des Enum-Typs des Parameters, in beliebiger Schreibweise                                                                                                                                                                                                                                                                                                                                                  | `"HIGH"`                                                                                                     |
| `list`             | Eine JSON-Liste, deren Einträge die Art nach dem Doppelpunkt nehmen, geschrieben als `list:<kind>`. Ein Standard ist ein JSON-Array, wie in `?=[]`                                                                                                                                                                                                                                                                                 | `"additives:list:ingredient"`                                                                                |
| `field:<Class>`    | Der Name eines öffentlichen statischen Feldes der Klasse, geschrieben als `field:<fully.qualified.Class>`. Der Wert des Feldes ist das Argument und muss zum Parameter passen. Ein Standard ist ein Name in Anführungszeichen. Ein Name ohne solches Feld wird protokolliert und der Eintrag übersprungen                                                                                                                          | `"lensDefaultConversion"`                                                                                    |
| `lookup`           | Ein Text, der an eine öffentliche statische Methode `lookup:<class>.<method>` geht, die einen Text nimmt. Das Objekt, das sie zurückgibt, ist das Argument. Ein `null`-Ergebnis wird protokolliert und der Eintrag übersprungen                                                                                                                                                                                                    | `"gas:lookup:<class>.<method>"`                                                                              |
| `pattern`          | Ein Raster in fester Form für einen Parameter, der `Object[]` nimmt, wie in der Vanilla-Form eines geformten Rezepts. Ein Objekt mit `rows`, einer Liste von Texten, eine pro Rasterzeile, und `key`, einem Objekt, das jedes Einzelzeichen-Symbol in den Zeilen auf ein `ingredient` abbildet (ein Item oder ein Ore-Dictionary-Name). Ein Leerzeichen in einer Zeile braucht keinen Schlüssel und ist ein leerer Platz           | `{ "rows": ["II", "I "], "key": { "I": "minecraft:iron_ingot" } }`                                           |
| `map`              | Ein JSON-Objekt oder eine Liste von Paaren, geschrieben als `map:<key kind>:<value kind>`. Die Schlüsselart ist eine einfache Art wie `stack`; die Wertart kann jede Art sein, daher bildet `map:stack:float` Items auf Zahlen ab. Als Objekt sind die Schlüssel die Schlüsseltexte; als Liste von Paaren ist jeder Eintrag `[key, value]`. Ein Standard für den Wert folgt der Wertart nach einem `=`, etwa `map:stack:float=1.0` | `"products:map:stack:float"` mit `{ "minecraft:string": 0.5 }` oder `[["minecraft:string", 0.5]]`            |
| `entity`           | Eine Entitäts-ID, die zur Klasse der Entität wird. Eine unbekannte ID wird protokolliert und der Eintrag übersprungen. Der Parameter muss eine Klasse nehmen                                                                                                                                                                                                                                                                       | `minecraft:zombie`                                                                                           |
| `entity_predicate` | Eine Entitäts-ID, die das Rezept als Test nimmt, der genau diesen Entitätstyp trifft. Eine unbekannte ID wird protokolliert und der Eintrag übersprungen                                                                                                                                                                                                                                                                           | `minecraft:zombie`                                                                                           |
| `predicate`        | Ein Zutatentext, wie `ingredient` ihn nimmt, als Prädikat auf Itemstapeln gebaut, das jedes Item annimmt, das die Zutat annimmt                                                                                                                                                                                                                                                                                                    | `minecraft:nether_star`                                                                                      |
| `object`           | Als Objekt geschrieben, nicht als Text: `name`, `kind` mit dem Wert `object`, `class` und `args`. Das Argument baut der Konstruktor von `class` aus seinen eigenen `args`, und `optional` darf gesetzt sein                                                                                                                                                                                                                        | `{ "name": "left", "kind": "object", "class": "<class>", "args": [] }`                                       |
| `objects`          | Als Objekt geschrieben wie `object`, mit `kind` auf `objects`. Der Wert `machine_recipes` ist eine JSON-Liste von Objekten, und jedes wird vom Konstruktor von `class` aus den `args` gebaut. Das Argument ist eine Liste, wenn der Aufruf eine `List` nimmt, und ein Array dieser Klasse, wenn er Varargs nimmt; passen beide, wird die `List` gewählt                                                                            | `{ "name": "outputs", "kind": "objects", "class": "<class>", "args": ["name:string", "amount:int"] }`        |

Ein `#ore`-Name, der als Stapel gegeben wird, klappt in ein Rezept für jedes Item unter diesem Ore-Namen auf, und der Stapel behält den SNBT, der nach seiner Anzahl steht. Das Aufklappen erreicht auch eine `list` von Stapeln sowie Stapel in den Argumenten `object` und `objects` und in Listen davon, mit einem Rezept pro Kombination.

Die mitgelieferten Mekanism-Brücken nutzen `lookup` für ihre Gas- und Infusionstyp-Argumente.

```json
{
  "bridge": "mekanism:osmium_compressor",
  "add": [
    { "input": "minecraft:glowstone_dust", "output": "minecraft:glowstone" }
  ]
}
```

Manche Mekanism- und Tinkers'-Construct-Brücken nehmen Schlüssel, die die übrigen Brücken ihrer Mod nicht haben. Ihre vollständigen Schlüssellisten stehen in der [Referenz](11-reference.md).

| Brücke                                                       | Hinweis                                                                                                                                                                                                                                                                         |
| ------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mekanism:smelter`                                           | Der Energized Smelter. `input` und `output` sind Stapel; `add` und `remove` funktionieren beide.                                                                                                                                                                                |
| `mekanism:osmium_compressor`, `mekanism:purification`        | `gas` ist optional. Ohne es nutzt das Rezept das Standardgas der Maschine.                                                                                                                                                                                                      |
| `mekanism:gas_conversion`                                    | Lässt ein Item oder einen Erznamen als Gas zählen. `item` oder `ore`, eines von beiden; `gas`, ein Gasname; `amount`, eine ganze Zahl. Ein `remove` nimmt den Eintrag aus der Umwandlungstabelle, lässt ihn aber in Mekanisms eigener Anzeigeliste (`gasToIngredients`) stehen. |
| `tconstruct:melting`, `tconstruct:melting_ore`               | `temperature` ist optional und ist die rohe Tinkers-Temperatur. Ohne sie nimmt das Rezept Tinkers' Standardwert.                                                                                                                                                                |
| `tconstruct:entity_melting`, `tconstruct:entity_melting_key` | Beide ergänzen dasselbe Rezept. Ein `remove` in `entity_melting` geht über das `fluid`; ein `remove` in `entity_melting_key` geht über die `entity`-ID.                                                                                                                         |
| `tconstruct:casting_table`, `tconstruct:casting_basin`       | Ein `remove`-Eintrag passt auf `cast`.                                                                                                                                                                                                                                          |

### Ender-IO-Maschinen

Ender IO liest seine Rezepte aus XML, daher nutzen seine mitgelieferten Brücken den Adapter `enderio_xml` anstelle von `class`, `add` und `list`. RDPL schreibt jeden `add`-Eintrag als Ender-IO-Rezept-XML und übergibt ihn an den eigenen Lader von Ender IO, und nimmt einen `remove`-Eintrag aus der Live-Liste der Maschine heraus.

```json
{
  "bridge": "enderio:alloysmelter",
  "remove": [
    { "output": "enderio:item_alloy_ingot 3" }
  ],
  "add": [
    { "input": ["minecraft:iron_ingot", "#dustRedstone"], "output": "mypack:red_iron", "energy": 3000, "exp": 0.2, "level": "advanced" }
  ]
}
```

| Brücke                     | Maschine            | Eintragsschlüssel                                                                                                                                                                                                                                                                                                                                            |
| -------------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `enderio:alloysmelter`     | Alloy Smelter       | `input`, ein bis drei Items; `output`, ein Item; `energy`, optional, Standard 5000 (ein Wert unter 1 nimmt 5000); `exp`, optional, Standard 0, wird auf 0 gesetzt, wenn er unter 0 liegt, und bleibt, wenn er über 1 liegt; `level`, optional, `any`, `simple`, `normal` oder `advanced`, die Stufe des Alloy Smelter, die es ausführen darf, Standard `any` |
| `enderio:sagmill`          | SAG Mill            | `input`, ein Item; `output`, ein bis vier Items; `energy`, optional, Standard 5000 (ein Wert unter 1 nimmt 5000); `chance`, eine Zahl von 0 bis 1 oder eine Liste davon, eine pro Ausgabe in Reihenfolge, Standard 1; `bonus`, `none`, `multiply_output` oder `chance_only`, Standard `none`; `level`, optional, `simple`, `normal` oder `advanced`          |
| `enderio:sagmill_grinding` | SAG Mill (grinding) | `input`, ein Item ohne Anzahl; `duration`, ganze Zahl über 0; `chance`, `power` und `grinding`, Multiplikatoren über 0, jeweils optional mit Standard 1; Werte über 5 werden auf 5 begrenzt                                                                                                                                                                  |
| `enderio:enchanter`        | Enchanter           | `input`, ein Item, dessen Anzahl die Menge pro Stufe ist; `enchantment`, eine Verzauberungs-ID; `cost` über 0, Standard 1, der Kostenmultiplikator                                                                                                                                                                                                           |
| `enderio:slicensplice`     | Slice'n'Splice      | `input`, ein bis sechs Items; `output`, ein Item; `energy`, optional, Standard 5000 (ein Wert unter 1 nimmt 5000); `xp`, optional, die Erfahrung, die das Ergebnis gibt, Standard 0 (ein Wert unter 0 nimmt 0)                                                                                                                                               |
| `enderio:soulbinder`       | Soul Binder         | `input`, ein Item; `output`, ein Item; `entity`, eine Entitäts-ID oder eine Liste davon, die Seelen, die das Rezept annimmt (eine unbekannte ID überspringt den Eintrag); `energy`, optional, Standard 5000; `levels`, optional, von 1 bis 100, Standard 2, die Erfahrungsstufen, die das Rezept kostet                                                      |
| `enderio:tank`             | Tank                | `type`, `fill` oder `empty`; `input`, ein Item; `fluid`, Text wie `"water 500"`, Standardmenge 1000; `output`, optional, ein Item                                                                                                                                                                                                                            |
| `enderio:fuel`             | Fuel                | `fluid`, ein Flüssigkeitsname; `perTick`, ganze Zahl über 0, die Menge, die pro Tick verbrannt wird; `ticks`, ganze Zahl über 0, wie lange eine Portion brennt                                                                                                                                                                                               |
| `enderio:coolant`          | Coolant             | `fluid`, ein Flüssigkeitsname; `amount`, eine Zahl über 0, der Kühlwert der Flüssigkeit                                                                                                                                                                                                                                                                      |
| `enderio:vat`              | Vat                 | `input`, ein oder zwei Items, eines pro Slot, jeweils Anzahl 1; `inputFluid` und `outputFluid`, Text wie `"water 500"`, beide Mengen über 0; `energy`, optional, Standard 5000                                                                                                                                                                               |

Ein Item wird wie bei `stack` geschrieben, oder als Ore-Dictionary-Name mit `#` am Anfang. Ein Eintrag mit falscher Anzahl, einem unbekannten Item oder einer unbekannten Verzauberung, oder einem Ore-Namen ohne Items wird protokolliert und übersprungen, bevor Ender IO ihn sieht, weil Ender IO das Spiel bei einem so spät nicht lesbaren Rezept abbricht. Der Enchanter schlüsselt ein Rezept nach seiner Eingabe, daher ersetzt ein hinzugefügtes Rezept, dessen Eingabe bereits ein Ender-IO-Rezept nutzt, dieses Rezept; ein Neuladen stellt es wieder her.

`enderio:sagmill_grinding` nimmt ein Item als `input` ohne Anzahl, und ein `remove`-Eintrag trifft auf `input` zu.

```json
{
  "bridge": "enderio:soulbinder",
  "remove": [
    { "input": "enderio:item_soul_vial", "output": "enderio:item_soul_vial" }
  ],
  "add": [
    { "input": "minecraft:emerald", "output": "mypack:soul_gem", "entity": ["minecraft:villager", "minecraft:witch"], "energy": 20000, "levels": 4 }
  ]
}
```

Der `remove`-Eintrag des Soul Binder trifft auf die Item-Stacks `input` und `output` zu. Der `remove`-Eintrag des Tank trifft auf das Item zusammen mit der Flüssigkeit, die bei einem `fill`-Rezept in `input` und bei einem `empty`-Rezept in `output` steht. `enderio:fuel` und `enderio:coolant` entfernen mit `{ "input": "<Flüssigkeitsname>" }`. Der `remove`-Eintrag des Vat nennt in `input` je ein Item pro Slot und die Eingabeflüssigkeit, in `output` nur die Ausgabeflüssigkeit. Die mitgelieferten Vat-Rezepte von Ender IO lesen die Eingabeflüssigkeit als 1000, unabhängig vom Item-Multiplikator, daher nenne die Flüssigkeit ohne Menge.

### Maschinen von Thermal Expansion

Die Brücken für Thermal Expansion laden nur, wenn Thermal Expansion installiert ist. Ihre `add`-Einträge nennen die Argumente der Rezeptmethode der Maschine als Schlüssel, und ein `remove`-Eintrag nimmt ein Rezept aus der Live-Liste der Maschine heraus.

```json
{
  "bridge": "thermalexpansion:pulverizer",
  "remove": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ],
  "add": [
    { "energy": 4000, "input": "minecraft:iron_ore", "output": "mypack:iron_dust", "secondary": "minecraft:gravel", "chance": 10 }
  ]
}
```

Ein Mob-Eintrag auf `thermalexpansion:centrifuge_mobs` nennt eine Entität, und eine feste Brücke wie `thermalexpansion:food` nimmt nur ein `input`.

```json
{
  "bridge": "thermalexpansion:centrifuge_mobs",
  "remove": [
    { "input": "minecraft:zombie" }
  ],
  "add": [
    { "entity": "minecraft:cow", "xp": 100, "output": ["minecraft:leather", "minecraft:beef"], "chance": [50, 25] }
  ]
}
```

```json
{
  "bridge": "thermalexpansion:fossil_fuel",
  "add": [
    { "input": "creosote" }
  ]
}
```

| Brücke                                      | Maschine                          | Eintragsschlüssel                                                                                                                                                                                                                                                                             |
| ------------------------------------------- | --------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `thermalexpansion:pulverizer`               | Pulverizer                        | `energy`, int, optional, Standard 4000; `input`, ein Item; `output`, ein Item; `secondary`, ein Item, optional, Standard `empty`; `chance`, int, optional, Standard 0                                                                                                                         |
| `thermalexpansion:sawmill`                  | Sawmill                           | `energy`, int, optional, Standard 2000; `input`, ein Item; `output`, ein Item; `secondary`, ein Item, optional, Standard `empty`; `chance`, int, optional, Standard 0                                                                                                                         |
| `thermalexpansion:furnace`                  | Redstone Furnace                  | `energy`, int, optional, Standard 2000; `input`, ein Item; `output`, ein Item                                                                                                                                                                                                                 |
| `thermalexpansion:furnace_pyrolysis`        | Pyrolyzer                         | `energy`, int, optional, Standard 2000; `input`, ein Item; `output`, ein Item; `creosote`, int, optional, Standard 0                                                                                                                                                                          |
| `thermalexpansion:charger`                  | Charger                           | `energy`, int, optional, Standard 8000; `input`, ein Item; `output`, ein Item                                                                                                                                                                                                                 |
| `thermalexpansion:smelter`                  | Induction Smelter                 | `energy`, int, optional, Standard 4000; `primaryInput`, ein Item; `secondaryInput`, ein Item; `primaryOutput`, ein Item; `secondaryOutput`, ein Item, optional, Standard `empty`; `secondaryChance`, int, optional, Standard 0                                                                |
| `thermalexpansion:insolator`                | Phytogenic Insolator              | `energy`, int, optional, Standard 4800; `primary`, ein Item; `secondary`, ein Item; `output`, ein Item; `water`, int, optional, Standard 0; `byproduct`, ein Item, optional, Standard `empty`; `chance`, int, optional, Standard 0, mindestens 0; `type`, enum, optional, Standard `STANDARD` |
| `thermalexpansion:crucible`                 | Magma Crucible                    | `energy`, int, optional, Standard 8000; `input`, ein Item; `output`, eine Flüssigkeit                                                                                                                                                                                                         |
| `thermalexpansion:brewer`                   | Alchemical Imbuer                 | `energy`, int, optional, Standard 4800; `input`, ein Item; `inputFluid`, eine Flüssigkeit; `outputFluid`, eine Flüssigkeit                                                                                                                                                                    |
| `thermalexpansion:compactor_plate`          | Compactor (Platte)                | `energy`, int, optional, Standard 4000; `input`, ein Item; `output`, ein Item; `mode`, enum, optional, Standard der eigene Modus der Datei (PLATE)                                                                                                                                            |
| `thermalexpansion:compactor_coin`           | Compactor (Münze)                 | `energy`, int, optional, Standard 4000; `input`, ein Item; `output`, ein Item; `mode`, enum, optional, Standard der eigene Modus der Datei (COIN)                                                                                                                                             |
| `thermalexpansion:compactor_gear`           | Compactor (Zahnrad)               | `energy`, int, optional, Standard 4000; `input`, ein Item; `output`, ein Item; `mode`, enum, optional, Standard der eigene Modus der Datei (GEAR)                                                                                                                                             |
| `thermalexpansion:transposer_fill`          | Fluid Transposer (Füllen)         | `energy`, int, optional, Standard 400; `input`, ein Item; `output`, ein Item, optional, Standard `empty`; `fluid`, eine Flüssigkeit; `chance`, int, optional, Standard 0, von 0 bis 100; `reversible`, boolean, optional, Standard `false`                                                    |
| `thermalexpansion:transposer_extract`       | Fluid Transposer (Entnehmen)      | `energy`, int, optional, Standard 400; `input`, ein Item; `output`, ein Item, optional, Standard `empty`; `fluid`, eine Flüssigkeit; `chance`, int, optional, Standard 0, von 0 bis 100; `reversible`, boolean, optional, Standard `false`                                                    |
| `thermalexpansion:centrifuge`               | Centrifuge                        | `energy`, int, optional, Standard 2000; `input`, ein Item; `output`, eine Liste von Items; `chance`, eine Liste von int von 0 bis 100, optional, Standard 100 für jede Ausgabe; `fluid`, eine Flüssigkeit, optional                                                                           |
| `thermalexpansion:centrifuge_mobs`          | Centrifuge (Mobs)                 | Entweder `energy`, int, optional, Standard 2000; `input`, ein Item; `output`, eine Liste von Items; `chance`, eine Liste von int, erforderlich; `fluid`, eine Flüssigkeit, optional. Oder mit dem Schlüssel `entity` ein Morb-Rezept wie in der Tabelle unten                                 |
| `thermalexpansion:compactor_all`            | Compactor (alle Modi)             | `energy`, int, optional, Standard 4000; `input`, ein Item; `output`, ein Item; `mode`, enum, optional, Standard der eigene Modus der Datei (ALL)                                                                                                                                              |
| `thermalexpansion:fossil_fuel`              | Fractionating Still (fossil)      | `input`, eine Flüssigkeit                                                                                                                                                                                                                                                                     |
| `thermalexpansion:bio_fuel`                 | Fractionating Still (Bio)         | `input`, eine Flüssigkeit                                                                                                                                                                                                                                                                     |
| `thermalexpansion:food`                     | Redstone Furnace (Nahrung)        | `input`, ein Item                                                                                                                                                                                                                                                                             |
| `thermalexpansion:fertilizer`               | Phytogenic Insolator (Sperrliste) | `input`, ein Item                                                                                                                                                                                                                                                                             |
| `thermalexpansion:flux`                     | Induction Smelter (Sperrliste)    | `input`, ein Item                                                                                                                                                                                                                                                                             |
| `thermalexpansion:arcana`                   | Arcane Ensorcellator (Sperrliste) | `input`, ein Item                                                                                                                                                                                                                                                                             |
| `thermalexpansion:reactant_fluid_elemental` | Reactant Dynamo (Flüssigkeiten)   | `input`, eine Flüssigkeit                                                                                                                                                                                                                                                                     |
| `thermalexpansion:refinery`                 | Fractionating Still               | `energy`, int, optional, Standard 5000; `input`, eine Flüssigkeit; `output`, eine Flüssigkeit; `item`, ein Item, optional, Standard `empty`; `chance`, int, optional, Standard 0                                                                                                              |
| `thermalexpansion:refinery_potion`          | Fractionating Still (Trank)       | `energy`, int, optional, Standard 5000; `input`, eine Flüssigkeit; `output`, eine Flüssigkeit; `item`, ein Item, optional, Standard `empty`; `chance`, int, optional, Standard 0, von 0 bis 100                                                                                               |
| `thermalexpansion:enchanter`                | Arcane Ensorcellator              | `energy`, int, optional, Standard 4000; `primaryInput`, ein Item; `secondaryInput`, ein Item; `output`, ein Item; `experience`, int, optional, Standard 500; `type`, enum, optional, Standard `STANDARD`                                                                                      |
| `thermalexpansion:factorizer`               | Pneumatic Servo                   | `input`, ein Item; `output`, ein Item; `reverse`, boolean, optional, Standard `false`                                                                                                                                                                                                         |
| `thermalexpansion:factorizer_reverse`       | Pneumatic Servo (umgekehrt)       | `input`, ein Item; `output`, ein Item; `reverse`, boolean, optional, Standard `true`                                                                                                                                                                                                          |
| `thermalexpansion:reactant`                 | Reactant Dynamo                   | `reactant`, ein Item; `fluid`, eine Flüssigkeit; `energy`, int, optional, Standard 100000, von 10000 bis 200000000                                                                                                                                                                            |
| `thermalexpansion:reactant_elemental`       | Reactant Dynamo (elementar)       | `reactant`, ein Item; `fluid`, eine Flüssigkeit; `energy`, int, von 10000 bis 200000000, erforderlich                                                                                                                                                                                         |

Ein `remove`-Eintrag passt auf `input` und `output`, und die Reactant-Brücken entfernen nur über `input` (`reactant`). Schlüssel, die als optional markiert sind, dürfen fehlen; alle anderen sind Pflicht. Ein Mob-Eintrag auf `centrifuge_mobs` nimmt `entity`, eine Entitäts-ID, die Thermal Expansion als Morb zulässt; `xp`, int, optional, Standard 0; `energy`, int, optional, Standard 4000; `output`, eine Liste von Items; `chance`, eine Liste von int, ein Wert für jede Ausgabe; und `fluid`, eine Flüssigkeit, optional. Lässt man `fluid` weg und ist `xp` über 0, ist die Flüssigkeit Erfahrung mit `xp` mal 20. Er fügt sowohl das normale Morb-Rezept als auch das wiederverwendbare hinzu, und ein `remove`-Eintrag auf `centrifuge_mobs` darf die Entitäts-ID als `input` nennen, um beide zu entfernen. Die sieben Brücken mit festen Listen (`fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux`, `arcana` und `reactant_fluid_elemental`) fügen ein `input` in die eigenen Listen von Thermal Expansion für gültige Flüssigkeiten und gesperrte Items ein oder entfernen es; eine Flüssigkeit wird mit ihrem Namen geschrieben. `{ "all": true }` leert jede dieser Tabellen. Die Brücken `transposer_fill`, `insolator` und `refinery_potion` ersetzen ein Rezept mit demselben Schlüssel, statt das Hinzufügen abzulehnen. Die `chance`-Schlüssel von `transposer_extract`, `transposer_fill` und `refinery_potion` nehmen 0 bis 100, und die `chance` von `insolator` nimmt 0 oder mehr.

Der Adapter `thermalexpansion_native` erreicht eine Maschine von Thermal Expansion über ihren Namen statt über eine Klasse; daher nennt die Brücke eine `machine` anstelle von `class`, `add` und `list`. Die 21 Brücken, die ein Rezept über ihre eigenen Methodenargumente nehmen oder eine der Listen von Thermal Expansion bearbeiten, `compactor_plate`, `compactor_coin`, `compactor_gear`, `compactor_all`, `factorizer`, `factorizer_reverse`, `transposer_fill`, `transposer_extract`, `insolator`, `refinery_potion`, `reactant`, `reactant_elemental`, `reactant_fluid_elemental`, `centrifuge`, `centrifuge_mobs`, `fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux` und `arcana`, nutzen diesen Adapter ebenfalls. Die Brückendatei für den Magmatic Dynamo setzt `"id": "thermalexpansion:magmatic"`, `"requires": ["thermalexpansion"]`, `"adapter": "thermalexpansion_native"` und `"machine": "magmatic"`; ihre machine_recipes-Datei sieht so aus.

```json
{
  "bridge": "thermalexpansion:magmatic",
  "remove": [
    { "input": "lava" }
  ],
  "add": [
    { "input": "creosote", "energy": 120000 }
  ]
}
```

| Maschine               | Was sie hält                                                              | Add-Schlüssel                                                     |
| ---------------------- | ------------------------------------------------------------------------- | ----------------------------------------------------------------- |
| `extruder_igneous`     | Rezepte für den Igneous Extruder                                          | `energy`, `output`, `hot`, `cold`                                 |
| `extruder_sedimentary` | Rezepte für den Sedimentary Extruder                                      | `energy`, `output`, `hot`, `cold`                                 |
| `precipitator`         | Rezepte für den Precipitator                                              | `energy`, `output`, `input`                                       |
| `fisher`               | Fangergebnisse des Fisher, gewichtet                                      | `output`, `weight`                                                |
| `steam`                | Item-Brennstoffe für den Steam Dynamo                                     | `input`, `energy`                                                 |
| `enervation`           | Item-Brennstoffe für den Enervation Dynamo                                | `input`, `energy`                                                 |
| `numismatic`           | Item-Brennstoffe für den Numismatic Dynamo                                | `input`, `energy`                                                 |
| `lapidary`             | Edelstein-Brennstoffe für den Lapidary Dynamo                             | `input`, `energy`                                                 |
| `gourmand`             | Nahrungsbrennstoffe für den Gourmand Dynamo                               | `input`, `energy`                                                 |
| `magmatic`             | Flüssige Brennstoffe für den Magmatic Dynamo                              | `input`, `energy`                                                 |
| `compression`          | Flüssige Brennstoffe für den Compression Dynamo                           | `input`, `energy`                                                 |
| `coolant`              | Kühlmittel, jeweils mit einem RF-Wert und einem Faktor                    | `input`, `rf`, `factor`                                           |
| `fisher_bait`          | Köder für den Fisher, jeweils mit einem Multiplikator                     | `input`, `multiplier`                                             |
| `tapper_fertilizer`    | Dünger für den Tapper, jeweils mit einem Multiplikator                    | `input`, `multiplier`                                             |
| `xp_collector`         | Katalysatoren für den XP Collector, jeweils mit XP und einem Faktor       | `input`, `xp`, `factor`                                           |
| `diffuser`             | Reagenzien für den Diffuser, jeweils mit einem Verstärker und einer Dauer | `input`, `amplifier`, `duration`                                  |
| `tapper_item`          | Flüssigkeitsausgabe für ein Eingabe-Item                                  | `input`, `output` (eine Flüssigkeit)                              |
| `tapper_block`         | Flüssigkeitsausgabe für einen Eingabe-Block                               | `input`, `output` (eine Flüssigkeit)                              |
| `tapper_tree`          | Stamm- und Blattblöcke, die der Tapper von einem Baum liest               | `log`, `leaf` (ein Block als `modid:name` oder `modid:name:meta`) |

Ein `remove`-Eintrag passt auf `input` (bei `fisher` auf `output`, bei `tapper_tree` auf `log`). Ein Neuladen stellt die ursprünglichen Werte wieder her. Der letzte `fisher`-Eintrag und der letzte `tapper_tree`-Eintrag lassen sich nicht entfernen, weil Thermal Expansion sonst abstürzen würde; RDPL protokolliert das und behält diesen Eintrag.

### Chisel-Meißeln

Der Adapter `chisel_native` bearbeitet die Meißelgruppen von Chisel, also die Mengen von Blöcken, die der Meißel ineinander verwandelt. Die Brücke `chisel:carving` lädt nur, wenn Chisel installiert ist. Ihre Einträge sind von dreierlei Art: einer pro Gruppe, der einen Namen und keine Ausgabe hat, einer pro Variante, der eine Ausgabe und keinen Namen hat, und einer pro Gruppenklang, der einen Namen und keine Ausgabe hat. Ein `remove`-Eintrag nennt deshalb eine Gruppe, eine Variante oder über den Namen der Gruppe deren Klang. Chisel hält seine Gruppen in mehreren verknüpften Indizes, daher ändert RDPL sie nur über die eigenen Aufrufe von Chisel.

```json
{
  "bridge": "chisel:carving",
  "remove": [
    { "input": "#cobblestone" },
    { "output": "minecraft:stonebrick:1" }
  ],
  "add": [
    { "group": "mypack_marble", "output": "minecraft:stone:3" },
    { "group": "cobblestone", "output": "minecraft:glass", "order": 40 },
    { "group": "cobblestone", "sound": "minecraft:block.glass.break" }
  ]
}
```

| Eintragsschlüssel | Wo     | Wert                 | Was er macht                                                                                                                                                                       |
| ----------------- | ------ | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`           | remove | `#<Gruppenname>`     | Entfernt die ganze Gruppe mit ihren Varianten                                                                                                                                      |
| `output`          | remove | Item                 | Entfernt diese Variante aus jeder Gruppe, die sie hält. Mit `input` auf `#<group name>` im selben Eintrag entfernt sie die Variante nur aus dieser Gruppe                          |
| `group`           | add    | Text, Pflicht        | Der Name der Gruppe. Eine Gruppe, die nicht existiert, wird angelegt                                                                                                               |
| `output`          | add    | Item, optional       | Die Variante, die in die Gruppe kommt. Fehlt sie, legt der Eintrag nur eine leere Gruppe an                                                                                        |
| `order`           | add    | ganze Zahl, optional | Wo die Variante in der Gruppe einsortiert wird. Standard ist die höchste Reihenfolge der Gruppe plus 1                                                                             |
| `sound`           | add    | Klang-ID, optional   | Der Klang, den der Meißel für die Gruppe abspielt. Ohne `output` setzt er den Klang einer bestehenden Gruppe oder legt die Gruppe erst an. Eine unbekannte Klang-ID wird abgelehnt |

Ein Hinzufügen wird abgelehnt und protokolliert, wenn die Gruppe schon existiert und weder `output` noch `sound` angegeben ist, oder wenn die Gruppe das Item schon hält. Chisel nimmt keine Varianten aus einer Gruppe, die aus einem Ore-Dictionary-Namen gebaut ist; ein Entfernen aus einer solchen Gruppe protokolliert daher die eigene Ablehnung von Chisel. Ein Neuladen macht jedes Hinzufügen und Entfernen rückgängig und setzt einen geänderten Gruppenklang auf den vorherigen zurück.

### Draconic-Evolution-Fusion

Der Adapter `draconicevolution_native` bearbeitet die Fusion-Crafting-Rezepte. Die Brücke `draconicevolution:fusion` lädt nur, wenn Draconic Evolution installiert ist. Jedes Fusionsrezept ist ein Eintrag: seine Eingaben sind der Katalysator und die Zutaten, seine Ausgabe ist das Ergebnis. Die Struktur des Energiekerns gehört nicht dazu: ihre Blöcke haben eine eigene Brücke, `draconicevolution:energy_core`, unter der nächsten Überschrift.

```json
{
  "bridge": "draconicevolution:fusion",
  "remove": [
    { "output": "draconicevolution:draconic_core" }
  ],
  "add": [
    { "output": "minecraft:diamond 2", "catalyst": "minecraft:diamond", "ingredients": ["#gemEmerald", "minecraft:gold_ingot"], "energy": 20000, "tier": 1 }
  ]
}
```

| Eintragsschlüssel | Wo     | Wert                               | Was er macht                                                                              |
| ----------------- | ------ | ---------------------------------- | ----------------------------------------------------------------------------------------- |
| `input`           | remove | Item oder `#<Ore-Name>`            | Trifft den Katalysator oder eine beliebige Zutat                                          |
| `output`          | remove | Item                               | Trifft das Ergebnis. Beide Schlüssel angeben, um beides zu treffen                        |
| `output`          | add    | Item, Pflicht                      | Das Ergebnis                                                                              |
| `catalyst`        | add    | Item, Pflicht                      | Das Item im mittleren Injektor                                                            |
| `ingredients`     | add    | Liste von Items oder `#<Ore-Name>` | Ein oder mehrere Items für die äußeren Injektoren. Ein Ore-Name ohne Items wird abgelehnt |
| `energy`          | add    | ganze Zahl, 0 oder mehr            | Die Energie, die jede Zutat kostet                                                        |
| `tier`            | add    | ganze Zahl von 0 bis 3, optional   | `0` ist Basis und `3` ist chaotisch. Standard ist `0`                                     |

Die eigene Prüfung von Draconic Evolution kann ein Rezept weiterhin ablehnen, etwa wenn es zu viele Zutaten hat; die Ablehnung wird protokolliert. Ein Neuladen setzt Entferntes zurück und verwirft Hinzugefügtes.

### Industrial-Foregoing-Bioreaktor und Proteinreaktor

Der Adapter `industrialforegoing_native` bearbeitet die Items, die der Bioreaktor und der Proteinreaktor annehmen. Die Brücken `industrialforegoing:bioreactor` und `industrialforegoing:protein_reactor` laden nur, wenn Industrial Foregoing installiert ist. Jeder Eintrag ist ein angenommenes Item und hat keine Ausgabe.

```json
{
  "bridge": "industrialforegoing:bioreactor",
  "remove": [
    { "input": "minecraft:carrot" }
  ],
  "add": [
    { "input": "minecraft:apple" },
    { "input": "minecraft:golden_apple", "nbt": { "Foo": 1 } }
  ]
}
```

| Eintragsschlüssel | Wo     | Wert                              | Was er macht                                                                                                                                                                                                                                               |
| ----------------- | ------ | --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`           | remove | Item oder `#<Ore-Name>`           | Entfernt den Eintrag, der dieses Item annimmt                                                                                                                                                                                                              |
| `input`           | add    | Item, Pflicht                     | Das Item, das die Maschine annimmt                                                                                                                                                                                                                         |
| `nbt`             | add    | Compound oder SNBT-Text, optional | Ein Stack mit NBT wird nur angenommen, wenn sein Tag jeden hier angegebenen Schlüssel und Wert hat. Ein Stack ohne NBT wird immer angenommen. Fehlt der Eintrag, wird das NBT nie geprüft. Ein Compound, das sich nicht parsen lässt, lehnt den Eintrag ab |

Ein Neuladen entfernt die hinzugefügten Einträge und setzt die entfernten an ihren Platz zurück.

### Draconic-Evolution-Energiekern

Der Adapter `draconicevolution_native` bearbeitet außerdem die Struktur des Energiekerns. Die Brücke `draconicevolution:energy_core` lädt nur, wenn Draconic Evolution installiert ist. Jeder Eintrag legt den Block fest, der eine Schicht einer Kernstufe ersetzt, die äußere oder die innere, und zwar in jedem Energiekern dieser Stufe. Die Schichten sind die vanillaren: die äußere Schicht enthält Draconium-Blöcke in den Stufen 2 bis 7 und Draconic-Blöcke in Stufe 8, die innere Schicht Redstone-Blöcke in den Stufen 4 bis 7 und Draconium-Blöcke in Stufe 8.

```json
{
  "bridge": "draconicevolution:energy_core",
  "add": [
    { "tier": 5, "inner": "minecraft:gold_block", "outer": "minecraft:iron_block" }
  ]
}
```

| Eintragsschlüssel | Wo  | Wert                              | Was er macht                                                                           |
| ----------------- | --- | --------------------------------- | -------------------------------------------------------------------------------------- |
| `tier`            | add | ganze Zahl von 1 bis 8, Pflicht   | Die Kernstufe, die bearbeitet wird                                                     |
| `inner`           | add | registrierter Blockname, optional | Ersetzt die innere Schicht dieser Stufe. Die Stufen 1 bis 3 haben keine inneren Blöcke |
| `outer`           | add | registrierter Blockname, optional | Ersetzt die äußere Schicht dieser Stufe. Stufe 1 hat keine äußeren Blöcke              |

Angegeben werden `inner`, `outer` oder beide. Ein Name, der kein registrierter Block ist, oder eine Schicht, die die Stufe nicht hat, lehnt den ganzen Eintrag ab und protokolliert den Grund; der andere Schlüssel desselben Eintrags wird dann ebenfalls nicht angewendet. Ein Neuladen macht jede Änderung rückgängig und setzt die vanillaren Blöcke wieder ein.

### Industrial-Foregoing-Laserbohrer

Der Adapter `industrialforegoing_native` bearbeitet, was der Laserbohrer abbaut. Die Brücke `industrialforegoing:laser_drill` lädt nur, wenn Industrial Foregoing installiert ist. Jeder Eintrag ist eine Seltenheit eines Erzes: die Ausgabe ist das Erz, Eingaben gibt es keine. Nach jeder Änderung baut RDPL die Tabellen des Bohrers pro Ebene so neu, wie Industrial Foregoing es tut.

```json
{
  "bridge": "industrialforegoing:laser_drill",
  "remove": [
    { "output": "minecraft:coal_ore" },
    { "lens": 4, "output": "minecraft:glowstone" },
    { "whitelist": "minecraft:mesa" }
  ],
  "add": [
    { "output": "minecraft:diamond_ore", "lens": 3, "weight": 4, "minY": 5, "maxY": 40, "whitelist": ["minecraft:plains"] }
  ]
}
```

| Eintragsschlüssel | Wo     | Wert                                | Was er macht                                                                                                                  |
| ----------------- | ------ | ----------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `output`          | remove | Item oder `#<Ore-Name>`             | Entfernt jede Seltenheit dieses Erzes                                                                                         |
| `lens`            | remove | ganze Zahl von 0 bis 32767          | Entfernt die Seltenheiten aller Erze, die mit dieser Linse abgebaut werden, nach ihrem Metadatenwert                          |
| `whitelist`       | remove | Biom-ID oder Liste von Biom-IDs     | Entfernt die Seltenheiten, deren Whitelist eines dieser Biome enthält. Eine nicht vorhandene Biom-ID entfernt nichts          |
| `blacklist`       | remove | Biom-ID oder Liste von Biom-IDs     | Entfernt die Seltenheiten, deren Blacklist eines dieser Biome enthält. Eine nicht vorhandene Biom-ID entfernt nichts          |
| `output`          | add    | Item oder `#<Ore-Name>`, Pflicht    | Das Erz. Ein Ore-Dictionary-Name nimmt dessen ersten Eintrag                                                                  |
| `lens`            | add    | ganze Zahl von 0 bis 32767, Pflicht | Die Linse, nach ihrem Metadatenwert, die es abbaut. Hat das Erz schon einen Eintrag, behält Industrial Foregoing dessen Linse |
| `weight`          | add    | ganze Zahl, 1 oder mehr, Pflicht    | Wie wahrscheinlich es gegenüber den anderen Erzen auf derselben Höhe ist                                                      |
| `minY`            | add    | ganze Zahl von 0 bis 255, Pflicht   | Die niedrigste Höhe, in der es gefunden wird                                                                                  |
| `maxY`            | add    | ganze Zahl von 0 bis 255, Pflicht   | Die höchste Höhe. `minY` darf nicht darüber liegen                                                                            |
| `whitelist`       | add    | Liste von Biom-IDs, optional        | Die Biome, in denen es gefunden wird. Fehlt sie, jedes Biom                                                                   |
| `blacklist`       | add    | Liste von Biom-IDs, optional        | Die Biome, in denen es nicht gefunden wird. Eine nicht vorhandene Biom-ID lehnt den Eintrag ab                                |

Ein `remove`-Eintrag darf `output`, `input`, `lens`, `whitelist` und `blacklist` zusammen enthalten und entfernt nur die Seltenheiten, die auf jeden genannten Schlüssel passen. Ein Eintrag mit nur `lens`, `whitelist` oder `blacklist` ist gültig. Ein Erz ohne verbleibende Seltenheit wird aus dem Bohrer entfernt.

Ein Neuladen setzt entfernte Seltenheiten an ihrem Platz zurück und verwirft die hinzugefügten.

### Maschinen von Applied Energistics 2

Die Brücken von Applied Energistics 2 laden nur, wenn Applied Energistics 2 installiert ist. `appliedenergistics2:charger` ist eine einfache Brücke. Der Grinder, der Inscriber, Attunement, die Materiekanone und Spatial gehen über den Adapter `appliedenergistics2_native`, daher nennen ihre Brückendateien eine `machine` (`grinder`, `inscriber`, `attunement`, `cannon` oder `spatial`) an Stelle von `class`, `add` und `list`.

```json
{
  "bridge": "appliedenergistics2:grinder",
  "remove": [
    { "input": "minecraft:gravel" }
  ],
  "add": [
    { "input": "minecraft:stick", "output": "minecraft:planks 0*2", "turns": 4, "optional": "minecraft:gravel", "optional_chance": 0.3 }
  ]
}
```

| Brücke                           | Maschine                   | Eintragsschlüssel                                                                                                                                                                                                                                                                                                                               |
| -------------------------------- | -------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `appliedenergistics2:charger`    | Charger                    | `item`, ein Item; `rate`, eine Zahl, die Applied Energistics 2 bei 16000 begrenzt                                                                                                                                                                                                                                                               |
| `appliedenergistics2:grinder`    | Grinder                    | `input`, ein Item; `output`, ein Item; `turns`, ganze Zahl, Standard 8; `optional`, ein Item, optional; `optional_chance`, Zahl, optional, Standard 1.0; `second_optional`, ein Item, optional; `second_chance`, Zahl, optional, Standard 1.0                                                                                                   |
| `appliedenergistics2:inscriber`  | Inscriber                  | `type`, `inscribe` oder `press`, optional, Standard `press`; `input`, eine Liste von Items oder Ore-Namen; `output`, ein Item; `top`, ein Item; `bottom`, ein Item                                                                                                                                                                              |
| `appliedenergistics2:attunement` | Attunement (P2P-Tunnel)    | genau eines von `item` (ein Item oder ein Ore-Name, der mit `#` beginnt), `mod` (eine Mod-ID) oder `capability` (der Klassenname der Capability-Schnittstelle, etwa `net.minecraftforge.energy.IEnergyStorage`); `tunnel`, eine von `ME`, `IC2_POWER`, `FE_POWER`, `REDSTONE`, `FLUID`, `ITEM`, `LIGHT`, `BUNDLED_REDSTONE`, `COMPUTER_MESSAGE` |
| `appliedenergistics2:cannon`     | Materiekanone-Munition     | `item`, ein Item (seine Größe wird ignoriert); `weight`, eine Zahl von null oder mehr                                                                                                                                                                                                                                                           |
| `appliedenergistics2:spatial`    | Spatial-Speicher-Whitelist | `class`, der Klassenname einer Tile Entity, die Spatial-Speicher verschieben darf                                                                                                                                                                                                                                                               |

Ein `remove`-Eintrag für den Charger nimmt `input`, das Item, und nichts weiter, da der Charger nur eine Rate für jedes Item hält. Ein Item, das schon eine Rate hat, bekommt durch ein Hinzufügen eine neue Rate, und ein Neuladen setzt die alte Rate nicht zurück. Der Grinder und der Inscriber gleichen einen `remove`-Eintrag über `input` und `output` ab, und der `input` des Inscriber nimmt auch einen Ore-Namen an, der mit `#` beginnt. Ein `add` des Inscriber braucht mindestens eines von `top` und `bottom`. Der Grinder protokolliert `already has a recipe`, wenn der Input belegt ist. Ein `optional_chance` oder `second_chance` ohne sein Item wird abgelehnt. Ein `remove`-Eintrag für Attunement nimmt `input`, das Item, die Mod-ID oder den Klassennamen der Capability. Ein `remove`-Eintrag für die Materiekanone nimmt `input`, das Item. Ein `remove`-Eintrag für Spatial nimmt `input`, den Klassennamen. Ein Item, das Attunement oder die Materiekanone schon hält, ersetzt beim Hinzufügen seinen alten Wert. Spatial lehnt eine Klasse ab, die keine Tile Entity ist, ebenso `TileEntity` selbst und eine Klasse, die schon auf der Liste steht.

Ein entferntes Rezept des Inscriber bleibt in den Listen von Applied Energistics 2 mit den akzeptierten Inputs und optionalen Items, weil dessen API sie nicht leeren kann. Das Rezept selbst läuft nicht mehr.

### Maschinen von Forestry

Die Brücken von Forestry laden nur, wenn Forestry installiert ist. Die meisten nehmen das Rezept oder den Brennstoff einer Maschine als Argumente ihres eigenen `add`-Aufrufs, daher nennt ein Eintrag diese Argumente als Schlüssel. Ein `remove`-Eintrag passt auf Input und Output eines Rezepts, und `{ "all": true }` leert die Maschine.

```json
{
  "bridge": "forestry:carpenter",
  "remove": [
    { "output": "minecraft:paper" }
  ],
  "add": [
    {
      "packagingTime": 50,
      "liquid": "water 250",
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

Bienen- und Holzkohle-Einträge nennen Arten über ihre uid und Blöcke über ihren Namen:

```json
{
  "bridge": "forestry:bee_mutation",
  "remove": [
    { "input": "forestry.speciesWintry", "output": "forestry.speciesCommon" }
  ],
  "add": [
    {
      "output": "forestry.speciesDiligent",
      "first": "forestry.speciesForest",
      "second": "forestry.speciesValiant",
      "chance": 0.2,
      "temperature": "ICY",
      "maxTemperature": "COLD",
      "time": "night"
    }
  ]
}
```

| Brücke                         | Maschine                      | Eintragsschlüssel                                                                                                                                                                                                              |
| ------------------------------ | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `forestry:carpenter`           | Carpenter                     | `packagingTime`, ganze Zahl, optional, Standard 20; `liquid`, eine Flüssigkeit, optional; `box`, ein Item, optional, Standard `empty`; `product`, ein Item; `materials`, ein `pattern`                                         |
| `forestry:centrifuge`          | Centrifuge                    | `timePerItem`, ganze Zahl, optional, Standard 20; `resource`, ein Item; `products`, ein `map:stack:float` von Items zu Chancen; eine fehlende Chance ist 1.0                                                                   |
| `forestry:fabricator`          | Thermionic Fabricator         | `plan`, ein Item, optional, Standard `empty`; `molten`, eine Flüssigkeit; `result`, ein Item; `pattern`, ein `pattern`                                                                                                         |
| `forestry:fabricator_smelting` | Thermionic Fabricator melt    | `resource`, ein Item; `molten`, eine Flüssigkeit; `meltingPoint`, ganze Zahl                                                                                                                                                   |
| `forestry:fermenter`           | Fermenter                     | `resource`, ein Item; `fermentationValue`, ganze Zahl, optional, Standard 100; `modifier`, Zahl, optional, Standard 1.0; `output`, eine Flüssigkeit; `liquid`, eine Flüssigkeit, optional                                      |
| `forestry:fermenter_ore`       | Fermenter (Erz)               | `resource`, ein Ore-Dictionary-Name; `fermentationValue`, ganze Zahl, optional, Standard 100; `modifier`, Zahl, optional, Standard 1.0; `output`, eine Flüssigkeit; `liquid`, eine Flüssigkeit, optional                       |
| `forestry:moistener`           | Moistener                     | `resource`, ein Item; `product`, ein Item; `timePerItem`, ganze Zahl, optional, Standard 20                                                                                                                                    |
| `forestry:squeezer`            | Squeezer                      | `timePerItem`, ganze Zahl, optional, Standard 20; `resources`, eine Liste von einem bis neun Items; `liquid`, eine Flüssigkeit; `remnants`, ein Item, optional, Standard `empty`; `chance`, ganze Zahl, optional, Standard 100 |
| `forestry:still`               | Still                         | `timePerUnit`, ganze Zahl, optional, Standard 100; `input`, eine Flüssigkeit; `output`, eine Flüssigkeit                                                                                                                       |
| `forestry:hygroregulator`      | Hygroregulator                | `resource`, eine Flüssigkeit; `transferTime`, ganze Zahl; `tempChange`, Zahl; `humidChange`, Zahl                                                                                                                              |
| `forestry:squeezer_container`  | Squeezer (Container)          | `container`, ein Item; `time`, ganze Zahl; `remnants`, ein Item; `chance`, Zahl                                                                                                                                                |
| `forestry:fermenter_fuel`      | Fermenter-Brennstoff          | `item`, ein Item; `fermentPerCycle`, ganze Zahl; `burnDuration`, ganze Zahl                                                                                                                                                    |
| `forestry:moistener_resource`  | Moistener-Ressourcen          | `item`, ein Item; `product`, ein Item; `stage`, ganze Zahl; `moistenerValue`, ganze Zahl                                                                                                                                       |
| `forestry:rain_substrate`      | Rainmaker-Substrate           | `item`, ein Item; `duration`, ganze Zahl, optional; `speed`, Zahl                                                                                                                                                              |
| `forestry:bronze_engine_fuel`  | Bronze-Engine-Brennstoff      | `fluid`, ein Flüssigkeitsname; `powerPerCycle`, ganze Zahl; `burnDuration`, ganze Zahl; `dissipationMultiplier`, ganze Zahl                                                                                                    |
| `forestry:copper_engine_fuel`  | Kupfer-Engine-Brennstoff      | `fuel`, ein Item; `powerPerCycle`, ganze Zahl; `burnDuration`, ganze Zahl                                                                                                                                                      |
| `forestry:generator_fuel`      | Elektrische-Engine-Brennstoff | `fuel`, eine Flüssigkeit; `eu`, ganze Zahl; `rate`, ganze Zahl                                                                                                                                                                 |
| `forestry:bee_product`         | Bienenprodukte                | `species`, eine Bienenart-uid wie `forestry.speciesForest`; `output`, ein Item; `chance`, eine Zahl über 0 und bis 1. Ein `remove` nennt die Arten-uid als `input` und das Item als `output`                                   |
| `forestry:bee_specialty`       | Bienen-Spezialprodukte        | `species`, eine Bienenart-uid; `output`, ein Item; `chance`, eine Zahl über 0 und bis 1. Ein `remove` nennt die Arten-uid als `input` und das Item als `output`                                                                |
| `forestry:bee_mutation`        | Bienenmutationen              | `output`, `first` und `second`, Bienenart-uids; `chance`, eine Zahl über 0 und bis 1; optionale Bedingungen `secret`, `temperature`, `maxTemperature`, `humidity`, `maxHumidity` und `time`                                    |
| `forestry:charcoal_wall`       | Holzkohle-Wände               | `block`, ein Block; `amount`, ganze Zahl                                                                                                                                                                                       |
| `forestry:charcoal_wall_state` | Holzkohle-Wände (Zustand)     | `state`, ein Blockzustand; `amount`, ganze Zahl                                                                                                                                                                                |

Der Carpenter und der Fabricator nehmen ihr Raster als `pattern`. Deren Muster kennen kein Flag für Spiegelung, und Forestry lehnt eine `|`-Alternativzutat ab, daher schreibe jede Alternative als Ore-Dictionary-Namen. Beim Carpenter darf `liquid` wegfallen. Die `resources` des Squeezer sind eine Liste, geschrieben als `["minecraft:sugar"]`; ein einzelner Text funktioniert nicht mehr. `remnants` und `chance` des Squeezer gehören zusammen: entweder beide angeben oder keines. Ein `rain_substrate`-Eintrag ohne `duration` ist ein umgekehrtes Substrat, das der Rainmaker als Standard-Dissipationsladung nimmt. Bei `bronze_engine_fuel` wird die Flüssigkeit nur mit ihrem Namen geschrieben, etwa `water`, und ein `remove`-Eintrag nennt sie genauso. Die Standardeinträge von `generator_fuel` nutzen einen Stack von 1 mB, daher schreibt ein Pack für seinen Brennstoff `"bio.ethanol 1"`.

Der Hygroregulator und die Brennstoffbrücken ohne Produkt haben keinen `output`, auf den man passen könnte, daher nennt ein `remove`-Eintrag für sie nur `input`.

Ein `remove` überspringt Forestrys eigene Entfernung, daher behalten die Still und der Fermenter die Flüssigkeit eines entfernten Rezepts in ihren Listen akzeptierter Flüssigkeiten, und der Tank nimmt sie weiterhin an. Eine Maschine, die Forestrys Config abschaltet, hat keine Rezeptliste, und ihre Brücke protokolliert, dass sie sie nicht finden kann. Die Brennstofflisten werden während der Vorinitialisierung von Forestry gefüllt, daher ändert eine Brücke sie erst danach.

`forestry:fermenter_ore` nimmt als `resource` einen nackten Ore-Dictionary-Namen ohne `#`, etwa `treeSapling`, und hat sonst die Schlüssel, Standards und die Rezeptliste von `forestry:fermenter`.

Die Bienenbrücken nennen eine Art über ihre uid, etwa `forestry.speciesForest`, und eine Art, die nicht registriert ist, überspringt den Eintrag. `bee_product` fügt ein Produkt hinzu, das eine Biene dieser Art im Bienenstock erzeugt, und `bee_specialty` eine Spezialität, die eine Biene nur erzeugt, solange sie zufrieden mit ihrer Umgebung ist; jede nimmt eine `chance` über 0 und bis 1. Ein `remove` für beide nennt die Arten-uid als `input` und das Item als `output`. Es passt das Produkt über das Item, daher wird die `chance` im Eintrag nicht verglichen, und das Entfernen nimmt das Produkt unabhängig von seiner Chance.

`forestry:bee_mutation` fügt eine Mutation aus zwei Elternarten zu einem Ergebnis hinzu. `chance` ist ein Bruchteil, und Forestry speichert ihn gerundet als ganze Prozentzahl, also sind `0.2` 20 Prozent. `secret` ist true oder false und markiert die Mutation als geheim, wie Forestry es bei seinen eigenen geheimen Mutationen tut. `temperature` und `humidity` sind Namen wie `ICY`, `COLD`, `NORMAL`, `WARM`, `HOT`, `HELLISH` (und `NONE`) bzw. `ARID`, `NORMAL`, `DAMP`; mit einem `max`-Schlüssel daneben ergeben sie einen Bereich, und ein `max`-Schlüssel allein wird abgelehnt. `time` ist `day` oder `night`. Eine Mutation kann keinen Biomtyp, keinen Datumsbereich und keine Blockanforderung bekommen. Ein `remove` nimmt eine Eltern-uid als `input` und die Ergebnis-uid als `output`; `output` allein entfernt jede Mutation, die diese Art erzeugt.

Die beiden Holzkohle-Brücken fügen eine Wand für den Holzkohlehaufen hinzu. `forestry:charcoal_wall` nimmt einen ganzen Block in jedem Zustand, `forestry:charcoal_wall_state` einen Blockzustand, geschrieben als `minecraft:stone[variant=granite]`. `amount` ist, wie viel Holzkohle die Wand hinzufügt, von -7 bis 54 bei Forestrys Standardmenge an Holzkohle. Forestry lehnt jeden anderen Betrag ab, und RDPL protokolliert diesen Eintrag als fehlgeschlagen. Ein `remove` auf einer der beiden Brücken nennt den Blocknamen als `input` und nimmt jede passende Wand heraus, welche Brücke sie auch hinzugefügt hat, während Forestrys eigenes Entfernen nur die erste nimmt.

### Maschinen von IndustrialCraft 2

IndustrialCraft 2 gibt es in zwei Versionen, die dieselbe Mod-ID `ic2` teilen, der experimentellen und IndustrialCraft 2 Classic, und ihr Maschinencode unterscheidet sich. Die Brücken für die experimentelle Version werden hier beschrieben und tragen den `class:`-Eintrag aus [Pack-Optionen](02-how-packs-work.md#pack-optionen) in ihrem `requires`, damit sie unter Classic inaktiv bleiben. Die Classic-Brücken stehen im nächsten Abschnitt.

```json
{
  "bridge": "ic2:macerator",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    {
      "input": "minecraft:cobblestone*2",
      "metadata": "{}",
      "replace": false,
      "outputs": ["minecraft:gravel"]
    }
  ]
}
```

Ein `input` wird als `modid:item@meta*amount`, `OreDict:name*amount` oder bei einer Flüssigkeit als `Fluid:name*amount` geschrieben. Lässt man `@meta` weg, gilt Metadaten 0, und `@*` passt auf jeden Metadatenwert. Die `metadata` ist ein Text in Form eines NBT-Compounds wie `{minHeat:1000}`, und `{}`, wenn die Maschine keines braucht. Mit `replace` auf `true` wird ein bestehendes Rezept für denselben Input ersetzt. Ein unbekanntes Item wird protokolliert und der Eintrag übersprungen.

| Brücke                       | Maschine                             | Eintragsschlüssel                                                                                            |
| ---------------------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------ |
| `ic2:macerator`              | Macerator                            | `input`, `metadata`, `replace`, `outputs`, eine Liste von Items                                              |
| `ic2:extractor`              | Extraktor                            | `input`, `metadata`, `replace`, `outputs`                                                                    |
| `ic2:compressor`             | Kompressor                           | `input`, `metadata`, `replace`, `outputs`                                                                    |
| `ic2:centrifuge`             | Thermische Zentrifuge                | `input`, `metadata` mit `minHeat`, `replace`, `outputs`                                                      |
| `ic2:block_cutter`           | Blockschneider                       | `input`, `metadata` mit `hardness`, `replace`, `outputs`                                                     |
| `ic2:blast_furnace`          | Hochofen                             | `input`, `metadata` mit `fluid` und `duration`, `replace`, `outputs`                                         |
| `ic2:metal_former_extruding` | Metallformer (Strangpressen)         | `input`, `metadata`, `replace`, `outputs`                                                                    |
| `ic2:metal_former_cutting`   | Metallformer (Schneiden)             | `input`, `metadata`, `replace`, `outputs`                                                                    |
| `ic2:metal_former_rolling`   | Metallformer (Walzen)                | `input`, `metadata`, `replace`, `outputs`                                                                    |
| `ic2:ore_washing`            | Erzwaschanlage                       | `input`, `metadata` mit `amount`, `replace`, `outputs`                                                       |
| `ic2:canner_bottle`          | Konservierer (Befüllen)              | `container`, `fill`, beide wie ein `input` geschrieben; `output`, ein Item                                   |
| `ic2:canner_enrich`          | Konservierer (Anreichern)            | `fluid`, eine Flüssigkeit; `additive`, wie ein `input` geschrieben; `output`, eine Flüssigkeit               |
| `ic2:fermenter`              | Fermenter                            | `input`, ein Flüssigkeitsname; `inputAmount`; `heat`; `output`, ein Flüssigkeitsname; `outputAmount`         |
| `ic2:electrolyzer`           | Elektrolyseur                        | `input`, ein Flüssigkeitsname; `inputAmount`; `euPerTick`; `ticksNeeded`; `outputs`, eine Liste von Objekten |
| `ic2:semi_fluid_generator`   | Semiflüssiggenerator                 | `fluidName`; `energyPerMb`; `energyPerTick`                                                                  |
| `ic2:fluid_heat_generator`   | Flüssigbrennstoff-Feuerstelle        | `fluidName`; `amount`; `heat`                                                                                |
| `ic2:liquid_heatup`          | Flüssigkeitswärmetauscher (Erhitzen) | `fluidName`, die kalte Flüssigkeit; `fluidOutput`; `huPerMB`                                                 |
| `ic2:liquid_cooldown`        | Flüssigkeitswärmetauscher (Abkühlen) | `fluidName`, die heiße Flüssigkeit; `fluidOutput`; `huPerMB`                                                 |
| `ic2:matter_amplifier`       | Massenfabrikator-Verstärker          | `input`, `amplification`, `metadata`, `replace`                                                              |
| `ic2:recycler_blacklist`     | Recycler-Sperrliste                  | `input`                                                                                                      |
| `ic2:recycler_whitelist`     | Recycler-Erlaubnisliste              | `input`                                                                                                      |
| `ic2:scrapbox_drops`         | Schrottkisten-Drops                  | `drop`, ein Item; `weight`, eine Zahl relativ zu den anderen Drops                                           |

Die `outputs` des Elektrolyseurs sind Objekte mit `fluidName`, `fluidAmount` und `tankDirection`, einem Seitennamen; das ist die Art `objects` aus der Tabelle der Argumentarten unter [Maschinenrezepte](#maschinenrezepte). Ein `remove`-Eintrag passt auf `input` und `output`, wo die Liste der Maschine beides hält. Der Fermenter und der Elektrolyseur passen einen `remove`-Eintrag auf den Namen der Output-Flüssigkeit. Die Flüssigbrennstoffe, der Wärmetauscher und die Recycler-Listen haben keinen Output, auf den man passen könnte, daher nennen ihre `remove`-Einträge nur `input`, und die Verstärker des Massenfabrikators funktionieren ebenso. Die Schrottkisten-Drops passen auf `output`, das Item. Die Maschinen mit einem Rezept-Cache, vom Macerator bis zu den Recycler-Listen, werden nach einer Änderung aktualisiert, wie unter `refresh` oben gezeigt, sodass ein entferntes Rezept sofort aufhört zu funktionieren. Gib die Metadaten-Schlüssel an, die die Tabelle nennt: ein Hochofen-Rezept mit `{}` hat ein `fluid` und `duration` von 0 und läuft nie.

IndustrialCraft 2 hat für vier Dinge keinen Speicher, den eine Brücke ändern könnte, daher gibt es dafür keine Brücke: die Recycler-Rezepte selbst (die beiden Listen oben nutzen), die Maschinen, die Flüssigkeitsbehälter leeren und füllen, den Ofen (er liest die Vanilla-Ofenrezepte, siehe [Ofenrezepte und Brennstoffe](#ofenrezepte-und-brennstoffe)) und die erweiterten Werkbankrezepte, die Crafting-Table-Rezepte sind.

Der Fermenter und der Elektrolyseur laufen ebenfalls über den Adapter `ic2_native`, mit den Maschinen `fermenter` und `electrolyzer`, daher passt ein `remove`-Eintrag für eine der beiden auf den Namen der Output-Flüssigkeit, und die `add`-Schlüssel sind die aus der Tabelle. Die Schrottkisten-Drops laufen über denselben Adapter, mit der Maschine `scrapbox`. Nach jeder Änderung, einer Entfernung, einer Ergänzung oder einer Wiederherstellung, baut die Brücke die kumulativen Chance-Grenzen der Drops neu auf, sodass sich die übrigen Drops die Chance nach ihren Gewichten teilen.

### Maschinen von IndustrialCraft 2 Classic

Die Classic-Brücken laden nur unter IndustrialCraft 2 Classic, was sie am `class:`-Eintrag ihres `requires` erkennen. Jeder `add`-Eintrag braucht eine `id`, einen Namen deiner Wahl für das Rezept; ein doppelter Name bekommt ein Suffix. Der Konservierer, sein Brennstoff und seine Reparaturrezepte laufen über den Adapter `ic2classic_native`, daher nennen ihre Brückendateien ein `machine` anstelle von `class`, `add` und `list`.

```json
{
  "bridge": "ic2classic:macerator",
  "remove": [
    { "input": "minecraft:redstone_ore" }
  ],
  "add": [
    {
      "id": "pack_gravel",
      "input": { "stack": "minecraft:cobblestone", "amount": 2 },
      "output": "minecraft:gravel"
    }
  ]
}
```

| Brücke                              | Maschine                            | Eintragsschlüssel                                                                                                                                                                                                                  |
| ----------------------------------- | ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ic2classic:macerator`              | Macerator                           | `id`; `input`, ein Objekt mit `stack` und `amount`; `output`, ein Item; `xp`, Zahl, optional, Standard 0                                                                                                                           |
| `ic2classic:compressor`             | Kompressor                          | `id`, `input`, `output`, `xp`, Zahl, optional, Standard 0                                                                                                                                                                          |
| `ic2classic:extractor`              | Extraktor                           | `id`, `input`, `output`, `xp`, Zahl, optional, Standard 0                                                                                                                                                                          |
| `ic2classic:sawmill`                | Sägewerk                            | `id`, `input`, `output`, `xp`, Zahl, optional, Standard 0                                                                                                                                                                          |
| `ic2classic:massfab_amplifier`      | Massenfabrikator-Verstärker         | `input`, ein Item; `amplification`, ganze Zahl; `id`, optional; den UU-Materie-Output fügt IC2 Classic selbst hinzu                                                                                                                |
| `ic2classic:recycler`               | Recycler                            | `id`, `input`, `output`                                                                                                                                                                                                            |
| `ic2classic:electrolyzer_charge`    | Elektrolyseur (Laden)               | `id`; `input`, ein Item; `output`, ein Item; `energy`, ganze Zahl                                                                                                                                                                  |
| `ic2classic:electrolyzer_discharge` | Elektrolyseur (Entladen)            | `id`, `input`, `output`, `energy`                                                                                                                                                                                                  |
| `ic2classic:electrolyzer_both`      | Elektrolyseur (in beide Richtungen) | `id`, `input`, `output`, `energy`; ein Rezept, das lädt und entlädt                                                                                                                                                                |
| `ic2classic:fluid_generator`        | Flüssigkeitsgenerator               | `fluid`, ein Flüssigkeitsname; `burnTicks`, ganze Zahl; `euPerTick`, eine Zahl                                                                                                                                                     |
| `ic2classic:rare_earth`             | Seltenerd-Extraktor                 | `value`, eine Zahl; `items`, eine Liste von Items                                                                                                                                                                                  |
| `ic2classic:scrapbox`               | Schrottkisten-Drops                 | `drop`, ein Item; `chance`, eine Zahl                                                                                                                                                                                              |
| `ic2classic:canner`                 | Konservierer                        | `container`, ein Item; `input`, ein Item oder ein Erzname, der mit `#` beginnt; `output`, ein Item; `amount`, optional                                                                                                             |
| `ic2classic:canner_fuel`            | Konservierer-Brennstoff             | `item`, ein Item; `amount`, Pflicht, von 1 bis 1000000; `multiplier`, optional, Standard 0                                                                                                                                         |
| `ic2classic:canner_effect`          | Konservierer (Effekt)               | `item`, ein Item; `effect`, ganze Zahl von 1 bis 1023                                                                                                                                                                              |
| `ic2classic:canner_repair`          | Konservierer (Reparatur)            | `item`, ein beschädigbares Item von IC2 Classic; `meta`, ganze Zahl von 0 bis 32767, optional, Standard 32767; `input`, ein Item oder ein Erzname, der mit `#` beginnt; `amount`, optional; `effect`, ganze Zahl von 1 bis 1000000 |

Bei den Maschinenbrücken passt ein `remove`-Eintrag auf `input` und `output`. Der Flüssigkeitsgenerator und der Seltenerd-Extraktor nennen nur `input`, und die Schrottkiste nennt `output`. Ein Recycler-`remove` kann nicht verhindern, dass ein Item recycelt wird, weil Items ohne Rezept in der Maschine selbst auf Schrott zurückfallen. Ein Elektrolyseur-Rezept, das in beide Richtungen funktioniert, ist ein Eintrag in `ic2classic:electrolyzer_both`; das Entfernen dort nimmt beide Richtungen heraus, während ein Entfernen in der Lade- oder Entladebrücke die andere Richtung bestehen lässt. Ist eine `id` schon belegt, probiert die Brücke `id_2`, `id_3` und so weiter bis 99, bevor sie aufgibt. Nach einer Änderung an der Schrottkiste berechnet die Brücke die Drop-Chancen selbst neu.

`ic2classic:canner_repair` listet die Reparaturrezepte des Konservierers, daher passt ein `remove`-Eintrag auf `input`, und ein `all` auf Dateiebene leert sie.

`ic2classic:canner_effect` legt fest, welche Effekt-ID der Konservierer einem Item gibt. Ein `add` gibt dem Item eine Effekt-ID, und ein `remove`-Eintrag nennt das `item` und nimmt seine Effekt-ID weg. Der Effekt selbst, also was die ID beim Konservieren bewirkt, ist Code in IC2 Classic, daher kann ein Pack nur eine vorhandene ID einem Item zuweisen; einen neuen Effekt findest du unter [Nicht berücksichtigt](11-reference.md#nicht-berücksichtigt) in der Referenz.

IndustrialCraft 2 Classic hat keine Brücke für den Ofen (er liest die Vanilla-Ofenrezepte), die erweiterten Werkbankrezepte (sie sind Crafting-Table-Rezepte), die Erz-Scanregistry und die Teleporter-Registry, und keines davon ist eine Liste von Maschinenrezepten.

### Maschinen von Extra Utilities 2

Die Brücken von Extra Utilities 2 laden nur, wenn Extra Utilities 2 installiert ist. Ofen, Zerkleinerer, Verzauberer, Resonator und die zehn Generatoren laufen alle über den Adapter `extrautils2_native`, und jede Brückendatei nennt die Maschine oder den Generator als ihr `machine`.

```json
{
  "bridge": "extrautils2:crusher",
  "remove": [
    { "input": "minecraft:blaze_rod" }
  ],
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget 0*9", "secondary": "minecraft:gravel", "chance": 0.25, "energy": 6000, "time": 100 }
  ]
}
```

```json
{
  "bridge": "extrautils2:resonator",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "energy": 4000, "ownerTag": false, "rainbow": true, "requirementText": "Needs a rainbow" }
  ]
}
```

| Brücke                             | Maschine               | Eintragsschlüssel                                                                                                                            |
| ---------------------------------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `extrautils2:furnace`              | Ofen                   | `input`, ein Item; `output`, ein Item; `energy`, optional, Standard 2000; `time`, optional, Standard 200                                     |
| `extrautils2:crusher`              | Zerkleinerer           | `input`, `output`; `secondary` und `chance` zusammen, optional; `energy`, optional, Standard 4000; `time`, optional, Standard 200            |
| `extrautils2:enchanter`            | Verzauberer            | `input`, `output`; `lapis`, ganze Zahl; `gem`, ein Erzname; `energy`, Pflicht; `time`, optional                                              |
| `extrautils2:resonator`            | Resonator              | `input`, `output`; `energy`, ganze Zahl; `ownerTag`, `true` oder `false`; `requirementText`, optional; `rainbow`, optional, Standard `false` |
| `extrautils2:generator_tnt`        | TNT-Generator          | `input`, ein Item; `energy`, gesamte RF; `rate`, RF pro Tick, Pflicht                                                                        |
| `extrautils2:generator_pink`       | Pinker Generator       | `input`, `energy`, `rate`, Pflicht                                                                                                           |
| `extrautils2:generator_netherstar` | Nether-Stern-Generator | `input`, `energy`, `rate`, Pflicht                                                                                                           |
| `extrautils2:generator_ender`      | Ender-Generator        | `input`, `energy`, `rate`, Pflicht                                                                                                           |
| `extrautils2:generator_dragon`     | Drachen-Generator      | `input`, `energy`, `rate`, Pflicht                                                                                                           |
| `extrautils2:generator_ice`        | Eis-Generator          | `input`, `energy`, `rate`, Pflicht                                                                                                           |
| `extrautils2:generator_death`      | Todes-Generator        | `input`, `energy`, `rate`, Pflicht                                                                                                           |
| `extrautils2:generator_lava`       | Lava-Generator         | `energy`, `rate`; `fluid`, ein Flüssigkeitsname; `amount`, in Millibuckets                                                                   |
| `extrautils2:generator_redstone`   | Redstone-Generator     | `energy`, `rate`; `item`, ein Item oder ein Erzname; `count`; `fluid`; `amount`                                                              |
| `extrautils2:generator_slime`      | Schleim-Generator      | `energy`, `rate`; `item`; `count`; `item2`, ein Item mit seiner Anzahl                                                                       |

Bei Ofen, Zerkleinerer und Verzauberer ist `energy` die gesamte RF, die ein Crafting verbraucht, und `time` die Verarbeitungszeit in Ticks (1 bis 1000000). Der Verzauberer verlangt `energy`; ohne `time` nutzt er die Rate des Verzauberers von 40 RF pro Tick. `secondary` und `chance` müssen beide angegeben oder beide weggelassen werden. Beim Resonator lässt `rainbow` auf `true` das Rezept nur fortschreiten, solange ein Regenbogengenerator auf derselben Frequenz Strom liefert, und setzt den Anforderungstext auf "[Requires an active Rainbow Generator]", sofern `requirementText` keinen anderen Text gibt. Ohne `rainbow` ändert `requirementText` nur den angezeigten Text. Eine `shouldProgress`-Closure des Resonators (eine Groovy-Funktion) hat keine Datenform, daher kann ein Pack sie nicht setzen; `rainbow` deckt den Standardfall ab.

Die erste Gruppe der Generatoren nimmt einen brennbaren Gegenstand. Seine Brenndauer ist `energy` geteilt durch `rate`, und `rate` ist Pflicht. Der Eis-Generator nimmt auch Schnee, da Schnee einer seiner Brennstoffe ist. Die letzten drei Generatoren nehmen ein Rezept mit den gezeigten Eingaben, und ein Schlüssel, den die Maschine nicht hat, wird abgelehnt. Ein `remove`-Eintrag passt auf das Item, beim Zerkleinerer auf `input` und `output`. Die eingebauten Rezepte des Ofens von Extra Utilities 2 spiegeln das Vanilla-Schmelzen, daher passt ein `remove` auf `extrautils2:furnace` nie darauf: entferne sie über das Vanilla-Schmelzen (siehe [Ofenrezepte und Brennstoffe](#ofenrezepte-und-brennstoffe)) und nutze die Brücke nur, um reine Ofenrezepte hinzuzufügen. Das Standardrezept des Pinken Generators hat keine aufgeführten Eingaben, daher nimmt ein `remove` es nie heraus. Die Verzauberer-Brücke öffnet sich erst, wenn Extra Utilities 2 seine Maschinen eingerichtet hat, und die Generatoren und die anderen Maschinen stellen ein entferntes Rezept beim Neuladen an seiner alten Stelle wieder her.

Sechs Generatoren haben keine Brücke. Der Ofen-, der Überlebens- und der Overclock-Generator nutzen die Vanilla-Brennzeiten, die sich über einen Forge-Brennstoff-Handler ändern. Der Trank-, der Verzauberungs- und der Kulinarik-Generator berechnen ihre Ausgabe aus dem Stack, daher gibt es für sie keine Rezeptliste.

Die Grid-Power-Brücke (`extrautils2:grid_power`) setzt den Leistungsmultiplikator, die Skalierung und die Grundleistung eines passiven Generators. Jeder Eintrag nennt einen `generator`, einen der passiven Generatortypen von Extra Utilities 2, ohne Beachtung der Groß- und Kleinschreibung. Gib einen `multiplier`, eine `scaling`, ein `basePower` oder mehrere davon zusammen an. `basePower` ist die Grundleistung des Generators in GP, die Zahl, die Extra Utilities 2 als "Base Power Given" anzeigt: die Ausgabe des Generators wird mit deinem Wert geteilt durch den ursprünglichen Wert multipliziert, daher gibt der Solar-Generator mit `basePower` 3 das Dreifache seiner normalen Ausgabe, und ein Wert gleich dem Original ändert nichts. Der Tooltip zeigt weiter die ursprüngliche Zahl. Die Abschluss-Leistungsstufe ist nicht änderbar. Es gibt kein `remove` auf dieser Brücke: nimm den Eintrag aus der Datei oder das ganze Pack heraus und lade neu, dann gehen die Werte des Generators genau auf ihren früheren Stand zurück.

```json
{
  "bridge": "extrautils2:grid_power",
  "add": [
    { "generator": "dragon", "multiplier": "solar" },
    { "generator": "netherstar", "scaling": [80, 0.66, 160, 0.5] },
    { "generator": "wind", "basePower": 3 }
  ]
}
```

| Schlüssel    | Pflicht                                            | Wert             | Standard              | Was er macht                                                                                                                                                 |
| ------------ | -------------------------------------------------- | ---------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `generator`  | ja                                                 | Text             | keiner                | Der passive Generatortyp. Der Fehler nennt die akzeptierten Namen.                                                                                           |
| `multiplier` | eines von `multiplier`, `scaling` oder `basePower` | Zahl oder Text   | der Wert vor dem Pack | Eine Zahl von 0 bis 1000000 oder eines von `constant`, `solar`, `lunar` oder `wind`.                                                                         |
| `scaling`    | eines von `multiplier`, `scaling` oder `basePower` | Array von Zahlen | der Wert vor dem Pack | Paare aus einer Leistungsschwelle (GP, 0 bis 1000000000, steigend) und einem Faktor (0 bis 1), etwa `[80, 0.66, 160, 0.5]`.                                  |
| `basePower`  | eines von `multiplier`, `scaling` oder `basePower` | Zahl             | der Wert vor dem Pack | Eine Zahl von 0 bis 1000000, die Grundleistung des Generators in GP. Die Ausgabe wird mit diesem Wert geteilt durch die ursprüngliche Grundleistung skaliert |

### Botania

Die Brücken von Botania laden nur, wenn Botania installiert ist. Die meisten sind einfache Brücken, die ihre Schlüssel in der Brückendatei nennen. Die Sonderblumen, die Trankarten, die Lexikon-Einträge, die Lexikon-Seiten und die Lexikon-Rezeptzuordnungen laufen über den Adapter `botania_native`, daher nennen ihre Brückendateien eine `machine` anstelle von `class`, `add` und `list`. Der Agglomerations-Multiblock und die Agglomerationsseiten von Botania Tweaks laufen über denselben Adapter (siehe unten bei Botania Tweaks). Dies sind die bekannten Grenzen:

- Ein Entfernen über eine Item-Ausgabe entfernt auch die Ore-Dictionary-Rezepte, die dieses Item herstellen.
- Das Entfernen einer Sonderblumen-Ausgabe (Blütenblatttiegel) entfernt jedes Blütenblatttiegel-Rezept für eine Sonderblume, da Ausgaben ohne NBT passen.
- Ein entferntes Rezept steht trotzdem noch auf seiner Lexikonseite.
- Manainfusion, Mana-Alchemie und Mana-Beschwörung teilen sich eine Rezeptliste, daher entfernt ein Entfernen über die Ausgabe in einer Brücke auch passende Rezepte der beiden anderen.
- Ein Rezept, dessen Eingabe ein Flüssigkeitsbehälter ist, passt nie auf eine Auswahl nach Flüssigkeitsname.
- Eine gesetzte Blume, deren Schlüssel entfernt wurde, bleibt in der Welt und tut nichts.
- Lexikon-Rezeptseiten (Handwerk, Infusion, Rune, Blüte, Elfen) nehmen das erste Rezept, dessen Ausgabe Item und Meta des Eintrags trifft, ohne NBT; eine Handwerksseite nimmt eine `recipe`-ID oder eine Liste von IDs, eine Brauseite nimmt die Texte `brew` und `bottom`. Ein `remove` auf `botania:lexicon_entry` mit `input` auf `#<Kategoriename>` entfernt jeden Eintrag dieser Kategorie, und auf `botania:lexicon_page` mit `input` auf `#<Eintragsname>` entfernt die Seiten dieses Eintrags.
- Eine Lexikon-Rezeptzuordnung bestimmt, welcher Eintrag und welche Seite das Lexikon für ein Item öffnet. Ein Entfernen nimmt nur die Zuordnung weg; die Seite bleibt.
- Ein `remove` auf `botania:mana_infusion` mit `input` auf `#catalyst:<Block>` oder `#catalyst:<Block>:<Meta>` entfernt die Rezepte der gemeinsamen Liste, die diesen Katalysatorblock nutzen, etwa `#catalyst:botania:alchemycatalyst`; ein Rezept ohne Katalysator trifft das nie. Nur die Manainfusion hat die Katalysatorrolle.
- Eine mit `mini` hinzugefügte Blume wird beim Neuladen zusammen mit ihrer Mini-Blume entfernt; das Entfernen einer Blume von Botania selbst entfernt ihre Chibi-Blume nicht, die unter ihrem eigenen Schlüssel bleibt.

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "output": "botania:petal 0" }
  ],
  "add": [
    { "output": "mypack:mossy_petal", "inputs": ["minecraft:cobblestone", "minecraft:vine"] }
  ]
}
```

```json
{
  "bridge": "botania:mana_infusion",
  "remove": [
    { "input": "#catalyst:botania:conjurationcatalyst" }
  ],
  "add": [
    { "output": "minecraft:emerald", "input": "minecraft:bone", "mana": 700, "catalyst": "botania:alchemycatalyst" }
  ]
}
```

```json
{
  "bridge": "botania:brew",
  "add": [
    {
      "brew": {
        "key": "mypack_quick",
        "name": "mypack.quick",
        "cost": 1200,
        "incense": false,
        "bloodPendant": false,
        "effects": [{ "potion": "minecraft:speed", "duration": 200, "amplifier": 0 }]
      }
    }
  ]
}
```

| Brücke                     | Maschine                            | Eintragsschlüssel                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------------------- | ----------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botania:apothecary`       | Blütenblatttiegel                   | `output`, ein Item; `inputs`, eine Liste von Zutaten                                                                                                                                                                                                                                                                                                                                                                                |
| `botania:brew`             | Trankarten                          | `brew`, ein Objekt mit `key`, `name`, `color`, `cost`, `effects`, `incense` und `bloodPendant`; `color` ist optional, Standard 16777215 (0xFFFFFF); jeder Effekt hat `potion`, `duration` und `amplifier`; `incense` und `bloodPendant` sind optional, `true` oder `false`, Standard `true`; `false` hält die Trankart aus Räucherstäbchen bzw. aus dem Blutanhänger heraus. Ein Entfernen nimmt den `key` der Trankart als `input` |
| `botania:brew_recipe`      | Trankrezepte                        | `brew`, der Schlüssel einer Trankart; `inputs`, eine Liste von Zutaten                                                                                                                                                                                                                                                                                                                                                              |
| `botania:elven_trade`      | Elfenhandel                         | `outputs`, eine Liste von Items; `inputs`, eine Liste von Zutaten                                                                                                                                                                                                                                                                                                                                                                   |
| `botania:flower_menu`      | Kreativ-Blumenmenü                  | `key`, der Schlüssel einer Sonderblume                                                                                                                                                                                                                                                                                                                                                                                              |
| `botania:flowers`          | Sonderblumen (Adapter)              | `key`; `class`, die Klasse der Blume; `mod`, optional, Standard `botania`; `mini`, optional, die Klasse einer Mini-Blume, registriert als `<key>Chibi` mit ihrer Signatur, ihrem Eintrag in der Mini-Blumen-Tabelle und dem Manainfusionsrezept, das die Blume in sie verwandelt                                                                                                                                                    |
| `botania:knowledge`        | Lexikon-Wissensarten                | `id`; `color`, ein Farbname, optional, Standard `RESET`; `autoUnlock`, `true` oder `false`, optional, Standard `false`                                                                                                                                                                                                                                                                                                              |
| `botania:lexicon_category` | Lexikon-Kategorien                  | `name`; `icon`, ein Objekt mit `path`; `priority`, eine ganze Zahl, optional, Standard 5                                                                                                                                                                                                                                                                                                                                            |
| `botania:lexicon_entry`    | Lexikon-Einträge (Adapter)          | `name`; `category`; `icon`, optional; `priority`, optional, `true` oder `false`; `knowledge`, optional, eine ID einer Wissensart; `extra`, ein Item oder eine Liste, optional                                                                                                                                                                                                                                                       |
| `botania:lexicon_page`     | Lexikon-Seiten (Adapter)            | `entry`, der Name des Lexikon-Eintrags; `type`; `name`; `index`, optional; `resource` für ein Bild; `entity` und `size` für eine Entitätsseite, `size` eine ganze Zahl ab 1; `recipe` für eine Handwerksseite, eine ID oder eine Liste; `output` für eine Blüten-, Runen-, Infusions- oder Elfenseite, ein Item oder eine Liste; `brew` und `bottom` für eine Brauseite                                                             |
| `botania:lexicon_mapping`  | Lexikon-Rezeptzuordnungen (Adapter) | `stack`, ein Item; `entry`, der Name des Lexikon-Eintrags; `page`, eine ganze Zahl von 0 bis zur letzten Seite des Eintrags. Ein Hinzufügen wird abgelehnt, wenn der Stack schon eine Zuordnung hat, der Eintrag unbekannt ist oder die Seite außerhalb liegt. Ein Entfernen nimmt das zugeordnete Item als `input`, oder `#<Eintragsname>` für alle Zuordnungen eines Eintrags                                                     |
| `botania:magnet_block`     | Schwarze Liste Mana-Magnet (Blöcke) | `block`, ein Blockname; `meta`, eine ganze Zahl                                                                                                                                                                                                                                                                                                                                                                                     |
| `botania:magnet_item`      | Schwarze Liste Mana-Magnet (Items)  | `item`, ein Item                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `botania:mana_alchemy`     | Mana-Alchemie                       | `output`, ein Item; `input`, eine Zutat; `mana`, ganze Zahl, optional, Standard 100                                                                                                                                                                                                                                                                                                                                                 |
| `botania:mana_conjuration` | Mana-Beschwörung                    | `output`, ein Item; `input`, eine Zutat; `mana`, ganze Zahl, optional, Standard 100                                                                                                                                                                                                                                                                                                                                                 |
| `botania:mana_infusion`    | Manainfusion                        | `output`, ein Item; `input`, eine Zutat; `mana`, ganze Zahl, optional, Standard 100; `catalyst`, ein Blockzustand, optional, etwa `botania:alchemycatalyst`                                                                                                                                                                                                                                                                         |
| `botania:orechid`          | Orechid                             | `ore`, ein Erzname; `weight`, eine ganze Zahl                                                                                                                                                                                                                                                                                                                                                                                       |
| `botania:orechid_ignem`    | Orechid Ignem                       | `ore`, ein Erzname; `weight`, eine ganze Zahl                                                                                                                                                                                                                                                                                                                                                                                       |
| `botania:pure_daisy`       | Reines Gänseblümchen                | `input`, ein Blockzustand; `output`, ein Blockzustand; `time`, optional, eine ganze Zahl                                                                                                                                                                                                                                                                                                                                            |
| `botania:rune_altar`       | Runenaltar                          | `output`, ein Item; `mana`, eine ganze Zahl; `inputs`, eine Liste von Zutaten                                                                                                                                                                                                                                                                                                                                                       |

Ein `remove` über `input` nimmt Rezepte, die jede angegebene Eingabe enthalten; mit `exact: true` müssen die Eingaben des Rezepts genau der angegebenen Menge entsprechen.

### Crafting-Tische

Die ArmorPlus-Werkbänke, der Avaritia Extreme Crafting Table, der Extended-Crafting-Tisch und der Better-With-Mods-Amboss verwenden dasselbe Rezeptformat. Jede Brücke lädt nur, wenn ihr Mod installiert ist. Ein Rezept ist geformt (`pattern` und `key`) oder ungeformt (`ingredients`), nie beides. Ein `remove`-Eintrag entfernt Rezepte über `output` oder `input`; `{ "all": true }` ist bei diesen Brücken nicht erlaubt. Ein Neuladen setzt zurück, was entfernt wurde, und verwirft, was hinzugefügt wurde.

```json
{
  "bridge": "avaritia:extreme_crafting",
  "remove": [
    { "output": "avaritia:resource" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:gold_ingot" }, "output": "minecraft:gold_block 0*2" },
    { "ingredients": ["minecraft:stone", "#ingotIron"], "output": "minecraft:diamond" }
  ]
}
```

Die Werkbank von Pyrotech nimmt dasselbe Rezeptformat in `recipe` und einen `name`, mit einem optionalen Werkzeug: `tool` ist ein Item oder `#<Ore-Dictionary-Name>`, das der Spieler in der Hand halten muss, und `toolDamage` ist der Schaden, den jedes Herstellen daran verursacht. Die Brücken `pyrotech:worktable_blacklist` und `pyrotech:worktable_whitelist` fügen eine Vanilla-Rezept-ID (`recipe`) zu den Listen der Werkbank hinzu; ein Pfad `*` nimmt einen ganzen Mod, wie in `minecraft:*`. `stages` ist optional und ist der Stufenbaum, den ein Spieler braucht, um dieses Rezept zu nutzen, wie im Abschnitt Pyrotech unten.

```json
{
  "bridge": "pyrotech:worktable",
  "add": [
    { "name": "mypack:iron_plate", "recipe": { "ingredients": ["minecraft:iron_ingot", "minecraft:iron_ingot"], "output": "minecraft:iron_block" }, "tool": "pyrotech:iron_hammer", "toolDamage": 3 }
  ]
}
```

| Schlüssel     | Wo     | Wert                                                                        | Was er macht                                                                                                                                                                                                                                                                                 |
| ------------- | ------ | --------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`       | remove | Item oder `#<Ore-Dictionary-Name>`                                          | Trifft jede Zutat                                                                                                                                                                                                                                                                            |
| `output`      | remove | Item                                                                        | Trifft das Ergebnis                                                                                                                                                                                                                                                                          |
| `output`      | add    | Item als `mod:item meta*count`, Pflicht                                     | Das Ergebnis und seine Anzahl                                                                                                                                                                                                                                                                |
| `pattern`     | add    | Liste von Zeilen                                                            | Das geformte Raster, eine Zeichenkette pro Zeile, ein Leerzeichen für einen leeren Platz; jede Zeile hat dieselbe Länge und liegt innerhalb der Tabellengröße                                                                                                                                |
| `key`         | add    | Objekt, das je ein Zeichen auf Items oder `#<Ore-Dictionary-Name>` abbildet | Was jedes Zeichen des Musters bedeutet; jeder Schlüssel muss verwendet werden. Ein Ore-Dictionary-Name ohne Items wird abgelehnt                                                                                                                                                             |
| `ingredients` | add    | Liste von Items oder `#<Ore-Dictionary-Name>`                               | Die ungeformten Zutaten, höchstens so viele, wie der Tisch Plätze hat                                                                                                                                                                                                                        |
| `mirrored`    | add    | `true` oder `false`, optional                                               | Ob das gespiegelte Muster auch passt; Standard `false` für den Avaritia-Extreme-Crafting-Tisch, die Extended-Crafting-Tische, den Better-With-Mods-Amboss, den Pyrotech-Werktisch und den Better-With-Addons-Infuser, sonst `true`. ArmorPlus passt in beide Richtungen, egal was hier steht |
| `tier`        | add    | ganze Zahl von 0 bis 4, optional                                            | Nur Extended Crafting: `1` Basic, `2` Advanced, `3` Elite, `4` Ultimate; `0`, der Standard, passt auf jeden Tisch, der groß genug ist                                                                                                                                                        |
| `shape`       | remove | `shaped` oder `shapeless`, optional                                         | Begrenzt das Entfernen auf geformte oder ungeformte Rezepte; allein entfernt es jedes Rezept dieser Form. Extended-Crafting-Tische können beides nicht unterscheiden, daher protokollieren sie dort einen Fehler und entfernen nichts                                                        |

| Brücke                      | Tisch                                    | Raster          |
| --------------------------- | ---------------------------------------- | --------------- |
| `armorplus:workbench`       | ArmorPlus-Werkbank                       | 3 x 3           |
| `armorplus:high_tech_bench` | ArmorPlus High-Tech Bench                | 5 x 5           |
| `armorplus:ulti_tech_bench` | ArmorPlus Ulti-Tech Bench                | 7 x 7           |
| `armorplus:champion_bench`  | ArmorPlus Champion Bench                 | 9 x 9           |
| `avaritia:extreme_crafting` | Avaritia Extreme Crafting Table          | 9 x 9           |
| `extendedcrafting:table`    | Extended-Crafting-Tische                 | 3 x 3 bis 9 x 9 |
| `betterwithmods:anvil`      | Better-With-Mods-Soulforged-Steel-Amboss | 4 x 4           |

Grenzen: Der Better-With-Mods-Amboss stellt auch jedes Vanilla-Rezept her, das hineinpasst, und ein `remove` reicht nur an die eigene Liste des Ambosses. Die Werkbank von Pyrotech stellt auch Vanilla-Rezepte her, solange ihre Blacklist sie nicht ausblendet, und ein `remove` erreicht nur ihre eigene Liste. „Alles sperren“ wird nicht angeboten; nenne stattdessen die Vanilla-Rezepte oder `mod:*`.

```json
{
  "bridge": "extendedcrafting:ender",
  "remove": [
    { "input": "minecraft:redstone_block" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:iron_ingot" }, "output": "minecraft:iron_block", "time": 10 }
  ]
}
```

`extendedcrafting:ender` (Ender Crafter) nimmt die Tisch-Schlüssel von oben, außer `tier`, auf einem 3 x 3 Raster. `time` ist die Herstellungszeit in ganzen Sekunden, 1 oder mehr; fehlt sie, setzt die Mod-Konfiguration sie. Ein `remove` entfernt Rezepte über `output` oder `input`.

```json
{
  "bridge": "extendedcrafting:compression",
  "add": [
    { "output": "minecraft:gold_ingot 0*7", "input": "minecraft:clay_ball", "inputCount": 100, "catalyst": "minecraft:diamond", "consumeCatalyst": true, "powerCost": 10000, "powerRate": 1000 }
  ],
  "remove": [
    { "output": "extendedcrafting:singularity:6" }
  ]
}
```

`extendedcrafting:compression` (Compressor) nimmt `inputCount` Items pro Herstellung, und `catalyst` sitzt im Katalysatorplatz und ist optional: fehlt er, ist es `extendedcrafting:material 11`, und die Konfiguration `default_catalyst` des Mods wird nicht gelesen. `consumeCatalyst` ist standardmäßig false. `powerCost` ist das gesamte RF und `powerRate` das RF pro Tick; fehlt er, gilt der Konfigurationsstandard. Ein Entfernen über `input` entfernt auch Rezepte, die diesen Gegenstand als Katalysator nutzen.

```json
{
  "bridge": "extendedcrafting:combination",
  "add": [
    { "input": "minecraft:iron_block", "pedestals": ["minecraft:redstone", "minecraft:gold_ingot"], "output": "minecraft:diamond", "cost": 10000, "perTick": 100 }
  ]
}
```

`extendedcrafting:combination` (Crafting Core) nimmt `input` am Kern und `pedestals`, eine Liste von Items oder `#ore`. `cost` ist das gesamte RF und `perTick` das RF pro Tick; fehlt er, gilt der Konfigurationsstandard. `cost` ist eine ganze Zahl von 0 bis 9223372036854775807.

```json
{
  "bridge": "avaritia:compressor",
  "add": [
    { "name": "mypack:iron_compressed", "output": "minecraft:iron_block", "cost": 9, "absolute": true, "ingredients": ["#ingotIron"] }
  ],
  "remove": [
    { "output": "avaritia:singularity" }
  ]
}
```

`avaritia:compressor` (Neutronium-Kompressor) nimmt `cost`, die benötigte Anzahl an Items, optional, Standard 300, und `ingredients`, eine Liste von Items oder `#ore`, von denen eines gebraucht wird. `absolute: true` überspringt Avaritias Ausgleichsfaktor, und `name` ist der Rezeptname.

```json
{
  "bridge": "armorplus:lava_infuser",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:clay_ball 0*2", "xp": 5.0 }
  ],
  "remove": [
    { "output": "armorplus:lava_infused_obsidian" }
  ]
}
```

`armorplus:lava_infuser` nimmt `input` und `output` als Items und ein optionales `xp` (Standard 0). Ein `remove` über `input` oder `output` stoppt außerdem die Maschine und blendet das JEI-Rezept aus.

### Pyrotech

Die Pyrotech-Brücken laden nur, wenn Pyrotech installiert ist; `pyrotech:stages` braucht außerdem Game Stages. Vier davon fügen keine Rezepte hinzu, sie ändern Pyrotechs Einstellungen wie CraftTweaker es tut, und jeder Eintrag nennt mit `target`, was er ändert. Eine Maschinendatei kann verschiedene Ziele mischen. Ein `remove` über `input` erreicht nur `pyrotech:lists` und `pyrotech:fuel_modifier`, über alle ihre Ziele; um die anderen rückgängig zu machen, lösche den Eintrag und lade neu, dann kehrt die Einstellung zu dem zurück, was sie war.

```json
{
  "bridge": "pyrotech:stages",
  "add": [
    { "target": "drying_rack", "stages": { "and": ["chapter_1", { "not": "cursed" }] } },
    { "target": "crate", "stages": "chapter_2" }
  ]
}
```

```json
{
  "bridge": "pyrotech:lists",
  "add": [
    { "target": "campfire_fuel_whitelist", "item": "minecraft:coal_block" }
  ]
}
```

```json
{
  "bridge": "pyrotech:biome_speed",
  "add": [
    { "target": "drying_rack", "biome": "minecraft:desert", "speed": 2.0 }
  ]
}
```

```json
{
  "bridge": "pyrotech:fuel_modifier",
  "add": [
    { "target": "bloomery", "fuel": "minecraft:coal_block", "value": 1.5 }
  ]
}
```

| Knoten         | Was er macht                                    |
| -------------- | ----------------------------------------------- |
| `<stage name>` | Ein Spieler braucht diese Stufe.                |
| `and`          | Jeder Knoten einer nicht leeren Liste.          |
| `or`           | Ein beliebiger Knoten einer nicht leeren Liste. |
| `not`          | Der Knoten darf nicht zutreffen.                |

Die Ziele von `pyrotech:stages`, eine Zeile pro Modul. Ein Ziel heißt nach seinem Pyrotech-Konfigurationsfeld, klein geschrieben, und `drying_rack_crude` erscheint als `crude_drying_rack`.

| Modul           | Ziele                                                                                                                                                                                                                                       |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `storage`       | `durable_rock_bag`, `simple_rock_bag`, `brick_tank`, `stone_tank`, `wood_rack`, `crate`, `durable_crate`, `shelf`, `durable_shelf`, `stash`, `durable_stash`, `faucet_stone`, `faucet_brick`                                                |
| `hunting`       | `carcass`, `butchers_block`                                                                                                                                                                                                                 |
| `ignition`      | `oil_lamp`                                                                                                                                                                                                                                  |
| `tech.basic`    | `worktable`, `worktable_stone`, `soaking_pot`, `pit_kiln`, `crude_drying_rack`, `drying_rack`, `compacting_bin`, `compost_bin`, `chopping_block`, `campfire`, `anvil_ironclad`, `anvil_granite`, `anvil_obsidian`, `barrel`, `tanning_rack` |
| `tech.bloomery` | `bloom`, `bloomery`, `wither_forge`                                                                                                                                                                                                         |
| `tech.machine`  | `brick_crucible`, `brick_kiln`, `brick_oven`, `brick_sawmill`, `stone_crucible`, `stone_kiln`, `stone_oven`, `stone_sawmill`, `mechanical_hopper`, `mechanical_mulcher`, `trip_hammer`, `bellows`, `mechanical_bellows`                     |

Bei den Zielen von `pyrotech:lists` ist `item` ein Item, `#<Ore-Dictionary-Name>` oder mit `|` verbundene Items.

| Ziel                            | Was er macht                                                            |
| ------------------------------- | ----------------------------------------------------------------------- |
| `campfire_smelting_blacklist`   | Items, die das Lagerfeuer nicht schmelzen darf.                         |
| `campfire_smelting_whitelist`   | Items, die das Lagerfeuer schmelzen darf.                               |
| `stone_oven_smelting_blacklist` | Items, die der Steinofen nicht schmelzen darf.                          |
| `stone_oven_smelting_whitelist` | Items, die der Steinofen schmelzen darf.                                |
| `brick_oven_smelting_blacklist` | Items, die der Ziegelofen nicht schmelzen darf.                         |
| `brick_oven_smelting_whitelist` | Items, die der Ziegelofen schmelzen darf.                               |
| `campfire_fuel_whitelist`       | Items, die das Lagerfeuer verbrennen darf.                              |
| `campfire_fuel_blacklist`       | Items, die das Lagerfeuer nicht verbrennen darf; die Blacklist gewinnt. |

`speed` bei `pyrotech:biome_speed` ist eine Zahl, 1.0 ist normal. Ein unbekanntes Biom protokolliert einen Fehler.

`value` bei `pyrotech:fuel_modifier` multipliziert den Brand. Einträge werden der Reihe nach geprüft, und der erste Treffer zählt.

„Alles sperren“ hat keine Brücke.

Die Pyrotech-Maschinenbrücken nennen je eine Maschine und übernehmen das Rezept dieser Maschine. Sie laden nur, wenn Pyrotech installiert ist, und jeder Eintrag nimmt `name`, den Registernamen des Rezepts.

```json
{
  "bridge": "pyrotech:stone_sawmill",
  "add": [
    { "name": "mypack:planks_sawing", "output": "minecraft:stick 0*4", "input": "minecraft:planks", "time": 100, "woodChips": 2, "tiers": true }
  ]
}
```

Mit `tiers` true und ohne `blade` ist der Eintrag das Rezept der Stufe 0 mit Steinklinge, und die Stufen 1 bis 3 (Feuerstein- und Knochenklinge, Eisen- und Diamantklinge) werden als `<name>_tier_1` bis `<name>_tier_3` hinzugefügt, jede mit eigener Zeit und Ausgabe. Das Ziegelsägewerk nimmt dieselben Schlüssel und denselben Klingen-Standard. Ein Steinsägewerk-Rezept mit `inherit` geht auch ins Ziegelsägewerk, und wenn `tiers` true ist, geht nur dessen Rezept der Stufe 0.

| Brücke                                                   | Pflichtschlüssel                                                                 | Optionale Schlüssel, mit Standardwerten                                                                                                         |
| -------------------------------------------------------- | -------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `pyrotech:stone_sawmill`, `pyrotech:brick_sawmill`       | `name`, `output`, `input`, `time`, `woodChips`                                   | `blade` (eine Zutat, standardmäßig `pyrotech:sawmill_blade_stone:*`), `tiers` (true oder false), `inherit` (nur Steinsägewerk, true oder false) |
| `pyrotech:bloomery`, `pyrotech:wither_forge`             | `name`, `output`, `input`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers` | `burnTimeTicks` 21600, `experience` 0, `failureChance` 0.25, `bloomYieldMin` 12, `bloomYieldMax` 15, `langKey` (ein Text)                       |
| `pyrotech:bloomery_anvil`, `pyrotech:wither_forge_anvil` | `name`, `output`, `input`, `tiers`                                               | `hits` 8, `type` `hammer`                                                                                                                       |
| `pyrotech:soaking_pot`                                   | `name`, `output`, `input`, `fluid`, `time`                                       | `campfire` false                                                                                                                                |
| `pyrotech:mechanical_compacting_bin`                     | `name`, `output`, `input`, `amount`                                              | `toolUses` `[4,3,2,1]`                                                                                                                          |

`failureItems` ist eine Liste von Objekten, jeweils mit `itemStack` und `weight`. Der Standard 8 für `hits` am Amboss und der Standard `[4,3,2,1]` für `toolUses` am Verdichtungsbehälter sind Pyrotechs Konfigurationsstandards, fest in die Brücke geschrieben. Eine geänderte Konfiguration wird nicht übernommen, daher den Wert im Eintrag setzen, wenn ein Pack einen anderen braucht.

### Advanced Mortars

Die Brücke `advancedmortars:mortar` lädt nur, wenn Advanced Mortars installiert ist, und nutzt den Adapter `advancedmortars_native`.

```json
{
  "bridge": "advancedmortars:mortar",
  "add": [
    { "types": ["stone", "iron"], "output": "minecraft:blaze_powder 0*2", "duration": 3, "secondaryOutput": "minecraft:gunpowder", "secondaryChance": 0.25, "inputs": ["minecraft:blaze_rod"] }
  ]
}
```

`types` listet die Mörser, die das Rezept bekommen: `wood`, `stone`, `iron`, `diamond`, `gold`, `obsidian` oder `emerald`. `output` ist ein Item und `duration` eine ganze Zahl, 1 oder mehr. `secondaryOutput` ist ein optionales zweites Item und `secondaryChance` seine Chance von 0 bis 1, Standard 1.0. `inputs` sind ein bis acht Items oder `#ore`-Namen. Ein `remove` über `input` oder `output` nimmt das Rezept aus jedem Mörsertyp, der es hat; `output` trifft auch das zweite Ergebnis.

### Advanced Rocketry

Die Advanced-Rocketry-Brücken laden nur, wenn Advanced Rocketry und LibVulpes installiert sind, und nutzen den Adapter `advancedrocketry_native`. Es gibt eine Brücke pro Maschine, genannt im Schlüssel `machine`: `advancedrocketry:arc_furnace`, `centrifuge`, `chemical_reactor`, `crystallizer`, `cutting_machine`, `electrolyser`, `laser_etcher`, `lathe`, `plate_press`, `precision_assembler` und `rolling_machine`.

```json
{
  "bridge": "advancedrocketry:crystallizer",
  "add": [
    { "inputs": ["minecraft:quartz 0*2"], "fluidInputs": ["water 500"], "outputs": ["minecraft:quartz_block", { "item": "minecraft:diamond", "chance": 0.1 }], "time": 100, "power": 40 }
  ]
}
```

`time` ist 1 oder mehr und `power` 1 oder mehr, in den eigenen Einheiten der Mod. `inputs` ist eine Liste von Items oder `#ore`-Namen, `fluidInputs` eine Liste von Flüssigkeiten mit optionaler Menge in Millieimern (1000, wenn weggelassen). `outputs` ist eine Liste, deren Einträge ein Item oder ein Objekt mit `item` und `chance` (0 bis 1, Standard 1) sind, und `fluidOutputs` eine Liste von Flüssigkeiten. Ein Eintrag braucht mindestens eine Eingabe beider Arten zusammen und mindestens eine Ausgabe beider Arten zusammen. `outputSize` ist optional, 0 oder mehr, und begrenzt die Anzahl der Ausgaben; 0 oder weggelassen setzt keine Grenze. Ein `remove` über `input` oder `output` funktioniert; `{ "all": true }` nicht, da diese Brücken einen Adapter nutzen. Jede Maschine prüft ihre eigene Anzahl an Ein- und Ausgaben, wie GroovyScript es tut: der Lichtbogenofen erlaubt 11 Luken und die Präzisionsmontage 6, und die Plattenpresse nimmt nur Blöcke als Eingaben.

### Aether

Die Aether-Brücken laden nur, wenn der Aether (Legacy) installiert ist. Sie fügen den eigenen Registern des Aether etwas hinzu, daher nimmt ein `remove` einen Eintrag aus dem Register, und ein Neuladen bringt ihn zurück.

```json
{
  "bridge": "aether:enchanter",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_block", "time": 1000 }
  ]
}
```

| Brücke                  | Schlüssel                                   |
| ----------------------- | ------------------------------------------- |
| `aether:enchanter`      | `input`, `output`, `time` (eine ganze Zahl) |
| `aether:enchanter_fuel` | `fuel`, `time`                              |
| `aether:freezer`        | `input`, `output`, `time`                   |
| `aether:freezer_fuel`   | `fuel`, `time`                              |
| `aether:accessory`      | `item`, `type`                              |

`type` bei `aether:accessory` ist der Name eines Accessoire-Typs des Aether, in beliebiger Schreibweise. Die beiden Treibstoff-Brücken und die Accessoire-Brücke haben keine Ausgabe, daher nennt ein `remove` `input` (den Treibstoff oder das Item).

### Alchemistry

Die Alchemistry-Brücken laden nur, wenn Alchemistry installiert ist. Fünf sind einfache Brücken, und `alchemistry:electrolyzer` nutzt den Adapter `alchemistry_native`.

```json
{
  "bridge": "alchemistry:combiner",
  "add": [
    { "output": "minecraft:diamond", "inputs": ["minecraft:coal 0*4", "minecraft:coal_block"] }
  ]
}
```

| Brücke                     | Schlüssel                                                      |
| -------------------------- | -------------------------------------------------------------- |
| `alchemistry:atomizer`     | `reversible?`, `input` (eine Flüssigkeit), `output`            |
| `alchemistry:combiner`     | `output`, `inputs`, `gamestage?`                               |
| `alchemistry:dissolver`    | `input`, `reversible?`, `outputs`                              |
| `alchemistry:evaporator`   | `input` (eine Flüssigkeit), `output`                           |
| `alchemistry:liquifier`    | `input`, `output` (eine Flüssigkeit)                           |
| `alchemistry:electrolyzer` | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?` |

`reversible` ist standardmäßig false. Bei einem Dissolver ist `outputs` ein Objekt, geschrieben wie in der Tabelle der Arten oben: `groups`, eine Liste von Objekten mit `items` (eine Liste von Items) und `probability` (Standard 1.0), dazu `relativeProbability` (Standard false) und `rolls` (Standard 1). Ein Dissolver wird nur über `input` entfernt.

```json
{
  "bridge": "alchemistry:electrolyzer",
  "add": [
    { "input": "water 1000", "electrolyte": "minecraft:redstone", "consumption": 10, "outputs": ["minecraft:redstone", "minecraft:glowstone_dust"], "chances": [50] }
  ]
}
```

Beim Elektrolyseur ist `input` eine Flüssigkeit mit optionaler Menge (1000, wenn weggelassen) und `electrolyte` ein optionales Item oder ein `#ore`-Name. `consumption` ist eine ganze Zahl von 0 bis 100, Standard 0. `outputs` sind ein bis vier Items, und `chances` bis zu zwei ganze Zahlen von 0 bis 100, der Reihe nach für die dritte und die vierte Ausgabe; eine weggelassene Chance ist 50.

### Arcane Archives

`arcanearchives:gem_cutting_table` lädt nur, wenn Arcane Archives installiert ist, und nutzt den Adapter `arcanearchives_native`.

```json
{
  "bridge": "arcanearchives:gem_cutting_table",
  "add": [
    {
      "recipe": {
        "name": "mypack:cut_diamond",
        "result": "minecraft:diamond 0*2",
        "ingredients": [ { "stack": "minecraft:diamond_ore" } ]
      }
    }
  ]
}
```

Der Eintrag hat einen Schlüssel, `recipe`, ein Objekt mit `name` (ein Text), `result` (ein Item) und `ingredients`, einer Liste von Objekten, die je ein `stack`: ein Item oder ein Name `#ore` mit optionalem `* amount`, etwa `"#gemDiamond * 2"` enthalten. Das `refresh` der Brücke entfernt ein Rezept über seinen `name`, bevor RDPL die Liste beim Neuladen wieder einsetzt. Ein `name` ohne Doppelpunkt bekommt den Namensraum `arcanearchives`, ein Name mit Namensraum behält seinen eigenen; ein doppelter Name wird abgelehnt. Ein `remove` geht über `input`, das auf die Stapel der Zutaten trifft, oder über `output`.

### Arcane World

Die Ritual-Brücken von Arcane World laden nur, wenn Arcane World installiert ist. Jede fügt dem Ritual-Register einen Ritualtyp hinzu, daher braucht jeder Eintrag `name` (den Registernamen, `mod:name`), `key` (den Übersetzungsschlüssel) und `ingredients` (eine Liste von Items oder `#ore`-Namen) sowie die Schlüssel aus der Tabelle.

```json
{
  "bridge": "arcaneworld:ritual_time",
  "add": [
    { "name": "mypack:ritual_midnight", "key": "mypack.ritual.midnight", "time": 18000, "ingredients": ["minecraft:clock", "minecraft:ender_pearl"] }
  ]
}
```

| Brücke                             | Zusätzliche Schlüssel                                         |
| ---------------------------------- | ------------------------------------------------------------- |
| `arcaneworld:ritual_arena`         | `entity`, eine Entity-ID                                      |
| `arcaneworld:ritual_command`       | `commands`, eine Liste von Texten                             |
| `arcaneworld:ritual_create_item`   | `result`, ein Item                                            |
| `arcaneworld:ritual_dragon_breath` | keine                                                         |
| `arcaneworld:ritual_dungeon`       | keine                                                         |
| `arcaneworld:ritual_summon`        | `entity`, eine Entity-ID                                      |
| `arcaneworld:ritual_time`          | `time`, eine ganze Zahl                                       |
| `arcaneworld:ritual_weather`       | `weather`, der Name eines Wetters, in beliebiger Schreibweise |

Ein `remove` geht über `input`, das auf die Zutaten des Rituals trifft, und `arcaneworld:ritual_create_item` nimmt zusätzlich `output`. `arcaneworld:ritual_command` kann nur hinzufügen. Ein hinzugefügtes Ritual wird beim Neuladen wieder entfernt.

### Atum

Die Atum-Brücken laden nur, wenn Atum installiert ist. Jede fügt Atums eigenen Rezeptlisten etwas hinzu, daher braucht jeder Eintrag einen `name`, den Registernamen des Rezepts.

```json
{
  "bridge": "atum:quern",
  "add": [
    { "name": "mypack:flint_dust", "input": "minecraft:flint", "output": "minecraft:gunpowder", "rotations": 3 }
  ]
}
```

| Brücke                    | Schlüssel                                                             |
| ------------------------- | --------------------------------------------------------------------- |
| `atum:kiln`               | `name`, `input`, `output`, `experience?` (eine Zahl, standardmäßig 0) |
| `atum:kiln_ore`           | `name`, `input` (ein Ore-Name), `output`, `experience?`               |
| `atum:quern`              | `name`, `input`, `output`, `rotations` (eine ganze Zahl)              |
| `atum:quern_ore`          | `name`, `input` (ein Ore-Name), `output`, `rotations`                 |
| `atum:spinning_wheel`     | `name`, `input`, `output`, `rotations`                                |
| `atum:spinning_wheel_ore` | `name`, `input` (ein Ore-Name), `output`, `rotations`                 |

Die `_ore`-Brücken nehmen als `input`-Text einen Ore-Dictionary-Namen, etwa `ingotIron`, und teilen sich die Liste mit ihrer einfachen Brücke; beide Arten werden über `input` und `output` gelesen und entfernt.

### The Aurorian

Die Aurorian-Brücken laden nur, wenn The Aurorian installiert ist.

```json
{
  "bridge": "theaurorian:moonlight_forge",
  "add": [
    { "input1": "minecraft:iron_ingot", "input2": "minecraft:coal", "output": "minecraft:diamond" }
  ]
}
```

| Brücke                        | Schlüssel                    |
| ----------------------------- | ---------------------------- |
| `theaurorian:moonlight_forge` | `input1`, `input2`, `output` |
| `theaurorian:scrapper`        | `input`, `output`            |

Jeder der Schlüssel `input1`, `input2` und `input` ist ein Item oder ein `#`-Ore-Name und muss mindestens ein Item treffen. `output` ist ein Item. Alle Schlüssel sind Pflicht, auf keiner der beiden Brücken ist einer optional.

`theaurorian:moonlight_forge` fügt für jedes Paar von Stapeln, die `input1` und `input2` treffen, ein Rezept hinzu. `theaurorian:scrapper` fügt für jeden Stapel, den `input` trifft, ein Rezept hinzu.

### Better With Addons

Die Better-With-Addons-Brücken laden nur, wenn Better With Addons installiert ist. Zwei davon brauchen zusätzlich ein Better-With-Mods-Modul: `betterwithaddons:packing` und `betterwithaddons:spindle` brauchen das Modul CondensedOutputs von Better With Mods, und eine Brücke, deren Klasse fehlt, wird protokolliert und übersprungen.

```json
{
  "bridge": "betterwithaddons:sand_net",
  "add": [
    { "outputs": ["minecraft:gold_nugget", "minecraft:flint"], "input": "minecraft:gravel", "sand": 2 }
  ]
}
```

| Brücke                                 | Schlüssel                                |
| -------------------------------------- | ---------------------------------------- |
| `betterwithaddons:drying_box`          | `input`, `output`                        |
| `betterwithaddons:soaking_box`         | `input`, `output`                        |
| `betterwithaddons:tatara`              | `input`, `output`                        |
| `betterwithaddons:fire_net`            | `outputs`, `input`, `sand?`              |
| `betterwithaddons:sand_net`            | `outputs`, `input`, `sand?`              |
| `betterwithaddons:water_net`           | `outputs`, `input`, `sand?`              |
| `betterwithaddons:infuser`             | `recipe`, `spirits`                      |
| `betterwithaddons:transmutation`       | `input`, `spirits`, `output`             |
| `betterwithaddons:packing`             | `output`, `jeiOutput?`, `input`          |
| `betterwithaddons:spindle`             | `outputs`, `input`, `consumesSpindle`    |
| `betterwithaddons:lure_tree`           | `stack`, `amount`                        |
| `betterwithaddons:lure_tree_blacklist` | `entity` (ein Entity-Registername)       |
| `betterwithaddons:rotting`             | `match`, `time?`, `baseName?`, `rotted?` |

`input` ist ein Item, ein `#ore`-Name oder mit `|` verbundene Items. `outputs` ist eine Liste von Items. `spirits`, `sand`, `amount` und `time` sind ganze Zahlen, und `consumesSpindle` ist true oder false. `recipe` beim Infuser ist ein Crafting-Rezept im gemeinsamen Format der Art `crafting`. `output` bei `betterwithaddons:packing` ist ein Blockzustand, ein Blockname mit optionalen Eigenschaften wie in `minecraft:stone[variant=granite]`, und `jeiOutput` ist ein Item, das in JEI angezeigt wird. `betterwithaddons:lure_tree` hat keine Ausgabe, daher nennt ein `remove` das Futter als `input`. `betterwithaddons:rotting` nimmt `match` als das Item, das verrottet, `baseName` als Namen für die Verrottungsstufe und `rotted` als das Item, zu dem es wird. Ohne Angabe ist `time` der Konfigurationsstandard von 72000, den eine geänderte Konfiguration nicht übernimmt, `baseName` ist `food` und `rotted` ist `betterwithaddons:rotten_food`. `betterwithaddons:lure_tree_blacklist` fügt eine Entity zur Blacklist des Köderbaums hinzu, und ein `remove` nennt die Entity als `input` mit ihrem Klassennamen.

### Better With Mods

Die Better-With-Mods-Brücken laden nur, wenn Better With Mods installiert ist.

```json
{
  "bridge": "betterwithmods:cauldron",
  "add": [
    { "input": ["#ingotIron*2", "minecraft:gunpowder"], "output": ["mypack:red_mash"], "heat": 2, "priority": 2 }
  ]
}
```

| Brücke                          | Schlüssel                                                                                                                                        |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `betterwithmods:cauldron`       | `input` (Liste gezählter Zutaten), `output` (Liste von Stapeln), `heat?` (ganze Zahl), `ignoreHeat?` (true oder false), `priority?` (ganze Zahl) |
| `betterwithmods:crucible`       | `input` (Liste gezählter Zutaten), `output` (Liste von Stapeln), `heat?` (ganze Zahl), `ignoreHeat?` (true oder false), `priority?` (ganze Zahl) |
| `betterwithmods:heat`           | `input` (Blockzutat), `heat` (ganze Zahl)                                                                                                        |
| `betterwithmods:hopper`         | `name` (Text), `input` (gezählte Zutat), `output?` (Liste von Stapeln), `inWorldItemOutput?` (Liste von Stapeln)                                 |
| `betterwithmods:hopper_filters` | `name` (Text), `filter` (Zutat), `filtered?` (Liste von Zutaten)                                                                                 |
| `betterwithmods:kiln`           | `input` (Blockzutat), `output` (Liste von Stapeln), `heat?` (ganze Zahl), `ignoreHeat?` (true oder false)                                        |
| `betterwithmods:mill`           | `input` (Liste gezählter Zutaten), `output` (Liste von Stapeln), `sound?` (Text), `ticks?` (ganze Zahl), `priority?` (ganze Zahl)                |
| `betterwithmods:saw`            | `input` (Blockzutat), `output` (Liste von Stapeln)                                                                                               |
| `betterwithmods:turntable`      | `input` (Blockzutat), `output?` (Liste von Stapeln), `outputBlock?` (Blockzustand), `rotations?` (ganze Zahl)                                    |

Eine Blockzutat ist ein Objekt mit einem Schlüssel `ingredient`, `{ "ingredient": "#ore" }` oder `{ "ingredient": "mod:item meta" }`. Ofen, Säge, Drehteller und Hitze nehmen sie. Ein Ore-Name in einer Blockzutat wird beim Bau der Brücke in seine Stapel gelesen.

Eine gezählte Zutat ist `#ore*N` oder `mod:item meta*N`. Die Anzahl nach `*` ist 1, wenn sie fehlt. Kessel, Tiegel, Mühle und Trichter nehmen sie.

`heat` ist standardmäßig 1, `ignoreHeat` false und `priority` 1 bei Kessel und Tiegel. `heat` und `ignoreHeat` des Ofens haben dieselben Standards. Bei der Mühle sind `ticks` und `priority` standardmäßig 1, und `sound` wird nur angewendet, wenn es angegeben ist. `outputBlock` der Drehteller ist standardmäßig `minecraft:air` und `rotations` 1. `output` des Drehtellers sowie `output` und `inWorldItemOutput` des Trichters sind standardmäßig eine leere Liste, ebenso die Liste `filtered` eines Trichterfilters. `name` eines Trichterfilters hat keinen Standard und bleibt Pflicht.

Ein `remove`-Eintrag nimmt `input`, `output` oder `all`, wie bei den anderen Brücken. Hitze und Trichterfilter nehmen nur `input` und `all`. Beim Trichter trifft `input` die Eingaben und `output` die Einfüge- und In-Welt-Ausgaben. Beim Trichterfilter trifft `input` den Namen, den Filter oder die gefilterten Items. Ein Entfernen bei Ofen, Säge oder Drehteller leert außerdem den Rezept-Cache dieser Maschine.

Der Better-With-Mods-Amboss (`betterwithmods:anvil`) ist unter Crafting-Tische beschrieben.

### The Betweenlands

Die Betweenlands-Brücken laden nur, wenn The Betweenlands installiert ist. Ihre IDs nutzen die Mod-ID `thebetweenlands`.

```json
{
  "bridge": "thebetweenlands:purifier",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore" }
  ]
}
```

| Brücke                                  | Schlüssel                                                                                          |
| --------------------------------------- | -------------------------------------------------------------------------------------------------- |
| `thebetweenlands:animator`              | `input`, `fuel`, `life`, `result?`, `lootTable?`, `entity?`, `render?`                             |
| `thebetweenlands:compost`               | `amount`, `time`, `input`                                                                          |
| `thebetweenlands:crab_pot_bubbler`      | `output`, `input`                                                                                  |
| `thebetweenlands:crab_pot_silt`         | `output`, `input`                                                                                  |
| `thebetweenlands:druid_altar`           | `input1`, `input2`, `input3`, `input4`, `output`                                                   |
| `thebetweenlands:pestle_mortar`         | `output`, `input`                                                                                  |
| `thebetweenlands:purifier`              | `output`, `input`                                                                                  |
| `thebetweenlands:smoking_rack`          | `output`, `time?`, `input`                                                                         |
| `thebetweenlands:steeping_pot`          | `output`, `fluid`, `input`, eine Liste von Items                                                   |
| `thebetweenlands:steeping_pot_fluid`    | `fluidOutput`, `fluid`, `input` (eine Liste von Items), `meta?` (eine ganze Zahl, standardmäßig 0) |
| `thebetweenlands:steeping_pot_accepted` | `stack` (ein Item, das der Topf annimmt)                                                           |

Alle Items werden als `stack` geschrieben; `fluid` ist eine Flüssigkeit mit optionaler Menge. `amount`, `fuel`, `life` und `time` sind ganze Zahlen. Die `time` des Räucherregals ist optional, standardmäßig 1, und der Animator nimmt eines von `result`, `lootTable` oder `entity`. Der Animator wird über `input` oder `result` entfernt, oder über `output` als `#<lootTable-ID>` für seine Beutetabelle oder als `#<Entity-Registry-ID>`, etwa `#minecraft:zombie`, für seine Entity. Die Kompost-Brücke wird nur über `input` entfernt, die anderen über `input` oder `output`.

Die Brücke `thebetweenlands:steeping_pot` lässt beim Neuladen die angenommenen Items durchsickern. `thebetweenlands:steeping_pot_accepted` und `thebetweenlands:steeping_pot_fluid` ersetzen diesen Teil: die erste fügt die angenommenen Items hinzu, einen `stack` je Eintrag, und die zweite das Flüssigkeitsrezept. Ein `remove`-Eintrag von `steeping_pot_accepted` trifft über `stack`, und `all` auf Dateiebene leert jedes angenommene Item.

### Quarry Plus

`quarryplus:workbench` lädt nur, wenn Quarry Plus installiert ist, und nutzt den Adapter `quarryplus_native`.

```json
{
  "bridge": "quarryplus:workbench",
  "add": [
    { "name": "mypack:iron_block_craft", "output": "minecraft:iron_block", "energy": 4000, "inputs": ["minecraft:iron_ingot 0*9"] }
  ]
}
```

`name` ist der Rezeptname; ohne `:` landet er im Namensraum `rdpl`. `output` ist ein Item und `energy` eine Zahl über 0. `inputs` ist eine Liste von einem oder mehr Items oder `#ore`-Namen, je ein Slot. Ein Item trägt seine Anzahl als `minecraft:iron_ingot 0*9`, ein Ore-Name als `#ingotIron*9`; eine weggelassene Anzahl ist 1. Ein `remove` über `input` oder `output` funktioniert.

### Astral Sorcery

Die Brücken von Astral Sorcery laden nur, wenn Astral Sorcery installiert ist. Die meisten sind einfache Brücken, die ihre Schlüssel in der Brückendatei nennen. Der Altar, die Konstellationen, der Effekt der Konstellationskarte, der Perk-Baum, die vier Erzchance-Brücken und die Forschungsbrücke laufen über den Adapter `astralsorcery_native`, daher nennen ihre Brückendateien eine `machine` anstelle von `class`, `add` und `list`. Dies sind die bekannten Grenzen:

- Jede Astral-Änderung muss auch auf dem Client im Pack sein: Journal, JEI und Rezept-IDs kommen aus der eigenen Registry des Clients, und kein Paket synchronisiert sie.
- Änderungen an Infusionen vergeben die gespeicherten Rezept-IDs platzierter Infusionsaltäre neu.
- Die Infusion kann nicht auf mehrfachen Verbrauch gesetzt werden.
- Der Schlüssel `constellation` der Lichttransmutation, auch bei der Block-Brücke, akzeptiert nur Hauptkonstellationen.
- Altar-Einträge können keine Herstellungszeit setzen, und Altar-Änderungen werden nicht an JEI weitergegeben.
- Änderungen an Forschungen funktionieren nur auf einem Client; ein dedizierter Server protokolliert eine Zeile und überspringt sie.
- `/rdpl reload` auf einem dedizierten Server erreicht die Clients nicht. Nach einer Änderung an Konstellationen oder am Perk-Baum den Server und die Clients neu starten.

```json
{
  "bridge": "astralsorcery:infusion",
  "remove": [
    { "output": "minecraft:emerald" }
  ],
  "add": [
    { "output": "mypack:star_crystal", "input": "minecraft:quartz", "consumptionChance": 0.5 }
  ]
}
```

| Brücke                                      | Maschine                                          | Eintragsschlüssel                                                                                                                                                                                                                                                                                 |
| ------------------------------------------- | ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `astralsorcery:altar`                       | Sternenlichtaltar (Adapter)                       | `tier`, eine von `discovery`, `attunement`, `constellation` oder `trait`; `id`; `output`; `rows`; `key`; `outer`, optional; `starlight`, optional, standardmäßig 1 und auf das Maximum der Stufe begrenzt; `constellation`, optional; `attunement_slots`, `constellation_slots` und `trait_slots` |
| `astralsorcery:chalice_interaction`         | Kelch-Flüssigkeitsinteraktion                     | `probability`, optional, eine ganze Zahl, standardmäßig 1; `fluid1` und `fluid2`, Flüssigkeitsnamen; `action`, ein Objekt mit `chance1` und `chance2`, beide optional, standardmäßig 1.0, und `result`                                                                                            |
| `astralsorcery:fountain`                    | Brunnen                                           | `fluid`, ein Flüssigkeitsname; `rarity`, eine ganze Zahl; `guaranteedAmount`, eine ganze Zahl; `additionalRandomAmount`, eine ganze Zahl                                                                                                                                                          |
| `astralsorcery:grindstone`                  | Schleifstein                                      | `recipe`, ein Objekt mit `input`, ein Item, oder `inputOre`, ein Objekt mit `ore`, einem Ore-Dictionary-Namen; `output`, ein Item; `chance`, eine ganze Zahl; `doubleChance`, eine Zahl                                                                                                           |
| `astralsorcery:infusion`                    | Sternenlicht-Infusion                             | `output`, ein Item; `input`, ein Item; `consumptionChance`, optional, eine Zahl, standardmäßig 0.05; `chalices`, optional, `true` oder `false`, standardmäßig `true`                                                                                                                              |
| `astralsorcery:infusion_low`                | Infusion mit geringem Verbrauch                   | `output`, ein Item; `input`, ein Item; `consumptionChance`, optional, eine Zahl, standardmäßig 0.05; `chalices`, optional, `true` oder `false`, standardmäßig `true`                                                                                                                              |
| `astralsorcery:light_transmutation`         | Lichttransmutation                                | `transmutation`, ein Objekt mit `input`, ein Blockzustand; `output`, ein Blockzustand; `cost`, eine Zahl; `constellation`, optional, der Name einer Hauptkonstellation                                                                                                                            |
| `astralsorcery:light_transmutation_block`   | Lichttransmutation, Block-Eingabe                 | `input`, ein Block; `output`, ein Blockzustand; `inputDisplay`, ein Stapel; `outputDisplay?`, ein Stapel, standardmäßig `empty`; `cost`, eine Zahl; `constellation?`, der Name einer Hauptkonstellation                                                                                           |
| `astralsorcery:lightwell`                   | Lichtbrunnen                                      | `catalyst`, ein Item; `fluid`, ein Flüssigkeitsname; `productionMultiplier` und `shatterMultiplier`, Zahlen; `color`, ein Objekt mit `rgb`                                                                                                                                                        |
| `astralsorcery:lightwell_nocolor`           | Lichtbrunnen ohne Farbe                           | Die Schlüssel von `astralsorcery:lightwell`, ohne `color`                                                                                                                                                                                                                                         |
| `astralsorcery:constellation_map_effect`    | Effekt der Konstellationskarte (Adapter)          | `constellation`; `enchantments`, eine Liste aus `enchantment`, `min`, `max` und optional `ignoreCompatibility`; `potions`, eine Liste aus `potion`, `min` und `max`                                                                                                                               |
| `astralsorcery:aevitas_ore_perk`            | Aevitas-Erz-Perk (Adapter)                        | `ore`; `weight`, eine ganze Zahl                                                                                                                                                                                                                                                                  |
| `astralsorcery:mineralis_ritual`            | Mineralis-Ritual (Adapter)                        | `ore`; `weight`, eine ganze Zahl                                                                                                                                                                                                                                                                  |
| `astralsorcery:treasure_shrine`             | Schatzschrein (Adapter)                           | `ore`; `weight`, eine ganze Zahl                                                                                                                                                                                                                                                                  |
| `astralsorcery:perk_void_trash_replacement` | Void-Müll-Ersatz-Perk (Adapter)                   | `ore`; `weight`, eine ganze Zahl                                                                                                                                                                                                                                                                  |
| `astralsorcery:research`                    | Forschungsknoten (Adapter)                        | siehe Astral Sorcery Forschungen                                                                                                                                                                                                                                                                  |
| `astralsorcery:constellation`               | Konstellationen und Signaturgegenstände (Adapter) | siehe Astral Sorcery Konstellationen                                                                                                                                                                                                                                                              |
| `astralsorcery:perk_tree`                   | Perk-Baum (Adapter)                               | siehe Astral Sorcery Perk-Baum                                                                                                                                                                                                                                                                    |
| `astralsorcery:stage_level_cap`             | Perk-Stufenlimit pro Game Stage                   | `stage`, ein Game-Stage-Name; `levelCap`, eine ganze Zahl von 1 bis 100                                                                                                                                                                                                                           |
| `astralsorcery:stage_constellation`         | Konstellationsentdeckung pro Game Stage           | `stage`, ein Game-Stage-Name; `constellation`, der volle Konstellationsname, etwa `astralsorcery.constellation.discidia`                                                                                                                                                                          |

`astralsorcery:light_transmutation_block` ist die Lichttransmutation für eine Block-Eingabe. `inputDisplay` ist Pflicht, da die Mod bei einer Block-Eingabe mit leerer Anzeige fehlschlägt. `astralsorcery:lightwell_nocolor` nimmt die Schlüssel des Lichtbrunnens ohne `color` und registriert keine Farbe, wie GroovyScript es tut. Wie bei `astralsorcery:light_transmutation` akzeptiert `constellation` nur Hauptkonstellationen.

Der Schleifstein nimmt in seinem `recipe` entweder `input` oder `inputOre`; bei `inputOre` wird jedes Item dieses Ore-Dictionary-Eintrags gemahlen. `astralsorcery:stage_level_cap` und `astralsorcery:stage_constellation` brauchen Astral Sorcery, CraftTweaker und Game Stages zusammen, da die Mod sie nur dann liest. Ein Stufenlimit begrenzt die Perk-Stufe eines Spielers, solange er die Stage hält. Eine Konstellation mit mindestens einer aufgeführten Stage kann nur von einem Spieler entdeckt werden, der eine ihrer Stages hält; eine ohne Stage bleibt für alle offen.

### Astral Sorcery Konstellationen

`astralsorcery:constellation` fügt ganze Konstellationen und ihre Signaturgegenstände hinzu und entfernt sie, also die Gegenstände, die in das Konstellationspapier und den Umhang eingehen.

```json
{
  "bridge": "astralsorcery:constellation",
  "remove": [
    { "input": "astralsorcery.constellation.bootes" },
    { "input": "astralsorcery.constellation.discidia.signature" }
  ],
  "add": [
    {
      "type": "major",
      "name": "square",
      "color": "0xE01903",
      "connections": [[12, 2, 2, 2], [12, 12, 12, 2], [2, 12, 12, 12], [2, 2, 2, 12]],
      "signature": ["minecraft:diamond", "#gemEmerald"]
    },
    {
      "type": "minor",
      "name": "slow",
      "connections": [[10, 5, 5, 5], [5, 10, 5, 5]],
      "phases": ["FULL", "NEW"]
    },
    { "constellation": "astralsorcery.constellation.discidia", "signature": ["minecraft:gold_ingot"] }
  ]
}
```

Ein Eintrag mit `type` erstellt eine Konstellation. Ein Eintrag mit `constellation` gibt einer vorhandenen Konstellation Signaturgegenstände.

| Schlüssel       | Wert                                                                                                                                               |
| --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | `major`, `weak` oder `minor`                                                                                                                       |
| `name`          | Kleinbuchstaben, Ziffern und Unterstriche. Der volle Name wird zu `astralsorcery.constellation.<name>`                                             |
| `connections`   | Die Linien, jeweils `[x1, y1, x2, y2]` mit ganzen Zahlen von 0 bis 29. Jedes Ende ist ein Stern, und eine Linie verbindet zwei verschiedene Sterne |
| `stars`         | Optional. Weitere Sterne, jeweils `[x, y]` von 0 bis 29                                                                                            |
| `color`         | Optional. Eine ganze Zahl oder Text wie `0xE01903` oder `#E01903`                                                                                  |
| `phases`        | Nur bei `minor`, dort erforderlich. Eine Liste aus `FULL`, `WANING3_4`, `WANING1_2`, `WANING1_4`, `NEW`, `WAXING1_4`, `WAXING1_2` und `WAXING3_4`  |
| `signature`     | Eine Liste aus Gegenständen: `modid:item`, `modid:item:meta`, `#oreName` oder `~fluid`. Bei einer neuen Konstellation optional                     |
| `constellation` | Der volle Name der Konstellation, die die Signaturgegenstände erhält                                                                               |

Bei `remove` ist der `input` ein voller Konstellationsname, ein voller Name mit angehängtem `.signature`, der alle Signaturgegenstände dieser Konstellation entfernt, oder ein Gegenstand, der die Signaturgegenstände entfernt, die ihn annehmen.

Eine neue Konstellation braucht diese Lang-Schlüssel: `astralsorcery.constellation.<name>` für ihren Namen und `astralsorcery.constellation.<name>.info` für ihre Themenzeile. Das Journal zeigt außerdem `.effect`, `.enchantments`, `.capeeffect`, `.ritual` und `.trait` nach demselben Namen, wenn sie vorhanden sind.

Dies sind die Grenzen:

- Eine neue `weak`- oder `major`-Konstellation kann entdeckt und auf sie abgestimmt werden, hat aber kein Ritual, keinen Umhangeffekt und keinen Wurzel-Perk. Ein Ritualsockel mit seinem Kristall tut nichts.
- Das Hinzufügen oder Entfernen einer Konstellation ändert, in welchen Nächten jede Konstellation erscheint, auch in bestehenden Welten.
- Das Entfernen einer Konstellation hebt die Abstimmung der Spieler darauf endgültig auf. Ihre Sammlerkristalle verschwinden ohne Drop, und Konstellationspapiere davon werden zu einer anderen Konstellation. Was Spieler entdeckt haben, bleibt erhalten und kehrt zurück, wenn die Konstellation wieder hinzugefügt wird.
- Einen entfernten Namen nie mit der anderen Art wieder hinzufügen, also `minor` statt `weak` oder `major` oder umgekehrt: Kristalle davon lassen das Spiel abstürzen.
- Nie alle `weak`- und `major`-Konstellationen entfernen: die Kristallverstärkung braucht mindestens eine.
- Eine Änderung der Signaturgegenstände schreibt die Rezepte für Konstellationspapier und Umhang sowie das Journal neu. Andere Altar-Rezepte behalten ihre Gegenstände.
- Nach einem Neuladen hat eine Welt mit ausgeschaltetem `doDaylightCycle` keine Konstellation am Himmel, bis die Regel wieder eingeschaltet ist.

### Astral Sorcery Perk-Baum

`astralsorcery:perk_tree` entfernt Perks, und seine Einträge in `add` führen jeweils eine Operation aus, die über `op` bestimmt wird.

```json
{
  "bridge": "astralsorcery:perk_tree",
  "remove": [
    { "input": "astralsorcery.mec_inc_ms_2" }
  ],
  "add": [
    { "op": "disable", "perk": "astralsorcery:key_reach" },
    { "op": "modify", "perk": "astralsorcery:med_inc_ms", "multiplier": 2.0 },
    { "op": "move", "perk": "astralsorcery:magnet_ats_reach", "x": 30, "y": 30 },
    { "op": "connect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:magnet_ats_reach" },
    { "op": "disconnect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:not_vic_dodge_ms" },
    {
      "op": "add",
      "perk": "mypack:swift",
      "x": 40,
      "y": 12,
      "connect": ["astralsorcery:med_inc_ms"],
      "modifiers": [{ "type": "astralsorcery.movespeed", "mode": "added_multiply", "value": 0.1 }]
    },
    { "op": "levels", "cap": 5, "xp": [200, 250, 300, 350, 400] }
  ]
}
```

| `op`                        | Schlüssel                                                                                                                                                                                                                                                                                   |
| --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disable`                   | `perk`. Der Perk bleibt im Baum, und seine Attributboni hören auf                                                                                                                                                                                                                           |
| `modify`                    | `perk`; `multiplier`, von 0.001 bis 1000, multipliziert, was der Perk gibt                                                                                                                                                                                                                  |
| `move`                      | `perk`; `x` und `y`, ganze Zahlen von -1000 bis 1000, ein Punkt, den kein anderer Perk belegt                                                                                                                                                                                               |
| `connect` oder `disconnect` | `perk` und `to`, die beiden Perks                                                                                                                                                                                                                                                           |
| `add`                       | `perk`, die neue ID mit eigenem Namensraum; `x` und `y`; `connect`, eine Liste aus mindestens einem Perk; `modifiers`, eine Liste aus `type`, einem Attribut wie `astralsorcery.movespeed`; `mode`, einer von `addition`, `added_multiply` oder `stacking_multiply`; und `value`, eine Zahl |
| `levels`                    | `cap`, die höchste Perk-Stufe, von 1 bis 100; `xp`, die Erfahrung, die jede Stufe kostet, eine ganze Zahl pro Stufe. Beides kann weggelassen werden                                                                                                                                         |

Bei `remove` wird die Perk-ID mit einem Punkt statt des Doppelpunkts geschrieben, `astralsorcery.mec_inc_ms_2`, da Text mit Doppelpunkt als Gegenstand gelesen wird. Ein `output` von `base`, `root`, `major`, `key`, `epiphany` oder `focus` entfernt jeden Perk dieser Art.

Ein neuer Perk braucht die Lang-Schlüssel `perk.<namespace>.<path>.name` und `perk.<namespace>.<path>.desc`.

Dies sind die Grenzen:

- `disable` stoppt nicht den Sondereffekt eines Schlüssel-Perks oder eines Wurzel-Perks. Den Perk zu entfernen stoppt auch diesen.
- Ein entferntes Perk fällt beim nächsten Start von Server oder Welt aus dem Fortschritt eines Spielers, und sein Punkt kommt zurück. Er wird nicht zurückgegeben, wenn der Perk wieder erscheint. Die freien Punkte eines entfernten Epiphanie-Perks bleiben erhalten.
- Spieler, die auf eine Konstellation abgestimmt sind, deren Wurzel-Perk entfernt wurde, haben keinen Startpunkt im Baum.
- Eine niedrigere Stufenobergrenze nimmt keine Perks weg, aber ein Spieler darüber kann keine Punkte ausgeben, bis seine Punkte wieder über null liegen.
- Nach einem Neuladen müssen Spieler in der Welt neu beitreten, um die Änderung zu sehen. Im Einzelspieler vor dem Freischalten eines weiteren Perks neu beitreten. Ein Spieler, der bereits einen mit `add` erstellten Perk hat, behält dessen alte Werte, bis Server oder Welt neu starten.

### Astral Sorcery Forschungen

`astralsorcery:research` entfernt, fügt hinzu, verschiebt und verknüpft die Knoten des Journals. Bei `remove` ist der `input` der Name eines Knotens.

```json
{
  "bridge": "astralsorcery:research",
  "remove": [
    { "input": "CPAPER" }
  ],
  "add": [
    {
      "name": "MY_NODE",
      "tab": "discovery",
      "x": 3,
      "z": 4,
      "icon": "minecraft:pumpkin",
      "pages": [
        { "type": "text", "key": "mypack.journal.my_node.1" },
        { "type": "empty" },
        { "type": "discovery", "output": "astralsorcery:blockaltar 1" }
      ],
      "connections": ["ALTAR1"]
    },
    { "op": "move", "name": "SOOTYMARBLE", "x": 5, "z": 4 },
    { "op": "connect", "from": "MY_NODE", "to": "SOOTYMARBLE" },
    { "op": "disconnect", "from": "SHRINES", "to": "WAND" }
  ]
}
```

| `op`                        | Schlüssel                                                                                                                                                                                                                                                                                                                 |
| --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `node`, oder kein `op`      | `name`, neu und eindeutig; `tab`, einer von `discovery`, `exploration`, `attunement`, `constellation`, `radiance` oder `brilliance`; `x` und `z`, ganze Zahlen von -100 bis 100, ein Ort, den kein anderer Knoten belegt; `icon`, ein Gegenstand, oder `texture`; `pages`; `connections`, optional, eine Liste aus Knoten |
| `move`                      | `name`, `x` und `z`                                                                                                                                                                                                                                                                                                       |
| `connect` oder `disconnect` | `from` und `to`, die beiden Knoten                                                                                                                                                                                                                                                                                        |

Eine `texture` ist ein Objekt mit `location`, einer von `items`, `blocks`, `gui`, `misc`, `models`, `effect` oder `environment`, und `name`, einer Datei in `assets/astralsorcery/textures/<location>/` ohne `.png`. Werden `rows` und `columns` zusammen angegeben, liest die Datei als Sprite-Sheet.

| Seiten-`type`                                           | Zeigt                                                                         |
| ------------------------------------------------------- | ----------------------------------------------------------------------------- |
| `text`                                                  | Der Text des Lang-Schlüssels in `key`. `<NL>` im Text beginnt eine neue Zeile |
| `empty`                                                 | Nichts                                                                        |
| `discovery`, `attunement`, `constellation` oder `trait` | Das Altar-Rezept dieser Stufe, das den Gegenstand `output` herstellt          |

Der Titel eines neuen Knotens ist der Lang-Schlüssel `research.<NAME>.name`. Um einen Knoten zu ersetzen, wird er entfernt und ein Knoten mit demselben Namen in derselben Datei hinzugefügt. Nach einem Neuladen den Tab erneut öffnen, um die Änderung zu sehen.

### Bewitchment

Die Bewitchment-Brücken laden nur, wenn Bewitchment installiert ist. Sein Ofen nimmt einen Stapel als Eingabe, keinen Ore-Namen.

```json
{
  "bridge": "bewitchment:oven",
  "add": [
    { "name": "mypack:bone_oven", "input": "minecraft:bone", "output": "minecraft:stick", "byproduct": "minecraft:flint", "chance": 0.5, "requiresJar": false }
  ]
}
```

| Brücke                       | Schlüssel                                                                                                                                                                                                                                             |
| ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bewitchment:altar_upgrade`  | `type`, `state` oder `item`, `gain?`, `multiplier?`                                                                                                                                                                                                   |
| `bewitchment:athame_loot`    | `entity` (ein Entitätsprädikat), `loot` (eine Liste von Stapeln)                                                                                                                                                                                      |
| `bewitchment:brew`           | `name`, `input` (eine Zutat), `output?` (ein Stapel), `effect` (ein Objekt: `potion`, `duration`, `amplifier`), `outputCheck?` (eine Zutat, die `output` voraussetzt)                                                                                 |
| `bewitchment:cauldron`       | `name`, `input` (eine Liste von Zutaten), `output` (eine Liste von Stapeln)                                                                                                                                                                           |
| `bewitchment:curse`          | (nur entfernen)                                                                                                                                                                                                                                       |
| `bewitchment:distillery`     | `name`, `input` (eine Liste von Zutaten), `output` (eine Liste von Stapeln)                                                                                                                                                                           |
| `bewitchment:fortune`        | (nur entfernen)                                                                                                                                                                                                                                       |
| `bewitchment:frostfire`      | `name`, `input` (eine Zutat), `output` (ein Stapel)                                                                                                                                                                                                   |
| `bewitchment:incense`        | `name`, `input` (eine Liste von Zutaten), `effects` (eine Liste von Tränken), `time` (eine ganze Zahl über 0)                                                                                                                                         |
| `bewitchment:oven`           | `name`, `input` (ein Stapel), `output` (ein Stapel), `byproduct?` (ein Stapel, standardmäßig `empty`), `chance?` (eine Zahl), `requiresJar?` (true oder false, standardmäßig false)                                                                   |
| `bewitchment:pet`            | `entity` (ein Registername eines Wesens)                                                                                                                                                                                                              |
| `bewitchment:ritual`         | `name`, `input` (eine Liste von Zutaten), `sacrifice?` (ein Entitätsprädikat), `output` (eine Liste von Stapeln), `remote?` (true oder false), `time`, `startingPower`, `runningPower`, `small` (ganze Zahlen über 0), `medium`, `big` (ganze Zahlen) |
| `bewitchment:sigil`          | `name`, `input` (eine Liste von Zutaten), `output` (ein Stapel)                                                                                                                                                                                       |
| `bewitchment:spinning_wheel` | `name`, `input` (eine Liste von Zutaten), `output` (eine Liste von Stapeln)                                                                                                                                                                           |

Die Brücke `altar_upgrade` ist eine Adapter-Brücke. `type` ist `cup`, `pentacle`, `sword` oder `wand`, und jeder Eintrag nimmt genau eins von `state`, einem Blockzustand, oder `item`, einem Item- oder Ore-Namen. `gain` ist eine ganze Zahl und `multiplier` eine beliebige Zahl, mit Dezimalstellen und negativen Werten; beide sind 0, wenn sie fehlen. Ein `remove` über `output` nennt den Upgrade-Typ, etwa `cup`, und entfernt jedes Upgrade dieses Typs. `curse` und `fortune` entfernen nur, was die Liste schon enthält.

Ein Brew wird über `input` entfernt, und das trifft auch den Registernamen seines Tranks, etwa `minecraft:strength`. Ein Incense wird über `input` als `#potion:<Tranktname>` entfernt, etwa `#potion:minecraft:haste`. Ein Ritual ohne Ausgabe wird mit `"output": []` geschrieben, einer leeren Liste.

### Blood Arsenal

Die Blood-Arsenal-Brücken laden nur, wenn Blood Arsenal installiert ist.

```json
{
  "bridge": "bloodarsenal:sanguine_infusion",
  "add": [
    { "output": "mypack:ruby_dust", "cost": 500, "infuse": "minecraft:redstone", "inputs": [{ "left": "minecraft:gold_ingot", "right": 2 }] }
  ]
}
```

| Brücke                            | Schlüssel                                                                                                                                                  |
| --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bloodarsenal:sanguine_blacklist` | `class` (ein Klassenname)                                                                                                                                  |
| `bloodarsenal:sanguine_infusion`  | `output` (ein Stapel), `cost?` (eine ganze Zahl, standardmäßig 0), `infuse` (ein Stapel), `inputs` (eine Liste von Paaren)                                 |
| `bloodarsenal:sanguine_modifier`  | `cost?` (eine ganze Zahl, standardmäßig 0), `modifier` (ein Text), `levelMultiplier?` (eine ganze Zahl, standardmäßig 0), `inputs` (eine Liste von Paaren) |

Jedes Paar in `inputs` ist ein Objekt mit `left`, einer Zutat, und `right`, einer ganzen Zahl. `left` kann auch ein Ore-Name mit `#` sein, Items getrennt durch `|` (das erste zählt), oder `filter:<Item, a|b oder #ore>`, bei dem `right` 0 ist. Die `class` der Sperrliste ist ein voller Klassenname, der über seinen Namen nachgeschlagen wird.

### Blood Magic

Die Blood-Magic-Brücken laden nur, wenn Blood Magic installiert ist.

```json
{
  "bridge": "bloodmagic:blood_altar",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "mypack:blood_gold", "minimumTier": 1, "syphon": 500, "consumeRate": 10, "drainRate": 5 }
  ]
}
```

| Brücke                              | Schlüssel                                                                                                                                                                                                                          |
| ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bloodmagic:alchemy_array`          | `input` (eine Zutat), `catalyst` (eine Zutat), `output` (ein Stapel), `texture?` (ein Text)                                                                                                                                        |
| `bloodmagic:alchemy_array_catalyst` | (nur entfernen)                                                                                                                                                                                                                    |
| `bloodmagic:alchemy_table`          | `inputs` (eine Liste von Zutaten), `output` (ein Stapel), `syphon?`, `ticks`, `minimumTier?` (ganze Zahlen; syphon und minimumTier standardmäßig 0)                                                                                |
| `bloodmagic:blood_altar`            | `input` (eine Zutat), `output` (ein Stapel), `minimumTier?`, `syphon?`, `consumeRate?`, `drainRate?` (ganze Zahlen, standardmäßig 0)                                                                                               |
| `bloodmagic:meteor`                 | `catalyst` (ein Stapel), `components` (eine Liste von Objekten), `explosionStrength?` (eine Zahl, standardmäßig 0), `radius` (eine ganze Zahl), `cost?` (eine ganze Zahl, nach dem Bau des Meteors gesetzt, standardmäßig 1000000) |
| `bloodmagic:sacrificial`            | `entity` (ein Text), `value` (eine ganze Zahl)                                                                                                                                                                                     |
| `bloodmagic:tartaric_forge`         | `inputs` (eine Liste von Zutaten), `output` (ein Stapel), `minimumSouls?`, `soulDrain?` (Zahlen, standardmäßig 0)                                                                                                                  |
| `bloodmagic:tranquility_block`      | `block` (ein Block), `tranquility` (ein Objekt: `type`, ein Name eines Tranquility-Typs, und `value`, eine Zahl)                                                                                                                   |
| `bloodmagic:tranquility`            | `state` (ein Blockzustand), `type` (ein Text), `value` (eine Zahl)                                                                                                                                                                 |

Jeder Eintrag von `components` bei einem Meteor ist ein Objekt mit `weight`, einer ganzen Zahl, und `oreName`, einem Ore-Dictionary-Namen. Die `cost` des Meteors gehört nicht zu seinem Konstruktor; RDPL setzt sie am Meteor, nachdem er gebaut ist. Der Schlüssel `entity` bei `sacrificial` ist der Name des Wesens ohne seinen Namensraum. Ein Entfernen per Zutat bei `sacrificial` nimmt das Wesen als `#minecraft:villager`; ein nackter Name trifft nicht mehr. `alchemy_array` entfernt nur per Zutat, `alchemy_array_catalyst` per seinem Katalysator, und `tranquility_block` fügt den Wert für jeden Zustand des Blocks hinzu.

`bloodmagic:alchemy_array_catalyst` hat keine Hinzufügen-Einträge. Ein `remove`-Eintrag trifft den Katalysator über `input`. `bloodmagic:tranquility_block` setzt den Tranquility-Wert jedes Zustands von `block`.

### Botania Tweaks

Die Botania-Tweaks-Brücken laden nur, wenn Botania Tweaks installiert ist. Der Agglomerations-Multiblock und die Agglomerationsseiten gehen über den Adapter `botania_native`, daher nennen ihre Brückendateien eine `machine`.

```json
{
  "bridge": "botaniatweaks:agglomeration",
  "add": [
    { "inputs": ["minecraft:diamond", "#gemEmerald"], "output": "mypack:agglomerated_gem", "mana": 5000, "colorStart": 0, "colorEnd": 16777215, "center": "minecraft:diamond_block", "edge": "minecraft:emerald_block", "corner": "minecraft:lapis_block" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_multiblock",
  "add": [
    { "inputs": ["minecraft:flint"], "output": "minecraft:diamond", "mana": 4242, "checker": { "five": "minecraft:stone", "four": "minecraft:cobblestone" }, "allReplacement": "minecraft:air" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_page",
  "add": [
    { "entry": "botania.entry.terrasteel", "name": "mypack.page", "inputs": ["minecraft:flint"], "output": "minecraft:prismarine_shard" }
  ]
}
```

| Brücke                                   | Schlüssel                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botaniatweaks:agglomeration`            | `inputs` (eine Liste von Zutaten), `output` (ein Stapel), `mana?`, `colorStart?`, `colorEnd?` (ganze Zahlen; mana standardmäßig 500000 und mindestens 1, die Farben 0), `center`, `edge`, `corner` (Blockzustände), `centerReplacement?`, `edgeReplacement?`, `cornerReplacement?` (Blockzustände)                                                                                                                                                                                                                                                                                                                                                                         |
| `botaniatweaks:agglomeration_multiblock` | `inputs` (Items oder `#ore`-Namen), `output` (ein Item), `mana?`, `colorStart?`, `colorEnd?` (mana standardmäßig 500000 und mindestens 1, die Farben standardmäßig 255 und 65280); der Multiblock als `center`, `edge`, `corner` oder `all`, oder `checker` (ein Objekt mit `five` für Mitte und Ecken und `four` für die Kanten), in einer der drei Formen, ohne Angabe Lebendgestein in der Mitte, Lapislazuliblock an den Kanten und Lebendgestein in den Ecken; der Ersatz als `centerReplacement`, `edgeReplacement`, `cornerReplacement` (jeweils optional) oder `allReplacement`, oder `checkerReplacement`. Ein Block ist `<Mod>:<Block>` mit optionalem `:<Meta>` |
| `botaniatweaks:agglomeration_page`       | `entry`, der Name des Lexikon-Eintrags; `name`; `index?` (Standard hinter der letzten Seite) und dieselben Rezeptschlüssel wie `botaniatweaks:agglomeration_multiblock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

Die drei `Replacement`-Schlüssel sind Blockzustände, die standardmäßig fehlen. Ein Entfernen per Zutat nimmt `#center:<Block>`, `#edge:<Block>` oder `#corner:<Block>`, jeweils mit optionalem `:<meta>`. `inputs` nimmt Items oder Ore-Namen, wie die Art `ingredient` es tut. Ein Entfernen auf `botaniatweaks:agglomeration` nimmt außerdem `#mana:<Menge>` sowie `#centerReplacement:<Block>`, `#edgeReplacement:<Block>` und `#cornerReplacement:<Block>`, und mit `"exact": true` trifft es das ganze Rezept, wie das Entfernen von CraftTweaker, das die Farben ignoriert. Um einen Block beim Abschluss des Rezepts zu verbrauchen (`consumeCenter` von CraftTweaker), gibt man dem Ersatz `minecraft:air`. Die Brücken `agglomeration_multiblock` und `agglomeration_page` entfernen über ihr Input- und Output-Item; ein Entfernen auf der Seiten-Brücke nimmt `#<Eintragsname>` oder den Seitennamen und entfernt auch die Lexikon-Zuordnung des Items.

### Botanic Additions

Die Botanic-Additions-Brücken laden nur, wenn Botanic Additions installiert ist.

```json
{
  "bridge": "botanicadds:gaia_plate",
  "add": [
    { "output": "minecraft:diamond", "mana": 10000, "inputs": ["minecraft:emerald", "#gemLapis"] }
  ]
}
```

| Brücke                   | Schlüssel                                                                                                   |
| ------------------------ | ----------------------------------------------------------------------------------------------------------- |
| `botanicadds:gaia_plate` | `output` (ein Stapel), `mana?` (eine ganze Zahl über 0, standardmäßig 1), `inputs` (eine Liste von Zutaten) |

Die Liste `inputs` nimmt Items oder Ore-Namen, wie die Art `ingredient` es tut.

### Calculator

Die Calculator-Brücken laden nur, wenn Calculator installiert ist. Jede Maschine nimmt die Schlüssel ihrer eigenen Art, und jede Brücke benennt ihre Maschine über den Adapter.

```json
{
  "bridge": "calculator:calculator",
  "add": [
    { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:iron_alloy"] }
  ]
}
```

| Brücke                             | Schlüssel                                                                             |
| ---------------------------------- | ------------------------------------------------------------------------------------- |
| `calculator:algorithm_separator`   | `inputs` (1 Item oder Ore-Name), `outputs` (2 Items)                                  |
| `calculator:analysing_chamber`     | `slot`, `location` (ganze Zahlen), `output` (ein Stapel)                              |
| `calculator:atomic_calculator`     | `inputs` (3 Items oder Ore-Namen), `outputs` (1 Item)                                 |
| `calculator:calculator`            | `inputs` (2 Items oder Ore-Namen), `outputs` (1 Item)                                 |
| `calculator:conductor_mast`        | `input` (ein Item oder Ore-Name), `value` (eine ganze Zahl), `output` (ein Stapel)    |
| `calculator:extraction_chamber`    | `input` (ein Item oder Ore-Name), `output` (ein Stapel), `damaged?` (true oder false) |
| `calculator:fabrication_chamber`   | `inputs` (eine Liste von Platinen), `output` (ein Stapel)                             |
| `calculator:flawless_calculator`   | `inputs` (4 Items oder Ore-Namen), `outputs` (1 Item)                                 |
| `calculator:glowstone_extractor`   | `input` (ein Item oder Ore-Name), `value` (eine ganze Zahl)                           |
| `calculator:health_processor`      | `input` (ein Item oder Ore-Name), `value` (eine ganze Zahl)                           |
| `calculator:precision_chamber`     | `inputs` (1 Item oder Ore-Name), `outputs` (2 Items)                                  |
| `calculator:processing_chamber`    | `inputs` (1 Item oder Ore-Name), `outputs` (1 Item)                                   |
| `calculator:reassembly_chamber`    | `inputs` (1 Item oder Ore-Name), `outputs` (1 Item)                                   |
| `calculator:redstone_extractor`    | `input` (ein Item oder Ore-Name), `value` (eine ganze Zahl)                           |
| `calculator:restoration_chamber`   | `inputs` (1 Item oder Ore-Name), `outputs` (1 Item)                                   |
| `calculator:scientific_calculator` | `inputs` (2 Items oder Ore-Namen), `outputs` (1 Item)                                 |
| `calculator:starch_extractor`      | `input` (ein Item oder Ore-Name), `value` (eine ganze Zahl)                           |
| `calculator:stone_separator`       | `inputs` (1 Item oder Ore-Name), `outputs` (2 Items)                                  |

Die Listen `inputs` und `outputs` werden als Text geschrieben: ein Itemname, oder ein Ore-Name mit einem `#` davor für eine Eingabe. Ein Item-Eingang kann mit SNBT enden, wie in `calculator:circuitboard:8 {Stable:0,Analysed:1}`. `damaged` an der Extraktionskammer ist ein Schalter, und die anderen ganzen Zahlen werden so gelesen, wie sie geschrieben sind.

### Compact Machines

Die Compact-Machines-Brücke lädt nur, wenn Compact Machines installiert ist. Sie ergänzt die Miniaturisierungsrezepte.

```json
{
  "bridge": "compactmachines3:miniaturization",
  "add": [
    { "name": "mypack:stone_cell", "input": "minecraft:stone", "output": "mypack:miniature_stone", "shape": [["XX", "X "]], "keys": { "X": { "state": "minecraft:stone" } } }
  ]
}
```

| Brücke                             | Schlüssel                                                                                                                                                                                                     |
| ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `compactmachines3:miniaturization` | `name?`, `input` (ein Item), `output` (ein Item), `symmetrical?` (ein Schalter), `ticks?` (eine ganze Zahl, standardmäßig 100), `shape` (eine Liste von Schichten), `keys` (ein Objekt aus Schlüsselobjekten) |

Jede Schicht von `shape` ist eine Liste von Textzeilen, und jedes Zeichen einer Zeile ist eine Position. Ein Leerzeichen oder `_` ist Luft. Jeder Buchstabe in `keys` ist ein Objekt mit `state`, einem Block als `modid:name` oder `modid:name:meta`, und den optionalen `ignoreMeta`, `nbt` (NBT als Text geschrieben) und `reference` (ein Item). Ein Rezept ohne Namen erhält `rdpl:autogenerated_<n>`, die erste freie Nummer. Der Name muss unter den Miniaturisierungsrezepten eindeutig sein.

### Cyclic

Die Cyclic-Brücken laden nur, wenn Cyclic installiert ist.

```json
{
  "bridge": "cyclic:packager",
  "add": [
    { "output": "mypack:packed_coal", "inputs": ["minecraft:coal", "minecraft:coal"] }
  ]
}
```

| Brücke              | Schlüssel                                                                                                                               |
| ------------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `cyclic:dehydrator` | `input` (ein Stapel), `output` (ein Stapel), `time?` (eine ganze Zahl, standardmäßig 10), `water?` (eine ganze Zahl, standardmäßig 100) |
| `cyclic:hydrator`   | `inputs` (eine Liste von Stapeln), `output` (ein Stapel), `water?` (eine ganze Zahl, standardmäßig 25)                                  |
| `cyclic:melter`     | `inputs` (eine Liste von Stapeln), `fluidName` (ein Text), `amount` (eine ganze Zahl)                                                   |
| `cyclic:packager`   | `output` (ein Stapel), `inputs` (eine Liste von Stapeln)                                                                                |
| `cyclic:solidifier` | `inputs` (eine Liste von Stapeln), `output` (ein Stapel), `fluidName` (ein Text), `amount` (eine ganze Zahl)                            |

Der Schlüssel `fluidName` ist ein Flüssigkeitsname, und `amount` ist die Flüssigkeit in Millibuckets. Ein unbekannter Flüssigkeitsname überspringt den Eintrag und schreibt einen Fehler ins Log. Die Schlüssel `water` und `time` fehlen standardmäßig, daher gelten die Standardwerte aus der Tabelle.

### Erebus

Die Erebus-Brücken laden nur, wenn Erebus installiert ist. Die Brücke für das Komposter-Material ist eine Adapter-Brücke.

```json
{
  "bridge": "erebus:offering_altar",
  "add": [
    { "output": "mypack:cursed_gem", "inputs": ["minecraft:bone", "#gemEmerald"] }
  ]
}
```

| Brücke                       | Schlüssel                                                                                                                                                                                                                                                                                                                                                                               |
| ---------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `erebus:composter_blacklist` | `item` (ein Stapel)                                                                                                                                                                                                                                                                                                                                                                     |
| `erebus:composter_material`  | `material` (eines von `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`) |
| `erebus:composter_registry`  | `item` (ein Stapel)                                                                                                                                                                                                                                                                                                                                                                     |
| `erebus:offering_altar`      | `output` (ein Stapel), `inputs` (eine Liste von Zutaten)                                                                                                                                                                                                                                                                                                                                |
| `erebus:smoothie`            | `output` (ein Stapel), `container` (ein Stapel), `fluids` (eine Liste von Flüssigkeiten), `inputs` (eine Liste von Zutaten)                                                                                                                                                                                                                                                             |

Der Schlüssel `material` von `composter_material` nennt ein Vanilla-Material, einen der Namen oben, den der Komposter zu seiner Liste hinzufügt. Ein Material, das die Liste schon enthält, wird nicht doppelt hinzugefügt. Ein Entfernen per Zutat bei einem Smoothie nimmt `#container:<Item>`, um den Behälter zu treffen.

### EssentialCraft

Die EssentialCraft-Brücken laden nur, wenn EssentialCraft installiert ist. Die Brücken für den Dämonenhandel, die Windrune, die Magician Table und die Radiating Chamber sind Adapter-Brücken.

```json
{
  "bridge": "essentialcraft:magician_table",
  "add": [
    { "inputs": ["minecraft:diamond", "minecraft:gold_ingot"], "output": "mypack:arcane_ingot", "mru": 2000 }
  ]
}
```

| Brücke                              | Schlüssel                                                                                                                                                                                                |
| ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `essentialcraft:demon_trade`        | `item` (ein Stapel) oder `entity` (ein Registername), genau eins von beiden                                                                                                                              |
| `essentialcraft:magician_table`     | `inputs` (eine Liste von Zutaten), `output` (ein Stapel), `mru` (eine ganze Zahl)                                                                                                                        |
| `essentialcraft:magmatic_smeltery`  | `ore` (ein Text), `output` (ein Text), `color`, `amount?` (ganze Zahlen, `amount` standardmäßig 1)                                                                                                       |
| `essentialcraft:mithriline_furnace` | `input` (eine Zutat), `output` (ein Stapel), `espe` (eine Zahl), `count?` (eine ganze Zahl, standardmäßig 1)                                                                                             |
| `essentialcraft:radiating_chamber`  | `inputs` (eine Liste von Zutaten), `output` (ein Stapel), `mru` (eine ganze Zahl), `upper?`, `lower?` (Zahlen von 0 bis 2, standardmäßig 2.0 und 0.0), `modifier?` (eine Zahl ab 1.0, standardmäßig 1.0) |
| `essentialcraft:wind_rune`          | `input` (ein Item oder Ore-Name), `output` (ein Stapel), `espe` (eine ganze Zahl, 1 oder mehr)                                                                                                           |

Ein Dämonenhandel wird über die Wesen-ID gefunden und entfernt, etwa `minecraft:zombie`. Der `input` einer Windrune ist ein Item oder ein Ore-Name mit einem `#` davor, und ihr `espe` ist eine ganze Zahl ab 1. Die Magician Table nimmt 1 bis 5 Eingaben, die Radiating Chamber 1 oder 2; jede andere Anzahl wird abgelehnt.

### EvilCraft

Die EvilCraft-Brücken laden nur, wenn EvilCraft installiert ist. Beide Brücken sind Adapter-Brücken.

```json
{
  "bridge": "evilcraft:environmental_accumulator",
  "add": [
    { "input": "minecraft:sand", "output": "minecraft:glass", "input_weather": "rain", "output_weather": "clear", "duration": 100, "cooldown": 20, "speed": 1.5 }
  ]
}
```

| Brücke                                | Schlüssel                                                                                                                                                                                                    |
| ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `evilcraft:blood_infuser`             | `input` (ein Item oder Ore-Name), `output` (ein Stapel), `fluid` (ein Flüssigkeitsname), `amount` (eine ganze Zahl), `tier?` (eine ganze Zahl von 0 bis 3), `duration?` (eine ganze Zahl), `xp?` (eine Zahl) |
| `evilcraft:environmental_accumulator` | `input` (ein Item oder Ore-Name), `output` (ein Stapel), `input_weather`, `output_weather` (any, clear, rain oder lightning), `duration?`, `cooldown?` (ganze Zahlen), `speed?` (eine Zahl, 0 oder mehr)     |

Die Felder `duration` und `speed` des Akkumulators dürfen 0 sein. Die Wetterschlüssel sind Pflicht und nehmen eines von `any`, `clear`, `rain` oder `lightning`. Ein fehlendes `duration`, `cooldown` oder `speed` nimmt den Konfigurationsstandard von EvilCraft. Beim Blutinfuser ist ein fehlendes `tier`, `duration` oder `xp` 0.

### ExtraBotany

Die ExtraBotany-Brücken laden nur, wenn ExtraBotany installiert ist.

```json
{
  "bridge": "extrabotany:pedestal",
  "add": [
    { "output": "minecraft:diamond", "input": "minecraft:coal" }
  ]
}
```

| Brücke                 | Schlüssel                                   |
| ---------------------- | ------------------------------------------- |
| `extrabotany:pedestal` | `output` (ein Stapel), `input` (ein Stapel) |

Beide Schlüssel nehmen einen ganzen Stapel, ohne Liste und ohne Ore-Namen, und die Sockel-Brücke ist die einzige Brücke des Mods.

### Factory Tech

Die Factory-Tech-Brücken laden nur, wenn Factory Tech installiert ist. Die Brücken für Zentrifuge, Magnetzentrifuge, Tiefenbohrer, Flussrost und Zerleger sind Adapter-Brücken.

```json
{
  "bridge": "factorytech:compressor",
  "add": [
    { "input": "minecraft:cobblestone", "fluidIn": "water", "output": "minecraft:gravel" }
  ]
}
```

| Brücke                          | Schlüssel                                                                                                                                                     |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `factorytech:agitator`          | `input?` (ein Stapel oder ein `#ore`-Name), `output?` (ein Stapel), `fluidOut?` (eine Flüssigkeit), `fluidA` (eine Flüssigkeit), `fluidB?` (eine Flüssigkeit) |
| `factorytech:centrifuge`        | `input` (ein Stapel oder ein `#ore`-Name), `outputs` (eine Liste von Stapeln), `bad?` (true oder false)                                                       |
| `factorytech:compressor`        | `input` (ein Stapel oder ein `#ore`-Name), `fluidIn?` (eine Flüssigkeit), `output` (ein Stapel)                                                               |
| `factorytech:crucible`          | `input` (ein Stapel oder ein `#ore`-Name), `output` (eine Flüssigkeit)                                                                                        |
| `factorytech:deep_drill`        | `output` (ein Stapel), `weight?` (eine Zahl, standardmäßig 0)                                                                                                 |
| `factorytech:disassembler`      | `entity` (ein Registername eines lebenden Wesens), `outputs` (eine Liste von Stapeln)                                                                         |
| `factorytech:electroplater`     | `input` (ein Stapel oder ein `#ore`-Name), `output` (ein Stapel), `bad?` (true oder false)                                                                    |
| `factorytech:grindstone`        | `input` (ein Stapel oder ein `#ore`-Name), `output` (ein Stapel), `bad?` (true oder false)                                                                    |
| `factorytech:hightechfurnace`   | `input` (ein Stapel oder ein `#ore`-Name), `output` (ein Stapel), `bad?` (true oder false)                                                                    |
| `factorytech:magnet_centrifuge` | `input` (ein Stapel oder ein `#ore`-Name), `outputs` (eine Liste von Stapeln), `bad?` (true oder false)                                                       |
| `factorytech:magnetizer`        | `input` (ein Stapel oder ein `#ore`-Name), `output` (ein Stapel), `bad?` (true oder false)                                                                    |
| `factorytech:metalcutter`       | `input` (ein Stapel oder ein `#ore`-Name), `output` (ein Stapel), `bad?` (true oder false)                                                                    |
| `factorytech:oredrill`          | `input` (ein Stapel oder ein `#ore`-Name), `output` (ein Stapel), `bad?` (true oder false)                                                                    |
| `factorytech:reclaimer`         | `input` (ein Stapel oder ein `#ore`-Name), `output` (ein Stapel), `bad?` (true oder false)                                                                    |
| `factorytech:refrigerator`      | `input` (eine Flüssigkeit), `output` (ein Stapel)                                                                                                             |
| `factorytech:river_grate`       | `weight?` (eine Zahl, standardmäßig 0), `output` (ein Stapel), `bad?` (true oder false)                                                                       |
| `factorytech:saw`               | `input` (ein Stapel oder ein `#ore`-Name), `output` (ein Stapel), `bad?` (true oder false)                                                                    |
| `factorytech:temperer`          | `input` (ein Stapel oder ein `#ore`-Name), `output` (ein Stapel), `time?` (eine ganze Zahl, standardmäßig 5)                                                  |

Ein fehlender `bad?`-Schalter gilt als false, bei jeder Maschine, die einen nimmt, die Zentrifugen eingeschlossen. Die Werte `weight` von Bohrer und Flussrost sind Zahlen ab 0, standardmäßig 0. Ein Zerlegereintrag wird über die Wesen-ID gefunden und entfernt, etwa `minecraft:zombie`, und sein `entity` muss ein lebendes Wesen sein.

### FutureMC

Die FutureMC-Brücken laden nur, wenn FutureMC installiert ist.

```json
{
  "bridge": "futuremc:smoker",
  "add": [
    { "input": "minecraft:kelp", "output": "minecraft:dried_kelp" }
  ]
}
```

| Brücke                   | Schlüssel                                                                 |
| ------------------------ | ------------------------------------------------------------------------- |
| `futuremc:blast_furnace` | `input` (eine Zutat), `output` (ein Stapel)                               |
| `futuremc:campfire`      | `input` (eine Zutat), `output` (ein Stapel), `duration` (eine ganze Zahl) |
| `futuremc:composter`     | `input` (eine Zutat), `chance` (eine ganze Zahl von 0 bis 100)            |
| `futuremc:smithing`      | `input` (eine Zutat), `material` (eine Zutat), `output` (ein Stapel)      |
| `futuremc:smoker`        | `input` (eine Zutat), `output` (ein Stapel)                               |
| `futuremc:stonecutter`   | `input` (eine Zutat), `output` (ein Stapel)                               |

Jedes `input` und jedes `material` nimmt ein Item oder einen Ore-Namen, wie die Art `ingredient` es tut. Die Brücke `composter` hat keine Ausgabe: sie fügt ihr `input` mit einer ganzen Zahl `chance` zu den gültigen Items des Komposters hinzu. Die Brücke `smithing` nimmt zwei Zutaten, `input` und `material`.

### HorsePower

Die HorsePower-Brücken laden nur, wenn HorsePower installiert ist.

```json
{
  "bridge": "horsepower:grindstone",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 25, "time": 200, "hand": false }
  ]
}
```

| Brücke                             | Schlüssel                                                                                                                                            |
| ---------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `horsepower:chopping_block`        | `input`, `output`, `secondary?` (Stapel, standardmäßig keine), `chance?`, `time` (ganze Zahlen, `chance` standardmäßig 0), `hand?` (true oder false) |
| `horsepower:grindstone`            | `input`, `output`, `secondary?` (Stapel, standardmäßig keine), `chance?`, `time` (ganze Zahlen, `chance` standardmäßig 0), `hand?` (true oder false) |
| `horsepower:manual_chopping_block` | `input`, `output`, `secondary?` (Stapel, standardmäßig keine), `chance?`, `time` (ganze Zahlen, `chance` standardmäßig 0), `hand?` (true oder false) |
| `horsepower:manual_grindstone`     | `input`, `output`, `secondary?` (Stapel, standardmäßig keine), `chance?`, `time` (ganze Zahlen, `chance` standardmäßig 0), `hand?` (true oder false) |
| `horsepower:press`                 | `input` (ein Stapel), `output` (ein Stapel)                                                                                                          |
| `horsepower:press_fluid`           | `input` (ein Stapel), `fluidOutput` (eine Flüssigkeit)                                                                                               |

Der Schalter `hand` ist bei den Maschinen-Brücken standardmäßig false und bei den manuellen true. Der manuelle Hackblock lässt auch `secondary` weg. HorsePower-Brücken werden erneut angewendet, sooft HorsePower seine eigenen Rezepte neu lädt, daher behält sein Neuladen die Änderungen des Packs. Mit HorsePowers Standardkonfiguration teilen sich der manuelle Schleifstein und der manuelle Hackblock die Liste der Hauptmaschine.

### Ice and Fire

Die Ice-and-Fire-Brücken laden nur, wenn Ice and Fire installiert ist.

```json
{
  "bridge": "iceandfire:ice_forge",
  "add": [
    { "input": "minecraft:packed_ice", "blood": "minecraft:redstone", "output": "mypack:frost_ingot" }
  ]
}
```

| Brücke                  | Schlüssel                           |
| ----------------------- | ----------------------------------- |
| `iceandfire:fire_forge` | `input`, `blood`, `output` (Stapel) |
| `iceandfire:ice_forge`  | `input`, `blood`, `output` (Stapel) |

Jede Schmiede nimmt dieselben drei Stapel, `input`, `blood` und `output`, wie ihre Schlüssel zeigen. Jede Schmiede behält ihre eigene Liste, daher teilen sich die Feuerschmiede und die Eisschmiede keine Rezepte.

### Inspirations

Die Inspirations-Brücken laden nur, wenn Inspirations installiert ist.

```json
{
  "bridge": "inspirations:cauldron_standard",
  "add": [
    { "input": { "stacks": ["minecraft:gold_ingot"] }, "fluidInput": "water", "output": "minecraft:gold_nugget", "levels": 1, "sound": "minecraft:block.anvil.land" }
  ]
}
```

| Brücke                               | Schlüssel                                                      |
| ------------------------------------ | -------------------------------------------------------------- |
| `inspirations:anvil_breaking`        | (nur entfernen)                                                |
| `inspirations:anvil_smashing`        | `input`, `output`                                              |
| `inspirations:anvil_smashing_blocks` | `input`, `output`                                              |
| `inspirations:cauldron_brewing`      | `inputPotion`, `input`, `outputPotion`                         |
| `inspirations:cauldron_dye`          | `input`, `dye`, `output`, `levels`                             |
| `inspirations:cauldron_fill`         | `input`, `fluidInput`, `amount`, `output`, `boiling?`, `sound` |
| `inspirations:cauldron_mix`          | `fluidInput`, `secondFluidInput`, `output`                     |
| `inspirations:cauldron_potion`       | `input`, `inputPotion`, `output`, `levels`, `boiling?`         |
| `inspirations:cauldron_standard`     | `input`, `fluidInput`, `output`, `boiling?`, `levels`, `sound` |
| `inspirations:cauldron_transform`    | `input`, `fluidInput`, `fluidOutput`, `boiling?`, `levels`     |

Die Kessel-Brücken haben keine Adapter-Klasse. Ihre Schlüssel kommen aus dem JSON der Brücke. Bei den Kessel-Brücken ist `input` ein Objekt mit `stacks`, einer Liste von Items (Pflicht), `needed` (Standard 1) und `matched` (Standard 1).

`boiling` ist optional und standardmäßig null, was jeden Siedezustand meint. `levels` ist Pflicht und eine ganze Zahl über 0, bis zum Maximum des Kessels. `dye` ist ein Enum-Name, unabhängig von der Schreibweise. `inputPotion` und `outputPotion` sind Registernamen der Trankarten. `sound` ist eine Sound-Event-ID. `amount` bei `cauldron_fill` ist eine ganze Zahl.

Bei der Amboss-Zerschmetterungs-Brücke sind `input` und `output` Blockzustände. Bei der Amboss-Zerschmetterungs-Blöcke-Brücke ist `input` eine Block-ID und `output` ein Blockzustand. Beide Schlüssel sind Pflicht. Ein fehlender oder unbekannter Name wird abgelehnt.

`inspirations:anvil_breaking` hat kein `add`. Es wird über `input` entfernt, was jeden Block des Materials trifft. Ein Entfernen über einen seiner Blöcke entfernt das ganze Material.

Entfernungs-Selektoren sind `input` und `output`. Bei den Amboss-Zerschmetterungs-Brücken treffen sie das Paar aus Eingabe und Ausgabe. `cauldron_mix` und `cauldron_brewing` haben keinen Selektor, der sie erreicht.

### Integrated Dynamics

Die Integrated-Dynamics-Brücken laden nur, wenn Integrated Dynamics installiert ist.

```json
{
  "bridge": "integrateddynamics:mechanical_squeezer",
  "add": [
    { "input": "minecraft:cobblestone", "outputs": [ { "item": "minecraft:gravel", "chance": 0.5 }, { "item": "minecraft:flint" } ], "fluid": "water", "amount": 250, "duration": 20 }
  ]
}
```

| Brücke                                       | Schlüssel                                                                                            |
| -------------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| `integrateddynamics:drying_basin`            | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_drying_basin` | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_squeezer`     | `input`, `outputs?`, `fluid?`, `amount?`, `duration?`                                                |
| `integrateddynamics:squeezer`                | `input`, `outputs?`, `fluid?`, `amount?`                                                             |

Bei den Pressen ist `input` ein Item oder ein Erzname mit `#` am Anfang. Bei den Trockenbecken ist `input` nur ein Item.

Jedes Trockenbecken braucht `input` oder `input_fluid` sowie `output` oder `output_fluid`. `input_amount` ist bei `input_fluid` Pflicht, `output_amount` bei `output_fluid`. Jede Menge ist eine ganze Zahl ab 1.

`outputs` an einer Presse nimmt bis zu 3 Objekte. Jedes hat ein Pflichtfeld `item` und ein optionales `chance`, Standard 1, von 0 bis 1. Eine Presse braucht `outputs`, `fluid` oder beides. `fluid` ist das Ausgabefluid, und `amount` ist dazu Pflicht, als ganze Zahl ab 1.

`duration` ist eine ganze Zahl ab 0, Standard 10, bei der mechanischen Presse und bei beiden Trockenbecken. Die einfache Presse hat keinen Schlüssel `duration`, und ihre Rezepte speichern eine Dauer von 0.

Jeder abgelehnte Eintrag wird mit seinem Grund protokolliert und übersprungen.

Entfernungs-Selektoren sind `input` und `output`, und sie treffen nur Items. Die Ausgabe einer Presse trifft ihre Ausgabe-Items. Die Ausgabe eines Trockenbeckens trifft dessen erstes Ausgabe-Item. Fluid-Seiten werden nicht gelesen, daher trifft kein Entfernungs-Selektor ein Fluid.

### LazyAE2

Die LazyAE2-Brücken laden nur, wenn der Mod `threng` installiert ist.

```json
{
  "bridge": "lazyae2:energizer",
  "add": [
    { "input": "minecraft:iron_ingot", "energy": 1000, "output": "minecraft:gold_ingot" }
  ]
}
```

| Brücke               | Schlüssel                            |
| -------------------- | ------------------------------------ |
| `lazyae2:aggregator` | `inputs`, `output`                   |
| `lazyae2:centrifuge` | `input`, `output`                    |
| `lazyae2:energizer`  | `input`, `output`, `energy`          |
| `lazyae2:etcher`     | `input`, `top?`, `bottom?`, `output` |

Beim Aggregator nimmt `inputs` einen bis drei Einträge, jeder ein Item oder ein `#oredict`-Name; jede andere Anzahl wird abgelehnt. Beim Ätzer ist `input` der mittlere Slot. `top` und `bottom` sind optional, und ein fehlender Slot trifft nur einen leeren Slot. Beim Energizer ist `energy` Pflicht und nimmt eine ganze Zahl von 1 bis 2147483647.

Ein `#`-Name ohne Items im Ore-Dictionary wird abgelehnt. Entfernen über `input` oder `output` trifft den Rezepteintrag. Das Wiederherstellen fügt den Eintrag am Ende der Rezeptliste wieder hinzu, nicht an seinem alten Platz.

### LightningCraft

Die LightningCraft-Brücken laden nur, wenn LightningCraft installiert ist.

```json
{
  "bridge": "lightningcraft:infusion",
  "add": [
    { "center": "minecraft:diamond", "inputs": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": "minecraft:emerald", "le": 500, "nbt_sensitive": false }
  ]
}
```

| Brücke                          | Schlüssel                                              |
| ------------------------------- | ------------------------------------------------------ |
| `lightningcraft:crusher`        | `input`, `output`                                      |
| `lightningcraft:infusion`       | `center`, `inputs?`, `output`, `le?`, `nbt_sensitive?` |
| `lightningcraft:transformation` | `inputs`, `output`                                     |

Beim Zerkleinerer nimmt `input` ein Item oder einen `#ore`-Namen, und jeder passende Stapel geht in ein einziges Rezept.

Bei der Umwandlung nimmt `inputs` einen oder mehrere Einträge, jeder ein Item oder ein `#ore`-Name. Jede Kombination der Auswahl ergibt ein Rezept. Eine leere Liste wird abgelehnt.

Bei der Infusion nimmt `center` ein Item oder einen `#ore`-Namen, und jeder passende Stapel ergibt ein Rezept. Jeder Stapel im Zentrum muss die Stapelgröße 1 haben, sonst wird der ganze Eintrag abgelehnt. `inputs` ist optional und nimmt bis zu vier Einträge, jeder ein Item oder ein `#ore`-Name. Jede Kombination ergibt ein Rezept, ein fünfter Eintrag wird abgelehnt. Fehlt `inputs`, hat das Rezept keine Eingaben. `le` ist standardmäßig 0 und nimmt eine ganze Zahl von 0 bis 2147483647. `nbt_sensitive` nimmt true oder false. Fehlt der Schlüssel, ist das Rezept NBT-sensitiv, wenn das Zentrum oder ein Eingabestapel NBT-Daten trägt.

Entfernen über `input` beim Zerkleinerer und bei der Infusion trifft die Eingabestapel, bei der Infusion auch das Zentrum. Bei der Umwandlung trifft Entfernen über `input` jeden Stapel der Eingabeliste des Rezepts.

### Magneticraft

Die Magneticraft-Brücken laden nur, wenn Magneticraft installiert ist.

```json
{
  "bridge": "magneticraft:grinder",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 0.25, "ticks": 200 }
  ]
}
```

| Brücke                           | Schlüssel                                                                 |
| -------------------------------- | ------------------------------------------------------------------------- |
| `magneticraft:crushing_table`    | `input`, `output`                                                         |
| `magneticraft:gasification_unit` | `input`, `output?`, `fluidOutput?`, `duration`, `minTemperature?`         |
| `magneticraft:grinder`           | `input`, `output`, `secondary?`, `chance?`, `ticks`                       |
| `magneticraft:hydraulic_press`   | `input`, `output`, `ticks`, `mode?`                                       |
| `magneticraft:oil_heater`        | `fluidInput`, `fluidOutput`, `duration`, `minTemperature?`                |
| `magneticraft:refinery`          | `fluidInput`, `fluidOutput`, `fluidOutput2?`, `fluidOutput3?`, `duration` |
| `magneticraft:sieve`             | `input`, `outputs`, `duration`                                            |
| `magneticraft:sluice_box`        | `input`, `outputs`                                                        |
| `magneticraft:thermopile`        | `state`, `temperature?`, `conductivity?`                                  |

`input` bei den Item-Maschinen ist ein Item oder ein Erzname mit `#` am Anfang. Ein Erzname nutzt nur das erste Item, das das Ore-Dictionary dafür auflistet, und ein Erzname ohne Items wird abgelehnt. Der Thermopile hat kein `input`; er liest `state`.

`duration` und `ticks` sind Pflicht, über 0 und bis 1.0E9. `minTemperature`, `temperature` und `conductivity` sind optional, Standard 0, und nehmen jeden Wert von -1.0E9 bis 1.0E9.

`chance` am Grinder ist optional, Standard 0, von 0 bis 1. Ein `chance` an einem Sieb- oder Schleusenausgang ist optional, Standard 1.0, über 0 und bis 1.

`mode` bei der hydraulischen Presse ist optional, Standard `light`. Es nimmt `light`, `medium` oder `heavy`, unabhängig von der Schreibweise. Jeder andere Text wird abgelehnt.

`state` am Thermopile ist ein Block als `modid:name` oder `modid:name:meta`.

Fluid-Schlüssel nehmen einen registrierten Fluid-Namen, optional gefolgt von einem Leerzeichen und einer Menge. Die Menge ist standardmäßig 1000. Ein Name mit dem Präfix `modid:` fällt auf den Namen nach dem Doppelpunkt zurück, wenn der volle Name kein Fluid ist.

`outputs` beim Sieb nimmt 1 bis 3 Einträge, jeder mit einem `item` und einem optionalen `chance`. Bei der Schleusenkiste nimmt es einen oder mehrere Einträge. Eine Vergasungseinheit braucht `output`, `fluidOutput` oder beides.

Jeder abgelehnte Eintrag wird mit seinem Grund protokolliert und übersprungen. Platzhalter-Metadaten werden nicht aufgelöst.

Entfernungs-Selektoren sind `input` und `output`, gelesen über die eigenen Getter der Maschine. Die hydraulische Presse nimmt bei `input` außerdem `#mode:light`, `#mode:medium` oder `#mode:heavy`. Das Entfernen eines Thermopile-Eintrags über seinen Blockzustandstext wurde nicht getestet.

### Mystical Agriculture

Die Mystical-Agriculture-Brücke lädt nur, wenn Mystical Agriculture installiert ist.

```json
{
  "bridge": "mysticalagriculture:reprocessor",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ]
}
```

| Brücke                            | Schlüssel         |
| --------------------------------- | ----------------- |
| `mysticalagriculture:reprocessor` | `output`, `input` |

`output` ist ein Item und `input` ein Item oder ein `#`-Ore-Name. `input` muss mindestens ein Item treffen. Für jeden Stapel, den er trifft, wird ein Rezept hinzugefügt, jeweils mit einer Eingabemenge von 1. Ein fehlendes, nicht lesbares oder leeres `input` wird protokolliert, und der Eintrag wird nicht hinzugefügt.

### Nature's Aura

Die Nature's-Aura-Brücken laden nur, wenn Nature's Aura installiert ist.

```json
{
  "bridge": "naturesaura:altar",
  "add": [
    { "name": "mypack:cobble_altar", "input": "minecraft:cobblestone", "output": "minecraft:stone", "catalyst": "minecraft:gold_ingot", "aura": 500, "time": 100 }
  ]
}
```

| Brücke                 | Schlüssel                                                                                                                                                   |
| ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `naturesaura:altar`    | `name?` (Text), `input` (Item oder #ore), `output` (Item), `catalyst?` (Item oder #ore), `aura` (ganze Zahl, 1 oder mehr), `time` (ganze Zahl, 1 oder mehr) |
| `naturesaura:offering` | `name?` (Text), `input` (Item oder #ore), `catalyst` (Item oder #ore), `output` (Item)                                                                      |
| `naturesaura:ritual`   | `name?` (Text), `sapling` (Item oder #ore), `output` (Item), `time` (ganze Zahl, 1 oder mehr), `input` (Liste von 1 bis 8 Items oder #ore)                  |
| `naturesaura:spawning` | `name?` (Text), `entity` (Entity-ID), `aura` (ganze Zahl, 1 oder mehr), `time` (ganze Zahl, 1 oder mehr), `input` (Liste von 1 oder mehr Items oder #ore)   |

Der Schlüssel `name` ist optionaler Text. Fehlt er oder ist er leer, schreibt der Adapter `rdpl:<machine>_<hex>`, zählt ab `ffff` herunter und nimmt die erste ID, die nicht in der laufenden Rezeptliste steht. Ein angegebener Name geht so ins Rezept, wie er geschrieben ist, und der Adapter fügt keinen Namensraum hinzu, daher muss der Namensraum selbst angegeben werden.

`altar` und `offering` nehmen eine Zutat in `input`. `altar` hat keinen Katalysator, wenn `catalyst` fehlt. `offering` braucht `catalyst`. `ritual` nimmt seinen Setzling in `sapling` und seine Zutaten in der Liste `input`, bis zu 8. `spawning` nimmt seine Liste `input` ohne obere Grenze, und `entity` muss eine registrierte Entity-ID sein.

Ganze Zahlen laufen von 1 bis 2147483647 für `aura` und `time`. Ein Wert, der keine ganze Zahl ist oder außerhalb dieses Bereichs liegt, wird abgelehnt. Weitere Ablehnungen: ein Pflichtschlüssel, der fehlt oder kein Text ist, eine leere Liste `input`, ein unbekanntes Item oder eine unbekannte Entity und ein Ore-Name ohne Items. Ein unbekannter Schlüssel wird als Warnung protokolliert und ignoriert.

Ein Entfernungs-Eintrag wählt das Rezept über seine Ausgabe oder über `#naturesaura:<name>`. Die Ausgabe ist die Ausgabe des Rezepts, und `spawning` zeigt stattdessen seine Entity-ID. `altar` und `offering` zeigen ihren Katalysator außerdem als `#catalyst:<id>` oder `#catalyst:<id>:<meta>`, wobei die Meta bei einem Platzhalter-Treffer entfällt. `ritual` zeigt seinen Setzling auf dieselbe Weise als `#sapling:<id>` oder `#sapling:<id>:<meta>`, und seine Zutaten als Eingabeliste. Katalysator und Setzling sind keine Item-Eingaben, daher wählen nur ihre Marken sie aus. Die Marken stammen von den Stapeln, die die Zutat trifft.

Jedes Neuladen macht die Änderungen der Brücke rückgängig und wendet das Pack erneut an.

### PneumaticCraft

Die PneumaticCraft-Brücken laden nur, wenn PneumaticCraft installiert ist.

```json
{
  "bridge": "pneumaticcraft:thermopneumatic",
  "add": [
    { "input": "minecraft:iron_ingot", "fluid_input": "water 1000", "fluid_output": "lava 1000", "pressure": 2.5, "required_temperature": -20 }
  ]
}
```

| Brücke                                                             | Schlüssel                                                                                                     |
| ------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------- |
| `pneumaticcraft:amadron_periodic`, `pneumaticcraft:amadron_static` | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                          |
| `pneumaticcraft:assembly_drill`, `pneumaticcraft:assembly_laser`   | `input`, `output`                                                                                             |
| `pneumaticcraft:explosion`                                         | `input`, `output`, `loss_rate?`                                                                               |
| `pneumaticcraft:heat_frame_cooling`                                | `input`, `output`                                                                                             |
| `pneumaticcraft:liquid_fuel`                                       | `fluid_input`, `pressure`                                                                                     |
| `pneumaticcraft:plastic_mixer`                                     | `fluid_input`, `output`, `meta?`, `required_temperature?`, `allow_melting?`, `allow_solidifying?`, `use_dye?` |
| `pneumaticcraft:pressure_chamber`                                  | `inputs`, `pressure`, `outputs`                                                                               |
| `pneumaticcraft:refinery`                                          | `temperature?`, `input`, `outputs`                                                                            |
| `pneumaticcraft:thermopneumatic`                                   | `input?`, `fluid_input`, `fluid_output`, `pressure?`, `required_temperature?`                                 |
| `pneumaticcraft:xp_fluid`                                          | `fluid_input`, `ratio`                                                                                        |

Ein Fluid-Schlüssel nimmt einen Registernamen, optional gefolgt von einem Leerzeichen und einer Menge. Ohne Menge ist das Fluid 1000. Ein unbekannter Name, eine Menge, die keine ganze Zahl ist, oder mehr als zwei Teile werden abgelehnt. Das `fluid_input` von `liquid_fuel` und `xp_fluid` nimmt nur den Namen, daher wird eine Menge dort abgelehnt.

Bei den Amadron-Brücken nimmt `input` ein Item oder einen `#ore`-Namen, und `fluid_input` nimmt ein Fluid. `output` nimmt ein Item, und `fluid_output` nimmt ein Fluid. Sind `input` und `fluid_input` beide angegeben, wird `input` genutzt. Sind `output` und `fluid_output` beide angegeben, wird `fluid_output` genutzt. Jeder passende Stapel einer `#ore`-Eingabe fügt ein Angebot hinzu. Ein periodisches Angebot, das schon in der Liste steht, wird nicht noch einmal hinzugefügt. Angebote, die eine Brücke hinzufügt, werden beim Stoppen des Servers in die Konfigurationsdateien von PneumaticCraft geschrieben, und sie können ein Neuladen überdauern, wie bei GroovyScript.

Bei der thermopneumatischen Brücke ist `input` optional. Ohne ihn hat das Rezept eine leere Item-Eingabe. `input` nimmt ein Item oder einen `#ore`-Namen, und jeder passende Stapel fügt ein Rezept hinzu. `pressure` und `required_temperature` sind standardmäßig 0 und nehmen negative Werte an.

Der `pressure` der Druckkammer ist Pflicht und nimmt negative Werte an. Die `required_temperature` des Kunststoffmischers ist standardmäßig 0, nimmt jede ganze Zahl an und nimmt negative Werte an. Werte, die keine Zahlen sind oder NaN oder unendlich sind, werden abgelehnt.

Beim Kunststoffmischer ist `meta` standardmäßig 0 und nimmt eine ganze Zahl von -1 bis 32767. `allow_melting` und `allow_solidifying` sind standardmäßig false, und mindestens einer davon muss true sein, sonst wird der Eintrag abgelehnt. `use_dye` ist standardmäßig false.

Bei der Explosions-Brücke ist `loss_rate` standardmäßig 0 und nimmt eine ganze Zahl von 0 bis 2147483647. `input` nimmt ein Item oder einen `#ore`-Namen, und jeder passende Stapel fügt ein Rezept hinzu.

Bei den Montage-Brücken fügt jeder passende Stapel einer `#ore`-Eingabe ein Rezept hinzu. Das Programm ist fest von der Maschine vorgegeben, daher haben Bohrer und Laser jeweils eine eigene Liste. Die Montagekette wird nach jeder Änderung neu berechnet.

Bei den Brücken für Wärmerahmen-Kühlung und Druckkammer ist eine Zutat ein Item, ein `#ore`-Name oder ein Objekt mit `ore` und `amount`. `amount` ist standardmäßig 1 und nimmt eine ganze Zahl von 1 oder mehr. Ein Ore-Name, den das Ore-Dictionary nicht kennt, wird abgelehnt. Bei der Druckkammer braucht `inputs` eine oder mehrere Zutaten, und `outputs` braucht ein oder mehrere Items.

Bei der Brücke für flüssigen Brennstoff ist `pressure` Pflicht und nimmt eine ganze Zahl von 1 bis 2147483647. Bei der Brücke für XP-Fluid nimmt `ratio` denselben Bereich und ist Pflicht. Ein Fluid, das schon in der Tabelle steht, bekommt seinen Wert ersetzt.

Bei der Raffinerie-Brücke ist `temperature` standardmäßig 373. `outputs` muss zwei bis vier Fluids enthalten; eins oder fünf oder mehr lässt das Hinzufügen scheitern. `input` und jedes Element von `outputs` ist ein Fluid-Name mit optionaler Menge in Millibuckets nach einem Leerzeichen, etwa `oil 10`.

Entfernungs-Selektoren sind die schlichten Treffer `input` und `output`. Das Wiederherstellen setzt ein entferntes Amadron-Angebot an seinen alten Index zurück.

### Primal Tech

Die Primal-Tech-Brücken laden nur, wenn Primal Tech installiert ist.

```json
{
  "bridge": "primaltech:wooden_basin",
  "add": [
    { "inputs": ["minecraft:dirt", "minecraft:sand"], "fluid": "water", "amount": 500, "output": "minecraft:clay_ball" }
  ]
}
```

| Brücke                    | Schlüssel                                                                                                                              |
| ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `primaltech:clay_kiln`    | `input` (Item oder #ore), `output` (Item), `cookTime?` (ganze Zahl, 0 bis 1000000)                                                     |
| `primaltech:stone_anvil`  | `input` (Item oder #ore), `output` (Item)                                                                                              |
| `primaltech:water_saw`    | `input` (Item oder #ore), `output` (Item), `choppingTime?` (ganze Zahl, 0 bis 1000000)                                                 |
| `primaltech:wooden_basin` | `inputs` (Liste von 1 bis 4 Items oder #ore), `fluid` (registrierter Fluid-Name), `amount?` (ganze Zahl, 1 oder mehr), `output` (Item) |

Diese Brücken nehmen keinen `name`, und ihre Rezepte tragen keinen Namen.

`cookTime` bei `clay_kiln` und `choppingTime` bei `water_saw` sind standardmäßig 0, wenn sie fehlen. `stone_anvil` hat keinen Zeitschlüssel, daher ist ein `cookTime` dort ein unbekannter Schlüssel, der protokolliert und ignoriert wird. Jede dieser drei Brücken legt für jeden Stapel, den ihre Eingabe trifft, ein Rezept an, daher legt ein Ore-Name für jeden Stapel dieses Ores ein Rezept an.

Bei `wooden_basin` ist `amount` standardmäßig 1 und läuft von 1 bis 2147483647. Jeder Platz in `inputs` hält ein Item oder einen Ore-Namen. Ein Item-Platz wird auf jeden Stapel erweitert, den er trifft, und ein Ore-Name bleibt pro Platz ein Name. Die Plätze verbinden sich als Produkt, daher legt die Brücke für jede Kombination ein Rezept an.

Abgelehnt werden: ein Pflichtschlüssel, der fehlt oder kein Text ist, ein unbekanntes Item, ein Ore-Name ohne Items, eine Zeit oder Menge, die außerhalb des Bereichs liegt oder keine ganze Zahl ist, ein `fluid`, das fehlt oder nicht registriert ist, eine Liste `inputs` außerhalb von 1 bis 4 Items und eine unbekannte Ausgabe. Ein unbekannter Schlüssel wird als Warnung protokolliert und ignoriert.

Ein Entfernungs-Eintrag wählt über Eingabe und Ausgabe des Rezepts. Bei `wooden_basin` zeigt er außerdem die Eingabestapel und das Fluid an. Ein entferntes Rezept kehrt beim Wiederherstellen durch die Brücke an seinen alten Platz in der Liste zurück.

Jedes Neuladen macht die Änderungen der Brücke rückgängig und wendet das Pack erneut an.

### ProdigyTech

Die ProdigyTech-Brücken laden nur, wenn ProdigyTech installiert ist.

```json
{
  "bridge": "prodigytech:solderer",
  "add": [
    { "pattern": "minecraft:iron_ingot", "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget", "gold": 2, "time": 100 }
  ]
}
```

| Brücke                                                           | Schlüssel                                                    |
| ---------------------------------------------------------------- | ------------------------------------------------------------ |
| `prodigytech:atomic_reshaper`                                    | `input`, `outputs`, `weights?`, `time?`, `primordium`        |
| `prodigytech:dampener`, `prodigytech:explosive`                  | `input`, `power`                                             |
| `prodigytech:explosion_furnace`                                  | `input`, `reagent?`, `output`, `power`, `craft_per_reagent?` |
| `prodigytech:heat_sawmill`, `prodigytech:ore_refinery`           | `input`, `output`, `time?`, `secondary?`, `chance?`          |
| `prodigytech:magnetic_reassembler`, `prodigytech:rotary_grinder` | `input`, `output`, `time?`                                   |
| `prodigytech:primordialis_reactor`                               | `input`                                                      |
| `prodigytech:solderer`                                           | `pattern`, `input?`, `output`, `gold`, `time?`               |
| `prodigytech:zorra_bow`, `prodigytech:zorra_sword`               | `enchantment`, `level`                                       |

Die Schlüssel `input`, `pattern` und `reagent` nehmen ein Item als `mod:item`, einen `#ore`-Namen, `ore:name` oder einen nackten Ore-Namen. Ein nackter Name zählt nur dann als Ore-Name, wenn er keinen Doppelpunkt hat und das Ore-Dictionary ihn kennt. Jeder passende Stapel eines Ore-Namens fügt ein Rezept hinzu.

Bei `explosive`, `dampener` und `primordialis_reactor` muss ein Item-`input` die Stapelgröße 1 haben. Ein Item-Text mit einer Anzahl über 1 wird abgelehnt. Ein Ore-Name trägt keine Anzahl.

Bei den einfachen Maschinen ist `time` standardmäßig der Wert aus der ProdigyTech-Konfiguration für diese Maschine und nimmt eine ganze Zahl von 1 oder mehr. Bei der Hitzesäge und der Erzraffinerie ist `secondary` ein Item und standardmäßig keines, und `chance` ist standardmäßig 1 und muss eine Zahl von 0 bis 1 sein. Diese beiden Schlüssel werden bei den übrigen einfachen Maschinen abgelehnt.

Beim atomaren Umformer braucht `outputs` ein oder mehrere Items. `weights` ist optional und muss, wenn angegeben, für jede Ausgabe eine ganze Zahl von 1 oder mehr enthalten. Ohne `weights` wiegt jede Ausgabe 1. `primordium` ist Pflicht und nimmt eine ganze Zahl von 1 bis 100 mal dem Maximum des atomaren Umformers in der ProdigyTech-Konfiguration. `time` ist standardmäßig der Konfigurationswert.

Beim Explosionsofen ist `power` Pflicht und nimmt eine ganze Zahl von 1 oder mehr. `craft_per_reagent` ist standardmäßig 1 und nimmt eine ganze Zahl von 1 oder mehr. Der alte Schlüssel `craftPerReagent` wird abgelehnt. Ohne `reagent` fügt jede Eingabe ein Rezept ohne Reagenz hinzu. Mit `reagent` fügt jedes Reagenz sein eigenes Rezept hinzu.

Bei `explosive` und `dampener` ist `power` Pflicht und nimmt jede ganze Zahl. Jede Quelle von `input` wird als Zusatz hinzugefügt.

Beim Löter nimmt `pattern` ein Item oder einen Ore-Namen, und jeder passende Stapel ist ein Muster. `input` ist optional und nimmt ein Item oder einen Ore-Namen. Jeder passende Stapel ist ein Zusatz. Ohne `input` hat das Rezept keinen Zusatz. `gold` ist Pflicht und nimmt eine ganze Zahl von 1 bis zum maximalen Gold des Lötes in der ProdigyTech-Konfiguration. `time` ist standardmäßig der Konfigurationswert. Der Löter und der Explosionsofen prüfen die Stapelgröße nicht.

Beim Löter sind die Entfernungs-Selektoren bei `input` `#additive:<modid:item>` und `#additive:<modid:item>:<meta>`, die Rezepte über ihren Zusatz-Stapel treffen, sowie `#no_additive`, das Rezepte ohne Zusatz trifft. Muster und Zusatz-Stapel treffen weiterhin wie zuvor.

Bei den Zorra-Brücken ist `enchantment` ein Registername wie `minecraft:sharpness`, und ein nicht registrierter Name wird abgelehnt. `level` ist Pflicht und nimmt eine ganze Zahl von 1 bis 32767. Entfernen über `input` trifft den Registernamen der Verzauberung.

Über einfache Eingabe und Ausgabe hinaus sind die einzigen Entfernungs-Selektoren die Marken des Lötes oben.

### ProjectE

Die ProjectE-Brücken laden nur, wenn ProjectE installiert ist.

```json
{
  "bridge": "projecte:entity_randomizer_mobs",
  "add": [
    { "entity": "minecraft:zombie" }
  ]
}
```

| Brücke                                                                    | Schlüssel                 |
| ------------------------------------------------------------------------- | ------------------------- |
| `projecte:entity_randomizer_mobs`, `projecte:entity_randomizer_peacefuls` | `entity`                  |
| `projecte:world_transmutation`                                            | `input`, `output`, `alt?` |

Die Mobs-Brücke fügt der Mob-Liste des Randomizers hinzu, und die Brücke für friedliche Mobs fügt seiner Liste friedlicher Mobs hinzu. Jede nimmt einen `entity`, eine Entity-ID wie `minecraft:zombie`; eine unbekannte ID wird protokolliert, und der Eintrag wird übersprungen.

Die Brücke für Welttransmutation nimmt Blockzustände für `input`, `output` und `alt`, geschrieben als Blockname mit optionalen Eigenschaften in eckigen Klammern, wie in `minecraft:stone[variant=granite]`. `output` ist, was eine normale Nutzung ergibt, und `alt`, das weggelassen werden kann, ist, was eine Nutzung beim Schleichen ergibt.

Ein Randomizer-Eintrag wird über seine Entity-Registry-ID entfernt, mit einer Raute davor, etwa `"input": "#minecraft:zombie"` bei der Mobs-Brücke oder `"input": "#minecraft:pig"` bei der Brücke für friedliche Mobs.

### Random Things

Die Random-Things-Brücken laden nur, wenn Random Things installiert ist.

```json
{
  "bridge": "randomthings:anvil",
  "add": [
    { "first": "minecraft:iron_ingot", "second": "minecraft:redstone", "output": "minecraft:dirt", "cost": 5 }
  ]
}
```

| Brücke                 | Schlüssel                           |
| ---------------------- | ----------------------------------- |
| `randomthings:anvil`   | `first`, `second`, `output`, `cost` |
| `randomthings:imbuing` | `main`, `inputs`, `output`          |

`randomthings:anvil` nimmt `first` und `second` als Items oder Ore-Namen und `output` als ein Item. `cost` ist Pflicht und eine ganze Zahl ab 1. Für jedes Paar von Stapeln, die von `first` und `second` getroffen werden, wird ein Rezept hinzugefügt.

`randomthings:imbuing` nimmt `main` als ein Item oder einen Ore-Namen, `inputs` als Liste von genau 3 verschiedenen Items oder Ore-Namen und `output` als ein Item. Eine Liste, die nicht genau 3 verschiedene Einträge hat, wird abgelehnt. Für jede Kombination aus den getroffenen Stapeln von `main` und den drei Eingaben wird ein Rezept hinzugefügt.

### Roots

Die Roots-Brücken laden nur, wenn Roots installiert ist.

```json
{
  "bridge": "roots:mortar",
  "add": [
    { "name": "grit", "output": "minecraft:sand", "inputs": ["minecraft:gravel"], "red1": 0.5, "generate": true }
  ]
}
```

| Brücke                      | Schlüssel                                                                                                                                                                                                                                               |
| --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `roots:animal_harvest`      | `name?` (Text), `entity` (ID eines lebenden Entitys)                                                                                                                                                                                                    |
| `roots:animal_harvest_fish` | `name?` (Text), `output` (Item), `weight` (ganze Zahl, 1 oder mehr)                                                                                                                                                                                     |
| `roots:bark_carving`        | `name?` (Text), `input` (Block-Item), `output` (Item)                                                                                                                                                                                                   |
| `roots:chrysopoeia`         | `name?` (Text), `input` (Item), `output` (Item)                                                                                                                                                                                                         |
| `roots:fey_crafter`         | `name?` (Text), `output` (Item), `xp?` (ganze Zahl, 0 oder mehr), `inputs` (genau 5 Items oder #ore)                                                                                                                                                    |
| `roots:flower_generation`   | `name?` (Text), `flower` (Blockzustand), `allowedSoils?` (0 bis 64 Items oder #ore)                                                                                                                                                                     |
| `roots:life_essence`        | `entity` (ID eines lebenden Entitys)                                                                                                                                                                                                                    |
| `roots:modifiers`           | `modifier?` (Modifier-ID), `spell?` (Zaubername), `disable_all?` (true oder false); genau einer der drei                                                                                                                                                |
| `roots:mortar`              | `name?` (Text), `output` (Item), `inputs` (1 bis 5 Items oder #ore), `red1?`, `green1?`, `blue1?`, `red2?`, `green2?`, `blue2?` (Dezimalzahl, 0 bis 1), `generate?` (true oder false)                                                                   |
| `roots:moss`                | `input` (Block-Item), `output` (Block-Item)                                                                                                                                                                                                             |
| `roots:pacifist`            | `name?` (Text), `entity` (Entity-ID)                                                                                                                                                                                                                    |
| `roots:pyre`                | `name?` (Text), `output` (Item), `xp?` (ganze Zahl, 0 oder mehr), `inputs` (genau 5 Items oder #ore), `burnTime?` (ganze Zahl, 0 oder mehr)                                                                                                             |
| `roots:rituals`             | `ritual?` (Ritualname), `recipe?` (genau 5 Items oder #ore), `disabled?` (true oder false), `properties?` (Objekt), `disable_all?` (true oder false); `disable_all` steht allein                                                                        |
| `roots:runic_shear_block`   | `name?` (Text), `state` (Blockzustand), `replacement` (Blockzustand), `output` (Item), `display?` (Item)                                                                                                                                                |
| `roots:runic_shear_entity`  | `name?` (Text), `entity` (ID eines lebenden Entitys), `output` (Item), `cooldown?` (ganze Zahl, 0 oder mehr)                                                                                                                                            |
| `roots:spells`              | `spell?` (Zaubername), `recipe?` (1 bis 5 Items oder #ore), `disabled?` (true oder false), `properties?` (Objekt), `sound?` (Objekt), `costs?` (Objekt), `clear_costs?` (true oder false), `disable_all?` (true oder false); `disable_all` steht allein |
| `roots:summon_creature`     | `name?` (Text), `entity` (ID eines lebenden Entitys), `inputs` (1 bis 10 Items oder #ore)                                                                                                                                                               |
| `roots:transmutation`       | `name?` (Text), `start` (Blockzustand), `state?` (Blockzustand), `output?` (Item); genau eins von `state` und `output`                                                                                                                                  |

Jede Brücke nimmt `name` als Text. Ein Name ohne Doppelpunkt kommt in den Namensraum `roots`, daher ist `grit` gleich `roots:grit`. Ein Name mit Doppelpunkt wird so verwendet, wie er geschrieben ist. Ohne `name` schreibt der Adapter `roots:rdpl_<machine>_<N>`, wobei N die erste Zahl ab 1 ist, deren ID nicht in der laufenden Rezeptliste steht. Ein leerer Name oder einer, der kein Text ist, wird abgelehnt. Die Brücken `modifiers`, `life_essence`, `moss`, `rituals` und `spells` haben keinen Schlüssel `name`.

Optionale Schlüssel haben folgende Standardwerte. `xp` ist 0. `allowedSoils` ist eine leere Liste. Die Mörser-Farben `red1` bis `blue2` sind 1.0. `generate` ist true. `burnTime` ist 200. `cooldown` ist 0. Bei `sound` ist `enabled` true und `volume` 1.0. Die übrigen optionalen Schlüssel haben keinen Standardwert: Fehlt einer, ändert sich nichts.

Bereiche: `weight` läuft von 1 bis 2147483647. `xp`, `burnTime` und `cooldown` laufen von 0 bis 2147483647. Mörser-Farben laufen von 0 bis 1. `allowedSoils` hält 0 bis 64 Items. `inputs` hält 1 bis 10 bei `summon_creature`, 1 bis 5 bei `mortar` und genau 5 bei `fey_crafter` und `pyre`. `recipe` hält 1 bis 5 bei `spells` und genau 5 bei `rituals`. Eine Zahl, die keine ganze Zahl ist, wird abgelehnt.

Bei `generate` true und einer Eingabe legt `mortar` fünf Rezepte an, `<name>_1` bis `<name>_5`, die jeweils so viele Kopien der Eingabe enthalten und die Ausgabemenge mal diese Zahl ergeben. Jede andere Anzahl an Eingaben oder `generate` false legt ein Rezept unter `name` an. Das Entfernen des Basisnamens entfernt alle fünf. Der erzeugte Name betrachtet einen Basisnamen als belegt, wenn `<name>_1` existiert.

Ein Eintrag wird abgelehnt, protokolliert und übersprungen, wenn ein Pflichtschlüssel fehlt oder den falschen Typ hat, eine Zahl außerhalb des Bereichs oder keine ganze Zahl ist, ein Item, ein Blockzustand, eine Entity, ein Modifier, ein Zauber oder ein Kraut unbekannt ist, eine Entity dort nicht lebend ist, wo die Tabelle lebend verlangt, eine Liste die falsche Anzahl hat, `disable_all` oder `clear_costs` nicht true oder false ist, `generate` nicht true oder false ist, `sound` kein Objekt ist, `costs` kein Objekt ist oder ein unbekanntes Kraut nennt, `modifiers` nicht genau einen seiner Schlüssel hat, `transmutation` beide oder keines von `state` und `output` hat, oder ein `runic_shear_block` kein `display` hat und kein Item zu seinem Zustand passt. Roots lehnt bei `summon_creature` einen doppelten Namen, eine doppelte Klasse oder eine doppelte Zutatenliste als fehlgeschlagenes Hinzufügen ab. Ein unbekannter Schlüssel wird als Warnung protokolliert und ignoriert.

Eine Modifier-ID ohne Doppelpunkt wird als `roots:<id>` gelesen. Ein Zaubername ohne Doppelpunkt wird als `roots:spell_<name>` gelesen, es sei denn, er beginnt schon mit `spell_`. `spell` in `modifiers` deaktiviert jeden Modifier, den der Zauber auflistet. `disable_all` auf true in `modifiers` deaktiviert jeden registrierten Modifier. Bei `spells` deaktiviert `disable_all` auf true jeden Zauber, und bei `rituals` jedes Ritual, das außerdem ein leeres Rezept erhält. Auf false gesetzt bewirkt es nichts. Bei `spells` leert `clear_costs` auf true die Kostentabelle, bevor `costs` angewendet wird, und `costs` ordnet einem Krautnamen eine Menge zu, wobei ein führendes `roots:` aus dem Namen entfernt wird. `properties` ist ein Objekt aus Eigenschaftsname und Wert; eine unbekannte Eigenschaft oder ein Wert, der nicht passt, wird protokolliert und übersprungen. Modifier-Kosten haben keine JSON-Form.

Ein Entfernungs-Eintrag trifft, was jede Brücke anzeigt. Der Rezeptname ist einer davon auf jeder Brücke außer `life_essence`, `moss`, `modifiers`, `spells` und `rituals`. `mortar` zeigt außerdem seinen Basisnamen, den Namen ohne `_1` bis `_5`. `runic_shear_block`, `runic_shear_entity` und `transmutation` entfernen über den Namen als `#<name>`. Andere angezeigte Werte sind der Entity-Klassenname und die Entity-ID bei `animal_harvest` und `pacifist`, die Entity-ID bei `life_essence` und `runic_shear_entity`, die Zutatenlisten bei `fey_crafter`, `pyre`, `mortar` und `summon_creature`, die Modifier-ID bei `modifiers`, die Eingabe- und Ausgabestapel bei `moss`, die Bodenarten und der Blockname der Blume bei `flower_generation`, und das Anzeige-Item sowie die passenden Items bei `runic_shear_block`. `spells` und `rituals` zeigen weder Eingabe noch Ausgabe, daher kann ein Entfernungs-Eintrag keinen davon wählen.

Jedes Neuladen macht die Änderungen der Brücke rückgängig und wendet das Pack erneut an. `pacifist` und `summon_creature` bauen nach jeder Änderung ihre Roots-Klassenzuordnungen neu auf, `moss` baut seine Blockzuordnungen neu auf, `runic_shear_entity` leert die von Roots erzeugten Entity-Rezepte, und `animal_harvest` aktualisiert den Cache von Roots.

### Rustic

Die Rustic-Brücken laden nur, wenn Rustic installiert ist.

```json
{
  "bridge": "rustic:alchemy",
  "add": [
    { "inputs": ["minecraft:gold_ingot"], "output": "minecraft:gold_nugget", "fluid": "water", "amount": 125, "time": 400, "advanced": false }
  ]
}
```

| Brücke                     | Schlüssel                                                                                         |
| -------------------------- | ------------------------------------------------------------------------------------------------- |
| `rustic:alchemy`           | `inputs`, `output?`, `effect?`, `fluid?`, `amount?`, `time?`, `advanced?`, `modifier?`, `bottle?` |
| `rustic:brewing_barrel`    | `output`, `input`                                                                                 |
| `rustic:crushing_tub`      | `input`, `fluid`, `amount`, `byproduct?`                                                          |
| `rustic:evaporating_basin` | `fluid`, `amount`, `output`, `time?`                                                              |

`rustic:alchemy` nimmt `inputs` als Liste von einem oder mehr Items oder Ore-Namen, mit höchstens 2 Einträgen, wenn `advanced` false ist, und höchstens 3, wenn es true ist. Genau eines von `output` und `effect` ist Pflicht. Ein `effect`-Objekt enthält `id` (eine registrierte Trank-ID), `duration` und `amplifier`, und das Ergebnis ist ein Rustic-Elixier mit diesem Effekt. Ein `modifier` braucht `advanced` auf true, und ein `modifier` oder `bottle`, das kein Item oder Ore-Name ist, wird abgelehnt. `fluid` ist standardmäßig `water`; `amount` ist standardmäßig 125 und muss eine ganze Zahl ab 1 sein. `time` ist standardmäßig 400 und muss eine ganze Zahl ab 1 sein. Wie viele von jeder Eingabe das Rezept braucht, ergibt sich aus der Anzahl dieser Eingabe, daher nimmt `minecraft:gold_ingot 0*2` zwei; ein Ore-Name nimmt eins. `advanced` ist standardmäßig false.

`rustic:crushing_tub` nimmt `input` als ein Item oder einen Ore-Namen, und `fluid` ist Pflicht und hat keinen Standardwert. `amount` ist Pflicht, eine ganze Zahl ab 1. `byproduct` ist ein optionales Item. Für jeden Stapel, den die Eingabe trifft, wird ein Rezept hinzugefügt.

`rustic:evaporating_basin` nimmt `fluid` (das Eingabe-Fluid, Pflicht) und `amount` (Pflicht, eine ganze Zahl ab 1). `output` ist ein Item. `time` ist eine ganze Zahl ab 1 und ist standardmäßig die Fluidmenge `amount`.

`rustic:brewing_barrel` wird über die generische Klassenbrücke gelesen, nicht über einen Adapter, daher werden Standardwerte und Ablehnungen hier nicht genannt.

### Silent's Gems

Die Silent's-Gems-Brücke lädt nur, wenn Silent's Gems installiert ist.

```json
{
  "bridge": "silentgems:chaos_altar",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "cost": 10, "catalyst": "minecraft:nether_star" }
  ]
}
```

| Brücke                   | Schlüssel                              |
| ------------------------ | -------------------------------------- |
| `silentgems:chaos_altar` | `output`, `cost`, `catalyst?`, `input` |

`output` ist ein Item. `cost` ist Pflicht, eine ganze Zahl ab 1. `catalyst` ist ein optionales Item. `input` ist ein Item oder ein Ore-Name, und für jeden Stapel, den er trifft, wird ein Rezept hinzugefügt. Ein fehlendes, nicht lesbares oder leeres `input` wird protokolliert, und der Eintrag wird nicht hinzugefügt.

Ein Rezept mit Katalysator antwortet außerdem auf die Entfernungs-Selektoren `#catalyst:<id>` und `#catalyst:<id>:<meta>`, wobei `<id>` der Registername des Katalysator-Items und `<meta>` sein Metadatenwert ist.

### Tech Reborn

Die Tech-Reborn-Brücken laden nur, wenn Tech Reborn installiert ist.

```json
{
  "bridge": "techreborn:alloy_smelter",
  "add": [
    { "input": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": ["minecraft:dirt"], "time": 200, "perTick": 20 }
  ]
}
```

| Brücke                                                                                                                                                                                                                                                                                     | Schlüssel                                                                                                          |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------ |
| `techreborn:alloy_smelter`, `techreborn:assembling_machine`, `techreborn:centrifuge`, `techreborn:chemical_reactor`, `techreborn:compressor`, `techreborn:extractor`, `techreborn:grinder`, `techreborn:plate_bending_machine`, `techreborn:solid_canning_machine`, `techreborn:wire_mill` | `input`, `output`, `time`, `perTick` (ganze Zahlen)                                                                |
| `techreborn:implosion_compressor`, `techreborn:vacuum_freezer`                                                                                                                                                                                                                             | `input`, `output`, `time?`, `perTick?`                                                                             |
| `techreborn:blast_furnace`                                                                                                                                                                                                                                                                 | `input`, `output`, `time?`, `perTick?`, `neededHeat?`                                                              |
| `techreborn:distillation_tower`, `techreborn:industrial_electrolyzer`                                                                                                                                                                                                                      | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                                 |
| `techreborn:industrial_grinder`, `techreborn:industrial_sawmill`                                                                                                                                                                                                                           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                                   |
| `techreborn:scrapbox`                                                                                                                                                                                                                                                                      | `output`, `time?`, `perTick?`                                                                                      |
| `techreborn:fluid_replicator`                                                                                                                                                                                                                                                              | `fluidOutput`, `matter?`, `time?`, `perTick?`                                                                      |
| `techreborn:fusion_reactor`                                                                                                                                                                                                                                                                | `input`, `output`, `start?`, `time?`, `perTick?`, `size?`                                                          |
| `techreborn:fuel_diesel_generator`, `techreborn:fuel_gas_turbine`, `techreborn:fuel_plasma_generator`, `techreborn:fuel_semi_fluid_generator`, `techreborn:fuel_thermal_generator`                                                                                                         | `fluidInput`, `energy`, `perTick` (Zahlen über null)                                                               |
| `techreborn:rolling_machine`                                                                                                                                                                                                                                                               | `pattern` und `key` oder `ingredients` (ein Crafting-Raster), `output` (ein Stapel), `mirrored?` (true oder false) |

Die Listen `input` und `output` haben diese Anzahlen. Bei alloy_smelter, assembling_machine, chemical_reactor und solid_canning_machine nimmt `input` genau 2 Einträge und `output` 1. Bei centrifuge nimmt `input` 1 bis 2 Einträge und `output` 1 bis 4. Bei compressor, extractor, grinder, plate_bending_machine und wire_mill nehmen beide 1 Eintrag (`output` 1). Bei den Maschinen im alten Stil nimmt `input` 1 bis 2 Einträge bei blast_furnace, distillation_tower, implosion_compressor und industrial_electrolyzer, und 1 Eintrag bei industrial_grinder, industrial_sawmill und vacuum_freezer; scrapbox hat kein `input`. `output` nimmt 1 bis 2 Einträge bei blast_furnace und implosion_compressor, 1 bis 4 bei distillation_tower, industrial_electrolyzer und industrial_grinder, 1 bis 3 bei industrial_sawmill, und 1 bei vacuum_freezer und scrapbox. Eine Liste außerhalb ihrer Anzahl wird abgelehnt.

Items in `input` und `output` werden als Item-Texte gelesen. Bei der ersten Gruppe kann ein `input`-Text auch mit `fluid:` beginnen, was eine Fluid-Eingabe macht; ein Text mit `#` ist ein Ore-Name mit optionalem `*count`, und eine Anzahl muss über null liegen. Ein Ore-Name ohne Items wird abgelehnt. Ein Fluid-Text ist ein registrierter Fluid-Name mit optionalem `*amount`, und ein unbekanntes Fluid wird abgelehnt. Wird ein nackter Fluid-Name nicht aufgelöst, wird er bei jedem Schlüssel, der einen Fluid-Text nimmt, noch einmal im Namensraum `techreborn:` versucht.

`time` und `perTick` der ersten Gruppe sind Pflicht und ganze Zahlen ab 1. Bei den Maschinen im alten Stil ist `time` standardmäßig 0 und `perTick` ebenfalls 0, außer bei blast_furnace, wo `perTick` standardmäßig 128 ist. `neededHeat` ist standardmäßig 0. `oreDict` ist ein Wahrheitswert und standardmäßig false. `fluidInput` ist bei industrial_grinder und industrial_sawmill Pflicht; ein Fluid-Text ohne `*amount` ergibt 1000.

`fluidOutput` bei fluid_replicator ist Pflicht und nimmt denselben Fluid-Text, mit 1000 als Menge, wenn keine angegeben ist. `matter`, `time` und `perTick` sind standardmäßig 0 und sind ganze Zahlen ab 0.

Bei fusion_reactor nimmt `input` genau 2 Einträge (oben und unten), und `output` ist ein Item. `start`, `time` und `perTick` sind standardmäßig 0, und `size` ist standardmäßig 0 mit einem Bereich von 0 bis 50. Für jedes Paar passender oberer und unterer Stapel wird ein Rezept hinzugefügt.

Die Brennstoff-Generatoren nehmen `fluidInput` (Pflicht, 1000 als Menge, wenn kein `*amount` angegeben ist), `energy` und `perTick`. Beide Zahlen sind Pflicht, dürfen Dezimalzahlen sein und müssen über null liegen. Sie haben keinen `output` und keine Item-Eingaben.

Ein Schlüssel, den der Adapter nicht liest, wird abgelehnt.

Die Walzmaschine nimmt die gemeinsamen Schlüssel des Werkbanks: `pattern` und `key` für ein geformtes Rezept oder `ingredients` für ein ungeformtes, dazu `output` und `mirrored`. Das Rezept ist nicht gestaffelt, und `mirrored` ist standardmäßig false. Jedes Rezept wird als `rdpl:rolling_<n>` eingetragen, wobei `n` bei der Anzahl der Rezepte beginnt, die schon in der Maschine stehen, und über jeden belegten Namen hinaus zählt. Ein Walzrezept wird über den Namen entfernt, mit einer Entfernungs-Eingabe `#<name>`, etwa `#rdpl:rolling_0`. Ein entferntes Rezept ohne gemerkten Namen wird beim Wiederherstellen der Brücke als neues Rezept wieder eingetragen.

### Thaumcraft

Die Thaumcraft-Brücken laden nur, wenn Thaumcraft installiert ist.

```json
{
  "bridge": "thaumcraft:arcane_shaped",
  "add": [
    { "output": "minecraft:diamond", "pattern": ["AB", "BA"], "key": { "A": "minecraft:iron_ingot", "B": "minecraft:stick" }, "vis": 10, "crystals": { "ignis": 5 }, "research": "EXAMPLE", "name": "example_recipe" }
  ]
}
```

| Brücke                          | Schlüssel                                                                                               |
| ------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `thaumcraft:arcane_shaped`      | `output`, `pattern`, `mirrored?`, `key?`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`         |
| `thaumcraft:arcane_shapeless`   | `output`, `inputs`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                               |
| `thaumcraft:aspect`             | `tag`, `chatColor?`, `blend?`, `components?`, `image?`                                                  |
| `thaumcraft:crucible`           | `output`, `catalyst`, `aspects`, `research?`, `name?`                                                   |
| `thaumcraft:dust_trigger_block` | `research`, `block`, `output`                                                                           |
| `thaumcraft:dust_trigger_ore`   | `research`, `ore`, `output`                                                                             |
| `thaumcraft:entity_aspects`     | `entity`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:infusion`           | `output`, `instability?`, `aspects?`, `main`, `inputs`, `research?`, `name?`                            |
| `thaumcraft:loot_bag_common`    | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_rare`      | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_uncommon`  | `item`, `weight`                                                                                        |
| `thaumcraft:object_aspects`     | `object`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:research_category`  | `key`, `researchKey?`, `formula?`, `icon`, `background`, `background2?`, `location?`                    |
| `thaumcraft:scannable`          | `item?`, `block?`, `entity?`, `material?`, `enchantment?`, `potion?`, `inherited?`, `nbt?`, `research?` |
| `thaumcraft:smelting_bonus`     | `input`, `output`, `chance?`                                                                            |
| `thaumcraft:warp`               | `item`, `amount`                                                                                        |

Aspektmengen in `aspects`, `crystals` und `formula` sind Objekte aus Aspektname und ganzer Zahl. Kristall- und Infusionsmengen sind mindestens 1. Bei `entity_aspects` und `object_aspects` entfernt eine Menge von 0 diesen Aspekt.

Bei den arkanen Brücken ist `vis` eine ganze Zahl ab null und standardmäßig 0. `crystals` ist optional. `research` ist standardmäßig ein leerer Forschungsschlüssel. `mirrored` ist bei `arcane_shaped` standardmäßig false; `arcane_shapeless` hat keinen Schlüssel `mirrored`.

`replace` ist bei den arkanen Brücken optional. Der Wert `output` entfernt jedes Rezept desselben Brückentyps mit demselben Ausgabe-Item, sodass geformte nur geformte ersetzen, und der Wert `name` entfernt das Rezept mit dem angegebenen `name`. Jeder andere Wert wird abgelehnt, und `name` als Wert braucht einen `name` am Eintrag. Ein angegebener `name`, der schon registriert ist, wird abgelehnt. Ein Name ohne Doppelpunkt kommt in den Namensraum `rdpl`. Ohne Namen ist das Rezept `rdpl:arcane_shaped_<namespace>_<path>` oder `rdpl:arcane_shapeless_<namespace>_<path>` des Ausgabe-Items, wobei `_2`, `_3` und so weiter angehängt werden, solange der Name belegt ist. Das Entfernen trifft auch den Registernamen eines Rezepts, geschrieben als `#<registry name>`.

Ein Item-Text darf nach seiner Meta SNBT tragen, als `mod:item meta {snbt}`. Das funktioniert in `key`-Einträgen und in `inputs`. Ein Ore-Name (einer, der mit `#` beginnt) kann kein SNBT tragen und wird abgelehnt.

Bei `aspect` ist `tag` der Aspektname in Kleinbuchstaben, und er darf nicht schon registriert sein. `chatColor` ist eine ganze Zahl von 0 bis 16777215 (0xFFFFFF) und standardmäßig 0. `blend` ist eine ganze Zahl ab null und standardmäßig 1. `components` nennt genau zwei Aspekte oder wird weggelassen. `image` ist ein Ressourcenpfad. Ein neuer Aspekttyp übersteht ein Neuladen.

Bei `crucible` ist `catalyst` ein Item oder ein Ore-Name. `aspects` ist Pflicht und muss ein nicht leeres Objekt aus Aspektmengen sein. `research` ist standardmäßig leer. `name` ist optional. Ohne Namen nimmt das Rezept den Anzeigenamen seiner Ausgabe als Schlüssel, ohne Namensraum `rdpl`, sodass sich zwei Schmelztiegel-Rezepte mit gleichem Ausgabenamen gegenseitig überschreiben. Ein Name, den schon ein Rezept anderer Art hält, wird abgelehnt.

Bei den Staub-Auslöser-Brücken sind `research`, `block` oder `ore` und `output` Pflicht. `ore` nimmt einen Ore-Namen. Das Entfernen liest nur die Ausgabe.

Bei den Beutel-Brücken sind `item` und `weight` Pflicht. `weight` ist eine ganze Zahl. Jeder Beutel hat seine eigene Liste, und das Entfernen liest nur das Item.

Bei `entity_aspects` ist `entity` Pflicht und muss eine registrierte Entity-ID sein. `strip` ist standardmäßig false; ist es true, werden die vorhandenen Aspekte der Entity geleert, bevor `aspects` angewendet wird. `aspects` darf nur mit `strip` weggelassen werden, da die Datei einen Eintrag ohne beides ablehnt. Einer noch nicht gescannten Entity eine Menge von 0 zu geben, fügt einen Tag mit Menge 0 hinzu. Beim Entfernen werden der Entity-Name oder ihre Registry-ID akzeptiert.

Bei `object_aspects` ist `object` ein Item oder ein Ore-Name, der mindestens ein Item trifft, und die Aspekte gelten für jedes passende Item. Ein Objekt, das kein Item trifft, wird abgelehnt. `strip` und `aspects` funktionieren wie bei `entity_aspects`.

Bei `infusion` sind `output`, `main` und `inputs` Pflicht. `main` ist ein Item oder ein Ore-Name, und `inputs` ist eine nicht leere Liste aus Items oder Ore-Namen. `instability` ist eine ganze Zahl, standardmäßig 0; ein negativer Wert wird auf 0 gesetzt. `aspects` ist optional. `research` ist standardmäßig leer. Ein angegebener `name` bekommt den Namensraum `rdpl`, wenn er keinen Doppelpunkt hat; ohne Namen ist das Rezept `rdpl:<namespace>_<path>` der Ausgabe, mit `_2` und so weiter, solange der Name belegt ist. Ein Name, den ein Rezept anderer Art hält, wird abgelehnt. Beim Entfernen kann das Hauptitem oder jede aufgelistete Eingabe genannt werden.

`research_category` nimmt entweder eine Kategorie oder einen `location`. Eine Kategorie braucht `key`, `icon` und `background`, und sie darf `researchKey` (standardmäßig leer), `formula` (Aspektmengen) und `background2` als Überlagerung nehmen. Ein `location` ist ein Ressourcenpfad, der allein steht, ohne anderen Schlüssel im Eintrag; er registriert einen Forschungsort und liest die Forschung neu ein. Ein Forschungsort übersteht ein Neuladen.

`scannable` nimmt genau eines von `item`, `block`, `entity`, `material`, `enchantment` oder `potion`. `item` ist ein Item-Stapel. `block`, `entity`, `enchantment` und `potion` sind registrierte IDs, und `material` ist ein Materialname; ein unbekannter Materialname wird abgelehnt. `entity` und `material` brauchen einen Schlüssel `research`. `enchantment` und `potion` lehnen einen Schlüssel `research` ab, da ihre Forschung aus ihren Namen kommt. `item` nimmt ein optionales `research`, und ebenso `block`, wo ein leerer Wert den Registernamen des Blocks verwendet. `inherited` und `nbt` gelten nur für `entity`; `inherited` ist standardmäßig false, und `nbt` ist ein Objekt aus Tag-Name zu Text, `true` oder `false` oder einer ganzen Zahl. Ein `true` oder `false` trifft einen Byte-Tag und eine ganze Zahl einen Int-Tag, sodass Tags anderer Typen nie treffen. Beim Entfernen trifft ein Item über seinen Stapel und eine Entity über ihre Registry-ID.

Bei `smelting_bonus` ist `input` ein Item oder ein Ore-Name (mit `#` am Anfang), der Items hat; eine mit `|` getrennte Liste wird abgelehnt. `output` ist ein Item. `chance` ist eine Zahl, die standardmäßig 0.33 ist; eine negative Zahl wird zu 0.33. Das Entfernen trifft `input` auf die Eingabe und `output` auf die Ausgabe.

Bei `warp` ist `item` ein Item-Stapel und `amount` eine ganze Zahl ab null; der Warp wird diesem Item und seiner Meta hinzugefügt. Das Entfernen trifft das Item und seine Meta.

### Tinkers' Complement

Die Tinkers'-Complement-Brücken laden nur, wenn Tinkers' Complement installiert ist.

```json
{
  "bridge": "tcomplement:high_oven_mixing",
  "add": [
    { "input": "water", "input_amount": 500, "output": "iron", "output_amount": 500, "time": 100, "oxidizer": "minecraft:coal", "oxidizer_chance": 10 }
  ]
}
```

| Brücke                          | Schlüssel                                                                                                                                                                    |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tcomplement:high_oven`         | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:high_oven_fuel`    | `input`, `time?`, `rate?`                                                                                                                                                    |
| `tcomplement:high_oven_heating` | `input`, `output`, `temperature?`, `time?`                                                                                                                                   |
| `tcomplement:high_oven_mixing`  | `input`, `input_amount`, `output`, `output_amount`, `temperature?`, `time?`, `oxidizer?`, `oxidizer_chance?`, `reducer?`, `reducer_chance?`, `purifier?`, `purifier_chance?` |
| `tcomplement:melter`            | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:melter_blacklist`  | `input`                                                                                                                                                                      |

`input` bei Schmelzer, Hochofen und Sperrliste ist ein Item oder ein Ore-Name mit `#` am Anfang. Ein Ore-Name trifft jedes Item, das das Ore-Dictionary dafür auflistet. `input` bei der Brennstoff-Brücke ist dieselbe Art Item oder Ore-Name.

`amount` bei Schmelzer und Hochofen ist eine ganze Zahl ab 1 und ist Pflicht. `output` ist dort ein Fluid-Name.

Bei der Heiz-Brücke sind `input` und `output` Fluid-Text, also ein Name mit optionaler Menge. Die Menge ist standardmäßig 1000.

`temperature` ist optional, standardmäßig 0, was als 300 gespeichert wird. Ein angegebener Wert wird als Wert plus 300 gespeichert, daher nimmt er -299 und höher. Bei Schmelzer und Hochofen wird ein gespeichertes Ergebnis unter 1 abgelehnt.

`time` ist optional, eine ganze Zahl ab 1. Ist es angegeben, bestimmt `time` die Temperatur, die aus der Temperatur des Ausgabe-Fluids errechnet wird, und `temperature` wird nicht gelesen. Bei der Misch-Brücke nutzt die errechnete Temperatur das heißere der Eingabe- und Ausgabe-Fluids. Der Adapter prüft bei der Heiz- und der Misch-Brücke nicht auf einen Wert unter 1.

`time` und `rate` bei der Brennstoff-Brücke sind ganze Zahlen ab 1, jeweils standardmäßig 1.

`input_amount` und `output_amount` bei der Misch-Brücke sind ganze Zahlen ab 1 und Pflicht. `input` und `output` sind dort Fluid-Namen.

Die Misch-Brücke braucht mindestens eines von `oxidizer`, `reducer` oder `purifier`. Jeder nimmt ein Item oder einen Ore-Namen. Sein `_chance`-Schlüssel ist eine ganze Zahl von 0 bis 100, standardmäßig 0.

Jeder abgelehnte Eintrag wird mit seinem Grund protokolliert und übersprungen.

Entfernungs-Selektoren sind `input` und `output`. Schmelzer und Hochofen treffen ihre Eingabe-Items und ihren Ausgabe-Fluidnamen. Die Heiz-Brücke trifft ihre Fluidnamen. Die Brennstoff- und Sperrlisten-Brücken treffen nur `input`. Die Misch-Brücke trifft ihr Eingabe-Fluid, ihre Zusatz-Items und ihr Ausgabe-Fluid.

Die Misch-Brücke nimmt außerdem `#oxidizer:<modid:item>[:meta]`, `#reducer:<modid:item>[:meta]` und `#purifier:<modid:item>[:meta]` in `input`. Der Teil `:meta` entfällt bei Platzhalter-Metadaten.

Das Entfernen oder Wiederherstellen eines Misch-Rezepts, das diese Brücke hinzugefügt hat, nimmt auch seine Zusatz-Treffer aus dem globalen Zusatz-Pool heraus oder legt sie dorthin zurück. Ein Pack-Entfernen eines Basis-Misch-Rezepts lässt den Pool unberührt.

### Woot

Die Woot-Brücken laden nur, wenn Woot installiert ist.

```json
{
  "bridge": "woot:anvil",
  "add": [
    { "inputs": ["minecraft:iron_ingot"], "base": "minecraft:anvil", "output": "minecraft:diamond", "preserveBase": false }
  ]
}
```

Eine globale Einstellung bei `woot:mob_config` hat keinen `name` und keinen `tag`, und das Standard-Spawn-Rezept bei `woot:spawning` ist mit `default` markiert:

```json
{ "bridge": "woot:mob_config", "add": [ { "key": "spawn_ticks", "value": 100 } ] }
```

```json
{ "bridge": "woot:spawning", "add": [ { "default": true, "items": ["minecraft:gold_ingot"], "fluids": ["water 1000"] } ] }
```

| Brücke            | Schlüssel                                        |
| ----------------- | ------------------------------------------------ |
| `woot:anvil`      | `output`, `base`, `inputs`, `preserveBase?`      |
| `woot:drops`      | `name`, `tag?`, `output`, `chance`, `size`       |
| `woot:mob_config` | `name?`, `tag?`, `value`, `key`                  |
| `woot:policy`     | `list`, `value`, `tag?`                          |
| `woot:spawning`   | `default?`, `name?`, `tag?`, `items?`, `fluids?` |

`preserveBase` ist standardmäßig false. `inputs` ist eine Liste von einem oder mehr Items oder Ore-Namen; je Eintrag wird der erste passende Stapel verwendet. `base` muss die Stapelgröße 1 haben. Entfernen trifft das Basis-Item. Zutaten lassen sich nicht über ihre Eingabe entfernen.

`name` ist ein Registername einer Entity und ist bei `drops` Pflicht. `tag` ist optional. Bei `drops` sind `chance` und `size` jeweils eine Liste aus genau vier ganzen Zahlen ab null; jede andere Form wird abgelehnt. Entfernen trifft den Mob-Namen.

Bei `mob_config` ist `key` ein Woot-Konfigurationsschlüssel-Name in beliebiger Schreibweise; er wird in Großbuchstaben verglichen und muss ein bekannter Woot-Konfigurationsschlüssel sein, sonst wird der Eintrag abgelehnt. `value` ist eine ganze Zahl. Mit `name` setzt der Eintrag den Wert dieses Mobs, und `name` ist dann Pflicht. Ohne `name` und ohne `tag` setzt er den globalen Wert des Schlüssels. Die Eingaben eines Eintrags sind sein vollständiger gespeicherter Schlüssel und, wenn dieser Schlüssel einen Doppelpunkt hat, der Schlüssel vor dem letzten Doppelpunkt und der Schlüssel danach. Wird eine globale Einstellung aus dem Pack genommen und neu geladen, kommt der eigene Wert von Woot zurück, oder der Schlüssel wird verworfen, wenn der Mod keinen hatte. Setzen zwei Einträge denselben Schlüssel, kehrt der ursprüngliche Wert erst zurück, wenn beide weg sind.

`list` bei `policy` muss einer von `entity_mod_blacklist`, `entity_blacklist`, `item_mod_blacklist`, `item_blacklist`, `entity_whitelist` oder `generate_only_list` sein; jeder andere Name wird abgelehnt, und die Ablehnung nennt die sechs Namen. `value` ist Pflicht. Bei den beiden Mod-Sperrlisten ist es eine Mod-ID, bei `item_blacklist` ein Item, und bei den Entity-Listen und `generate_only_list` ein Entity-Name, wobei `tag` optional ist. Entfernen trifft den Wert, und `output` nennt die Liste, sodass eine Ausgabe das Entfernen auf eine Liste beschränkt.

`items` nimmt bis zu 6 Item- oder Ore-Namen und `fluids` bis zu 6 Fluids; jede Liste wird über 6 abgelehnt. Ein Fluid wird als sein Name mit optionaler Menge geschrieben; die Menge ist standardmäßig 1000 und muss eine Zahl sein. Ein unbekanntes Fluid wird abgelehnt, und ein Item-Text, der kein Item trifft, wird abgelehnt. Ein Rezept je Mob braucht `name`, mit optionalem `tag`. Mit `default` auf true werden `name` und `tag` abgelehnt, und die Items und Fluids werden dem Standard-Spawn-Rezept von Woot hinzugefügt. Wird dieser Eintrag herausgenommen und neu geladen, kehrt das Standardrezept zu dem zurück, was es vorher hielt; Woot liefert es leer aus. Das Entfernen eines Rezepts je Mob trifft den Mob-Namen, jeden Item-Stapel des Rezepts oder eines seiner Fluids.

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
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "regex": ["^tconstruct:.*_pickaxe$"],
  "message": "Join the miners team to craft this",
  "tooltip": "Reserved for the miners team"
}
```

| Schlüssel                   | Pflicht | Wert                    | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| --------------------------- | ------- | ----------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                  | nein    | Liste von Zeichenketten | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                                                                                                                                                                                                                             |
| `advancement`               | nein    | `namespace:path`        | keiner   | Der Fortschritt, den ein Spieler braucht, bevor diese Rezepte hergestellt werden. Eine Sperre braucht ihn oder einen Stand an Team und Punktzahl (`team`, oder `objective` mit `scoreAtLeast`); sind beide gesetzt, braucht der Spieler beides. Eine Datei mit keinem von beiden wird übersprungen, und das Log sagt es                                                                                                                                                                                           |
| `names`                     | nein    | Liste                   | keine    | Rezeptnamen, die zurückgehalten werden. Ein abschließendes `*` passt auf jeden Namen, der mit diesem Text beginnt, etwa `thermalfoundation:*`. Ein einzelnes `*` passt auf jedes Rezept                                                                                                                                                                                                                                                                                                                           |
| `namespaces`                | nein    | Liste                   | keine    | Jedes Rezept dieser Namespaces.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `outputs`                   | nein    | Liste von Itemnamen     | keine    | Jedes Rezept, das eines dieser Items herstellt. Ein Name, der mit `#` beginnt, ist ein Ore-Dictionary-Name und passt auf jedes Rezept, dessen Ergebnis darin liegt.                                                                                                                                                                                                                                                                                                                                               |
| `inputs`                    | nein    | Liste von Itemnamen     | keine    | Jedes Rezept mit einer Zutat, auf die eines dieser Items passt. Ein Name, der mit `#` beginnt, ist ein Ore-Dictionary-Name.                                                                                                                                                                                                                                                                                                                                                                                       |
| `groups`                    | nein    | Liste von Text          | keine    | Jedes Rezept, dessen `group`-Zeichenkette einer dieser Werte ist.                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `regex`                     | nein    | Liste von Text          | keine    | Ein Java-Regex, der auf einen beliebigen Teil des Rezeptnamens passt (gefunden, nicht vollständig passend; mit `^` und `$` verankern).                                                                                                                                                                                                                                                                                                                                                                            |
| `match`                     | nein    | `any` oder `all`        | `any`    | `any`: ein Rezept ist gesperrt, wenn irgendein aufgeführter Schlüssel trifft. `all`: nur wenn jeder aufgeführte Schlüssel trifft; innerhalb eines Schlüssels genügt einer seiner Werte. Jeder andere Wert schreibt eine Logzeile und wählt nichts aus, sodass die Datei übersprungen wird                                                                                                                                                                                                                         |
| `types`                     | nein    | Liste                   | keine    | Auf 1.12.2 benennt er Rezepttypen: `minecraft:crafting` (mit und ohne feste Form), `minecraft:smelting`, eine Brücken-ID wie `ie:crusher` oder ein Muster wie `ie:*`. Mit `match` auf `any` wählt er ganze Typen aus, mit `all` engt er die übrigen Schlüssel auf die genannten Typen ein                                                                                                                                                                                                                         |
| `paths`                     | nein    | Liste                   | keine    | Auf 1.12.2 nicht verfügbar, da dort Zutaten aus dem Rezeptobjekt gelesen werden. Das Log sagt es einmal pro Datei, und der Schlüssel wird ignoriert                                                                                                                                                                                                                                                                                                                                                               |
| `team`, `notTeam`           | nein    | Text oder Liste         | keine    | Das Scoreboard-Team, in dem der Spieler sein muss (eines davon bei einer Liste), oder in dem er nicht sein darf. `anyTeam` (`true`) verlangt, dass der Spieler in irgendeinem Team ist, und `tag` verlangt alle angegebenen Scoreboard-Tags, wie sie mit `/tag` gesetzt werden, damit eine `RdplApi`-Stufe die Sperre öffnen kann                                                                                                                                                                                 |
| `scoreOf`                   | nein    | `player` oder `team`    | `player` | Wessen Zeile `objective` liest: die eigene des Spielers oder die Zeile seines Teams, wo Punkte-Dateien die Team-Summen schreiben                                                                                                                                                                                                                                                                                                                                                                                  |
| `anyTeam`, `tag`            | nein    | Boolean, Liste          | keine    | Siehe Zeile `team`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `objective`, `scoreAtLeast` | nein    | Text, int               | keine    | Die Punktzahl des Spielers im Ziel muss mindestens so hoch sein. Beide werden gebraucht                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `dietAtLeast`               | nein    | ganze Zahl, 1 oder mehr | keine    | Die gemerkten Mahlzeiten des Spielers enthalten mindestens so viele verschiedene Speisen, oder mit `dietCount` `lifetime` jede Speise, die der Spieler je gegessen hat. Braucht eine Datei zur Nahrungsvielfalt, sonst wird sie nie erfüllt                                                                                                                                                                                                                                                                       |
| `dietCount`                 | nein    | `memory`, `lifetime`    | `memory` | Was `dietAtLeast` zählt: die gemerkten Mahlzeiten oder jede verschiedene Speise, die der Spieler je gegessen hat                                                                                                                                                                                                                                                                                                                                                                                                  |
| `data`                      | nein    | Objekt oder Liste       | keine    | Prüfungen auf synchronisierte Daten, die der Spieler erfüllen muss, geschrieben wie das `data` eines Spawn-Gates. Jede Prüfung muss gelten. Eines von `data`, `worn` und `gate` zählt auch als Stand für eine Sperre ohne `advancement`                                                                                                                                                                                                                                                                           |
| `worn`                      | nein    | Itemname                | keine    | Ein Item, das der Spieler in einem Rüstungsslot tragen muss, oder in einem Baubles-Slot, wenn Baubles installiert ist                                                                                                                                                                                                                                                                                                                                                                                             |
| `gate`                      | nein    | Gate-ID                 | keine    | Ein [Gate](06-the-world-2.md#portale-und-tore), das der Spieler freigeschaltet haben muss. Ein Gate, das niemand definiert, öffnet sich nie                                                                                                                                                                                                                                                                                                                                                                       |
| `message`                   | nein    | Text oder `card:<id>`   | keine    | Wird über der Hotbar einem Spieler angezeigt, dessen Crafting diese Sperre blockiert. `card:<id>` zeigt stattdessen diese Karte. Höchstens einmal alle 2 Sekunden pro Spieler und Datei. Eine Sperre ohne diesen Schlüssel blockiert wie bisher stumm                                                                                                                                                                                                                                                             |
| `tooltip`                   | nein    | Text                    | keine    | Eine Zeile, die dem Tooltip eines Items angefügt wird, das diese Datei über `outputs` auswählt, solange das Team des Spielers oder ein Punktestand, den der Client kennt, die Sperre nicht erfüllt. Sperren, die über `names`, `namespaces`, `regex`, `inputs` oder `groups` auswählen, zeigen keinen Tooltip, da ein Tooltip das Item kennt, nicht das Rezept. Mit `match` auf `all` zeigt auch eine Sperre, die `outputs` mit einem anderen Schlüssel aufführt, keinen, obwohl der Craft trotzdem gesperrt ist. |

Ein Spieler ohne den Fortschritt sieht bei einem passenden Rezept einen leeren Ergebnisplatz, an der Werkbank, im 2x2-Raster des Inventars und wenn das Rezeptbuch das Raster füllt; wer ihn hat, craftet wie gewohnt. Öfen, Ambosse und automatische Crafter werden nicht zurückgehalten. Mehrere Dateien addieren sich, und ein Rezept, das auf zwei Dateien passt, braucht beide Fortschritte. Eine Datei, die kein Rezept auswählt, wird übersprungen, und das Log sagt es. Eine Datei, die einen Fortschritt nennt, den kein Pack definiert, sperrt alle, und das Log sagt es beim Serverstart und nach einem Refield. JEI blendet die Crafting-Rezepte, die eine Sperre einem Spieler verwehrt, für ihn aus, solange er sie nicht craften kann, und zeigt sie wieder, sobald die Sperre öffnet; der Server teilt einem Mod-Client mit, welche Rezepte gesperrt sind, ein Vanilla-Client erfährt nichts davon. Eine Datei mit `message` sagt dem Spieler auch, warum.

## Herstellungsregeln

*herstellung, beute und handel*

`<namespace>/craft_rules/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Ändert, was die benannten Crafting-Rezepte herstellen, was sie im Raster zurücklassen und wer sie craften darf, jeweils pro Spieler.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": [
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal" },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1 }
  ],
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

| Schlüssel         | Pflicht | Wert                                      | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ----------------- | ------- | ----------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`        | nein    | Liste von Zeichenketten                   | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `recipes`         | ja      | Objekt                                    | keine    | Die Crafting-Rezepte, die die Regel abdeckt, mit denselben Schlüsseln und `match` wie bei [Rezept-Entfernungen](#rezept-entfernungen). Eine Datei, die kein Rezept auswählt, wird übersprungen, und das Log sagt es                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `when`            | nein    | Objekt                                    | keine    | Was der Crafter erfüllen muss, jeder aufgeführte Schlüssel: dieselben Spielerbedingungen wie bei [Rezeptsperren](#rezeptsperren) (`tag`, `objective` mit `scoreAtLeast`, `gate` und die übrigen), dazu `advancement` und `dimensions` (ein Name wie `minecraft:the_nether` oder eine Liste, von der einer genügt)                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `includeScripted` | nein    | boolean                                   | `false`  | `true`: Diese Datei erreicht auch Rezepte, die Skripte spät hinzufügen. `false`: Sie lässt sie in Ruhe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `result`          | nein    | Objekt                                    | keine    | Änderungen am Ergebnis: `count` (1 oder mehr, nie über dem Stapellimit), `copy` (eine Liste aus `damage`, `enchantments`, `name`, `nbt`) mit `from` (die Zutat, aus der sie stammen: `armor`, `tool`, `weapon`, `book`, ein Item oder ein `#`-Ore-Dictionary-Name, wie bei `transfer`) und `set` (NBT in Textform, das in das Ergebnis gemischt wird)                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `remainders`      | nein    | Objekt                                    | keine    | Was eine Zutat im Raster zurücklässt: entweder ein Objekt, jeder Schlüssel ist ein Itemname oder ein `#`-Ore-Dictionary-Name und jeder Wert das Item, das übrig bleibt, oder eine Liste von Einträgen mit einer `ingredient`, einem Item `returns` und optional einem `slot`, `mode`, `amount`, `damage` und `nbt`, wie die Tabelle nach den Regeln es beschreibt. `slot` ist der nullbasierte Rasterindex, Reihe für Reihe, also der Slot-Index des Handwerksinventars selbst: 0 bis 8 im Werkbank-Raster und 0 bis 3 im 2x2-Inventarraster, Slot 5 gibt es dort also nicht. Der Eintrag gilt dann nur für diesen Slot, ohne `slot` für jeden. Ein Slot außerhalb des Rasters, in dem hergestellt wird, schreibt eine Zeile ins Log mit Regel und Slot, und dieser Eintrag wird ignoriert |
| `ingredients`     | nein    | Liste von Objekten                        | keine    | Was das Raster enthalten muss, damit das Rezept passt. Jeder Eintrag braucht mindestens einen passenden Stapel, und alle müssen gelten. Sonst passt das Rezept für niemanden, auch nicht für Automatisierung, und kein `deny`-Text erscheint. Die Schlüssel der Einträge stehen in der Tabelle nach den Regeln                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `hideInViewer`    | nein    | boolean                                   | `false`  | `true`: Die Rezepte, die diese Datei abdeckt, werden in JEI und HEI vor einem Spieler ausgeblendet, dessen `when` fehlschlägt, und erscheinen wieder, sobald es erfüllt ist. `false`: Sie bleiben aufgelistet. Ein `script` in `when` lässt sich nicht vor dem Herstellen beurteilen, daher blendet es nichts aus                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hide`            | nein    | boolean                                   | `false`  | `true`: dasselbe, und auch die Items, die diese Rezepte herstellen, werden ausgeblendet, in JEI, HEI und den Kreativ-Tabs. `false`: Die Items bleiben aufgelistet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `tooltip`         | nein    | Text                                      | keiner   | Eine Zeile, die dem Tooltip eines Items angefügt wird, das diese Datei über `outputs` auswählt, solange der Spieler außerhalb von `dimensions` ist oder das Team oder einen Punktestand nicht erfüllt, den der Client kennt. Die anderen Schlüssel von `when` zeigen keine Zeile                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `deny`            | nein    | Text                                      | keine    | Wird über der Hotbar einem Spieler angezeigt, dessen `when` fehlschlägt, höchstens einmal alle 2 Sekunden pro Spieler und Datei. `card:<id>` zeigt stattdessen diese Karte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `script`          | nein    | Text                                      | keine    | Inline-Skripttext anstelle von `scriptFile`, nie beides. Er läuft und liefert sein Ergebnis wie bei `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `args`            | nein    | Objekt                                    | keine    | Die Werte, die das Skript als `args` liest. Ein Wert, der kein Objekt ist, wird ins Log geschrieben und ignoriert                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `include`         | nein    | `scripts/<name>.js` oder eine Liste davon | keine    | Skriptdateien, die zuerst laufen, im selben Gültigkeitsbereich wie das Skript                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `scriptFile`      | nein    | `scripts/<name>.js`                       | keine    | Ein Skript, das für einen Spieler läuft, der `when` erfüllt. Es sieht `rdpl`, `player`, `result` (eine Kopie des Ergebnisstapels) und `inputs` (die Stapel im Raster, ein Array aus Kopien). Gibt es einen Itemstapel zurück, wird er das Ergebnis; gibt es `"cancel"` zurück, bleibt der Ergebnisplatz leer, und alles andere lässt das Ergebnis stehen und schreibt einen Fehler ins Log                                                                                                                                                                                                                                                                                                                                                                                                 |

Eine Regel darf ein Skript allein neben `recipes` halten, ohne anderen Schlüssel. Ein `when` nimmt dieselben Skriptschlüssel, und ein Skript einer Craft-Regel, das `"cancel"` zurückgibt, verweigert das Crafting. Der ganze Skriptvertrag steht unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition).

Ein Spieler, der `when` nicht erfüllt, sieht bei einem passenden Rezept einen leeren Ergebnisplatz, an der Werkbank und im 2x2-Raster des Inventars, und `deny` wird angezeigt; wer die Bedingung erfüllt, craftet wie gewohnt. Das Rezept wird dazu eingepackt, sodass ein normaler Klick und ein Shift-Klick dasselbe Ergebnis geben, und ein Vanilla-Client sieht es am Slot-Update. Ein Rezept, das keine Regel auswählt, bleibt unangetastet. Wählen mehrere Regeln ein Rezept aus, werden sie in Dateireihenfolge angewendet, und die erste, deren `when` fehlschlägt, beendet die Prüfung. Crafting über das eigene Raster eines anderen Mods, JEI und Automatisierung bekommen das geänderte Ergebnis und die Reste, aber kein `when`, `deny` oder Skript. Eine Werkbank eines Mods, die das Vanilla-Raster nicht aktualisiert, überspringt `when`, `deny` und das Skript ebenfalls, sodass sie das Rezept für jeden herstellen lässt. Die Regeln werden gelesen, während das Spiel beim Start seine Rezepte baut. Eine geänderte Regel gilt bei `/rdplserver reload` für Rezepte, die beim Laden des Spiels eine Regel hatten. Ein Rezept, das keine hatte, braucht die Config-Option `reload.recipes` oder einen Neustart, und `config` `recipes.swaps` auf `false` schaltet den Ordner ab. Das Log fasst es zusammen: `Gave N crafting recipe(s) a craft rule`.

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
| `ingredient` | ja               | Itemname oder `#`-Name aus dem Ore-Dictionary     | keine    | Die Zutat, auf die der Eintrag wirkt                                                                                                                                                                                                                                                                  |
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

| Schlüssel    | Pflicht | Wert                                       | Standard | Was er macht                                                                                   |
| ------------ | ------- | ------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------- |
| `ingredient` | ja      | Itemname, `#`-Ore-Dictionary-Name oder `*` | keine    | Das Item, das der Rasterslot haben muss, `*` für jedes Item                                    |
| `slot`       | nein    | int, 0 oder mehr                           | keine    | Der Rasterslot, wie bei `remainders`                                                           |
| `damaged`    | nein    | boolean                                    | `false`  | `true`: Nur ein beschädigtes Item zählt                                                        |
| `anyDamage`  | nein    | boolean                                    | `false`  | `true`: Die Beschädigung des Items spielt keine Rolle                                          |
| `tag`        | nein    | SNBT-Text                                  | keine    | NBT, das das Item haben muss                                                                   |
| `contains`   | nein    | Flüssigkeitsname                           | keine    | Eine Flüssigkeit, die das Item enthalten muss                                                  |
| `count`      | nein    | int, 0 oder mehr                           | `0`      | Die kleinste Stapelgröße, die zählt                                                            |
| `consume`    | nein    | int, 1 oder mehr                           | `1`      | Wie viele durch den Craft verbraucht werden                                                    |
| `nbtMatch`   | nein    | `subset` oder `exact`                      | `subset` | Wie `tag` mit dem NBT des Items verglichen wird, als Teilmenge oder als genaue Übereinstimmung |

## Generatoren

*herstellung, beute und handel*

`<namespace>/for_each/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Ein Generator schreibt Pack-Dateien aus einer Vorlage, einmal für jedes Item, jeden Block, jede Entität, jeden Wert oder jedes Rezept, auf das er passt, sodass eine Familie von Barren eine Datei statt einem Dutzend braucht. Das erste Beispiel macht für zwei Barren ein Staub-Item, sein Rezept und sein Modell. Das zweite macht aus jedem Rezept, das die Auswahl findet, ein Rezept.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "assets/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": { "meta": 0 } }
    },
    "assets/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}", "data": 0 }],
      "result": { "item": "mypack:{ingot.path}_dust", "data": 0 }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "item/generated",
      "textures": { "layer0": "{ingot.id}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_block"] }, "as": "r" },
  "files": {
    "assets/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}", "data": 0 },
        { "item": "{r.result.id}", "data": 0 }
      ],
      "result": { "item": "minecraft:diamond", "data": 0 }
    }
  }
}
```

Ein Generator kann seine Dateien mit einem Skript statt mit einer Vorlage bauen. Das Skript läuft einmal pro Treffer und liest ihn als `match`, mit den Schlüsseln, die die Platzhalter verwenden, sodass `{ingot.name}` gleich `match.name` ist. Es liefert die Pfade und ihr JSON, und `args` und `include` wirken wie bei jeder Definition. Ein Generator, der nur ein Skript nutzt, schreibt nur Asset-Ordner, und `files` darf fehlen:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Schlüssel                                | Pflicht                | Wert                                      | Standard | Was er macht                                                                                                                                                                                 |
| ---------------------------------------- | ---------------------- | ----------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | nein                   | Liste von Zeichenketten                   | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                        |
| `for_each`                               | ja                     | Objekt                                    | keine    | Was durchlaufen wird, mit genau einem von `items`, `blocks`, `entities`, `values` oder `recipes`, und `as`, dem Präfix der Platzhalter                                                       |
| `for_each.items`, `.blocks`, `.entities` | nein                   | Liste von Text                            | keine    | Die IDs, auf die passt. Jeder Eintrag ist eine ID, eine Form `id@meta`, ein regulärer Ausdruck, `namespace:*` oder `#oreName` für einen Ore-Dictionary-Namen                                 |
| `for_each.values`                        | nein                   | Liste von Objekten                        | keine    | Ein Treffer pro Objekt. `{as.<key>}` liest diesen Schlüssel des Objekts, mit Punkten für verschachtelte Schlüssel                                                                            |
| `for_each.recipes`                       | nein                   | Rezeptauswahl                             | keine    | Wählt Rezepte mit denselben Schlüsseln wie [Rezept-Entfernungen](#rezept-entfernungen) und [Rezeptsperren](#rezeptsperren). Eine Auswahl wählt nie ein Rezept, das ein Generator gemacht hat |
| `for_each.as`                            | ja                     | Text                                      | keine    | Das Präfix der Platzhalter, `ingot` in `{ingot.id}`                                                                                                                                          |
| `files`                                  | nein, mit einem Skript | Objekt                                    | keine    | Jeder Schlüssel ist ein voller Pack-Pfad, `assets/<namespace>/<folder>/<name>.json`, und jeder Wert ist die JSON-Vorlage, die dort geschrieben wird                                          |
| `script`                                 | nein                   | Text                                      | keine    | Inline-Skripttext anstelle von `scriptFile`, nie beides. Er liefert ein Objekt aus Ausgabepfad zu JSON, wie im Beispiel oben                                                                 |
| `args`                                   | nein                   | Objekt                                    | keine    | Die Werte, die das Skript als `args` liest. Ein Wert, der kein Objekt ist, wird ins Log geschrieben und ignoriert                                                                            |
| `include`                                | nein                   | `scripts/<name>.js` oder eine Liste davon | keine    | Skriptdateien, die zuerst laufen, im selben Gültigkeitsbereich wie das Skript                                                                                                                |
| `scriptFile`                             | nein                   | Pfad                                      | keine    | Eine Skriptdatei, die wie `script` läuft, an seiner Stelle, nie beides. Sie liefert ein Objekt aus Ausgabepfad zu JSON, wie im Beispiel oben                                                 |

Platzhalter werden in jedem Textwert und jedem Objektschlüssel gefüllt, sodass sie in Dateipfaden und in Namen innerhalb einer Vorlage funktionieren.

| Platzhalter                                                    | Verfügbar für            | Was er enthält                                                                                                               |
| -------------------------------------------------------------- | ------------------------ | ---------------------------------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | Items, Blöcke, Entitäten | Die volle ID, `minecraft:iron_ingot`                                                                                         |
| `{as.namespace}`, `{as.path}`                                  | Items, Blöcke, Entitäten | Die beiden Hälften der ID                                                                                                    |
| `{as.name}`                                                    | Items, Blöcke, Entitäten | Der Namensteil der ID                                                                                                        |
| `{as.meta}`                                                    | Items, Blöcke            | Der Meta-Wert eines `id@meta`-Eintrags                                                                                       |
| `{as.<key>}`                                                   | Werte                    | Dieser Schlüssel des Objekts, mit Punkten für verschachtelte Schlüssel                                                       |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | Rezepte                  | Der Name des Rezepts, seine ID, die beiden Hälften der ID und seine Gruppe. Hier steht `r` für dein `as`                     |
| `{r.result.id}`, `{r.result.meta}`, `{r.result.count}`         | Rezepte                  | Das Ergebnis des Rezepts                                                                                                     |
| `{r.ingredient}`, `{r.ingredients.N}`                          | Rezepte                  | Die erste Zutat und Zutat Nummer `N`. Eine Zutat schreibt sich `ns:item@meta`, oder `#oreName` für eine Ore-Dictionary-Zutat |

Ein unbekannter Platzhalter überspringt diesen Treffer mit einem Logeintrag, der ihn nennt; die übrigen Treffer werden trotzdem geschrieben. Ein Rezept, dessen Zutat eine Menge unverbundener Items ist, lässt dieses Feld aus, sodass eine Vorlage, die es benutzt, dieses Rezept überspringt.

Generatoren laufen in vier Durchgängen, in dieser Reihenfolge:

| Durchgang | Was er ausführt                                                                                                                                          |
| --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| registry  | Generatoren, die über ID, regulären Ausdruck oder `values` passen. Dies ist der einzige Durchgang, der Dateien in `items/` oder `blocks/` schreiben darf |
| tags      | Generatoren mit einer `#`-Auswahl. Sie sehen das Ore Dictionary, wie es beim Rezept-Event steht, mit den Dateien aus `oredict/` des Packs                |
| recipes   | Generatoren mit `for_each.recipes`                                                                                                                       |
| assets    | Generatoren, deren Dateien alle Modelle, Texturen, Blockstates, Lang- oder Sounddateien sind. Sie laufen nur auf dem Client                              |

Ein Tags- oder Rezept-Generator, der Dateien in `items/` oder `blocks/` schreibt, wird ganz abgelehnt. Auf 1.12.2 sieht ein regulärer Ausdruck oder `namespace:*` in einem Generator, der Items oder Blöcke macht, nur Vanilla-IDs, weil Item-Definitionen geladen werden, bevor andere Mods ihre registrieren; nenne IDs anderer Mods daher in einer Liste. Ein reiner Asset-Generator sieht die IDs jedes Mods.

Rezeptdateien auf 1.12.2 dürfen nur Handwerksrezepte sein (`minecraft:crafting_shaped`, `minecraft:crafting_shapeless`, `forge:ore_shaped` oder `forge:ore_shapeless`) oder eine `furnace/`-Datei. Jeder andere Typ wird übersprungen, und das Log vermerkt, dass er eine Brücke zu einem anderen Mod bräuchte.

Erzeugte Dateien wirken wie gewöhnliche Pack-Dateien für Entfernungen, Tausch, Sperren und alles Übrige. Eine Datei, die das Pack unter demselben Pfad von Hand mitliefert, gewinnt, und das Log sagt es. `/rdplserver dump generated` schreibt jede erzeugte Datei nach `rdpl_generated/` im Serverordner, der schnellste Weg, eine Vorlage zu prüfen.

Ein Skriptpfad, den der Durchgang nicht schreiben kann, weil er nicht unter `assets/<namespace>/<folder>/<name>.json` liegt oder sein Ordner in diesem Durchgang nicht gelesen wird, wird ins Log geschrieben, und nur dieser Pfad wird übersprungen; die übrigen Pfade werden trotzdem geschrieben.

`/rdplserver reload` führt die Generatoren erneut aus, direkt nach dem Pack-Scan. Eine Änderung an der Ausgabe in `items/`, `blocks/`, `recipes/`, `furnace/` oder `oredict/` braucht einen Neustart, und die Logzeile `Generators reload: <n> file(s) differ from startup, restart needed` sagt, wie viele Dateien sich unterscheiden. Andere Daten und die Assets laden live neu. Zwei Zeilen in `logs/rdpl.log` zeigen, was lief: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` und `Generators <file id>: for_each.recipes matched <n>`.

## Tooltips

*items, blöcke und verzauberungen*

`<namespace>/tooltips/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Jede Zeile ist ein Sprachschlüssel, wenn die geladenen Sprachdateien ihn enthalten, sonst Klartext. Item-Zeilen kommen zuletzt und in Grau; die Zeilen einer Verzauberung stehen direkt unter ihrem Namen, auf einem verzauberten Buch wie auf einem verzauberten Item. `content.tooltips` in der Konfiguration schaltet den Ordner ab.

```json
{
  "items": [
    { "item": "mypack:ruby:1", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } },
    { "item": "mypack:ruby_ring", "lines": ["Hums while you wear the crown."], "when": { "worn": "mypack:crown", "holds": "minecraft:diamond", "advancement": "mypack:quest/ring" } },
    { "item": "#gemRuby", "lines": ["A cut ruby of any mod."] },
    { "item": "minecraft:potion", "potion": "minecraft:healing", "lines": ["Smells of copper and honey."] },
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" }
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

| Schlüssel     | Pflicht                     | Wert               | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------- | --------------------------- | ------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | ja, außer `food` ist `true` | Itemname           | keine    | Das Item oder das Item eines Blocks. `:meta` hinter dem Namen wählt eine Variante, `:*` wählt alle, `#name` trifft jedes Item dieses Ore-Dictionary-Namens und `*` trifft jedes Item. Nur ein Eintrag in `items` nimmt es, und ein genauerer Eintrag verdeckt nie einen allgemeinen: Jeder passende Eintrag fügt seine Zeilen hinzu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `food`        | nein                        | boolean            | `false`  | `true`: Der Eintrag passt auf jedes Nahrungsitem, und `item` darf dann wegfallen. `false`: `item` allein wählt die Items                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `potion`      | nein                        | Name des Tranktyps | keiner   | Nur für einen `items`-Eintrag: Die Zeilen erscheinen nur an einem Stapel dieses Tranktyps, etwa `minecraft:strong_healing` oder `minecraft:water`, sodass eine Flasche, ein Wurftrank oder ein Verweiltrank pro Typ eigene Zeilen tragen kann. Fehlt er, trifft der Eintrag, was sein `item` trifft. Ein Name, der kein Tranktyp ist, überspringt den Eintrag und wird geloggt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `enchantment` | ja                          | Verzauberungsname  | keiner   | Die Verzauberung, die die Zeilen bekommt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `lines`       | ja                          | Liste von Texten   | keiner   | Sprachschlüssel oder Klartext, in dieser Reihenfolge. Ein `items`-Eintrag mit `clear` oder `regex` darf ihn weglassen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `shift`       | nein                        | Wahrheitswert      | `false`  | `true`: Die Zeilen zeigen sich nur, solange der Spieler Umschalt hält, damit ein Item einen kurzen Hinweis tragen kann und der Rest auf Abruf. `false`: Sie zeigen sich immer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `position`    | nein                        | int, 0 oder mehr   | keiner   | Wo die Zeilen stehen. `0` setzt sie direkt unter den Namen des Items, bei einem Verzauberungseintrag direkt unter den Namen der Verzauberung; `1` setzt sie eine Zeile weiter unten. Eine Zahl hinter dem Ende des Tooltips hängt sie am Ende an. Ohne Angabe kommen Item-Zeilen zuletzt und Verzauberungszeilen direkt nach dem Namen. Eine negative Zahl wird geloggt und der Eintrag übersprungen                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `replace`     | nein                        | Wahrheitswert      | `false`  | `true`: Die erste Zeile des Eintrags nimmt den Platz der Zeile ein, die schon bei `position` steht, und weitere Zeilen werden danach angehängt. `false`: Die Zeilen werden ohne etwas zu entfernen hinzugefügt. Braucht `position`: Ohne es sagt das Log es, und die Zeilen werden am Ende angehängt. Nichts wird ersetzt, wenn `position` hinter dem Ende des Tooltips liegt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `when`        | nein                        | Objekt             | keine    | Zeigt die Zeilen nur, solange die Prüfungen gelten. `tag`: Stage-Tags, wie unter [Rezeptsperren](#rezeptsperren). `data`: eine Prüfung oder eine Liste, wie unter [Synchronisierte Daten](05-creatures-and-hazards-1.md#synchronisierte-daten). `worn`: ein Item, das der betrachtende Spieler in einem Rüstungsslot oder, mit Baubles, in einem Bauble-Slot trägt. `holds`: ein Item in einer der beiden Hände, und ein Itemname allein funktioniert ebenfalls. `advancement`: eine Fortschritts-ID, die der Spieler abgeschlossen hat. Außerdem `biomes`, `dimension`, die Uhr-Schlüssel, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` und `dietAtLeast`. Jeder angegebene Schlüssel muss gelten, und ein `worn`- oder `holds`-Item nimmt `:meta` und `:*` wie `item`. Jeder andere Schlüssel wird geloggt, und der Eintrag wird übersprungen |
| `clear`       | nein                        | Wahrheitswert      | `false`  | Nur bei einem `items`-Eintrag. `true`: Jede Zeile des Tooltips außer dem Namen des Items wird zuerst entfernt, danach kommen die Zeilen des Eintrags wie üblich dazu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `regex`       | nein                        | Text               | keiner   | Nur bei einem `items`-Eintrag. Ein regulärer Ausdruck (Java-Syntax). Jede Zeile, in der er einen Treffer findet, wird entfernt, nie der Name des Items. Mit `replace` auf `true` nehmen die Zeilen des Eintrags stattdessen den Platz der ersten passenden Zeile ein, und wenn keine passt, wird nichts hinzugefügt. `position` braucht `regex` nicht. Ein ungültiges Muster wird mit Datei, Item und Muster ins Log geschrieben, und der Schlüssel wird ignoriert                                                                                                                                                                                                                                                                                                                                                                                                    |

**Bedingungen, die der Client nicht prüfen kann.** Ein `when`, das `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` mit `scoreAtLeast`, `luckAtLeast` oder `luckAtMost` enthält, ist auf dem Client nicht prüfbar, daher wird dieser Eintrag mit einem Fehler übersprungen.

**Leeren und Abgleichen.** Bei einem `items`-Eintrag mit `clear` oder `regex` darf `lines` fehlen. Vorhandene Zeilen werden ohne Formatierungscodes abgeglichen, daher sieht `regex` `Attack Damage`, nie `§9+7 Attack Damage`, und das Muster darf überall in der Zeile treffen. Ein Eintrag mit `clear` oder `regex` läuft erst nach jedem anderen Handler auf dem Client, der mit normaler oder höherer Priorität läuft, und entfernt daher auch Zeilen, die andere Mods so hinzufügen, sowie die Zeilen des Packs selbst: Gewichts-, Diät-, Sperr-, Affix- und Fassungszeilen und die Zeilen anderer Einträge für dasselbe Item. Die eigenen Zeilen des Eintrags kommen nach dem Entfernen hinzu. Andere Einträge behalten ihren Platz wie bisher. Ein Mod, der seine Zeilen mit niedrigster Priorität hinzufügt, kann danach laufen, und seine Zeilen bleiben stehen. `clear` und `regex` wirken nur auf einem Client mit dem Pack und nicht, wenn `vanillaClients` an ist.

**Werte aus dem Item.** Eine Zeile kann einen Wert zeigen, der im betrachteten Item gespeichert ist. `{nbt:path}` wird durch den Wert ersetzt, der an diesem Pfad im eigenen Tag des Items steht, und `{item:path}` tut dasselbe auf 1.12.2. Der Pfad wird als Namen geschrieben, durch Punkte getrennt, und ein Teil, der eine ganze Zahl ist, wählt diese Stelle einer Liste, ab 0 gezählt. Das funktioniert in Sprachschlüsseln und in Klartext gleichermaßen.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Eine Zahl zeigt sich als ganze Zahl, wenn sie keinen Bruch hat, und ein Textwert zeigt sich ohne seine Farbcodes. Etwas, das nicht da ist, eine Stelle hinter dem Ende einer Liste, oder ein Teil, der mehr Werte statt einer Zahl oder eines Textes enthält, zeigt nichts. Ein `{nbt:}` ohne Pfad und ein öffnendes `{nbt:`, das nie mit `}` geschlossen wird, bleiben wie geschrieben in der Zeile, und das leere wird geloggt.

Eine Zeile kann einen synchronisierten Wert mit `{data:name|fallback}` zeigen. Der Client liest die synchronisierten Werte, die der Server ihm geschickt hat. Daher zeigt ein Client ohne den Mod oder ein Server mit `vanillaClients` nie einen Eintrag mit `when`, und in einer Zeile zeigt er den Fallback. Die Prüfungen `worn`, `holds` und `advancement` lesen, was der eigene Client des Spielers weiß; sie brauchen daher das Pack auch auf dem Client, und ein `advancement` erscheint, sobald der Server dem Client mitgeteilt hat, dass der Fortschritt erreicht ist.

## Sprachtore

*Spracheinträge, die von einer Bedingung abhängen*

`<namespace>/langgates/<name>/gate.json`

Ein Sprachtor ist eine Menge von Spracheinträgen, die ein Pack nur lädt, solange sein `requires` zutrifft. So kann ein Pack alternative Namen hinter einer Pack-Option, einem installierten Mod oder einer Datei mitbringen. Die Einträge stehen in `<namespace>/langgates/<name>/<lang>.lang`, geschrieben wie die Dateien in `lang/`, aber nur mit den Einträgen, die sich ändern; `gate.json` im selben Ordner sagt, wann sie gelten. Der Ordnername ist deine Wahl.

Angenommen, ein Pack hat die Option `stupidNames` und will, dass `Block A`, solange die Option auf `true` steht, `Stupid Block!` heißt:

    mypack/langgates/stupid_names/gate.json
    mypack/langgates/stupid_names/en_us.lang

```json
{
  "requires": ["config:stupidNames"]
}
```

und `en_us.lang` in diesem Ordner enthält den geänderten Eintrag:

    tile.mypack:block_a.name=Stupid Block!

| Schlüssel  | Pflicht | Wert             | Standard   | Was er macht                                                                                                                                                |
| ---------- | ------- | ---------------- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | nein    | Liste von Texten | gilt immer | Jeder Eintrag muss zutreffen, damit das Tor greift. Dieselben Einträge wie in jeder Definition: eine Mod-ID oder ein Pack-Namensraum, `config:` und `file:` |

- Der Dateiname ist der Sprachcode, `de_de.lang` ändert also nur Deutsch. Ein Ordner mit Sprachdateien, aber ohne `gate.json`, wird mit einer Warnung ignoriert. Ein `gate.json`-Schlüssel außer `requires` wird als Warnung gemeldet, und das Log listet die Gates auf, die beim Start gelten.
- Solange das Tor zutrifft, werden seine Einträge über die `lang/<lang>.lang` desselben Namensraums gelegt, und ein Toreintrag schlägt denselben Schlüssel dort. Ein Tor für eine Sprache, zu der das Pack keine Datei hat, fügt die Einträge dieser Sprache hinzu, solange es zutrifft. Trifft es nicht zu, wird die Basisdatei unverändert gelesen.
- Jeder Eintrag im `requires` eines Tors muss zutreffen. Für ein Entweder-oder schreibst du zwei Ordner.
- Tore gelten in der Reihenfolge der Packs, dann nach Ordnername, und das spätere gewinnt einen Schlüssel. Ein Tor ändert die Basisdatei, egal welches Pack sie hält; eine Sprachdatei in einem überschreibenden Pack schlägt aber weiterhin ein Tor in einem normalen Pack, siehe [Ressourcenpakete: wer gewinnt](01-getting-started.md#ressourcenpakete-wer-gewinnt).
- Schlüssel von Vanilla oder einem anderen Mod gehören in ein Tor unter dessen Namensraum, zum Beispiel `minecraft/langgates/<name>/en_us.lang`. Es liegt über der Datei des Mods selbst und ändert daher auch dessen Namen.
- Eine Mod-ID in `requires` ist auch hier eine harte Abhängigkeit, wie überall. Für Text, der nur erscheinen soll, wenn etwas installiert ist, nimm stattdessen einen `file:`-Eintrag oder einen Pack-Namensraum.
- Sprachdateien werden beim Laden der Ressourcen gelesen, ein Tor, das von einem Mod oder einer Datei abhängt, wird also dann entschieden, und F3+T liest es neu ein. Bei einer `config:`-Option lädt Fertig auf dem Optionsbildschirm des Packs die Sprachdateien sofort neu, ohne Neustart-Hinweis.
- Sprache wird nur auf dem Client gelesen, ein dedizierter Server ignoriert den Ordner. Eine `<lang>.json` in einem Pack für 1.20.1, 1.21.1 oder 26.x wird wie die Dateien in `lang/` zu `.lang` zurückgeführt; ein Pack für 1.12.2 nutzt nur `.lang`.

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
  "icon": { "x": 0, "y": 0 },
  "iconTexture": "mypack:textures/gui/effects.png",
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40 },
  "breakSpeed": 0.8,
  "attributes": [
    { "attribute": "generic.movementSpeed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

| Schlüssel       | Pflicht | Wert                     | Standard                                                         | Was er macht                                                                                                   |
| --------------- | ------- | ------------------------ | ---------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| `name`          | nein    | Übersetzungsschlüssel    | `effect.<namespace>.<name>`                                      | Was der Spieler sieht                                                                                          |
| `color`         | nein    | Hex-Farbe                | `FFFFFF`                                                         | Farbe der Partikel                                                                                             |
| `badEffect`     | nein    | boolean                  | `false`                                                          | `true`: Gilt als schädlich, ein fermentiertes Spinnenauge kehrt ihn also um. `false`: Gilt nicht als schädlich |
| `beneficial`    | nein    | boolean                  | `false`                                                          | `true`: Wird als guter Effekt angezeigt. `false`: Er wird nicht so angezeigt                                   |
| `instant`       | nein    | boolean                  | `false`                                                          | `true`: Wirkt einmalig statt über die Zeit. `false`: Wirkt über die Zeit                                       |
| `effectiveness` | nein    | float                    | `0.5`                                                            | Wird gelesen und gespeichert, bewirkt aber nichts: Vanilla liest es nie                                        |
| `icon`          | nein    | Objekt mit `x` und `y`   | `0`, `0`                                                         | Wo das Symbol im Blatt sitzt                                                                                   |
| `iconTexture`   | nein    | Texturpfad               | das RDPL-Symbol, oder das Vanilla-Blatt, wenn `icon` gesetzt ist | Dein eigenes Symbol, 18 mal 18                                                                                 |
| `attributes`    | nein    | Liste von Objekten       | keine                                                            | `attribute`, `uuid`, `amount` (`0.0`), `operation` (`0`)                                                       |
| `tickDamage`    | nein    | Objekt                   | keiner                                                           | Fügt dem Wesen in festem Takt Schaden zu, solange der Effekt andauert. Siehe [Trankverhalten](#trankverhalten) |
| `breakSpeed`    | nein    | Fließkommazahl, 0 bis 16 | `1.0`                                                            | Multiplikator der Abbaugeschwindigkeit pro Stufe                                                               |
| `jump`          | nein    | Fließkommazahl, 0 bis 16 | `1.0`                                                            | Multiplikator der Sprungstärke pro Stufe                                                                       |
| `blocksSprint`  | nein    | Boolean                  | `false`                                                          | `true`: Ein Spieler mit dem Effekt kann nicht sprinten                                                         |
| `noAI`          | nein    | Boolean                  | `false`                                                          | `true`: Ein Mob mit dem Effekt hat seine KI aus, bis der Effekt endet                                          |

### Trankverhalten

```json
{
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40, "halvesPerAmplifier": true,
                  "damageType": "magic", "fireImmuneMultiplier": 2.0, "ignoresHurtTime": false },
  "breakSpeed": 0.8,
  "jump": 0.75,
  "blocksSprint": true,
  "noAI": true
}
```

Diese Schlüssel geben einem Pack-Effekt ein eigenes Verhalten; ein Effekt ohne sie wirkt wie bisher.

`tickDamage` fügt dem Wesen alle `every` Ticks Schaden zu, gezählt auf die Zeit, die der Effekt noch hat, wie Gift und Wither es tun. Jeder Treffer ist `amount` plus `perAmplifier` für jede Stufe über der ersten, multipliziert mit `fireImmuneMultiplier` bei einem Wesen, dem Feuer nichts anhaben kann (Lohen, Magmawürfel, Zombie-Schweinemenschen). Mit `halvesPerAmplifier` halbiert jede Stufe über der ersten `every`, wie Gift schneller wird. Ein Wesen, das gerade Schaden genommen hat, ignoriert kleinere Treffer für eine halbe Sekunde, daher verliert ein `every` unter 10 Treffer, außer `ignoresHurtTime` ist `true`. Anders als Gift kann dieser Schaden töten. Ein Feuer-Schadenstyp (`lava`, `in_fire`, `on_fire`, `hot_floor`) verletzt nie ein Wesen, dem Feuer nichts anhaben kann, daher braucht `fireImmuneMultiplier` einen anderen Typ.

`breakSpeed` und `jump` multiplizieren sich pro Stufe: `0.8` auf Stufe II ist 0,8 × 0,8 = 0,64. `jump` skaliert den ganzen Sprung, einschließlich Sprungkraft-Effekten, für Spieler und Mobs. Mehrere solche Effekte multiplizieren sich. `blocksSprint` stoppt das Sprinten eines Spielers in jedem Tick, wie es eine schwere Last mit ausgeschaltetem `sprint` tut.

`noAI` schaltet die KI eines Mobs ab, wie es der `NoAI`-Tag tut, solange der Effekt andauert; Spieler sind nicht betroffen. Wenn der Effekt endet oder entfernt wird, kehrt die KI zurück, außer ein anderer `noAI`-Effekt ist noch auf dem Mob. Ein Mob, der schon `NoAI` hatte, behält es. Während er eingefroren ist, trägt der Mob den Scoreboard-Tag `rdpl_potion_noai`, mit dem RDPL erkennt, was es geändert hat; setze diesen Tag nicht selbst.

Sprünge und Sprinten eines Spielers werden auf dessen eigenem Rechner berechnet, daher brauchen diese Schlüssel RDPL auf dem Client, wie Pack-Effekte es ohnehin tun.

| Schlüssel                         | Pflicht | Wert                             | Standard | Wirkung                                                                                                                                                                                       |
| --------------------------------- | ------- | -------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tickDamage.amount`               | nein    | Fließkommazahl, 0 bis 1000       | `1.0`    | Schaden jedes Treffers auf Stufe I                                                                                                                                                            |
| `tickDamage.perAmplifier`         | nein    | Fließkommazahl, 0 bis 1000       | `0.0`    | Schaden, der für jede Stufe über I dazukommt                                                                                                                                                  |
| `tickDamage.every`                | nein    | ganze Zahl in Ticks, 1 bis 72000 | `20`     | Ticks zwischen den Treffern                                                                                                                                                                   |
| `tickDamage.halvesPerAmplifier`   | nein    | Boolean                          | `false`  | `true`: Jede Stufe über I halbiert `every`; bei 0 trifft es in jedem Tick                                                                                                                     |
| `tickDamage.damageType`           | nein    | Schadensname                     | `magic`  | `magic`, `wither`, `generic`, `lava`, `in_fire`, `on_fire`, `hot_floor`, `drown`, `fireworks` oder jeder andere Name für einen eigenen Schaden (seine Todesmeldung ist `death.attack.<name>`) |
| `tickDamage.fireImmuneMultiplier` | nein    | Fließkommazahl, 0 bis 100        | `1.0`    | Schadensmultiplikator bei Wesen, denen Feuer nichts anhaben kann                                                                                                                              |
| `tickDamage.ignoresHurtTime`      | nein    | Boolean                          | `false`  | `true`: Jeder Treffer landet voll, auch direkt nach einem anderen                                                                                                                             |
| `breakSpeed`                      | nein    | Fließkommazahl, 0 bis 16         | `1.0`    | Multiplikator der Abbaugeschwindigkeit pro Stufe; `0` stoppt das Abbauen                                                                                                                      |
| `jump`                            | nein    | Fließkommazahl, 0 bis 16         | `1.0`    | Multiplikator der Sprungstärke pro Stufe; `0` stoppt das Springen                                                                                                                             |
| `blocksSprint`                    | nein    | Boolean                          | `false`  | `true`: Ein Spieler mit dem Effekt kann nicht sprinten                                                                                                                                        |
| `noAI`                            | nein    | Boolean                          | `false`  | `true`: Ein Mob mit dem Effekt steht still, mit ausgeschalteter KI                                                                                                                            |

Eine Zahl außerhalb ihres Bereichs wird geloggt, und der Standard wird genommen.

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

| Schlüssel  | Pflicht | Wert               | Standard           | Was er macht                              |
| ---------- | ------- | ------------------ | ------------------ | ----------------------------------------- |
| `baseName` | nein    | Text               | Namespace und Name | Der Name, aus dem die Flasche gebaut wird |
| `effects`  | ja      | Liste von Objekten |                    | Siehe unten                               |

Jeder Effekt nimmt `potion` (Pflicht), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) und `showParticles` (`true`).

### Brauen

*tränke, trankarten und brauen*

`<namespace>/brewing/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" },
    { "from": "minecraft:awkward", "ingredient": "#gemRuby", "to": "minecraft:strong_healing" },
    { "from": "minecraft:awkward", "ingredient": "minecraft:ghast_tear", "to": "minecraft:regeneration", "remove": true }
  ]
}
```

Jeder Eintrag ist entweder `input`, `ingredient` und `output`, was ein Item in ein anderes braut, oder `from`, `ingredient` und `to`, was einen Tranktyp in einen anderen verwandelt. `ingredient` ist in beiden Fällen Pflicht.

| Schlüssel    | Bedeutung                                                                                                                                                                                        |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `input`      | Das Item, das in die Flaschenslots kommt, mit `output`                                                                                                                                           |
| `output`     | Das Item, das herauskommt, mit `input`                                                                                                                                                           |
| `from`       | Der Tranktyp, der hineinkommt, mit `to`                                                                                                                                                          |
| `to`         | Der Tranktyp, der herauskommt, mit `from`                                                                                                                                                        |
| `ingredient` | Das Item, das in den oberen Slot kommt. `#name` nimmt jedes Item dieses Ore-Dictionary-Eintrags                                                                                                  |
| `requires`   | Mods oder Packs, die vorhanden sein müssen, damit ein Rezept übersprungen werden kann, ohne dass die Datei übersprungen wird                                                                     |
| `remove`     | `true` entfernt das Rezept, das `from`, `ingredient` und `to` oder `input`, `ingredient` und `output` beschreiben, statt eines hinzuzufügen, Vanilla-Mischungen eingeschlossen. Standard `false` |

Brau-Dateien werden jedes Mal gelesen, wenn `content.brewing` an ist, mit oder ohne `content.potions` und mit erlaubten Vanilla-Clients. Ein Rezept, dessen Eingabe, Zutat oder Ausgabe ein deaktiviertes Item ist, wird übersprungen. Nach `/rdpl reload` werden die Rezepte, die ein Pack hinzugefügt hat, herausgenommen und aus den Dateien in ihrem jetzigen Stand neu hinzugefügt, und die, die es entfernt hat, kommen zuerst zurück. Eine Entfernung erreicht nur Mischungen und Rezepte des Tranktyps oder der Item-Form, die sie nennt, daher ist eine Flasche, die durch `splash` oder `lingering` verändert wurde, kein Brau-Rezept, das sie entfernen kann.

## Verzauberungen

*herstellung, beute und handel*

`<namespace>/enchantments/*.json`

Der Pfad der Datei ist der Registrierungsname der Verzauberung, also registriert `mypack/enchantments/venom_edge.json` den Namen `mypack:venom_edge`. Sie sitzt auf den Gegenständen ihrer `category` und auf jedem Gegenstand, der in `items` steht; der Zaubertisch bietet sie an, Beute trägt sie und Dorfbewohner handeln damit wie mit jeder anderen.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "incompatible": ["mypack:solar_edge"],
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 }, "when": "night" },
    { "type": "attract_items", "radius": 6, "amount": { "base": 0.004, "perLevel": 0.002 } }
  ],
  "requires": ["mypack"]
}
```

| Schlüssel      | Pflicht | Wert                                                                                                                                       | Standard                                          | Was er macht                                                                                                                                                            |
| -------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | nein    | Übersetzungsschlüssel                                                                                                                      | `enchantment.<namespace>.<name>`                  | Was der Spieler sieht                                                                                                                                                   |
| `maxLevel`     | nein    | ganze Zahl von 1 bis 255                                                                                                                   | `1`                                               | Die höchste Stufe. Ein Wert außerhalb des Bereichs wird begrenzt, mit einer Fehlerzeile                                                                                 |
| `rarity`       | nein    | `common`, `uncommon`, `rare`, `very_rare`                                                                                                  | `common`                                          | Wie oft Zaubertisch und Beute sie wählen: Gewicht 10, 5, 2 oder 1                                                                                                       |
| `slots`        | nein    | Liste aus `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn`                                                                   | `["mainhand"]`                                    | Wo der Gegenstand gehalten oder getragen werden muss, damit die Verzauberung zählt. `worn` ist ein Baubles-Slot                                                         |
| `category`     | nein    | `all`, `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | keine                                             | Die Gegenstandsarten, die sie aufnehmen. `weapon` sind Schwerter, `digger` sind Äxte, Spitzhacken und Schaufeln. `all` sind alle Gegenstände                            |
| `items`        | nein    | Liste von Gegenstands-IDs oder `#`-Ore-Dictionary-Namen                                                                                    | keine                                             | Weitere Gegenstände, die sie ebenfalls aufnehmen, oder die einzigen, wenn es keine `category` gibt. `#ingotGold` nennt jeden Gegenstand dieses Ore-Namens               |
| `treasure`     | nein    | boolean                                                                                                                                    | `false`                                           | `true`: Nur als Beute oder im Handel zu finden, der Zaubertisch bietet sie nie an. `false`: Der Zaubertisch kann sie anbieten                                           |
| `minCost`      | nein    | Objekt mit `base` und `perLevel`                                                                                                           | `11` und `10`                                     | Die Verzauberungskraft, die die Stufe braucht                                                                                                                           |
| `maxCost`      | nein    | Objekt mit `base` und `perLevel`                                                                                                           | `base` von `minCost` plus 5 und dessen `perLevel` | Die höchste Verzauberungskraft, bei der die Stufe noch erscheint                                                                                                        |
| `effects`      | nein    | Liste von Objekten                                                                                                                         | keine                                             | Was die Verzauberung tut, siehe unten                                                                                                                                   |
| `incompatible` | nein    | Liste von Verzauberungs-IDs                                                                                                                | keiner                                            | Verzauberungen, die sich mit dieser nicht auf einem Gegenstand vertragen, am Verzauberungstisch, am Amboss und bei `/enchant`. Es genügt, sie auf einer Seite zu nennen |
| `requires`     | nein    | Liste von Mod-IDs                                                                                                                          | keine                                             | Überspringt die Datei, wenn einer dieser Mods fehlt                                                                                                                     |

Eine Datei ohne `category` und ohne `items` wird mit einer Fehlerzeile im Log übersprungen, ebenso eine ohne brauchbaren Slot. Eine ID in `items`, die kein installierter Mod liefert, schadet nicht. Die Kosten folgen `base + perLevel * (level - 1)`.

Jeder Eintrag in `effects` hat einen `type`:

| Typ             | Schlüssel                               | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------- | --------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`    | `from`, `amount`, `mode`                | Zählt als Schutzpunkte auf getragener Rüstung, so wie die Schutzverzauberungen von Vanilla. `from` listet `all`, `fire`, `fall`, `explosion` und `projectile` auf (ohne Angabe gilt `all`, das Schaden überspringt, den Schutz ignoriert). Mit `mode` `fraction` ist `amount` ein Anteil des abgezogenen Schadens (0.01 ist ein Prozent), über die getragenen Teile summiert und bei 1 gedeckelt, statt Schutzpunkte |
| `damage`        | `mob`, `amount`                         | Zusätzlicher Schaden mit der Waffe, gegen Mobs vom Typ `any` (Standard), `undead`, `arthropod` oder `illager`                                                                                                                                                                                                                                                                                                        |
| `attract_items` | `radius`, `amount`                      | Zieht gedropte Items in jedem Tick zum Träger oder Tragenden. `radius` ist in Blöcken (`4`, 0.5 bis 32), `amount` ist, wie stark jeder Tick zieht, in Blöcken pro Tick² (Schwerkraft ist 0.04). Items, die noch nicht aufgehoben werden können, bleiben unberührt                                                                                                                                                    |
| `apply_effect`  | `on`, `potion`, `duration`, `amplifier` | Gibt einen Trankeffekt. `on` ist `attack` (der getroffene Mob bekommt ihn, Standard) oder `hurt` (der Angreifer bekommt ihn, wenn der Träger getroffen wird). `potion` ist Pflicht, `duration` zählt in Ticks (`100`) und `amplifier` reicht von 0 bis 255 (`0`)                                                                                                                                                     |

Ein `worn`-Slot wirkt auf ein Item in einem Baubles-Slot, wenn sein Träger trifft oder getroffen wird: `protection` senkt den Schaden, den der Träger nimmt (die Punkte aller getragenen Verzauberungen addieren sich auf höchstens 20, jeder Punkt 4 Prozent, wie in Vanilla), `damage` addiert sich zu dem, was der Träger im Nahkampf austeilt, und `apply_effect` gibt seinen Trank bei `attack` oder `hurt`. Ohne Baubles bewirkt es nichts. Ein getragener Ring, der vor Feuer schützt und an jedem Item getragen werden kann:

```json
{
  "name": "enchantment.mypack.ember_ward",
  "maxLevel": 2,
  "slots": ["worn"],
  "category": "all",
  "items": ["#ingotGold"],
  "effects": [
    { "type": "protection", "from": ["fire"], "amount": { "base": 4, "perLevel": 2 } }
  ]
}
```

`amount` und `duration` nutzen dasselbe Paar `base` und `perLevel` wie die Kosten, und `protection` rundet beide auf ganze Punkte ab, außer `mode` ist `fraction`. Ein `protection`-Effekt auf einem Slot, der keine Rüstung ist, und ein `apply_effect`, der einen unbekannten Trank nennt, werden mit einer Fehlerzeile übersprungen.

Jeder Effekt nimmt auch `when`: `always` (der Standard), `day` (Weltzeit 0 bis 12000) oder `night` (13000 bis 23000), gelesen von der Uhr der Welt, in der sich der Träger oder Tragende befindet. Der Tag ist der eigene Tag der Welt mit 24000 Ticks, nicht eine eigene Tageslänge eines Packs. Ein `damage`-Effekt mit `when` ist für Spielerangriffe gedacht: Ein Mob, der den Gegenstand führt, bekommt ihn vielleicht oder nicht. `mode` wird nur von `protection` gelesen, `radius` nur von `attract_items`, und ein Wert außerhalb der Listen wird geloggt, und der Standard wird genommen.

Das Verzauberungsregister wird mit der Welt gespeichert, wie bei eigenen Tränken. Wird das Pack entfernt, schickt der Server die Welt durch die Abfrage von Forge zu fehlenden Einträgen, die eine Bestätigung verlangt und zuerst ein Backup der Welt anlegt; ein dedizierter Server wartet darauf, wenn er nicht mit `-Dfml.queryResult=confirm` gestartet wird. Die ID bleibt reserviert, damit keine andere Verzauberung sie übernimmt, Gegenstände behalten sie in ihrem Tag, Vanilla ignoriert sie, solange das Pack fehlt, und mit dem Pack ist sie wieder da.

Eine Datei für [seelengebundene Gegenstände](#seelengebundene-gegenstände) kann auch eine Verzauberung benennen, sodass jeder Stapel, der sie trägt, über den Tod beim Spieler bleibt.

## Ambosswerk

*herstellung, beute und handel*

`<namespace>/anvils/*.json`

Der Dateiname ist deine Sache, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich. Jede Datei ist ein Stück Arbeit.

Lege den genannten Gegenstand in den linken Platz eines Ambosses und seinen `with`-Gegenstand in den rechten, und der Amboss bietet den linken mit den aufgeführten Verzauberungen zurück, oder sein `result`, für die genannten Stufen; von beiden wird je einer verbraucht, sofern keine Anzahl mehr verlangt, und der Rest jedes Stapels bleibt im Amboss. Das Herausnehmen kann zugleich einen Fortschritt einbringen, und der Gegenstand kann bis zu diesem Fortschritt vom Gebrauch zurückgehalten werden: ein Schwert, das erst schwingt, wenn es bearbeitet wurde.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "result": { "item": "minecraft:diamond_sword", "count": 1 },
  "advancement": "mypack:sword_rite",
  "grants": "mypack:sword_rite",
  "locks": true
}
```

Ein Ore-Dictionary-Name oder `*` funktioniert auch für den linken und rechten Gegenstand, sodass dies jede Planke und jeden Stab annimmt und Scheren sperrt, bis die Arbeit herausgenommen wird:

```json
{
  "item": "#plankWood",
  "with": "#stickWood",
  "levels": 1,
  "enchantments": { "minecraft:unbreaking": 1 },
  "grants": "mypack:plank_rite",
  "locks": true
}
```

| Schlüssel                                                                   | Pflicht | Wert                                       | Standard             | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                           |
| --------------------------------------------------------------------------- | ------- | ------------------------------------------ | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                                                      | ja      | Gegenstandsname oder `{ "item", "count" }` |                      | Was in den linken Platz kommt und wie viele davon eine Arbeit nimmt, standardmäßig einer; der Rest des Stapels bleibt für die nächste. `{ "item": "minecraft:coal", "count": 8 }` mit einem Diamanten als `result` macht aus acht Kohle einen Diamanten. Metadaten als `minecraft:dye:4`. Es kann auch `#oreName` sein, für jedes Item, das unter diesem Ore-Dictionary-Namen registriert ist, oder `*` für jedes Item |
| `with`                                                                      | ja      | Gegenstandsname oder `{ "item", "count" }` |                      | Was in den rechten Platz kommt und wie viele davon verbraucht werden, standardmäßig einer: `{ "item": "minecraft:coal", "count": 10 }` verlangt einen Stapel von mindestens zehn und nimmt zehn. Ein Amboss meldet sich nie für einen einzelnen Gegenstand, also ist jede Arbeit ein Paar. Es nimmt dieselben `#oreName`-, `*`- und Metadatenformen wie `item`                                                         |
| `result`                                                                    | nein    | Gegenstandsname oder `{ "item", "count" }` | der linke Gegenstand | Was statt des linken Gegenstands herauskommt und wie viele, standardmäßig einer, mit dessen Tags, sodass eine unzerbrechliche Eisenspitzhacke und zehn Kohle als unzerbrechliche Diamantspitzhacke zurückkommen können. Die Verzauberungen landen auf dem, was herauskommt                                                                                                                                             |
| `levels`                                                                    | nein    | int                                        | `1`                  | Die Erfahrungsstufen, die die Arbeit kostet, mindestens 1                                                                                                                                                                                                                                                                                                                                                              |
| `enchantments`                                                              | nein    | Objekt von Verzauberungsname zu Stufe      | keine                | Womit der Gegenstand zurückkommt. Eine Stufe, die er schon in dieser Höhe oder darüber hat, bleibt unberührt, und gibt es nichts zu erhöhen, bietet der Amboss nichts an, es sei denn, `grants` ist gesetzt                                                                                                                                                                                                            |
| `grants`                                                                    | nein    | `namespace:path`                           | keiner               | Ein Fortschritt, der beim Herausnehmen der Arbeit erreicht wird. Liefere ihn unter `advancements/` mit einem `impossible`-Kriterium, damit nichts anderes ihn erreicht                                                                                                                                                                                                                                                 |
| `locks`                                                                     | nein    | Boolean                                    | `false`              | `true`: Bis der Spieler `grants` hat, kann das Item nicht geschwungen, benutzt, auf einen Block oder ein Wesen angewendet oder zum Graben verwendet werden; ihm wird gesagt, worauf es wartet, sobald es in seine Hand kommt. Das Hineinlegen in den Amboss bleibt erlaubt, und so wird es freigeschaltet. `false`: Nichts ist gesperrt                                                                                |
| `advancement`                                                               | nein    | `namespace:path`                           | keiner               | Ein Fortschritt, den der Spieler haben muss, bevor die Arbeit überhaupt angeboten wird, sodass ohne ihn der Ergebnisplatz leer bleibt. Anders als `grants`, das die Arbeit verdient, wird er von ihr verlangt                                                                                                                                                                                                          |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | nein    | wie die `needs`-Schlüssel eines Items      | keine                | Die Stand-Schlüssel, wie bei `needs` eines Items: Die Arbeit wird nur einem Spieler angeboten, der sie erfüllt                                                                                                                                                                                                                                                                                                         |
| `requires`                                                                  | nein    | Liste von Zeichenketten                    | keine                | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die alle vorhanden sein müssen, sonst wird die Datei übersprungen                                                                                                                                                                                                                                                                                                    |

Die Ambossarbeit eines Mobs ignoriert `advancement` und die Stand-Schlüssel, da ein Mob weder Fortschritt noch Teamstand hat.

Die eigenen Reparaturen und Kombinationen des Ambosses bleiben unberührt: Das hier antwortet nur, wenn links ein genannter Gegenstand liegt und rechts sein `with`.

Ein Mob mit `collectsExperience` gibt hier ebenfalls seine Stufen aus. Solange er `item` in der Haupthand und `with` in der Nebenhand hält und `levels` bezahlen kann, geht er zu einem Amboss im Umkreis von 16 Blöcken und benutzt ihn, sobald er höchstens 3 Blöcke entfernt ist: Die Stufen gehen von seinen eigenen ab wie bei einem Spieler, `with` wird verbraucht, der Amboss nutzt sich ab wie unter einem Spieler, und das Ergebnis landet in seiner Haupthand. Läuft er über einen fallengelassenen Gegenstand, den ein Ambosswerk unter `with` nennt, hebt er ihn in die Nebenhand auf. `grants` und `locks` betreffen nur Spieler, also bringt `grants` einem Mob nichts ein, und keine Sperre hält ihn auf.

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

Eine Datei mit `match` ändert, wie der Amboss das genannte Item repariert und kombiniert. Ein fehlender Schlüssel behält den Vanilla-Weg bei, eine Datei nur mit `match` arbeitet also genau wie Vanilla. Das Umbenennen bleibt unberührt: Seine eine Stufe und die Kosten früherer Arbeit, die die Items tragen, kommen weiterhin zu jedem hier gesetzten Preis hinzu. JEI listet jede Ambossarbeit aus dem Ordner `anvils` in einer Kategorie Ambossarbeit, mit der linken Eingabe, der rechten Eingabe, dem Ergebnis und den Stufenkosten.

```json
{
  "match": "minecraft:iron_sword",
  "advancement": "mypack:sword_rite",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Schlüssel                                                                   | Pflicht | Wert                                                | Standard                               | Was er macht                                                                                                                                                                                           |
| --------------------------------------------------------------------------- | ------- | --------------------------------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `match`                                                                     | ja      | Itemname, `#` und ein Ore-Dictionary-Name, oder `*` |                                        | Das Item im linken Platz, für das die Regel gilt. Ein Itemname geht vor einem Ore-Dictionary-Namen und dieser vor `*`; bei zwei Gleichrangigen gewinnt die zuletzt geladene Datei                      |
| `advancement`                                                               | nein    | `namespace:path`                                    |                                        | Ein Fortschritt, den der Spieler haben muss, bevor die Regel greift. Ist er nicht erfüllt, antwortet der Amboss wie Vanilla                                                                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | nein    | wie die `needs`-Schlüssel eines Items               |                                        | Die Stand-Schlüssel, wie bei `needs` eines Items. Ist er nicht erfüllt, antwortet der Amboss wie Vanilla                                                                                               |
| `repairWith`                                                                | nein    | Itemname, `#` und ein Ore-Dictionary-Name, oder `*` | das eigene Reparaturmaterial des Items | Was es vom rechten Platz aus repariert                                                                                                                                                                 |
| `repairPerUnit`                                                             | nein    | Zahl über 0 bis 1                                   | `0.25`                                 | Der Anteil der vollen Haltbarkeit, den jedes Reparaturitem zurückgibt                                                                                                                                  |
| `repairCost`                                                                | nein    | int von 1 bis 32767 oder `{ "multiplier": n }`      | Vanilla                                | Die Stufen, die eine Reparatur kostet. Eine Zahl ersetzt den Vanilla-Preis, ein Multiplikator über 0 bis 100 skaliert ihn, gerundet und mindestens 1                                                   |
| `combineCost`                                                               | nein    | wie `repairCost`                                    | Vanilla                                | Dasselbe für das Vereinen zweier dieser Items                                                                                                                                                          |
| `bookCost`                                                                  | nein    | wie `repairCost`                                    | Vanilla                                | Dasselbe für ein verzaubertes Buch im rechten Platz                                                                                                                                                    |
| `penalty`                                                                   | nein    | `"vanilla"`, `"none"` oder `{ "factor": n }`        | `"vanilla"`                            | Wie die Kosten früherer Arbeit mit jeder Nutzung wachsen. Vanilla verdoppelt sie und zählt eins dazu, `none` lässt sie, wo sie sind, und ein Faktor von 0 bis 16 multipliziert sie und zählt eins dazu |
| `repair`                                                                    | nein    | boolean                                             | `true`                                 | `true`: Der Amboss repariert es. `false`: Der Amboss repariert es nicht                                                                                                                                |
| `combine`                                                                   | nein    | boolean                                             | `true`                                 | `true`: Der Amboss vereint zwei davon. `false`: Der Amboss vereint keine zwei davon; verzauberte Bücher wirken weiterhin                                                                               |
| `requires`                                                                  | nein    | Liste von Zeichenketten                             | keine                                  | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die alle vorhanden sein müssen, sonst wird die Datei übersprungen                                                                                    |

## Affixe und Fassungen

*herstellung, beute und handel*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Die Dateinamen sind deine Sache, nur die Ordner werden gelesen, und mehrere Dateien stapeln sich. Eine Affix-Datei nennt einen Gegenstand und die Boni, die er auswürfeln kann, eine Edelstein-Datei nennt einen Gegenstand, der in eine Fassung passt.

Ein passender Gegenstand wird einmal ausgewürfelt, sobald ein Spieler ihn zum ersten Mal hält, und behält, was er gewürfelt hat. Mit installiertem Baubles wird auch ein Gegenstand in einem Baubles-Slot ausgewürfelt, und ein Affix oder Edelstein mit `"slot": "worn"` ändert das Attribut des Trägers, solange der Gegenstand in einem Baubles-Slot steckt; der Bonus fällt weg, sobald er herausgenommen wird. Er zählt nie anderswo. Edelsteine kommen am Amboss für die Stufen des Edelsteins in die Fassungen des Gegenstands. Der Gegenstand darf sich nicht stapeln. Ein entferntes Paket lässt die ausgewürfelten Werte auf dem Stapel zurück.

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

| Schlüssel | Pflicht | Wert                           | Standard | Was er macht                                                                                                                          |
| --------- | ------- | ------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `item`    | ja      | Gegenstandsname oder `id:meta` |          | Der Gegenstand, der auswürfelt. Er darf sich nicht stapeln: ein stapelbarer Gegenstand ist ein Fehler und die Datei wird übersprungen |
| `rolls`   | nein    | `{ "min", "max" }`             | `1`      | Wie viele verschiedene Affixe er auswürfelt                                                                                           |
| `sockets` | nein    | `{ "min", "max" }`             | `0`      | Wie viele Edelstein-Fassungen er auswürfelt                                                                                           |
| `affixes` | ja      | Liste von Objekten             |          | Was er auswürfeln kann, jeder Eintrag wie unten. Ein Eintrag mit unbekanntem Attribut wird übersprungen                               |

Ein Ring, der einen getragenen Bonus auswürfelt:

```json
{
  "item": "mypack:lucky_ring",
  "rolls": { "min": 1, "max": 1 },
  "affixes": [
    { "name": "Hardy", "attribute": "generic.maxHealth", "min": 2.0, "max": 4.0, "operation": 0, "slot": "worn" }
  ]
}
```

Ein Edelstein mit demselben `slot` wirkt auf dieselbe Weise durch eine Fassung. Der Gegenstand darf sich nicht stapeln.

Jeder Eintrag in `affixes` kennt:

| Schlüssel   | Pflicht | Wert                                                                      | Standard | Was er macht                                                                                                                          |
| ----------- | ------- | ------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | nein    | Text oder Sprachschlüssel                                                 | keiner   | Die Zeile, die der Tooltip des Gegenstands dafür zeigt                                                                                |
| `attribute` | ja      | Attributname                                                              |          | Was er ändert, etwa `generic.attackDamage` oder `generic.maxHealth`                                                                   |
| `min`       | nein    | Zahl                                                                      | `0`      | Das Mindeste, das er addiert                                                                                                          |
| `max`       | nein    | Zahl                                                                      | `min`    | Das Meiste, das er addiert. Gleiche Werte geben einen genauen Bonus, sonst wird zwischen beiden gewürfelt                             |
| `operation` | nein    | `0`, `1` oder `2`                                                         | `0`      | `0` addiert zum Attribut, `1` multipliziert seinen Grundwert, `2` die Summe                                                           |
| `slot`      | nein    | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` oder `any` | `any`    | In welchem Slot der Gegenstand sein muss, damit der Bonus zählt. `worn` zählt nur, solange der Gegenstand in einem Baubles-Slot sitzt |
| `weight`    | nein    | int                                                                       | `1`      | Wie wahrscheinlich er neben den anderen ist. Die Affixe eines Gegenstands sind voneinander verschieden, nach Gewicht gezogen          |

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

| Schlüssel   | Pflicht | Wert                                                                      | Standard                       | Was er macht                                                                                                                                                           |
| ----------- | ------- | ------------------------------------------------------------------------- | ------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`      | ja      | Gegenstandsname oder `id:meta`                                            |                                | Der Edelstein, der in den rechten Slot des Ambosses kommt                                                                                                              |
| `name`      | nein    | Text oder Sprachschlüssel                                                 | der eigene Name des Edelsteins | Was der Tooltip zeigt, sobald der Edelstein in einer Fassung sitzt. Fehlt er, zeigt der Tooltip den Anzeigenamen des Edelstein-Gegenstands in der Sprache des Spielers |
| `attribute` | ja      | Attributname                                                              |                                | Was der Edelstein ändert                                                                                                                                               |
| `amount`    | nein    | Zahl                                                                      | `0`                            | Was er addiert                                                                                                                                                         |
| `operation` | nein    | `0`, `1` oder `2`                                                         | `0`                            | Wie bei einem Affix                                                                                                                                                    |
| `slot`      | nein    | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` oder `any` | `any`                          | Wie bei einem Affix, `worn` eingeschlossen                                                                                                                             |
| `levels`    | nein    | int                                                                       | `1`                            | Die Erfahrungsstufen, die das Einsetzen kostet, mindestens 1 und immer unter der Teuer-Grenze des Ambosses                                                             |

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

| Schlüssel     | Pflicht | Wert                    | Standard    | Was er macht                                                                                                                     |
| ------------- | ------- | ----------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment` | ja      | Verzauberungsname       |             | Für welche Verzauberung die Datei gilt                                                                                           |
| `off`         | nein    | boolean                 | `false`     | `true`: Der Tisch bietet sie nie an; Beute, Handel und Ambosse können es weiterhin. `false`: Der Tisch bietet sie wie gewohnt an |
| `weight`      | nein    | int, 1 oder mehr        | ihr eigenes | Wie oft sie gegenüber den anderen gewählt wird; in Vanilla reicht das von 1 für die seltensten bis 10                            |
| `minLevel`    | nein    | int, 1 oder mehr        | ihre eigene | Die niedrigste Stufe, die der Tisch anbietet                                                                                     |
| `maxLevel`    | nein    | int, 1 oder mehr        | ihre eigene | Die höchste Stufe, die der Tisch anbietet; sie darf über die eigene Höchststufe der Verzauberung hinausgehen                     |
| `requires`    | nein    | Liste von Zeichenketten | keine       | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die alle vorhanden sein müssen, sonst wird die Datei übersprungen              |

### Jedes Item

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Schlüssel        | Pflicht | Wert                                                | Standard                  | Was er macht                                                                                                                                                   |
| ---------------- | ------- | --------------------------------------------------- | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | ja      | Itemname, `#` und ein Ore-Dictionary-Name, oder `*` |                           | Das Item im Tisch. Ein Itemname geht vor einem Ore-Dictionary-Namen und dieser vor `*`; bei zwei Gleichrangigen gewinnt die zuletzt geladene Datei             |
| `enchantable`    | nein    | boolean                                             | Vanilla                   | `true` lässt den Tisch ein Item annehmen, das Vanilla abweist, und `false` weist eines ab, das er annehmen würde                                               |
| `enchantability` | nein    | int, 1 oder mehr                                    | der eigene Wert des Items | Wie gut es Verzauberungen annimmt: ein höherer Wert würfelt stärkere und mehr davon. In Vanilla reicht das von 1 bis 25; Diamantwerkzeuge haben 10, goldene 22 |
| `enchantments`   | nein    | Liste von Verzauberungsnamen                        | was zum Item passt        | Die einzigen Verzauberungen, die der Tisch dafür würfeln darf, ob sie sonst passen würden oder nicht                                                           |
| `requires`       | nein    | Liste von Zeichenketten                             | keine                     | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die alle vorhanden sein müssen, sonst wird die Datei übersprungen                                            |

Ein verzauberbar gemachtes Item ohne eigene Verzauberbarkeit braucht auch `enchantability`, sonst wird nie etwas dafür gewürfelt.

### Der ganze Tisch

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "advancement": "mypack:enchanter_rite",
  "keepLapis": true
}
```

| Schlüssel                                                                   | Pflicht | Wert                                  | Standard    | Was er macht                                                                                                                                                                                                                                                                                                                                                                               |
| --------------------------------------------------------------------------- | ------- | ------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `enchantLevels`                                                             | nein    | Liste von 3 ints, je 1 oder mehr      | gewürfelt   | Die Stufe, die jeder Platz von oben nach unten statt der gewürfelten verlangt; auch seine Verzauberungen werden auf dieser Stufe gewürfelt                                                                                                                                                                                                                                                 |
| `enchantCosts`                                                              | nein    | Liste von 3 ints, je 0 oder mehr      | `[1, 2, 3]` | Die Stufen, die jeder Platz bei der Wahl abzieht                                                                                                                                                                                                                                                                                                                                           |
| `lapisCosts`                                                                | nein    | Liste von 3 ints, je 1 oder mehr      | `[1, 2, 3]` | Der Lapislazuli, den jeder Platz bei der Wahl nimmt und der im Tisch liegen muss                                                                                                                                                                                                                                                                                                           |
| `shelfCap`                                                                  | nein    | int, 0 oder mehr                      | `15`        | Wie viele Bücherregale höchstens zählen                                                                                                                                                                                                                                                                                                                                                    |
| `shelfPower`                                                                | nein    | Zahl von 0 bis 16                     | `1`         | Wie viel jedes Bücherregal zählt, über alle zusammen gerundet                                                                                                                                                                                                                                                                                                                              |
| `keepLapis`                                                                 | nein    | boolean                               | `false`     | `true`: Lapislazuli, der in den Tisch gelegt wird, bleibt beim Schließen des Bildschirms dort, dem nächsten Spieler, der den Tisch öffnet, angezeigt wird und beim Abbau des Tisches herausfällt. Ein zweiter Spieler, der den Tisch öffnet, während ein anderer ihn offen hat, findet den Platz leer. `false`: Der Lapislazuli geht beim Schließen des Bildschirms an den Spieler zurück. |
| `advancement`                                                               | nein    | `namespace:path`                      | keiner      | Ein Fortschritt, den der Spieler haben muss, um den Tisch überhaupt zu benutzen. Ist er nicht erfüllt, tut der Klick auf Verzauberung nichts                                                                                                                                                                                                                                               |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | nein    | wie die `needs`-Schlüssel eines Items | keine       | Die Stand-Schlüssel, wie bei `needs` eines Items. Ist er nicht erfüllt, tut der Klick auf Verzauberung nichts                                                                                                                                                                                                                                                                              |
| `requires`                                                                  | nein    | Liste von Zeichenketten               | keine       | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die alle vorhanden sein müssen, sonst wird die Datei übersprungen                                                                                                                                                                                                                                                                        |

Ist Quarks Matrix Enchanting aktiv, behält der eigene Tisch von Quark seinen Lapislazuli, und `keepLapis` entfällt.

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

Bei `bedSetsSpawn` auf `false` zeigt der Bettbildschirm den Button Spawnpunkt setzen, wenn das Bett nicht der Spawnpunkt des Spielers ist, eine blaue Zeile, wenn es das ist, eine rote Zeile, wenn der Spieler noch keinen Spawnpunkt hat und dieses Bett ihn wird, und eine grüne Zeile, sobald der Button ihn verschoben hat. Ein mit `/spawnpoint` gesetzter Spawnpunkt zählt als einer, den der Spieler hat. Bei `bedSpawnByDay` sagt eine Chatzeile, dass der Spawnpunkt gesetzt wurde. Ein Spieler ohne RDPL auf dem Client bekommt keinen Button, und der Spawnpunkt bleibt, wo er war.

Steht `rules.sleep` einer Umgebung auf `false`, kann in dieser Dimension gar nicht geschlafen werden ([Umgebungen](06-the-world-1.md#umgebungen)).

## Blockdrops

*herstellung, beute und handel*

`<namespace>/block_drops/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Vanilla-Blöcke in 1.12 haben keine Beutetabellen, ein Pack konnte also den Drop seiner eigenen Blöcke erweitern, aber Stein, ein Erz oder den Block eines anderen Mods nicht anrühren. Das hier kann es: Eine Regel nennt einen Block und das, was ein Spieler beim Abbau zusätzlich zu den üblichen Drops bekommt, oder an deren Stelle.

```json
{
  "block": "minecraft:stone",
  "meta": 0,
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

Eine Regel kann ein Skript an Stelle ihrer Drops oder neben ihnen ausführen. Diese hier führt eine Skriptdatei mit einem Argument und einer gemeinsamen Einbindung aus und lässt selbst nichts fallen:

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
| `requires`                                                                                              | nein                   | Liste von Zeichenketten                   | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                    |
| `block`                                                                                                 | ja                     | Block-ID                                  |          | Der Block, den die Regel beobachtet                                                                                                                                                                                                                                      |
| `meta`                                                                                                  | nein                   | int                                       | `-1`     | Nur diese Metadaten des Blocks; `-1` ist jeder Zustand                                                                                                                                                                                                                   |
| `replace`                                                                                               | nein                   | boolean                                   | `false`  | Ob die üblichen Drops verworfen werden, bevor diese gewürfelt werden. `true`: Sie werden verworfen. `false`: Sie bleiben erhalten                                                                                                                                        |
| `advancement`                                                                                           | nein                   | `namespace:path`                          | keiner   | Die Regel gilt nur für einen Spieler, der diesen Fortschritt hat, sodass derselbe Block vorher das eine und nachher das andere fallen lassen kann                                                                                                                        |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein                   | wie in einer Rezeptsperre                 | keine    | Der Stand, den der Spieler braucht, der den Block abbaut, geprüft wie bei einer Rezeptsperre. Ein Abbau ohne Spieler erfüllt nie einen                                                                                                                                   |
| `luckAtLeast`, `luckAtMost`                                                                             | nein                   | float                                     | keiner   | Das Attribut Luck des Spielers muss mindestens oder höchstens diesem Wert entsprechen. Ein Abbau ohne Spieler erfüllt nie eine davon                                                                                                                                     |
| `once`                                                                                                  | nein                   | Objekt                                    | keiner   | Die Regel greift für jeden Spieler nur einmal. `per` muss `player` sein und `grant` die ID eines Fortschritts. Die Regel gilt für einen Spieler, der diesen Fortschritt noch nicht hat, und der Fortschritt wird ihm gegeben, sobald die Regel gelaufen ist. Siehe unten |
| `runs`                                                                                                  | nein                   | Funktions-ID                              | keiner   | Eine Funktion, die jedes Mal läuft, wenn die Regel gilt, als der Spieler, der den Block abgebaut hat, oder am Block, wenn kein Spieler ihn abgebaut hat. Eine Funktion, die kein Pack liefert, wird geloggt                                                              |
| `where`                                                                                                 | nein                   | Objekt                                    | keine    | `dimensions`, `environments`, `seasons`, `biomes` und `structures`, geprüft am Block. Fehlt es, gilt überall                                                                                                                                                             |
| `when`                                                                                                  | nein                   | Objekt                                    | keine    | Prüft den Bruch mit denselben Schlüsseln wie das `when` einer Karte. Fehlt er, findet keine Prüfung statt                                                                                                                                                                |
| `script`                                                                                                | nein                   | Text                                      | keine    | Inline-Skripttext anstelle von `scriptFile`, nie beides. Er sieht `pos`, die Position des Blocks, mit `drops` und `state` daneben. `"cancel"` als Rückgabe leert die Drops                                                                                               |
| `scriptFile`                                                                                            | nein                   | `scripts/<name>.js`                       | keine    | Eine Skriptdatei, die wie `script` läuft, an seiner Stelle                                                                                                                                                                                                               |
| `args`                                                                                                  | nein                   | Objekt                                    | keine    | Die Werte, die das Skript als `args` liest. Ein Wert, der kein Objekt ist, wird ins Log geschrieben und ignoriert                                                                                                                                                        |
| `include`                                                                                               | nein                   | `scripts/<name>.js` oder eine Liste davon | keine    | Skriptdateien, die zuerst laufen, im selben Gültigkeitsbereich wie das Skript                                                                                                                                                                                            |
| `drops`                                                                                                 | nein, mit einem Skript | Liste von Drops                           |          | Jeder wird für sich gewürfelt, wenn ein Spieler den Block abbaut                                                                                                                                                                                                         |

Jeder Drop:

| Schlüssel    | Pflicht                    | Wert                          | Standard | Was er macht                                                                                                                                               |
| ------------ | -------------------------- | ----------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | ja, außer mit `experience` | Item-ID                       |          | Was fällt, mit Metadaten wie `minecraft:dye:4`                                                                                                             |
| `experience` | nein                       | Zahl oder `low-high`          |          | Statt eines Gegenstands so viel Erfahrung als Kugeln, gleichmäßig innerhalb der Spanne gewürfelt. `chance` und `silkTouch` gelten wie bei einem Gegenstand |
| `count`      | nein                       | Zahl oder `low-high`          | `1`      | Wie viele, gleichmäßig innerhalb des Bereichs gewürfelt                                                                                                    |
| `chance`     | nein                       | float                         | `1.0`    | Die Wahrscheinlichkeit, dass der Drop überhaupt fällt, `0.05` ist einmal in zwanzig Abbauten                                                               |
| `fortune`    | nein                       | int                           | `0`      | Bis zu so viele extra pro Stufe Glück auf dem Werkzeug                                                                                                     |
| `silkTouch`  | nein                       | `either`, `only` oder `never` | `either` | Ob der Drop ein Werkzeug mit Behutsamkeit braucht, eines ablehnt oder sich nicht darum kümmert                                                             |

Regeln sehen nur den Abbau durch einen Spieler; Explosionen, Kolben und Mob-Zerstörung würfeln nichts. Mehrere Regeln für einen Block gelten alle, ein `replace` auf irgendeiner davon leert zuerst die üblichen Drops.

Ein `when` nimmt ebenfalls ein `script`-Element an. Eine Regel mit Skript und ohne Drops ist gültig. Das Skript läuft nach der Funktion `runs`, und ein Skript, das `"cancel"` zurückgibt, leert die Drops dieses Abbaus. Der ganze Skriptvertrag steht unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition).

**Ein Tag in `block`.** Schreibe einen Ore-Dictionary-Namen mit einem `#` davor, etwa `"#oreIron"`, und die Regel gilt für jeden Block, der einen Gegenstand unter diesem Namen im Ore Dictionary hat. Ein Name mit Doppelpunkt, etwa `"#forge:ores/iron"`, wird in seinen Ore-Dictionary-Namen umgewandelt, wo es einen gibt. Ein Name, den es auf dieser Version nicht gibt, oder einer ohne Mitglieder, wird geloggt, und die Datei wird ignoriert. `meta` gilt weiterhin für die passenden Blöcke. Die Mitglieder werden beim ersten Bedarf der Regel ermittelt und nach einem Neuladen erneut.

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
  "replant": true,
  "age": 7,
  "advancement": "mypack:farmer"
}
```

| Schlüssel                                                                                               | Pflicht | Wert                        | Standard                                 | Was er macht                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | ------- | --------------------------- | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crops`                                                                                                 | ja      | Liste von Block-IDs         |                                          | Die Pflanzenblöcke, die per Rechtsklick geerntet werden, aus Vanilla oder einem Pack. Ein Block, den nichts registriert, wird mit einer Logzeile übersprungen |
| `age`                                                                                                   | nein    | int                         | das höchste `age`, das der Block erlaubt | Das Alter, ab dem eine Pflanze als reif gilt, für jede Pflanze in der Datei                                                                                   |
| `replant`                                                                                               | nein    | boolean                     | `true`                                   | Ob die Pflanze an Ort und Stelle auf Alter 0 zurückgeht. `true`: Sie geht zurück. `false`: Sie wird entfernt, sobald ihre Drops draußen sind                  |
| `advancement`                                                                                           | nein    | Text                        | keiner                                   | Ein Fortschritt, den der Spieler haben muss, damit diese Datei für ihn wirkt. Ohne ihn gilt die Datei für alle                                                |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein    | wie bei einem Rezeptschloss | keine                                    | Der Stand, den ein Spieler braucht, damit diese Datei für ihn wirkt, geprüft wie bei einem Rezeptschloss                                                      |
| `requires`                                                                                              | nein    | Liste von Strings           | keine                                    | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                        |

Jeder Block mit einer ganzzahligen Eigenschaft `age` kann genannt werden. Eine Pflanze, die nicht reif ist, ein schleichender Spieler, ein Zuschauer und ein Spieler, dem `advancement` oder der Stand fehlt, bleiben beim üblichen Rechtsklick. Die Ernte fragt zuerst das Ereignis zum Abbauen des Blocks ab, sodass Claims, Zonen und Skripte sie ablehnen können, und sie zählt die Block-Statistik und kostet die Erschöpfung wie das Abbauen eines Blocks. Die Drops sind die, die das Abbauen der Pflanze ergäbe, mit dem Glück des gehaltenen Werkzeugs und allen Regeln unter Blockdrops; das Neupflanzen nimmt ihnen einen Samen der Pflanze, wenn sie einen haben. Die Aufgabe `harvestFarmland` eines Dorfbewohners ist davon getrennt und unverändert.

## Adernabbau

*herstellung, beute und handel*

`<namespace>/veins/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Wer ein Erz mit einer Spitzhacke abbaut, bricht normalerweise nur diesen einen Block. Eine Datei hier benennt eine Gruppe von Blöcken und die Werkzeuge, die sie in einem Zug abbauen: Bricht ein Spieler im Überlebensmodus einen Block der Gruppe mit einem dieser Werkzeuge in der Haupthand, brechen auch die angrenzenden Blöcke derselben Art, die nächsten zuerst, bis zu einem Limit. Ohne Datei ändert sich nichts, und ein Pack, das die Wahl dem Spieler überlassen will, setzt einen `config:`-Eintrag in `requires`, wie unter Pack-Optionen beschrieben.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:log", "meta": 0 }],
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
| `advancement`                                                                                           | nein    | Text                                                                                                    | keine    | Ein Fortschritt, den der Spieler haben muss, damit die Gruppe für ihn gilt. Ohne ihn gilt sie für alle                                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein    | wie bei einem Rezeptschloss                                                                             | keine    | Der Stand, den ein Spieler braucht, damit diese Gruppe für ihn wirkt, geprüft wie bei einem Rezeptschloss. Ein Fake-Spieler löst nie Adern aus |
| `requires`                                                                                              | nein    | Liste von Strings                                                                                       | keine    | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                         |

Angrenzend heißt, sich an einer Fläche, Kante oder Ecke zu berühren, ein Block hat also 26 Nachbarn. Nur im Überlebensmodus: Spieler im Kreativ- oder Zuschauermodus brechen wie gewohnt einen Block. Es endet, wenn das Werkzeug kaputtgeht oder der Nahrungswert des Spielers 0 erreicht. Jeder zusätzliche Block gibt seine üblichen Drops, mit dem Glück des gehaltenen Werkzeugs und allen Regeln unter Blockdrops, und nutzt das Werkzeug um eine Verwendung ab. Auf einem Block, den eine Härtegruppe behält, läuft es nicht. Es sind reine Server-Packdaten, auf dem Client wird nichts gebraucht. Eine Datei ohne gültige Blöcke oder Werkzeuge wird mit einer Fehlerzeile ignoriert.

## Fallende Säulen

*herstellung, beute und handel*

`<namespace>/columns/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Bricht ein Spieler einen Block, bricht auch die Reihe gelisteter fallender Blöcke (Kies, Sand) direkt darüber mit, bis zu einer Grenze. Jeder Block löst sein eigenes Bruch-Ereignis aus, sodass Claims und Schutz es stoppen können, und die Säule nimmt keine Werkzeugabnutzung, kein Glück, keine Behutsamkeit, kein Schmelzen und keinen Hunger, egal was in der Hand liegt.

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand", "meta": 0}],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1},
  "dropRules": true,
  "advancement": "mypack:found_gravel"
}
```

| Schlüssel                                                                                               | Pflicht | Wert                                                                                                    | Standard | Was er macht                                                                                                                                                         |
| ------------------------------------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | nein    | Liste von Strings                                                                                       | keine    | Mod-IDs, die geladen sein müssen, wie überall sonst.                                                                                                                 |
| `blocks`                                                                                                | ja      | Liste von Block-IDs, mit `meta` (1.12.2) oder `properties` (1.20.1 und neuer) wie bei einer Härtegruppe |          | Blockangaben, in derselben Form wie `blocks` beim Adernabbau.                                                                                                        |
| `limit`                                                                                                 | nein    | int, 1 bis 256                                                                                          | `256`    | Höchstzahl der Blöcke, die über dem gebrochenen Block entfernt werden.                                                                                               |
| `includeSelf`                                                                                           | nein    | bool                                                                                                    | `false`  | `true`: Das Brechen eines gelisteten Blocks entfernt auch die gelisteten Blöcke darüber. `false`: Es entfernt nur den gebrochenen Block.                             |
| `unlessSneaking`                                                                                        | nein    | bool                                                                                                    | `false`  | `true`: Ein schleichender Spieler bricht nur den einen Block. `false`: Schleichen macht keinen Unterschied.                                                          |
| `alternate`                                                                                             | nein    | Objekt mit `item` und `chance` (0 bis 1)                                                                | keine    | Jeder Säulenblock droppt `item` bei einem erfolgreichen Wurf, sonst seinen eigenen Blockgegenstand. Ohne ihn droppt jeder Block seine normale Beute bei Glück 0.     |
| `dropRules`                                                                                             | nein    | bool                                                                                                    | `false`  | `true`: Die Drops jedes Säulenblocks laufen durch jede Regel unter Block-Drops, wie es bei einer Ernte geschieht. `false`: Diese Regeln erfassen keine Säulen-Drops. |
| `advancement`                                                                                           | nein    | Text                                                                                                    | keiner   | Ein Fortschritt, den der Spieler haben muss, damit diese Datei für ihn wirkt. Ohne ihn gilt die Datei für alle.                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein    | wie bei einem Rezeptschloss                                                                             | keine    | Der Stand, den ein Spieler braucht, damit diese Datei für ihn wirkt, geprüft wie bei einem Rezeptschloss.                                                            |

Fake-Spieler lösen nie eine Säule aus, und Spieler im Kreativmodus erhalten keine Drops. Dateien stapeln sich; benutzt wird die erste Datei, deren Blöcke den Block über dem gebrochenen halten. Beim Laden steht im Log `Loaded N falling column group(s)`, und eine Datei, die keinen registrierten Block nennt oder ein fehlerhaftes `alternate` hat, meldet einen Fehler.

## Laubzerfall

*herstellung, beute und handel*

`<namespace>/leaf_decay/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, eine Datei enthält eine Regel, und mehrere Dateien stapeln sich.

Wird ein Stamm oder ein anderer Block entfernt, der Laub hält, werden die abgedeckten Blätter im Umkreis von 4 Blöcken zum Zerfall markiert, und nach einer zufälligen Verzögerung zwischen `minTicks` und `maxTicks` wird ein Zerfalls-Tick angesetzt, statt auf die zufälligen Ticks von Vanilla zu warten. Ob ein Blatt wirklich fällt, entscheidet dann der Vanilla-Zerfall selbst: Laub, das noch mit einem Stamm verbunden ist, bleibt, und vom Spieler gesetztes Laub wird nie angetastet.

```json
{
  "blocks": ["minecraft:leaves", "minecraft:leaves2"],
  "tag": ["#treeLeaves"],
  "except": {"blocks": [{"block": "minecraft:leaves2", "meta": 1}]},
  "dimensions": ["overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Schlüssel    | Pflicht         | Wert                                                                                                    | Standard       | Was er macht                                                                                                                                   |
| ------------ | --------------- | ------------------------------------------------------------------------------------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | nein            | Liste von Strings                                                                                       | keine          | Mod-IDs, die geladen sein müssen, wie überall sonst.                                                                                           |
| `blocks`     | eins von dreien | Liste von Block-IDs, mit `meta` (1.12.2) oder `properties` (1.20.1 und neuer) wie bei einer Härtegruppe |                | Laubblöcke, die die Regel abdeckt, in derselben Form wie `blocks` bei den fallenden Säulen.                                                    |
| `tag`        | eins von dreien | Liste von Strings                                                                                       |                | Ore-Dictionary-Namen mit führendem `#`, etwa `#treeLeaves`. Auch eine Block-ID wird angenommen. Die Namen werden beim ersten Gebrauch gelesen. |
| `all`        | eins von dreien | bool                                                                                                    | `false`        | `true`: Jeder Laubblock, der zerfallen kann, wird abgedeckt. `false`: Die Laubblöcke werden nicht abgedeckt.                                   |
| `except`     | nein            | Objekt mit `blocks` und `tag`                                                                           | keine          | Laub, das die Regel nicht abdeckt, auch wenn die Schlüssel oben es nennen, in denselben Formen.                                                |
| `dimensions` | nein            | Liste von Dimensions-IDs oder -Namen                                                                    | jede Dimension | Die Dimensionen, in denen die Regel gilt, nach ID oder Name, etwa `-1` oder `the_nether`.                                                      |
| `minTicks`   | nein            | int, 1 bis 1200                                                                                         | `10`           | Kürzeste Verzögerung bis zum Zerfalls-Tick eines Blatts.                                                                                       |
| `maxTicks`   | nein            | int, 1 bis 1200                                                                                         | `60`           | Längste Verzögerung. Sie darf nicht unter `minTicks` liegen.                                                                                   |

Eine Regel braucht mindestens eines von `blocks`, `tag` oder `all`; eine Datei ohne eines davon wird mit einer Fehlerzeile ignoriert, ebenso eine, deren `maxTicks` unter `minTicks` liegt. Die erste Regel in der Dateireihenfolge, die das Blatt und die Dimension abdeckt und es nicht ausnimmt, bestimmt die Verzögerung. Abgedeckt werden nur Blätter, die Vanilla zerfallen lässt, und nur in geladenen Chunks. Ein Mod-Laubblock, der `updateTick` überschreibt, bekommt pro Auslöser einen zusätzlichen Tick, und Laub aus Dynamic Trees wird nie angefasst, auch wenn eine Datei es auflistet. Das sind Server-Paketdaten und brauchen nichts auf dem Client; ohne Datei entsteht keine zusätzliche Arbeit, und Laub verhält sich wie bisher. Beim Laden steht im Log `Loaded N leaf decay rule(s)`, und eine Datei, die weder einen registrierten Block noch einen Tag nennt, meldet `Leaf decay <key> names no registered blocks, ignoring it`.

## Regeln für Baumwachstum

*herstellung, beute und handel*

`<namespace>/tree_growth/*.json`

Eine Regel gibt Setzlingen, die nicht deine sind, wachsende Bäume: den Vanilla-Setzlingen oder denen anderer Mods. Sie hat dieselben Wachstumsschlüssel wie der `sapling`-Block unter [Setzlinge](03-blocks-and-items-1.md#setzlinge), und sie registriert nichts. Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

```json
{
  "saplings": ["minecraft:sapling:0", { "block": "minecraft:sapling", "meta": 2 }, "#treeSapling"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:sapling:2", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Schlüssel                                     | Pflicht | Wert                          | Standard                                             | Was er macht                                                                                                                                                                                                                                                                                                                                                                               |
| --------------------------------------------- | ------- | ----------------------------- | ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `saplings`                                    | ja      | ein Ziel oder eine Liste      |                                                      | Die Setzlingszustände, die die Regel nimmt. Ein Ziel ist `"minecraft:sapling:0"` (Block, dann Meta), `{ "block": "minecraft:sapling", "meta": 2 }` oder `"#treeSapling"`, ein Ore-Dictionary-Name, der über das Item des Blocks und seine fallengelassene Meta passt. Treffen zwei Regeln auf denselben Zustand, gewinnt die zuerst geladene, und die andere schreibt eine Warnung ins Log |
| `chance`                                      | nein    | Zahl von `0` bis `1`          | keine: der eigene Zufallstick des Blocks entscheidet | Odds, dass ein Zufalls- oder Wachstumstick zählt, `0.2` für eins zu fünf. Ist sie gesetzt, entscheidet RDPL den Zufallstick des Setzlings statt des Blocks                                                                                                                                                                                                                                 |
| `light`                                       | nein    | ganze Zahl, wie bei Setzlinge | keine: der eigene Zufallstick des Blocks entscheidet | Ist er gesetzt, entscheidet RDPL den Zufallstick des Setzlings statt des Blocks                                                                                                                                                                                                                                                                                                            |
| jeder andere Wachstumsschlüssel bei Setzlinge | nein    | wie bei Setzlinge             | wie bei Setzlinge                                    | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` und `waterRange` funktionieren hier genauso                                                                                                                                                                               |

Ohne `trees` ändert eine Regel nur, was ihre anderen Schlüssel ändern. Eine Regel ohne Schlüssel außer `saplings` schreibt eine Warnung ins Log und tut nichts.

Eine Regel liest nie `stages`, `soil`, `log`, `leaves`, `height`, `structure` oder `structures`: die eigene Stufe des Blocks, sein Überlebenstest und sein eigener Baum entscheiden das. Eine Regel, die einen deiner RDPL-`sapling`-Blöcke nennt, wird mit einer Warnung übersprungen, weil dessen eigenes JSON seine Regel ist. Ein passender Block, der kein Knochenmehl annimmt und keine Zufallsticks bekommt, wird mit einer Warnung übersprungen, da RDPL ihn nicht starten kann.

Dynamic-Trees-Setzlinge bleiben immer Dynamic Trees überlassen. Eine Regel, die einen nennt, wird übersprungen, und das Log sagt es.

Wachstum durch Chance und durch Zufallstick braucht randomTickSpeed über 0; bei 0 wächst nichts dieser Art. Ein Setzling, den Weltgenerierung oder eine Struktur unter einer `time`-Regel gesetzt hat, startet nur durch einen Zufallstick, also wartet er bei randomTickSpeed 0, während ein Setzling, den ein Spieler gesetzt hat, wächst.

## Blumenausbreitung

*herstellung, beute und handel*

`<namespace>/flower_spreads/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Knochenmehl auf Gras lässt hohes Gras und die eigenen Blumen des Bioms wachsen. Eine Datei hier fügt um den Block Blumen deiner Wahl aus einem beliebigen Mod hinzu, egal ob ein Spieler oder ein Spender das Knochenmehl benutzt. Das Vanilla-Wachstum läuft weiter, also kommen diese Blumen zusätzlich dazu. Eine Blume wird nie an einer Stelle gesetzt, an der der Benutzer des Knochenmehls sie nicht setzen könnte: Ein Claim, der sein Setzen verbietet, oder eine Zone, deren Liste `places` diese Blume ablehnt, überspringt die Stelle. Ohne Datei ändert sich nichts; ein Paket, das die Wahl dem Spieler überlassen will, setzt einen `config:`-Eintrag in `requires`, wie unter Pack-Optionen beschrieben.

```json
{
  "on": ["minecraft:grass"],
  "flowers": ["minecraft:red_flower:1", {"block": "minecraft:yellow_flower"}],
  "oreDict": ["flowerCustom"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Schlüssel  | Pflicht | Wert                                                                                                    | Standard                                                               | Was er macht                                                                                                                                                                                |
| ---------- | ------- | ------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | nein    | Liste von Strings                                                                                       | keine                                                                  | Mod-IDs, die geladen sein müssen, oder `config:`-Optionen, wie überall sonst.                                                                                                               |
| `on`       | nein    | Liste von Block-IDs, mit `meta` (1.12.2) oder `properties` (1.20.1 und neuer) wie bei einer Härtegruppe | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 und neuer) | Blöcke, auf denen Knochenmehl benutzt wird. Jeder Block, den Knochenmehl wachsen lassen kann, etwa eine Feldfrucht, funktioniert.                                                           |
| `flowers`  | nein    | Liste von Block-IDs, mit `meta` oder `properties`                                                       | keine                                                                  | Zu setzende Blumen. Ein Block ohne `meta` oder `properties` setzt jeden seiner Zustände.                                                                                                    |
| `oreDict`  | nein    | Liste von Erznamen (nur 1.12.2)                                                                         | keine                                                                  | Jeder Block, der unter diesen Erznamen registriert ist, kommt zu den Blumen hinzu.                                                                                                          |
| `tag`      | nein    | Liste von Block-Tags (1.20.1 und neuer)                                                                 | keine                                                                  | Jeder Block mit diesen Tags kommt zu den Blumen hinzu.                                                                                                                                      |
| `everyMod` | nein    | bool                                                                                                    | `false`                                                                | `true`: Jede Blume jedes Mods kommt hinzu: auf 1.12.2 jeder Blumenblock, auf 1.20.1 und neuer der Tag `minecraft:small_flowers` ohne Verwelkte Rose. `false`: Nicht jede Blume kommt hinzu. |
| `radius`   | nein    | int, 1 bis 8                                                                                            | `3`                                                                    | Wie weit vom Block entfernt Blumen im Kreis liegen dürfen.                                                                                                                                  |
| `count`    | nein    | int, 1 bis 64                                                                                           | `4`                                                                    | Höchstzahl der Blumen, die pro Verwendung von Knochenmehl gesetzt werden.                                                                                                                   |

Eine Blume kommt nur in Luft, eine Ebene über dem Bodenniveau des benutzten Blocks oder einen Block höher oder tiefer, und nur dort, wo diese Blume bleiben kann, nie in den Block direkt über dem benutzten. Die Blumenliste wird bei jeder Verwendung gelesen, sodass Tags und Erznamen, die andere Mods spät füllen, trotzdem zählen. Dateien stapeln sich; benutzt wird die erste Datei, deren `on` den Block enthält. Eine Datei braucht mindestens eines von `flowers`, `oreDict`, `tag` oder `everyMod`. Beim Laden steht im Log `Loaded N flower spread rule(s)`, und eine Datei ohne registrierten `on`-Block oder ohne Blumenquelle erzeugt einen Fehler im Log und wird ignoriert. Auf 1.20.1 und neuer warnt eine Datei mit `oreDict` im Log, `tag` zu verwenden. Sie ist Serverdaten und braucht auf dem Client nichts.

## Tragen

*herstellung, beute und handel*

`<namespace>/carries/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Wer schleicht und mit leerer Haupthand rechtsklickt, hebt einen aufgeführten Block oder ein aufgeführtes Mob auf; Schleichen und Rechtsklick auf einen Block setzt es an der angeklickten Seite wieder ab. Ein getragener Block behält seine Blockentitätsdaten, ein getragenes Mob alle seine Entitätsdaten. Der Träger bewegt sich mit halber Geschwindigkeit, eine Zeile über der Schnellleiste nennt das Getragene, und das Getragene bleibt in den Spielerdaten über erneutes Verbinden und über den Tod hinweg erhalten, sofern `onDeath` nichts anderes sagt. Die Zeilen der Aktionsleiste werden als fertiger Text gesendet, sodass auch ein Client ohne den Mod sie liest.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "meta": 2 }],
  "mobs": ["minecraft:cow", "minecraft:sheep"],
  "advancement": "mypack:strong_back",
  "onDeath": "drop",
  "includeVariants": true
}
```

| Schlüssel                                                                                               | Pflicht | Wert                                    | Standard | Was er macht                                                                                                                                                                                                                                                                                                         |
| ------------------------------------------------------------------------------------------------------- | ------- | --------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | nein    | Text                                    | keiner   | Ein Fortschritt, den der Spieler haben muss, um aufzuheben, was diese Datei auflistet. Ohne ihn gilt die Datei für alle                                                                                                                                                                                              |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein    | wie bei einem Rezeptschloss             | keine    | Der Stand, den ein Spieler braucht, um aufzuheben, was diese Datei auflistet, geprüft wie bei einem Rezeptschloss. Ein Spieler, dem er fehlt, bekommt die übliche Ablehnungszeile                                                                                                                                    |
| `onDeath`                                                                                               | nein    | `keep`, `drop`, `release`               | `keep`   | Was mit einem Getragenen passiert, wenn der Träger stirbt. `keep`: es bleibt in den Daten des Spielers. `drop`: ein Block fällt als Item, ein Mob wird freigelassen. `release`: ein Block wird dort abgelegt, wo der Spieler starb, oder fällt als Item, wenn dieser Platz belegt ist, und ein Mob wird freigelassen |
| `blocks`                                                                                                | nein    | Liste von Block-IDs oder Match-Objekten | keine    | Die Blöcke, die getragen werden können, aus Vanilla oder aus einem Pack. Jeder Eintrag ist geschrieben wie ein `blocks`-Eintrag beim Adernabbau: eine ID, `modid:block:meta` oder ein Objekt mit `block` und `meta`. Ein Block, den nichts registriert, wird mit einer Logzeile übersprungen                         |
| `mobs`                                                                                                  | nein    | Liste von Entitäts-IDs                  | keine    | Die Mobs, die getragen werden können, nach Entitäts-ID, vanilla oder aus einem Pack. Eine ID, die nichts registriert, wird mit einer Logzeile übersprungen                                                                                                                                                           |
| `includeVariants`                                                                                       | nein    | Boolean                                 | `false`  | `true`: Die Mobs, die diese Datei nennt, decken auch die darauf basierenden Entity-Varianten ab. `false`: Nur die genauen IDs werden getragen                                                                                                                                                                        |
| `requires`                                                                                              | nein    | Liste von Strings                       | keine    | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                               |

Nur IDs, keine Tags. Zweiteilige Strukturen wie Türen, hohe Pflanzen und Betten lassen sich nicht tragen, ebenso wenig geschützte Blöcke oder Blöcke mit einer Härte unter 0. Passagiere eines Mobs werden beim Aufheben abgesetzt, eine Leine wird nicht gesondert behandelt, und am Träger wird nichts gezeichnet. Getragene Daten werden bei Spiel-Upgrades nicht per Data Fixer angepasst, und ein Getragenes, dessen Block oder Mob sich nicht mehr auflösen lässt, wird mit einer Fehlerzeile im Log gelöscht. Ein schleichendes Pack-Mob mit Lager-GUI wird aufgehoben, statt dass die GUI öffnet.

## Gepaarte Türen

*herstellung, beute und handel*

`<namespace>/paired_doors/*.json`

Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich.

Eine Tür, die neben einer anderen Tür mit gespiegelten Scharnieren steht, bewegt sich mit ihr. Benutzt ein Spieler eine davon, ändert ein Redstone-Signal sie oder öffnet bzw. schließt ein Mob sie, öffnet oder schließt ihr Partner sich passend, so dass sich eine Doppeltür wie eine einzige Tür verhält. Ohne Datei ändert sich nichts; ein Pack, das die Paarung zur Wahl des Spielers machen will, setzt einen `config:`-Eintrag in `requires`, wie unter Pack-Optionen beschrieben.

```json
{
  "requires": [],
  "blocks": ["minecraft:wooden_door", {"block": "mypack:gate_door"}],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Schlüssel        | Pflicht | Wert                                          | Standard | Was er macht                                                                                                                                                                                                                                                                         |
| ---------------- | ------- | --------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`       | nein    | Liste von Strings                             | keine    | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie überall.                                                                                                                                                                                           |
| `blocks`         | nein    | Liste von Block-IDs oder Objekten mit `block` | keine    | Die Türen, die diese Regel abdeckt. Nur IDs schreiben: der Meta-Wert einer Tür speichert Ausrichtung und Offen-Zustand, nicht die Art, also lässt sich damit keine Tür herausgreifen. Eine Regel braucht `blocks` oder `all`, sonst wird eine Fehlerzeile geloggt und sie ignoriert. |
| `all`            | nein    | bool                                          | `false`  | `true`: Jede Tür jeder Mod zählt, ohne Liste. `false`: Nur die Türen auf der Liste zählen.                                                                                                                                                                                           |
| `unlessSneaking` | nein    | bool                                          | `true`   | `true`: ein schleichender Spieler bewegt nur die Tür, die er benutzt hat. `false`: Schleichen macht keinen Unterschied.                                                                                                                                                              |
| `mobs`           | nein    | bool                                          | `false`  | `true`: Eine Tür, die ein Mob, ein Befehl oder fremder Modcode verändert, bewegt auch ihren Partner. `false`: Das heutige Verhalten, die Tür bewegt sich allein.                                                                                                                     |

Zwei Türen paaren sich, wenn der Partner direkt neben der Tür steht, das gespiegelte Scharnier und dieselbe Ausrichtung hat, von derselben Regel abgedeckt wird, im selben Offen-Zustand ist, in dem die Tür vor der Änderung war, und sich per Hand gleich öffnen lässt. Eisentüren paaren sich mit Eisentüren und folgen Redstone und Mobs, aber ein Handklick bewegt nie eine. Ein Redstone-Signal an einer der beiden Türen bewegt beide, und ein Partner, den Redstone eingeschaltet hält, wird durch sein Paar nie geschlossen. Alles, was kein Spielerklick und kein Redstone ist, zählt auf 1.12.2 als Mob-Änderung, und der Partner folgt ihr nur, wenn `mobs` wahr ist. Ein Klick bewegt den Partner nur, wenn der Spieler beide Türen nach den Claim-Regeln benutzen darf, und eine Redstone- oder Mob-Änderung bewegt ihn nur, wenn beide Türen denselben Claim-Besitzer haben. Ein Partner, der in einer Zone steht, deren Liste `opens` diese Tür ablehnt, wird nicht bewegt, wer auch immer die erste Tür verändert hat. Ein Partner, der zuerst bewegt wird, löst das Skript-Ereignis `block_interact` für seine Position aus; ein Skript, das es abbricht, lässt den Partner, wie er ist. Fake-Spieler bewegen nie ein Paar, und Falltüren und Zauntore sind nicht enthalten. Ein Laden meldet `Loaded N paired door rule(s)`, und eine Datei, die keinen registrierten Block nennt, meldet eine Fehlerzeile und wird ignoriert. Auf 1.12.2 gibt es keinen `tag`-Schlüssel; Tags gibt es erst ab 1.20.1.

## Spenderverhalten

*herstellung, beute und handel*

`<namespace>/dispenser_behaviors/*.json`

Der Dateiname steht nur im Log, sonst liest ihn niemand, daher stapeln sich mehrere Dateien.

Legt fest, was ein Spender mit einem Item tut. Eine Datei enthält ein Objekt oder eine Liste von Objekten.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": ["mypack:dust", "#dustIron"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Schlüssel                                 | Typ             | Standard                   | Was er macht                                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | --------------- | -------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | Text oder Liste | keine                      | Die Items, die der Spender behandelt. Jedes ist `namespace:name` (jede Meta), `namespace:name:meta` oder `#` und ein Ore-Dictionary-Name. `*` wird nicht akzeptiert. Ein unbekanntes Item schreibt eine Zeile ins Log mit Datei und ID, und der Eintrag wird übersprungen.                                                                                            |
| `food`                                    | Boolean         | `false`                    | `true`: Nur Nahrungsmittel passen, und ohne `item` passt jedes Nahrungsmittel.                                                                                                                                                                                                                                                                                        |
| `action`                                  | Text            | keine                      | Eine der Aktionen unten. Eine unbekannte schreibt eine Zeile ins Log mit Datei und überspringt den Eintrag. Kann entfallen, wenn ein Skript vorhanden ist.                                                                                                                                                                                                            |
| `when`                                    | Objekt          | keine                      | Die Schlüssel des [When](08-game-modes.md#when) einer Karte, geprüft am Spender. Schlägt er fehl, wird die nächste Regel für das Item probiert, danach das Verhalten, das das Item vorher hatte.                                                                                                                                                                      |
| `script`, `scriptFile`, `args`, `include` | wie üblich      | keine                      | [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition). Das Skript sieht `world`, `pos`, `facing` (ein Name), `stack` und `rdpl`. Ein wahrer Wert heißt, dass es das Item behandelt hat und den Stapel selbst verkleinern muss. `false` oder `null` führt `action` aus. Ein fehlschlagendes Skript ändert nichts und schreibt eine Zeile ins Log. |
| `block`                                   | Block-ID        | der eigene Block des Items | Nur `place`. Der Block, der vor dem Spender platziert wird, als `namespace:name` oder `namespace:name:meta`. Ein unbekannter Block überspringt den Eintrag.                                                                                                                                                                                                           |
| `entity`                                  | Wesen-ID        | keine                      | Nur `shoot`, Pflicht. Das Wesen, das vor dem Spender entsteht. Eine unbekannte ID oder keine überspringt den Eintrag.                                                                                                                                                                                                                                                 |
| `speed`                                   | Zahl            | `1.1`                      | Nur `shoot`. Wie schnell das Wesen den Spender verlässt.                                                                                                                                                                                                                                                                                                              |
| `inaccuracy`                              | Zahl            | `6.0`                      | Nur `shoot`. Wie weit der Schuss von geradeaus abweichen darf. `0` fliegt gerade.                                                                                                                                                                                                                                                                                     |
| `requires`                                | Liste           | keine                      | Pack-IDs, die alle geladen sein müssen, damit der Eintrag gilt.                                                                                                                                                                                                                                                                                                       |

| Aktion  | Was der Spender tut                                                                                                                                                                       |
| ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Wirft ein Item aus, wie Vanilla es für ein Item ohne Verhalten tut.                                                                                                                       |
| `place` | Setzt den Block vor den Spender, wenn dieser Platz ersetzbar ist, etwa Luft, und verbraucht ein Item. Sonst wirft er das Item ab.                                                         |
| `shoot` | Lässt das Wesen vor dem Spender entstehen, das in die Richtung fliegt, in die der Spender zeigt, und verbraucht ein Item.                                                                 |
| `fluid` | Setzt die Flüssigkeit des Items vor den Spender, wie bei einem gefüllten Eimer, und lässt den leeren Behälter im Slot. Ohne Flüssigkeit oder ohne ersetzbaren Platz wirft er das Item ab. |
| `none`  | Tut nichts und behält den Stapel. Der Spender spielt seinen Fehlklang.                                                                                                                    |

Der Eintrag ersetzt jedes Verhalten, das das Item hatte, auch das eigene eines Pack-Items. Passen zwei Einträge auf denselben Stapel, wird zuerst der probiert, der zuletzt gelesen wurde. Eine Regel, deren Skript `false` oder `null` zurückgibt und die kein `action` hat, gibt an die nächste Regel weiter und danach an das Verhalten, das das Item vorher hatte. Jedes Neuladen setzt zuerst die Verhalten des Spiels wieder ein, sodass das Entfernen einer Datei sie herstellt.

## Kolbenumwandlungen

*herstellung, beute und handel*

`<namespace>/piston_conversions/*.json`

Der Dateiname steht nur im Log, sonst liest ihn niemand, daher stapeln sich mehrere Dateien.

Verwandelt einen Block in einen anderen, wenn ein Kolben ihn schiebt: Der Block bewegt sich einen Schritt und landet als neuer Block. Ein Eintrag kann auch ein abgelegtes Item in ein anderes verwandeln, wenn ein geschobener Block in dessen Feld rückt. Eine Datei enthält ein Objekt oder eine Liste von Objekten, jeweils mit entweder `block` oder `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2", "minHarvestLevel": 0, "maxPerPush": 1 },
  { "item": "minecraft:reeds", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Schlüssel                                 | Typ             | Standard | Was er macht                                                                                                                                                                                                                                                                                                                     |
| ----------------------------------------- | --------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | Block-ID        | keine    | Der Block, den ein Schub umwandelt. `namespace:name` deckt jede Art dieses Blocks ab, `namespace:name:meta` nur diese Meta. Ein unbekannter Block schreibt eine Zeile ins Log und überspringt den Eintrag. Entweder `block` oder `item` angeben, nie beides.                                                                     |
| `item`                                    | Item-ID         | keine    | Das abgelegte Item, das ein Schub umwandelt, als `namespace:name`, `namespace:name:meta` oder `namespace:name:*` für jede Meta.                                                                                                                                                                                                  |
| `becomes`                                 | Block-ID/Objekt | keine    | Pflicht. Bei einem `block` der Block, als der er landet, als `namespace:name` oder `namespace:name:meta`. Bei einem `item` ein Objekt mit den Schlüsseln `item` und `count` aus [Explosionsumwandlungen](#explosionsumwandlungen). Ein unbekannter oder fehlender Block schreibt eine Zeile ins Log und überspringt den Eintrag. |
| `minHarvestLevel`                         | Zahl            | keine    | Nur `block`-Einträge. Der geschobene Block muss mindestens diese Abbaustufe brauchen.                                                                                                                                                                                                                                            |
| `maxPerPush`                              | Zahl            | `0`      | Die höchste Anzahl Umwandlungen, die dieser Eintrag bei einem Schub macht. `0` heißt kein Limit.                                                                                                                                                                                                                                 |
| `when`                                    | Objekt          | keine    | Die Schlüssel des [When](08-game-modes.md#when) einer Karte, geprüft dort, wo der geschobene Block landet.                                                                                                                                                                                                                       |
| `script`, `scriptFile`, `args`, `include` | wie üblich      | keine    | [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition). Ein wahrer Wert wandelt um; `false` oder ein Fehler lässt alles, wie es ist, und ein Fehler schreibt eine Zeile ins Log.                                                                                                                             |
| `requires`                                | Liste           | keine    | Pack-IDs, die alle geladen sein müssen, damit der Eintrag gilt.                                                                                                                                                                                                                                                                  |

`item`-Einträge sowie Einträge mit `maxPerPush`, `when` oder einem Skript laufen nur auf dem Server, sodass ein Client den alten Block wandern und den neuen sieht, sobald er landet.

Nur ein Schub wandelt um: Zieht ein klebriger Kolben einen Block zurück, bleibt er, wie er ist. Eine Regel mit Meta gewinnt gegen eine Regel für den ganzen Block, und wenn zwei Einträge denselben Block nennen, gewinnt der, der zuletzt gelesen wird. Blöcke, die der Kolben bricht statt zu bewegen, etwa Blumen, werden nicht umgewandelt, und ein abgelegtes Item wandelt sich nur über einen `item`-Eintrag. Der Block zeigt sein neues Aussehen schon beim Bewegen, und eine Welt, die mitten im Schub gespeichert wird, behält den neuen Block. Auf einem Server, dessen Spieler das Pack nicht haben, sehen sie den alten Block wandern und den neuen, sobald er landet. Jedes Neuladen beginnt ohne Regeln, sodass das Entfernen einer Datei die Umwandlung beendet. Ein Laden schreibt `Loaded N piston conversion(s)` ins Log.

## Gegenstandsumwandlungen in der Welt

*herstellung, beute und handel*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

Der Dateiname steht nur im Log, sonst liest ihn niemand, daher stapeln sich mehrere Dateien.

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
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "ticks": 40, "requires": ["mypack"] }
```

| Schlüssel                                 | Typ              | Standard   | Was er macht                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------- | ---------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | Item-ID          | keine      | Das abgelegte Item, das sich umwandelt, als `namespace:name`, `namespace:name:meta` oder `namespace:name:*` für jede Meta. Ein unbekanntes Item schreibt eine Zeile ins Log mit Datei und ID, und die Datei wird übersprungen. Pflicht, außer `inputs` ist angegeben.                                                |
| `inputs`                                  | Liste            | keine      | Nur `item_in_fluid`, an Stelle von `item`. Objekte mit `item`, `count` (`1`) und `consume` (`true`: die Items werden verbraucht; `false`: sie müssen nur da sein). Alle müssen im selben Blockfeld liegen.                                                                                                           |
| `fluid`                                   | Flüssigkeitsname | keine      | Nur `item_in_fluid`, Pflicht. Die Flüssigkeit, in der das Item liegen muss: `water`, `lava`, der Name einer Forge-Flüssigkeit oder die ID ihres Blocks. Fließende und stehende Flüssigkeit zählen gleich. Ein Name, der zu keiner setzbaren Flüssigkeit passt, überspringt die Datei.                                |
| `fluidConsume`                            | Boolean          | `false`    | Nur `item_in_fluid`. `true`: der Flüssigkeitsblock wird durch die Umwandlung entfernt.                                                                                                                                                                                                                               |
| `ticks`                                   | Zahl             | `20` / `0` | Bei `item_in_fluid`: wie viele Spiel-Ticks (20 pro Sekunde) das Item in der Flüssigkeit bleiben muss. Verlässt es die Flüssigkeit, beginnt die Zählung von vorn. Bei `burn_conversions`: wie lange das Item Feuerschaden nehmen muss, bevor es sich umwandelt, `0` heißt sofort; es bleibt währenddessen unversehrt. |
| `becomes`                                 | Objekt           | keine      | Pflicht. Was das Item wird, mit den Schlüsseln unten.                                                                                                                                                                                                                                                                |
| `when`                                    | Objekt           | keine      | Die Schlüssel des [When](08-game-modes.md#when) einer Karte, geprüft dort, wo das Item liegt.                                                                                                                                                                                                                        |
| `script`, `scriptFile`, `args`, `include` | wie üblich       | keine      | [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition). Das Skript sieht das abgelegte Item als `entity`. Ein wahrer Wert wandelt um; `false` oder ein Fehler lässt es, wie es ist, und ein Fehler schreibt eine Zeile ins Log.                                                                  |
| `requires`                                | Liste            | keine      | Pack-IDs, die alle geladen sein müssen, damit die Datei gilt.                                                                                                                                                                                                                                                        |

| Schlüssel von `becomes` | Typ         | Standard | Was er macht                                                                                                                                           |
| ----------------------- | ----------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`                  | Item-ID     | keine    | Das Ergebnis, als `namespace:name` oder `namespace:name:meta`, mit NBT in geschweiften Klammern danach, wenn nötig. Optional bei `block` oder `fluid`. |
| `count`                 | Zahl        | `1`      | Wie viele Ergebnisse jedes eingehende Item bzw. jeder Satz von `inputs` liefert.                                                                       |
| `block`                 | Block-ID    | keine    | Nur `item_in_fluid`. Der Block, der an die Stelle der Flüssigkeit tritt. Nicht zusammen mit `fluid`.                                                   |
| `fluid`                 | Flüssigkeit | keine    | Nur `item_in_fluid`. Die Flüssigkeit, die an die Stelle der bisherigen Flüssigkeit tritt. Nicht zusammen mit `block`.                                  |

Bei `block`, `fluid` oder `fluidConsume` findet jeweils eine Umwandlung statt, die je ein Exemplar jedes Eingabe-Items verbraucht, bei `inputs` jeweils `count` von jedem.

Jedes Item eines abgelegten Stapels wird umgewandelt: 16 Sand mit `count` 2 ergeben 32 Tonkugeln. Das Ergebnis nimmt den Platz des abgelegten Items ein, und was nicht in einen Stapel passt, fällt daneben als weitere Stapel. Wenn zwei Dateien dasselbe Item (in derselben Flüssigkeit) umwandeln, gewinnt die zuerst gelesene.

Eine Brandumwandlung geschieht bei jedem Feuerschaden: Lava, ein Feuerblock, eine brennende Flüssigkeit oder ein Item, das schon brennt. Das Ergebnis brennt nicht. Es liegt unbeschadet in der Lava oder im Feuer, bis es aufgehoben wird, verschwindet oder sein Chunk entlädt; danach brennt es wie jedes andere Item. Ein Item, dem Feuer nichts anhaben kann (eines mit `fireResistant`), wandelt sich nur in einem Feuerblock um, da Lava ihm nicht schadet.

Lava zerstört ein Item innerhalb von zwei Ticks, daher braucht eine `item_in_fluid`-Datei für `lava` ein `ticks` von 1, ein Eingangsitem mit `fireResistant` oder stattdessen eine Brandumwandlung.

Die Zeit in einer Flüssigkeit wird nicht gespeichert: Ein Item, dessen Chunk entlädt, bevor es sich umwandelt, beginnt von vorn zu zählen. Beide Ordner werden bei jedem Neuladen neu gelesen.

## Explosionsumwandlungen

*herstellung, beute und handel*

`<namespace>/explosion_conversions/*.json`

Der Dateiname steht nur im Log, sonst liest ihn niemand, daher stapeln sich mehrere Dateien.

Verwandelt einen Block oder ein abgelegtes Item in ein anderes, wenn eine Explosion es erfasst. Eine Datei enthält ein Objekt oder eine Liste von Objekten, jeweils mit entweder `block` oder `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "item": "minecraft:iron_ore", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Schlüssel                                 | Typ             | Standard | Was er macht                                                                                                                                                                                                                                                     |
| ----------------------------------------- | --------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | Block-ID        | keine    | Ein Block, den die Explosion brechen würde. `namespace:name` deckt jede Art dieses Blocks ab, `namespace:name:meta` nur diese Meta. Ein unbekannter Block schreibt eine Zeile ins Log und überspringt den Eintrag. Entweder `block` oder `item`, nie beides.     |
| `item`                                    | Item-ID         | keine    | Ein abgelegtes Item, das die Explosion erfasst, als `namespace:name`, `namespace:name:meta` oder `namespace:name:*` für jede Meta. Ein unbekanntes Item schreibt eine Zeile ins Log und überspringt den Eintrag.                                                 |
| `becomes`                                 | Block-ID/Objekt | keine    | Pflicht. Bei einem `block` der Block, der an seiner Stelle bleibt, als `namespace:name` oder `namespace:name:meta`. Bei einem `item` ein Objekt mit den Schlüsseln unten.                                                                                        |
| `chance`                                  | Zahl            | `1.0`    | 0 bis 1. Die Chance, dass jeder erfasste Block oder Stapel abgelegter Items umgewandelt wird.                                                                                                                                                                    |
| `when`                                    | Objekt          | keine    | Die Schlüssel des [When](08-game-modes.md#when) einer Karte, geprüft am Block oder Item.                                                                                                                                                                         |
| `script`, `scriptFile`, `args`, `include` | wie üblich      | keine    | [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition). Ein wahrer Wert wandelt um; `false` oder ein Fehler lässt alles, wie es ist, und ein Fehler schreibt eine Zeile ins Log. Das Skript eines Item-Eintrags sieht das Item als `entity`. |
| `requires`                                | Liste           | keine    | Pack-IDs, die alle geladen sein müssen, damit der Eintrag gilt.                                                                                                                                                                                                  |

| Schlüssel von `becomes` | Typ     | Standard | Was er macht                                                                                                        |
| ----------------------- | ------- | -------- | ------------------------------------------------------------------------------------------------------------------- |
| `item`                  | Item-ID | keine    | Das Ergebnis, als `namespace:name` oder `namespace:name:meta`, mit NBT in geschweiften Klammern danach, wenn nötig. |
| `count`                 | Zahl    | `1`      | Wie viele Ergebnisse jedes eingehende Item liefert.                                                                 |

Ein umgewandelter Block wird nicht gebrochen und lässt nichts fallen: Er wird an seiner Stelle zum neuen Block. Eine Regel mit Meta gewinnt gegen eine Regel für den ganzen Block, und wenn zwei Einträge denselben Block nennen, gewinnt der, der zuletzt gelesen wird. Ein umgewandeltes Item nimmt den Platz des abgelegten Items ein, und die Explosion schadet ihm nicht. Jedes Item eines Stapels wird umgewandelt, und was nicht in einen Stapel passt, fällt daneben als weitere Stapel. Wenn zwei Einträge dasselbe Item nennen, gewinnt der zuerst gelesene. Nur Explosionen auf dem Server wandeln um. Jedes Neuladen beginnt ohne Regeln, sodass das Entfernen einer Datei die Umwandlung beendet. Ein Laden schreibt `Loaded N explosion conversion(s)` ins Log.

---

## Beute-Injektionen

*herstellung, beute und handel*

`<namespace>/loot_injections/*.json`

Eine Datei hier fügt Pools zu bestehenden Beutetabellen hinzu, egal ob aus Vanilla oder von einem Mod, ohne sie zu ersetzen, wie es eine Datei in `loot_tables/` tut. Der Dateiname ist deine Wahl, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich. Ein injizierter Pool wird nach den Entfernungen aus [Beute-Entfernungen](#beute-entfernungen) hinzugefügt, sodass eine Entfernung ihn nie herausnimmt.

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

| Schlüssel    | Pflicht                              | Wert                       | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                   |
| ------------ | ------------------------------------ | -------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | nein                                 | Liste von Texten           | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                                                          |
| `target`     | ja, außer `targetType` ist angegeben | Text oder Liste von Texten | keine    | Die Tabellen, die die Datei hinzufügt. Jedes Wort ist eine Tabellen-ID (ein Name ohne Namensraum bekommt `minecraft:`), `@namespace` für jede Tabelle dieses Namensraums oder `/regex/`, der gegen das ganze `namespace:path` passt                                                                                                            |
| `targetType` | ja, außer `target` ist angegeben     | Text                       | keine    | Schränkt die Tabellen nach Art ein: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`) oder `fishing` (`gameplay/fishing`). Mit `target` zusätzlich müssen beide passen. `gift`, `barter` und `archaeology` werden akzeptiert und passen auf dieser Version auf nichts, mit einer Warnung. Jeder andere Wert ignoriert die Datei |
| `pools`      | ja                                   | Liste von Pool-Objekten    | keine    | Gewöhnliche Beutetabellen-Pools, so geschrieben wie in einer Datei in `loot_tables/`. Jeder wird zu jeder Tabelle hinzugefügt, die die Datei nennt. Gib jedem injizierten Pool einen eigenen `name`, denn ein Pool, dessen Name schon in der Tabelle steht, wird geloggt und übersprungen                                                      |
| `where`      | nein                                 | Objekt                     | keine    | `dimensions`, `environments`, `seasons`, `biomes` und `structures`. Wird jedem Pool der Datei als Bedingung hinzugefügt, sodass der Pool nur dort würfelt. Fehlt es, gilt überall                                                                                                                                                              |

Jede Beutetabelle kann außerdem das eigene Skript-Kriterium und die Skript-Funktion von RDPL verwenden, in einem eingefügten Pool oder überall sonst.

Das Kriterium `rdpl:script` nimmt die Schlüssel des [When](08-game-modes.md#when) einer Karte und die Skript-Schlüssel, direkt im Kriterium geschrieben. Beurteilt wird der Spieler als Töter, sonst das geplünderte Mob, sonst die Position. Ein Fehler zählt als falsch.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

Die Funktion `rdpl:script` führt ein Skript auf dem abgelegten Stapel aus. Sie sieht `item`, `entity` (das geplünderte Mob), `player` (den Töter), `pos` und `rdpl`. Ein Item-Stapel, den sie zurückgibt, ersetzt die Beute; `false`, `null` oder ein Fehler behält sie. Sie braucht `script` oder `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Beide nehmen [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition).

- `lootInjections` in der Config auf `false` setzen schaltet den Ordner ab. Beutetabellen sind Serverdaten, daher reicht der Server allein.
- Die Schlüssel `target` und `targetType` funktionieren bei [Beute-Entfernungen](#beute-entfernungen) genauso.

## Beute-Entfernungen

*herstellung, beute und handel*

`<namespace>/loot_removals/*.json`

Eine Datei in diesem Ordner bearbeitet eine bestehende Beutetabelle, egal ob aus Vanilla oder von einem Mod: Sie entfernt Einträge, ändert deren Gewicht, Anzahl oder Item, passt einen Pool an oder leert die Tabelle. Anders als eine Datei in `loot_tables/` ersetzt sie die Tabelle dabei nicht. Eine Datei kann mit `target` und `targetType` mehrere Tabellen nennen (dieselben Schlüssel wie bei [Beute-Injektionen](#beute-injektionen)), und mehrere Dateien für dieselbe Tabelle werden alle angewendet.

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

| Schlüssel    | Wert                                                          | Was er macht                                                                                                                                                                                                                                                   |
| ------------ | ------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | Liste von Texten                                              | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                          |
| `target`     | Text oder Liste von Texten                                    | Die Tabellen, die die Datei bearbeitet: eine Tabellen-ID (ein Name ohne Namensraum bekommt `minecraft:`), `@namespace` für jede Tabelle dieses Namensraums oder `/regex/`, der gegen das ganze `namespace:path` passt. Nötig, außer `targetType` ist angegeben |
| `targetType` | Text                                                          | `chest`, `block`, `entity` oder `fishing`: nur Tabellen dieser Art. Mit `target` zusätzlich müssen beide passen. `gift`, `barter` und `archaeology` passen auf dieser Version auf nichts. Ein anderer Wert ignoriert die Datei                                 |
| `clear`      | Wahrheitswert, Standard `false`                               | `true`: Entfernt alle Pools. Die Tabelle bleibt leer, und alle anderen Schlüssel werden ignoriert. `false`: Die Pools bleiben so, wie sie geschrieben sind.                                                                                                    |
| `entries`    | Liste aus `{pool, entry}` oder `{pool, item oder entry, set}` | `{pool, entry}` entfernt den Eintrag `entry` aus dem Pool `pool`. Ein Objekt mit `set` bearbeitet stattdessen Einträge, siehe unten                                                                                                                            |
| `items`      | Liste aus Item-IDs oder Item-Objekten                         | Entfernt jeden Eintrag dieses Items, in jedem Pool. Ein Objekt prüft das Item genauer, siehe unten                                                                                                                                                             |
| `pools`      | Liste aus Objekten                                            | Ändert einen Pool an Ort und Stelle, siehe unten                                                                                                                                                                                                               |
| `replace`    | Objekt, Item-ID zu Item-ID                                    | Jeder Item-Eintrag des ersten Items wird in jedem Pool durch das zweite ersetzt. Gewicht, Qualität, Funktionen, Bedingungen und Name des Eintrags bleiben                                                                                                      |

Ein `items`-Objekt nimmt diese Schlüssel, und ein Eintrag, der keinen davon prüft, wird ignoriert:

| Schlüssel              | Wert                              | Was geprüft wird                                                                                                                            |
| ---------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                   | Item-ID                           | Das Item ist dieses                                                                                                                         |
| `enchanted`, `damaged` | Wahrheitswert                     | Der Stack ist, oder ist nicht, verzaubert oder beschädigt                                                                                   |
| `nbt` oder `component` | Objekt oder NBT-Text              | Der Stack trägt diese Tags. Beide Schlüssel bedeuten auf dieser Version dasselbe, und wenn beide angegeben sind, wird der Eintrag ignoriert |
| `allOf`, `anyOf`       | nicht leere Liste aus Item-Formen | Alle, oder mindestens eine, der Formen passt. Eine Form ist eine Item-ID oder ein Objekt mit diesen Schlüsseln                              |
| `not`                  | eine Item-Form                    | Die Form passt nicht                                                                                                                        |

Ein `entries`-Objekt mit `set` ändert die Einträge, die es findet, und entfernt nichts. Es braucht genau eins von `item` (jeder Item-Eintrag dieses Items) oder `entry` (der Eintrag mit diesem Namen), und `pool` ist optional; fehlt es, gilt jeder Pool:

| Schlüssel (in `set`) | Wert                             | Was er macht                                                                                                                                            |
| -------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`             | ganze Zahl, 0 bis 1000000        | Das Gewicht des Eintrags                                                                                                                                |
| `quality`            | ganze Zahl, -1000000 bis 1000000 | Die Qualität des Eintrags                                                                                                                               |
| `count`              | Zahl oder `{min, max}`           | Eine `set_count`-Funktion, nach den eigenen Funktionen des Eintrags angehängt. Ein Eintrag, der kein Item-Eintrag ist, ignoriert sie, mit einer Warnung |

Ein `pools`-Objekt braucht `pool` und mindestens einen der anderen Schlüssel:

| Schlüssel    | Wert                   | Was er macht                                                     |
| ------------ | ---------------------- | ---------------------------------------------------------------- |
| `pool`       | Pool-Name              | Der Pool, der geändert wird, gefunden wie bei `entries`          |
| `rolls`      | Zahl oder `{min, max}` | Ersetzt die Würfe des Pools                                      |
| `bonusRolls` | Zahl oder `{min, max}` | Ersetzt die Bonuswürfe des Pools                                 |
| `conditions` | Liste aus Bedingungen  | Ersetzt jede Bedingung des Pools, `[]` lässt ihn ohne            |
| `functions`  | Liste aus Funktionen   | Wird nach den Funktionen jedes Item-Eintrags des Pools angehängt |

- `pool` passt zuerst auf den Namen eines Pools. Hat kein Pool diesen Namen, bedeutet `main` den ersten Pool und `pool<N>` den Pool am Index N, gezählt ab 0.
- `entry` ist der Name des Eintrags, also seine Item-ID, außer die Tabelle setzt einen `entryName`.
- Ein einfacher `items`-Eintrag ignoriert die Funktionen eines Eintrags und entfernt ihn daher unabhängig von Anzahl, Schaden oder NBT, die er sonst geben würde. Ein `items`-Objekt, das `enchanted`, `damaged` oder `nbt` prüft, lässt sich nur am Stack beurteilen, den eine Tabelle würfelt. Es entfernt daher passende Stacks aus dem, was die Tabelle gibt, statt den Eintrag zu entfernen.
- In einer Datei ist die Reihenfolge: `entries`-Entfernungen, `items`, `replace`, `entries` mit `set`, dann `pools`.
- Entfernungen laufen vor `loot_injections`, daher wird ein injizierter Pool nie entfernt. Ein Mod, der nach RDPL zur Tabelle hinzufügt, behält, was er hinzugefügt hat.
- Ein Pool, Eintrag oder Item ohne Treffer ist eine Warnung in `rdpl.log`, damit ein Pack weiter funktioniert, wenn ein Mod entfernt wird.
- `lootRemovals` in der Config schaltet sie ab. Beutetabellen sind Serverdaten, daher reicht der Server allein.
- Um einen Gegenstand anhand dessen, was das Mob getragen oder gehalten hat, aus seinen Drops zu nehmen, nutze [Mobdrops](#mobdrops): Ausrüstung fällt außerhalb der Beutetabelle, daher kommt `items` hier nicht heran.

## Moderne Beutetabellen-Namen

*herstellung, beute und handel*

Beutetabellen, die für neuere Minecraft-Versionen geschrieben sind, nutzen Namen, die 1.12.2 nicht kennt. RDPL registriert neun davon, sodass eine solche Tabelle, oder ein Pool in einer Datei aus `loot_tables/`, `loot_injections/` oder `loot_removals/`, so gelesen wird, wie sie geschrieben ist. Die Namen werden so benutzt, wie die neuere Version sie benutzt: Bedingungen über `condition`, Einträge über `type`, Funktionen über `function`, und Entity-Eigenschaften innerhalb von `entity_properties`.

```json
{
  "pools": [
    {
      "name": "mypack_rain_only",
      "rolls": 1,
      "conditions": [
        { "condition": "any_of", "terms": [
          { "condition": "weather_check", "raining": true },
          { "condition": "inverted", "term": { "condition": "time_check", "value": { "min": 0, "max": 12000 }, "period": 24000 } }
        ] },
        { "condition": "location_check", "offsetY": 1, "predicate": { "light": { "light": { "min": 0, "max": 7 } } } },
        { "condition": "entity_properties", "entity": "this", "properties": { "distance": { "horizontal": { "min": 0, "max": 20 } }, "slots": { "weapon.mainhand": { "item": "minecraft:bow" } } } }
      ],
      "entries": [
        { "type": "minecraft:alternatives", "children": [
          { "type": "item", "name": "mypack:rain_drop", "conditions": [ { "condition": "weather_check", "thundering": true } ] },
          { "type": "item", "name": "mypack:turnip",
            "functions": [ { "function": "toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
        ] }
      ]
    }
  ]
}
```

Bedingungen:

| Name             | Schlüssel                                    | Wert                               | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------- | -------------------------------------------- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `any_of`         | `terms`                                      | Liste von Bedingungen              | Erfüllt, wenn mindestens ein Term erfüllt ist                                                                                                                                                                                                                                                                                                                                                                                                         |
| `all_of`         | `terms`                                      | Liste von Bedingungen              | Erfüllt, wenn jeder Term erfüllt ist                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `inverted`       | `term`                                       | eine Bedingung                     | Erfüllt, wenn der Term nicht erfüllt ist                                                                                                                                                                                                                                                                                                                                                                                                              |
| `weather_check`  | `raining`, `thundering`                      | Wahrheitswert je, beide optional   | Erfüllt, wenn Regen und Gewitter der Welt so sind, wie angegeben. Ein weggelassener Schlüssel wird nicht geprüft                                                                                                                                                                                                                                                                                                                                      |
| `time_check`     | `value`, `period`                            | Zahl oder `{min, max}`; ganze Zahl | Erfüllt, wenn die Weltzeit in `value` liegt. Mit einem `period` über 0 wird die Zeit zuerst modulo diese Periode genommen, sodass `24000` die Tageszeit ergibt                                                                                                                                                                                                                                                                                        |
| `location_check` | `offsetX`, `offsetY`, `offsetZ`, `predicate` | ganze Zahlen, Standard `0`; Objekt | Prüft den Block an der Position der Entity, die geplündert wird, oder des Killers, wenn es keine gibt, verschoben um die Versätze. Nie erfüllt, wenn keins von beidem da ist. `predicate.light.light` ist eine Zahl oder `{min, max}`, in dem die Lichtstufe liegen muss, und `predicate.fluid.fluids` eine Liste von Flüssigkeitsnamen, von denen der Block eine halten muss. Ein anderes Mitglied von `predicate` wird ignoriert, mit einer Warnung |

Entity-Eigenschaften, geschrieben innerhalb der `properties` einer `entity_properties`-Bedingung:

| Name       | Wert                                               | Was er macht                                                                                                                                                                         |
| ---------- | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `distance` | Objekt mit `x`, `y`, `z`, `horizontal`, `absolute` | Erfüllt, wenn die Distanz von der geplünderten Entity zur getesteten Entity passt. Nie erfüllt, wenn die Tabelle keine geplünderte Entity hat                                        |
| `slots`    | Objekt aus Slot-Name zu Item-Prädikat              | Erfüllt, wenn für jeden genannten Namen mindestens ein Slot dieses Namens ein passendes Item hält. Ein unbekannter Slot-Name sorgt dafür, dass die Tabelle nicht gelesen werden kann |

Die Slot-Namen sind `weapon` (dasselbe wie `weapon.mainhand`), `weapon.mainhand`, `weapon.offhand`, `weapon.*`, `armor.head`, `armor.chest`, `armor.legs`, `armor.feet`, `armor.*`, `hotbar.0` bis `hotbar.8`, `inventory.0` bis `inventory.26`, `enderchest.0` bis `enderchest.26`, `villager.0` bis `villager.7`, `horse.saddle` und `horse.0` bis `horse.14`. Ein `*` am Ende eines Namens (`hotbar.*`, `inventory.*`, `enderchest.*`, `villager.*`, `horse.*`) steht für jeden Slot dieser Gruppe.

Einträge, geschrieben als `type` mit oder ohne `minecraft:`:

| Name           | Schlüssel                                                  | Was er macht                                                                               |
| -------------- | ---------------------------------------------------------- | ------------------------------------------------------------------------------------------ |
| `alternatives` | `children`, `conditions`, `weight`, `quality`, `entryName` | Bietet das erste Kind an, dessen Bedingungen erfüllt sind, und keins danach                |
| `sequence`     | `children`, `conditions`, `weight`, `quality`, `entryName` | Bietet die Kinder der Reihe nach an, bis zum ersten, dessen Bedingungen nicht erfüllt sind |
| `group`        | `children`, `conditions`, `weight`, `quality`, `entryName` | Bietet jedes Kind an, dessen Bedingungen erfüllt sind                                      |

Was ein zusammengesetzter Eintrag anbietet, würfelt der Pool wie seine anderen Einträge: eine Auswahl pro Wurf, nach Gewicht, aus allem, was angeboten wird. `weight` ist standardmäßig `1` und `quality` `0`. Die eigenen `conditions` des Eintrags müssen zuerst erfüllt sein, und Kinder dürfen selbst zusammengesetzte Einträge sein.

Funktion:

| Name              | Schlüssel | Wert                                   | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ----------------- | --------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `toggle_tooltips` | `toggles` | Objekt aus Tooltip-ID zu Wahrheitswert | `true` zeigt diesen Teil des Item-Tooltips, `false` verbirgt ihn, indem es die `HideFlags` des Items ändert. Die IDs sind `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents` und `minecraft:jukebox_playable`, die sich ein Flag teilen. Eine andere ID wird ignoriert, mit einer Warnung |

## Zuchtnahrung

*Tiere*

`<namespace>/breeding/*.json`

Der Dateiname ist frei wählbar, nur der Ordner wird gelesen, und mehrere Dateien addieren sich.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye:0"], "temptSpeed": 1.2 }
  ]
}
```

| Schlüssel    | Pflicht | Wert                          | Standard | Was er macht                                                                   |
| ------------ | ------- | ----------------------------- | -------- | ------------------------------------------------------------------------------ |
| `entity`     | ja      | Entitätsname aus der Registry | keine    | Das Tier über seinen genauen Registry-Namen. Unterklassen werden nicht erfasst |
| `items`      | ja      | Liste von Item-Namen          | keine    | Die Futtermittel. Ein Item-Name darf auf `:meta` enden                         |
| `temptSpeed` | nein    | Zahl                          | `1.0`    | Wie schnell das Tier einem Spieler folgt, der einen dieser Gegenstände hält    |

Diese werden zu dem hinzugefügt, was das Tier schon annimmt. Sie füttern das Tier wie sein eigenes Futter: Rechtsklick bringt ein erwachsenes Tier in Liebe und beschleunigt ein Junges. Pferde, Esel, Maultiere und Lamas müssen zahm und erwachsen sein, wie bei einer goldenen Karotte, und das Futter heilt ein Fohlen nicht und lässt es nicht wachsen. Ein Tier, das schon seinem eigenen Futter folgt (Schwein, Huhn, Kuh, Schaf, Pilzkuh, Kaninchen, Ozelot), folgt auch einem Spieler, der diese Items hält, mit `temptSpeed`; andere beginnen nicht zu folgen. Ein Mod-Tier funktioniert über seine ID, es sei denn, seine eigene Klasse bestimmt sein Futter selbst.

## Mobdrops

*herstellung, beute und handel*

`<namespace>/mob_drops/*.json`

Der Dateiname ist frei wählbar, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Eine Datei nimmt benannte Gegenstände aus dem heraus, was die genannten Mobs beim Sterben fallen lassen, egal wie sie zu diesem Drop gekommen sind (eine Beutetabelle oder getragene und gehaltene Ausrüstung), und fügt Stapel hinzu. Eine Regel kann davon abhängen, was der Töter in der Hand hält, von der Art des Schadens, der das Mob getötet hat, und davon, ob das Mob bereits einen Gegenstand hat fallen lassen. Ohne Datei wird nichts entfernt oder hinzugefügt.

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray", "#water_creature", "team:Red", "tag:boss"],
  "includeVariants": false,
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:skull:0", "count": 1, "chance": 1.0, "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"] }
  ]
}
```

Ein Eintrag in `adds` kann auch vom tötenden Spieler abhängen und mit Plünderung skalieren:

```json
{
  "entities": ["minecraft:zombie"],
  "ranks": ["mypack:elite"],
  "where": { "dimensions": ["overworld"] },
  "adds": [
    { "item": "mypack:coin", "count": 1, "looting": 1, "playerOnly": true, "advancement": "mypack:knight", "tag": "guard", "killerWears": ["mypack:helm"], "runs": "mypack:paid" }
  ]
}
```

Eine zweite Datei gibt einem Witherskelett seinen eigenen Kopf, sofern es nicht schon einen hat fallen lassen:

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "adds": [
    { "item": "minecraft:skull:1", "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:skull:1"] },
    { "item": "mypack:fragment", "chance": 1.0, "unlessDropped": ["minecraft:skull:1"] }
  ]
}
```

Eine Datei kann einen Drop gegen einen anderen tauschen, und ein Eintrag kann von einem Drop abhängen, der schon da ist, Erfahrung geben oder das Glück des Töters abfragen:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow:0": "mypack:flint_arrow" },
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

| Schlüssel                                                                                                      | Pflicht                | Wert                                                                        | Standard | Was er macht                                                                                                                                                                                                                                                                                              |
| -------------------------------------------------------------------------------------------------------------- | ---------------------- | --------------------------------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                                     | nein                   | Liste von Texten                                                            | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                     |
| `entities`                                                                                                     | ja                     | Liste von Entitätsnamen, Arten, Teams oder Tags                             | keine    | Die Mobs, auf die die Datei zutrifft, aus Vanilla oder aus einem beliebigen Mod: IDs, eine Art (`#monster`, `#creature`, `#ambient`, `#water_creature` oder `#skeleton` für jede Art von Skelett), `team:<team>` für Mitglieder eines Scoreboard-Teams, `tag:<tag>` für Entitäten mit diesem Command-Tag. |
| `includeVariants`                                                                                              | nein                   | boolean                                                                     | `false`  | `true`: Eine Entitätsvariante zählt auch als die Entität, auf der sie beruht, sodass eine Variante von `minecraft:zombie` die Regel nimmt, die für den Zombie aufgeführt ist. `false`: Nur die genaue ID zählt                                                                                            |
| `strip`                                                                                                        | nein                   | Liste von Item-IDs (`id:meta`), oder `#` und ein Name aus dem Erzwörterbuch | keine    | Wird aus den Drops dieser Mobs entfernt                                                                                                                                                                                                                                                                   |
| `stripTagged`                                                                                                  | nein                   | Wahrheitswert                                                               | `false`  | `true`: Ein Stapel mit anderem NBT als Schaden (verzaubert, benannt) wird wie bei `strip` aus den Drops entfernt. `false`: Er bleibt erhalten                                                                                                                                                             |
| `replace`                                                                                                      | nein                   | Objekt, Item zu Item                                                        | keine    | Jeder Drop des ersten Items (`id` oder `id:meta`; ohne meta passt jedes meta) wird zum zweiten Item und behält seine Anzahl. Hat das neue Item Untertypen, bleibt auch das meta des Drops erhalten. Läuft nach `strip` und vor `adds`. Eine Datei mit nur `replace` ist gültig                            |
| `except`                                                                                                       | nein                   | Liste von Entitätsnamen, Arten, Teams oder Tags                             | keine    | Mobs, die die Datei auslässt, auch wenn `entities` sie nennt, in denselben Formen                                                                                                                                                                                                                         |
| `adds`                                                                                                         | nein                   | Liste aus Objekten                                                          | keine    | Stapel, die den Drops hinzugefügt werden, in der Reihenfolge                                                                                                                                                                                                                                              |
| `adds[].item`                                                                                                  | ja, außer `experience` | Item-ID, `id:meta`                                                          | keine    | Was hinzugefügt wird                                                                                                                                                                                                                                                                                      |
| `adds[].count`                                                                                                 | nein                   | int, oder `{min, max}`                                                      | `1`      | Die Stapelgröße                                                                                                                                                                                                                                                                                           |
| `adds[].chance`                                                                                                | nein                   | Float 0 bis 1                                                               | `1.0`    | Wird einmal pro Tötung ausgewürfelt                                                                                                                                                                                                                                                                       |
| `adds[].killerHolds`                                                                                           | nein                   | Liste von Item-IDs oder `#` Namen aus dem Erzwörterbuch                     | keine    | Die Haupthand des Töters hält eines davon                                                                                                                                                                                                                                                                 |
| `adds[].damageTypes`                                                                                           | nein                   | Liste von Schadensquellennamen                                              | keine    | Der Schaden, der das Mob getötet hat, ist einer davon. Feuerwerksschaden ist `fireworks`, Sofortschaden und Sofortheilung bei Untoten `magic`                                                                                                                                                             |
| `adds[].requireAll`                                                                                            | nein                   | Wahrheitswert                                                               | `false`  | Bei `false` reicht entweder `killerHolds` oder `damageTypes`; bei `true` werden beide gebraucht. Ohne beides gilt der Eintrag immer                                                                                                                                                                       |
| `adds[].unlessDropped`                                                                                         | nein                   | Liste von Item-IDs (`id:meta`; ohne meta passt jedes meta)                  | keine    | Der Eintrag wird übersprungen, wenn die Drops, auch die früheren Einträge, schon einen davon enthalten                                                                                                                                                                                                    |
| `adds[].ifDropped`                                                                                             | nein                   | Liste von Item-IDs (`id:meta`; ohne meta passt jedes meta)                  | keine    | Der Eintrag gilt nur, wenn die Drops, auch die früheren Einträge, mindestens einen davon enthalten                                                                                                                                                                                                        |
| `adds[].experience`                                                                                            | nein                   | Zahl oder `low-high`                                                        | keine    | Erfahrungskugeln, die am Mob erscheinen, wenn der Eintrag gilt, gleichmäßig innerhalb der Spanne ausgewürfelt. Ohne `item` gibt der Eintrag nur die Erfahrung. `chance`, die Tötungsbedingungen und `runs` gelten wie bei einem Item. `count` und `looting` ändern nur das Item                           |
| `when`                                                                                                         | nein                   | Objekt                                                                      | keine    | Beurteilt den Mob dort, wo er steht: die Welt-Schlüssel wie bei `where`, dazu `script`, das den Mob als `entity` sieht. Schlüssel, die einen Spieler brauchen, etwa `advancement` oder ein Stand, werden bei einem Mob nicht geprüft. Ein Mob, der sie nicht erfüllt, wird von der Datei übersprungen     |
| `ranks`                                                                                                        | nein                   | Liste von Rangnamen                                                         | beliebig | Die Datei gilt nur für einen Mob eines dieser [Ränge](05-creatures-and-hazards-1.md#mob-ränge). Fehlt die Angabe, gilt sie für jeden Mob, mit oder ohne Rang                                                                                                                                              |
| `where`                                                                                                        | nein                   | Objekt                                                                      | keine    | `dimensions`, `environments`, `seasons`, `biomes` und `structures`, geprüft am Mob. Fehlt die Angabe, gilt es überall. Auch in einem Eintrag erlaubt                                                                                                                                                      |
| `adds[].killerWears`                                                                                           | nein                   | Liste von Item-IDs oder `#`-Namen aus dem Ore Dictionary                    | keine    | Der Tötende, ein Spieler, trägt eines davon in einem Rüstungsslot oder einem Baubles-Slot. Kommt zu `killerHolds` hinzu: beides muss zutreffen                                                                                                                                                            |
| `adds[].advancement`                                                                                           | nein                   | `namespace:path`                                                            | keine    | Der Eintrag gilt nur, wenn ein Spieler den Mob getötet hat und diesen Fortschritt besitzt                                                                                                                                                                                                                 |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein                   | wie bei einem Rezeptschloss                                                 | keine    | Der Stand, den der tötende Spieler braucht, geprüft wie bei einem Rezeptschloss. Ein Tod durch etwas anderes als einen Spieler trifft nie darauf                                                                                                                                                          |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | nein                   | Fließkommazahl                                                              | keine    | Das Attribut Luck des tötenden Spielers muss mindestens oder höchstens diesem Wert entsprechen. Ein Tod durch etwas anderes als einen Spieler trifft nie darauf                                                                                                                                           |
| `adds[].runs`                                                                                                  | nein                   | Funktions-ID                                                                | keine    | Eine Funktion, die jedes Mal läuft, wenn der Eintrag gilt, als der tötende Spieler, oder am Mob, wenn kein Spieler ihn getötet hat                                                                                                                                                                        |
| `script`, `scriptFile`, `args`, `include`                                                                      | nein                   | wie üblich                                                                  | keine    | Ein Skript für die ganze Datei, nach den Entfernungen und Hinzufügungen ausgeführt: [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition)                                                                                                                                            |
| `adds[].script`                                                                                                | nein                   | Text                                                                        | keine    | Inline-Skripttext anstelle von `adds[].scriptFile`, nie beides. Er sieht `entity`, den Mob, mit `drops` daneben. `"cancel"` als Rückgabe leert die Drops des Mobs                                                                                                                                         |
| `adds[].scriptFile`                                                                                            | nein                   | `scripts/<name>.js`                                                         | keine    | Eine Skriptdatei, die wie `adds[].script` läuft, an seiner Stelle                                                                                                                                                                                                                                         |
| `adds[].args`                                                                                                  | nein                   | Objekt                                                                      | keine    | Die Werte, die das Skript als `args` liest. Ein Wert, der kein Objekt ist, wird ins Log geschrieben und ignoriert                                                                                                                                                                                         |
| `adds[].include`                                                                                               | nein                   | `scripts/<name>.js` oder eine Liste davon                                   | keine    | Skriptdateien, die zuerst laufen, im selben Gültigkeitsbereich wie das Skript                                                                                                                                                                                                                             |
| `adds[].looting`                                                                                               | nein                   | int                                                                         | `0`      | Zusätzliche Items für jede Stufe der Plünderung an der Waffe des Tötenden                                                                                                                                                                                                                                 |
| `adds[].playerOnly`                                                                                            | nein                   | boolean                                                                     | `false`  | `true`: Der Eintrag gilt nur, wenn ein Spieler den Mob getötet hat, sodass ein Tod durch `/kill`, Feuer oder einen anderen Mob nichts hinzufügt                                                                                                                                                           |

- Ausrüstung fällt nur, wenn ein Spieler das Mob getötet hat oder die Drop-Chance des Slots über 1 liegt, daher verschwindet das Schwert eines Skeletts, das ein Pack entfernt, auch nur dann.
- Entfernungen laufen zuerst, dann die Hinzufügungen in Reihenfolge, nach den eigenen Drops des Mobs und nach den Rang-Drops.
- Eine Datei kann außerdem ein `script` oder `scriptFile` tragen, das nach den Entfernungen und Hinzufügungen läuft. Ein Skript dort, das `"cancel"` zurückgibt, leert alle Drops dieses Mobs. Der ganze Skriptvertrag steht unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition).
- `mobDrops` in der Config schaltet den Ordner ab. Drops sind Serverdaten, daher reicht der Server allein.

## Spielerbeute

*herstellung, beute und handel*

`<namespace>/player_loot/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Vanilla 1.12 gibt Spielern keine Beutetabelle – beim Tod fällt nur das Inventar, und es gibt keinen Tabellennamen, den ein Pack überschreiben könnte. RDPL ergänzt eine, die beim Tod eines Spielers ausgewürfelt wird:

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
| `requires`            | nein                   | Liste von Texten                          | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                        |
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

`add` legt die Items der Tabelle neben die Inventardrops – die Wahl für Kopfgelder auf einen Kill. `replace` verwirft das Inventar, und es fällt nur, was die Tabelle auswürfelt. Ein `replace`-Eintrag verwirft nie einen [seelengebundenen](#seelengebundene-gegenstände) Gegenstand.

Steht `rollOnKeepInventory` auf `false`, würfeln Tode unter `keepInventory` (und Tode im Zuschauermodus, die das Inventar immer behalten) nichts. Auf `true` gesetzt hält es den Tod auch auf Keep-Inventory-Welten teuer.

Mehrere Dateien stapeln sich, jede wird für sich entschieden. Ist ein zutreffender Eintrag `replace`, wird das Inventar einmal geleert, bevor gewürfelt wird – ein `add`-Eintrag daneben landet trotzdem.

Die Tabelle ist eine gewöhnliche Beutetabelle, über ihren Namen gesucht: Sie kann im Pack unter `loot_tables/entities/player.json` liegen, eine beliebige Vanilla- oder Mod-Tabelle sein und wird von `loot_injections` erreicht. Beutekontext: Der sterbende Spieler ist die erbeutete Entity, der Töter (falls vorhanden) der tötende Spieler, die Schadensquelle ist gesetzt – `killed_by_player`, `entity_properties`, `random_chance_with_looting`, `looting_enchant` und `quality` verhalten sich normal.

Eine Beutefunktion bringt RDPL selbst mit, nutzbar in jeder Tabelle mit einem geplünderten Wesen: `rdpl:killed_name` benennt das Item nach dem Opfer. `format` formt den Anzeigenamen (`%s` ist das Opfer, ohne Angabe nur der Name), `tag` schreibt stattdessen den bloßen Namen in einen NBT-Schlüssel für Items, die ihn selbst auslesen.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

Zwei Beutebedingungen gehören RDPL selbst und können in jedem Pool oder Eintrag jeder Tabelle benutzt werden:

```json
{ "item": "mypack:crest", "weight": 1,
  "conditions": [
    { "condition": "rdpl:standing", "advancement": "mypack:knight", "tag": "guard", "notTeam": "red" },
    { "condition": "rdpl:where", "dimensions": ["overworld"], "biomes": ["minecraft:plains"] }
  ] }
```

Eine Datei `loot_injections`, eine Datei `block_drops`, eine Datei `mob_drops` und eine Datei `player_loot` nehmen ebenfalls ein Objekt `where` mit denselben Schlüsseln an, sodass der eingefügte Pool oder die Regel nur an diesem Ort gilt; ohne `where` gilt sie überall, wie zuvor.

| Bedingung       | Schlüssel                                                                                                              | Wirkung                                                                                                                                                                                                                                                                          |
| --------------- | ---------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:standing` | `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | Trifft zu, wenn der Spieler des Beutekontexts den Stand erfüllt, geprüft wie bei einem Rezeptschloss: der Tötende, wenn ein Spieler das Beutewesen getötet hat, sonst der Spieler, für den die Tabelle gewürfelt wird, etwa wer eine Truhe öffnet. Ohne Spieler schlägt sie fehl |
| `rdpl:where`    | `dimensions`, `environments`, `seasons`, `biomes`, `structures`                                                        | Trifft zu, wenn der Ort des Beutekontexts innerhalb jedes angegebenen Schlüssels liegt. Der Ort ist das Beutewesen, sonst der Spieler; ohne beides schlägt ein Schlüssel, der eine Position braucht, fehl, und `dimensions` und `seasons` werden trotzdem geprüft                |

Ein Skripteintrag läuft nach seiner Tabelle, sofern er eine hat, und ein Skript, das `"cancel"` zurückgibt, leert die Drops dieses Todes, wie bei einem Mob-Drop. Der ganze Skriptvertrag steht unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition).

**Grab-Mods.** Die gewürfelten Items kommen zu den normalen Todesdrops, bevor ein Grab-Mod sie liest, und landen darum mit allem anderen im Grab (`replace` legt den Tabelleninhalt statt des Inventars ins Grab). Gilt für Gravestone, GraveStone Mod, Corail Tombstone und alles andere, was mit der Dropliste des Todes arbeitet. Keine Einrichtung nötig.

`dropLoose` umgeht die Dropliste vollständig: Die Items werden direkt in die Welt gesetzt, Grab-Mods sehen sie nie – das Inventar wandert ins Grab, die Items der Tabelle liegen für den Töter auf dem Boden. Nimm sie für Beute, die dem Töter gehört statt dem Grab des Opfers. Ohne Grab-Mod ändert sie wenig. Vorbehalt: Die Items existieren, bevor irgendetwas nachgelagert die Drops noch abbrechen könnte – ein Eintrag, der einen abgebrochenen Tod nicht überleben darf, lässt sie besser aus.

Setz `playerLoot` in der Config-Kategorie `data` auf `false`, um den Ordner ganz abzuschalten.

## Seelengebundene Gegenstände

*herstellung, beute und handel*

`<namespace>/soulbound/*.json`

Die Dateinamen wählst du frei, nur der Ordner wird gelesen, und mehrere Dateien stapeln sich. Jede Datei setzt eine Markierung: über eine Verzauberung, eine Liste von Gegenständen oder einen Boolean im eigenen Tag des Stapels. Darum gehört genau eines von `enchantment`, `items` und `nbt` in jede Datei. Eine Datei ohne davon oder mit mehr als einem wird protokolliert und übersprungen.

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
| `requires`                                                                  | nein             | Liste von Texten             | keine                                             | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                               |
| `enchantment`                                                               | eines von dreien | Verzauberungs-ID             |                                                   | Jede registrierte Verzauberung: eine aus dem Pack, aus Vanilla oder von einem anderen Mod. Ein Stapel mit der Verzauberung ab Stufe 1 wird markiert. Eine unbekannte ID wird einmal protokolliert, und die Datei wird zur Nutzungszeit übersprungen                                                                 |
| `items`                                                                     | eines von dreien | Liste von Item-IDs           |                                                   | Markiert, egal welche Tags er trägt. Auf 1.12.2 funktionieren `:meta` und `:*` nach der ID, wie bei `tooltips`                                                                                                                                                                                                      |
| `nbt`                                                                       | eines von dreien | Tag-Name                     |                                                   | Markiert, wenn der eigene Root-Tag des Stapels diesen Boolean als wahr enthält                                                                                                                                                                                                                                      |
| `loseChance`                                                                | nein             | 0 bis 1                      | `0`                                               | Chance pro Tod, dass die Markierung verloren geht: eine Stufe bei `enchantment` (die letzte Stufe entfernt die Verzauberung), das Flag bei `nbt`. `items`-Markierungen können nicht verloren gehen, der Schlüssel wird dort mit einer Logzeile ignoriert. 0 heißt nie, 1 immer, Zwischenwerte werden nicht gerundet |
| `rollOnKeepInventory`                                                       | nein             | Boolean                      | `false`                                           | Ob die Chance bei einem Tod gewürfelt wird, der das Inventar behalten hat (Regel keepInventory oder Zuschauer): `true` würfelt sie, `false` überspringt sie. Gleicher Name und gleicher Standard wie bei `player_loot`                                                                                              |
| `graves`                                                                    | nein             | `player` oder `grave`        | `player`                                          | `player`: Der Gegenstand kommt nie in die Dropliste, also sieht ihn kein Grab-Mod. `grave`: Er wandert mit den Drops; ein Grab-Mod, der ihn nimmt oder entfernt, behält ihn, sonst kommt er zum Spieler zurück                                                                                                      |
| `loseFirst`                                                                 | nein             | Boolean                      | `false`                                           | `false`: Der Gegenstand kehrt bei diesem Tod zurück und kommt ohne die verlorene Markierung wieder. `true`: Der Wurf kommt zuerst, und ein Gegenstand, der seine ganze Markierung verloren hat, fällt wie jeder andere Gegenstand                                                                                   |
| `keepVanishing`                                                             | nein             | Boolean                      | `false`                                           | `false`: Ein Gegenstand mit Fluch der Vergänglichkeit verschwindet weiterhin wie in Vanilla. `true`: Die Markierung gewinnt                                                                                                                                                                                         |
| `tooltip`                                                                   | nein             | Lang-Schlüssel oder Klartext | `rdpl.tooltip.soulbound` (liest „Seelengebunden“) | Die angezeigte Zeile. Ein leerer String zeigt keine. Ein Lang-Schlüssel, wenn eine geladene Lang-Datei ihn hat, sonst Klartext, wie bei `tooltips`                                                                                                                                                                  |
| `advancement`                                                               | nein             | `namespace:path`             | keine                                             | Der Fortschritt, den der sterbende Spieler braucht, damit diese Markierung etwas behält. Ohne ihn gilt die Markierung nicht für diesen Spieler                                                                                                                                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | nein             | wie bei einem Rezeptschloss  | keine                                             | Der Stand, den der sterbende Spieler braucht, damit diese Markierung etwas behält, geprüft wie bei einem Rezeptschloss. `tag` nimmt einen Namen oder eine Liste. Eine Markierung, die für den Spieler nicht gilt, markiert bei diesem Tod nichts                                                                    |
| `baubles`                                                                   | nein             | boolean                      | `false`                                           | `true`: Ein markierter Gegenstand, der in einem Baubles-Slot getragen wird, bleibt ebenfalls erhalten und kehrt beim Wiedergeben in denselben Slot zurück, wenn er frei ist. Braucht Baubles; ohne Baubles hat der Schlüssel keine Wirkung                                                                          |

Mehrere Markierungen auf einem Stapel: Er ist markiert, sobald ein passender Eintrag zutrifft. `graves` ist `player`, wenn ein passender Eintrag das so angibt. Jeder passende Eintrag `enchantment` oder `nbt` würfelt seine eigene Chance. Pro verschiedenem, nicht leerem `tooltip` der passenden Einträge erscheint eine Tooltip-Zeile.

**Beim Tod.** Mit `graves` auf `player`, dem Standard, wird ein markierter Gegenstand zu Beginn des Todes aus dem Inventar genommen, noch bevor ein Grab-Mod oder die Dropliste ihn liest, und kehrt beim Respawn zum Spieler zurück. Bricht ein anderer Mod den Tod ab, wie es ein Totem-Effekt tut, kommen die Gegenstände zurück ins Inventar.

**Verlust der Markierung.** Bei `loseFirst` auf `false` behält eine verlorene Markierung den Gegenstand für diesen Tod, und er kommt ohne Markierung zurück. Bei `loseFirst` auf `true` kommt der Wurf zuerst, und ein Gegenstand, der seine ganze Markierung verliert, fällt wie jeder andere Gegenstand.

**Gräber.** Mit `graves` auf `grave` gehen markierte Gegenstände mit allem anderen in die Drops. Was ein Grab-Mod nimmt, bleibt bei ihm, der Rest kommt beim Respawn zum Spieler zurück.

**keepInventory und Zuschauer.** Vanilla behält bei diesen Toden alles, also wird nichts bewegt. Eine Chance wird bei so einem Tod nur gewürfelt, wenn `rollOnKeepInventory` true ist.

**Ersetzen.** Ein `replace`-Eintrag in [Spielerbeute](#spielerbeute) verwirft nie einen seelengebundenen Gegenstand.

**Fluch der Vergänglichkeit.** Vanilla zerstört verfluchte Gegenstände, bevor es Drops gibt. Darum nimmt ein Gegenstand mit diesem Fluch immer den Modus `player`, wenn `keepVanishing` true ist, egal was `graves` sagt. Bei `keepVanishing` false verschwindet er wie in Vanilla.

**Bedingungen.** Eine Markierung mit `advancement` oder einem Stand-Schlüssel wird bei jedem Schritt des Todes gegen den sterbenden Spieler geprüft. Der Tooltip prüft den Spieler, der den Stapel hält, und prüft Fortschritt und Scoreboard-Zeilen so, wie der Client sie kennt. Scoreboard-Tags werden nicht an einen Client gesendet, daher zeigt eine mit `tag` gesteuerte Markierung dort keine Tooltip-Zeile, obwohl der Server den Gegenstand trotzdem behält.

**Was es nicht erreicht.** Gegenstände außerhalb des Vanilla-Inventars werden nur in Baubles-Slots erreicht, und nur durch eine Markierung mit `baubles` auf `true`.

**Config.** Setz `soulbound` in der Config-Kategorie `data` auf `false`, um das Feature abzuschalten: Keine Datei wird gelesen, nichts wird behalten und kein Tooltip angezeigt. Der Tooltip ist auch aus, wenn `vanillaClients` auf `true` steht, und er braucht den Mod auf dem Client. Markierungen funktionieren auch allein auf dem Server mit reinen Vanilla-Clients.

## Nahrungsvielfalt

*herstellung, beute und handel*

`<namespace>/diets/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und es zählt nur eine Datei: Gibt es mehrere, wird die zuerst geladene verwendet, die übrigen werden geloggt und ignoriert.

Normalerweise sättigt ein Essen immer gleich, egal wie oft du es isst. Eine Datei hier sorgt dafür, dass ein Essen, das schon zu den letzten Mahlzeiten eines Spielers gehört, weniger sättigt und eine abwechslungsreiche Ernährung mehr. Ohne Datei ändert sich nichts und nichts wird mitgezählt.

```json
{
  "requires": [],
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#listAllmeatraw"],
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
| `groups`      | nein    | Liste von Text                            | keine    | Item-IDs oder `#ore`-Namen; ein passendes Essen zählt als dieser Eintrag, ein Erznamen ist also ein Essen; der erste Treffer gilt                                                                                                                                                                                                                                                                                                                                                                  |
| `exempt`      | nein    | Liste von Text                            | keine    | Item-IDs oder `#ore`-Namen; eine Speise, die zu einem Eintrag passt, bleibt unberührt: Sie wird nicht gemerkt, nicht gezählt, und ihr Gewinn wird nie verändert. Hat Vorrang vor `groups`                                                                                                                                                                                                                                                                                                          |
| `effects`     | nein    | Liste von Objekten                        | keine    | In einem `variety`-Objekt: Trankeffekte, die nach jeder Mahlzeit gegeben werden, solange diese Stufe die höchste ist, die der Spieler erreicht hat. Jeder hat `potion`, `duration` in Ticks (Standard `1200`), `amplifier`, `ambient` und `showParticles` (Standard `false`)                                                                                                                                                                                                                       |
| `runs`        | nein    | Funktions-ID                              | keine    | In einem `variety`-Objekt: eine Funktion, die als der Spieler läuft, und zwar bei der Mahlzeit, die ihn von unten in diese Stufe hebt, einmal pro Überschreitung                                                                                                                                                                                                                                                                                                                                   |
| `script`      | nein    | Text                                      | keine    | In einem `variety`-Objekt: Inline-Skripttext, der mit `runs` beim selben Essen läuft, einmal pro Übergang. Nie zusammen mit `scriptFile` in derselben Stufe                                                                                                                                                                                                                                                                                                                                        |
| `scriptFile`  | nein    | `scripts/<name>.js`                       | keine    | In einem `variety`-Objekt: eine Skriptdatei, die wie `script` läuft                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `args`        | nein    | Objekt                                    | keine    | In einem `variety`-Objekt: die Werte, die das Skript als `args` liest. Ein Wert, der kein Objekt ist, wird ins Log geschrieben und ignoriert                                                                                                                                                                                                                                                                                                                                                       |
| `include`     | nein    | `scripts/<name>.js` oder eine Liste davon | keine    | In einem `variety`-Objekt: Skriptdateien, die zuerst laufen, im selben Gültigkeitsbereich wie das Skript                                                                                                                                                                                                                                                                                                                                                                                           |
| `keepOnDeath` | nein    | Objekt                                    | keine    | Nach dem Respawn nach einem Tod bekommt der neue Spieler Hunger und Sättigung des alten Spielers, jeweils auf den Bereich `hunger` bzw. `saturation` begrenzt, ein Paar `[min, max]` zwischen 0 und 20, Standard `[0, 20]`. Ohne den Schlüssel bleibt das Zurücksetzen von Vanilla bestehen. Eine Datei, die nur diesen Schlüssel enthält, ist keine Ernährungsdatei: Sie legt keine Ernährung fest und zählt nicht als die eine Ernährungsdatei. Es gilt die erste Datei, die den Schlüssel setzt |
| `tooltip`     | nein    | true oder false                           | `false`  | `true`: Jede Speise zeigt in ihrem Tooltip eine weitere Zeile: ob der Spieler sie schon einmal gegessen hat, nie gegessen hat, oder sie nicht zählt. `false`: Die Tooltips der Speisen bleiben, wie sie sind. Braucht das Pack auch auf dem Client                                                                                                                                                                                                                                                 |
| `messages`    | nein    | Objekt                                    | —        | Zeile in der Aktionsleiste nach einer Mahlzeit: `repeat` bei Wiederholungs-Multiplikator unter 1, `variety` darüber; Text, Sprachschlüssel oder `""`; Standard `rdpl.diet.*`                                                                                                                                                                                                                                                                                                                       |
| `requires`    | nein    | Liste von Strings                         | keine    | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                                                                                                                                                                                                             |

Ein fehlerhafter Wert loggt einen Fehler mit dem Dateinamen, und die Datei wird übersprungen. Ein Trank, den es nicht gibt, wird beim Vergeben des Effekts übersprungen. `runs` läuft erneut, wenn Mahlzeiten aus dem Gedächtnis fallen, der Spieler unter die Stufe sinkt und wieder zu ihr aufsteigt. Ein `exempt`-Eintrag, der auf nichts passt, loggt eine Warnung mit Dateinamen und Eintrag und wird allein übersprungen; der Rest der Datei wird geladen.

Überall, wo eine Team- oder Punktebedingung gelesen wird, etwa im `when` einer Karte, bei einem Tor oder bei einer Belohnung mit verdienten Herzen, gilt daneben auch `dietAtLeast` (int ≥ 1): Sie trifft zu, solange die gemerkten Mahlzeiten des Spielers mindestens so viele verschiedene Speisen enthalten, mit angewandten `groups`. Füge `"dietCount": "lifetime"` daneben hinzu, um jede verschiedene Speise zu zählen, die der Spieler je gegessen hat, statt nur die gemerkten Mahlzeiten; `"dietCount": "memory"` ist der Standard und das alte Verhalten. Ohne Datei zur Nahrungsvielfalt ist sie nie erfüllt, und das Log gibt einen Fehler aus.

Wenn ein Spieler aufgegessen hat, werden Hunger und Sättigung, die das Essen tatsächlich wiederhergestellt hat (nach Vanillas eigener Obergrenze), mit einer einzigen Zahl multipliziert: dem `repeat`-Eintrag dafür, wie oft das Essen schon unter den gemerkten Mahlzeiten ist (noch nie ist der 1. Eintrag), mal der `variety`-Stufe mit dem größten erreichten `distinct`, egal wo sie in der Datei steht. `distinct` zählt die verschiedenen Speisen unter den gemerkten Mahlzeiten einschließlich dieser, nachdem die Liste auf `memory` gekürzt wurde. Der Hungerzuwachs wird auf ganze halbe Keulen gerundet, und der neue Hungerwert bleibt zwischen 0 und 20; die Sättigung wird genauso skaliert und steigt nie über den neuen Hungerwert. Beim Beispiel oben sättigt ein zweiter Apfel in Folge nur halb so viel, und die vierte verschiedene Speise im Gedächtnis sättigt 1,25-mal so viel.

Jedes Essen zählt, aus Vanilla, aus einem Mod oder aus einem Pack, auch eines, das über `overrides` gesetzt wurde. Ein Essen, das 1 oder mehr Hungerpunkte gibt, wird immer gemerkt, auch wenn der Spieler schon satt ist und nichts wiederhergestellt wird, sodass ein goldener Apfel zählt, der bei vollem Hunger gegessen wird. Ein Essen ohne Hungerpunkte zählt nur, wenn die Mahlzeit Hunger oder Sättigung erhöht; Tränke und Milch zählen nie. Kuchen zählt ebenfalls, ein Stück pro Mahlzeit, als das Essen `minecraft:cake`, und ebenso ein Kuchenblock aus einem Mod, der Vanilla erweitert; `groups` und `exempt` wirken darauf über dessen Item. Ein Item, das kein Essen, kein Kuchen und kein durch `overrides` erzeugtes Essen ist, zählt nie, was es auch wiederherstellt. Die Zeile `tooltip` folgt derselben Regel, sie erscheint also bei Kuchen und bei durch `overrides` erzeugtem Essen und sonst nirgends. Die Mahlzeiten werden pro Spieler gespeichert und überstehen Tod und Neustarts.

Neben den gemerkten Mahlzeiten hat jeder Spieler eine Liste für das ganze Leben: jede verschiedene Speise, die der Spieler je gegessen hat, mit angewandten `groups` und `exempt`, nie gekürzt durch `memory`. Sie überlebt Tod und Neustart. Ein Spieler, dessen Spielstand älter als die Liste ist, bekommt sie einmal aus den gemerkten Mahlzeiten gefüllt. Die Liste wird nur dort gelesen, wo ein Pack `dietCount` `lifetime` verlangt: in einer Belohnung oder einem Verlust an Herzen und in jedem `dietAtLeast`; `repeat` und `variety` nutzen immer die gemerkten Mahlzeiten.

Ein Essen mit Varianten, etwa der goldene Apfel, zählt jede Variante als eigenes Essen.

## Dorfbewohner und Handel

*herstellung, beute und handel*

`<namespace>/villagers/*.json`

Der Pfad der Datei ist der Registry-Name des Berufs, `mypack/villagers/jeweller.json` registriert also `mypack:jeweller`, den ein Handel dann in `profession` nennt.

```json
{
  "careers": ["gem_cutter", "appraiser"],
  "texture": "mypack:textures/entity/villager/jeweller.png",
  "zombieTexture": "mypack:textures/entity/zombie_villager/jeweller.png"
}
```

| Schlüssel       | Pflicht | Wert            | Standard                       | Was er macht                                                                    |
| --------------- | ------- | --------------- | ------------------------------ | ------------------------------------------------------------------------------- |
| `careers`       | ja      | Liste von Namen | keine                          | Die Laufbahnen, die dieser Beruf anbietet. Ein Beruf ohne welche wird abgelehnt |
| `texture`       | nein    | Texturpfad      | der Vanilla-Dorfbewohner       | Wie der Dorfbewohner aussieht                                                   |
| `zombieTexture` | nein    | Texturpfad      | der Vanilla-Zombiedorfbewohner | Wie er als Zombie aussieht                                                      |

### Handel

*dorfbewohner und handel*

`<namespace>/trades/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "career": "gem_cutter",
      "level": 1,
      "maxUses": 12,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:gold_nugget", "min": 1, "max": 2 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Schlüssel      | Pflicht | Wert         | Standard | Was er macht                                                  |
| -------------- | ------- | ------------ | -------- | ------------------------------------------------------------- |
| `profession`   | ja      | Berufsname   |          | Wessen Handel das ist                                         |
| `career`       | ja      | Laufbahnname |          | Welche Laufbahn darin                                         |
| `level`        | nein    | int          | `1`      | Auf welcher Handelsstufe er auftaucht                         |
| `maxUses`      | nein    | int          | `12`     | Wie oft er genutzt werden kann, bevor er sperrt               |
| `buy`          | ja      | Stapel       |          | Was der Dorfbewohner verlangt                                 |
| `buySecondary` | nein    | Stapel       | keiner   | Ein zweiter Gegenstand, der zusätzlich zu `buy` verlangt wird |
| `sell`         | ja      | Stapel       |          | Was der Dorfbewohner dafür gibt                               |

Ein Stapel ist `item` mit `min` (`1`) und `max` (`min`), ein fester Preis ist also einfach `min`. Füge `nbt` hinzu, um einen Stapel mit Tag zu verlangen oder auszugeben:

```json
{ "item": "minecraft:potion", "min": 1, "nbt": "{Potion:\"minecraft:healing\"}" }
```

| Schlüssel | Pflicht | Wert               | Standard | Wirkung                                                                                                                       |
| --------- | ------- | ------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `item`    | ja      | Item-Name          |          | Das Item als `mod:item` oder `mod:item:meta`                                                                                  |
| `min`     | nein    | int                | `1`      | Die Anzahl oder die niedrigste Anzahl                                                                                         |
| `max`     | nein    | int                | `min`    | Die höchste Anzahl                                                                                                            |
| `nbt`     | nein    | NBT-Text (`{...}`) | keine    | Das Tag des Stapels. Derselbe Text darf stattdessen dem Item-Namen folgen, als `minecraft:potion{Potion:"minecraft:healing"}` |

Überall, wo ein Name als Stapel gelesen wird, setzt ein `{...}` dahinter das Tag des Stapels, und ein Tor, ein Brennstoff oder eine andere Prüfung, die Stapel vergleicht, nimmt jeden Stapel an, der mindestens diese Tags trägt, sodass ein schlichter Stapel des Items nicht zählt. Ein Name in einem Stapel, den es nicht mehr gibt, wird auch in den Registry-Umbenennungen gesucht.

Ein `clear`-Array neben `trades` entfernt die Handel, die eine Laufbahn schon hat. Eine Datei darf `clear` auch ohne `trades` enthalten.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "farmer", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack:library"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#cropPumpkin"] }
  ]
}
```

| Schlüssel            | Pflicht | Wert            | Standard | Was er macht                                                                                                                         |
| -------------------- | ------- | --------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `clear`              | nein    | Array           | keiner   | Die Laufbahnen, die geleert werden, jeweils als Objekt                                                                               |
| `clear[].profession` | ja      | Berufsname      |          | Wessen Handel entfernt wird                                                                                                          |
| `clear[].career`     | nein    | Laufbahnname    | alle     | Welche Laufbahn darin; ohne Angabe alle Laufbahnen des Berufs                                                                        |
| `clear[].level`      | nein    | `1` bis `5`     | alle     | Welche Handelsstufe geleert wird; ohne Angabe alle Stufen                                                                            |
| `clear[].requires`   | nein    | Liste von Mods  | keiner   | Der Eintrag gilt nur, wenn diese Mods geladen sind, wie `requires` an anderen Stellen                                                |
| `clear[].sells`      | nein    | Item-Selektoren | keine    | Entfernt nur die Handel, deren Ergebnis-Item passt; die übrigen Handel der Laufbahn bleiben                                          |
| `clear[].buys`       | nein    | Item-Selektoren | keine    | Entfernt nur die Handel, bei denen in einem der beiden Preisplätze ein passendes Item steht; die übrigen Handel der Laufbahn bleiben |

`sells` und `buys` nehmen einen Namen oder eine Liste davon: `mod:item`, `mod:item:meta`, `mod:*` für einen ganzen Mod, `#oredictname` und `@tab:Label`. Mit beiden muss ein Handel auf beide passen, um zu verschwinden. Ein `clear` mit `sells` oder `buys` entfernt die passenden Handel aus denen, die die Laufbahn schon hat, innerhalb der angegebenen `level` und `career`, und lässt den Rest stehen. Ein Selektor, der kein Item trifft, schreibt eine Zeile ins Log mit Datei und Selektor, und dieser Eintrag entfernt nichts.

Das Leeren entfernt die Handel, die Vanilla und andere Mods der Laufbahn gegeben haben, sobald jeder Mod seine eigenen hinzugefügt hat, und noch bevor ein Handel aus deinem Pack hinzugefügt wird. Handel, die ein Mod erst beim Serverstart hinzufügt, werden nicht geleert. Dorfbewohner, die schon Handel haben, behalten sie. Wird Stufe 1 ohne etwas Neues geleert, kann der Dorfbewohner nicht mehr handeln. Die Handel deines Packs kommen jetzt nach denen anderer Mods auf derselben Stufe.

Ein Handel kann auch von dem Spieler abhängen, der das Fenster öffnet. Wer eine Bedingung nicht erfüllt, sieht den Handel nicht, andere Spieler bleiben unberührt. Mehrere Bedingungen müssen alle zutreffen, und sie werden bei jedem Öffnen des Fensters geprüft.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "career": "farmer",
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

| Schlüssel                              | Pflicht | Wert                                 | Standard | Was er macht                                                                                                                                                                                                                                                                                 |
| -------------------------------------- | ------- | ------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                          | nein    | `namespace:path`                     | keiner   | Nur ein Spieler mit diesem Fortschritt sieht den Handel                                                                                                                                                                                                                                      |
| `team`                                 | nein    | Teamname                             | keiner   | Nur ein Mitglied dieses Scoreboard-Teams sieht den Handel                                                                                                                                                                                                                                    |
| `objective`, `scoreAtLeast`            | nein    | Text, int                            | keiner   | Nur ein Spieler, dessen Punktestand im Ziel mindestens diesen Wert hat, sieht den Handel. Beide werden gebraucht, und ein Spieler ohne Punktestand scheitert                                                                                                                                 |
| `notTeam`, `anyTeam`, `tag`, `scoreOf` | nein    | wie bei einem Rezeptschloss          | keine    | `team` nimmt auch eine Liste. `notTeam` blendet den Handel für ein Mitglied dieser Teams aus, `anyTeam` (`true`) verlangt, dass der Spieler in irgendeinem Team ist, `tag` verlangt jedes angegebene Scoreboard-Tag, und `scoreOf` auf `team` gesetzt liest die Zeile des Teams des Spielers |
| `dimensions`                           | nein    | Liste von Dimensions-IDs oder -Namen | keine    | Nur angeboten, solange der Dorfbewohner in einer dieser Dimensionen steht, per ID oder Name, etwa `-1` oder `the_nether`                                                                                                                                                                     |
| `environments`                         | nein    | Liste von Umgebungsnamen             | keine    | Nur angeboten, solange eine dieser Umgebungen an der Position des Dorfbewohners aktiv ist. Das ist eine Bedingung des Handels; die Liste `trades` einer Umgebung ist ein eigener Weg, einem Dorfbewohner andere Handel zu geben                                                              |
| `seasons`                              | nein    | Liste von Jahreszeitnamen            | keine    | Nur angeboten, solange die Dimension des Dorfbewohners in einer dieser Jahreszeiten ist                                                                                                                                                                                                      |
| `priceScale`                           | nein    | Objekt                               | keiner   | Multipliziert die Anzahl in `buy` mit `clamp(1 + score * perPoint, min, max)`, gerundet, mindestens 1 und höchstens die Stackgröße. `objective` und `perPoint` sind Pflicht, `min` ist standardmäßig `0.0` und `max` `10.0`, und ein Spieler ohne Punktestand zählt als 0                    |

`priceScale` ändert nur `buy`, nie `buySecondary`. Einen bedingten Handel unterscheidet das Spiel von den übrigen Handeln des Dorfbewohners anhand seines Berufs und seiner Items (`buy`, `buySecondary` und `sell`, mit ihren Metadaten), gib ihm also Items, die kein anderer Handel dieses Berufs benutzt. Zwei Handel aus dem Pack mit denselben Items: Der spätere wird übersprungen und protokolliert. Dasselbe gilt für bedingte Handel innerhalb der `trades` einer Umgebung, die nur innerhalb dieser Umgebung verglichen werden, sodass zwei Umgebungen je einen Handel mit denselben Items tragen dürfen. Dorfbewohner, deren Handel schon erzeugt wurden, behalten sie.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](03-blocks-and-items-2.md) · [Weiter →](05-creatures-and-hazards-1.md)
