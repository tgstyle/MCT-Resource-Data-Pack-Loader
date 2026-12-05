[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](06-the-world-1.md) · [Weiter →](07-generating-the-world.md)

## Höhlenregionen

*die welt*

`<namespace>/caveregions/*.json`

Der Pfad der Datei ist der Name der Region, den ein Worldgen-Eintrag dann in `caveRegions` nennt. Ein bloßer Name dort nimmt den Namespace dieses Eintrags.

Malt benannte Regionen über den Untergrund, das Pack-Gegenstück zu den Höhlenbiomen des Spiels. Der Untergrund wird in gerundete Zellen geteilt, `caveRegionCells` Blöcke breit und `caveRegionCellsY` hoch, beides `terrain`-Schlüssel, und jede Zelle würfelt nach Gewicht eine Region, oder keine. Alles, was eine Region tut, folgt deterministisch aus dem Seed, Chunks stimmen also überein, ohne je über eine Grenze zu schreiben.

### Regionsdateien

*höhlenregionen*

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht.

```json
{
  "weight": 3,
  "minHeight": -56,
  "maxHeight": 16,
  "waterLevel": 0,
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "dimensions": ["minecraft:overworld"],
  "biome": "minecraft:mushroom_fields",
  "floorCover": "minecraft:mycelium",
  "floorChance": 0.8,
  "ceilingCover": "minecraft:brown_mushroom_block",
  "ceilingChance": 0.3,
  "coverReplace": ["minecraft:stone", "mypack:slate"],
  "keepDefaultSpawns": false,
  "spawns": [
    { "entity": "minecraft:mooshroom", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "structures": [
    { "structure": "mypack:cave_shrine", "weight": 3 },
    "mypack:cave_well"
  ],
  "structureChance": 0.5,
  "structureLoot": "minecraft:chests/simple_dungeon",
  "ambientSound": "minecraft:block.water.ambient",
  "soundChance": 0.02,
  "particle": "minecraft:dripping_water",
  "particleChance": 0.002,
  "requires": ["mypack"]
}
```

| Schlüssel           | Wert                                   | Standard                                                                                             | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------- | -------------------------------------- | ---------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `weight`            | int                                    | `1`                                                                                                  | Anteil der Zellen, die diese Region gewinnt. `0` schaltet sie ab                                                                                                                                                                                                                                                                                                                                                                           |
| `minHeight`         | int                                    | der Weltboden                                                                                        | Unterkante des Bandes, in dem die Region existiert                                                                                                                                                                                                                                                                                                                                                                                         |
| `maxHeight`         | int                                    | `48`                                                                                                 | Oberkante des Bandes. Eine Zelle, deren Mitte außerhalb liegt, wählt die Region nie                                                                                                                                                                                                                                                                                                                                                        |
| `waterLevel`        | int                                    | keiner                                                                                               | Legt den Wasserspiegel innerhalb der Region auf diese Höhe fest, anstelle der Aquifere dort. Er bleibt unter dem Meeresspiegel und mindestens zwei Blöcke über der tiefen Lava                                                                                                                                                                                                                                                             |
| `skyStone`          | Block                                  | keiner                                                                                               | Der Block des Himmelslands innerhalb der Region, anstelle des `skyStone` von Biom und Welt                                                                                                                                                                                                                                                                                                                                                 |
| `skyIslands`        | -1.0 bis 1.0                           | das des Bioms                                                                                        | Wie bereitwillig sich das Himmelsland innerhalb der Region zu Inseln sammelt, vor dem `skyIslands` von Biom und Welt                                                                                                                                                                                                                                                                                                                       |
| `skyThickness`      | 0.0 bis 8.0                            | das des Bioms                                                                                        | Wie massiv die Himmelsinseln innerhalb der Region sind, vor dem `skyThickness` von Biom und Welt                                                                                                                                                                                                                                                                                                                                           |
| `dimensions`        | Liste von Dimensions-IDs               | alle                                                                                                 | In welchen Dimensionen die Region erscheint, die eigenen eines Packs eingeschlossen. Eine Region mit `biome` zeigt es nur, wo Biome nach Klima verteilt werden: in der Oberwelt, im Nether und in einer Pack-Dimension, die die Biome der Oberwelt erbt                                                                                                                                                                                    |
| `floorCover`        | Block                                  | keiner                                                                                               | Ersetzt den obersten Block von Höhlenböden innerhalb der Region                                                                                                                                                                                                                                                                                                                                                                            |
| `floorChance`       | 0.0 bis 1.0                            | `1.0`                                                                                                | Wie viel vom Boden bedeckt wird                                                                                                                                                                                                                                                                                                                                                                                                            |
| `ceilingCover`      | Block                                  | keiner                                                                                               | Ersetzt Höhlendeckenblöcke innerhalb der Region                                                                                                                                                                                                                                                                                                                                                                                            |
| `ceilingChance`     | 0.0 bis 1.0                            | `1.0`                                                                                                | Wie viel von der Decke                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `coverReplace`      | Liste von Blöcken                      | die Grundstein-, Erz-, Bruchstein-, Sandstein-, Terrakotta-, Endstein- und Obsidianblöcke des Spiels | Was die Bedeckungen ersetzen dürfen. Ein gelisteter Block passt nur auf sich selbst: `minecraft:stone` deckt damit weder Andesit noch Tiefenschiefer noch Tuffstein ab, also liste jeden Stein auf, aus dem der Boden bestehen kann                                                                                                                                                                                                        |
| `spawns`            | Liste                                  | keine                                                                                                | Mobs, die innerhalb der Region spawnen, mit denselben Einträgen wie das `spawns` eines Bioms: `entity`, `type` (monster, creature, ambient oder water), `weight` (`8`), `min` (`1`) und `max` (`4`) für die Gruppengröße. Eine Stelle mit Himmelssicht bleibt dem Biom überlassen, wie bei den Bedeckungen                                                                                                                                 |
| `keepDefaultSpawns` | boolean                                | `false`                                                                                              | `true`: Behält die Spawnliste des Bioms neben der der Region. `false`: Ersetzt die Liste der Region sie innerhalb der Region vollständig                                                                                                                                                                                                                                                                                                   |
| `structures`        | Liste                                  | keine                                                                                                | Eine Struktur, die einmal pro Regionszelle im Herzen der Zelle auf den nächsten Höhlenboden gesetzt wird, so wie das Spiel einem Höhlenbiom sein Wahrzeichen gibt. Einträge sind `namespace:name`-Vorlagen oder `{ "structure": "...", "weight": 3 }` zur Auswahl zwischen mehreren                                                                                                                                                        |
| `structureChance`   | 0,0 bis 1,0                            | `1.0`                                                                                                | Die Chance, mit der jede Zelle der Region ihre Struktur tatsächlich bekommt                                                                                                                                                                                                                                                                                                                                                                |
| `structureLoot`     | `namespace:pfad`                       | keine                                                                                                | Die Beutetabelle, aus der jede Truhe in einer gesetzten Struktur beim ersten Öffnen gefüllt wird                                                                                                                                                                                                                                                                                                                                           |
| `respawn`           | Objekt                                 | keine                                                                                                | Bringt die gesetzte Struktur zurück, nachdem Spieler sie geleert haben. [Wiederkehrende Strukturen](07-generating-the-world.md#wiederkehrende-strukturen)                                                                                                                                                                                                                                                                                  |
| `biome`             | Biomname                               | keiner                                                                                               | Das Biom, das die Region in ihrem Raum meldet, als 3D-Biom geschrieben. Gibt der Region eigene Laub-, Gras- und Wasserfarben, eigene Musik und Umgebungsgeräusche, und lässt Vanillas Spawn-Gewichtung es lesen. Die Oberfläche darüber bleibt unberührt, da nur die Zellen geschrieben werden, die die Region einnimmt. Weggelassen behält die Region das Biom, das sie umgibt, und legt trotzdem ihre Bedeckungen, Strukturen und Spawns |
| `requires`          | Liste von Mod-IDs oder Pack-Namespaces | keine                                                                                                | Die Region wird übersprungen, wenn nicht alle da sind                                                                                                                                                                                                                                                                                                                                                                                      |
| `ambientSound`      | Soundname                              | keiner                                                                                               | Ein Geräusch, das einem Spieler in der Region ab und zu vorgespielt wird, so wie die Biome des Spiels ihre eigenen Höhlengeräusche ergänzen. Der Server schickt es nur diesem Spieler                                                                                                                                                                                                                                                      |
| `soundChance`       | 0,0 bis 1,0                            | `0.0111`                                                                                             | Die Chance pro Tick, dass `ambientSound` spielt                                                                                                                                                                                                                                                                                                                                                                                            |
| `particle`          | Partikelname                           | keiner                                                                                               | Ein Partikel rund um einen Spieler in der Region, einer der Partikel des Spiels, die keine eigenen Einstellungen brauchen, etwa `minecraft:dripping_water`, `minecraft:happy_villager` oder `minecraft:underwater`. Ein 1.12.2-Name wie `dripWater` wird mit seinem Pack umgewandelt. Nur Luft innerhalb der Region zeigt ihn                                                                                                              |
| `particleChance`    | 0,0 bis 1,0                            | `0.00625`                                                                                            | Die Partikeldichte der modernen Biome: etwa 667 Stellen im Umkreis von 16 Blöcken pro Tick, gezählt über jeden Schritt von 10 Ticks, wobei dieser Anteil davon den Partikel zeigt. Die Zahl ist auf 200 Stellen je 10 Ticks gedeckelt, daher ändern Werte über etwa 0,03 nichts                                                                                                                                                            |

### Zellen

*höhlenregionen*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "caveRegionCells": 128,
    "caveRegionCellsY": 64,
    "caveRegionPlainWeight": 4
  }
}
```

| Einstellung             | Typ         | Standard | Was sie macht                                                                                                                                                                                             |
| ----------------------- | ----------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | int, Blöcke | `128`    | Wie breit eine Regionszelle ist                                                                                                                                                                           |
| `caveRegionCellsY`      | int, Blöcke | `64`     | Wie hoch eine Regionszelle ist                                                                                                                                                                            |
| `caveRegionPlainWeight` | int         | `4`      | Das Gewicht des schlichten, regionslosen Untergrunds im Wurf jeder Zelle. Höher lässt mehr Untergrund ohne Region: Mit einer einzigen Region vom Gewicht 1 bekommt etwa ein Fünftel der Zellen die Region |

Wie viel vom Untergrund schlicht bleibt, bestimmt der `terrain`-Schlüssel `caveRegionPlainWeight`, Standard `4`: Mit einer einzigen Region vom Gewicht 1 bekommt etwa ein Fünftel der Zellen die Region. Bedeckungen greifen unter einem Dach, eine Region, die über den Boden hinausreicht, zeigt sich an der Oberfläche also nie. Bedeckungen wirken in jeder Höhle, egal welcher Generator sie ausgehöhlt hat.

### Merkmale in einer Region

*höhlenregionen*

Features docken über zwei Schlüssel gewöhnlicher [Worldgen-Einträge](07-generating-the-world.md#worldgen-einträge) an. `caveRegions` zählt die Regionen auf, in denen ein Eintrag generieren darf, geprüft an der gesetzten Position, sodass Pilze, Kristalle oder was auch immer nur innerhalb ihrer Region erscheinen. `snap` verschiebt jeden Versuch zuerst senkrecht zur nächsten Höhlenfläche: `floor` für Stehendes, `ceiling` für Hängendes. Eine Tropfstein-Region braucht keine neuen Formen:

```json
{
  "block": "mypack:stone_spike",
  "attempts": { "min": 4, "max": 8 },
  "minHeight": -60,
  "maxHeight": 40,
  "caveRegions": ["dripstone"],
  "snap": "ceiling",
  "replace": ["minecraft:air"],
  "shape": { "type": "spire", "radius": 1, "height": { "min": 2, "max": 6 }, "taper": "needle", "hanging": true }
}
```

Das `replace` mit `minecraft:air` ist wichtig: Was eine gesetzte Form überschreibt, wird gegen `replace` geprüft, dessen Standard Stein ist, alles, was in offenen Höhlenraum gebaut wird, braucht also Luft in der Liste. Derselbe Eintrag mit `"snap": "floor"` und ohne `hanging` lässt die passenden Stalagmiten wachsen. Der Regionsfilter funktioniert mit jeder gesetzten Form; `belt` und `field` setzen nach eigenen Regeln und ignorieren ihn.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](06-the-world-1.md) · [Weiter →](07-generating-the-world.md)
