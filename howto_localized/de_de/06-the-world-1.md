[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](05-creatures-and-hazards.md) · [Weiter →](06-the-world-2.md)

# Die Welt

## Weltvorlagen

*die welt*

`<namespace>/worldtemplates/*.json`

Der Pfad der Datei ist der Name der Vorlage, die die Config-Option `worldTemplate` nennen kann, um sie direkt auszuwählen.

Fasst die Gestalt einer Welt in einer Datei zusammen, ein Pack liefert also eine ganze Welt auf einmal.

```json
{
  "name": "Ruby World",
  "default": "void",
  "dimensions": ["minecraft:overworld"],
  "settings": {
    "voidWorld": true,
    "flatBedrock": true,
    "blockBiomes": true
  },
  "structures": {
    "villages": false,
    "mineshafts": false,
    "strongholds": true
  },
  "roles": { "ocean": "mypack:ruby_ocean" },
  "requires": ["mypack"]
}
```

```json
{
  "settings": {
    "pregenRuns": {
      "runs": "mypack:ruby_pregen_done",
      "scriptFile": "scripts/after_pregen.js",
      "args": { "announce": true }
    },
    "resetRuns": "mypack:ruby_reset"
  }
}
```

| Schlüssel    | Pflicht | Wert                                                              | Standard       | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------ | ------- | ----------------------------------------------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | nein    | Text                                                              | der Dateiname  | Wird im Log und in den Berichten angezeigt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `default`    | nein    | Biomname oder `void`                                              | `void`         | Was ein Biom füllt, das die Sperre entfernt hat. `void` lässt dort das Leere-Biom. Ein nicht registriertes Biom wird protokolliert, und die Leere steht an seiner Stelle. `fallback` ist derselbe Schlüssel unter anderem Namen                                                                                                                                                                                                                                                                                                                                        |
| `roles`      | nein    | Objekt aus Rolle zu Biom                                          | keines         | Biome, die bestimmte Rollen füllen: `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains` und `water`, in genau dieser Reihenfolge geprüft, egal in welcher sie in der Datei stehen; ein gesperrtes Biom, das zugleich Ozean und verschneit ist, nimmt also die Ozean-Rolle. Eine Rolle, die `void` oder ein nicht registriertes Biom nennt, fällt an die nächste weiter. Rollen gelten nur in den `dimensions` der Vorlage; anderswo wird ein gesperrtes Biom zur Leere |
| `structures` | nein    | Objekt aus [Strukturname](11-reference.md#wertelisten) zu boolean | keines         | Vanilla-Strukturen: `true` lässt jede einzelne an, `false` schaltet sie aus                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `settings`   | nein    | Objekt                                                            | keines         | Die Einstellungen, die die Vorlage diesem Mod gibt, etwa `oreWhitelist` oder `pregenOnNewWorld`. `pregenRuns` läuft, wenn ein Pregen fertig ist, und `resetRuns`, wenn ein Reset läuft. Jeder nimmt eine Funktions-ID oder ein Objekt mit `runs`, `script` oder `scriptFile`, `args` und `include`, alle optional. Die Funktion läuft zuerst, dann das Skript, wie unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition); ein fehlschlagendes Skript wird protokolliert und ändert nichts                                                   |
| `dimensions` | nein    | Liste von Dimensions-IDs                                          | jede Dimension | Für welche Dimensionen sie gilt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `requires`   | nein    | Liste von Mod-IDs oder Pack-Namespaces                            | keine          | Die Vorlage wird übersprungen, wenn nicht alle da sind                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

Eine Einstellung, die in `settings` steht, gibt es nur dort: Die Konfiguration hat dafür keinen Schlüssel.

Welche Vorlage aktiv ist, entscheidet die Config-Option `worldTemplate`. Steht sie auf `auto`, gewinnt das Pack mit der höchsten Priorität, das eine mitbringt, in derselben Reihenfolge, der alles andere auch folgt; bringen mehrere Packs eine Vorlage mit, nennt das Log sie alle und die, die gilt, denn die übrigen bewirken nichts, samt ihren Einstellungen. Nennst du dort eine Vorlage, ist sie gesetzt. Fünf sind eingebaut und lassen sich so nennen: `void`, `vanilla` (Ozeane, Flüsse, Strände, Pilzfelder, Sümpfe und Hügel bleiben die des Spiels, überall sonst Ebenen), `ocean` (Flüsse und Strände bleiben, überall sonst Ozean), `plains` und `desert`. `auto` wählt nie eine eingebaute.

**Ein Biom kann anders bauen.** Ein `biomes`-Objekt in `settings` hält eigene Dorf-Einstellungen für ein benanntes Biom, sodass ein Wüstendorf Sandsteinstraßen legt, wo ein Ebenendorf Beton legt, ohne dass eines von beiden ein eigenes Pack wäre. Nenne ein Biom über seine ID, `minecraft:desert`, über eines der Typwörter, die dieser Mod auf Biom-Tags abbildet (`sandy`, `snowy`, `desert`, `forest`, `jungle`, `mountain`, `ocean`, `swamp`, `hot`, `cold` und die übrigen), oder über einen ausgeschriebenen Tag, `#minecraft:is_forest`; eine genaue ID wird vor den Typen angesehen, sodass eine allgemeine Regel für ein Biom übersteuert werden kann. Alles, was in einem Abschnitt nicht genannt ist, fällt auf die einfache Einstellung darüber zurück.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:black_concrete",
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "biomes": {
      "sandy": {
        "villagePathBlock": "minecraft:cut_sandstone",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:snowy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

Jede Blockeinstellung, die eine Straße, eine Brücke, eine Bahn, eine U-Bahn, eine Station oder ein Abwassersystem nimmt, antwortet darauf, und die gewichtete Mischschreibweise funktioniert in einem Abschnitt wie außerhalb. Das Biom wird beim Bauen eines Teilstücks gelesen, und die Blöcke werden überall dort neu genommen, wo der Boden das Biom wechselt, sodass eine Straße oder eine Bahn, die aus einer Wüste hinausführt, genau an der Grenze das Material wechselt. Eine Logzeile beim Laden der Welt sagt, wie viele Abschnitte ein Pack mitbringt, und nennt sie; mit Debug sagt jedes Biom, welchen Abschnitt es genommen hat, oder dass es keinen genommen hat und worauf es geantwortet hätte.

## Spielregeln

*die welt*

`<namespace>/gamerules/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

```json
{
  "minecraft:overworld": {
    "doFireTick": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "minecraft:the_nether": {
    "doFireTick": "true"
  }
}
```

Jeder Schlüssel ist die ID der Welt, zu der die Regeln gehören, `minecraft:overworld`, `minecraft:the_nether`, `minecraft:the_end`, eine packeigene oder was ein Mod nutzt; die Zahlen `0`, `-1` und `1` aus 1.12.2 werden weiterhin als die drei Vanilla-Welten verstanden. Werte sind Strings, so wie im Befehl `/gamerule`, also `"false"` statt `false`. Sie werden auf neue Welten angewendet. Eine Regel, die eine Datei auslässt, gilt in dieser Welt mit dem Standard des Spiels, nicht mit dem Wert, den der Rest des Spielstands nutzt, und ein Client mit dem Pack liest dieselben Regeln. Eine Dimensionsdatei trägt dieselben Regeln stattdessen in einem `gameRules`-Block, der immer nur für diese eine Welt gilt. Eine im Spiel geänderte Regel, per `/gamerule` eines Operators oder durch eine andere Mod, wird mit der Welt gespeichert und gilt nach einem Neustart statt des Werts aus dem Pack; wer sie wieder auf den Wert des Packs setzt, verwirft die gespeicherte Änderung.

## Biome

*die welt*

`<namespace>/biomes/*.json`

Der Pfad der Datei ist der Registry-Name des Bioms, `mypack/biomes/ruby_forest.json` registriert also `mypack:ruby_forest`. `name` ist nur das, was der Spieler sieht, und `biome.mypack.ruby_forest` in den Sprachdateien sagt es in jeder Sprache.

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht.

```json
{
  "name": "Ruby Forest",
  "types": ["forest", "dense", "wet"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "baseBiome": "minecraft:forest",
  "waterColor": "8040A0",
  "grassColor": "6BA33C",
  "foliageColor": "4E8B2A",
  "snowColor": "E8F0FF",
  "decoration": {
    "trees": 10,
    "extratreechance": 10,
    "flowers": 4,
    "grass": 5,
    "deadbush": 0,
    "mushrooms": 1,
    "bigmushrooms": 0,
    "reeds": 10,
    "cacti": 0,
    "sand": 3,
    "gravel": 1,
    "clay": 1,
    "waterlily": 0,
    "falls": 1
  },
  "spawns": [
    { "entity": "minecraft:sheep", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "keepDefaultSpawns": false,
  "spawnChance": 0.1,
  "spawnRates": { "surfaceDay": 0.0, "surfaceNight": 0.5, "undergroundDay": 2.0, "undergroundNight": 2.0 },
  "placement": {
    "climate": "warm",
    "weight": 8,
    "villages": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### Das Biom

*biome*

| Schlüssel   | Pflicht | Wert                                   | Standard           | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------- | ------- | -------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | nein    | Text                                   | der Dateiname      | Name, den der Spieler sieht                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `types`     | nein    | Liste von Biomtypen                    | geschätzt          | Schreibt das Biom in die Tags, für die diese Typwörter stehen, etwa `forest`, `cold`, `wet` oder `nether`, damit andere Mods es finden. Weggelassen werden die Typen aus dem Biom geschätzt, so wie das Spiel sie schätzte: `forest` oder `jungle` ab drei Bäumen, sonst `plains`, `hot`, `cold`, `wet` und `dry` aus Temperatur und Niederschlag, `sparse` oder `dense` aus der Baumzahl, `snowy` aus `snow` und `sandy`, `mushroom` oder `mesa` aus einem Boden aus Sand, Myzel oder Terrakotta |
| `baseBiome` | nein    | Biomname                               | `minecraft:plains` | Ein vorhandenes Biom, von dem Einstellungen kopiert werden. Eines, das weder das Spiel noch ein Mod mitbringt, wird protokolliert, und die Ebene wird genommen                                                                                                                                                                                                                                                                                                                                    |
| `inherits`  | nein    | Dateiname                              | keine              | Beginnt mit einer anderen Biomdatei und überschreibt dann, was abweicht; ein Vanilla-Biom wird stattdessen mit `baseBiome` kopiert                                                                                                                                                                                                                                                                                                                                                                |
| `requires`  | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine              | Die Datei wird übersprungen, wenn nicht alle da sind                                                                                                                                                                                                                                                                                                                                                                                                                                              |

Ein Biom ist in dieser Version ein Datenpaket-Eintrag, der für dich unter `worldgen/biome/` geschrieben wird, und das Gelände darunter gehört den Noise-Einstellungen und nicht dem Biom, weshalb es kein `baseHeight` und kein `heightVariation` gibt: Die Form des Landes ergibt sich daraus, wo das Klima das Biom hinsetzt, genau wie bei den Biomen des Spiels. Eine `id` aus 1.12.2 wird gelesen und ignoriert.

### Klima

*biome*

| Schlüssel     | Pflicht | Wert           | Standard | Was er macht                                                                                                                                                                                                      |
| ------------- | ------- | -------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature` | nein    | float          | `0.5`    | Unter 0.15 schneit es, über 1.0 ist es wüstenheiß                                                                                                                                                                 |
| `rainfall`    | nein    | float, 0 bis 1 | `0.5`    | Wie feucht es ist                                                                                                                                                                                                 |
| `rain`        | nein    | boolean        | `true`   | `true`: Es gibt überhaupt Wetter. `false`: Es gibt kein Wetter                                                                                                                                                    |
| `snow`        | nein    | boolean        | `false`  | `true`: Regen fällt als Schnee. Schnee fällt nur, wo die Temperatur unter 0.15 liegt, und das hier ändert die Temperatur nicht, in einem wärmeren Biom regnet es also weiter. `false`: Regen bleibt überall Regen |

### Boden und Farben

*biome*

| Schlüssel      | Pflicht | Wert               | Standard          | Was er macht                                                                                                                             |
| -------------- | ------- | ------------------ | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `topBlock`     | nein    | Blockname          | Gras              | Der Oberflächenblock                                                                                                                     |
| `fillerBlock`  | nein    | Blockname          | Erde              | Direkt unter der Oberfläche                                                                                                              |
| `stoneBlock`   | nein    | Blockname          | Stein             | Die Masse des Untergrunds                                                                                                                |
| `skyStone`     | nein    | Blockname          | das der Welt      | Der Block des Himmelslands in diesem Biom, anstelle des `skyStone` der Welt. Nur wirksam, wenn das `skyStone` der Welt einen Block nennt |
| `skyIslands`   | nein    | Zahl, -1.0 bis 1.0 | das der Welt      | Wie bereitwillig sich das Himmelsland in diesem Biom zu Inseln sammelt, anstelle des `skyIslands` der Welt                               |
| `skyThickness` | nein    | Zahl, 0.0 bis 8.0  | das der Welt      | Wie massiv die Himmelsinseln in diesem Biom sind, anstelle des `skyThickness` der Welt                                                   |
| `waterColor`   | nein    | Hex-Farbe          | `FFFFFF`          | Wasserfärbung                                                                                                                            |
| `grassColor`   | nein    | Hex-Farbe          | aus dem Klima     | Grasfärbung, anstelle der Farbe, die Temperatur und Niederschlag ergäben                                                                 |
| `foliageColor` | nein    | Hex-Farbe          | aus dem Klima     | Laubfärbung, auf dieselbe Weise                                                                                                          |
| `snowColor`    | nein    | Hex-Farbe          | die der Dimension | Färbung des Schnees am Boden, mit Vorrang vor der `snowColor` der Dimension                                                              |

### Dekoration und Spawns

*biome*

| Schlüssel           | Pflicht | Wert                                                                                          | Standard           | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------- | ------- | --------------------------------------------------------------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | nein    | Objekt                                                                                        | die des Basisbioms | Anzahlen pro Chunk, die ändern, was das Basisbiom ohnehin setzt. Gelesen werden `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` und `waterlily`, dazu die Schalter `falls` (Seen und Quellen), `pumpkins`, `desertwells`, `ice` (Eisstacheln und Eisflächen), `fossils` und `rocks` (Felsbrocken im Wald), wobei jeder Wert über null die eigene Rate des Basisbioms beibehält und null oder weniger das jeweilige Element entfernt, und `extratreechance`, eine prozentuale Chance auf einen Baum mehr, wobei `0` auch den Extrabaum wegnimmt, den das Basisbiom auswürfelt. Eine Anzahl für eine Sorte, die das Basisbiom nicht setzt, fügt nichts hinzu; schreibe dafür einen Worldgen-Eintrag. Jeder andere Name wird protokolliert und ignoriert |
| `spawns`            | nein    | Liste von Objekten                                                                            | Vanilla-Liste      | Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `keepDefaultSpawns` | nein    | boolean                                                                                       | `false`            | `true`: Vanillas Liste neben deiner behalten. `false`: Nur deine Liste wird verwendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `spawnChance`       | nein    | float, unter 1                                                                                | `0.1`              | Wie wahrscheinlich beim ersten Erzeugen des Landes eine weitere Herde gesetzt wird. Das Spiel würfelt weiter, solange es Erfolg hat, `1` hört also nie auf und füllt die Welt, bis kein Platz mehr ist. Alles ab 0.99 wird abgelehnt und durch 0.99 ersetzt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `spawnRates`        | nein    | Objekt aus `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` zu einem Faktor | keines             | Wie oft feindliche Mobs hier spawnen, anstelle der globalen Einstellungen. Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

Ein Spawn-Eintrag nimmt `entity` (Pflicht), `type` (`creature`, einer von `monster`, `creature`, `ambient` oder `water`, die Unterstriche in einem Namen wie `water_creature` nach Belieben), `weight` (`10`), `min` (`1`) und `max` (`min`).

Bei `spawnRates` geht es ausschließlich um feindliche Mobs, um sonst nichts. Es nimmt vier Schlüssel und keine anderen: `surfaceDay` und `surfaceNight` für Orte, an denen der Himmel zu sehen ist, `undergroundDay` und `undergroundNight` für Orte, an denen er es nicht ist. Jeder ist ein Faktor darauf, wie oft ein feindlicher Mob erscheinen darf: `1` ist die gewöhnliche Rate, `0` unterbindet sie ganz, unter 1 weist einen Teil der Versuche ab, und über 1 lässt Versuche durch, die das Spiel sonst abgelehnt hätte, `2` sind also doppelt so viele. Ein weggelassener Schlüssel heißt, dass das Biom nicht entscheidet, und es gilt die globale Einstellung für diese Zeit und diesen Ort. Alles andere, was hier steht, ist kein Schlüssel und wird ignoriert, eine Rate, die nach einem Kreaturtyp benannt ist, tut also überhaupt nichts.

### Bestehendes Biom bearbeiten

*biome*

Eine Biomdatei, die nach einem schon vorhandenen Biom benannt ist, etwa `minecraft/biomes/plains.json` für `minecraft:plains`, definiert kein neues Biom. Sie ändert das vorhandene. Jedes bestehende Biom lässt sich bearbeiten, auch das eines anderen Mods. Eine Datei, die nach einem Biom von `minecraft` oder eines geladenen Mods benannt ist, das es nicht gibt, wird ins Log geschrieben und ignoriert.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Schlüssel    | Pflicht | Wert               | Standard   | Was er macht                                                                                                                                                                                                                                         |
| ------------ | ------- | ------------------ | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | nein    | Liste von Objekten | keine      | Einträge, die zu den Spawn-Listen des Bioms hinzukommen. Was das Biom ohnehin spawnt, bleibt, und `keepDefaultSpawns` hat hier keine Wirkung. Ein Eintrag landet in der eigenen Kategorie seines Mobs, egal was `type` sagt                          |
| `decoration` | nein    | Objekt             | wie bisher | Nur `trees` gilt, und nur als `0`, das die Baumfeatures des Bioms entfernt. Jede andere Anzahl ergibt hier keinen Sinn und wird ins Log geschrieben und ignoriert. `pumpkins`, `desertwells`, `ice`, `fossils` und `rocks` gelten für ein neues Biom |

Jeder andere Schlüssel gilt für ein neues Biom und wird hier ins Log geschrieben und ignoriert.

### Wo es generiert

*biome*

| Schlüssel     | Pflicht | Wert                                       | Standard | Was er macht                                                                                                                            |
| ------------- | ------- | ------------------------------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `placement`   | nein    | Objekt                                     | keines   | Wo es generiert. Siehe unten                                                                                                            |
| `villageType` | nein    | `oak`, `sandstone`, `acacia` oder `spruce` | keiner   | Woraus ein Dorf hier gebaut wird: das Ebenen-, Wüsten-, Savannen- oder Taigadorf. Leer baut das Ebenendorf, wie auch ohne den Schlüssel |

| Schlüssel     | Pflicht | Wert                                          | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                  |
| ------------- | ------- | --------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `climate`     | nein    | `icy`, `cool`, `medium`, `warm` oder `desert` | keiner   | Welchem Klimaband es beitritt, denselben fünf, nach denen die eigenen Biome der Oberwelt verteilt werden. Weggelassen, mit einem `weight` von 0 oder mit einem hier nicht aufgeführten Klima wird das Biom registriert, aber nie gesetzt, es sei denn, die `roles` einer Vorlage, das `biome` einer Dimension oder ein Höhenband verlangen es |
| `weight`      | nein    | int                                           | `10`     | Wie oft es gegenüber seinen Nachbarn in diesem Band gezogen wird                                                                                                                                                                                                                                                                              |
| `villages`    | nein    | boolean                                       | `false`  | `true`: Dörfer dürfen generieren. `false`: Sie dürfen nicht generieren                                                                                                                                                                                                                                                                        |
| `strongholds` | nein    | boolean                                       | `false`  | `true`: Festungen dürfen generieren. `false`: Sie dürfen nicht generieren                                                                                                                                                                                                                                                                     |
| `playerSpawn` | nein    | boolean                                       | `false`  | `true`: Der Weltspawn darf hier liegen. `false`: Er darf hier nicht liegen                                                                                                                                                                                                                                                                    |

### Höhenbänder

*biome*

| Schlüssel   | Pflicht | Wert                | Standard   | Was er macht                                                                                                                                                                                                                                     |
| ----------- | ------- | ------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `minHeight` | nein    | int                 | keiner     | Unterste y-Höhe, ab der dieses Biom als 3D-Biom übernimmt. Wird eine der beiden Höhen gesetzt, wird das Biom zu einem Band: außerhalb behält die Säule ihr eigenes Biom, innerhalb meldet jede 4 mal 4 mal 4 große Zelle der Welt dieses         |
| `maxHeight` | nein    | int                 | keiner     | Oberste y-Höhe dieses Bandes                                                                                                                                                                                                                     |
| `replaces`  | nein    | Liste von Biomnamen | jedes Biom | Beschränkt das Band auf Säulen, deren eigenes Biom hier genannt ist, ein Alpenband kann also über Bergen liegen und sonst nirgends. Das eigene Biom einer Säule ist das an ihrer Oberfläche. Ohne `minHeight` oder `maxHeight` bewirkt es nichts |

### Krater

*biome*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Ein `craters`-Objekt drückt überall dort, wo dieses Biom liegt, runde Mulden in den Boden, so wie der Mond von Kratern übersät ist. Ohne es hat das Biom keine. Krater gehören zum Land, wie es zum ersten Mal erzeugt wird, und werden anhand des Weltseeds gesetzt; Land, das schon existiert, behält, was es hatte. Ein Krater ist ganz oder gar nicht da, nie an einer Chunkgrenze abgeschnitten: Ob ein Krater in der Nähe eines Dorfs entsteht, wird beim ersten Erzeugen eines seiner Chunks entschieden und im Spielstand gespeichert, sodass sich jeder spätere Chunk daran hält, auch nach einem Neustart. Sie funktionieren in jeder Dimension, in der das Biom vorkommt, in einer Oberwelt, im Nether, im Ende oder in einer flachen Welt, in den eigenen Dimensionen eines Packs wie in den Vanilla-Dimensionen, und brauchen keine andere Mod.

Das Biom in der Mitte eines Kraters entscheidet, ob er entsteht und wie groß er wird, daher reicht ein Krater am Rand des Bioms ein Stück in das Nachbarbiom hinein. Die Mulde wird von der Bodenoberfläche aus nach unten gegraben, in der Mitte am tiefsten und zum Rand hin steil ansteigend; danach läuft der Oberflächendurchgang des Landes über den Grund, sodass der Grund das Gras, den Sand oder den Stein bekommt, die das Biom dort legt. Eine flache Dimension legt keinen, dort ist der Grund also die Schicht darunter. Unter Wasser oder Lava füllt sich die Mulde mit dieser Flüssigkeit. Ein Krater gräbt nie durch den letzten festen Block einer Spalte.

Ein Krater entsteht nie innerhalb von 12 Blöcken um ein Dorf, seine Gebäude, Stadtstraßen, Grundstücke und Bahnverbindungen eingeschlossen, auch die, die noch gelegt werden müssen, oder um eine [Strukturkarte](07-generating-the-world.md#strukturkarten), damit sie auf dem Boden stehen, für den sie geplant wurden.

| Schlüssel   | Pflicht | Wert               | Standard | Was er macht                                                                                       |
| ----------- | ------- | ------------------ | -------- | -------------------------------------------------------------------------------------------------- |
| `chance`    | nein    | float, `0` bis `1` | `0.1`    | Wie wahrscheinlich jeder Chunk die Mitte eines Kraters enthält. `0` schaltet Krater ab             |
| `minRadius` | nein    | int, `2` bis `64`  | `8`      | Der kleinste Kraterradius in Blöcken                                                               |
| `maxRadius` | nein    | int, `2` bis `64`  | `16`     | Der größte, nie unter `minRadius`. Jeder Krater wählt seinen Radius gleichverteilt zwischen beiden |
| `depth`     | nein    | int, `1` bis `32`  | `6`      | Wie viele Blöcke tief die Mitte der Mulde ist. Zum Rand hin wird sie flacher                       |

### Temperatur nach Höhe

*biome*

**Temperatur nach Höhe.** Ein Biom kühlt mit der Höhe ab, was den Schnee auf die Berggipfel bringt und Regen oberhalb einer Linie beendet. Drei Schlüssel der Gruppe `terrain` verschieben diese Kurve, was in einer Dimension zählt, deren Boden weit über oder unter der Höhe liegt, die das Spiel annimmt. Ohne sie bleibt die spieleigene Kurve, ein Pack, das sie in Ruhe lässt, ändert also nichts.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 80,
    "biomeTemperatureHeightFactor": -0.00125,
    "biomeTemperatureScaleMaxY": 320
  }
}
```

| Schlüssel                      | Wert  | Standard   | Was er macht                                                                                                                                                                    |
| ------------------------------ | ----- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | int   | `80`       | Die Höhe, ab der die Kurve gemessen wird. Auf ihr und darunter meldet ein Biom seine eigene `temperature` unverändert                                                           |
| `biomeTemperatureHeightFactor` | float | `-0.00125` | Wie stark sich die Temperatur je Block oberhalb dieser Höhe verschiebt, die spieleigenen 0.05 über 40 Blöcke. Negativ kühlt mit der Höhe ab, positiv wärmt                      |
| `biomeTemperatureScaleMaxY`    | int   | keiner     | Die Höhe, bei der die Kurve endet, damit eine Welt, die höher ist als die des Spiels, nicht bis zur Decke weiter abkühlt. Ohne sie läuft die Kurve bis zum oberen Rand der Welt |

## Dimensionen

*die welt*

`<namespace>/dimensions/*.json`

Der Pfad der Datei ist die ID der Dimension, `mypack/dimensions/verdant.json` ist also `mypack:verdant`, und genau das nennen ein Portal, ein Tor, eine Spielregeldatei und `/execute in`. Eine numerische ID gibt es in dieser Version nicht, und eine `id` oder ein `suffix` aus 1.12.2 wird gelesen und ignoriert.

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht.

```json
{
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "minHeight": -64,
    "maxHeight": 320,
    "generatorOptions": { "seaLevel": 63, "useLavaOceans": false, "oceanFluid": "mypack:molten_ruby" },
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", { "biome": "minecraft:forest", "weight": 20 }, "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": "minecraft:overworld",
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "starBrightness": 0.8,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20 },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 }
  },
  "physics": { "gravity": 0.4, "fallDamage": 0.5, "arrowGravity": 0.3 },
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 },
  "time": { "dayLength": 36000 },
  "weather": {
    "precipitation": true,
    "lightning": true,
    "snow": false,
    "freeze": false,
    "alwaysRain": false,
    "cycle": { "rainTicks": [1000, 4600], "clearTicks": [1000, 3000], "maxStrength": 0.6, "thunderTicks": [3600, 15600], "calmTicks": [12000, 60000], "thunderStrength": 1.0 },
    "rain": { "particle": "minecraft:rain", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": true },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "minecraft:dust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" },
  "portal": { "frames": ["mypack:standing_gate"], "ignitedBy": "minecraft:flint_and_steel" }
}
```

### Oberste Ebene

*dimensionen*

| Schlüssel    | Pflicht | Wert                                   | Standard | Was er macht                                                                                                                      |
| ------------ | ------- | -------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `inherits`   | nein    | Dateiname                              | keines   | Beginnt mit einer anderen Dimensionsdatei und überschreibt dann, was abweicht                                                     |
| `gameRules`  | nein    | Objekt                                 | keines   | Regeln, die nur hier gelten                                                                                                       |
| `darkDamage` | nein    | Objekt                                 | keiner   | Fügt Spielern, die im Dunkeln stehen, Schaden zu. Siehe [Dunkelheitsschaden](#dunkelheitsschaden)                                 |
| `portal`     | nein    | Objekt                                 | keines   | Ein Rahmen, der diese Dimension öffnet. Siehe [Eine Dimension über einen Rahmen öffnen](#eine-dimension-über-einen-rahmen-öffnen) |
| `skyEvents`  | nein    | Liste von Objekten                     | keine    | Fallende Sterne und Meteoriten. Siehe [Himmelsereignisse](#himmelsereignisse)                                                     |
| `requires`   | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine    | Die Datei wird übersprungen, wenn nicht alle da sind                                                                              |

Eine Dimension ist in dieser Version ein Datenpaket-Eintrag: Der Dimensionstyp und die Noise-Einstellungen werden für dich unter dem Namespace des Packs geschrieben, ein Vanilla-Client erfährt also beim Beitreten von ihr und reist wie in jede andere dorthin. Die Dimension behält ihren eigenen Speicherordner unter der Welt, benannt nach ihrer ID, und ist geladen, solange jemand darin ist oder ein `forceload` einen Chunk hält.

### Bestehende Dimensionen

*dimensionen*

```json
{
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Eine Datei unter `minecraft/dimensions/overworld.json`, `the_nether.json` oder `the_end.json` oder unter der ID einer Dimension, die ein anderer Mod oder ein Datenpaket hinzufügt, etwa `othermod/dimensions/caverns.json`, ändert diese Dimension, statt eine neue hinzuzufügen. Jeder Schlüssel, den die Datei schreibt, gilt dort, und jeder, den sie weglässt, behält das Verhalten der Dimension. Ihre Level-Daten und Chunks bleiben also, wie sie sind, und ein bestehender Spielstand lädt weiter.

`terrain.type` tauscht den Generator aus: Ab dann erzeugte Chunks kommen aus ihm, und `generatorOptions`, `structures` und der Block `biomes` gelten mit ihm. Ohne `terrain.type` entfallen diese Schlüssel, und das Log meldet es, denn auf dieser Version gehören die Biome einer Dimension zu ihrem Generator. Schlüssel, die der Dimensionstyp hält, etwa `hasSkyLight` oder `ambientLight`, werden in den eigenen Typ der Dimension geschrieben. Eine Mod-Dimension, die einen der geteilten Typen des Spiels nutzt oder ihren Typ inline schreibt, behält ihren Typ, und das Log meldet es. Die Zeile `dimensions.existing` der Zusammenfassung listet jede so angewandte Datei.

Eine `sun` oder ein `moon`, die nur `texture` setzen, tauschen das Bild im eigenen Himmel der Dimension aus, und der Mond behält seine Phasen. `bodies`, `stars`, `sun.size` oder `moon.size` ersetzen den ganzen Himmel durch [den von RDPL](#der-himmelsrenderer).

### Der Block `terrain`

*dimensionen*

```json
{
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "structures": true
  },
  "biomes": { "source": "single", "biome": "mypack:deep_caves" },
  "sky": {
    "hasSkyLight": false,
    "surfaceWorld": false,
    "renderSky": false,
    "renderClouds": false,
    "renderWeather": false
  },
  "weather": { "precipitation": false }
}
```

| Schlüssel          | Pflicht | Wert                                                 | Standard          | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------ | ------- | ---------------------------------------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | nein    | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Welcher Generator des Spiels sie baut, mit seinen Noise-Einstellungen kopiert und durch die Schlüssel unten geändert                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `minHeight`        | nein    | int, ein Vielfaches von 16                           | der des Typs      | Der Boden der Dimension. Tiefer als der des Typs macht eine Tiefenwelt unter dem Gelände, siehe [Die Tiefenwelt](#die-tiefenwelt)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `maxHeight`        | nein    | int, ein Vielfaches von 16                           | der des Typs      | Der Block über ihrer Decke                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `generatorOptions` | nein    | Objekt, Text oder Liste                              | keiner            | Für `overworld` und die anderen ein Objekt, oder dessen Text, wie 1.12.2 ihn schrieb, aus `seaLevel`, `useLavaOceans`, `oceanFluid` (eine beliebige Flüssigkeits-ID, etwa `minecraft:lava` oder eine Pack-Flüssigkeit wie `mypack:molten_ruby`, deren Block die Füllung von Ozeanen und Flüssen unter dem Meeresspiegel bildet; sie hat Vorrang vor `useLavaOceans`, und eine nicht geladene Flüssigkeit wird protokolliert, dann entscheidet `useLavaOceans`) sowie `useCaves`, `useRavines`, `useDungeons`, `useLavaLakes`, `useStrongholds`, `useVillages`, `useMineShafts`, `useTemples`, `useMonuments` und `useMansions`, auf false gesetzt, um diese in der Dimension wegzulassen, sowie die Geländeform-Schlüssel `coordinateScale`, `heightScale`, `upperLimitScale`, `lowerLimitScale`, `mainNoiseScaleX`, `mainNoiseScaleY`, `mainNoiseScaleZ`, `depthNoiseScaleX`, `depthNoiseScaleZ`, `depthNoiseScaleExponent`, `baseSize`, `stretchY`, `biomeDepthWeight`, `biomeDepthOffset`, `biomeScaleWeight` und `biomeScaleOffset`, die das Land dieser Dimension so formen, wie es bei den Einstellungen der Oberwelt beschrieben ist. Die Erz-Schlüssel, `<ore>Size`, `<ore>Count`, `<ore>MinHeight` und `<ore>MaxHeight` für coal, iron, gold, redstone, diamond, dirt, gravel, granite, diorite und andesite sowie `lapisSize`, `lapisCount`, `lapisCenterHeight` und `lapisSpread`, und `dungeonChance`, `lavaLakeChance`, `waterLakeChance` und `useWaterLakes` setzen Erze, Verliese und Seen dieser Dimension so, wie es bei den Einstellungen der Oberwelt beschrieben ist, nur in dieser Dimension; `biomeSize` und `riverSize` gelten für die ganze Welt und werden nur aus den Einstellungen der Oberwelt gelesen. Für `flat` die Schichten von unten nach oben, als `"minecraft:bedrock"`, `"59*minecraft:stone"`, `"3*minecraft:dirt"`, `"minecraft:grass_block"`, was zugleich der Standardboden ist, oder der Superflach-Text von 1.12.2, dessen Biomnummer das Biom setzt und dessen `decoration`, `lava_lake` und Strukturnamen so gelesen werden wie beim `generatorOptions` der Oberwelt |
| `structures`       | nein    | boolean                                              | `true`            | Ob Vanilla-Strukturen generieren. `true`: Sie werden generiert. `false`: Sie werden nicht generiert                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `fillBlock`        | nein    | Block-ID                                             | `minecraft:stone` | Bei `cave` das Gestein, aus dem die Welt besteht. Vanilla-Erze ersetzen nur Stein, ein anderer Block bekommt also keine                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `seaLevel`         | nein    | int, 0 bis 255                                       | `32`              | Bei `cave` ist jeder offene Raum unterhalb dieser Höhe Meer. `0` lässt kein Meer entstehen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `seaFluid`         | nein    | Flüssigkeits-ID                                      | `minecraft:water` | Bei `cave` die Flüssigkeit, aus der das Meer besteht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `dungeonAttempts`  | nein    | int, 0 oder mehr                                     | `0`               | Bei `cave`, wie oft pro Chunk ein Vanilla-Verlies versucht wird. Die meisten Versuche finden keinen Raum und setzen nichts; die Oberwelt versucht `8`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

`cave` baut eine geschlossene Welt, 256 Blöcke hoch: Bedrock versiegelt Boden und Decke, jeweils zufällig ein bis fünf Blöcke dick, und alles dazwischen ist `fillBlock`, aufgebrochen von den eigenen Höhlen und Tunneln von RDPL. `generatorOptions` tut bei ihr nichts, auf den modernen Versionen dieser Linie ebenso `minHeight` und `maxHeight`. Mit `structures` auf `true` ziehen sich Minenschächte durch das Gestein.

### Der Block `biomes`

*dimensionen*

| Schlüssel   | Pflicht      | Wert                                                    | Standard           | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------- | ------------ | ------------------------------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | nein         | `inherit`, `single`, `list`                             | `inherit`          | `inherit` nutzt die eigene Biomkarte der Oberwelt, egal welcher Geländetyp, eine Dimension vom Typ `nether` oder `end` bekommt also die Biome der Oberwelt auf ihrem eigenen Boden; `single` überall ein einziges Biom, `list` verteilt die Biome aus `biomeList` bei jedem Geländetyp über die Dimension, auch bei `flat`, `nether` und `end`. Sonst hat eine `flat`-Dimension ein einziges Biom, das von `single` oder das aus ihrem Superflach-Text                                                                           |
| `biome`     | bei `single` | Biomname                                                | `minecraft:plains` | Welches Biom das ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `biomeList` | bei `list`   | Liste von Biomnamen oder `{"biome", "weight"}`-Objekten | keiner             | Die einzigen Biome, die `list` verwendet. Jede Region ist etwa 256 Blöcke breit, mit runden, unregelmäßigen Rändern, und bekommt anhand des Weltseeds zufällig eines der Biome aus der Liste, im Verhältnis zu seinem `weight` (10 für einen bloßen Namen, wie bei einer Biomdefinition), sodass gleiche Gewichte alle etwa gleich häufig machen; jedes kann an jedes andere grenzen. Ein Name, der kein registriertes Biom ist, wird protokolliert und weggelassen; bleibt keines übrig, nutzt die Dimension `minecraft:plains` |

### Der Block `sky`

*dimensionen*

| Schlüssel          | Pflicht | Wert                    | Standard | Was er macht                                                                                                                                                                                                                                                                                                |
| ------------------ | ------- | ----------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | nein    | boolean                 | `true`   | Ob Tageslicht sie erreicht. `true`: Es erreicht sie. `false`: Es erreicht sie nicht                                                                                                                                                                                                                         |
| `surfaceWorld`     | nein    | boolean                 | `true`   | Ob Karten und Kompasse sich wie in der Oberwelt verhalten. `true`: Sie verhalten sich so. `false`: Sie verhalten sich nicht so                                                                                                                                                                              |
| `respawn`          | nein    | boolean                 | `true`   | Ob Spieler hier respawnen. `true`: Sie respawnen hier. `false`: Sie respawnen hier nicht                                                                                                                                                                                                                    |
| `respawnDimension` | nein    | Dimensions-ID           | keine    | Wo sie stattdessen respawnen                                                                                                                                                                                                                                                                                |
| `spawning`         | nein    | boolean                 | `true`   | Ob Mobs spawnen. `true`: Sie spawnen. `false` verhindert jeden Spawn, Spawner eingeschlossen, gleich was die Gruppe `spawning` sagt                                                                                                                                                                         |
| `nether`           | nein    | boolean                 | `false`  | `true`: Wird für Portale und Decken wie der Nether behandelt. `false`: Es wird nicht so behandelt                                                                                                                                                                                                           |
| `beds`             | nein    | boolean                 | `true`   | `true`: Betten funktionieren normal. `false`: Betten explodieren                                                                                                                                                                                                                                            |
| `waterVaporizes`   | nein    | boolean                 | `false`  | `true`: Platziertes Wasser verdampft: Eimer und Spender erzeugen Dampf statt Wasser, zerbrochenes oder geschmolzenes Eis hinterlässt nichts, und Lava fließt wie im Nether. Wasser, das bereits in der Welt liegt oder vom Gelände erzeugt wird, bleibt erhalten. `false`: Platziertes Wasser bleibt Wasser |
| `cloudHeight`      | nein    | int                     | `128`    | Wo die Wolken hängen. Eine Einstellung `cloudHeight`, die diese Dimension nennt, oder eine ohne Dimension hat Vorrang                                                                                                                                                                                       |
| `cloudColor`       | nein    | Hex-Farbe               | keine    | Wolkenfärbung                                                                                                                                                                                                                                                                                               |
| `cloudSpeed`       | nein    | float                   | `1.0`    | Wie schnell die Wolken ziehen. `0` hält sie still, ein negativer Wert kehrt die Richtung um                                                                                                                                                                                                                 |
| `cloudLayers`      | nein    | Liste von Objekten      | keine    | Mehrere Wolkenschichten. Siehe [Nebel, Licht, Wolken und Hitze](#nebel-licht-wolken-und-hitze)                                                                                                                                                                                                              |
| `groundLevel`      | nein    | int                     | `63`     | Meereshöhe, genutzt für den Horizont, die Spawnsuche und dafür, wo eine Ankunft durch ein Tor oder ein Sturz über der Leere landet                                                                                                                                                                          |
| `movementFactor`   | nein    | float                   | `1.0`    | Entfernungsverhältnis zur Oberwelt. Der Nether nutzt 8                                                                                                                                                                                                                                                      |
| `fogColor`         | nein    | Hex-Farbe oder `sample` | keine    | Nebelfärbung am Mittag. Nachts wird sie dunkler wie der Vanilla-Nebel. `sample` mischt den Himmel mit dem Boden um den Spieler                                                                                                                                                                              |
| `showFog`          | nein    | boolean                 | `false`  | `true`: Dichter Nebel, wie im Nether. `false`: Kein dichter Nebel                                                                                                                                                                                                                                           |
| `fogDensity`       | nein    | float, 0 bis 1          | `0.0`    | Wie dicht der Nebel ist. `0` lässt die Vanilla-Sichtweite, `1` zieht ihn bis auf 8 Blöcke heran                                                                                                                                                                                                             |
| `fogGroundWeight`  | nein    | float, 0 bis 1          | `0.5`    | Bei `fogColor: sample`, wie stark der Boden gegenüber dem Himmel zählt                                                                                                                                                                                                                                      |
| `skyColor`         | nein    | Hex-Farbe               | keine    | Himmelsfärbung am Mittag. Nachts wird sie dunkler, bei Regen und Gewitter grauer, wie beim Vanilla-Himmel                                                                                                                                                                                                   |
| `fixedTime`        | nein    | int, Ticks              | keine    | Hält die Tageszeit fest                                                                                                                                                                                                                                                                                     |
| `sunriseColors`    | nein    | boolean                 | `true`   | Ob Sonnenauf- und -untergang eingefärbt werden. `true`: Sie werden eingefärbt. `false`: Sie werden nicht eingefärbt                                                                                                                                                                                         |
| `ambientLight`     | nein    | float, 0 bis 1          | `0.0`    | Mindestlicht überall                                                                                                                                                                                                                                                                                        |
| `darkness`         | nein    | Objekt                  | keiner   | Nimmt die Mindesthelligkeit weg, sodass unbeleuchtete Orte schwarz werden. Siehe [Echte Dunkelheit](#echte-dunkelheit)                                                                                                                                                                                      |
| `nightVisionColor` | nein    | Hex-Farbe               | keine    | Solange der Spieler Nachtsicht hat, nehmen Himmel und Nebel diese Farbe an und blenden mit dem Ablauf des Effekts aus. Wird nur auf dem Client gezeichnet                                                                                                                                                   |
| `nightVisionFog`   | nein    | boolean                 | `true`   | `true`: `nightVisionColor` färbt den Nebel ebenso wie den Himmel. `false`: nur der Himmel nimmt sie an, und der Nebel wird unter Nachtsicht heller, wie in Vanilla. Wird nur auf dem Client gezeichnet                                                                                                      |
| `lightSkyColor`    | nein    | Hex-Farbe               | keine    | Färbung des Tageslichts auf Blöcken und Mobs                                                                                                                                                                                                                                                                |
| `lightBlockColor`  | nein    | Hex-Farbe               | keine    | Färbung von Fackel- und anderem Blocklicht                                                                                                                                                                                                                                                                  |
| `skyFactor`        | nein    | float, 0 bis 1          | `1.0`    | Wie hell das Tageslicht wirkt. Nur auf dem Client gezeichnet, das Spawnen von Mobs ändert sich nicht                                                                                                                                                                                                        |
| `starBrightness`   | nein    | float, 0 bis 1          | keine    | Wie hell die Sterne sind                                                                                                                                                                                                                                                                                    |
| `sunBrightness`    | nein    | float, 0 bis 1          | `1.0`    | Wie hell die Sonne gezeichnet wird                                                                                                                                                                                                                                                                          |
| `moonBrightness`   | nein    | float, 0 bis 1          | `1.0`    | Wie hell der Mond gezeichnet wird, mit `bodies` jeder Körper, der keine eigene `brightness` setzt                                                                                                                                                                                                           |
| `heat`             | nein    | Objekt                  | keines   | Hitzeflimmern über dem Bild. Siehe [Nebel, Licht, Wolken und Hitze](#nebel-licht-wolken-und-hitze)                                                                                                                                                                                                          |
| `renderSky`        | nein    | boolean                 | `true`   | `true`: Himmel, Sonne, Mond und Sterne werden gezeichnet. `false`: Es wird weder Himmel noch Sonne, Mond oder Sterne gezeichnet, es bleibt die Nebelfarbe                                                                                                                                                   |
| `renderClouds`     | nein    | boolean                 | `true`   | `true`: Wolken werden gezeichnet. `false`: Es werden keine Wolken gezeichnet                                                                                                                                                                                                                                |
| `renderWeather`    | nein    | boolean                 | `true`   | `true`: Regen und Schnee werden gezeichnet. `false`: Es werden weder Regen noch Schnee gezeichnet                                                                                                                                                                                                           |
| `sun`              | nein    | Objekt                  | keines   | Eine eigene Sonne. Siehe [Der Himmelsrenderer](#der-himmelsrenderer)                                                                                                                                                                                                                                        |
| `bodies`           | nein    | Liste von Objekten      | keine    | Planeten und Monde am Himmel. Siehe [Der Himmelsrenderer](#der-himmelsrenderer)                                                                                                                                                                                                                             |
| `stars`            | nein    | Objekt                  | keines   | Ein eigenes Sternenfeld. Siehe [Der Himmelsrenderer](#der-himmelsrenderer)                                                                                                                                                                                                                                  |

### Der Himmelsrenderer

*dimensionen*

Sobald `sun`, `moon`, `bodies` oder `stars` gesetzt ist, ersetzt RDPL den Vanilla-Himmel durch einen eigenen. Der zeichnet Kuppel, Morgenrot und Leere wie Vanilla, nimmt Sonne, übrige Himmelskörper und Sterne aber aus dem Pack. Er läuft nur auf dem Client; ein dedizierter Server lädt ihn nie. `renderSky: false` hat weiterhin Vorrang und zeichnet nichts, und einen Himmel ohne Wolken macht `renderClouds: false`.

Ohne `bodies` bleiben der Vanilla-Mond und seine Phasen. Mit `bodies` ist die Liste alles außer der Sonne, eine leere Liste ist also ein Himmel ohne Mond.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30" }
  }
}
```

`sun.color` färbt die Sonne ein, und `sun.auraColor` legt einen weichen Schein um sie, einen Sonnendunst. Beide blassen mit Regen und `sunBrightness` aus wie die Sonne selbst. Sie wirken im Vanilla-Himmel einer [bestehenden Dimension](#bestehende-dimensionen) ebenso wie im eigenen von RDPL, und ein [Zeitfenster](#der-block-time) kann sie für einen Teil des Tages ändern. Ein Körper, der als Stern gedacht ist, erhält denselben Schein und dieselben Linien wie die Sonne.

```json
{
  "sky": {
    "sun": { "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/sky/planet.png", "angle": 60, "tilt": 20, "roll": 30, "spin": -12, "flip": "vertical" },
      { "texture": "mypack:textures/sky/station.png", "angle": 120, "tilt": -10, "gate": "research_mars" }
    ]
  }
}
```

`tilt`, `roll` und `spin` drehen Sonne, Mond und Himmelskörper. `tilt` versetzt Sonne oder Mond neben ihre Bahn, so wie `bodies[].tilt` es für einen Körper tut. `roll` dreht das Bild um seine eigene Mitte und `spin` dreht es weiter, sodass das Bild mit diesem Winkel auf seiner Bahn mitwandert. `spin` zählt Spielticks, 20 pro Sekunde, deshalb lassen Schlafen und `/time` es nicht springen. Sterne bleiben hinter einem gedrehten Bild verdeckt. Die Mond-Schlüssel entfallen, wenn `bodies` gesetzt ist.

Ein Körper kann auf die Forschung warten. Gib ihm `gate`, den Namen eines [Tores](#tore), und er bleibt aus dem Himmel eines Spielers, bis dieses Tor für ihn geöffnet ist. Das Tor braucht keine `dimension`. Eine Liste, die eine Umgebung angibt, ersetzt die Liste der Dimension, Tore eingeschlossen.

| Schlüssel              | Pflicht | Wert                             | Standard          | Was er macht                                                                                                                                                                                                                                                                                                          |
| ---------------------- | ------- | -------------------------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | nein    | Texturpfad                       | die Vanilla-Sonne | Das Bild der Sonne                                                                                                                                                                                                                                                                                                    |
| `sun.size`             | nein    | float                            | `30`              | Halbe Breite der Sonne auf 100 Blöcke Abstand. `0` blendet sie aus                                                                                                                                                                                                                                                    |
| `sun.color`            | nein    | Hex-Farbe                        | weiß              | Färbung der Sonne                                                                                                                                                                                                                                                                                                     |
| `sun.gate`             | nein    | Torname                          | keiner            | Verbirgt die Sonne für jeden Spieler, bis dieses Tor für ihn geöffnet ist. Ein Name, den kein Tor hat, zeigt die Sonne und schreibt einen Fehler ins Log                                                                                                                                                              |
| `sun.auraColor`        | nein    | Hex-Farbe                        | keine             | Farbe des Scheins um die Sonne. Ohne sie gibt es keinen Schein                                                                                                                                                                                                                                                        |
| `sun.auraSize`         | nein    | float                            | `1.5`             | Radius des Scheins als Vielfaches der halben Sonnenbreite, `8` macht ihn also achtmal so breit wie die Sonne. `0` blendet den Schein aus                                                                                                                                                                              |
| `sun.auraHorizon`      | nein    | float, Grad                      | `0`               | `0` lässt den Schein den ganzen Tag voll leuchten. Über `0` schwächt er sich mit der Höhe der Sonne ab: voll am Horizont, so viele Grad darüber ganz verschwunden                                                                                                                                                     |
| `sun.lineCount`        | nein    | int, 0 bis 64                    | `0`               | Anzahl dünner Linien, die von der Sonne ausstrahlen, gleichmäßig verteilt ab den Kantenmitten der Sonne. `8` ergibt je eine Linie von jeder Ecke und jeder Kantenmitte. `0` zeichnet keine                                                                                                                            |
| `sun.lineStart`        | nein    | float, 0 bis 1000                | `0.25`            | Wo die Linien beginnen, als Vielfaches von `sun.size`, gemessen bis zum Rand des Quadrats. `0.25` ist der sichtbare Rand der Vanilla-Sonnentextur, `1` der volle Rand des Texturvierecks                                                                                                                              |
| `sun.lineLength`       | nein    | float, 0 bis 1000                | `3`               | Wie weit jede Linie über ihren Anfang hinausreicht, als Vielfaches von `sun.size`. Am Ende verblasst die Linie zu nichts. Die Linien folgen Neigung und Drehung der Sonne und verblassen bei Regen, aber nicht am Horizont; lange Linien können daher über den Horizont ragen, während die Sonne knapp darunter steht |
| `sun.lineWidth`        | nein    | float, 0 bis 10                  | `0.02`            | Volle Breite der Linie als Bruchteil von `sun.size`                                                                                                                                                                                                                                                                   |
| `sun.lineColor`        | nein    | Hex-Farbe                        | `#40C0C0C0`       | Farbe der Linien. 8 Ziffern sind ARGB, 6 Ziffern bedeuten volle Deckkraft. Das Alpha legt die Stärke am Anfang der Linie fest                                                                                                                                                                                         |
| `sun.tilt`             | nein    | float, Grad                      | `0`               | Wie weit die Sonne nördlich oder südlich neben ihrer Bahn steht, wie `bodies[].tilt` bei einem Körper                                                                                                                                                                                                                 |
| `sun.roll`             | nein    | float, Grad                      | `0`               | Dreht das Bild der Sonne im Uhrzeigersinn um seine eigene Mitte                                                                                                                                                                                                                                                       |
| `sun.spin`             | nein    | float, Grad pro Sekunde          | `0`               | Dreht das Bild weiter, zu `roll` addiert. Negativ dreht es andersherum                                                                                                                                                                                                                                                |
| `sun.flip`             | nein    | `horizontal`, `vertical`, `both` | keiner            | Spiegelt das Bild von links nach rechts, von oben nach unten oder beides. Groß- und Kleinschreibung spielt keine Rolle. Ein unbekannter Wert wird protokolliert und spiegelt nichts                                                                                                                                   |
| `moon.texture`         | nein    | Texturpfad                       | der Vanilla-Mond  | Ein Blatt mit den acht Mondphasen, vier nebeneinander und zwei untereinander. Ohne sie wird der Vanilla-Mond gezeichnet                                                                                                                                                                                               |
| `moon.size`            | nein    | float                            | `20`              | Halbe Breite des Mondes auf 100 Blöcke Abstand. `0` blendet ihn aus. Mit `bodies` entfällt er                                                                                                                                                                                                                         |
| `moon.tilt`            | nein    | float, Grad                      | `0`               | Wie weit der Vanilla-Mond neben seiner Bahn steht, wie `sun.tilt`. Entfällt mit `bodies`                                                                                                                                                                                                                              |
| `moon.roll`            | nein    | float, Grad                      | `0`               | Dreht das Bild des Mondes im Uhrzeigersinn um seine eigene Mitte. Entfällt mit `bodies`                                                                                                                                                                                                                               |
| `moon.spin`            | nein    | float, Grad pro Sekunde          | `0`               | Dreht das Mondbild weiter, wie `sun.spin`. Entfällt mit `bodies`                                                                                                                                                                                                                                                      |
| `moon.flip`            | nein    | `horizontal`, `vertical`, `both` | keiner            | Spiegelt das Bild von links nach rechts, von oben nach unten oder beides. Groß- und Kleinschreibung spielt keine Rolle. Ein unbekannter Wert wird protokolliert und spiegelt nichts. Entfällt mit `bodies`                                                                                                            |
| `bodies[].texture`     | ja      | Texturpfad                       |                   | Das Bild des Körpers                                                                                                                                                                                                                                                                                                  |
| `bodies[].size`        | nein    | float                            | `20`              | Halbe Breite auf 100 Blöcke Abstand. Der Vanilla-Mond hat `20`                                                                                                                                                                                                                                                        |
| `bodies[].angle`       | nein    | float, Grad                      | `180`             | Wie weit er auf der Sonnenbahn hinter der Sonne steht. `180` ist die Stelle des Vanilla-Monds. Mit `followsTime` auf `false` zählt der Winkel ab dem Zenit: `0` steht senkrecht über dir, `90` am Horizont                                                                                                            |
| `bodies[].tilt`        | nein    | float, Grad                      | `0`               | Wie weit er nördlich oder südlich neben der Sonnenbahn steht                                                                                                                                                                                                                                                          |
| `bodies[].followsTime` | nein    | boolean                          | `true`            | `true`: Er läuft mit der Sonne um. `false`: Er steht still am Himmel, statt mit der Sonne umzulaufen                                                                                                                                                                                                                  |
| `bodies[].gate`        | nein    | Tor-Name                         | keines            | Blendet den Körper für jeden Spieler aus, bis dieses Tor für ihn geöffnet ist. Ein Name, den kein Tor hat, zeigt den Körper und protokolliert einen Fehler                                                                                                                                                            |
| `bodies[].roll`        | nein    | float, Grad                      | `0`               | Dreht sein Bild im Uhrzeigersinn um seine eigene Mitte. Ein Ring aus `body` bleibt, wie er ist                                                                                                                                                                                                                        |
| `bodies[].spin`        | nein    | float, Grad pro Sekunde          | `0`               | Dreht das Bild weiter, zu `roll` addiert. Negativ dreht es andersherum                                                                                                                                                                                                                                                |
| `bodies[].flip`        | nein    | `horizontal`, `vertical`, `both` | keiner            | Spiegelt das Bild von links nach rechts, von oben nach unten oder beides. Groß- und Kleinschreibung spielt keine Rolle. Ein unbekannter Wert wird protokolliert und spiegelt nichts                                                                                                                                   |
| `bodies[].brightness`  | nein    | float, 0 bis 1                   | `moonBrightness`  | Wie hell dieser Körper gezeichnet wird, an Stelle von `moonBrightness` und nicht damit multipliziert. Fehlt die Angabe, übernimmt der Körper `moonBrightness`                                                                                                                                                         |
| `bodies[].auraColor`   | nein    | Hex-Farbe                        | keine             | Farbe eines Scheins um den Körper, wie [`sun.auraColor`](#der-himmelsrenderer). Ohne sie gibt es keinen Schein                                                                                                                                                                                                        |
| `bodies[].auraSize`    | nein    | float                            | `1.5`             | Radius des Scheins als Vielfaches von `bodies[].size`, wie `sun.auraSize`. `0` blendet ihn aus. Ohne `bodies[].auraColor` wirkungslos                                                                                                                                                                                 |
| `bodies[].auraHorizon` | nein    | float, Grad                      | `0`               | Wenn gesetzt, wird der Schein mit der Höhe des Körpers schwächer, wie `sun.auraHorizon`. `0` lässt den Schein gleich stark                                                                                                                                                                                            |
| `bodies[].lineCount`   | nein    | int, 0 bis 64                    | `0`               | Anzahl dünner Linien, die von dem Körper ausstrahlen, wie `sun.lineCount`. `0` zeichnet keine                                                                                                                                                                                                                         |
| `bodies[].lineStart`   | nein    | float, 0 bis 1000                | `0.25`            | Wo die Linien beginnen, als Vielfaches von `bodies[].size`, wie `sun.lineStart`                                                                                                                                                                                                                                       |
| `bodies[].lineLength`  | nein    | float, 0 bis 1000                | `3`               | Wie weit jede Linie über ihren Anfang hinausreicht, als Vielfaches von `bodies[].size`, wie `sun.lineLength`. Am Ende verblasst die Linie zu nichts                                                                                                                                                                   |
| `bodies[].lineWidth`   | nein    | float, 0 bis 10                  | `0.02`            | Volle Breite der Linie als Bruchteil von `bodies[].size`, wie `sun.lineWidth`                                                                                                                                                                                                                                         |
| `bodies[].lineColor`   | nein    | Hex-Farbe                        | `#40C0C0C0`       | Farbe der Linien, wie `sun.lineColor`. 8 Ziffern sind ARGB, 6 Ziffern bedeuten volle Deckkraft                                                                                                                                                                                                                        |
| `stars.count`          | nein    | int                              | `1500`            | Wie viele Sterne                                                                                                                                                                                                                                                                                                      |
| `stars.size`           | nein    | float                            | `0.15`            | Der kleinste Stern; der größte ist noch zwei Drittel größer                                                                                                                                                                                                                                                           |

### Nebel, Licht, Wolken und Hitze

*dimensions*

Diese Schlüssel stehen im Block `sky` neben den älteren, die wie bisher weiter funktionieren. Alle werden nur auf dem Client gezeichnet, ein dedizierter Server übergeht sie also, und kein Spielstand ändert sich.

```json
{
  "sky": {
    "fogColor": "sample",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "fogDimsSky": 0.8
  }
}
```

`fogColor: "sample"` liest einmal pro Sekunde die obersten Blöcke in einem Quadrat von 33 mal 33 Blöcken um den Spieler, beleuchtet ihre Kartenfarben passend zur Tageszeit und mischt sie mit der Himmelsfarbe. Der Nebel gleitet zu jeder neuen Probe hinüber. `fogDensity` wirkt mit einer gemessenen, einer festen oder ganz ohne Nebelfarbe. Unter Wasser, in Lava und bei Blindheit bleibt der Vanilla-Nebel.

`lightSkyColor` und `lightBlockColor` färben die Lightmap, also nimmt jeder beleuchtete Block und Mob die Färbung an. `skyFactor` regelt, wie hell das Tageslicht wirkt, während die Lichtstufe, die der Server für Spawnen und Pflanzen zählt, gleich bleibt.

Ohne `cloudLayers` ändert `cloudSpeed` das Tempo der einen Vanilla-Schicht auf `cloudHeight`. Mit `cloudLayers` ist jeder Eintrag eine eigene Schicht, und `cloudHeight`, `cloudSpeed` und `cloudColor` füllen aus, was ein Eintrag weglässt. `renderClouds: false` zeichnet weiterhin keine.

`sunBrightness` und `moonBrightness` blenden Sonne und Mond zusätzlich zum Vanilla-Ausblenden bei Regen aus, im Vanilla-Himmel wie in einem eigenen aus [Der Himmelsrenderer](#der-himmelsrenderer).

`fogDimsSky` lässt dichten Nebel den Himmel verbergen. Sonne, Mond, Himmelskörper und Sterne des [eigenen Himmels](#der-himmelsrenderer) sowie die [Skybox und das Polarlicht](#skybox-polarlicht-und-regenbogen) verblassen um `fogDimsSky` mal die gerade gültige Nebeldichte, auch die eines [Zeitfensters](#der-block-time), und die Skybox nimmt beim Verblassen die Nebelfarbe an. Der Regenbogen verblasst damit nicht.

`heat` legt ein welliges Flimmern über das Bild, solange der Spieler in einem Biom steht, das mindestens so warm ist wie `minTemperature`. Eine Wüste hat 2.0, Ebenen haben 0.8. Das Flimmern blendet über ein paar Sekunden ein und aus und bleibt unter Wasser aus. Es braucht Shader-Unterstützung der Grafikkarte und bleibt aus, solange ein anderer Vollbild-Shader läuft, etwa die Zuschaueransicht.

`mode` bestimmt, wo das Flimmern liegt. `screen` verzerrt einen festen Streifen im unteren Teil des Bildschirms, ganz gleich, wohin der Spieler schaut. `world` folgt stattdessen der Landschaft: Gelände, das näher liegt als `startDistance` Blöcke, bleibt scharf, zum fernen Rand der Sichtweite hin, wo der Nebel einsetzt, wird das Flimmern stärker, und der Himmel flimmert nie, ob der Spieler nach unten, geradeaus oder nach oben schaut.

| Schlüssel              | Pflicht | Wert                 | Standard      | Was er macht                                                                                                         |
| ---------------------- | ------- | -------------------- | ------------- | -------------------------------------------------------------------------------------------------------------------- |
| `cloudLayers[].height` | nein    | float                | `cloudHeight` | Wo die Schicht hängt                                                                                                 |
| `cloudLayers[].speed`  | nein    | float                | `cloudSpeed`  | Wie schnell sie zieht. `0` hält sie still, ein negativer Wert kehrt die Richtung um                                  |
| `cloudLayers[].color`  | nein    | Hex-Farbe            | `cloudColor`  | Ihre Färbung                                                                                                         |
| `heat.strength`        | nein    | float, 0 bis 1       | `0.1`         | Wie stark das Flimmern ist                                                                                           |
| `heat.minTemperature`  | nein    | float                | `1.5`         | Die kühlste Biomtemperatur, bei der es flimmert                                                                      |
| `heat.dayOnly`         | nein    | boolean              | `true`        | `true`: Das Flimmern schwindet mit dem Tageslicht und ist nachts weg. `false`: Es schwindet nicht mit dem Tageslicht |
| `heat.mode`            | nein    | Text                 | `screen`      | Wo das Flimmern liegt, `screen` oder `world`                                                                         |
| `heat.startDistance`   | nein    | float                | `32`          | Im Modus `world` die Entfernung in Blöcken, ab der es flimmert                                                       |
| `fogDimsSky`           | nein    | Dezimalzahl, 0 bis 1 | `0`           | Wie sehr der Nebel den Himmel verblassen lässt. `0` lässt ihn unberührt                                              |

### Echte Dunkelheit

*dimensionen*

```json
{
  "id": 0,
  "sky": {
    "darkness": {
      "mode": "moon",
      "moonLight": [0.0, 0.025, 0.05, 0.075, 0.1],
      "grayNight": false,
      "gamma": 0.0
    }
  }
}
```

`darkness` entfernt die Mindesthelligkeit, die das Spiel überall hinzufügt, sodass eine Höhle oder ein Raum ohne Fackel schwarz ist und nur Block- und Himmelslicht zu sehen sind. Ohne den Schlüssel sieht die Dimension aus wie immer. Er wirkt in RDPLs eigenen Dimensionen und über eine Datei für eine [bestehende Dimension](#bestehende-dimensionen) auch in der Oberwelt, im Nether, im End und in Dimensionen anderer Mods; eine Dimension ohne solche Datei behält ihr gewohntes Licht. Er wird nur auf dem Client gezeichnet, die Lichtstufe, die der Server für Spawns und Pflanzen zählt, bleibt also gleich.

`mode` legt fest, was mit dem nächtlichen Himmelslicht geschieht. `full` nimmt auch das nächtliche Himmelslicht ganz weg. `block` behält das nächtliche Himmelslicht von Vanilla und nimmt nur die Untergrenze unter dem Blocklicht weg. `moon` richtet das nächtliche Himmelslicht nach dem Mond: `moonLight` enthält fünf Werte für 0, 25, 50, 75 und 100 % sichtbaren Mond, von `0` (schwarz) bis `1` (taghell), sodass der Neumond bei `0` völlig dunkel ist.

Im Nether nimmt `darkness` auch dessen eigene, höhere Untergrenze weg, außer die Datei setzt `ambientLight`, das dann entscheidet. Im End bleibt das gleichmäßige Leuchten erhalten, das alles ein wenig erhellt; mit `endGlow` auf `false` verschwindet auch das. Nachtsicht erhellt die Dunkelheit weiterhin.

`grayNight` zeichnet im Modus `block` und `moon` Orte unter Himmelslicht grau statt im leichten Blau der Vanilla-Nacht; im Modus `block` hellt es sie zudem etwas auf. Im Modus `full` zeigt sich dasselbe Grau, solange der Spieler Nachtsicht hat. `gamma` legt die Helligkeitseinstellung auf diesen Wert fest, solange der Spieler in der Dimension ist, und der Regler in den Grafikeinstellungen zeigt ihn an und lässt sich nicht verschieben.

| Schlüssel            | Pflicht | Wert                        | Standard                         | Was er macht                                                                                    |
| -------------------- | ------- | --------------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------- |
| `darkness.mode`      | nein    | Text                        | `full`                           | `full`, `block` oder `moon`, wie oben                                                           |
| `darkness.moonLight` | nein    | Liste mit 5 floats, 0 bis 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | Im Modus `moon` das nächtliche Himmelslicht bei 0, 25, 50, 75 und 100 % Mond                    |
| `darkness.grayNight` | nein    | boolean                     | `false`                          | `true`: Graues nächtliches Himmelslicht im Modus `block` und `moon`. `false`: Es ist nicht grau |
| `darkness.endGlow`   | nein    | boolean                     | `true`                           | `true`: Behält im End das gleichmäßige Leuchten. `false`: Nimmt es weg                          |
| `darkness.gamma`     | nein    | float, 0 bis 1              | keiner                           | Legt die Helligkeitseinstellung in dieser Dimension fest                                        |

### Schnee, Flüssigkeiten, Sterne und Blitze

*dimensions*

Auch diese Schlüssel stehen im Block `sky`, und auch sie werden nur auf dem Client gezeichnet.

```json
{
  "sky": {
    "snowColor": "#C8E0FF",
    "waterFogColor": "#103040",
    "lavaFogColor": "#802000",
    "starColor": "#FFE0A0",
    "starTwinkle": 0.5,
    "lightningColor": "#A080FF",
    "grassTint": "#A0FF80",
    "foliageTint": "#E0A040",
    "birchTint": "#C0D060"
  }
}
```

`birchTint` multipliziert die Farbe von Birkenlaub für sich allein. Fehlt der Schlüssel, nimmt Birkenlaub wie alles andere Laub `foliageTint`.

`grassTint` multipliziert die Farbe von Gras, hohem Gras, Farnen und Zuckerrohr, `foliageTint` die von Laub und Ranken. Die eigene Farbe des Bioms scheint weiter durch, und beide Schlüssel funktionieren im `sky` einer Umgebung, womit eine Jahreszeit die Pflanzen verändert. Gegenstände in der Hand und in Menüs behalten ihre Farben.

`snowColor` färbt Schneeschichten und Schneeblöcke am Boden. Die eigene `snowColor` eines Bioms geht der der Dimension vor, und an Biomgrenzen gehen die Farben ineinander über wie beim Gras.

`waterFogColor` und `lavaFogColor` ersetzen die Nebelfarbe, die die Kamera unter Wasser oder in Lava sieht. Nacht, Tiefe und Nachtsicht dunkeln sie weiterhin ab oder hellen sie auf, wie bei der Vanilla-Farbe.

In dieser Version ersetzt `waterFogColor` überall in der Dimension die `water_fog_color`, die jedes Biom in seinen `effects` trägt. Ist der Schlüssel nicht gesetzt, wirkt die `water_fog_color` eines Vanilla-Biom-JSON wie gewohnt.

`starColor` färbt die Sterne, im Vanilla-Himmel wie in einem eigenen aus [Der Himmelsrenderer](#der-himmelsrenderer). `starTwinkle` lässt sie funkeln: Die Sterne bilden acht Gruppen, die jede in ihrem eigenen Takt dunkler und wieder heller werden, und der Wert gibt an, wie weit sie abdunkeln; bei `1` verschwindet eine Gruppe an ihrem Tiefpunkt ganz.

`lightningColor` färbt Blitze.

| Schlüssel        | Pflicht | Wert                                  | Standard      | Was er macht                                                                                                         |
| ---------------- | ------- | ------------------------------------- | ------------- | -------------------------------------------------------------------------------------------------------------------- |
| `snowColor`      | nein    | Hex-Farbe                             | weiß          | Färbung von Schneeschichten und Schneeblöcken                                                                        |
| `waterFogColor`  | nein    | Hex-Farbe                             | die des Bioms | Nebelfarbe unter Wasser                                                                                              |
| `lavaFogColor`   | nein    | Hex-Farbe                             | `991A00`      | Nebelfarbe in Lava                                                                                                   |
| `starColor`      | nein    | Hex-Farbe                             | weiß          | Färbung der Sterne                                                                                                   |
| `starTwinkle`    | nein    | float, 0 bis 1                        | `0.0`         | Wie weit die Sterne beim Funkeln abdunkeln. `0` lässt sie ruhig leuchten                                             |
| `grassTint`      | nein    | Hex-Farbe                             | weiß          | Multipliziert die Farbe von Gras, hohem Gras, Farnen und Zuckerrohr                                                  |
| `foliageTint`    | nein    | Hex-Farbe                             | weiß          | Multipliziert die Farbe von Laub und Ranken                                                                          |
| `birchTint`      | nein    | Hex-Farbe                             | `foliageTint` | Multipliziert die Farbe von Birkenlaub                                                                               |
| `tintMode`       | nein    | `multiply`, `overlay` oder `absolute` | `multiply`    | Wie die drei Pflanzenfarbtöne auf die eigene Farbe der Pflanze treffen: multipliziert, überlagert oder sie ersetzend |
| `lightningColor` | nein    | Hex-Farbe                             | `737380`      | Färbung der Blitze                                                                                                   |

### Skybox, Polarlicht und Regenbogen

*dimensions*

Auch diese Schlüssel stehen im Block `sky` und werden ebenfalls nur auf dem Client gezeichnet.

```json
{
  "sky": {
    "skybox": {
      "flip": "both",
      "up": "mypack:textures/sky/up.png",
      "down": "mypack:textures/sky/down.png",
      "north": "mypack:textures/sky/north.png",
      "east": "mypack:textures/sky/east.png",
      "south": "mypack:textures/sky/south.png",
      "west": "mypack:textures/sky/west.png",
      "yaw": 90
    },
    "aurora": {
      "color": "#40FF90",
      "topColor": "#8040FF",
      "yaw": 90
    },
    "rainbow": true
  }
}
```

`skybox` malt eigene Bilder an den Himmel, hinter das Morgenrot, die Sonne, den Mond und die Sterne. Gib alle sechs Seiten eines Würfels als vollständige Texturpfade an, so angeordnet wie der aufgeklappte Würfel: `up` grenzt an die Oberkante von `north`, `down` an ihre Unterkante, `west` liegt links davon und `east` rechts, `south` folgt hinter `east`. Oder gib stattdessen nur `panorama` an, ein Bild im Format 2:1, das um den ganzen Himmel gelegt wird: Sein linker Rand zeigt nach Norden, von dort läuft es im Uhrzeigersinn über Osten, Süden und Westen, die oberste Zeile liegt senkrecht oben und die unterste senkrecht unten. Eine Skybox, der eine Seite fehlt und die kein Panorama hat, wird weggelassen, mit einem Fehler im Log.

`aurora` hängt nachts leuchtende Vorhänge tief über den Nordhimmel. Sie wogen langsam, erscheinen, wenn die Sonne untergeht, und sind bei Tag und bei Regen verschwunden. `color` ist die Farbe an ihrem Fuß, `topColor` die, in die sie oben verblassen.

`rainbow` zeigt einen Regenbogen gegenüber der Sonne, sobald der Regen am Tag aufhört. Er verblasst in den zwei Minuten nach dem Regen, und ein neuer Schauer löscht ihn.

Skybox, Polarlicht und Regenbogen können je auf die Forschung warten, wie ein [Körper](#der-himmelsrenderer) es kann. Setze `gate` auf den Namen eines [Tores](#tore), dann zeigt sich der Eintrag nur, wenn dieses Tor für den Spieler geöffnet ist. Für den Regenbogen schreibe ein Objekt anstelle von `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Kein Vanilla-Schlüssel gibt einer Dimension eigene Himmelsbilder, ein Polarlicht oder einen Regenbogen, deshalb wirken diese Schlüssel in jeder Version gleich.

`skybox.yaw` dreht die Skybox von oben gesehen im Uhrzeigersinn, `skybox.pitch` kippt sie um die Ost-West-Achse und `skybox.roll` um die Nord-Süd-Achse, und `skybox.spin` dreht sie weiter um ihren eigenen Pol, nach `pitch` und `roll`, in Grad pro Sekunde Spielzeit; positiv dreht sie von oben gesehen im Uhrzeigersinn, wie `yaw`. Mit `skybox.followsTime` auf `true` läuft sie im Lauf des Tages mit den Sternen um. `aurora.yaw` dreht die Vorhänge von oben gesehen im Uhrzeigersinn. Regenbogen, Morgenröte und Sterne drehen sich nicht.

```json
{
  "sky": {
    "skybox": { "panorama": "mypack:textures/sky/panorama.png" }
  }
}
```

| Schlüssel            | Pflicht | Wert                             | Standard | Was er macht                                                                                                                                                                                             |
| -------------------- | ------- | -------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | nein    | Texturpfad                       | keiner   | Eine Würfelseite: `up`, `down`, `north`, `east`, `south` oder `west`. Alle sechs angeben                                                                                                                 |
| `skybox.panorama`    | nein    | Texturpfad                       | keiner   | Ein Bild, das um den ganzen Himmel gelegt wird, anstelle der Seiten                                                                                                                                      |
| `skybox.yaw`         | nein    | float, Grad                      | `0`      | Dreht die Skybox von oben gesehen im Uhrzeigersinn                                                                                                                                                       |
| `skybox.pitch`       | nein    | float, Grad                      | `0`      | Kippt die Skybox um die Ost-West-Achse                                                                                                                                                                   |
| `skybox.roll`        | nein    | float, Grad                      | `0`      | Kippt die Skybox um die Nord-Süd-Achse                                                                                                                                                                   |
| `skybox.spin`        | nein    | float, Grad pro Sekunde          | `0`      | Dreht die Skybox weiter um ihren eigenen Pol, nach `pitch` und `roll`, in Grad pro Sekunde Spielzeit; positiv dreht sie von oben gesehen im Uhrzeigersinn, wie `yaw`                                     |
| `skybox.flip`        | nein    | `horizontal`, `vertical`, `both` | keiner   | Spiegelt jede Fläche oder das Panorama von links nach rechts, von oben nach unten oder beides. Groß- und Kleinschreibung spielt keine Rolle. Ein unbekannter Wert wird protokolliert und spiegelt nichts |
| `skybox.followsTime` | nein    | boolean                          | `false`  | `true`: Die Skybox dreht sich im Lauf des Tages mit den Sternen mit. `false`: Sie tut es nicht                                                                                                           |
| `aurora.color`       | nein    | Hex-Farbe                        | `40FF90` | Farbe am Fuß der Vorhänge                                                                                                                                                                                |
| `aurora.topColor`    | nein    | Hex-Farbe                        | `8040FF` | Farbe oben, wo die Vorhänge verblassen                                                                                                                                                                   |
| `aurora.yaw`         | nein    | float, Grad                      | `0`      | Dreht die Vorhänge von oben gesehen im Uhrzeigersinn. `0` ist Norden                                                                                                                                     |
| `rainbow`            | nein    | boolean oder Objekt              | `false`  | `true` oder ein Objekt: nach dem Regen einen Regenbogen zeigen. `false`: kein Regenbogen                                                                                                                 |
| `skybox.gate`        | nein    | Torname                          | keiner   | Verbirgt die Skybox für jeden Spieler, bis dieses Tor für ihn geöffnet ist. Ein Name, den kein Tor hat, zeigt sie und schreibt einen Fehler ins Log                                                      |
| `aurora.gate`        | nein    | Torname                          | keiner   | Dasselbe für das Polarlicht                                                                                                                                                                              |
| `rainbow.gate`       | nein    | Torname                          | keiner   | Dasselbe für den Regenbogen                                                                                                                                                                              |

### Der Block `physics`

*dimensionen*

| Schlüssel      | Pflicht | Wert          | Standard        | Was er macht                                                                   |
| -------------- | ------- | ------------- | --------------- | ------------------------------------------------------------------------------ |
| `gravity`      | nein    | float, über 0 | `1.0`           | Fallbeschleunigung hier, als Multiplikator von Vanilla. `0.17` ist mondähnlich |
| `fallDamage`   | nein    | float, über 0 | `1.0`           | Fallschaden hier, als Multiplikator                                            |
| `arrowGravity` | nein    | float, über 0 | folgt `gravity` | Wie schnell Pfeile hier sinken, als Multiplikator                              |

Das sind dieselben Multiplikatoren wie die Weltvorlagen-Schlüssel `worldGravity` und `worldFallDamage`, nur an der Dimension gesetzt. Eine Zeile `dimension=wert` einer Weltvorlage für diese Dimension gewinnt weiterhin; ein bloßer Wert der Weltvorlage gilt nur für Dimensionen, die selbst nichts setzen.

### Dunkelheitsschaden

*dimensionen*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 }
}
```

Ein Spieler, der dort steht, wo das Licht bei `brightness` oder darunter liegt, nimmt alle `interval` Ticks `damage` Schaden. Spieler im Kreativ- oder Zuschauermodus bleiben verschont, und ebenso alle, wenn der Grue-Mod installiert ist. Grue jagt dann stattdessen im Dunkeln; trage die ID der Dimension in Grues eigene Dimensionsliste ein. `brightness` ist das Licht, in dem der Spieler steht, von 0 bis 1: Bei `ambientLight` auf `0` heißt `0.05` ungefähr Lichtstufe 2 oder darunter. Der Schaden ignoriert Rüstung, und allein der Server rechnet ihn aus, daher trifft er auch Spieler ohne den Mod.

| Schlüssel                | Pflicht | Wert                           | Standard | Was er macht                                                                                                                                                                                        |
| ------------------------ | ------- | ------------------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | nein    | float, über 0                  | `2.0`    | Lebenspunkte, die pro Treffer abgehen. `2.0` ist ein Herz                                                                                                                                           |
| `darkDamage.interval`    | nein    | int, Ticks, 1 oder mehr        | `100`    | Ticks zwischen zwei Treffern. `100` sind 5 Sekunden                                                                                                                                                 |
| `darkDamage.brightness`  | nein    | float, 0 bis 1                 | `0.05`   | Trifft bei diesem Licht oder dunkler                                                                                                                                                                |
| `darkDamage.immunity`    | nein    | Trankname                      | keiner   | Ein Spieler mit diesem Effekt nimmt keinen Dunkelheitsschaden. Entspricht `immunity` bei der [Exposition](05-creatures-and-hazards.md#expositionen)                                                 |
| `darkDamage.immuneItems` | nein    | Liste von Gegenstandsnamen     | keiner   | Ein Spieler, der einen dieser Gegenstände trägt oder in der Hand hält (Rüstungsplätze, beide Hände und die Curios-Plätze), nimmt keinen Dunkelheitsschaden. Ein Name darf auch `#tag` oder `*` sein |
| `darkDamage.immuneTeams` | nein    | Liste von Scoreboard-Teamnamen | keiner   | Mitglieder dieser Teams nehmen keinen Dunkelheitsschaden                                                                                                                                            |

### Himmelsereignisse

*dimensionen*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "firework" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma_block", "trail": "flame",
      "structures": [ { "template": "mypack:meteor_small", "weight": 3 }, { "template": "mypack:meteor_big", "weight": 1 } ],
      "explosion": 4.0, "summons": [ { "entity": "minecraft:zombie", "min": 1, "max": 3 } ],
      "message": "A meteor has struck the ground!", "sound": "mypack:meteor_impact", "locateAs": "meteor",
      "afterVisit": { "dimension": "mypack:ruby", "chance": { "day": 0.01, "night": 0.02 } } }
  ]
}
```

Ein Stern kann mit `lightBlock` Licht mitbringen, wie in `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`: Etwa zweimal pro Sekunde, solange ein gefallener Stern dieses Ereignisses in der Dimension liegt oder fällt, wird dieser Block in die Luftzelle gesetzt, in der er sich befindet, und wieder entfernt, sobald der Stern weiterzieht oder aufgehoben wird. Mache aus `lightBlock` einen unsichtbaren Block mit einem `light`-Wert und ohne Kollision (`opaque` und `fullCube` false, `lightOpacity` 0, kleine `bounds`). Das Spiel merkt sich die erleuchteten Zellen nur, solange es läuft; nach einem Neustart bleibt ein übriger Lichtblock daher stehen, bis ihn etwas entfernt. Gib dem Block einen `randomTick` (ein Blockschlüssel), der ihn zu `minecraft:air` macht (zum Beispiel mit `chance` `0.5`), damit er von selbst verschwindet. Ein Meteor braucht diesen Schlüssel nicht, da sein fallender `block` ein Block mit einem `light`-Wert sein kann.

`afterVisit` tauscht die Chance aus, sobald irgendein Spieler in der genannten Dimension war, zu irgendeinem Zeitpunkt seit Beginn der Welt: Die Dimension ist ein Name oder eine ID wie in `dimensions`-Listen, und ihre `chance` hat dieselben zwei Formen wie die des Ereignisses (eine Zahl oder `day` und `night`); fehlt sie, bleibt die Chance des Ereignisses. Bis dahin gilt die eigene `chance` des Ereignisses.

Jede Minute hat jeder Spieler eine `chance`, eine fallende Sternschnuppe zu sehen: Ein Gegenstand der Art `item` erscheint 16 bis 48 Blöcke entfernt, `height` Blöcke über dem Spieler, und fällt mit einer Partikelspur zu Boden, wo ihn jeder aufheben kann. Sterne sind gewöhnliche herabgefallene Gegenstände und die Spur gewöhnliche Partikel, daher sehen sie auch Spieler ohne den Mod. Der Wurf wird für jeden Spieler in der Dimension gemacht, nur solange die Dimension (oder ihre [Umgebung](#umgebungen)) das Ereignis aufführt. Der fallende Stern ist ein normaler Gegenstand und wird deshalb wie jeder andere Drop mit der Welt gespeichert; nach einem Neustart liegt er noch dort, wo er gefallen ist, zeigt aber keine Spur mehr.

Ein Meteor ist ein fallender Block, der herabstürzt und einschlägt: Er explodiert, hinterlässt eine Struktur und kann Kreaturen mitbringen. Er landet innerhalb von `radius` Blöcken um den Spieler, für den der Wurf gemacht wurde. Liegt diese Stelle außerhalb geladenen Landes, wartet der Meteor und schlägt das erste Mal ein, wenn die Stelle geladen wird; daher landen Meteore auch dort, wo niemand ist. `locateAs` macht jeden Meteor mit `/rdplserver locate <name>` auffindbar, auch die wartenden. `keepOff` verhindert, dass ein zweiter Meteor in der Nähe eines kürzlichen landet. In den ersten `graceDays` Tagen der Welt fallen keine Meteore. Ein Meteor, der in der Luft ist, wenn der Server stoppt oder sein Gebiet entladen wird, wird mit der Welt gespeichert und fällt mit seiner Spur weiter, sobald das Gebiet wieder geladen ist; was er beim Einschlag tut, wird beim Wurf entschieden. Meteore sind gewöhnliche fallende Blöcke, Partikel, Explosionen und Chat-Text, daher sehen sie auch Spieler ohne den Mod, solange `block` ein Vanilla-Block ist.

| Schlüssel                           | Pflicht | Wert                                                  | Standard                | Was er macht                                                                                                                                                               |
| ----------------------------------- | ------- | ----------------------------------------------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | ja      | `star`, `meteor`                                      | keiner                  | Die Art des Ereignisses. Einträge anderer Art werden ignoriert                                                                                                             |
| `skyEvents[].item`                  | ja      | Gegenstands-ID                                        | keiner                  | Der Gegenstand, der fällt. Nur bei Sternen                                                                                                                                 |
| `skyEvents[].chance`                | nein    | float, 0 bis 1, oder { "day": float, "night": float } | `0.3`                   | Chance je Spieler bei jedem Wurf. `1` heißt jedes Mal. Die Objektform legt eine Chance für den Tag und eine für die Nacht fest                                             |
| `skyEvents[].per`                   | nein    | `player_minute`                                       | `player_minute`         | Wie oft die Chance gewürfelt wird: einmal pro Minute für jeden Spieler                                                                                                     |
| `skyEvents[].night`                 | nein    | true oder false                                       | `false`                 | `true` lässt das Ereignis nur nachts geschehen (Tageschance 0)                                                                                                             |
| `skyEvents[].height`                | nein    | `[min, max]`, 1 bis 256                               | `[32, 64]`              | Blöcke über dem Spieler, wo ein Stern erscheint, oder über dem Boden, wo ein Meteor erscheint                                                                              |
| `skyEvents[].sound`                 | nein    | Sound-ID                                              | keiner                  | Sound, der in der Nähe des Spielers gespielt wird, wenn ein Stern fällt, oder dort, wo ein Meteor einschlägt                                                               |
| `skyEvents[].trail`                 | nein    | Partikelname                                          | keiner                  | Partikel, die entlang des Falls zurückbleiben, etwa `firework`                                                                                                             |
| `skyEvents[].lightBlock`            | nein    | Block-ID                                              | keiner                  | Nur bei Sternen. Ein Block, der als Licht in die Luftzelle gesetzt wird, in der ein gefallener Stern liegt oder fällt, und entfernt wird, wenn er weiterzieht oder weg ist |
| `skyEvents[].afterVisit.dimension`  | nein    | Dimensionsname oder ID                                | keiner                  | Sobald ein Spieler diese Dimension besucht hat, ersetzt `afterVisit.chance` die `chance`. Pflicht, wenn `afterVisit` angegeben ist                                         |
| `skyEvents[].afterVisit.chance`     | nein    | float, 0 bis 1, oder { "day": float, "night": float } | Wert des Ereignisses    | Die Chance nach dem Besuch. `night` auf `true` am Ereignis setzt den Tageswert weiterhin auf null                                                                          |
| `skyEvents[].graceDays`             | nein    | ganze Zahl, 0 oder mehr                               | `0`                     | Nur Meteore. Tage am Anfang der Welt, an denen kein Meteor fällt                                                                                                           |
| `skyEvents[].radius`                | nein    | ganze Zahl, 0 bis 100000                              | `128`                   | Nur Meteore. Blöcke vom Spieler entfernt, wo der Meteor landen darf                                                                                                        |
| `skyEvents[].block`                 | nein    | Block-ID                                              | `minecraft:magma_block` | Nur Meteore. Der Block, der fällt                                                                                                                                          |
| `skyEvents[].keepOff.chunks`        | nein    | ganze Zahl                                            | `0`                     | Nur Meteore. Innerhalb dieser Anzahl Chunks um diesen herum landet kein anderer Meteor. `0` heißt aus                                                                      |
| `skyEvents[].keepOff.ticks`         | nein    | ganze Zahl                                            | `0`                     | Nur Meteore. Wie lange `keepOff.chunks` gilt, in Ticks                                                                                                                     |
| `skyEvents[].structures`            | nein    | Liste von Objekten                                    | keiner                  | Nur Meteore. Strukturen, die beim Einschlag zurückbleiben, eine nach Gewicht gewählt und auf den Einschlagpunkt zentriert                                                  |
| `skyEvents[].structures[].template` | ja      | Strukturvorlagen-ID                                   | keiner                  | Die Struktur                                                                                                                                                               |
| `skyEvents[].structures[].weight`   | nein    | ganze Zahl, 1 oder mehr                               | `1`                     | Wie wahrscheinlich sie gewählt wird                                                                                                                                        |
| `skyEvents[].explosion`             | nein    | float, 0 bis 16                                       | `0`                     | Nur Meteore. Stärke der Explosion am Einschlag (TNT ist 4). `0` heißt keine                                                                                                |
| `skyEvents[].summons`               | nein    | Liste von Objekten                                    | keiner                  | Nur Meteore. Kreaturen, die am Einschlag erscheinen                                                                                                                        |
| `skyEvents[].summons[].entity`      | ja      | Entitäts-ID                                           | keiner                  | Die Kreatur                                                                                                                                                                |
| `skyEvents[].summons[].min`         | nein    | ganze Zahl, 0 bis 64                                  | `1`                     | Mindestens so viele erscheinen                                                                                                                                             |
| `skyEvents[].summons[].max`         | nein    | ganze Zahl, 0 bis 64                                  | `min`                   | Höchstens so viele erscheinen                                                                                                                                              |
| `skyEvents[].message`               | nein    | Text                                                  | keiner                  | Nur Meteore. Chatzeile, die beim Einschlag an jeden Spieler in der Dimension geschickt wird                                                                                |
| `skyEvents[].locateAs`              | nein    | Name                                                  | keiner                  | Nur Meteore. Name, unter dem `/rdplserver locate` den Meteor findet                                                                                                        |

### Der Block `time`

*dimensionen*

```json
{
  "time": {
    "dayLength": 36000,
    "windows": [
      { "from": 13000, "to": 23000, "sky": { "fogDensity": 0.6, "fogColor": "#9AA4B0" } },
      { "from": 23000, "to": 2000, "sky": { "fogDensity": 0.35, "sun": { "color": "#FF9050", "auraColor": "#FF5020" } } },
      { "from": 2000, "to": 13000, "weather": { "precipitation": false } }
    ]
  }
}
```

`windows` ändert einige Schlüssel von `sky` und `weather` für einen Teil jedes Tages: hier Nebel in der Nacht, ein leichterer Nebel und eine dunstig rote Sonne um die Morgendämmerung und Regen nur nachts. `from` und `to` sind Tageszeiten auf der üblichen Skala von 24000 Ticks, auf der 0 Sonnenaufgang ist, 6000 Mittag, 12000 Sonnenuntergang und 18000 Mitternacht; sie dehnen sich mit `dayLength`, sodass 13000 immer kurz nach Sonnenuntergang liegt. Ein Fenster, dessen `from` größer ist als sein `to`, läuft über Mitternacht hinaus. Überlappen sich Fenster, zählt das erste der Liste. Mit `fixedTime` bewegt sich die Tageszeit nie, ein Fenster gilt also entweder immer oder nie.

Änderungen an Nebel und Sonne blenden beim Beginn und Ende eines Fensters innerhalb von ein bis zwei Sekunden ein und aus. Außerhalb aller Fenster gelten die eigenen Schlüssel der Dimension.

| Schlüssel                         | Pflicht | Wert                    | Standard          | Was er macht                                                                                                           |
| --------------------------------- | ------- | ----------------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `dayLength`                       | nein    | int, Ticks              | `24000`           | Wie lange hier ein Tag mit Nacht dauert. Die Mondphase wechselt weiterhin alle 24000 Ticks                             |
| `windows[].from`                  | ja      | int, 0 bis 24000        |                   | Tageszeit, zu der das Fenster beginnt                                                                                  |
| `windows[].to`                    | ja      | int, 0 bis 24000        |                   | Tageszeit, zu der es endet                                                                                             |
| `windows[].sky.fogDensity`        | nein    | float, 0 bis 1          | die der Dimension | [`fogDensity`](#der-block-sky) während des Fensters                                                                    |
| `windows[].sky.fogColor`          | nein    | Hex-Farbe oder `sample` | die der Dimension | [`fogColor`](#der-block-sky) während des Fensters                                                                      |
| `windows[].sky.sun.color`         | nein    | Hex-Farbe               | die der Dimension | [`sun.color`](#der-himmelsrenderer) während des Fensters                                                               |
| `windows[].sky.sun.auraColor`     | nein    | Hex-Farbe               | die der Dimension | [`sun.auraColor`](#der-himmelsrenderer) während des Fensters                                                           |
| `windows[].weather.precipitation` | nein    | `false`                 | die der Dimension | `false`: Regen und Stürme klingen ab und bleiben für die Dauer des Fensters aus                                        |
| `windows[].weather.alwaysRain`    | nein    | boolean                 | die der Dimension | `true`: [`alwaysRain`](#der-block-weather) während des Fensters. `false`: Es regnet während des Fensters nicht ständig |

Jeder andere Schlüssel in einem Fenster wird mit einer Fehlermeldung im Log ignoriert, ebenso `precipitation: true` oder `alwaysRain: true` in einer Dimension, deren `precipitation` auf `false` steht.

### Der Block `weather`

*dimensionen*

| Schlüssel               | Pflicht | Wert                    | Standard                 | Was er macht                                                                                                                                                                                                                                             |
| ----------------------- | ------- | ----------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | nein    | boolean                 | `true`                   | `true`: Es regnet, schneit und stürmt wie gewohnt. `false`: Es regnet, schneit und stürmt hier nie                                                                                                                                                       |
| `lightning`             | nein    | boolean                 | `true`                   | `true`: Regen und Gewitter kommen mit Blitzen. `false`: Regen und Gewitter kommen ohne Blitze                                                                                                                                                            |
| `snow`                  | nein    | boolean                 | `true`                   | `true`: Schnee bleibt liegen. `false`: Schnee bleibt nie liegen                                                                                                                                                                                          |
| `freeze`                | nein    | boolean                 | `true`                   | `true`: Wasser friert wie gewohnt zu. `false`: Wasser friert nie zu                                                                                                                                                                                      |
| `alwaysRain`            | nein    | boolean                 | `false`                  | `true`: Es regnet hier ständig ohne trockene Pausen, vor jedem `cycle`. Mit `precipitation` auf `false` entfällt es. `false`: Es regnet nicht ständig                                                                                                    |
| `cycle.rainTicks`       | nein    | int oder `[min, max]`   | `[1000, 4600]`           | Wie lange ein Schauer dauert                                                                                                                                                                                                                             |
| `cycle.clearTicks`      | nein    | int oder `[min, max]`   | `[1000, 3000]`           | Wie lange es zwischen zwei Schauern trocken bleibt                                                                                                                                                                                                       |
| `cycle.maxStrength`     | nein    | float, über 0 bis 1     | `0.6`                    | Wie stark ein Schauer höchstens wird. Jeder Schauer pendelt zwischen einem Viertel davon und dem vollen Wert. Bei einem Gewitter ignoriert der Regen diesen Wert und baut sich bis zur vollen Stärke auf                                                 |
| `cycle.thunderTicks`    | nein    | int oder `[min, max]`   | keiner                   | Wie lange ein Gewitter dauert. Ohne diesen Wert gibt es in diesem Zyklus nie ein Gewitter                                                                                                                                                                |
| `cycle.calmTicks`       | nein    | int oder `[min, max]`   | `[12000, 180000]`        | Wie lange die Ruhe zwischen zwei Gewittern dauert                                                                                                                                                                                                        |
| `cycle.thunderStrength` | nein    | float, über 0 bis 1     | `1`                      | Wie dunkel ein Gewitter wird. Blitze schlagen erst über `0.9` ein                                                                                                                                                                                        |
| `rain.particle`         | nein    | Partikel-ID             | `minecraft:rain`         | Was dort spritzt, wo Regen aufkommt                                                                                                                                                                                                                      |
| `rain.sound`            | nein    | Soundname               | `minecraft:weather.rain` | Das Geräusch des Regens                                                                                                                                                                                                                                  |
| `rain.volume`           | nein    | float                   | `0.2`                    | Seine Lautstärke, halbiert, wenn der Regen über dir fällt                                                                                                                                                                                                |
| `rain.interval`         | nein    | int                     | `3`                      | Wie selten das Geräusch spielt; höher ist seltener, `0` spielt es bei jeder Gelegenheit                                                                                                                                                                  |
| `rain.color`            | nein    | Hex-Farbe               | `#FFFFFF`                | Färbung des fallenden Regens                                                                                                                                                                                                                             |
| `rain.snowColor`        | nein    | Hex-Farbe               | `#FFFFFF`                | Färbung des fallenden Schnees                                                                                                                                                                                                                            |
| `rain.colorMode`        | nein    | `multiply` oder `solid` | `multiply`               | Wie `rain.color` auf die Regentextur wirkt: `multiply` färbt die graublauen Streifen ein, helle Farben werden dadurch dunkel; `solid` zeichnet die Streifen in `rain.color` und behält Form und Transparenz bei; das Nachtlicht dunkelt sie weiterhin ab |
| `rain.angle`            | nein    | float, 0 bis 180        | `0`                      | Grad gegenüber senkrecht nach unten: `90` weht seitwärts, `180` steigt senkrecht auf. Gezeichnet wird er höchstens 75 Grad geneigt                                                                                                                       |
| `rain.heading`          | nein    | float, Grad             | `0`                      | Wohin er weht: `0` nach Süden, `90` nach Westen, `180` nach Norden, `270` nach Osten                                                                                                                                                                     |
| `rain.splashColor`      | nein    | Hex-Farbe               | ungefärbt                | Färbung der Spritzer, wo Regen auftrifft. Ohne sie bleiben sie ungefärbt                                                                                                                                                                                 |
| `rain.splashUpward`     | nein    | boolean                 | `false`                  | `true`: Aufsteigender Regen (`angle` über `90`) spritzt trotzdem am Boden und ist zu hören. `false`: Aufsteigender Regen spritzt nicht                                                                                                                   |
| `wind.gust`             | nein    | float, 0 bis 90         | `15`                     | Grad, die eine Böe auf ihrem Höhepunkt zu `angle` hinzufügt, nie über die Waagerechte hinaus                                                                                                                                                             |
| `wind.every`            | nein    | int oder `[min, max]`   | `[200, 600]`             | Ticks von einer Böe zur nächsten                                                                                                                                                                                                                         |
| `wind.swing`            | nein    | float, 0 bis 180        | `30`                     | Grad, um die eine Böe `heading` zu einer Seite schwenkt                                                                                                                                                                                                  |

Ein `wind`-Block macht den Regen böig. Hin und wieder neigt ihn eine Böe um bis zu `gust` Grad stärker und schwenkt seine Richtung um bis zu `swing` Grad zur Seite; sie schwillt an und flaut binnen vier Sekunden wieder ab, und die Böen kommen im Abstand von `every` Ticks. Regen und Schnee neigen sich mit, und die Umgebungspartikel der Dimension treiben dorthin, wohin der Regen sich neigt, mit oder ohne Böen. Ein `wind`-Block ohne `rain`-Block gibt dem Regen seine Standardwerte.

Andere Dimensionen teilen sich den Regen der Oberwelt. Ein `cycle` gibt dieser Dimension eigenes Wetter: Schauer kommen und gehen nach den Zeiten oben, egal was die Oberwelt gerade tut. Mit `thunderTicks` gibt es auch Gewitter, nach eigenen Zeiten; trifft ein Gewitter auf einen Schauer, schwillt der Schauer zu voller Stärke an, der Himmel verdunkelt sich, und mit `lightning` auf `true` schlagen Blitze ein. `weatherCeiling` in einer [Weltvorlage](#weltvorlagen) begrenzt weiterhin, wie hoch Regen reicht. Ein [Zeitfenster](#der-block-time) mit `precipitation: false` hält den Regen auf den Rest des Tages beschränkt: Ein Schauer, der schon fällt, klingt innerhalb weniger Sekunden ab, und das Wetter wartet, bis das Fenster endet; ein Fenster mit `alwaysRain` lässt es in seinem Teil des Tages in Strömen regnen.

Ein `rain`-Block ändert, wie Regen und Schnee hier aussehen und klingen, mit oder ohne `cycle`; ohne ihn sehen sie aus und klingen wie in Vanilla.

### Der Block `ambience`

*dimensionen*

| Schlüssel        | Pflicht | Wert                  | Standard         | Was er macht                                                                                                                                                                                                                    |
| ---------------- | ------- | --------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | nein    | Soundname             | keiner           | Musik, die hier statt der üblichen Stücke läuft, auch im Kreativmodus. Beim Ankommen bricht das laufende Stück ab                                                                                                               |
| `musicDelay`     | nein    | int oder `[min, max]` | `[12000, 24000]` | Ticks Stille zwischen zwei Stücken                                                                                                                                                                                              |
| `loopSound`      | nein    | Soundname             | keiner           | Ein Geräusch, das in Schleife läuft, solange du hier bist; es blendet beim Ankommen ein und beim Gehen aus                                                                                                                      |
| `ambientSound`   | nein    | Soundname             | keiner           | Ein Geräusch, das ab und zu spielt, wie der Zusatzklang (additions) eines Bioms                                                                                                                                                 |
| `soundChance`    | nein    | 0,0 bis 1,0           | `0.0111`         | Die Chance pro Tick, dass `ambientSound` spielt                                                                                                                                                                                 |
| `particle`       | nein    | Partikel-ID           | keiner           | Ein Partikel, der um dich herum durch die Luft treibt, etwa `minecraft:ash`, `minecraft:white_ash`, `minecraft:crimson_spore` oder `minecraft:dust`                                                                             |
| `particleChance` | nein    | 0,0 bis 1,0           | `0.00625`        | Seine Dichte, gezählt wie bei modernen Biomen: Pro Tick werden etwa 667 Stellen im Umkreis von 16 Blöcken und 667 weitere im Umkreis von 32 versucht, und jede, die kein voller Block ist, zeigt den Partikel mit dieser Chance |
| `particleColor`  | nein    | Hex-Farbe             | keiner           | Die Tönung eines Partikels, der eine annimmt: `minecraft:dust` und `minecraft:entity_effect`                                                                                                                                    |

Ein `ambience`-Block gibt der Dimension eigene Musik, eigene Geräusche und treibende Partikel. Die Schlüssel speisen die Biomeffekte des Spiels selbst (Musik, Umgebungsschleife, Zusatzklang und Umgebungspartikel), daher klingen und wirken sie wie die eines Bioms, und die Grafikeinstellung „Partikel“ dünnt sie genauso aus. Ein hier gesetzter Schlüssel gilt vor jedem Biom der Dimension; fehlt er, behält jedes Biom sein eigenes, also funktioniert auch ein Vanilla-Biom-JSON mit eigenen Effekten.

### Umgebungen

*dimensionen*

```json
{
  "environments": {
    "storm": {
      "sky": { "skyColor": "#4A5260", "fogColor": "#5A6070", "fogDensity": 0.5, "cloudColor": "#3A3F48", "lightSkyColor": "#B0B8D0" },
      "ambience": { "loopSound": "minecraft:weather.rain" }
    },
    "aurora": {
      "sky": { "aurora": { "color": "#40FF90" }, "starBrightness": 1.0 }
    },
    "swarm": {
      "spawning": { "surfaceNightMonsterRate": 4.0, "undergroundNightMonsterRate": 4.0, "monsterCap": 210, "weights": { "minecraft:zombie": 10, "minecraft:creeper": 0 } }
    },
    "harvest": {
      "growth": {
        "crops": 2.0, "saplings": 2.0, "animals": 2.0, "breeding": 1.5,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#minecraft:saplings": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#minecraft:impermeable"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#minecraft:saplings"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["#minecraft:hoes"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": { "entities": ["#monster"], "health": 2.0, "damage": 1.5, "speed": 1.2, "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:invisibility" }] }, "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } }
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [
        { "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }
      ]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 3.0, "wakeAt": 1000 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow", "minecraft:ice"] } }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    }
  }
}
```

`environments` gibt der Dimension weitere Erscheinungsbilder, auf die im laufenden Spiel umgeschaltet werden kann. Jede Umgebung ist ein Satz von `sky`- und `ambience`-Schlüsseln, der über die der Dimension gelegt wird: Ein Schlüssel, den sie weglässt, behält den Wert der Dimension, ein Objekt wie `sun` oder `aurora` wird mit dem der Dimension zusammengeführt, und eine Liste wie `cloudLayers` oder `bodies` ersetzt deren Liste. Wer `sun`, `moon`, `bodies` oder `stars` setzt, holt den [Himmelsrenderer](#der-himmelsrenderer) dazu, und `renderSky`, `renderClouds` und `renderWeather` schalten die Vanilla-Darstellung aus und wieder ein. Eine Umgebung kann auch [Zeitfenster `windows`](#der-block-time) mitbringen, die dort, wo sie sich überschneiden, vor denen der Dimension kommen. Sie kann dort `dayLength` nicht ändern: Ein `time.dayLength` in einer Umgebung wird ignoriert, mit einem Fehler im Log, und dafür ist `rules.dayLength` weiter unten der Schlüssel.

`/rdplserver environment <dimension> <name>` schaltet die Dimension auf eine Umgebung um, `default` schaltet sie zurück auf ihr eigenes Aussehen; `/rdplserver environment` listet jede Dimension mit Umgebungen und die, die sie gerade nutzt. Der Befehl braucht Berechtigungsstufe 2, also kann eine Funktion ihn ausführen: `runs` einer [Kartenregel](08-game-modes.md#karten), ein Zug oder eine Runde der Wertung, ein Überfall oder ein Befehlsblock ändern so den Himmel, zu einer Tageszeit, an einem bestimmten Tag, nach einer Spielzeit oder bei jedem anderen Auslöser. Die Dimension wird mit ihrer ID angegeben, etwa `minecraft:overworld` oder `mypack:mars`. Die aktive Umgebung wird mit der Welt gespeichert und übersteht so einen Neustart; der Server schickt sie jedem Spieler beim Beitreten und allen, sobald sie wechselt. [Zeitfenster](#der-block-time) wirken weiterhin darüber.

Eine Umgebung mit `layered` auf `true` ersetzt nicht die aktive Umgebung der ganzen Dimension, etwa eine Jahreszeit: Sie wird daneben eingeschaltet, wie eine mit `biomes`, und gilt für die ganze Dimension oder ihre `biomes`. Schlüssel, die sie auslässt, kommen aus der Umgebung darunter. Ein Blutmond, der nur eine `skyColor` angibt, behält also den Farbton der Jahreszeit, und einer, der nur `crops` angibt, behält die `saplings` der Jahreszeit. `fade` ist die Zahl der Ticks, über die Nebeldichte, Nebelfarbe und Sonnenfarbe beim Einschalten der Umgebung allmählich ein- und beim Ausschalten allmählich ausgeblendet werden; der Standard `0` ändert sie sofort.

Eine Umgebung mit `biomes` gilt nur in diesen Biomen. `/rdplserver environment <dimension> <name>` schaltet sie zusätzlich zu dem ein, was die ganze Dimension nutzt, und `/rdplserver environment <dimension> <name> off` schaltet sie wieder aus; `off` auf der Umgebung der ganzen Dimension schaltet die Dimension zurück auf ihr eigenes Aussehen. Mehrere können gleichzeitig an sein, und wo sich ihre Biome überschneiden, gewinnt die zuletzt eingeschaltete. Wer in einem ihrer Biome steht, sieht sie; überall sonst sieht die Dimension aus wie zuvor. Jede genutzte Umgebung wird genauso aufgelistet, gespeichert und gesendet.

Eine Umgebung kann außerdem einen Block `spawning` tragen, der das natürliche Spawnen in der Dimension verändert, solange sie eingeschaltet ist. Seine Raten- und Obergrenzen-Schlüssel haben die Namen und Bedeutungen aus [Spawnen](09-control-1.md#spawnen) und ersetzen die Werte der Welt und der Biome. `weights` skaliert, wie oft ein genannter Mob gewählt wird: `10` macht ihn zehnmal so wahrscheinlich, `0` hält ihn davon ab, von selbst zu spawnen. Mit `biomes` gilt der Block nur dort, und wo sich Umgebungen überlappen, entscheidet die zuletzt eingeschaltete, wie beim Himmel. Eine Obergrenze zählt die Mobart wie in Vanilla in der ganzen Dimension, hält neue Spawns aber nur dort zurück, wo der Block gilt. Ein Schlüssel, den der Block weglässt, behält den üblichen Wert. Wird die Umgebung ausgeschaltet, endet das alles sofort: Bereits gespawnte Mobs bleiben. Die Raten gelten überall dort, wo die Spawnraten der Welt gelten, einschließlich Spawner-Mobs; die Obergrenzen und Gewichte betreffen nur das natürliche Spawnen, und Eier und Befehle sind nie betroffen.

Eine Umgebung kann außerdem einen Block `growth` tragen, der das Wachstum in der Dimension beschleunigt oder verlangsamt, solange sie eingeschaltet ist. `crops` gilt für Feldfrüchte, Stängel, Kakao, Netherwarze, Zuckerrohr, Kaktus, Chorusblüten und jede Mod-Pflanze, die über NeoForges Pflanzenwachstums-Event wächst; `saplings` gilt für Setzlinge, die zu Bäumen wachsen; `animals` bestimmt, wie schnell Jungtiere erwachsen werden; `breeding` bestimmt, wie bald Tiere, die sich gepaart haben, wieder paarungsbereit sind, und bei `0` bekommen gefütterte Tiere keinen Nachwuchs mehr. Jeder Schlüssel ist ein Faktor von `0` bis `100`: `1` ist die übliche Geschwindigkeit, `0.5` die Hälfte, `2` das Doppelte und `0` hält das Wachstum an. Über 1 bekommt eine Pflanze jedes Mal, wenn das Spiel sie zum Wachsen auswählt, zusätzliche Wachstumschancen, sodass Licht, Boden und Wasser weiterhin zählen. Knochenmehl, Füttern und Befehle sind nie betroffen. Mit `biomes` gilt der Block nur dort, und wo sich Umgebungen überlappen, entscheidet die zuletzt eingeschaltete, wie beim Himmel. Ein Schlüssel, den der Block weglässt, behält die übliche Geschwindigkeit. Wird die Umgebung ausgeschaltet, gilt sofort wieder die übliche Geschwindigkeit; was bereits gewachsen ist, bleibt.

Innerhalb von `growth` legt `byBlock` die Geschwindigkeit für einen einzelnen Nutzpflanzen- oder Setzlingsblock oder für eine Gruppe fest, anstelle des Werts von `crops` oder `saplings`: eine Block-ID wie `minecraft:wheat` oder `#` und ein Blocktag wie `#minecraft:saplings`, dazu eine Zahl von `0` bis `100`. Eine Block-ID hat Vorrang vor einem Tag, und passen zwei Tags, gewinnt der zuerst geschriebene. `tooltip` zeigt die Geschwindigkeit auf einem Samen, einem Setzling oder dem Gegenstand einer Nutzpflanze: `here` gibt sie für die Umgebung an, in der der Halter steht, `year` ergänzt eine Zeile für jede Jahreszeit der Dimension, und `off`, der Standard, zeigt nichts. Dafür braucht es den Mod auf dem Client, daher wird bei `vanillaClients` auf `true` nichts angezeigt. `waiver` hebt die Geschwindigkeit für Pflanzen an, über denen ein aufgeführter Block liegt, etwa Glas über einer Winterpflanze: Liegt einer der `blocks` höchstens `within` Blöcke senkrecht über der Pflanze, wächst sie für die genannten `kinds` mit `scale` statt mit der Geschwindigkeit der Umgebung. Mit `clear` auf `true` darf kein Block zwischen Pflanze und aufgeführtem Block voll undurchsichtig sein, sodass ein Dach aus Steinplatten dazwischen die Ausnahme beendet. Tiere und Zucht nutzen `byBlock` und `waiver` nie.

`water` lässt Pflanzen eine Flüssigkeit in der Nähe brauchen. Eine Pflanze, die es erfasst, wächst nur dann mit ihrer üblichen Geschwindigkeit, wenn eine aufgeführte Flüssigkeit innerhalb von `within` Blöcken seitlich und bis zu `height` Lagen darüber oder darunter liegt; ohne sie wird ihre Geschwindigkeit mit `scale` multipliziert, sodass der Standard `0` sie stoppt und `0.25` sie auf ein Viertel verlangsamt. Ohne `blocks` erfasst es Nutzpflanzen und Stängel (alles, was auf den Nutzpflanzen- und Stängelblöcken von Vanilla aufbaut, auch Nutzpflanzen aus Packs) und Setzlinge, nie aber Kaktus, Zuckerrohr, Netherwarze, Chorus, Kakao oder Pflanzen anderer Mods, außer `blocks` nennt sie; `except` nimmt Blöcke wieder heraus, und `kinds` begrenzt es auf Nutzpflanzen oder Setzlinge. Die Geschwindigkeit, die es multipliziert, ist die, die die Umgebung dieser Pflanze ohnehin gibt, einschließlich `byBlock` oder `waiver`; daher wird eine Pflanze mit der Geschwindigkeit `0` nicht durchsucht. `fluids` listet Flüssigkeits-IDs wie `minecraft:water` oder `#` und ein Flüssigkeits-Tag wie `#minecraft:water`; eine fließende Flüssigkeit zählt als ihre Quelle. Mit `flowing` auf `false` zählen nur Quellblöcke, und ein wassergefüllter Block zählt als Quelle. `shape` wählt für die Suche ein Quadrat oder eine Raute. Ist `farmland` auf `true`, zählt feuchter Ackerboden unter der Pflanze ohne Suche als Wasser, und ist `rain` auf `true`, zählt auch eine Pflanze, auf die Regen fällt. Ist `waiver` auf `true`, braucht eine Pflanze, für die das eigene `waiver` der Umgebung gilt, kein Wasser. Ist `bonemeal` auf `true`, wird Knochenmehl auf einer erfassten Pflanze ohne Wasser abgelehnt und nicht verbraucht; ist es `false`, ignoriert Knochenmehl Wasser, wie es jeden Wachstumsschlüssel ignoriert. Ist `breaks` auf `true`, fällt eine erfasste Pflanze ohne Wasser beim nächsten Wachstumsversuch ab und lässt ihre Beute fallen, statt nur nicht zu wachsen, und `scale` gilt für sie dann nicht mehr; ein Stängel verliert nur den Stängel, und eine Pflanze mit Wasser, eine Pflanze unter `waiver` und eine Pflanze in einem nicht geladenen Bereich werden nie zerstört. Eine Suche, die einen nicht geladenen Bereich erreicht, hält eine Pflanze nie an. RDPL macht Vanilla-Nutzpflanzen nie wasserführend, daher zählt eine Pflanze, die im Wasser steht, nicht als Schlüssel; sie zählt nur über die Suche. Dynamic-Trees-Setzlinge wachsen nach eigenem Code, daher ändert `water` ihr Wachstum nie, und `breaks` zerstört sie nie; einer, der in `blocks` steht, wird nur von `bonemeal` betroffen. Ist `tooltip` auf `true`, zeigt ein gehaltenes Samenkorn oder ein Setzling, ob Wasser gefunden wird, fehlt oder nicht nötig ist.

Innerhalb von `growth` lässt `sneak` das Schleichen eines Spielers die Pflanzen um ihn herum wachsen. Jedes Mal, wenn ein Spieler am Boden zu schleichen beginnt, hat jede Pflanze innerhalb von `radius` Blöcken seitlich und `height` Blöcken nach oben oder unten die Chance `chance` zu wachsen, höchstens so viele Pflanzen wie `most`, die nächsten zuerst. Mit `mode` `bonemeal` wächst eine Pflanze, als hätte sie Knochenmehl bekommen, unabhängig vom Licht; mit `tick` erhält sie `ticks` Zufallsticks (standardmäßig einen), die weiterhin dem Licht und den übrigen Wachstumsregeln folgen und sie deshalb meist weniger weit bringen. Mit `mode` `auto` wächst eine Pflanze, die Knochenmehl annimmt, auf diese Weise, und jede andere Pflanze, die zufällig tickt (Zuckerrohr, Kaktus, ein reifer Stängel), bekommt `ticks` Zufallsticks, bis zu 16, was auch der Anzahl der Zufallsticks im Modus `tick` entspricht. Ohne `blocks` sind die Pflanzen Feldfrüchte, Stängel, Kakao, Netherwarzen und Setzlinge sowie alles in den Tags `minecraft:crops` und `minecraft:saplings` (Dynamic-Trees-Setzlinge eingeschlossen); `blocks` ersetzt das durch eine Liste von Block-IDs oder `#Name` (ein Block-Tag wie `#minecraft:saplings`), und `except` führt Blöcke auf, die nie wachsen, auch wenn `blocks` oder der Standard sie erfassen würden. Eine Pflanze, deren Wachstumsgeschwindigkeit in dieser Umgebung `0` ist, über `crops`, `saplings`, `byBlock` oder einen `waiver`, wächst durch Schleichen nicht; andere Geschwindigkeiten ändern daran nichts. `hunger` legt fest, wie viele Nahrungspunkte jedes Schleichen kostet, das etwas wachsen lässt; sie werden direkt von der Nahrungsanzeige abgezogen, und ein Schleichen wird ignoriert, solange die Nahrung des Spielers darunter liegt; Kreativspieler zahlen nichts. `cooldown` ist die kleinste Zahl von Ticks zwischen zwei zählenden Schleichvorgängen eines Spielers, sodass das Halten der Taste oder schnelles Antippen nichts zusätzlich wachsen lässt. `particles` zeigt das Knochenmehl-Funkeln an jeder gewachsenen Pflanze, `sound` fügt den Knochenmehl-Klang hinzu, und `gameModes` begrenzt, welche Spielmodi zählen; Zuschauer zählen nie. `items` lässt ein Schleichen nur zählen, während der Spieler einen passenden Gegenstand in einer Hand hält, etwa `#minecraft:hoes`, `equipment` nur, während jeder aufgeführte Slot einen Treffer enthält, und `enchantment` verlangt zusätzlich, dass jeder dieser Gegenstände diese Verzauberung trägt; `damage` zieht für jede gewachsene Pflanze so viel Haltbarkeit von jedem dieser Gegenstände ab, und die Gegenstände eines Kreativspielers verlieren nichts. `grass` erlaubt einem Spieler, der einen Grasblock in der Nebenhand hält, Erde in Reichweite mit der Chance `chance` in Gras zu verwandeln. `toggle` erlaubt jedem Spieler, den Effekt für sich selbst mit `/rdplserver sneak off` und `/rdplserver sneak on` ein- und auszuschalten (ein Wort allein schaltet nichts um); die Wahl wird gespeichert, und der Befehl meldet den ausgeschalteten Zustand nur dort, wo `toggle` nicht `true` ist. `radius` kann bis 16 reichen, und ein größerer Bereich kostet mehr, deshalb begrenzt `most` weiterhin die pro Schleichen gewachsenen Pflanzen. Es funktioniert nur auf einem Server oder einem integrierten Server, und ein Fake-Spieler (eine Maschine, die als Spieler agiert) zählt nie.

Eine Umgebung kann auch einen `mobs`-Block tragen, der Mobs in der Dimension verändert, solange die Umgebung aktiv ist, etwa für ein Ereignis wie einen Blutmond. `entities` nennt die Mobs, die er verändert, nach ID oder nach Art mit `#monster`, `#creature`, `#ambient`, `#water_creature` oder `#skeleton`, und deckt, wenn es fehlt, jedes Monster ab. `except` nennt Mobs, die der Block unberührt lässt, in derselben Form, und nur ein Mob, den `entities` abdeckt, wird von ihm verändert. `fireImmune` auf `true` verhindert, dass die Mobs brennen, durch Sonnenlicht, Feuer oder Lava, solange die Umgebung aktiv ist. `mobs` kann auch eine Liste solcher Objekte sein, jedes mit eigenem `entities`; ein Mob nimmt das erste Objekt der Liste, das ihn abdeckt. `health`, `damage` und `speed` multiplizieren die maximale Gesundheit des Mobs, seinen Nahkampfschaden und seine Laufgeschwindigkeit; die aktuelle Gesundheit eines Mobs richtet sich nach seinem Maximum. `equipment` gibt jedem Mob einen Gegenstand in einem Platz, den er leer hat, mit der Chance, dass er beim Tod fällt. Welche Umgebung ein Mob bekommt, wird dort entschieden, wo er steht, wenn er spawnt oder geladen wird, und bei jedem Umschalten der Umgebung erneut für jeden geladenen Mob, mit `biomes` und Überschneidungen wie beim Himmel. Ein Mob behält die Änderung, solange die Umgebung aktiv bleibt, auch über einen Neustart hinweg. Wird die Umgebung abgeschaltet, gehen Gesundheit, Schaden und Geschwindigkeit zurück, und Ausrüstung, die die Umgebung gegeben hat, verschwindet, wenn der Mob sie noch trägt. `effects` gibt jedem Mob Trankeffekte, solange die Umgebung aktiv ist, jeder mit einer `potion`-ID und einem `amplifier` (0 ist Stufe I), ohne Partikel; ein Mob, der diesen Trank schon hat, behält seinen eigenen, und Untote erhalten keine Regeneration oder Vergiftung. Sie verschwinden, wenn die Umgebung abgeschaltet wird. `effectPool` funktioniert wie `effects`, doch jeder Mob bekommt höchstens einen Effekt, zufällig aus dem Pool gewählt, und sein `chance` entscheidet, ob der Mob überhaupt einen bekommt. Mit `vanish` auf `true` verschwinden die Mobs ohne Drops, wenn die Umgebung abgeschaltet wird oder wenn einer nach ihrem Ende geladen wird, so wie es ein Despawn täte: Ein Mob, der nie despawnt, etwa einer mit Namensschild oder einer, der einen Gegenstand aufgehoben hat, bleibt stattdessen und kehrt zur Normalität zurück. `targets` nennt Entitäts-IDs, die die Mobs jagen, solange die Umgebung aktiv ist, einschließlich `minecraft:player`; ein Wolf mit `"targets": ["minecraft:player"]` greift so Spieler mit roten Augen an. Nur ein laufender Mob mit einem eigenen Angriff, etwa ein Wolf, eine Spinne oder ein Zombie, handelt danach, und ein gezähmter nie. Wird die Umgebung abgeschaltet, gibt der Mob die Jagd auf, und ein Wolf beruhigt sich. Pfeile, Feuerbälle und Explosionen behalten ihren Schaden, und Spieler werden nie verändert.

Eine Umgebung kann außerdem einen Block `loot` tragen, der eine Beutetabelle gegen eine andere austauscht, solange sie eingeschaltet ist: Mob-Drops, Angeln, Belohnungen für Fortschritte sowie die Truhen und Loren mit Truhe, die eine Welt erzeugt. Eine Truhe wird beim ersten Öffnen gefüllt, also bestimmt die Umgebung, die in diesem Moment eingeschaltet ist, was darin liegt. Eine Tabelle, die auf `minecraft:empty` zeigt, lässt nichts fallen. Ein Block `trades` listet Handel in der Form von [Handel](04-crafting-loot-and-trade.md#handel) auf; ein Dorfbewohner, dessen Beruf darin genannt wird, bietet bis zu seiner Stufe diese Handel statt seiner eigenen an, solange die Umgebung eingeschaltet ist, und bekommt seine eigenen zurück, sobald sie ausgeschaltet wird. Jeder Dorfbewohner behält beides: getätigte Handel, ausverkaufte Angebote und Auffüllungen laufen dort weiter, wo sie waren, wenn die Umgebung zurückkehrt, auch über einen Neustart hinweg. Für jeden aufgeführten Beruf gehören Handel der Stufe 1 dazu, sonst hat ein neuer Dorfbewohner dieses Berufs nichts anzubieten. Wandernde Händler werden nie verändert. Mit `biomes` und Überschneidungen wie beim Himmel.

Eine Umgebung kann außerdem einen `rules`-Block tragen, der ändert, wie die Welt läuft, solange sie eingeschaltet ist. `dayLength` dehnt den Tag wie [`time.dayLength`](#der-block-time), `weather` hält das Wetter auf `clear`, `rain` oder `thunder`, und `weatherSpeed` lässt das Wetter der Dimension schneller oder langsamer kommen und gehen, wobei `0` es unverändert festhält; ohne `weather.cycle` beschleunigt es das Wetter der Oberwelt, das die anderen Dimensionen teilen. `difficulty` ersetzt hier den Schwierigkeitsgrad der Welt, und zwar vor `worldDifficulty`, und `localDifficulty` setzt den lokalen Schwierigkeitsgrad von `0` bis `6.75`, der bestimmt, wie oft Mobs mit Rüstung spawnen oder Gegenstände aufheben. Steht `sleep` auf `false`, kann niemand schlafen, und wer schläft, wacht auf; `wakeAt` legt die Tageszeit fest, zu der eine durchschlafene Nacht endet, wobei die Uhr nur in der Oberwelt vorgestellt wird, wie beim Überspringen in Vanilla. `sleep`, `localDifficulty` und `snow` folgen `biomes` und den Überschneidungen wie beim Himmel; die übrigen Schlüssel gelten für die ganze Dimension, daher wird bei einer Umgebung mit `biomes`, die einen davon angibt, ein Eintrag im Log geschrieben und der Schlüssel ignoriert. Wird die Umgebung ausgeschaltet, ist sofort alles wiederhergestellt; das Wetter blendet innerhalb weniger Sekunden zurück.

Innerhalb von `rules` legt `snow` fest, wo sich Schnee absetzt und wo Wasser zufriert, solange die Umgebung aktiv ist. `place` und `freeze` nehmen je einen von vier Werten. `default` behält das `weather.snow` bzw. `weather.freeze` der Dimension und den kalten Biomtest von Vanilla bei. `biome` behält den kalten Biomtest bei, ignoriert aber ein `false` im `weather`-Block der Dimension. `any` lässt jedes Biom Schnee oder Eis annehmen, egal wie warm es ist, und ignoriert ebenso dieses `false`. `never` unterbindet es. Schnee fällt nur bei Regen, und Wasser friert auch bei klarem Wetter zu, wie in Vanilla; offener Himmel, Blocklicht unter 10 und Boden, auf dem Schnee liegen kann, sind weiterhin nötig. Mit `whenDry` setzt sich Schnee auch ohne Regen ab, rund um jeden Spieler, in dem Bereich, in dem das Spiel Blöcke aktualisiert, ungefähr in der Rate, mit der Regen ihn auflegen würde. `melt: always` taut die Blöcke aus `meltBlocks` an der Spitze jeder Säule in demselben Bereich, unabhängig von Licht oder Biom. Eine Schneeschicht verliert jeweils eine Lage, und Eis wird zu Wasser oder verschwindet, wo `waterVaporizes` der Dimension `true` ist. Jeder andere Block in der Liste, etwa `minecraft:snow_block`, wird entfernt. `meltChance` gibt an, wie wahrscheinlich eine geprüfte Säule auftaut: bei `1` taut eine Säule in der Nähe eines Spielers etwa so oft wie Regen ihr eine Lage hinzufügen würde, und der Standardwert ist sechzehnmal langsamer. Mit `melt: always` bewirkt `whenDry` nichts. Nichts wird gespeichert: wird die Umgebung ausgeschaltet, hört das Tauen dort auf, wo es gerade ist, und was bereits getaut oder abgesetzt wurde, bleibt.

Eine Umgebung kann außerdem einen Block `raids` tragen, der die [Raids](08-game-modes.md#raids) der Dimension ändert, solange sie eingeschaltet ist. Mit `every` zählt jeder Spieler die Ticks, die er dort verbringt, wo die Umgebung eingeschaltet ist. Erreicht der Zähler `every`, beginnt bei ihm einer der in `start` genannten Raids, als trüge er dessen `omen`: im Dorf, in dem er steht, oder um ihn herum, wenn der Raid `anywhere` hat. Kann der Raid dort nicht beginnen, bleibt der Zähler voll und die Uhr versucht es jede Sekunde erneut. Jeder Raid, der beginnt, setzt den Zähler aller Spieler innerhalb seines `reach` auf 0 zurück, sodass `every` die kürzeste Zeit zwischen zwei Raids ist. `waves` und `points` multiplizieren die Zahl der Wellen und die Punkte jedes Raids, der unter der Umgebung beginnt, auch den des `omen` und den von `/rdplserver raid`. Beide werden gerundet, und ein Raid hat immer mindestens eine Welle; hinter dem Ende der eigenen Liste eines Raids kommt seine letzte Welle erneut. Ein Raid behält die Wellen und Punkte, mit denen er begann, auch wenn die Umgebung ausgeschaltet wird, und sie werden mit ihm gespeichert. Mit `biomes` wird die Uhr dort beurteilt, wo der Spieler steht, Wellen und Punkte im Zentrum des Raids. Wo sich mehrere Umgebungen überlappen, entscheidet die zuletzt eingeschaltete. Der Zähler pausiert überall, wo keine Umgebung `every` vorgibt, und wird mit dem Spieler gespeichert, ein Zähler je Dimension.

| Schlüssel                                              | Pflicht      | Wert                                                                                             | Standard                              | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------------------------------------------ | ------------ | ------------------------------------------------------------------------------------------------ | ------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | nein         | Objekt                                                                                           | keiner                                | Eine Umgebung. Ihr Name ist ein einzelnes Wort, alles außer `default`                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.biomes`                           | nein         | Liste von Biomnamen                                                                              | jedes Biom                            | Biom-IDs wie `minecraft:desert`, oder `#Tag` für einen Biom-Tag wie `#minecraft:is_ocean`. Die Umgebung gilt dann nur in diesen Biomen                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.layered`                          | nein         | true oder false                                                                                  | `false`                               | `true`: Eingeschaltet nimmt die Umgebung nicht den Platz der Jahreszeit oder einer anderen aktiven Umgebung der ganzen Dimension ein, sondern liegt darüber. Ein ausgelassener Schlüssel, also ein `sky`- oder `ambience`-Schlüssel, ein `growth`- oder `spawning`-Schlüssel oder ein ganzer `mobs`-, `loot`-, `trades`- oder `raids`-Block, behält den Wert der unteren Umgebung. Sie gilt für die ganze Dimension oder ihre `biomes`. Die `rules` einer solchen Umgebung folgen den Regeln einer mit `biomes` |
| `environments.<name>.fade`                             | nein         | ganze Zahl von Ticks, 0 bis 1200                                                                 | `0`                                   | Ticks, die der Himmel braucht, um beim Einschalten der Umgebung ein- und beim Ausschalten auszublenden (eine mit `layered` oder `biomes` blendet, wenn der Spieler ihren Beginn oder ihr Ende sieht). Nebeldichte, Nebelfarbe und Sonnenfarbe blenden; jeder andere Himmelsschlüssel ändert sich sofort. `0` ändert alles sofort                                                                                                                                                                                |
| `environments.<name>.sky`                              | nein         | Objekt                                                                                           | keiner                                | Schlüssel aus [dem Block `sky`](#der-block-sky), außer denen, die die Welt einmal beim Laden festlegt: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` und `ambientLight`                                                                                                                                                                                                                            |
| `environments.<name>.ambience`                         | nein         | Objekt                                                                                           | keiner                                | Schlüssel aus [dem Block `ambience`](#der-block-ambience)                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.time.windows`                     | nein         | Liste von Objekten                                                                               | keiner                                | [Zeitfenster](#der-block-time), die vor denen der Dimension hinzugefügt werden. Hier kann kein anderer `time`-Schlüssel angegeben werden                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.spawning`                         | nein         | Objekt                                                                                           | keiner                                | Die Raten- und Obergrenzen-Schlüssel aus [Spawnen](09-control-1.md#spawnen) plus `weights`                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.spawning.weights`                 | nein         | Objekt aus Entitäts-ID und Faktor                                                                | keiner                                | Skaliert das Gewicht dieses Mobs in jeder Spawn-Liste, in der es steht; `0` verhindert, dass es natürlich spawnt                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.spawning.minDistance`             | nein         | Zahl, 0 bis 128                                                                                  | Vanillas 24                           | Der nächste Abstand in Blöcken, in dem ein von der Welt gespawnter Mob zu einem Spieler erscheinen darf                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth`                           | nein         | Objekt                                                                                           | keiner                                | Geschwindigkeiten für `crops`, `saplings`, `animals` und `breeding`                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.crops`                     | nein         | Zahl von 0 bis 100                                                                               | `1`                                   | Wachstumsgeschwindigkeit der Feldfrüchte; `0` hält sie an                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.saplings`                  | nein         | Zahl von 0 bis 100                                                                               | `1`                                   | Wachstumsgeschwindigkeit der Setzlinge; `0` hält sie an                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.mushrooms`                 | nein         | Zahl, 0 bis 100                                                                                  | `1`                                   | Wie schnell sich kleine Pilze ausbreiten; `0` stoppt es                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.animals`                   | nein         | Zahl von 0 bis 100                                                                               | `1`                                   | Wie schnell Jungtiere erwachsen werden; `0` hält sie jung                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.breeding`                  | nein         | Zahl von 0 bis 100                                                                               | `1`                                   | Wie schnell die Wartezeit nach der Paarung abläuft; `0` stoppt die Paarung                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.byBlock`                   | nein         | Objekt aus Block-ID oder `#tag` und Zahl                                                         | keiner                                | Geschwindigkeit für einen Nutzpflanzen- oder Setzlingsblock oder eine Gruppe anstelle von `crops` oder `saplings`. Eine Block-ID hat Vorrang vor einem `#tag`; bei zwei passenden Tags gewinnt der zuerst geschriebene                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.tooltip`                   | nein         | `"off"`, `"here"`, `"year"`                                                                      | `"off"`                               | Zeigt die Geschwindigkeit auf Samen, Setzlingen und Pflanzengegenständen: `here` für die Umgebung, in der der Halter steht, `year` zusätzlich eine Zeile je Jahreszeit                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver`                    | nein         | Objekt                                                                                           | keiner                                | Ersetzt die Wachstumsgeschwindigkeit einer Pflanze, solange ein aufgeführter Block darüber liegt                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.waiver.blocks`             | mit `waiver` | Liste von Block-IDs oder `#tag`                                                                  | keine                                 | Die Blöcke, die zählen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.within`             | nein         | ganze Zahl von 1 bis 64                                                                          | `8`                                   | Wie viele Blöcke über der Pflanze abgesucht werden                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.scale`              | nein         | Zahl von 0 bis 100                                                                               | `1`                                   | Die Geschwindigkeit, die stattdessen gilt, solange die Ausnahme greift                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.kinds`              | nein         | Liste aus `crops`, `saplings`                                                                    | beide                                 | Welche Arten die Ausnahme abdeckt                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.waiver.clear`              | nein         | `true` oder `false`                                                                              | `false`                               | `true`: Jeder Block zwischen Pflanze und aufgeführtem Block muss weniger als voll undurchsichtig sein. `false`: Der Block zählt, egal was dazwischen liegt                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water`                     | nein         | Objekt                                                                                           | keiner                                | Pflanzen, die es erfasst, brauchen eine aufgeführte Flüssigkeit in der Nähe, um mit voller Geschwindigkeit zu wachsen                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.within`              | nein         | ganze Zahl, 1 bis 16                                                                             | `4`                                   | Waagerechte Reichweite in Blöcken; 4 ist die Reichweite von Vanilla-Ackerboden                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.fluids`              | nein         | Liste aus Flüssigkeits-IDs oder `#Tag`                                                           | `["minecraft:water"]`                 | Die Flüssigkeiten, die zählen; eine fließende Flüssigkeit zählt als ihre Quelle. Leer oder unbrauchbar fällt auf Wasser zurück                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.kinds`               | nein         | Liste aus `crops`, `saplings`                                                                    | beide                                 | Welche Arten der Wasserbedarf betrifft                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.blocks`              | nein         | Liste aus Block-IDs oder `#Tag`                                                                  | Nutzpflanzen und Setzlinge            | Ist sie angegeben, brauchen nur diese Blöcke Wasser, anstelle der üblichen Auswahl                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.except`              | nein         | Liste aus Block-IDs oder `#Tag`                                                                  | keiner                                | Blöcke, die nie Wasser brauchen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.scale`               | nein         | Zahl, 0 bis 1                                                                                    | `0`                                   | Multiplikator des Wachstums, solange Wasser fehlt; `0` stoppt es                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.flowing`             | nein         | `true` oder `false`                                                                              | `true`                                | `true`: Fließendes Wasser zählt auch. `false`: Nur Quellblöcke zählen                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.height`              | nein         | ganze Zahl, 0 bis 4                                                                              | `1`                                   | Lagen über und unter der Pflanze, die durchsucht werden                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.shape`               | nein         | `"box"`, `"diamond"`                                                                             | `"box"`                               | Ein Quadrat um die Pflanze oder eine Raute, bei der die beiden waagerechten Abstände zusammen `within` ergeben                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.farmland`            | nein         | `true` oder `false`                                                                              | `false`                               | `true`: Feuchter Ackerboden unter der Pflanze zählt als Wasser, wenn Wasser eine aufgeführte Flüssigkeit ist. `false`: Ackerboden zählt nicht                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.rain`                | nein         | `true` oder `false`                                                                              | `false`                               | `true`: Regen, der auf die Pflanze fällt, zählt als Wasser. `false`: Regen zählt nicht                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.bonemeal`            | nein         | `true` oder `false`                                                                              | `false`                               | `true`: Knochenmehl wird auf einer erfassten Pflanze ohne Wasser abgelehnt, und das Knochenmehl wird nicht verbraucht. `false`: Knochenmehl wirkt auch ohne Wasser darauf und wird wie üblich verbraucht                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water.waiver`              | nein         | `true` oder `false`                                                                              | `false`                               | `true`: Hebt die Wasserpflicht auch dort auf, wo das `waiver` der Umgebung gilt. `false`: Die Wasserpflicht bleibt                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.breaks`              | nein         | `true` oder `false`                                                                              | `false`                               | `true`: Eine erfasste Pflanze ohne Wasser fällt beim nächsten Wachstumsversuch ab und lässt ihre Beute fallen. `false`: Eine erfasste Pflanze ohne Wasser wächst einfach nicht                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak`                     | nein         | Objekt                                                                                           | keiner                                | Schleichen lässt Pflanzen in der Nähe wachsen; alle Schlüssel unten sind optional                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.chance`              | nein         | Zahl über 0, bis 1                                                                               | `0.25`                                | Chance, dass eine Pflanze pro Schleichen wächst                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.radius`              | nein         | ganze Zahl von 1 bis 16                                                                          | `3`                                   | Blöcke nach jeder Seite vom Spieler                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.height`              | nein         | ganze Zahl von 0 bis 2                                                                           | `1`                                   | Blöcke über und unter den Füßen des Spielers                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.blocks`              | nein         | Liste von Block-IDs oder `#Name`                                                                 | Feldfrüchte und Setzlinge             | Die Pflanzen, die wachsen (`#Name` ist ein Block-Tag)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.except`              | nein         | Liste von Block-IDs oder `#Name`                                                                 | keiner                                | Blöcke, die nie wachsen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.mode`                | nein         | `"bonemeal"`, `"tick"`, `"auto"`                                                                 | `"bonemeal"`                          | Knochenmehlwachstum, Zufallsticks oder Knochenmehl, wo es wirkt, sonst Zufallsticks                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.ticks`               | nein         | ganze Zahl von 1 bis 16                                                                          | `1`                                   | Zufallsticks pro Pflanze im Modus `tick` und `auto`                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.hunger`              | nein         | Zahl von 0 bis 20                                                                                | `0`                                   | Nahrungspunkte, die ein Schleichen kostet, das etwas wachsen lässt; darunter wird das Schleichen ignoriert                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.cooldown`            | nein         | ganze Zahl von 4 bis 600                                                                         | `10`                                  | Ticks zwischen zwei zählenden Schleichvorgängen                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.most`                | nein         | ganze Zahl von 1 bis 256                                                                         | `64`                                  | Höchstens so viele Pflanzen pro Schleichen                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.particles`           | nein         | `true` oder `false`                                                                              | `true`                                | `true`: Knochenmehl-Funkeln auf gewachsenen Pflanzen. `false`: Kein Funkeln                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.sound`               | nein         | `true` oder `false`                                                                              | `false`                               | `true`: Knochenmehl-Klang auf gewachsenen Pflanzen. `false`: Kein Klang                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.gameModes`           | nein         | Liste aus `survival`, `creative`, `adventure`                                                    | alle drei                             | Spielmodi, deren Schleichen zählt                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.items`               | nein         | Liste von Gegenstands-IDs oder `#Name`                                                           | keiner                                | Das Schleichen zählt nur, solange einer davon in einer Hand gehalten wird (`#Name` ist ein Block-Tag)                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.equipment`           | nein         | Objekt aus `head`, `chest`, `legs`, `feet`, `mainhand`, `offhand` zu Gegenstands-ID oder `#Name` | keiner                                | Jeder aufgeführte Slot muss einen Treffer enthalten                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.enchantment`         | nein         | Verzauberungs-ID                                                                                 | keiner                                | Jeder passende Gegenstand muss sie tragen                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.damage`              | nein         | ganze Zahl von 0 bis 64                                                                          | `0`                                   | Haltbarkeit, die von jedem passenden Gegenstand pro gewachsener Pflanze abgezogen wird                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.grass`               | nein         | `true` oder `false`                                                                              | `false`                               | `true`: Mit einem Grasblock in der Nebenhand wird Erde in Reichweite zu Gras. `false`: Erde bleibt unverändert                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.toggle`              | nein         | `true` oder `false`                                                                              | `false`                               | `true`: Spieler können den Effekt mit `/rdplserver sneak` für sich selbst ein- und ausschalten. `false`: Spieler können ihn nicht umschalten                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs`                             | nein         | Objekt                                                                                           | keiner                                | Verändert Mobs, solange die Umgebung eingeschaltet ist                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.entities`                    | nein         | Liste von Entitäts-IDs oder Arten                                                                | `["#monster"]`                        | IDs wie `minecraft:zombie` oder Arten `#monster`, `#creature`, `#ambient`, `#water_creature` oder `#skeleton`                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.except`                      | nein         | Liste von Entitäts-IDs oder Arten                                                                | keiner                                | Mobs, die der Block nicht verändert, auch wenn `entities` sie abdeckt                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.fireImmune`                  | nein         | true oder false                                                                                  | `false`                               | `true`: Die Mobs fangen kein Feuer, solange die Umgebung aktiv ist                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.health`                      | nein         | Zahl größer als 0                                                                                | `1`                                   | Multipliziert die maximale Gesundheit                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.damage`                      | nein         | Zahl ab 0                                                                                        | `1`                                   | Multipliziert den Nahkampfschaden                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.speed`                       | nein         | Zahl ab 0                                                                                        | `1`                                   | Multipliziert die Laufgeschwindigkeit; `0` hält den Mob an Ort und Stelle                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.equipment`                   | nein         | Objekt aus Slot und Gegenstand                                                                   | keiner                                | Slots `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; nur ein leerer Slot wird gefüllt                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.equipment.<slot>.item`       | ja           | Gegenstands-ID                                                                                   | keiner                                | Der vergebene Gegenstand                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | nein         | Zahl von 0 bis 1                                                                                 | `0.085`                               | Chance, dass der Gegenstand beim Tod des Mobs fallen gelassen wird                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.effects`                     | nein         | Liste von Objekten                                                                               | keiner                                | Trankeffekte, die die Mobs tragen, solange die Umgebung aktiv ist                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.vanish`                      | nein         | true oder false                                                                                  | `false`                               | `true`: Die Mobs verschwinden, wenn die Umgebung endet, es sei denn, sie despawnen nie                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.targets`                     | nein         | Liste von Entitäts-IDs                                                                           | keiner                                | Mobs oder `minecraft:player`, die die Mobs jagen, solange die Umgebung aktiv ist                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.effectPool`                  | nein         | Objekt                                                                                           | keiner                                | Gibt jedem Mob höchstens einen zufällig aus `effects` gewählten Effekt, einmalig, wenn die Umgebung ihn zum ersten Mal erreicht; wie `effects` hält er so lange wie die Umgebung, und ein Mob, der den Trankeffekt schon hat, behält seinen eigenen                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.effectPool.chance`           | nein         | Zahl 0 bis 1                                                                                     | `1`                                   | Die Chance, dass ein Mob überhaupt einen Effekt aus dem Vorrat bekommt. Bei `0.45` gehen 55 Prozent der Mobs leer aus                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.effectPool.effects`          | ja           | Liste von Objekten                                                                               | keiner                                | Der Vorrat. Jeder Eintrag nimmt `potion` (Pflicht), `amplifier` (0 bis 255, Standard `0`) und `weight` (ganze Zahl ab 1, Standard `1`); ein Eintrag wird im Verhältnis zu seinem Gewicht gewählt                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.loot`                             | nein         | Objekt aus Tabellen-IDs                                                                          | keiner                                | Tauscht jede genannte Tabelle gegen die angegebene aus, solange die Umgebung aktiv ist                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.trades`                           | nein         | Liste von Handelsangeboten                                                                       | keiner                                | Einträge wie in [Handel](04-crafting-loot-and-trade.md#handel); Dorfbewohner eines aufgeführten Berufs bieten bis zu ihrer Stufe nur diese an                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.trades[].profession`              | ja           | Berufs-ID                                                                                        | keiner                                | Mit `career`, `level`, `buy`, `buySecondary`, `sell` und `maxUses` wie in [Handel](04-crafting-loot-and-trade.md#handel)                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules`                            | nein         | Objekt                                                                                           | keiner                                | Weltregeln, solange die Umgebung aktiv ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.dayLength`                  | nein         | ganze Zahl über 0                                                                                | eigene                                | Länge eines Tages, nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.weather`                    | nein         | `clear`, `rain`, `thunder`                                                                       | keiner                                | Hält das Wetter fest, nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.weatherSpeed`               | nein         | Zahl von 0 bis 100                                                                               | `1`                                   | Wie schnell sich das Wetter ändert, nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.thunderSpeed`               | nein         | Zahl, 0 bis 100                                                                                  | `1`                                   | Wie schnell die Ruhe zwischen Gewittern abläuft; `0` lässt keines beginnen; gilt nur für die ganze Dimension, also pro Jahreszeit in einer Jahreszeit-Umgebung ohne `biomes`                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.difficulty`                 | nein         | `peaceful`…`hard`                                                                                | keiner                                | Schwierigkeitsgrad, nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.localDifficulty`            | nein         | Zahl von 0 bis 6.75                                                                              | wie Vanilla                           | Lokaler Schwierigkeitsgrad                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.sleep`                      | nein         | boolean                                                                                          | `true`                                | `true`: Spieler können schlafen. `false`: Niemand kann schlafen                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.wakeAt`                     | nein         | ganze Zahl von 0 bis 23999                                                                       | `0`                                   | Tageszeit, zu der der Schlaf endet, nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.gameRules`                  | nein         | Objekt von Spielregel zu Wert                                                                    | keiner                                | Spielregeln, solange die Umgebung aktiv ist, nur für die ganze Dimension; eine gespeicherte `/gamerule`-Änderung eines Operators hat Vorrang                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.daylight`                   | nein         | Zahl, 0 bis 1                                                                                    | `1`                                   | Skaliert die Helligkeit der Sonne, so wie der Server sie bewertet; `0` lässt den Tag für Mobs, Betten und Sensoren als Nacht gelten; gilt nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.rain`                       | nein         | `default`, `never`, `always`                                                                     | `default`                             | Wo es regnet, solange die Umgebung aktiv ist; folgt `biomes`. `never`: hier fällt kein Regen. `always`: regnet es in der Welt, regnet es auch hier, in jedem Biom und nie als Schnee. Das Wetter selbst bleibt unverändert                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.snow`                       | nein         | Objekt                                                                                           | keiner                                | Schnee und Eis, solange die Umgebung aktiv ist; folgt `biomes`                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.place`                 | nein         | `default`, `biome`, `any`, `never`                                                               | `default`                             | Wo Schnee sich absetzt: wie die Dimension es angibt, nur nach dem kalten Biomtest, in jedem Biom oder nirgends                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.freeze`                | nein         | `default`, `biome`, `any`, `never`                                                               | `default`                             | Dasselbe für zufrierendes Wasser                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.whenDry`               | nein         | boolean                                                                                          | `false`                               | `true`: Schnee setzt sich auch ohne Regen ab, rund um Spieler. `false`: Schnee setzt sich nur bei Regen ab                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.snow.melt`                  | nein         | `never`, `always`, `warm`                                                                        | `never`                               | `always` taut die `meltBlocks` rund um Spieler, unabhängig von Licht oder Biom. `warm` taut sie nur dort, wo die Temperatur samt Höhe und `chill` mindestens 0.15 beträgt, sodass hohe Gipfel ihren Schnee behalten                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.snow.meltChance`            | nein         | Zahl über 0, bis 1                                                                               | `0.0625`                              | Wie wahrscheinlich eine geprüfte Säule auftaut                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.meltArea`              | nein         | `players`, `loaded`                                                                              | `players`                             | `players` taut um Spieler herum; `loaded` taut in jedem geladenen Chunk                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.rules.snow.meltBlocks`            | nein         | Liste von Block-IDs                                                                              | `["minecraft:snow", "minecraft:ice"]` | Was taut: eine Schneeschicht verliert eine Lage, Eis wird zu Wasser (mit `waterVaporizes` zu nichts), jeder andere Block wird entfernt                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.raids`                            | nein         | Objekt                                                                                           | keiner                                | Ändert Raids: `every`, `start`, `waves` und `points`                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.raids.every`                      | nein         | ganze Zahl über 0                                                                                | keiner                                | Ticks, die ein Spieler hier verbringt, bevor bei ihm ein Raid beginnt. Braucht `start`                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.raids.start`                      | mit `every`  | Raid-ID oder Liste davon                                                                         | keiner                                | Der Raid, den die Uhr startet, oder die Raids, aus denen sie zufällig wählt                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.raids.waves`                      | nein         | Zahl über 0, bis 100                                                                             | `1`                                   | Multipliziert, wie viele Wellen ein Raid schickt                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.raids.points`                     | nein         | Zahl von 0 bis 100                                                                               | `1`                                   | Multipliziert die Punkte, die ein gewonnener Raid auszahlt                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

Jeder andere Schlüssel in einer Umgebung und jeder der oben genannten `sky`-Schlüssel wird mit einem Fehler im Log übergangen. Eine Welt, die mit einer Umgebung gespeichert wurde, die das Pack nicht mehr nennt, kehrt zum eigenen Aussehen der Dimension zurück.

### Jahreszeiten

*dimensionen*

Eine Jahreszeit ist eine Umgebung, und `seasons` schaltet die Umgebungen der Dimension in einem Jahreszyklus ein und aus.

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", ["autumn", "autumnlocal"], "winter"]
  },
  "environments": {
    "spring": { "growth": { "crops": 1.5 } },
    "summer": { "rules": { "weather": "clear" } },
    "autumn": { "sky": { "grassTint": "#E0A040", "foliageTint": "#FF8020" } },
    "autumnlocal": { "biomes": ["minecraft:plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

Jeder Eintrag von `order` nennt eine Umgebung oder eine Liste von Namen, die zusammen geschaltet werden. Die Einträge kommen der Reihe nach dran, jeder für `days` Tage, danach beginnt der Zyklus von vorn. Eine Liste darf nur eine Umgebung enthalten, die die ganze Dimension abdeckt; die anderen brauchen `biomes`, wie `autumnlocal` oben. Der Block `environments` muss in derselben Dimensionsdatei stehen.

Ein Tag sind 24000 Ticks der Uhr der Oberwelt, derselbe Tag, den der `day`-Auslöser der Karten zählt, in welcher Dimension die Jahreszeiten auch stehen. Tag 0 beginnt die erste Jahreszeit. Der Server prüft einmal pro Sekunde, geladene Dimension oder nicht: Wechselt die Jahreszeit, schaltet er die Umgebungen der letzten aus und die der nächsten ein und schreibt `Dimension X enters the season 'name' on day N` ins Log, mit dem ersten Namen des Eintrags. Er berührt nur die Namen, die in `order` stehen.

Ein Befehl oder ein Bett, das die Uhr verstellt, verstellt auch die Jahreszeit, und eine Welt wird in der Jahreszeit geladen, zu der ihr Tag gehört. Eine von Hand geschaltete Umgebung bleibt bis zum nächsten Jahreszeitenwechsel. Eine Biom-Umgebung wird auf die eigenen Einstellungen der Dimension gelegt, nicht auf die Jahreszeit, und muss deshalb jede Färbung wiederholen, die sie behalten soll. `rules.weatherSpeed` wirkt nur in der Oberwelt oder in einer Dimension mit `weather.cycle`.

Ein Track gibt einer Gruppe von Biomen einen eigenen Zyklus anstelle von `order`:

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["minecraft:desert", "minecraft:jungle", "minecraft:badlands", "minecraft:savanna"], "days": 4, "order": ["dry", "wet"] }
    ]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0 } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

`exclude` listet Biome nach Name oder `#tag` wie `biomes`, in denen Jahreszeiten-Umgebungen nicht für das Pflanzenwachstum und für die Färbung von Gras, Laub und Birke gelten: kein Wachstumstempo durch eine Jahreszeit, ob ihre eigene, die eines Tracks oder die einer Biom-Umgebung, und die einfache Biomfarbe. Die eigene Färbung der Dimension und eine Umgebung, die du von Hand umschaltest, gelten weiterhin, und der Himmel folgt der Jahreszeit wie bisher. Dasselbe gilt für die Blöcke `rules`, `spawning` und `raids` einer Jahreszeit, es sei denn, `excludeRules` ist `true`: Dann nehmen die ausgeschlossenen Biome auch davon nichts aus einer Jahreszeit. `exclude` hat Vorrang vor einem Track, der dasselbe Biom nennt.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#minecraft:is_ocean"], "excludeRules": true }
}
```

| Schlüssel              | Pflicht       | Wert                                           | Standard    | Was er macht                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------- | ------------- | ---------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`              | nein          | Objekt                                         | keiner      | Schaltet die Umgebungen der Dimension in einem Jahreszyklus ein und aus                                                                                                                                                                                                                                                                                                       |
| `seasons.days`         | mit `seasons` | ganze Zahl über 0                              | keiner      | Tage, die jede Jahreszeit dauert                                                                                                                                                                                                                                                                                                                                              |
| `seasons.start`        | nein          | ganze Zahl                                     | 0           | Tage, um die der Zyklus nach vorn verschoben wird; negativ verschiebt ihn zurück                                                                                                                                                                                                                                                                                              |
| `seasons.clock`        | nein          | `worldTime`, `totalTime`, `ownDay`             | `worldTime` | Worauf die Jahreszeiten die Tage zählen: die Zeit der Oberwelt, die Ticks, die die Welt gelaufen ist, oder ein eigener gespeicherter Tageszähler                                                                                                                                                                                                                              |
| `seasons.tracks`       | nein          | Liste von Track-Objekten                       | keine       | Biome, die einem eigenen Zyklus folgen. Jeder Track hat `biomes` (Pflicht, eine Liste von Biom-IDs), `days` (über 0, Standard `seasons.days`) und `order` (Pflicht, wie bei `seasons.order`). Eine Umgebung, die ein Track nennt, darf nicht auch in `seasons.order` oder in einem anderen Track stehen; ein Track, der dagegen verstößt, wird protokolliert und übersprungen |
| `seasons.order`        | mit `seasons` | Liste von Umgebungsnamen oder von Namenslisten | keiner      | Die Jahreszeiten der Reihe nach. Ein Listeneintrag schaltet seine Umgebungen zusammen                                                                                                                                                                                                                                                                                         |
| `seasons.exclude`      | nein          | Liste von Biomnamen                            | keine       | Biome, in denen Jahreszeiten weder das Wachstumstempo noch die Färbung von Gras, Laub und Birke verändern                                                                                                                                                                                                                                                                     |
| `seasons.excludeRules` | nein          | boolean                                        | `false`     | `true`: Die Blöcke `rules`, `spawning` und `raids` einer Jahreszeit werden auch in den ausgeschlossenen Biomen weggelassen. `false`: Sie gelten                                                                                                                                                                                                                               |

### Jahreszeitenuhr

*items*

Ein Item mit `seasonClock` ist eine Jahreszeitenuhr. Sein Modell liest die Jahreszeit über zwei Prädikate, und ein Rechtsklick sagt dem Halter, welche Jahreszeit ist und der wievielte Tag darin.

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "minecraft:overworld", "message": true },
  "variants": {
    "season_clock": {
      "maxSize": 1
    }
  }
}
```

Dazu sein Modell, `assets/mypack/models/item/season_clock.json`, mit je einem Bild für vier Jahreszeiten:

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:item/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| Schlüssel               | Pflicht | Wert               | Standard        | Was er macht                                                                                                   |
| ----------------------- | ------- | ------------------ | --------------- | -------------------------------------------------------------------------------------------------------------- |
| `seasonClock`           | nein    | `true` oder Objekt | keiner          | Macht das Item zur Jahreszeitenuhr. `true` liest die Dimension, in der der Halter steht                        |
| `seasonClock.dimension` | nein    | Dimensions-ID      | die des Halters | Deren Jahreszeiten die Uhr zeigt                                                                               |
| `seasonClock.message`   | nein    | Wahrheitswert      | `true`          | `true`: Ein Rechtsklick sagt dem Halter die Jahreszeit und den Tag darin. `false`: Ein Rechtsklick sagt nichts |

| Prädikat      | Wert                    | Was es macht                                                                                                                                                               |
| ------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:year`   | Dezimalzahl von 0 bis 1 | Wie weit das Jahr ist: Nummer der Jahreszeit plus Anteil der vergangenen Tage, geteilt durch die Zahl der Jahreszeiten. 0, wo die Dimension keine Jahreszeiten hat         |
| `rdpl:season` | ganze Zahl ab 0         | Nummer der Jahreszeit, 0 für den ersten Eintrag von `order`. So lassen sich Bilder nach Jahreszeit statt nach Bruchteil wählen. 0, wo die Dimension keine Jahreszeiten hat |

Eine Überschreibung gilt, sobald das Prädikat ihren Wert erreicht, und die letzte zutreffende gewinnt. Sie stehen also von niedrig nach hoch, wie beim Ortungskompass mit `angle`. Wo die Dimension keine Jahreszeiten hat, sagt die Nachricht das.

### Jahreszeitensensor

*blöcke*

Ein Block vom Typ `seasonSensor` gibt Redstone-Signal nach der Jahreszeit einer Dimension ab, und ein Komparator liest dieselbe Zahl. Er schaut alle 100 Ticks auf die Uhr.

`<namespace>/blocks/*.json`

```json
{
  "type": "seasonSensor",
  "material": "rock",
  "creativeTab": "redstone",
  "seasonSensor": {
    "dimension": "minecraft:overworld",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "hardness": 1.0, "resistance": 5 } }
}
```

Dazu sein Blockstate, `assets/mypack/blockstates/season_sensor.json`, mit je einem Eintrag für die Stärken 0 bis 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:block/season_sensor_0" },
    "power=1": { "model": "mypack:block/season_sensor_1" },
    "power=15": { "model": "mypack:block/season_sensor_15" }
  }
}
```

| Schlüssel                | Pflicht        | Wert                                       | Standard                                   | Was er macht                                                                                                                                       |
| ------------------------ | -------------- | ------------------------------------------ | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | mit diesem Typ | Objekt                                     | keiner                                     | Ein Block, der Redstone-Signal nach der Jahreszeit abgibt                                                                                          |
| `seasonSensor.dimension` | nein           | Dimensions-ID                              | der Block selbst                           | Deren Jahreszeiten er liest                                                                                                                        |
| `seasonSensor.output`    | nein           | Objekt, Jahreszeitname auf Stärke 1 bis 15 | gleichmäßig über die Jahreszeiten verteilt | Die Stärke je Jahreszeit. Eine ausgelassene Jahreszeit bekommt `(Index + 1) * 15 / Anzahl`, abgerundet, bei vier Jahreszeiten also 3, 7, 11 und 15 |
| `seasonSensor.others`    | nein           | int, 0 bis 15                              | die gleichmäßige Verteilung                | Die Stärke für jede Jahreszeit, die `output` auslässt. `0` gibt ihnen keine                                                                        |

Die Stärke ist der Blockzustand `power`, der Blockstate braucht also eine Variante für jeden seiner 16 Werte. Eine Dimension ohne Jahreszeiten lässt ihn bei 0. Eine Jahreszeit in `output` heißt wie die erste Umgebung ihres Eintrags in `order`.

### Ad Astra-Planeten

*dimensionen*

`<namespace>/dimensions/*.json`

Ein `adastra`-Block in einer Dimensionsdatei macht diese Dimension zu einem Planeten oder Mond auf Ad Astras Planetenbildschirm, sodass eine Rakete dorthin fliegen kann. Dafür muss Ad Astra installiert sein, ohne Ad Astra tut es nichts: der Block wird übersprungen, und das Log sagt es. Nur eine Dimension, die das Pack selbst erzeugt, nimmt den Block an, keine bestehende wie `minecraft:overworld`. Alles außerhalb des Blocks, Himmel, Physik, Zeit und Wetter, bleibt Sache der Dimension und funktioniert mit oder ohne Ad Astra gleich. `RDPLExampleAdAstra.zip` (Namespace `rdplplanets`) enthält ein lauffähiges Pack.

```json
{
  "physics": { "gravity": 0.4 },
  "adastra": {
    "kind": "planet",
    "parent": "mypack:ember",
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "launchFrom": ["minecraft:overworld"],
    "atmosphere": {
      "breathable": false,
      "temperature": 0.6,
      "corrosive": true
    },
    "solarEnergy": 1.6,
    "exitHeight": 800,
    "landingHeight": 900,
    "fuelMultiplier": 0.9,
    "name": "cinder",
    "distance": 0.75,
    "orbitTime": 2.5
  }
}
```

| Schlüssel        | Pflicht        | Wert                        | Standard                 | Was er macht                                                                                                                                                                                                                                                                                |
| ---------------- | -------------- | --------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`           | nein           | `planet`, `moon`, `station` | `planet`                 | Was die Dimension ist. Eine [Raumstation](#ad-astra-raumstationen) hat einen eigenen Abschnitt. `asteroids` wird übersprungen, da Ad Astra keine Asteroiden-Dimension hat                                                                                                                   |
| `parent`         | bei einem Mond | Name                        | `sol` bei einem Planeten | Das Sternsystem eines Planeten: `sol` für das Sonnensystem von Ad Astra, oder ein [Sternsystem des Packs](#ad-astra-sternsysteme) per ID (`mypack:ember`) oder per Pfad im Namespace der Dimension. Beim Mond der Planet, per ID oder Pfad                                                  |
| `tier`           | nein           | int                         | `1`                      | Die Raketenstufe, die der Planet braucht                                                                                                                                                                                                                                                    |
| `minTier`        | nein           | int                         | `tier`                   | Die niedrigste Raketenstufe, die landen darf. Sind beide gesetzt, entscheidet dieser Wert                                                                                                                                                                                                   |
| `reachable`      | nein           | boolean                     | `true`                   | `true`: Ein Planet wird geschrieben, steht also auf dem Planetenbildschirm, und eine Rakete kann dorthin fliegen. `false`: Es wird kein Planet geschrieben, er steht also nicht auf dem Planetenbildschirm, und keine Rakete fliegt dorthin. Er bekommt trotzdem seinen Platz auf der Karte |
| `launchFrom`     | nein           | Liste von Dimensions-IDs    | keine                    | Weitere Dimensionen, von denen eine Rakete zu diesem Planeten starten darf. Ein Eintrag, der keine ID ist, wird mit einem Fehler im Log übersprungen                                                                                                                                        |
| `solarEnergy`    | nein           | float, 0 oder mehr          | `1.0`                    | Leistung der Solarpanels. `1.0` ist die der Oberwelt                                                                                                                                                                                                                                        |
| `exitHeight`     | nein           | int, über 0                 | siehe unten              | Die Höhe, auf der eine Rakete, die diese Dimension verlässt, sie verlässt                                                                                                                                                                                                                   |
| `landingHeight`  | nein           | int, über 0                 | siehe unten              | Die Höhe, auf der ein Spieler ankommt                                                                                                                                                                                                                                                       |
| `fuelMultiplier` | nein           | float, 0 oder mehr          | `1.0`                    | Treibstoff, den eine Rakete verbraucht, wenn sie von hier startet                                                                                                                                                                                                                           |

Der Block nimmt außerdem die [Kartenschlüssel](#schlüssel-der-sternkarte-ad-astra) an, die den Körper auf der Karte seines Sternsystems platzieren.

| Schlüssel von `atmosphere` | Pflicht | Wert            | Standard | Was er macht                                                                                                                                                                                                                                                            |
| -------------------------- | ------- | --------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathable`               | nein    | boolean         | `false`  | `true`: Spieler atmen ohne Anzug. `false`: Sie brauchen einen Anzug                                                                                                                                                                                                     |
| `temperature`              | nein    | float, -1 bis 1 | `0`      | `0` sind 22 Grad Celsius, `1` sind 71 und `-1` sind -51, dazwischen gleichmäßig auf jeder Seite verteilt. Darüber hinaus wird es am Ende gehalten                                                                                                                       |
| `corrosive`                | nein    | boolean         | `false`  | `true`: Saurer Regen fällt. Die Biome der Dimension treten dem Tag `ad_astra:has_acid_rain` von Ad Astra bei, daher muss `biomes.source` `single` oder `list` sein; bei einer anderen Quelle tritt nichts bei, und das Log sagt es. `false`: Es fällt kein saurer Regen |

Die Schwerkraft ist die eigene `physics.gravity` der Dimension mal 9.807, und Ad Astra wendet sie an. Jeder Planet und Mond bekommt außerdem eine leere Orbit-Dimension, `<namespace>:<path>_orbit`, die eine Rakete erreicht, indem sie nach oben fliegt: kein Sauerstoff, keine Schwerkraft, -270 Grad und eine Solarleistung von 32. Ein Körper, der sich nicht schreiben lässt, weil seine Dimension nicht eine ist, die das Pack erzeugt, oder weil sein Orbit sich nicht anlegen lässt, bekommt keinen Planeten, und das Log sagt, warum.

**Höhen.** Ad Astra nutzt eine feste Höhe, 600 (seine Einstellung `atmosphereLeave`), zum Verlassen eines Planeten, zur Landung, zur Ankunft aus dem Orbit und zum Fallen aus dem Orbit. Ein `exitHeight` oder `landingHeight`, das fehlt, ist das Größere von 600 und der Bauobergrenze der Dimension plus 280, damit die Rakete einer hohen Dimension über ihrer Bauobergrenze bleibt. Ein Wert von 0 oder weniger wird ins Log geschrieben, und der Standard wird genommen. Das Ausblenden ist nur optisch: bei einem `exitHeight` über 600 werden die Rakete und ihr Mitfahrer zwischen 600 und der Austrittshöhe nicht gezeichnet, und bei einem darunter blenden sie nie aus.

**Namen.** Ad Astra zeigt einen Planeten unter dem Sprachschlüssel `planet.<namespace>.<path>`, seinen Orbit unter `planet.<namespace>.<path>_orbit`. Ein Sternsystem nimmt `solar_system.<namespace>.<path>`. Lege sie in die Sprachdatei des Packs.

### Ad Astra-Sternsysteme

*dimensionen*

`<namespace>/celestial/*.json`

Eine Datei hier ist ein Sternsystem oder ein Planet, Mond oder Asteroidengürtel, der auf der Karte eines Sternsystems des Packs steht und keinen Landeplatz hat. Dafür muss Ad Astra installiert sein, ohne Ad Astra tut es nichts: die Dateien werden ignoriert. Ein Körper, auf dem man landen kann, ist eine Dimension mit einem [`adastra`-Block](#ad-astra-planeten), der sich mit denselben Kartenschlüsseln selbst platziert. Die Zusätze zur Karte werden nur bei Sternsystemen des Packs gezeichnet. Rund um `sol` zeichnet Ad Astra sein eigenes Sonnensystem aus seinen Planetendaten, daher wird ein Körper, der nur auf der Karte steht, dort nicht gezeichnet.

```json
{
  "kind": "system",
  "name": "ember",
  "requires": ["mypack"],
  "star": {
    "icon": "ad_astra:textures/environment/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "mypack:ember",
  "icon": "ad_astra:textures/environment/mars.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "ash"
}
```

```json
{
  "kind": "planet",
  "name": "slag",
  "parent": "mypack:ember",
  "distance": 2.0,
  "beltWidth": 0.15,
  "ringColor": "8A8A8A"
}
```

| Schlüssel  | Pflicht | Wert                                   | Standard | Was er macht                                                                                                                                       |
| ---------- | ------- | -------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`     | ja      | `system`, `planet`, `moon`             |          | Was die Datei erzeugt. `subsystem` und `override` werden mit einer Notiz im Log übersprungen, jeder andere Wert lässt den Körper von der Karte weg |
| `star`     | nein    | Objekt                                 |          | Der Stern eines Systems, in dessen Mitte gezeichnet. Er nimmt `icon`, Standard das Sonnenbild von Ad Astra, und `relativeSize`, Standard `1.0`     |
| `requires` | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine    | Die Datei wird übersprungen, solange nicht alle vorhanden sind                                                                                     |

Ein `system` nimmt außerdem `name` und `ringColor`. Ein Planet oder Mond nimmt die Kartenschlüssel unten. Ein Körper, dessen Sternsystem keine `celestial/`-Datei definiert, steht nicht auf der Karte, und das Log sagt es. Schlüssel für 1.12.2, die diese Version nicht liest (`galaxy`, `galaxyImage`, `mapPosition`, `subsystem`, `scaledDistance`, `galaxyspace`, `extraplanets`), werden mit einer Notiz im Log übersprungen.

### Schlüssel der Sternkarte (Ad Astra)

*dimensionen*

Jeder Körper, ob Datei in `celestial/` oder `adastra`-Block einer Dimension, platziert sich mit diesen Schlüsseln auf der Karte.

| Schlüssel      | Pflicht        | Wert           | Standard                                                 | Was er macht                                                                                                                                                                                                                              |
| -------------- | -------------- | -------------- | -------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | nein           | Text           | der Name der Datei oder Dimension                        | Wonach ein `parent` den Körper nennen kann, neben seiner ID und seinem Pfad. Ein leerer Name lässt den Körper von der Karte weg                                                                                                           |
| `parent`       | bei einem Mond | Name           | `sol` bei einem Planeten                                 | Das Sternsystem, um das ein Planet kreist, oder der Planet, um den ein Mond kreist, per ID, Pfad oder `name`. Ein Mond ohne Elternkörper fehlt auf der Karte                                                                              |
| `icon`         | nein           | Texturpfad     | das Mars-Bild von Ad Astra, bei einem Mond das Mond-Bild | Das Bild auf der Karte                                                                                                                                                                                                                    |
| `relativeSize` | nein           | float          | `1.0`, bei einem Mond `0.2667`                           | Seine Größe auf der Karte                                                                                                                                                                                                                 |
| `distance`     | nein           | float          | `1.0`, bei einem Mond `13`                               | Wie weit er vom Zentrum kreist                                                                                                                                                                                                            |
| `orbitTime`    | nein           | float          | `1.0`, bei einem Mond `100`                              | Wie lange ein Umlauf auf der Karte dauert. `0` oder weniger hält ihn still                                                                                                                                                                |
| `phaseShift`   | nein           | float, Radiant | `0`                                                      | Wo auf seiner Bahn er beginnt                                                                                                                                                                                                             |
| `ring`         | nein           | Texturpfad     | keiner                                                   | Ein Bild eines Rings allein, schräg gesehen und breiter als hoch, das auf der Karte um den Körper gezeichnet wird, hinter und vor ihm                                                                                                     |
| `ringSize`     | nein           | float, ab 0.1  | `2.5`                                                    | Die Breite des Rings als Vielfaches der Breite des Körpers auf der Karte                                                                                                                                                                  |
| `ringFront`    | nein           | Text           | `bottom`                                                 | Welche Hälfte des Bildes `ring` vor dem Körper vorbeiführt: `bottom`, `top`, `left` oder `right`. Jeder andere Wert wird ins Log geschrieben, und `bottom` wird genommen                                                                  |
| `ringColor`    | nein           | Hexfarbe       | `19E599`                                                 | Die Orbitlinie                                                                                                                                                                                                                            |
| `beltWidth`    | nein           | float, ab 0    | `0`                                                      | Über `0` ist der Körper ein Asteroidengürtel: ein Band dieser Breite, in den Einheiten von `distance`, zentriert auf seiner Bahn und in `ringColor` an den Rändern und gefüllt, ohne gezeichneten Körper und ohne etwas, das ihn umkreist |

**Asteroidengürtel.** Ad Astra hat keine Asteroiden-Dimension, also wird ein Gürtel nur auf der Karte gezeichnet. Gib einer `celestial/`-Datei `beltWidth`, wie im letzten Beispiel oben. Eine Dimension, deren `adastra`-Block `"kind": "asteroids"` sagt, wird als Planet übersprungen, und die Dimension selbst lädt trotzdem als gewöhnliche Dimension.

### Ad Astra-Raumstationen

*dimensionen*

`<namespace>/dimensions/*.json`

Eine Dimensionsdatei, deren `adastra`-Block `kind: "station"` hat, lässt Spieler über den "+"-Knopf auf Ad Astras Planetenbildschirm eine Raumstation im Orbit um einen Planeten oder Mond des Packs bauen. Dafür muss Ad Astra installiert sein, ohne Ad Astra tut es nichts: der Block wird übersprungen, und das Log sagt es.

```json
{
  "adastra": {
    "kind": "station",
    "parent": "cinder",
    "tier": 2,
    "recipe": {
      "minecraft:iron_block": 8,
      "#forge:ingots/tin": 24
    },
    "structure": "ad_astra:space_station"
  }
}
```

| Schlüssel   | Pflicht | Wert                        | Standard                                      | Was er macht                                                                                                   |
| ----------- | ------- | --------------------------- | --------------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| `kind`      | ja      | `station`                   |                                               | Macht die Datei zu einer Station                                                                               |
| `parent`    | ja      | Name                        |                                               | Der Planet oder Mond, den sie umkreist: ein erreichbarer, den eine Pack-Dimension erzeugt, per ID oder Pfad    |
| `tier`      | nein    | int                         | die des Elternplaneten                        | Die Raketenstufe, die die Station erreicht                                                                     |
| `minTier`   | nein    | int                         | `tier`                                        | Dasselbe, und es entscheidet, wenn beide gesetzt sind                                                          |
| `recipe`    | nein    | Objekt aus Zutat und Anzahl | das Stationsrezept `earth_orbit` von Ad Astra | Was der Bau der Station kostet. Eine Zutat ist `namespace:item` oder `#namespace:tag`, eine Anzahl 1 oder mehr |
| `structure` | nein    | Struktur-ID                 | `ad_astra:space_station`                      | Die Struktur, die im Orbit gebaut wird                                                                         |

Die Welt der Station ist immer eine RDPL-Orbitwelt der Leere mit einem Baubereich von -64 bis 320, daher werden `terrain` und `biomes` mit einem Fehler im Log ignoriert. Die Station ist ein Orbit wie der eines Planeten: kein Sauerstoff, keine Schwerkraft, -270 Grad und eine Solarleistung von 32. Der Schlüssel der Dimension gehört der Station, und ihr Name kommt aus `planet.<namespace>.<path>`.

**Was eine Station nicht tut.**

- Eine Station erscheint nicht auf der Karte von Ad Astra. Ad Astra listet sie auf der Seite des Planeten.
- Eine Item-ID in einem `recipe` wird nur auf ihre Form geprüft. Ist ein Item unbekannt, verweigert Ad Astra beim Neuladen das ganze Rezept.
- Eine Zutat mit Metadaten (`namespace:item:meta`) oder ein bloßer Name aus dem Ore Dictionary wird abgelehnt, jeder Schlüssel einzeln, und das Log sagt es.
- `showName` und `checklist` haben keine Wirkung.
- Eine abgelehnte Station, eine mit einem fehlerhaften `parent` oder eine zweite an einem Elternkörper, der schon eine Station hat, lädt trotzdem als gewöhnliche Leere-Dimension ohne Planeteneintrag.

**Himmel.** Lässt man es, bekommt eine Station diesen Himmel von Ad Astra:

| Teil          | Standard                                                                                                               |
| ------------- | ---------------------------------------------------------------------------------------------------------------------- |
| Sonne         | Ad Astras Sonne, Größe 9, wandert mit der Tageszeit über den Himmel                                                    |
| Elternkörper  | Das `icon` des Elternkörpers auf der Karte, oder ohne ein solches das Mond-Bild von Ad Astra, Größe 80, fest am Himmel |
| Sterne        | 13000 davon bei Helligkeit 0.6                                                                                         |
| Wolken        | Gezeichnet                                                                                                             |
| Nebel, Wetter | Keine                                                                                                                  |

Setzt die Dimension einen Schlüssel für das Aussehen des Himmels, wird stattdessen der Himmel von RDPL gezeichnet, und das Pack zeichnet den Elternkörper selbst über `sky.bodies`.

## Portale und Tore

*die welt*

`<namespace>/blocks/*.json`

Ein Portal ist eine gewöhnliche Blockdefinition, es gilt also dieselbe Pfadregel, und jede Variante ist ein Portalblock.

Ein `portal`-Block trägt einen `portal`-Abschnitt:

```json
{
  "type": "portal",
  "material": "portal",
  "portal": {
    "dimension": "mypack:ruby_world",
    "returnDimension": "minecraft:overworld",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "platformBlock": "mypack:ruby_block",
    "sound": "block.portal.travel",
    "owned": true,
    "walkIn": false
  },
  "variants": { "ruby_portal": { "hardness": -1, "light": 11 } }
}
```

| Schlüssel         | Pflicht | Wert                                              | Standard              | Was er macht                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | ------- | ------------------------------------------------- | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | ja      | Dimensions-ID                                     |                       | Wohin es dich schickt                                                                                                                                                                                                                                                                                                                                                         |
| `returnDimension` | nein    | Dimensions-ID                                     | `minecraft:overworld` | Wohin es dich zurückschickt, oder der Ausweichwert, wenn `returnTo` auf `origin` steht und der Ursprung unbekannt oder weg ist                                                                                                                                                                                                                                                |
| `returnTo`        | nein    | `fixed` oder `origin`                             | `fixed`               | `fixed` schickt dich immer zu `returnDimension` zurück. `origin` schickt dich in die Dimension zurück, aus der du kamst, Nether und End eingeschlossen                                                                                                                                                                                                                        |
| `landing`         | nein    | `surface` oder `same`                             | `surface`             | `surface` landet auf dem höchsten festen Block. `same` landet auf der Höhe, von der du aufgebrochen bist, skaliert so, wie die Dimensionen Entfernung skalieren, in einem Raum, der um das Portal herum ausgeschnitten ist, mit einem Boden darunter                                                                                                                          |
| `torches`         | nein    | boolean                                           | `false`               | `true`: Mit `landing` `same` und `platform` `true` werden zwei Fackeln in die Ecken des Landeraums gesetzt. `false`: Es werden keine Fackeln gesetzt                                                                                                                                                                                                                          |
| `useRange`        | nein    | int, Blöcke                                       | `0`                   | Ist der Wert über 0, muss ein Spieler auf der Höhe des Portals und innerhalb so vieler Blöcke davon stehen, um es zu benutzen. `0` schaltet die Regel ab                                                                                                                                                                                                                      |
| `mounted`         | nein    | boolean                                           | `true`                | `true`: Ein Spieler, der auf etwas reitet, darf es benutzen. `false`: Er darf es nicht benutzen                                                                                                                                                                                                                                                                               |
| `entities`        | nein    | `players`, `all` oder eine Liste von Entity-Namen | `players`             | Wer hineingehen darf. `players`: nur Spieler. `all`: jede Entity. Eine Liste wie `["minecraft:pig"]`: Spieler und diese Entities. Andere Entities als Spieler ignorieren `allow`, `gate` und die Reittermeldung und warten `cooldown`, bevor sie erneut durchgehen                                                                                                            |
| `gate`            | nein    | Torname                                           | keiner                | Ein Tor, das offen sein muss, um durchzukommen                                                                                                                                                                                                                                                                                                                                |
| `cooldown`        | nein    | int, Ticks                                        | `60`                  | Bis derselbe Spieler es wieder benutzen kann                                                                                                                                                                                                                                                                                                                                  |
| `platform`        | nein    | boolean                                           | `true`                | `true`: Bei der Ankunft wird eine Landeplattform gebaut. Mit `landing` `same` ist sie der Boden des Landeraums. `false`: Es wird keine Plattform gebaut                                                                                                                                                                                                                       |
| `platformBlock`   | nein    | Blockname                                         | Stein                 | Woraus diese Plattform besteht                                                                                                                                                                                                                                                                                                                                                |
| `sound`           | nein    | Soundname                                         | keiner                | Wird beim Durchgehen abgespielt. Siehe [Sound-Namen](11-reference.md#wertelisten)                                                                                                                                                                                                                                                                                             |
| `owned`           | nein    | boolean                                           | `true`                | `true`: nur wer es angezündet oder gebaut hat, kann es abbauen, und es ist immun gegen Explosionen. `false`: jeder kann es abbauen, und es ist nicht immun gegen Explosionen                                                                                                                                                                                                  |
| `walkIn`          | nein    | boolean                                           | `false`               | `true`: Wer hineinläuft, reist, so wie bei einem Netherportal. `false`: Es wird von Hand benutzt                                                                                                                                                                                                                                                                              |
| `allow`           | nein    | `owner`, `team` oder `everyone`                   | `everyone`            | Wer es benutzen darf. `owner`: nur der Spieler, der es angezündet oder gebaut hat. `team`: der Besitzer und Spieler im Scoreboard-Team des Besitzers. `everyone`: jeder Spieler. Ein Portal ohne eingetragenen Besitzer, etwa eines, das durch eine Flüssigkeit entzündet wurde, lässt jeden hinein. Ein abgewiesener Spieler bekommt „This portal belongs to another player“ |

### Portalrahmen

*portale und tore*

`<namespace>/portalframes/*.json`

Der Pfad der Datei ist der Registry-Name des Rahmens, den eine Dimension dann in `frames` nennt.

Ein Rahmen ist ein Bild dessen, was ein Spieler bauen muss, und sonst nichts: Er sagt, welche Blöcke den Rand bilden und wo das Loch sitzt, und sagt nichts darüber, wohin das Portal führt. Das ist Absicht, denn eine Dimension beansprucht einen Rahmen, statt ihn zu besitzen, und zwei Dimensionen dürfen denselben beanspruchen.

```json
{
  "name": "Standing Gate",
  "axis": "vertical",
  "legend": { "q": "minecraft:quartz_block", "r": "mypack:ruby_block" },
  "rows": [
    "rqqqqr",
    "q....q",
    "*",
    "rqqqqr"
  ],
  "maxWidth": 6,
  "maxHeight": 9
}
```

| Schlüssel   | Pflicht | Wert                                       | Standard      | Was er macht                                                                                            |
| ----------- | ------- | ------------------------------------------ | ------------- | ------------------------------------------------------------------------------------------------------- |
| `name`      | nein    | Text                                       | der Dateiname | Der Name, der im Log erscheint                                                                          |
| `axis`      | nein    | `vertical`, `horizontal` oder `both`       | `vertical`    | Ob er steht wie ein Netherportal, flach liegt wie ein Endportal oder beides darf                        |
| `legend`    | ja      | Objekt aus je einem Zeichen zu einem Block | keine         | Die Blöcke, die die Zeilen verwenden dürfen. Ein Blockname mit Zuständen wird gelesen wie überall sonst |
| `rows`      | ja      | Liste von Texten                           | keine         | Das Bild, oberste Zeile zuerst                                                                          |
| `maxWidth`  | nein    | int                                        | `21`          | Breitestes Loch, bis zu dem ein `*` sich streckt                                                        |
| `maxHeight` | nein    | int                                        | `21`          | Höchstes Loch, bis zu dem ein `*` sich streckt                                                          |

Drei Zeichen sind keine Blöcke. `.` ist das Loch, in dem das Portal steht, und ein Rahmen ohne eines wird abgelehnt. Ein Leerzeichen ist eine Zelle, die den Rahmen nicht kümmert, ein L-förmiger Rand entsteht also, indem man die Ecken leer lässt. `*` wiederholt: Eine Zeile, die nur aus `*` besteht, wiederholt die Zeile darüber so oft, wie der Spieler gebaut hat, und ein `*` mitten in einer Zeile wiederholt ebenso das Zeichen davor. Es darf auch gar nicht wiederholen: Das Bild mit jedem `*` gestrichen ist also das Kleinste, was zündet, und die Höchstwerte oben sind das Größte. Ein Bild ohne `*` ist genau, und der Spieler muss es so und nicht anders bauen.

Ein stehender Rahmen wird auf beiden waagerechten Achsen und in beiden Richtungen gefunden, es kommt also nicht darauf an, wie der Erbauer stand. Ein liegender wird in allen vier Drehungen gefunden.

**Wie groß er werden darf, sagt das Pack.** `maxWidth` und `maxHeight` sind das größte Loch, bis zu dem ein `*` sich streckt, und alles Kleinere bis zur Untergrenze wird angenommen, ein Pack entscheidet also selbst, ob sein Tor bei Vanillas 21 endet oder schon bei 4. Die Untergrenze ist ein Spieler: Ein stehender Rahmen wird abgelehnt, wenn sein Loch nicht mindestens 1 breit und 2 hoch werden kann, ein liegender, wenn nicht mindestens 1 mal 1, und ein Bild, das das nie erreicht, wird beim Laden mit einer Zeile im Log abgelehnt, statt ein Rahmen zu sein, durch den niemand geht.

**Ein Rahmen kostet umso mehr Suche, je mehr er sich strecken kann.** Ein Zeilen-`*` und ein Spalten-`*` zusammen heißt, dass jede Kombination bis zu beiden Höchstwerten versucht wird, ein Rahmen, der sich in beide Richtungen bis 21 streckt, sind also 441 Bilder. Die Suche gibt lieber auf, als hängen zu bleiben, und schreibt das ins Log, das Zeichen, einen Höchstwert zu senken oder eine der Streckungen zu streichen.

**Nichts verbietet einen Rahmen aus Obsidian mit Feuerzeug, doch er hat Vorrang.** Der Rahmen wird gesucht, bevor das Item selbst wirkt, ein solcher Rahmen öffnet also die Dimension des Packs dort, wo ein Netherportal gestanden hätte. Wähle einen anderen Block oder ein anderes Zündmittel, um Vanillas Portal in Ruhe zu lassen.

### Eine Dimension über einen Rahmen öffnen

*portale und tore*

`<namespace>/dimensions/*.json`

Eine Dimension öffnet sich über einen Rahmen, indem sie einen `portal`-Abschnitt trägt. Der Rahmen und das, womit er angezündet wird, wählen zusammen die Dimension, eine Rahmenform kann also je nach Zündmittel an mehrere Orte führen.

```json
{
  "portal": {
    "frames": ["mypack:standing_gate"],
    "ignitedBy": "minecraft:flint_and_steel",
    "color": "#C77DFF",
    "return": "built",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "landing": "same",
    "torches": true,
    "returnTo": "origin",
    "sound": "block.portal.travel"
  }
}
```

| Schlüssel         | Pflicht | Wert                                              | Standard                    | Was er macht                                                                                                                                                                                                                                                                                               |
| ----------------- | ------- | ------------------------------------------------- | --------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | ja      | Liste von Rahmennamen                             | keine                       | Die Rahmen, die diese Dimension öffnen                                                                                                                                                                                                                                                                     |
| `ignitedBy`       | nein    | Itemname                                          | `minecraft:flint_and_steel` | Was ein Spieler in der Hand hält, um einen anzuzünden                                                                                                                                                                                                                                                      |
| `ignitedByFluid`  | nein    | Flüssigkeitsblock-Name                            | keine                       | Ein Flüssigkeitsblock, der in der Öffnung des Rahmens zur Ruhe kommt oder dort hineinfließt, zündet das Portal an. Ist auch `ignitedBy` gesetzt, zündet jedes von beiden es an. Fehlt `ignitedBy`, zündet nur die Flüssigkeit                                                                              |
| `lightGate`       | nein    | Gate-Name                                         | keine                       | Ein Gate, das für den Spieler offen sein muss, der den Rahmen entzündet, sonst entzündet sich der Rahmen nicht. Eine Dimension mit `lightGate` kann nicht durch `ignitedByFluid` entzündet werden, da eine Flüssigkeit keinen Spieler hat, den man prüfen könnte                                           |
| `color`           | nein    | Hex-Farbe                                         | weiß                        | Die Farbe, in der das Portal gezeichnet wird                                                                                                                                                                                                                                                               |
| `return`          | nein    | `built`, `player` oder `none`                     | `built`                     | Ob ein Rückweg gestellt, vom Spieler gebaut oder gar nicht gewährt wird                                                                                                                                                                                                                                    |
| `gate`            | nein    | Torname                                           | keiner                      | Ein Tor, das offen sein muss, um durchzukommen                                                                                                                                                                                                                                                             |
| `cooldown`        | nein    | int, Ticks                                        | `60`                        | Bevor derselbe Spieler wieder durchgehen darf                                                                                                                                                                                                                                                              |
| `returnDimension` | nein    | Dimensions-ID                                     | `minecraft:overworld`       | Wohin es dich zurückschickt, oder der Ausweichwert, wenn `returnTo` auf `origin` steht und der Ursprung unbekannt oder weg ist                                                                                                                                                                             |
| `returnTo`        | nein    | `fixed` oder `origin`                             | `fixed`                     | `fixed` schickt dich immer zu `returnDimension` zurück. `origin` schickt dich dorthin zurück, woher du kamst, auch aus dem Nether und dem End                                                                                                                                                              |
| `landing`         | nein    | `surface` oder `same`                             | `surface`                   | `same` landet auf der Höhe, von der du aufgebrochen bist, in einem Raum mit Boden                                                                                                                                                                                                                          |
| `sameHeight`      | nein    | `absolute` oder `window`                          | `absolute`                  | Bei `landing` `same`: `absolute` behält die Höhe, von der du kommst, innerhalb des Bodens und der Decke der Zielwelt. `window` addiert außerdem den Geländeversatz der Zielwelt, für eine Rubic-Welt, deren Land höher oder tiefer liegt als die Welt, die du verlassen hast                               |
| `avoidStructures` | nein    | boolean                                           | `false`                     | `true`: die Ankunft weicht von einer wiederkehrenden Struktur und von der Stelle eines Verlieses ab. `false`: sie darf innerhalb einer davon landen. In beiden Fällen überschreibt eine Ankunft nie eine Truhe, einen Spawner oder einen unzerbrechlichen Block, und sie weicht aus, wenn ihr Rahmen sonst |
| `torches`         | nein    | boolean                                           | `false`                     | `true`: Mit `landing` `same` und `platform` `true` werden zwei Fackeln in die Ecken des Landeraums gesetzt. `false`: Es werden keine Fackeln gesetzt                                                                                                                                                       |
| `useRange`        | nein    | int, Blöcke                                       | `0`                         | Ist der Wert über 0, muss ein Spieler in der Nähe der Höhe des Portals stehen, um es zu benutzen                                                                                                                                                                                                           |
| `mounted`         | nein    | boolean                                           | `true`                      | `true`: Ein Spieler, der auf etwas reitet, darf es benutzen. `false`: Er darf es nicht benutzen                                                                                                                                                                                                            |
| `entities`        | nein    | `players`, `all` oder eine Liste von Entity-Namen | `players`                   | Wer hineingehen darf. `players`: nur Spieler. `all`: jede Entity. Eine Liste wie `["minecraft:pig"]`: Spieler und diese Entities. Andere Entities als Spieler ignorieren `allow` und `gate`                                                                                                                |
| `platform`        | nein    | boolean                                           | `true`                      | `true`: Bei der Ankunft wird eine Landeplattform gebaut. Mit `landing` `same` ist sie der Boden des Landeraums. `false`: Es wird keine Plattform gebaut                                                                                                                                                    |
| `platformBlock`   | nein    | Blockname                                         | Stein                       | Woraus diese Plattform besteht                                                                                                                                                                                                                                                                             |
| `sound`           | nein    | Soundname                                         | keiner                      | Wird beim Durchgehen gespielt. Siehe [Sound-Namen](11-reference.md#wertelisten)                                                                                                                                                                                                                            |
| `owned`           | nein    | boolean                                           | `false`                     | `true`: nur wer es angezündet hat, kann es abbauen, und es ist immun gegen Explosionen. `false`: jeder kann es abbauen                                                                                                                                                                                     |
| `allow`           | nein    | `owner`, `team` oder `everyone`                   | `everyone`                  | Wer es benutzen darf. `owner`: nur der Spieler, der es angezündet hat. `team`: der Besitzer und Spieler im Scoreboard-Team des Besitzers. `everyone`: jeder Spieler. Ein Portal ohne eingetragenen Besitzer lässt jeden hinein                                                                             |

Den Block, der im Loch steht, schreibt das Pack nicht. Eine Dimension mit einem `portal`-Abschnitt bekommt einen eigenen, in der Portaltextur des Spiels unter `color` gezeichnet, hineinzulaufen statt von Hand zu benutzen, und unzerstörbar. Die Farbe multipliziert die Textur, so wie ein `tintindex` es tut: `#C77DFF` behält das Violett des Nethers, `#4CFFB0` macht es giftig. Wer ein Portal will, das gar nicht die Vanilla-Textur nutzt, schreibt einen gewöhnlichen eigenen `portal`-Block mit eigener Textur, auf Wunsch als [Pixelkarte](03-blocks-and-items-1.md#texturen-als-pixelkarte), wo `tint` zwischen zwei Farben verlaufen kann.

`return` entscheidet, was auf der anderen Seite geschieht. `built` stellt denselben Rahmen auf, in der Größe, die der Spieler gebaut hat, und zündet ihn an, so wie Vanilla es macht. `player` baut nichts, lässt denselben Rahmen aber drüben anzünden, der Heimweg will also gefunden und gebaut werden. `none` lässt den Rahmen in jener Dimension gar nicht erst zünden, und die Reise geht nur hin.

**Ein Rahmen, mehrere Dimensionen.** Das Paar aus Rahmen und Zündmittel wählt die Dimension, dasselbe `standing_gate` mit Feuerzeug und mit dem eigenen Zünder eines Packs öffnet also zwei verschiedene Orte, jeden in seiner eigenen Farbe. Beanspruchen zwei Dimensionen denselben Rahmen *und* dasselbe Item, ist das ein Fehler im Pack: Die zweite wird abgelehnt und sagt es im Log, statt dass eine von beiden stillschweigend gewinnt.

Bricht ein Block des Rahmens weg, geht das Portal aus, wie in Vanilla.

### Tore

*portale und tore*

`<namespace>/gates/*.json`

Der Pfad der Datei ist der Registry-Name des Tors, das ein Portal dann in `gate` nennt.

Ein Tor ohne `dimension` kann auch einen Himmelskörper verbergen, siehe [Der Himmelsrenderer](#der-himmelsrenderer).

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht.

```json
{
  "dimension": "mypack:ruby_world",
  "name": "The Ruby Gate",
  "scope": "player",
  "teamless": "player",
  "open": false,
  "unlock": {
    "hold": "mypack:ruby_key",
    "consume": "mypack:ruby",
    "consumeCount": 4,
    "craft": "mypack:ruby_pickaxe",
    "advancement": "mypack:story/ruby",
    "killed": "minecraft:wither",
    "killedCount": 2,
    "killedDrops": "mypack:ruby_key",
    "killedTally": "player",
    "team": "red",
    "objective": "quests",
    "scoreAtLeast": 5,
    "teamAndScore": "alone",
    "data": { "name": "quest.stage", "atLeast": 2 }
  },
  "unlockedMessage": "%dim% is now open",
  "blockedMessage": "You need %item% to enter %dim%",
  "safeReturn": true,
  "stayMinutes": 20,
  "stayReset": "day",
  "stayMessage": "%dim%: %time% left",
  "stayWarn": [60, 30, 10, 5],
  "onExpire": { "exit": true, "function": "mypack:time_up", "message": "Your time in %dim% is up" },
  "dropOnLeave": { "keep": ["mypack:ruby_key"], "enderChest": true, "message": "Loot from %dim% stays behind" },
  "portalBlocks": ["mypack:ruby_portal"],
  "requires": ["mypack"]
}
```

| Schlüssel         | Pflicht | Wert                                   | Standard                         | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ----------------- | ------- | -------------------------------------- | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | nein    | Dimensions-ID                          | keine                            | Die Dimension, die es bewacht. Ein Tor ohne sie bewacht keine Dimension und sperrt nur die [Wegportale](03-blocks-and-items-1.md#wegportale), die es nennen                                                                                                                                                                                                                                                                                                                                        |
| `name`            | nein    | Text                                   | der Dateiname                    | Wird dem Spieler angezeigt                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `scope`           | nein    | `player`, `global`, `team`             | `player`                         | Ein Spieler nach dem anderen, die ganze Welt auf einmal oder das ganze Team dessen, der es öffnet (ein Team ist eine Seite aus dem Ordner `<namespace>/teams` des Pakets; Spieler kommen dazu, indem sie in ihrem `players` stehen, mit `/rdplserver team join <Name>`, solange die Seite `joinable` nicht auf false setzt, mit `/rdplserver team join` allein zur kleinsten Seite mit `balance` oder durch die Ziehung von `picks`, siehe [Teams](08-game-modes.md#wer-beitritt))                 |
| `teamless`        | nein    | `player`, `refuse`                     | `player`                         | Bei Geltungsbereich `team`: was ein Spieler ohne Team bekommt – eine eigene Freischaltung oder Abweisung                                                                                                                                                                                                                                                                                                                                                                                           |
| `open`            | nein    | boolean                                | `false`                          | `true`: Es startet offen. `false`: Es startet geschlossen                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `unlock`          | nein    | Objekt                                 |                                  | Was es öffnet. Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `unlockedMessage` | nein    | Text                                   | `%dim% is now open`              | Wird beim Öffnen angezeigt                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `blockedMessage`  | nein    | Text                                   | `You need %item% to enter %dim%` | Wird bei der Abweisung angezeigt                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `safeReturn`      | nein    | boolean                                | `false`                          | `true`: Ein abgewiesener Spieler wird sicher in der Welt abgesetzt, die er verlassen wollte: neben seinem Bett oder geladenen Seelenanker dort, wenn er noch steht, sonst am Spawn dieser Welt. `false`: Ein abgewiesener Spieler wird nicht an einen sicheren Ort versetzt                                                                                                                                                                                                                        |
| `requires`        | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine                            | Das Tor wird übersprungen, wenn nicht alle vorhanden sind                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `portalBlocks`    | nein    | Liste von Blocknamen                   | jedes Portal                     | Begrenzt das Tor auf diese Portalblöcke, eine Dimension kann also eine bewachte und eine offene Tür haben                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments`    | nein    | Liste von Umgebungsnamen               | keine                            | Das Tor verweigert, außer eine dieser [Umgebungen](#umgebungen) ist dort aktiv, wo der Spieler steht; wird bei jeder Prüfung des Tors gelesen. Leer oder fehlend: keine Prüfung. Gelesen in der Dimension, in der der Spieler ist                                                                                                                                                                                                                                                                  |
| `stayMinutes`     | nein    | int                                    | keine                            | Ein Zeitbudget in Minuten für die `dimension` des Tors. Die Zeit läuft herunter, solange der Spieler in dieser Dimension ist, sekundenweise, und wird über Logouts und Neustarts beim Spieler gehalten. Ist das Budget aufgebraucht, wird der Spieler hinausgeschickt, und ein neuer Besuch der Dimension wird zurückgewiesen, bis das Budget wieder da ist (siehe `stayReset`). Braucht `dimension`; ohne sie oder mit einem Wert von 0 oder weniger sagt das Log es, und das Tor hat kein Budget |
| `stayReset`       | nein    | `never`, `day`, `visit`                | `never`                          | Wann verbrauchte Zeit zurückgegeben wird. `never`: gar nicht. `day`: zu Beginn jedes neuen Tages der Oberwelt. `visit`: jedes Mal, wenn der Spieler außerhalb der Dimension war, sodass jeder Besuch mit dem vollen Budget beginnt. Jedes andere Wort wird geloggt, und `never` wird genommen                                                                                                                                                                                                      |
| `stayMessage`     | nein    | Text                                   | `%dim%: %time% left`             | Wird in der Aktionsleiste gezeigt, während das Budget abläuft. `%dim%` ist der `name` des Tors und `%time%` die verbleibende Zeit in Minuten und Sekunden, etwa `0:30`                                                                                                                                                                                                                                                                                                                             |
| `stayWarn`        | nein    | Liste von ints                         | `[60, 30, 10, 5, 4, 3, 2, 1]`    | Die Sekunden, die noch übrig sind, bei denen `stayMessage` gezeigt wird. Eine leere Liste zeigt sie nie. Ein Eintrag, der keine Zahl ist, wird übersprungen                                                                                                                                                                                                                                                                                                                                        |
| `onExpire`        | nein    | Objekt                                 | keine                            | Was passiert, wenn das Budget aufgebraucht ist. Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `seasonsIn`       | nein    | dimension name                         | die Dimension des Spielers       | Nur mit `seasons`: die Pack-Dimension, deren Jahreszeitenuhr gelesen wird, etwa `mypack:ruby_realm`. Umgebungen werden immer dort gelesen, wo der Spieler steht                                                                                                                                                                                                                                                                                                                                    |
| `dropOnLeave`     | nein    | `true` oder Objekt                     | keine                            | Markiert, was ein Spieler in der Dimension bekommt, und lässt es fallen, wenn er geht. `true` nimmt jeden Standard unten. Braucht `dimension`; ohne sie sagt das Log es, und nichts wird markiert                                                                                                                                                                                                                                                                                                  |
| `when`            | nein    | Objekt                                 | keine                            | Eine Bedingung wie im `when` einer Karte, geprüft, wenn der Spieler durchzugehen versucht. Ihr `script`-Eintrag (`script` oder `scriptFile`, mit `args` und `include`) verweigert dem Spieler den Durchgang, wenn das Skript einen falschen Wert zurückgibt. Ein fehlschlagendes Skript verweigert niemandem den Durchgang                                                                                                                                                                         |

`unlock` nimmt `hold` (ein Item, das in der Hand sein muss), `holdIn` (`inventory`, der Standard, oder `contents`: mit `contents` zählt das Item auch, wenn es in einem Beutel oder einem anderen Behälter-Item steckt, das der Spieler bei sich trägt, nicht nur lose im Inventar), `consume` mit `consumeCount` (`1`), `craft` (ein Item, das gecraftet worden sein muss), `smelt` (ein Item, das aus einem Ofen genommen wurde), `advancement` und `killed` (ein Entity-Name; das Tor öffnet sich für den, der eine davon erlegt, ein Boss kann also den Schlüssel zu einer Welt tragen) mit `killedCount` (`1`), wenn eine nicht reicht, gezählt pro Spieler oder für die ganze Welt, je nach `scope`. Mit `killedRank` (der Name eines Mob-Rangs) zählen nur Abschüsse von Mobs, die diesen Rang gewürfelt haben. Mit `killedDrops` (ein Itemname) legen die gezählten Abschüsse stattdessen dieses Item dem Erleger vor die Füße, statt das Tor zu öffnen, und die Zählung beginnt von vorn, ein Schlüssel lässt sich also erneut verdienen und an jemanden weitergeben, der nie dafür gekämpft hat; sperre dann über `hold` oder `consume` desselben Items, um es zum Schlüssel zu machen. `%item%`, `%mob%` und `%dim%` werden für dich eingesetzt. Ein Schlüssel, den ein Mob droppt, braucht hier nichts Besonderes: Gib dem Mob den Drop und sperre über `hold` oder `consume`. `team` sowie `objective` mit `scoreAtLeast` öffnen es für einen Spieler in diesem Scoreboard-Team, dessen Punktestand in diesem Ziel mindestens so hoch ist – dieselben Bedingungen, die `when` bei einer Karte kennt; jede der beiden gilt auch allein. Geprüft wird beim Durchgehen, danach öffnet sich das Tor in seinem Geltungsbereich wie bei jeder anderen Freischaltung. Mit dem Geltungsbereich `team` gehört eine Freischaltung dem Team dessen, der sie ausgelöst hat: Alle im Team kommen durch, auch wer später beitritt, und ein Spieler ohne Team schaltet es nur für sich selbst frei. `teamAndScore` legt fest, wie die beiden zählen: `alone` (Standard) lässt sie das Tor allein öffnen, `with` macht sie zu einer zusätzlichen Bedingung, sodass sich das Tor erst öffnet, wenn ein anderer Freischaltungsschlüssel erfüllt ist und der Spieler außerdem in diesem Team mit diesem Punktestand ist. `killedTally` auf `team` zählt alle Kills des Teams des Erlegers gemeinsam auf `killedCount` an, statt jeden Spieler für sich (`player`, Standard); wer in keinem Team ist, zählt weiter allein. `teamless` auf `refuse` weist an einem Tor mit Geltungsbereich `team` einen Spieler ohne Team ab, statt ihn es für sich selbst freischalten zu lassen (`player`, Standard).

| Schlüssel      | Typ                         | Standard    | Was er macht                                                                                                                                      |
| -------------- | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hold`         | Item-ID                     | keine       | Ein Item, das der Spieler in der Hand halten muss                                                                                                 |
| `holdIn`       | `inventory` oder `contents` | `inventory` | Wo `hold` sucht: `inventory` nur im Inventar des Spielers, `contents` auch in einem Beutel oder einem anderen Behälteritem, das er bei sich trägt |
| `smelt`        | Item-ID                     | keine       | Ein Item, das der Spieler aus einem Ofen nehmen muss                                                                                              |
| `craft`        | Item-ID                     | keine       | Ein Item, das der Spieler gecraftet haben muss                                                                                                    |
| `consume`      | Item-ID                     | keine       | Ein Item, das dem Spieler abgenommen wird, um das Tor zu öffnen                                                                                   |
| `consumeCount` | int, 1 oder mehr            | `1`         | Wie viele von `consume` abgenommen werden                                                                                                         |
| `advancement`  | advancement id              | keine       | Ein Fortschritt, den der Spieler haben muss                                                                                                       |
| `killed`       | Entity-ID                   | keine       | Ein Entity, dessen Abschüsse das Tor öffnen                                                                                                       |
| `killedCount`  | int, 1 oder mehr            | `1`         | Wie viele Abschüsse von `killed` nötig sind                                                                                                       |
| `killedRank`   | mob rank name               | keine       | Zählt nur Abschüsse eines Mobs, der diesen Rang gewürfelt hat                                                                                     |
| `killedDrops`  | Item-ID                     | keine       | Lässt die gezählten Abschüsse dieses Item dem Erleger vor die Füße fallen, statt das Tor zu öffnen                                                |
| `team`         | team name                   | keine       | Ein Scoreboard-Team, in dem der Spieler sein muss                                                                                                 |
| `objective`    | objective name              | keine       | Das Scoreboard-Ziel, das `scoreAtLeast` prüft                                                                                                     |
| `scoreAtLeast` | int                         | keine       | Der geringste Punktestand in `objective`, den der Spieler haben darf                                                                              |

`unlock` nimmt auch `worn` an, einen Item-Namen, den ein Spieler anhaben muss: in einem der vier Rüstungsslots oder in einem Curios-Slot, wenn Curios installiert ist. `worn` nimmt eine Item-ID ohne Metadaten, und ein Item mit geänderten Daten zählt nur, wenn der Name ein einfaches Item ist. Solange der Spieler es trägt, ist das Tor für ihn offen. Standardmäßig schaltet das Durchgehen eines Portals oder Wegportals beim Tragen des Items das Tor auch dauerhaft in seinem Bereich frei, wie jede andere Freischaltung. Setzt man `each` in `unlock` auf `true`, wird das abgeschaltet: Das Item muss jedes Mal getragen werden, nichts wird gemerkt, und das Ablegen schließt das Tor wieder. `%item%` in `blockedMessage` zeigt den Namen des Items, wenn `worn` das Einzige ist, was das Tor verlangt. Ein Item-Name, den es nicht gibt, wird protokolliert, und das Tor lässt sich dann durch Tragen nicht öffnen. `each` ohne `worn` wird protokolliert und tut nichts.

```json
{
  "dimension": "mypack:ruby_world",
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` nimmt auch `data`, eine Prüfung oder eine Liste davon wie unter [Synchronisierte Daten](05-creatures-and-hazards.md#synchronisierte-daten). Es öffnet das Tor nicht: Es ist eine weitere Bedingung, die jedes Mal geprüft wird, wenn ein Spieler durchzugehen versucht. Ein Tor, das offen ist oder für den Spieler schon freigeschaltet wurde, weist ihn daher trotzdem mit `blockedMessage` ab, solange eine Prüfung fehlschlägt.

**Zeitbudget.** `onExpire` nimmt diese Schlüssel. Seine Skript-Einträge funktionieren wie unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition).

```json
{
  "onExpire": {
    "exit": true,
    "function": "mypack:time_up",
    "scriptFile": "scripts/time_up.js",
    "args": { "grace": 60 },
    "include": ["scripts/lib/gates.js"]
  }
}
```

| Schlüssel    | Pflicht | Wert                         | Standard                   | Was er macht                                                                                                                                                                                                                                                                                                                                      |
| ------------ | ------- | ---------------------------- | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `exit`       | nein    | Wahrheitswert                | `true`                     | `true`: schickt den Spieler zu seinem Bett oder zum Weltspawn in der Oberwelt. Er steigt vorher von jedem Fahrzeug, und die Items in der Truhe eines Fahrzeugs gehen mit. `false`: Der Spieler wird nicht bewegt. Schlägt das Versetzen fehl, warnt das Log                                                                                       |
| `function`   | nein    | Funktions-ID                 | keine                      | Führt diese Funktion als der Spieler aus, nach der Meldung                                                                                                                                                                                                                                                                                        |
| `script`     | nein    | JavaScript-Text              | keine                      | Inline-Skript, das als der Spieler läuft, wenn das Budget aufgebraucht ist, vor Meldung und `function`. Ein Skript, das `"cancel"` zurückgibt, lässt den Spieler für den Rest dieses Aufenthalts bleiben: er wird nicht hinausgeschickt, und weder Meldung noch `function` läuft. Ein fehlschlagendes Skript wird protokolliert und ändert nichts |
| `scriptFile` | nein    | `.js`-Datei unter `scripts/` | keine                      | Läuft wie `script`, aus einer Datei im Pack. Eines von `script` und `scriptFile` angeben, nicht beides                                                                                                                                                                                                                                            |
| `args`       | nein    | Objekt                       | keine                      | Wird dem Skript als `args` übergeben                                                                                                                                                                                                                                                                                                              |
| `include`    | nein    | Datei oder Liste von Dateien | keine                      | `.js`-Dateien unter `scripts/`, die zuerst laufen, im selben Geltungsbereich wie das Skript                                                                                                                                                                                                                                                       |
| `message`    | nein    | Text                         | `Your time in %dim% is up` | Wird in der Aktionsleiste gezeigt, wenn das Budget abläuft, und erneut jedes Mal, wenn ein Spieler bei aufgebrauchtem Budget einzutreten versucht. `%dim%` ist der `name` des Tors. Leer zeigt nichts                                                                                                                                             |

**Beute, die bleibt.** Mit `dropOnLeave` wird ein Item markiert, das ein Spieler während des Aufenthalts in der Dimension aufhebt, herstellt, schmilzt oder aus einem Behälter nimmt. Verlässt der Spieler die Dimension, fällt jedes markierte Item, das er bei sich trägt, dort zu Boden, wo er stand, mit einer kurzen Verzögerung, bevor es wieder aufgehoben werden kann, und `message` wird angezeigt. Ein markiertes Item in einer Shulker-Kiste oder einem anderen Item-Behälter zählt mit, und ein Boot oder eine Lore mit markierten Items kann nicht abfahren. Ein markiertes Item trägt bis zum Fallenlassen einen Tag, sodass es sich nicht mit einem unmarkierten stapelt. Ein Spieler, der mit eingeschaltetem `keepInventory` stirbt, lässt die markierten Items dort fallen, wo er starb. Was der Spieler trägt, meint sein Inventar, Rüstung und Hände, eine Truhe auf dem Fahrzeug, auf dem er sitzt, und die Slots, die Curios trägt. `dropOnLeave` nimmt diese Schlüssel an.

| Schlüssel    | Pflicht | Wert                 | Standard                       | Was er tut                                                                                                                                                                                                     |
| ------------ | ------- | -------------------- | ------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keep`       | nein    | Liste von Item-Namen | keiner                         | Items, die nie markiert werden, als `modid:name` geschrieben, die das Item unabhängig von seinen Daten treffen. Ein Name, der kein bekanntes Item ist oder kein `modid:` hat, wird protokolliert und ignoriert |
| `enderChest` | nein    | Wahrheitswert        | `true`                         | `true`: markierte Gegenstände in der Enderkiste des Spielers fallen ebenfalls, wenn er geht. `false`: Sie bleiben darin. Ein Tod mit `keepInventory` lässt die Enderkiste nie fallen                           |
| `message`    | nein    | Text                 | `Loot from %dim% stays behind` | Wird in der Aktionsleiste gezeigt, wenn mindestens ein Gegenstand fiel. `%dim%` ist der `name` des Tors und `%count%` die Anzahl der Gegenstände. Leer zeigt nichts                                            |

Tore bewachen auch die Dimensionen des Spiels selbst: Ein Tor, dessen `dimension` `minecraft:the_nether` ist, steht vor jedem Netherportal.

**Tore für Wegportale.** Ein [Wegportal](03-blocks-and-items-1.md#wegportale) nennt ein Tor in `gate` und bleibt für einen Spieler gesperrt, bis das Tor für ihn offen ist, mit denselben Geltungsbereichen, Freischaltregeln und Meldungen wie bei einem Portal. Gib allen Wegportalen eines Netzes dasselbe Tor, um das Netz als Ganzes zu sperren. Um ein Tor an einem Wegportal durch Abgabe eines Gegenstands zu öffnen, trage den Wegportal-Block in `portalBlocks` ein und gib dem Tor einen `consume`-Gegenstand. Dieses Tor hat keine `dimension`, und ein Wegportal-Block nennt es mit `"gate": "mypack:northgate_network"`:

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` zeigt `-` für ein Tor ohne Dimension.

**Ad Astra.** Auf 1.20.1 und 1.21.1 ist ein Planet hinter einem Tor für jeden Spieler, den das Tor sperrt, auf Ad Astras Planetenbildschirm ausgeblendet, und eine Landung dort wird abgelehnt. Ein Stationsbau mit Tor wird vom Server abgelehnt, obwohl der "+"-Knopf der Station gezeichnet bleibt, solange ihr Elternkörper gesperrt ist. Siehe [Ad Astra-Planeten](#ad-astra-planeten).

## Die Tiefenwelt

*die welt*

Die Oberwelt kann höher oder tiefer sein, als das Spiel sie macht, und der Raum, der sich unter dem Gelände öffnet, wird mit eigener Generierung gefüllt. Vier `terrain`-Schlüssel tun das, im `settings`-Block einer Weltvorlage wie die übrigen; eine Pack-Dimension macht dasselbe mit `minHeight` und `maxHeight` in ihrem eigenen `terrain`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMinHeight": -320,
    "worldMaxHeight": 320,
    "deepStone": "mypack:slate",
    "noiseCaves": "deep"
  }
}
```

| Schlüssel        | Wert                                                                   | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------- | ---------------------------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldMinHeight` | int, ein Vielfaches von 16, bis hinunter zu -2032                      | `-64`    | Der unterste Block der Oberwelt. Der eigene Boden des Spiels ist -64; tiefer macht eine Tiefenwelt unter dem Vanilla-Gelände, massiver Stein, bis die Worldgen-Ebene ihn aushöhlt oder `noiseCaves` die Höhlen des Spiels hinunterträgt. Wird nur über das erzeugte Preset angewandt, eine vor dem Pack gemachte Welt behält also ihre Höhe                                                                     |
| `worldMaxHeight` | int, ein Vielfaches von 16, bis 2032 und höchstens 4064 über dem Boden | `320`    | Der Block über der Decke der Oberwelt. Die eigene Decke des Spiels ist 320; höher lässt offenen Himmel über dem Vanilla-Gelände                                                                                                                                                                                                                                                                                 |
| `deepStone`      | Blockname                                                              | keiner   | Der Block, aus dem die Welt unter dem Vanilla-Gelände besteht, wenn der Boden unter -64 geht, etwa der eigene Tiefenschiefer eines Packs. Er geht über die acht Schichten unter -64 in Tiefenschiefer über, so wie Tiefenschiefer in Stein übergeht. Leer behält Stein                                                                                                                                          |
| `noiseCaves`     | `off`, `deep` oder `world`                                             | `off`    | Wo die Höhlen, Tunnel, Nudelhöhlen und Aquifere des Spiels weitergehen, wenn der Boden unter -64 geht: `off` lässt die Welt unter dem Vanilla-Gelände als massiven Tiefenstein für die Worldgen-Ebene zum Aushöhlen, `deep` trägt sie bis zum Boden hinunter, mit den Lavaseen in dessen unterste zehn Schichten verlegt, `world` bedeutet in dieser Version dasselbe, weil das Vanilla-Gelände sie ohnehin hat |

Die Tiefenwelt ist der Ort, an dem die eigenen Worldgen-Einträge, Höhlenregionen und Härtegruppen eines Packs ihre Arbeit tun: `minHeight` und `maxHeight` eines Eintrags reichen so weit hinunter, wie der Boden geht. Die eigenen platzierten Features des Spiels bleiben im Vanilla-Gelände: eines, dessen Höhe vom Boden der Welt aus zählt, darunter die Diamanten und das untere Redstone des Spiels, zählt weiter ab -64, und eine Platzierung, die unter -64 fiele, entfällt, wie in einer Welt, deren Boden bei -64 liegt. Die 1.12.2-Schlüssel `deepRavines`, `oreVeins` und die Rubic-Welt selbst haben hier keinen Zwilling, da die eigene Generierung dieser Engine ohnehin vom Boden bis zur Decke reicht.

## Himmelsland

*die welt*

Geht `worldMaxHeight` über 320, kann der offene Himmel über dem Vanilla-Gelände mit eigenem Land gefüllt werden. `skyStone` schaltet es ein, und das Höhlenrauschen des Spiels formt es: Was unten Höhle wäre, ist oben massiv, sodass sich der Himmel zu schwebenden Inseln sammelt. Die Schlüssel stehen im `settings`-Block einer Weltvorlage; eine Pack-Dimension mit einem `maxHeight` über 320 übernimmt sie ebenfalls.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMaxHeight": 1024,
    "skyStone": "mypack:cloudstone",
    "skyShape": "islands",
    "skyIslands": 0.4,
    "skyThickness": 3.0,
    "skyHeights": [400, 900],
    "skyAnimals": false
  }
}
```

| Schlüssel      | Wert                   | Standard  | Was er macht                                                                                                                                                                                                                                                                                                                 |
| -------------- | ---------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyStone`     | Blockname              | keiner    | Der Block, aus dem der Himmel über dem Vanilla-Gelände besteht, wenn `worldMaxHeight` über 320 geht, vom Höhlenrauschen des Spiels zu schwebendem Land geformt, sodass oben Insel ist, was unten Höhle ist. Oberfläche und Füllung darunter kommen aus der Oberflächenregel des jeweiligen Bioms. Leer lässt den Himmel leer |
| `skyShape`     | `islands` oder `caves` | `islands` | Wozu der Himmel über dem Vanilla-Gelände geformt wird: `islands` für schwebendes Land oder `caves` für massiven Fels, durch den Höhlen gegraben sind. Nur wirksam, wenn `skyStone` einen Block nennt                                                                                                                         |
| `skyIslands`   | Zahl, -1.0 bis 1.0     | `0.5`     | Wie bereitwillig sich der Himmel zu Inseln sammelt, von -1 für fast lückenloses Land bis 1 für leeren Himmel. Niedriger verteilt Land über mehr vom Himmel, höher lässt weniger und kleinere Stücke. Nur wirksam, wenn `skyStone` einen Block nennt und `skyShape` `islands` ist                                             |
| `skyThickness` | Zahl, 0.0 bis 8.0      | `2.0`     | Wie massiv eine Himmelsinsel ist. Höher füllt Inseln aus, niedriger höhlt sie aus und lässt ihre Ränder ins Nichts auslaufen. Nur wirksam, wenn `skyStone` einen Block nennt und `skyShape` `islands` ist                                                                                                                    |
| `skyHeights`   | Liste aus zwei Zahlen  | leer      | Der tiefste und der höchste Block, den Himmelsland erreichen darf. Leer füllt die ganze Welt über dem Vanilla-Gelände. Nur wirksam, wenn `skyStone` einen Block nennt                                                                                                                                                        |
| `skyAnimals`   | boolean                | `true`    | `true`: Mobs außer Monstern spawnen auf dem Himmelsland über dem Vanilla-Gelände natürlich, vor allem auf den Himmelsinseln. `false` hält Tiere, Fledermäuse und jeden anderen Mob, der kein Monster ist, auf dem Boden darunter. Spawner sind nicht betroffen. Ein Schlüssel der Gruppe `spawning`                          |

`skyStone` und `skyShape` nehmen auch eine Liste: Ein bloßer Wert gilt für jede Dimension, und ein Eintrag der Form `dimension=value`, etwa `mypack:skylands=caves`, setzt nur diese Dimension. `skyStone`, `skyIslands` und `skyThickness` einer Biomdatei ändern das Himmelsland über diesem Biom, die einer Höhlenregion ändern es innerhalb der Region, vor denen des Bioms; eine Höhlenregion reicht nur dort in den Himmel, wo ihr `maxHeight` über 320 geht. Himmelsland beginnt nie unter 320, und seine Oberkante bleibt unter der Decke der Welt. Die Bodenfeatures des Spiels unter einer Insel finden weiter den Boden darunter, und jede Insel bekommt die Pflanzen, Bäume und Tiere ihres Bioms.

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](05-creatures-and-hazards.md) · [Weiter →](06-the-world-2.md)
