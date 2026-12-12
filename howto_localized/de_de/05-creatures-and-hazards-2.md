[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](05-creatures-and-hazards-1.md) · [Weiter →](06-the-world-1.md)

## Arbeitsaufträge

*kreaturen und gefahren*

`<namespace>/orders/*.json`

Den Dateinamen wählst du selbst, gelesen wird nur der Ordner, und mehrere Dateien ergänzen sich. Eine Datei enthält eine Liste `orders` und daneben drei Einstellungen für das ganze Pack; die erste Datei, die eine davon setzt, entscheidet sie.

Ein Auftrag ist eine Arbeit, die die als Abnehmer genannten Entity-Varianten für einen Spieler erledigen: Sie bauen die genannten Blöcke in seinem Bereich ab oder holen seine Items aus anderen Truhen und bringen das Ergebnis in seine Truhe. Jeder Weg, einen Auftrag zu eröffnen, funktioniert mit einem Vanilla-Client:

- **Ein Schild.** Setze ein Schild an oder neben eine Truhe und schreibe das `sign`-Wort des Auftrags in die erste Zeile. Der Auftrag öffnet sich an dieser Truhe, und die zweite Zeile des Schilds zeigt, wie viele Items noch fehlen. Wer das Schild oder die Truhe abbaut, bricht ihn ab.
- **Ein Werkzeug.** Klicke einen Arbeiter ohne Schleichen mit einem Werkzeug der Art `tool` des Auftrags an. Der Arbeiter nimmt das Werkzeug, ein Werkzeug, das er hielt, bekommst du zurück, und er arbeitet den Auftrag an der nächsten Truhe in seinem Bereich ab.
- **Eine Vorratstruhe.** Benenne eine Truhe im Amboss in `stockName` um und stelle sie auf. Jedes Item in ihrer ersten Reihe wird zu einem vollen Stapel aufgefüllt: Arbeiter holen es aus anderen Truhen im Bereich des ersten `haul`-Auftrags des Packs, mit dessen Abnehmern, Vorrang und Bereich.
- **Ein Dorfgrundstück.** Ein Grundstück mit einem `orderSign` stellt das Schild selbst auf. Die Truhe muss direkt unter dem Schild oder daneben stehen, und die Vorlage des Grundstücks muss sie enthalten. Jeder freie Arbeiter, den die `takers` des Auftrags nennen (einer, den kein Spieler angeheuert hat und der in keinem Team ist), darf ihn bearbeiten, und er erzeugt freie Arbeiter wie jeder Auftrag. Er zahlt keine Punkte, keine Beute und keine Funktion aus, weil ihn kein Spieler geöffnet hat; gib ihm `standing`, damit er offen bleibt. Ein Schild, dessen Wort zu keinem Auftrag passt, meldet beim Laden seines Chunks einen Fehler. Auf einem gedrehten Strukturkarten-Grundstück sitzt das Schild relativ zum Grundriss der ganzen Karte, sodass es bei einem Teil, das kleiner als seine Zelle ist, um die Zellengröße minus Teilbreite versetzt liegt.

```json
{
  "stockName": "Stock",
  "hire": "minecraft:emerald",
  "spawnCap": 1,
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "areaByTier": [8, 16, 24, 32],
      "limit": 64,
      "workers": 2,
      "priority": 1,
      "speed": 1.5,
      "wins": "mypack:ore_done",
      "points": 5,
      "loot": "mypack:miner_reward",
      "takers": ["mypack:miner", "team:Red", "tag:digger"]
    },
    {
      "job": "farm",
      "blocks": "cropWheat",
      "sign": "Farm",
      "tool": "hoe",
      "standing": 64,
      "area": 12,
      "takers": ["mypack:farmer"]
    },
    {
      "job": "haul",
      "blocks": "logWood",
      "sign": "Haul",
      "deliver": "chest",
      "takers": ["mypack:porter"]
    }
  ]
}
```

Zwei weitere Aufträge. Der erste hält seine Arbeiter von Land fern, das der Spieler, der ihn eröffnet hat, nicht abbauen darf. Der zweite öffnet sich nur für Spieler, die einen Fortschritt erreicht haben und einem Team angehören, und nur im Winter und in der Oberwelt. Ein Spieler, der nicht qualifiziert ist, sieht die Meldung „You cannot open that order yet“, und der Auftrag bleibt geschlossen.

```json
{
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "claims": "owner",
      "takers": ["mypack:miner"]
    },
    {
      "job": "gather",
      "blocks": "logWood",
      "sign": "Chop",
      "advancement": "mypack:foresters_guild",
      "anyTeam": true,
      "seasons": ["winter"],
      "dimensions": ["0"],
      "takers": ["mypack:logger"]
    }
  ]
}
```

Einstellungen neben `orders`:

| Schlüssel   | Pflicht | Wert     | Standard | Was er macht                                                                                                                                                                                                                 |
| ----------- | ------- | -------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | nein    | Text     | `Stock`  | Der Name, der eine aufgestellte Truhe zur Vorratstruhe macht, ohne Rücksicht auf Groß- und Kleinschreibung. Leer schaltet Vorratstruhen ab                                                                                   |
| `hire`      | nein    | Itemname | keiner   | Stellt einen freien Arbeiter ein: Klicke ihn ohne Schleichen mit diesem Item an, dann gehört er dir und das Item wird verbraucht. Ein freier Arbeiter gehört keinem Spieler und keinem Team. Metadaten als `minecraft:dye:4` |
| `spawnCap`  | nein    | int      | `1`      | Wie viele Arbeiter ein Auftrag an seiner Truhe erscheinen lassen darf, wenn keiner kommt. `0` lässt keinen erscheinen                                                                                                        |

Auftragsschlüssel:

```json
{
  "job": "gather",
  "blocks": "oreIron",
  "wins": {
    "runs": "mypack:ore_done",
    "scriptFile": "scripts/ore_done.js",
    "args": { "bonus": 2 },
    "include": [ "scripts/lib/common.js" ]
  }
}
```

| Schlüssel                                                                                                     | Pflicht              | Wert                                 | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------------------------------------------------------------------------------------------------- | -------------------- | ------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `job`                                                                                                         | ja                   | `gather`, `mine`, `farm` oder `haul` |          | `gather` und `mine` bauen die in `blocks` genannten Blöcke ab, als Block selbst oder als das, was er fallen lässt, sofern eine Seite an Luft oder an einen Block grenzt, der kein voller Würfel ist. `farm` erntet ausgewachsene Feldfrüchte und pflanzt jede aus ihrem eigenen Saatgut nach. `haul` trägt die in `blocks` genannten Items aus anderen Truhen und Behältern in die Truhe des Auftrags                                                                                                  |
| `blocks`                                                                                                      | ja, außer bei `farm` | Ore-Dictionary-Name                  | keiner   | Was der Auftrag will, etwa `oreIron`, `logWood` oder `cropWheat`, ohne Rücksicht auf Groß- und Kleinschreibung. Bei `farm` beschränkt es die Ernte auf Feldfrüchte, die es fallen lassen                                                                                                                                                                                                                                                                                                               |
| `area`                                                                                                        | nein                 | int                                  | `16`     | Wie weit die Arbeit von der Truhe reicht, in Blöcken entlang jeder Achse                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `areaByTier`                                                                                                  | nein                 | Liste von int                        | keiner   | Die Reichweite nach der Abbaustufe des Werkzeugs: der erste Eintrag ohne Werkzeug oder bei Stufe 0, dann ein Eintrag je Stufe, und der letzte gilt für jede Stufe darüber hinaus. Ersetzt `area`                                                                                                                                                                                                                                                                                                       |
| `deliver`                                                                                                     | nein                 | `chest` oder `self`                  | `chest`  | `chest` bringt das Gesammelte in die Truhe des Auftrags. `self` behält es im eigenen Speicher des Arbeiters, und der Auftrag zählt es beim Sammeln                                                                                                                                                                                                                                                                                                                                                     |
| `limit`                                                                                                       | nein                 | int                                  | `64`     | Wie viele Items der Auftrag will, bevor er sich schließt                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `standing`                                                                                                    | nein                 | int                                  | `0`      | Über `0` schließt sich der Auftrag nie: Er hält so viele seiner Items in der Truhe und arbeitet, sobald es weniger sind. `limit` wird dann nicht gelesen                                                                                                                                                                                                                                                                                                                                               |
| `wins`                                                                                                        | nein                 | Funktions-ID oder Objekt             | keine    | Läuft als jeder belohnte Spieler, wenn der Auftrag erfüllt ist: der Spieler, der ihn eröffnet hat, oder jedes Mitglied des Teams, für das er eröffnet wurde, soweit online. Nimmt eine Funktions-ID oder die oberhalb dieser Tabelle gezeigte Objektform an, siehe Skripte in jeder Definition im Steuerungskapitel                                                                                                                                                                                    |
| `points`                                                                                                      | nein                 | int                                  | `0`      | Punkte, die jedem belohnten Spieler gutgeschrieben werden, wenn der Auftrag erfüllt ist, in jedem Ziel, bei dem `points.order` auf `true` gesetzt ist. Ein Auftrag, der nie erfüllt wird, zahlt nichts                                                                                                                                                                                                                                                                                                 |
| `loot`                                                                                                        | nein                 | Beutetabelle                         | keine    | Eine Beutetabelle, die für jeden belohnten Spieler einmal gewürfelt wird, wenn der Auftrag erfüllt ist. Die Gegenstände landen im Inventar oder fallen vor seine Füße, wenn es voll ist                                                                                                                                                                                                                                                                                                                |
| `workers`                                                                                                     | nein                 | int                                  | `1`      | Die meisten Arbeiter gleichzeitig am Auftrag                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `priority`                                                                                                    | nein                 | int                                  | `0`      | Ein untätiger Arbeiter nimmt zuerst den offenen Auftrag mit dem höchsten Vorrang, dann den nächstgelegenen                                                                                                                                                                                                                                                                                                                                                                                             |
| `takers`                                                                                                      | ja                   | Liste                                |          | Wer ihn bearbeiten darf: ein Variantenname, `team:<team>` für jedes Mitglied eines Scoreboard-Teams oder `tag:<tag>` für jede Entity mit diesem Tag                                                                                                                                                                                                                                                                                                                                                    |
| `sign`                                                                                                        | nein                 | Text                                 | keiner   | Das Wort in der ersten Schildzeile, das den Auftrag eröffnet, ohne Rücksicht auf Groß- und Kleinschreibung                                                                                                                                                                                                                                                                                                                                                                                             |
| `speed`                                                                                                       | nein                 | Zahl                                 | `1`      | Multipliziert die Abbaugeschwindigkeit des Arbeiters. `2` baut doppelt so schnell ab wie ein Spieler mit demselben Werkzeug                                                                                                                                                                                                                                                                                                                                                                            |
| `claims`                                                                                                      | nein                 | `ignore` oder `owner`                | `ignore` | `owner` lässt Arbeiter jeden Block und jede Truhe auslassen, die der Spieler, der den Auftrag eröffnet hat, nicht abbauen darf: innerhalb eines Claims, dessen Mitglied dieser Spieler nicht ist, oder dort, wo eine `break`-Regel einer Zone den Block ablehnt. Ein Claim, dessen Eröffner offline ist, zählt als geschlossen, und ein Auftrag, den ein Dorf-Grundstück eröffnet hat, hat keinen Eröffner und überspringt daher jeden beanspruchten Block. `ignore` wirkt überall, wo die Blöcke sind |
| `advancement`                                                                                                 | nein                 | Fortschrittsname                     | keine    | Ein Spieler öffnet den Auftrag (Schild, Werkzeug oder Vorratstruhe) erst, wenn er diesen Fortschritt hat                                                                                                                                                                                                                                                                                                                                                                                               |
| `team`, `objective` and `scoreAtLeast`, `dietAtLeast` and `dietCount`, `tag`, `notTeam`, `anyTeam`, `scoreOf` | nein                 | wie bei einer Rezeptsperre           | keine    | Der Stand, den der öffnende Spieler braucht, geprüft wie bei einer Rezeptsperre                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `gate`                                                                                                        | nein                 | Torschlüssel                         | keine    | Der öffnende Spieler muss dieses Tor freigeschaltet haben                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `data`                                                                                                        | nein                 | Datenprüfungen                       | keine    | Spielerdaten, die der öffnende Spieler erfüllen muss, geschrieben wie das `data` eines Spawn-Tors                                                                                                                                                                                                                                                                                                                                                                                                      |
| `seasons` und `dimensions`                                                                                    | nein                 | Listen                               | keine    | Der Auftrag öffnet sich nur in diesen Jahreszeiten und diesen Dimensionen                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `tool`                                                                                                        | nein                 | Werkzeugart                          | keiner   | Die Werkzeugart, etwa `pickaxe`, `axe`, `shovel` oder `hoe`, die einem Arbeiter diesen Auftrag per Rechtsklick gibt. Ein Arbeiter, dessen Werkzeug einen Block nicht abbauen kann, holt sich eines dieser Art aus der Truhe                                                                                                                                                                                                                                                                            |

**Wie ein Arbeiter arbeitet.** Eine Variante, die ein Abnehmer nennt, oder jede Variante, sobald ein Abnehmer ein Team oder ein Tag ist, sucht untätig einmal pro Sekunde nach Arbeit. Sie nimmt den besten offenen Auftrag, dessen Truhe innerhalb ihres Bereichs plus 32 Blöcke liegt, reserviert ihn, und die Reservierung verfällt, sobald sie aufhört zu arbeiten; sie bleibt über Speichern und Laden hinweg. Abbauen dauert so lange wie bei einem Spieler mit dem Werkzeug des Arbeiters, Effizienz eingeschlossen, und Glück zählt für die Drops; Behutsamkeit nicht. Was er abbaut, landet in seinen `storage`-Items, wenn die Variante welche hat, sonst in seiner Nebenhand, nie auf dem Boden. Kann er nichts mehr tragen, geht er zur Truhe und legt alles hinein. Jeder Block nutzt das Werkzeug ab, und ein Arbeiter, dessen Werkzeug zerbricht, holt sich ein neues derselben Art aus der Truhe oder ruht eine Minute, wenn keines da ist. Stirbt ein Arbeiter, lässt er sein Werkzeug und was er in den Händen hält fallen, und sein Speicher leert sich einmal, wie Speicher es immer tut. `mobGriefing` hält ihn nicht auf, denn ein Spieler hat um die Arbeit gebeten.

**Wer für wen arbeitet.** Ist der Spieler, der einen Auftrag eröffnet, in einem Scoreboard-Team, nehmen ihn nur Arbeiter dieses Teams. Sonst gehört der Auftrag diesem Spieler, und ein Arbeiter gehört dem ersten Spieler, der ihm Arbeit gibt, per Werkzeug, per `hire` oder indem er dessen Auftrag annimmt; danach arbeitet er nur noch Aufträge dieses Spielers ab. Ein freier Arbeiter, den ein Spieler in einem Team einstellt oder dem er ein Werkzeug gibt, tritt diesem Team bei.

**Erscheinen an der Truhe.** Ein Auftrag, der zehn Sekunden lang keinen Arbeiter hatte, lässt einen seiner Varianten-Abnehmer neben seiner Truhe erscheinen, bis zu `spawnCap` für diesen Auftrag. Der erschienene Arbeiter gehört dem Team oder Spieler des Auftrags.

## Expositionen

*kreaturen und gefahren*

`<namespace>/exposures/*.json`

Der Pfad der Datei ist der Name der Gefahr, und ihre Todesmeldung kommt aus dem Sprachschlüssel `death.attack.rdpl.<file name>`.

Eine vom Pack definierte Gefahr: benannte Blöcke, Items, Dimensionen, Biome, Strukturen, Höhlenregionen, Höhen und Jahreszeiten belasten Spieler, die in der Nähe dieser Blöcke stehen, diese Items bei sich tragen oder sich in diesen Dimensionen aufhalten, in Stufen; jede Stufe bringt Effekte und wiederkehrenden Schaden. Eine Gefahr kann auch von Mobs und Spielern in der Nähe übertragen werden oder mit dem Regen fallen ([Ansteckung und Wetter](#ansteckung-und-wetter)). Eine Datei definiert eine Gefahr, mehrere laufen nebeneinander. Die Standardwerte der Schlüssel entsprechen der Strahlung von Immersive World.

```json
{
  "blocks": [ "mypack:nuclear_waste=2", "mypack:uranium_ore" ],
  "items": [ "mypack:nuclear_waste", "#oreUranium=2" ],
  "dimensions": [ "-1" ],
  "biomes": [ "minecraft:desert=2", "#SANDY" ],
  "structures": [ "Village", "mypack:ruin=2" ],
  "caveRegions": [ "mypack:glowcave=2" ],
  "heights": [ "-64:0=2", "200:=1" ],
  "seasons": [ "summer", "winter=2" ],
  "seasonDimension": "mypack:skylands",
  "immunity": "mypack:antirad",
  "immuneItems": [ "mypack:hazmat_helmet", "#itemHazmat" ],
  "immuneTeams": [ "scientists" ],
  "onClear": "mypack:rad/clear",
  "scanInterval": 20,
  "range": 10,
  "sourcesForNextLevel": 4,
  "skipsCreative": true,
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": "mypack:rad/low", "damage": 4.0, "damageInterval": 160,
      "effects": [ { "potion": "minecraft:nausea", "duration": 0, "amplifier": 0, "ambient": false, "showParticles": false },
                   { "potion": "minecraft:hunger" } ] },
    { "effect": "mypack:radiation_2", "onEnter": "mypack:rad/high", "damage": 8.0, "damageInterval": 120,
      "effects": [ { "potion": "minecraft:nausea", "amplifier": 1 }, { "potion": "minecraft:hunger", "amplifier": 1 } ] }
  ]
}
```

`onClear` und das `onEnter` jeder Stufe nehmen auch die Objektform an, hier mit beiden gezeigt:

```json
{
  "onClear": {
    "runs": "mypack:rad/clear",
    "scriptFile": "scripts/rad_clear.js",
    "args": { "sound": "mypack:geiger_off" }
  },
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": { "include": [ "scripts/lib/rad.js" ], "scriptFile": "scripts/rad_low.js" } }
  ]
}
```

| Schlüssel             | Pflicht       | Wert                                             | Standard                | Was er macht                                                                                                                                                                                                                                                                                                                                                             |
| --------------------- | ------------- | ------------------------------------------------ | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blocks`              | eines der elf | Liste aus `block` oder `block=level`             |                         | Blöcke, die einen Spieler in ihrer Nähe belasten. Ohne Stufe gilt 1                                                                                                                                                                                                                                                                                                      |
| `items`               | eines der elf | Liste aus `item` oder `item=level`               |                         | Items, die einen Spieler belasten, der sie im Inventar, in der Nebenhand, auf den Rüstungsplätzen oder auf den Bauble-Plätzen trägt. Ein Name kann auch `#ore`, `*` oder jede Form sein, die ein Itemname sonst annimmt                                                                                                                                                  |
| `dimensions`          | eines der elf | Liste aus `dim` oder `dim=level`                 |                         | Dimensions-IDs oder `namespace:name` einer Dimensionsdatei des Packs, die jeden Spieler darin belasten                                                                                                                                                                                                                                                                   |
| `biomes`              | eines der elf | Liste aus `biome` oder `biome=level`             |                         | Biome, die jeden Spieler belasten, der darin steht. `#` nennt einen BiomeDictionary-Typ                                                                                                                                                                                                                                                                                  |
| `environments`        | eines der elf | Liste aus `environment` oder `environment=level` |                         | Umgebungen, die jeden Spieler in der Dimension belasten, solange sie aktiv sind, benannt wie in der Dimensionsdatei. `default` zählt auch. Ohne Stufe gilt 1                                                                                                                                                                                                             |
| `structures`          | eines der elf | Liste aus `structure` oder `structure=level`     |                         | Strukturen, die einen Spieler darin belasten. Eine Pack-Struktur zählt innerhalb von `range` Blöcken                                                                                                                                                                                                                                                                     |
| `caveRegions`         | eines der elf | Liste aus `region` oder `region=level`           |                         | Höhlenregionen, die einen Spieler darin belasten. Ein Name ohne Namensraum nimmt den Namensraum dieser Datei                                                                                                                                                                                                                                                             |
| `heights`             | eines der elf | Liste aus `from:to=level`                        |                         | Y-Bereiche, die einen Spieler darin belasten. Eine Seite leer zu lassen heißt keine Grenze                                                                                                                                                                                                                                                                               |
| `seasons`             | eines der elf | Liste aus `season` oder `season=level`           |                         | Jahreszeiten im Jahreszyklus einer Pack-Dimension, die jeden Spieler belasten, solange sie gelten, benannt wie `seasons.order` der Dimension sie nennt. Ohne Stufe gilt 1. Eine Dimension ohne Jahreszeiten trifft nie zu                                                                                                                                                |
| `seasonDimension`     | nein          | Dimensions-ID oder `namespace:name`              | der eigene des Spielers | Die Dimension, deren Jahreszeitenzyklus `seasons` liest. Weglassen, um die Dimension zu lesen, in der der Spieler ist                                                                                                                                                                                                                                                    |
| `levels`              | ja            | Liste von Stufen                                 |                         | Die Abstufung der Schwere, der erste Eintrag ist Stufe 1. Ein Spieler bekommt die höchste Stufe, die irgendeine Quelle erreicht                                                                                                                                                                                                                                          |
| `immunity`            | nein          | Trankname                                        | keine                   | Ein Effekt, dessen Träger gar nicht belastet wird                                                                                                                                                                                                                                                                                                                        |
| `immuneItems`         | nein          | Liste von Item-Namen                             | keine                   | Eine Entität, die eines dieser Items an den Rüstungsplätzen oder in einer Hand trägt oder hält (beide Hände und die Bauble-Plätze eingeschlossen), wird gar nicht belastet, wie bei `immunity`. Ein Name kann auch `#ore` oder `*` sein. Je Rüstungsteil einen nennen; ein einzelnes Teil genügt. Ein unbekannter Item-Name wird als Fehler protokolliert und ignoriert. |
| `immuneTeams`         | nein          | Liste von Scoreboard-Teamnamen                   | keine                   | Mitglieder dieser Teams (Teamdateien des Packs oder `/scoreboard teams`) sind nicht belastet. Ein unbekannter Teamname passt nie.                                                                                                                                                                                                                                        |
| `onClear`             | nein          | Funktions-ID oder Objekt                         | keine                   | Läuft als Spieler, wenn dessen Stufe auf 0 fällt, auch beim Wechsel in den Kreativmodus. Nimmt eine Funktions-ID oder die oberhalb dieser Tabelle gezeigte Objektform an, siehe Skripte in jeder Definition im Steuerungskapitel.                                                                                                                                        |
| `scanInterval`        | nein          | Ticks                                            | `20`                    | Wie oft Umgebung und Inventar geprüft werden                                                                                                                                                                                                                                                                                                                             |
| `range`               | nein          | Blöcke                                           | `10`                    | Wie weit die Wirkung eines Blocks reicht, als Kugel                                                                                                                                                                                                                                                                                                                      |
| `sourcesForNextLevel` | nein          | int                                              | `0`                     | So viele Quellen einer Stufe in der Nähe heben sie um eine weitere an. `0` schaltet das ab                                                                                                                                                                                                                                                                               |
| `skipsCreative`       | nein          | boolean                                          | `true`                  | `true`: Kreativ- und Zuschauerspieler bleiben verschont. `false`: auch sie sind betroffen                                                                                                                                                                                                                                                                                |

### Stufen

*expositionen*

Jede Stufe:

| Schlüssel        | Pflicht | Wert                     | Standard | Was er macht                                                                                                                                                                                                                    |
| ---------------- | ------- | ------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `effect`         | ja      | Trankname                |          | Der Effekt, der die Stufe am Spieler markiert. Seine Anwesenheit steuert den Schaden, es sollte also einer sein, den das Pack dafür definiert                                                                                   |
| `damage`         | nein    | halbe Herzen             | `0`      | Schaden alle `damageInterval` Ticks, solange die Stufe anliegt. Er ignoriert Rüstung                                                                                                                                            |
| `damageInterval` | nein    | Ticks                    | `160`    | Wie oft dieser Schaden zugefügt wird                                                                                                                                                                                            |
| `effects`        | nein    | Liste von Effekten       | keine    | Zusätzliche Effekte, gleiche Form wie bei Trankarten. Ohne `duration` folgen sie dem Prüfintervall                                                                                                                              |
| `onEnter`        | nein    | Funktions-ID oder Objekt | keine    | Läuft als Spieler jedes Mal, wenn die Stufe auf diese Stufe wechselt, nach oben oder unten. Nimmt eine Funktions-ID oder die unter Expositionen gezeigte Objektform an, siehe Skripte in jeder Definition im Steuerungskapitel. |

Die erste Prüfung nach dem Beitritt eines Spielers zeigt keine Karten: Ein Spieler, der auf Stufe 0 gefunden wird, bleibt in Ruhe, daher läuft `onClear` nicht, und einer, der über 0 gefunden wird, führt das `onEnter` dieser Stufe aus.

Immunität hat drei Formen, und jede davon lässt den Träger gar nicht belastet werden: der Trank `immunity`, eines der `immuneItems`, die getragen oder in der Hand gehalten werden, oder die Mitgliedschaft in einem der `immuneTeams`. Ein Stufenwechsel führt das `onEnter` der neuen Stufe aus (eine Funktions-ID oder die Objektform), oder `onClear`, wenn die Stufe auf 0 fällt. Die Funktionen laufen mit Berechtigungsstufe 2 und mit @s als Spieler, nachdem der Markierungseffekt der Stufe angewendet wurde. Die erste Prüfung nach dem Beitritt setzt die Startstufe, ohne etwas auszulösen; ein Spieler, der bereits belastet einloggt, führt also nichts aus, bis sich die Stufe ändert, und ein Respawn behält die Stufe. Dieselbe Änderung löst auch den Kartentrigger `exposure_level` aus.

Die Stufeneffekte halten etwas über die nächste Prüfung hinaus, Weggehen lässt sie also von selbst auslaufen. Die Todesmeldung bei Tod durch Expositionsschaden stammt aus `death.attack.rdpl.<file name>`, die die Sprachdateien des Packs liefern.

Eine Quelle, die an den Füßen des Spielers gilt, wird bei jedem Scan geprüft und endet daher in dem Moment, in dem der Spieler sie verlässt.

### Ansteckung und Wetter

*expositionen*

Zwei weitere Quellen in derselben Datei. Träger und belastete Wesen geben die Gefahr an empfängliche Wesen in ihrer Nähe weiter, und Regen oder Gewitter belasten Spieler, die ungeschützt darin stehen.

```json
{
  "carriers": [ "minecraft:zombie_villager=2" ],
  "contagious": true,
  "catchers": [ "minecraft:player", "minecraft:villager" ],
  "contagionRange": 4,
  "contagionChance": 0.1,
  "contagionDuration": 1200,
  "weather": [ "rain", "thunder=2" ],
  "weatherDimensions": [ "0" ],
  "levels": [ { "effect": "mypack:sickness_1", "damage": 1.0 }, { "effect": "mypack:sickness_2", "damage": 2.0, "damageInterval": 80 } ]
}
```

| Schlüssel           | Pflicht        | Wert                                   | Standard           | Was er macht                                                                                                                             |
| ------------------- | -------------- | -------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `carriers`          | eines der zehn | Liste aus `entity` oder `entity=level` |                    | Mobs oder `minecraft:player`, die die Gefahr immer auf dieser Stufe weitergeben. Ohne Stufe gilt 1                                       |
| `contagious`        | nein           | boolean                                | `false`            | `true`: wer belastet ist, gibt die Gefahr auf seiner aktuellen Stufe weiter. `false`: sie breitet sich nicht aus                         |
| `catchers`          | nein           | Liste von Entity-Namen                 | `minecraft:player` | Wer sich anstecken kann. Ein Mob steckt sich nur bei Trägern und belasteten Wesen an; Blöcke, Items und Wetter wirken nicht auf ihn      |
| `contagionRange`    | nein           | Blöcke                                 | `4`                | Wie weit ein Träger oder belastetes Wesen reicht, als Kugel                                                                              |
| `contagionChance`   | nein           | `0` bis `1`                            | `0.1`              | Die Chance je Prüfung des Trägers oder belasteten Wesens, dass sich jedes empfängliche Wesen in Reichweite ansteckt                      |
| `contagionDuration` | nein           | Ticks                                  | `1200`             | Wie lange eine Ansteckung die erreichte Stufe hält. Eine neue Ansteckung startet die Zeit neu                                            |
| `weather`           | eines der zehn | Liste aus `kind` oder `kind=level`     |                    | `rain` belastet einen Spieler, auf den Regen fällt: freier Himmel über ihm in einem Biom, in dem es regnet. `thunder` zählt bei Gewitter |
| `weatherDimensions` | nein           | Liste aus `dim`                        | jede Dimension     | Dimensions-IDs oder `namespace:name` einer Dimensionsdatei des Packs, in denen das Wetter belastet                                       |
| `inDimensions`      | nein           | Liste von `dim`                        | jede Dimension     | Dimensions-IDs oder `namespace:name` einer Pack-Dimensionsdatei. Ist es gesetzt, zeigt die Datei Spieler nur in diesen Dimensionen an    |

Eine Ansteckung zählt beim Prüfen als weitere Quelle, die höchste Stufe gewinnt wie bei jeder anderen, und `immunity` schützt auch davor. Die Gefahr breitet sich nur aus, wenn `contagionRange` und `contagionChance` über `0` liegen und die Datei `carriers` nennt oder `contagious` setzt; Mobs werden nur betrachtet, wenn mindestens eine Datei das tut.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](05-creatures-and-hazards-1.md) · [Weiter →](06-the-world-1.md)
