[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](05-creatures-and-hazards-2.md) · [Weiter →](06-the-world-2.md)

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
  "dimensions": [0],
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
  "roles": { "ocean": "mypack:ruby_ocean" }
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

| Schlüssel    | Pflicht | Wert                                                              | Standard       | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | ------- | ----------------------------------------------------------------- | -------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | nein    | Text                                                              | der Dateiname  | Wird im Log und in den Berichten angezeigt                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `default`    | nein    | Biomname oder `void`                                              | `void`         | Was ein Biom füllt, das die Sperre entfernt hat                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `roles`      | nein    | Objekt aus Rolle zu Biom                                          | keines         | Biome, die bestimmte Rollen füllen, etwa Ozean oder Fluss                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `structures` | nein    | Objekt aus [Strukturname](11-reference.md#wertelisten) zu boolean | keines         | Vanilla-Strukturen, auf `true` oder `false` gesetzt                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `settings`   | nein    | Objekt                                                            | keines         | Die Einstellungen, die die Vorlage diesem Mod gibt, etwa `oreWhitelist` oder `pregenOnNewWorld`. `pregenRuns` läuft, wenn ein Pregen fertig ist, und `resetRuns`, wenn ein Reset läuft. Jeder nimmt eine Funktions-ID oder ein Objekt mit `runs`, `script` oder `scriptFile`, `args` und `include`, alle optional. Die Funktion läuft zuerst, dann das Skript, wie unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition); ein fehlschlagendes Skript wird protokolliert und ändert nichts |
| `dimensions` | nein    | Liste von IDs oder Namen                                          | jede Dimension | Für welche Dimensionen sie gilt, nach ID oder `namespace:name` einer Dimensionsdatei des Packs                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `gameRules`  | nein    | Objekt von Dimensions-ID zu Regeln                                | keine          | Spielregeln je Dimensions-ID, wie unter [Spielregeln](#spielregeln), unter die `gamerules`-Dateien gelegt. Nur die Dimensionen, die die `dimensions`-Liste der Vorlage abdeckt, zählen                                                                                                                                                                                                                                                                                                                               |

Eine Einstellung, die in `settings` steht, gibt es nur dort: Die Konfiguration hat dafür keinen Schlüssel. Ein Schlüssel auf oberster Ebene, der nicht in der Tabelle steht, und ein Name in `settings`, der keine Einstellung ist, werden als Warnung protokolliert, für jede Vorlage, die ein Pack mitliefert und nicht nur für die aktive, damit ein Tippfehler sofort auffällt. Steht eine `control`-Gruppe auf `global` oder `off`, sagt das Log, dass die Einstellungen der aktiven Vorlage dafür nicht gelesen werden.

Welche Vorlage aktiv ist, entscheidet die Config-Option `worldTemplate`. Steht sie auf `auto`, gewinnt das Pack mit der höchsten Priorität, das eine mitliefert, nach derselben Reihenfolge wie alles andere. Nennst du dort eine Vorlage, wird genau sie gewählt.

## Spielregeln

*die welt*

`<namespace>/gamerules/*.json`

Den Dateinamen wählst du selbst, gelesen wird nur der Ordner, und mehrere Dateien ergänzen sich.

```json
{
  "0": {
    "doWeatherCycle": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "-1": {
    "doMobSpawning": "true"
  }
}
```

Jeder Schlüssel ist die ID der Welt, zu der die Regeln gehören: `0` für die Oberwelt, `-1` für den Nether, `1` für das Ende und was immer ein Mod für seine eigenen Welten nutzt. Werte sind Texte, wie im Befehl `/gamerule`, also `"false"` statt `false`. Diese werden auf neue Welten angewendet. Eine Dimensionsdatei trägt dieselben Regeln stattdessen in einem `gameRules`-Block, der nur für diese Welt gilt. Eine im Spiel geänderte Regel, durch `/gamerule` eines Operators oder durch einen anderen Mod, wird mit der Welt gespeichert und bleibt nach einem Neustart statt des Pack-Werts erhalten; setzt man sie auf den Wert des Packs zurück, verfällt die gespeicherte Änderung. Das `gameRules` einer Weltvorlage liegt unter diesen Dateien, das `gameRules` einer Dimensionsdatei darüber. Das `rules.gameRules` einer Umgebung wird, solange sie aktiv ist, über alle von ihnen gelegt; eine Änderung per `/gamerule` durch einen Operator gewinnt gegen jeden Pack-Wert und bleibt bei Umgebungswechseln erhalten, auch wenn sie auf den Pack-Wert zurückgesetzt wird, bis das Pack diese Regel nicht mehr über die Dimension legt.

## Biome

*die welt*

`<namespace>/biomes/*.json`

Der Pfad der Datei ist der Registry-Name des Bioms, `mypack/biomes/ruby_forest.json` registriert also `mypack:ruby_forest`. `name` ist nur das, was der Spieler sieht.

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht.

```json
{
  "name": "Ruby Forest",
  "id": 200,
  "types": ["FOREST", "DENSE", "WET"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "baseHeight": 0.15,
  "heightVariation": 0.25,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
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
    "villageSpawn": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.2,
  "skyThickness": 2.0,
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### Das Biom

*biome*

| Schlüssel   | Pflicht | Wert                                   | Standard      | Was er macht                                                                                                                                                                                                    |
| ----------- | ------- | -------------------------------------- | ------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | nein    | Text                                   | der Dateiname | Name, den der Spieler sieht                                                                                                                                                                                     |
| `id`        | nein    | int                                    | wird vergeben | Feste Biom-ID. Setze sie nur, wenn du sie stabil brauchst                                                                                                                                                       |
| `inherits`  | nein    | Dateiname (`ns:pfad` oder `pfad`)      | keiner        | Von einer anderen Biomdatei ausgehen und nur das Abweichende überschreiben. Vanilla-Biome werden stattdessen mit `baseBiome` genannt                                                                            |
| `types`     | nein    | Liste von Dictionary-Typen             | geraten       | Registriert das Biom unter diesen, etwa `FOREST`, `COLD`, `WET` oder `NETHER`, damit andere Mods es finden. Fehlen sie, errät Forge sie aus Baumdichte, Höhe, Temperatur, Niederschlag und Bodenblock des Bioms |
| `baseBiome` | nein    | Biomname                               | keiner        | Ein vorhandenes Biom, von dem Einstellungen kopiert werden                                                                                                                                                      |
| `requires`  | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine         | Die Datei wird übersprungen, wenn nicht alle da sind                                                                                                                                                            |

### Klima

*biome*

| Schlüssel     | Pflicht | Wert           | Standard | Was er macht                                                            |
| ------------- | ------- | -------------- | -------- | ----------------------------------------------------------------------- |
| `temperature` | nein    | float          | `0.5`    | Unter 0.15 schneit es, über 1.0 ist es wüstenheiß                       |
| `rainfall`    | nein    | float, 0 bis 1 | `0.5`    | Wie feucht es ist                                                       |
| `rain`        | nein    | boolean        | `true`   | Ob es überhaupt Wetter gibt: `true` gibt es, `false` gibt es nie Wetter |
| `snow`        | nein    | boolean        | `false`  | `true`: Regen fällt als Schnee. `false`: Regen fällt nicht als Schnee   |

### Boden und Farben

*biome*

| Schlüssel         | Pflicht | Wert      | Standard          | Was er macht                                                                |
| ----------------- | ------- | --------- | ----------------- | --------------------------------------------------------------------------- |
| `baseHeight`      | nein    | float     | `0.1`             | Geländehöhe. Meereshöhe ist 0, Ebenen 0.125                                 |
| `heightVariation` | nein    | float     | `0.2`             | Wie hügelig es ist                                                          |
| `topBlock`        | nein    | Blockname | Gras              | Der Oberflächenblock                                                        |
| `fillerBlock`     | nein    | Blockname | Erde              | Direkt unter der Oberfläche                                                 |
| `stoneBlock`      | nein    | Blockname | Stein             | Die Masse des Untergrunds                                                   |
| `waterColor`      | nein    | Hex-Farbe | `FFFFFF`          | Wasserfärbung                                                               |
| `grassColor`      | nein    | Hex-Farbe | aus dem Klima     | Grasfärbung, anstelle der Farbe, die Temperatur und Niederschlag ergäben    |
| `foliageColor`    | nein    | Hex-Farbe | aus dem Klima     | Laubfärbung, auf dieselbe Weise                                             |
| `snowColor`       | nein    | Hex-Farbe | die der Dimension | Färbung des Schnees am Boden, hat Vorrang vor der `snowColor` der Dimension |

### Dekoration und Spawns

*biome*

| Schlüssel           | Pflicht | Wert                                                                                          | Standard         | Was er macht                                                                                                                                                                                                                                                                                                                                                             |
| ------------------- | ------- | --------------------------------------------------------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `decoration`        | nein    | Objekt                                                                                        | Vanilla-Anzahlen | Anzahlen pro Chunk. Gelesen werden `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` und `waterlily`, dazu `falls`, wo über null bedeutet, dass Seen und Quellen generieren, und `extratreechance`, eine prozentuale Chance auf einen Baum mehr. Jeder andere Name wird ins Log geschrieben und ignoriert |
| `spawns`            | nein    | Liste von Objekten                                                                            | Vanilla-Liste    | Siehe unten                                                                                                                                                                                                                                                                                                                                                              |
| `keepDefaultSpawns` | nein    | boolean                                                                                       | `false`          | `true`: Vanillas Liste neben deiner behalten. `false`: Nur deine Liste wird verwendet                                                                                                                                                                                                                                                                                    |
| `spawnChance`       | nein    | float, unter 1                                                                                | `0.1`            | Wie wahrscheinlich beim ersten Erzeugen des Landes eine weitere Herde gesetzt wird. Das Spiel würfelt weiter, solange es Erfolg hat, 1 hört also nie auf und füllt die Welt, bis kein Platz mehr ist. Alles ab 0.99 wird abgelehnt und durch 0.99 ersetzt                                                                                                                |
| `spawnRates`        | nein    | Objekt aus `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` zu einem Faktor | keines           | Wie oft feindliche Mobs hier spawnen, anstelle der globalen Einstellungen. Siehe unten                                                                                                                                                                                                                                                                                   |

Ein Spawn-Eintrag nimmt `entity` (Pflicht), `type` (`creature`, einer der [Kreaturtypen](11-reference.md#wertelisten)), `weight` (`10`), `min` (`1`) und `max` (`min`).

Bei `spawnRates` geht es ausschließlich um feindliche Mobs, um sonst nichts. Es nimmt vier Schlüssel und keine anderen: `surfaceDay` und `surfaceNight` für Orte, an denen der Himmel zu sehen ist, `undergroundDay` und `undergroundNight` für Orte, an denen er es nicht ist. Jeder ist ein Faktor darauf, wie oft ein feindlicher Mob erscheinen darf: `1` ist die gewöhnliche Rate, `0` unterbindet sie ganz, unter 1 weist einen Teil der Versuche ab, und über 1 lässt Versuche durch, die das Spiel sonst abgelehnt hätte, `2` sind also doppelt so viele. Ein weggelassener Schlüssel heißt, dass das Biom nicht entscheidet, und es gilt die globale Einstellung für diese Zeit und diesen Ort. Alles andere, was hier steht, ist kein Schlüssel und wird ignoriert – eine Rate, die nach einem Kreaturtyp benannt ist, tut also überhaupt nichts.

### Ein bestehendes Biom bearbeiten

*biome*

Eine Biom-Datei, deren Name ein bereits registriertes Biom nennt, etwa `minecraft/biomes/plains.json` für `minecraft:plains`, definiert kein neues Biom, sondern ändert das bestehende. Jedes registrierte Biom lässt sich bearbeiten, auch das eines anderen Mods. Eine Datei für ein nicht registriertes Biom von `minecraft` oder einem geladenen Mod wird ins Log geschrieben und ignoriert.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Schlüssel    | Pflicht | Wert               | Standard   | Was er macht                                                                                                                                                                                                                                                              |
| ------------ | ------- | ------------------ | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | nein    | Liste von Objekten | keine      | Einträge, die zu den Spawn-Listen des Bioms hinzukommen. Was das Biom schon spawnt, bleibt, und `keepDefaultSpawns` wirkt hier nicht                                                                                                                                      |
| `decoration` | nein    | Objekt             | wie bisher | Setzt die Zahlen pro Chunk, die es nennt, mit denselben Namen wie bei einem neuen Biom. Eine nicht genannte Zahl behält ihren Wert. `pumpkins`, `desertwells`, `ice`, `fossils` und `rocks` gehören zu einem neuen Biom und werden hier ins Log geschrieben und ignoriert |

Alle anderen Schlüssel gehören zu einem neuen Biom und werden hier ins Log geschrieben und ignoriert.

### Wo es generiert

*biome*

| Schlüssel     | Pflicht | Wert                                       | Standard | Was er macht                                                                       |
| ------------- | ------- | ------------------------------------------ | -------- | ---------------------------------------------------------------------------------- |
| `placement`   | nein    | Objekt                                     | keines   | Wo es generiert. Siehe unten                                                       |
| `villageType` | nein    | `oak`, `sandstone`, `acacia` oder `spruce` | keiner   | Woraus ein Dorf hier gebaut wird. Leer baut mit Eiche, wie auch ohne den Schlüssel |

`placement`:

| Schlüssel      | Pflicht | Wert    | Standard | Was er macht                                                                       |
| -------------- | ------- | ------- | -------- | ---------------------------------------------------------------------------------- |
| `climate`      | nein    | Text    | keiner   | Welcher Vanilla-Klimagruppe es beitritt                                            |
| `weight`       | nein    | int     | `10`     | Wie oft es gegenüber seinen Nachbarn gezogen wird                                  |
| `villages`     | nein    | boolean | `false`  | `true`: Dörfer dürfen generieren. `false`: Sie dürfen nicht generieren             |
| `villageSpawn` | nein    | boolean | `true`   | `true`: Dorfbewohner dürfen darin spawnen. `false`: Sie dürfen darin nicht spawnen |
| `strongholds`  | nein    | boolean | `false`  | `true`: Festungen dürfen generieren. `false`: Sie dürfen nicht generieren          |
| `playerSpawn`  | nein    | boolean | `false`  | `true`: Der Weltspawn darf hier liegen. `false`: Er darf nicht hier liegen         |

### Höhenbänder und Himmelsinseln

*biome*

| Schlüssel      | Pflicht | Wert                | Standard            | Was er macht                                                                                                                                                                                                                                                                                                                                                  |
| -------------- | ------- | ------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`    | nein    | int                 | keiner              | Niedrigste Y-Koordinate, ab der dieses Biom als 3D-Biom übernimmt. Wird eine der beiden Höhen gesetzt, wird das Biom zu einem Band: außerhalb behält die Säule ihr eigenes Biom, innerhalb meldet jede 4 mal 4 mal 4 große Zelle der Welt dieses. Nur auf Rubic-Welten und nur beim Erzeugen des Landes angewandt, vorhandenes Land behält also, was es hatte |
| `maxHeight`    | nein    | int                 | keiner              | Höchste Y-Koordinate dieses Bandes                                                                                                                                                                                                                                                                                                                            |
| `replaces`     | nein    | Liste von Biomnamen | jedes Biom          | Beschränkt das Band auf Säulen, deren eigenes Biom hier genannt ist, ein Alpenband kann also über Bergen liegen und sonst nirgends                                                                                                                                                                                                                            |
| `skyStone`     | nein    | Blockname           | die Welteinstellung | Der Block, aus dem Himmelsinseln unter ihrer Oberfläche bestehen, wo dieses Biom gilt. Bei einem Band bemalen `topBlock` und `fillerBlock` die Inseloberfläche damit, ein Band ist also der Weg zu einem eigenen Stück Himmel                                                                                                                                 |
| `skyIslands`   | nein    | float, `-1` bis `1` | die Welteinstellung | Die Inselschwelle, wo dieses Biom gilt. Niedriger sammelt mehr Land                                                                                                                                                                                                                                                                                           |
| `skyThickness` | nein    | float, `0` bis `8`  | die Welteinstellung | Wie massiv die Inseln sind, wo dieses Biom gilt                                                                                                                                                                                                                                                                                                               |

### Krater

*biome*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Ein `craters`-Objekt drückt überall dort, wo dieses Biom liegt, runde Mulden in den Boden, so wie der Mond von Kratern übersät ist. Ohne es hat das Biom keine. Krater gehören zum Land, wie es zum ersten Mal erzeugt wird, und werden anhand des Weltseeds gesetzt; Land, das schon existiert, behält, was es hatte. Ein Krater ist ganz oder gar nicht da, nie an einer Chunkgrenze abgeschnitten: Ob ein Krater in der Nähe eines Dorfs entsteht, wird beim ersten Erzeugen eines seiner Chunks entschieden und im Spielstand gespeichert, sodass sich jeder spätere Chunk daran hält, auch nach einem Neustart. Sie funktionieren in jeder Dimension, in der das Biom vorkommt, in einer Oberwelt, im Nether, im Ende oder in einer flachen Welt, in den eigenen Dimensionen eines Packs wie in den Vanilla-Dimensionen, und brauchen keine andere Mod.

Das Biom in der Mitte eines Kraters entscheidet, ob er entsteht und wie groß er wird, daher reicht ein Krater am Rand des Bioms ein Stück in das Nachbarbiom hinein. Die Mulde wird von der Bodenoberfläche aus nach unten gegraben, in der Mitte am tiefsten und zum Rand hin steil ansteigend; danach läuft der Oberflächendurchgang des Landes über den Grund. Wo dieser Durchgang Biomboden legt, wie in einer Oberwelt, bedecken `topBlock` und `fillerBlock` des Bioms ihn; der Nether, das Ende und eine flache Dimension legen keinen, dort ist der Grund also der Stein oder die Schicht darunter. Unter Wasser oder Lava füllt sich die Mulde mit dieser Flüssigkeit. Ein Krater gräbt nie durch den letzten festen Block einer Spalte.

Ein Krater entsteht nie innerhalb von 12 Blöcken um ein Dorf, seine Straßen, die Stadtstraßen und Bahnverbindungen eingeschlossen, auch die, die noch gelegt werden müssen, oder um eine [Strukturkarte](07-generating-the-world.md#strukturkarten), damit sie auf dem Boden stehen, für den sie geplant wurden. Das gilt für die Dörfer der Generatoren von Vanilla, Biomes O' Plenty und Realistic Terrain Generation.

| Schlüssel   | Pflicht | Wert               | Standard | Was er macht                                                                                       |
| ----------- | ------- | ------------------ | -------- | -------------------------------------------------------------------------------------------------- |
| `chance`    | nein    | float, `0` bis `1` | `0.1`    | Wie wahrscheinlich jeder Chunk die Mitte eines Kraters enthält. `0` schaltet Krater ab             |
| `minRadius` | nein    | int, `2` bis `64`  | `8`      | Der kleinste Kraterradius in Blöcken                                                               |
| `maxRadius` | nein    | int, `2` bis `64`  | `16`     | Der größte, nie unter `minRadius`. Jeder Krater wählt seinen Radius gleichverteilt zwischen beiden |
| `depth`     | nein    | int, `1` bis `32`  | `6`      | Wie viele Blöcke tief die Mitte der Mulde ist. Zum Rand hin wird sie flacher                       |

### Temperatur nach Höhe

*biome*

**Temperatur nach Höhe.** Ein Biom kühlt mit der Höhe ab, was den Schnee auf die Berggipfel bringt und den Regen oberhalb einer Linie beendet. Drei Schlüssel der Gruppe `terrain` verschieben diese Kurve, was auf einer Rubic-Welt zählt, wo der Boden weit über oder unter der Höhe liegen kann, die das Spiel annimmt. Die Standardwerte entsprechen dem Verhalten des Spiels, ein Pack, das sie in Ruhe lässt, ändert also nichts.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 64,
    "biomeTemperatureHeightFactor": -0.001667,
    "biomeTemperatureScaleMaxY": 256
  }
}
```

| Schlüssel                      | Wert  | Standard    | Was er macht                                                                                                                                               |
| ------------------------------ | ----- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | int   | `64`        | Die Höhe, ab der die Kurve gemessen wird. Auf ihr und darunter meldet ein Biom seine eigene `temperature` unverändert                                      |
| `biomeTemperatureHeightFactor` | float | `-0.001667` | Wie stark sich die Temperatur je Block oberhalb dieser Höhe verschiebt, die spieleigenen 0.05 über 30 Blöcke. Negativ kühlt mit der Höhe ab, positiv wärmt |
| `biomeTemperatureScaleMaxY`    | int   | `256`       | Die Höhe, bei der die Kurve endet, damit eine Welt, die höher ist als die des Spiels, nicht bis zur Decke weiter abkühlt                                   |

## Dimensionen

*die welt*

`<namespace>/dimensions/*.json`

Der Pfad der Datei benennt die Dimension für `suffix`, dessen Standard `DIM_<name>` ist. Die Dimension selbst wird über ihre `id` gefunden, das ist also die Zahl, auf die sich alles andere bezieht.

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht.

```json
{
  "id": 12,
  "suffix": "DIM_ruby",
  "keepLoaded": false,
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "generatorOptions": "",
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", "minecraft:forest", "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": 0,
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "starBrightness": 0.8,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20, "body": "ash" },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 },
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 }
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
    "rain": { "particle": "droplet", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": false },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "reddust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" }
}
```

### Oberste Ebene

*dimensionen*

| Schlüssel    | Pflicht | Wert                                   | Standard     | Was er macht                                                                                      |
| ------------ | ------- | -------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------- |
| `id`         | ja      | int                                    |              | Die Dimensions-ID. Darf mit keinem anderen Mod kollidieren                                        |
| `suffix`     | nein    | Text                                   | `DIM_<name>` | Der Speicherordner                                                                                |
| `inherits`   | nein    | Dateiname (`ns:pfad` oder `pfad`)      | keiner       | Von einer anderen Dimensionsdatei ausgehen und nur das Abweichende überschreiben                  |
| `keepLoaded` | nein    | boolean                                | `false`      | Geladen halten, auch wenn niemand darin ist                                                       |
| `gameRules`  | nein    | Objekt                                 | keines       | Regeln, die nur hier gelten                                                                       |
| `darkDamage` | nein    | Objekt                                 | keiner       | Fügt Spielern, die im Dunkeln stehen, Schaden zu. Siehe [Dunkelheitsschaden](#dunkelheitsschaden) |
| `skyEvents`  | nein    | Liste von Objekten                     | keine        | Fallende Sterne und Meteoriten. Siehe [Himmelsereignisse](#himmelsereignisse)                     |
| `requires`   | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine        | Die Datei wird übersprungen, wenn nicht alle da sind                                              |

### Bestehende Dimensionen

*dimensionen*

```json
{
  "id": 0,
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Eine Datei, deren `id` eine schon vorhandene Dimension ist, etwa `0` für die Oberwelt, `-1` für den Nether, `1` für das End oder eine Dimension, die ein anderer Mod registriert, ändert diese Dimension, statt eine neue hinzuzufügen. Jeder Schlüssel, den die Datei schreibt, gilt dort, und jeder, den sie weglässt, behält das Verhalten der Dimension. Ihre Level-Daten und Chunks bleiben also, wie sie sind, und ein bestehender Spielstand lädt weiter.

Mit geladenem Galacticraft zählen auch die Planeten und Monde als existierend, die es und seine Erweiterungen auf die Karte bringen, obwohl Galacticraft sie erst beim Start der Welt registriert, daher ändert `-28` den Mond. Der Dimensionstyp einer Raumstation verändert jede Station dieses Typs und keine andere: `-27` gilt für Stationen der Oberwelt, und Stationen, die geladen bleiben, sind `-26`, wofür eine eigene Datei nötig ist. Die eigene ID einer einzelnen Station wird pro Welt vergeben und lässt sich daher nicht angeben, und `keepLoaded` in einer Stationstyp-Datei bewirkt nichts.

`terrain.type` tauscht den Generator aus: Ab dann erzeugte Chunks kommen aus ihm, und `generatorOptions` und `structures` gelten mit ihm (bei `overworld` ist `generatorOptions` das JSON-Objekt aus [den generatorOptions-Schlüsseln](09-control-2.md#die-generatoroptions-schlüssel); eine Superflach-Vorlage behält ihr eigenes Format). Ohne `terrain.type` entfallen diese beiden, und das Log meldet es. Ein `biomes`-Block ändert die Biome der ab dann erzeugten Chunks. `suffix` wird ignoriert, denn der Speicherordner bleibt der der Dimension. Die Zeile `dimensions.existing` der Zusammenfassung listet jede so angewandte Datei.

Eine `sun` oder ein `moon`, die nur `texture` setzen, tauschen das Bild im eigenen Himmel der Dimension aus, und der Mond behält seine Phasen. Setzt man `bodies`, `stars`, `sun.size`, `moon.size` oder `moon.phases` auf `false`, ersetzt das den ganzen Himmel durch [den von RDPL](#der-himmelsrenderer).

### Der Block `terrain`

*dimensionen*

```json
{
  "id": 14,
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "waterLakeChance": 10,
    "lavaLakeChance": 10,
    "dungeonAttempts": 8,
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

| Schlüssel          | Pflicht | Wert                                                 | Standard          | Was er macht                                                                                                                                             |
| ------------------ | ------- | ---------------------------------------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | nein    | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Welcher Generator sie baut                                                                                                                               |
| `generatorOptions` | nein    | Text                                                 | keiner            | Der Generator-Text: bei `overworld` das JSON mit [diesen Schlüsseln](09-control-2.md#die-generatoroptions-schlüssel), bei `flat` eine Superflach-Vorlage |
| `structures`       | nein    | boolean                                              | `true`            | Ob Vanilla-Strukturen generieren: `true` sie tun es, `false` sie tun es nicht                                                                            |
| `fillBlock`        | nein    | Block-ID                                             | `minecraft:stone` | Bei `cave` das Gestein, aus dem die Welt besteht. Vanilla-Erze ersetzen nur Stein, ein anderer Block bekommt also keine                                  |
| `seaLevel`         | nein    | int, 0 bis 255                                       | `32`              | Bei `cave` ist jeder offene Raum unterhalb dieser Höhe Meer. `0` lässt kein Meer entstehen                                                               |
| `seaFluid`         | nein    | Flüssigkeits-ID                                      | `minecraft:water` | Bei `cave` die Flüssigkeit, aus der das Meer besteht                                                                                                     |
| `waterLakeChance`  | nein    | ganze Zahl, 0 oder mehr                              | `0`               | Für `cave` die Chance eines Wassersees in jedem Chunk: `10` heißt 1 zu 10, `1` heißt einer in jedem Chunk. `0` erzeugt keinen                            |
| `lavaLakeChance`   | nein    | ganze Zahl, 0 oder mehr                              | `0`               | Für `cave` dasselbe für einen Lavasee. Ein reines 1 zu N, anders als die `lavaLakeChance` von `generatorOptions`                                         |
| `dungeonAttempts`  | nein    | int, 0 oder mehr                                     | `0`               | Bei `cave`, wie oft pro Chunk ein Vanilla-Verlies versucht wird. Die meisten Versuche finden keinen Raum und setzen nichts; die Oberwelt versucht `8`    |

`cave` baut eine geschlossene Welt, 256 Blöcke hoch: Bedrock versiegelt Boden und Decke, jeweils zufällig ein bis fünf Blöcke dick, und alles dazwischen ist `fillBlock`, aufgebrochen von den eigenen Höhlen und Tunneln von RDPL. `generatorOptions` tut bei ihr nichts. Mit `structures` auf `true` ziehen sich Minenschächte durch das Gestein.

Seen und Verliese werden vor der eigenen Dekoration des Bioms gesetzt; die `waterlakes`, `lavalakes` und `dungeons` der Weltvorlage ([Struktureinstellungen](#weltvorlagen)) schalten sie weiterhin ab. Stalaktiten und Stalagmiten brauchen keinen Terrainschlüssel: zwei [Worldgen-Einträge](07-generating-the-world.md#worldgen-einträge) vom Typ `spire`, deren `dimensions` die Höhle nennen, einer mit `"snap": "ceiling"` und `"hanging": true`, einer mit `"snap": "floor"`, beide mit `"replace": ["minecraft:air"]` und `attempts` als Anzahl pro Chunk, wie im [Tropfstein-Beispiel](06-the-world-2.md#höhlenregionen).

### Der Block `biomes`

*dimensionen*

| Schlüssel   | Pflicht      | Wert                        | Standard           | Was er macht                                                                                                                                                                 |
| ----------- | ------------ | --------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | nein         | `inherit`, `single`, `list` | `inherit`          | `inherit` nutzt die normale Biomkarte, `single` überall ein einziges Biom, `list` verteilt die Biome aus `biomeList` so über die Dimension, wie es die normale Biomkarte tut |
| `biome`     | bei `single` | Biomname                    | `minecraft:plains` | Welches Biom das ist                                                                                                                                                         |
| `biomeList` | bei `list`   | Liste von Biomnamen         | keiner             | Die einzigen Biome, die `list` verwendet, in Regionen vergleichbarer Größe und Vielfalt wie auf der normalen Karte                                                           |

### Der Block `sky`

*dimensionen*

| Schlüssel          | Pflicht | Wert                    | Standard | Was er macht                                                                                                                                                                                                                                                                                                |
| ------------------ | ------- | ----------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | nein    | boolean                 | `true`   | Ob Tageslicht sie erreicht: `true` tut es, `false` tut es nicht                                                                                                                                                                                                                                             |
| `surfaceWorld`     | nein    | boolean                 | `true`   | Ob Karten und Kompasse sich wie in der Oberwelt verhalten: `true` tun sie es, `false` tun sie es nicht                                                                                                                                                                                                      |
| `respawn`          | nein    | boolean                 | `true`   | Ob Spieler hier respawnen: `true` tun sie es, `false` tun sie es nicht                                                                                                                                                                                                                                      |
| `respawnDimension` | nein    | int                     | keine    | Wo sie stattdessen respawnen                                                                                                                                                                                                                                                                                |
| `spawning`         | nein    | boolean                 | `true`   | `true`: Mobs spawnen. `false`: Sie spawnen nicht                                                                                                                                                                                                                                                            |
| `nether`           | nein    | boolean                 | `false`  | `true`: Wird für Portale und Decken wie der Nether behandelt. `false`: Das ist nicht der Fall                                                                                                                                                                                                               |
| `beds`             | nein    | boolean                 | `true`   | `true`: Betten funktionieren wie üblich. `false`: Betten explodieren                                                                                                                                                                                                                                        |
| `waterVaporizes`   | nein    | boolean                 | `false`  | `true`: Platziertes Wasser verdampft: Eimer und Spender erzeugen Dampf statt Wasser, zerbrochenes oder geschmolzenes Eis hinterlässt nichts, und Lava fließt wie im Nether. Wasser, das bereits in der Welt liegt oder vom Gelände erzeugt wird, bleibt erhalten. `false`: Platziertes Wasser bleibt Wasser |
| `cloudHeight`      | nein    | int                     | `128`    | Wo die Wolken hängen                                                                                                                                                                                                                                                                                        |
| `cloudColor`       | nein    | Hex-Farbe               | keine    | Wolkenfärbung                                                                                                                                                                                                                                                                                               |
| `cloudSpeed`       | nein    | float                   | `1.0`    | Wie schnell die Wolken ziehen. `0` hält sie still, ein negativer Wert kehrt die Richtung um                                                                                                                                                                                                                 |
| `cloudLayers`      | nein    | Liste von Objekten      | keine    | Mehrere Wolkenschichten. Siehe [Nebel, Licht, Wolken und Hitze](#nebel-licht-wolken-und-hitze)                                                                                                                                                                                                              |
| `groundLevel`      | nein    | int                     | `63`     | Meereshöhe, genutzt für den Horizont und die Spawnsuche                                                                                                                                                                                                                                                     |
| `movementFactor`   | nein    | float                   | `1.0`    | Entfernungsverhältnis zur Oberwelt. Der Nether nutzt 8                                                                                                                                                                                                                                                      |
| `fogColor`         | nein    | Hex-Farbe oder `sample` | keine    | Nebelfärbung am Mittag. Nachts wird sie dunkler, wie es der Vanilla-Nebel tut. `sample` mischt den Himmel mit dem Boden um den Spieler                                                                                                                                                                      |
| `showFog`          | nein    | boolean                 | `false`  | `true`: Dichter Nebel, wie im Nether. `false`: Kein dichter Nebel                                                                                                                                                                                                                                           |
| `fogDensity`       | nein    | float, 0 bis 1          | `0.0`    | Wie dicht der Nebel ist. `0` lässt die Vanilla-Sichtweite, `1` zieht ihn bis auf 8 Blöcke heran                                                                                                                                                                                                             |
| `fogGroundWeight`  | nein    | float, 0 bis 1          | `0.5`    | Bei `fogColor: sample`, wie stark der Boden gegenüber dem Himmel zählt                                                                                                                                                                                                                                      |
| `skyColor`         | nein    | Hex-Farbe               | keine    | Himmelsfärbung am Mittag. Nachts wird sie dunkler, bei Regen und Gewitter grauer, wie beim Vanilla-Himmel                                                                                                                                                                                                   |
| `fixedTime`        | nein    | int, Ticks              | keine    | Hält die Tageszeit fest                                                                                                                                                                                                                                                                                     |
| `sunriseColors`    | nein    | boolean                 | `true`   | Ob Sonnenauf- und -untergang eingefärbt werden: `true` werden sie eingefärbt, `false` nicht                                                                                                                                                                                                                 |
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
| `heat`             | nein    | Objekt                  | keiner   | Hitzeflimmern über dem Bild. Siehe [Nebel, Licht, Wolken und Hitze](#nebel-licht-wolken-und-hitze)                                                                                                                                                                                                          |
| `renderSky`        | nein    | boolean                 | `true`   | `true`: Himmel, Sonne, Mond und Sterne werden gezeichnet. `false`: Es wird weder Himmel noch Sonne, Mond oder Sterne gezeichnet, es bleibt die Nebelfarbe                                                                                                                                                   |
| `renderClouds`     | nein    | boolean                 | `true`   | `true`: Wolken werden gezeichnet. `false`: Es werden keine Wolken gezeichnet                                                                                                                                                                                                                                |
| `renderWeather`    | nein    | boolean                 | `true`   | `true`: Regen und Schnee werden gezeichnet. `false`: Es werden weder Regen noch Schnee gezeichnet                                                                                                                                                                                                           |
| `sun`              | nein    | Objekt                  | keiner   | Eine eigene Sonne. Siehe [Der Himmelsrenderer](#der-himmelsrenderer)                                                                                                                                                                                                                                        |
| `bodies`           | nein    | Liste von Objekten      | keiner   | Planeten und Monde am Himmel. Siehe [Der Himmelsrenderer](#der-himmelsrenderer)                                                                                                                                                                                                                             |
| `stars`            | nein    | Objekt                  | keiner   | Ein eigenes Sternenfeld. Siehe [Der Himmelsrenderer](#der-himmelsrenderer)                                                                                                                                                                                                                                  |

### Der Himmelsrenderer

*dimensionen*

Sobald `sun`, `moon`, `bodies` oder `stars` gesetzt ist, ersetzt RDPL den Vanilla-Himmel durch einen eigenen. Der zeichnet Kuppel, Morgenrot und Leere wie Vanilla, nimmt Sonne, übrige Himmelskörper und Sterne aber aus dem Pack. Er läuft nur auf dem Client; ein dedizierter Server lädt ihn nie. `renderSky: false` hat weiterhin Vorrang und zeichnet nichts, und einen Himmel ohne Wolken macht `renderClouds: false`.

Ohne `bodies` bleiben der Vanilla-Mond und seine Phasen. Mit `bodies` ist die Liste alles außer der Sonne, eine leere Liste ist also ein Himmel ohne Mond.

Ein Körper kann auf die Forschung warten. Gib ihm `gate`, den Namen eines [Tores](06-the-world-2.md#tore), und er bleibt aus dem Himmel eines Spielers, bis dieses Tor für ihn geöffnet ist. Das Tor braucht keine `dimension`. Eine Liste, die eine Umgebung angibt, ersetzt die Liste der Dimension, Tore eingeschlossen.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30", "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/environment/mars.png", "gate": "research_mars" }
    ]
  }
}
```

`roll` dreht die Sonne, den Mond oder einen Himmelskörper um die Mitte seines eigenen Bildes, im Uhrzeigersinn aus Sicht des Betrachters, und `spin` dreht es weiter, mit so vielen Grad pro Sekunde Spielzeit, zu `roll` addiert. Das Bild behält seinen Winkel zur Bahn, auf der es wandert. `tilt` rückt die Sonne oder den Vanilla-Mond neben die Sonnenbahn, bei einem positiven Wert nach Norden, wie `bodies[].tilt` es für einen Himmelskörper tut. Der Ring eines Himmelskörpers dreht sich nicht mit seinem Bild mit, und die Sonne im eigenen Himmel von AsmodeusCore wird nicht gedreht. Die `moon`-Schlüssel werden ignoriert, wenn `bodies` gesetzt ist.

`sun.color` färbt die Sonne ein, und `sun.auraColor` legt einen weichen Schein um sie, einen Sonnendunst. Beide verblassen mit Regen und `sunBrightness` wie die Sonne selbst. Sie wirken im Vanilla-Himmel einer [bestehenden Dimension](#bestehende-dimensionen), im Oberwelt-Himmel von AsmodeusCore und auf einem [Galacticraft-Himmelskörper](#galacticraft-himmelskörper) ebenso wie in RDPLs eigenem Himmel, und ein [Zeitfenster](#der-block-time) kann sie für einen Teil des Tages ändern. Ein Körper, der als Stern gedacht ist, erhält denselben Schein und dieselben Linien wie die Sonne.

| Schlüssel              | Pflicht | Wert                                 | Standard          | Was er macht                                                                                                                                                                                                                                                                                                          |
| ---------------------- | ------- | ------------------------------------ | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | nein    | Texturpfad                           | die Vanilla-Sonne | Das Bild der Sonne                                                                                                                                                                                                                                                                                                    |
| `sun.size`             | nein    | float                                | `30`              | Halbe Breite der Sonne auf 100 Blöcke Abstand. `0` blendet sie aus                                                                                                                                                                                                                                                    |
| `sun.color`            | nein    | Hex-Farbe                            | weiß              | Färbung der Sonne                                                                                                                                                                                                                                                                                                     |
| `sun.gate`             | nein    | Torname                              | keiner            | Verbirgt die Sonne für jeden Spieler, bis dieses Tor für ihn geöffnet ist. Ein Name, den kein Tor hat, zeigt die Sonne und schreibt einen Fehler ins Log                                                                                                                                                              |
| `sun.auraColor`        | nein    | Hex-Farbe                            | keine             | Farbe des Scheins um die Sonne. Ohne sie gibt es keinen Schein                                                                                                                                                                                                                                                        |
| `sun.auraSize`         | nein    | float                                | `1.5`             | Radius des Scheins als Vielfaches von `sun.size`. `0` blendet den Schein aus. Ohne `sun.auraColor` wirkungslos                                                                                                                                                                                                        |
| `sun.auraHorizon`      | nein    | float, Grad                          | `0`               | Wenn gesetzt, wird der Schein mit der Sonnenhöhe schwächer und ist nur am Horizont voll. In dieser Höhe über dem Horizont ist er ganz verschwunden. `0` lässt den Schein gleich stark                                                                                                                                 |
| `sun.lineCount`        | nein    | int, 0 bis 64                        | `0`               | Anzahl dünner Linien, die von der Sonne ausstrahlen, gleichmäßig verteilt ab den Kantenmitten der Sonne. `8` ergibt je eine Linie von jeder Ecke und jeder Kantenmitte. `0` zeichnet keine                                                                                                                            |
| `sun.lineStart`        | nein    | float, 0 bis 1000                    | `0.25`            | Wo die Linien beginnen, als Vielfaches von `sun.size`, gemessen bis zum Rand des Quadrats. `0.25` ist der sichtbare Rand der Vanilla-Sonnentextur, `1` der volle Rand des Texturvierecks                                                                                                                              |
| `sun.lineLength`       | nein    | float, 0 bis 1000                    | `3`               | Wie weit jede Linie über ihren Anfang hinausreicht, als Vielfaches von `sun.size`. Am Ende verblasst die Linie zu nichts. Die Linien folgen Neigung und Drehung der Sonne und verblassen bei Regen, aber nicht am Horizont; lange Linien können daher über den Horizont ragen, während die Sonne knapp darunter steht |
| `sun.lineWidth`        | nein    | float, 0 bis 10                      | `0.02`            | Volle Breite der Linie als Bruchteil von `sun.size`                                                                                                                                                                                                                                                                   |
| `sun.lineColor`        | nein    | Hex-Farbe                            | `#40C0C0C0`       | Farbe der Linien. 8 Ziffern sind ARGB, 6 Ziffern bedeuten volle Deckkraft. Das Alpha legt die Stärke am Anfang der Linie fest                                                                                                                                                                                         |
| `moon.texture`         | nein    | Texturpfad                           | Vanillas Mond     | Das Bild des Mondes: ein Blatt mit seinen acht Phasen, vier nebeneinander und zwei untereinander, wie Vanillas `moon_phases.png`, sofern `moon.phases` nicht `false` ist                                                                                                                                              |
| `moon.phases`          | nein    | Wahrheitswert                        | `true`            | `true` liest das Bild des Mondes als Blatt mit acht Phasen, vier nebeneinander und zwei untereinander. `false` zeichnet das ganze Bild jede Nacht als einen Mond und verlegt die Dimension an den eigenen Himmel von RDPL                                                                                             |
| `moon.size`            | nein    | float                                | `20`              | Halbe Breite des Mondes auf 100 Blöcke Abstand. `0` blendet ihn aus. Mit `bodies` entfällt er                                                                                                                                                                                                                         |
| `bodies[].texture`     | ja      | Texturpfad                           |                   | Das Bild des Körpers                                                                                                                                                                                                                                                                                                  |
| `bodies[].size`        | nein    | float                                | `20`              | Halbe Breite auf 100 Blöcke Abstand. Der Vanilla-Mond hat `20`                                                                                                                                                                                                                                                        |
| `bodies[].angle`       | nein    | float, Grad                          | `180`             | Wie weit er auf der Sonnenbahn hinter der Sonne steht. `180` ist die Stelle des Vanilla-Monds. Mit `followsTime` auf `false` zählt der Winkel ab dem Zenit: `0` steht senkrecht über dir, `90` am Horizont                                                                                                            |
| `bodies[].tilt`        | nein    | float, Grad                          | `0`               | Wie weit er nördlich oder südlich neben der Sonnenbahn steht. `angle` läuft entlang der Bahn, `tilt` quer dazu                                                                                                                                                                                                        |
| `bodies[].body`        | nein    | Name                                 | keiner            | Ein Himmelskörper des Packs, mit Namen oder Dateinamen. Setzt er einen `ring`, wird derselbe Ring hinter und vor diesem Körper gezeichnet                                                                                                                                                                             |
| `sun.tilt`             | nein    | float, Grad                          | `0`               | Wie weit die Sonne nördlich oder südlich neben ihrer Bahn steht, wie `bodies[].tilt` bei einem Körper                                                                                                                                                                                                                 |
| `sun.roll`             | nein    | float, Grad                          | `0`               | Dreht das Bild der Sonne im Uhrzeigersinn um seine eigene Mitte                                                                                                                                                                                                                                                       |
| `sun.spin`             | nein    | float, Grad pro Sekunde              | `0`               | Dreht das Bild weiter, zu `roll` addiert. Negativ dreht es andersherum                                                                                                                                                                                                                                                |
| `sun.flip`             | nein    | `horizontal`, `vertical` oder `both` | keine             | Spiegelt das Bild: `horizontal` von links nach rechts, `vertical` von oben nach unten, `both` in beide Richtungen. Groß- und Kleinschreibung ist egal. Jeder andere Wert gibt eine Warnung aus und zeichnet ohne Spiegelung                                                                                           |
| `moon.tilt`            | nein    | float, Grad                          | `0`               | Wie weit der Vanilla-Mond neben seiner Bahn steht, wie `sun.tilt`. Entfällt mit `bodies`                                                                                                                                                                                                                              |
| `moon.roll`            | nein    | float, Grad                          | `0`               | Dreht das Bild des Mondes im Uhrzeigersinn um seine eigene Mitte. Entfällt mit `bodies`                                                                                                                                                                                                                               |
| `moon.spin`            | nein    | float, Grad pro Sekunde              | `0`               | Dreht das Mondbild weiter, wie `sun.spin`. Entfällt mit `bodies`                                                                                                                                                                                                                                                      |
| `moon.flip`            | nein    | `horizontal`, `vertical` oder `both` | keine             | Spiegelt das Mondbild wie `sun.flip`. Mit `bodies` entfällt es                                                                                                                                                                                                                                                        |
| `bodies[].roll`        | nein    | float, Grad                          | `0`               | Dreht sein Bild im Uhrzeigersinn um seine eigene Mitte. Ein Ring aus `body` bleibt, wie er ist                                                                                                                                                                                                                        |
| `bodies[].spin`        | nein    | float, Grad pro Sekunde              | `0`               | Dreht das Bild weiter, zu `roll` addiert. Negativ dreht es andersherum                                                                                                                                                                                                                                                |
| `bodies[].flip`        | nein    | `horizontal`, `vertical` oder `both` | keine             | Spiegelt sein Bild wie `sun.flip`. Ein Ring aus `body` bleibt, wie er ist                                                                                                                                                                                                                                             |
| `bodies[].followsTime` | nein    | boolean                              | `true`            | `true`: Er läuft mit der Sonne um. `false`: Er steht still am Himmel, statt mit der Sonne umzulaufen                                                                                                                                                                                                                  |
| `bodies[].gate`        | nein    | Tor-Name                             | keines            | Blendet den Körper für jeden Spieler aus, bis dieses Tor für ihn geöffnet ist. Ein Name, den kein Tor hat, zeigt den Körper und protokolliert einen Fehler                                                                                                                                                            |
| `bodies[].brightness`  | nein    | float, 0 bis 1                       | `moonBrightness`  | Wie hell dieser Körper gezeichnet wird, an Stelle von `moonBrightness` und nicht damit multipliziert. Fehlt die Angabe, übernimmt der Körper `moonBrightness`                                                                                                                                                         |
| `bodies[].auraColor`   | nein    | Hex-Farbe                            | keine             | Farbe eines Scheins um den Körper, wie [`sun.auraColor`](#der-himmelsrenderer). Ohne sie gibt es keinen Schein                                                                                                                                                                                                        |
| `bodies[].auraSize`    | nein    | float                                | `1.5`             | Radius des Scheins als Vielfaches von `bodies[].size`, wie `sun.auraSize`. `0` blendet ihn aus. Ohne `bodies[].auraColor` wirkungslos                                                                                                                                                                                 |
| `bodies[].auraHorizon` | nein    | float, Grad                          | `0`               | Wenn gesetzt, wird der Schein mit der Höhe des Körpers schwächer, wie `sun.auraHorizon`. `0` lässt den Schein gleich stark                                                                                                                                                                                            |
| `bodies[].lineCount`   | nein    | int, 0 bis 64                        | `0`               | Anzahl dünner Linien, die von dem Körper ausstrahlen, wie `sun.lineCount`. `0` zeichnet keine                                                                                                                                                                                                                         |
| `bodies[].lineStart`   | nein    | float, 0 bis 1000                    | `0.25`            | Wo die Linien beginnen, als Vielfaches von `bodies[].size`, wie `sun.lineStart`                                                                                                                                                                                                                                       |
| `bodies[].lineLength`  | nein    | float, 0 bis 1000                    | `3`               | Wie weit jede Linie über ihren Anfang hinausreicht, als Vielfaches von `bodies[].size`, wie `sun.lineLength`. Am Ende verblasst die Linie zu nichts                                                                                                                                                                   |
| `bodies[].lineWidth`   | nein    | float, 0 bis 10                      | `0.02`            | Volle Breite der Linie als Bruchteil von `bodies[].size`, wie `sun.lineWidth`                                                                                                                                                                                                                                         |
| `bodies[].lineColor`   | nein    | Hex-Farbe                            | `#40C0C0C0`       | Farbe der Linien, wie `sun.lineColor`. 8 Ziffern sind ARGB, 6 Ziffern bedeuten volle Deckkraft                                                                                                                                                                                                                        |
| `stars.count`          | nein    | int                                  | `1500`            | Wie viele Sterne                                                                                                                                                                                                                                                                                                      |
| `stars.size`           | nein    | float                                | `0.15`            | Der kleinste Stern; der größte ist noch zwei Drittel größer                                                                                                                                                                                                                                                           |

### Nebel, Licht, Wolken und Hitze

*dimensionen*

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

`lightSkyColor` und `lightBlockColor` färben die Lightmap, also nimmt jeder beleuchtete Block und Mob die Färbung an. `skyFactor` regelt, wie hell das Tageslicht wirkt, während die Lichtstufe, die der Server für Spawnen und Feldfrüchte zählt, gleich bleibt.

Ohne `cloudLayers` ändert `cloudSpeed` das Tempo der einen Vanilla-Schicht auf `cloudHeight`. Mit `cloudLayers` ist jeder Eintrag eine eigene Schicht, und `cloudHeight`, `cloudSpeed` und `cloudColor` füllen aus, was ein Eintrag weglässt. `renderClouds: false` zeichnet weiterhin keine.

`sunBrightness` und `moonBrightness` blenden Sonne und Mond zusätzlich zum Vanilla-Ausblenden bei Regen aus, im Vanilla-Himmel wie in einem eigenen aus [Der Himmelsrenderer](#der-himmelsrenderer).

Mit `fogDimsSky` kann dichter Nebel den Himmel verdecken. Sonne, Mond, Körper und Sterne von [eigenem Himmel](#der-himmelsrenderer), die [Skybox und das Polarlicht](#skybox-polarlicht-und-regenbogen) verblassen um `fogDimsSky` mal der gerade wirksamen Nebeldichte, auch die eines [Zeitfensters](#der-block-time), und die Skybox nimmt beim Verblassen die Nebelfarbe an. Der Regenbogen verblasst nicht mit.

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

| Schlüssel            | Pflicht | Wert                        | Standard                         | Was er macht                                                                                                         |
| -------------------- | ------- | --------------------------- | -------------------------------- | -------------------------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | nein    | Text                        | `full`                           | `full`, `block` oder `moon`, wie oben                                                                                |
| `darkness.moonLight` | nein    | Liste mit 5 floats, 0 bis 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | Im Modus `moon` das nächtliche Himmelslicht bei 0, 25, 50, 75 und 100 % Mond                                         |
| `darkness.grayNight` | nein    | boolean                     | `false`                          | `true`: graues nächtliches Himmelslicht im Modus `block` und `moon`. `false`: das Himmelslicht ist nachts nicht grau |
| `darkness.endGlow`   | nein    | boolean                     | `true`                           | `true`: Behält im End das gleichmäßige Leuchten. `false`: Nimmt es weg                                               |
| `darkness.gamma`     | nein    | float, 0 bis 1              | keiner                           | Legt die Helligkeitseinstellung in dieser Dimension fest                                                             |

### Schnee, Flüssigkeiten, Sterne und Blitze

*dimensionen*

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
    "birchTint": "#C0D060",
    "tintMode": "multiply"
  }
}
```

`birchTint` multipliziert die Farbe von Birkenlaub für sich allein. Fehlt der Schlüssel, nimmt Birkenlaub wie alles andere Laub `foliageTint`.

`grassTint` multipliziert die Farbe von Gras, hohem Gras, Farnen und Zuckerrohr, `foliageTint` die von Laub und Ranken. Mit dem Standardwert von `tintMode` scheint die eigene Farbe des Bioms weiter durch, und beide Schlüssel funktionieren im `sky` einer Umgebung, womit eine Jahreszeit die Pflanzen verändert. Gegenstände in der Hand und in Menüs behalten ihre Farben.

`tintMode` legt fest, wie `grassTint`, `foliageTint` und `birchTint` mit der eigenen Farbe der Pflanze zusammenkommen. `multiply`, der Standard, multipliziert sie, sodass die Farbe des Bioms weiterhin durchscheint. `overlay` behält Hell und Dunkel des Bioms bei, zieht es aber zur Tönung hin, und ein mittleres Grau `#808080` lässt es etwa unverändert. `absolute` malt die Tönungsfarbe selbst in jedem Biom, abgesehen von der Schattierung der Textur; Birken- und Fichtenlaub, das Vanilla in einer festen Farbe zeichnet, nehmen sie ebenfalls an, sodass ein absolutes `birchTint` dem Birkenlaub eine eigene Farbe gibt. Eine ausgelassene Tönung behält in jedem Modus die eigene Farbe der Pflanze bei.

`snowColor` färbt Schneeschichten und Schneeblöcke am Boden. Die eigene `snowColor` eines Bioms geht der der Dimension vor, und an Biomgrenzen gehen die Farben ineinander über wie beim Gras.

`waterFogColor` und `lavaFogColor` ersetzen die Nebelfarbe, die die Kamera unter Wasser oder in Lava sieht. Nacht, Tiefe und Nachtsicht dunkeln sie weiterhin ab oder hellen sie auf, wie bei der Vanilla-Farbe.

`starColor` färbt die Sterne, im Vanilla-Himmel wie in einem eigenen aus [Der Himmelsrenderer](#der-himmelsrenderer). `starTwinkle` lässt sie funkeln: Die Sterne bilden acht Gruppen, die jede in ihrem eigenen Takt dunkler und wieder heller werden, und der Wert gibt an, wie weit sie abdunkeln; bei `1` verschwindet eine Gruppe an ihrem Tiefpunkt ganz.

`lightningColor` färbt Blitze.

| Schlüssel        | Pflicht | Wert                                  | Standard      | Was er macht                                                                                                         |
| ---------------- | ------- | ------------------------------------- | ------------- | -------------------------------------------------------------------------------------------------------------------- |
| `snowColor`      | nein    | Hex-Farbe                             | weiß          | Färbung von Schneeschichten und Schneeblöcken                                                                        |
| `waterFogColor`  | nein    | Hex-Farbe                             | `050533`      | Nebelfarbe unter Wasser                                                                                              |
| `lavaFogColor`   | nein    | Hex-Farbe                             | `991A00`      | Nebelfarbe in Lava                                                                                                   |
| `starColor`      | nein    | Hex-Farbe                             | weiß          | Färbung der Sterne                                                                                                   |
| `starTwinkle`    | nein    | float, 0 bis 1                        | `0.0`         | Wie weit die Sterne beim Funkeln abdunkeln. `0` lässt sie ruhig leuchten                                             |
| `grassTint`      | nein    | Hex-Farbe                             | weiß          | Färbt Gras, hohes Gras, Farne und Zuckerrohr, je nach `tintMode`                                                     |
| `foliageTint`    | nein    | Hex-Farbe                             | weiß          | Färbt Laub und Ranken, je nach `tintMode`                                                                            |
| `birchTint`      | nein    | Hex-Farbe                             | `foliageTint` | Färbt Birkenlaub, je nach `tintMode`                                                                                 |
| `tintMode`       | nein    | `multiply`, `overlay` oder `absolute` | `multiply`    | Wie die drei Pflanzenfarbtöne auf die eigene Farbe der Pflanze treffen: multipliziert, überlagert oder sie ersetzend |
| `lightningColor` | nein    | Hex-Farbe                             | `737380`      | Färbung der Blitze                                                                                                   |

### Skybox, Polarlicht und Regenbogen

*dimensionen*

Auch diese Schlüssel stehen im Block `sky` und werden ebenfalls nur auf dem Client gezeichnet.

```json
{
  "sky": {
    "skybox": {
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

`skybox.yaw` dreht die Skybox von oben gesehen im Uhrzeigersinn, `skybox.pitch` kippt sie um die Ost-West-Achse und `skybox.roll` um die Nord-Süd-Achse, und `skybox.spin` dreht sie weiter um ihren eigenen Pol, nach `pitch` und `roll`, in Grad pro Sekunde Spielzeit; positiv dreht sie von oben gesehen im Uhrzeigersinn, wie `yaw`. Mit `skybox.followsTime` läuft sie im Lauf des Tages mit den Sternen um. `aurora.yaw` dreht die Vorhänge von oben gesehen im Uhrzeigersinn. Regenbogen, Morgenröte und Sterne drehen sich nicht.

Ein einziges Bild, das statt der sechs Seiten um den ganzen Himmel gelegt wird:

```json
{
  "sky": {
    "skybox": {
      "panorama": "mypack:textures/sky/panorama.png"
    }
  }
}
```

`skybox` malt eigene Bilder an den Himmel, hinter das Morgenrot, die Sonne, den Mond und die Sterne. Gib alle sechs Seiten eines Würfels als vollständige Texturpfade an, so angeordnet wie der aufgeklappte Würfel: `up` grenzt an die Oberkante von `north`, `down` an ihre Unterkante, `west` liegt links davon und `east` rechts, `south` folgt hinter `east`. Oder gib stattdessen nur `panorama` an, ein Bild im Format 2:1, das um den ganzen Himmel gelegt wird: Sein linker Rand zeigt nach Norden, von dort läuft es im Uhrzeigersinn über Osten, Süden und Westen, die oberste Zeile liegt senkrecht oben und die unterste senkrecht unten. Eine Skybox, der eine Seite fehlt und die kein Panorama hat, wird weggelassen, mit einem Fehler im Log.

`aurora` hängt nachts leuchtende Vorhänge tief über den Nordhimmel. Sie wogen langsam, blenden ein, wenn die Sonne untergeht, und sind bei Tag und bei Regen verschwunden. `color` ist die Farbe an ihrem Fuß, `topColor` die, in die sie oben verblassen.

`rainbow` zeigt einen Regenbogen gegenüber der Sonne, sobald der Regen am Tag aufhört. Er verblasst in den zwei Minuten nach dem Regen, und ein neuer Schauer löscht ihn.

Skybox, Polarlicht und Regenbogen können je auf die Forschung warten, wie ein [Körper](#der-himmelsrenderer) es kann. Setze `gate` auf den Namen eines [Tores](06-the-world-2.md#tore), dann zeigt sich der Eintrag nur, wenn dieses Tor für den Spieler geöffnet ist. Für den Regenbogen schreibe ein Objekt anstelle von `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Kein Vanilla-Schlüssel gibt einer Dimension eigene Himmelsbilder, ein Polarlicht oder einen Regenbogen, deshalb wirken diese Schlüssel in jeder Version gleich.

| Schlüssel            | Pflicht | Wert                                 | Standard | Was er macht                                                                                                                                                                                           |
| -------------------- | ------- | ------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `skybox.<face>`      | nein    | Texturpfad                           | keiner   | Eine Würfelseite: `up`, `down`, `north`, `east`, `south` oder `west`. Alle sechs angeben                                                                                                               |
| `skybox.panorama`    | nein    | Texturpfad                           | keiner   | Ein Bild, das um den ganzen Himmel gelegt wird, anstelle der Seiten                                                                                                                                    |
| `skybox.yaw`         | nein    | float, Grad                          | `0`      | Dreht die Skybox von oben gesehen im Uhrzeigersinn                                                                                                                                                     |
| `skybox.pitch`       | nein    | float, Grad                          | `0`      | Kippt die Skybox um die Ost-West-Achse                                                                                                                                                                 |
| `skybox.roll`        | nein    | float, Grad                          | `0`      | Kippt die Skybox um die Nord-Süd-Achse                                                                                                                                                                 |
| `skybox.spin`        | nein    | float, Grad pro Sekunde              | `0`      | Dreht die Skybox weiter um ihren eigenen Pol, nach `pitch` und `roll`                                                                                                                                  |
| `skybox.flip`        | nein    | `horizontal`, `vertical` oder `both` | keine    | Spiegelt die ganze Skybox ebenso: `horizontal` von links nach rechts, `vertical` von oben nach unten, `both` in beide Richtungen. Jeder andere Wert gibt eine Warnung aus und zeichnet ohne Spiegelung |
| `skybox.followsTime` | nein    | boolean                              | `false`  | `true`: Die Skybox dreht sich im Lauf des Tages mit den Sternen mit. `false`: Sie tut es nicht                                                                                                         |
| `aurora.color`       | nein    | Hex-Farbe                            | `40FF90` | Farbe am Fuß der Vorhänge                                                                                                                                                                              |
| `aurora.topColor`    | nein    | Hex-Farbe                            | `8040FF` | Farbe oben, wo die Vorhänge verblassen                                                                                                                                                                 |
| `aurora.yaw`         | nein    | float, Grad                          | `0`      | Dreht die Vorhänge von oben gesehen im Uhrzeigersinn. `0` ist Norden                                                                                                                                   |
| `rainbow`            | nein    | boolean oder Objekt                  | `false`  | `true` oder ein Objekt: nach dem Regen einen Regenbogen zeigen. `false`: kein Regenbogen                                                                                                               |
| `skybox.gate`        | nein    | Torname                              | keiner   | Verbirgt die Skybox für jeden Spieler, bis dieses Tor für ihn geöffnet ist. Ein Name, den kein Tor hat, zeigt sie und schreibt einen Fehler ins Log                                                    |
| `aurora.gate`        | nein    | Torname                              | keiner   | Dasselbe für das Polarlicht                                                                                                                                                                            |
| `rainbow.gate`       | nein    | Torname                              | keiner   | Dasselbe für den Regenbogen                                                                                                                                                                            |

### Der Block `physics`

*dimensionen*

| Schlüssel      | Pflicht | Wert          | Standard        | Was er macht                                                                   |
| -------------- | ------- | ------------- | --------------- | ------------------------------------------------------------------------------ |
| `gravity`      | nein    | float, über 0 | `1.0`           | Fallbeschleunigung hier, als Multiplikator von Vanilla. `0.17` ist mondähnlich |
| `fallDamage`   | nein    | float, über 0 | `1.0`           | Fallschaden hier, als Multiplikator                                            |
| `arrowGravity` | nein    | float, über 0 | folgt `gravity` | Wie schnell Pfeile hier sinken, als Multiplikator                              |

Das sind dieselben Multiplikatoren wie in der [Weltphysik](11-reference.md#weltphysik), nur an der Dimension gesetzt. Eine Zeile `dimension=value` einer Weltvorlage für diese Dimension gewinnt weiterhin; ein bloßer Wert der Weltvorlage gilt nur für Dimensionen, die selbst nichts setzen. Auf einem [Galacticraft-Himmelskörper](#galacticraft-himmelskörper) wendet Galacticraft sie an.

### Dunkelheitsschaden

*dimensionen*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05, "immunity": "minecraft:night_vision", "immuneItems": [ "mypack:miner_helmet", "#itemLamp" ], "immuneTeams": [ "miners" ] }
}
```

Ein Spieler, der dort steht, wo das Licht bei `brightness` oder darunter liegt, nimmt alle `interval` Ticks `damage` Schaden. Spieler im Kreativ- oder Zuschauermodus bleiben verschont, und ebenso alle, wenn der Grue-Mod installiert ist. Grue jagt dann stattdessen im Dunkeln; trage die ID der Dimension in Grues eigene Dimensionsliste ein. `brightness` ist das Licht, in dem der Spieler steht, von 0 bis 1: Bei `ambientLight` auf `0` heißt `0.05` ungefähr Lichtstufe 2 oder darunter. Der Schaden ignoriert Rüstung, und allein der Server rechnet ihn aus, daher trifft er auch Spieler ohne den Mod.

| Schlüssel                | Pflicht | Wert                           | Standard | Was er macht                                                                                                                                                                                         |
| ------------------------ | ------- | ------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | nein    | float, über 0                  | `2.0`    | Lebenspunkte, die pro Treffer abgehen. `2.0` ist ein Herz                                                                                                                                            |
| `darkDamage.interval`    | nein    | int, Ticks, 1 oder mehr        | `100`    | Ticks zwischen zwei Treffern. `100` sind 5 Sekunden                                                                                                                                                  |
| `darkDamage.brightness`  | nein    | float, 0 bis 1                 | `0.05`   | Trifft bei diesem Licht oder dunkler                                                                                                                                                                 |
| `darkDamage.immunity`    | nein    | Trankname                      | keiner   | Ein Spieler mit diesem Effekt nimmt keinen Dunkelheitsschaden. Entspricht `immunity` bei der [Exposition](05-creatures-and-hazards-2.md#expositionen)                                                |
| `darkDamage.immuneItems` | nein    | Liste von Gegenstandsnamen     | keiner   | Ein Spieler, der einen dieser Gegenstände trägt oder in der Hand hält (Rüstungsplätze, beide Hände und die Baubles-Plätze), nimmt keinen Dunkelheitsschaden. Ein Name darf auch `#ore` oder `*` sein |
| `darkDamage.immuneTeams` | nein    | Liste von Scoreboard-Teamnamen | keiner   | Mitglieder dieser Teams nehmen keinen Dunkelheitsschaden                                                                                                                                             |

### Himmelsereignisse

*dimensionen*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "fireworksSpark" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma", "trail": "flame",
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

Ein Meteor ist ein fallender Block, der herabstürzt und einschlägt: Er explodiert, hinterlässt eine Struktur und kann Kreaturen mitbringen. Er landet innerhalb von `radius` Blöcken um den Spieler, für den der Wurf gemacht wurde. Liegt diese Stelle außerhalb geladenen Landes, wartet der Meteor und schlägt das erste Mal ein, wenn die Stelle geladen wird; daher landen Meteore auch dort, wo niemand ist. `locateAs` macht jeden Meteor mit `/locate <name>` auffindbar, auch die wartenden. `keepOff` verhindert, dass ein zweiter Meteor in der Nähe eines kürzlichen landet. In den ersten `graceDays` Tagen der Welt fallen keine Meteore. Ein Meteor, der in der Luft ist, wenn der Server stoppt oder sein Gebiet entladen wird, wird mit der Welt gespeichert und fällt mit seiner Spur weiter, sobald das Gebiet wieder geladen ist; was er beim Einschlag tut, wird beim Wurf entschieden. Meteore sind gewöhnliche fallende Blöcke, Partikel, Explosionen und Chat-Text, daher sehen sie auch Spieler ohne den Mod, solange `block` ein Vanilla-Block ist.

| Schlüssel                           | Pflicht | Wert                                                  | Standard             | Was er macht                                                                                                                                                               |
| ----------------------------------- | ------- | ----------------------------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | ja      | `star`, `meteor`                                      | keiner               | Die Art des Ereignisses. Einträge anderer Art werden ignoriert                                                                                                             |
| `skyEvents[].item`                  | ja      | Gegenstands-ID                                        | keiner               | Der Gegenstand, der fällt. Nur bei Sternen                                                                                                                                 |
| `skyEvents[].chance`                | nein    | float, 0 bis 1, oder { "day": float, "night": float } | `0.3`                | Chance je Spieler bei jedem Wurf. `1` heißt jedes Mal. Die Objektform legt eine Chance für den Tag und eine für die Nacht fest                                             |
| `skyEvents[].per`                   | nein    | `player_minute`                                       | `player_minute`      | Wie oft die Chance gewürfelt wird: einmal pro Minute für jeden Spieler                                                                                                     |
| `skyEvents[].night`                 | nein    | true oder false                                       | `false`              | `true` lässt das Ereignis nur nachts geschehen (Tageschance 0)                                                                                                             |
| `skyEvents[].height`                | nein    | `[min, max]`, 1 bis 256                               | `[32, 64]`           | Blöcke über dem Spieler, wo ein Stern erscheint, oder über dem Boden, wo ein Meteor erscheint                                                                              |
| `skyEvents[].sound`                 | nein    | Sound-ID                                              | keiner               | Sound, der in der Nähe des Spielers gespielt wird, wenn ein Stern fällt, oder dort, wo ein Meteor einschlägt                                                               |
| `skyEvents[].trail`                 | nein    | Partikelname                                          | keiner               | Partikel, die entlang des Falls zurückbleiben, etwa `fireworksSpark`                                                                                                       |
| `skyEvents[].lightBlock`            | nein    | Block-ID                                              | keiner               | Nur bei Sternen. Ein Block, der als Licht in die Luftzelle gesetzt wird, in der ein gefallener Stern liegt oder fällt, und entfernt wird, wenn er weiterzieht oder weg ist |
| `skyEvents[].afterVisit.dimension`  | nein    | Dimensionsname oder ID                                | keiner               | Sobald ein Spieler diese Dimension besucht hat, ersetzt `afterVisit.chance` die `chance`. Pflicht, wenn `afterVisit` angegeben ist                                         |
| `skyEvents[].afterVisit.chance`     | nein    | float, 0 bis 1, oder { "day": float, "night": float } | Wert des Ereignisses | Die Chance nach dem Besuch. `night` auf `true` am Ereignis setzt den Tageswert weiterhin auf null                                                                          |
| `skyEvents[].graceDays`             | nein    | ganze Zahl, 0 oder mehr                               | `0`                  | Nur Meteore. Tage am Anfang der Welt, an denen kein Meteor fällt                                                                                                           |
| `skyEvents[].radius`                | nein    | ganze Zahl, 0 bis 100000                              | `128`                | Nur Meteore. Blöcke vom Spieler entfernt, wo der Meteor landen darf                                                                                                        |
| `skyEvents[].block`                 | nein    | Block-ID                                              | `minecraft:magma`    | Nur Meteore. Der Block, der fällt                                                                                                                                          |
| `skyEvents[].keepOff.chunks`        | nein    | ganze Zahl                                            | `0`                  | Nur Meteore. Innerhalb dieser Anzahl Chunks um diesen herum landet kein anderer Meteor. `0` heißt aus                                                                      |
| `skyEvents[].keepOff.ticks`         | nein    | ganze Zahl                                            | `0`                  | Nur Meteore. Wie lange `keepOff.chunks` gilt, in Ticks                                                                                                                     |
| `skyEvents[].structures`            | nein    | Liste von Objekten                                    | keiner               | Nur Meteore. Strukturen, die beim Einschlag zurückbleiben, eine nach Gewicht gewählt und auf den Einschlagpunkt zentriert                                                  |
| `skyEvents[].structures[].template` | ja      | Strukturvorlagen-ID                                   | keiner               | Die Struktur                                                                                                                                                               |
| `skyEvents[].structures[].weight`   | nein    | ganze Zahl, 1 oder mehr                               | `1`                  | Wie wahrscheinlich sie gewählt wird                                                                                                                                        |
| `skyEvents[].explosion`             | nein    | float, 0 bis 16                                       | `0`                  | Nur Meteore. Stärke der Explosion am Einschlag (TNT ist 4). `0` heißt keine                                                                                                |
| `skyEvents[].summons`               | nein    | Liste von Objekten                                    | keiner               | Nur Meteore. Kreaturen, die am Einschlag erscheinen                                                                                                                        |
| `skyEvents[].summons[].entity`      | ja      | Entitäts-ID                                           | keiner               | Die Kreatur                                                                                                                                                                |
| `skyEvents[].summons[].min`         | nein    | ganze Zahl, 0 bis 64                                  | `1`                  | Mindestens so viele erscheinen                                                                                                                                             |
| `skyEvents[].summons[].max`         | nein    | ganze Zahl, 0 bis 64                                  | `min`                | Höchstens so viele erscheinen                                                                                                                                              |
| `skyEvents[].message`               | nein    | Text                                                  | keiner               | Nur Meteore. Chatzeile, die beim Einschlag an jeden Spieler in der Dimension geschickt wird                                                                                |
| `skyEvents[].locateAs`              | nein    | Name                                                  | keiner               | Nur Meteore. Name, unter dem `/locate` den Meteor findet                                                                                                                   |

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

`windows` ändert für einen Teil jedes Tages ein paar Schlüssel von `sky` und `weather`: hier Nebel in der Nacht, leichterer Nebel und eine dunstig rote Sonne um die Morgendämmerung und Regen nur nachts. `from` und `to` sind Tageszeiten auf der üblichen Skala von 24000 Ticks, auf der 0 der Sonnenaufgang ist, 6000 Mittag, 12000 Sonnenuntergang und 18000 Mitternacht; sie dehnen sich mit `dayLength`, 13000 liegt also immer kurz nach Sonnenuntergang. Ein Fenster, dessen `from` größer als sein `to` ist, läuft über Mitternacht hinaus. Wo sich Fenster überschneiden, zählt das erste in der Liste. Mit `fixedTime` bewegt sich die Tageszeit nie, ein Fenster gilt also entweder immer oder nie.

Änderungen an Nebel und Sonne blenden beim Beginn und Ende eines Fensters innerhalb von ein, zwei Sekunden über. Außerhalb aller Fenster gelten die eigenen Schlüssel der Dimension.

| Schlüssel                         | Pflicht | Wert                    | Standard          | Was er macht                                                                                                                                             |
| --------------------------------- | ------- | ----------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dayLength`                       | nein    | int, Ticks              | `24000`           | Wie lange hier ein Tag mit Nacht dauert. Die Mondphase wechselt weiterhin alle 24000 Ticks                                                               |
| `windows[].from`                  | ja      | int, 0 bis 24000        |                   | Tageszeit, zu der das Fenster beginnt                                                                                                                    |
| `windows[].to`                    | ja      | int, 0 bis 24000        |                   | Tageszeit, zu der es endet                                                                                                                               |
| `windows[].sky.fogDensity`        | nein    | float, 0 bis 1          | die der Dimension | [`fogDensity`](#der-block-sky) während des Fensters                                                                                                      |
| `windows[].sky.fogColor`          | nein    | Hex-Farbe oder `sample` | die der Dimension | [`fogColor`](#der-block-sky) während des Fensters                                                                                                        |
| `windows[].sky.sun.color`         | nein    | Hex-Farbe               | die der Dimension | [`sun.color`](#der-himmelsrenderer) während des Fensters                                                                                                 |
| `windows[].sky.sun.auraColor`     | nein    | Hex-Farbe               | die der Dimension | [`sun.auraColor`](#der-himmelsrenderer) während des Fensters                                                                                             |
| `windows[].weather.precipitation` | nein    | `false`                 | die der Dimension | `false`: Regen und Stürme klingen ab und bleiben für die Dauer des Fensters aus                                                                          |
| `windows[].weather.alwaysRain`    | nein    | boolean                 | die der Dimension | `true`: [`alwaysRain`](#der-block-weather) ist während des Fensters `true`. `false`: [`alwaysRain`](#der-block-weather) ist während des Fensters `false` |

Jeder andere Schlüssel in einem Fenster wird mit einem Fehler im Log ignoriert, ebenso `precipitation: true` oder `alwaysRain: true` in einer Dimension, deren `precipitation` `false` ist.

### Der Block `weather`

*dimensionen*

| Schlüssel               | Pflicht | Wert                    | Standard                 | Was er macht                                                                                                                                                                                                                                             |
| ----------------------- | ------- | ----------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | nein    | boolean                 | `true`                   | `true`: Das Wetter läuft wie der Zyklus es vorgibt. `false`: Hier regnet, schneit und stürmt es nie                                                                                                                                                      |
| `lightning`             | nein    | boolean                 | `true`                   | `true`: Regen und Gewitter kommen mit Blitzen. `false`: Regen und Gewitter kommen ohne Blitze                                                                                                                                                            |
| `snow`                  | nein    | boolean                 | `true`                   | `true`: Schnee bleibt liegen. `false`: Schnee bleibt nie liegen                                                                                                                                                                                          |
| `freeze`                | nein    | boolean                 | `true`                   | `true`: Wasser friert in kalten Gegenden zu. `false`: Wasser friert nie zu                                                                                                                                                                               |
| `alwaysRain`            | nein    | boolean                 | `false`                  | `true`: es regnet hier ständig ohne trockene Pausen, vor jedem `cycle`. `false`: der `cycle` bestimmt das Wetter wie üblich. Mit `precipitation` auf `false` entfällt es                                                                                 |
| `cycle.rainTicks`       | nein    | int oder `[min, max]`   | `[1000, 4600]`           | Wie lange ein Schauer dauert                                                                                                                                                                                                                             |
| `cycle.clearTicks`      | nein    | int oder `[min, max]`   | `[1000, 3000]`           | Wie lange es zwischen zwei Schauern trocken bleibt                                                                                                                                                                                                       |
| `cycle.maxStrength`     | nein    | float, über 0 bis 1     | `0.6`                    | Wie stark ein Schauer höchstens wird. Jeder Schauer pendelt zwischen einem Viertel davon und dem vollen Wert. Bei einem Gewitter ignoriert der Regen diesen Wert und steigt auf volle Stärke an                                                          |
| `cycle.thunderTicks`    | nein    | int oder `[min, max]`   | keiner                   | Wie lange ein Gewitter dauert. Ohne diesen Wert gibt es in diesem Zyklus nie ein Gewitter                                                                                                                                                                |
| `cycle.calmTicks`       | nein    | int oder `[min, max]`   | `[12000, 180000]`        | Wie lange die Ruhe zwischen zwei Gewittern dauert                                                                                                                                                                                                        |
| `cycle.thunderStrength` | nein    | float, über 0 bis 1     | `1`                      | Wie dunkel ein Gewitter wird. Blitze schlagen erst über `0.9` ein                                                                                                                                                                                        |
| `rain.particle`         | nein    | Partikelname            | `droplet`                | Was dort spritzt, wo Regen aufkommt                                                                                                                                                                                                                      |
| `rain.sound`            | nein    | Soundname               | `minecraft:weather.rain` | Das Geräusch des Regens                                                                                                                                                                                                                                  |
| `rain.volume`           | nein    | float                   | `0.2`                    | Seine Lautstärke, halbiert, wenn der Regen über dir fällt                                                                                                                                                                                                |
| `rain.interval`         | nein    | int                     | `3`                      | Wie selten das Geräusch spielt; höher ist seltener, `0` spielt es bei jeder Gelegenheit                                                                                                                                                                  |
| `rain.color`            | nein    | Hex-Farbe               | `#FFFFFF`                | Färbung des fallenden Regens                                                                                                                                                                                                                             |
| `rain.snowColor`        | nein    | Hex-Farbe               | `#FFFFFF`                | Färbung des fallenden Schnees                                                                                                                                                                                                                            |
| `rain.colorMode`        | nein    | `multiply` oder `solid` | `multiply`               | Wie `rain.color` auf die Regentextur wirkt: `multiply` färbt die graublauen Streifen ein, helle Farben werden dadurch dunkel; `solid` zeichnet die Streifen in `rain.color` und behält Form und Transparenz bei; das Nachtlicht dunkelt sie weiterhin ab |
| `rain.angle`            | nein    | float, 0 bis 180        | `0`                      | Grad gegenüber senkrecht nach unten: `90` weht seitwärts, `180` steigt senkrecht auf. Gezeichnet wird er höchstens 75 Grad geneigt                                                                                                                       |
| `rain.heading`          | nein    | float, Grad             | `0`                      | Wohin er weht: `0` nach Süden, `90` nach Westen, `180` nach Norden, `270` nach Osten                                                                                                                                                                     |
| `rain.splashColor`      | nein    | Hex-Farbe               | ungefärbt                | Färbung der Spritzer, wo Regen auftrifft. Ohne sie bleiben sie ungefärbt                                                                                                                                                                                 |
| `rain.splashUpward`     | nein    | boolean                 | `false`                  | `true`: Aufsteigender Regen (`angle` über `90`) spritzt trotzdem am Boden und spielt sein Geräusch. `false`: Er spritzt nicht und spielt kein Geräusch                                                                                                   |
| `wind.gust`             | nein    | float, 0 bis 90         | `15`                     | Grad, die eine Böe auf ihrem Höhepunkt zu `angle` hinzufügt, nie über die Waagerechte hinaus                                                                                                                                                             |
| `wind.every`            | nein    | int oder `[min, max]`   | `[200, 600]`             | Ticks von einer Böe zur nächsten                                                                                                                                                                                                                         |
| `wind.swing`            | nein    | float, 0 bis 180        | `30`                     | Grad, um die eine Böe `heading` zu einer Seite schwenkt                                                                                                                                                                                                  |

Ein `wind`-Block macht den Regen böig. Hin und wieder neigt ihn eine Böe um bis zu `gust` Grad stärker und schwenkt seine Richtung um bis zu `swing` Grad zur Seite; sie schwillt an und flaut binnen vier Sekunden wieder ab, und die Böen kommen im Abstand von `every` Ticks. Regen und Schnee neigen sich mit, und die Umgebungspartikel der Dimension treiben dorthin, wohin der Regen sich neigt, mit oder ohne Böen. Ein `wind`-Block ohne `rain`-Block gibt dem Regen seine Standardwerte.

Andere Dimensionen teilen sich den Regen der Oberwelt. Ein `cycle` gibt dieser Dimension eigenes Wetter: Schauer kommen und gehen nach den Zeiten oben, egal was die Oberwelt gerade tut. Mit `thunderTicks` gibt es auch Gewitter, nach eigenen Zeiten; trifft ein Gewitter auf einen Schauer, schwillt der Schauer zu voller Stärke an, der Himmel verdunkelt sich, und mit `lightning` auf `true` gesetzt schlagen Blitze ein. `weatherCeiling` in einer [Weltvorlage](#weltvorlagen) begrenzt weiterhin, wie hoch Regen reicht. Ein [Zeitfenster](#der-block-time) mit `precipitation: false` hält den Regen auf den Rest des Tages beschränkt: Ein Schauer, der gerade fällt, klingt binnen weniger Sekunden ab, und das Wetter wartet, bis das Fenster endet; eines mit `alwaysRain` lässt es für seinen Teil des Tages in Strömen regnen.

Ein `rain`-Block ändert, wie Regen und Schnee hier aussehen und klingen, mit oder ohne `cycle`; ohne ihn sehen sie aus und klingen wie in Vanilla. Auf einem Planeten oder Mond von Galacticraft wirkt er genauso.

### Der Block `ambience`

*dimensionen*

| Schlüssel        | Pflicht | Wert                  | Standard         | Was er macht                                                                                                                                                                                                                    |
| ---------------- | ------- | --------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | nein    | Soundname             | keiner           | Musik, die hier statt der üblichen Stücke läuft, auch im Kreativmodus. Beim Ankommen bricht das laufende Stück ab                                                                                                               |
| `musicDelay`     | nein    | int oder `[min, max]` | `[12000, 24000]` | Ticks Stille zwischen zwei Stücken                                                                                                                                                                                              |
| `loopSound`      | nein    | Soundname             | keiner           | Ein Geräusch, das in Schleife läuft, solange du hier bist; es blendet beim Ankommen ein und beim Gehen aus                                                                                                                      |
| `ambientSound`   | nein    | Soundname             | keiner           | Ein Geräusch, das ab und zu spielt, so wie moderne Biome eigene Geräusche ergänzen. Der Server schickt es nur diesem Spieler                                                                                                    |
| `soundChance`    | nein    | 0.0 bis 1.0           | `0.0111`         | Die Chance pro Tick, dass `ambientSound` spielt                                                                                                                                                                                 |
| `particle`       | nein    | Partikelname          | keiner           | Ein Partikel, der um dich herum durch die Luft treibt, einer der Partikelnamen des Spiels wie `depthsuspend`, `townaura`, `reddust` oder `mobSpellAmbient`                                                                      |
| `particleChance` | nein    | 0.0 bis 1.0           | `0.00625`        | Seine Dichte, gezählt wie bei modernen Biomen: Pro Tick werden etwa 667 Stellen im Umkreis von 16 Blöcken und 667 weitere im Umkreis von 32 versucht, und jede, die kein voller Block ist, zeigt den Partikel mit dieser Chance |
| `particleColor`  | nein    | Hex-Farbe             | keiner           | Die Tönung eines Partikels, der eine annimmt: `reddust`, `mobSpell` und `mobSpellAmbient`                                                                                                                                       |

Ein `ambience`-Block gibt der Dimension eigene Musik, eigene Geräusche und treibende Partikel, so wie ein modernes Biom sie hat. Die Grafikeinstellung „Partikel“ dünnt die Partikel aus wie die von Vanilla, und die Höhlengeräusche des Spiels spielen weiter.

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
        "crops": 2.0, "saplings": 2.0, "mushrooms": 2.0, "grass": 2.0, "animals": 2.0, "breeding": 2.0,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#treeSapling": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#blockGlass"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#treeSapling"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["minecraft:wooden_hoe"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": [
        { "entities": ["minecraft:skeleton"], "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:regeneration", "weight": 2 }, { "potion": "minecraft:invisibility" }] } },
        { "entities": ["#monster", "minecraft:zombie"], "except": ["minecraft:husk"], "health": 2.0, "damage": 1.5, "speed": 1.2, "fireImmune": true, "vanish": true, "effects": [{ "potion": "minecraft:resistance", "amplifier": 1 }], "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } },
        { "entities": ["minecraft:wolf"], "targets": ["minecraft:player"] }
      ]
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [{ "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 4.0, "wakeAt": 1000 }
    },
    "eclipse": {
      "rules": { "daylight": 0.0 },
      "spawning": { "minDistance": 16 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow_layer", "minecraft:ice"] } }
    },
    "spring": {
      "rules": { "snow": { "chill": 0.7, "melt": "always", "meltArea": "loaded", "meltChance": 4 }, "thunderSpeed": 2.0 }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    },
    "market": {
      "structures": ["Village", "plot:mypack:smithy"],
      "spawning": { "monsterCap": 0 }
    }
  }
}
```

`environments` gibt der Dimension weitere Erscheinungsbilder, auf die im laufenden Spiel umgeschaltet werden kann. Jede Umgebung ist ein Satz von `sky`- und `ambience`-Schlüsseln, der über die der Dimension gelegt wird: Ein Schlüssel, den sie weglässt, behält den Wert der Dimension, ein Objekt wie `sun` oder `aurora` wird mit dem der Dimension zusammengeführt, und eine Liste wie `cloudLayers` oder `bodies` ersetzt deren Liste. Wer `sun`, `moon`, `bodies` oder `stars` setzt, holt den [Himmelsrenderer](#der-himmelsrenderer) dazu, und `renderSky`, `renderClouds` und `renderWeather` schalten die Vanilla-Darstellung aus und wieder ein. Eine Umgebung kann auch [Zeitfenster `windows`](#der-block-time) mitbringen, die dort, wo sie sich überschneiden, vor denen der Dimension kommen. Sie kann dort `dayLength` nicht ändern: Ein `time.dayLength` in einer Umgebung wird ignoriert, mit einem Fehler im Log, und dafür ist `rules.dayLength` weiter unten der Schlüssel.

`/rdplserver environment <dimension> <name>` schaltet die Dimension auf eine Umgebung um, `default` schaltet sie zurück auf ihr eigenes Aussehen; `/rdplserver environment` listet jede Dimension mit Umgebungen und die, die sie gerade nutzt. Der Befehl braucht Berechtigungsstufe 2, also kann eine Funktion ihn ausführen: `runs` einer [Kartenregel](08-game-modes.md#karten), ein Zug oder eine Runde der Wertung, ein Überfall oder ein Befehlsblock ändern so den Himmel, zu einer Tageszeit, an einem bestimmten Tag, nach einer Spielzeit oder bei jedem anderen Auslöser. Die Dimension ist die Zahl in ihrer `id`. Die aktive Umgebung wird mit der Welt gespeichert und übersteht so einen Neustart; der Server schickt sie jedem Spieler beim Beitreten und allen, sobald sie wechselt. [Zeitfenster](#der-block-time) wirken weiterhin darüber.

Eine Umgebung mit `layered` auf `true` ersetzt nicht die aktive Umgebung der ganzen Dimension, etwa eine Jahreszeit: Sie wird daneben eingeschaltet, wie eine mit `biomes`, und gilt für die ganze Dimension oder ihre `biomes`. Schlüssel, die sie auslässt, kommen aus der Umgebung darunter. Ein Blutmond, der nur eine `skyColor` angibt, behält also den Farbton der Jahreszeit, und einer, der nur `crops` angibt, behält die `saplings` der Jahreszeit. `fade` ist die Zahl der Ticks, über die Nebeldichte, Nebelfarbe und Sonnenfarbe beim Einschalten der Umgebung allmählich ein- und beim Ausschalten allmählich ausgeblendet werden; der Standard `0` ändert sie sofort.

Eine Umgebung mit `biomes` gilt nur in diesen Biomen. `/rdplserver environment <dimension> <name>` schaltet sie zusätzlich zu dem ein, was die ganze Dimension nutzt, und `/rdplserver environment <dimension> <name> off` schaltet sie wieder aus; `off` auf der Umgebung der ganzen Dimension schaltet die Dimension zurück auf ihr eigenes Aussehen. Mehrere können gleichzeitig an sein, und wo sich ihre Biome überschneiden, gewinnt die zuletzt eingeschaltete. Wer in einem ihrer Biome steht, sieht sie; überall sonst sieht die Dimension aus wie zuvor. Jede genutzte Umgebung wird genauso aufgelistet, gespeichert und gesendet.

Eine Umgebung kann auch `structures` nennen, neben oder statt `biomes`, mit denselben Einträgen wie die `structures` einer [Kartenregel](08-game-modes.md#karten): `Village`, `Temple` und die übrigen Spielstrukturen, der eigene Strukturname eines Packs oder `plot:<id>` für einen Dorfplot eines Packs. Sie deckt dann nur die Orte innerhalb einer dieser Strukturen ab, und bei beiden, `biomes` und `structures`, nur die Orte, die beides erfüllen. Das Ergebnis für einen Block wird einmal berechnet und bleibt, bis sich die Dörfer der Welt ändern oder der Server neu startet. Nur die Serverschlüssel (`spawning`, `growth`, `mobs`, `loot`, `trades`, `rules` und `raids`) folgen `structures`; `sky` und `ambience` einer solchen Umgebung werden nicht nach Ort angezeigt, da der Client die Strukturen nicht kennt.

Eine Umgebung kann außerdem einen Block `spawning` tragen, der das natürliche Spawnen in der Dimension verändert, solange sie eingeschaltet ist. Seine Raten- und Obergrenzen-Schlüssel haben die Namen und Bedeutungen aus [Spawnen](09-control-2.md#spawnen) und ersetzen die Werte der Welt und der Biome. `weights` skaliert, wie oft ein genannter Mob gewählt wird: `10` macht ihn zehnmal so wahrscheinlich, `0` hält ihn davon ab, von selbst zu spawnen. Mit `biomes` gilt der Block nur dort, und wo sich Umgebungen überlappen, entscheidet die zuletzt eingeschaltete, wie beim Himmel. Eine Obergrenze zählt die Mobart wie in Vanilla in der ganzen Dimension, hält neue Spawns aber nur dort zurück, wo der Block gilt. Ein Schlüssel, den der Block weglässt, behält den üblichen Wert. Wird die Umgebung ausgeschaltet, endet das alles sofort: Bereits gespawnte Mobs bleiben. Die Raten gelten überall dort, wo die Spawnraten der Welt gelten, einschließlich Spawner-Mobs; die Obergrenzen und Gewichte betreffen nur das natürliche Spawnen, und Eier und Befehle sind nie betroffen.

Eine Umgebung kann außerdem einen Block `growth` tragen, der das Wachstum in der Dimension beschleunigt oder verlangsamt, solange sie eingeschaltet ist. `crops` gilt für Feldfrüchte, Stängel, Kakao, Netherwarzen, Zuckerrohr, Kakteen, Chorusblüten und jede Mod-Pflanze, die über Forges Pflanzenwachstums-Ereignis wächst; `saplings` für Setzlinge, die zu Bäumen heranwachsen; `animals` dafür, wie schnell Jungtiere erwachsen werden; `breeding` dafür, wie bald Tiere, die sich gepaart haben, wieder paarungsbereit sind, und bei `0` bekommen gefütterte Tiere keinen Nachwuchs mehr. Jeder Wert ist ein Faktor von `0` bis `100`: `1` ist die übliche Geschwindigkeit, `0.5` die Hälfte, `2` das Doppelte und `0` hält es an. Über 1 bekommt eine Pflanze jedes Mal, wenn das Spiel sie zum Wachsen auswählt, zusätzliche Wachstumschancen, sodass Licht, Boden und Wasser weiterhin zählen. Knochenmehl, Füttern und Befehle sind nie betroffen. Mit `biomes` gilt der Block nur dort, und wo sich Umgebungen überlappen, entscheidet die zuletzt eingeschaltete, wie beim Himmel. Ein Schlüssel, den der Block weglässt, behält die übliche Geschwindigkeit. Wird die Umgebung ausgeschaltet, gilt sofort wieder die übliche Geschwindigkeit; was schon gewachsen ist, bleibt.

Innerhalb von `growth` legt `byBlock` die Geschwindigkeit für einen einzelnen Nutzpflanzen- oder Setzlingsblock oder für eine Gruppe fest, anstelle des Werts von `crops` oder `saplings`: eine Block-ID wie `minecraft:wheat` oder `#Name` für einen Ore-Dictionary-Namen wie `#treeSapling`, dazu eine Zahl von `0` bis `100`. Eine Block-ID hat Vorrang vor einem `#Namen`, und passen zwei `#Namen`, gewinnt der zuerst geschriebene. Ein `#Name` wird erst beim ersten Gebrauch nachgeschlagen und trifft die Blöcke der Gegenstände dieses Ore-Dictionary-Eintrags; der Name eines Samens, etwa `#cropWheat`, erreicht die Pflanze, die er pflanzt. `tooltip` zeigt die Geschwindigkeit auf einem Samen, einem Setzling oder dem Gegenstand einer Nutzpflanze: `here` gibt sie für die Umgebung an, in der der Halter steht, `year` ergänzt eine Zeile für jede Jahreszeit der Dimension, und `off`, der Standard, zeigt nichts. `waiver` hebt die Geschwindigkeit für Pflanzen an, über denen ein aufgeführter Block liegt, etwa Glas über einer Winterpflanze: Liegt einer der `blocks` höchstens `within` Blöcke senkrecht über der Pflanze, wächst sie für die genannten `kinds` mit `scale` statt mit der Geschwindigkeit der Umgebung. Mit `clear` darf kein Block zwischen Pflanze und aufgeführtem Block voll undurchsichtig sein, sodass ein Dach aus Steinplatten dazwischen die Ausnahme beendet. Tiere und Zucht nutzen `byBlock` und `waiver` nie.

`water` lässt die Pflanzen, die es erfasst, eine aufgeführte Flüssigkeit in der Nähe brauchen. Ohne `blocks` erfasst es jede Nutzpflanze und jeden Stängelblock, auch Nutzpflanzen aus Packs, und jeden Setzlingsblock, auch Setzlinge aus Packs; Kaktus, Zuckerrohr, Netherwarze, Chorusblüte, Kakao und Pflanzen anderer Mods werden nur erfasst, wenn `blocks` sie nennt, und `except` nimmt Blöcke wieder heraus. Eine Pflanze gilt als bewässert, wenn ein Block einer der `fluids` innerhalb von `within` Blöcken seitlich und bis `height` Lagen darüber oder darunter liegt. Gesucht wird nach dem Forge-Namen der Flüssigkeit, sodass `mymod:molten` die Flüssigkeit `molten` sucht; fließendes Wasser zählt als seine Quelle, und `flowing: false` zählt nur Quellblöcke. `shape` ist `box` oder `diamond`. Solange kein Wasser gefunden wird, wird die Geschwindigkeit der Pflanze aus der Umgebung, `byBlock` oder `waiver` mit `scale` multipliziert: der Standard `0` stoppt sie, `0.25` lässt sie mit einem Viertel wachsen. Mit `farmland` zählt bewässerter Ackerboden unter der Pflanze als Wasser, mit `rain` zählt Regen, der auf die Pflanze fällt; ist `waiver` auf `true` gesetzt, braucht eine Pflanze, für die das `waiver` der Umgebung gilt, kein Wasser. Ist `bonemeal` auf `true` gesetzt, wird Knochenmehl auf einer erfassten Pflanze ohne Wasser abgelehnt und nicht verbraucht. Ist `breaks` auf `true` gesetzt, fällt eine erfasste Pflanze ohne Wasser beim nächsten Wachstumsversuch ab und lässt ihre Beute fallen, statt nur nicht zu wachsen. Pflanzen in nicht geladenen Bereichen werden nie gebremst oder zerstört. RDPL macht Vanilla-Nutzpflanzen nie wasserführend, daher zählt eine Pflanze, die in Wasser steht, nicht als Schlüssel. Dynamic-Trees-Setzlinge wachsen nach eigenem Code, daher ändert `water` ihr Wachstum nie und `breaks` zerstört sie nie; einer, der in `blocks` steht, wird nur von `bonemeal` betroffen. Ist `tooltip` auf `true` gesetzt, zeigt ein gehaltenes Samenkorn oder ein Setzling, ob dort Wasser gefunden wird, wo der Halter steht.

Innerhalb von `growth` lässt `sneak` das Schleichen eines Spielers die Pflanzen um ihn herum wachsen. Jedes Mal, wenn ein Spieler am Boden zu schleichen beginnt, hat jede Pflanze innerhalb von `radius` Blöcken seitlich und `height` Blöcken nach oben oder unten die Chance `chance` zu wachsen, höchstens so viele Pflanzen wie `most`, die nächsten zuerst. Mit `mode` `bonemeal` wächst eine Pflanze, als hätte sie Knochenmehl bekommen, unabhängig vom Licht; mit `tick` erhält sie `ticks` Zufallsticks (standardmäßig einen), die weiterhin dem Licht und den übrigen Wachstumsregeln folgen und sie deshalb meist weniger weit bringen. Mit `mode` `auto` wächst eine Pflanze, die Knochenmehl annimmt, auf diese Weise, und jede andere Pflanze, die zufällig tickt (Zuckerrohr, Kaktus, ein reifer Stängel), bekommt `ticks` Zufallsticks, bis zu 16, was auch der Anzahl der Zufallsticks im Modus `tick` entspricht. Ohne `blocks` sind die Pflanzen Feldfrüchte, Stängel, Kakao, Netherwarzen und Setzlinge (Dynamic-Trees-Setzlinge eingeschlossen); `blocks` ersetzt das durch eine Liste von Block-IDs oder `#Name` (ein Name aus dem Ore Dictionary wie `#treeSapling`), und `except` führt Blöcke auf, die nie wachsen, auch wenn `blocks` oder der Standard sie erfassen würden. Eine Pflanze, deren Wachstumsgeschwindigkeit in dieser Umgebung `0` ist, über `crops`, `saplings`, `byBlock` oder einen `waiver`, wächst durch Schleichen nicht; andere Geschwindigkeiten ändern daran nichts. `hunger` legt fest, wie viele Nahrungspunkte jedes Schleichen kostet, das etwas wachsen lässt; sie werden direkt von der Nahrungsanzeige abgezogen, und ein Schleichen wird ignoriert, solange die Nahrung des Spielers darunter liegt; Kreativspieler zahlen nichts. `cooldown` ist die kleinste Zahl von Ticks zwischen zwei zählenden Schleichvorgängen eines Spielers, sodass das Halten der Taste oder schnelles Antippen nichts zusätzlich wachsen lässt. `particles` zeigt das Knochenmehl-Funkeln an jeder gewachsenen Pflanze, `sound` fügt einen Grasklang hinzu (1.12.2 hat keinen Knochenmehl-Klang), und `gameModes` begrenzt, welche Spielmodi zählen; Zuschauer zählen nie. `items` lässt ein Schleichen nur zählen, während der Spieler einen passenden Gegenstand in einer Hand hält, `equipment` nur, während jeder aufgeführte Slot einen Treffer enthält, und `enchantment` verlangt zusätzlich, dass jeder dieser Gegenstände diese Verzauberung trägt; `damage` zieht für jede gewachsene Pflanze so viel Haltbarkeit von jedem dieser Gegenstände ab, und die Gegenstände eines Kreativspielers verlieren nichts. `grass` erlaubt einem Spieler, der einen Grasblock in der Nebenhand hält, Erde in Reichweite mit der Chance `chance` in Gras zu verwandeln. `toggle` erlaubt jedem Spieler, den Effekt für sich selbst mit `/rdplserver sneak off` und `/rdplserver sneak on` ein- und auszuschalten (ein Wort allein schaltet nichts um); die Wahl wird gespeichert, und der Befehl meldet den ausgeschalteten Zustand nur dort, wo `toggle` nicht `true` ist. `radius` kann bis 16 reichen, und ein größerer Bereich kostet mehr, deshalb begrenzt `most` weiterhin die pro Schleichen gewachsenen Pflanzen. Es funktioniert nur auf einem Server oder einem integrierten Server, und ein Fake-Spieler (eine Maschine, die als Spieler agiert) zählt nie.

Eine Umgebung kann auch einen `mobs`-Block tragen, der Mobs in der Dimension verändert, solange die Umgebung aktiv ist, etwa für ein Ereignis wie einen Blutmond. `entities` nennt die Mobs, die er verändert, nach ID oder nach Art mit `#monster`, `#creature`, `#ambient`, `#water_creature` oder `#skeleton`, und deckt, wenn es fehlt, jedes Monster ab. `except` nennt Mobs, die der Block unberührt lässt, in derselben Form, und nur ein Mob, den `entities` abdeckt, wird von ihm verändert. `fireImmune` auf `true` verhindert, dass die Mobs brennen, durch Sonnenlicht, Feuer oder Lava, solange die Umgebung aktiv ist. `mobs` kann auch eine Liste solcher Objekte sein, jedes mit eigenem `entities`; ein Mob nimmt das erste Objekt der Liste, das ihn abdeckt. `health`, `damage` und `speed` multiplizieren die maximale Gesundheit des Mobs, seinen Nahkampfschaden und seine Laufgeschwindigkeit; die aktuelle Gesundheit eines Mobs richtet sich nach seinem Maximum. `equipment` gibt jedem Mob einen Gegenstand in einem Platz, den er leer hat, mit der Chance, dass er beim Tod fällt. Welche Umgebung ein Mob bekommt, wird dort entschieden, wo er steht, wenn er spawnt oder geladen wird, und bei jedem Umschalten der Umgebung erneut für jeden geladenen Mob, mit `biomes` und Überschneidungen wie beim Himmel. Ein Mob behält die Änderung, solange die Umgebung aktiv bleibt, auch über einen Neustart hinweg. Wird die Umgebung abgeschaltet, gehen Gesundheit, Schaden und Geschwindigkeit zurück, und Ausrüstung, die die Umgebung gegeben hat, verschwindet, wenn der Mob sie noch trägt. `effects` gibt jedem Mob Trankeffekte, solange die Umgebung aktiv ist, jeder mit einer `potion`-ID und einem `amplifier` (0 ist Stufe I), ohne Partikel; ein Mob, der diesen Trank schon hat, behält seinen eigenen, und Untote erhalten keine Regeneration oder Vergiftung. Sie verschwinden, wenn die Umgebung abgeschaltet wird. `effectPool` funktioniert wie `effects`, doch jeder Mob bekommt höchstens einen Effekt, zufällig aus dem Pool gewählt, und sein `chance` entscheidet, ob der Mob überhaupt einen bekommt. Mit `vanish` auf `true` verschwinden die Mobs ohne Drops, wenn die Umgebung abgeschaltet wird oder wenn einer nach ihrem Ende geladen wird, so wie es ein Despawn täte: Ein Mob, der nie despawnt, etwa einer mit Namensschild oder einer, der einen Gegenstand aufgehoben hat, bleibt stattdessen und kehrt zur Normalität zurück. `targets` nennt Entitäts-IDs, die die Mobs jagen, solange die Umgebung aktiv ist, einschließlich `minecraft:player`; ein Wolf mit `"targets": ["minecraft:player"]` greift so Spieler mit roten Augen an. Nur ein laufender Mob mit einem eigenen Angriff, etwa ein Wolf, eine Spinne oder ein Zombie, handelt danach, und ein gezähmter nie. Wird die Umgebung abgeschaltet, gibt der Mob die Jagd auf, und ein Wolf beruhigt sich. Pfeile, Feuerbälle und Explosionen behalten ihren Schaden, und Spieler werden nie verändert.

Eine Umgebung kann außerdem einen Block `loot` tragen, der eine Beutetabelle gegen eine andere austauscht, solange sie eingeschaltet ist: Mob-Drops, Angeln, Belohnungen für Fortschritte sowie die Truhen und Loren mit Truhe, die eine Welt erzeugt. Eine Truhe wird beim ersten Öffnen gefüllt, also bestimmt die Umgebung, die in diesem Moment eingeschaltet ist, was darin liegt. Eine Tabelle, die auf `minecraft:empty` zeigt, lässt nichts fallen. Ein Block `trades` listet Handel in der Form von [Handel](04-crafting-loot-and-trade.md#handel) auf; ein Dorfbewohner, dessen Beruf darin genannt wird, bietet bis zu seiner Stufe diese Handel statt seiner eigenen an, solange die Umgebung eingeschaltet ist, und bekommt seine eigenen zurück, sobald sie ausgeschaltet wird. Jeder Dorfbewohner behält beides: getätigte Handel, ausverkaufte Angebote und Auffüllungen laufen dort weiter, wo sie waren, wenn die Umgebung zurückkehrt, auch über einen Neustart hinweg. Für jeden aufgeführten Beruf gehören Handel der Stufe 1 dazu, sonst hat ein neuer Dorfbewohner dieses Berufs nichts anzubieten. Wandernde Händler werden nie verändert. Mit `biomes` und Überschneidungen wie beim Himmel.

Eine Umgebung kann auch einen `rules`-Block tragen, der verändert, wie die Welt läuft, solange sie aktiv ist. `dayLength` dehnt den Tag, wie [`time.dayLength`](#der-block-time) es tut; `weather` hält das Wetter auf `clear`, `rain` oder `thunder`; und `weatherSpeed` lässt das Wetter der Dimension schneller oder langsamer kommen und gehen, wobei `0` es so hält, wie es ist. `thunderSpeed` tut dasselbe nur für die Ruhe zwischen Gewittern, sodass `2` etwa doppelt so oft Gewitter bringt und `0` keines beginnen lässt, während ein laufendes Gewitter seinen Lauf nimmt. Setze es in die Umgebung jeder Jahreszeit, um jeder Jahreszeit ein eigenes Gewitter zu geben: Eine Jahreszeit-Umgebung, die die ganze Dimension abdeckt, setzt es für diese Jahreszeit, während eine, die durch `biomes` begrenzt ist, es nicht halten kann; ohne `weather.cycle` beschleunigt es das Wetter der Oberwelt, das die anderen Dimensionen teilen. `difficulty` ersetzt hier den Schwierigkeitsgrad der Welt und steht vor `worldDifficulty`; `localDifficulty` legt den lokalen Schwierigkeitsgrad von `0` bis `6.75` fest, was bestimmt, wie oft Mobs mit Rüstung spawnen oder Gegenstände aufheben. Mit `sleep` auf `false` kann niemand schlafen, und wer schläft, wacht auf; `wakeAt` legt die Tageszeit fest, zu der der Schlaf einer Nacht endet, und verschiebt die Uhr nur in der Oberwelt, wie es das Überspringen in Vanilla tut. `daylight` skaliert, wie hell der Server die Sonne nimmt, von `0` bis `1`: Bei `0` behandelt der Server den Tag wie die Nacht, sodass Untote nicht mehr brennen, Monster an der Oberfläche spawnen, Betten benutzt werden können und Tageslichtsensoren auf ihren Nachtwert fallen. Setze `sleep` im selben `rules` auf `false`, damit Betten geschlossen bleiben. Der Himmel, den Spieler sehen, bleibt unverändert; verdunkle ihn mit den `sky`-Schlüsseln der Umgebung. `sleep`, `localDifficulty` und `snow` folgen `biomes` und Überschneidungen wie beim Himmel; die übrigen Schlüssel decken die ganze Dimension ab, daher wird bei einer Umgebung mit `biomes`, die einen davon angibt, dies protokolliert und der Schlüssel ignoriert. Ein `weather` von `rain` oder `thunder` in einer Dimension, deren `precipitation` `false` ist, wird ebenfalls protokolliert und ignoriert. Wird die Umgebung abgeschaltet, wird alles sofort zurückgesetzt; das Wetter blendet sich innerhalb weniger Sekunden zurück.

Innerhalb von `rules` legt `snow` fest, wo sich Schnee absetzt und wo Wasser zufriert, solange die Umgebung aktiv ist. `place` und `freeze` nehmen je einen von vier Werten. `default` behält das `weather.snow` bzw. `weather.freeze` der Dimension und den kalten Biomtest von Vanilla bei. `biome` behält den kalten Biomtest bei, ignoriert aber ein `false` im `weather`-Block der Dimension. `any` lässt jedes Biom Schnee oder Eis annehmen, egal wie warm es ist, und ignoriert dieses `false` ebenfalls. `never` verhindert es. `chill` senkt die Temperatur jedes Bioms um diesen Wert für Schnee und Eis, nachdem die Höhe sie wie in Vanilla gesenkt hat, sodass ein Modbiom im Winter schneit, ohne aufgeführt zu sein. Vanilla schneit unter 0,15: Ebenen liegen bei 0,8, ein Wald bei 0,7, eine Taiga bei 0,25, sodass ein `chill` von 0,7 auf Ebenen schneit, während 0,5 dort nur auf hohem Gelände schneit. Schneeflocken fallen dann statt Regen. Ein großes `chill` lässt es auch auf Wüsten und anderen trockenen Biomen schneien. Schnee bleibt nur liegen, während es regnet, und Wasser friert auch bei klarem Wetter zu, wie in Vanilla; offener Himmel, Blocklicht unter 10 und Boden, auf dem Schnee liegen kann, bleiben weiterhin nötig. Mit `whenDry` bleibt Schnee auch ohne Regen liegen, rund um jeden Spieler, in dem Bereich, in dem das Spiel Blöcke aktualisiert, etwa in der Rate, in der Regen ihn auflegen würde. `melt: always` taut die Blöcke aus `meltBlocks` an der Spitze jeder Säule in demselben Bereich, unabhängig von Licht oder Biom. Eine Schneeschicht verliert jeweils nur eine Lage, und Eis wird zu Wasser oder verschwindet dort, wo `waterVaporizes` der Dimension `true` ist. Jeder andere Block der Liste, etwa `minecraft:snow`, wird entfernt. Mit `meltArea: loaded` deckt das Tauen jeden geladenen Chunk der Dimension ab, mit oder ohne Spieler in der Nähe, statt des Bereichs um Spieler; es taut nie eine Säule neben einem nicht geladenen Chunk. `meltChance` gibt an, wie schnell eine Säule taut: bei `1` ungefähr so oft, wie Regen ihr eine Lage hinzufügen würde, bei `16` das Sechzehnfache davon; der Standard ist sechzehnmal langsamer. Mit `melt: always` tut `whenDry` nichts. Nichts wird gespeichert: Wird die Umgebung abgeschaltet, hört das Tauen dort auf, wo es gerade ist, und was bereits getaut oder abgesetzt wurde, bleibt.

Eine Umgebung kann auch eine Liste `skyEvents` tragen, die die [Himmelsereignisse](#himmelsereignisse) der Dimension ersetzt, solange die Umgebung aktiv ist; eine leere Liste schaltet sie ab.

Eine Umgebung kann außerdem einen Block `raids` tragen, der die [Raids](08-game-modes.md#raids) der Dimension ändert, solange sie eingeschaltet ist. Mit `every` zählt jeder Spieler die Ticks, die er dort verbringt, wo die Umgebung eingeschaltet ist. Erreicht der Zähler `every`, beginnt bei ihm einer der in `start` genannten Raids, als trüge er dessen `omen`: im Dorf, in dem er steht, oder um ihn herum, wenn der Raid `anywhere` hat. Kann der Raid dort nicht beginnen, bleibt der Zähler voll und die Uhr versucht es jede Sekunde erneut. Jeder Raid, der beginnt, setzt den Zähler aller Spieler innerhalb seines `reach` auf 0 zurück, sodass `every` die kürzeste Zeit zwischen zwei Raids ist. `waves` und `points` multiplizieren die Zahl der Wellen und die Punkte jedes Raids, der unter der Umgebung beginnt, auch den des `omen` und den von `/rdplserver raid`. Beide werden gerundet, und ein Raid hat immer mindestens eine Welle; hinter dem Ende der eigenen Liste eines Raids kommt seine letzte Welle erneut. Ein Raid behält die Wellen und Punkte, mit denen er begann, auch wenn die Umgebung ausgeschaltet wird, und sie werden mit ihm gespeichert. Mit `biomes` wird die Uhr dort beurteilt, wo der Spieler steht, Wellen und Punkte im Zentrum des Raids. Wo sich mehrere Umgebungen überlappen, entscheidet die zuletzt eingeschaltete. Der Zähler pausiert überall, wo keine Umgebung `every` vorgibt, und wird mit dem Spieler gespeichert, ein Zähler je Dimension.

| Schlüssel                                              | Pflicht      | Wert                                           | Standard                                    | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------------------------------------------ | ------------ | ---------------------------------------------- | ------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | nein         | Objekt                                         | keiner                                      | Eine Umgebung. Ihr Name ist ein einzelnes Wort, alles außer `default`                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.biomes`                           | nein         | Liste von Biomnamen                            | jedes Biom                                  | Biomnamen wie `minecraft:desert`, oder `#TYP` für einen Forge-Biomtyp wie `#SNOWY`. Die Umgebung gilt dann nur in diesen Biomen                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.layered`                          | nein         | true oder false                                | `false`                                     | `true`: Eingeschaltet nimmt die Umgebung nicht den Platz der Jahreszeit oder einer anderen aktiven Umgebung der ganzen Dimension ein, sondern liegt darüber. Ein ausgelassener Schlüssel, also ein `sky`- oder `ambience`-Schlüssel, ein `growth`- oder `spawning`-Schlüssel oder ein ganzer `mobs`-, `loot`-, `trades`- oder `raids`-Block, behält den Wert der unteren Umgebung. Sie gilt für die ganze Dimension oder ihre `biomes`. Die `rules` einer solchen Umgebung folgen den Regeln einer mit `biomes` |
| `environments.<name>.fade`                             | nein         | ganze Zahl von Ticks, 0 bis 1200               | `0`                                         | Ticks, die der Himmel braucht, um beim Einschalten der Umgebung ein- und beim Ausschalten auszublenden (eine mit `layered` oder `biomes` blendet, wenn der Spieler ihren Beginn oder ihr Ende sieht). Nebeldichte, Nebelfarbe und Sonnenfarbe blenden; jeder andere Himmelsschlüssel ändert sich sofort. `0` ändert alles sofort                                                                                                                                                                                |
| `environments.<name>.sky`                              | nein         | Objekt                                         | keiner                                      | Schlüssel aus [dem Block `sky`](#der-block-sky), außer denen, die die Welt einmal beim Laden festlegt: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` und `ambientLight`                                                                                                                                                                                                                            |
| `environments.<name>.ambience`                         | nein         | Objekt                                         | keiner                                      | Schlüssel aus [dem Block `ambience`](#der-block-ambience)                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.time.windows`                     | nein         | Liste von Objekten                             | keiner                                      | [Zeitfenster](#der-block-time), die vor denen der Dimension hinzugefügt werden. Hier kann kein anderer `time`-Schlüssel angegeben werden                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.spawning`                         | nein         | Objekt                                         | keiner                                      | Die Raten- und Obergrenzen-Schlüssel aus [Spawnen](09-control-2.md#spawnen) sowie `weights` und `minDistance`                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.spawning.weights`                 | nein         | Objekt aus Entitäts-ID und Faktor              | keiner                                      | Skaliert das Gewicht dieses Mobs in jeder Spawn-Liste, in der er steht; `0` hält ihn vom natürlichen Spawnen ab                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.spawning.minDistance`             | nein         | Zahl, 0 bis 128                                | Vanillas 24                                 | Der nächste Abstand in Blöcken, in dem ein von der Welt gespawnter Mob zu einem Spieler erscheinen darf                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth`                           | nein         | Objekt                                         | keiner                                      | Geschwindigkeiten für `crops`, `saplings`, `mushrooms`, `grass`, `animals` und `breeding`                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.crops`                     | nein         | Zahl von 0 bis 100                             | `1`                                         | Wachstumsgeschwindigkeit der Feldfrüchte; `0` hält es an                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.saplings`                  | nein         | Zahl von 0 bis 100                             | `1`                                         | Wachstumsgeschwindigkeit der Setzlinge; `0` hält es an                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.mushrooms`                 | nein         | Zahl, 0 bis 100                                | `1`                                         | Wie schnell sich kleine Pilze ausbreiten; `0` stoppt es                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.grass`                     | nein         | Zahl, 0 bis 100                                | `1`                                         | Wie schnell sich Grasblöcke auf Erde ausbreiten; `0` stoppt es. Gras im Dunkeln wird weiterhin zu Erde. Hohes Gras hat kein eigenes Wachstum und breitet sich nur durch Knochenmehl aus, daher deckt `grass` es ab                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.animals`                   | nein         | Zahl von 0 bis 100                             | `1`                                         | Wie schnell Jungtiere erwachsen werden; `0` hält sie jung                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.breeding`                  | nein         | Zahl von 0 bis 100                             | `1`                                         | Wie schnell die Wartezeit nach dem Paaren abläuft; `0` stoppt die Paarung                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.byBlock`                   | nein         | Objekt aus Block-ID oder `#Name` und Zahl      | keiner                                      | Geschwindigkeit für einen Nutzpflanzen- oder Setzlingsblock oder eine Gruppe anstelle von `crops` oder `saplings`. Eine Block-ID hat Vorrang vor einem `#Namen`; bei zwei passenden `#Namen` gewinnt der zuerst geschriebene; ein `#Name` ist ein Ore-Dictionary-Name                                                                                                                                                                                                                                           |
| `environments.<name>.growth.tooltip`                   | nein         | `"off"`, `"here"`, `"year"`                    | `"off"`                                     | Zeigt die Geschwindigkeit auf Samen, Setzlingen und Pflanzengegenständen: `here` für die Umgebung, in der der Halter steht, `year` zusätzlich eine Zeile je Jahreszeit                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver`                    | nein         | Objekt                                         | keiner                                      | Ersetzt die Wachstumsgeschwindigkeit einer Pflanze, solange ein aufgeführter Block darüber liegt                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.waiver.blocks`             | mit `waiver` | Liste von Block-IDs oder `#Namen`              | keine                                       | Die Blöcke, die zählen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.within`             | nein         | ganze Zahl von 1 bis 64                        | `8`                                         | Wie viele Blöcke über der Pflanze abgesucht werden                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.scale`              | nein         | Zahl von 0 bis 100                             | `1`                                         | Die Geschwindigkeit, die stattdessen gilt, solange die Ausnahme greift                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.kinds`              | nein         | Liste aus `crops`, `saplings`                  | beide                                       | Welche Arten die Ausnahme abdeckt                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.waiver.clear`              | nein         | `true` oder `false`                            | `false`                                     | `true` verlangt, dass kein Block zwischen Pflanze und aufgeführtem Block voll undurchsichtig ist; `false` zählt den Block, egal was dazwischen liegt                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak`                     | nein         | Objekt                                         | keiner                                      | Schleichen lässt Pflanzen in der Nähe wachsen; alle Schlüssel unten sind optional                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.chance`              | nein         | Zahl über 0, bis 1                             | `0.25`                                      | Chance, dass eine Pflanze pro Schleichen wächst                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.radius`              | nein         | ganze Zahl von 1 bis 16                        | `3`                                         | Blöcke nach jeder Seite vom Spieler                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.height`              | nein         | ganze Zahl von 0 bis 2                         | `1`                                         | Blöcke über und unter den Füßen des Spielers                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.blocks`              | nein         | Liste von Block-IDs oder `#Name`               | Feldfrüchte und Setzlinge                   | Die Pflanzen, die wachsen (`#Name` ist ein Ore-Dictionary-Name)                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.except`              | nein         | Liste von Block-IDs oder `#Name`               | keiner                                      | Blöcke, die nie wachsen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.mode`                | nein         | `"bonemeal"`, `"tick"`, `"auto"`               | `"bonemeal"`                                | Knochenmehlwachstum, Zufallsticks oder Knochenmehl, wo es wirkt, sonst Zufallsticks                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.ticks`               | nein         | ganze Zahl von 1 bis 16                        | `1`                                         | Zufallsticks pro Pflanze im Modus `tick` und `auto`                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.hunger`              | nein         | Zahl von 0 bis 20                              | `0`                                         | Nahrungspunkte, die ein Schleichen kostet, das etwas wachsen lässt; darunter wird das Schleichen ignoriert                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.cooldown`            | nein         | ganze Zahl von 4 bis 600                       | `10`                                        | Ticks zwischen zwei zählenden Schleichvorgängen                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.most`                | nein         | ganze Zahl von 1 bis 256                       | `64`                                        | Höchstens so viele Pflanzen pro Schleichen                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.particles`           | nein         | `true` oder `false`                            | `true`                                      | `true`: Knochenmehl-Funkeln auf gewachsenen Pflanzen. `false`: Kein Funkeln                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.sound`               | nein         | `true` oder `false`                            | `false`                                     | `true`: Grasklang auf gewachsenen Pflanzen (1.12.2 hat keinen Knochenmehl-Klang). `false`: Kein Klang                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.gameModes`           | nein         | Liste aus `survival`, `creative`, `adventure`  | alle drei                                   | Spielmodi, deren Schleichen zählt                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.items`               | nein         | Liste von Gegenstands-IDs oder `#Name`         | keiner                                      | Das Schleichen zählt nur, solange einer davon in einer Hand gehalten wird (`#Name` ist ein Ore-Dictionary-Name)                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.equipment`           | nein         | Objekt aus Slot zu Gegenstands-ID oder `#Name` | keiner                                      | Jeder aufgeführte Slot (`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`) muss einen Treffer enthalten                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.enchantment`         | nein         | Verzauberungs-ID                               | keiner                                      | Jeder passende Gegenstand muss sie tragen                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.damage`              | nein         | ganze Zahl von 0 bis 64                        | `0`                                         | Haltbarkeit, die von jedem passenden Gegenstand pro gewachsener Pflanze abgezogen wird                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.grass`               | nein         | `true` oder `false`                            | `false`                                     | `true`: mit einem Grasblock in der Nebenhand wird Erde in Reichweite zu Gras. `false`: das geschieht nicht                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.toggle`              | nein         | `true` oder `false`                            | `false`                                     | `true`: Spieler können den Effekt mit `/rdplserver sneak` für sich selbst ein- und ausschalten. `false`: Spieler können ihn nicht umschalten                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water`                     | nein         | Objekt                                         | keiner                                      | Lässt Nutzpflanzen und Setzlinge eine aufgeführte Flüssigkeit in der Nähe brauchen; ohne es ändert sich nichts                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.within`              | nein         | ganze Zahl, 1 bis 16                           | `4`                                         | Wie viele Blöcke seitlich nach der Flüssigkeit gesucht werden                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.fluids`              | nein         | Liste von Flüssigkeits-IDs                     | `["minecraft:water"]`                       | Die Flüssigkeiten, die zählen, nach dem Forge-Namen; fließendes Wasser zählt als seine Quelle. Ohne brauchbare Flüssigkeit gilt Wasser                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.kinds`               | nein         | Liste aus `crops`, `saplings`                  | beide                                       | Welche Arten Wasser brauchen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.blocks`              | nein         | Liste aus Block-IDs oder `#Name`               | Nutzpflanzen, Stängel und Setzlinge         | Ist sie angegeben, brauchen nur diese Blöcke Wasser, anstelle der üblichen Nutzpflanzen, Stängel und Setzlinge                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.except`              | nein         | Liste aus Block-IDs oder `#Name`               | keiner                                      | Blöcke, die nie Wasser brauchen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.scale`               | nein         | Zahl, 0 bis 1                                  | `0`                                         | Multipliziert die Geschwindigkeit, solange kein Wasser gefunden wird; `0` stoppt das Wachstum                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.flowing`             | nein         | `true` oder `false`                            | `true`                                      | `true`: Auch fließende Blöcke der Flüssigkeit zählen. `false`: Es zählen nur Quellblöcke der Flüssigkeit                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water.height`              | nein         | ganze Zahl, 0 bis 4                            | `1`                                         | Wie viele Lagen über und unter der Pflanze durchsucht werden                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.shape`               | nein         | `"box"`, `"diamond"`                           | `"box"`                                     | `box` durchsucht ein Quadrat um die Pflanze, `diamond` eine Raute                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.farmland`            | nein         | `true` oder `false`                            | `false`                                     | `true` zählt bewässerten Ackerboden unter der Pflanze als Wasser, wenn Wasser zu den `fluids` gehört. `false`: Bewässerter Ackerboden zählt nicht                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.rain`                | nein         | `true` oder `false`                            | `false`                                     | `true` zählt Regen, der auf die Pflanze fällt, als Wasser. `false`: Regen zählt nicht                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.bonemeal`            | nein         | `true` oder `false`                            | `false`                                     | `true` lehnt Knochenmehl auf einer erfassten Pflanze ohne Wasser ab, und das Knochenmehl wird nicht verbraucht. `false`: Knochenmehl wird auf ihr wie üblich verwendet                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.waiver`              | nein         | `true` oder `false`                            | `false`                                     | `true` hebt die Wasserpflicht auf, wo das `waiver` der Umgebung für die Pflanze gilt. `false`: die Wasserpflicht bleibt bestehen                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.breaks`              | nein         | `true` oder `false`                            | `false`                                     | `true`: Eine erfasste Pflanze ohne Wasser fällt beim nächsten Wachstumsversuch ab und lässt ihre Beute fallen. `false`: Eine erfasste Pflanze ohne Wasser bleibt in Ruhe                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs`                             | nein         | Objekt oder Liste von Objekten                 | keiner                                      | Verändert Mobs, solange die Umgebung aktiv ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.entities`                    | nein         | Liste von Entitäts-IDs oder Arten              | `["#monster"]`                              | IDs wie `minecraft:zombie` oder Arten `#monster`, `#creature`, `#ambient`, `#water_creature` oder `#skeleton`                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.except`                      | nein         | Liste von Entitäts-IDs oder Arten              | keiner                                      | Mobs, die der Block nicht verändert, auch wenn `entities` sie abdeckt                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.fireImmune`                  | nein         | true oder false                                | `false`                                     | `true`: Die Mobs fangen kein Feuer, solange die Umgebung aktiv ist                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.health`                      | nein         | Zahl größer als 0                              | `1`                                         | Multipliziert die maximale Gesundheit                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.damage`                      | nein         | Zahl ab 0                                      | `1`                                         | Multipliziert den Nahkampfschaden                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.speed`                       | nein         | Zahl ab 0                                      | `1`                                         | Multipliziert die Gehgeschwindigkeit; `0` hält den Mob an Ort und Stelle                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.equipment`                   | nein         | Objekt aus Platz und Gegenstand                | keiner                                      | Plätze `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; nur ein leerer Platz wird gefüllt                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.equipment.<slot>.item`       | ja           | Gegenstands-ID                                 | keiner                                      | Der gegebene Gegenstand                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | nein         | Zahl von 0 bis 1                               | `0.085`                                     | Chance, dass der Gegenstand beim Tod des Mobs fallen gelassen wird                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.effects`                     | nein         | Liste von Objekten                             | keiner                                      | Trankeffekte, die die Mobs tragen, solange die Umgebung aktiv ist                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.effects[].potion`            | ja           | Trank-ID                                       | keiner                                      | Der Effekt, etwa `minecraft:resistance`                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.effects[].amplifier`         | nein         | ganze Zahl 0 bis 255                           | `0`                                         | Die Stufe des Effekts minus eins                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.effectPool`                  | nein         | Objekt                                         | keiner                                      | Gibt jedem Mob höchstens einen zufällig aus `effects` gewählten Effekt, einmalig, wenn die Umgebung ihn zum ersten Mal erreicht; wie `effects` hält er so lange wie die Umgebung, und ein Mob, der den Trankeffekt schon hat, behält seinen eigenen                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.effectPool.chance`           | nein         | Zahl 0 bis 1                                   | `1`                                         | Die Chance, dass ein Mob überhaupt einen Effekt aus dem Vorrat bekommt. Bei `0.45` gehen 55 Prozent der Mobs leer aus                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.effectPool.effects`          | ja           | Liste von Objekten                             | keiner                                      | Der Vorrat. Jeder Eintrag nimmt `potion` (Pflicht), `amplifier` (0 bis 255, Standard `0`) und `weight` (ganze Zahl ab 1, Standard `1`); ein Eintrag wird im Verhältnis zu seinem Gewicht gewählt                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.vanish`                      | nein         | true oder false                                | `false`                                     | `true`: Die Mobs verschwinden, wenn die Umgebung endet, es sei denn, sie despawnen nie                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.targets`                     | nein         | Liste von Entitäts-IDs                         | keiner                                      | Mobs oder `minecraft:player`, die die Mobs jagen, solange die Umgebung aktiv ist                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.loot`                             | nein         | Objekt aus Tabellen-IDs                        | keiner                                      | Tauscht jede genannte Tabelle gegen die angegebene aus, solange die Umgebung aktiv ist                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.trades`                           | nein         | Liste von Handelsangeboten                     | keiner                                      | Einträge wie in [Handel](04-crafting-loot-and-trade.md#handel); Dorfbewohner eines aufgeführten Berufs bieten bis zu ihrer Stufe nur diese an                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.trades[].profession`              | ja           | Berufs-ID                                      | keiner                                      | Mit `career`, `level`, `buy`, `buySecondary`, `sell` und `maxUses` wie in [Handel](04-crafting-loot-and-trade.md#handel)                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules`                            | nein         | Objekt                                         | keiner                                      | Weltregeln, solange die Umgebung aktiv ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.dayLength`                  | nein         | ganze Zahl über 0                              | eigene                                      | Länge eines Tages, nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.weather`                    | nein         | `clear`, `rain`, `thunder`                     | keiner                                      | Hält das Wetter fest, nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.weatherSpeed`               | nein         | Zahl von 0 bis 100                             | `1`                                         | Wie schnell sich das Wetter ändert, nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.thunderSpeed`               | nein         | Zahl, 0 bis 100                                | `1`                                         | Wie schnell die Ruhe zwischen Gewittern abläuft; `0` lässt keines beginnen; gilt nur für die ganze Dimension, also pro Jahreszeit in einer Jahreszeit-Umgebung ohne `biomes`                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.difficulty`                 | nein         | `peaceful`…`hard`                              | keiner                                      | Schwierigkeitsgrad, nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.localDifficulty`            | nein         | Zahl von 0 bis 6.75                            | wie Vanilla                                 | Lokaler Schwierigkeitsgrad                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.sleep`                      | nein         | boolean                                        | `true`                                      | `true`: Spieler können schlafen. `false`: Niemand kann schlafen                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.wakeAt`                     | nein         | ganze Zahl von 0 bis 23999                     | `0`                                         | Tageszeit, zu der der Schlaf endet, nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.gameRules`                  | nein         | Objekt von Spielregel zu Wert                  | keiner                                      | Spielregeln, solange die Umgebung aktiv ist, nur für die ganze Dimension; eine gespeicherte `/gamerule`-Änderung eines Operators hat Vorrang                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.daylight`                   | nein         | Zahl, 0 bis 1                                  | `1`                                         | Skaliert die Helligkeit der Sonne, so wie der Server sie bewertet; `0` lässt den Tag für Mobs, Betten und Sensoren als Nacht gelten; gilt nur für die ganze Dimension                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.rain`                       | nein         | `default`, `never`, `always`                   | `default`                                   | Wo es regnet, solange die Umgebung aktiv ist; folgt `biomes`. `never`: hier fällt kein Regen. `always`: regnet es in der Welt, regnet es auch hier, in jedem Biom und nie als Schnee. Das Wetter selbst bleibt unverändert                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.snow`                       | nein         | Objekt                                         | keiner                                      | Schnee und Eis, solange die Umgebung aktiv ist; folgt `biomes`                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.place`                 | nein         | `default`, `biome`, `any`, `never`             | `default`                                   | Wo Schnee sich absetzt: wie die Dimension es angibt, nur nach dem kalten Biomtest, in jedem Biom oder nirgends                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.freeze`                | nein         | `default`, `biome`, `any`, `never`             | `default`                                   | Dasselbe für zufrierendes Wasser                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.whenDry`               | nein         | boolean                                        | `false`                                     | `true`: Schnee setzt sich auch ohne Regen ab, rund um Spieler. `false`: Schnee setzt sich nur bei Regen ab                                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.snow.melt`                  | nein         | `never`, `always`, `warm`                      | `never`                                     | `always` taut die `meltBlocks` rund um Spieler, unabhängig von Licht oder Biom. `warm` taut sie nur dort, wo die Temperatur samt Höhe und `chill` mindestens 0.15 beträgt, sodass hohe Gipfel ihren Schnee behalten                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.snow.meltChance`            | nein         | Zahl über 0, bis 16                            | `0.0625`                                    | Wie schnell eine Säule taut; `1` ist die Rate, mit der Regen Schnee auflegt                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.meltArea`              | nein         | `players`, `loaded`                            | `players`                                   | `players` taut um Spieler herum; `loaded` taut in jedem geladenen Chunk                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.rules.snow.chill`                 | nein         | Zahl, 0 bis 2.5                                | `0`                                         | Senkt die Temperatur jedes Bioms für Schnee und Eis, wobei die Höhe wie in Vanilla gezählt wird                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.snow.meltBlocks`            | nein         | Liste von Block-IDs                            | `["minecraft:snow_layer", "minecraft:ice"]` | Was taut: eine Schneeschicht verliert eine Lage, Eis wird zu Wasser (mit `waterVaporizes` zu nichts), jeder andere Block wird entfernt                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.raids`                            | nein         | Objekt                                         | keiner                                      | Ändert Raids: `every`, `start`, `waves` und `points`                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.raids.every`                      | nein         | ganze Zahl über 0                              | keiner                                      | Ticks, die ein Spieler hier verbringt, bevor bei ihm ein Raid beginnt. Braucht `start`                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.raids.start`                      | mit `every`  | Raid-ID oder Liste davon                       | keiner                                      | Der Raid, den die Uhr startet, oder die Raids, aus denen sie zufällig wählt                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.raids.waves`                      | nein         | Zahl über 0, bis 100                           | `1`                                         | Multipliziert, wie viele Wellen ein Raid schickt                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.raids.points`                     | nein         | Zahl von 0 bis 100                             | `1`                                         | Multipliziert die Punkte, die ein gewonnener Raid auszahlt                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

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
    "autumnlocal": { "biomes": ["plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

Biome können mit `tracks` einem eigenen Zyklus folgen, und `exclude` hält die Jahreszeiten aus manchen Biomen heraus:

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["#SANDY", "#JUNGLE", "#MESA", "#SAVANNA"], "days": 4, "order": ["dry", "wet"] }
    ],
    "exclude": ["#OCEAN", "#RIVER", "#MUSHROOM"]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0, "byBlock": { "minecraft:wheat": 1.0, "minecraft:melon_stem": 1.0 } } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

Jeder Eintrag von `order` nennt eine Umgebung oder eine Liste von Namen, die zusammen geschaltet werden. Die Einträge kommen der Reihe nach dran, jeder für `days` Tage, danach beginnt der Zyklus von vorn. Eine Liste darf nur eine Umgebung enthalten, die die ganze Dimension abdeckt; die anderen brauchen `biomes`, wie `autumnlocal` oben. Der Block `environments` muss in derselben Dimensionsdatei stehen.

`start` ist eine ganze Zahl von Tagen, standardmäßig `0`, um die der Zyklus nach vorn verschoben wird: Bei `"start": 2` und `"days": 2` liegt Tag 0 der Welt bereits im zweiten Eintrag von `order`, und der Jahresfortschritt verschiebt sich mit. Eine negative Zahl verschiebt ihn zurück.

```json
{
  "seasons": { "days": 2, "start": 2, "order": ["spring", "summer"] }
}
```

`clock` legt fest, worauf die Jahreszeiten die Tage zählen. `worldTime`, der Standard, ist die Uhr der Oberwelt, sodass ein Befehl oder ein Bett, das die Zeit verstellt, auch die Jahreszeit verstellt. `totalTime` zählt die Ticks, die die Welt gelaufen ist, was `/time set` und Schlafen nie ändern. `ownDay` zählt Tage mit einem eigenen Zähler, den RDPL mit der Welt speichert, einen pro Dimension: Er steigt um eins, sobald der Tag der Oberwelt umspringt; ein Sprung von `/time set` oder `/time add` über mehrere Tage bewegt ihn nicht, während eine verschlafene Nacht als ein Tag zählt. Eine Welt, die noch keinen Zähler hat, startet ihn am aktuellen Tag.

```json
{
  "seasons": { "days": 2, "clock": "ownDay", "order": ["spring", "summer", "autumn", "winter"] }
}
```

Ein Tag sind 24000 Ticks der Uhr der Oberwelt, derselbe Tag, den der `day`-Auslöser der Karten zählt, in welcher Dimension die Jahreszeiten auch stehen. Tag 0 beginnt die erste Jahreszeit. Der Server prüft einmal pro Sekunde, geladene Dimension oder nicht: Wechselt die Jahreszeit, schaltet er die Umgebungen der letzten aus und die der nächsten ein und schreibt `Dimension X enters the season 'name' on day N` ins Log, mit dem ersten Namen des Eintrags. Er berührt nur die Namen, die in `order` stehen.

Mit der Standarduhr verstellt ein Befehl oder ein Bett, das die Zeit bewegt, auch die Jahreszeit, und eine Welt lädt in die Jahreszeit, zu der ihr Tag gehört. Mit ownDay steht die Jahreszeit dort, wo der gespeicherte Zähler sagt, und eine Welt lädt darin. Eine von Hand geschaltete Umgebung hält bis zum nächsten Jahreszeitenwechsel. Eine Biom-Umgebung legt sich auf die eigenen Einstellungen der Dimension, nicht auf die Jahreszeit, und wiederholt deshalb jede Färbung, die sie behalten will. `rules.weatherSpeed` wirkt nur in der Oberwelt oder in einer Dimension mit `weather.cycle`.

| Schlüssel                 | Pflicht         | Wert                                           | Standard       | Was er macht                                                                                                                                          |
| ------------------------- | --------------- | ---------------------------------------------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`                 | nein            | Objekt                                         | keiner         | Schaltet die Umgebungen der Dimension in einem Jahreszyklus ein und aus                                                                               |
| `seasons.days`            | mit `seasons`   | ganze Zahl über 0                              | keiner         | Tage, die jede Jahreszeit dauert                                                                                                                      |
| `seasons.start`           | nein            | ganze Zahl                                     | 0              | Tage, um die der Zyklus nach vorn verschoben wird; negativ verschiebt ihn zurück                                                                      |
| `seasons.clock`           | nein            | `worldTime`, `totalTime`, `ownDay`             | `worldTime`    | Worauf die Jahreszeiten die Tage zählen: die Zeit der Oberwelt, die Ticks, die die Welt gelaufen ist, oder ein eigener gespeicherter Tageszähler      |
| `seasons.order`           | mit `seasons`   | Liste von Umgebungsnamen oder von Namenslisten | keiner         | Die Jahreszeiten der Reihe nach. Ein Listeneintrag schaltet seine Umgebungen zusammen                                                                 |
| `seasons.tracks`          | nein            | Liste von Objekten                             | keiner         | Biome mit einem eigenen Zyklus, anstelle von `order`                                                                                                  |
| `seasons.tracks[].biomes` | bei einem Track | Liste von Biomnamen                            | keiner         | Biomnamen wie `minecraft:desert` oder `#TYPE` für einen Forge-Biomtyp. Der Track deckt nur diese Biome ab                                             |
| `seasons.tracks[].days`   | nein            | ganze Zahl über 0                              | `seasons.days` | Tage, die jede Jahreszeit des Tracks dauert                                                                                                           |
| `seasons.tracks[].order`  | mit einem Track | Liste von Umgebungsnamen oder Listen von Namen | keine          | Die Jahreszeiten des Tracks, der Reihe nach. Jeder Name ist eine Umgebung ohne `biomes`, die kein anderer Eintrag von `order` oder eines Tracks nennt |
| `seasons.exclude`         | nein            | Liste von Biomnamen                            | keine          | Biome, in denen Jahreszeiten weder das Wachstumstempo noch die Färbung von Gras, Laub und Birke verändern                                             |
| `seasons.excludeRules`    | nein            | boolean                                        | `false`        | `true`: Die Blöcke `rules`, `spawning` und `raids` einer Jahreszeit werden auch in den ausgeschlossenen Biomen weggelassen. `false`: Sie gelten       |

Ein Track gibt den Biomen, die er nennt, einen eigenen Zyklus anstelle der Haupt-`order`: die Einträge des Tracks wechseln sich ab, jeweils für die `days` des Tracks, egal was der Hauptzyklus tut, und eine Track-Umgebung deckt nur die Biome des Tracks ab. Ihre Namen müssen Umgebungen derselben Dimensionsdatei ohne eigenes `biomes` sein, und kein Name darf in der Haupt-`order` oder in einem anderen Track stehen. Eine Track-Umgebung lässt die übrigen Umgebungsblöcke der Dimension nur dort in Ruhe, wo sie keinen eigenen hat: In ihren Biomen ersetzt sie `growth`, `rules`, `sky` und den Rest der Jahreszeit als Ganzes, sodass eine Track-Umgebung ohne `rules` dort keinen jahreszeitlichen Schnee bringt, und eine mit `growth` begrenzt Feldfrüchte auf die Pflanzen, die sie auflistet, wie `byBlock` oben. Wenn zwei Umgebungen dasselbe Biom abdecken, gewinnt die zuletzt eingeschaltete, wie beim Himmel. Tracks folgen derselben Uhr wie `order`; die Jahreszeituhr, der Sensor, der `year`-Tooltip und die Einstellung `season` der Karte lesen nur `order`.

`exclude` listet Biome, nach Name oder `#TYPE` wie bei `biomes`, in denen Jahreszeitenumgebungen weder auf das Pflanzenwachstum noch auf die Färbung von Gras, Laub und Birke wirken: kein Wachstumstempo durch eine Jahreszeit, ob ihre eigene, die eines Tracks oder die einer Biomumgebung, und die normale Biomfarbe. Die eigene Färbung der Dimension und eine Umgebung, die man von Hand einschaltet, gelten weiterhin, und der Himmel folgt der Jahreszeit wie bisher. Ebenso die Blöcke `rules`, `spawning` und `raids` einer Jahreszeit, außer `excludeRules` ist `true`: Dann übernehmen die ausgeschlossenen Biome auch diese nicht aus einer Jahreszeit. `exclude` gewinnt gegen einen Track, der dasselbe Biom nennt.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#OCEAN"], "excludeRules": true }
}
```

### Jahreszeitenuhr

*items*

Ein Item mit `seasonClock` ist eine Jahreszeitenuhr. Sein Modell liest die Jahreszeit über zwei Prädikate, und ein Rechtsklick sagt dem Halter, welche Jahreszeit ist und der wievielte Tag darin.

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "rdpl:overworldlike", "message": true },
  "variants": {
    "clock": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

Dazu sein Modell, `assets/mypack/models/item/season_clock.json`, mit je einem Bild für vier Jahreszeiten:

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:items/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| Schlüssel               | Pflicht | Wert                             | Standard        | Was er macht                                                                                                   |
| ----------------------- | ------- | -------------------------------- | --------------- | -------------------------------------------------------------------------------------------------------------- |
| `seasonClock`           | nein    | `true` oder Objekt               | keiner          | Macht das Item zur Jahreszeitenuhr. `true` liest die Dimension, in der der Halter steht                        |
| `seasonClock.dimension` | nein    | Registrierungsname der Dimension | die des Halters | Deren Jahreszeiten die Uhr zeigt                                                                               |
| `seasonClock.message`   | nein    | Wahrheitswert                    | `true`          | `true`: Ein Rechtsklick sagt dem Halter die Jahreszeit und den Tag darin. `false`: Ein Rechtsklick sagt nichts |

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
    "dimension": "rdpl:overworldlike",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "meta": 0, "hardness": 1.0, "resistance": 5 } }
}
```

Ein Sensor, der im Winter 15 und in jeder anderen Jahreszeit 0 gibt, einer von vieren, die ein Pack für die vier Jahreszeiten bauen kann:

```json
{ "seasonSensor": { "output": { "winter": 15 }, "others": 0 } }
```

Dazu sein Blockstate, `assets/mypack/blockstates/season_sensor.json`, mit je einem Eintrag für die Stärken 0 bis 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:season_sensor_0" },
    "power=1": { "model": "mypack:season_sensor_1" },
    "power=15": { "model": "mypack:season_sensor_15" }
  }
}
```

| Schlüssel                | Pflicht        | Wert                                       | Standard                                   | Was er macht                                                                                                                                                                       |
| ------------------------ | -------------- | ------------------------------------------ | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | mit diesem Typ | Objekt                                     | keiner                                     | Ein Block, der Redstone-Signal nach der Jahreszeit abgibt                                                                                                                          |
| `seasonSensor.dimension` | nein           | Registrierungsname der Dimension           | die des Blocks selbst                      | Deren Jahreszeiten er liest                                                                                                                                                        |
| `seasonSensor.output`    | nein           | Objekt, Jahreszeitname auf Stärke 1 bis 15 | gleichmäßig über die Jahreszeiten verteilt | Die Stärke je Jahreszeit. Eine ausgelassene Jahreszeit bekommt `others`, ohne diesen Schlüssel `(Index + 1) * 15 / Anzahl`, abgerundet; bei vier Jahreszeiten also 3, 7, 11 und 15 |
| `seasonSensor.others`    | nein           | Zahl, 0 bis 15                             | gleichmäßig über die Jahreszeiten verteilt | Die Stärke für jede Jahreszeit, die `output` auslässt. `0` ergibt einen Sensor, der nur in den Jahreszeiten an ist, die er nennt                                                   |

Die Stärke ist der Blockzustand `power`, der Blockstate braucht also eine Variante für jeden seiner 16 Werte. Die Variantennamen lauten genau `power=0` bis `power=15`: der Block hat keine weitere Eigenschaft, daher gibt es keinen Teil `blocks=` oder `variant=`. Eine Dimension ohne Jahreszeiten lässt ihn bei 0. Eine Jahreszeit in `output` heißt wie die erste Umgebung ihres Eintrags in `order`.

## Galacticraft-Himmelskörper

*die welt*

`<namespace>/celestial/*.json` und der Block `galacticraft` in `<namespace>/dimensions/*.json`

Ist Galacticraft installiert, kann ein Pack eigene Sternsysteme, Planeten, Monde, Asteroidengürtel und Raumstationen auf die Sternkarte von Galacticraft setzen und eine Pack-Dimension zu einem Ziel machen, das eine Rakete anfliegt. Ohne Galacticraft wird all das übersprungen: Die Dateien unter `celestial/` werden ignoriert, und eine Dimension mit `galacticraft`-Block wird nicht registriert; das Log vermerkt es.

Den Namen auf der Karte holt sich ein Körper aus der Sprachdatei des Packs, unter dem Schlüssel, den Galacticraft verwendet: `solarsystem.<name>`, `star.<name>`, `planet.<name>`, `moon.<name>` oder, bei einer Station, `satellite.<name>`. Ein Subsystem nimmt `planet.<name>`, ein Asteroidengürtel `planet.<name>` um einen Stern und `moon.<name>` um einen Planeten, ein Subsystem oder einen Mond. Eine Galaxie nimmt `galaxy.<name>`, angezeigt in der Galaxienliste und über ihren Systemen.

### Sternsysteme und reine Kartenkörper

*galacticraft-himmelskörper*

`<namespace>/celestial/*.json`

Eine Datei hier ist ein Sternsystem, ein Subsystem oder ein Planet oder Mond, der auf der Karte steht, ohne dass man dort landen kann.

```json
{
  "kind": "system",
  "name": "ember",
  "galaxy": "milky_way",
  "galaxyImage": "mypack:textures/gui/ember_galaxy.png",
  "requires": ["mypack"],
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "icon": "galacticraftcore:textures/gui/celestialbodies/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "tier": 3
}
```

```json
{
  "kind": "subsystem",
  "name": "kindle",
  "parent": "ember",
  "relativeSize": 0.6,
  "distance": 2.2,
  "orbitTime": 6,
  "galaxyspace": { "starType": "dwarf", "starColor": "red" }
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "kindle"
}
```

| Schlüssel     | Pflicht          | Wert                                            | Standard                 | Was er macht                                                                                                                                                                                 |
| ------------- | ---------------- | ----------------------------------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | ja               | `system`, `planet`, `subsystem`, `moon`         |                          | Was die Datei anlegt                                                                                                                                                                         |
| `galaxy`      | nein             | Text, `a-z`, `0-9` und `_`                      | `milky_way`              | Die Galaxie eines Systems. Ein Name, den noch kein System nutzt, eröffnet eine neue Galaxie mit eigener Karte                                                                                |
| `galaxyImage` | nein             | Texturpfad                                      | das Bild der Milchstraße | Die Kachel der Galaxie in der Galaxienliste. Das erste System einer Galaxie legt sie fest; nur mit GalaxySpace gelesen                                                                       |
| `mapPosition` | bei einem System | `[x, y]` oder `[x, y, z]`                       |                          | Wo das System auf der Galaxiekarte liegt. Galacticraft multipliziert den Wert mit 500, und die äußere Umlaufbahn von Sol erreicht etwa 0,33, daher verwendet ein nahes System Werte unter 1. |
| `star`        | nein             | Objekt mit [Kartenschlüsseln](#kartenschlüssel) |                          | Der Stern des Systems, in seiner Mitte gezeichnet                                                                                                                                            |
| `requires`    | nein             | Liste von Mod-IDs oder Pack-Namespaces          | keiner                   | Die Datei wird übersprungen, wenn nicht alle vorhanden sind                                                                                                                                  |

Ein Planet, Subsystem oder Mond hier nimmt die [Kartenschlüssel](#kartenschlüssel), mit `tier` standardmäßig `0`. Sie kommen nach allen Systemen auf die Karte, erst die Subsysteme, dann die Planeten, dann die Monde, jeder darf also einen Körper aus demselben Pack umkreisen.

Mit GalaxySpace listet die Galaxienkarte von AsmodeusCore jede Galaxie auf, die ein System enthält, und wechselt zwischen ihnen, wobei sie immer nur eine Galaxie zeichnet; eine `mapPosition` gilt also innerhalb ihrer eigenen Galaxie. Ein Körper in einer anderen Galaxie als der, von der seine Rakete startet, braucht die höchste Raketenstufe. Die eigene Karte von Galacticraft kennt keinen Galaxiewechsel: Sie zeichnet alle Systeme zusammen, gleich in welcher Galaxie, und die Galaxie zeigt sich nur als Name über dem System.

Ein Mond oder ein Asteroidengürtel darf einen anderen Mond als `parent` nennen. Er umkreist diesen Mond auf der Galaxiekarte, seine Umlaufbahn liegt um den Mond, und er erscheint, wenn dieser Mond ausgewählt ist, so wie die Monde eines Planeten erscheinen, wenn der Planet ausgewählt ist. Der genannte Mond darf aus jeder `celestial/`-Datei oder Dimension stammen, in beliebiger Reihenfolge.

Ein Subsystem ist ein zweiter Stern, der den Stern des Systems umkreist. Galacticraft führt es als Planeten, es kreist also wie einer, doch die Karte zeichnet es mit dem Sonnensymbol, sein `tier` ist immer `-1`, und es hat keine Dimension, also fliegt keine Rakete dorthin. Nur ein Mond oder ein Asteroidengürtel darf es als `parent` nennen; ein Planet oder eine Raumstation, die das tut, bleibt von der Karte, und das Log sagt, warum. Mit GalaxySpace behandelt die Karte von AsmodeusCore es als Stern und zeichnet den Schein seiner `galaxyspace`-`starColor` darum.

### Kartenschlüssel

*galacticraft-himmelskörper*

Jeder Körper, ob Datei unter `celestial/`, `star` eines Systems oder `galacticraft`-Block einer Dimension, setzt sich mit diesen Schlüsseln auf die Karte.

`<namespace>/celestial/*.json`

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "scaledDistance": 1.4,
  "orbitTime": 2.5,
  "phaseShift": 1.2,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "ringColor": "19E599",
  "tier": 3
}
```

| Schlüssel        | Pflicht               | Wert                    | Standard                                                                 | Was er macht                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------- | --------------------- | ----------------------- | ------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`           | nein                  | Text                    | der Dateiname                                                            | Der Name des Körpers, den sein Sprachschlüssel und jedes `parent` verwenden                                                                                                                                                                                                                                                                                                                           |
| `parent`         | bei Mond oder Station | Name                    | `sol` bei Planet, Subsystem oder Gürtel                                  | Das System, das ein Planet oder Subsystem umkreist, der Planet, das Subsystem oder der Mond, den ein Mond umkreist, der Planet oder Mond, den eine Station umkreist, oder ein System, Planet, Subsystem oder Mond bei einem Asteroidengürtel                                                                                                                                                          |
| `icon`           | nein                  | Texturpfad              | Galacticrafts Symbol für Mars, Mond, Sonne, Asteroid oder Station        | Das Bild auf der Karte                                                                                                                                                                                                                                                                                                                                                                                |
| `relativeSize`   | nein                  | float                   | `1.0`, ein Mond oder eine Station `0.2667`                               | Seine Größe auf der Karte                                                                                                                                                                                                                                                                                                                                                                             |
| `distance`       | nein                  | float                   | `1.0`, ein Mond `13`, eine Station `9`                                   | Wie weit draußen er kreist                                                                                                                                                                                                                                                                                                                                                                            |
| `scaledDistance` | nein                  | float                   | `distance`                                                               | Ändert nichts, was man an RDPL-Körpern sehen kann. Die Karte von Galacticraft platziert und ordnet Körper allein nach `distance`. Der einzige Leser ist AsmodeusCore, das den Abstand zwischen beiden nutzt, um ein Band aus Ringen um einen Körper zu zeichnen, dessen Ringfarbe einer seiner eigenen Markierungswerte ist, und eine Hex-`ringColor` kann nie einer davon sein                       |
| `orbitTime`      | nein                  | float, Jahre            | `1.0`, ein Mond `100`, eine Station `20`                                 | Wie lange ein Umlauf auf der Karte dauert. Negativ läuft rückwärts                                                                                                                                                                                                                                                                                                                                    |
| `phaseShift`     | nein                  | float, Radiant          | `0`, eine Station versetzt                                               | Wo auf seiner Bahn er beginnt. Eine Station ohne Angabe beginnt 2,4 Radiant hinter der letzten Station um denselben Planeten, die Stationen seiner Monde eingeschlossen, sodass keine zwei auf demselben Punkt liegen                                                                                                                                                                                 |
| `spin`           | nein                  | float, Grad pro Sekunde | `0`                                                                      | Dreht das Symbol auf der Karte um seinen Mittelpunkt, im Uhrzeigersinn, wie der `spin` eines Himmelskörpers. Negativ dreht es in die andere Richtung. Der `ring` dreht sich nicht mit                                                                                                                                                                                                                 |
| `ring`           | nein                  | Texturpfad              | keiner                                                                   | Nur für Planeten und Monde. Ein Bild nur des Rings, schräg gesehen und breiter als hoch, das auf der Karte hinter und vor dem Körper gezeichnet wird, wie GalaxySpace es beim Saturn macht. Ein in `icon` eingebackener Ring würde den Planeten in das Quadrat des Symbols quetschen. Ein [Himmelskörper](#der-block-sky), der diesen Körper nennt, zeigt denselben Ring                              |
| `ringSize`       | nein                  | float                   | `2.5`                                                                    | Die Breite des Rings als Vielfaches der Breite des Körpers auf der Karte                                                                                                                                                                                                                                                                                                                              |
| `ringFront`      | nein                  | Text                    | `bottom`                                                                 | Welche Hälfte des `ring`-Bildes vor dem Körper vorbeiläuft: `bottom`, `top`, `left` oder `right`. Die andere Hälfte wird dahinter gezeichnet. Der Standard passt zu einem schrägen Ring, der breiter als hoch ist; ein fast senkrechter Ring, höher als breit, nimmt `left` oder `right`, damit das Bild ganz gezeichnet wird. Jeder andere Wert wird ins Log geschrieben, und `bottom` wird genommen |
| `ringColor`      | nein                  | Hex-Farbe               | `19E599`                                                                 | Die Bahnlinie, wo die Karte eine zeichnet                                                                                                                                                                                                                                                                                                                                                             |
| `tier`           | nein                  | int                     | `1` bei einer Dimension, bei einer Station die ihres `parent`, sonst `0` | Die Raketenstufe, die die Karte als nötig anzeigt. Mit GalaxySpace berechnet die Karte von AsmodeusCore die Stufe stattdessen aus der Entfernung, und ein Körper um einen anderen Stern braucht die höchste Stufe, außer `enableNewTierSystem` ist in `config/AsmodeusCore/core.conf` auf `false`                                                                                                     |

### Der Block `galacticraft`

*galacticraft-himmelskörper*

`<namespace>/dimensions/*.json`

Ein `galacticraft`-Block in einer Dimensionsdatei macht diese Dimension zu einem eigenen Planeten oder Mond, zu einem [Asteroidengürtel](#asteroidengürtel) oder zu einer [Raumstation](#raumstationen). Alles außerhalb des Blocks – Himmel, Physik, Zeit und Wetter – gehört weiter der Dimension und wirkt mit und ohne Galacticraft gleich; im Block steht nur, was Galacticraft liest.

```json
{
  "id": 71,
  "sky": { "skyColor": "3A1A10", "sun": { "size": 18 } },
  "physics": { "gravity": 0.4, "fallDamage": 0.5 },
  "weather": {
    "cycle": { "maxStrength": 0.5 },
    "rain": { "particle": "smoke", "sound": "minecraft:block.lava.extinguish", "volume": 0.04, "interval": 20 }
  },
  "galacticraft": {
    "kind": "planet",
    "name": "cinder",
    "parent": "ember",
    "distance": 0.75,
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "landing": "balloons",
    "landingHeight": 700,
    "arrival": "departure",
    "exitHeight": 1000,
    "rocketGui": "mypack:textures/gui/cinder_rocket_gui.png",
    "checklist": ["equip_oxygen_suit", "thermal_padding"],
    "atmosphere": {
      "gases": ["CO2", "NITROGEN"],
      "breathable": false,
      "corrosive": true,
      "temperature": 3.0,
      "wind": 0.3,
      "density": 0.4
    },
    "meteorFrequency": 10,
    "fuelMultiplier": 0.9,
    "soundReduction": 2.5,
    "solarEnergy": 1.6,
    "netherPortals": false,
    "dungeon": { "spacing": 704, "chest": "mypack:chests/cinder_dungeon" }
  }
}
```

Der Block nimmt die [Kartenschlüssel](#kartenschlüssel) und dazu:

| Schlüssel         | Pflicht | Wert                                     | Standard                              | Was er macht                                                                                                                                                           |
| ----------------- | ------- | ---------------------------------------- | ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`            | nein    | `planet`, `moon`, `asteroids`, `station` | `planet`                              | Was die Dimension ist                                                                                                                                                  |
| `reachable`       | nein    | boolean                                  | `true`                                | `true`: Raketen können sie erreichen. `false`: Sie steht auf der Karte, aber keine Rakete fliegt hin                                                                   |
| `minTier`         | nein    | int                                      | `tier`                                | Die niedrigste Raketenstufe, die landen darf                                                                                                                           |
| `landing`         | nein    | `lander`, `parachute`, `balloons`        | `lander`                              | Wie ein Spieler herunterkommt. `balloons` braucht Galacticraft Planets und wird ohne es zum Lander. `disableLander` von Galacticraft erzwingt `parachute`              |
| `landingHeight`   | nein    | float                                    | `900`, mit Fallschirm `250`           | Die Höhe, auf der ein Spieler ankommt                                                                                                                                  |
| `arrival`         | nein    | `departure`, `spawn`                     | `departure`                           | Über dem Startpunkt der Rakete landen oder über dem Spawn dieser Dimension                                                                                             |
| `exitHeight`      | nein    | float                                    | `-1`                                  | Die Höhe, ab der eine Rakete diese Dimension verlässt. Über `0` legt sie die Höhe fest; `-1` behält den Standard `1200`, in einer Rubic-Welt die Obergrenze plus `944` |
| `rocketGui`       | nein    | Texturpfad                               | die Oberwelt-Anzeige von Galacticraft | Der Flugbildschirm                                                                                                                                                     |
| `checklist`       | nein    | Liste von Texten                         | keiner                                | Checklisten-Schlüssel von Galacticraft, die vor dem Start angezeigt werden                                                                                             |
| `meteorFrequency` | nein    | float                                    | aus `density`                         | Wie selten Meteore fallen, bei jedem Spieler etwa einmal in diesem Wert mal 750 Ticks. `0` stellt sie ab                                                               |
| `fuelMultiplier`  | nein    | float                                    | `1.0`                                 | Treibstoff, den eine Rakete beim Start von hier verbraucht                                                                                                             |
| `soundReduction`  | nein    | float                                    | aus `density`                         | Wie viel leiser Geräusche in dieser Luft sind                                                                                                                          |
| `solarEnergy`     | nein    | float                                    | `1.0`                                 | Leistung von Solarmodulen hier                                                                                                                                         |
| `netherPortals`   | nein    | boolean                                  | `false`                               | `true`: Netherportale lassen sich hier entzünden. `false`: Sie lassen sich hier nicht entzünden                                                                        |

| Schlüssel in `atmosphere` | Pflicht | Wert                                                                                     | Standard                   | Was er macht                                                                                          |
| ------------------------- | ------- | ---------------------------------------------------------------------------------------- | -------------------------- | ----------------------------------------------------------------------------------------------------- |
| `gases`                   | nein    | Liste aus `NITROGEN`, `OXYGEN`, `CO2`, `WATER`, `METHANE`, `HYDROGEN`, `HELIUM`, `ARGON` | keiner                     | Die Luft. Keine ist Vakuum, und Feuer braucht `OXYGEN`                                                |
| `breathable`              | nein    | boolean                                                                                  | Sauerstoff und kein CO2    | `true`: Spieler atmen ohne Anzug. `false`: Sie brauchen einen Anzug                                   |
| `corrosive`               | nein    | boolean                                                                                  | `false`                    | `true`: Zerfrisst Rüstung ohne Schildsteuerung. `false`: Rüstung wird nicht zerfressen                |
| `temperature`             | nein    | float                                                                                    | `0`                        | Die thermische Stufe von Galacticraft. Unter 0 ist kalt, darüber heiß; Thermopolsterung schützt davor |
| `wind`                    | nein    | float                                                                                    | `1.0` mit Gasen, sonst `0` | Bewegt Flaggen und treibt Windkraft an                                                                |
| `density`                 | nein    | float                                                                                    | `1.0`                      | Wie dicht die Luft ist. Daraus folgen die Standards für Meteore und Geräusche                         |

| Schlüssel in `dungeon` | Pflicht | Wert         | Standard | Was er macht                                            |
| ---------------------- | ------- | ------------ | -------- | ------------------------------------------------------- |
| `spacing`              | nein    | int, Blöcke  | `0`      | Abstand zwischen Galacticraft-Dungeons. `0` heißt keine |
| `chest`                | nein    | Beutetabelle | keiner   | Die Beute in ihren Truhen                               |

Galacticraft baut seine Dungeons nur in seinem eigenen Gelände, `dungeon` wirkt also nur dort, wo etwas den Dungeon-Generator von Galacticraft laufen lässt; RDPL-Gelände tut das nicht.

Wie Regen auf einem Planeten aussieht und klingt, legt der eigene Block [`weather.rain`](#der-block-weather) der Dimension fest, wie im Beispiel oben.

**Wer die Dimension registriert.** Die Dimension eines erreichbaren Körpers registriert Galacticraft, damit Raketen und Mehrspieler-Clients sie kennen; eine mit `reachable: false` registriert RDPL. Lässt sich der Körper nicht platzieren, weil sein `parent` unbekannt oder sein Name vergeben ist, wird die Dimension nicht registriert, und das Log sagt warum.

### Asteroidengürtel

*galacticraft-himmelskörper*

`<namespace>/dimensions/*.json`

Eine Dimension, deren `galacticraft`-Block `kind: "asteroids"` hat, ist ein Asteroidengürtel: das Asteroidenfeld von Galacticraft, erzeugt in einer sonst leeren Welt. Sie braucht Galacticraft Planets und ein `terrain` vom Typ `void`; fehlt eines von beiden, wird die Dimension nicht registriert, und das Log sagt warum.

```json
{
  "id": 73,
  "terrain": { "type": "void" },
  "sky": {
    "skyColor": "000000",
    "fogColor": "000000",
    "starBrightness": 1.0,
    "renderClouds": false,
    "sunriseColors": false,
    "sun": { "size": 6 }
  },
  "physics": { "gravity": 0.1 },
  "time": { "dayLength": 24000 },
  "galacticraft": {
    "kind": "asteroids",
    "name": "slag",
    "parent": "ember",
    "distance": 1.75,
    "tier": 3,
    "landing": "lander",
    "landingHeight": 500,
    "arrival": "spawn",
    "dungeon": { "spacing": 704, "chest": "mypack:chests/slag_dungeon" },
    "beltWidth": 0.15
  }
}
```

Das `parent` eines Gürtels ist ein Sternsystem, ein Planet, ein Subsystem oder ein Mond. Um ein System steht er auf der Karte wie ein Planet, um einen Planeten, ein Subsystem oder einen Mond wie ein Mond. Er nimmt jeden Schlüssel aus [dem Block `galacticraft`](#der-block-galacticraft) außer diesen, die ein Gürtel ignoriert:

| Schlüssel       | In einem Gürtel                                                                                       |
| --------------- | ----------------------------------------------------------------------------------------------------- |
| `landing`       | Ein Spieler kommt in einer Landekapsel auf dem nächsten Asteroiden an, wie im Gürtel von Galacticraft |
| `landingHeight` | Die Landekapsel bestimmt ihre Höhe selbst                                                             |
| `arrival`       | Die Landekapsel sucht den Asteroiden aus                                                              |
| `dungeon`       | Ein Pack-Gürtel hat keine verlassenen Basen                                                           |

Dazu nimmt ein Gürtel einen eigenen Schlüssel, den die Karte von Galacticraft wie die von AsmodeusCore zeichnet:

| Schlüssel   | Pflicht | Wert  | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                          |
| ----------- | ------- | ----- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `beltWidth` | nein    | float | `0`      | Wie breit die Zone des Gürtels auf der Karte gezeichnet wird, in den Einheiten von `distance` und mittig auf seiner Bahn, umrandet und gefüllt in `ringColor`. `0` zeichnet die einfache Bahnlinie. Galacticrafts eigener Gürtel ist 0,08-mal so breit wie seine Entfernung gezeichnet. AsmodeusCores Karte zeigt die Zone nur, solange ihre Zonen eingeschaltet sind |

Himmel, Schwerkraft, Zeit und Wetter kommen aus den eigenen Schlüsseln der Dimension, wie bei jedem Pack-Planeten. Fünf davon haben in einem Gürtel einen anderen Standard, passend zu Galacticrafts eigenem:

| Schlüssel                            | Ohne Angabe                                                                                                     |
| ------------------------------------ | --------------------------------------------------------------------------------------------------------------- |
| `sky.fogColor`                       | `000000`, Nebel und Horizont sind also schwarz                                                                  |
| `sky.renderClouds`                   | `false`                                                                                                         |
| `sky.sunriseColors`                  | `false`, ein Gürtel hat keinen Sonnenuntergang                                                                  |
| `sky.sun`, `sky.bodies`, `sky.stars` | Galacticrafts eigener Asteroidenhimmel wird gezeichnet: eine kleine weiße Sonne, kein Mond, dichtes Sternenfeld |
| `time.dayLength`                     | Kein Tag: die Sonne steht still am Horizont, und es ist immer Tag                                               |

Ist `sun`, `bodies` oder `stars` gesetzt, wird stattdessen der Himmel des Packs gezeichnet, und mit `sky.renderSky` auf `false` wird weiterhin keiner gezeichnet. Ist `time.dayLength` gesetzt, auch auf `24000`, oder `sky.fixedTime`, bekommt der Gürtel einen eigenen Tag.

### Raumstationen

*galacticraft-himmelskörper*

`<namespace>/dimensions/*.json`

Eine Dimensionsdatei, deren `galacticraft`-Block `kind: "station"` hat, lässt Spieler eine Raumstation in der Umlaufbahn eines beliebigen Planeten oder Mondes bauen, den eine Rakete erreicht, auch aus einer anderen Mod, sofern er nicht schon eine eigene Raumstation hat, über den Kartenknopf von Galacticraft und dessen eigene Orbit-Dimension. Die Datei beschreibt die Art der Station, nicht eine einzelne: Jede Station, die ein Spieler baut, ist eine eigene Dimension, die Galacticraft anlegt und verwaltet.

```json
{
  "id": 80,
  "sky": {
    "skyColor": "000000",
    "starBrightness": 1.0,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "size": 12 }
  },
  "time": { "dayLength": 12000 },
  "galacticraft": {
    "kind": "station",
    "name": "cinder_station",
    "parent": "cinder",
    "tier": 2,
    "checklist": ["equip_oxygen_suit", "equip_parachute"],
    "showName": true,
    "recipe": {
      "ingotTin": 32,
      "ingotIron": 24,
      "minecraft:wool:14": 8
    }
  }
}
```

| Schlüssel   | Pflicht | Wert                        | Standard                            | Was er macht                                                                                                                                                                                                                                                                                                        |
| ----------- | ------- | --------------------------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`      | ja      | `station`                   |                                     | Macht die Datei zu einer Station                                                                                                                                                                                                                                                                                    |
| `parent`    | ja      | Name                        |                                     | Der Planet oder Mond, den sie umkreist: jeder erreichbare, auch aus einer anderen Mod, der keine eigene Raumstation hat. Die Station eines Mondes umkreist auf der Karte den Mond und erscheint, wenn der Mond ausgewählt ist                                                                                       |
| `tier`      | nein    | int                         | die ihres `parent`                  | Die Raketenstufe, die die Station erreicht                                                                                                                                                                                                                                                                          |
| `showName`  | nein    | boolean                     | `false`                             | `true`: Die Karte führt jede Station unter dem `name` dieser Datei, wo Galacticraft `Station: <Besitzer>` schreibt; die Besitzerzeile bleibt. Eine vom Besitzer umbenannte Station behält dessen Namen. `false`: Die Karte zeigt nur die Zeile `Station: <Besitzer>` von Galacticraft, ohne den `name` dieser Datei |
| `recipe`    | nein    | Objekt aus Zutat und Anzahl | das Stationsrezept von Galacticraft | Was der Bau kostet. Eine Zutat ist ein Ore-Dictionary-Name, `modid:item` oder `modid:item:meta`                                                                                                                                                                                                                     |
| `checklist` | nein    | Liste von Texten            | keiner                              | Checklisten-Schlüssel von Galacticraft, die vor dem Start angezeigt werden                                                                                                                                                                                                                                          |

Die übrigen [Kartenschlüssel](#kartenschlüssel) setzen die Station auf die Karte. Sonst gilt nichts aus dem `galacticraft`-Block: Eine Station hat Luft, Schwerkraft und Ankunft der Galacticraft-Station.

Außerhalb des Blocks liest eine Station diese Dimensionsschlüssel und keine anderen, außer `physics`:

| Schlüssel                                                       | Ohne ihn                                                      |
| --------------------------------------------------------------- | ------------------------------------------------------------- |
| `id`                                                            | Pflicht. Die Station belegt diese ID und die nächsthöhere     |
| `sky.skyColor`, `sky.fogColor`                                  | Die Orbitfarben von Galacticraft                              |
| `sky.starBrightness`                                            | Die Orbitsterne von Galacticraft                              |
| `sky.sun`, `sky.bodies`, `sky.stars`                            | Der Orbithimmel von Galacticraft, mit ihrem `parent` darunter |
| `sky.renderSky`, `sky.renderClouds`, `sky.renderWeather`        | `true`                                                        |
| `time.dayLength`                                                | `24000`                                                       |
| `physics.gravity`, `physics.fallDamage`, `physics.arrowGravity` | Gilt für jede Station der Datei, siehe unten                  |

Die Zeile `physics` ist die einzige Ausnahme zu „keine anderen“: Der Physikcode sucht die Dimension einer Station über die Datei der Station nach, daher bekommt jede aus der Datei gebaute Station ihre `physics`-Werte.

**IDs.** `id` und `id + 1` sind Dimensionstyp-IDs, nicht die Dimension der Station; beide müssen frei sein. Jede gebaute Station bekommt die nächste freie Dimensions-ID in dem Moment, in dem sie gebaut wird, und Galacticraft speichert diese ID, den Besitzer und den Namen der Station im Spielstand, sodass die Station nach einem Neustart unter derselben ID wieder da ist. Ihr Speicherordner ist der von Galacticraft, `DIM_SPACESTATION<id>`.

**Eine Stationsart je Körper.** Ein Planet oder Mond, der schon eine Station hat, aus einem anderen Pack oder einem anderen Mod, behält sie: Die zweite wird nicht registriert, und das Log vermerkt es.

### GalaxySpace und ExtraPlanets

*galacticraft-himmelskörper*

`<namespace>/celestial/*.json` und der Block `galacticraft` in `<namespace>/dimensions/*.json`

Zwei Galacticraft-Addons lesen mehr über einen Körper als Galacticraft selbst. Ein `galaxyspace`-Objekt – in einem Planeten oder Mond unter `celestial/`, im `star` eines Systems oder im `galacticraft`-Block einer Dimension – wirkt, wenn GalaxySpace installiert ist. Ein `extraplanets`-Objekt, nur im `galacticraft`-Block einer Dimension, wirkt, wenn ExtraPlanets installiert ist. Fehlt das Addon, bewirkt sein Objekt nichts, das Log vermerkt es einmal für den Körper, und der Körper entsteht trotzdem als gewöhnlicher Galacticraft-Körper. Ein Planet darf mit oder ohne diese Objekte ein GalaxySpace-System umkreisen, etwa `tauceti`, `barnards`, `acentauri` oder `proxima`.

```json
{
  "id": 72,
  "physics": { "gravity": 0.7 },
  "time": { "dayLength": 48000 },
  "galacticraft": {
    "name": "frost",
    "parent": "tauceti",
    "distance": 1.4,
    "tier": 5,
    "atmosphere": { "gases": ["NITROGEN", "METHANE"], "temperature": -2.5 },
    "galaxyspace": {
      "pressure": 30,
      "radiation": true,
      "class": "iceworld",
      "orbitEccentricity": [1.2, 0.9],
      "orbitOffset": [0.5, 0],
      "thermalVariation": 0.4,
      "solarWind": 0.8,
      "weather": "frozen_storm",
      "weatherFrequency": 2.0,
      "freezeBlocks": false
    },
    "extraplanets": {
      "pressure": 40,
      "radiation": 12,
      "temperatureDay": -60,
      "temperatureNight": -80,
      "lander": "general"
    }
  }
}
```

```json
{
  "kind": "system",
  "name": "ember",
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "galaxyspace": { "starType": "subgiant", "starColor": "orange", "auraColor": "#FF7A30", "habitableZone": [1.2, 0.6] }
  }
}
```

`gravity` und `dayLength` der Dimension zeigt und verwendet auch GalaxySpace für den Körper; eigene Schlüssel brauchen sie nicht.

| Schlüssel in `galaxyspace` | Pflicht | Wert                                                                                                | Standard                     | Was er macht                                                                                                                                                                                                                                          |
| -------------------------- | ------- | --------------------------------------------------------------------------------------------------- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`                 | nein    | float                                                                                               | `0`                          | Luftdruck. Über `10` bringt er Übelkeit, über `25` Langsamkeit, über `35` Blindheit und über `45` Schaden, sofern GalaxySpace-Rüstung oder dessen Config es nicht verhindert                                                                          |
| `radiation`                | nein    | boolean                                                                                             | `false`                      | `true`: Sonnenstrahlung, die sich in einem Spieler aufbaut, der tagsüber unter freiem Himmel steht, sofern seine Rüstung ihn nicht abschirmt. `false`: Es baut sich keine Sonnenstrahlung auf                                                         |
| `class`                    | nein    | `selena`, `desert`, `terra`, `oceanide`, `gasgiant`, `icegiant`, `asteroid`, `titan`, `iceworld`    | keine                        | Die Planetenklasse, die Karte und Handbuch von GalaxySpace anzeigen                                                                                                                                                                                   |
| `orbitEccentricity`        | nein    | `[x, y]`                                                                                            | `[0, 0]`                     | Streckt die Umlaufbahn, die die GalaxySpace-Karte zeichnet, entlang jeder Achse. `0` oder weniger lässt die Achse rund                                                                                                                                |
| `orbitOffset`              | nein    | `[x, y]`                                                                                            | `[0, 0]`                     | Verschiebt den Mittelpunkt dieser Umlaufbahn                                                                                                                                                                                                          |
| `freezeBlocks`             | nein    | boolean                                                                                             | `true`                       | `true`: Flüssiges Methan und Helium-Wasserstoff von GalaxySpace außerhalb abgedichteter Luft bei starker Hitze zu Feuer werden oder bei starker Kälte verschwinden; Wasser bleibt immer unverändert. `false`: Diese Flüssigkeiten bleiben unverändert |
| `thermalVariation`         | nein    | float                                                                                               | `0`                          | Wie weit die thermische Stufe zwischen Mittag und Mitternacht schwankt, als Anteil von `atmosphere.temperature` oder, wenn diese `0` ist, um genau diesen Wert. Setzt das erweiterte Temperatursystem von GalaxySpace voraus                          |
| `solarWind`                | nein    | float                                                                                               | Größe des Sterns zum Quadrat | Die Leistung der Sonnenwind-Paneele von GalaxySpace hier                                                                                                                                                                                              |
| `weather`                  | nein    | `dust_storm`, `frozen_storm`, `lightning_storm`, `meteoric_rain`                                    | keiner                       | Ein Sturm, der kommt und geht. Ein Staubsturm verletzt jeden unter freiem Himmel, Meteorregen lässt Meteore fallen, ein Gewittersturm schlägt Blitze ein                                                                                              |
| `weatherFrequency`         | nein    | float                                                                                               | `1`                          | Seltenheit von Gewitterstürmen: etwa ein Einschlag pro (Wert × 100) Prüfungen, also bedeutet ein höherer Wert seltener; unter 0,01 gibt es keine. Nur mit `weather` `LIGHTNING_STORM`                                                                 |
| `starType`                 | nein    | `subdwarf`, `dwarf`, `subgiant`, `giant`, `supergiant`, `hypergiant`, `blackhole`                   | keiner                       | Der Typ eines Sterns, angezeigt auf der GalaxySpace-Karte                                                                                                                                                                                             |
| `starColor`                | nein    | `brown`, `red`, `orange`, `yellow`, `white`, `lightblue`, `blue` oder eine Klasse von `M1` bis `O3` | keine                        | Die Farbklasse eines Sterns, angezeigt auf der GalaxySpace-Karte                                                                                                                                                                                      |
| `auraColor`                | nein    | Hex-Farbe                                                                                           | die Farbe aus `starColor`    | Die Farbe des Leuchtens um einen Stern auf der GalaxySpace-Karte, anstelle der Farbe aus `starColor`                                                                                                                                                  |
| `habitableZone`            | nein    | `[distance, width]`                                                                                 | `[0, 0]`                     | Der Gürtel um einen Stern, den die GalaxySpace-Karte als bewohnbar markiert                                                                                                                                                                           |

`starType`, `starColor`, `auraColor` und `habitableZone` werden nur im `star` eines Systems oder in einem Subsystem gelesen, `orbitEccentricity` und `orbitOffset` auch in einem Subsystem, alle übrigen nur in einem Planeten oder Mond. GalaxySpace zeichnet seine Stürme für jeden Planeten eigens, deshalb wirkt der Sturm eines Packs zwar, bringt aber keinen eigenen Himmel mit.

| Schlüssel in `extraplanets` | Pflicht | Wert                                                           | Standard                                        | Was er macht                                                                                                                                                                       |
| --------------------------- | ------- | -------------------------------------------------------------- | ----------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`                  | nein    | int, `0` bis `100`                                             | keiner                                          | Druck nach ExtraPlanets. Über `0` verletzt er Spieler ohne ExtraPlanets-Raumanzug und erscheint in dessen HUD                                                                      |
| `radiation`                 | nein    | int, `0` bis `100`                                             | der Standard von ExtraPlanets für andere Addons | Strahlung nach ExtraPlanets, die sich in einem Spieler aufbaut, dessen Anzugstufe nicht reicht                                                                                     |
| `temperatureDay`            | nein    | float                                                          | `atmosphere.temperature`                        | Die thermische Stufe am Tag, auf der Skala von ExtraPlanets, die etwa von `-140` bis `100` reicht. Setzt die Option für Thermopolsterung der Stufen 3 und 4 in ExtraPlanets voraus |
| `temperatureNight`          | nein    | float                                                          | `temperatureDay`                                | Die thermische Stufe in der Nacht                                                                                                                                                  |
| `lander`                    | nein    | `general`, `jupiter`, `saturn`, `mercury`, `neptune`, `uranus` | der Lander von Galacticraft                     | Der ExtraPlanets-Lander, in dem ein Spieler herunterkommt, wo `landing` auf `lander` steht                                                                                         |

### Körper anderer Mods ändern

*galacticraft-himmelskörper*

`<namespace>/celestial/*.json`

Eine Datei mit `kind` `override` ändert, wie ein Körper auf der Karte aussieht, den Galacticraft oder ein anderer Mod schon registriert hat, statt einen neuen hinzuzufügen. Sie wird angewendet, sobald alle Mods geladen sind, und erreicht deshalb auch die eigenen Planeten von Galacticraft, die ihre Einrichtung spät abschließen. Ohne Galacticraft wird die Datei übersprungen.

```json
{
  "kind": "override",
  "body": "star.sol",
  "requires": ["galaxyspace"],
  "icon": "mypack:textures/gui/celestialbodies/sun.png",
  "galaxyspace": { "starType": "giant", "starColor": "orange", "auraColor": "#FF7A30" }
}
```

```json
{
  "kind": "override",
  "body": "planet.saturn",
  "ring": "mypack:textures/gui/saturn_ring.png",
  "ringSize": 3
}
```

| Schlüssel     | Pflicht | Wert                                   | Standard                                        | Was er macht                                                                                                                                                                  |
| ------------- | ------- | -------------------------------------- | ----------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | ja      | `override`                             |                                                 | Macht die Datei zur Änderung eines bereits vorhandenen Körpers                                                                                                                |
| `body`        | ja      | Übersetzungsschlüssel                  |                                                 | Der zu ändernde Körper in der Schlüsselform von Galacticraft, etwa `star.sol` oder `planet.saturn`                                                                            |
| `icon`        | nein    | Texturpfad                             | das Bild des Körpers selbst                     | Das Bild auf der Karte                                                                                                                                                        |
| `ring`        | nein    | Texturpfad                             | der Ring des Körpers selbst, falls er einen hat | Nur für Planeten und Monde. Ein Bild des Rings allein, in der Form, die der Kartenschlüssel `ring` annimmt. Es wird anstelle eines Rings gezeichnet, den der Körper schon hat |
| `ringSize`    | nein    | float                                  | `2.5`                                           | Die Breite des Rings als Vielfaches der Breite des Körpers auf der Karte                                                                                                      |
| `ringFront`   | nein    | Text                                   | `bottom`                                        | Welche Hälfte des `ring`-Bildes vor dem Körper vorbeiläuft, wie beim Kartenschlüssel `ringFront`                                                                              |
| `galaxyspace` | nein    | Objekt                                 |                                                 | `starType`, `starColor` und `auraColor`, gelesen wie unter [GalaxySpace und ExtraPlanets](#galaxyspace-und-extraplanets). Sie setzen GalaxySpace voraus                       |
| `requires`    | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine                                           | Die Datei wird übersprungen, wenn nicht alle vorhanden sind                                                                                                                   |

Der `body` ist der Schlüssel des Körpernamens: `star.<name>` für den Hauptstern eines Systems, `planet.<name>`, `moon.<name>` oder `satellite.<name>`. Die eigenen Körper von Galacticraft sind `star.sol`, `planet.overworld`, `planet.mercury`, `planet.venus`, `planet.mars`, `planet.jupiter`, `planet.saturn`, `planet.uranus`, `planet.neptune`, `planet.asteroids` (Asteroids-Modul), `moon.moon` und `satellite.spacestation.overworld`. Groß- und Kleinschreibung spielt keine Rolle, daher findet `planet.saturn` auch den `Saturn` von ExtraPlanets. Jeder Körper mit diesem Schlüssel wird geändert, und ein Schlüssel, der auf keinen passt, wird als Fehler protokolliert. `starType` und `starColor` eines Sterns ersetzen nur diese Werte und lassen alles übrige stehen, was GalaxySpace für ihn hält, etwa die habitable Zone.

Name und Text des Infofelds eines Körpers werden hier nicht gesetzt. Sie stammen aus den Lang-Schlüsseln `<type>.<name>` und `gui.message.<name>.<line>.<0 or 1>.name`, wobei die Zeile `daynightcycle`, `surfacegravity`, `surfacecomposition`, `atmosphere` oder `meansurfacetemp` ist. Eine Lang-Datei im Pack überschreibt sie wie jede andere. Anders als `body` behält ein Lang-Schlüssel die Groß- und Kleinschreibung, mit der die Mod den Körper registriert hat: Der Mercury von ExtraPlanets ist `planet.Mercury`.

Was wo zu sehen ist:

| Änderung | Galacticraft-Karte | GalaxySpace-Karte                                        | ExtraPlanets-Karte                                |
| -------- | ------------------ | -------------------------------------------------------- | ------------------------------------------------- |
| `icon`   | ja                 | ja, und die Galaxienliste liest das Icon des Hauptsterns | ja                                                |
| Aura     | nein               | ja                                                       | nein                                              |
| Ring     | ja                 | ja, anstelle des Rings, den GalaxySpace zeichnet         | ja, anstelle des Rings, den ExtraPlanets zeichnet |

Einiges lässt ein Override unverändert: die Beschreibung eines Körpers auf den Karten von GalaxySpace und ExtraPlanets, die sie aus ihren eigenen Daten errechnen, die Aura eines Schwarzen Lochs, die unsichtbar bleibt, und die Farbe der Bahnlinie. Ein Ring lässt sich nicht entfernen, nur ersetzen. Den Himmel, den ein Spieler in der Dimension eines anderen Mods sieht, zeichnet dieser Mod, also erreicht ihn nur eine Pack-Datei auf demselben Asset-Pfad wie die eigene Textur des Mods.

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](05-creatures-and-hazards-2.md) · [Weiter →](06-the-world-2.md)
