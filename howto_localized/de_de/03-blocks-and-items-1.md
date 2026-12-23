[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](02-how-packs-work.md) · [Weiter →](03-blocks-and-items-2.md)

# Blöcke und Items

## Blöcke

*blöcke und items*

`<namespace>/blocks/*.json`

Der Pfad der Datei ist der Registry-Name des Blocks, `mypack/blocks/ruby_ore.json` registriert also `mypack:ruby_ore`. Die Schlüssel in `variants` benennen die Metadatenwerte dieses einen Blocks; eigene Blöcke sind sie nicht.

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht. Ein Schlüssel, der für einen Typ vermerkt ist, wird nur von diesem Typ gelesen.

```json
{
  "inherits": "mypack:ore_template",
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "mapColor": "red",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "silkHarvest": true,
  "opensWith": "mypack:ruby_key",
  "openSound": "block.chest.open",
  "expDrop": { "min": 3, "max": 7 },
  "creativeTab": "mypack:tab",
  "renderLayer": "solid",
  "opaque": true,
  "fullCube": true,
  "lightOpacity": 255,
  "slipperiness": 0.6,
  "flammability": 0,
  "fireSpread": 0,
  "enchantPower": 0.0,
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
  "modelMeta": 0,
  "itemModel": "state",
  "tint": "biome",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "bounds": [0.0, 0.0, 0.0, 1.0, 1.0, 1.0],
  "collision": [0.0, 0.0, 0.0, 1.0, 0.875, 1.0],
  "speedFactor": 1.0,
  "jumpFactor": 1.0,
  "requires": ["mypack"],
  "particle": "colored",
  "particleColor": "C0304A",
  "smoke": true,
  "leafSapling": "mypack:ruby_sapling",
  "leafSaplingChance": 5,
  "seed": "mypack:ruby_seed",
  "produce": "mypack:ruby_fruit",
  "maxAge": 7,
  "growth": { "stages": 8 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": 12 },
  "needsOxygen": true,
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note.bell", "resonateSound": "minecraft:block.note.chime" },
  "contactDamage": { "amount": 1.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [ { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 } ],
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "meta": 0,
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "oreDict": ["oreRuby"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "meta": 1,
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3,
      "contactDamage": { "amount": 0 }
    }
  }
}
```

### Typen

*blöcke*

| Typ          | Was du bekommst                                                                                                                                                                                                                                                          |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `basic`      | Ein einfacher Block. Wird genommen, wenn `type` fehlt                                                                                                                                                                                                                    |
| `ore`        | Droppt etwas anderes als sich selbst, mit Glück und Behutsamkeit                                                                                                                                                                                                         |
| `falling`    | Fällt wie Sand oder Kies                                                                                                                                                                                                                                                 |
| `slab`       | Unten, oben und doppelt, und zwei davon verschmelzen in der Hand                                                                                                                                                                                                         |
| `stairs`     | Ecken und Steigungen werden dir abgenommen                                                                                                                                                                                                                               |
| `fence`      | Verbindet sich mit seinen Nachbarn und mit Zäunen aus anderen Mods                                                                                                                                                                                                       |
| `pane`       | Verbindet sich wie Glasscheiben                                                                                                                                                                                                                                          |
| `wall`       | Verbindet sich wie Bruchsteinmauern, mit der Pfostenform                                                                                                                                                                                                                 |
| `door`       | Zwei Blöcke hoch, öffnet sich per Hand und hört auf Redstone. Nutzt eine einzige Variante, weil die übrigen Metadaten Scharnier, Ausrichtung und den Offen-Zustand tragen                                                                                                |
| `trapdoor`   | Eine Klappe oben oder unten an einem Block, per Hand oder per Redstone zu öffnen. Eine Variante; die Metadaten tragen Ausrichtung, Hälfte und den Offen-Zustand                                                                                                          |
| `fence_gate` | Ein Tor in einer Zaunreihe, per Hand oder per Redstone zu öffnen, und abgesenkt, wo es auf eine Mauer trifft. Eine Variante                                                                                                                                              |
| `banner`     | Ein Banner auf einem Pfosten oder an einer Wand, sechzehn stehende Drehungen, mit deinem eigenen Muster. Registriert für das hängende einen zweiten Block namens `<name>_wall`                                                                                           |
| `ladder`     | Kletterbar, an eine Wand gesetzt                                                                                                                                                                                                                                         |
| `torch`      | Wand- und Bodenplatzierung, mit Partikel                                                                                                                                                                                                                                 |
| `portway`    | Trägt sich in die Liste der Ziele jedes Spielers ein, der es benutzt, und öffnet ein Menü, aus dem man zu jedem davon reisen kann, auch in andere Dimensionen. Seine Block-Entity speichert nur einen Namen                                                              |
| `bell`       | Eine Glocke, wie Dörfer sie ab 1.14 haben: läutet, wenn man sie an der Seite benutzt, bei Redstone oder wenn ein Geschoss sie trifft, schwingt in ihrem Gestell und lässt Angreifer in der Nähe leuchten. Eine Variante; die Metadaten tragen Ausrichtung und Aufhängung |
| `log`        | Dreht sich zu der Fläche, gegen die du ihn setzt, und steht als `logWood` im Ore-Dictionary, damit Baumfällen und Blast Plaster ihn als Stamm behandeln                                                                                                                  |
| `pillar`     | Dreht sich wie `log` zu der Fläche, gegen die du ihn setzt, steht aber nicht im Ore-Dictionary, sodass Baumfällen und Blast Plaster ihn in Ruhe lassen                                                                                                                   |
| `carpet`     | Eine dünne Schicht, ein Sechzehntel Block hoch, wie der Teppich aus Vanilla. Er lässt sich nicht über Luft setzen und bricht samt Drop ab, wenn der Block darunter verschwindet                                                                                          |
| `leaves`     | Zerfällt, lässt sich scheren, wird eingefärbt und droppt einen Setzling, und steht als `treeLeaves` im Ore-Dictionary                                                                                                                                                    |
| `sapling`    | Wächst zu einem Baum oder zu einer deiner Strukturen                                                                                                                                                                                                                     |
| `crop`       | Wächst durch Stufen, droppt Saatgut und ein Ernte-Item; mit `tall` mehrere Blöcke hoch                                                                                                                                                                                   |
| `flower`     | Eine einblockige Pflanze auf Erde; mit `tall` mehrere Blöcke hoch, als Ganzes platziert                                                                                                                                                                                  |
| `cane`       | Wächst als Säule nach oben, wie Zuckerrohr oder Kaktus                                                                                                                                                                                                                   |
| `vine`       | Klettert und hängt an den Seiten von Blöcken                                                                                                                                                                                                                             |
| `portal`     | Schickt alles, was hineinläuft, in eine andere Dimension                                                                                                                                                                                                                 |
| `container`  | Enthält ein Inventar, das ein Spieler öffnen kann, in beliebiger Größe, und kann sich beim ersten Öffnen selbst aus einer Beutetabelle füllen. Wird als gewöhnlicher Block oder als Truhe gezeichnet, je nachdem, was das Pack verlangt                                  |

### Dateischlüssel

*blöcke*

| Schlüssel                    | Pflicht                               | Wert                                                      | Standard                                                                                                 | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ---------------------------- | ------------------------------------- | --------------------------------------------------------- | -------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                   | ja, außer `compressable` nennt `of`   | Objekt aus Variantenname zu Variante                      |                                                                                                          | Ein Eintrag pro Metadatenwert. Der Schlüssel benennt diesen Wert im Blockstate, im Modellpfad und im Sprachschlüssel. Der Registry-Name kommt aus dem Pfad der Datei selbst                                                                                                                                                                                                                                                                                                                                                |
| `type`                       | nein                                  | einer der Typen oben                                      | `basic`                                                                                                  | Welche Form der Block annimmt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `material`                   | nein                                  | eines der [Blockmaterialien](11-reference.md#wertelisten) | `rock`; `banner`: `wood`                                                                                 | Abbauverhalten, Kolben, Feuer und Flüssigkeiten                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `soundType`                  | nein                                  | einer der [Sound-Typen](11-reference.md#wertelisten)      | `stone`; `wood` bei `log`, `plant` bei `leaves` und `crop`, der des `modelBlock` bei `stairs` und `wall` | Schritte, Abbauen und Setzen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `mapColor`                   | nein                                  | eine der [Kartenfarben](11-reference.md#wertelisten)      | vom Material                                                                                             | Wie er auf einer Karte aussieht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `harvestTool`                | nein                                  | `pickaxe`, `axe`, `shovel`                                | `pickaxe`                                                                                                | Welches Werkzeug ihn abbaut                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `harvestToolLevel`           | nein                                  | Ganzzahl, 0 oder mehr                                     | `0`                                                                                                      | 0 Holz, 1 Stein, 2 Eisen, 3 Diamant, höher für Werkzeuge eines höheren Materials `harvestLevel`                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `silkHarvest`                | nein                                  | boolean                                                   | `true`                                                                                                   | `true`: Behutsamkeit gibt den Block selbst zurück. `false`: Sie gibt ihn nicht zurück                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `opensWith`                  | nein                                  | Item-ID                                                   | keine                                                                                                    | Macht den Block zur Schatzkiste: Abbauen liefert den Block selbst, ein Rechtsklick mit dem genannten Item verbraucht eines, spielt den Abbau-Sound, schüttet die `drops`-Liste der Variante aus und entfernt den Block. Jeder andere Klick zeigt die Aktionsleisten-Zeile `tile.<pack>:<block>.<variant>.locked` aus den Sprachdateien                                                                                                                                                                                     |
| `openSound`                  | nein                                  | Sound-Name                                                | der Abbau-Sound                                                                                          | Was eine Schatzkiste beim Öffnen statt ihres Abbau-Sounds spielt                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `expDrop`                    | nein                                  | Objekt mit `min` und `max`                                | keines                                                                                                   | Erfahrung beim Abbauen ohne Behutsamkeit                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `creativeTab`                | nein                                  | Tab-Name                                                  | keiner                                                                                                   | Der Tab, in dem er auftaucht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `renderLayer`                | nein                                  | `solid`, `cutout`, `cutout_mipped`, `translucent`         | passend zum Typ                                                                                          | Wie er gezeichnet wird. Standardmäßig `cutout_mipped` für `pane` und für `leaves`, `cutout` für `sapling`, `flower`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` und `bell`, `translucent` für `portal`, sonst `solid` (oder `cutout`, wenn `opaque` false ist). Das gilt auch für ein selbst mitgeliefertes Modell; ein gesetzter Wert hat Vorrang                                                                                                                                                              |
| `opaque`                     | nein                                  | boolean                                                   | `true`                                                                                                   | `true`: Er blockiert Sicht und Licht vollständig. `false`: Sicht und Licht gehen durch ihn hindurch; der Standard ist `false` bei `sapling`, `flower`, `crop`, `cane` und `vine`                                                                                                                                                                                                                                                                                                                                           |
| `fullCube`                   | nein                                  | boolean                                                   | wie `opaque`                                                                                             | `true`: Er füllt seinen ganzen Raum aus. `false`: Er tut es nicht                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lightOpacity`               | nein                                  | 0 bis 255                                                 | `255`, wenn opak, sonst `0`                                                                              | Wie viel Licht er schluckt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `slipperiness`               | nein                                  | float                                                     | `0.6`                                                                                                    | Eis ist `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `flammability`               | nein                                  | int                                                       | `0`                                                                                                      | Wie bereitwillig Feuer ihn verzehrt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `fireSpread`                 | nein                                  | int                                                       | `0`                                                                                                      | Wie bereitwillig Feuer von ihm überspringt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `enchantPower`               | nein                                  | Zahl von 0 bis 15                                         | `0`                                                                                                      | Wie viel dieser Block der Macht eines Verzauberungstisches hinzufügt, wenn er im Ring um den Tisch steht, so wie Bücherregale es tun. Ein Bücherregal zählt `1`; der Tisch rechnet insgesamt höchstens 15 Macht.                                                                                                                                                                                                                                                                                                           |
| `explosionResistanceDivisor` | nein                                  | float                                                     | `1.0`                                                                                                    | Teilt den `resistance`-Wert jeder Variante gegenüber Explosionen                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `modelBlock`                 | nein                                  | Blockname                                                 | `minecraft:stone`                                                                                        | Block, dessen Modell geliehen wird, wenn deiner keines hat                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `modelMeta`                  | nein                                  | int                                                       | `0`                                                                                                      | Welche Variante dieses Modells                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `itemModel`                  | nein                                  | `state`, `item`                                           | `state`                                                                                                  | `state` folgt dem Blockstate, `item` sucht eine eigene Datei                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tint`                       | nein                                  | `biome`, `none` oder eine Hex-Farbe                       | keine                                                                                                    | Braucht einen `tintindex` im Modell, um zu wirken                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `plantTypes`                 | nein                                  | Liste von [Pflanzentypen](11-reference.md#wertelisten)    | keine                                                                                                    | Was darauf gepflanzt werden kann                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `behavesAs`                  | nein                                  | Liste aus `till`, `path`, `bush`, `animals`               | keine                                                                                                    | Vanilla-Verhalten, das er übernimmt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `blocksSpawns`               | nein                                  | Objekt mit `radius`, `mobs`, `entities`                   | keine                                                                                                    | Natürliche Mob-Spawns innerhalb von `radius` um diesen Block werden gestoppt. Siehe [Schutz vor Spawns und Wetter](#schutz-vor-spawns-und-wetter)                                                                                                                                                                                                                                                                                                                                                                          |
| `blocksWeather`              | nein                                  | Objekt mit `radius`                                       | keine                                                                                                    | Regen und Schnee hören in den Spalten innerhalb von `radius` um diesen Block auf. Siehe [Schutz vor Spawns und Wetter](#schutz-vor-spawns-und-wetter)                                                                                                                                                                                                                                                                                                                                                                      |
| `bounds`                     | nein                                  | Liste aus sechs Zahlen, 0 bis 1                           | ganzer Block                                                                                             | Der Umriss, den du anvisierst, als `[x1, y1, z1, x2, y2, z2]`, und auch die Kollisionsbox, außer `collision` setzt eine eigene. Eine ungültige Angabe wird ins Log geschrieben und ignoriert                                                                                                                                                                                                                                                                                                                               |
| `collision`                  | nein                                  | `false` oder eine Liste aus sechs Zahlen, 0 bis 1         | eigene des Blocks                                                                                        | Woran Wesen stoßen und worauf sie stehen, als `[x1, y1, z1, x2, y2, z2]`. `false`: sie gehen hindurch. Eine ungültige Box oder ein ungültiger Wert wird ins Log geschrieben und ignoriert                                                                                                                                                                                                                                                                                                                                  |
| `speedFactor`                | nein                                  | Zahl, 0 oder mehr                                         | `1`                                                                                                      | Bei jedem Tick, den ein Wesen auf dem Block verbringt, wird seine Geschwindigkeit damit multipliziert. Unter `1` bremst es, über `1` beschleunigt es                                                                                                                                                                                                                                                                                                                                                                       |
| `jumpFactor`                 | nein                                  | Zahl, 0 oder mehr                                         | `1`                                                                                                      | Multipliziert den Sprung eines Mobs oder Spielers, der vom Block springt. `0` verhindert das Springen. Schleime und gerittene Pferde ignorieren es                                                                                                                                                                                                                                                                                                                                                                         |
| `requires`                   | nein                                  | Liste von Mod-IDs oder Pack-Namespaces                    | keine                                                                                                    | Die Datei wird übersprungen, wenn nicht alle da sind                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `particle`                   | nur `torch`                           | `none`, `flame`, `colored`                                | `flame`                                                                                                  | Der Partikel über einer Fackel; für Partikel an beliebigen Blöcken siehe `particles`                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `particleColor`              | nur `torch`                           | Hex-Farbe                                                 | `FFFFFF`                                                                                                 | Wird genutzt, wenn `particle` auf `colored` steht                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `smoke`                      | nur `torch`                           | boolean                                                   | `true`                                                                                                   | `true`: Sie raucht. `false`: Sie raucht nicht                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `contactDamage`              | nein                                  | Objekt                                                    | keiner                                                                                                   | Verletzt, was auf dem Block steht. Siehe [Kontaktschaden und Partikel](#kontaktschaden-und-partikel)                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `particles`                  | nein                                  | Liste von Objekten                                        | keine                                                                                                    | Partikel, die der Block selbst abgibt, für jeden Typ. Siehe [Kontaktschaden und Partikel](#kontaktschaden-und-partikel)                                                                                                                                                                                                                                                                                                                                                                                                    |
| `randomTick`                 | nein                                  | Objekt                                                    | keiner                                                                                                   | Der Block wird bei seinem eigenen Zufallstick zu einem anderen Block. `becomes` ist der Blockzustand, zu dem er wird (Pflicht), `chance` die Chance je Zufallstick (`0` bis `1`, Standard `1`), `sound` ein Geräusch, das dabei am Block abgespielt wird (Standard keines). `randomTickSpeed` der Welt muss über 0 liegen. Gilt für einfache Blöcke und die darauf aufbauenden Typen, nicht für Pflanzen, Flüssigkeiten oder andere Typen mit eigenem Tick. Ein Block mit `spreadsOnto` breitet sich weiter aus wie bisher |
| `detector`                   | nein                                  | Name, etwa `gate_sensor`                                  | keiner                                                                                                   | Lässt den Block Redstone-Änderungen melden. Er bekommt einen Blockzustand `powered`, der an- und ausgeht, wenn Redstone-Strom ihn erreicht und wieder verlässt, und löst ein `detector_change`-Ereignis aus. Funktioniert nur bei Blöcken vom Typ `basic`, `ore` und `container`, mit höchstens 8 Varianten (Meta 0 bis 7). Sonst protokolliert RDPL einen Fehler und ignoriert `detector`, die Varianten bleiben erhalten                                                                                                 |
| `detectorOnPlace`            | nein                                  | boolean                                                   | `false`                                                                                                  | Nur mit `detector`. `true`: Beim Platzieren des Blocks wird `detector_change` ebenfalls ausgelöst, ob er Strom führt oder nicht. `false`: Es wird nur ausgelöst, wenn sich seine Stromzufuhr später ändert                                                                                                                                                                                                                                                                                                                 |
| `leafSapling`                | nur `leaves`                          | Blockname                                                 | keiner                                                                                                   | Der Setzling, den sie droppen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `leafSaplingChance`          | nur `leaves`                          | int                                                       | `5`                                                                                                      | Chance in Prozent, 0 bis 100, dass ein abgebautes Blatt den Setzling droppt. Höher heißt häufiger, und jede Glücksstufe addiert 2                                                                                                                                                                                                                                                                                                                                                                                          |
| `seed`                       | nur `crop`                            | Itemname                                                  | `minecraft:wheat_seeds`                                                                                  | Das Item, das sie pflanzt, und was eine unreife Pflanze droppt                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `produce`                    | nur `crop`                            | Itemname                                                  | `minecraft:wheat`                                                                                        | Was die Ernte bringt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `maxAge`                     | nur `crop`                            | int                                                       | `7`                                                                                                      | Wie viele Wachstumsstufen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `growth`                     | nur Pflanzen                          | Objekt                                                    | keines                                                                                                   | Siehe [Wachstum](#wachstum)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `tall`                       | crop, flower                          | Objekt                                                    | keines                                                                                                   | Mehrere Blöcke hoch. Siehe [Hohe Pflanzen](#hohe-pflanzen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `sapling`                    | nur `sapling`                         | Objekt                                                    | keines                                                                                                   | Siehe [Setzlinge](#setzlinge)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `needsOxygen`                | `crop`, `flower`, `sapling`, `leaves` | boolean                                                   | `true`                                                                                                   | `true`: Mit GalaxySpace verdorrt ein `crop`, `flower`, `sapling` oder `leaves` dort, wo es keinen Sauerstoff gibt. `false`: Es verdorrt nicht aus Sauerstoffmangel. Siehe [Sauerstoff](#sauerstoff)                                                                                                                                                                                                                                                                                                                        |
| `portal`                     | nur `portal`                          | Objekt                                                    | keines                                                                                                   | Siehe [Portale und Tore](06-the-world-2.md#portale-und-tore)                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `container`                  | nur `container`                       | Objekt                                                    | keines                                                                                                   | Siehe [Behälter](#behälter)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `portway`                    | nur `portway`                         | Objekt                                                    | keines                                                                                                   | Siehe [Wegportale](#wegportale)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `bell`                       | nur `bell`                            | Objekt                                                    | keines                                                                                                   | Siehe [Glocken](#glocken)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `tagged`                     | nein                                  | `true` oder `false`                                       | `true`                                                                                                   | Nur für `log`: `false` lässt den Block aus dem Ore-Dictionary-Namen `logWood` heraus, so wie es `pillar` tut                                                                                                                                                                                                                                                                                                                                                                                                               |
| `weight`                     | nein                                  | Zahl ab 0                                                 | keine                                                                                                    | Traggewicht des Items des Blocks, in der Einheit der Gewichtsdateien. Schlägt jeden Eintrag in den Gewichtsdateien. Siehe [Item-Gewichte](04-crafting-loot-and-trade.md#item-gewichte)                                                                                                                                                                                                                                                                                                                                     |

Ein Block mit `detector` meldet Redstone-Änderungen an Skripte, als [`detector_change`-Ereignis](09-control-1.md#skriptereignisse). Sein `powered`-Zustand wird mit der Welt gespeichert, daher geht bei einem Neustart nichts verloren. Beide Zustände werden mit der Variante gezeichnet, die die Blockstate-Datei bereits nennt, und das Modell ist für beide gleich, daher braucht die Blockstate-Datei keine `powered`-Varianten. Ein Detektor, der neben einer Stromquelle platziert wird, wird als eingeschaltet erfasst, ohne auszulösen, es sei denn, `detectorOnPlace` ist `true`. Wird `detector` bei bereits platzierten Blöcken ergänzt, laden sie ausgeschaltet und melden bei ihrem nächsten Nachbarupdate. Wird `detector` aus einem Pack entfernt, während ein Detektor eingeschaltet ist, lädt dieser Block als namenlose Platzhaltervariante, daher schalte die Detektoren aus, bevor du den Schlüssel entfernst.

### Kontaktschaden und Partikel

*Blöcke*

```json
{
  "type": "basic",
  "material": "rock",
  "contactDamage": { "amount": 2.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [
    { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 },
    { "type": "smoke", "chance": 0.1, "count": 1, "spread": 0.4 }
  ],
  "variants": {
    "ember": { "meta": 0 },
    "cinder": { "meta": 1, "contactDamage": { "amount": 0 }, "particles": [] }
  }
}
```

Jeder Blocktyp akzeptiert beide Schlüssel, außer Flüssigkeiten (die stattdessen ihre `creatures`-Schlüssel nutzen). `contactDamage` verletzt lebende Kreaturen, die auf dem Block stehen, so wie Vanilla-Magma: Alle `every` Ticks nimmt jede `amount` von `damageType`. Ein schleichender Spieler wird ebenfalls verletzt, außer `sneakSafe` ist `true`, so wie es bei Magma ist. Items und andere nicht lebende Entitäten werden nicht verletzt. `particles` zeichnet jeden Eintrag auf jedem Client in der Nähe des Blocks, einige Male pro Sekunde: mit der angegebenen `chance` erscheinen `count` Partikel vom Typ `type` an einer zufälligen Stelle im Umkreis von `spread` Blöcken um die Mitte des Blocks, über seiner Oberseite. Der eigene `contactDamage` oder `particles` einer Variante ersetzt die der Datei. Komprimierte Schichten kopieren keines von beiden.

| Schlüssel                       | Pflicht | Werte                          | Standard    | Bedeutung                                                                                                                           |
| ------------------------------- | ------- | ------------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `contactDamage.amount`          | nein    | Fließkommazahl, 0 bis 1000     | `1.0`       | Schaden pro Treffer; `0` bedeutet keinen                                                                                            |
| `contactDamage.damageType`      | nein    | Text                           | `hot_floor` | Schadensquelle: `hot_floor`, `in_fire`, `on_fire`, `lava`, `drown`, `magic`, `wither`, `generic` oder ein eigener Name              |
| `contactDamage.every`           | nein    | Ganzzahl in Ticks, 1 oder mehr | `20`        | Ticks zwischen den Treffern                                                                                                         |
| `contactDamage.skipsFireImmune` | nein    | `true` oder `false`            | `true`      | `true`: feuerimmune Kreaturen werden nicht verletzt                                                                                 |
| `contactDamage.sneakSafe`       | nein    | `true` oder `false`            | `false`     | `true`: ein schleichender Spieler wird nicht verletzt                                                                               |
| `particles[].type`              | ja      | Partikelname                   |             | Der Partikel, nach den Namen, die der Schlüssel `particle` eines Herzstils annimmt; einer, der Argumente braucht, wird übersprungen |
| `particles[].chance`            | nein    | Fließkommazahl, 0 bis 1        | `0.2`       | Chance auf einen Partikelschub, bei jeder Animation des Blocks durch das Spiel                                                      |
| `particles[].count`             | nein    | Ganzzahl, 1 bis 16             | `1`         | Partikel pro Schub                                                                                                                  |
| `particles[].spread`            | nein    | Fließkommazahl, 0 bis 4        | `0.5`       | Wie weit von der Mitte und wie weit über der Oberseite sie erscheinen                                                               |

### Komprimierte Schichten

*blöcke*

`compressable` stapelt Schichten auf die Variante mit dem kleinsten Metadatenwert einer Blockdatei. Diese Variante ist Schicht 0, und pro Datei entsteht nur ein Satz Schichten. Schicht 1 bis 16 bekommen die Metadatenwerte 0 bis 15 von `<name>_compressed`, Schicht 17 bis 20 die Metadatenwerte von `<name>_compressed_2`. Härte und Widerstand wachsen mit jeder Schicht, jede Schicht droppt sich selbst, und Werkzeug und Sound kommen von der Basis.

Jede Schicht bekommt außerdem einen Ore-Dictionary-Namen, `compressed<Name><n>x`, und eine Textur, die dunkler ist als die darunter, mit wachsendem Rahmen. Eine Basis, die brennt, gibt jeder Schicht die zehnfache Brenndauer der Schicht darunter.

Ein `container`-Block oder ein Block mit `detector` kann nicht die Basis sein, da die Schichten einfache Blöcke ohne beides sind. RDPL meldet einen Fehler im Log und erstellt dafür keine Schichten.

Eine Datei ohne eigenen Block kann stattdessen einen Gegenstand komprimieren, mit `item`. Schicht 0 ist dann ein Block, den RDPL erzeugt: neun Gegenstände ergeben im Crafting diesen Block, und aus ihm werden zurück neun. Er nimmt den Metadatenwert 0 von `<name>_compressed`, sodass dieser Block die Schichten 0 bis 15 enthält und `<name>_compressed_2` den Rest. Seine Textur ist die des Gegenstands selbst, auf einem Hintergrund in dessen Farbe und abgedunkelt. Wie bei Additional Compression hat Schicht 0 die Härte 6 und brennt zehnmal so lange wie ein Gegenstand, und die Ore-Dictionary-Namen beginnen bei `compressed<Name>1x` für Schicht 0, sodass eine nach dem Gegenstand benannte Datei dieselben Namen bekommt wie Additional Compression.

Wenn du die Schichten selbst zeichnen willst, lege eine PNG dort ab, wo RDPL sonst eine zeichnen würde: `assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`, wobei `<namespace>` der Namespace der Datei und `<n>` die Schichtnummer ist. RDPL zeichnet nur die Schichten, die deine Packs nicht mitliefern, du kannst also eine Schicht oder alle ersetzen. Wenn du die Abdunkelung und den Rahmen von RDPL behalten, aber von einem anderen Bild ausgehen willst, gib der Datei stattdessen eine `texture`, dann wird jede Schicht daraus gebaut.

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 9 }
}
```

```json
{
  "compressable": { "item": "minecraft:flint", "layers": 3 }
}
```

```json
{
  "type": "basic",
  "variants": {
    "slate": { "meta": 0 }
  },
  "compressable": { "layers": 9 }
}
```

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 3, "weight": "scaled" }
}
```

| Schlüssel | Pflicht                        | Wert                                  | Standard         | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                       |
| --------- | ------------------------------ | ------------------------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | ja, optional mit `item`        | 1 bis 20                              |                  | Wie viele Schichten über Schicht 0 gebaut werden. Mit `item` ergibt das Weglassen nur den Block von X. Wird der Wert später gesenkt, bleiben gesetzte Blöcke erhalten; ihre Metadatenwerte rutschen auf die höchste verbleibende Schicht                                                                                                                                                                                           |
| `of`      | nur ohne `variants` und `item` | `id` oder `id:meta`, Meta 0 bis 15    | keine            | Der Block, der in einer Datei ohne `variants` komprimiert wird: ein Block eines anderen Mods, ein Vanilla-Block oder ein Block, den ein Pack definiert                                                                                                                                                                                                                                                                             |
| `item`    | nur ohne `variants` und `of`   | `id` oder `id:meta`, Meta 0 bis 32766 | keine            | Der Gegenstand, der in einer Datei ohne `variants` komprimiert wird: ein Gegenstand eines anderen Mods oder ein Vanilla-Gegenstand. Schicht 0, der Block von X, ist ein schlichter Block, den RDPL aus neun davon macht; er ist die Grundlage, auf der die komprimierten Schichten aufbauen, wie Bruchstein für `of`, und er wird nicht in `layers` mitgezählt                                                                     |
| `texture` | nein                           | Texturpfad                            | Modell der Basis | Die Basistextur, aus der die Schichten gebaut werden, statt der Textur, die RDPL aus dem Modell der Basis oder des Gegenstands liest. Nötig für ein `item` mit einer anderen Meta als 0                                                                                                                                                                                                                                            |
| `recipes` | nein                           | boolean                               | `true`           | `true` fügt die Rezepte `<name>_compress_<n>` und `<name>_decompress_<n>` hinzu: neun aus Schicht n-1 im 3x3-Raster zu einer aus Schicht n, und eine zurück zu neun. Für ein `item` machen `_compress_0` und `_decompress_0` neun Items zu Schicht 0 und zurück. `false` fügt keine der beiden Gruppen hinzu                                                                                                                       |
| `weight`  | nein                           | `none` oder `scaled`                  | `none`           | `scaled` gibt jeder Schicht das Gewicht der Basis mal neun für jede Stufe der Komprimierung, also das Gewicht der neun Items, für die sie steht, und danach das Neunfache davon für die nächste Schicht. Das Basisgewicht ist das, was das [Gewichtssystem](04-crafting-loot-and-trade.md#item-gewichte) dem Basisblock oder Basis-Item gibt, einschließlich des Standardgewichts. `none` lässt die Schichten beim Standardgewicht |

### Variantenschlüssel

*blöcke*

| Schlüssel       | Pflicht | Wert                                 | Standard           | Was er macht                                                                                                                                                |
| --------------- | ------- | ------------------------------------ | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`          | ja      | 0 bis 15                             |                    | Der Metadatenwert, den diese Variante beansprucht                                                                                                           |
| `hardness`      | nein    | float                                | `1.0`              | Wie lange das Abbauen dauert. Obsidian ist `50`, `-1` ist unzerstörbar                                                                                      |
| `resistance`    | nein    | float                                | `5.0`              | Explosionswiderstand                                                                                                                                        |
| `light`         | nein    | 0 bis 15                             | `0`                | Abgegebenes Licht                                                                                                                                           |
| `harvestLevel`  | nein    | Ganzzahl, 0 oder mehr                | `0`                | Überschreibt die Werkzeugstufe für diese Variante. Über 3 baut ihn nur ein Werkzeug ab, dessen Material einen `harvestLevel` von mindestens diesem Wert hat |
| `rarity`        | nein    | `common`, `uncommon`, `rare`, `epic` | `common`           | Farbe des Namens im Tooltip                                                                                                                                 |
| `maxSize`       | nein    | 1 bis 64                             | `64`               | Stapelgröße                                                                                                                                                 |
| `oreDict`       | nein    | Liste von Ore-Dictionary-Namen       | keine              | Ore-Dictionary-Namen, unter denen diese Variante eingetragen wird                                                                                           |
| `drops`         | nein    | Liste von Drops                      | droppt sich selbst | Was das Abbauen bringt                                                                                                                                      |
| `contactDamage` | nein    | Objekt                               | das der Datei      | Ersetzt das `contactDamage` der Datei für diese Variante; `{ "amount": 0 }` schaltet es ab                                                                  |
| `particles`     | nein    | Liste von Objekten                   | die der Datei      | Ersetzt die `particles` der Datei für diese Variante; `[]` schaltet sie ab                                                                                  |
| `container`     | nein    | Objekt mit `rows` und `columns`      | der Wert der Datei | Bei einem Behälterblock die eigene Größe dieser Variante. Siehe [Behälter](#behälter)                                                                       |

**Metadaten sind endgültig.** Die Zahl, die eine Variante beansprucht, wird in jede gespeicherte Welt geschrieben, die sie enthält. Varianten später umzunummerieren oder umzusortieren macht aus gesetzten Blöcken etwas anderes. Häng neue Varianten hinten an und benutze eine Zahl nie ein zweites Mal.

Ein `basic`-Block fasst sechzehn Varianten, ein `slab` acht, `log` und `leaves` vier, weil Achse und Zerfalls-Flag eigene Bits brauchen, und die Typen mit nur einem Zustand fassen eine.

### Drops

*blöcke*

```json
{
  "drops": [
    { "block": "mypack:ruby", "meta": 0, "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Schlüssel     | Pflicht          | Wert                 | Standard                                            | Was er macht                                                                                                                                                                                                                                                                                                    |
| ------------- | ---------------- | -------------------- | --------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | eines von beiden | Block- oder Itemname |                                                     | Was gedroppt wird                                                                                                                                                                                                                                                                                               |
| `entity`      | eines von beiden | Entity-Name          |                                                     | Eine Entity, die beim Brechen des Blocks frei wird, statt eines Items                                                                                                                                                                                                                                           |
| `meta`        | nein             | int                  | `0`                                                 | Welche Variante davon                                                                                                                                                                                                                                                                                           |
| `amount`      | nein             | int oder Bereich     | `1`                                                 | Wie viele                                                                                                                                                                                                                                                                                                       |
| `chance`      | nein             | 0 bis 100            | `100`, bzw. `0` wenn `guaranteed` auf `false` steht | Wie oft der Drop überhaupt kommt                                                                                                                                                                                                                                                                                |
| `weight`      | nein             | int                  | `0`                                                 | Über null tritt der Eintrag einem Pool bei, aus dem genau ein Drop kommt. Siehe unten                                                                                                                                                                                                                           |
| `bonusChance` | nein             | Liste von ints       | keine                                               | Liste von Prozentchancen, eine pro Glücksstufe, beginnend mit der Stufe ohne Glück. Jede ist die Chance, dass der Drop noch einmal herauskommt, in derselben Menge, gewürfelt mit denselben Würfeln wie `chance`, sodass nie mehr als ein Extra dazukommt. Der letzte Eintrag gilt auch für höhere Glücksstufen |
| `guaranteed`  | nein             | boolean              | `true`                                              | Altes Kürzel für `chance`. `true` heißt `100`, `false` heißt `0`                                                                                                                                                                                                                                                |

Jeder Eintrag ohne `weight` wird für sich entschieden, ein Block mit dreien kann also alle drei droppen oder keinen. Gibst du Einträgen ein `weight`, hören sie auf, unabhängig zu sein: Sie bilden einen Pool, aus dem bei jedem Brechen genau einer gezogen wird, mit den Gewichten als Verhältnis. Oben teilen sich Diamant und Smaragd einen Pool im Verhältnis eins zu vier, es kommt also immer einer von beiden heraus und in vier von fünf Fällen der Smaragd, während Rubin und Kohle getrennt entschieden werden und der Silberfisch wieder für sich steht. Items und Entities haben getrennte Pools, ein gewichtetes Item und eine gewichtete Entity treten also nicht gegeneinander an.

Ein Eintrag mit `entity` lässt dort, wo der Block stand, eine Entity frei, in eine zufällige Richtung gedreht, und ein Mob bekommt seine übliche Spawn-Behandlung für die Schwierigkeit vor Ort, kommt also mit der Ausrüstung und den Effekten an, die er sonst auch hätte. `amount` bestimmt wie viele, `chance` wie oft, `weight` steckt ihn in den Entity-Pool. Es passiert, während der Block bricht, ganz gleich wodurch, eine Explosion oder ein Kolben setzt sie also genauso frei wie eine Spitzhacke. `meta`, `bonusChance` und Glück bedeuten einer Entity nichts und werden ignoriert.

Ein Drop, der sowohl `block` als auch `entity` nennt, nimmt die Entity und schreibt es ins Log.

### Wachstum

*blöcke*

Für `crop`, `flower`, `cane` und `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "drop": "mypack:reed",
    "dropCount": 1,
    "chance": 4,
    "produceCount": { "min": 0, "max": 2 },
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Schlüssel         | Pflicht | Wert                               | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | ------- | ---------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stages`          | nein    | int                                | `16`     | Wachstumsstufen, bis es fertig ist                                                                                                                                                                                                                                                                                                                                                            |
| `spread`          | nein    | int                                | `0`      | Nur `vine`. `0` oder `1` schaltet die seitliche Ausbreitung ab. Darüber breitet sich eine Ranke nur dann einen Block zur Seite aus, solange weniger als so viele derselben Ranke, sie selbst mitgezählt, im Umkreis von zwei Blöcken seitlich und einem Block darüber oder darunter stehen; eine höhere Zahl lässt sie also dichter wachsen. Weiter als bis zum nächsten Block reicht sie nie |
| `maxHeight`       | nein    | int                                | `3`      | Nur `cane`. Wie hoch die Säule wächst                                                                                                                                                                                                                                                                                                                                                         |
| `drop`            | nein    | Itemname                           | keiner   | Was es beim Abbauen droppt                                                                                                                                                                                                                                                                                                                                                                    |
| `dropCount`       | nein    | int                                | `1`      | Wie viele                                                                                                                                                                                                                                                                                                                                                                                     |
| `chance`          | nein    | Ganzzahl, 1 oder mehr              | `1`      | Nur für Pflanzen. Ein Zufalls-Tick geht nur bei einem von so vielen Malen weiter zum eigenen Wachstumswurf von Vanilla, er multipliziert diesen Wurf also und ersetzt ihn nicht. `4` lässt die Pflanze etwa ein Viertel so schnell wachsen wie ohne den Schlüssel. Werte unter 1 zählen als 1. Knochenmehl ignoriert ihn                                                                      |
| `produceCount`    | nein    | int, oder `{ "min": 0, "max": 2 }` | `1`      | Nur Pflanzen mit Stufen. Wie viele Ernte-Items eine voll gewachsene Pflanze droppt, bei jeder Ernte ausgewürfelt. Ein `min` von 0 kann nichts droppen. Saatgut bleibt unverändert. Mit `tall` und `produceFrom: all` würfelt jeder reife Teil ebenfalls                                                                                                                                       |
| `needsSky`        | nein    | boolean                            | `false`  | `true`: Wächst nur, wo der Himmel zu sehen ist. `false`: Der Himmel wird nicht gebraucht                                                                                                                                                                                                                                                                                                      |
| `needsWater`      | nein    | boolean                            | `false`  | `true`: Wächst nur in Wassernähe. `false`: Wasser wird nicht gebraucht                                                                                                                                                                                                                                                                                                                        |
| `waterRange`      | nein    | int                                | `1`      | Wie weit dieses Wasser entfernt sein darf                                                                                                                                                                                                                                                                                                                                                     |
| `damage`          | nein    | boolean                            | `false`  | `true`: Verletzt, was es berührt. `false`: Das tut es nicht                                                                                                                                                                                                                                                                                                                                   |
| `damageAmount`    | nein    | float, halbe Herzen                | `1.0`    | Wie sehr es verletzt                                                                                                                                                                                                                                                                                                                                                                          |
| `breaksNeighbors` | nein    | boolean                            | `false`  | `true`: Zerstört Blöcke, die daneben gesetzt werden, wie ein Kaktus. `false`: Das tut er nicht                                                                                                                                                                                                                                                                                                |

### Hohe Pflanzen

*blöcke*

Ein `tall`-Objekt macht eine Feldfrucht oder eine Blume mehrere Blöcke hoch. Eine Feldfrucht wächst mit dem Alter durch ihre Teile nach oben, eine Blume wird als Ganzes platziert, wie eine Vanilla-Doppelpflanze.

```json
{
  "type": "crop",
  "seed": "mypack:corn_seed",
  "produce": "mypack:corn_cob",
  "maxAge": 7,
  "opaque": false,
  "tall": {
    "parts": 3,
    "rise": [3, 5],
    "produceFrom": "all",
    "regrow": true
  }
}
```

| Schlüssel     | Pflicht | Wert                                                                | Standard                                | Was er tut                                                                                                                                                                                                                                                                                                                                                            |
| ------------- | ------- | ------------------------------------------------------------------- | --------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | nein    | Objekt                                                              | keines                                  | Vorhanden: Die Pflanze ist ausgewachsen `parts` Blöcke hoch. Fehlt es: ein Block                                                                                                                                                                                                                                                                                      |
| `parts`       | nein    | int `2` bis `4`                                                     | `3`                                     | Höhe in Blöcken. Registriert `<name>_part1` bis `<name>_part<parts - 1>` neben der Basis. Ein Wert außerhalb des Bereichs wird auf ihn gekürzt                                                                                                                                                                                                                        |
| `rise`        | nein    | Liste aus `parts - 1` ints, je `1` bis `maxAge`, streng aufsteigend | `ceil(maxAge * n / parts)` für Teil `n` | Nur Feldfrucht. Das Alter der Basis, ab dem Teil `n` erscheint. Eine fehlerhafte Liste ist ein Fehler im Log, und der Standard gilt                                                                                                                                                                                                                                   |
| `produceFrom` | nein    | `base` oder `all`                                                   | `base`                                  | Nur Feldfrucht. `base`: Nur die Basis droppt Ernte und Saatgut, die Teile nichts. `all`: Jeder ausgewachsene Teil droppt zusätzlich eine Ernte                                                                                                                                                                                                                        |
| `regrow`      | nein    | boolean                                                             | `false`                                 | Nur Feldfrucht. `false`: Das Abbauen eines beliebigen Teils zerstört die ganze Pflanze. `true`: Das Abbauen von Teil `n` über der Basis entfernt die Teile `n` und höher und setzt das Alter der Basis auf `rise[n-1] - 1`, sodass sie nachwachsen. Ein Schnitt zerstört nie die Basis, kombiniere es also mit `produceFrom: all`, sonst gibt der Schnitt keine Ernte |

`opaque: false` ist Pflicht, denn eine Inhalts-Feldfrucht ohne es löst sich von selbst, und die Teile lesen dieselbe Blockdatei. `seed` und `produce` behalten ihre Bedeutung, und `growth.soil` sowie das `soil` des Saatgut-Items entscheiden weiter, worauf die Basis steht. Die Teile brauchen weder Boden noch Licht.

**Jeder Typ reagiert auf `tall` auf seine Weise.**

| Typ                       | Mit `tall`                                                                                                                                                                                                                                                                 |
| ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crop`                    | Die Teile wachsen mit dem Alter der Basis, bei den Altern aus `rise`                                                                                                                                                                                                       |
| `flower`                  | Alle Teile werden auf einmal platziert, und `rise`, `regrow` und `produceFrom` werden mit einer Warnung im Log ignoriert. Zum Platzieren müssen darüber Blöcke frei sein, wie bei einer Vanilla-Doppelpflanze, sonst scheitert es. Das Item der Basis wird einmal gedroppt |
| `cane`, `vine`, `sapling` | Nicht unterstützt: `tall` wird mit einer Warnung ignoriert. Ein `cane` und eine `vine` wachsen schon als Säule bis `growth.maxHeight`, und ein `sapling` wächst zu seinem Baum                                                                                             |

**Wie eine Feldfrucht wächst.** Nur die Basis tickt und nimmt Licht, Boden und Wachstum aus der Umgebung wie ohne `tall`. Ändert sich ihr Alter, durch einen Tick oder Knochenmehl, hält sie unter dem ersten Teil an, dessen Block darüber belegt ist, und versucht es bei späteren Ticks erneut. Jeder Teil wird dann mit dem Alter der Basis gesetzt oder platziert, sobald die Basis sein `rise`-Alter erreicht. Ein Teil, der durch eine Chunk-Grenze oder einen Befehl verloren ging, kommt beim nächsten Tick der Basis zurück. Eine Basis, die Worldgen oder ein Befehl in ausgewachsenem Alter setzt, bekommt ihre Teile auf dieselbe Weise.

**Wie sie bricht.** Ein Teil steht nur auf der Basis oder auf dem Teil darunter. Wird etwas unter einem Teil abgebaut, fällt er ab, gleich aus welchem Grund, und jeder Teil droppt einmal nach seiner eigenen Regel. Bei `regrow` auf `false` zerstört ein Spieler, der einen Teil abbaut, auch die Basis; ein anders verlorener Teil wird von der Basis nachgezogen. Abbauen im Kreativmodus droppt nichts. Knochenmehl auf einem beliebigen Teil wirkt auf die Basis.

**Box und Aussehen.** Kein Teil hat Kollision. Die Basis behält Vanillas Feldfrucht-Box nach Alter bis zu ihrem ersten `rise`-Alter, danach ist sie ein ganzer Block, und ein Teil ist ein ganzer Block, an jeder Seite um zwei Pixel eingerückt. Pick Block auf einem Teil gibt das Saatgut, bei einer Blume das Item der Basis. Jeder Teil hat einen eigenen Blockstate und eigene Modelle, siehe [Blockstates nach Typ](#blockstates-nach-typ); zeichne den Halm auf die Basis und die mittleren Teile und die Ähre auf den obersten.

### Ausbreitung

*blöcke*

Für `basic`- und `ore`-Blöcke. Ein Block, der die Blöcke nennt, auf die er sich ausbreitet, verhält sich wie Gras, das sich auf Erde ausbreitet.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| Schlüssel     | Pflicht | Wert                 | Standard | Was er macht                                                                 |
| ------------- | ------- | -------------------- | -------- | ---------------------------------------------------------------------------- |
| `spreadsOnto` | nein    | Liste von Blocknamen | keiner   | Blöcke, auf die er sich ausbreitet. Der erste ist der, in den er zurückfällt |

Der Block erhält Zufallsticks und folgt dem Vanilla-Gras. Wo das Licht über ihm 9 oder mehr beträgt, versucht er pro Tick viermal, eine zufällige Stelle bis zu einen Block seitlich und von drei Blöcken darunter bis einen darüber zu erreichen. Die Stelle wird zu diesem Block, wenn sie ein aufgeführter Block ist, das Licht darüber 4 oder mehr beträgt und der Block darüber höchstens 2 Licht blockiert. Wo das Licht über ihm unter 4 liegt und der Block darüber mehr als 2 Licht blockiert, wird er wieder zum ersten aufgeführten Block. `minecraft:dirt` ist nur gewöhnliche Erde; die Metadaten stehen als dritter Teil, also ist `minecraft:dirt:1` grobe Erde.

### Setzlinge

*blöcke*

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht.

```json
{
  "sapling": {
    "soil": ["minecraft:grass", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "structure": "mypack:ruby_tree"
  }
}
```

Ein `structure` ersetzt den generierten Baum durch eine deiner Vorlagen, und das ist der Weg, etwas zu bauen, was ein Generator nicht hinbekommt; sonst muss nichts im Block stehen. Nennst du stattdessen mehrere unter `structures`, wählt der Setzling bei jedem Wachsen eine davon aus, damit ein Wald nicht immer derselbe Baum ist:

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      "mypack:tall_ruby_tree"
    ]
  }
}
```

| Schlüssel    | Pflicht | Wert                 | Standard           | Was er macht                                                                                                                                                                                           |
| ------------ | ------- | -------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `soil`       | nein    | Liste von Blocknamen | keine              | Worauf er wächst                                                                                                                                                                                       |
| `stages`     | nein    | int                  | `2`                | Wachstumsstufen, bis er ein Baum wird                                                                                                                                                                  |
| `chance`     | nein    | int                  | `7`                | Eins zu N pro Random-Tick                                                                                                                                                                              |
| `light`      | nein    | 0 bis 15             | `9`                | Nötiges Lichtlevel                                                                                                                                                                                     |
| `log`        | nein    | Blockname            | `minecraft:log`    | Stammblock                                                                                                                                                                                             |
| `leaves`     | nein    | Blockname            | `minecraft:leaves` | Blätterblock                                                                                                                                                                                           |
| `height`     | nein    | int                  | `4`                | Stammhöhe                                                                                                                                                                                              |
| `structure`  | nein    | `namespace:name`     | keine              | Wächst zu dieser Vorlage statt zu einem generierten Baum                                                                                                                                               |
| `structures` | nein    | Liste                | keine              | Mehrere Vorlagen, aus denen bei jedem Wachsen eine gewählt wird. Jeder Eintrag ist `{ "structure": "namespace:name", "weight": 3 }` oder ein bloßer Name für gleiche Chancen. Überschreibt `structure` |

**Baumwachstum.** Gibst du dem Setzling eine `trees`-Liste, wirft er seinen Baum nicht mehr in einem Stück ab. Nach seinen eigenen Stufen beginnt er einen Baum, der ein paar Blöcke auf einmal wächst, bis zur endgültigen Form, die du aufführst. Jeder Schlüssel unten ist optional, und ohne `trees` wird keiner davon gelesen, der Setzling funktioniert also wie oben. Ist `trees` vorhanden, werden `structure` und `structures` ignoriert, und das Laden schreibt eine Warnung ins Log.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:sapling:2", "weight": 1 },
      { "own": true, "weight": 1, "inSteps": true }
    ],
    "steps": 0,
    "blocked": "wait",
    "growBy": "time",
    "stepTicks": 1200,
    "catchUp": "world",
    "catchUpLimit": 0,
    "bonemeal": "step",
    "bonemealTicks": 600,
    "bonemealChecks": false,
    "biomes": ["minecraft:forest"],
    "needsSky": false,
    "needsWater": false,
    "waterRange": 1
  }
}
```

| Schlüssel        | Pflicht             | Wert                    | Standard                                                               | Was er macht                                                                                                                                                                                                                                                                                                                                                                   |
| ---------------- | ------------------- | ----------------------- | ---------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `trees`          | nein                | Liste von Baumeinträgen | keine                                                                  | Die endgültigen Formen, zu denen der Setzling wachsen kann, jede mit optionalem `weight` (ganze Zahl, 1 oder mehr, Standard 1). Beim Start des Baums wird eine gewählt. Siehe Baumeinträge unten                                                                                                                                                                               |
| `steps`          | nein                | `0`, oder 4 bis 64      | `0`                                                                    | Wie viele Schritte der Baum vom Start bis zur vollen Größe braucht. `0` rechnet das aus Höhe und Breite der gewählten Form im Bereich 4 bis 64 aus. Ein anderer Wert außerhalb von 4 bis 64 wird auf den Bereich begrenzt und schreibt eine Warnung ins Log. `stages` sind die eigenen Stufen des Setzlings, bevor der Baum startet; `steps` ist das Wachstum des Baums danach |
| `blocked`        | nein                | `wait`, `reset`, `drop` | `wait`                                                                 | Was passiert, wenn ein Schritt keinen Platz für seine Stämme hat. `wait` versucht es bei der nächsten Chance erneut. `reset` nimmt alles weg, was der Baum gesetzt hat, und setzt den Setzling auf Stufe 0 zurück. `drop` nimmt alles weg und lässt den Setzling als Item fallen                                                                                               |
| `growBy`         | nein                | `chance`, `time`        | `chance`                                                               | `chance` macht einen Schritt, jedes Mal wenn ein Wachstumstick die `chance` passiert und die Bedingungen stimmen. `time` macht alle `stepTicks` Ticks Spielzeit einen Schritt, solange die Bedingungen gelten                                                                                                                                                                  |
| `stepTicks`      | mit `growBy` `time` | int, 1 oder mehr        | keine                                                                  | Ticks pro Schritt im Zeitmodus. Die eigenen Stufen des Setzlings zählen mit, also dauert es von der Pflanzung bis zum vollen Baum `stepTicks` mal die Stufen plus `steps`. Fehlt es bei `growBy` `time`, wächst der Setzling nach Chance, und das Laden schreibt einen Fehler ins Log                                                                                          |
| `catchUp`        | nein                | `world`, `pause`        | `world`                                                                | Zeitmodus, während der Chunk entladen ist. `world` rechnet diese Zeit gut, wenn der Chunk wieder geladen wird, und beurteilt sie nach den Bedingungen, wie sie beim Laden sind. `pause` tut das nicht                                                                                                                                                                          |
| `catchUpLimit`   | nein                | int, 0 oder mehr        | `0` (kein Limit)                                                       | Die meisten Schritte, die ein einzelnes Laden des Chunks nachholen darf. Der Rest der verdienten Zeit verfällt                                                                                                                                                                                                                                                                 |
| `bonemeal`       | nein                | `step`, `time`, `off`   | Setzling: eine Stufe pro Anwendung wie bisher; wachsender Baum: `step` | `step` gibt eine Anwendung einen Schritt, eine Setzlingsstufe oder einen Wachstumsschritt, ohne Chance-Wurf. `time` addiert `bonemealTicks` zur Uhr; im Chance-Modus wirkt es wie `step`. `off` macht Knochenmehl wirkungslos und verbraucht es nicht, am Setzling und am Baum. Der Knochenmehl-Modus von Sneak Grow folgt diesem Schlüssel                                    |
| `bonemealTicks`  | nein                | int, 0 oder mehr        | `0`                                                                    | Ticks, die eine Anwendung mit `bonemeal` `time` addiert                                                                                                                                                                                                                                                                                                                        |
| `bonemealChecks` | nein                | boolean                 | `false`                                                                | `true`: Ein Knochenmehl-Schritt braucht auch die Bedingungen, und Platz wird immer zusätzlich geprüft. `false`: Er braucht sie nicht, nur Platz wird geprüft                                                                                                                                                                                                                   |
| `biomes`         | nein                | Liste von Biom-IDs      | jedes Biom                                                             | Der Baum wächst nur in diesen Biomen                                                                                                                                                                                                                                                                                                                                           |
| `needsSky`       | nein                | boolean                 | `false`                                                                | Wie bei Pflanzen. `true`: die wachsende Spitze muss den Himmel sehen. `false`: Sie muss nicht                                                                                                                                                                                                                                                                                  |
| `needsWater`     | nein                | boolean                 | `false`                                                                | Wie bei Pflanzen. `true`: Wasser muss nahe der Basis sein. `false`: Es muss nicht                                                                                                                                                                                                                                                                                              |
| `waterRange`     | nein                | int                     | `1`                                                                    | Wie weit von der Basis aus nach Wasser gesucht wird                                                                                                                                                                                                                                                                                                                            |

`light`, `biomes`, `needsSky` und `needsWater` sind die Bedingungen, in beiden Modi. `chance` wird nur gelesen, wenn `growBy` `chance` ist; beim Setzling behält es seine Bedeutung eins zu N, und jeder Wachstumsschritt hat dieselben Odds eins zu N wie eine Stufe. Wasser und Biom werden an der Basis des Baums geprüft. Licht und Himmel werden an der wachsenden Spitze gelesen, so verschattet die eigene Krone sie nie. Die Wasserregeln, die ein Setzlingsblock schon hat, gelten weiter, solange er ein Setzling ist.

Im Zeitmodus wird einem Baum, der entladen war, beim Laden des Chunks die verpasste Zeit gutgeschrieben, nach den Bedingungen, wie sie in diesem Moment sind. Eine Nacht oder eine Dürre in der entladenen Zeit wird nicht gesondert abgezogen. Ein Baum, der im `time`-Modus gewachsen ist, wächst bei randomTickSpeed 0 weiter, aber ein Setzling, den Weltgenerierung oder eine Struktur gesetzt hat, startet erst durch einen Zufallstick, also wartet er bei randomTickSpeed 0.

Der Stamm einer `structure`-Vorlage muss auf ihrer Mittelsäule stehen, also der Mitte von Breite und Tiefe der Vorlage, abgerundet. Der Baum dreht und spiegelt sich um diese Säule, so bleibt der Stamm bei jeder Drehung dort, wo der Setzling war. Eine Vorlage ohne Log innerhalb eines Blocks der Säule wird sofort ganz gesetzt, ebenso eine ganz ohne Logs.

Knochenmehl wirkt auf jedes Log des Stamms, auf jede Spalte eines 2x2-Stamms und jedes Log darüber, nicht nur auf die Basis. Es folgt `bonemeal`, und der Baum wächst um einen Schritt.

Ein 2x2-Feld zeitgesteuerter Setzlinge ergibt einen Baum: der erste Setzling des Quadrats, der seine Zeit erreicht, lässt den Mega-Baum wachsen, und die anderen drei werden dabei verbraucht.

Wenn du eine Vorlage oder die `trees`-Liste änderst oder den Setzling entfernst, hören die schon wachsenden Bäume davon auf zu wachsen; die Blöcke bleiben, wo sie sind, und das Log sagt warum. Ein Block der eigenen Art des Baums, den ein Befehl wie `/setblock` zwischen zwei Prüfungen an die Stelle eines Baums setzt, zählt als Teil des Baums.

Eine Form über 4096 Blöcken oder außerhalb eines Kastens von 48 Blöcken Breite, 64 Höhe und 48 Tiefe um den Start wächst auf einmal ganz, mit einer Logzeile. Dieser Kasten reicht seitlich 24 Blöcke in jede Richtung, nach unten 16 und nach oben 47.

Jeder Baumeintrag ist eines von `structure`, `vanilla` oder `own`:

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| Feld               | Wert                                                         | Standard                                                                                                                                   | Was er macht                                                                                                                                                                                                       |
| ------------------ | ------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structure`        | `namespace:name` einer Vorlage                               | keine                                                                                                                                      | Die endgültige Form ist die Vorlage, auf dem Setzling zentriert wie eine `structure` oben, dann gespiegelt und um ihre Mittelsäule gedreht. Der Stamm muss auf dieser Säule stehen                                 |
| `turns`, `mirrors` | Listen, wie bei `imprint`-Vorlagen mit `turns` und `mirrors` | nur `none`                                                                                                                                 | Einmal beim Start des Baums gewählt. Nur ein `structure`-Eintrag liest sie; sonst schreiben sie eine Warnung ins Log                                                                                               |
| `vanilla`          | `minecraft:sapling:<meta>`                                   | keine                                                                                                                                      | Die endgültige Form ist der Baum, den der Vanilla-Setzling an dieser Stelle wachsen ließe, mit Vanillas eigenen Odds und seiner 2x2-Regel. Eine ID aus einem anderen Mod ist ein Fehler, und der Eintrag fällt weg |
| `own`              | `true`                                                       | keine                                                                                                                                      | Die endgültige Form ist der Baum, den der passende Setzling selbst wächst. Ein Block von dir nutzt seinen generierten Baum; ein Vanilla-Setzling nutzt seinen eigenen, wie bei `vanilla`                           |
| `inSteps`          | boolean                                                      | `true` für `structure`, `vanilla` und `own` bei einem Vanilla- oder RDPL-Setzling; `false` für `own` bei einem Setzling eines anderen Mods | `true` lässt den Baum in Schritten wachsen. `false` setzt die Form ganz, wenn der Baum startet, so wächst ein Mod-Baum so, wie sein Mod ihn gezeichnet hat, außer du schaltest es ein                              |
| `weight`           | ganze Zahl, 1 oder mehr                                      | `1`                                                                                                                                        | Sein Anteil an der Auswahl                                                                                                                                                                                         |

### Sauerstoff

*blöcke*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

Ist bei GalaxySpace `enableOxygenForPlantsAndFoods` auf `true` gesetzt, verdorrt ein `crop`, `flower` oder `sapling` auf einer Welt ohne Sauerstoff zu einem toten Busch oder verschwindet, und `leaves` trocknen aus, und zwar überall dort, wo kein abgedichteter Raum und keine Sauerstoffblase Luft um sie hält, auf einer sehr heißen oder kalten Welt außerdem überall dort, wo es keine Temperaturregelung gibt; `"needsOxygen": false` verschont den Block, sodass er dort lebt wie in der Oberwelt.

## Behälter

*blöcke und items*

`<namespace>/blocks/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "decorations",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222,
    "bauble": "body"
  },
  "variants": [ { "name": "crate", "hardness": 2.5 } ]
}
```

Ein getragenes Behälter-Item kann seine Größe je nach Variante ändern, mit dem eigenen `container`-Objekt der Variante:

```json
{
  "container": { "rows": 3, "columns": 9, "bauble": "body" },
  "variants": {
    "small":  { "meta": 0 },
    "medium": { "meta": 1, "container": { "rows": 4 } },
    "large":  { "meta": 2, "container": { "rows": 6, "columns": 11 } }
  }
}
```

Ein Pack kann Items mit `blacklist` aus einem Behälter fernhalten und mit `uses` festlegen, wie oft ein getragener Behälter sich öffnen lässt:

```json
{
  "container": { "rows": 3, "blacklist": ["minecraft:tnt", "minecraft:shulker_box", "#oreDiamond"] }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Einstellung       | Typ                     | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------------- | ----------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rows`            | int                     | `3`      | Wie viele Reihen von Plätzen, 1 bis 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `columns`         | int                     | `9`      | Wie viele Plätze in einer Reihe, 1 bis 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `lootTable`       | Text                    | leer     | Eine Beutetabelle, die in den Block gewürfelt wird, sobald zum ersten Mal etwas an seinen Inhalt kommt, ein Spieler beim Öffnen, ein Trichter, ein Komparator oder das Abbauen, genau wie sich eine Verliestruhe füllt. Ein Behälter, den ein Spieler setzt, würfelt sie nie. Leer lässt ihn leer beginnen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `chestModel`      | boolean oder Text       | `false`  | `true`: Wird als Truhe mit sich öffnendem Deckel gezeichnet statt als gewöhnlicher Block aus deinem eigenen Modell. Das Vanilla-Truhenbild wird genommen; ein Texturname wie `mypack:blocks/strongbox_chest` nimmt stattdessen deine eigene Truhentextur, für den gesetzten Block und für den Gegenstand gleichermaßen. Gib dem Blockstate das Modell `resourcedatapackloader:pack_chest` und denselben Namen unter `texture`, damit auch der Gegenstand in der Hand truhenförmig ist. Ein Block mit Truhenmodell setzt außerdem `opaque` standardmäßig auf `false`, so wie es eine Vanilla-Truhe ist, damit das Licht am Block nicht abgeschnitten wird und die Truhe nicht dunkel gezeichnet wird. `false`: Wird als gewöhnlicher Block aus deinem eigenen Modell gezeichnet.                                                                                                                                                                                                                                                                                                                  |
| `facing`          | boolean                 | `false`  | `true`: Der platzierte Block dreht seine Vorderseite, die Nordseite des Modells, zum Spieler. Unter 1.12.2 muss deine Blockstate-Datei die Varianten nennen, etwa `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; in späteren Versionen dreht der erzeugte Blockstate das Modell, und deine eigene Blockstate-Datei darf `facing` ebenfalls nennen. Auch Strukturen drehen ihn. Nur für Blöcke; an einem Item oder zusammen mit `chestModel` oder `shulkerModel` wird ein Fehler protokolliert                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `shulkerModel`    | Wahrheitswert oder Text | `false`  | `true`: zeichnet eine Shulker-Box, deren Deckel sich beim Öffnen hebt und dreht, mit den Öffnungs- und Schließgeräuschen der Vanilla-Shulker-Box und dem lilafarbenen Vanilla-Bild; ein Texturname wie `minecraft:entity/shulker/shulker_red` oder eine eigene Grafik im Aufbau der Vanilla-Grafik zeichnet stattdessen dieses, für den platzierten Block und das Item gleichermaßen. Die Box zeigt zu der Seite des Blocks, an die sie gesetzt wurde, wie eine Vanilla-Shulker-Box: Sie steht auf einem Boden, hängt von einer Decke kopfüber und liegt an einer Wand auf der Seite. Wird sie anders hingesetzt, etwa durch einen Befehl oder eine Struktur, steht sie aufrecht. Gib dem Blockstate das Modell `resourcedatapackloader:pack_shulker` mit demselben Namen unter `texture`, damit auch das Item in deiner Hand die Form einer Box hat. Standardmäßig ist `opaque` auf `false` gesetzt, wie bei `chestModel`. Setzt du beides, wird eine Truhe gezeichnet und `shulkerModel` ignoriert, mit einer Fehlerzeile, die das meldet. `false`: zeichnet wie durch `chestModel` festgelegt |
| `guiTexture`      | Text                    | leer     | Dein eigenes Hintergrundbild für den Bildschirm. Leer zeichnet eines aus dem Vanilla-Truhenbildschirm in der Größe, die Reihen und Spalten brauchen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `guiWidth`        | int                     | keiner   | Wie breit dieses Bild ist, nötig zusammen mit `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `guiHeight`       | int                     | keiner   | Wie hoch dieses Bild ist, nötig zusammen mit `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `keepContents`    | boolean                 | `false`  | `true`: Beim Abbauen fällt der Block als ein einziger Gegenstand, der alles darin behält, wie eine Shulkerkiste, und beim Setzen kommt alles wieder hinein. Er fällt als er selbst statt einer `drops`-Liste, mit jedem Werkzeug und auch bei einer Explosion, behält seinen Ambossnamen und stapelt sich nicht; baut ein Spieler im Kreativmodus einen leeren ab, fällt nichts. Der Tooltip des Gegenstands zeigt, wie viele Stapel er enthält. Er passt in keinen anderen Pack-Behälter und in keinen getragenen, und ein Trichter schiebt ihn nicht in einen `keepContents`-Block, sodass nichts verschachtelt wird; ein Behältergegenstand, der schon darin liegt, fällt beim Abbauen heraus. Nur für Blöcke. `false`: Der Inhalt verteilt sich wie bisher                                                                                                                                                                                                                                                                                                                                   |
| `ender`           | boolean                 | `false`  | `true`: Öffnet den eigenen Speicher des Spielers anstelle der Slots des Behälters, wie eine Endertruhe. Jeder Behälter mit gesetztem `ender`, Block oder Gegenstand, in der Hand oder an einem Baubles-Platz getragen, öffnet denselben Speicher, und was jeder Spieler hineinlegt, gehört nur ihm, es sei denn, `enderOwner` wählt einen anderen Speicher. Der Speicher wird mit der Welt gespeichert, einer pro Spieler über alle Dimensionen hinweg, und bleibt nach dem Tod erhalten; er fasst bis zu 108 Slots, und ein Behälter zeigt davon die ersten `rows` × `columns`, sodass ein kleinerer die übrigen außer Sicht lässt, ohne sie zu verlieren. `lootTable` und `keepContents` werden darin ignoriert, mit einer Fehlerzeile, die das sagt. Ein Trichter oder ein Rohr kann keine Gegenstände hineinbefördern, solange `enderAutomation` nicht `true` ist. `false`: Der Behälter nutzt seine eigenen Slots                                                                                                                                                                           |
| `contentsLine`    | boolean                 | `false`  | Nur bei einem Item: `true` fügt dem Item eine Tooltip-Zeile hinzu, `Enthält 3 Stapel`, die die Stapel zählt, wie es ein Block mit `keepContents` bereits tut. `false` zeigt am Item keine solche Zeile                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `enderChest`      | boolean                 | `false`  | `true` bei einem Behälter mit `ender`, höchstens 27 Slots, `enderOwner` `player` und ohne `enderAutomation`: öffnet die Vanilla-Endertruhe des Besitzers statt des eigenen Lagers des Spielers, solange der Besitzer online ist. Bei jedem anderen Behälter wird es geloggt und ignoriert. `false`: öffnet das eigene Lager des Spielers                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `enderAutomation` | boolean                 | `false`  | `true`: Nur bei einem Block mit `ender`. Trichter, Rohre und Komparatoren arbeiten dann mit dem Speicher des Spielers, der den Block gesetzt hat, egal ob dieser Spieler online ist oder nicht: sie befördern Gegenstände hinein und heraus und lesen, wie voll er ist, über die ersten `rows` × `columns` Slots. Wer den Block öffnet, sieht weiterhin seinen eigenen Speicher. Ein Block, der von etwas anderem als einem Spieler gesetzt wurde, oder der in einer älteren Version gesetzt wurde, bevor dies `true` war, hat keinen Besitzer und bleibt für Automatisierung gesperrt, bis er abgebaut und neu gesetzt wird. Ohne gesetztes `ender` wird `true` mit einer Fehlerzeile ignoriert. `false`: Trichter, Rohre und Komparatoren erreichen den Speicher nicht                                                                                                                                                                                                                                                                                                                         |
| `enderOwner`      | Text                    | `player` | Bei einem `ender`-Behälter: welcher Speicher sich öffnet. `player`: der des Öffnenden. `team`: ein Speicher, den das Team des Öffnenden teilt. `placer`: der Speicher des Spielers, der den Block platziert hat, für alle. Ohne Team oder ohne Platzierer, etwa bei einem getragenen Gegenstand, öffnet sich der eigene Speicher des Öffnenden. Bei einem Behälter ohne `ender` wird es geloggt und ignoriert                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `tooltip`         | boolean                 | `false`  | `true`: Der Gegenstand erhält graue Tooltip-Zeilen zum Behälter: wessen Endspeicher er öffnet, was er platziert oder wozu er gewaschen wird, die verbleibenden Nutzungen und der Baubles-Platz, jeweils nur wo es zutrifft. `false`: keine solchen Zeilen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `bauble`          | Text                    | leer     | Nur bei einem Gegenstand: der Baubles-Platz, an dem er getragen werden kann — `amulet`, `ring`, `belt`, `trinket`, `head`, `body` oder `charm`. Ein Rucksack nimmt meist `body` oder `charm`. Wird ignoriert, wenn Baubles nicht installiert ist; alles andere am Gegenstand funktioniert weiter. Jeder Name ist ein Feld im Baubles-Reiter, ein Gegenstand mit `body` passt also in dieses Feld und in kein anderes; `ring` sind die beiden Ringfelder, und `trinket` passt in jedes Feld. Baubles ist eine weiche Abhängigkeit: dieser Mod lädt nach ihm, wenn es da ist, und läuft ohne es, wenn nicht, sodass ein Pack, das einen Slot nennt, auch auf einem Server sicher ist, der Baubles nie gesehen hat.                                                                                                                                                                                                                                                                                                                                                                                 |
| `blacklist`       | Liste von Text          | keine    | Items, die nicht hineingelegt werden können, als Item-Namen mit optionaler Meta-Angabe oder `#`-Erznamen. Klicks, Umschalt-Klicks und Trichter lehnen sie ab. Behälter-Items und Shulker-artige Boxen, die ihren Inhalt behalten, werden ohnehin immer abgelehnt.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `uses`            | Ganzzahl                | `0`      | Bei einem getragenen Behälter-Item, wie oft es sich öffnen lässt. Jedes Öffnen verbraucht eins; am Limit bleibt es im Inventar und lässt sich nicht mehr öffnen. Eine Leiste zeigt den Rest. `0` ist unbegrenzt. Ein Block ignoriert ihn, mit einer Fehlerzeile dazu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `wornOut`         | Text                    | `keep`   | Was ein getragener Container tut, wenn seine `uses` aufgebraucht sind: `keep` bleibt und lässt sich nicht mehr öffnen, `break` wird beim letzten Öffnen verbraucht. Der Inhalt des Ender-Speichers geht nie verloren                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

Bei einem Item kann eine Variante ein eigenes `container`-Objekt tragen. Die Schlüssel der Variante ersetzen die des Items; was sie auslässt, bleibt so, wie das Item es setzt. Größe, Modelle, `ender` und der Rest werden pro Stack aus seiner Variante gelesen, sodass ein Item in mehreren Größen verkauft werden kann. Eine Variante ohne `container` nutzt die des Items. Gespeicherte Items liegen in den Daten des Stacks nach Slot-Nummer, daher behält ein Stack, der auf eine größere Variante gewechselt wird, seinen Inhalt.

Ein platzierter Behälterblock kann seine Größe je nach Variante ändern. Hier ist der Block 3 mal 9 groß, die Variante `big` 6 mal 9 und die Variante `wide` 3 mal 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": { "meta": 0 },
    "big":   { "meta": 1, "container": { "rows": 6 } },
    "wide":  { "meta": 2, "container": { "columns": 12 } }
  }
}
```

| Schlüssel | Typ | Standard        | Was er macht                                                                                                         |
| --------- | --- | --------------- | -------------------------------------------------------------------------------------------------------------------- |
| `rows`    | int | Wert des Blocks | Reihen dieser Variante, wenn sie platziert ist, 1 bis 9; andere Werte werden mit einer Fehlerzeile darauf begrenzt   |
| `columns` | int | Wert des Blocks | Spalten dieser Variante, wenn sie platziert ist, 1 bis 12; andere Werte werden mit einer Fehlerzeile darauf begrenzt |

Bei einer Blockvariante lässt sich nur die Größe ändern; jeder andere Schlüssel darin wird als unbekannt gemeldet. Eine Variante ohne `container` behält die Größe des Blocks, und ein Block ohne `container` ignoriert ihn mit einer Fehlerzeile. Die Größe wird gelesen, wenn der Behälter platziert, geöffnet, aufgerüstet oder aus einem getragenen Gegenstand abgesetzt wird. Das `placesAs` eines getragenen Behälters braucht daher dieselbe Größe wie mindestens eine Variante des Blocks, und eine Variante wird mit diesem Gegenstand nur platziert, wenn ihre Größe passt. Eine Aufrüstung zu einer Variante wird verweigert, wenn diese kleiner ist als der aufzurüstende Behälter.

**Neun Reihen mal zwölf ist die Obergrenze**, das Größte, was Iron Chest bietet, und das Meiste, was ein Bildschirm tragen kann. Ein Pack, das mehr verlangt, wird darauf gekürzt, mit einer entsprechenden Fehlerzeile. Eine Warnung zur höchsten Ausführung: ein Bildschirm mit neun Reihen ist 276 Pixel hoch, ein 1080p-Bildschirm bei GUI-Skalierung `auto` ergibt 270, also werden oben und unten je drei Pixel abgeschnitten — Skalierung 3 zeigt ihn ganz. Iron Chest bringt neun Reihen unter, weil er eigene, engere Grafiken mitliefert; ein Pack, das dasselbe will, setzt `guiTexture` und zeichnet seine eigene.

**Der Bildschirm wird gezeichnet, nicht mitgeliefert.** Ein Behälter mit höchstens neun Spalten und sechs Reihen nutzt den Truhenbildschirm des Grundspiels unverändert und sieht damit genau wie eine Truhe dieser Größe aus. Alles Größere wird beim Zeichnen aus demselben Bild zusammengesetzt — die obere Kante, eine Reihe von Feldern so oft wiederholt, wie es passt, und der untere Teil mit dem Inventar des Spielers — so kann ein Pack Größen verlangen, die kein Bildschirm des Grundspiels abdeckt, ohne ein eigenes Bild mitzuliefern. `guiTexture` setzt das alles außer Kraft, wenn ein Pack sein eigenes Aussehen will; dann müssen `guiWidth` und `guiHeight` die Größe nennen, sonst wird der gezeichnete genommen und eine Fehlerzeile sagt es.

**Was der Block tut.** Er behält seinen Inhalt über Speichern und Neuladen, lässt ihn beim Abbauen fallen, antwortet einem Komparator nach Füllstand und lässt sich wie eine Truhe im Amboss umbenennen. `chestModel` gibt ihm zusätzlich den Öffnungston und die Deckelanimation der Truhe, `shulkerModel` die Töne der Shulker-Box und ihren hebenden Deckel; sind beide weggelassen, zeichnet der Block aus dem Modell, das dein eigenes `modelBlock` nennt, sodass Kiste, Fass oder Schrank alle funktionieren.

**Ein Endbehälter ist ein Speicher pro Spieler.** Wird `ender` auf `true` gesetzt für einen Behälter, der schon Dinge enthält, bleiben diese dort, wo sie waren: ein Gegenstand hält sie außer Sicht, und sie erscheinen wieder, wenn `ender` auf `false` steht; ein Block lässt sie beim Abbauen fallen. Nichts im Speicher wandert mit dem Gegenstand, sodass ein Endrucksack abgelegt, verloren oder getauscht werden kann, ohne dass sein Inhalt mitgeht. Ohne `enderAutomation` kann ein Trichter noch herausholen, was der Block enthielt, bevor `ender` auf `true` gesetzt wurde, und ein Komparator liest diese Reste, nicht den Speicher. Mit der Option merkt sich der Block, wer ihn gesetzt hat, und alles, was ein Trichter oder ein Rohr bewegt, geht in den Speicher dieses Spielers hinein oder aus ihm heraus, derselbe, den seine Beutel und die anderen Endblöcke öffnen.

**Eine Truhe einfärben.** Das Truhenbild ist eine gewöhnliche Textur, also kann eine Pixelkarte die Vanilla-Truhe umfärben, ohne dass ein Pixel gezeichnet wird: `extends` darauf, ein `tint` dazu, und diese Karte dann in `chestModel` und als `texture` des Modells nennen.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

Der gesetzte Block und der Gegenstand in der Hand lesen denselben Namen, also passen sie zusammen. Wird er nur an einer der beiden Stellen genannt, bleibt die andere Vanilla-braun.

**Eine Shulker-Box einfärben.** Jede Vanilla-Farbe ist bereits eine Grafik, `minecraft:entity/shulker/shulker_<color>`, mit den sechzehn Farbnamen (`light_blue`, `silver` für Hellgrau). Sechzehn Farben sind also sechzehn Behälter-Dateien, die jeweils ihre Grafik in `shulkerModel` und als `texture` des Modells nennen. Eine Farbe, die Vanilla fehlt, ist eine Pixelkarte, die über `extends` auf `minecraft:textures/entity/shulker/shulker_white` aufbaut und einen `tint` hat, so wie eine Truhe umgefärbt wird. Die Grafik gehört zum ganzen Block, nicht zu einer seiner `variants`. Eine Shulker-Box behält die Seite, zu der sie zeigt, durch Speichern, Neuladen und ein Behälter-Upgrade. Wer sie abbaut und neu platziert, richtet sie neu aus, wie in Vanilla.

**Ein Behälter-Item kann getragen werden.** Gib ihm `bauble`, und wo Baubles installiert ist, sitzt es in diesem Slot und eine Taste öffnet es, ohne es abzulegen — standardmäßig `V`, in den Steuerungen unter Resource Data Pack Loader neu belegbar. `B` belegt Baubles für seinen eigenen Reiter, die beiden teilen sich also keine Taste. Erneutes Drücken, während ein getragener Behälter offen ist, geht zum nächsten getragenen weiter und springt am Ende wieder zum ersten, sodass mehrere zugleich getragene alle erreichbar sind. Die Taste erscheint nur, wenn Baubles da ist, und alles andere am Item, der Rechtsklick und sein Inventar, funktioniert so oder so. Baubles hat keinen eigenen Rucksack-Slot; `body` und `charm` sind die beiden, die ein Rucksack üblicherweise nimmt.

**Zusatzeigenschaften getragener Items.** Ein Item mit `container` kann außerdem gewaschen, als Block gesetzt, umbenannt und am Träger gezeichnet werden. Jede Einstellung ist optional, und ein Item ohne sie verhält sich wie zuvor. Alle vier gelten für Items; an einem Block werden sie mit einer Fehlerzeile ignoriert.

```json
{
  "bauble": "body",
  "container": {
    "rows": 3,
    "columns": 9,
    "washesTo": "mypack:backpack",
    "placesAs": "mypack:backpack_block",
    "rename": true,
    "wornModel": true
  },
  "variants": { "backpack_red": { "meta": 1, "maxSize": 1 } }
}
```

| Einstellung | Typ           | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------- | ------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `washesTo`  | Text          | leer     | Ein Rechtsklick auf einen Kessel mit Wasser mit diesem Item verwandelt es in das hier genannte Item, `modid:item` oder `modid:item:meta`, und behält dabei Inhalt, Name und alles andere, was daran gespeichert ist. Der Wasserstand des Kessels sinkt um eine Stufe, wie bei einer Lederrüstung, auch im Kreativmodus. Beide Items brauchen dieselben `rows`, `columns` und `ender`, sonst meldet eine Fehlerzeile es, und nichts wird gewaschen. Schleichen überspringt es. Leer: ein Kessel tut nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `placesAs`  | Text          | leer     | Schleichen und Rechtsklick auf einen Block mit diesem Item setzt es als den hier genannten Behälterblock, `modid:block`, mit allem darin und seinem Namen, und das Item wird verbraucht. Die Meta des Stacks wählt die Blockvariante mit derselben Nummer. Der Block braucht `keepContents` (oder `ender`, dann braucht auch das Item `ender`) und dieselben `rows` und `columns`, sonst meldet eine Fehlerzeile es, und das Item wird nicht platziert. Beim Abbauen dieses Blocks fällt dieses Item mit dem Inhalt wieder heraus, an Stelle des eigenen Items des Blocks. Die Abnutzung des Items (`uses`) bleibt am platzierten Block und kommt mit dem fallen gelassenen Item zurück: Jedes Öffnen des Blocks verbraucht eine Nutzung, im Kreativmodus keine, und am Ende gilt `wornOut`, wobei `break` den Block entfernt und kein Item, sondern nur den enthaltenen Inhalt fallen lässt. Ohne Schleichen öffnet sich das Item wie zuvor. Leer: das Item kann nicht platziert werden |
| `rename`    | Wahrheitswert | `false`  | `true`: Der Bildschirm des Items bekommt einen kleinen `Aa`-Knopf in der Titelleiste. Er öffnet ein Textfenster; Fertig benennt das Item (bis zu 35 Zeichen, wie beim Amboss) und öffnet den Bildschirm wieder mit dem neuen Namen im Titel, und ein leerer Name löscht ihn. Funktioniert für ein gehaltenes Item, ein Item in einem Baubles-Slot oder in `ender`. Braucht diesen Mod auf dem Client; ein Client ohne ihn sieht nie einen Knopf. `false`: kein Knopf                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `wornModel` | Wahrheitswert | `false`  | `true`, mit gesetztem `bauble`: Während das Item in einem Baubles-Slot getragen wird, wird es mit seinem eigenen Item-Modell auf dem Rücken des Trägers gezeichnet, für jeden Spieler, auch für dich selbst aus der Dritten Person. Nur das erste so getragene Item wird gezeichnet, und nichts wird gezeichnet, solange der Träger unsichtbar ist. Braucht diesen Mod auf dem Client; ein Client ohne ihn sieht nichts auf dem Rücken, und sonst ändert sich nichts. `false`: nichts wird gezeichnet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

**Die Beutetabelle füllt beim ersten Zugriff**, nicht beim Setzen, und genau das macht sie in einem Bauwerk nützlich: wer zuerst öffnet, bekommt den Wurf, und ein Trichter oder Komparator, der zuerst hinkommt, würfelt sie ebenso. Dieselbe Tabelle kann `lootTable` an einer Prägeform oder an einem Dorfgrundstück verwenden, sodass ein Pack diese Blöcke über die Weltgenerierung setzen und gleich bestücken kann.

**Jedes Item kann getragen werden.** `bauble` ist auch ein Item-Schlüssel und nicht nur einer für Behälter; ein Ring, ein Amulett oder ein Charm braucht also keinen Behälter. Das Item kommt in den Baubles-Slot, und solange es dort ist, wirken `wornEffects` und `wornAttributes` auf den, der es trägt. Ein Rüstungs-Item braucht überhaupt kein `bauble`: Dieselben zwei Schlüssel gelten, während es im eigenen Rüstungsslot getragen wird, und das funktioniert ohne installierte Baubles.

```json
{
  "bauble": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "meta": 0, "maxSize": 1 } }
}
```

Ein Eintrag in `wornEffects` nimmt `potion`, `amplifier`, `ambient` und `showParticles`, das hier `false` ist. Er hat kein `duration`: Der Effekt wird gehalten, solange das Item getragen wird, und klingt ein bis zwei Sekunden nach dem Ablegen ab. Ein Eintrag in `wornAttributes` nimmt `attribute`, `amount` und `operation`, wobei `0` addiert, `1` die Basis multipliziert und `2` das Gesamtergebnis multipliziert; die Änderung wird mit dem Item wieder abgenommen. Es gibt kein `uuid`: Die Änderung ist nach dem Item benannt, zwei gleiche getragene Items teilen sich also eine Änderung und stapeln sich nicht. Effekte werden einmal pro Sekunde gelesen, Attribute aus einem Baubles-Slot ebenfalls. Ein Attribut an einem `armor`-Item wird in dem Moment angewendet, in dem es angelegt wird, und in dem Moment entfernt, in dem es abgelegt wird; es erscheint im Tooltip wie jedes Rüstungsattribut. Keines von beiden wird mit dem Spieler gespeichert. Ein Rüstungs-Item in der Hand oder im falschen Slot per Befehl tut nichts. Ein Mob, der die Rüstung trägt, bekommt die Attribute, aber nicht die Effekte. Wird ein Lebensbonus abgenommen, sinkt die Gesundheit des Trägers auf das neue Maximum. Die Curios-Slot-Typen, die ein moderner Pack hinzufügen kann, haben hier kein Gegenstück, weil die Baubles-Slots fest sind; der Ordner `curioslots` wird in dieser Version deshalb nicht gelesen.

### Einen Behälter aufwerten

*items*

`<namespace>/items/*.json`

```json
{
  "type": "container_upgrade",
  "creativeTab": "tools",
  "upgrade": {
    "paths": [
      { "fromBlock": "mypack:wood_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "mypack:copper_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest:2", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt", "advancement": "mypack:story/smith", "gate": "mypack:forge_access" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

Ein getragenes Behälter-Item wird über einen Pfad aus Item-Namen aufgewertet:

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| Einstellung    | Typ                | Standard | Was sie macht                                                                                                                                                                                                                                     |
| -------------- | ------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | Liste von Objekten | keine    | Die Änderungen, die dieser Gegenstand vornehmen kann, jeweils ein `fromBlock` und ein `toBlock`. Der erste Eintrag, dessen `fromBlock` passt, wird benutzt                                                                                        |
| `fromBlock`    | Text               | keine    | Der Behälterblock, an dem der Gegenstand wirkt                                                                                                                                                                                                    |
| `toBlock`      | Text               | keine    | Der Behälterblock, zu dem er wird. Er muss mindestens ebenso viele Plätze haben                                                                                                                                                                   |
| `fromItem`     | Text               | keine    | Das getragene Behälter-Item, auf das der Pfad wirkt, als Item-Name mit optionaler Meta, etwa `mypack:backpack:0`. Verwende es mit `toItem` statt `fromBlock` und `toBlock`                                                                        |
| `toItem`       | Text               | keine    | Das Behälter-Item, zu dem es wird, genauso geschrieben. Es muss mindestens ebenso viele Plätze haben                                                                                                                                              |
| `consume`      | boolean            | `true`   | `true`: Verbraucht pro Aufwertung einen Gegenstand. `false`: Es wird keiner verbraucht. Ein Spieler im Kreativmodus verbraucht nie einen                                                                                                          |
| `unopenedLoot` | Text               | `refuse` | Was mit einem Behälter geschieht, dessen Beute noch nicht ausgewürfelt wurde. `refuse` bittet den Spieler, ihn zuerst zu öffnen; `carry` nimmt die wartende Beutetabelle mit, sodass sie beim ersten Öffnen des größeren Behälters gewürfelt wird |

Jeder Eintrag in `paths` kann außerdem diese Einstellungen setzen, die bestimmen, wie der Inhalt wandert.

| Pfad-Einstellung | Typ             | Standard    | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------- | --------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`    | Text            | leer        | Ein Fortschritt, den der Spieler erreicht haben muss, um diesen Pfad zu nutzen. Ohne ihn meldet die Aktionsleiste es, und das Item bleibt erhalten                                                                                                                                                                                                                                                                         |
| `gate`           | Name eines Tors | leer        | Ein [Tor](06-the-world-2.md#tore), das offen sein muss, damit der Spieler diesen Pfad nutzen kann. Ein geschlossenes Tor weist ihn ab und behält das Item                                                                                                                                                                                                                                                                  |
| `contents`       | Text            | `container` | Was der Pfad bewegt. `container` ist die Änderung zwischen zwei Behältern dieses Loaders; `slots` verschiebt die Gegenstände über das Inventar und funktioniert daher mit jedem Speicherblock jeder Mod; `nbt` behält die gespeicherten Daten der Blockentität unverändert, für zwei Blöcke, die gleich speichern. Die Platzregel von `toBlock` gilt bei `container` und bei `slots`, solange `fewerSlots` nicht `fit` ist |
| `linked`         | Text            | `refuse`    | Bei einem `slots`-Pfad: was mit einer Doppeltruhe oder jedem Block geschieht, der seinen Speicher mit einem anderen teilt. `refuse` weist ihn ab; `half` wertet nur den angeklickten Block auf. Ein `nbt`-Pfad lehnt ihn immer ab                                                                                                                                                                                          |
| `fewerSlots`     | Text            | `refuse`    | Bei einem `slots`-Pfad: ob ein Ziel mit weniger Plätzen, als der alte Block zeigt, erlaubt ist. `refuse` weist es ab; `fit` packt die Gegenstände in die vorhandenen Plätze und lehnt trotzdem ab, wenn sie nicht alle hineinpassen                                                                                                                                                                                        |
| `strict`         | boolean         | `true`      | Bei einem `slots`-Pfad lehnt er bei `true` ab, was sich nicht genau verschieben lässt: eine Flüssigkeit, auch Brennstoff, den ein Block nur in seinen gespeicherten Daten hält, und einen Block, dessen Plätze andere Gegenstände zeigen, als er speichert. Mit `false` wird verschoben, was die Plätze zeigen                                                                                                             |
| `state`          | Text            | `carry`     | Bei einem `slots`- oder `nbt`-Pfad: der Zustand des neuen Blocks. `carry` übernimmt Ausrichtung, Achse, Drehung und Wasserfüllung des alten Blocks, soweit der neue sie hat; `named` gibt ihm den in `toBlock` geschriebenen Zustand, wobei eine Zahl nach dem Namen die Metadaten sind, wie in `mypack:iron_chest:2`. Ein `toBlock` mit Zahl wird immer wie geschrieben genommen                                          |

**Was mitwandert.** Jeder Gegenstand bleibt auf seiner Platznummer, ebenso Ausrichtung, eigener Name und Schloss. Ein Ziel mit mehr Spalten zeigt dieselben Gegenstände in anderer Anordnung, weil die Plätze von links nach rechts und von oben nach unten gezählt werden. Eine am Ziel gesetzte Beutetabelle wird bei einem Behälter, der schon Inhalt hat, ignoriert.

**Halten.** Halte den Gegenstand in der Haupthand und klicke mit der rechten Maustaste auf den Behälter. Ein Gegenstand in der Nebenhand wirkt nur beim Schleichen mit leerer Haupthand.

**Ein getragenes Behälter-Item aufwerten.** `fromItem` und `toItem` bilden einen Pfad für ein getragenes Behälter-Item statt für einen platzierten Block, geschrieben als Item-Name mit optionaler Meta, zum Beispiel `mypack:backpack:1`. Halte das Upgrade-Item in der Haupthand und das Behälter-Item in der Nebenhand oder trage es in einem Baubles-Slot, und mache einen Rechtsklick. Ziele weg von jedem Behälterblock, der den Klick für sich beansprucht. Während das Upgrade abkühlt, öffnet sich stattdessen der Behälter in der Nebenhand. Das Item wechselt an Ort und Stelle und behält Inhalt, Name und Verzauberungen. Es verweigert, wenn das Ziel weniger Slots hat oder der Behälter offen ist. Ein Pfad setzt entweder `fromBlock` und `toBlock` oder `fromItem` und `toItem`.

Ein Handwerksraster kann dasselbe Upgrade ohne Code machen: Ein geformtes Rezept aus dem alten Behälter und dem Set ergibt den neuen, und ein `transfer` an diesem Rezept behält die Daten des alten Stacks, einschließlich seines Inhalts, am Ergebnis:

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**Wann er ablehnt.** Der Gegenstand bleibt erhalten, und die Aktionsleiste nennt den Grund: der falsche Behälter, ein kleineres Ziel, jemand anderes hat ihn geöffnet, die Beute ist noch nicht ausgewürfelt oder ein Ort, den der Spieler nicht ändern darf. Vanilla-Truhen und der Speicher anderer Mods öffnen sich wie gewohnt.

**Anderer Speicher.** Ein `slots`-Pfad nimmt die Gegenstände über das Inventar heraus und legt sie in den neuen Block, der alte Block kann also eine Vanilla-Truhe, ein Fass oder der Speicher einer anderen Mod sein, und der neue ebenso. Ein `nbt`-Pfad übernimmt die gespeicherten Daten unverändert. Das ist nur zwischen zwei Blöcken sicher, die gleich speichern; deshalb probiert die Aufwertung den neuen Block zuerst aus und lehnt ab, wenn er nicht behalten würde, was man ihm gibt. Schlüssel, die auf einem Pfad nichts bewirken, nennt das Log: `linked`, `fewerSlots`, `strict` und `state` bei einem `container`-Pfad, `linked` und `fewerSlots` bei einem `nbt`-Pfad.

**Was der Spieler sieht.** Eine Ablehnung erscheint in der Aktionsleiste, und der Gegenstand bleibt erhalten: „Jemand hat diesen Behälter geöffnet“, „Zwei Blöcke teilen sich diesen Speicher“ bei einer Doppeltruhe ohne `linked: half` und „Etwas darin lässt sich nicht verschieben“. Letzteres gilt, wenn ein strenger Pfad auf eine Flüssigkeit trifft, wenn sich der Inhalt eines Blocks nicht ganz herausnehmen oder wieder einsetzen lässt und wenn das Ziel nicht aufnehmen kann, was darin war. Ein Behälter, dessen Beute noch nicht ausgewürfelt ist, wird auf jedem Pfad abgelehnt, solange `unopenedLoot` nicht `carry` ist. Eine wartende Tabelle mitzunehmen setzt ein Ziel voraus, das ebenfalls eine Beutetabelle führt, und bei einem `slots`-Pfad einen Block, der noch keine Gegenstände enthält.

**Was das Log sagt.** Beim Laden der Gegenstände nennt das Log einen Pfad, der nie funktionieren kann: ein `fromBlock` oder `toBlock`, der kein Behälter ist (bei einem `container`-Pfad), einen Block, der sich in sich selbst verwandelt, ein `toBlock` mit weniger Plätzen (zwischen den Behältern dieses Loaders), einen Block, der nichts enthält, einen Block, der aus zwei Blöcken besteht und deshalb nie funktioniert, und einen unbekannten Block, wodurch der Eintrag übersprungen wird. Ein Pfad ohne `fromBlock` oder ohne `toBlock` wird übersprungen.

## Glocken

*blöcke*

`<namespace>/blocks/*.json`

```json
{
  "type": "bell",
  "material": "iron",
  "soundType": "metal",
  "renderLayer": "cutout",
  "creativeTab": "decorations",
  "bell": {
    "swing": true,
    "sound": "minecraft:block.note.bell",
    "resonateSound": "minecraft:block.note.chime"
  },
  "variants": { "village_bell": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

Dazu ihr Blockstate, `assets/mypack/blockstates/village_bell.json`:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:bell_floor" },
  "variants": {
    "inventory": [{ "model": "mypack:bell_item" }],
    "body": [{ "model": "mypack:bell_body" }],
    "facing": { "north": { "y": 0 }, "east": { "y": 90 }, "south": { "y": 180 }, "west": { "y": 270 } },
    "attachment": {
      "floor": { "model": "mypack:bell_floor" },
      "ceiling": { "model": "mypack:bell_ceiling" },
      "single_wall": { "model": "mypack:bell_wall" },
      "double_wall": { "model": "mypack:bell_between_walls" }
    }
  }
}
```

| Einstellung     | Typ       | Standard                     | Was sie macht                                                                                                                                                                               |
| --------------- | --------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | boolean   | `true`                       | `true` zeichnet den schwingenden Teil aus einer eigenen Modelldatei und lässt ihn beim Läuten schwingen. `false` zeichnet die ganze Glocke aus den Modellen des Blockstates, ohne Animation |
| `sound`         | Soundname | `minecraft:block.note.bell`  | Wird beim Läuten gespielt. Leer läutet lautlos                                                                                                                                              |
| `resonateSound` | Soundname | `minecraft:block.note.chime` | Wird gespielt, wenn die Glocke nachklingt, weil Angreifer in der Nähe sind. Leer klingt lautlos nach                                                                                        |

**Sie hängt so, wie es die Glocke des Spiels ab 1.14 tut.** Auf einen Block gesetzt steht sie am Boden, in deine Blickrichtung gedreht; unter einem Block hängt sie von der Decke; an einer Wand hängt sie an dieser Wand, und zwischen zwei Wänden, wenn auch die Gegenseite fest ist. Sie fällt als Item ab, sobald das verschwindet, was sie hält, und eine Glocke zwischen zwei Wänden wird zur Glocke an einer Wand, wenn eine davon fehlt. Ihre Trefferbox folgt für jede der vier Arten der Vanilla-Glocke, `bounds` wird also nicht gelesen.

**Was sie zum Läuten bringt.** Die Seite des Glockenkörpers unterhalb des Balkens benutzen: bei einer Bodenglocke die beiden Flächen, über die ihr Balken läuft, bei einer Wandglocke die beiden Flächen neben der Wand, bei einer Deckenglocke jede Seite. Oben, unten und alles oberhalb des Körpers bewirkt nichts. Ein Redstone-Signal läutet sie einmal beim Einschalten, und ein Pfeil, ein Schneeball oder jedes andere Geschoss läutet sie, wenn es eine Seite trifft, an der es auch eine Hand könnte. Der Körper schwingt zweieinhalb Sekunden lang von der getroffenen Seite weg; bei Redstone schwingt er entlang ihrer Ausrichtung.

**Was ein Läuten bewirkt.** Dorfbewohner im Umkreis von 32 Blöcken hören sie und gehen fünfzehn Sekunden lang nach drinnen, zur nächsten Tür, die ihr Dorf kennt. Ist ein Angreifer im Umkreis von 32 Blöcken, klingt die Glocke eine Viertelsekunde nach dem Läuten nach, und zwei Sekunden später leuchtet jeder Angreifer im Umkreis von 48 Blöcken drei Sekunden lang, mit farbigen Partikeln neben der Glocke auf der Seite, auf der er steht. Ein Angreifer ist alles, was ein [Raid](08-game-modes.md#raids) geschickt hat, dazu die Illager und Hexen des Spiels. Eine Glocke dieses Typs ist für jeden Raid eine Dorfglocke: Sie läutet bei jeder eintreffenden Welle, ohne im `bell` des Raids genannt zu sein.

**Die Modelle.** Eine Glocke hat keine `blocks`-Eigenschaft, ihr Blockstate schlüsselt also über `facing` und `attachment`. Bei `swing` auf `true` zeichnen diese Modelle nur das Gestell, und der schwingende Teil ist ein weiterer Eintrag namens `body`, im Blockraum dort modelliert, wo er ruht; er kippt um den Punkt einen halben Block nach innen und drei Viertel Block nach oben, wie bei Vanilla. Der Eintrag `inventory` ist das Item, Gestell und Körper zusammen. Bei `swing` auf `false` gibt es keinen Eintrag `body`, und die vier Gestellmodelle zeichnen die Glocke mit.

**Das Schwingen zeichnet der Client.** Ein Läuten erreicht die Spieler als Blockereignis, ein dedizierter Server lässt die Glocke also für alle schwingen, die diesen Mod haben, und ein Spieler ohne ihn hört die Glocke nur. Sounds, Nachklingen und Leuchten laufen alle auf dem Server.

## Wegportale

*blöcke*

`<namespace>/blocks/*.json`

```json
{
  "type": "portway",
  "material": "rock",
  "soundType": "stone",
  "creativeTab": "decorations",
  "portway": {
    "activateSound": "minecraft:block.beacon.activate",
    "travelSound": "minecraft:block.portal.travel",
    "names": ["Nordtor", "Alte Mühle", "Farntal"],
    "allow": [],
    "deny": [-1],
    "crossDimension": true,
    "gate": "",
    "network": "",
    "global": false,
    "tall": false,
    "facing": false,
    "activateParticle": "minecraft:portal",
    "travelParticle": "minecraft:portal",
    "carry": { "mount": false, "leashed": false, "pets": false, "crossDimension": true },
    "cost": {
      "xp": { "amount": 0, "perBlocks": 500, "dimension": 3, "max": 3, "points": false },
      "item": { "id": "minecraft:emerald", "amount": 1, "perBlocks": 0, "dimension": 0, "max": 0 },
      "health": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "hunger": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "cooldown": 30
    },
    "menu": { "order": "nearest", "previous": "minecraft:arrow", "next": "minecraft:arrow", "page": "minecraft:paper", "sort": "minecraft:compass", "locked": "minecraft:barrier" }
  },
  "variants": { "portway": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

| Einstellung        | Typ                      | Standard                          | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------ | ------------------------ | --------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | Soundname                | `minecraft:block.beacon.activate` | Wird am Wegportal gespielt, wenn ein Spieler es in seine Liste einträgt. Leer spielt nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `travelSound`      | Soundname                | `minecraft:block.portal.travel`   | Wird an beiden Enden gespielt, wenn ein Spieler reist. Leer spielt nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `names`            | Liste von Texten         | leer                              | Namen für platzierte Wegportale. Jedes nimmt anhand seiner Position einen Namen aus der Liste, jedes Mal denselben, es sei denn, es wurde anders benannt. Bei einem Eintrag heißen alle gleich                                                                                                                                                                                                                                                                                                                                                           |
| `allow`            | Liste von Dimensions-IDs | leer                              | Die einzigen Dimensionen, in denen dieses Wegportal funktioniert und deren Wegportale es auflistet. Leer erlaubt jede Dimension                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `deny`             | Liste von Dimensions-IDs | leer                              | Dimensionen, in denen dieses Wegportal nicht funktioniert und deren Wegportale es nicht auflistet. Hat Vorrang vor `allow`                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `crossDimension`   | wahr oder falsch         | `true`                            | `true`: Das Menü listet Wegportale in jeder Dimension. `false`: Das Menü listet nur Wegportale in derselben Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `gate`             | Tor-Name                 | leer                              | Ein [Tor](06-the-world-2.md#tore), das der Spieler geöffnet haben muss, um dieses Wegportal zu aktivieren, sein Menü zu öffnen und dorthin zu reisen. Ohne es erscheint das Ziel gesperrt. Gib allen Wegportalen eines Netzes dasselbe Tor, um das ganze Netz zu sperren. Leer verlangt keines                                                                                                                                                                                                                                                           |
| `network`          | Text                     | leer                              | Die Gruppe, zu der dieses Wegportal gehört. Ein Wegportal listet nur Wegportale seines eigenen Netzes auf und reist nur zu ihnen, das Menü lässt alle anderen weg. Leer ist das gemeinsame Standardnetz                                                                                                                                                                                                                                                                                                                                                  |
| `global`           | wahr, falsch oder Text   | `false`                           | Bei `true` sieht jeder Spieler dieses Wegportal im Menü, ohne es aktiviert zu haben. Bei `"toggle"` behält es seinen eigenen `scope`, und der Spieler, der es gesetzt hat, oder ein Operator kann es über das Menü auf global und zurück schalten, siehe Umfang umschalten. Sonst sieht ein Spieler nur die, die er aktiviert hat                                                                                                                                                                                                                        |
| `scope`            | Text                     | `player`                          | Wer die Ziele teilt: `player` führt pro Spieler eine Liste, `team` teilt, was ein Mitglied aktiviert, mit dem ganzen Team (ein Team ist eine Seite aus dem Ordner `<namespace>/teams` des Pakets; Spieler kommen dazu, indem sie in ihrem `players` stehen, mit `/rdpl team join <Name>`, solange die Seite `joinable` nicht auf false setzt, mit `/rdpl team join` allein zur kleinsten Seite mit `balance` oder durch die Ziehung von `picks`, siehe [Teams](08-game-modes.md#wer-beitritt)), `global` wie oben. Ohne Team gilt eine persönliche Liste |
| `tall`             | wahr oder falsch         | `false`                           | `true`: Zwei Blöcke hoch, wie eine Tür. `false`: Ein Block hoch. Siehe [Hoch und ausgerichtet](#hoch-und-ausgerichtet)                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `facing`           | wahr oder falsch         | `false`                           | `true`: Dreht sich zum Spieler, der es platziert, und Reisende kommen auf dieser Seite an. `false`: Es dreht sich nicht, und Reisende kommen unabhängig von seiner Seite an. Siehe [Hoch und ausgerichtet](#hoch-und-ausgerichtet)                                                                                                                                                                                                                                                                                                                       |
| `activateParticle` | Partikelname             | leer                              | Partikel, die am Wegportal erscheinen, wenn ein Spieler es in seine Liste einträgt, etwa `minecraft:portal`. Leer zeigt keine                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `travelParticle`   | Partikelname             | leer                              | Partikel dort, wo der Spieler abreist, und dort, wo er ankommt. Leer zeigt keine                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `carry`            | Objekt                   | keines                            | Was den Spieler begleitet. Siehe [Mitnehmen](#mitnehmen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `cost`             | Objekt                   | frei                              | Was eine Reise kostet, siehe die Tabellen darunter                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `menu`             | Objekt                   | siehe [Menü](#menü)               | Die Startreihenfolge des Reisemenüs und die Symbole seiner Knöpfe, siehe die Menütabelle unten                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

### Kosten

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "item": { "id": "minecraft:emerald", "amount": 1, "from": "ender" },
    "cooldown": 30
  }
}
```

Das Objekt `cost` enthält je Preisart einen Eintrag, jeder davon optional. Fehlen alle, ist die Reise kostenlos.

| Teil       | Nimmt                                                        | Wenn dem Spieler etwas fehlt                   |
| ---------- | ------------------------------------------------------------ | ---------------------------------------------- |
| `xp`       | Erfahrungslevel, mit `points` Erfahrungspunkte               | Die Reise wird verweigert                      |
| `item`     | Gegenstände, benannt durch `id`, aus dem Hauptinventar       | Die Reise wird verweigert                      |
| `health`   | Halbe Herzen, der Spieler fällt nie unter eins               | Nimmt, was da ist, verweigert nie              |
| `hunger`   | Hungerpunkte                                                 | Nimmt, was da ist, verweigert nie              |
| `cooldown` | Eine einfache Zahl Sekunden zwischen zwei Reisen, je Spieler | Die Reise wird verweigert, bis die Zeit um ist |

| Schlüssel   | Typ              | Standard    | Was er macht                                                                                                                                                      |
| ----------- | ---------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | ganze Zahl       | `0`         | Fester Preis jeder Reise                                                                                                                                          |
| `perBlocks` | ganze Zahl       | `0`         | Addiert eins für jede angefangenen `perBlocks` Blöcke Entfernung. `0` addiert nichts. Bei einer Reise zwischen Dimensionen zählt die Entfernung als `0`           |
| `dimension` | ganze Zahl       | `0`         | Wird addiert, wenn die Reise Dimensionen wechselt                                                                                                                 |
| `max`       | ganze Zahl       | `0`         | Höchster Preis dieses Teils. `0` bedeutet keine Grenze                                                                                                            |
| `points`    | wahr oder falsch | `false`     | Nur bei `xp`. `true`: Der Preis gilt in Erfahrungspunkten. `false`: Der Preis gilt in Leveln                                                                      |
| `id`        | Gegenstandsname  | leer        | Nur bei `item`. Registrierungsname des Gegenstands, mit dem bezahlt wird                                                                                          |
| `from`      | Text             | `inventory` | Nur `item`. `inventory` nimmt aus dem Haupt-Inventar. `ender` nimmt zusätzlich aus der Enderkiste des Spielers und aus den Ender-Speicherblöcken, die ihm gehören |

**Wartezeit.** Das Warten beginnt, wenn der Spieler ankommt. Gespeichert wird auf dem Spieler die Spielzeit, ab der die nächste Reise erlaubt ist, deshalb übersteht es einen Neustart, und der Tooltip jedes Ziels zeigt die verbleibenden Sekunden. `/rdplserver portway cooldown` setzt oder löscht sie.

### Wegportal benutzen

**Benutzen.** Ein Rechtsklick auf ein Wegportal trägt das Ziel (Dimension und Position) in die eigene Liste des Spielers ein, die auf dem Spieler gespeichert wird. Ein bereits bekanntes Ziel wird gemeldet. Danach öffnet sich das Reisemenü. Hat der Spieler das `gate` des Wegportals nicht geöffnet, oder steht er in einer Dimension, die das Wegportal sperrt, wird er darauf hingewiesen und das Menü bleibt zu.

**Umfang umschalten.** Bei einem Wegportal mit `"global": "toggle"` schaltet der Umfang-Knopf unten im Menü dieses eine Wegportal zwischen seinem eigenen `scope` (`player` oder `team`) und global um. Den Knopf sehen nur der Spieler, der das Wegportal gesetzt hat, und Operatoren; ein Wegportal, das kein Spieler gesetzt hat, etwa eines aus der Welterzeugung, aus einer Strukturvorlage oder von `/setblock`, gehört allein den Operatoren. Der Server prüft jeden Klick. Das Umschalten ist kostenlos und hat keine Abklingzeit. Die Listen behalten, was sie gelernt haben, werden weder kopiert noch geleert, und das Zurückschalten entfernt das Wegportal aus der globalen Liste. Die Grenzen `allow`, `deny` und `crossDimension`, das `network`, das Tor und die Kosten gelten für das Ziel wie bisher. Die Wahl wird mit der Block-Entity des Wegportals gespeichert und nicht vom abgebauten Gegenstand mitgenommen. `"toggle"` wird bei einem Wegportal-Gegenstand und bei einem Wegportal, dessen `scope` schon `global` ist, mit einer Warnung ignoriert.

### Namen der Ziele

**Namen.** Ein Wegportal zeigt das Erste von diesen, das es hat: einen eigenen Namen, einen Namen aus `names` oder seine Dimension und Position. Einen eigenen Namen hat es, wenn der Gegenstand vor dem Platzieren im Amboss benannt wurde oder wenn eine Strukturvorlage oder `/setblock` seiner Block-Entity den Text `Name` mitgibt. Ein Name aus `names` wird nie gespeichert, daher benennt eine geänderte Liste bereits platzierte Wegportale um. Einen Dialog zum Umbenennen gibt es nicht.

**Platzhalter und Zwillinge.** Ein Name aus `names` darf `{biome}` enthalten, das zum Namen des Bioms wird, in dem das Wegportal steht, etwa `Dark Forest`. Teilen sich zwei Ziele im Menü eines Spielers einen Namen, zeigt jedes dahinter seine Position, etwa `Nordtor (12, 64, -30)`, und bei verschiedenen Dimensionen auch die Dimension.

### Menü

**Das Menü.** Es listet die Ziele des Spielers, die eigenen, globalen und Team-Ziele als eine Liste, in der Reihenfolge, die der Spieler mit dem Sortierknopf gewählt hat: nach Nähe (zuerst die aktuelle Dimension, das nächste zuerst, dann die anderen Dimensionen nach ID), nach Name von A bis Z (unbenannte Ziele zuletzt, nach Position) oder nach neuestem Fund (vor dieser Version gefundene Ziele zuletzt). Ziele, die `allow`, `deny` oder `crossDimension` ausschließen, fehlen, ebenso Ziele eines anderen `network`. Ein Ziel, dessen `gate` oder dessen Dimension ein [Tor](06-the-world-2.md#tore) verschließt, das der Spieler nicht geöffnet hat, erscheint als Barriere mit dem Vermerk gesperrt, und die Auswahl liefert die Absage. Der Tooltip jedes Ziels nennt, was die Reise diesen Spieler kosten würde, und die verbleibenden Sekunden der Wartezeit.

**Seiten und Vergessen.** Jede Seite zeigt 45 Ziele. Die untere Reihe enthält den Pfeil zur vorigen Seite, den Sortierknopf, die Seitenzahl, den Pfeil zur nächsten Seite und bei einem Wegportal mit `"global": "toggle"` den Umfang-Knopf, in den Spalten, die `slots` ihnen gibt. Ein Klick auf den Sortierknopf schaltet zur nächsten Reihenfolge weiter; sein Tooltip zeigt die aktuelle Reihenfolge und die, die ein Klick wählt. Die Wahl des Spielers wird am Spieler gespeichert und bleibt bei erneutem Einloggen, Tod und Dimensionswechsel erhalten; solange er keine trifft, bestimmt das `order` des Menüs. Ein Umschalt-Klick auf ein eigenes Ziel des Spielers lässt ihn es vergessen. Globale Ziele und das Wegportal, an dem der Spieler steht, ignorieren ihn. Die Zahl der Ziele ist nicht begrenzt; das Menü fügt bei Bedarf Seiten hinzu.

**Suche.** Das Feld oben rechts im Menü filtert die Liste, während der Spieler tippt, nach dem Namen des Ziels oder, bei einem unbenannten Ziel, nach Dimension und Position, ohne Groß- und Kleinschreibung. Ein leeres Feld zeigt jedes Ziel. Eine neue Suche springt zur ersten Seite und behält die gewählte Reihenfolge bei. Ein Rechtsklick auf das Feld leert es. Die Suche wird nicht gespeichert.

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| Einstellung | Typ             | Standard              | Was sie macht                                                                                                                                                       |
| ----------- | --------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| order       | Text            | `nearest`             | Die Reihenfolge, die ein Spieler sieht, bis er eine wählt: `nearest`, `name` oder `newest`                                                                          |
| previous    | Gegenstandsname | `minecraft:arrow`     | Symbol des Knopfs für die vorige Seite                                                                                                                              |
| next        | Gegenstandsname | `minecraft:arrow`     | Symbol des Knopfs für die nächste Seite                                                                                                                             |
| page        | Gegenstandsname | `minecraft:paper`     | Symbol der Seitenzahl                                                                                                                                               |
| sort        | Gegenstandsname | `minecraft:compass`   | Symbol des Sortierknopfs                                                                                                                                            |
| locked      | Gegenstandsname | `minecraft:barrier`   | Symbol für ein Ziel, das der Spieler nicht geöffnet hat                                                                                                             |
| scope       | Gegenstandsname | `minecraft:ender_eye` | Symbol des Umfang-Knopfs, nur bei einem Wegportal mit `"global": "toggle"` angezeigt                                                                                |
| slots       | Objekt          | siehe unten           | Die Spalte der untersten Reihe, 0 bis 8, jedes Knopfes, nach den Schlüsseln `previous`, `sort`, `page`, `next` und `scope`. Die Standardwerte sind 0, 2, 4, 8 und 6 |

Jeder Gegenstand funktioniert, auch der eigene des Pakets. Eine ID, die kein Gegenstand ist, wird einmal protokolliert und der Standard angezeigt. Das Menü übernimmt diese Werte von dem Wegportal oder Reisegegenstand, der es geöffnet hat.

**Slots.** Jeder Knopf behält seine Spalte auf jeder Seite, und ein Knopf, der im Moment nicht benutzbar ist, etwa der Pfeil zur vorigen Seite auf der ersten Seite, lässt seine Spalte leer. Eine Spalte, die keine ganze Zahl von 0 bis 8 ist, wird protokolliert und der Standard des Knopfs wird benutzt. Die Knöpfe belegen die Spalten in der Reihenfolge previous, sort, page, next, scope. Ist die Spalte eines Knopfs schon belegt, wechselt er in seine eigene Standardspalte, wenn diese frei ist, sonst in die erste freie Spalte von links, und der Wechsel wird protokolliert. Der Umfang-Knopf zählt nur bei einem Wegportal mit `"global": "toggle"`.

**Die Reise.** Wählt der Spieler ein Ziel, wird er auf einen freien, zwei Blöcke hohen Platz neben das Ziel-Wegportal versetzt: zuerst die Seite, zu der es zeigt, wenn es `facing` hat, dann die anderen Seiten, dann obenauf (zwei Blöcke darüber bei einem `tall`-Wegportal), zuletzt die nächste freie Stelle. Ein Reiter wird abgesessen, und der Spieler kommt ohne Fallstrecke und ohne Schwung an. Reiseton und `travelParticle` erklingen und erscheinen an beiden Enden. Der Preis wird vor der Reise geprüft und erst abgezogen, wenn der Spieler angekommen ist. Spieler im Kreativ- oder Zuschauermodus zahlen nichts und müssen auf nichts warten. Ist der Zielblock verschwunden oder kein Wegportal mehr oder seine Dimension nicht mehr vorhanden, wird das Ziel aus der Liste entfernt und der Spieler darüber informiert.

**In Strukturen.** Ein Wegportal hat eine Block-Entity, die seinen Namen speichert, bei einem `"toggle"`-Wegportal zusätzlich den umgeschalteten Umfang (`Global`) und den Setzer (`Placer`). Ein Wegportal in einer Struktur-`.nbt`-Vorlage (Strukturkarten, Dorfteile, platzierte Strukturen) funktioniert deshalb genauso wie eines, das ein Spieler setzt. Ein aus einer Vorlage platziertes Wegportal behält seinen gespeicherten Umfang, aber nicht seinen Setzer, daher können es nur Operatoren umschalten. Ein globales Wegportal tritt der gemeinsamen Liste bei, wenn es geladen oder aktiviert wird, und verlässt sie, wenn es abgebaut wird.

### Mitnehmen

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| Schlüssel        | Typ              | Standard | Was er macht                                                                                                                                        |
| ---------------- | ---------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mount`          | wahr oder falsch | `false`  | `true`: Das Reittier, das der Spieler lenkt, reist mit, und der Spieler wird wieder daraufgesetzt. `false`: Das Reittier bleibt zurück              |
| `leashed`        | wahr oder falsch | `false`  | `true`: Mobs im Umkreis von 10 Blöcken, die am Spieler angeleint sind, reisen mit und werden neu angeleint. `false`: Angeleinte Mobs bleiben zurück |
| `pets`           | wahr oder falsch | `false`  | `true`: Die gezähmten Haustiere des Spielers, die weder sitzen noch angeleint sind, reisen mit. `false`: Haustiere bleiben zurück                   |
| `crossDimension` | wahr oder falsch | `true`   | `true`: Was mitgenommen wird, reist auch über Dimensionen hinweg. `false`: Zwischen Dimensionen wird nichts mitgenommen                             |

Jede Reise lässt den Spieler absteigen, und alles andere, was auf ihm reitet, bleibt zurück.

### Hoch und ausgerichtet

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "meta": 0 } }
}
```

`tall` macht das Wegportal zwei Blöcke hoch, wie eine Tür. Zum Platzieren braucht es Platz darüber, beide Hälften werden gesetzt, und wer eine davon abbaut, entfernt beide und lässt ein einziges Wegportal fallen. Das Ziel ist die untere Hälfte, und die obere zu benutzen ist dasselbe wie die untere. `facing` dreht es zum Spieler, der es platziert, dreht und spiegelt es mit einer Strukturvorlage mit und lässt Reisende auf der Seite ankommen, zu der es zeigt, mit Blick in dessen Richtung.

Der Block hält Ausrichtung und Hälfte in seinen Metadaten, deshalb belegt er mit einer der beiden Einstellungen nur eine Variante, und weitere in `variants` werden ignoriert. Sein Blockstate ist wie gewohnt über `blocks` verschlüsselt, dazu über `facing` (`north`, `east`, `south`, `west`), wo es sich ausrichtet, und über `half` (`lower`, `upper`), wo es hoch ist. Eine Strukturvorlage enthält beide Hälften eines hohen Wegportals, genau wie bei einer Tür. Liefert ein Pack einen eigenen Blockstate für ein hohes Wegportal, braucht dieser für den Gegenstand auch eine Variante `inventory`, denn der Gegenstand nutzt sie, und RDPL leitet aus dem Blockstate eines Packs kein Gegenstandsmodell ab.

### Reisegegenstände

*items*

`<namespace>/items/*.json`

```json
{
  "type": "portway",
  "creativeTab": "tools",
  "portway": {
    "network": "",
    "allow": [],
    "deny": [],
    "crossDimension": true,
    "cost": { "cooldown": 60 },
    "carry": { "pets": true },
    "travelSound": "minecraft:block.portal.travel",
    "travelParticle": "minecraft:portal",
    "consume": true,
    "bind": true
  }
}
```

| Schlüssel | Typ              | Standard | Was er macht                                                                                                                               |
| --------- | ---------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `consume` | wahr oder falsch | `false`  | `true`: Nach der Ankunft des Spielers wird ein Gegenstand verbraucht. Der Kreativmodus behält ihn. `false`: Der Gegenstand bleibt erhalten |
| `bind`    | wahr oder falsch | `false`  | `true`: Der Gegenstand wird an ein Wegportal gebunden, statt das Menü zu öffnen. `false`: Der Gegenstand öffnet das Menü                   |

Das Objekt `portway` nimmt außerdem die Schlüssel eines Wegportal-Blocks, die für eine Reise gelten: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound` und `travelParticle`. Ohne `bind` öffnet der Gegenstand beim Benutzen das Menü mit allen Zielen seines Netzes. Es gibt kein Wegportal, an dem man steht, deshalb zeigt nichts hier an, und Entfernungen zählen vom Spieler aus. Das Menü schließt sich, wenn der Gegenstand diese Hand verlässt. Mit `bind` bindet der Gegenstand sich beim Benutzen im Schleichen an ein Wegportal seines Netzes, das der Spieler kennt oder das global ist und dessen `gate` er geöffnet hat, und der Tooltip zeigt seinen Namen. In der Luft benutzt, reist er dann mit allen Prüfungen des Menüs zum gebundenen Wegportal. Ein ungebundener Gegenstand sagt das. Ist das gebundene Wegportal verschwunden, wird die Bindung gelöscht und das Ziel vergessen.

## Modelle, Blockstates und Texturen

*blöcke und items*

Mit seiner Definition ist ein Block oder ein Item registriert. Wie er *aussieht*, ist weiterhin ein ganz gewöhnlicher Satz Asset-Dateien, in denselben Ordnern und demselben Format, das Minecraft ohnehin benutzt, nur unter deinem eigenen Namespace.

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### Die Varianten benennen

*modelle, blockstates und texturen*

Jeder Block mit mehr als einer Variante bekommt eine Eigenschaft namens `blocks`, und ihre Werte sind die Variantennamen aus der Definition. Eine Blockdatei, die `ruby_ore` und `deep_ruby_ore` registriert, braucht also einen Blockstate mit genau diesen beiden Varianten:

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

Auch ein Block mit nur einer Variante behält die `blocks`-Eigenschaft, sein Schlüssel bleibt also `blocks=<name>`, aber nur bei den Typen, die diese Eigenschaft überhaupt haben. Zwölf Typen verbrauchen ihre gesamten Metadaten für ihre Form, halten eine Variante und tragen keine `blocks`-Eigenschaft, sie schlüsseln also allein über ihre eigenen Eigenschaften. [Blockstates nach Typ](#blockstates-nach-typ) sagt, welche welche sind.

Hat der Block eigene Eigenschaften, werden sie mit Kommas verbunden, in der Reihenfolge, in der der Zustand sie auflistet: `blocks=ruby_log,axis=y`, `blocks=ruby_slab,half=bottom`, `blocks=ruby_wall,up=true,north=true`. Eine Treppe hat keine `blocks`-Eigenschaft, sie wird also allein über `facing=east,half=bottom,shape=straight` angesprochen. Zwei Eigenschaften bleiben mit Absicht weg: die eigene Varianteneigenschaft einer Mauer sowie `check_decay` und `decayable` eines Blätterblocks – Blätter brauchen also nur `blocks=ruby_leaves`. Ein Banner hat gar keine Varianteneigenschaft und wird stehend über `rotation=0` bis `15` und an der Wand über `facing=north` angesprochen, siehe [Banner](#banner).

### Blockstates nach Typ

*modelle, blockstates und texturen*

Zwei Dinge entscheiden, was in einer Blockstate-Datei stehen muss: ob der Typ die `blocks`-Eigenschaft trägt und welche Eigenschaften er selbst hat.

| Typ                       | Registriert                                        | Blockstate-Eigenschaften                                                                                                                | Varianten |
| ------------------------- | -------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------- | --------- |
| `basic`, `ore`, `falling` | einen Block                                        | `blocks`                                                                                                                                | 16        |
| `container`               | einen Block                                        | `blocks`                                                                                                                                | 16        |
| `flower`                  | einen Block                                        | `blocks`                                                                                                                                | 16        |
| `portal`                  | einen Block                                        | `blocks`                                                                                                                                | 16        |
| `portway`                 | einen Block                                        | `blocks`, dazu `facing`, wenn der Block `facing` setzt, und `half` (`lower`, `upper`), wenn er `tall` setzt                             | 1         |
| `fence`, `pane`           | einen Block                                        | `blocks`, `north`, `east`, `south`, `west`                                                                                              | 16        |
| `wall`                    | einen Block                                        | `blocks`, `up`, `north`, `east`, `south`, `west`                                                                                        | 16        |
| `slab`                    | zwei, `<name>` und `<name>_double`                 | die halbe Stufe `blocks` und `half`, die doppelte nur `blocks`                                                                          | 8         |
| `log`, `pillar`           | einen Block                                        | `blocks`, `axis`, also `x`, `y`, `z` oder `none`                                                                                        | 4         |
| `carpet`                  | einen Block                                        | `blocks`; das Modell ist das Vanilla-`block/carpet`, die Textur heißt `wool`                                                            | 16        |
| `leaves`                  | einen Block                                        | `blocks`                                                                                                                                | 4         |
| `stairs`                  | einen Block                                        | `facing`, `half`, `shape`                                                                                                               | 1         |
| `door`                    | einen Block                                        | `facing`, `half`, `hinge`, `open`                                                                                                       | 1         |
| `trapdoor`                | einen Block                                        | `facing`, `half`, `open`                                                                                                                | 1         |
| `fence_gate`              | einen Block                                        | `facing`, `in_wall`, `open`                                                                                                             | 1         |
| `banner`                  | zwei, `<name>` und `<name>_wall`                   | stehend `rotation`, `0` bis `15`, an der Wand `facing`                                                                                  | 1         |
| `ladder`, `torch`         | einen Block                                        | `facing`, eine Fackel ergänzt `up` zu den vier Wänden                                                                                   | 1         |
| `bell`                    | einen Block                                        | `facing` und `attachment`, also `floor`, `ceiling`, `single_wall` oder `double_wall`, dazu ein Eintrag `body` für den schwingenden Teil | 1         |
| `crop`                    | einen Block                                        | `age`, immer `0` bis `7`, egal was `maxAge` sagt                                                                                        | 1         |
| `crop` mit `tall`         | `<name>` und `<name>_part1` bis `_part<parts - 1>` | `age`, immer `0` bis `7`, auf jedem Block                                                                                               | 1         |
| `flower` mit `tall`       | `<name>` und `<name>_part1` bis `_part<parts - 1>` | `blocks` auf jedem Block                                                                                                                | 16        |
| `cane`                    | einen Block                                        | `age`, `0` bis `15`                                                                                                                     | 1         |
| `sapling`                 | einen Block                                        | `stage`, `0` bis eins weniger als `stages`                                                                                              | 1         |
| `vine`                    | einen Block                                        | `up`, `north`, `east`, `south`, `west`, und nur als Multipart                                                                           | 1         |

Vier Eigenschaften werden dir abgenommen, schreib die Schlüssel also ohne sie: `powered` bei Türen und Toren, `variant` bei Mauern sowie `check_decay` und `decayable` bei Blättern.

Eine Feldfrucht behält Vanillas acht `age`-Werte, egal welchen `maxAge` sie hat, denn `maxAge` entscheidet nur, wie weit sie wächst; ihr Blockstate schreibt also immer `age=0` bis `age=7`. Die Teilblöcke einer hohen Feldfrucht folgen derselben Regel: Jedes `<name>_part1`, `<name>_part2` und so weiter hat einen eigenen Blockstate mit `age=0` bis `age=7` und Modelle namens `<name>_part<n>_stage<age>`. Siehe [Hohe Pflanzen](#hohe-pflanzen).

Zwei Typen registrieren einen zweiten Block. Das `<name>_double` einer Stufe braucht einen eigenen Blockstate, geschlüsselt über `blocks` ohne `half`, und bekommt nie ein eigenes Item. Das `<name>_wall` eines Banners steht unter [Banner](#banner).

**Vine ist der eine Typ, der das Forge-Format nicht nutzen kann**, weil `forge_marker` kein Multipart unterstützt; sein Blockstate ist also eine gewöhnliche Vanilla-`multipart`-Liste mit der Textur im Modell.

**Das Forge-Format ist kürzer, und das Beispielpack nutzt genau dieses.** Ein Vanilla-Blockstate schreibt jede Kombination als eigenen Schlüssel aus, bei einer Treppe sind das vierzig. Mit `"forge_marker": 1` listet die Datei jede Eigenschaft einmal auf und das Spiel kombiniert sie, dieselben vierzig Zustände sind also elf Einträge:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "stairs",
    "textures": {
      "bottom": "mypack:blocks/ruby_brick",
      "top": "mypack:blocks/ruby_brick",
      "side": "mypack:blocks/ruby_brick"
    },
    "uvlock": true
  },
  "variants": {
    "inventory": [{}],
    "facing": { "east": { "y": 0 }, "south": { "y": 90 }, "west": { "y": 180 }, "north": { "y": 270 } },
    "half": { "bottom": {}, "top": { "x": 180 } },
    "shape": {
      "straight": {},
      "inner_left": { "model": "inner_stairs" },
      "inner_right": { "model": "inner_stairs" },
      "outer_left": { "model": "outer_stairs" },
      "outer_right": { "model": "outer_stairs" }
    }
  }
}
```

`defaults` wird in jeden Eintrag hineingemischt, ein bloßer Modellname wie `stairs` bedeutet `minecraft:block/stairs`, und `inventory` ist das Modell für das Item in der Hand. Die drei Treppenvorlagen `stairs`, `inner_stairs` und `outer_stairs` nehmen die Texturen `bottom`, `top` und `side`.

**Die verbindenden Typen ergänzen pro Seite ein Submodell.** Ein Zaun, eine Scheibe oder eine Mauer hat einen boolean-Wert je Richtung, und ein `true` klebt ein weiteres Modell an den Pfosten, statt ihn zu ersetzen:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "fence_post",
    "textures": { "texture": "mypack:blocks/ruby_planks" },
    "uvlock": true
  },
  "variants": {
    "blocks": {
      "oak": { "textures": { "texture": "mypack:blocks/ruby_planks" } },
      "birch": { "textures": { "texture": "mypack:blocks/pale_planks" } }
    },
    "north": { "true": { "submodel": { "north": { "model": "fence_side", "uvlock": true } } }, "false": {} },
    "east": { "true": { "submodel": { "east": { "model": "fence_side", "y": 90, "uvlock": true } } }, "false": {} },
    "south": { "true": { "submodel": { "south": { "model": "fence_side", "y": 180, "uvlock": true } } }, "false": {} },
    "west": { "true": { "submodel": { "west": { "model": "fence_side", "y": 270, "uvlock": true } } }, "false": {} }
  }
}
```

Die Vorlagen sind `fence_post` und `fence_side` mit einer `texture`; `wall_post` und `wall_side` mit einer `wall`, dazu `block` für den Fall ohne Pfosten; und `pane_post`, `pane_side`, `pane_side_alt`, `pane_noside` und `pane_noside_alt` mit einer `pane` und einer `edge`. Alle wollen `"uvlock": true`.

Der Rest kommt mit einer einzigen Vorlage aus. `cube_all` nimmt ein `all` und ist das, was ein `basic`-, `ore`-, `falling`- oder `leaves`-Block will. `cube_column` nimmt ein `end` und ein `side`, das ist ein `log`, gedreht über `axis`. `cross` nimmt ein `cross` und ist das, was ein `flower`, `cane` oder `sapling` will; ein `crop` nutzt eigene Modelle je Stufe. Eine Stufe braucht zwei eigene Modelle, eine untere und eine obere Hälfte, da sie als Form statt als Würfel gezeichnet wird.

**Das Beispielpack ist die ausgearbeitete Referenz.** [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) bringt für jeden Typ in der Tabelle oben eine Definition, einen Blockstate und Modelle mit, im Vanilla- wie im Forge-Format, eine nicht offensichtliche Form ist also schneller kopiert als hergeleitet.

### Item-Modelle

*modelle, blockstates und texturen*

Standardmäßig nutzt das Item das, was der Blockstate für diese Variante hergibt, mehr ist also nicht nötig. Mit `"itemModel": "item"` am Block sucht es stattdessen seine eigene Datei, unter `models/item/<block>/<variant>.json`.

Items laufen immer über diesen zweiten Weg, weil jedes Pack-Item Untertypen hat:

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

Der Pfad ist der Registry-Name des Items, dann der Variantenname.

Flüssigkeiten brauchen überhaupt kein Modell, es wird aus den Texturen `still` und `flow` erzeugt.

### Türen, Falltüren und Zauntore

*modelle, blockstates und texturen*

Alle drei geben ihre gesamten Metadaten für die Form aus, die sie annehmen, jede ist also eine einzige Variante, und bei jeder gibt es ein paar Dinge, die man vor dem Schreiben der Dateien wissen sollte.

**Sie tragen keine `blocks`-Eigenschaft**, ihre Blockstates werden also allein über die Form angesprochen: `facing=east,half=lower,hinge=left,open=false` bei einer Tür, `facing=north,half=bottom,open=false` bei einer Falltür, `facing=south,in_wall=false,open=false` bei einem Tor. Das sind 32 Schlüssel, 16 und 16.

**`powered` bleibt bei Türen und Toren weg.** Beide haben es tatsächlich, und beide würden ihre Blockstates sonst für eine Achse verdoppeln, die nichts Sichtbares ändert. Es wird dir abgenommen, genau wie das Spiel es seinen eigenen Türen und Toren abnimmt, schreib die Schlüssel also ohne. Falltüren hatten es nie.

**Zeig mit den Modellen auf die Eltern, die Texturen annehmen**, nicht auf die fertigen von Vanilla:

| Typ          | Eltern                                                                                               |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`, `block/door_bottom_rh`, `block/door_top`, `block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`, `block/trapdoor_top`, `block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`, `block/fence_gate_open`, `block/wall_gate_closed`, `block/wall_gate_open` |

Eine Tür nimmt zwei Texturen, `bottom` und `top`; die anderen beiden nehmen eine, `texture`. Beide oberen Türmodelle greifen für ihre Oberkante nach `bottom`, gib also in allen vier Dateien beide an, auch wenn die oberen nur eine zu brauchen scheinen. Tor-Varianten wollen `"uvlock": true`, wie die spieleigenen auch.

**Ihre Texturen nutzen jedes Pixel, und das ist die Falle, in die man tappt.** Die breiten Flächen einer Tür sind mit `[0, 0, 16, 16]` belegt, dem ganzen Bild, und ihre schmalen Kanten samt Ober- und Unterseite kommen aus demselben Quadrat: Spalten 0 bis 3 für die Seiten, 13 bis 16 für oben und unten. Bei einer Falltür ist es dasselbe, die flachen Seiten das ganze Bild und die vier Ränder aus den Zeilen 13 bis 16.

Lass also keinen leeren Rand. Räumst du am Rand ein paar Spalten frei, weil du die Form für schmaler hältst als die Datei, schneidest du einen Schlitz mitten durch die Fläche und verlierst Ober- und Unterseite ganz. Zeichne stattdessen den Rahmen oder die Holme in diese Randpixel, dann lesen sie sich als Zierleiste auf den Kanten des Blocks.

**Ihre Items unterscheiden sich je nach Typ.** Das einer Tür ist ein flaches Sprite, `item/generated` über ihrem eigenen `textures/items/<name>.png`, denn eine Tür in der Hand wird als Bild gezeichnet und nicht als Form. Die von Falltür und Tor erben stattdessen ein Blockmodell, die untere Hälfte und das geschlossene Tor, so wie das Spiel es bei seinen eigenen macht.

Alle drei nehmen das `material`, das du ihnen gibst. Ein Tor setzt auf einem Block auf, der sich selbst auf Holz festlegt, deshalb setzt dieser Mod das Material beim Registrieren wieder auf deins, und ein steinernes Tor wird mit der Spitzhacke abgebaut, wie es der Stein verlangt, für den es sich ausgibt.

### Banner

*modelle, blockstates und texturen*

Das Banner ist der einzige Typ, bei dem die Form des Blocks und die Form des Modells auseinandergehen, deshalb wird es hier vollständig beschrieben.

**Es registriert zwei Blöcke.** Eine Definition liefert dir das stehende Banner unter deinem eigenen Namen und einen zweiten Block namens `<name>_wall` für das hängende. Beide brauchen einen Blockstate; ein Item bekommt nur das stehende, und dieses Item entscheidet, welchen der beiden es setzt: das stehende, wenn du oben auf einen Block klickst, das hängende, wenn du auf eine Seite klickst. Den Wandblock setzt du nie selbst, und ein eigenes Item braucht er nicht.

**Das stehende braucht einen Forge-Blockstate.** Seine Eigenschaft heißt `rotation` und läuft von `0` bis `15`, denn ein Banner dreht sich in Sechzehnteln statt in Vierteln. Ein Vanilla-Blockstate kann das nicht ausdrücken: Sein `y` geht durch `ModelRotation`, das nur 0, 90, 180 und 270 annimmt und bei allem anderen abbricht. Forges Format nimmt jeden Winkel, die sechzehn Einträge werden also als Transform geschrieben:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:my_banner" },
  "variants": {
    "rotation": {
      "0": { "transform": { "rotation": { "y": 0 } } },
      "1": { "transform": { "rotation": { "y": -22.5 } } }
    }
  }
}
```

…und so weiter bis `15`, jeder Eintrag `-22.5` Grad weiter herum. Das Vorzeichen entspricht den spieleigenen Bannern, die sich um minus die Drehung drehen. Bau das Modell nach Süden zeigend, denn dort landet ein Banner, das ein nach Süden blickender Spieler setzt. Der Wandblock ist ein ganz gewöhnlicher Vanilla-Blockstate mit den üblichen vier `facing`-Einträgen bei 0, 90, 180 und 270, bei ihm gibt es keine Bruchteile.

**Ein Pack, das von der modernen Linie portiert wurde, bekommt diese dafür geschrieben.** Hat ein Banner der modernen Linie keine 1.12.2-Blockstate, erzeugt die Portierung die stehende mit den sechzehn `rotation`-Einträgen von oben, eine `<name>_wall`-Blockstate mit den vier `facing`-Einträgen und ein flaches Item-Modell aus der Textur des Banners, und vermerkt es im Portierungslog. Eine Blockstate, die du selbst mitlieferst, bleibt unverändert.

**Das Modell ist fast zwei Blöcke hoch.** Ein Banner belegt zum Setzen und für die Kollision einen Block, gezeichnet wird es aber weit darüber hinaus, und ein Modell, das oben an seinem eigenen Block endet, sieht gestutzt aus. Vanillas Maße, in Sechzehnteln eines Blocks, lohnen sich genau zu übernehmen:

| Teil       | Von    | Bis     |
| ---------- | ------ | ------- |
| Pfosten    | `0`    | `28`    |
| Querbalken | `28`   | `29.33` |
| Tuch       | `2.67` | `29.33` |
| Tuchbreite | `1.33` | `14.67` |
| Wandtuch   | `-13`  | `13.67` |

Ein stehendes Banner reicht also bis `29.33`, fast zwei Blöcke, und ein Wandbanner hängt dreizehn Sechzehntel *unter* dem Block, der es hält. Modellelemente dürfen von `-16` bis `32` laufen, beides passt also. Die Wandform hat weder Pfosten noch Querbalken, nur Tuch.

**Das Tuch ist doppelt so hoch wie breit, und deine Textur muss das auch sein.** Diese Fläche misst `13.33` auf `26.67`. Legst du eine quadratische Textur darauf, wird das Muster auf die halbe Höhe gequetscht. Blocktexturen selbst dürfen nicht doppelt so hoch wie breit sein, denn alles Nichtquadratische wird als Animation gelesen; der Ausweg ist ein größeres quadratisches Blatt, auf dem das Tuch nur einen Teil einnimmt: eine 32×32-Datei mit dem Tuch als 16×32-Bereich, angesprochen als `"uv": [0, 0, 8, 16]`, mit den Streifen für Pfosten und Querbalken im Platz daneben. UV-Koordinaten laufen immer von 0 bis 16, ganz gleich welche Auflösung die Datei hat, dieselben Zahlen gelten also in jeder Größe.

**Sein Item will ein eigenes Modell.** Ein Item, das ein so hohes Modell erbt, sprengt bei der üblichen Blockskalierung sein Feld, gib `models/item/<name>.json` also einen eigenen `display`-Block mit heruntergesetzter Skalierung und schieb das Ganze zurück in den Rahmen.

**Farben und Muster gibt es daran nicht.** Ein Pack-Banner hat keine Tile Entity, es gibt also nichts, das die Liste der Lagen hält, die Vanilla-Banner in ihrer führen. Das Muster ist die Textur, so wie das Aussehen einer Tür ihre Textur ist, und eine Definition ist ein Banner. Es zu färben und Muster darauf zu stapeln liegt außerhalb dessen, was ein Pack erreichen kann.

**Es nimmt das `material`, das du ihm gibst.** Der Block, auf dem es aufsetzt, legt sich selbst auf Holz fest, deshalb setzt dieser Mod das Material beim Registrieren wieder auf deins, und ein steinernes Banner wird mit der Spitzhacke abgebaut, wie es der Stein verlangt, für den es sich ausgibt.

### Texturen als Pixelkarte

*modelle, blockstates und texturen*

Eine Textur darf eine JSON-Datei statt einer PNG sein. Leg sie dorthin, wo die PNG gelandet wäre, und häng `.json` an den ganzen Namen: `textures/blocks/panel.png.json` beantwortet dann jede Anfrage nach `textures/blocks/panel.png`. Sonst ändert sich nichts – Modelle zeigen weiter auf `mypack:blocks/panel`, Atlas, Mipmaps und eine Animations-`.mcmeta` funktionieren wie gehabt, denn was das Spiel bekommt, ist nach wie vor eine PNG. Komprimierte Schichten sind Pixelkarten, die RDPL im Speicher aus der Basistextur erzeugt; eine PNG im Pack am Texturpfad der Schicht ersetzt die erzeugte.

```json
{
  "extends": "mypack:textures/blocks/panel_template",
  "size": "16x16",
  "palette": { "s": "#EDE9E2", "d": "#C6C1B5", "e": "#9E988C", "p": "#F6F4EF" },
  "tint": { "from": "#626669", "to": "#DBDFE2" },
  "notes": {
    "s": "the flat surface",
    "d": "shadow inside the border",
    "e": "the outer edge",
    "p": "the raised panel"
  },
  "rows": [
    "eeeeeeeeeeeeeeee",
    "edddddddddddddde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edddddddddddddde",
    "eeeeeeeeeeeeeeee"
  ]
}
```

| Schlüssel | Pflicht         | Wert                       | Standard | Was er macht                                                                           |
| --------- | --------------- | -------------------------- | -------- | -------------------------------------------------------------------------------------- |
| `size`    | ja, oder geerbt | `widthxheight`             |          | Wie viele Pixel quer und hinunter                                                      |
| `rows`    | ja, oder geerbt | Liste von Text             |          | Ein Text je Pixelreihe, ein Zeichen je Pixel, von oben nach unten                      |
| `palette` | ja, oder geerbt | Objekt                     |          | Ein Zeichen zu einer Farbe, `#RRGGBB` oder `#AARRGGBB`                                 |
| `extends` | nein            | eine andere Pixelkarte     |          | Die Karte, von der diese ausgeht                                                       |
| `tint`    | nein            | Objekt mit `from` und `to` |          | Färbt alles Geerbte entlang einer Rampe zwischen zwei Farben um                        |
| `notes`   | nein            | Objekt                     |          | Ein Zeichen zu einer Zeile, die sagt, wofür es da ist; wird vererbt und nie gezeichnet |

**Es gibt keinen Namen anzugeben.** Der Pfad der Datei ist ihr Name, genau wie bei einer PNG: Eine Karte unter `assets/mypack/textures/blocks/panel.png.json` heißt im Modell `mypack:blocks/panel`, eine unter `assets/mypack/textures/items/gem.png.json` heißt im Item-Modell `mypack:items/gem`. Nichts zeigt eigens auf eine Pixelkarte; ein Block oder ein Item nennt seine Textur wie eh und je und erfährt nie, welche von beiden es bekommen hat. Damit bleiben Block- und Item-Ordner auch getrennt wie bei PNGs: `textures/blocks/gem.png.json` und `textures/items/gem.png.json` sind zwei verschiedene Texturen und werden als zwei verschiedene Dateien zwischengespeichert.

**Jede Größe, die du willst**, bis 4096 je Seite, und die beiden Seiten müssen nicht gleich sein. `16x16` ist eine gewöhnliche Blockfläche, `16x32` der hohe Streifen, wie ihn eine Türhälfte oder eine Animation braucht. Die Größe wird geprüft und nicht erraten: Gib eine Zeile je Pixelzeile und ein Zeichen je Pixel quer, sonst wird die Karte abgelehnt und das Log nennt die Zeile und was es vorgefunden hat. Ein Zeichen ohne Farbe in der Palette bleibt frei, `.` oder ein Leerzeichen ist also ein Loch.

**Vorlagen sind der eigentliche Sinn.** `extends` nennt eine andere Pixelkarte, als `namespace:path` oder als bloßer Pfad im selben Pack, und die erbende Datei übernimmt deren `size`, `rows` und `palette`. Was sie selbst nennt, gewinnt, und sie muss nicht alles nennen – eine ganze Variante kann also aus einer Handvoll Farben bestehen:

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

Das ist eine vollständige zweite Textur: dieselbe Form in Purpur, und wird die Form in der Vorlage je neu gezeichnet, ziehen alle Varianten mit. Eine Variante darf stattdessen eigene `rows` mitbringen und die Palette der Vorlage behalten – andersherum also: dieselben Farben in einem anderen Muster. Die Vererbung geht bis zu acht Stufen tief, eine Schleife wird erkannt und gemeldet, und eine Karte, die eine Vorlage nennt, die es nicht gibt, wird gemeldet statt leer gezeichnet.

**Welche von zwei Texturen die Vorlage ist**, entscheidet sich daran, welche mehr Unterschiede festhält, nicht daran, welche zuerst gezeichnet wurde. Eine Variante gibt jedem Zeichen eine Farbe, also wird jedes Pixel, das die Vorlage gleich benennt, in der Variante auch gleich. Ein Erz auf Stein kann die `rows` des Steins deshalb nicht erben: Der Stein nennt die Sprenkelstellen schlicht Stein, und nichts, was eine Variante schreiben kann, spaltet ein Zeichen in zwei. Andersherum geht es auf. Nimm das Erz als Vorlage, dann haben Steintöne und Erztöne je eigene Zeichen, und ein zweites Erz sind vier Farben:

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Eine Variante, die wirklich ein anderes Muster will, bringt wie oben eigene `rows` mit und erbt dann nur noch die Palette. Das lohnt, wenn es auf die Farben ankommt und die Form nebensächlich ist; kommt es auf die Form an, gehört die Form in die Vorlage und die Varianten nennen Farben.

**Eine Vorlage muss gar keine Textur sein.** Eine Karte wird dem Spiel nur gereicht, wenn ihr Pfad auf `.png` endet. Eine Vorlage unter `textures/blocks/ore_template.json` ist für das Spiel also unsichtbar und nur zum Erben da, während eine unter `textures/blocks/ore_template.png.json` auch Anfragen nach `ore_template.png` beantworten würde. Benenne eine geteilte Form ohne das `.png`, dann kann sie niemand versehentlich anfordern.

**Eine Vorlage darf auch ein echtes Bild sein.** Zeigt `extends` auf eine PNG, die irgendein Pack oder das Spiel selbst liefert, ändert die Palette ihre Bedeutung: Die Schlüssel sind dann die Farben, die im Bild schon stecken, die Werte die Farben, die an ihre Stelle treten. Nichts wird abgepaust und keine `rows` werden geschrieben, ein Pack kann eine Vanilla- oder Mod-Textur also an Ort und Stelle umfärben:

```json
{
  "extends": "minecraft:textures/blocks/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

Das ist ein Rubinerz in Vanillas eigenem Stein: Die vier Sprenkeltöne werden getauscht, jedes andere Pixel bleibt, wie es war. Eine Farbe, die das Bild nicht enthält, passt schlicht nie, und die Größe kommt aus dem Bild, sofern du keine nennst – dann muss sie übereinstimmen.

`extends` bevorzugt eine Pixelkarte: Es sucht zuerst die Karte unter diesem Pfad und weicht erst auf das Bild aus, wenn kein Pack eine liefert. Ein Name, der weder das eine noch das andere ist, wird gemeldet statt leer gezeichnet. Auf einem Bild aufzubauen ist Client-Arbeit, denn dabei werden die Ressourcen des Spiels gelesen, ein dedizierter Server tut es also nie.

**Eine Vorlage lässt sich auch einfärben, statt sie umzumalen.** `tint` nennt zwei Farben und färbt alles, was die Karte erbt, entlang der Rampe zwischen ihnen um. Die Helligkeit jeder geerbten Farbe ist ihr Platz auf dieser Rampe: Schwarz landet auf `from`, Weiß auf `to`, und jeder Ton dazwischen wird anteilig gemischt. Die Transparenz bleibt unangetastet. Damit sind eine graue Vorlage und zwei Farben eine vollständige Variante:

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` darf fehlen, dann ist es Schwarz und der Tint wird zur gewöhnlichen Multiplikation, also zu dem, was ein `tintindex` beim Zeichnen tut. Der Unterschied: Dieser hier wird einmal in die PNG gezeichnet und zwischengespeichert, kostet also pro Bild nichts und erreicht auch eine Textur, die sonst niemand einfärbt. Dafür kann er einem Biom nicht folgen, wie `grass` oder `foliage` es können.

Die Vorlage bleibt eine gewöhnliche Karte: Öffne sie, sieh sie dir an, sie zeichnet sich als das Grau, das sie ist. Beide Farben nehmen `#RRGGBB`, `#AARRGGBB` oder ein vorangestelltes `0x`, und ein Wert, der nichts davon ist, lässt die Karte lieber ungezeichnet, als sie falsch zu färben. Ein Tint wird vererbt wie alles andere, und der erste die Kette hinunter gewinnt, der eigene Tint einer Variante schlägt also den der Vorlage. Auf einer Bildvorlage wirkt er ebenfalls, dort nach den Farbtauschen der Palette.

**Ein Tint ist eine Rampe zwischen zwei Farben** und taugt darum nur für eine Textur, deren Töne auf einer solchen liegen. Eine Form mit zwei zusammenhanglosen Bereichen, der Stein eines Erzes gegen seine Sprenkel, ist das nicht und will stattdessen ihre Palette ausgeschrieben.

**Zu wissen, was die Zeichen einer Vorlage bedeuten**, ist beim Erben das Unangenehme, und genau dafür ist der `notes`-Block oben da: ein Zeichen zu einer kurzen Zeile, vererbt wie die Palette und nie gezeichnet. Beschrifte die Zeichen einer Vorlage, und wer sie erbt, weiß, welche er überschreiben muss.

`/rdpl pixelmap <namespace:path>` berichtet dann, was eine Karte tatsächlich geworden ist, und das ist der verlässliche Weg, eine Variante zu schreiben, ohne jede Datei die Kette hinauf zu öffnen:

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Jedes Zeichen steht da mit seiner Farbe, wie viele Pixel es abdeckt, welche Datei der Kette es gesetzt hat und wofür diese Datei es hält. Der Pfad darf kurz angegeben werden, `mypack:blocks/panel`, oder vollständig. Ein Zeichen mit 0 Pixeln ist eines, das die Palette nennt und die Zeilen nie benutzen – meist ein Tippfehler in einer Zeile.

**Gezeichnete Bilder bleiben auf der Platte**, in `rdploader/pixelmap-cache`, in je einem Ordner pro Namespace und benannt nach der Textur mit einem Hash ihrer Quelle am Ende. Der Hash umfasst die ganze Kette, die Karte selbst und jede Vorlage darüber, das Bearbeiten einer Vorlage ändert also den Stempel jeder erbenden Variante, und alle werden neu gezeichnet. Wird eine Karte neu gezeichnet, werden ihre älteren Dateien weggeräumt.

Der Ordner wird außerdem bei jedem Durchsuchen der Packs durchgegangen, und jedes Bild, dessen Karte kein Pack mehr liefert, wird gelöscht, samt jedem leer gebliebenen Ordner. Benenn eine Textur um, lass ein Pack weg, lösch eine Karte – ihr Bild geht mit, statt für immer liegen zu bleiben. Den ganzen Ordner zu löschen kostet nichts außer der Zeit, sie erneut zu zeichnen, und beim Suchen nach Packs wird er übersprungen, also nie für ein Pack gehalten.

Eine PNG gewinnt immer. Gibt es sowohl `panel.png` als auch `panel.png.json`, wird die PNG ausgeliefert und die Karte nie gezeichnet; eine erzeugte Textur lässt sich später also durch eine gemalte ersetzen, ohne irgendetwas anzufassen, das darauf zeigt.

**Niemand muss diese Dateien von Hand schreiben.** Das Repository liefert in [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap) Skripte für den ganzen Weg hin und zurück: `png_to_pixelmap.py` macht aus einer PNG eine Karte, `convert_pack.py` erledigt das für jede Textur eines Packs, und `verify_pack.py` zeichnet die Karten eines umgewandelten Packs und vergleicht sie mit den PNGs, aus denen sie stammen, damit man einer Umwandlung trauen kann, bevor man die Originale beiseitelegt.

### Fallen, die man kennen sollte

*modelle, blockstates und texturen*

**Ein Blockstate, der ein nacktes Vanilla-Modell nennt, erbt auch Vanillas Texturen.** `normal_torch`, `ladder`, `wooden_door_*` und `wheat_stage*` bringen alle ihre eigenen Texturen mit, ein Block, der auf eines davon zeigt, bekommt also Vanillas Aussehen, ganz gleich, was im Blockstate steht. Eltern-Modelle wie `cube_all`, `cross` und `block/crop` nehmen ihre Texturen aus dem Blockstate und verhalten sich wie erwartet, ebenso die Eltern für Tür, Falltür und Tor, die unter [Türen, Falltüren und Zauntore](#türen-falltüren-und-zauntore) stehen.

**`forge_marker: 1` unterstützt kein Multipart.** Ein Blockstate für Ranken muss reines Vanilla-Multipart sein, mit den Texturen im Modell selbst statt von außen übergeben.

**Namen kommen aus der Sprachdatei, und ein Block will ZWEI davon.** Ein Block oder Item zeigt seinen rohen Schlüssel, bis `lang/en_us.lang` ihm einen gibt. Das Item, das du in der Hand hältst und setzt, wird mit dem Registry-Namen des Blocks und der Variante dahinter benannt, `tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore`, und daran denken die meisten Packs. Der BLOCK selbst wird mit dem Registry-Namen allein benannt, `tile.mypack:ruby_ore.name=Ruby Ore`, und das liest alles, was den gesetzten Block nach seinem Namen fragt — unter anderem die Titelzeile des Bildschirms eines Behälters. Schreibe beide, sonst liest sich das Item in deiner Hand richtig, während der Bildschirm, den es öffnet, keinen Titel trägt.

**Typen mit nur einer Variante nennen sich doppelt.** Ein Block, der mehrere Varianten fassen kann, wird allein über seinen Registry-Namen angesprochen, wie oben. Ein Block, dessen gesamte Metadaten für seine Form draufgehen, hängt den Variantennamen dahinter: Eine Tür aus `blocks/my_door.json` mit einer Variante namens `my_door` heißt also `tile.mypack:my_door.my_door.name=My Door`. Das betrifft `door`, `trapdoor`, `fence_gate`, `banner`, `stairs`, `ladder`, `torch`, `crop`, `cane`, `sapling` und `vine`. Hat so ein Typ ein eigenes Item, wie Tür und Banner, will er denselben Schlüssel noch einmal unter `item.` statt unter `tile.`.

## Damit Vanilla deinen Block richtig behandelt

*blöcke und items*

Vanilla erkennt seine eigenen Blöcke an einem Dutzend Stellen an ihrer Identität, deshalb funktioniert ein Pack-Block, der offensichtlich funktionieren sollte, oft nicht. Zwei Schlüssel decken das ab.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`** listet die Forge-Pflanzentypen auf, die dein Block unterstützt, damit Setzlinge, Feldfrüchte und Blumen darauf gepflanzt werden können.

**`behavesAs`** lässt Vanilla deinen Block wie einen der eigenen behandeln:

| Wert      | Was er macht                                                                                                                   |
| --------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `till`    | Eine Hacke macht Ackerboden daraus                                                                                             |
| `path`    | Eine Schaufel macht einen Trampelpfad daraus                                                                                   |
| `bush`    | Blumen, Gras und Setzlinge lassen sich darauf pflanzen und bleiben stehen, wie auf Erde. Dasselbe wie `plains` in `plantTypes` |
| `animals` | Tiere spawnen darauf im Hellen, wie auf Gras                                                                                   |

### Schutz vor Spawns und Wetter

Ein Block kann Mobs um sich herum am Spawnen hindern, das Wetter vom Boden um sich herum fernhalten, oder beides.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`** stoppt natürliche Spawns in einem Würfel um den Block, `radius` Blöcke in jede Richtung, auch nach oben und unten. Spawner, Spawn-Eier, Befehle und Zucht funktionieren weiter. Es wirkt, sobald der Block platziert ist, und endet, wenn er abgebaut wird.

| Schlüssel  | Wert                        | Standard  | Was es tut                                                                                                |
| ---------- | --------------------------- | --------- | --------------------------------------------------------------------------------------------------------- |
| `radius`   | 1 bis 128                   | 32        | Wie weit der Block reicht                                                                                 |
| `mobs`     | `hostile`, `passive`, `all` | `hostile` | Welche Mobs gestoppt werden: Monster, alles andere, oder beides                                           |
| `entities` | Liste von Entity-IDs        | keine     | Stoppt nur diese, weiterhin innerhalb von `mobs`. Eine unbekannte ID wird im Log vermerkt und ausgelassen |

**`blocksWeather`** hält Regen und Schnee von jeder Spalte innerhalb von `radius` Blöcken seitlich fern, in jeder Höhe. Dort setzt sich kein Schnee ab, auch nicht der saisonale, Wasser gefriert nicht, Kessel füllen sich nicht und Blitze schlagen nicht ein. Spieler mit RDPL sehen dort keinen fallenden Regen oder Schnee und hören keinen Regen. Schnee, der bereits am Boden liegt, schmilzt weiterhin. Eine Dimension mit eigenem Wetter-Renderer zeichnet dort trotzdem ihren Regen.

| Schlüssel | Wert      | Standard | Was es tut                          |
| --------- | --------- | -------- | ----------------------------------- |
| `radius`  | 1 bis 128 | 32       | Wie viele Blöcke seitlich es reicht |

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](02-how-packs-work.md) · [Weiter →](03-blocks-and-items-2.md)
