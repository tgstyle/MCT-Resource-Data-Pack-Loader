[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](06-the-world-2.md) · [Weiter →](08-game-modes.md)

# Die Welt generieren

## Worldgen-Einträge

*die welt generieren*

`<namespace>/worldgen/*.json`

Der Pfad der Datei benennt den Eintrag, und die Formen `belt` und `field` ziehen ihr Rauschen daraus, ein umbenannter Dateiname verschiebt also, was sie erzeugt.

Beschreibt etwas, das generiert. Jeder Eintrag ist eine **Form**, gesetzt von einer **Verteilung**, gefiltert danach, wo sie erlaubt ist.

```json
{
  "block": "mypack:ruby_ore",
  "meta": 0,
  "blocks": [
    { "block": "mypack:ruby_ore", "meta": 0, "weight": 80 },
    { "block": "minecraft:wool", "weight": 20, "properties": { "color": "magenta" } }
  ],
  "size": 8,
  "attempts": 12,
  "replace": ["minecraft:stone"],
  "adjacent": ["minecraft:air"],
  "minHeight": 8,
  "maxHeight": 48,
  "dimensions": [0],
  "dimensionsAreBlacklist": false,
  "biomes": ["minecraft:extreme_hills"],
  "biomeTypes": ["MOUNTAIN"],
  "biomesAreBlacklist": false,
  "minTemperature": -100.0,
  "maxTemperature": 100.0,
  "minRainfall": -100.0,
  "maxRainfall": 100.0,
  "minDistanceFromSpawn": 0,
  "sparse": false,
  "retrogen": false,
  "retrogenKey": "ruby_v1",
  "caveRegions": ["dripstone"],
  "snap": "floor",
  "snapDepth": 0,
  "indicators": ["mypack:iron_rock=3", "minecraft:gravel=1", "empty=4"],
  "indicatorCount": { "min": 1, "max": 3 },
  "indicatorSpread": 2,
  "prospectAs": "Hematite",
  "then": ["mypack:quartz_halo=2", "empty=1", { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }],
  "thenCount": 1,
  "thenSpread": 6,
  "thenDepth": { "min": -8, "max": -2 },
  "requires": ["quark"],
  "shape": { "type": "cluster" },
  "spread": { "type": "even" }
}
```

Pflicht ist nur `block`, alles andere darf wegbleiben und nimmt seinen Standardwert. `blocks` ersetzt `block`, wenn einer nicht reicht, und hat weiter unten ein eigenes Beispiel.

### Was es setzt

*worldgen-einträge*

| Schlüssel  | Pflicht | Wert                               | Standard                | Was er macht                                                                                                            |
| ---------- | ------- | ---------------------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------- |
| `block`    | ja      | Blockname                          |                         | Was gesetzt wird                                                                                                        |
| `meta`     | nein    | int                                | `0`                     | Welche Variante dieses Blocks                                                                                           |
| `blocks`   | nein    | Liste von Objekten                 | keine                   | Eine gewichtete Liste, genutzt statt eines einzelnen Blocks. Siehe unten                                                |
| `size`     | nein    | int oder Bereich                   | `8`                     | Wie viele Blöcke ein Versuch setzt, oder wie groß eine Form mit Radius ausfällt                                         |
| `attempts` | nein    | int oder Bereich                   | `8`                     | Wie oft es pro Chunk versucht wird                                                                                      |
| `sparse`   | nein    | boolean                            | `false`                 | `true`: streut die Blöcke, statt sie zusammenzupacken. `false`: packt sie zusammen                                      |
| `shape`    | nein    | Objekt                             | `{ "type": "cluster" }` | Die Form, die es annimmt. Siehe [Formen](#formen)                                                                       |
| `spread`   | nein    | Objekt                             | `{ "type": "even" }`    | Wo es hingesetzt wird. Siehe [Verteilung](#verteilung)                                                                  |
| `replace`  | nein    | Liste von Blocknamen oder Objekten | `["minecraft:stone"]`   | Was ersetzt werden darf. Siehe unten                                                                                    |
| `adjacent` | nein    | Liste von Blocknamen oder Objekten | keine                   | Setzt nur dort, wo einer davon unter den 26 Blöcken steht, die die Stelle berühren. Dieselben drei Formen wie `replace` |

### Wo es generieren darf

*worldgen-einträge*

| Schlüssel                | Pflicht | Wert                       | Standard       | Was er macht                                                                                                                                                                                                                                                                                                                          |
| ------------------------ | ------- | -------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`              | nein    | int                        | `0`            | Niedrigstes y, auf dem gesetzt wird                                                                                                                                                                                                                                                                                                   |
| `maxHeight`              | nein    | int                        | `64`           | Höchstes y, auf dem gesetzt wird                                                                                                                                                                                                                                                                                                      |
| `snap`                   | nein    | `floor` oder `ceiling`     | keiner         | Verschiebt jeden Versuch erst senkrecht zum nächsten Höhlenboden oder zur nächsten Höhlendecke                                                                                                                                                                                                                                        |
| `snapDepth`              | nein    | int                        | `0`            | Wie weit `snap` danach über die Oberfläche hinaus geht, vom Boden nach unten und von der Decke nach oben. `0` bleibt im freien Raum an der Oberfläche, `1` ist der Oberflächenblock selbst, `2` der dahinter. Was überschrieben werden darf, regelt weiterhin `replace`, so legt ein Pack ein Band knapp unter den Boden statt darauf |
| `dimensions`             | nein    | Liste von IDs oder Namen   | jede Dimension | In welchen Dimensionen es läuft, nach ID oder `namespace:name` einer Dimensionsdatei des Packs                                                                                                                                                                                                                                        |
| `dimensionsAreBlacklist` | nein    | boolean                    | `false`        | `true`: diese Liste nennt die zu meidenden Dimensionen. `false`: diese Liste nennt die einzigen Dimensionen, in denen es läuft                                                                                                                                                                                                        |
| `biomes`                 | nein    | Liste von Biomnamen        | jedes Biom     | In welchen Biomen es läuft. Ein bloßer Name wird zuerst im Namensraum des Packs gelesen, dann als `minecraft`                                                                                                                                                                                                                         |
| `biomeTypes`             | nein    | Liste von Dictionary-Typen | keine          | Biome nach Typ, etwa `FOREST` oder `NETHER`                                                                                                                                                                                                                                                                                           |
| `biomesAreBlacklist`     | nein    | boolean                    | `false`        | `true`: diese Listen nennen die zu meidenden Biome. `false`: diese Listen nennen die einzigen Biome, in denen es läuft                                                                                                                                                                                                                |
| `minTemperature`         | nein    | float                      | `-100.0`       | Kältestes Biom, in dem es generiert                                                                                                                                                                                                                                                                                                   |
| `maxTemperature`         | nein    | float                      | `100.0`        | Wärmstes Biom, in dem es generiert                                                                                                                                                                                                                                                                                                    |
| `minRainfall`            | nein    | float                      | `-100.0`       | Trockenstes Biom, in dem es generiert                                                                                                                                                                                                                                                                                                 |
| `maxRainfall`            | nein    | float                      | `100.0`        | Feuchtestes Biom, in dem es generiert                                                                                                                                                                                                                                                                                                 |
| `minDistanceFromSpawn`   | nein    | int, Blöcke                | `0`            | Wie weit vom Weltspawn entfernt es losgeht                                                                                                                                                                                                                                                                                            |
| `caveRegions`            | nein    | Liste von Regionsnamen     | keine          | Generiert nur innerhalb dieser [Höhlenregionen](06-the-world-2.md#höhlenregionen)                                                                                                                                                                                                                                                     |

### Oberflächenzeichen und Folgeeinträge

*worldgen-einträge*

| Schlüssel         | Pflicht | Wert                                  | Standard            | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------- | ------- | ------------------------------------- | ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `indicators`      | nein    | Liste von `block=weight`              | keine               | Blöcke, die über einer erzeugten Ader verstreut auf der Oberfläche liegen bleiben, damit ein Spieler ahnt, was unter dem Boden liegt; wähle sie passend zum Inhalt der Ader. `empty=weight` lässt eine Stelle leer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `indicatorCount`  | nein    | int oder Bereich                      | `1`                 | Wie viele Oberflächenstellen jede erzeugte Ader bekommt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `indicatorSpread` | nein    | int, Blöcke                           | `0`                 | Wie weit über den Fußabdruck der Ader hinaus ein Hinweis landen darf                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `then`            | nein    | Liste von `name=weight` oder Objekten | keine               | Worldgen-Einträge, die direkt nach diesem aus ihm herauswachsen, an ihm angesetzt: der Ursprung des Nachfolgers liegt knapp außerhalb des Randes dieser Ader, in der Richtung, die `thenSpread` und `thenDepth` vorgeben, so dass sich beide berühren. Ein Eintrag ist `name=weight` oder ein Objekt mit `name`, `weight` und eigenem `spread` und `depth` (int oder Bereich), die für diesen Nachfolger allein die Werte der Ader ersetzen, so dass eine Liste eine Diamantspitze nach unten und einen Ast zur Seite schicken kann. Ein bloßer Name wird im Namespace dieses Packs gelesen, `empty=weight` reiht nichts ein. Ein Nachfolger behält seine eigene Form, Blöcke, Größe und `replace`, überspringt aber seine eigenen Versuche, Chance, Höhenband und Biomfilter, und darf selbst `then` tragen, so tief das Pack will; ein Eintrag, der in derselben Kette schon erzeugt wurde, beendet sie |
| `thenCount`       | nein    | int oder Bereich                      | `1`                 | Wie viele verschiedene Nachfolger pro erzeugter Ader aus dieser Liste gewählt werden, jeder Eintrag höchstens einmal, so dass eine Zahl gleich der Listenlänge alle wachsen lässt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `thenSpread`      | nein    | int, Blöcke                           | der Radius der Form | Wie weit die Richtung, in die ein Nachfolger wächst, seitlich kippen darf, gewürfelt von minus bis plus diesem Wert                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `thenDepth`       | nein    | int oder Bereich                      | `0`                 | Wie weit die Richtung nach unten (negativ) oder oben kippt. `0` ohne seitliches Kippen hängt den Nachfolger gerade nach unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `prospectAs`      | nein    | Text                                  | der Dateiname       | Wie ein Prospektionsitem diesen Eintrag in seiner Anzeige nennt, z. B. `Hematite`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

### Retrogen und Voraussetzungen

*worldgen-einträge*

| Schlüssel     | Pflicht | Wert                                   | Standard                     | Was er macht                                                                                               |
| ------------- | ------- | -------------------------------------- | ---------------------------- | ---------------------------------------------------------------------------------------------------------- |
| `retrogen`    | nein    | boolean                                | `false`                      | `true`: generiert auch in Chunks, die es schon gibt. `false`: Chunks, die es schon gibt, bleiben unberührt |
| `retrogenKey` | nein    | Text                                   | der Schlüssel aus der Config | Überschreibt den Retrogen-Schlüssel für diesen einen Eintrag                                               |
| `requires`    | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine                        | Der Eintrag wird übersprungen, wenn nicht alle da sind                                                     |

### Gewichtete Blöcke

*worldgen-einträge*

`blocks` ersetzt `block`, wenn ein Eintrag nicht reicht. Die Gewichte sind relativ, 80 und 20 ist also vier zu eins.

```json
{
  "blocks": [
    { "block": "minecraft:wool", "meta": 2, "weight": 80 },
    { "block": "minecraft:wool", "weight": 20, "properties": { "color": "lime" } }
  ]
}
```

| Schlüssel    | Pflicht | Wert                           | Standard | Was er macht                                                            |
| ------------ | ------- | ------------------------------ | -------- | ----------------------------------------------------------------------- |
| `block`      | ja      | Blockname                      |          | Was gesetzt wird                                                        |
| `meta`       | nein    | int                            | `0`      | Welche Variante                                                         |
| `weight`     | nein    | int                            | `1`      | Wie oft dieser gegenüber den anderen gezogen wird                       |
| `properties` | nein    | Objekt aus Eigenschaft zu Wert | keines   | Blockstate-Eigenschaften nach Namen, für Zustände ohne eigene Metadaten |

`block` und `meta` sind auch bei genutztem `blocks` weiterhin auf oberster Ebene der Datei Pflicht; der erste Eintrag ist ein guter Wert dafür.

### Ziele für `replace`

*worldgen-einträge*

`replace` ist eine Liste, und jeder Eintrag hat eine von drei Formen.

```json
{
  "replace": [
    "minecraft:stone",
    "minecraft:stone:3",
    { "block": "minecraft:stone", "properties": { "variant": "andesite" } },
    { "block": "minecraft:stone", "meta": 5 }
  ]
}
```

| Form               | Beispiel                                                                  | Worauf sie passt                 |
| ------------------ | ------------------------------------------------------------------------- | -------------------------------- |
| Name               | `"minecraft:stone"`                                                       | Jeder Zustand dieses Blocks      |
| Name mit Metadaten | `"minecraft:stone:3"`                                                     | Nur diese Metadaten, hier Diorit |
| Objekt             | `{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }` | Nur dieser Zustand               |

Die Objektform nimmt statt `properties` auch `meta`, was dasselbe ist wie die Form mit Doppelpunkt. Nimm `"minecraft:air"`, um in offenem Raum zu generieren.

### Benachbarte Blöcke

*worldgen-einträge*

`adjacent` nimmt dieselben drei Formen wie `replace` und legt eine zweite Bedingung darüber: Die Stelle wird nur genommen, wenn mindestens einer der 26 Blöcke, die sie berühren, also Flächen, Kanten und Ecken, auf die Liste passt. Ohne den Eintrag wird nichts geprüft.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:sandstone"],
  "adjacent": ["minecraft:air"]
}
```

Das setzt Schwefel nur dort in Sandstein, wo er ohnehin schon zu einer Höhle oder zur Oberfläche offen liegt, und lässt vergrabenen Sandstein in Ruhe. Nachbarn in Chunks, die es noch nicht gibt, gelten als nicht passend, statt gelesen zu werden, so löst die Prüfung nie die Generierung eines Chunks aus.

Jede Form beachtet es, denn es gehört zur Entscheidung, ob ein einzelner Block genommen werden darf. Eine `geode` nennt ihre Kruste und ihre Füllung getrennt, und diese beiden werden ohne die Prüfung gesetzt.

Ein Eintrag, der nur Blöcke nennt, die nicht registriert sind, wird mit einem Fehler übersprungen, statt überall zu generieren.

### Folgeeinträge

*worldgen-einträge*

Ein Eintrag in der `then`-Liste eines Worldgen-Eintrags ist ein Name mit Gewicht, oder ein Objekt, wenn dieser Nachfolger eine eigene Richtung braucht.

```json
{
  "then": [
    "mypack:quartz_halo=2",
    "empty=1",
    { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }
  ]
}
```

| Schlüssel | Pflicht | Wert             | Standard                      | Was er macht                                                                                                     |
| --------- | ------- | ---------------- | ----------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `name`    | ja      | Eintragsname     |                               | Der Worldgen-Eintrag, der aus diesem herauswächst. Ein bloßer Name wird im Namespace dieses Packs gelesen        |
| `weight`  | nein    | int              | `1`                           | Wie oft dieser Nachfolger gegenüber den anderen der Liste gewählt wird                                           |
| `spread`  | nein    | int, Blöcke      | das `thenSpread` des Eintrags | Wie weit die Richtung dieses Nachfolgers seitlich ausschert, nur für diesen einen Eintrag                        |
| `depth`   | nein    | int oder Bereich | das `thenDepth` des Eintrags  | Wie weit die Richtung dieses Nachfolgers nach unten, negativ, oder nach oben neigt, nur für diesen einen Eintrag |

`name=weight` ist die Kurzform eines Objekts mit nur diesen beiden, und `empty=weight` reiht nichts ein. Weil `spread` und `depth` pro Eintrag gelten, kann eine Liste eine Diamantspitze senkrecht nach unten und einen Ast zur Seite aus derselben Ader schicken.

## Formen

*die welt generieren*

Ein `shape`-Block mit einem `type`. Schlüssel, die bei einem Typ nicht aufgeführt sind, ignoriert er.

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht. Ein Schlüssel, der für einen Typ vermerkt ist, wird nur von diesem Typ gelesen.

```json
{
  "shape": {
    "type": "geode",
    "radius": 6,
    "height": 8,
    "width": 12,
    "plane": "circle",
    "slim": false,
    "hanging": false,
    "taper": "needle",
    "outline": "minecraft:obsidian",
    "middle": "mypack:calcite",
    "budding": "mypack:budding_amethyst",
    "buddingChance": 0.083,
    "crystal": "mypack:amethyst_cluster",
    "crystalChance": 0.35,
    "crack": 0.95,
    "fill": "minecraft:glowstone",
    "surface": ["minecraft:grass"],
    "seeSky": true,
    "checkStay": true,
    "stackHeight": 1,
    "scatterX": 8,
    "scatterY": 4,
    "scatterZ": 8,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "vines": false,
    "structure": "mypack:crypt",
    "structures": [
      { "structure": "mypack:crypt", "weight": 3 },
      "mypack:shrine"
    ],
    "integrity": 100,
    "lootTable": "mypack:chests/crypt",
    "turns": ["none", { "turn": "half", "weight": 2 }],
    "mirrors": ["none", { "mirror": "leftright", "weight": 2 }],
    "at": [1000, -500],
    "locateAs": "Crypt",
    "field": { "type": "speckle", "spread": 0.15 },
    "threshold": 0.5,
    "fade": 0,
    "pattern": "banded",
    "density": 0.8,
    "rich": "mypack:rich_ruby_ore",
    "poor": "mypack:poor_ruby_ore",
    "richAt": 0.88,
    "poorAt": 0.4,
    "rarity": 400,
    "rarityIsPerChunk": false
  }
}
```

| Typ          | Was daraus wird                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cluster`    | Der übliche Klumpen, eine Erzader. Nutzt `size`                                                                                                                                                                                                                                                                                                                                                                     |
| `largevein`  | Eine lange, mäandernde Ader mit Abzweigungen. Nutzt `size`                                                                                                                                                                                                                                                                                                                                                          |
| `plate`      | Eine flache Scheibe                                                                                                                                                                                                                                                                                                                                                                                                 |
| `geode`      | Eine hohle Tasche mit Kruste                                                                                                                                                                                                                                                                                                                                                                                        |
| `decoration` | Streuung an der Oberfläche, etwa Blumen oder Pilze. Nutzt `size`                                                                                                                                                                                                                                                                                                                                                    |
| `tree`       | Ein ganzer Baum                                                                                                                                                                                                                                                                                                                                                                                                     |
| `vines`      | Ranken an dem, was schon da ist. Nutzt `size`                                                                                                                                                                                                                                                                                                                                                                       |
| `basin`      | Eine Schüssel, die zur Mitte hin tiefer wird                                                                                                                                                                                                                                                                                                                                                                        |
| `spire`      | Eine sich verjüngende Säule                                                                                                                                                                                                                                                                                                                                                                                         |
| `nodule`     | Eine grobe Kugel                                                                                                                                                                                                                                                                                                                                                                                                    |
| `vent`       | Eine schmale Säule, die aufhört, sobald sie auf etwas trifft                                                                                                                                                                                                                                                                                                                                                        |
| `imprint`    | Eine deiner `.nbt`-Vorlagen. Eine, die in einen Chunk passt, wird so verschoben, dass sie ganz im gerade gebauten Chunk landet, statt in einen Nachbarn zu ragen, den es noch nicht gibt – egal, wie herum sie gedreht ist; eine, die größer als ein Chunk ist, wird nur dort gesetzt, wo der Boden ringsum schon existiert                                                                                         |
| `belt`       | Ein Cluster über mehrere Chunks hinweg, für Gesteinsregionen                                                                                                                                                                                                                                                                                                                                                        |
| `field`      | Adern, die für jeden Block auf einmal ermittelt werden, mit derselben Form wie Härtegruppen                                                                                                                                                                                                                                                                                                                         |
| `vein`       | Eine Lagerstätte, als Rauschfeld mit festem Seed um einen Ursprung errechnet, wie Immersive Geology es macht: jeder Chunk schreibt seine eigene Scheibe jeder Ader, deren Reichweite von 24 Blöcken ihn berührt, also kaskadiert nichts, und `/rdplserver vein` kann sagen, wo eine Ader liegen wird, bevor das Land gebaut ist. Nutzt `size`, `attempts`, `rarity` und das Höhenband; `pattern` wählt das Aussehen |
| `spring`     | Eine Flüssigkeit, die aus einer Höhlenwand sickert: gesetzt, wo Gestein darüber, darunter und an drei Seiten steht und eine Seite offen ist, und zum Fließen gebracht                                                                                                                                                                                                                                               |

### Größe und Form

*formen*

| Schlüssel       | Genutzt von                                    | Wert                         | Standard                         | Was er macht                                                                                                                                                                                           |
| --------------- | ---------------------------------------------- | ---------------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`          | allen                                          | eine der Formen oben         | `cluster`                        | Welche Form                                                                                                                                                                                            |
| `radius`        | plate, geode, basin, spire, nodule, vent, belt | int oder Bereich             | `6`, `32` für belt               | Wie breit sie ist. Höchstwert `8` für plate, spire, nodule und vent, `16` für basin; ein Wert über dem Höchstwert erzeugt eine Warnung im Log und wird darauf gekürzt. Ein belt hat keinen Höchstwert  |
| `height`        | plate, geode, basin, spire, vent, tree         | int oder Bereich             | `1`, `8` bei geode, `5` bei tree | Wie hoch oder wie dick sie ist                                                                                                                                                                         |
| `width`         | geode                                          | int oder Bereich             | `12`                             | Die Gesamtspanne der Tasche                                                                                                                                                                            |
| `plane`         | plate, basin, spire, vent                      | `circle`, `square`           | `circle`                         | Ihre Grundfläche                                                                                                                                                                                       |
| `slim`          | plate, largevein, nodule                       | boolean                      | `false`                          | `true`: Plate: eine Schicht dünner. largevein: Abzweigungen aus einzelnen Blöcken. nodule: hohle Schale. `false`: Plate und largevein behalten ihre volle Dicke und Abzweigungen, nodule bleibt massiv |
| `hanging`       | spire, vent                                    | boolean                      | `false`                          | `true`: wächst von einer Decke nach unten statt von einem Boden nach oben. `false`: wächst von einem Boden nach oben                                                                                   |
| `taper`         | spire                                          | `straight`, `bell`, `needle` | `straight`                       | Wie die Breite zur Spitze hin abnimmt. `straight` verjüngt gleichmäßig, `bell` bleibt unten breit und fällt dann ab, `needle` wird sofort dünn und läuft lang aus                                      |
| `outline`       | geode                                          | Blockname                    | keiner                           | Der Block der Kruste                                                                                                                                                                                   |
| `fill`          | geode                                          | Blockname                    | keiner                           | Was die Mitte füllt. Weggelassen bleibt die Mitte hohl                                                                                                                                                 |
| `middle`        | geode                                          | Blockname                    | keiner                           | Eine Schale zwischen dem Körper und `outline`, der Calcit einer modernen Amethystgeode                                                                                                                 |
| `budding`       | geode                                          | Blockname                    | keiner                           | Ersetzt Körperblöcke, die zur hohlen Mitte zeigen, wie knospender Amethyst. Braucht `fill`                                                                                                             |
| `buddingChance` | geode                                          | 0.0 bis 1.0                  | `0.083`                          | Wie viele dieser Körperblöcke knospen                                                                                                                                                                  |
| `crystal`       | geode                                          | Blockname                    | keiner                           | Wächst in die Höhlung neben einem `budding`-Block, wie eine Amethystgruppe                                                                                                                             |
| `crystalChance` | geode                                          | 0.0 bis 1.0                  | `0.35`                           | An wie vielen dieser Stellen einer wächst                                                                                                                                                              |
| `crack`         | geode                                          | 0.0 bis 1.0                  | `0`                              | Die Chance, dass eine Geode aufgebrochen ist: eine Röhre von der Mitte durch jede Schicht zu einer Seite, gefüllt mit `fill`. Moderne Amethystgeoden nehmen `0.95`                                     |

### Platzierung

*formen*

| Schlüssel          | Genutzt von             | Wert                 | Standard                | Was er macht                                                                                                                                                                                                                                      |
| ------------------ | ----------------------- | -------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surface`          | decoration, tree, spire | Liste von Blocknamen | keine                   | Worauf sie sitzt. Spire: der Block, auf dem die Basis stehen muss, oder von dem sie hängt, wenn `hanging` `true` ist. Ein Eintrag nennt einen Block, einen Zustand oder einen Metawert, in den Formen eines [Ersetzungsziels](#ziele-für-replace) |
| `whole`            | spire, vent             | boolean              | `false`                 | `true`: nur dort platzieren, wo jeder ihrer Blöcke passt. `false`: die passenden Blöcke platzieren und den Rest auslassen                                                                                                                         |
| `seeSky`           | decoration              | boolean              | `true`                  | `true`: nur dort setzen, wo der Himmel zu sehen ist. `false`: wird gesetzt, ob der Himmel zu sehen ist oder nicht                                                                                                                                 |
| `checkStay`        | decoration              | boolean              | `true`                  | `true`: nur dort setzen, wo der Block auch bestehen bliebe. `false`: wird ohne diese Prüfung gesetzt                                                                                                                                              |
| `stackHeight`      | decoration              | int oder Bereich     | `1`                     | Wie viele übereinandergestapelt werden                                                                                                                                                                                                            |
| `scatterX`         | decoration, tree        | int                  | `8`                     | Wie weit sie seitlich streut                                                                                                                                                                                                                      |
| `scatterY`         | decoration, tree        | int                  | `4`                     | Wie weit sie senkrecht streut                                                                                                                                                                                                                     |
| `scatterZ`         | decoration, tree        | int                  | `8`                     | Wie weit sie seitlich streut                                                                                                                                                                                                                      |
| `rarity`           | alle                    | int                  | keiner (`400` für belt) | Eine Platzierung pro so viele Chunks. Bei einem belt bestimmt das den Abstand der Gürtel; bei jeder anderen Form lässt es nur einen Chunk von so vielen überhaupt seine `attempts` würfeln. `field` ignoriert es                                  |
| `rarityIsPerChunk` | alle                    | boolean              | `false`                 | `true`: `rarity` ist stattdessen die Anzahl Platzierungen pro Chunk. `false`: `rarity` behält seine übliche Bedeutung                                                                                                                             |

### Bäume

*formen*

```json
{
  "shape": { "type": "tree", "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves", "height": { "min": 4, "max": 7 }, "surface": ["minecraft:grass"] }
}
```

Ein `tree` ohne `log` oder `leaves` generiert nichts und sagt das im Log. Nennst du ein `structure` oder mehrere unter `structures`, wird an jeder Stelle diese Vorlage gesetzt, statt einen Baum zu generieren, und dann braucht es weder `log` noch `leaves`; ein Baum aus einer Vorlage liest `turns`, `mirrors`, `integrity`, `lootTable` und `locateAs` genau wie ein `imprint`.

| Schlüssel | Genutzt von | Wert      | Standard | Was er macht                                                         |
| --------- | ----------- | --------- | -------- | -------------------------------------------------------------------- |
| `log`     | tree        | Blockname | keiner   | Der Stammblock                                                       |
| `leaves`  | tree        | Blockname | keiner   | Der Blätterblock                                                     |
| `vines`   | tree        | boolean   | `false`  | `true`: Ranken von den Blättern hängen lassen. `false`: keine Ranken |

### Vorlagen setzen

*formen*

| Schlüssel    | Genutzt von   | Wert              | Standard | Was er macht                                                                                                                                                                                                                                                                                     |
| ------------ | ------------- | ----------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structure`  | imprint, tree | `namespace:name`  | keine    | Die Vorlage, die gesetzt wird                                                                                                                                                                                                                                                                    |
| `integrity`  | imprint, tree | 1 bis 100         | `100`    | Prozentsatz der Blöcke der Vorlage, die tatsächlich erscheinen                                                                                                                                                                                                                                   |
| `lootTable`  | imprint, tree | `namespace:path`  | keine    | Die Beutetabelle, aus der jede Truhe in der gesetzten Vorlage beim ersten Öffnen gefüllt wird, ebenso jeder andere Behälter, der eine annimmt, etwa eine Shulker-Kiste oder die Kiste eines Mods. Gilt für `structure` und jeden Eintrag von `structures`; jede Truhe würfelt ihren eigenen Seed |
| `respawn`    | imprint       | Objekt            | keine    | Bringt die gesetzte Vorlage zurück, nachdem Spieler sie geleert haben. [Wiederkehrende Strukturen](#wiederkehrende-strukturen)                                                                                                                                                                   |
| `structures` | imprint, tree | Liste             | keine    | Mehrere Vorlagen zur Auswahl, eine davon wird jedes Mal gesetzt. Jeder Eintrag ist `{ "structure": "namespace:name", "weight": 3 }` oder ein bloßer Name für gleiche Chancen. Überschreibt `structure`                                                                                           |
| `turns`      | imprint, tree | Liste             | beliebig | Wie herum sie gesetzt werden darf: `none`, `quarter`, `half`, `threequarter`. Einträge dürfen ein `weight` tragen. Weggelassen sind alle vier gleich wahrscheinlich                                                                                                                              |
| `mirrors`    | imprint, tree | Liste             | keine    | Sie zusätzlich spiegeln: `none`, `leftright`, `frontback`, mit optionalem `weight`. Ein Eintrag mit eigenem Gewicht ist ein Objekt mit `mirror` und `weight`, etwa `{ "mirror": "leftright", "weight": 2 }`, ein `turns`-Eintrag genauso mit `turn`                                              |
| `at`         | imprint       | zwei int, x und z | keine    | Genau einmal an diesen Blockkoordinaten an der Oberfläche setzen, wenn dieser Chunk generiert, statt nach Zufall. Siehe [Strukturen an genauen Stellen](#strukturen-an-genauen-stellen)                                                                                                          |
| `locateAs`   | imprint, tree | Text              | keiner   | Jede Struktur, die dieser Eintrag setzt, unter diesem Namen eintragen, sodass `/locate <name>` die nächste findet. Siehe [Platzierte Strukturen finden](#platzierte-strukturen-finden)                                                                                                           |

Für eine Form, die kein eingebauter Typ abdeckt, ist `imprint` der Weg: Baue sie als `.nbt`-Vorlage und setze diese, mit `structures` zum Abwechseln, `turns` und `mirrors` zum Drehen und `integrity`, um sie rauer aufzulösen als die Datei, die du gezeichnet hast.

### Strukturen an genauen Stellen

*formen*

Vanilla-Strukturen legst du mit `structureAt` in den `terrain`-Einstellungen auf genaue Punkte fest, als `structure=x,z`-Einträge, einer pro Zeile: `"structureAt": ["villages=1000,-500"]`. **x und z sind Blockkoordinaten, keine Chunkkoordinaten**, und die Struktur generiert in dem Chunk, in dem dieser Block liegt; der Brunnen eines Dorfs steht genau auf diesem Block, andere Strukturen beginnen dort, wo das Spiel sie in diesem Chunk beginnen würde. Ein Eintrag pro gewünschtem Exemplar. Ihr Abstand, ihre Trennung, ihr Mindestspawnabstand und die Prüfungen auf flachen Boden treten alle beiseite – die Stelle ist damit Sache des Packs, und zwei Punkte, die näher als einen Chunk beieinander liegen, setzen zwei Strukturen in denselben Chunk. Einmal gesetzt, setzt sich die Struktur in ihrem Chunk nach den üblichen Regeln auf den Boden.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAt": ["villages=1000,-500", "Fortress=-2000,300"]
  }
}
```

| Einstellung   | Typ                       | Standard | Was sie macht                                                                                                                                                                                                                                                                                                     |
| ------------- | ------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAt` | Liste von `structure=x,z` | keine    | Legt eine Vanilla-Struktur auf eine genaue Stelle fest, ein Eintrag je gewünschtem Vorkommen. x und z sind Blockkoordinaten, und die Struktur generiert in dem Chunk, der diesen Block enthält; ihr Abstand, ihre Trennung, ihre Mindestentfernung vom Spawn und ihre Prüfung auf ebenen Boden treten alle zurück |

Ein `imprint`-Eintrag legt genauso fest, mit `"at": [x, z]` in seiner Form, und setzt sie genau einmal an diesen Koordinaten an der Oberfläche, sobald dieser Chunk generiert, statt nach Zufall. Das lässt sich mit `locateAs` kombinieren, eine festgelegte Struktur ist also auch per /locate auffindbar.

### Platzierte Strukturen finden

*formen*

Ein `imprint`-Eintrag mit `"locateAs": "Crypt"` registriert jede Struktur, die er platziert, unter diesem Namen, und `/locate Crypt` zeigt dann auf die nächste davon, mit dem Namen in der Tab-Vervollständigung. Finden lassen sich nur Strukturen, die schon generiert wurden, denn Pack-Strukturen werden beim Erzeugen der Chunks nach Zufall platziert und nicht auf einem Raster, das das Spiel vorhersagen könnte. Die Namen liegen im Spielstand der Welt, überstehen also Neustarts und funktionieren auf Servern. Ein so registrierter Name kann mit `gotoPlaceLevels` auch eine eigene Berechtigung bekommen, sodass ein Pack getrennt von den Vanilla-Strukturen festlegt, wer zu seinen eigenen Strukturen versetzt werden darf.

Eine Strukturensuche findet Vanilla-Strukturen nur dort, wo der Generator der Dimension der Oberwelt-, Nether- oder End-Generator ist (`Village`, `Mansion`, `Temple`, `Mineshaft`, `Stronghold` und `Monument` in der Oberwelt, `Fortress` im Nether, `EndCity` im End); ein Superflat-, Void- oder anderer Generator hat keinen, den man fragen könnte, daher finden diese Namen dort nichts. Während eine Suche läuft, antwortet ein zweites `/locate` oder `/goto`, dass schon eine Suche läuft, und startet keine weitere. Die gemerkten Orte eines Namens zählen jeden Ort nur einmal, und der nächste wird flach gemessen, ohne Höhe.

### Schlüssel für Felder und Adern

*formen*

| Schlüssel   | Genutzt von | Wert                            | Standard                | Was er macht                                                                                                                                                                                                                                                 |
| ----------- | ----------- | ------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `field`     | field       | Objekt                          | `{ "type": "speckle" }` | Wie das Feld errechnet wird. Dieselben Schlüssel wie das `field` einer Härtegruppe, beschrieben unter [Das Feld](03-blocks-and-items-2.md#das-feld): `speckle` mit `chances` und `spread`, oder `seeded` mit `cell`, `seeds`, `reach`, `arms` und `armReach` |
| `threshold` | field, vein | 0.0 bis 1.0                     | `0.5` (`0.4` bei vein)  | Wie stark das Feld an einem Block sein muss, bevor dort gesetzt wird. Niedriger füllt mehr                                                                                                                                                                   |
| `fade`      | field       | int                             | `0`                     | Lässt das Band oben ausfransen statt glatt zu enden: über die obersten so vielen Blöcke des Höhenbereichs sinkt die Chance jedes Blocks Stufe für Stufe, dieselbe Optik, die die Engine `deepStone` am Übergang zur Welt darüber gibt                        |
| `pattern`   | vein        | `default`, `banded` oder `tube` | `default`               | Das Aussehen der Lagerstätte: ein verzerrter Klumpen, alle paar Blöcke gestapelte Schichten oder hohle Röhren, die sich durchs Gestein winden                                                                                                                |
| `density`   | vein        | 0.0 bis 1.0                     | `1.0`                   | Der Anteil der passenden Blöcke, die wirklich gesetzt werden, eine Münze pro Block                                                                                                                                                                           |
| `rich`      | vein        | Blockname                       | keiner                  | Gesetzt im obersten Fünftel des Feldbereichs über `threshold`, dem Herz der Lagerstätte, statt der Blöcke des Eintrags                                                                                                                                       |
| `poor`      | vein        | Blockname                       | keiner                  | Gesetzt in den unteren zwei Fünfteln dieses Bereichs, dem Rand, statt der Blöcke des Eintrags; die Mitte sind die Blöcke des Eintrags selbst. Eine weggelassene Stufe setzt dort die Blöcke des Eintrags                                                     |
| `richAt`    | vein        | 0.0 bis 1.0                     | `0.88`                  | Wo in diesem Bereich die reiche Stufe beginnt: `0.88` hält den reichen Block auf das stärkste Achtel der Lagerstätte, eine kleinere Zahl macht den reichen Kern dicker, `1.0` lässt gar keinen reichen Block zu                                              |
| `poorAt`    | vein        | 0.0 bis 1.0                     | `0.4`                   | Wo die eigenen Blöcke des Eintrags beginnen: darunter wird der `poor`-Block gesetzt, `0.4` gibt also einen Rand aus den unteren zwei Fünfteln und `0.0` gar keinen armen Rand. Auf `richAt` begrenzt                                                         |

### Gürtel

*formen*

Ein `belt` ist eine Kugel, die weit größer als ein Chunk ist, gedacht für Gesteinsregionen statt für Erzadern. Sein `radius` ist die Größe der Kugel, und jeder Chunk rechnet für sich selbst aus, wo die Kugeln in seiner Nähe anfangen, aus dem Welt-Seed und dem Namen des Eintrags – ein Gürtel kommt also vollständig heraus, egal in welcher Reihenfolge die Chunks generiert werden, und es wird nie etwas in einen Nachbar-Chunk geschrieben.

```json
{
  "shape": { "type": "belt", "radius": 32, "rarity": 400 }
}
```

Ein Gürtel ignoriert `attempts` und `spread`, weil er pro Chunk statt pro Versuch gesetzt wird. `minHeight` und `maxHeight` sind das Band, in dem die Mittelpunkte liegen, und die Kugel reicht um `radius` über dieses Band hinaus. `replace` entscheidet, was er frisst, und `biomes` sowie die Grenzen für Temperatur und Niederschlag werden am Mittelpunkt geprüft – ein Gürtel erscheint also entweder ganz oder gar nicht, statt an einer Biomgrenze abgeschnitten zu werden.

Der Aufwand wächst mit der dritten Potenz von `radius`, und ein niedriger `rarity`-Wert vervielfacht ihn, fang also bei den Standardwerten an und erhöhe den Radius langsam.

### Felder

*formen*

Ein `field` setzt nichts an einem Punkt und alles auf einmal. Statt eine Stelle zu wählen und darum herum eine Form zu bauen, stellt es jedem Block im Chunk zwischen `minHeight` und `maxHeight` eine Frage und setzt dort, wo die Antwort mindestens `threshold` ist. Es ist dieselbe Frage, die Härtegruppen stellen, beide beschreiben also dieselben Adern, und ein Pack kann eine Gruppe und einen Eintrag bauen, die zusammenpassen.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:stone"],
  "minHeight": 8,
  "maxHeight": 48,
  "shape": {
    "type": "field",
    "threshold": 0.6,
    "field": { "type": "speckle", "spread": 0.15 }
  }
}
```

| Schlüssel   | Pflicht | Wert        | Standard | Was er macht                                                                          |
| ----------- | ------- | ----------- | -------- | ------------------------------------------------------------------------------------- |
| `threshold` | nein    | 0.0 bis 1.0 | `0.5`    | Wie stark das Feld sein muss, bevor ein Block gesetzt wird                            |
| `field`     | ja      | Objekt      | keiner   | Dasselbe Objekt wie bei einer Härtegruppe, mit denselben Arten `speckle` und `seeded` |

Ein niedriger `threshold` nimmt fast das ganze Feld und gibt breite Bänder, ein hoher nimmt nur die Mitte jedes Klumpens und gibt kleine verstreute Taschen. Mit `speckle` bekommst du viele feine Sprenkel, mit `seeded` rundere Flecken oder, sobald es Arme hat, Knoten mit Ranken, die sich einander entgegenstrecken.

Wie ein Gürtel übergeht ein Feld `attempts` und `spread`, da es je Chunk statt je Versuch gefragt wird, und es schreibt nie in einen Nachbar-Chunk. Es ergibt sich aus dem Welt-Seed und dem eigenen Namen des Eintrags, derselbe Seed gibt also immer dieselben Adern, und zwei Einträge mit verschiedenen Namen decken sich nie. `replace`, `adjacent`, `biomes` und die Klimagrenzen gelten wie sonst auch.

Eine `field`-Ader ist die eine Form, die du beschreibst statt auswählst. Sie nutzt dasselbe Gitter wie die Härtegruppen: `seeded` mit ein paar Armen ergibt Knoten mit Ranken, die zu ihren Nachbarn hinüberreichen, also eine Ader statt eines Klumpens, und `threshold` entscheidet, wie viel davon fest genug zum Setzen ist:

```json
{
  "shape": {
    "type": "field",
    "threshold": 0.4,
    "field": { "type": "seeded", "cell": 10, "reach": 6.0, "arms": 3, "armReach": 5.0 }
  }
}
```

Diese Schlüssel kommen in ein eigenes `field`-Objekt, nicht neben `type`, denn `type` sagt an der Form ja bereits `field`.

## Verteilung

*die welt generieren*

Ein `spread`-Block mit einem `type`.

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht. Ein Schlüssel, der für einen Typ vermerkt ist, wird nur von diesem Typ gelesen.

```json
{
  "spread": {
    "type": "centered",
    "center": 32,
    "range": 12,
    "smoothness": 3,
    "veinHeight": 24,
    "veinDiameter": 12,
    "verticalDensity": 16,
    "horizontalDensity": 32,
    "offsetMin": 0,
    "offsetMax": 2,
    "ceiling": false
  }
}
```

| Typ         | Wohin er die Dinge setzt                                |
| ----------- | ------------------------------------------------------- |
| `even`      | Irgendwo zwischen den Höhen, gleichmäßig. Der Standard  |
| `centered`  | Zu einer Höhe hin gewichtet, mit dem Abstand ausdünnend |
| `sprawl`    | Fraktale Adern über einen Höhenbereich                  |
| `terrain`   | Der Oberfläche folgend                                  |
| `cavern`    | Auf Höhlenböden oder an Höhlendecken                    |
| `submerged` | Unter Wasser oder einer anderen Flüssigkeit             |

| Schlüssel           | Genutzt von | Wert                       | Standard                | Was er macht                                                                                                                                                                                                                                                                                             |
| ------------------- | ----------- | -------------------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`              | allen       | eine der Verteilungen oben | `even`                  | Welche Verteilung                                                                                                                                                                                                                                                                                        |
| `center`            | centered    | int                        | Mitte des Höhenbereichs | Die Höhe, um die es sich sammelt                                                                                                                                                                                                                                                                         |
| `range`             | centered    | int                        | halber Höhenbereich     | Wie weit es von dieser Höhe reicht                                                                                                                                                                                                                                                                       |
| `smoothness`        | centered    | 1 bis 8                    | `2`                     | Wie viele Würfe von `range` zusammengezählt werden. Das Band reicht etwa bis `range` mal die Hälfte dieser Zahl von `center` aus, jeder Wurf macht es also breiter, und innerhalb davon sammeln sich mehr der Adern nahe `center`. Beim Standardwert `2` reicht das Band nach beiden Seiten `range` weit |
| `veinHeight`        | sprawl      | int                        | der Höhenbereich        | Wie hoch eine Ader ist                                                                                                                                                                                                                                                                                   |
| `veinDiameter`      | sprawl      | int                        | `12`                    | Wie breit eine Ader ist                                                                                                                                                                                                                                                                                  |
| `verticalDensity`   | sprawl      | 1 bis 100                  | `16`                    | Wie dicht sie senkrecht ist                                                                                                                                                                                                                                                                              |
| `horizontalDensity` | sprawl      | 1 bis 100                  | `32`                    | Wie dicht sie waagerecht ist                                                                                                                                                                                                                                                                             |
| `offsetMin`         | terrain     | int                        | `0`                     | Kleinster Abstand zur Oberfläche                                                                                                                                                                                                                                                                         |
| `offsetMax`         | terrain     | int                        | `offsetMin`             | Größter Abstand zur Oberfläche                                                                                                                                                                                                                                                                           |
| `ceiling`           | cavern      | boolean                    | `false`                 | `true`: an die Höhlendecke hängen statt auf den Boden setzen. `false`: auf den Boden setzen                                                                                                                                                                                                              |

## Strukturkarten

*die welt generieren*

Eine Strukturkarte setzt Vorlagen auf einem Raster zu einem benannten Bauwerk zusammen, weit über die 32-Block-Grenze einer einzelnen `.nbt`-Datei hinaus. Jede Ebene wird als Zeilen einzelner Zeichen gezeichnet, ein Zeichen je Zelle, und stapelt sich eine Zellhöhe über die Ebene davor. Höchstens 8 Ebenen zu 8 mal 8 Zellen, was bei der Standardzelle von 32 eine Kantenlänge von 256 Blöcken ergibt, die Bauhöhe der Vanilla-Welt.

`<namespace>/structuremaps/*.json`

```json
{
  "name": "Castle",
  "cell": 32,
  "ground": 0,
  "spacing": 64,
  "chance": 25,
  "at": [128, -64],
  "dimensions": [0],
  "layers": [
    {
      "palette": { "a": "mypack:keep_base", "b": ["mypack:wall=3", "mypack:wall_broken=1"] },
      "map": ["aba",
              "b.b",
              "aba"]
    },
    {
      "palette": { "a": "mypack:keep_top" },
      "map": [".a.",
              "...",
              ".a."]
    }
  ]
}
```

Eine Karte kann auch unter das Gelände absinken und die Spawner und Truhen füllen, die ihre Vorlagen enthalten:

```json
{
  "cell": 24,
  "depth": [8, 20],
  "spacing": 48,
  "chance": 30,
  "spawners": ["minecraft:zombie=3", "minecraft:skeleton=2", "mypack:angry_cow"],
  "loot": "minecraft:chests/simple_dungeon",
  "layers": [
    {
      "palette": { "a": "mypack:dungeon_rooms" },
      "map": ["aa",
              "aa"]
    }
  ]
}
```

Eine Karte lässt sich auf gewählte Biome beschränken und vom Spawnpunkt fernhalten:

```json
{
  "cell": 32,
  "spacing": 48,
  "chance": 40,
  "biomeTypes": ["FOREST", "PLAINS"],
  "noOceans": true,
  "minDistanceFromSpawn": 200,
  "dimensions": [-1],
  "dimensionsAreBlacklist": true,
  "layers": [
    {
      "palette": { "a": "mypack:ruin" },
      "map": ["a"]
    }
  ]
}
```

| Einstellung              | Typ                      | Standard      | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------------ | ------------------------ | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`                   | Text                     | der Dateiname | Wie die Karte in den Logs heißt                                                                                                                                                                                                                                                                                                                                                                                        |
| `cell`                   | Zahl                     | `32`          | Der Rasterabstand in Blöcken, bis 48. Eine Vorlage, die kleiner ist als die Zelle, sitzt in der Zellecke, sodass Stücke in voller Größe nahtlos aneinanderstoßen                                                                                                                                                                                                                                                       |
| `ground`                 | Zahl                     | `0`           | Welche Ebene auf der Geländeoberfläche aufsetzt. Ebenen davor graben sich ein, so bekommt ein Bauwerk Keller                                                                                                                                                                                                                                                                                                           |
| `at`                     | zwei Zahlen              | keiner        | Setzt eine Kopie an genaue Blockkoordinaten, so wie `structureAt` ein Dorf festlegt                                                                                                                                                                                                                                                                                                                                    |
| `spacing`                | Zahl                     | `0`           | Verstreut Kopien auf einem Raster in diesem Chunkabstand, mit einem Versatz, der aus dem Weltseed kommt. `0` verstreut keine, eine Karte nur mit `at` baut also genau einmal                                                                                                                                                                                                                                           |
| `chance`                 | Zahl                     | `100`         | Der Prozentanteil der Rasterplätze, die eine Kopie bauen                                                                                                                                                                                                                                                                                                                                                               |
| `depth`                  | Zahl oder zwei Zahlen    | keiner        | Versenkt das Bauwerk ins Gelände: Der Boden der Bodenebene liegt so viele Blöcke unter der abgetasteten Oberfläche statt auf ihr. Zwei Zahlen sind ein Kleinst- und ein Größtwert, und jede Kopie lost ihren eigenen aus dem Weltseed aus. Gilt für Kopien, die die Karte verteilt oder mit `at` festsetzt; eine Karte, die ein Dorf oder eine Stadt platziert, setzt ihre `ground`-Ebene weiterhin auf die Oberfläche |
| `spawners`               | Liste von Entitäts-IDs   | keiner        | Der Mob für jeden Spawner in den Vorlagen der Karte, der ohne Mob oder nur mit einem Schwein gespeichert wurde. Ein Eintrag kann eine Gewichtung tragen, etwa `id=2`; ein Spawner, der mit einem anderen Mob als einem Schwein gespeichert wurde, behält ihn. Eine ID, die nichts registriert (die Entitätsvariante eines Packs bei `vanillaClients` auf `true`), fällt aus der Auslosung heraus                       |
| `loot`                   | Beutetabellen-ID         | keiner        | Die Beutetabelle für jede Truhe und Redstone-Truhe in den Vorlagen der Karte, die ohne Beutetabelle und ohne Gegenstände gespeichert wurde; eine Truhe, die mit einem von beidem gespeichert wurde, bleibt unverändert                                                                                                                                                                                                 |
| `respawn`                | Objekt                   | keiner        | Bringt das Bauwerk zurück, nachdem Spieler es geleert haben. [Wiederkehrende Strukturen](#wiederkehrende-strukturen)                                                                                                                                                                                                                                                                                                   |
| `dimensions`             | Liste von IDs oder Namen | alle          | Dimensionen, in denen die Karte bauen darf, nach ID oder `namespace:name` einer Dimensionsdatei des Packs                                                                                                                                                                                                                                                                                                              |
| `dimensionsAreBlacklist` | true/false               | `false`       | `true`: `dimensions` nennt die Dimensionen, die übersprungen werden. `false`: es nennt die einzigen, in denen gebaut wird                                                                                                                                                                                                                                                                                              |
| `biomes`                 | Liste von Biom-IDs       | alle          | Biome, in denen die Karte bauen darf, geprüft in der Mitte ihrer Grundfläche. Ein Name ohne Namensraum wird zuerst im Namensraum des Packs versucht                                                                                                                                                                                                                                                                    |
| `biomeTypes`             | Liste von Text           | alle          | Biomtypen (`FOREST`, `SANDY`, `OCEAN`), in denen die Karte bauen darf, zu `biomes` hinzugefügt                                                                                                                                                                                                                                                                                                                         |
| `biomesAreBlacklist`     | true/false               | `false`       | `true`: `biomes` und `biomeTypes` sind die zu meidenden. `false`: sie sind die zu nutzenden                                                                                                                                                                                                                                                                                                                            |
| `minDistanceFromSpawn`   | Zahl                     | `0`           | Keine Kopie wird näher als so viele Blöcke am Weltspawn gebaut                                                                                                                                                                                                                                                                                                                                                         |
| `noOceans`               | true/false               | `false`       | `true`: keine Kopie wird gebaut, wo die Mitte der Grundfläche ein Ozeanbiom ist                                                                                                                                                                                                                                                                                                                                        |
| `layers`                 | Liste                    | keine         | Die Ebenen, von unten nach oben, jede mit `palette` und `map`                                                                                                                                                                                                                                                                                                                                                          |

Eine Palette nennt Vorlagen per Registry-Schlüssel aus dem `<namespace>/structures/` eines Packs.

| Wert                                        | Was er macht                                                                                                                                                                   |
| ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `"a": "mypack:keep"`                        | Jede `a`-Zelle dieser Ebene setzt diese Vorlage                                                                                                                                |
| `"a": ["mypack:wall=3", "mypack:broken=1"]` | Jede `a`-Zelle lost die Liste nach Gewicht aus, aus dem Weltseed und dem Platz der Zelle – zwei Kopien des Bauwerks unterscheiden sich, aber dieselbe Welt baut immer dasselbe |
| `.`                                         | Eine leere Zelle, nichts wird gesetzt                                                                                                                                          |

Jede Kopie lost eine der vier Ausrichtungen aus dem Weltseed aus, und das ganze Bauwerk dreht sich gemeinsam, Vorlagen eingeschlossen – Mauern, die sich über Zellen hinweg treffen, treffen sich also weiterhin. Die Bodenebene setzt auf der abgetasteten Geländeoberfläche unter der Mitte des Bauwerks auf. Jeder Chunk baut nur seinen eigenen Ausschnitt des Rasters, ein Bauwerk über viele Chunks entsteht also ohne kaskadierende Generierung, in welcher Reihenfolge die Chunks auch laden. Ein [Dorfgrundstück](#dorfgrundstücke) vom Typ `template` kann in seinem `structure` ebenfalls eine Karte nennen, die Komposition wird dann zum Dorfgebäude.

Eine Karte schneidet ins Gelände: Jeder Block, den eine Vorlage enthält, Luft eingeschlossen, ersetzt, was dort war, während eine leere Zelle oder der Raum um eine kleinere Vorlage fest bleibt. Die Luft jedes Raums gehört deshalb in die Vorlage, und ein Schacht braucht seine Zellen bis zur Oberfläche.

## Wiederkehrende Strukturen

*die welt generieren*

Eine Struktur kann wiederkommen, nachdem Spieler sie geleert haben: ihre Truhen füllen sich neu, ihre Spawner setzen sich zurück, ihre Mobs kehren zurück, und kaputte Wände können wieder aufgebaut werden. Füge ein `respawn`-Objekt zu einer Strukturkarte, einer Höhlenregion, einem Dorfgrundstück oder zur `shape` eines `imprint`-Eintrags der Weltgenerierung hinzu.

```json
{
  "cell": 24,
  "at": [128, -64],
  "loot": "minecraft:chests/simple_dungeon",
  "respawn": { "after": 1200, "playerDistance": 48, "loot": "emptied", "rebuild": "broken" },
  "layers": [
    {
      "palette": { "a": "mypack:crypt" },
      "map": ["a"]
    }
  ]
}
```

| Schlüssel        | Typ        | Standard  | Was er macht                                                                                                                                                                                                                                                                                                                                 |
| ---------------- | ---------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `after`          | Zahl       | keiner    | Sekunden von einem Reset zum nächsten, gezählt ab dem Bau der Struktur. Mindestens `10`; `0` schaltet das Wiederkehren aus. Pflichtangabe                                                                                                                                                                                                    |
| `playerDistance` | Zahl       | `64`      | Kein Reset, solange ein Spieler innerhalb dieser Blockanzahl um die Struktur steht, bis `256`; es wird 15 Sekunden später erneut versucht                                                                                                                                                                                                    |
| `loot`           | Text       | `emptied` | Welche Truhen sich aus der Beutetabelle neu füllen, mit der sie gebaut wurden, wie unten aufgelistet                                                                                                                                                                                                                                         |
| `spawners`       | true/false | `true`    | `true`: setzt jeden Spawner wieder so, wie er gebaut wurde, mit Mob und Timings. `false`: Spawner werden nicht zurückgesetzt                                                                                                                                                                                                                 |
| `mobs`           | true/false | `true`    | `true`: setzt die Mobs zurück, die die Vorlage enthält. Nur bei Imprints, Höhlenregionen und Strukturkarten. `false`: die Mobs werden nicht zurückgesetzt                                                                                                                                                                                    |
| `mobCap`         | Zahl       | `0`       | Die meisten Mobtypen der Vorlage, die nach einem Reset in der Struktur leben, bis `64`. `0` ist so viele, wie die Vorlage enthält. Ein Wert außerhalb von `0` bis `64` wird ins Log geschrieben, und `0` wird verwendet. Gezählt werden alle Mobs, die die Vorlage enthält, und es wirkt nur bei Imprints, Höhlenregionen und Strukturkarten |
| `keepPortals`    | true/false | `false`   | `true`: Ein Neuaufbau lässt jeden Portalblock und jeden Portwegblock, der in der Struktur steht, unberührt, sodass ein darin platziertes Gate erhalten bleibt. Gilt für Strukturkarten, Dörfer, Abdrücke, Höhlenregionen und Verliese                                                                                                        |
| `skipClaimed`    | true/false | `false`   | `true`: Kein Zurücksetzen findet statt, solange ein Chunk der Struktur von einem Spieler oder Team beansprucht ist; es wird 15 Sekunden später erneut versucht                                                                                                                                                                               |
| `rebuild`        | Text       | `none`    | Welche Blöcke wieder gesetzt werden, wie unten aufgelistet                                                                                                                                                                                                                                                                                   |

| Wert                | Was er macht                                                                                                                     |
| ------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `loot: "none"`      | Truhen bleiben unberührt                                                                                                         |
| `loot: "emptied"`   | Nur eine Truhe, in der nichts mehr liegt, füllt sich neu; eine, die noch Gegenstände enthält, behält sie                         |
| `loot: "all"`       | Jede Truhe wird geleert und neu gefüllt                                                                                          |
| `rebuild: "none"`   | Keine Blöcke werden wieder gesetzt                                                                                               |
| `rebuild: "broken"` | Ein Vorlagenblock wird nur dort wieder gesetzt, wo jetzt Luft oder etwas Ersetzbares steht, damit Spielerbauten erhalten bleiben |
| `rebuild: "full"`   | Jeder Vorlagenblock wird erneut gesetzt, über dem, was dort steht                                                                |

Ein Neubau, der Portale stehen lässt und auf Ansprüche wartet:

```json
{
  "respawn": { "after": 1200, "rebuild": "full", "keepPortals": true, "skipClaimed": true }
}
```

Nur die Truhen, die beim Bau der Struktur eine Beutetabelle hatten, füllen sich neu. Ein Reset wartet, bis jeder Chunk, den die Struktur abdeckt, geladen ist, und lädt oder erzeugt nie einen; eine Struktur in nicht geladenem Land wird zurückgesetzt, sobald ein Spieler sie das nächste Mal in den Bereich holt. Strukturen, die vor dem Hinzufügen von `respawn` durch das Pack gebaut wurden, werden nicht verfolgt. Alles läuft auf dem Server, Spieler brauchen nichts zu installieren.

## Prozedurale Verliese

*Erzeugung der Welt*

Ein Verlies ist ein vergrabenes, mehrstöckiges Bauwerk aus Räumen, Gängen und Schächten. Der Mod plant es aus dem Weltseed, statt es aus Vorlagen zu stempeln, daher ergibt derselbe Seed dasselbe Verlies. Jeder Chunk schreibt nur seinen eigenen Teil des Verlieses, und ein Chunk lädt oder erzeugt nie einen Nachbarn, um seinen Anteil fertigzustellen. RDPL liefert kein Verlies-Thema mit, daher muss ein Pack mindestens eines mitbringen, sonst setzen seine Verliese nichts. Aussehen, Mobs und Beute eines Verlieses kommen alle aus seinem Thema.

`<namespace>/dungeons/*.json` für Verliese, `<namespace>/dungeonthemes/*.json` für Themen

### Verliesdatei

```json
{
  "name": "Old Crypt",
  "themes": ["mypack:stone_crypt=3", "mypack:mossy_crypt=2", "mypack:sand_tomb"],
  "dimensions": [0],
  "chance": 75,
  "minDistance": 600,
  "minDistanceFromSpawn": 200,
  "noOceans": true,
  "biomeTypes": ["OCEAN", "RIVER"],
  "biomesAreBlacklist": true,
  "locateAs": "Crypt",
  "sizes": [
    { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20], "maxRoomSize": 9 },
    { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] }
  ],
  "surfaceBuffer": 7,
  "levelHeight": [5, 8],
  "roomSize": [5, 15],
  "corridor": { "width": 3, "height": 3 },
  "loops": 25,
  "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" },
  "roomKinds": [
    { "kind": "hall", "weight": 10 },
    { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
      "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" }
  ],
  "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2"], "extra": "few" },
  "boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss" },
  "shafts": ["ladder=2", "spiral=2", "stairs=1"],
  "difficulty": "norm",
  "support": { "depth": 12 },
  "decay": { "base": 20, "perDepth": 25 },
  "levelRules": [
    { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "lootBonus": 1 }
  ],
  "respawn": { "after": 3600, "playerDistance": 64, "loot": "emptied", "spawners": true, "rebuild": "broken" },
  "retrogen": true
}
```

| Schlüssel                | Typ                                  | Standard                         | Was er macht                                                                                                                                                                                                                                                                             |
| ------------------------ | ------------------------------------ | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`               | true/false                           | `false`                          | `true`: das Verlies wird auch in Chunks gebaut, die gespeichert wurden, bevor es existierte, wenn die Einstellung `retrogen` an ist. Jeder Chunk vermerkt das mit einem eigenen Token, und ein Chunk, den eine Strukturkarte beansprucht, wird übersprungen. Siehe [Retrogen](#retrogen) |
| `requires`               | Liste von Zeichenketten              | keine                            | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie in jeder Definition                                                                                                                                                                                    |
| `name`                   | Text                                 | der Dateiname                    | Name in Logs                                                                                                                                                                                                                                                                             |
| `themes`                 | Liste aus `id` oder `id=Gewicht`     | keiner, Pflicht                  | Der Thema-Pool. Jeder Standort zieht daraus ein Thema. Ein Thema, das Biom, Dimension oder Höhe des Standorts ausschließt, fällt weg. Bleibt keines übrig, bekommt der Standort kein Verlies                                                                                             |
| `dimensions`             | Liste von IDs oder Namen             | `[0]`, die Oberwelt              | Dimensionen, in denen ein Verlies entstehen darf, nach ID oder `namespace:name` einer Dimensionsdatei des Packs                                                                                                                                                                          |
| `dimensionsAreBlacklist` | true/false                           | `false`                          | `true`: `dimensions` nennt die zu meidenden Dimensionen. `false`: `dimensions` nennt die einzigen Dimensionen, in denen der Dungeon entstehen darf                                                                                                                                       |
| `chance`                 | 1 bis 100                            | `75`                             | Prozent der Standorte mit Verlies, einmal pro Standort aus dem Weltseed gewürfelt                                                                                                                                                                                                        |
| `minDistance`            | 0 bis 100000 Blöcke                  | `600`                            | Mindestabstand zwischen zwei Standorten dieses Verlieses oder seiner `group`, gemessen an der größeren der Achsen x und z                                                                                                                                                                |
| `group`                  | Text                                 | die eigene ID des Verlieses      | Verliese in einer Gruppe halten ihre Standorte um den größten `minDistance` der Gruppe auseinander                                                                                                                                                                                       |
| `minDistanceFromSpawn`   | 0 bis 100000 Blöcke                  | `0`                              | Ein Standort so nah am Weltspawn wird abgelehnt                                                                                                                                                                                                                                          |
| `noOceans`               | true/false                           | `true`                           | `true`: lehnt einen Standort ab, dessen Biom in der Mitte ein Ozean ist. `false`: ein Ozean in der Mitte ist erlaubt                                                                                                                                                                     |
| `biomes`                 | Liste von Biom-IDs                   | keine                            | Biomfilter, wie bei Worldgen-Einträgen                                                                                                                                                                                                                                                   |
| `biomeTypes`             | Liste von Biomtyp-Namen              | keine                            | Biomfilter nach Typ, etwa `OCEAN` oder `RIVER`. Themen fügen eigene Filter hinzu                                                                                                                                                                                                         |
| `biomesAreBlacklist`     | true/false                           | `false`                          | `true`: `biomes` und `biomeTypes` nennen die zu meidenden Biome. `false`: sie nennen die einzigen Biome, in denen der Dungeon entstehen darf                                                                                                                                             |
| `at`                     | `[x, z]` oder eine Liste davon       | keine                            | Fixiert ein Verlies auf genaue Blockkoordinaten. Umgeht `chance`, `minDistance` und den Biomfilter, so wie `at` eine Struktur auf der Strukturkarte festpinnt                                                                                                                            |
| `locateAs`               | Text                                 | keine                            | Registriert jeden Standort unter diesem Namen, sodass `/locate <name>` einen davon findet. Es funktioniert, bevor der Chunk erzeugt ist                                                                                                                                                  |
| `sizes`                  | Liste von Größenobjekten             | die vier eingebauten Größen      | Der Größenwurf für jeden Standort. Siehe Größentabelle                                                                                                                                                                                                                                   |
| `shrink`                 | 0 bis 100 Prozent                    | `0`                              | Das Feld jeder Ebene ist um diesen Anteil schmaler als das darüber, bis hinab zu einer Untergrenze der halben Grundfläche                                                                                                                                                                |
| `surfaceBuffer`          | 0 bis 64 Blöcke                      | `7`                              | Feste Deckschicht zwischen der Decke der obersten Ebene und der Oberfläche                                                                                                                                                                                                               |
| `minY`                   | Block-y                              | der Weltboden                    | Der tiefste Boden, den eine Ebene annehmen darf. Ebenen, die nicht mehr passen, werden nicht gebaut                                                                                                                                                                                      |
| `levelHeight`            | `[min, max]`, 4 bis 64               | `[5, 8]`                         | Blockhöhe einer Ebene von Boden bis Decke. Die gewürfelte Höhe gilt pro Ebene. Räume werden auf diese minus 2 begrenzt                                                                                                                                                                   |
| `roomSize`               | `[min, max]`, 3 bis 64               | `[5, 15]`                        | Bereich von Breite und Tiefe der Räume. Ein Minimum unter Gangbreite plus 2 wird darauf angehoben, und das Log vermerkt es                                                                                                                                                               |
| `corridor`               | `{ "width", "height" }`              | `{ 3, 3 }`                       | Größe der Verbindungen zwischen Räumen. Breite ist 1 bis 5. Höhe ist 2 bis zur niedrigsten `levelHeight` minus 2                                                                                                                                                                         |
| `loops`                  | 0 bis 100 Prozent                    | `25`                             | Zusätzliche Verbindungen zwischen Räumen über den Spannbaum hinaus, als Anteil der möglichen Nachbarpaare                                                                                                                                                                                |
| `rolls`                  | Objekt von Element zu Grad           | keine                            | Grade für die 13 Auslosungen, wie unten aufgeführt. Einmal pro Verlies gewürfelt. Eine fehlende Auslosung ist `none`                                                                                                                                                                     |
| `roomKinds`              | Liste von Raumart-Objekten           | ein `hall`                       | Die typisierten Räume und ihre Gewichte. Siehe Raumarten                                                                                                                                                                                                                                 |
| `entrance`               | Objekt                               | `{ "types": ["simple"] }`        | Wie das Verlies die Oberfläche erreicht. Siehe Eingang, Boss und Schächte                                                                                                                                                                                                                |
| `boss`                   | Objekt                               | keiner                           | Der Bossraum. Siehe Eingang, Boss und Schächte                                                                                                                                                                                                                                           |
| `shafts`                 | Liste von `type` oder `type=Gewicht` | `ladder`                         | Die Verbindungsarten zwischen Ebenen: `ladder`, `spiral` und `stairs`                                                                                                                                                                                                                    |
| `difficulty`             | Voreinstellungsname oder Objekt      | `"norm"`                         | Wie viele Räume Mobs bekommen, wie die Ränge steigen und wie oft Spawner auftauchen. Siehe Voreinstellungstabelle                                                                                                                                                                        |
| `support`                | Objekt, `true` oder `false`          | `{ "depth": 8 }`                 | Wie weit eine Säule von einem Boden über Luft oder Flüssigkeit nach unten gefüllt wird. `false` schaltet diesen Durchgang ab                                                                                                                                                             |
| `decay`                  | Objekt                               | `{ "base": 15, "perDepth": 20 }` | Stärke der Verfallsblöcke: `base` ist der Start, `perDepth` kommt mit der Tiefe hinzu. Jeweils 0 bis 100                                                                                                                                                                                 |
| `levelRules`             | Liste                                | keine                            | Überschreibungen nach Tiefe. Siehe Tiefenregeln                                                                                                                                                                                                                                          |
| `respawn`                | Objekt                               | keiner                           | Dasselbe Objekt wie bei Wiederkehrende Strukturen. Gilt für das ganze Verlies                                                                                                                                                                                                            |

Die Größenobjekte legen die Form jeder Größe fest. Die Schlüssel einer Größe sind:

```json
{ "sizes": [
  { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
  { "name": "medium", "weight": 25, "footprint": 112, "levels": [4, 7], "rooms": [15, 30] },
  { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] },
  { "name": "vast", "weight": 20, "footprint": 176, "levels": [8, 11], "rooms": [25, 50] }
] }
```

| Schlüssel     | Typ                     | Standard                            | Was er macht                                                                                                                                                                                                                                                                                                        |
| ------------- | ----------------------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | Text                    | `size` und seine Position           | Name in Logs                                                                                                                                                                                                                                                                                                        |
| `weight`      | 1 bis 1000000           | `1`                                 | Anteil der Größe am Größenwurf                                                                                                                                                                                                                                                                                      |
| `footprint`   | 48 bis 176 Blöcke       | `112`                               | Seite des quadratischen Feldes, in dem die Ebenen liegen                                                                                                                                                                                                                                                            |
| `levels`      | `[min, max]`, 1 bis 64  | `[4, 7]`                            | Anzahl der Ebenen, gleichverteilt gewürfelt                                                                                                                                                                                                                                                                         |
| `rooms`       | `[min, max]`, 1 bis 400 | `[15, 30]`                          | Räume pro Ebene, gleichverteilt gewürfelt                                                                                                                                                                                                                                                                           |
| `maxRoomSize` | 3 to 64                 | Maximum von `roomSize` des Dungeons | Größte Breite oder Tiefe eines einfachen Raums in dieser Größe. Sie darf das Maximum von `roomSize` des Verlieses nicht überschreiten; unterhalb ihres Minimums wird sie ignoriert. Vorlagenräume und ein Boss-`size` behalten ihre eigene Größe, und eine Raumart, deren `minSize` größer ist, wird zu einer Halle |

Eine Schwierigkeitsvoreinstellung setzt die Standardwerte für die Mob-Seite eines Verlieses. Ein Objekt darf eine `preset` als Basis nennen und dann jeden der Schlüssel unten ändern.

```json
{ "difficulty": { "preset": "hard", "spawners": 40, "entranceMobs": false } }
```

| Voreinstellung oder Schlüssel | Spawner | Aufstieg | Max. Rang | Knoten-Rang | Boss-Rang | Blöcke pro Spawner | Mobs am Eingang |
| ----------------------------- | ------- | -------- | --------- | ----------- | --------- | ------------------ | --------------- |
| `baby`                        | 30      | 0        | 0         | 0           | 0         | 371                | `false`         |
| `noob`                        | 40      | 10       | 1         | 1           | 1         | 248                | `false`         |
| `norm`                        | 50      | 20       | 1         | 1           | 2         | 180                | `false`         |
| `hard`                        | 60      | 30       | 2         | 2           | 3         | 136                | `true`          |
| `nuts`                        | 70      | 50       | 2         | 2           | 4         | 50                 | `true`          |

Jeder Schlüssel, den ein Objekt auslässt, kommt aus seiner Voreinstellung und, wenn es keine nennt, aus `norm`. Die Ränge laufen von 0 für `common` bis 4 für `boss`.

| Schlüssel          | Typ                 | Standard               | Was er macht                                                                                                                                                                                            |
| ------------------ | ------------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `preset`           | Voreinstellungsname | `norm`                 | Die Voreinstellung, die die übrigen Schlüssel ändern                                                                                                                                                    |
| `spawners`         | 0 bis 100           | aus der Voreinstellung | Prozent der Räume, die Mobs bekommen                                                                                                                                                                    |
| `promote`          | 0 bis 100           | aus der Voreinstellung | Prozentuale Chance pro Schritt, dass der Mob-Rang eines Raums um eine Stufe steigt                                                                                                                      |
| `maxTier`          | 0 bis 4             | aus der Voreinstellung | Höchster Rang, auf den die Beförderung einen gewöhnlichen Raum hebt. Kein Raum der untersten Ebene liegt unter der Hälfte davon, abgerundet, und die Ebenen darüber steigen Schritt für Schritt dorthin |
| `nodeTier`         | 0 bis 4             | aus der Voreinstellung | Niedrigster Rang der Räume, in denen mehrere Wege zusammentreffen                                                                                                                                       |
| `bossTier`         | 0 bis 4             | aus der Voreinstellung | Höchster Rang, auf den die Beförderung diese Verbindungsräume hebt. Der Bossraum nimmt seinen Rang stattdessen vom Boss-Mob                                                                             |
| `blocksPerSpawner` | 1 bis 100000        | aus der Voreinstellung | Spawner-Dichte, in Verlies-Blöcken pro Spawner                                                                                                                                                          |
| `entranceMobs`     | true oder false     | aus der Voreinstellung | `true`: Der Eingangsraum bekommt Mobs, wenn seine Raumart keine Spawner-Anzahl setzt. `false`: In diesem Fall bekommt er keine                                                                          |

Die 13 Auslosungen benennen je ein Merkmal. Ein Grad legt die Chance fest, dass das Merkmal erscheint, wie die nächste Tabelle zeigt.

```json
{ "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" } }
```

| Auslosung     | Was sie steuert                                                                                                                        |
| ------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `outside`     | Ein Raum darf ein Erdloch zur Oberfläche öffnen                                                                                        |
| `liquids`     | Tümpel in Gruben und in manchen Räumen                                                                                                 |
| `subrooms`    | Trennwände, die einen Raum in zwei teilen                                                                                              |
| `islands`     | Inseln, die in Gruben stehen                                                                                                           |
| `pillars`     | Säulen in Räumen                                                                                                                       |
| `symmetry`    | Ein gespiegelter Zwilling einer Säule oder eines Tümpels                                                                               |
| `variability` | Ein Raum darf aus seinem Thema eine andere Blockvariante wählen                                                                        |
| `degeneracy`  | Wie viel Verfall die Blöcke des Raums annehmen                                                                                         |
| `complexity`  | Wie viele Merkmale jeder Raum zu bekommen versucht                                                                                     |
| `vertical`    | Wie stark sich die Raumhöhen innerhalb einer Ebene unterscheiden und wie oft ein Raum ein oder zwei Blöcke unter den Ebenenboden sinkt |
| `entrances`   | Zusätzliche Schächte von anderen Räumen der obersten Ebene zur Oberfläche, genutzt, wenn `entrance.extra` nicht gesetzt ist            |
| `fences`      | Zäune um Gruben und Erdlöcher                                                                                                          |
| `naturals`    | Eine schlichte Kastenhalle wird zu einem Höhlenraum                                                                                    |

| Grad     | Chance |
| -------- | ------ |
| `none`   | 0      |
| `few`    | 10     |
| `some`   | 30     |
| `plenty` | 50     |
| `heaps`  | 90     |
| `always` | 100    |

Ein Grad kann auch als Objekt von Gewichten geschrieben werden, etwa `{ "none": 5, "few": 30 }`, das pro Verlies nach Gewicht einen Grad würfelt. Ein Objekt aus lauter Nullen ist ein Fehler und wird ignoriert.

### Raumarten

Die Raumarten legen fest, was jeder Raum enthält. Ein Verlies ohne `roomKinds` bekommt eine einzige schlichte Raumart `hall`.

```json
{ "roomKinds": [
  { "kind": "hall", "weight": 10 },
  { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
    "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" },
  { "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "maxPerLevel": 1 }
] }
```

| Schlüssel              | Typ                                                 | Standard                      | Was er macht                                                                                                                                                                                     |
| ---------------------- | --------------------------------------------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `kind`                 | Text                                                | Pflicht                       | Der Name in Logs. `hall` ist der schlichte Raum                                                                                                                                                  |
| `weight`               | 1 bis 1000000                                       | `1`                           | Anteil der Raumart am Wurf für jeden Raum                                                                                                                                                        |
| `minLevel`, `maxLevel` | 0 bis 64                                            | jede Ebene                    | Die Ebenen, auf denen sie auftauchen darf, von oben mit 0 gezählt                                                                                                                                |
| `maxPerDungeon`        | 0 bis 100000                                        | keine                         | Die meisten Räume dieser Art in einem Verlies. Wird schon beim Planen angewendet, damit die Obergrenze genau hält                                                                                |
| `maxPerLevel`          | 0 bis 100000                                        | keine                         | Die meisten Räume dieser Art auf einer Ebene                                                                                                                                                     |
| `minSize`              | `[x, z]`                                            | das Mindestmaß des Raums      | Die kleinste Grundfläche, die die Raumart braucht. Ein Raum in einem zu kleinen Platz fällt auf `hall` zurück                                                                                    |
| `height`               | `[min, max]`, 3 bis 64                              | die Ebenenhöhe minus 2        | Innenhöhe des Raums                                                                                                                                                                              |
| `shapes`               | Liste von `type` oder `type=Gewicht`                | `box`                         | Die Form des Raums: `box`, `pillared`, `ring`, `pit`, `cross` oder `cave`                                                                                                                        |
| `templates`            | Liste von `id` oder `id=Gewicht`                    | keine                         | Strukturvorlagen für diese Raumart. Jeder Raum dieser Art würfelt eine aus. Siehe Vorlagen im Verlies                                                                                            |
| `yOffset`              | -64 bis 64                                          | `0`                           | Wie weit über dem Ebenenboden die Zeile 0 der Vorlage sitzt                                                                                                                                      |
| `turns`                | Liste von `none`, `quarter`, `half`, `threequarter` | beliebig                      | Die Drehungen, die eine Vorlage annehmen darf, wie bei einem Abdruck                                                                                                                             |
| `decor`                | Liste von Dekorator-Namen                           | keine                         | Die Dekoratoren des Themas, die im Raum laufen. Siehe Thema-Dekoratoren                                                                                                                          |
| `mobs`                 | Text                                                | `common`                      | Der Mob-Rang oder die Spawn-Gruppe des Themas für die Spawner des Raums                                                                                                                          |
| `loot`                 | Text                                                | `basic`                       | Der Beutesatz des Themas für die Truhen des Raums                                                                                                                                                |
| `spawners`             | 0 bis 100 Prozent, oder `[min, max]`                | aus `difficulty`              | Spawner pro Raum. Eine Zahl ist eine Chance, ein Paar ist ein Anzahlbereich                                                                                                                      |
| `chests`               | 0 bis 100 Prozent, oder `[min, max]`                | aus `difficulty`              | Truhen pro Raum, in denselben Formen wie `spawners`                                                                                                                                              |
| `rolls`                | Objekt                                              | die Auslosungen des Verlieses | Grad-Überschreibungen nur für diese Raumart                                                                                                                                                      |
| `decay`                | 0 bis 100 Prozent, oder true/false                  | `0`                           | Prozent, die zur Verfallsstärke in den Räumen dieser Art addiert werden. Bei einer Vorlagenart lässt `true` den Verfall die eigenen Blöcke der Vorlage erreichen, was er standardmäßig nicht tut |
| `node`                 | true/false                                          | `false`                       | `true`: Markiert den Raum als Knotenpunkt, der einen höheren Mob-Rang und eine zusätzliche Truhe bekommt. `false`: Ein gewöhnlicher Raum                                                         |

### Eingang, Boss und Schächte

```json
{ "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2", "mypack:crypt_gate"], "extra": "few" },
"boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss", "count": 2, "decor": ["carpet", "lamps"] },
"shafts": ["ladder=2", "spiral=2", "stairs=1"] }
```

| Schlüssel                   | Typ                                                         | Standard                                             | Was er macht                                                                                                                           |
| --------------------------- | ----------------------------------------------------------- | ---------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `entrance.types`            | Liste von `simple`, `spiral` oder `toproom`, mit `=Gewicht` | `simple`                                             | Wie der obere Teil des Verlieses die Oberfläche erreicht                                                                               |
| `entrance.topRoomTemplates` | Liste von `id` oder `id=Gewicht`                            | keine, ein Bauwerk oder eine Ruine aus dem Verfahren | Vorlagen für einen oberen Raum. Wird mit `toproom` verwendet                                                                           |
| `entrance.extra`            | Grad (siehe Tabelle der Auslosungen)                        | die Auslosung `entrances`                            | Die Chance auf einen zweiten Schacht von anderen Räumen der obersten Ebene zur Oberfläche                                              |
| `boss.templates`            | Liste von `id` oder `id=Gewicht`                            | keine                                                | Vorlagen für den Bossraum                                                                                                              |
| `boss.size`                 | `[min, max]`, 3 bis 64                                      | keine                                                | Grundfläche des Bossraums                                                                                                              |
| `boss.height`               | `[min, max]`, 3 bis 64                                      | keine                                                | Innenhöhe des Bossraums                                                                                                                |
| `boss.mob`                  | Rang- oder Spawn-Gruppenname                                | `boss`                                               | Die Mobs des Spawners im Bossraum                                                                                                      |
| `boss.loot`                 | Name eines Beutesatzes                                      | `boss`                                               | Der Beutesatz der einen Truhe im Bossraum                                                                                              |
| `boss.count`                | 1 bis 16                                                    | `1`                                                  | Spawner im Bossraum                                                                                                                    |
| `boss.decor`                | Liste von Dekoratornamen                                    | keine                                                | Die Dekoratoren des Themas, die im Bossraum laufen, wie `decor` in einer Raumart. Sie laufen nicht in einem Bossraum aus einer Vorlage |
| `shafts`                    | Liste von `type` oder `type=Gewicht`                        | `ladder`                                             | Der Verbindungstyp zwischen zwei Ebenen: `ladder`, `spiral` oder `stairs`                                                              |

Ein Verlies ohne `boss` hat keinen Bossraum: Jeder Raum auf der untersten Ebene ist ein gewöhnlicher Raum.

### Tiefenregeln

Eine Ebenenregel ändert einige Schlüssel für die Ebenen ab einer bestimmten Tiefe nach unten. `fromDepth` läuft von 0.0 auf der obersten Ebene bis 1.0 auf der untersten. Die letzte Regel, deren Tiefe bei oder über der Tiefe einer Ebene liegt, gewinnt, und zwar je Schlüssel einzeln.

```json
{ "levelRules": [
  { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "difficulty": { "spawners": 70 }, "decay": { "base": 35, "perDepth": 25 }, "lootBonus": 1 }
] }
```

| Schlüssel    | Typ                             | Standard                | Was er macht                                                                                                |
| ------------ | ------------------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------- |
| `fromDepth`  | 0.0 bis 1.0                     | Pflicht                 | Die Tiefe, ab der die Regel gilt. Eine Regel ohne sie oder außerhalb des Bereichs fällt weg                 |
| `theme`      | Thema-ID                        | das Thema des Verlieses | Das Thema für diese Ebenen                                                                                  |
| `rolls`      | Objekt                          | keine                   | Grad-Überschreibungen für diese Ebenen                                                                      |
| `difficulty` | Voreinstellungsname oder Objekt | keine                   | Eine Schwierigkeit für diese Ebenen                                                                         |
| `decay`      | Objekt                          | keiner                  | Ein Verfallsobjekt für diese Ebenen                                                                         |
| `lootBonus`  | Zahl                            | keiner                  | Wird zu jeder Truhenstufe auf diesen Ebenen addiert                                                         |
| `roomKinds`  | Liste von Raumart-Objekten      | keine                   | Raumarten für diese Ebenen. Eine Regel mit diesem Schlüssel fügt nicht den schlichten Standard `hall` hinzu |

### Themen

Ein Thema ist ein Look: die Blöcke jedes Teils des Verlieses, die Mobs, die Beute und die Dekoratoren. Die Themendatei ist ein einziges Objekt.

```json
{
  "name": "Stone Crypt",
  "weight": 1,
  "dimensions": [0],
  "biomeTypes": ["FOREST=3", "PLAINS", "HILLS"],
  "notBiomeTypes": ["SANDY"],
  "biomes": [],
  "notBiomes": ["minecraft:mushroom_island"],
  "minY": 10,
  "maxY": 60,
  "blocks": {
    "walls": [ { "block": "minecraft:stonebrick", "weight": 5 },
               { "block": "minecraft:stonebrick", "meta": 1, "weight": 2 } ],
    "floors": [ { "block": "minecraft:stonebrick" } ],
    "ceilings": [ { "block": "minecraft:stonebrick" } ],
    "pillars": [ { "block": "minecraft:stone_slab" } ],
    "fencing": [ { "block": "minecraft:iron_bars" } ],
    "liquid": [ { "block": "minecraft:water" } ],
    "cave": [ { "block": "minecraft:cobblestone" } ],
    "air": [ { "block": "minecraft:air" } ],
    "support": [ { "block": "minecraft:cobblestone" } ],
    "decay": [ { "block": "minecraft:stonebrick", "meta": 2 }, { "block": "minecraft:cobblestone" },
               { "block": "minecraft:gravel" }, { "block": "minecraft:air" } ]
  },
  "mobs": {
    "common": ["minecraft:zombie=3", "minecraft:skeleton=3"],
    "hard": ["minecraft:cave_spider"],
    "brute": ["minecraft:creeper"],
    "elite": ["minecraft:witch"],
    "boss": ["mypack:crypt_lord"]
  },
  "spawnGroups": [
    { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "chance": 60, "kinds": ["library"] }
  ],
  "loot": {
    "weak": [ { "table": "minecraft:chests/simple_dungeon", "weight": 1, "minLevel": 0, "maxLevel": 2 } ],
    "basic": [ { "table": "minecraft:chests/simple_dungeon", "minLevel": 0, "maxLevel": 6 } ],
    "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "minLevel": 2, "maxLevel": 6 } ],
    "boss": [ { "table": "mypack:chests/crypt_boss" } ],
    "library": [ { "table": "mypack:chests/books" } ]
  },
  "decorators": {
    "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
    "carpet": { "type": "floorPatch", "block": ["minecraft:carpet"], "percent": 60 },
    "cobweb": { "type": "scatter", "block": ["minecraft:web"], "on": "ceiling", "per100": 4 }
  },
  "rolls": { "degeneracy": { "none": 50, "few": 5, "some": 15, "plenty": 50, "heaps": 10 } },
  "difficulty": "norm",
  "lootLevels": 6,
  "lootBonus": 0
}
```

| Schlüssel                                            | Typ                                         | Standard                  | Was er macht                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------------------------------- | ------------------------------------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                           | Liste von Zeichenketten                     | keine                     | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie in jeder Definition                                                                                                                                                                                                                                         |
| `name`                                               | Text                                        | der Dateiname             | Name in Logs                                                                                                                                                                                                                                                                                                                                  |
| `weight`                                             | Zahl                                        | `1`                       | Anteil des Themas am Themenwurf eines Verlieses                                                                                                                                                                                                                                                                                               |
| `dimensions`, `dimensionsAreBlacklist`               | Liste von IDs oder Namen, true/false        | alle Dimensionen          | Dimensionsfilter wie bei einem Verlies, IDs oder `namespace:name`                                                                                                                                                                                                                                                                             |
| `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` | Listen, Einträge dürfen `name=Gewicht` sein | alle Biome                | Biomfilter nach Name, nach Typ, und die beiden Ausschlüsse. Ein Gewicht ist der Anteil dieses Bioms, daher lässt sich aus mehreren Themen ein Pool pro Biom bauen                                                                                                                                                                             |
| `minY`, `maxY`                                       | Block-y                                     | die Grenzen des Verlieses | Das Band, in dem Boden oben und unten im Verlies liegen müssen. Ein Standort, der darin keinen Raum hat, verliert das Thema                                                                                                                                                                                                                   |
| `blocks`                                             | Objekt aus Listen                           | `walls` Pflicht           | Die Blockfamilien, wie die nächste Tabelle zeigt. Jeder Eintrag ist ein Blockobjekt                                                                                                                                                                                                                                                           |
| `mobs`                                               | Objekt von Rang zu Liste                    | keine                     | Die Mobs jedes Rangs. Siehe Mob-Ränge im Verlies                                                                                                                                                                                                                                                                                              |
| `spawnGroups`                                        | Liste                                       | keine                     | Benannte Gruppen von Mobs mit einem Tiefenbereich, den Raumarten, in die sie gehören, und einer `chance` von 0 bis 100 (Standard 100), dass eine Gruppe für einen Spawner überhaupt in Betracht gezogen wird. Eine Gruppe, deren Chance ausfällt, wird übersprungen, wie eine außerhalb ihres Tiefenbereichs                                  |
| `loot`                                               | Objekt von Satz zu Liste                    | keine                     | Die Truhen-Einträge jedes Beutesatzes. Siehe Beutesätze                                                                                                                                                                                                                                                                                       |
| `lootLevels`                                         | 1 bis 12                                    | `6`                       | Die oberste Truhenstufe. Die Truhenstufe kommt aus der Tiefe, skaliert auf diesen Wert, plus `lootBonus`                                                                                                                                                                                                                                      |
| `lootBonus`                                          | Zahl                                        | `0`                       | Wird zu jeder Truhenstufe im Thema addiert                                                                                                                                                                                                                                                                                                    |
| `swampy`                                             | true/false                                  | `false`                   | `true`: Der Boden jedes gewöhnlichen Raums (nicht der Eingangs-, Boss-, Höhlen- oder Grubenräume und nicht eines Raums aus einer Vorlage) ist der `liquid`-Block des Themas, auf Höhe der Gehfläche. Türstufen, Schächte und Säulen bleiben trocken. `false`: Böden sind trocken                                                              |
| `swampPercent`                                       | 1 bis 100                                   | `100`                     | Wird mit `swampy` verwendet. Der Anteil des Bodens, der flüssig ist. `100`: der ganze Boden, wie bei `swampy` allein. Weniger: einzelne runde Tümpel von etwa fünf Blöcken Durchmesser und einem Block Tiefe mit trockenem Boden dazwischen, verteilt nach einem Seed des Raums. Türstufen, Schächte und Säulen bleiben in jedem Fall trocken |
| `decorators`                                         | Objekt von Name zu Dekorator                | keine                     | Dekoratoren, die Raumarten und der `boss` des Dungeons in `decor` nennen dürfen. Siehe Thema-Dekoratoren                                                                                                                                                                                                                                      |
| `rolls`, `difficulty`, `decay`                       | wie beim Verlies                            | keine                     | Standardwerte des Themas. Der eigene Wert des Verlieses gewinnt, danach die Tiefenregeln                                                                                                                                                                                                                                                      |
| `append`                                             | Text oder Liste von Thema-IDs               | keiner                    | Macht die Datei zu einem Anhang an diese Themen. Siehe Thema-Anhänge                                                                                                                                                                                                                                                                          |

Ein Blockobjekt nimmt `block`, die Block-ID, und optional `meta`, das standardmäßig 0 ist, `weight`, das standardmäßig 1 ist und mindestens 1 sein muss, und `properties`, eine Zuordnung von Blockzustandsnamen zu Werten. Jedes Verlies wählt pro Familie einen Block, und der Wurf `variability` lässt einen Raum einen anderen wählen.

Ein Familieneintrag kann auch als Text geschrieben werden, `id`, `id:meta`, `id=weight` oder `id:meta=weight`, und das `block` eines Objekts kann die Meta als Suffix tragen, `minecraft:wool:14`. Ein Block, den nichts registriert, etwa einer aus einem nicht installierten Mod, wird mit einer Logzeile ausgelassen, und die Familie greift auf die Ersatzwerte zurück, die die nächste Tabelle zeigt.

Die Blockfamilien und ihre Ersatzwerte:

| Familie    | Verwendet für                                                             | Wenn das Thema sie auslässt        |
| ---------- | ------------------------------------------------------------------------- | ---------------------------------- |
| `walls`    | Raumwände. In jedem Thema Pflicht                                         | keiner, die Datei wird ignoriert   |
| `floors`   | Raumböden                                                                 | der Wandblock                      |
| `ceilings` | Raumdecken                                                                | der Wandblock                      |
| `pillars`  | Säulen und die Säulenteile der Räume                                      | der Wandblock                      |
| `fencing`  | Zäune um Gruben und Erdlöcher                                             | der Wandblock                      |
| `liquid`   | Tümpel                                                                    | Wasser                             |
| `cave`     | Höhlenräume                                                               | der Wandblock                      |
| `air`      | Offener Raum in Räumen und Gängen                                         | Luft                               |
| `support`  | Säulen unter einem Boden über Luft oder Flüssigkeit und unter dem Eingang | der Bodenblock                     |
| `stairs`   | Treppenschächte                                                           | Treppen aus Steinziegeln           |
| `slabs`    | Spiral- und Treppenschächte, wo die Treppen eine Stufe brauchen           | eine glatte Steinziegelplatte      |
| `decay`    | Die verwitterten Blöcke, von mild bis am schlimmsten                      | keiner, daher setzt Verfall nichts |

```json
{ "blocks": {
  "walls": [ { "block": "minecraft:stonebrick", "weight": 5 }, { "block": "minecraft:stonebrick", "meta": 1, "weight": 2 } ],
  "decay": [ { "block": "minecraft:stonebrick", "meta": 2 }, { "block": "minecraft:cobblestone" }, { "block": "minecraft:air" } ]
} }
```

#### Mob-Ränge im Verlies

Die Mob-Ränge laufen in dieser Reihenfolge von 0 bis 4: `common`, `hard`, `brute`, `elite` und `boss`. Ein Rang ohne Mobs fällt auf den nächst niedrigeren Rang mit Mobs zurück. Bleibt keiner, wird der Spawner nicht gesetzt. Der `mobs`-Eintrag einer Raumart nennt einen Rang oder eine Spawn-Gruppe, und `difficulty` legt fest, wie weit die Ränge im Raum aufsteigen.

```json
{ "mobs": { "common": ["minecraft:zombie=3", "minecraft:skeleton=3"], "hard": ["minecraft:cave_spider"] } }
```

Ein Mob-Eintrag ist eine Entity-ID, mit optionalem `=Gewicht` und optionalem `{nbt}`-Suffix hinter der ID. Eine ID, die nichts registriert, fällt aus dem Wurf heraus.

```json
{ "spawnGroups": [ { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "tier": "common", "kinds": ["library"] } ] }
```

| Schlüssel              | Typ                      | Standard     | Was er macht                                                                                                   |
| ---------------------- | ------------------------ | ------------ | -------------------------------------------------------------------------------------------------------------- |
| `name`                 | Text                     | Pflicht      | Der Name, mit dem der `mobs`-Eintrag einer Raumart diese Gruppe auswählt                                       |
| `mobs`                 | Liste von Entity-IDs     | keine        | Die Mobs der Gruppe, wie bei einem Rang                                                                        |
| `weight`               | Zahl, mindestens 1       | `1`          | Anteil der Gruppe am Wurf                                                                                      |
| `minDepth`, `maxDepth` | 0.0 bis 1.0              | `0.0`, `1.0` | Der Tiefenbereich, in dem die Gruppe erscheint. Sind die beiden falsch herum geschrieben, werden sie getauscht |
| `kinds`                | Liste von Raumart-Namen  | beliebig     | Die Raumarten, in denen die Gruppe erscheinen darf                                                             |
| `tier`                 | einer der fünf Rangnamen | keiner       | Ein Rang, zu dem die Mobs der Gruppe gehören. Ein unbekannter Rang wird verworfen                              |

#### Beutesätze

Jeder Beutesatz ist eine Liste von Einträgen. Eine Truhe nimmt ihre Einträge aus dem Satz, den ihr Raum nennt, für einen Raum ist das standardmäßig `basic`, für den Bossraum `boss`. Die Sätze `weak`, `basic`, `treasure` und `boss` sind eingebaut, ein Pack darf eigene hinzufügen.

```json
{ "loot": { "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "weight": 2, "minLevel": 2, "maxLevel": 6 } ] } }
```

| Schlüssel  | Typ                | Standard   | Was er macht                                                                                    |
| ---------- | ------------------ | ---------- | ----------------------------------------------------------------------------------------------- |
| `table`    | Loot-Table-ID      | Pflicht    | Die Loot-Table aus Vanilla oder dem Pack, die die Truhe würfelt                                 |
| `weight`   | Zahl, mindestens 1 | `1`        | Anteil des Eintrags unter den Einträgen, die die Truhenstufe zulässt                            |
| `minLevel` | 0 oder mehr        | `0`        | Die niedrigste Truhenstufe, bei der der Eintrag verwendet wird                                  |
| `maxLevel` | Zahl               | jede Stufe | Die höchste Truhenstufe, bei der der Eintrag verwendet wird. Darf nicht unter `minLevel` liegen |

#### Thema-Dekoratoren

Ein Dekorator ist ein Objekt mit einem `type`, einem `block` (eine ID oder eine Liste von IDs) und den Zahlen, die sein Typ liest. Eine Raumart führt die Dekoratoren aus, die sie in `decor` nennt.

```json
{ "decorators": {
  "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
  "lamps": { "type": "torchLine", "block": ["minecraft:torch"], "gap": 6, "height": 2 },
  "carpet": { "type": "floorPatch", "block": ["minecraft:carpet@14", "minecraft:carpet@11", "minecraft:carpet@5"], "percent": 100, "pick": "room" },
  "gallery": { "type": "painting", "art": ["minecraft:pool", "minecraft:sea", "minecraft:sunset"], "gap": 5 },
  "loot": { "type": "fill", "loot": "treasure", "per100": 3 }
} }
```

| Schlüssel | Wert               | Standard | Was er macht                                                                                                                                                                                                                                                                                 |
| --------- | ------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pick`    | `cell` oder `room` | `cell`   | Wie eine `block`-Liste mit mehreren Einträgen verwendet wird. `cell`: Jeder gesetzte Block wählt seinen eigenen Eintrag, die Einträge mischen sich also. `room`: Jeder Raum wählt einen Eintrag, und jeder Block dieses Dekorators in dem Raum verwendet ihn, etwa eine Teppichfarbe je Raum |

| Typ          | Gelesene Zahlen (Standard)     | Was er setzt                                                                                                                                                                                                                                                                                                                                          |
| ------------ | ------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `wallLine`   | `height` (1), `gap` (1)        | Reihen von vier Blöcken entlang der Wände, jede `height` hoch, mit `gap` Blöcken zwischen den Reihen                                                                                                                                                                                                                                                  |
| `floorPatch` | `percent` (10)                 | Blöcke auf dem Boden, zu diesem Prozentsatz der Bodenfelder                                                                                                                                                                                                                                                                                           |
| `scatter`    | `per100` (3), `on` (floor)     | Blöcke zufällig auf dem Boden, der Decke oder den Wänden, `per100` mit 100 Chance pro Feld                                                                                                                                                                                                                                                            |
| `pillarsRow` | `height` (3), `gap` (2)        | Eine Reihe von Säulen durch die Mitte des Raums, `height` hoch, mit `gap` Abstand                                                                                                                                                                                                                                                                     |
| `bannerLine` | `gap` (4), `height` (2)        | Blöcke an den Wänden alle `gap` Blöcke, `height` über dem Boden                                                                                                                                                                                                                                                                                       |
| `torchLine`  | `gap` (4), `height` (2)        | Fackeln an den Wänden, auf dieselbe Weise wie eine Banner-Reihe                                                                                                                                                                                                                                                                                       |
| `painting`   | `gap` (4), `height` (2), `art` | Gemälde an den Wänden alle `gap` Blöcke, `height` über dem Boden. Ein `block` ist nicht nötig. `art` ist eine Gemälde-ID oder eine Liste davon, und jede Stelle nimmt eines, das dort an die Wand passt. Ohne `art` werden alle Gemälde verwendet, die ein Spieler aufhängen kann. Steht `pick` auf `room`, verwendet jeder Raum ein einziges Gemälde |
| `fill`       | `per100` (3), `loot` Pflicht   | Truhen auf den Wandfeldern, `per100` mit 100 Chance pro Feld, gefüllt aus dem benannten Beutesatz                                                                                                                                                                                                                                                     |

Ein `fill` ohne `loot`-Satz fällt weg, und ein `scatter`-`on`, das nicht `floor`, `ceiling` oder `wall` ist, wird verworfen, sodass der Streuwurf auf dem Boden landet.

### Thema-Anhänge

Ein Anhang ergänzt ein oder mehrere Themen, ohne sie zu ersetzen. Seine Datei hat einen Schlüssel `append`, und die Schlüssel, die sie schreibt, werden in jedes genannte Thema eingemischt.

```json
{
  "append": ["mypack:stone_crypt", "mypack:mossy_crypt"],
  "blocks": {
    "walls": [ { "block": "minecraft:stonebrick", "meta": 1, "weight": 4 } ],
    "remove:decay": [ { "block": "minecraft:air" } ]
  },
  "mobs": { "boss": ["mypack:crypt_lord_2"] },
  "lootBonus": 1
}
```

- Anhänge werden angewendet, nachdem jedes Basisthema jedes Packs geladen ist, in der Reihenfolge ihrer Ressourcenschlüssel, daher hängt das Ergebnis nicht von der Dateireihenfolge ab.
- In einem Anhang werden die Listenschlüssel ergänzt: die Blockfamilien in `blocks`, die Ränge in `mobs`, die Beutesätze in `loot`, `decorators`, `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` und `spawnGroups`.
- Ein Listenschlüssel mit dem Präfix `remove:` vor seinem Namen entfernt stattdessen Einträge. `"remove:walls"` entfernt einen Wandeintrag über seine Block-ID, und `"remove:decorators"` entfernt einen Dekorator über seinen Namen.
- Skalare Schlüssel ersetzen den Basiswert nur, wenn der Anhang sie schreibt: `weight`, `minY`, `maxY`, `lootLevels` und `lootBonus`. Auch die Schlüssel `rolls`, `difficulty` und `decay` ersetzen, wenn sie geschrieben sind.
- `name`, `dimensions` und `dimensionsAreBlacklist` bleiben so, wie das Basisthema sie hat.
- Ein Anhang, dessen Ziel kein Thema irgendeines Packs nennt, wird mit einem protokollierten Fehler übersprungen. Ein Anhang, der einem Thema alle Wände nehmen würde, wird nicht angewendet.

### Verliese platzieren

Standorte werden aus dem Weltseed gewählt. Ein Standort wird abgelehnt, wenn ein Filter scheitert, und ein abgelehnter Standort wird übersprungen statt wiederholt. Die Filter für Biom, Dimension und Höhe gehören dem Verlies selbst, und ein Thema ergänzt eigene in `dimensions`, den Biomlisten sowie `minY` und `maxY` des Themas.

- `dimensions` und `biomes` filtern, wo das Verlies entstehen darf, wie es die Worldgen-Einträge tun.
- `noOceans` lehnt einen Standort ab, dessen Biom in der Mitte ein Ozean ist. Das ist standardmäßig aktiv.
- `minDistance` hält die Standorte eines Verlieses auseinander. `group` lässt mehrere Verliese denselben Abstand teilen, und jedes behält den größten `minDistance` der Gruppe.
- `at` fixiert Kopien auf genaue Koordinaten und umgeht `chance`, `minDistance` und den Biomfilter.
- `locateAs` registriert jeden Standort unter einem Namen für `/locate`. Es findet einen Standort, auch bevor der Chunk erzeugt ist.

Ein Verlies belegt nur die Grundfläche seines Eingangs, damit Dörfer sich davon fernhalten. Wie ein gesetztes Bauwerk gefunden wird und wie die Karte aufgebaut ist, siehe [Wo es generieren darf](#wo-es-generieren-darf) und [Platzierte Strukturen finden](#platzierte-strukturen-finden).

### Vorlagen im Verlies

Eine Raumart darf `.nbt`-Vorlagen aus `<namespace>/structures/` des Packs nennen. Jeder Raum dieser Art würfelt eine Vorlage nach Gewicht. Der Raum übernimmt die Größe der Vorlage, gedreht um die Drehung des Raums, und welche Drehungen erlaubt sind, steht in `turns`. Zeile 0 der Vorlage sitzt `yOffset` Blöcke über dem Ebenenboden. Wie Vorlagen geschrieben und gesetzt werden, siehe [Vorlagen setzen](#vorlagen-setzen).

```json
{ "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "turns": ["none", "half"], "yOffset": 1, "maxPerLevel": 1 }
```

### Wiederkehrende Verliese

Ein Verlies nimmt dasselbe `respawn`-Objekt wie eine Struktur, und das Zurücksetzen gilt für das ganze Verlies. Jeder Chunk-Anteil des Verlieses wird als eigene Wiederherstellung erfasst, daher wartet ein Reset, bis jeder Chunk geladen ist, wie bei jeder Struktur. Was jeder Schlüssel bewirkt, siehe [Wiederkehrende Strukturen](#wiederkehrende-strukturen).

### Hinweise

- Ein Verlies wird jeweils einen Chunk nach dem anderen geschrieben, und kein Chunk lädt oder erzeugt seine Nachbarn, um seinen Anteil fertigzustellen.
- Derselbe Seed ergibt dasselbe Verlies, und Thema und Größe eines Standorts kommen aus dem Weltseed.
- Eine `depth` in einer Ebenenregel oder einer Spawn-Gruppe ist ein Anteil von 0.0 auf der obersten Ebene bis 1.0 auf der untersten, keine Blockzahl.
- Die `biomeTypes` eines Themas sind die Namen des Biom-Wörterbuchs aus 1.12.2 in Großbuchstaben, etwa `OCEAN`, `FOREST` und `PLAINS`.

## Dorfgrundstücke

*die welt generieren*

`<namespace>/villages/*.json`

Der Pfad der Datei ist der Name des Grundstücks, den `villagePieces` dann nennen kann, um es zu behalten oder wegzulassen.

Eine Datei hier fügt ein Stück hinzu, das Dörfer bauen können, neben den Vanilla-Stücken. Zwei Sorten, ausgewählt mit `type`.

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht. Ein Schlüssel, der für einen Typ vermerkt ist, wird nur von diesem Typ gelesen.

```json
{
  "type": "farm",
  "weight": 3,
  "leastCount": 1,
  "mostCount": 4,
  "width": 7,
  "height": 4,
  "depth": 9,
  "crops": ["simplecorn:corn", "minecraft:wheat"],
  "edge": "minecraft:log",
  "soil": "minecraft:farmland",
  "water": true,
  "rowWidth": 2,
  "structure": "mypack:blacksmith_shed",
  "integrity": 100,
  "villagers": 2,
  "villagerEntity": "mypack:jeweller",
  "villagerX": 1,
  "villagerY": 1,
  "villagerZ": 1,
  "profession": "minecraft:farmer",
  "career": 1,
  "ground": "minecraft:dirt",
  "apron": 2,
  "requires": ["mypack"]
}
```

### Jedes Grundstück

*dorfgrundstücke*

| Schlüssel    | Genutzt von | Wert                                   | Standard         | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------ | ----------- | -------------------------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`       | allen       | `farm` oder `template`                 | `farm`           | Welche Sorte Grundstück                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `weight`     | allen       | int                                    | `3`              | Wie oft dieses Grundstück gegenüber den anderen des Packs gezogen wird                                                                                                                                                                                                                                                                                                                                                                                                 |
| `leastCount` | allen       | int                                    | `1`              | Wenigstens so viele pro Dorf, bevor die Dorfgröße dazukommt                                                                                                                                                                                                                                                                                                                                                                                                            |
| `mostCount`  | allen       | int                                    | `4`              | Höchstens so viele pro Dorf, bevor die Dorfgröße dazukommt                                                                                                                                                                                                                                                                                                                                                                                                             |
| `width`      | allen       | int                                    | `7`              | Größe quer zum Weg                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `height`     | allen       | int                                    | `4`              | Höhe, die über dem Boden freigeräumt wird                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `depth`      | allen       | int                                    | `9`              | Größe vom Weg weg                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `apron`      | allen       | int                                    | `2`              | Wie weit der Boden unter dem Grundstück von der Straßenhöhe abweichen darf, bevor es abgelehnt oder an seiner Straße entlang verschoben wird: so viele Blöcke Auffüllung darunter oder Einschnitt in eine Erhebung darüber, und höchstens so viel zwischen seiner höchsten und tiefsten Ecke. Ein breites Grundstück im Hügelland braucht mehr. Hoch gesetzt terrassiert sich das Grundstück geradewegs in einen Hang, was an der falschen Stelle einen Berg auffrisst |
| `ground`     | allen       | Blockname                              | `minecraft:dirt` | Was am Hang darunter aufgefüllt wird                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `requires`   | allen       | Liste von Mod-IDs oder Pack-Namespaces | keine            | Das Grundstück bleibt weg, wenn nicht alle da sind                                                                                                                                                                                                                                                                                                                                                                                                                     |

Jedes Pack-Grundstück wird den Dörfern als ein Eintrag angeboten, `weight` entscheidet also, welches deiner Grundstücke gezogen wird, sobald ein Dorf nach einem fragt. Welches Grundstück eine Platzierung genutzt hat, steht in den eigenen Daten des Dorfes, es baut sich beim Laden also korrekt wieder auf.

### Äcker

*dorfgrundstücke*

Ein `farm` ist Vanillas Feld, beschrieben statt programmiert: ein Grundstück in der Größe, die du willst, mit einem Block eingefasst, gefüllt mit Reihen aus Erde, getrennt durch Wasserrinnen, bepflanzt mit einer Feldfrucht, die pro Block aus deiner Liste gezogen wird.

```json
{
  "type": "farm",
  "weight": 3,
  "width": 7,
  "depth": 9,
  "crops": ["simplecorn:corn"],
  "edge": "minecraft:log",
  "water": true,
  "rowWidth": 2
}
```

| Schlüssel  | Genutzt von | Wert                 | Standard             | Was er macht                                                                                                   |
| ---------- | ----------- | -------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------- |
| `crops`    | farm        | Liste von Blocknamen | Weizen               | Eine pro Block gepflanzt, in zufälliger Wachstumsstufe                                                         |
| `edge`     | farm        | Blockname            | `minecraft:log`      | Der Rahmen um das Grundstück                                                                                   |
| `soil`     | farm        | Blockname            | `minecraft:farmland` | Woraus die Reihen bestehen                                                                                     |
| `water`    | farm        | boolean              | `true`               | `true`: Eine Wasserrinne zwischen die Reihen legen. `false`: Zwischen den Reihen wird keine Wasserrinne gelegt |
| `rowWidth` | farm        | int                  | `2`                  | Wie breit jede Erdreihe ist                                                                                    |

### Aus Vorlagen gebaut

*dorfgrundstücke*

Ein `template` setzt stattdessen eine deiner `.nbt`-Strukturen, gedreht zum Dorfweg hin.

```json
{
  "type": "template",
  "weight": 2,
  "width": 9,
  "height": 6,
  "depth": 9,
  "structure": "mypack:blacksmith_shed",
  "lootTable": "mypack:chests/smithy",
  "orderSign": "Mine",
  "orderX": 3,
  "orderY": 1,
  "orderZ": 2
}
```

Ein `template`, dessen `structure` eine deiner [Strukturkarten](#strukturkarten) nennt, setzt die ganze Komposition als Grundstück. Die Größe des Grundstücks kommt dann aus der Karte, ihre Grundfläche und die gestapelten Ebenen mal der Zelle, `width`, `height`, `depth` und `integrity` werden also nicht gelesen. Ebenen vor dem `ground` der Karte graben sich als Keller nach unten, und gewichtete Palettenzellen losen weiter pro Gebäude, zwei Türme aus derselben Karte können sich also unterscheiden.

```json
{
  "type": "template",
  "weight": 2,
  "structure": "mypack:castle",
  "villagers": 4
}
```

| Schlüssel        | Genutzt von | Wert             | Standard         | Was er macht                                                                                                                                                        |
| ---------------- | ----------- | ---------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`      | template    | `namespace:name` | keine            | Die Vorlage, die gesetzt wird, oder eine deiner Strukturkarten, die dann die Größe des Grundstücks bestimmt                                                         |
| `integrity`      | template    | 1 bis 100        | `100`            | Prozentsatz der Blöcke der Vorlage, die erscheinen                                                                                                                  |
| `lootTable`      | template    | `namespace:path` | keine            | Die Beutetabelle, aus der jede Truhe in der gesetzten Vorlage beim ersten Öffnen gefüllt wird. Ein Grundstück, das eine Strukturkarte nennt, bleibt davon unberührt |
| `respawn`        | template    | Objekt           | keine            | Bringt das Grundstück zurück, nachdem Spieler es geleert haben. [Wiederkehrende Strukturen](#wiederkehrende-strukturen)                                             |
| `villagers`      | allen       | int              | `0`              | Wie viele Leute das Grundstück spawnt                                                                                                                               |
| `villagerEntity` | allen       | `namespace:name` | ein Dorfbewohner | Wer dort wohnt, etwa eine eigene Entity-Variante                                                                                                                    |
| `villagerX`      | allen       | int              | `1`              | Wo sie erscheinen, quer über das Grundstück                                                                                                                         |
| `villagerY`      | allen       | int              | `1`              | Wo sie erscheinen, über dem Boden                                                                                                                                   |
| `villagerZ`      | allen       | int              | `1`              | Wo sie erscheinen, in das Grundstück hinein                                                                                                                         |
| `profession`     | alle        | `namespace:name` | zufällig         | Der Beruf, den jeder Dorfbewohner des Grundstücks annimmt. Ein Grundstück, das einen nennt, spawnt einfache Dorfbewohner, wenn `villagerEntity` leer ist            |
| `career`         | alle        | Zahl             | zufällig         | Die Laufbahn innerhalb dieses Berufs, ab `1` gezählt, mit ihren ersten Handelsangeboten. Eine Zahl über den Laufbahnen des Berufs nimmt die letzte                  |
| `orderSign`      | template    | Text             | keine            | `sign`-Wort eines Auftrags, Groß-/Kleinschreibung egal. Das Grundstück stellt das Schild auf, der Auftrag öffnet an der Truhe daneben, nur für freie Arbeiter       |
| `orderX`         | template    | int              | `1`              | Wo das Schild steht, quer über das Grundstück                                                                                                                       |
| `orderY`         | template    | int              | `1`              | Wo das Schild steht, über dem Boden                                                                                                                                 |
| `orderZ`         | template    | int              | `1`              | Wo das Schild steht, in das Grundstück hinein                                                                                                                       |

## Stadtpläne

*die welt generieren*

Ein Stadtplan zeichnet den Straßenplan eines Dorfes auf ein Raster, ein Zeichen je Zelle, und das Dorf wird nach der Zeichnung angelegt, statt zu wachsen. Straßen, Plätze und Grundstücke werden dieselben Teile, die ein gewachsenes Dorf verwendet, also gelten jede Straßenoption, Brücke, Steg, Sackgasse, Laterne, Wendehammer und Platzmittelpunkt unverändert. Die Weltvorlage nennt den Plan in `villageLayout`.

`<namespace>/citymaps/*.json`

```json
{
  "name": "Downtown",
  "cell": 48,
  "settings": { "villagePathCenterBlock": "minecraft:concrete:14" },
  "palette": {
    "#": "street",
    "+": "plaza",
    "a": "alley",
    "T": ["mypack:tower_blue=1", "mypack:tower_gray=1"],
    "B": "mypack:block",
    "s": ["mypack:shop_blue=2", "mypack:shop_gray=1"],
    "g": "grow",
    "J": "junction",
    "b": "bulb",
    "E": { "kind": "elevated", "height": 8 },
    "W": { "kind": "street", "settings": { "villagePathExtraWidth": 8, "villagePathSidewalkWidth": 3 } }
  },
  "map": [
    "sss#BBB#sss",
    "sgs#BgB#sgs",
    "###+###+###",
    "BBB#TTT#BBB",
    "BgB#TgT#BgB",
    "###+###+###",
    "sss#BBB#sss"
  ]
}
```

| Einstellung | Typ    | Standard      | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------- | ------ | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`      | Text   | der Dateiname | Wie der Plan in den Logs heißt                                                                                                                                                                                                                                                                                                                                                                                     |
| `cell`      | Zahl   | `48`          | Das Rastermaß in Blöcken, 8 bis 128. Straßen laufen in der Straßenbreite des Packs durch die Mitte ihrer Zellen, Grundstücke sitzen mittig in ihren, eine Zelle braucht also das breiteste Grundstück plus Raum zur Straße hin                                                                                                                                                                                     |
| `palette`   | Objekt | keins         | Was jedes Zeichen anlegt, unten aufgeführt                                                                                                                                                                                                                                                                                                                                                                         |
| `map`       | Liste  | keine         | Die Zeilen, bis zu 64 mal 64 Zellen. Eine kürzere Zeile ist hinter ihrem Ende offen                                                                                                                                                                                                                                                                                                                                |
| `settings`  | Objekt | keine         | Dorfeinstellungen nur für diese Karte, unter den Namen, die eine Weltvorlage nutzt, etwa `villagePathCenterBlock`. Sie gehen vor denen der Vorlage, und die eigenen Dorfeinstellungen eines Bioms gehen weiterhin vor ihnen. Schlüssel, die festlegen, wo Dörfer beginnen, etwa `villageCitySpacing`, werden nur aus den Dorfeinstellungen des Packs gelesen, sodass die `settings` einer Karte für sie nie gelten |

| Wert                                                                    | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"#": "street"`                                                         | Ein Lauf von Straßenzellen entlang einer Zeile oder Spalte wird ein Straßenkasten in der Straßenbreite des Packs. Wo ein Zeilenlauf einen Spaltenlauf kreuzt, wird die Kreuzung wie jede andere gestaltet. Eine einzelne Straßenzelle ohne Lauf in einer Achse wird als kurzer Stummel entlang der Zeile angelegt                                                                                                                                                                                                                                                                   |
| `"+": "plaza"`                                                          | Ein Brunnen mit seinem Platzring. Läufe gehen durch Platzzellen hindurch, Straßen treffen sich also am Brunnen, und ein Platz auf einer Kreuzung stellt seinen Brunnen, oder sein `villageWellStructure`-Mittelstück, wie einen Kreisverkehr mitten auf die Kreuzung. Der erste Platz in der Datei ist der Brunnen des Dorfes selbst, der den Plan dort festmacht, wo das Dorf gegründet wird; ein Plan ohne einen wird dort zentriert                                                                                                                                              |
| `"a": "alley"`                                                          | Ein schmaler Lauf. Gebäude stehen daran, aber er verbindet nichts, die Gassenregel wie gewohnt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `"J": "junction"`                                                       | Eine Straßenzelle, die in beide Richtungen angelegt wird, sodass dort eine Kreuzung steht, auch wo die Zeichnung nur in eine Richtung hindurchläuft. Der Arm quer dazu ist eine Zelle lang                                                                                                                                                                                                                                                                                                                                                                                          |
| `"b": "bulb"`                                                           | Eine Straßenzelle, die in einem Wendehammer endet. Hat ein Plan eine solche Zelle, bekommen nur Straßenenden in diesen Zellen einen Wendehammer, und jedes mit Platz dafür bekommt einen; ein Plan ohne sie behält drei von vier Enden                                                                                                                                                                                                                                                                                                                                              |
| `"E": { "kind": "elevated", "height": 8 }`                              | Eine Straßenzelle, die auf eine Fahrbahn `height` Blöcke, 2 bis 64, über dem höchsten Boden unter ihrem Abschnitt zusammenhängender erhöhter Zellen angehoben wird, mit einer Rampe von einem Block pro Reihe an jedem Ende. Eine Straße, die innerhalb des Abschnitts kreuzt, steigt mit. Ein Abschnitt, dessen Fahrbahn oder Rampen eine Reihe erreichen würden, die eine Bahnlinie oder ein Brunnen auf ihrer eigenen Höhe hält, bleibt ebenerdig, mit einer Zeile im Log. Jeder Wert lässt sich so als Objekt schreiben, `kind` nennt das Wort                                  |
| `"W": { "kind": "street", "settings": { "villagePathExtraWidth": 8 } }` | Eine Straße, die mit eigenen Straßenschlüsseln angelegt und gepflastert wird, die vor denen des Plans und der Vorlage gehen. Ihre Breite folgt ihrem eigenen `villagePathExtraWidth`, `villagePathSidewalkWidth` und ihrer Linie, und Belag, Linien und Gehwege folgen ihren eigenen Blockschlüsseln, eine Allee oder eine Gasse bekommt also eine eigene Markierung. Ein Lauf nimmt die Schlüssel seiner ersten Zelle, die welche setzt. Wie breit oder schmal auch immer, eine gezeichnete Straße bleibt eine Straße: Sie wird nie für eine Gasse oder einen Wendehammer gehalten |
| `"T": "mypack:tower"`                                                   | Eine Grundstückszelle, angelegt aus dieser Grundstücksdefinition, mittig in der Zelle und zur nächsten Straße gewandt                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `"T": ["mypack:a=3", "mypack:b=1"]`                                     | Dasselbe, nach Gewicht aus dem Weltseed und dem Platz der Zelle ausgelost, dieselbe Welt legt dort also immer dasselbe Grundstück an                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `"g": "grow"`                                                           | Dem Wachsen überlassen. Mit gesetztem `villagePlotsLeast` füllen die gewachsenen Viertel und die Straßennachfüllung solche Zellen und breiten sich vom Plan aus; ohne bleibt die Zelle offen                                                                                                                                                                                                                                                                                                                                                                                        |
| `.`                                                                     | Offener Boden, nichts angelegt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

Jeder Plan lost eine der vier Richtungen aus dem Weltseed aus und dreht sich als Ganzes, ein Plan liest sich also von jeder Seite gleich. Straßen werden zuerst angelegt, ein Grundstück, das eine Straße oder ein anderes Grundstück überlappen würde, bleibt mit einer Zeile im Log offen, und ein Grundstücksname, den kein Pack liefert, lässt seine Zelle genauso offen. Der Plan ändert nicht, wie die Teile gestaltet werden: die Straßenschlüssel, `villageBlocks`, die Laternen und der Brunnenersatz gelten wie für ein gewachsenes Dorf. Aus einem gezeichneten Plan wächst nichts heraus: neben seinen Straßen werden keine Gassen aufgefüllt, und seine Straßenenden bekommen ihre Wendehämmer, drei von vieren wie üblich oder wie seine Wendehammerzellen es sagen, aber keine Häuser daran.

## Durchgehende Stadt

*die welt generieren*

Eine durchgehende Stadt hat keinen Rand. Steht `villageCitySpacing` auf `1`, ist jedes Viertel der Welt eine eigene Stadt: ein Platz mit dem Brunnen in der Mitte und Straßen heraus, die an die Straßen der Viertel ringsum anschließen. Die Stadt entsteht weiter, wohin die Spieler auch gehen, ohne freies Land zwischen den Städten.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true,
    "villageCitySpacing": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villagePlotsMost": 0,
    "villagePlotsBackRow": true
  }
}
```

| Einstellung           | Typ                     | Standard | Was sie macht                                                                                                                                                                                           |
| --------------------- | ----------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation`   | boolean                 | `false`  | `true`: legt RDPLs eigene Stadtstraßen an. Eine durchgehende Stadt braucht es auf `true`. `false`: RDPL legt keine eigenen Stadtstraßen an                                                              |
| `villageCitySpacing`  | int, 0 bis 256          | `0`      | `1` macht jedes Viertel zu einer Stadt, und das macht die Stadt durchgehend. Unter 1.12.2 ändert nur `1` etwas: `0` und jede andere Zahl lassen die Dörfer wie bisher nach `structureSpacing` entstehen |
| `villageBlockSizes`   | Liste von `size=weight` | leer     | Wie tief die Blocks zwischen parallelen Straßen sind, einmal je Viertel ausgewürfelt, so dass die Stadt feine und grobe Raster mischt                                                                   |
| `villagePlotsMost`    | int, 0 oder mehr        | `0`      | Die meisten Grundstücke, die ein Viertel aufnimmt. 0 setzt keine Obergrenze                                                                                                                             |
| `villagePlotsBackRow` | boolean                 | `true`   | `true`: setzt hinter jedes Grundstück an einer Straße ein weiteres, sodass auch das Innere jedes Blocks bebaut wird. `false`: dahinter wird keins gesetzt, das Innere jedes Blocks bleibt unbebaut      |

Ein Viertel ist ein Quadrat der Welt, doppelt so breit wie das größte Grundstück, dazu ein Platz und auf jeder Seite eine Straße, auf 16 Blöcke aufgerundet und nie unter 96. Alle anderen Straßeneinstellungen, von den Straßenblöcken bis zu Laternen, Brücken, Tunneln und Kanälen, gestalten eine durchgehende Stadt wie jede andere. `villagePlotsLeast` wirkt nicht, denn jedes Viertel ist schon eine ganze Stadt. Ein Viertel, dessen Plan zwei oder weniger Grundstücke und Brunnen enthält, bleibt leer, wie jede so kleine Stadt.

**Wie die Straßen sich treffen.** Jedes Viertel gründet seinen Brunnen im selben Chunk des Viertels und führt sein Hauptkreuz, die beiden Straßen, die sich an seinem Brunnen kreuzen, bis an den Rand des Viertels. Die Kreuzstraßen benachbarter Viertel liegen daher in einer Flucht und laufen als gerade Alleen durch die ganze Welt, und sie treffen sich an der Naht zwischen zwei Vierteln, ohne dass eines das andere ansieht. Nichts, was ein Viertel anlegt, reicht über seinen Rand, also kommt ein Viertel gleich heraus, welcher Nachbar auch zuerst entstanden ist, und sein Brunnen rückt nie.

**Was es kostet.** Jeder Chunk einer durchgehenden Stadt ist bebaut, also kostet neues Land überall so viel wie die Mitte einer großen Stadt: die Gebäude setzen und sie beleuchten. Wer schnell fliegt, überholt die Generierung, und die Tickrate sinkt, solange neue Viertel entstehen. Das Land, auf dem die Spieler beginnen, mit `pregenOnNewWorld` oder `/rdplserver pregen` vorzugenerieren und die Sichtweite maßvoll zu halten, hält das im Rahmen, doch solange die Spieler Neuland erkunden, bleiben die TPS niedriger als in einer gewöhnlichen Welt. Der Spielstand wächst mit dem erkundeten Land wie jedes bebaute Land. Das Spiel hält nur die Dörfer im Speicher, die höchstens 96 Chunks von einem Spieler oder dem Spawn entfernt liegen, packt die übrigen zum Dorfeintrag des Spielstands weg und liest eines genau wie zuvor wieder ein, sobald das Land in seiner Nähe wieder entsteht.

## Retrogen

*die welt generieren*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": true,
    "adoptExistingChunks": false
  }
}
```

| Einstellung           | Typ     | Standard | Was sie macht                                                                                                                                                                                                                                                                                   |
| --------------------- | ------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`            | boolean | `false`  | `true`: Holt Chunks, die vor einem Eintrag gespeichert wurden, bei jedem mit `"retrogen": true` markierten Worldgen-Eintrag nach. `false`: Schon vorhandene Chunks bleiben unangetastet                                                                                                         |
| `adoptExistingChunks` | boolean | `false`  | Legt fest, was beim ersten Sehen eines alten Chunks passiert: `true` stempelt ihn so, als hätte dieses Pack ihn schon generiert, und er wird nie nachgeholt. `false`: er wird wie jeder andere nachgeholt. Um eine bestehende Welt zu füllen, `retrogen` auf `true` und dies auf `false` setzen |

Ein Eintrag mit `"retrogen": true` wird auch in Chunks generiert, die gespeichert wurden, bevor du ihn hinzugefügt hast. Jeder Chunk merkt sich, was er schon bekommen hat, nichts wird also zweimal gemacht.

Das Flag am Eintrag markiert ihn nur als infrage kommend. Das Nachholen selbst wird angewendet, wenn die Einstellung `retrogen` auf `true` steht, was ein Pack in seinem `settings`-Block setzt; sie ist standardmäßig `false`. Daneben entscheidet `adoptExistingChunks`, was beim ersten Sehen eines alten Chunks passiert: `true`: der Chunk wird so gestempelt, als hätte dieses Pack ihn schon generiert, und nie nachgeholt; `false`: er wird wie jeder andere nachgeholt. `retrogen` auf `true` zu setzen, während auch `adoptExistingChunks` auf `true` steht, bewirkt nichts, weil jeder alte Chunk abgehakt wird, bevor er in die Warteschlange kommen kann. Um eine bestehende Welt zu füllen, setzt du `retrogen` auf `true` und `adoptExistingChunks` auf `false`, beides zusammen.

```json
{
  "block": "mypack:ruby_ore",
  "size": 8,
  "attempts": 12,
  "minHeight": 8,
  "maxHeight": 48,
  "retrogen": true,
  "retrogenKey": "ruby_v1"
}
```

`retrogenKey` in der Config zu ändern macht jeden Chunk wieder infrage kommend, was die neuen Adern über die alten legt und die Dichte damit verdoppelt. Das ist Absicht, und genau deshalb wird der Schlüssel von Hand gesetzt.

Ein [Verlies](#prozedurale-verliese) nimmt auf dieselbe Weise teil, mit `"retrogen": true` in seiner Datei, standardmäßig `false`. Es wird in gespeicherte Chunks gebaut, die es nie hatten, jedes Verlies mit einem eigenen Token, und ein Chunk, den eine Strukturkarte beansprucht, bleibt, wie er ist. Ein Verlies hat nur in einem Chunk Anteil, den sein Ort erreicht, daher bekommen die meisten Chunks nichts.

```json
{
  "themes": ["mypack:stone_crypt"],
  "retrogen": true
}
```

Wenn ein Durchlauf jeden eingereihten Chunk eingeholt hat, zeigt die eingebaute Karte `rdpl:retrogen_done` allen Online-Spielern an, sofern ein Pack eine Karte unter dieser ID definiert. Siehe [Eingebaute Regeln](08-game-modes.md#eingebaute-regeln).

Wie viele gespeicherte Chunks pro Tick nachgezogen werden, steht in `retrogenChunksPerTick` in der Config-Kategorie `worldgen`, standardmäßig `2`. Ein höherer Wert ist früher fertig, ruckelt dafür aber stärker.

## Vorgenerierung

*die welt generieren*

Das Land einer Welt im Voraus bauen, damit niemand beim Spielen Chunks generiert: kein Chunk-Lag, eine bekannte Größe auf der Platte und ein einziges Warten am Anfang statt einer ruckelnden ersten Stunde.

Die ersten 12 Chunks um den Spawn werden immer in die Hand genommen, ganz gleich was ein Pack sagt, denn genau so viel baut das Spiel selbst, bevor jemand beitritt. Sich selbst überlassen kommt dieser Boden unbeleuchtet an und wird Chunk für Chunk nachgezogen, während der Spieler darüber läuft; übernommen wird er in einem Zug fertig, und der Spieler landet auf Boden, der schon steht. `pregenOnNewWorld` legt fest, wie viel weiter gereicht wird, und der Befehl startet einen Lauf von Hand.

`/rdplserver pregen <radius>` baut jeden Chunk innerhalb so vieler Chunks um die Stelle, an der er ausgeführt wird. `status` sagt, wie weit es ist, `stop` beendet es, und `<radius> relight` lässt nur den Beleuchtungsdurchgang über Land laufen, das es schon gibt – es glättet die Nähte, die der Durchlauf nicht erreichen konnte, und lässt alles in Ruhe, was nie gebaut wurde.

Während ein Durchlauf läuft, wird jeder festgehalten: zum Zuschauer gemacht, an Ort und Stelle gehalten, mit einer pulsierenden Zeile mitten im Bild, die Welt ringsum pausiert. Der Modus, in dem jeder Spieler angekommen ist, wird beim Festhalten auf den Spieler geschrieben, ein Speicherstand mitten im Durchlauf, ein Absturz oder ein erneuter Beitritt lässt also nie jemanden als Zuschauer zurück; am Ende des Durchlaufs gibt er genau den Modus zurück, den er genommen hat, oder den `worldGameMode` des Packs, wenn einer gesetzt ist. Der Fortschritt wird jedes Zehntel des Weges gemeldet, jeder Durchlauf beleuchtet sein eigenes Quadrat, wenn er fertig ist, und wenn alles erledigt ist, werden die Spieler freigelassen und begrüßt. Ein Durchlauf, der fertig wird, nicht einer, der gestoppt wird, führt außerdem die Funktion `pregenRuns` des Packs aus und löst das `pregen_done`-[Skriptereignis](09-control-1.md#skriptereignisse) aus. Wie weit jede Dimension gebaut wurde, wird in der Welt gespeichert, eine fertige Welt wird also nie noch einmal gebaut – es sei denn, eine der Dateien, in denen das Land einer Dimension liegt, verschwindet von der Platte, was bemerkt wird und diese eine noch einmal bauen lässt.

In einem Pack stehen diese im `settings`-Block einer [Weltvorlage](06-the-world-1.md#weltvorlagen), wie jeder andere `chunks`-Schlüssel auch. Hier alle zusammen, mit `pregenBorderLimit` als einzigem Fehlenden, weil nur die Config ihn hält:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "pregenOnNewWorld": 63,
    "pregenDimensions": [0, -1],
    "pregenAllDimensions": false,
    "pregenDimensionsWhenEntered": [1],
    "pregenToBorder": false,
    "pregenResume": true,
    "pregenKeepLoaded": 2048,
    "pregenPauseAbove": 2000,
    "pregenMillisPerRound": 200,
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenRelightSays": "Lighting your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackup": true,
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "",
    "pregenRuns": "rubyworld:after_pregen",
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": true,
    "resetClearsExperience": true,
    "welcomeSays": ["Welcome to Ruby World!", "-1=Welcome to the Nether!"],
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": ["advancements"]
  }
}
```

### Was erzeugt wird

*vorgenerierung*

`config/mct_resourcedatapackloader_mixin.cfg`

```ini
chunks {
    I:pregenBorderLimit=8192
}
```

| Schlüssel                     | Was er macht                                                                                                                                                                                                                                                                                                                                                                         | Warum du ihn setzen würdest                                                                                                   |
| ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------- |
| `pregenOnNewWorld`            | Radius in Chunks, der um den Spawn gebaut wird, bevor jemand spielt. 12 ist die Untergrenze, und 0 meint diese Untergrenze statt gar nichts, denn 12 Chunks um den Spawn baut das Spiel ohnehin von sich aus: Der Lauf übernimmt diesen Boden und beleuchtet ihn in einem Zug, statt ihn hinter dem Spieler her tröpfeln zu lassen. Höher setzen, um weiter zu reichen als das Spiel | Legt fest, wie weit ein Pack über den Boden hinausreicht, den das Spiel ohnehin baut                                          |
| `pregenDimensions`            | Welche Dimensionen gebaut werden, der Reihe nach, jede um ihren eigenen Spawn, nach ID oder `namespace:name` einer Dimensionsdatei des Packs                                                                                                                                                                                                                                         | Den Nether, das Ende oder eigene Dimensionen dazunehmen                                                                       |
| `pregenAllDimensions`         | Jede registrierte Dimension statt einer Liste, die Oberwelt zuerst                                                                                                                                                                                                                                                                                                                   | Packs mit vielen Dimensionen. Die Dimensionen jedes Mods zählen mit, achte also auf die Größe                                 |
| `pregenDimensionsWhenEntered` | Diese werden gebaut, wenn zum ersten Mal jemand einen Fuß hineinsetzt, und halten dabei wieder alle fest, bis es fertig ist. IDs oder `namespace:name` einer Dimensionsdatei des Packs                                                                                                                                                                                               | Dimensionen, die die meisten Spieler nie besuchen; wer nie hingeht, zahlt nichts                                              |
| `pregenToBorder`              | Füllt jede Dimension bis zu ihrer Weltgrenze statt bis zu einem Radius                                                                                                                                                                                                                                                                                                               | Begrenzte Welten                                                                                                              |
| `pregenBorderLimit`           | Wie weit eine Grenze reichen darf, bevor der Durchlauf abgelehnt wird. Nur Config, nie ein Pack-Schlüssel                                                                                                                                                                                                                                                                            | Ein Schutz gegen einen ausufernden Durchlauf; erhöhe ihn nur, wenn du weißt, wie viel Zeit und Plattenplatz du damit erlaubst |

### Wie ein Lauf abläuft

*vorgenerierung*

| Schlüssel              | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                            | Warum du ihn setzen würdest                                                                           |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------- |
| `pregenResume`         | Ein gestoppter oder unterbrochener Durchlauf macht dort weiter, wo er aufgehört hat. Dimension, Mittelpunkt und Radius des Durchlaufs werden beim Start in den Spielstand geschrieben, ein Absturz, ein Stromausfall oder ein Beenden mitten im Durchlauf setzen beim nächsten Laden also auf etwa zehn Sekunden genau dort wieder an, wo sie gestorben sind. Ein absichtlich gestoppter Durchlauf, per Befehl oder durch den Watchdog, bleibt gestoppt | Lange Durchläufe auf Servern; kleine Durchläufe starten auch ohne das billig neu                      |
| `pregenKeepLoaded`     | Chunks, die hinter dem Durchlauf geladen bleiben, damit die Nachbarn eines Chunks zur Hand sind, wenn er ausgeschmückt und beleuchtet wird                                                                                                                                                                                                                                                                                                              | Erhöhe ihn, wenn die Beleuchtungsberichte viele auf später verschobene Chunks melden; kostet Speicher |
| `pregenPauseAbove`     | Der Durchlauf legt eine Pause ein, wenn so viele Chunks aufs Schreiben warten                                                                                                                                                                                                                                                                                                                                                                           | Senke ihn bei einer langsamen Platte                                                                  |
| `pregenMillisPerRound` | Wie lange jeder Tick mit dem Bau von Land verbringen darf                                                                                                                                                                                                                                                                                                                                                                                               | Auf einer leeren Welt hoch, auf einem Server mit Spielern runter                                      |

Die Vorgenerierung hat einen eigenen schnellen Weg für die Beleuchtung, und er tritt beiseite, sobald eine Licht-Engine wie Alfheim oder Phosphor installiert ist, und überlässt ihr die Arbeit. So oder so bekommst du am Ende fertiges, vollständig beleuchtetes Land.

Lass ihn vor der Auslieferung einmal selbst durchlaufen, mit dem Radius, den du ausliefern willst, von Anfang bis Ende. Die Zahl der Chunks wächst mit dem Quadrat des Radius: 63 in jede Richtung sind sechzehntausend Chunks, 500 sind über eine Million, bei rund zehn Kilobyte pro Stück – der Region-Ordner deiner Testwelt und die tatsächlich verstrichene Zeit sind also die ehrlichen Zahlen, die du den Spielern nennen kannst. Liefere keinen Radius aus, der nie durchgelaufen ist.

### Was Spieler sehen

*vorgenerierung*

| Schlüssel                                                                           | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | Warum du ihn setzen würdest                                                                                                              |
| ----------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `pregenRunningSays`, `pregenRelightSays`, `pregenFinishedSays`, `pregenStoppedSays` | Die Chatnachrichten für die einzelnen Phasen. Die ersten beiden dürfen `%d` für den Prozentwert und dahinter `%s` für den Namen der Dimension enthalten, oder `%1$d` und `%2$s`, um sie in beliebiger Reihenfolge zu setzen, und enden immer mit ` - ETA 00:00:00` für diesen Durchgang, was keine Einstellung ist. Fertig und gestoppt werden einmal gesagt, wenn alles Angeforderte erledigt ist, und enden mit ` - Total time 00:00:00` für das Ganze, was ebenfalls keine Einstellung ist | Formulier sie im Ton deines Packs, nenne die Dimension, wenn mehrere gebaut werden, oder stell sie stumm                                 |
| `pregenSpectatingSays`                                                              | Die Haltezeile mitten im Bild, während Land gebaut wird. Auf dem Standardwert spricht sie die Sprache jedes Spielers; leer zeigt nichts                                                                                                                                                                                                                                                                                                                                                       | Halte sie unter etwa fünfunddreißig Zeichen, sonst schneiden kleine Fenster sie ab                                                       |
| `pregenLogo`                                                                        | Wo das Logo steht, wenn die Vorgenerierung fertig ist: `left`, `center` oder `right`, über dem Text in der Bildmitte, ein paar Sekunden lang, dann blendet es mit dem Nebel aus                                                                                                                                                                                                                                                                                                               | Es wird immer gezeigt; ein unbekanntes Wort gilt als `center`                                                                            |
| `welcomeSays`                                                                       | Die grüne Begrüßung, gezeigt bei jedem Login und nach der Vorgenerierung. Ein bloßer Eintrag ist die Zeile für überall; ein Eintrag `dimension=message` überschreibt sie für diese Dimension und begrüßt außerdem jede Ankunft dort, z. B. `"-1=Welcome to the Nether!"`. Eine leere Nachricht nach dem `=` stellt diese Dimension stumm; eine leere Liste zeigt nichts. Auf dem Standardwert spricht sie die Sprache jedes Spielers                                                          | Eine bloße Zeile nennt dein Pack; mit Dimensionszeilen gibst du jeder Welt ihr Thema. Halte die Zeilen unter etwa fünfunddreißig Zeichen |
| `saysCard`                                                                          | Zeigt die Zeilen, die dieser Mod sagt, die Begrüßung, den Fortschritt der Vorgenerierung und die Bedrohungszeilen, als Karte unten rechts statt im Chat. Die Karte gleitet herein, bleibt acht Sekunden und verblasst, und erscheint auch über einem offenen Bildschirm                                                                                                                                                                                                                       | Schalte ihn ein, wenn der Chat voll ist oder die Zeilen wie ein Teil der Welt wirken sollen statt wie Geplauder                          |
| `saysIcon`                                                                          | Ein Item, das auf der Karte gezeichnet wird, z. B. `minecraft:compass`. Leer zeichnet keines                                                                                                                                                                                                                                                                                                                                                                                                  | Gib der Karte das Wappen deines Packs                                                                                                    |
| `saysColor`                                                                         | Die Hintergrundfarbe der Karte als Hex, z. B. `1E2630`. Leer nimmt ein dunkles Schiefergrau                                                                                                                                                                                                                                                                                                                                                                                                   | Passe sie an die Palette deines Packs an                                                                                                 |
| `saysImage`                                                                         | Ein PNG aus den Client-Assets des Packs, z. B. `rubyworld:textures/gui/card.png`, über die Karte gestreckt als ihr Hintergrund und über die Farbe gezeichnet. Leer zeichnet keines                                                                                                                                                                                                                                                                                                            | Gib der Karte eine gemalte Tafel; halte das Bild breit und flach, es wird auf das gestreckt, was der Text braucht                        |
| `saysBackground`                                                                    | Zeichnet die Tafel der Karte, ihren Rahmen und den Farbstreifen sowie den dunklen Hintergrund hinter der Begrüßung und den Hinweisen in der Bildschirmmitte, solange ein Spieler wartet. Aus bleibt nur der Text mit seinem Schatten, dazu `saysImage`, falls gesetzt                                                                                                                                                                                                                         | Lass die Zeilen frei über der Welt stehen oder ein gemaltes `saysImage` für sich wirken                                                  |
| `saysFont`                                                                          | Die Schrift, in der der Text der Karte gezeichnet wird, angegeben als `namespace:name`, z. B. `rubyworld:runes`. Leer nimmt die RDPL-Schrift, `resourcedatapackloader:rdpl`. Welche Datei damit gemeint ist, steht unter Karten                                                                                                                                                                                                                                                               | Gib der Karte die eigene Schrift deines Packs                                                                                            |
| `toasts`                                                                            | Welche Toasts des Spiels, also die Einblendungen oben rechts, erscheinen. `true` zeigt alle, `false` keine; eine Liste zeigt nur die genannten Arten: `advancements` für Fortschritte, `recipes` für freigeschaltete Rezepte, `tutorial` für die Anleitungshinweise, `system` für die Meldungen des Spiels selbst und `other` für jeden Toast, den keine der anderen abdeckt, etwa die anderer Mods. Standard ist keiner. Der Client eines Spielers übernimmt den Wert beim Beitreten         | Behalte `["advancements"]`, wenn dein Pack Spieler über Fortschritte führt und der Rest stört                                            |

### Sicherung und Kartenreset

*vorgenerierung*

| Schlüssel               | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Warum du ihn setzen würdest   |
| ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------- |
| `pregenBackup`          | Kopiert die Welt in eine unberührte Sicherung, sobald die Vorgenerierung fertig ist und die Spieler noch gehalten werden. Die Generierung wird damit einmal bezahlt: ein späterer Reset oder eine neue Welt mit demselben Pack und Seed stellt die Kopie wieder her, statt erneut zu generieren, was weit schneller ist als zweimal vorzugenerieren. Die Kopie liegt außerhalb des Spielstands, unter `rdpl-pristine/<world>` daneben, damit die Sicherungen anderer Mods sie nicht mit einsammeln und sie nicht in einem von ihnen verwalteten Ordner auftaucht. Eine Kopie, deren Packs nicht mehr zu den geladenen passen, wird weggeworfen und aus der vorliegenden Welt neu angelegt, ein Packwechsel setzt also nie auf die Karte eines anderen zurück | `false`                       |
| `pregenBackupSays`      | Die Zeile in Bildschirmmitte, die Spielern während dieser Kopie gezeigt wird, mit dem Prozentsatz dahinter. Leer zeigt nichts und die Kopie wird still gemacht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | `Pack requested world backup` |
| `resetSays`             | Die Zeile in Bildschirmmitte, die Spielern gezeigt wird, während `/rdplserver reset` oder ein Rundenende die Karte zurücksetzt. Leer setzt still zurück                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `Pack requested map reset`    |
| `resetSendsTo`          | Wohin ein Reset die Spieler setzt: `spawn`, eine Position als `x,y,z`, oder `dimension:x,y,z`, um sie in eine andere Welt zu schicken, womit ein Reset alle in eine Lobby statt zurück in die Arena bringt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | `spawn`                       |
| `resetRuns`             | Eine Funktion, die läuft, nachdem ein Reset die Karte geräumt hat, benannt `namespace:path`. Sie baut die Arena wieder auf, denn ein Pack, das seine Karte aus einer Funktion gemacht hat, kann sie einfach ein zweites Mal laufen lassen. Leer führt nichts aus                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | leer                          |
| `pregenRuns`            | Eine Funktion, die läuft, wenn eine Vorgenerierung fertig wird, benannt `namespace:path`, nachdem die Ziellinie angezeigt wurde und bevor die Spieler freigelassen werden. Ein gestoppter Durchlauf führt sie nicht aus. Leer führt nichts aus                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | leer                          |
| `resetClearsEntities`   | Entfernt jede Entity, die kein Spieler ist. Mobs, liegende Gegenstände und Erfahrung verschwinden, was die Karte so zurücklässt, wie sie begann                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | `true`                        |
| `resetClearsScores`     | Setzt jedes Ziel, das das Pack führt, wieder auf nichts, sodass eine neue Partie bei null beginnt. Die Teams selbst bleiben                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | `true`                        |
| `resetClearsInventory`  | Leert das Inventar jedes Spielers, Rüstung und Zweithand eingeschlossen, sodass eine Runde mit dem beginnt, was die Karte ausgibt, und nicht mit dem, was die letzte übrig ließ. Die `gives` einer Seite werden gleich danach erneut ausgegeben                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | `false`                       |
| `resetClearsGates`      | Vergisst die Freischaltungen und Zählungen jedes Teams an seinen Toren, sodass Team-Tore wieder gesperrt beginnen. Tore, die für einen einzelnen Spieler oder die ganze Welt gehalten werden, bleiben unberührt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | `false`                       |
| `resetClearsCards`      | Vergisst, welche einmal pro Welt geltenden Karten schon ausgelöst wurden, damit sie in der nächsten Runde erneut auslösen können                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | `false`                       |
| `resetClearsData`       | Leert die Daten, die Skripte behalten, die der Welt, jedes Spielers und jedes Teams, so wie `data()`, `data(player)` und `teamData(name)` sie speichern                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `false`                       |
| `resetClearsClaims`     | Gibt jeden beanspruchten Chunk, jeden Anker und jeden eingereihten Anspruch in jeder Dimension frei                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | `false`                       |
| `resetClearsOwnership`  | Vergisst jeden Besitzereintrag. Zusammen mit `resetClearsClaims` verwenden, denn Ansprüche ohne ihre Besitzer würden auf niemanden zeigen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | `false`                       |
| `resetClearsEnderChest` | Leert die Endertruhe jedes Spielers. Ein Spieler, der während des Resets offline war, hat beim nächsten Login geleert, was bei ihm auf Leeren steht (Inventar, Erfahrung oder Endertruhe), sodass niemand behält, was die letzte Runde übrig ließ                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | `false`                       |
| `resetClearsExperience` | Setzt die Erfahrung jedes Spielers auf Stufe null zurück                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | `false`                       |

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](06-the-world-2.md) · [Weiter →](08-game-modes.md)
