[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](02-how-packs-work.md) · [Weiter →](03-blocks-and-items-2.md)

# Blöcke und Items

## Blöcke

*blöcke und items*

`<namespace>/blocks/*.json`

Jeder Schlüssel in `variants` ist ein Block, registriert unter dem Namespace des Packs: Eine Datei mit `ruby_ore` und `deep_ruby_ore` registriert `mypack:ruby_ore` und `mypack:deep_ruby_ore`, die sich jede Einstellung teilen, die die Datei außerhalb von `variants` schreibt. Der Name der Datei selbst ist nur eine Gruppierung.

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
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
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
  "growth": { "stages": 8, "growth": 10 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": "mypack:ruby_world" },
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note_block.bell" },
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "tags": ["forge:ores/ruby", "forge:ores"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3
    }
  }
}
```

### Typen

*blöcke*

| Typ          | Was du bekommst                                                                                                                                                                                                                                                                                  |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `basic`      | Ein einfacher Block. Wird genommen, wenn `type` fehlt                                                                                                                                                                                                                                            |
| `ore`        | Droppt etwas anderes als sich selbst, mit Glück und Behutsamkeit                                                                                                                                                                                                                                 |
| `falling`    | Fällt wie Sand oder Kies                                                                                                                                                                                                                                                                         |
| `slab`       | Unten, oben und doppelt, und zwei davon verschmelzen in der Hand                                                                                                                                                                                                                                 |
| `stairs`     | Ecken und Steigungen werden dir abgenommen                                                                                                                                                                                                                                                       |
| `fence`      | Verbindet sich mit seinen Nachbarn und mit Zäunen aus anderen Mods                                                                                                                                                                                                                               |
| `pane`       | Verbindet sich wie Glasscheiben                                                                                                                                                                                                                                                                  |
| `wall`       | Verbindet sich wie Bruchsteinmauern, mit der Pfostenform                                                                                                                                                                                                                                         |
| `door`       | Zwei Blöcke hoch, öffnet sich per Hand und hört auf Redstone                                                                                                                                                                                                                                     |
| `trapdoor`   | Eine Klappe oben oder unten an einem Block, per Hand oder per Redstone zu öffnen                                                                                                                                                                                                                 |
| `fence_gate` | Ein Tor in einer Zaunreihe, per Hand oder per Redstone zu öffnen, und abgesenkt, wo es auf eine Mauer trifft                                                                                                                                                                                     |
| `banner`     | Ein Banner auf einem Pfosten oder an einer Wand, sechzehn stehende Drehungen, mit deinem eigenen Muster                                                                                                                                                                                          |
| `ladder`     | Kletterbar, an eine Wand gesetzt                                                                                                                                                                                                                                                                 |
| `torch`      | Wand- und Bodenplatzierung, mit Partikel. Leuchtet genau mit dem `light` der Variante, eine Fackel mit `0` gibt also kein Licht                                                                                                                                                                  |
| `portway`    | Trägt sich in die Liste der Ziele jedes Spielers ein, der ihn benutzt, und öffnet ein Menü, aus dem man zu jedem davon reisen kann, mit einstellbaren Grenzen, Kosten und Toren. Ein oder zwei Blöcke hoch, und er kann zum Spieler zeigen. Hat eine Block-Entity                                |
| `bell`       | Eine Glocke wie die in den Dörfern des Spiels: läutet, wenn man sie an der Seite benutzt, durch Redstone oder wenn ein Geschoss sie trifft, schwingt in ihrem Gestell und lässt Angreifer in der Nähe leuchten. Ihr Blockstate trägt die Richtung und die Art, wie sie hängt                     |
| `log`        | Dreht sich zu der Fläche, gegen die du ihn setzt, und trägt den Tag `minecraft:logs`, damit Baumfällen und Blast Plaster ihn als Stamm behandeln                                                                                                                                                 |
| `pillar`     | Dreht sich zu der Fläche, gegen die du ihn setzt, wie `log`, trägt aber nicht den Tag `minecraft:logs`, sodass Baumfällen und Blast Plaster ihn in Ruhe lassen                                                                                                                                   |
| `carpet`     | Eine dünne Schicht, ein Sechzehntel Block hoch, wie der Teppich des Spiels. Sie lässt sich nicht über Luft setzen und bricht samt Drop ab, sobald der Block darunter verschwindet                                                                                                                |
| `leaves`     | Verwelkt, lässt sich scheren, wird eingefärbt und droppt einen Setzling, und trägt den Tag `minecraft:leaves`. Bleibt `opaque` gesetzt, wird es massiv gezeichnet wie schnelle Blätter; mit `"opaque": false` sieht man hindurch                                                                 |
| `sapling`    | Wächst zu einem Baum oder zu einer deiner Strukturen                                                                                                                                                                                                                                             |
| `crop`       | Wächst durch Stufen, droppt Saatgut und ein Ernte-Item, Weizenkörner und Weizen für das, was die Datei weglässt; mit `tall` mehrere Blöcke hoch                                                                                                                                                  |
| `flower`     | Eine einblockige Pflanze auf Erde; mit `tall` mehrere Blöcke hoch, als Ganzes platziert                                                                                                                                                                                                          |
| `cane`       | Wächst als Säule nach oben, wie Zuckerrohr oder Kaktus                                                                                                                                                                                                                                           |
| `vine`       | Hängt an den Seiten von Blöcken. Mit `growth` wächst sie bis `maxHeight` nach unten und greift mit `spread` seitlich auf benachbarte Wände über; ohne bleibt sie, wie sie gesetzt wurde                                                                                                          |
| `portal`     | Schickt alles, was hineinläuft, in eine andere Dimension                                                                                                                                                                                                                                         |
| `container`  | Enthält ein Inventar, das ein Spieler öffnen kann, in beliebiger Größe, und kann sich beim ersten Öffnen selbst aus einer Beutetabelle füllen. Wird als gewöhnlicher Block oder als Truhe gezeichnet, je nachdem, was das Pack verlangt. Ohne `container`-Objekt fasst er drei Reihen zu je neun |

### Dateischlüssel

*blöcke*

| Schlüssel                       | Pflicht                             | Wert                                                      | Standard                                                                                                 | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------------------- | ----------------------------------- | --------------------------------------------------------- | -------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                      | ja, außer `compressable` nennt `of` | Objekt aus Variantenname zu Variante                      |                                                                                                          | Ein Block pro Eintrag. Der Schlüssel ist sein Registry-Name und benennt seinen Blockstate, seine Modelle, seine Texturen und seinen Sprachschlüssel                                                                                                                                                                                                                                                                                                                                                                        |
| `type`                          | nein                                | einer der Typen oben                                      | `basic`                                                                                                  | Welche Form der Block annimmt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `material`                      | nein                                | eines der [Blockmaterialien](11-reference.md#wertelisten) | `rock`; `banner`: `wood`                                                                                 | Der Block tut, was dieses Material in 1.12.2 tat: ob er von Hand abgebaut etwas droppt, wie Kolben mit ihm umgehen, ob Lava ihn entzündet, ob fließende Flüssigkeit ihn wegspült und ob ein gesetzter Block ihn ersetzt. Ein `log` ist immer `wood`, `leaves` immer `leaves`, eine `vine` `vine`, `torch` und `ladder` sind `circuits`, ein `crop` ist `plants`, und `stairs` und `wall` verhalten sich wie ihr `modelBlock`                                                                                               |
| `soundType`                     | nein                                | einer der [Sound-Typen](11-reference.md#wertelisten)      | `stone`; `wood` bei `log`, `plant` bei `leaves` und `crop`, der des `modelBlock` bei `stairs` und `wall` | Schritte, Abbauen und Setzen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `mapColor`                      | nein                                | eine der [Kartenfarben](11-reference.md#wertelisten)      | vom Material                                                                                             | Wie er auf einer Karte aussieht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `harvestTool`                   | nein                                | `pickaxe`, `axe`, `shovel`, `hoe`, `sword`                | `pickaxe`                                                                                                | Welches Werkzeug ihn abbaut, für dich in die `mineable`-Tags des Spiels geschrieben; `sword` kommt in `resourcedatapackloader:mineable/sword`, das die `sword`-Werkzeuge eines Packs abbauen. Für die Drops zählt das nur bei einem Material, das ein Werkzeug braucht. Wie in 1.12.2 baut eine Spitzhacke außerdem `rock`, `iron` und `anvil` mit voller Geschwindigkeit ab und eine Axt `wood`, `plants` und `vine`. Jeder andere Name, etwa `shears`, wird geloggt und weggelassen                                      |
| `harvestToolLevel`              | nein                                | 0 bis 4                                                   | `0`                                                                                                      | 0 Holz, 1 Stein, 2 Eisen, 3 Diamant, 4 Netherit, für dich in die `needs_*_tool`-Tags geschrieben. Ein Block vom Typ `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` oder `wall` übergeht ihn und nimmt wie in 1.12.2 das `harvestLevel` der Variante                                                                                                                                                                                                                                      |
| `silkHarvest`                   | nein                                | boolean                                                   | `true`                                                                                                   | `true`: Behutsamkeit gibt den Block selbst zurück. `false`: Das tut sie nicht, der Block fällt so, wie ohne Behutsamkeit                                                                                                                                                                                                                                                                                                                                                                                                   |
| `opensWith`                     | nein                                | Item-ID                                                   | keine                                                                                                    | Macht den Block zur Schatzkiste: Abbauen liefert den Block selbst, ein Rechtsklick mit dem genannten Item verbraucht eines, spielt den Abbau-Sound, schüttet die `drops`-Liste der Variante aus und entfernt den Block. Jeder andere Klick zeigt die Aktionsleisten-Zeile `block.<pack>.<block>.locked` aus den Sprachdateien                                                                                                                                                                                              |
| `openSound`                     | nein                                | Sound-Name                                                | der Abbau-Sound                                                                                          | Was eine Schatzkiste beim Öffnen statt ihres Abbau-Sounds spielt. Ein 1.12.2-Name gilt weiterhin, siehe [Sound-Namen](11-reference.md#wertelisten)                                                                                                                                                                                                                                                                                                                                                                         |
| `expDrop`                       | nein                                | Objekt mit `min` und `max`                                | keines                                                                                                   | Erfahrung, wenn ein Spieler den Block abbaut oder ein Pack-Mob, der Erfahrung sammelt, ihn abgräbt; Kolben, Wasser und Explosionen geben keine. Behutsamkeit nimmt sie nur weg, wenn `silkHarvest` auf `true` steht                                                                                                                                                                                                                                                                                                        |
| `creativeTab`                   | nein                                | Tab-Name                                                  | keiner                                                                                                   | Der Tab, in dem er auftaucht, siehe [Kreativ-Tabs](03-blocks-and-items-2.md#kreativ-tabs)                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `renderLayer`                   | nein                                | `solid`, `cutout`, `cutout_mipped`, `translucent`         | passend zum Typ                                                                                          | Wie er gezeichnet wird. Standardmäßig `cutout_mipped` für `pane` und für `leaves`, `cutout` für `sapling`, `flower`, `crop`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` und `bell`, `translucent` für `portal`, sonst `solid` (oder `cutout`, wenn `opaque` false ist). Das gilt auch für ein selbst mitgeliefertes Modell; ein gesetzter Wert hat Vorrang                                                                                                                                                      |
| `opaque`                        | nein                                | boolean                                                   | `true`                                                                                                   | `true`: Er blockiert Sicht und Licht vollständig. `false`: Das tut er nicht. Standardmäßig `false` bei einem Container mit Truhenmodell; ebenso bei `sapling`, `flower`, `crop`, `cane` und `vine`                                                                                                                                                                                                                                                                                                                         |
| `fullCube`                      | nein                                | boolean                                                   | wie `opaque`                                                                                             | `true`: Er füllt seinen ganzen Raum aus. `false`: Das tut er nicht                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `lightOpacity`                  | nein                                | 0 bis 255                                                 | `255`, wenn opak, sonst `0`                                                                              | Wie viel Licht er schluckt: ab 15 alles, und `0` lässt Sonnenlicht ungehindert durch. Eine `slab` behält den Wert des Spiels, und ein Behälter mit Truhenmodell lässt Licht durch                                                                                                                                                                                                                                                                                                                                          |
| `slipperiness`                  | nein                                | float                                                     | `0.6`                                                                                                    | Eis ist `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `flammability`                  | nein                                | int                                                       | `0`                                                                                                      | Wie bereitwillig Feuer ihn verzehrt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `fireSpread`                    | nein                                | int                                                       | `0`                                                                                                      | Wie bereitwillig Feuer von ihm überspringt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `enchantPower`                  | nein                                | Zahl von 0 bis 15                                         | `0`                                                                                                      | Wie viel dieser Block der Macht eines Verzauberungstisches hinzufügt, wenn er im Ring um den Tisch steht, so wie Bücherregale es tun. Ein Bücherregal zählt `1`; der Tisch rechnet insgesamt höchstens 15 Macht.                                                                                                                                                                                                                                                                                                           |
| `explosionResistanceDivisor`    | nein                                | float                                                     | `1.0`                                                                                                    | Teilt den `resistance`-Wert jeder Variante gegenüber Explosionen                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `modelBlock`                    | nein                                | Blockname                                                 | `minecraft:stone`                                                                                        | Block, dessen Modell geliehen wird, wenn deiner weder Textur noch eigenes Modell mitbringt                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `itemModel`                     | nein                                | `state`, `item`                                           | `state`                                                                                                  | `state` zeichnet das Item als den gesetzten Block, `item` sucht deine eigene `models/item/<name>.json`                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `tint`                          | nein                                | `biome`, `none` oder eine Hex-Farbe                       | keine                                                                                                    | Braucht einen `tintindex` im Modell, um zu wirken                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `plantTypes`                    | nein                                | Liste von [Pflanzentypen](11-reference.md#wertelisten)    | keine                                                                                                    | Was darauf gepflanzt werden kann                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `needsOxygen`                   | nein                                | `true`, `false`                                           | `true`                                                                                                   | Standardmäßig true; false lässt den Block auf Ad-Astra-Planeten ohne Sauerstoff am Leben                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `behavesAs`                     | nein                                | Liste aus `till`, `path`, `bush`, `animals`               | keine                                                                                                    | Vanilla-Verhalten, das er übernimmt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `blocksSpawns`                  | nein                                | Objekt mit `radius`, `mobs`, `entities`                   | keine                                                                                                    | Natürliche Mob-Spawns innerhalb von `radius` um diesen Block werden gestoppt. Siehe [Schutz vor Spawns und Wetter](#schutz-vor-spawns-und-wetter)                                                                                                                                                                                                                                                                                                                                                                          |
| `blocksWeather`                 | nein                                | Objekt mit `radius`                                       | keine                                                                                                    | Regen und Schnee hören in den Spalten innerhalb von `radius` um diesen Block auf. Siehe [Schutz vor Spawns und Wetter](#schutz-vor-spawns-und-wetter)                                                                                                                                                                                                                                                                                                                                                                      |
| `bounds`                        | nein                                | Liste aus sechs Zahlen, 0 bis 1                           | ganzer Block                                                                                             | Der Umriss, den du anvisierst, als `[x1, y1, z1, x2, y2, z2]`, und die Kollisionsbox ebenso, sofern `collision` keine eigene setzt                                                                                                                                                                                                                                                                                                                                                                                         |
| `collision`                     | nein                                | `false` oder eine Liste aus sechs Zahlen, 0 bis 1         | eigene des Blocks                                                                                        | Woran Wesen stoßen und worauf sie stehen, als `[x1, y1, z1, x2, y2, z2]`. `false`: sie gehen hindurch. Eine ungültige Box oder ein ungültiger Wert wird ins Log geschrieben und ignoriert                                                                                                                                                                                                                                                                                                                                  |
| `speedFactor`                   | nein                                | Zahl, 0 oder mehr                                         | `1`                                                                                                      | Bei jedem Tick, den ein Wesen auf dem Block verbringt, wird seine Geschwindigkeit damit multipliziert. Unter `1` bremst es, über `1` beschleunigt es                                                                                                                                                                                                                                                                                                                                                                       |
| `jumpFactor`                    | nein                                | Zahl, 0 oder mehr                                         | `1`                                                                                                      | Multipliziert den Sprung eines Mobs oder Spielers, der vom Block springt. `0` verhindert das Springen                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `requires`                      | nein                                | Liste von Mod-IDs oder Pack-Namespaces                    | keine                                                                                                    | Die Datei wird übersprungen, wenn nicht alle da sind                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `particle`                      | nur `torch`                         | `none`, `flame`, `colored`                                | `flame`                                                                                                  | Der Partikel über einer Fackel                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `particleColor`                 | nur `torch`                         | Hex-Farbe                                                 | `FFFFFF`                                                                                                 | Wird genutzt, wenn `particle` auf `colored` steht                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `smoke`                         | nur `torch`                         | boolean                                                   | `true`                                                                                                   | `true`: sie raucht. `false`: sie raucht nicht                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `leafSapling`                   | nur `leaves`                        | Blockname                                                 | keiner                                                                                                   | Der Setzling, den sie droppen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `leafSaplingChance`             | nur `leaves`                        | int                                                       | `5`                                                                                                      | Chance in Prozent, 0 bis 100, dass ein zerstörtes Blatt den Setzling droppt. Höher droppt ihn öfter, und jede Glücksstufe addiert 2.                                                                                                                                                                                                                                                                                                                                                                                       |
| `seed`                          | nur `crop`                          | Itemname                                                  | `minecraft:wheat_seeds`                                                                                  | Das Item, das sie pflanzt, und was eine unreife Pflanze droppt                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `produce`                       | nur `crop`                          | Itemname                                                  | `minecraft:wheat`                                                                                        | Was die Ernte bringt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `maxAge`                        | nur `crop`                          | int                                                       | `7`                                                                                                      | Wie viele Wachstumsstufen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `growth`                        | nur Pflanzen                        | Objekt                                                    | keines                                                                                                   | Siehe [Wachstum](#wachstum)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `tall`                          | crop, flower                        | Objekt                                                    | keines                                                                                                   | Mehrere Blöcke hoch. Siehe [Hohe Pflanzen](#hohe-pflanzen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `sapling`                       | nur `sapling`                       | Objekt                                                    | keines                                                                                                   | Siehe [Setzlinge](#setzlinge)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `portal`                        | nur `portal`                        | Objekt                                                    | keines                                                                                                   | Siehe [Portale und Tore](06-the-world-1.md#portale-und-tore)                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `container`                     | nur `container`                     | Objekt                                                    | keines                                                                                                   | Siehe [Behälter](#behälter)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `portway`                       | nur `portway`                       | Objekt                                                    | keines                                                                                                   | Siehe [Wegportale](#wegportale)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `bell`                          | nur `bell`                          | Objekt                                                    | keines                                                                                                   | Siehe [Glocken](#glocken)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `tagged`                        | nein                                | `true` oder `false`                                       | `true`                                                                                                   | Nur für `log`: `false` lässt den Block aus dem Tag `minecraft:logs` heraus, genau das tut `pillar`                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `weight`                        | nein                                | Zahl ab 0                                                 | keine                                                                                                    | Traggewicht des Items des Blocks, in der Einheit der Gewichtsdateien. Schlägt jeden Eintrag in den Gewichtsdateien. Siehe [Item-Gewichte](04-crafting-loot-and-trade.md#item-gewichte)                                                                                                                                                                                                                                                                                                                                     |
| `contactDamage`                 | nein                                | Objekt                                                    | keines                                                                                                   | Verletzt lebende Wesen, die auf dem Block stehen, wie Magma in Vanilla: `amount` Schaden (`1.0`, ab 0) vom Typ `damageType` (`hot_floor`) alle `every` Ticks (`20`, mindestens 1). Flüssigkeiten nutzen stattdessen ihre `creatures`-Schlüssel                                                                                                                                                                                                                                                                             |
| `contactDamage.skipsFireImmune` | nein                                | boolean                                                   | `true`                                                                                                   | `true` verschont ein feuerimmunes Wesen vor dem Schaden. `false` verletzt es ebenfalls                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `contactDamage.sneakSafe`       | nein                                | boolean                                                   | `false`                                                                                                  | `true` verschont einen schleichenden Spieler vor dem Schaden. `false` verletzt ihn ebenfalls                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `randomTick`                    | nein                                | Objekt                                                    | keiner                                                                                                   | Der Block wird bei seinem eigenen Zufallstick zu einem anderen Block. `becomes` ist der Blockzustand, zu dem er wird (Pflicht), `chance` die Chance je Zufallstick (`0` bis `1`, Standard `1`), `sound` ein Geräusch, das dabei am Block abgespielt wird (Standard keines). `randomTickSpeed` der Welt muss über 0 liegen. Gilt für einfache Blöcke und die darauf aufbauenden Typen, nicht für Pflanzen, Flüssigkeiten oder andere Typen mit eigenem Tick. Ein Block mit `spreadsOnto` breitet sich weiter aus wie bisher |
| `detector`                      | nein                                | Name, etwa `gate_sensor`                                  | keiner                                                                                                   | Lässt den Block Redstone-Änderungen melden. Er bekommt einen Blockzustand `powered`, der an- und ausgeht, wenn Redstone-Strom ihn erreicht und wieder verlässt, und löst ein `detector_change`-Ereignis aus. Funktioniert nur bei Blöcken vom Typ `basic`, `ore` und `container`. Sonst protokolliert RDPL einen Fehler und ignoriert `detector`                                                                                                                                                                           |
| `detectorOnPlace`               | nein                                | boolean                                                   | `false`                                                                                                  | Nur mit `detector`. `true`: Beim Platzieren des Blocks wird `detector_change` ebenfalls ausgelöst, ob er Strom führt oder nicht. `false`: Es wird nur ausgelöst, wenn sich seine Stromzufuhr später ändert                                                                                                                                                                                                                                                                                                                 |

Ein Block mit `detector` meldet Redstone-Änderungen an Skripte, als [`detector_change`-Ereignis](09-control-1.md#skriptereignisse). Sein `powered`-Zustand wird mit der Welt gespeichert, daher geht bei einem Neustart nichts verloren. Beide Zustände werden mit der Variante gezeichnet, die die Blockstate-Datei bereits nennt, und das Modell ist für beide gleich, daher braucht die Blockstate-Datei keine `powered`-Varianten. Ein Detektor, der neben einer Stromquelle platziert wird, wird als eingeschaltet erfasst, ohne auszulösen, außer `detectorOnPlace` steht auf `true`. Wird `detector` bei bereits platzierten Blöcken ergänzt, laden sie ausgeschaltet und melden bei ihrem nächsten Nachbarupdate. Wird `detector` aus einem Pack entfernt, lädt jeder Detektor als einfacher Block ohne seinen `powered`-Zustand.

### Komprimierte Schichten

*blöcke*

`compressable` stapelt Schichten auf die erste Variante einer Blockdatei. Diese Variante ist Schicht 0, und pro Datei entsteht nur ein Satz Schichten. Schicht n ist ein eigener Block `<name>_compressed_<n>`, mit n von 1 bis 20. Härte und Widerstand wachsen mit jeder Schicht, jede Schicht droppt sich selbst, und Werkzeug und Sound kommen von der Basis.

Jede Schicht bekommt außerdem das Item- und Block-Tag `c:compressed/<name>/<n>x` und eine Textur, die dunkler ist als die darunter, mit wachsendem Rahmen. Eine Basis, die brennt, gibt jeder Schicht die zehnfache Brenndauer der Schicht darunter. Die Brenndauer stoppt bei 2147483647.

Ein `container`-Block oder ein Block mit `detector` kann nicht die Basis sein, da die Schichten einfache Blöcke ohne beides sind. RDPL meldet einen Fehler im Log und erstellt dafür keine Schichten.

Eine Datei ohne eigenen Block kann stattdessen ein Item komprimieren, mit `item`. Schicht 0 ist dann ein Block, den RDPL erzeugt, `<name>_compressed_0`: neun des Items ergeben ihn, und er lässt sich zurück in neun verwandeln. Seine Textur ist die des Items selbst auf einem Hintergrund in der Farbe des Items, abgedunkelt. Wie bei Additional Compression hat Schicht 0 die Härte 6 und brennt zehnmal so lange wie ein Item, und die Tags beginnen bei `1x` für Schicht 0.

Wenn du die Schichten selbst zeichnen willst, lege eine PNG dort ab, wo RDPL sonst eine zeichnen würde: `assets/<namespace>/textures/block/<name>_compressed_<n>.png`, wobei `<namespace>` der Namespace der Datei und `<n>` die Schichtnummer ist. RDPL zeichnet nur die Schichten, die deine Packs nicht mitliefern, du kannst also eine Schicht oder alle ersetzen. Wenn du die Abdunkelung und den Rahmen von RDPL behalten, aber von einem anderen Bild ausgehen willst, gib der Datei stattdessen eine `texture`, dann wird jede Schicht daraus gebaut.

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
    "slate": { "hardness": 2.0 }
  },
  "compressable": { "layers": 9 }
}
```

| Schlüssel | Pflicht                        | Wert                                | Standard         | Was er macht                                                                                                                                                                                                                                                                                                 |
| --------- | ------------------------------ | ----------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `layers`  | ja                             | 1 bis 20                            |                  | Wie viele Schichten über Schicht 0 gebaut werden. Wird der Wert später gesenkt, bleiben gesetzte Blöcke erhalten; die IDs entfernter Schichten werden als höchste verbleibende Schicht gelesen                                                                                                               |
| `of`      | nur ohne `variants` und `item` | `id`, z. B. `minecraft:cobblestone` | keine            | Der Block, der in einer Datei ohne `variants` komprimiert wird: ein Block eines anderen Mods, ein Vanilla-Block oder ein Block, den ein Pack definiert                                                                                                                                                       |
| `item`    | nur ohne `variants` und `of`   | `id`, z. B. `minecraft:flint`       | keine            | Das Item, das in einer Datei ohne `variants` komprimiert wird: ein Item eines anderen Mods oder ein Vanilla-Item. Schicht 0 ist ein Block, den RDPL aus neun davon erzeugt                                                                                                                                   |
| `texture` | nein                           | Texturpfad                          | Modell der Basis | Die Basistextur, aus der die Schichten gebaut werden, statt der Textur, die RDPL aus dem Modell der Basis oder des Items liest                                                                                                                                                                               |
| `recipes` | nein                           | boolean                             | `true`           | `true` fügt die Rezepte `<name>_compress_<n>` und `<name>_decompress_<n>` hinzu: neun aus Schicht n-1 im 3x3-Raster zu einer aus Schicht n, und eine zurück zu neun. Für ein `item` machen `_compress_0` und `_decompress_0` neun Items zu Schicht 0 und zurück. `false` fügt keine der beiden Gruppen hinzu |

### Variantenschlüssel

*blöcke*

| Schlüssel       | Pflicht      | Wert                                 | Standard           | Was er macht                                                                                                                                                                                                                               |
| --------------- | ------------ | ------------------------------------ | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hardness`      | nein         | float                                | `1.0`              | Wie lange das Abbauen dauert. Obsidian ist `50`, `-1` ist unzerstörbar                                                                                                                                                                     |
| `resistance`    | nein         | float                                | `5.0`              | Explosionswiderstand, so wie 1.12.2 ihn liest: Der Block behält drei Fünftel der Zahl, `10` ergibt also die `6` von Stein                                                                                                                  |
| `light`         | nein         | 0 bis 15                             | `0`                | Abgegebenes Licht                                                                                                                                                                                                                          |
| `harvestLevel`  | nein         | 0 bis 4                              | `0`                | Die Werkzeugstufe eines Blocks vom Typ `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` oder `wall`, anstelle von `harvestToolLevel` aus der Datei. Die übrigen Typen richten sich nach dem Wert der Datei |
| `rarity`        | nein         | `common`, `uncommon`, `rare`, `epic` | `common`           | Farbe des Namens im Tooltip                                                                                                                                                                                                                |
| `maxSize`       | nein         | 1 bis 64                             | `64`               | Stapelgröße                                                                                                                                                                                                                                |
| `tags`          | nein         | Liste von Tag-IDs                    | keine              | Block- und Item-Tags, in die diese Variante geschrieben wird, etwa `forge:ores/ruby` auf 1.20.1 oder `c:ores/ruby` auf 1.21.1. Die Tag-Dateien werden für dich erzeugt                                                                     |
| `drops`         | nein         | Liste von Drops                      | droppt sich selbst | Was das Abbauen bringt                                                                                                                                                                                                                     |
| `contactDamage` | nein         | Objekt                               | die Datei          | Ersetzt das `contactDamage` der Datei für diese Variante; `{ "amount": 0 }` schaltet es ab                                                                                                                                                 |
| `container`     | nein         | Objekt mit `rows` und `columns`      | der Wert der Datei | Bei einem Behälterblock die eigene Größe dieser Variante. Siehe [Behälter](#behälter)                                                                                                                                                      |
| `portal`        | nur `portal` | Objekt                               | das der Datei      | Das eigene Portal dieser Variante statt des Portals der Datei, geschrieben wie unter [Portale und Tore](06-the-world-1.md#portale-und-tore). Die Datei braucht trotzdem ein eigenes                                                        |

**Namen sind endgültig.** Der Schlüssel einer Variante wird in jede gespeicherte Welt geschrieben, die sie enthält. Wird er später umbenannt, werden gesetzte Blöcke zu Luft, es sei denn, eine [Registry-Umbenennung](02-how-packs-work.md#registry-umbenennungen) bildet den alten Namen auf den neuen ab. Eine Datei darf so viele Varianten enthalten, wie sie will; jede ist ein eigener Block, und ein `meta`-Schlüssel aus einem 1.12.2-Pack wird mit einer Notiz im Log ignoriert.

### Drops

*blöcke*

```json
{
  "drops": [
    { "block": "mypack:ruby", "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Schlüssel     | Pflicht          | Wert                 | Standard                                            | Was er macht                                                                                                                                                                                                                                                                                                |
| ------------- | ---------------- | -------------------- | --------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | eines von beiden | Block- oder Itemname |                                                     | Was gedroppt wird                                                                                                                                                                                                                                                                                           |
| `entity`      | eines von beiden | Entity-Name          |                                                     | Eine Entity, die beim Brechen des Blocks frei wird, statt eines Items                                                                                                                                                                                                                                       |
| `amount`      | nein             | int oder Bereich     | `1`                                                 | Wie viele                                                                                                                                                                                                                                                                                                   |
| `chance`      | nein             | 0 bis 100            | `100`, bzw. `0` wenn `guaranteed` auf `false` steht | Wie oft der Drop überhaupt kommt                                                                                                                                                                                                                                                                            |
| `weight`      | nein             | int                  | `0`                                                 | Über null tritt der Eintrag einem Topf bei, aus dem genau ein Drop kommt. Siehe unten                                                                                                                                                                                                                       |
| `bonusChance` | nein             | Liste von Ints       | keine                                               | Liste von Prozentchancen, eine pro Glücksstufe, beginnend ohne Glück. Jede ist die Chance, dass der Drop noch einmal herauskommt, dieselbe Menge ein weiteres Mal, gewürfelt mit demselben Wurf wie `chance`, sodass nie mehr als ein Extra dazukommt. Der letzte Eintrag gilt auch für höhere Glücksstufen |
| `guaranteed`  | nein             | boolean              | `true`                                              | Altes Kürzel für `chance`. `true` heißt `100`, `false` heißt `0`                                                                                                                                                                                                                                            |

Jeder Eintrag ohne `weight` wird für sich entschieden, ein Block mit dreien kann also alle drei droppen oder keinen. Gibst du Einträgen ein `weight`, hören sie auf, unabhängig zu sein: Sie bilden einen Topf, aus dem bei jedem Brechen genau einer gezogen wird, mit den Gewichten als Verhältnis. Oben teilen sich Diamant und Smaragd einen Topf im Verhältnis eins zu vier, es kommt also immer einer von beiden heraus und in vier von fünf Fällen der Smaragd, während Rubin und Kohle getrennt entschieden werden und der Silberfisch wieder für sich steht. Items und Entities haben getrennte Töpfe, ein gewichtetes Item und eine gewichtete Entity treten also nicht gegeneinander an.

Ein Eintrag mit `entity` lässt dort, wo der Block stand, eine frei, in eine zufällige Richtung gedreht, und ein Mob bekommt seine übliche Spawn-Behandlung für die Schwierigkeit vor Ort, kommt also mit der Ausrüstung und den Effekten an, die er sonst auch hätte. `amount` bestimmt wie viele, `chance` wie oft, `weight` steckt ihn in den Entity-Topf. Es passiert, während der Block bricht, ganz gleich wodurch, eine Explosion oder ein Kolben setzt sie also genauso frei wie eine Spitzhacke. `bonusChance` und Glück bedeuten einer Entity nichts und werden ignoriert.

Ein Drop, der sowohl `block` als auch `entity` nennt, nimmt die Entity und schreibt es ins Log.

Die Drops werden in eine erzeugte Beutetabelle geschrieben, `loot_tables/blocks/<name>.json` unter dem Namespace des Packs, es sei denn, das Pack liefert selbst eine unter diesem Pfad; dann ist die Datei des Packs das, was der Block nutzt, und `drops` wird nicht gelesen.

### Wachstum

*blöcke*

Für `crop`, `flower`, `cane` und `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "soil": ["minecraft:sand", "minecraft:red_sand"],
    "drop": "mypack:reed",
    "dropCount": 1,
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Schlüssel         | Pflicht | Wert                               | Standard             | Was er macht                                                                                                                                                                                                                                                                                                                                                                                |
| ----------------- | ------- | ---------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `produceCount`    | nein    | int, oder `{ "min": 0, "max": 2 }` | `1`                  | Nur Pflanzen mit Stufen. Wie viele Ernte-Items eine voll gewachsene Pflanze droppt, bei jeder Ernte ausgewürfelt. Ein `min` von 0 kann nichts droppen. Saatgut bleibt unverändert. Mit `tall` und `produceFrom: all` würfelt jeder reife Teil ebenfalls                                                                                                                                     |
| `stages`          | nein    | int                                | `16`                 | Wachstumsstufen, bis es fertig ist. Eine Ranke versucht bei einem von so vielen Random-Ticks zu wachsen                                                                                                                                                                                                                                                                                     |
| `spread`          | nein    | int                                | `0`                  | Nur Ranke. `0` oder `1` schaltet die seitliche Ausbreitung ab. Darüber breitet sich eine Ranke nur dann einen Block zur Seite aus, wenn weniger als so viele derselben Ranke, sie selbst eingerechnet, im Umkreis von zwei Blöcken zur Seite und einem Block nach oben oder unten stehen; eine höhere Zahl lässt sie also dichter wachsen. Weiter als bis zum nächsten Block reicht sie nie |
| `maxHeight`       | nein    | int                                | `3`                  | `cane` und `vine`. Wie hoch die Säule wächst oder wie weit eine Ranke herabhängt; eine Ranke mit `1` wächst und breitet sich nicht aus                                                                                                                                                                                                                                                      |
| `soil`            | nein    | Liste von Blocknamen               | das Übliche des Typs | Worauf es steht                                                                                                                                                                                                                                                                                                                                                                             |
| `drop`            | nein    | Itemname                           | keiner               | `cane` und `vine`. Was es beim Abbauen droppt; eine Blume droppt sich selbst                                                                                                                                                                                                                                                                                                                |
| `dropCount`       | nein    | int                                | `1`                  | `cane` und `vine`. Wie viele                                                                                                                                                                                                                                                                                                                                                                |
| `needsSky`        | nein    | boolean                            | `false`              | `true`: Wächst nur, wo der Himmel zu sehen ist. `false`: Der Himmel wird nicht gebraucht                                                                                                                                                                                                                                                                                                    |
| `needsWater`      | nein    | boolean                            | `false`              | `true`: Wächst nur in Wassernähe. `false`: Wasser wird nicht gebraucht                                                                                                                                                                                                                                                                                                                      |
| `waterRange`      | nein    | int                                | `1`                  | Wie weit dieses Wasser entfernt sein darf                                                                                                                                                                                                                                                                                                                                                   |
| `damage`          | nein    | boolean                            | `false`              | `true`: Verletzt, was es berührt. `false`: Das tut es nicht                                                                                                                                                                                                                                                                                                                                 |
| `damageAmount`    | nein    | float, halbe Herzen                | `1.0`                | Wie sehr es verletzt                                                                                                                                                                                                                                                                                                                                                                        |
| `breaksNeighbors` | nein    | boolean                            | `false`              | `true`: Zerstört Blöcke, die daneben gesetzt werden, wie ein Kaktus. `false`: Das tut er nicht                                                                                                                                                                                                                                                                                              |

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

**Box und Aussehen.** Kein Teil hat Kollision. Die Basis behält Vanillas Feldfrucht-Box nach Alter bis zu ihrem ersten `rise`-Alter, danach ist sie ein ganzer Block, und ein Teil ist ein ganzer Block, an jeder Seite um zwei Pixel eingerückt. Pick Block auf einem Teil gibt das Saatgut, bei einer Blume das Item der Basis. Die Teile sind eigene Blöcke, und ihre Blockstates und Modelle werden aus den Texturen erzeugt, die in [Modelle, Blockstates und Texturen](#modelle-blockstates-und-texturen) genannt sind: `<name>_part<n>_stage<age>` bei einer Feldfrucht, gezeichnet nach `age`, und `<name>_part<n>` bei einer Blume, jeweils mit der Textur der Basis als Ersatz. Zeichne den Halm auf die Basis und die mittleren Teile und die Ähre auf den obersten.

### Ausbreitung

*blöcke*

Für `basic`- und `ore`-Blöcke. Ein Block, der die Blöcke nennt, auf die er sich ausbreitet, verhält sich wie Gras, das sich auf Erde ausbreitet.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| Schlüssel     | Pflicht | Wert                 | Standard | Was er macht                                                                 |
| ------------- | ------- | -------------------- | -------- | ---------------------------------------------------------------------------- |
| `spreadsOnto` | nein    | Liste von Blocknamen | keiner   | Blöcke, auf die er sich ausbreitet. Der erste ist der, in den er zurückfällt |

Der Block erhält Zufallsticks und folgt dem Vanilla-Gras. Wo das Licht über ihm 9 oder mehr beträgt, versucht er pro Tick viermal, eine zufällige Stelle bis zu einen Block seitlich und von drei Blöcken darunter bis einen darüber zu erreichen. Die Stelle wird zu diesem Block, wenn sie ein aufgeführter Block ist, das Licht darüber 4 oder mehr beträgt und der Block darüber höchstens 2 Licht blockiert. Wo das Licht über ihm unter 4 liegt und der Block darüber mehr als 2 Licht blockiert, wird er wieder zum ersten aufgeführten Block. `minecraft:dirt` ist nur gewöhnliche Erde, `minecraft:coarse_dirt` ist grobe Erde.

### Setzlinge

*blöcke*

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht.

```json
{
  "sapling": {
    "soil": ["minecraft:grass_block", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "vines": false,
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
      { "structure": "mypack:ruby_tree_tall", "weight": 1 }
    ]
  }
}
```

| Schlüssel    | Pflicht | Wert                 | Standard               | Was er macht                                                                                                                                                                                           |
| ------------ | ------- | -------------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `soil`       | nein    | Liste von Blocknamen | keine                  | Worauf er wächst                                                                                                                                                                                       |
| `stages`     | nein    | int                  | `2`                    | Wachstumsstufen, bis er ein Baum wird                                                                                                                                                                  |
| `chance`     | nein    | int                  | `7`                    | Eins zu N pro Random-Tick                                                                                                                                                                              |
| `light`      | nein    | 0 bis 15             | `9`                    | Nötige Lichtstufe                                                                                                                                                                                      |
| `log`        | nein    | Blockname            | `minecraft:oak_log`    | Stammblock                                                                                                                                                                                             |
| `leaves`     | nein    | Blockname            | `minecraft:oak_leaves` | Blätterblock                                                                                                                                                                                           |
| `height`     | nein    | int                  | `4`                    | Stammhöhe                                                                                                                                                                                              |
| `vines`      | nein    | boolean              | `false`                | `true`: Ranken von den Blättern hängen lassen. `false`: Keine Ranken hängen                                                                                                                            |
| `structure`  | nein    | `namespace:name`     | keine                  | Wächst zu dieser Vorlage statt zu einem generierten Baum                                                                                                                                               |
| `structures` | nein    | Liste                | keine                  | Mehrere Vorlagen, aus denen bei jedem Wachsen eine gewählt wird. Jeder Eintrag ist `{ "structure": "namespace:name", "weight": 3 }` oder ein bloßer Name für gleiche Chancen. Überschreibt `structure` |

**Baumwachstum.** Gibst du dem Setzling eine `trees`-Liste, wirft er seinen Baum nicht mehr in einem Stück ab. Nach seinen eigenen Stufen beginnt er einen Baum, der ein paar Blöcke auf einmal wächst, bis zur endgültigen Form, die du aufführst. Jeder Schlüssel unten ist optional, und ohne `trees` wird keiner davon gelesen, der Setzling funktioniert also wie oben. Ist `trees` vorhanden, werden `structure` und `structures` ignoriert, und das Laden schreibt eine Warnung ins Log.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:birch_sapling", "weight": 1 },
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
    { "vanilla": "minecraft:dark_oak_sapling" },
    { "own": true, "inSteps": true }
  ]
}
```

| Feld               | Wert                                                         | Standard                                                                                                                                   | Was er macht                                                                                                                                                                                                       |
| ------------------ | ------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structure`        | `namespace:name` einer Vorlage                               | keine                                                                                                                                      | Die endgültige Form ist die Vorlage, auf dem Setzling zentriert wie eine `structure` oben, dann gespiegelt und um ihre Mittelsäule gedreht. Der Stamm muss auf dieser Säule stehen                                 |
| `turns`, `mirrors` | Listen, wie bei `imprint`-Vorlagen mit `turns` und `mirrors` | nur `none`                                                                                                                                 | Einmal beim Start des Baums gewählt. Nur ein `structure`-Eintrag liest sie; sonst schreiben sie eine Warnung ins Log                                                                                               |
| `vanilla`          | `minecraft:<name>_sapling`                                   | keine                                                                                                                                      | Die endgültige Form ist der Baum, den der Vanilla-Setzling an dieser Stelle wachsen ließe, mit Vanillas eigenen Odds und seiner 2x2-Regel. Eine ID aus einem anderen Mod ist ein Fehler, und der Eintrag fällt weg |
| `own`              | `true`                                                       | keine                                                                                                                                      | Die endgültige Form ist der Baum, den der passende Setzling selbst wächst. Ein Block von dir nutzt seinen generierten Baum; ein Vanilla-Setzling nutzt seinen eigenen, wie bei `vanilla`                           |
| `inSteps`          | boolean                                                      | `true` für `structure`, `vanilla` und `own` bei einem Vanilla- oder RDPL-Setzling; `false` für `own` bei einem Setzling eines anderen Mods | `true` lässt den Baum in Schritten wachsen. `false` setzt die Form ganz, wenn der Baum startet, so wächst ein Mod-Baum so, wie sein Mod ihn gezeichnet hat, außer du schaltest es ein                              |
| `weight`           | ganze Zahl, 1 oder mehr                                      | `1`                                                                                                                                        | Sein Anteil an der Auswahl                                                                                                                                                                                         |

## Behälter

*blöcke und items*

`<namespace>/blocks/*.json`, `<namespace>/items/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "mypack:tab",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222
  },
  "variants": { "crate": { "hardness": 2.5 } }
}
```

`<namespace>/items/*.json`

```json
{
  "type": "container",
  "container": {
    "rows": 2,
    "columns": 9,
    "curioSlot": "belt"
  },
  "variants": { "pouch": { "maxSize": 1 } }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Einstellung       | Typ               | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------- | ----------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | int               | `3`      | Wie viele Reihen von Plätzen, 1 bis 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `columns`         | int               | `9`      | Wie viele Plätze in einer Reihe, 1 bis 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `lootTable`       | Text              | leer     | Eine Beutetabelle, die in den Block gewürfelt wird, sobald zum ersten Mal etwas an seinen Inhalt kommt, ein Spieler beim Öffnen, ein Trichter, ein Komparator oder das Abbauen, genau wie sich eine Verliestruhe füllt. Ein Behälter, den ein Spieler setzt, würfelt sie nie. Leer lässt ihn leer beginnen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `chestModel`      | boolean oder Text | `false`  | `true` zeichnet sie als Truhe mit sich öffnendem Deckel, mit dem Vanilla-Truhenbild; ein Texturname wie `mypack:entity/chest/strongbox` nimmt stattdessen dein eigenes Truhenblatt, für den gesetzten Block und für das Item gleichermaßen. `false` zeichnet sie als gewöhnlichen Block aus deiner eigenen Textur. Ein Block mit Truhenmodell setzt außerdem `opaque` standardmäßig auf `false`, so wie es eine Vanilla-Truhe ist, damit das Licht am Block nicht abgeschnitten wird und die Truhe nicht dunkel gezeichnet wird                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `facing`          | boolean           | `false`  | `true`: Der platzierte Block dreht seine Vorderseite, die Nordseite des Modells, zum Spieler. Unter 1.12.2 muss deine Blockstate-Datei die Varianten nennen, etwa `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; in späteren Versionen dreht der erzeugte Blockstate das Modell, und deine eigene Blockstate-Datei darf `facing` ebenfalls nennen. Auch Strukturen drehen ihn. Nur für Blöcke; an einem Item oder zusammen mit `chestModel` oder `shulkerModel` wird ein Fehler protokolliert                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `shulkerModel`    | boolean oder Text | `false`  | `true` zeichnet sie als Shulker-Box, deren Deckel sich beim Öffnen hebt und dreht, mit den Öffnen- und Schließ-Sounds der Vanilla-Shulker-Box und dem lila Vanilla-Artwork. Ein Texturname wie `minecraft:entity/shulker/shulker_red` oder ein eigenes Sheet im Vanilla-Layout zeichnet stattdessen dieses, für den gesetzten Block und für das Item gleichermaßen. Die Box zeigt zur Seite des Blocks, an die sie gesetzt wurde, wie eine Vanilla-Shulker-Box, steht also auf einem Boden, hängt von einer Decke und liegt an einer Wand auf der Seite. Sie setzt `opaque` standardmäßig auf `false`, wie `chestModel` es tut. Beide gesetzt zeichnen eine Truhe und ignorieren `shulkerModel`, mit einer Fehlerzeile dazu. `false` zeichnet wie von `chestModel` gesetzt                                                                                                                                                                                                               |
| `guiTexture`      | Text              | leer     | Dein eigenes Hintergrundbild für den Bildschirm. Leer zeichnet eines aus dem Vanilla-Truhenbildschirm in der Größe, die Reihen und Spalten brauchen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `guiWidth`        | int               | keiner   | Wie breit der Bildschirm ist, gezeichnet ab der oberen linken Ecke des Bildes, das als 256 mal 256 großes Blatt gelesen wird, nötig zusammen mit `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `guiHeight`       | int               | keiner   | Wie hoch der Bildschirm ist, nötig zusammen mit `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `keepContents`    | boolean           | `false`  | `true`: Beim Abbauen fällt der Block als ein einziger Gegenstand, der alles darin behält, wie eine Shulkerkiste, und beim Setzen kommt alles wieder hinein. Er fällt als er selbst statt einer `drops`-Liste, mit jedem Werkzeug und auch bei einer Explosion, behält seinen Ambossnamen und stapelt sich nicht; baut ein Spieler im Kreativmodus einen leeren ab, fällt nichts. Der Tooltip des Gegenstands zeigt, wie viele Stapel er enthält. Er passt in keinen anderen Pack-Behälter und in keinen getragenen, und ein Trichter schiebt ihn nicht in einen `keepContents`-Block, sodass nichts verschachtelt wird; ein Behältergegenstand, der schon darin liegt, fällt beim Abbauen heraus. Nur für Blöcke. `false`: Der Inhalt verteilt sich wie bisher                                                                                                                                                                                                                           |
| `ender`           | boolean           | `false`  | `true` öffnet den eigenen Speicher des Spielers anstelle der eigenen Felder des Behälters, so wie eine Endertruhe. Jeder Behälter mit gesetztem `ender`, Block oder Gegenstand, in der Hand oder in einem Curios-Slot getragen, öffnet denselben Speicher, und was jeder Spieler hineinlegt, gehört nur ihm, sofern `enderOwner` keinen anderen Speicher wählt. Der Speicher wird mit der Welt gespeichert, pro Spieler und über alle Dimensionen hinweg, und bleibt beim Tod erhalten; er umfasst bis zu 108 Felder, und ein Behälter zeigt die ersten `rows` × `columns` davon, sodass ein kleinerer die übrigen außer Sicht lässt, ohne sie zu verlieren. `lootTable` und `keepContents` werden darauf ignoriert, mit einer Fehlerzeile dazu. Ein Trichter oder ein Rohr kann nur dann Gegenstände hineinschieben, wenn `enderAutomation` auf `true` steht. `false`: Der Behälter behält seine eigenen Felder                                                                         |
| `enderAutomation` | boolean           | `false`  | Nur bei einem Block mit `ender`. `true`: Trichter, Rohre und Komparatoren arbeiten dann mit dem Speicher des Spielers, der den Block gesetzt hat, ob der Spieler online ist oder nicht: sie schieben Gegenstände hinein, nehmen sie heraus und lesen ab, wie voll er ist, über die ersten `rows` × `columns` Felder. Wer den Block öffnet, sieht weiterhin seinen eigenen Speicher. Ein Block, den etwas anderes als ein Spieler gesetzt hat, oder einer, der in einer älteren Version gesetzt wurde, bevor diese Option auf `true` stand, hat keinen Besitzer und bleibt für Automation gesperrt, bis man ihn abbaut und neu setzt. Ohne `ender` gesetzt wird er mit einer Fehlerzeile ignoriert. `false`: Trichter, Rohre und Komparatoren erreichen den Speicher nicht                                                                                                                                                                                                                |
| `contentsLine`    | boolean           | `false`  | Nur bei einem Item: `true` fügt dem Item eine Tooltip-Zeile hinzu, `Enthält 3 Stapel`, die die Stapel zählt, wie es ein Block mit `keepContents` bereits tut. `false` zeigt am Item keine solche Zeile                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `enderChest`      | boolean           | `false`  | `true` bei einem Behälter mit `ender`, höchstens 27 Slots, `enderOwner` `player` und ohne `enderAutomation`: öffnet die Vanilla-Endertruhe des Besitzers statt des eigenen Lagers des Spielers, solange der Besitzer online ist. Bei jedem anderen Behälter wird es geloggt und ignoriert. `false`: öffnet das eigene Lager des Spielers                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `enderOwner`      | Text              | `player` | Bei einem `ender`-Behälter: welcher Speicher sich öffnet. `player`: der des Öffnenden. `team`: ein Speicher, den das Team des Öffnenden teilt. `placer`: der Speicher des Spielers, der den Block platziert hat, für alle. Ohne Team oder ohne Platzierer, etwa bei einem getragenen Gegenstand, öffnet sich der eigene Speicher des Öffnenden. Bei einem Behälter ohne `ender` wird es geloggt und ignoriert                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `tooltip`         | boolean           | `false`  | `true`: Der Gegenstand bekommt graue Tooltip-Zeilen über den Behälter: wessen Endspeicher er öffnet, als was er platziert wird oder wozu er gewaschen wird, die verbleibenden Nutzungen und den Curios-Slot, jeweils nur dort, wo es zutrifft. Mit eingeschaltetem `vanillaClients` wird keine gezeigt. `false`: keine solchen Zeilen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `blacklist`       | Liste von Text    | keine    | Items, die nicht hineingelegt werden können, als Item-IDs oder `#`-Item-Tags. Klicks, Shift-Klicks und Trichter lehnen sie ab. Container-Items und Shulker-artige Boxen, die ihren Inhalt behalten, werden ohnehin schon abgelehnt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `uses`            | Ganzzahl          | `0`      | Bei einem getragenen Behälter-Item, wie oft es sich öffnen lässt. Jedes Öffnen verbraucht eins; am Limit bleibt es im Inventar und lässt sich nicht mehr öffnen. Eine Leiste zeigt den Rest. `0` ist unbegrenzt. Ein Block ignoriert ihn, mit einer Fehlerzeile dazu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `wornOut`         | Text              | `keep`   | Was ein getragener Container tut, wenn seine `uses` aufgebraucht sind: `keep` bleibt und lässt sich nicht mehr öffnen, `break` wird beim letzten Öffnen verbraucht. Der Inhalt des Ender-Speichers geht nie verloren                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `washesTo`        | Text              | leer     | Ein Rechtsklick mit diesem Item auf einen Kessel mit Wasser verwandelt es in das hier genannte Item, `modid:item`, und behält Inhalt, Name und alles andere, was daran gespeichert ist. Der Wasserstand des Kessels sinkt um eine Stufe, wie bei einer Lederrüstung, auch im Kreativmodus. Beide Items brauchen dieselben `rows`, `columns` und `ender`, sonst meldet eine Fehlerzeile es, und nichts wird gewaschen. Schleichen überspringt es. Leer: ein Kessel tut nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `placesAs`        | Text              | leer     | Schleichen und Rechtsklick auf einen Block mit diesem Item setzt es als den hier genannten Behälterblock, `modid:block`, mit allem darin und seinem Namen, und das Item wird verbraucht. Die Meta des Stacks wählt die Blockvariante mit derselben Nummer. Der Block braucht `keepContents` (oder `ender`, dann braucht auch das Item `ender`) und dieselben `rows` und `columns`, sonst meldet eine Fehlerzeile es, und das Item wird nicht platziert. Beim Abbauen dieses Blocks fällt dieses Item mit dem Inhalt wieder heraus, an Stelle des eigenen Items des Blocks. Die Abnutzung des Items (`uses`) bleibt am platzierten Block und kommt mit dem fallen gelassenen Item zurück: Jedes Öffnen des Blocks verbraucht eine Nutzung, im Kreativmodus keine, und am Ende gilt `wornOut`, wobei `break` den Block entfernt und kein Item, sondern nur den enthaltenen Inhalt fallen lässt. Ohne Schleichen öffnet sich das Item wie zuvor. Leer: das Item kann nicht platziert werden |
| `rename`          | boolean           | `false`  | `true`: Der Bildschirm des Items bekommt in der Titelleiste einen kleinen `Aa`-Knopf. Er öffnet einen Textbildschirm; Fertig benennt das Item (bis zu 35 Zeichen, wie am Amboss) und öffnet den Bildschirm neu, mit dem neuen Namen im Titel. Ein leerer Name löscht ihn. Funktioniert für ein Item in der Hand, im Curios-Slot getragen oder `ender`. Braucht diesen Mod auf dem Client; ein Client ohne ihn sieht nie einen Knopf. `false`: kein Knopf                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `wornModel`       | boolean           | `false`  | `true`, mit gesetztem `curioSlot`: Während das Item in einem Curios-Slot getragen wird, wird es auf dem Rücken des Trägers mit seinem eigenen Item-Modell gezeichnet, für jeden Spieler, auch für einen selbst in der Dritten Person. Nur das erste so getragene Item wird gezeichnet, und nichts wird gezeichnet, solange der Träger unsichtbar ist. Braucht diesen Mod auf dem Client; ein Client ohne ihn sieht nichts auf dem Rücken, und sonst ändert sich nichts. `false`: nichts wird gezeichnet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `curioSlot`       | Text              | leer     | Nur bei einem Item: der Curios-Slot, in dem es getragen werden kann, `back`, `belt`, `body`, `charm`, `head`, `necklace`, `ring` oder jeder Slot, den ein anderer Mod hinzufügt. Ein Rucksack nimmt meist `back`. Wird übergangen, wobei alles andere am Item weiter funktioniert, wenn Curios nicht installiert ist. Der 1.12.2-Schlüssel `bauble` wird als dieser gelesen und nimmt die Baubles-Namen: `amulet` wird zu `necklace`, `ring` gibt zwei Ring-Slots, `belt`, `head`, `body` und `charm` behalten ihren Namen, und `trinket` passt in jeden dieser Slots. Jeder andere Name lässt das Item ungetragen, mit einer Fehlerzeile                                                                                                                                                                                                                                                                                                                                                |

Ein platzierter Behälterblock kann seine Größe je nach Variante ändern. Hier ist der Block 3 mal 9 groß, die Variante `big` 6 mal 9 und die Variante `wide` 3 mal 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": {},
    "big": { "container": { "rows": 6 } },
    "wide": { "container": { "columns": 12 } }
  }
}
```

| Schlüssel | Typ | Standard        | Was er macht                                                                                                         |
| --------- | --- | --------------- | -------------------------------------------------------------------------------------------------------------------- |
| `rows`    | int | Wert des Blocks | Reihen dieser Variante, wenn sie platziert ist, 1 bis 9; andere Werte werden mit einer Fehlerzeile darauf begrenzt   |
| `columns` | int | Wert des Blocks | Spalten dieser Variante, wenn sie platziert ist, 1 bis 12; andere Werte werden mit einer Fehlerzeile darauf begrenzt |

Bei einer Blockvariante lässt sich nur die Größe ändern; jeder andere Schlüssel darin wird als unbekannt gemeldet. Eine Variante ohne `container` behält die Größe des Blocks, und ein Block ohne `container` ignoriert ihn mit einer Fehlerzeile. Die Größe wird gelesen, wenn der Behälter platziert, geöffnet, aufgerüstet oder aus einem getragenen Gegenstand abgesetzt wird. Das `placesAs` eines getragenen Behälters braucht daher dieselbe Größe wie mindestens eine Variante des Blocks, und eine Variante wird mit diesem Gegenstand nur platziert, wenn ihre Größe passt. Eine Aufrüstung zu einer Variante wird verweigert, wenn diese kleiner ist als der aufzurüstende Behälter.

**Neun Reihen mal zwölf ist die Obergrenze**, das Meiste, was ein Bildschirm tragen kann. Ein Pack, das mehr verlangt, wird darauf gekürzt, mit einer Fehlerzeile, die es sagt. Eine Warnung zum höchsten Bildschirm: Einer mit neun Reihen ist 276 Pixel hoch, ein Display mit 1080 Pixeln Höhe ergibt bei GUI-Skalierung `auto` nur 270, also werden oben und unten je drei Pixel abgeschnitten; Skalierung 3 zeigt ihn ganz.

**Der Bildschirm wird gezeichnet, nicht mitgeliefert.** Ein Behälter mit höchstens neun Spalten und sechs Reihen nutzt den Truhenbildschirm des Grundspiels unverändert und sieht damit genau wie eine Truhe dieser Größe aus. Alles Größere wird beim Zeichnen aus demselben Bild zusammengesetzt, die obere Kante, eine Reihe von Feldern so oft wiederholt, wie es passt, und der untere Teil mit dem Inventar des Spielers, so kann ein Pack Größen verlangen, die kein Bildschirm des Grundspiels abdeckt, ohne ein eigenes Bild mitzuliefern. `guiTexture` setzt das alles außer Kraft, wenn ein Pack sein eigenes Aussehen will; dann müssen `guiWidth` und `guiHeight` die Größe nennen, sonst wird der gezeichnete genommen und eine Fehlerzeile sagt es.

**Was der Block tut.** Er behält seinen Inhalt über Speichern und Neuladen, lässt ihn beim Abbauen fallen, antwortet einem Komparator nach Füllstand und behält die Reihen und Spalten, mit denen er entstand, sodass eine spätere Änderung im Pack die Behälter, die schon in einer Welt stehen, so lässt, wie sie waren. Ein Behälter-Item oder ein Behälterblock lässt sich nicht in einen Behälter legen. `chestModel` gibt ihm zusätzlich den Öffnungston und die Deckelbewegung der Truhe; ohne das zeichnet der Block aus seiner eigenen Textur wie jeder andere Block, sodass Kiste, Fass oder Schrank alle möglich sind.

**Ein Endbehälter ist ein Speicher pro Spieler.** Wird `ender` auf `true` gesetzt für einen Behälter, der schon Dinge enthält, bleiben diese dort, wo sie waren: ein Gegenstand hält sie außer Sicht, und sie erscheinen wieder, wenn `ender` auf `false` steht; ein Block lässt sie beim Abbauen fallen. Nichts im Speicher wandert mit dem Gegenstand, sodass ein Endrucksack abgelegt, verloren oder getauscht werden kann, ohne dass sein Inhalt mitgeht. Ohne `enderAutomation` kann ein Trichter noch herausholen, was der Block enthielt, bevor `ender` auf `true` gesetzt wurde, und ein Komparator liest diese Reste, nicht den Speicher. Mit der Option merkt sich der Block, wer ihn gesetzt hat, und alles, was ein Trichter oder ein Rohr bewegt, geht in den Speicher dieses Spielers hinein oder aus ihm heraus, derselbe, den seine Beutel und die anderen Endblöcke öffnen.

**Eine Truhe einfärben.** Das Truhenbild ist eine gewöhnliche Textur, also kann eine Pixelkarte die Vanilla-Truhe umfärben, ohne dass ein Pixel gezeichnet wird: `extends` darauf, ein `tint` dazu, und diese Karte dann in `chestModel` nennen.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**Ein Behälter-Item ist ein Beutel**, ein Item vom Typ `container`, das denselben `container`-Block mit `rows` und `columns` trägt; ein Rechtsklick öffnet es, und es behält seinen Inhalt, wenn es den Besitzer wechselt. Ohne das `container`-Objekt fasst es eine einzige Reihe zu neun. Gib ihm `curioSlot`, und wo Curios installiert ist, sitzt es in diesem Slot und eine Taste öffnet es, ohne es abzulegen, standardmäßig `V`, in den Steuerungen unter Resource Data Pack Loader neu belegbar. Erneutes Drücken, während ein getragener Behälter offen ist, geht zum nächsten getragenen weiter und beginnt am Ende wieder von vorn, sodass mehrere zugleich getragene alle erreichbar sind. Die Taste erscheint nur, wenn Curios da ist, und alles andere am Item, der Rechtsklick und sein Inventar, funktioniert so oder so. Die Tragbarkeit des Beutels wird für dich in den Curios-Tag dieses Slots geschrieben.

**Die Beutetabelle füllt beim ersten Zugriff**, nicht beim Setzen, und genau das macht sie in einem Bauwerk nützlich: wer zuerst öffnet, bekommt den Wurf, und ein Trichter oder Komparator, der zuerst hinkommt, würfelt sie ebenso. Dieselbe Tabelle kann `lootTable` an einer Prägeform oder an einem Dorfgrundstück verwenden, sodass ein Pack diese Blöcke über die Weltgenerierung setzen und gleich bestücken kann.

**Jedes Item kann getragen werden.** `curioSlot` ist auch ein Item-Schlüssel und nicht nur einer für Behälter, ein Ring, eine Halskette oder ein Charm braucht also keinen Behälter. Das Item kommt in diesen Curios-Slot, und solange es dort steckt, wirken `wornEffects` und `wornAttributes` auf den Träger. Der Schlüssel `bauble` aus 1.12.2 wird als `curioSlot` gelesen.

```json
{
  "curioSlot": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "maxSize": 1 } }
}
```

Ein Eintrag in `wornEffects` nimmt `potion`, `amplifier`, `ambient` und `showParticles`, das hier auf `false` steht. Er hat kein `duration`: Der Effekt wird gehalten, solange das Item getragen wird, und klingt ein bis zwei Sekunden nach dem Ablegen ab. Ein Eintrag in `wornAttributes` nimmt `attribute`, `amount` und `operation`, wobei `0` addiert, `1` die Basis multipliziert und `2` das Gesamtergebnis multipliziert, und die Änderung wird mit dem Item wieder abgenommen. Es gibt kein `uuid`: Die Änderung ist nach dem Item benannt, zwei gleiche getragene Items teilen sich also eine Änderung und stapeln sich nicht. Beides wird einmal pro Sekunde gelesen und nie mit dem Spieler gespeichert.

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
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest[facing=north]", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

| Einstellung    | Typ                | Standard | Was sie macht                                                                                                                                                                                                                                     |
| -------------- | ------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | Liste von Objekten | keine    | Die Änderungen, die dieser Gegenstand vornehmen kann, jeweils ein `fromBlock` und ein `toBlock`. Der erste Eintrag, dessen `fromBlock` passt, wird benutzt                                                                                        |
| `fromBlock`    | Text               | keine    | Der Behälterblock, an dem der Gegenstand wirkt                                                                                                                                                                                                    |
| `fromItem`     | Text               | keine    | Das getragene Behälter-Item, an dem der Pfad wirkt, als Item-ID wie `mypack:backpack`. Man nutzt es mit `toItem` anstelle von `fromBlock` und `toBlock`                                                                                           |
| `toItem`       | Text               | keine    | Das Behälter-Item, zu dem es wird, genauso geschrieben. Es muss mindestens ebenso viele Plätze haben                                                                                                                                              |
| `toBlock`      | Text               | keine    | Der Behälterblock, zu dem er wird. Er muss mindestens ebenso viele Plätze haben                                                                                                                                                                   |
| `consume`      | boolean            | `true`   | `true`: Verbraucht pro Aufwertung einen Gegenstand. Ein Spieler im Kreativmodus verbraucht nie einen Gegenstand. `false`: Eine Aufwertung verbraucht keinen Gegenstand                                                                            |
| `unopenedLoot` | Text               | `refuse` | Was mit einem Behälter geschieht, dessen Beute noch nicht ausgewürfelt wurde. `refuse` bittet den Spieler, ihn zuerst zu öffnen; `carry` nimmt die wartende Beutetabelle mit, sodass sie beim ersten Öffnen des größeren Behälters gewürfelt wird |

Jeder Eintrag in `paths` kann außerdem diese Einstellungen setzen, die bestimmen, wie der Inhalt wandert.

| Pfad-Einstellung | Typ             | Standard    | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------- | --------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `contents`       | Text            | `container` | Was der Pfad bewegt. `container` ist die Änderung zwischen zwei Behältern dieses Loaders; `slots` verschiebt die Gegenstände über das Inventar und funktioniert daher mit jedem Speicherblock jeder Mod; `nbt` behält die gespeicherten Daten der Blockentität unverändert, für zwei Blöcke, die gleich speichern. Die Platzregel von `toBlock` gilt bei `container` und bei `slots`, solange `fewerSlots` nicht `fit` ist        |
| `linked`         | Text            | `refuse`    | Bei einem `slots`-Pfad: was mit einer Doppeltruhe oder jedem Block geschieht, der seinen Speicher mit einem anderen teilt. `refuse` weist ihn ab; `half` wertet nur den angeklickten Block auf. Ein `nbt`-Pfad lehnt ihn immer ab                                                                                                                                                                                                 |
| `fewerSlots`     | Text            | `refuse`    | Bei einem `slots`-Pfad: ob ein Ziel mit weniger Plätzen, als der alte Block zeigt, erlaubt ist. `refuse` weist es ab; `fit` packt die Gegenstände in die vorhandenen Plätze und lehnt trotzdem ab, wenn sie nicht alle hineinpassen                                                                                                                                                                                               |
| `strict`         | boolean         | `true`      | `true`: Auf einem `slots`-Pfad lehnt es ab, was sich nicht genau verschieben lässt: eine Flüssigkeit, auch Brennstoff, den ein Block nur in seinen gespeicherten Daten hält, und einen Block, dessen Plätze andere Gegenstände zeigen, als er speichert. `false`: Verschoben wird, was die Plätze zeigen                                                                                                                          |
| `state`          | Text            | `carry`     | Bei einem `slots`- oder `nbt`-Pfad: der Zustand des neuen Blocks. `carry` übernimmt Ausrichtung, Achse, Drehung und Wasserfüllung des alten Blocks, soweit der neue sie hat; `named` gibt ihm den in `toBlock` geschriebenen Zustand, wobei die eckigen Klammern hinter dem Namen seine Eigenschaften enthalten, wie in `mypack:iron_chest[facing=north]`. Ein `toBlock` mit eckigen Klammern wird immer wie geschrieben genommen |
| `advancement`    | Text            | leer        | Ein Fortschritt, den der Spieler erreicht haben muss, um diesen Pfad zu nutzen. Ohne ihn meldet die Aktionsleiste es, und das Item bleibt erhalten                                                                                                                                                                                                                                                                                |
| `gate`           | Name eines Tors | leer        | Ein [Tor](06-the-world-1.md#tore), das offen sein muss, damit der Spieler diesen Pfad nutzen kann. Ein geschlossenes Tor weist ihn ab und behält das Item                                                                                                                                                                                                                                                                         |

**Was mitwandert.** Jeder Gegenstand bleibt auf seiner Platznummer, ebenso Ausrichtung, eigener Name und Schloss. Ein Ziel mit mehr Spalten zeigt dieselben Gegenstände in anderer Anordnung, weil die Plätze von links nach rechts und von oben nach unten gezählt werden. Eine am Ziel gesetzte Beutetabelle wird bei einem Behälter, der schon Inhalt hat, ignoriert. Ein Pfad passt nur auf die Block-ID, ohne Metadaten. Das Ziel erhält seinen Standardzustand, wobei die Ausrichtung übernommen wird.

**Halten.** Halte den Gegenstand in der Haupthand und klicke mit der rechten Maustaste auf den Behälter. Ein Gegenstand in der Nebenhand wirkt nur beim Schleichen mit leerer Haupthand. Im Abenteuermodus öffnet sich der Behälterbildschirm, das Kit bleibt erhalten und es findet kein Tausch statt.

**Wann er ablehnt.** Der Gegenstand bleibt erhalten, und die Aktionsleiste nennt den Grund: der falsche Behälter, ein kleineres Ziel, jemand anderes hat ihn geöffnet, die Beute ist noch nicht ausgewürfelt oder ein Ort, den der Spieler nicht ändern darf. Vanilla-Truhen und der Speicher anderer Mods öffnen sich wie gewohnt.

**Anderer Speicher.** Ein `slots`-Pfad nimmt die Gegenstände über das Inventar heraus und legt sie in den neuen Block, der alte Block kann also eine Vanilla-Truhe, ein Fass oder der Speicher einer anderen Mod sein, und der neue ebenso. Ein `nbt`-Pfad übernimmt die gespeicherten Daten unverändert. Das ist nur zwischen zwei Blöcken sicher, die gleich speichern; deshalb probiert die Aufwertung den neuen Block zuerst aus und lehnt ab, wenn er nicht behalten würde, was man ihm gibt. Schlüssel, die auf einem Pfad nichts bewirken, nennt das Log: `linked`, `fewerSlots`, `strict` und `state` bei einem `container`-Pfad, `linked` und `fewerSlots` bei einem `nbt`-Pfad.

**Was der Spieler sieht.** Eine Ablehnung erscheint in der Aktionsleiste, und der Gegenstand bleibt erhalten: „Jemand hat diesen Behälter geöffnet“, „Zwei Blöcke teilen sich diesen Speicher“ bei einer Doppeltruhe ohne `linked: half` und „Etwas darin lässt sich nicht verschieben“. Letzteres gilt, wenn ein strenger Pfad auf eine Flüssigkeit trifft, wenn sich der Inhalt eines Blocks nicht ganz herausnehmen oder wieder einsetzen lässt und wenn das Ziel nicht aufnehmen kann, was darin war. Ein Behälter, dessen Beute noch nicht ausgewürfelt ist, wird auf jedem Pfad abgelehnt, solange `unopenedLoot` nicht `carry` ist. Eine wartende Tabelle mitzunehmen setzt ein Ziel voraus, das ebenfalls eine Beutetabelle führt, und bei einem `slots`-Pfad einen Block, der noch keine Gegenstände enthält.

**Was das Log sagt.** Beim Laden der Gegenstände nennt das Log einen Pfad, der nie funktionieren kann: ein `fromBlock` oder `toBlock`, der kein Behälter ist (bei einem `container`-Pfad), einen Block, der sich in sich selbst verwandelt, ein `toBlock` mit weniger Plätzen (zwischen den Behältern dieses Loaders), einen Block, der nichts enthält, einen Block, der aus zwei Blöcken besteht und deshalb nie funktioniert, und einen unbekannten Block, wodurch der Eintrag übersprungen wird. Ein Pfad ohne `fromBlock` oder ohne `toBlock` wird übersprungen.

## Curios-Slot-Typen

*items*

`<namespace>/curioslots/*.json`

```json
{
  "size": 2,
  "order": 5,
  "icon": "mypack:slot/gem",
  "cosmetic": true,
  "dropRule": "ALWAYS_KEEP",
  "renderToggle": true,
  "entities": ["minecraft:player"]
}
```

Eine Datei hier fügt einen Curios-Slot-Typ hinzu oder formt einen vorhandenen von Curios um, und ein Item nennt ihn in `curioSlot`. Der Dateiname ist die ID des Slots, `gem.json` ist also der Slot `gem`. Spieler sehen seinen Namen über den Lang-Schlüssel `curios.identifier.gem`, und das Symbol für das leere Feld ist die Textur unter `assets/<namespace>/textures/slot/<name>.png`. Die Version für 1.12.2 hat keinen solchen Ordner, weil die Baubles-Slots fest sind.

| Schlüssel      | Pflicht | Wert                                               | Standard           | Was er macht                                                                                                         |
| -------------- | ------- | -------------------------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------- |
| `size`         | nein    | int                                                | `1`                | Wie viele Felder der Slot hat                                                                                        |
| `order`        | nein    | int                                                | der von Curios     | Wo der Slot auf dem Curios-Bildschirm steht, der niedrigste zuerst                                                   |
| `icon`         | nein    | `namespace:name`                                   | keiner             | Das Symbol des leeren Felds, aus `textures/slot/<name>.png` in diesem Namespace                                      |
| `cosmetic`     | nein    | boolean                                            | `false`            | `true`: Fügt für jedes Feld des Slots ein kosmetisches Feld hinzu. `false`: Es fügt keins hinzu                      |
| `dropRule`     | nein    | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | der von Curios     | Was mit den Items darin geschieht, wenn der Träger stirbt                                                            |
| `renderToggle` | nein    | boolean                                            | der von Curios     | `true`: Der Slot hat die Schaltfläche, die das darin Getragene ausblendet. `false`: Er hat keine solche Schaltfläche |
| `entities`     | nein    | Liste von Entity-IDs                               | `minecraft:player` | Welche Entities den Slot bekommen                                                                                    |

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
    "sound": "minecraft:block.note_block.bell",
    "resonateSound": "minecraft:block.note_block.chime"
  },
  "variants": { "village_bell": { "hardness": 5.0, "resistance": 30 } }
}
```

Und ihr Blockstate, `assets/mypack/blockstates/village_bell.json`, geschlüsselt nach `attachment` und `facing`:

```json
{
  "variants": {
    "attachment=floor,facing=north": { "model": "mypack:block/village_bell_floor" },
    "attachment=floor,facing=east": { "model": "mypack:block/village_bell_floor", "y": 90 },
    "attachment=floor,facing=south": { "model": "mypack:block/village_bell_floor", "y": 180 },
    "attachment=floor,facing=west": { "model": "mypack:block/village_bell_floor", "y": 270 },
    "attachment=ceiling,facing=north": { "model": "mypack:block/village_bell_ceiling" },
    "attachment=ceiling,facing=east": { "model": "mypack:block/village_bell_ceiling", "y": 90 },
    "attachment=ceiling,facing=south": { "model": "mypack:block/village_bell_ceiling", "y": 180 },
    "attachment=ceiling,facing=west": { "model": "mypack:block/village_bell_ceiling", "y": 270 },
    "attachment=single_wall,facing=east": { "model": "mypack:block/village_bell_wall" },
    "attachment=single_wall,facing=south": { "model": "mypack:block/village_bell_wall", "y": 90 },
    "attachment=single_wall,facing=west": { "model": "mypack:block/village_bell_wall", "y": 180 },
    "attachment=single_wall,facing=north": { "model": "mypack:block/village_bell_wall", "y": 270 },
    "attachment=double_wall,facing=east": { "model": "mypack:block/village_bell_between_walls" },
    "attachment=double_wall,facing=south": { "model": "mypack:block/village_bell_between_walls", "y": 90 },
    "attachment=double_wall,facing=west": { "model": "mypack:block/village_bell_between_walls", "y": 180 },
    "attachment=double_wall,facing=north": { "model": "mypack:block/village_bell_between_walls", "y": 270 }
  }
}
```

| Einstellung     | Typ       | Standard                           | Was sie macht                                                                                                                                                                                 |
| --------------- | --------- | ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | boolean   | `true`                             | `true`: zeichnet den schwingenden Teil aus einer eigenen Modelldatei und lässt ihn beim Läuten schwingen. `false`: zeichnet die ganze Glocke aus den Modellen des Blockstates, ohne Animation |
| `sound`         | Soundname | `minecraft:block.note_block.bell`  | Wird beim Läuten gespielt. Leer läutet lautlos                                                                                                                                                |
| `resonateSound` | Soundname | `minecraft:block.note_block.chime` | Wird gespielt, wenn die Glocke nachklingt, weil Angreifer in der Nähe sind. Leer klingt lautlos nach                                                                                          |

**Sie hängt wie die Glocke des Spiels.** Auf einen Block gesetzt steht sie am Boden, in deine Blickrichtung gedreht; unter einem Block hängt sie von der Decke; an einer Wand hängt sie an dieser Wand, und zwischen zwei Wänden, wenn auch die Gegenseite fest ist. Sie fällt ab, sobald verschwindet, was sie hält, und eine Glocke zwischen zwei Wänden wird zur Glocke an einer Wand, wenn eine davon fehlt. Ihre Trefferbox folgt für jede der vier Arten der Vanilla-Glocke, `bounds` wird also nicht gelesen.

**Was sie läutet.** Die Seite des Glockenkörpers unterhalb des Balkens benutzen: bei einer Bodenglocke die beiden Flächen, über die ihr Balken läuft, bei einer Wandglocke die beiden Flächen neben der Wand, bei einer Deckenglocke jede Seite. Oben, unten und alles oberhalb des Körpers bewirkt nichts. Ein Redstone-Signal läutet sie einmal beim Einschalten, und ein Pfeil, ein Schneeball oder jedes andere Geschoss läutet sie, wenn es eine Seite trifft, an der es auch eine Hand könnte. Der Körper schwingt zweieinhalb Sekunden lang von der getroffenen Seite weg; bei Redstone schwingt er entlang ihrer Ausrichtung.

**Was ein Läuten bewirkt.** Dorfbewohner im Umkreis von 32 Blöcken hören sie und laufen nach Hause, wo sie sich fünfzehn Sekunden lang verstecken, genau wie bei der Glocke des Spiels. Ist ein Angreifer im Umkreis von 32 Blöcken, klingt die Glocke eine Viertelsekunde nach dem Läuten nach, und zwei Sekunden später leuchtet jeder Angreifer im Umkreis von 48 Blöcken drei Sekunden lang, mit farbigen Partikeln neben der Glocke auf der Seite, auf der er steht. Ein Angreifer ist alles, was ein [Raid](08-game-modes.md#raids) geschickt hat, dazu die Illager und Hexen des Spiels. Eine Glocke dieses Typs ist für jeden Raid eine Dorfglocke: Sie läutet bei jeder eintreffenden Welle, ohne im `bell` des Raids genannt zu sein.

**Die Modelle.** Eine Glocke wird nach `attachment` und `facing` geschlüsselt, sechzehn Zustände insgesamt, und `powered` bleibt aus den Schlüsseln heraus. Mit `swing` auf `true` zeichnen diese Modelle nur das Gestell, und der schwingende Teil ist eine eigene Modelldatei, `<namespace>:block/<name>_body`: Der Mod lädt sie über genau diesen Pfad und der Renderer zeichnet sie, der Name ist also nicht frei wählbar, und im Blockstate taucht sie nie auf. Sie wird im Blockraum dort modelliert, wo der Körper hängt, und kippt um den Punkt einen halben Block innen und einen dreiviertel Block hoch, wie die von Vanilla. Mit `swing` auf `false` gibt es keine Körperdatei, und die sechzehn Gestellmodelle zeichnen die ganze Glocke. Das für die Hand geschriebene Item-Modell zeichnet Gestell und Körper zusammen, die Glocke ist in der Hand also ganz zu sehen; liefere `models/item/<name>.json`, um sie anders zu zeichnen.

**Das Schwingen zeichnet der Client.** Ein Läuten erreicht die Spieler als Blockereignis, ein dedizierter Server lässt die Glocke also für alle schwingen, die diesen Mod haben, und ein Spieler ohne sie hört die Glocke nur. Sounds, Nachklingen und Leuchten laufen alle auf dem Server.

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
    "deny": ["minecraft:the_nether"],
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
  "variants": { "portway": { "hardness": 5.0, "resistance": 30 } }
}
```

| Einstellung        | Typ                      | Standard                          | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------ | ------------------------ | --------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | Soundname                | `minecraft:block.beacon.activate` | Wird am Wegportal gespielt, wenn ein Spieler es in seine Liste einträgt. Leer spielt nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `travelSound`      | Soundname                | `minecraft:block.portal.travel`   | Wird an beiden Enden gespielt, wenn ein Spieler reist. Leer spielt nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `names`            | Liste von Texten         | leer                              | Namen für platzierte Wegportale. Jedes nimmt anhand seiner Position einen Namen aus der Liste, jedes Mal denselben, es sei denn, es wurde anders benannt. Bei einem Eintrag heißen alle gleich                                                                                                                                                                                                                                                                                                                                                                       |
| `allow`            | Liste von Dimensions-IDs | leer                              | Die einzigen Dimensionen, in denen dieses Wegportal funktioniert und deren Wegportale es auflistet. Leer erlaubt jede Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `deny`             | Liste von Dimensions-IDs | leer                              | Dimensionen, in denen dieses Wegportal nicht funktioniert und deren Wegportale es nicht auflistet. Hat Vorrang vor `allow`                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `crossDimension`   | wahr oder falsch         | `true`                            | `true`: Das Menü listet Wegportale in jeder Dimension. `false`: Das Menü listet nur Wegportale in derselben Dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `gate`             | Tor-Name                 | leer                              | Ein [Tor](06-the-world-1.md#tore), das der Spieler geöffnet haben muss, um dieses Wegportal zu aktivieren, sein Menü zu öffnen und dorthin zu reisen. Ohne es erscheint das Ziel gesperrt. Gib allen Wegportalen eines Netzes dasselbe Tor, um das ganze Netz zu sperren. Leer verlangt keines                                                                                                                                                                                                                                                                       |
| `network`          | Text                     | leer                              | Die Gruppe, zu der dieses Wegportal gehört. Ein Wegportal listet nur Wegportale seines eigenen Netzes auf und reist nur zu ihnen, das Menü lässt alle anderen weg. Leer ist das gemeinsame Standardnetz                                                                                                                                                                                                                                                                                                                                                              |
| `global`           | wahr, falsch oder Text   | `false`                           | Bei `true` sieht jeder Spieler dieses Wegportal im Menü, ohne es aktiviert zu haben. Bei `"toggle"` behält es seinen eigenen `scope`, und der Spieler, der es gesetzt hat, oder ein Operator kann es über das Menü auf global und zurück schalten, siehe Umfang umschalten. Sonst sieht ein Spieler nur die, die er aktiviert hat                                                                                                                                                                                                                                    |
| `scope`            | Text                     | `player`                          | Wer die Ziele teilt: `player` führt pro Spieler eine Liste, `team` teilt, was ein Mitglied aktiviert, mit dem ganzen Team (ein Team ist eine Seite aus dem Ordner `<namespace>/teams` des Pakets; Spieler kommen dazu, indem sie in ihrem `players` stehen, mit `/rdplserver team join <Name>`, solange die Seite `joinable` nicht auf false setzt, mit `/rdplserver team join` allein zur kleinsten Seite mit `balance` oder durch die Ziehung von `picks`, siehe [Teams](08-game-modes.md#wer-beitritt)), `global` wie oben. Ohne Team gilt eine persönliche Liste |
| `tall`             | wahr oder falsch         | `false`                           | `true`: Zwei Blöcke hoch, wie eine Tür. `false`: Ein Block hoch. Siehe [Hoch und ausgerichtet](#hoch-und-ausgerichtet)                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `facing`           | wahr oder falsch         | `false`                           | `true`: Dreht sich zum Spieler, der es platziert, und Reisende kommen auf dieser Seite an. `false`: Es wird nicht zum Setzenden gedreht, und Reisende kommen nicht auf einer Seite an, zu der es zeigt. Siehe [Hoch und ausgerichtet](#hoch-und-ausgerichtet)                                                                                                                                                                                                                                                                                                        |
| `activateParticle` | Partikelname             | leer                              | Partikel, die am Wegportal erscheinen, wenn ein Spieler es in seine Liste einträgt, etwa `minecraft:portal`. Leer zeigt keine                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `travelParticle`   | Partikelname             | leer                              | Partikel dort, wo der Spieler abreist, und dort, wo er ankommt. Leer zeigt keine                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `carry`            | Objekt                   | keines                            | Was den Spieler begleitet. Siehe [Mitnehmen](#mitnehmen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `cost`             | Objekt                   | frei                              | Was eine Reise kostet, siehe die Tabellen darunter                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `menu`             | Objekt                   | siehe [Menü](#menü)               | Die Startreihenfolge des Reisemenüs und die Symbole seiner Knöpfe, siehe die Menütabelle unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

### Kosten

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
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

| Schlüssel   | Typ              | Standard | Was er macht                                                                                                                                            |
| ----------- | ---------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | ganze Zahl       | `0`      | Fester Preis jeder Reise                                                                                                                                |
| `perBlocks` | ganze Zahl       | `0`      | Addiert eins für jede angefangenen `perBlocks` Blöcke Entfernung. `0` addiert nichts. Bei einer Reise zwischen Dimensionen zählt die Entfernung als `0` |
| `dimension` | ganze Zahl       | `0`      | Wird addiert, wenn die Reise Dimensionen wechselt                                                                                                       |
| `max`       | ganze Zahl       | `0`      | Höchster Preis dieses Teils. `0` bedeutet keine Grenze                                                                                                  |
| `points`    | wahr oder falsch | `false`  | Nur bei `xp`. `true`: Der Preis gilt in Erfahrungspunkten. `false`: Der Preis gilt in Leveln                                                            |
| `id`        | Gegenstandsname  | leer     | Nur bei `item`. Registrierungsname des Gegenstands, mit dem bezahlt wird                                                                                |

**Wartezeit.** Das Warten beginnt, wenn der Spieler ankommt. Gespeichert wird auf dem Spieler die Spielzeit, ab der die nächste Reise erlaubt ist, deshalb übersteht es einen Neustart, und der Tooltip jedes Ziels zeigt die verbleibenden Sekunden. `/rdplserver portway cooldown` setzt oder löscht sie.

### Wegportal benutzen

**Benutzen.** Ein Rechtsklick auf ein Wegportal trägt das Ziel (Dimension und Position) in die eigene Liste des Spielers ein, die auf dem Spieler gespeichert wird. Ein bereits bekanntes Ziel wird gemeldet. Danach öffnet sich das Reisemenü. Hat der Spieler das `gate` des Wegportals nicht geöffnet, oder steht er in einer Dimension, die das Wegportal sperrt, wird er darauf hingewiesen und das Menü bleibt zu.

**Umfang umschalten.** Bei einem Wegportal mit `"global": "toggle"` schaltet der Umfang-Knopf unten im Menü dieses eine Wegportal zwischen seinem eigenen `scope` (`player` oder `team`) und global um. Den Knopf sehen nur der Spieler, der das Wegportal gesetzt hat, und Operatoren; ein Wegportal, das kein Spieler gesetzt hat, etwa eines aus der Welterzeugung, aus einer Strukturvorlage oder von `/setblock`, gehört allein den Operatoren. Der Server prüft jeden Klick. Das Umschalten ist kostenlos und hat keine Abklingzeit. Die Listen behalten, was sie gelernt haben, werden weder kopiert noch geleert, und das Zurückschalten entfernt das Wegportal aus der globalen Liste. Die Grenzen `allow`, `deny` und `crossDimension`, das `network`, das Tor und die Kosten gelten für das Ziel wie bisher. Die Wahl wird mit der Block-Entity des Wegportals gespeichert und nicht vom abgebauten Gegenstand mitgenommen. `"toggle"` wird bei einem Wegportal-Gegenstand und bei einem Wegportal, dessen `scope` schon `global` ist, mit einer Warnung ignoriert.

### Namen der Ziele

**Namen.** Ein Wegportal zeigt das Erste von diesen, das es hat: einen eigenen Namen, einen Namen aus `names` oder seine Dimension und Position. Einen eigenen Namen hat es, wenn der Gegenstand vor dem Platzieren im Amboss benannt wurde oder wenn eine Strukturvorlage oder `/setblock` seiner Block-Entity den Text `Name` mitgibt. Ein Name aus `names` wird nie gespeichert, daher benennt eine geänderte Liste bereits platzierte Wegportale um. Einen Dialog zum Umbenennen gibt es nicht.

**Platzhalter und Zwillinge.** Ein Name aus `names` darf `{biome}` enthalten, das zum Namen des Bioms wird, in dem das Wegportal steht, etwa `Dark Forest`. Teilen sich zwei Ziele im Menü eines Spielers einen Namen, zeigt jedes dahinter seine Position, etwa `Nordtor (12, 64, -30)`, und bei verschiedenen Dimensionen auch die Dimension.

### Menü

**Das Menü.** Es listet die Ziele des Spielers, die eigenen, globalen und Team-Ziele als eine Liste, in der Reihenfolge, die der Spieler mit dem Sortierknopf gewählt hat: nach Nähe (zuerst die aktuelle Dimension, das nächste zuerst, dann die anderen Dimensionen nach ID), nach Name von A bis Z (unbenannte Ziele zuletzt, nach Position) oder nach neuestem Fund (vor dieser Version gefundene Ziele zuletzt). Ziele, die `allow`, `deny` oder `crossDimension` ausschließen, fehlen, ebenso Ziele eines anderen `network`. Ein Ziel, dessen `gate` oder dessen Dimension ein [Tor](06-the-world-1.md#tore) verschließt, das der Spieler nicht geöffnet hat, erscheint als Barriere mit dem Vermerk gesperrt, und die Auswahl liefert die Absage. Der Tooltip jedes Ziels nennt, was die Reise diesen Spieler kosten würde, und die verbleibenden Sekunden der Wartezeit.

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
| `crossDimension` | wahr oder falsch | `true`   | `true`: Die mitgenommenen Dinge folgen dem Spieler in eine andere Dimension. `false`: Zwischen Dimensionen wird nichts mitgenommen                  |

Jede Reise lässt den Spieler absteigen, und alles andere, was auf ihm reitet, bleibt zurück.

### Hoch und ausgerichtet

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall` macht das Wegportal zwei Blöcke hoch, wie eine Tür. Zum Platzieren braucht es Platz darüber, beide Hälften werden gesetzt, und wer eine davon abbaut, entfernt beide und lässt ein einziges Wegportal fallen. Das Ziel ist die untere Hälfte, und die obere zu benutzen ist dasselbe wie die untere. `facing` dreht es zum Spieler, der es platziert, dreht und spiegelt es mit einer Strukturvorlage mit und lässt Reisende auf der Seite ankommen, zu der es zeigt, mit Blick in dessen Richtung.

Der Blockstate ist über `facing` (`north`, `east`, `south`, `west`) verschlüsselt, wo er sich ausrichtet, und über `half` (`lower`, `upper`), wo er hoch ist, in dieser Reihenfolge verbunden, etwa `facing=north,half=lower`. RDPL schreibt diesen Blockstate für dich, wenn das Pack keinen hat. Eine Strukturvorlage enthält beide Hälften eines hohen Wegportals, genau wie bei einer Tür. Liefert ein Pack einen eigenen Blockstate für ein hohes Wegportal, muss es für den Gegenstand auch `models/item/<name>.json` mitliefern, denn RDPL leitet aus dem Blockstate eines Packs kein Gegenstandsmodell ab.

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

Einen Block oder ein Item zu definieren registriert es. Wie es *aussieht*, ist ein Satz Asset-Dateien in denselben Ordnern und demselben Format, die das Spiel nutzt, unter deinem eigenen Namespace, und auf dieser Version werden die meisten davon für dich geschrieben.

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**Liefere eine Textur, und der Rest wird erzeugt.** Für jeden Block, dessen Blockstate das Pack nicht mitbringt, schreibt der Mod den Blockstate und die Modelle, die der Typ braucht, mit Verweis auf `textures/block/<name>.png`, wobei `<name>` der Schlüssel der Variante ist, und für jedes Item ohne `models/item/<name>.json` ein Item-Modell mit Verweis auf `textures/item/<name>.png`. Ein Block, der weder eine Textur noch ein eigenes Modell hat, leiht sich das Aussehen von `modelBlock`, standardmäßig Stein, sodass nie etwas als lila-schwarzes Quadrat gezeichnet wird. Liefere einen eigenen `blockstates/<name>.json`, und der Mod erzeugt für diesen Block nichts und nimmt deinen; dasselbe gilt für `models/item/<name>.json`.

| Typ                                                           | Texturdateien, nach denen er sucht                                                                    | Erzeugt aus                                                                                                                                                                                                                                  |
| ------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`, `ore`, `falling`, `portway`                          | `<name>`, dazu `<name>_top` und `<name>_bottom` für Ober- und Unterseite, wenn das Pack sie mitbringt | `cube_all`, oder `cube_bottom_top`, wenn eine Ober- oder Unterseitentextur da ist                                                                                                                                                            |
| `flower`, `sapling`, `cane`, `leaves`, `container` ohne Truhe | `<name>`                                                                                              | `cube_all`, `cross` oder `leaves`                                                                                                                                                                                                            |
| `log`, `pillar`                                               | `<name>` für die Seite, `<name>_top` für die Enden                                                    | `cube_column`                                                                                                                                                                                                                                |
| `carpet`                                                      | `<name>`                                                                                              | das `carpet` des Spiels, mit der Textur als `wool`, nie ein ganzer Würfel                                                                                                                                                                    |
| `slab`                                                        | `<name>`                                                                                              | `slab`, `slab_top` und ein `cube_all` für die Doppelstufe                                                                                                                                                                                    |
| `stairs`                                                      | `<name>`                                                                                              | `stairs`, `inner_stairs`, `outer_stairs`, alle vierzig Zustände ausgeschrieben                                                                                                                                                               |
| `fence`                                                       | `<name>`                                                                                              | `fence_post` und `fence_side` als Multipart, und `fence_inventory` für die Hand                                                                                                                                                              |
| `wall`                                                        | `<name>`                                                                                              | die Mauer-Vorlagen für Pfosten und Seite als Multipart, und `wall_inventory` für die Hand                                                                                                                                                    |
| `pane`                                                        | `<name>` für die Scheibe, `<name>_top` für die Kante                                                  | die fünf Glasscheiben-Vorlagen als Multipart                                                                                                                                                                                                 |
| `door`                                                        | `<name>_top` und `<name>_bottom`, oder `<name>` für beide                                             | die acht Türmodelle und ihre zweiunddreißig Zustände                                                                                                                                                                                         |
| `trapdoor`                                                    | `<name>`                                                                                              | die drei drehbaren Falltürmodelle                                                                                                                                                                                                            |
| `fence_gate`                                                  | `<name>`                                                                                              | die vier Tormodelle, geschlossen und offen, in einer Mauer und außerhalb                                                                                                                                                                     |
| `ladder`, `vine`, `torch`                                     | `<name>`                                                                                              | die eigene Vorlage des Spiels für jeden                                                                                                                                                                                                      |
| `bell`                                                        | `<name>`                                                                                              | die Glockengestelle des Spiels als `<name>_floor`, `<name>_ceiling`, `<name>_wall` und `<name>_between_walls`, das `pack_bell_body` des Mods als `<name>_body`, und darüber ein Blockstate mit sechzehn `attachment`- und `facing`-Zuständen |
| `crop`                                                        | `<name>_stage0` bis `<name>_stage<maxAge>`, oder `<name>` für alle                                    | ein `crop`-Modell pro Stufe, `age=0` bis `7` darauf abgebildet                                                                                                                                                                               |
| `crop` mit `tall`                                             | je Teil `<name>_part<n>_stage0` bis `<name>_part<n>_stage7`, oder die Texturen der Basis              | ein `crop`-Modell pro Alter auf jedem Teilblock, `age=0` bis `7` darauf abgebildet                                                                                                                                                           |
| `flower` mit `tall`                                           | `<name>_part<n>`, oder die Textur der Basis                                                           | ein `cross`-Modell auf jedem Teilblock                                                                                                                                                                                                       |
| `portal`                                                      | `<name>`, oder die des Netherportals                                                                  | `cube_all` für einen `fullCube`-Block, wie ein Portalblock in 1.12.2; drei Portalplatten, eine je Achse, für einen ohne, etwa das Rahmenportal einer Dimension                                                                               |
| `banner`                                                      | sein eigenes Blatt, siehe [Banner](#banner)                                                           | das Bannermodell des Spiels                                                                                                                                                                                                                  |
| `container` mit `chestModel`                                  | das in `chestModel` genannte Truhenblatt                                                              | das `pack_chest`-Modell des Mods                                                                                                                                                                                                             |

Jede Textur wird unter `textures/block/` gesucht, und der Name ist der Schlüssel der Variante, ein als `ruby_ore` registrierter Block will also `textures/block/ruby_ore.png`, und sonst muss nichts geschrieben werden. Ein Block, dessen Item flach gezeichnet wird, eine Tür, eine Leiter, eine Fackel, ein Setzling, eine Blume, ein Zuckerrohr, eine Ranke oder eine Scheibe, nimmt für die Hand `textures/item/<name>.png`, wenn es sie gibt, und seine Blocktextur, wenn nicht.

**Items** nehmen `textures/item/<name>.png` und ein erzeugtes `item/generated`-Modell, oder `item/handheld` für ein Werkzeug. Liefere `models/item/<name>.json`, um es anders zu zeichnen.

**Flüssigkeiten** brauchen überhaupt kein Modell; es wird aus den Texturen `still` und `flow` erzeugt.

**Ein Block mit mehreren Varianten ist mehrere Blöcke.** Jeder Schlüssel unter `variants` wird für sich registriert, jeder hat also seinen eigenen Blockstate, seine eigenen Modelle und seine eigenen Texturen, nach dem Schlüssel benannt. Es gibt keinen geteilten Blockstate mit einer `blocks`-Eigenschaft, und nichts in einem Blockstate muss sagen, welche Variante es ist: `blockstates/ruby_ore.json` gehört dem Rubinerz, und `blockstates/deep_ruby_ore.json` dem tiefen.

### Selbst schreiben

*modelle, blockstates und texturen*

Alles Erzeugte lässt sich ersetzen. Ein Blockstate, den das Pack mitbringt, wird so genommen, wie er ist, im eigenen Format des Spiels: die Vanilla-`variants`, geschlüsselt nach den Eigenschaften des Blocks, oder `multipart`. Die Eigenschaften sind die des Spiels für jeden Typ: `axis` an einem Stamm, `type` an einer Stufe, `facing`, `half` und `shape` an Treppen, `facing`, `half`, `hinge` und `open` an einer Tür, `facing`, `half` und `open` an einer Falltür, `facing`, `in_wall` und `open` an einem Tor, `age` an einer Feldfrucht und einem Zuckerrohr, `stage` an einem Setzling, `north`, `east`, `south`, `west` an einem Zaun oder einer Scheibe mit `up` dazu an einer Mauer und einer Ranke, `rotation` an einem stehenden Banner und `facing` an einem Wandbanner, `axis` an einem Portal, `facing` an einem Portway, der `facing` setzt, und `half` an einem, der `tall` setzt, `attachment` und `facing` an einer Glocke, deren `powered` aus den Schlüsseln herausbleibt. Ein `basic`-, `ore`-, `falling`-, `leaves`-, `flower`- oder `container`-Block oder ein Portway, der keins von beidem setzt, hat einen Zustand, geschlüsselt `""`.

Zeig mit den Modellen auf die Eltern, die Texturen annehmen, nicht auf die fertigen Vanilla-Modelle: `cube_all` nimmt ein `all`; `cube_column` ein `end` und eine `side`; `cross` ein `cross`; die Treppeneltern `bottom`, `top` und `side`; `fence_post` und `fence_side` eine `texture`; `template_wall_post` und `template_wall_side` eine `wall`; die Glasscheiben-Vorlagen eine `pane` und eine `edge`; die Türeltern ein `top` und ein `bottom`; `template_orientable_trapdoor_*` und `template_fence_gate*` eine `texture`; `template_torch` eine `torch`; `crop` eine `crop`; `vine` und `ladder` ihren eigenen Namen. Ein Modell, das ein fertiges Vanilla-Modell wie `oak_door_bottom_left` nennt, erbt Vanillas Texturen mit, was auch immer der Blockstate sagt.

### Banner

*modelle, blockstates und texturen*

Das Banner ist der einzige Typ, bei dem die Form des Blocks und die Form des Modells auseinandergehen, deshalb sei es hier vollständig aufgeschrieben.

**Es registriert zwei Blöcke.** Eine Definition liefert dir das stehende Banner unter deinem eigenen Namen und einen zweiten Block namens `<name>_wall` für das hängende. Beide brauchen einen Blockstate; ein Item bekommt nur das stehende, und dieses Item entscheidet, welchen der beiden es setzt: das stehende, wenn du oben auf einen Block klickst, das hängende, wenn du auf eine Seite klickst. Den Wandblock setzt du nie selbst, und ein eigenes Item braucht er nicht.

**Das stehende dreht sich in Sechzehnteln.** Seine Eigenschaft heißt `rotation` und läuft von `0` bis `15`, denn ein Banner dreht sich in Sechzehnteln statt in Vierteln. Das `y` eines Blockstates nimmt nur 0, 90, 180 und 270 an, deshalb zeigt jede Drehung auf ein kleines eigenes Modell, das dein Bannermodell als Elternmodell nimmt und es mit einem `transform` dreht:

```json
{
  "variants": {
    "rotation=0": { "model": "mypack:block/my_banner_rotation_0" },
    "rotation=1": { "model": "mypack:block/my_banner_rotation_1" }
  }
}
```

```json
{
  "parent": "mypack:block/my_banner",
  "transform": { "rotation": { "y": -22.5 }, "origin": "center" }
}
```

…und so weiter bis `15`, jeder Eintrag `-22.5` Grad weiter herum. Das Vorzeichen entspricht den spieleigenen Bannern, die sich um minus die Drehung drehen. Bau das Modell nach Süden zeigend, denn dort landet ein Banner, das ein nach Süden blickender Spieler setzt. Der Wandblock ist ein ganz gewöhnlicher Blockstate mit den üblichen vier `facing`-Einträgen bei 0, 90, 180 und 270, denn an ihm dreht sich nichts in Bruchteilen. Der Forge-Blockstate eines 1.12.2-Packs wird beim Umwandeln des Packs genau hierzu.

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

**Ohne Blockstate wird es aus einem Blatt gezeichnet.** Ein Banner, zu dem sein Pack keinen Blockstate mitbringt, bekommt einen erzeugten, und der Banner-Renderer des Spiels zeichnet es in der Form des Vanilla-Banners aus dem Blatt unter `textures/entity/banner/<name>.png`, das aufgebaut ist wie das des Vanilla-Banners. Das kommt in dieser Version hinzu; der stehende und der Wandblock entscheiden es jeweils an ihrem eigenen Blockstate.

**Farben und Muster gibt es daran nicht.** Ein Pack-Banner trägt keine Liste von Lagen, wie Vanilla-Banner sie führen. Das Muster ist die Textur, so wie das Aussehen einer Tür ihre Textur ist, und eine Definition ist ein Banner. Es zu färben und Muster darauf zu stapeln liegt außerhalb dessen, was ein Pack erreichen kann.

**Es nimmt das `material`, das du ihm gibst.** Ein steinernes Banner wird mit der Spitzhacke abgebaut, wie es der Stein verlangt, für den es sich ausgibt.

### Texturen als Pixelkarte

*modelle, blockstates und texturen*

Eine Textur darf eine JSON-Datei statt einer PNG sein. Leg sie dorthin, wo die PNG gelandet wäre, und häng `.json` an den ganzen Namen: `textures/block/panel.png.json` beantwortet dann jede Anfrage nach `textures/block/panel.png`. Sonst ändert sich nichts: Modelle zeigen weiter auf `mypack:block/panel`, Atlas, Mipmaps und eine Animations-`.mcmeta` funktionieren wie gehabt, denn was das Spiel bekommt, ist nach wie vor eine PNG. Das Beispielpack liefert nicht eine einzige PNG; jede Textur darin ist eine Karte. Komprimierte Schichten sind Pixelkarten, die RDPL im Speicher aus der Basistextur erzeugt; eine PNG im Pack am Texturpfad der Schicht ersetzt die erzeugte.

```json
{
  "extends": "mypack:textures/block/panel_template",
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
| `size`    | ja, oder geerbt | `breitexhöhe`              |          | Wie viele Pixel quer und hinunter                                                      |
| `rows`    | ja, oder geerbt | Liste von Text             |          | Ein Text je Pixelzeile, ein Zeichen je Pixel, von oben nach unten                      |
| `palette` | ja, oder geerbt | Objekt                     |          | Ein Zeichen zu einer Farbe, `#RRGGBB` oder `#AARRGGBB`                                 |
| `extends` | nein            | eine andere Pixelkarte     |          | Die Karte, von der diese ausgeht                                                       |
| `tint`    | nein            | Objekt mit `from` und `to` |          | Färbt alles Geerbte entlang einer Rampe zwischen zwei Farben um                        |
| `notes`   | nein            | Objekt                     |          | Ein Zeichen zu einer Zeile, die sagt, wofür es da ist; wird vererbt und nie gezeichnet |

**Es gibt keinen Namen anzugeben.** Der Pfad der Datei ist ihr Name, genau wie bei einer PNG: Eine Karte unter `assets/mypack/textures/block/panel.png.json` heißt im Modell `mypack:block/panel`, eine unter `assets/mypack/textures/item/gem.png.json` heißt im Item-Modell `mypack:item/gem`. Nichts zeigt eigens auf eine Pixelkarte; ein Block oder ein Item nennt seine Textur wie eh und je und erfährt nie, welche von beiden es bekommen hat. Damit bleiben Block- und Item-Ordner auch getrennt wie bei PNGs: `textures/block/gem.png.json` und `textures/item/gem.png.json` sind zwei verschiedene Texturen und werden als zwei verschiedene Dateien zwischengespeichert.

**Jede Größe, die du willst**, bis 4096 je Seite, und die beiden Seiten müssen nicht gleich sein. `16x16` ist eine gewöhnliche Blockfläche, `16x32` der hohe Streifen, wie ihn eine Türhälfte oder eine Animation braucht. Die Größe wird geprüft und nicht erraten: Gib eine Zeile je Pixelzeile und ein Zeichen je Pixel quer, sonst wird die Karte abgelehnt und das Log nennt die Zeile und was es vorgefunden hat. Ein Zeichen ohne Farbe in der Palette bleibt frei, `.` oder ein Leerzeichen ist also ein Loch.

**Vorlagen sind der eigentliche Sinn.** `extends` nennt eine andere Pixelkarte, als `namespace:pfad` oder als bloßer Pfad im selben Pack, und die erbende Datei übernimmt deren `size`, `rows` und `palette`. Was sie selbst nennt, gewinnt, und sie muss nicht alles nennen, eine ganze Variante kann also aus einer Handvoll Farben bestehen:

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

Das ist eine vollständige zweite Textur: dieselbe Form in Purpur, und wird die Form in der Vorlage je neu gezeichnet, ziehen alle Varianten mit. Eine Variante darf stattdessen eigene `rows` mitbringen und die Palette der Vorlage behalten, andersherum also: dieselben Farben in einem anderen Muster. Die Vererbung geht bis zu acht Stufen tief, eine Schleife wird erkannt und gemeldet, und eine Karte, die eine Vorlage nennt, die es nicht gibt, wird gemeldet statt leer gezeichnet.

**Welche von zwei Texturen die Vorlage ist**, entscheidet sich daran, welche mehr Unterschiede festhält, nicht daran, welche zuerst gezeichnet wurde. Eine Variante gibt jedem Zeichen eine Farbe, also wird jedes Pixel, das die Vorlage gleich benennt, in der Variante auch gleich. Ein Erz auf Stein kann die `rows` des Steins deshalb nicht erben: Der Stein nennt die Sprenkelstellen schlicht Stein, und nichts, was eine Variante schreiben kann, spaltet ein Zeichen in zwei. Andersherum geht es auf. Nimm das Erz als Vorlage, dann haben Steintöne und Erztöne je eigene Zeichen, und ein zweites Erz sind vier Farben:

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Eine Variante, die wirklich ein anderes Muster will, bringt wie oben eigene `rows` mit und erbt dann nur noch die Palette. Das lohnt, wenn es auf die Farben ankommt und die Form nebensächlich ist; kommt es auf die Form an, gehört die Form in die Vorlage und die Varianten nennen Farben.

**Eine Vorlage muss gar keine Textur sein.** Eine Karte wird dem Spiel nur gereicht, wenn ihr Pfad auf `.png` endet. Eine Vorlage unter `textures/block/ore_template.json` ist für das Spiel also unsichtbar und nur zum Erben da, während eine unter `textures/block/ore_template.png.json` auch Anfragen nach `ore_template.png` beantworten würde. Benenne eine geteilte Form ohne das `.png`, dann kann sie niemand versehentlich anfordern.

**Eine Vorlage darf auch ein echtes Bild sein.** Zeigt `extends` auf eine PNG, die irgendein Pack oder das Spiel selbst liefert, ändert die Palette ihre Bedeutung: Die Schlüssel sind dann die Farben, die im Bild schon stecken, die Werte die Farben, die an ihre Stelle treten. Nichts wird abgepaust und keine `rows` werden geschrieben, ein Pack kann eine Vanilla- oder Mod-Textur also an Ort und Stelle umfärben:

```json
{
  "extends": "minecraft:textures/block/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

Das ist ein Rubinerz in Vanillas eigenem Stein: Die vier Sprenkeltöne werden getauscht, jedes andere Pixel bleibt, wie es war. Eine Farbe, die das Bild nicht enthält, passt schlicht nie, und die Größe kommt aus dem Bild, sofern du keine nennst, dann muss sie übereinstimmen.

`extends` bevorzugt eine Pixelkarte: Es sucht zuerst die Karte unter diesem Pfad und weicht erst auf das Bild aus, wenn kein Pack eine liefert. Ein Name, der weder das eine noch das andere ist, wird gemeldet statt leer gezeichnet. Auf einem Bild aufzubauen ist Client-Arbeit, denn dabei werden die Ressourcen des Spiels gelesen, ein dedizierter Server tut es also nie.

**Eine Vorlage lässt sich auch einfärben, statt sie umzumalen.** `tint` nennt zwei Farben und färbt alles, was die Karte erbt, entlang der Rampe zwischen ihnen um. Die Helligkeit jeder geerbten Farbe ist ihr Platz auf dieser Rampe: Schwarz landet auf `from`, Weiß auf `to`, und jeder Ton dazwischen wird anteilig gemischt. Die Transparenz bleibt unangetastet. Damit sind eine graue Vorlage und zwei Farben eine vollständige Variante:

```json
{
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` darf fehlen, dann ist es Schwarz und der Tint wird zur gewöhnlichen Multiplikation, also zu dem, was ein `tintindex` beim Zeichnen tut. Der Unterschied: Dieser hier wird einmal in die PNG gezeichnet und zwischengespeichert, kostet also pro Bild nichts und erreicht auch eine Textur, die sonst niemand einfärbt. Dafür kann er einem Biom nicht folgen, wie `grass` oder `foliage` es können.

Die Vorlage bleibt eine gewöhnliche Karte: Öffne sie, sieh sie dir an, sie zeichnet sich als das Grau, das sie ist. Beide Farben nehmen `#RRGGBB`, `#AARRGGBB` oder ein vorangestelltes `0x`, und ein Wert, der nichts davon ist, lässt die Karte lieber ungezeichnet, als sie falsch zu färben. Ein Tint wird vererbt wie alles andere, und der erste die Kette hinunter gewinnt, der eigene Tint einer Variante schlägt also den der Vorlage. Auf einer Bildvorlage wirkt er ebenfalls, dort nach den Farbtauschen der Palette.

**Ein Tint ist eine Rampe zwischen zwei Farben** und taugt darum nur für eine Textur, deren Töne auf einer solchen liegen. Eine Form mit zwei zusammenhanglosen Bereichen, der Stein eines Erzes gegen seine Sprenkel, ist das nicht und will stattdessen ihre Palette ausgeschrieben.

**Zu wissen, was die Zeichen einer Vorlage bedeuten**, ist beim Erben das Unangenehme, und genau dafür ist der `notes`-Block oben da: ein Zeichen zu einer kurzen Zeile, vererbt wie die Palette und nie gezeichnet. Beschrifte die Zeichen einer Vorlage, und wer sie erbt, weiß, welche er überschreiben muss.

`/rdpl pixelmap <namespace:pfad>` berichtet dann, was eine Karte tatsächlich geworden ist, und das ist der verlässliche Weg, eine Variante zu schreiben, ohne jede Datei die Kette hinauf zu öffnen:

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Jedes Zeichen steht da mit seiner Farbe, wie viele Pixel es abdeckt, welche Datei der Kette es gesetzt hat und wofür diese Datei es hält. Der Pfad darf kurz angegeben werden, `mypack:block/panel`, oder vollständig. Ein Zeichen mit 0 Pixeln ist eines, das die Palette nennt und die Zeilen nie benutzen, meist ein Tippfehler in einer Zeile.

**Gezeichnete Bilder bleiben auf der Platte**, in `rdploader/pixelmap-cache`, in je einem Ordner pro Namespace und benannt nach der Textur mit einem Hash ihrer Quelle am Ende. Der Hash umfasst die ganze Kette, die Karte selbst und jede Vorlage darüber, das Bearbeiten einer Vorlage ändert also den Stempel jeder erbenden Variante, und alle werden neu gezeichnet. Wird eine Karte neu gezeichnet, werden ihre älteren Dateien weggeräumt.

Der Ordner wird außerdem bei jedem Durchsuchen der Packs durchgegangen, und jedes Bild, dessen Karte kein Pack mehr liefert, wird gelöscht, samt jedem leer gebliebenen Ordner. Benenn eine Textur um, lass ein Pack weg, lösch eine Karte, ihr Bild geht mit, statt für immer liegen zu bleiben. Den ganzen Ordner zu löschen kostet nichts außer der Zeit, sie erneut zu zeichnen, und beim Suchen nach Packs wird er übersprungen, also nie für ein Pack gehalten.

Eine PNG gewinnt immer. Gibt es sowohl `panel.png` als auch `panel.png.json`, wird die PNG ausgeliefert und die Karte nie gezeichnet; eine erzeugte Textur lässt sich später also durch eine gemalte ersetzen, ohne irgendetwas anzufassen, das darauf zeigt.

**Niemand muss diese Dateien von Hand schreiben.** Das Repository liefert in `pixelmap/` Skripte für den ganzen Weg hin und zurück: `png_to_pixelmap.py` macht aus einer PNG eine Karte, `convert_pack.py` erledigt das für jede Textur eines Packs, und `verify_pack.py` zeichnet die Karten eines umgewandelten Packs und vergleicht sie mit den PNGs, aus denen sie stammen, damit man einer Umwandlung trauen kann, bevor man die Originale beiseitelegt.

### Fallen, die man kennen sollte

*modelle, blockstates und texturen*

**Ein Modell, das ein fertiges Vanilla-Modell nennt, erbt auch Vanillas Texturen.** `torch`, `ladder`, `oak_door_bottom_left` und `wheat_stage0` bringen alle ihre eigenen Texturen mit, ein Modell, das auf eines davon zeigt, bekommt also Vanillas Aussehen, ganz gleich, was du daneben schreibst. Eltern-Modelle wie `cube_all`, `cross` und `crop` nehmen ihre Texturen aus dem Modell, das sie nennt, und verhalten sich wie erwartet, ebenso die Vorlagen für Tür, Falltür und Tor.

**Namen kommen aus der Sprachdatei.** Ein Block oder Item zeigt seinen rohen Schlüssel, bis `lang/en_us.json` ihm einen gibt, und die Schlüssel sind die des Spiels: `block.mypack.ruby_ore` für einen Block und das Item, das ihn setzt, `item.mypack.ruby` für ein Item, `itemGroup.mypack.tab` für einen Kreativtab, `fluid_type.mypack.molten_ruby` und `fluid.mypack.molten_ruby` für eine Flüssigkeit, `effect.mypack.ruby_sight` für einen Trankeffekt, `entity.mypack.angry_cow` für eine Entity-Variante, `biome.mypack.ruby_forest` für ein Biom. Ein Name je Ding; nichts auf dieser Version will einen Schlüssel doppelt.

## Damit Vanilla deinen Block richtig behandelt

*blöcke und items*

Vanilla erkennt seine eigenen Blöcke an einem Dutzend Stellen an ihrer Identität, deshalb funktioniert ein Pack-Block, der offensichtlich funktionieren sollte, oft nicht. Zwei Schlüssel decken das ab.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`** listet die Pflanzentypen auf, die dein Block unterstützt, damit Setzlinge, Feldfrüchte und Blumen darauf gepflanzt werden können: `plains`, `desert`, `beach`, `cave`, `water`, `nether` und `crop`. **1.21.1** kennt gar keine Pflanzentypen; dort übernimmt `bush` in `behavesAs`, was `plains` getan hat, über den Rest entscheidet die eigene Bodenliste einer Pflanze, und der Schlüssel wird gelesen und ignoriert.

**`behavesAs`** lässt Vanilla deinen Block wie einen der eigenen behandeln:

| Wert      | Was er macht                                                                                                                   |
| --------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `till`    | Eine Hacke macht Ackerboden daraus, oder das, was `hoeTillsInto` in der Config nennt                                           |
| `path`    | Eine Schaufel macht einen Trampelpfad daraus, oder das, was `shovelPathBecomes` nennt                                          |
| `bush`    | Blumen, Gras und Setzlinge lassen sich darauf pflanzen und bleiben stehen, wie auf Erde. Dasselbe wie `plains` in `plantTypes` |
| `animals` | Tiere spawnen darauf im Hellen, wie auf Gras                                                                                   |

### Schutz vor Spawns und Wetter

Ein Block kann Mobs um sich herum am Spawnen hindern, das Wetter vom Boden um sich herum fernhalten, oder beides.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`** stoppt natürliche Spawns in einem Würfel um den Block, `radius` Blöcke in jede Richtung, auch nach oben und unten. Spawner, Spawn-Eier, Befehle und Zucht funktionieren weiter. Es wirkt, sobald der Block platziert ist, und endet, wenn er abgebaut wird.

| Schlüssel  | Wert                              | Standard  | Was es tut                                                                                                                                             |
| ---------- | --------------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `radius`   | 1 bis 128                         | 32        | Wie weit der Block reicht                                                                                                                              |
| `mobs`     | `hostile`, `passive`, `all`       | `hostile` | Welche Mobs gestoppt werden: Monster, alles andere, oder beides                                                                                        |
| `entities` | Liste von Entity-IDs oder `#tags` | keine     | Stoppt nur diese, weiterhin innerhalb von `mobs`. Ein `#tag` stoppt jede Entity in diesem Tag. Eine unbekannte ID wird im Log vermerkt und ausgelassen |

**`blocksWeather`** hält Regen und Schnee von jeder Spalte innerhalb von `radius` Blöcken seitlich fern, in jeder Höhe. Dort setzt sich kein Schnee ab, auch nicht der saisonale, Wasser gefriert nicht, Kessel füllen sich nicht und Blitze schlagen nicht ein. Spieler mit RDPL sehen dort keinen fallenden Regen oder Schnee und hören keinen Regen. Schnee, der bereits am Boden liegt, schmilzt weiterhin. Eine Dimension mit eigenem Wetter-Renderer zeichnet dort trotzdem ihren Regen.

| Schlüssel | Wert      | Standard | Was es tut                          |
| --------- | --------- | -------- | ----------------------------------- |
| `radius`  | 1 bis 128 | 32       | Wie viele Blöcke seitlich es reicht |

## Items

*blöcke und items*

`<namespace>/items/*.json`

Jeder Schlüssel in `variants` ist ein Item, registriert unter dem Namespace des Packs, eine Datei mit `ruby_apple` und `dried_ruby_apple` registriert also `mypack:ruby_apple` und `mypack:dried_ruby_apple`; der Name der Datei selbst ist nur eine Gruppierung. Das Modell jedes Items wird aus `textures/item/<name>.png` erzeugt, sofern das Pack keine `models/item/<name>.json` mitbringt.

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht. Ein Schlüssel, der für einen Typ vermerkt ist, wird nur von diesem Typ gelesen.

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
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "attackReach": 3.0,
  "sweep": { "shape": "box", "damage": 0.5 },
  "combo": { "window": 30, "steps": [ { "damage": 1.0 }, { "damage": 2.0 } ] },
  "fireSeconds": 5,
  "finisher": { "targets": ["minecraft:skeleton"], "damage": 20.0 },
  "curioSlot": "ring",
  "wornEffects": [ { "potion": "minecraft:speed", "amplifier": 1 } ],
  "wornAttributes": [ { "attribute": "maxHealth", "amount": 10.0, "operation": 0 } ],
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "tags": ["forge:foods"],
      "potion": "minecraft:speed,600,1"
    },
    "dried_ruby_apple": { "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Item-Typen

*items*

| Typ             | Was du bekommst                                                                                                                           |
| --------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`         | Ein einfaches Item. Wird genommen, wenn `type` fehlt                                                                                      |
| `food`          | Wird gegessen, mit Hunger und Sättigung                                                                                                   |
| `drink`         | Wird getrunken statt gegessen und lässt ein leeres Behältnis zurück                                                                       |
| `tool`          | Spitzhacke, Axt, Schaufel, Hacke oder Schwert aus einem Material                                                                          |
| `armor`         | Helm, Brustpanzer, Beinschutz oder Stiefel aus einem Material                                                                             |
| `seed`          | Pflanzt eine deiner Feldfrüchte                                                                                                           |
| `potion`        | Wendet beim Benutzen deine Trankeffekte an                                                                                                |
| `potion_bottle` | Fasst deine Trankarten und zeigt sie in einem Kreativtab                                                                                  |
| `portway`       | Reist zu einem Wegportal: öffnet das Menü aller Ziele oder geht zu dem, an das er gebunden ist. Siehe [Wegportale](#wegportale)           |
| `container`     | Ein Beutel: ein Inventar, das in der Hand getragen oder angelegt wird, siehe [Behälter](#behälter)                                        |
| `bow`           | Ein Bogen mit eigener Haltbarkeit, Reparatur-Item, Pfeilschaden, Pfeilgeschwindigkeit, Zugzeit und Streuung. Seine Schlüssel stehen unten |

Ein `potion_bottle` listet mit `potionTypes` auf, was es fassen kann, als Liste von Namen der Trankarten, etwa `["mypack:ruby_tonic"]`. Eines mit leerer Liste registriert nichts, und das Log sagt es.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Schlüssel   | Bedeutung                                                                                                                                                 |
| ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | Ein Item-Name, etwa ein anderes `potion_bottle` oder `minecraft:splash_potion`. Schießpulver im Braustand verwandelt diese Flasche in es. Standard keiner |
| `lingering` | Ein Item-Name, den Drachenatem die `splash`-Form werden lässt, daher braucht es `splash`. Standard keiner                                                 |

Ein schlichtes Item mit `locates` ist ein Ortungskompass. Ein Rechtsklick sucht den nächsten Ort dieses Namens und richtet das Item darauf aus; der Halter erfährt, wo sich die Nadel eingependelt hat. Der Name ist eine Vanilla-Struktur wie `Village`, eine Biom-ID wie `minecraft:river` oder ein per `locateAs` registrierter Name. Das Item stapelt sich nur einzeln, und `cooldown` legt fest, wie lange es eine weitere Suche verweigert.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.ender_eye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Ein `locates`-Name, der mit `#` beginnt, ist ein Strukturtag: das Item findet die nächste Struktur in diesem Tag.

Das Ziel wird im Stack gespeichert, das Item zeigt also bis zum nächsten Rechtsklick darauf und dreht sich in jeder anderen Dimension. Die Nadel zeichnet das eigene Modell des Items, das dieselbe `angle`-Überschreibung wie der Vanilla-Kompass nutzt, einen Eintrag pro Bild:

`assets/mypack/models/item/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:item/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

Ein einfaches Item mit `sleepingBag` ist ein Schlafsack. Wer nachts einen Rechtsklick auf die Oberseite eines festen Blocks macht, legt sich auf den Block darüber. Es gelten dieselben Bedingungen wie bei einem Bett: Nacht, eine Dimension, in der geschlafen werden darf, und kein feindliches Wesen im Umkreis von acht Blöcken. Die Nacht wird übersprungen, sobald alle Spieler schlafen, genau wie bei Betten. Das Aufwachen ändert den Spawnpunkt nicht, und der Schlafsack bleibt im Inventar. `cooldown` verhindert, dass er sofort wieder benutzt wird.

### Musikplatten

*items*

```json
{
  "type": "record",
  "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| Schlüssel            | Typ             | Standard | Was er macht                                                                                      |
| -------------------- | --------------- | -------- | ------------------------------------------------------------------------------------------------- |
| `jukebox`            | Objekt          | keine    | Pflicht bei einem `record`-Item. Ohne sie, oder ohne `jukebox.sound`, registriert das Item nichts |
| `jukebox.sound`      | Sound-Name      | keine    | Das Lied, das eine Jukebox spielt                                                                 |
| `jukebox.ticks`      | int, 1 und mehr | keine    | Die Länge des Lieds in Ticks. Fehlt sie, endet das Lied nie von selbst                            |
| `jukebox.comparator` | int, -1 bis 15  | `-1`     | Der Redstone-Pegel, den eine Jukebox abgibt, während die Platte spielt. `-1` gibt Pegel 1         |

### Item-Dateischlüssel

*items*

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
 ],
  "variants": {
    "commlink": {}
  }
}
```

| Schlüssel             | Pflicht       | Wert                                                     | Standard                   | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| --------------------- | ------------- | -------------------------------------------------------- | -------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | ja            | Objekt aus Variantenname zu Variante                     |                            | Ein Item pro Eintrag. Der Schlüssel ist sein Registry-Name und benennt sein Modell, seine Textur und seinen Sprachschlüssel                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `type`                | nein          | einer der Typen oben                                     | `basic`                    | Welchen Typ das Item annimmt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `creativeTab`         | nein          | Tab-Name                                                 | keiner                     | Der Tab, in dem es auftaucht, siehe [Kreativ-Tabs](03-blocks-and-items-2.md#kreativ-tabs)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `material`            | tool, armor   | Materialname                                             | keiner                     | Aus welchem deiner Materialien es gemacht ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `toolClass`           | tool          | `pickaxe`, `axe`, `shovel`, `sword`                      | keiner                     | Welches Werkzeug es ist. Ein `sword` ist ein Werkzeug wie in 1.12.2, kein Vanilla-Schwert: Es trifft mit 3 plus dem `damage` des Materials, baut die Blöcke ab, deren `harvestTool` `sword` ist, nimmt Abbau-Verzauberungen an und macht keine Schwungangriffe und schneidet keine Spinnweben                                                                                                                                                                                                                                                                                           |
| `slot`                | armor         | `head`, `chest`, `legs`, `feet`                          | keiner                     | Wo es getragen wird. `helmet`, `chestplate`, `leggings` und `boots` gehen auch                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `eat`                 | food          | boolean                                                  | `false`                    | `true`: Nutzt die Ess-Animation. `false`: Keine Ess-Animation                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `alwaysEdible`        | food          | boolean                                                  | `false`                    | `true`: Lässt sich auch bei voller Hungerleiste essen. `false`: Nur bei Hunger, wie in Vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `useDuration`         | drink, potion | int, Ticks                                               | `32`                       | Für `drink` und `potion`: wie lange das Trinken dauert, in Ticks (20 Ticks = 1 Sekunde). Andere Typen ignorieren es                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `attackReach`         | nein          | float, Blöcke                                            | `3.0`                      | Wie weit ein Schlag mit dem Item in der Haupthand reicht. Gilt auch für Rechtsklicks auf Kreaturen. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `sweep`               | nein          | Objekt                                                   | keine                      | Verletzt bei einem Schlag mit voller Stärke auch andere Kreaturen in der Umgebung. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `combo`               | nein          | Objekt                                                   | keine                      | Schläge höchstens `window` Ticks nacheinander durchlaufen `steps`. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `fireSeconds`         | nein          | int, 0 oder mehr                                         | `0`                        | Setzt das getroffene Wesen für so viele Sekunden in Brand. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `fireSkips`           | nein          | Liste von Entity-IDs oder Arten                          | keiner                     | Kreaturen, die ein Treffer nie in Brand setzt, etwa die, die `finisher` schon behandelt. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `finisher`            | nein          | Objekt                                                   | keiner                     | Ein Todesstoß gegen die aufgelisteten Mobs, nach dem Schlag des Spiels. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `chargeLeap`          | nein          | Objekt                                                   | keiner                     | Benutzen halten und loslassen schleudert den Spieler nach vorn. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `landingSlam`         | nein          | Objekt                                                   | keiner                     | Eine Landung nach genug Flugzeit verursacht Schaden und trifft alles in der Nähe. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `onHit`               | nein          | Liste von Objekten                                       | keiner                     | Jeder Eintrag wendet einen Trank-Effekt und/oder Flächenschaden an, wenn ein Schlag trifft. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `unbreakable`         | nein          | `true` oder `false`                                      | `false`                    | Das Item nutzt sich nicht ab und zeigt keine Haltbarkeitsleiste                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `noBlockBreak`        | nein          | boolean                                                  | `false`                    | Ein Schwung mit dem Item in der Haupthand bricht keinen Block, wie ein Kreativschwert                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `attackSpeed`         | nein          | float                                                    | passend zur Werkzeugklasse | Für `tool` das Angriffstempo-Attribut, ein Schwert liegt bei `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `cooldown`            | nein          | int, Ticks                                               | `0`                        | Für `food`, `drink` und `potion`: wie lange das Item nach dem Verzehr die erneute Benutzung verweigert; bei einem Item mit `rolls` die Zeit zwischen zwei Würfen; bei einem Item mit `runs` die Zeit bis zum nächsten Rechtsklick, angezeigt als der Vanilla-Abklingbalken des Items                                                                                                                                                                                                                                                                                                    |
| `container`           | drink         | Itemname                                                 | keiner                     | Was übrig bleibt, etwa eine Flasche. An einem `container`-Item ist dieser Schlüssel stattdessen die eigene Einstellung des Beutels, siehe [Behälter](#behälter)                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `crop`                | seed          | Blockname                                                | keiner                     | Die Feldfrucht, die es pflanzt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `soil`                | seed          | Blockname                                                | `minecraft:farmland`       | Worauf es gepflanzt werden kann                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `rolls`               | nein          | `coin`, `d6`, `2d6+1`, ein Würfel oder ein Deck          | keine                      | Bei einem einfachen Item würfelt ein Rechtsklick wie `/rdplserver game` und sagt es dem Standardpublikum des Packs. Siehe [Würfel und Decks](08-game-modes.md#würfel-und-decks)                                                                                                                                                                                                                                                                                                                                                                                                         |
| `rollStore`           | nein          | Name eines Punkteziels                                   | keine                      | Für einen Gegenstand mit `rolls` das Punkteziel, das bei jeder Benutzung die Summe des Wurfs als Punktestand des Besitzers übernimmt. Existiert das Ziel nicht, wird der Wurf mit einer Chatzeile abgelehnt                                                                                                                                                                                                                                                                                                                                                                             |
| `portway`             | portway       | Objekt                                                   | keines                     | Die Einstellungen eines Reisegegenstands: die [Wegportal-Schlüssel](#wegportale), die für eine Reise gelten, dazu `consume` und `bind`. Siehe [Reisegegenstände](#reisegegenstände)                                                                                                                                                                                                                                                                                                                                                                                                     |
| `locatesEye`          | nein          | boolean                                                  | `false`                    | `true`: Bei einem Item, das `locates`, wirft ein Rechtsklick, der den Ort findet, außerdem ein Enderauge vom Halter in Richtung des Ortes, das wie ein Vanilla-Enderauge fliegt                                                                                                                                                                                                                                                                                                                                                                                                         |
| `locatesSound`        | nein          | Sound-Event-ID                                           | keiner                     | Bei einem Item, das `locates`, ein Sound, der dem Halter bei jedem Rechtsklick vorgespielt wird, etwa `minecraft:entity.ender_eye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `locatesRange`        | nein          | int, Blöcke                                              | `0`                        | Bei einem Item, das `locates`, wie weit der Ort entfernt sein darf, flach vom Halter aus gemessen. Ein weiter entfernter Ort gilt als nicht gefunden. `0` setzt kein Limit                                                                                                                                                                                                                                                                                                                                                                                                              |
| `curioSlot`           | nein          | ein Curios-Slot-Name                                     | keiner                     | Der Curios-Slot, in dem das Item getragen werden kann, bei jedem Item-Typ. Wird ignoriert, wenn Curios nicht installiert ist                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `wornEffects`         | nein          | Liste von Effekten                                       | keine                      | Trank-Effekte, die auf dem Träger gehalten werden, solange das Item in seinem Curios-Slot steckt, als `potion`, `amplifier`, `ambient` und `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `wornAttributes`      | nein          | Liste von Attributänderungen                             | keine                      | Attributänderungen, die auf dem Träger gehalten werden, solange das Item in seinem Curios-Slot steckt, als `attribute`, `amount` und `operation`                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `firework`            | nein          | Objekt                                                   | keines                     | Ein Rechtsklick startet oder zündet ein Feuerwerk, bei jedem Item-Typ. Siehe [Feuerwerk](#feuerwerk)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `runs`                | nein          | Funktions-ID                                             | keine                      | Bei einem schlichten Item führt ein Rechtsklick, in der Luft oder auf einen Block, die Funktion als und bei dem Halter auf dem Server aus. Sie läuft nach der festen Benutzung von `rolls`, `locates`, `passesTurn` oder `sleepingBag`, wenn das Item eine hat. Eine Funktion, die kein Pack liefert, wird geloggt, und nichts läuft. Ohne sie tut ein Rechtsklick, was er vorher tat                                                                                                                                                                                                   |
| `script`              | nein          | Text                                                     | keiner                     | Ein Skript für den Rechtsklick, siehe [Skripte](09-control-1.md#skripte). Es darf zusammen mit `runs` gesetzt werden. Ein Skript, dessen Ergebnis `"cancel"` ist, überspringt die Abklingzeit des Items                                                                                                                                                                                                                                                                                                                                                                                 |
| `needs`               | nein          | Objekt                                                   | keines                     | Was ein Spieler erfüllen muss, um das Item überhaupt zu benutzen. Ein Spieler, der es nicht erfüllt, kann mit dem Item weder rechtsklicken noch schlagen und erfährt, dass er es noch nicht benutzen kann. Die Schlüssel sind `advancement` und die Zustandsschlüssel des `unlock` eines Tors: `team`, `notTeam`, `anyTeam`, `tag`, `objective` mit `scoreAtLeast` und `scoreOf`                                                                                                                                                                                                        |
| `fallImmune`          | nein          | boolean                                                  | `false`                    | Nur Rüstung. `true` an einem `feet`-Teil: Wer es trägt, nimmt keinen Fallschaden. Ein anderer Slot oder ein anderer Typ meldet einen Fehler, und der Schlüssel wird ignoriert                                                                                                                                                                                                                                                                                                                                                                                                           |
| `explosionResistance` | nein          | Zahl von 0 bis 1                                         | `0`                        | Nur Rüstung. Der Anteil des Explosionsschadens, der abgezogen wird; `0.1` sind zehn Prozent. Über die getragenen Teile addiert und bei `1` begrenzt. Er wird vor den Rüstungspunkten abgezogen                                                                                                                                                                                                                                                                                                                                                                                          |
| `knockbackResistance` | nein          | Zahl von 0 bis 1                                         | `0`                        | Nur Rüstung. Rückstoßresistenz, die hinzukommt, solange das Teil in seinem eigenen Slot getragen wird; `0.6` sind sechzig Prozent, `1` bedeutet gar keinen Rückstoß. Sie addiert sich zur allgemeinen Rückstoßresistenz des Trägers und entfällt, sobald das Teil abgelegt wird                                                                                                                                                                                                                                                                                                         |
| `attractItems`        | nein          | Objekt                                                   | keines                     | Zieht gedroppte Items jeden Tick zum Halter: bei Rüstung, solange sie getragen wird, bei jedem anderen Item, solange es in der Haupthand liegt                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `heldSound`           | nein          | Geräuschname                                             | keiner                     | Ein Geräusch, das für den Spieler in einer Schleife läuft, der den Gegenstand in einer der Hände hält, etwa das Summen eines Strahlenschwerts, und das sofort endet, wenn er gewechselt oder weggesteckt wird. Nur der Träger hört es, und es spielt in voller Lautstärke ohne Richtung. Außer dem `sounds.json`-Eintrag, der die Datei nennt, braucht das Geräusch keinen eigenen                                                                                                                                                                                                      |
| `scriptFile`          | nein          | Pfad                                                     | keiner                     | Dasselbe, als Pfad unter `scripts/`, der auf `.js` endet, siehe [Skripte](09-control-1.md#skripte)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `locates`             | nein          | `Village`, `minecraft:river`                             | keine                      | Bei einem schlichten Item sucht ein Rechtsklick den nächsten Ort dieses Namens und richtet das Item wie einen Kompass darauf aus. Der Name ist eine Vanilla-Struktur oder ein Vanilla-Biom oder ein per `locateAs` registrierter Name. Das Item stapelt sich nur einzeln. Siehe den Absatz zum Ortungskompass darüber                                                                                                                                                                                                                                                                   |
| `passesTurn`          | nein          | boolean                                                  | `false`                    | `true`: Bei einem einfachen Item gibt ein Rechtsklick den Zug seines Halters ab, wie `/rdplserver game pass`. `false`: Ein Rechtsklick gibt den Zug nicht ab. Siehe [Züge](08-game-modes.md#züge)                                                                                                                                                                                                                                                                                                                                                                                       |
| `sleepingBag`         | nein          | boolean                                                  | `false`                    | `true`: Bei einem einfachen Item legt ein Rechtsklick auf die Oberseite eines Blocks den Halter dort zum Schlafen hin, die Nacht wird wie bei einem Bett übersprungen. Setzt nie den Spawnpunkt, wird nicht verbraucht. Wirkt nur, wo Schlafen erlaubt ist. Ignoriert bei `locates`, `rolls` oder `passesTurn`. `false`: Ein Rechtsklick legt den Halter nicht hin                                                                                                                                                                                                                      |
| `requires`            | nein          | Liste von Mod-IDs oder Pack-Namespaces                   | keine                      | Die Datei wird übersprungen, wenn nicht alle da sind                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `weight`              | nein          | Zahl ab 0                                                | keine                      | Traggewicht eines dieser Items (bei einem Block das seines Items), in der Einheit der Gewichtsdateien. Schlägt jeden Eintrag in den Gewichtsdateien. Siehe [Item-Gewichte](04-crafting-loot-and-trade.md#item-gewichte)                                                                                                                                                                                                                                                                                                                                                                 |
| `fireResistant`       | nein          | `true` oder `false`                                      | `false`                    | `true`: das fallen gelassene Item brennt nicht in Feuer oder Lava                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `rarity`              | nein          | `common`, `uncommon`, `rare`, `epic` oder eine Chatfarbe | `common`                   | Setzt die Seltenheit des Items, die seine Namensfarbe bestimmt. Eine Farbe wie `gold` oder `dark_purple` funktioniert ebenfalls. Hat Vorrang vor der `rarity` jeder Variante. Ein unbekannter Name meldet einen Fehler im Log, und das Item wird `common`                                                                                                                                                                                                                                                                                                                               |
| `rarityWhen`          | nein          | Liste von Objekten                                       | keine                      | Eine Seltenheit, die vom Stack abhängt. Jeder Eintrag hat eine `rarity`, wie oben geschrieben, und `nbt` (SNBT, die das `minecraft:custom_data` des Stacks enthalten muss), `damage` (der Schadenswert des Stacks) oder beides. Der erste Eintrag, der passt, gewinnt und hat Vorrang vor `rarity`. Ein Stack mit eigener `minecraft:rarity`-Komponente behält sie                                                                                                                                                                                                                      |
| `glint`               | nein          | boolean                                                  | unverändert                | `true`: Das Item zeigt immer den Verzauberungsglanz. `false`: Es zeigt ihn nie, auch wenn es verzaubert ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `enchantability`      | nein          | int, 0 oder mehr                                         | unverändert                | Wie gut die Verzauberungen sind, die ein Verzauberungstisch dem Item gibt, bei jeder Art von Item. Gold ist 22. Es macht ein Item nicht verzauberbar: ein Verzauberungstisch nimmt weiterhin nur ein unstapelbares Item mit Haltbarkeit oder eines, das eine Verzauberungsregel erlaubt, und bietet nur Verzauberungen an, die dazu passen                                                                                                                                                                                                                                              |
| `full3d`              | nein          | boolean                                                  | je nach `type`             | `true`: wird wie ein Werkzeug oder Schwert gehalten. `false`: wird wie ein einfaches Item gehalten. Es wählt den Elternteil des generierten Modells, daher hat es keine Wirkung, wenn das Pack ein eigenes Item-Modell mitliefert                                                                                                                                                                                                                                                                                                                                                       |
| `attributes`          | nein          | Objekt                                                   | keine                      | Attributmodifikatoren, die zu denen des Items hinzukommen, etwa `{"attackDamage": 4}`. Die lange Form, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, legt außerdem `operation` (`0` addiert, `1` multipliziert die Basis, `2` multipliziert die Summe) und `slot` fest: `mainhand`, `offhand`, `feet`, `legs`, `chest` oder `head`. Ohne Slot gilt der natürliche Slot des Items: sein Rüstungsslot bei Rüstung, sonst Haupthand. Die Modifikatoren addieren sich zu denen des Items, und ein Stapel, der eigene Attributmodifikatoren trägt, bleibt unberührt |
| `repair`              | nein          | `false`, oder eine Item-ID, `#Tag` oder `*`              | keine                      | `false` verweigert die Reparatur am Amboss, zwei gleiche Items lassen sich aber weiter kombinieren. Ein Text ist das Material, das das Item repariert, zu den Vanilla-Kosten. `true` oder ein leerer Text meldet einen Fehler im Log und lässt die Reparatur unberührt. Die `repair` des Items hat Vorrang vor jeder Amboss-Regeldatei. Bei einem `bow` bleibt ein Text das eigene Reparaturmaterial des Bogens, wie bisher                                                                                                                                                             |

### Feuerwerk

*items*

Ein `firework`-Objekt auf einem beliebigen Item, egal welches `type` es hat, lässt einen Rechtsklick eine Rakete starten. Die Rakete ist eine Vanilla-Rakete, ihr Flug, ihr Vanilla-Burst und ihr Schaden funktionieren wie gewohnt, und die eigenen Partikel-Bursts des Items kommen obendrauf.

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
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework_rocket.blast" },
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

| Schlüssel    | Pflicht | Wert                           | Standard | Was er tut                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------ | ------- | ------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | nein    | Objekt                         | keines   | Ein Rechtsklick mit dem Item startet oder zündet ein Feuerwerk                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `replaceUse` | nein    | boolean                        | `false`  | `false`: Ein Item mit eigenem Rechtsklick (Essen, Trank, Werkzeug, `rolls`, `locates` und so weiter) behält ihn, und das Feuerwerk zündet nur beim Schleichen. Ein Item ohne eigene Verwendung zündet bei einem normalen Klick. `true`: Ein normaler Klick zündet immer, und die eigene Verwendung des Items geht verloren                                                                                                                                                                                                                                           |
| `mode`       | nein    | `launch` oder `burst`          | `launch` | `launch`: Eine Rakete steigt für `flight` auf und platzt. `burst`: Die Rakete platzt sofort am Ziel                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `on`         | nein    | `block`, `air` oder `both`     | `block`  | `block`: Rechtsklick auf einen Block, und die Rakete steht auf der angeklickten Seite wie eine aus Vanilla. `air`: Rechtsklick in die Luft, und sie startet 2 Blöcke entlang der Blickrichtung. `both`: beides                                                                                                                                                                                                                                                                                                                                                       |
| `flight`     | nein    | int `0` bis `3`                | `1`      | Flugzeit wie in Vanilla, wo `1` etwa eine Sekunde ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `consume`    | nein    | boolean                        | `true`   | `true`: Pro Start wird ein Item verbraucht. Im Kreativmodus nie. `false`: Es wird kein Item verbraucht                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `dispense`   | nein    | boolean                        | `true`   | `true`: Ein Werfer feuert das Item als Rakete ab: `launch` zu der Seite, zu der er zeigt, `burst` auf den Block davor. `false`: Der Werfer wirft das Item aus wie ohne `firework`                                                                                                                                                                                                                                                                                                                                                                                    |
| `explosions` | nein    | Liste                          | keine    | Die Vanilla-Bursts, jeder mit den Schlüsseln unten. Eine leere Liste heißt kein Vanilla-Burst und kein Vanilla-Schaden                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `detonate`   | nein    | Funktions-ID oder Objekt       | keine    | Eine Funktion, die auf dem Server an der Position der Rakete läuft, jedes Mal wenn sie zündet. Das Script-Event `firework_burst` feuert im selben Moment. Eine Funktion, die kein Pack liefert, wird ins Log geschrieben, und nichts läuft. Die Objektform nimmt `runs`, `script` oder `scriptFile`, `args` und `include`, alle optional, wie in [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition). Zuerst läuft die Funktion, dann das Skript, mit gebundenem `pos`. Ein fehlschlagendes Skript wird ins Log geschrieben und ändert nichts |
| `burst`      | nein    | Objekt oder Liste von Objekten | keine    | Die eigenen Bursts des Items: Item-Partikel, die beim Zünden von der Position der Rakete geschleudert werden. Ein einzelnes Objekt zählt als Liste mit einem Eintrag                                                                                                                                                                                                                                                                                                                                                                                                 |

**Schlüssel eines `explosions`-Eintrags**

| Schlüssel          | Pflicht | Wert                                                       | Standard                    | Was er tut                                                              |
| ------------------ | ------- | ---------------------------------------------------------- | --------------------------- | ----------------------------------------------------------------------- |
| `shape`            | nein    | `small_ball`, `large_ball`, `star`, `creeper` oder `burst` | `small_ball`                | Die Vanilla-Form dieses Bursts                                          |
| `colors`, `fade`   | nein    | Liste von Hex-Farben                                       | `colors` weiß, `fade` keine | Die Farben und die Farben, in die sie übergehen, als Vanilla-Farbstoffe |
| `trail`, `twinkle` | nein    | boolean                                                    | `false`                     | `true`: Vanillas Spur und Funkeln. `false`: keines von beiden           |

**Schlüssel eines `burst`-Eintrags**

| Schlüssel  | Pflicht               | Wert                                       | Standard                                            | Was er tut                                                                                                                                                                                                                                                                                                             |
| ---------- | --------------------- | ------------------------------------------ | --------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | ja                    | Item-Name                                  | keiner                                              | Das Item, dessen Symbol die Partikel zeigen. Ohne es wird der Eintrag mit einem Fehler im Log weggelassen                                                                                                                                                                                                              |
| `texture`  | nein                  | Texturpfad                                 | keiner                                              | Ein Partikel, der aus einer Textur statt aus einem Item gezeichnet wird: `mypack:particle/popcorn` ist `assets/mypack/textures/particle/popcorn.png`. Braucht RDPL auf dem Client; ein Client ohne RDPL sieht über diesen Eintrag keinen Partikel. Sind `particle` und `texture` beide gesetzt, wird `texture` genutzt |
| `count`    | nein                  | int `1` bis `200`                          | `40`                                                | Wie viele Partikel                                                                                                                                                                                                                                                                                                     |
| `speed`    | nein                  | float                                      | `0.3`                                               | Partikelgeschwindigkeit in Blöcken pro Tick                                                                                                                                                                                                                                                                            |
| `pattern`  | nein                  | `sphere`, `ring`, `fountain` oder `points` | `sphere`                                            | `sphere`: alle Richtungen. `ring`: ein flacher waagerechter Kreis. `fountain`: ein Kegel nach oben. `points`: die Liste `points`                                                                                                                                                                                       |
| `points`   | bei `pattern: points` | Liste von `[x, y, z]`                      | keine                                               | Ein Partikel pro Punkt, in diese Richtung geschleudert und auf `speed` skaliert. `count` wird ignoriert. Ohne brauchbaren Punkt wird der Eintrag weggelassen                                                                                                                                                           |
| `spread`   | nein                  | float `0` bis `1`                          | `0`                                                 | Zufällige Streuung, die zu jeder Richtung addiert wird                                                                                                                                                                                                                                                                 |
| `delay`    | nein                  | int `0` bis `40`                           | `0`                                                 | Ticks nach dem Zünden, bis dieser Eintrag feuert, von dort aus, wo die Rakete geplatzt ist                                                                                                                                                                                                                             |
| `sound`    | nein                  | Sound-Name                                 | der Knall, wenn `explosions` leer ist, sonst keiner | Ein Sound, den der Server beim Zünden abspielt. Der Vanilla-Burst spielt seinen eigenen                                                                                                                                                                                                                                |

**Jede Form ist Daten.** Ein `points`-Muster nimmt die Richtungen, die du schreibst, ein Herz, ein Buchstabe oder ein Ring aus Körnern braucht also keinen Code. Gib ihm so viele Einträge, wie die Form braucht, und zeichne mit `delay` einen nach dem anderen.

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

**Ein Feuerwerk herstellen**

Ein Pack kann eine Rakete und einen Stern als eigene Rezepte herstellen. Die Rezepte sind dynamisch, daher steht keines von beiden im Rezeptbuch oder in JEI. Eine hergestellte Rakete startet mit dem Antrieb und den Vanilla-Explosionen aus ihrem Raster, nicht mit den `flight` und `explosions` des `firework`-Objekts des Items; ihre eigenen `burst`-Einträge kommen weiterhin aus diesem Objekt. Eine hergestellte Rakete ohne Stern hat keine Vanilla-Explosionen, und `explosions` werden nicht hinzugefügt, wie in Vanilla.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "id": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "id": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Schlüssel eines Rezepts für Feuerwerksraketen**

| Schlüssel   | Pflicht | Wert                                     | Standard                                | Was er bewirkt                                                                                                                               |
| ----------- | ------- | ---------------------------------------- | --------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | ja      | `resourcedatapackloader:firework_rocket` | keiner                                  | Der Rezepttyp                                                                                                                                |
| `result`    | nein    | Item-Objekt mit `id` und `count`         | `minecraft:firework_rocket`, Anzahl `3` | Die hergestellte Rakete                                                                                                                      |
| `paper`     | nein    | Item-Objekt                              | `minecraft:paper`                       | Das eine Papier, das das Raster aufnimmt                                                                                                     |
| `powder`    | nein    | Item-Objekt                              | `minecraft:gunpowder`                   | Der Antrieb: die Anzahl Pulver im Raster, von `1` bis `maxPowder`                                                                            |
| `star`      | nein    | Item-Objekt                              | `minecraft:firework_star`               | Jeder Stern im Raster fügt seine Vanilla-Explosion aus seinem `Explosion` hinzu. Ein Stern ohne sie fügt nichts hinzu. Beliebig viele Sterne |
| `maxPowder` | nein    | Ganzzahl `1` bis `3`                     | `3`                                     | Das meiste Pulver, das das Raster aufnimmt                                                                                                   |

**Schlüssel eines Rezepts für Feuerwerkssterne**

| Schlüssel             | Pflicht | Wert                                                       | Standard                                                                   | Was er bewirkt                                                                                                                                                        |
| --------------------- | ------- | ---------------------------------------------------------- | -------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | ja      | `resourcedatapackloader:firework_star`                     | keiner                                                                     | Der Rezepttyp                                                                                                                                                         |
| `result`              | nein    | Item-Objekt mit `id` und `count`                           | `minecraft:firework_star`, Anzahl `1`                                      | Der hergestellte Stern                                                                                                                                                |
| `powder`              | nein    | Item-Objekt                                                | `minecraft:gunpowder`                                                      | Genau ein Pulver im Raster ergibt einen neuen Stern. Ohne Pulver blendet das Raster einen Stern des Ergebnis-Items aus: Seine Farbstoffe werden zu den Ausblendfarben |
| `shapes`              | nein    | Liste von Objekten mit `ingredient` und `shape`            | Feuerkugel `large_ball`, Goldklumpen `star`, Kopf `creeper`, Feder `burst` | Die Formen. Eine angegebene `shapes` ersetzt die Vanilla-Liste. Höchstens ein Form-Item im Raster                                                                     |
| `shapes[].ingredient` | ja      | Item-Objekt                                                | keiner                                                                     | Das Item, das die Form gibt                                                                                                                                           |
| `shapes[].shape`      | ja      | `small_ball`, `large_ball`, `star`, `creeper` oder `burst` | keiner                                                                     | Die Vanilla-Form, die es gibt                                                                                                                                         |
| `flicker`             | nein    | Item-Objekt                                                | `minecraft:glowstone_dust`                                                 | Fügt das Vanilla-Flackern hinzu. Höchstens eines im Raster                                                                                                            |
| `trail`               | nein    | Item-Objekt                                                | `minecraft:diamond`                                                        | Fügt die Vanilla-Spur hinzu. Höchstens eine im Raster                                                                                                                 |

Die Farbstoffe im Raster geben die Farben, wie in Vanilla. Ein Pack-Stern-Item zeigt dieselben Farben und Form-Tooltips wie ein Vanilla-Stern. Eine Zutat, die zwei Schlüsseln entspricht, etwa ein Pulver, das auch ein Stern ist, passt auf den zuerst geprüften Schlüssel; daher werden sich überschneidende Pulver- und Stern-Zutaten nicht unterstützt.

**Ausgelöst wird per Rechtsklick.** Werfen und Schlagen sind keine Auslöser, da kein Item-Schlüssel sie abbildet. `cooldown` ist der gewöhnliche Item-Schlüssel und gilt nach einem Start. Eine Rakete mit `explosions` verletzt Kreaturen in der Nähe genau wie eine Vanilla-Rakete, mit leerer Liste richtet sie keinen Schaden an. Der Elytra-Schub ist nicht abgedeckt.

### Item-Variantenschlüssel

*items*

| Schlüssel    | Pflicht      | Wert                                 | Standard | Was er macht                                                                                                                                                                                                                                                                                    |
| ------------ | ------------ | ------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxSize`    | nein         | 1 bis 64                             | `64`     | Stapelgröße                                                                                                                                                                                                                                                                                     |
| `rarity`     | nein         | `common`, `uncommon`, `rare`, `epic` | `common` | Farbe des Namens im Tooltip                                                                                                                                                                                                                                                                     |
| `healAmount` | food         | int, halbe Hähnchenkeulen            | `0`      | Wiederhergestellter Hunger                                                                                                                                                                                                                                                                      |
| `saturation` | food         | float                                | `0.0`    | Wiederhergestellte Sättigung                                                                                                                                                                                                                                                                    |
| `tags`       | nein         | Liste von Tag-IDs                    | keine    | Item-Tags, in die diese Variante geschrieben wird; die Tag-Dateien werden für dich erzeugt                                                                                                                                                                                                      |
| `potion`     | food, drink  | `potion,duration,amplifier`          | keiner   | Ein Effekt, der beim Essen oder Trinken der Variante angewandt wird. Ein vierter Teil, `true`, macht ihn zum Umgebungseffekt. Ein positiver Effekt wird im Tooltip grün aufgeführt, gefolgt vom Verstärker in römischen Ziffern, wenn er über 0 liegt, und keiner seiner Effekte zeigt Partikel |
| `potions`    | Essen, Trank | Liste von Objekten                   | keiner   | Mehrere Effekte, die angewendet werden, wenn die Variante gegessen oder getrunken wird, jeder mit `potion` (ein Effektname), `duration` (Ticks, `200`), `amplifier` (`0`) und `chance` (Prozent, `100`; jeder Eintrag würfelt für sich)                                                         |

### Waffen

*items*

Ein Item kann weiter reichen als die `3.0` Blöcke des Spiels, die Kreaturen um sein Ziel verletzen oder eine Schlagfolge durchlaufen. Die Schlüssel stehen in der Item-Datei neben `attackSpeed`. Das Beispiel lässt die übrigen Schlüssel weg.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 5.0, "width": 2.0 } },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } }
    ]
  }
}
```

`attackReach` ist die Reichweite eines Schlags mit dem Item in der Haupthand, in Blöcken, über `0` und höchstens `64`. Sie gilt auch für Rechtsklicks auf Kreaturen. Der Kreativmodus behält seine zusätzliche Reichweite obendrauf, und ein Block wird nur so weit erreicht, wie das Spiel es erlaubt.

`sweep` verletzt die anderen Kreaturen um das Ziel, wenn ein Schlag mit voller Stärke trifft, also über 90 % der Angriffsabklingzeit. Er hat diese Schlüssel:

| Schlüssel | Pflicht | Wert                           | Standard | Was er macht                                             |
| --------- | ------- | ------------------------------ | -------- | -------------------------------------------------------- |
| `shape`   | nein    | `box`, `arc`, `line`, `circle` | `box`    | Die Form, die die Kreaturen auswählt. Siehe unten        |
| `reach`   | nein    | float, 0.1 bis 64              | `3.0`    | Wie weit die Form reicht, in Blöcken                     |
| `angle`   | nein    | float, 1 bis 360               | `90.0`   | Bei `arc` die Breite des Fächers in Grad                 |
| `width`   | nein    | float, 0.1 bis 64              | `1.0`    | Bei `line` die Breite der Bahn in Blöcken                |
| `damage`  | nein    | float, 0 bis 10                | `0.5`    | Der Anteil des Schlagschadens, den jede Kreatur erleidet |

- `box` ist der Schwung des Spiels selbst: Kreaturen neben dem Ziel, höchstens `attackReach` des Items vom Spieler entfernt (ohne `3.0`). Die anderen Schlüssel werden ignoriert.
- `arc` ist ein Fächer vor dem Spieler, `angle` Grad breit und `reach` Blöcke lang, für Kreaturen auf etwa Höhe des Spielers.
- `line` ist eine `width` Blöcke breite Bahn entlang der Blickrichtung des Spielers, `reach` Blöcke lang.
- `circle` sind alle Kreaturen höchstens `reach` Blöcke vom Spieler entfernt, auf etwa Höhe des Spielers, vor oder hinter ihm.

`combo` lässt Schläge, die höchstens `window` Ticks nacheinander fallen, durch `steps` laufen, ein Schritt pro Schlag, und nach dem letzten von vorn beginnen:

| Schlüssel | Pflicht | Wert                     | Standard | Was er macht                                                 |
| --------- | ------- | ------------------------ | -------- | ------------------------------------------------------------ |
| `window`  | nein    | int, Ticks, mindestens 1 | `30`     | Der längste Abstand zweier Schläge, der noch als Folge zählt |
| `steps`   | ja      | Liste von Schritten      |          | Ein Schritt pro Schlag. Mindestens einer                     |

Jeder Schritt hat diese Schlüssel:

| Schlüssel | Pflicht | Wert             | Standard              | Was er macht                                                                       |
| --------- | ------- | ---------------- | --------------------- | ---------------------------------------------------------------------------------- |
| `damage`  | nein    | float, 0 bis 100 | `1.0`                 | Multipliziert den Schlagschaden vor der Rüstung                                    |
| `sweep`   | nein    | Objekt           | der `sweep` des Items | Ersetzt den `sweep` des Items für diesen Schlag, mit denselben Schlüsseln wie oben |

Nur ein Schlag mit voller Stärke schaltet eine Combo weiter oder löst einen Schwung aus. Ein schwächerer Schlag setzt die Combo zurück und bekommt weder den Schrittschaden noch einen Schwung. Der Fortschritt wird pro Spieler im Speicher gehalten und nie gespeichert. Abmelden, ein anderes Item oder ein abgelaufenes `window` setzen ihn zurück. Ein Schwung verletzt nie den Spieler, das Ziel, Verbündete, Zuschauer oder Marker-Rüstungsständer, und jede Kreatur erleidet `damage` mal den Schlag nach dem Multiplikator des Schritts. Ein Schlag, dessen Grundschaden nicht über dem letzten Schaden des Ziels liegt, wird von der Schadensimmunität verworfen, bevor der Multiplikator des Schritts greift, ein Schritt kann ihn also nicht erhöhen; das betrifft nur Angriffsgeschwindigkeiten ab 2.

`fireSeconds` setzt das Ziel bei jedem Treffer des Items, der landet, für so viele ganze Sekunden in Brand, `0` oder mehr. `fireSkips` listet die Kreaturen auf, die es nie entzündet, nach ID oder Art (`"fireSkips": ["#skeleton"]` mit einem Finisher gegen Skelette), geschrieben als `finisher.targets`; ohne `fireSeconds` tut es nichts, und das Log sagt es.

`finisher` führt einen zweiten Schlag am Ende desselben Ticks aus, nachdem der Schlag des Spiels vollständig gelandet ist, mit Rückstoß, Sweep und Abnutzung. Er wirkt nur auf ein Ziel, das dann noch lebt, und auf einen Mob, den seine Liste `targets` nennt:

```json
{
  "fireSeconds": 150,
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton", "minecraft:bogged"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Schlüssel    | Pflicht | Wert                                 | Standard  | Was er macht                                                                                                                                             |
| ------------ | ------- | ------------------------------------ | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | ja      | Liste von Entity-IDs                 |           | Die Mobs, die den Todesstoß bekommen. Jeden Mob per ID auflisten; auch die Arten `#monster`, `#creature`, `#ambient` und `#water_creature` funktionieren |
| `health`     | nein    | Float über 0                         | keiner    | Setzt zuerst die Lebenspunkte des Ziels auf diesen Wert                                                                                                  |
| `damage`     | nein    | Float über 0                         | keiner    | Fügt danach so viel Schaden zu, ohne Angreifer                                                                                                           |
| `damageType` | nein    | Name eines Schadenstyps              | `generic` | Der Schadenstyp dieses Schadens. Ein Name ohne Namensraum heißt `minecraft:`, also funktionieren auch die eigenen Schadenstypen eines Packs              |
| `push`       | nein    | `{ "horizontal": 0, "vertical": 0 }` | keiner    | Ein zufälliger Stoß zur Seite bis `horizontal` in beide Richtungen und ein Stoß nach oben bis `vertical`, beides von 0 bis 100                           |

Der Schlag des Spielers bleibt, wie er ist, daher zählt ein Kill durch den Todesstoß als Kill des Spielers: Er gibt Erfahrung und Spielerkill-Drops, und ein `damageTypes`-Eintrag der [Mobdrops](04-crafting-loot-and-trade.md#mobdrops) sieht den Schadenstyp des Todesstoßes. Ein Ziel, das vor dem Ende des Ticks stirbt oder die Welt verlässt, wird übersprungen.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` listet Effekte, die bei jedem landenden Schlag gewürfelt werden. Jeder Eintrag würfelt seine eigene `chance` einmal pro Schlag. Der Trank geht an das Ziel; mit einem `radius` über 0 geht er auch an jede Kreatur im genannten Abstand um das Ziel, nie an den Spieler, Mitspieler, Zuschauer oder Rüstungsständer-Marker. `extraDamage` wird zum Schlag auf dem Ziel addiert und an jede dieser Kreaturen einzeln ausgeteilt, so wird das Ziel nie zweimal getroffen. Flächenschaden löst das Item nicht erneut aus. `swept` gibt den Trank außerdem jeder Kreatur, die ein `sweep` verletzt hat.

| Schlüssel     | Pflicht | Werte                   | Standard | Bedeutung                                                                                                                 |
| ------------- | ------- | ----------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------- |
| `potion`      | nein    | Trank-ID                | keiner   | Der anzuwendende Effekt. Weglassen für reinen Schaden; ein Eintrag ohne `potion` und ohne `extraDamage` wird übersprungen |
| `duration`    | nein    | int, Ticks, 1 oder mehr | `100`    | Wie lange der Effekt wirkt                                                                                                |
| `amplifier`   | nein    | int, 0 oder mehr        | `0`      | Die Effektstufe minus eins                                                                                                |
| `chance`      | nein    | float, 0 bis 1          | `1.0`    | Chance pro landendem Schlag                                                                                               |
| `radius`      | nein    | float, 0 bis 16         | `0`      | `0` heißt nur das Ziel                                                                                                    |
| `extraDamage` | nein    | float, 0 bis 100        | `0`      | Wird zum Schlag addiert und jeder Kreatur im Radius zugefügt                                                              |
| `swept`       | nein    | `true` oder `false`     | `false`  | Wendet den Trank auch auf die Kreaturen an, die ein `sweep` verletzt hat                                                  |
| `particles`   | nein    | Partikelname            | keiner   | Partikel an jeder betroffenen Kreatur, von jedem Client gesehen                                                           |
| `sound`       | nein    | Sound-ID                | keiner   | Wird einmal am Ziel abgespielt                                                                                            |

`unbreakable` entfernt die Haltbarkeit des Items, sodass es sich nie abnutzt und keine Leiste zeigt. `noBlockBreak` verhindert, dass ein Block bricht, solange das Item in der Haupthand gehalten wird, im Überleben und im Kreativmodus. Beides wirkt bei RDPL-Items und abgeleiteten Items.

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` wirkt auf `tool`-Items. Halten lädt auf, und beim Loslassen schnellt der Spieler in die Richtung, in die er blickt, abhängig davon, wie lange er gehalten hat (bis `maxTicks`); Loslassen vor `minTicks` tut nichts. Das Aufladen verlangsamt das Gehen, wie es der Bogen beim Spannen tut. `landingSlam` wirkt auf jedes Item mit Waffenschlüsseln: Solange das Item in der Haupthand liegt, wird die Zeit in der Luft gezählt, und bei der Landung nach mindestens `minAirTicks` wird jede Kreatur im Umkreis von `radius` Blöcken, außer dem Spieler, Mitspielern, Zuschauern und Rüstungsständer-Markern, um `damage` mal der Luftzeit über `fullAirTicks` (höchstens 1) verletzt, erhält den Trank, wird weggestoßen und angehoben. Ein normaler Sprung dauert etwa 12 Ticks in der Luft, also liegt `minAirTicks` besser darüber, außer wenn jeder Sprung zuschlagen soll. Die beiden Schlüssel sind unabhängig voneinander.

| Schlüssel                  | Pflicht | Werte                  | Standard | Bedeutung                                                                          |
| -------------------------- | ------- | ---------------------- | -------- | ---------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | nein    | int, 0 oder mehr       | `10`     | Ticks des Haltens, bevor ein Loslassen schnellt                                    |
| `chargeLeap.maxTicks`      | nein    | int, 1 oder mehr       | `40`     | Ticks des Haltens für den vollen Sprung; darunter wird er auf `minTicks` angehoben |
| `chargeLeap.upward`        | nein    | float, 0 bis 8         | `1.25`   | Aufwärtsgeschwindigkeit bei voller Ladung                                          |
| `chargeLeap.forward`       | nein    | float, 0 bis 8         | `1.0`    | Vorwärtsgeschwindigkeit bei voller Ladung                                          |
| `chargeLeap.cooldown`      | nein    | int Ticks, 0 oder mehr | `0`      | Abklingzeit am Item nach einem Sprung                                              |
| `chargeLeap.onGround`      | nein    | `true` oder `false`    | `true`   | Das Aufladen beginnt und der Sprung erfolgt nur, während man auf dem Boden steht   |
| `landingSlam.radius`       | nein    | float, 0,5 bis 32      | `6`      | Blöcke um den Spieler                                                              |
| `landingSlam.damage`       | nein    | float, 0 bis 1000      | `0`      | Schaden bei voller Luftzeit                                                        |
| `landingSlam.minAirTicks`  | nein    | int, 1 oder mehr       | `5`      | Luftzeit, die für einen Schlag nötig ist                                           |
| `landingSlam.fullAirTicks` | nein    | int, 1 oder mehr       | `35`     | Luftzeit für vollen Schaden; darunter wird sie auf `minAirTicks` angehoben         |
| `landingSlam.potion`       | nein    | Trank-ID               | keiner   | Effekt für jede getroffene Kreatur                                                 |
| `landingSlam.duration`     | nein    | int Ticks, 1 oder mehr | `100`    | Dauer des Effekts                                                                  |
| `landingSlam.amplifier`    | nein    | int, 0 oder mehr       | `0`      | Die Effektstufe minus eins                                                         |
| `landingSlam.knockback`    | nein    | float, 0 bis 16        | `0`      | Stoß weg vom Spieler; Rückstoßresistenz mindert ihn                                |
| `landingSlam.lift`         | nein    | float, 0 bis 4         | `0`      | Aufwärtsstoß bei jeder Kreatur                                                     |
| `landingSlam.particles`    | nein    | Partikelname           | keiner   | Partikel an den Füßen des Spielers, von jedem Client gesehen                       |
| `landingSlam.sound`        | nein    | Sound-ID               | keiner   | Wird einmal an den Füßen des Spielers abgespielt                                   |

Ein `bow` ist ein eigener Bogen. Jeder Schlüssel ist optional, und ein Bogen ohne alle davon ist der Vanilla-Bogen.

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

| Schlüssel    | Pflicht | Wert                              | Standard    | Was er macht                                                                                                                                                     |
| ------------ | ------- | --------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | nein    | int, 0 oder mehr                  | `384`       | Schüsse, bis er bricht. `0` nutzt sich nie ab                                                                                                                    |
| `repair`     | nein    | Item-ID, oder `#` und ein Erzname | keiner      | Was ihn am Amboss repariert. Ein Erzname wie `#gemRuby` nimmt jedes Item mit diesem Erzwörterbuch-Namen                                                          |
| `damage`     | nein    | float, 0 oder mehr                | `1.0`       | Multipliziert den Grundschaden des Pfeils. Stärke kommt wie in Vanilla obendrauf                                                                                 |
| `velocity`   | nein    | float, 0 oder mehr                | `1.0`       | Multipliziert die Geschwindigkeit des Pfeils. Ein schnellerer Pfeil trifft auch härter, wie in Vanilla                                                           |
| `drawTime`   | nein    | float, 0,05 oder mehr             | `1.0`       | Skaliert die 20 Ticks, die ein voller Zug dauert. `0.5` spannt in 10 Ticks. Die Zuganimation folgt dem, die `pull`-Werte des Modells laufen trotzdem von 0 bis 1 |
| `inaccuracy` | nein    | float, 0 oder mehr                | `1.0`       | Wie stark Pfeile abweichen. `0` fliegt gerade                                                                                                                    |
| `ammo`       | nein    | Liste von Item-IDs                | jeder Pfeil | Nur diese Items laden den Bogen. Ein Item, das kein Pfeil-Item ist, schießt einen einfachen Pfeil und wird als einfacher Pfeil aufgenommen                       |

Die Bogen-Schlüssel an einem Item eines anderen Typs werden ins Log geschrieben und ignoriert. Das Modell gehört dir: Gib ihm die üblichen `pull`- und `pulling`-Überschreibungen, wie das Modell des Vanilla-Bogens sie hat.

### Abgeleitete Items

*items*

`<namespace>/items/*.json`

Ein abgeleitetes Item ist ein eigenes, echtes Item, das auf dem Verhalten eines anderen Items aufbaut. Nenne die Basis mit `item`, so wie eine Entity-Variante ihre `entity` nennt, und die Datei bekommt eine Kopie der Klasse und der Felder dieses Items unter ihrem eigenen Registernamen. Das Basis-Item bleibt unverändert. Von dort aus änderst du die Komponentenwerte des Items mit `components`, seine Felder mit `set`, lässt Methoden mit `returns` feste Werte liefern und trägst das Item mit `addTo` in eine Sammlung der Mod ein. Das funktioniert nur für Items: Ein Block-Item als Basis wird protokolliert und ausgelassen, abgeleitete Blöcke gibt es nicht. Das Item bezieht sein Modell wie jedes andere Item aus `assets/<ns>/models/item/<name>.json`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "components": {
    "minecraft:max_damage": 2000,
    "minecraft:rarity": "epic",
    "minecraft:enchantment_glint_override": true
  },
  "set": {
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true
  }
}
```

| Schlüssel     | Pflicht | Wert                                    | Standard | Was er macht                                                                                                                                                                  |
| ------------- | ------- | --------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | ja      | `<mod>:<item>`                          |          | Das zu kopierende Item. Es muss registriert sein, wenn das abgeleitete Item lädt, daher bei einer Mod, die es mitbringt, `requires` setzen                                    |
| `components`  | nein    | Objekt von Komponentenname zu Wert      | keiner   | Ändert die Komponentenwerte des Items. Siehe `components` unten                                                                                                               |
| `set`         | nein    | Objekt von gepunktetem Feldpfad zu Wert | keiner   | Schreibt echte Felder der Kopie. Siehe `set` unten                                                                                                                            |
| `returns`     | nein    | Objekt von Methodenname zu Konstante    | keiner   | Lässt Methoden der Kopie eine Konstante zurückgeben. Siehe `returns` unten                                                                                                    |
| `calls`       | nein    | Objekt von Methodenname zu Skript       | keiner   | Führt ein Skript aus, wenn eine Methode aufgerufen wird. Siehe `calls` unten                                                                                                  |
| `addTo`       | nein    | `<fully.qualified.Class>.<member>`      | keiner   | Fügt das neue Item einer statischen Sammlung einer anderen Klasse hinzu. Siehe `addTo` unten                                                                                  |
| `name`        | nein    | Text                                    | keiner   | Der Anzeigename, wie bei Entity-Varianten. Er wird als Komponente `minecraft:item_name` des Items gesetzt. Ein `returns`-Eintrag für `getName` hat Vorrang, und das Log warnt |
| `creativeTab` | nein    | Tab-Name                                | keiner   | Der Tab, in dem es erscheint                                                                                                                                                  |
| `requires`    | nein    | Array von Mod-IDs                       | keiner   | Lässt das Item weg, wenn eine aufgelistete Mod nicht geladen ist                                                                                                              |
| `inherits`    | nein    | die Datei des Eltern-Items              | keiner   | Übernimmt die Schlüssel des Elternteils. Ein `components`, `set` oder `returns` im Kind ersetzt das des Elternteils ganz, es wird nicht zusammengeführt                       |

Diese Schlüssel behalten auf einem abgeleiteten Item ihre übliche Bedeutung: `curioSlot` (und `bauble`), `wornEffects`, `wornAttributes`, `weight`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` und `needs`. Ein abgeleitetes Item mit `cooldown`, `firework`, `runs`, `script`, `scriptFile` oder `needs` führt sie bei einem Rechtsklick aus, in der Luft oder auf einem Block, nach dem eigenen Gebrauch des Basis-Items; ein Skript, das `"cancel"` zurückgibt, überspringt die Abklingzeit.

Diese Schlüssel tun bei einem abgeleiteten Item nichts, da sie zu einer RDPL-Item-Klasse gehören, die die Kopie nicht hat. Jeder vorhandene wird einmal protokolliert und ignoriert: `type`, `variants`, `runs`, `script`, `cooldown`, `rolls`, `rollStore`, `locates`, `locator`, `sleepingBag`, `firework`, `container`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket`, `passesTurn`, `record`, `seasonClock` und `holds`. Ihre Wirkung, sofern es eine gibt, steckt schon im Basis-Item, oder du schreibst sie mit `components`, `set` und `returns`.

#### Felder und Methoden benennen

Felder und Methoden schreibst du mit ihren Vanilla-Namen: `tier`, `isFoil`, `getEnchantmentValue`. Der Name wird zuerst in der Klasse des Basis-Items gesucht, dann in jeder Oberklasse darüber, und der erste Treffer wird verwendet. Bei einer Methode werden die Standardmethoden der Schnittstellen zuletzt durchsucht.

Eine Methode, die es mit mehreren Parameterlisten gibt, benennst du mit ihren Parametertypen in Klammern, mit einfachen Klassennamen und ohne Leerzeichen: `getName(ItemStack)`, oder `name(type,type)` bei zwei Parametern. Ein einfacher Name reicht, wenn nur eine Methode so heißt. Ist der Name mehrdeutig, listet das Log die Möglichkeiten auf. Ein Name, der nichts trifft, wird protokolliert und der Eintrag übersprungen.

Ältere Namen werden als Alias angenommen, damit ein Pack, das für eine andere Version geschrieben wurde, weiterhin lädt:

| Wo        | Alias                   | Liest als                               |
| --------- | ----------------------- | --------------------------------------- |
| `set`     | `toolMaterial`          | `tier`                                  |
| `set`     | `enchantability`        | `enchantmentValue`, im Werkzeugmaterial |
| `set`     | `maxUses`               | `uses`, im Werkzeugmaterial             |
| `set`     | `efficiency`            | `speed`, im Werkzeugmaterial            |
| `returns` | `hasEffect`             | `isFoil(ItemStack)`                     |
| `returns` | `getItemEnchantability` | `getEnchantmentValue()`                 |
| `returns` | `getContainerItem`      | `getCraftingRemainingItem(ItemStack)`   |

#### `components`

Die meisten Werte eines 1.21.1-Items sind keine Felder, sondern Datenkomponenten: wie viel Schaden es nimmt, seine Seltenheit, ob es glänzt, ob es verzaubert werden kann, was ein Werkzeug abbaut. `components` ist ein Objekt von Komponentenname zu Wert. Jeder Wert wird vom eigenen Codec dieser Komponente gelesen, daher wird er genau so geschrieben, wie die Komponente in einem `/give`-Befehl oder einem Datapack-Item steht, als JSON. `"minecraft:max_damage": 2000` setzt den Schaden, den ein Werkzeug nimmt, und `"minecraft:tool": { ... }` schreibt eine ganze Werkzeugkomponente mit ihren Regeln. Die Namen sind die registrierten Komponentennamen, auch die einer Mod.

Die Komponenten beginnen mit denen der Basis, und jeder Eintrag hier ersetzt eine davon. Ein Wert von `null` entfernt diese Komponente aus der Kopie, zum Beispiel macht `"minecraft:tool": null` eine Spitzhacke, die nicht schneller abbaut als die bloße Hand. Ein Name, der keine Komponente mit Codec ist, oder ein Wert, den ihr Codec ablehnt, wird mit der eigenen Meldung des Codecs protokolliert, und dieser Eintrag wird weggelassen. Die übrigen Einträge gelten weiterhin.

Werkzeug- und Rüstungswerte werden beim Bauen eines Items in Komponenten gelesen, daher ändert das Ändern des `tier`-Objekts sie nicht. Schreibe `minecraft:max_damage`, `minecraft:tool`, `minecraft:attribute_modifiers` und ähnliche stattdessen in `components`.

#### `set`

`set` ist nur für echte Felder gedacht: ein Objekt aus gepunkteten Feldpfaden und Werten. `"tier": ...` schreibt das Feld `tier` der Kopie. `"tier.enchantmentValue": 30` geht in das Objekt, das `tier` hält, und schreibt dort. Statische Felder werden nie geschrieben, weil alle Items die Änderung teilen würden. Alles, was eine Komponente ist, gehört in `components`, nicht hierher.

| JSON-Wert                  | Feldtyp                                              | Hinweise                                                                                                          |
| -------------------------- | ---------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------- |
| Zahl                       | `int`, `long`, `short`, `byte`, `float`, `double`    | Nur ganze Zahlen für die Ganzzahltypen, und der Wert muss in den Typ passen                                       |
| `true`, `false`            | `boolean`                                            |                                                                                                                   |
| Zeichenkette               | `String`, `char`                                     | Ein `char` nimmt eine Zeichenkette aus einem Zeichen                                                              |
| Zeichenkette               | ein Enum                                             | Ein Konstantenname, in Groß- oder Kleinschreibung                                                                 |
| Zeichenkette               | ein Werkzeugmaterial                                 | Ein einfacher Werkzeugmaterial-Name ohne Doppelpunkt: `wood`, `stone`, `iron`, `gold`, `diamond` oder `netherite` |
| Zeichenkette               | `ResourceLocation`                                   | `mod:name`                                                                                                        |
| Zeichenkette               | `Component`                                          | Klartext, so angezeigt, wie er geschrieben ist                                                                    |
| Zeichenkette               | `ItemStack`                                          | Ein Stapel, so geschrieben, wie Pack-Dateien Stapel sonst schreiben. Er darf nicht leer werden                    |
| Zeichenkette               | ein Registereintrag wie `Item`, `Block`, `Potion`    | Der Registername. Er muss registriert sein. `Holder<T>`- und `Supplier<T>`-Felder dieser Typen funktionieren auch |
| Array                      | ein Array, oder eine `List`, `Set` oder `Collection` | Jedes Element folgt dieser Tabelle. Ein Sammlungsfeld wird ganz ersetzt, nie ergänzt                              |
| Objekt                     | jedes andere Objekt                                  | Ein verschachteltes Objekt, siehe unten                                                                           |
| Zeichenkette `<ns>:<item>` | jedes andere Objekt                                  | Verwendet das Objekt wieder, das das abgeleitete Item am selben Pfad gebaut hat, siehe unten                      |
| Zeichenkette `#<ns>:<tag>` | ein `TagKey`-Feld                                    | Ein Tag des Registers des Feldes, etwa `#c:ingots/iron` für ein Item-Tag                                          |

Die Register, die eine Zeichenkette nennen kann, sind Items, Blöcke, Flüssigkeiten, Entity-Typen, Mob-Effekte, Tränke, Sounds, Attribute, Rüstungsmaterialien, Instrumente, Partikeltypen und Verzauberungen. Eine Verzauberung wird nachgeschlagen, sobald eine Welt läuft.

**Verschachtelte Objekte.** Ein JSON-Objekt unter `set` hat dieselben drei Schlüssel wie die Datei: `set`, `returns` und `addTo`. Es ändert eine Kopie des Objekts, das das Feld hält, damit das Basis-Item und alles andere, das dieses Objekt teilt, das Original behalten. Das ist Copy-on-Write: Nur die Objekte entlang eines Pfads, den du schreibst, werden kopiert, jedes andere Feld zeigt weiter auf dasselbe Objekt wie die Basis.

Ein Werkzeugmaterial wird als neues Werkzeugmaterial kopiert, wobei das Reparatur-Item erhalten bleibt. Seine Felder sind `uses`, `speed`, `attackDamageBonus` und `enchantmentValue`. Ein Werkzeugmaterial-Feld nimmt auch einen einfachen Namen, sodass `"tier": "netherite"` es ohne Kopieren setzt. Schreibe ein Werkzeugmaterial nur als Objekt, wenn du neue Werte willst. Jedes andere Enum als verschachteltes Objekt wird abgelehnt, ebenso ein Objekt aus einem `java.`-Paket. Arrays und Sammlungen werden nicht durchlaufen: Ein Pfad kann nicht durch sie hindurchgehen, und ein Sammlungsfeld wird ganz aus einem JSON-Array ersetzt.

Ein Record wird nicht als Objekt kopiert, aber ein gepunkteter Pfad kann durch ihn hindurchgehen: Der Record wird mit dem neuen Wert neu gebaut und zurückgesetzt. `"set": { "someRecord.size": 3 }` macht das. Ein Name, der kein Feld des Records ist, wird protokolliert.

Eine Zeichenkette `"<ns>:<item>"` an der Stelle eines Objekts verwendet das Objekt dieses abgeleiteten Items am selben Pfad wieder. Zwei abgeleitete Items können so ein Werkzeugmaterial teilen, und das genannte wird zuerst gebaut.

#### `returns`

`returns` ist ein Objekt von Methodenname zu der Konstante, die die Methode nun zurückgibt. Die Kopie überschreibt die Methode und gibt diesen Wert zurück. Zahlen, Wahrheitswerte und Zeichenketten werden direkt geschrieben. Ein `Component` nimmt Klartext, ein Enum seinen Konstantennamen, ein Item-Stapel oder ein Registereintrag seinen Namen als Zeichenkette. Diese werden erst nachgeschlagen, nachdem alle Items registriert sind, sodass sie ein Item nennen können, das später lädt. Ein Name, der am Ende immer noch nicht registriert ist, wird protokolliert, und das Basisverhalten bleibt.

Eine Methode wird abgelehnt, und der Eintrag weggelassen, wenn sie statisch, final, privat, paketprivat außerhalb des Pakets der Basis ist oder keinen Rückgabewert hat. Eine Konstante des falschen Typs wird ebenfalls abgelehnt. Ein verschachteltes Objekt unter `returns` funktioniert nur für Methoden ohne Argumente: Es ist eine Kopie dessen, was die Methode zurückgibt, nach dem Muster eines verschachtelten `set`-Objekts angepasst, und die Kopie ist das, was die Methode zurückgibt.

#### `calls`

`calls` führt ein Skript aus, wenn das Spiel eine Methode aufruft, statt eine Konstante zurückzugeben. Die Schlüssel nennen die Methoden wie bei `returns`, mit den Parametertypen, wenn der Name überladen ist. Jeder Wert ist ein Skript, wie jedes andere RDPL-Skript geschrieben: `script` für Inline-Code oder `scriptFile` für eine Datei unter `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "use": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,BlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Name   | Was das Skript bekommt                                                                                                                                 |
| ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `self` | Das Item selbst                                                                                                                                        |
| `args` | Ein JavaScript-Array der Argumente der Methode, in Reihenfolge                                                                                         |
| `rdpl` | Die Skript-API. Ihre Welt ist die Welt unter den Argumenten, falls eine vorhanden ist, sonst die Oberwelt, und ihr Spieler ist der Spieler unter ihnen |

Der Wert, mit dem das Skript endet, wird das Ergebnis der Methode, umgewandelt in den Rückgabetyp: eine Zahl für einen Zahlentyp, `true` oder `false` für einen Wahrheitswert, ein Objekt der richtigen Klasse, oder eine Zeichenkette für einen Item-Stapel, ein Enum oder einen Registereintrag, so wie `returns` sie liest. Endet ein Skript ohne Wert (`undefined`), schlägt es fehl oder gibt es einen Wert des falschen Typs zurück, läuft die Basismethode weiter, und das Log meldet das einmal pro Methode. Eine Methode ohne Rückgabewert ist hier erlaubt: Das Skript läuft an ihrer Stelle, und die Basismethode läuft nur, wenn das Skript fehlschlägt.

Das Skript läuft nur auf dem logischen Server. Wird eine Methode auf einem Client aufgerufen, läuft die Basismethode. Eine Methode wird abgelehnt, und der Eintrag weggelassen, wenn sie statisch, final, privat oder paketprivat außerhalb des Pakets der Basis ist. Wird eine Methode sowohl in `returns` als auch in `calls` genannt, hat `calls` Vorrang, und das Log sagt es.

#### `addTo`

`addTo` ist `<fully.qualified.Class>.<member>`. Das Mitglied ist ein statisches `Collection`-Feld oder ein statischer Getter ohne Argumente, mit den leeren Klammern geschrieben, etwa `com.example.Registry.items()`. Sobald alles registriert ist, wird das neue Item in diese Sammlung aufgenommen, falls es noch nicht darin ist, und nur wenn der Elementtyp der Sammlung das Item akzeptiert. Verwende es für eine Mod, die eine eigene Liste ihrer Items führt, damit die Kopie wie das Original behandelt wird. Innerhalb eines verschachtelten `set`-Objekts fügt derselbe Schlüssel dieses Objekt, etwa ein Werkzeugmaterial, einer Sammlung hinzu.

#### Was eine Kopie nicht bekommt

Eine Kopie ist ein eigenes Objekt, in das die Felder der Basis kopiert wurden. Deshalb werden folgende Dinge nicht übernommen:

- Identitätsprüfungen wie `== Items.IRON_PICKAXE` und `getClass`-Vergleiche. Code, der auf das Basis-Item prüft, erkennt die Kopie nicht.
- Registrierungen, die am Basis-Item hängen: sein Modell, sein Farbhandler, seine Tags, seine JEI-Einträge und seine Rezepte. Gib der Kopie eigene.
- Nebenwirkungen des Konstruktors, etwa eine Registrierung, die der Konstruktor der Basis vorgenommen hat.
- Felder, die nicht in `set` genannt sind. Veränderliche bleiben mit der Basis geteilt, sodass eine Liste oder Map in dem einen dieselbe Liste oder Map im anderen ist.

#### Reihenfolge und requires

Ein abgeleitetes Item, dessen Basis ein anderes abgeleitetes Item ist oder das das Objekt eines anderen wiederverwendet, wird danach gebaut. Hängen abgeleitete Items in einer Schleife voneinander ab, werden alle protokolliert und weggelassen. Ein abgeleitetes Item, dessen `requires` nicht erfüllt ist, wird übersprungen, daher braucht eine Basis aus einer anderen Mod dasselbe `requires`. Ein Item-Name, der bereits registriert ist, wird übersprungen.

Drei Dinge lassen das ganze Item weg: Die Basis fehlt, die Basis ist ein Block-Item, oder die Basisklasse ist final.

#### Beispiel: ein eigener Bohrkopf

Immersive Engineering hält die Werte jedes Bohrkopfs in einem Objekt, `perms`, das der Kopf-Item trägt. Ein abgeleitetes Item kopiert dieses Objekt, bevor es darauf schreibt, daher braucht ein eigener Kopf keinen Code und kein Skript. Kopiere den Stahlkopf von IE und setze die Werte, die du willst. Der Bohrer nimmt jedes Item, das ein Bohrkopf ist, also passt der neue Kopf in einen Bohrer wie die Köpfe von IE.

`data/mypack/items/drillhead_tungsten.json`

```json
{
  "item": "immersiveengineering:drillhead_steel",
  "requires": ["immersiveengineering"],
  "name": "Tungsten Drill Head",
  "set": {
    "perms.drillSize": 5,
    "perms.drillDepth": 2,
    "perms.drillSpeed": 14.0,
    "perms.drillAttack": 9.0,
    "perms.maxDamage": 20000,
    "perms.texture": "mypack:item/drill_tungsten",
    "perms.repairMaterial": "#c:ingots/iron",
    "perms.drillLevel": "netherite"
  }
}
```

Das Pack braucht neben der Item-Datei zwei Texturdateien. Beide färben eine Textur von IE um, daher liefert das Pack kein PNG mit.

`assets/mypack/textures/item/drillhead_tungsten.png.json` ist das Symbol des Kopfs. Das Item bezieht sein Modell aus dieser Textur, wie jedes Item eines Packs.

```json
{
  "extends": "immersiveengineering:textures/item/drillhead_steel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

`assets/mypack/textures/item/drill_tungsten.png.json` ist die Textur, die der Bohrer auf seinen Kopf zeichnet.

```json
{
  "extends": "immersiveengineering:textures/item/drill_diesel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

Was jeder Eintrag bewirkt:

| Eintrag                | Was er ändert                                                                                                  |
| ---------------------- | -------------------------------------------------------------------------------------------------------------- |
| `perms.drillSize`      | Breite und Höhe des Bereichs, den der Bohrer abbaut, in Blöcken                                                |
| `perms.drillDepth`     | Wie viele Blöcke tief er abbaut                                                                                |
| `perms.drillSpeed`     | Abbaugeschwindigkeit                                                                                           |
| `perms.drillAttack`    | Angriffsschaden                                                                                                |
| `perms.maxDamage`      | Wie viel Verschleiß der Kopf aushält, bevor er kaputtgeht                                                      |
| `perms.texture`        | Die Textur, die der Bohrer für diesen Kopf zeichnet: ein `mod:pfad` unter `textures/`, ohne Ordner und `.png`  |
| `perms.repairMaterial` | Die Items, die den Kopf reparieren. Eine Zeichenkette, die mit `#` beginnt, ist ein Item-Tag                   |
| `perms.drillLevel`     | Die Abbaustufe, ein Vanilla-Werkzeugmaterial-Name: `wood`, `stone`, `iron`, `gold`, `diamond` oder `netherite` |

`perms` ist ein Feld des Kopf-Items, daher geht `set` hinein und kopiert es zuerst. Der Stahlkopf von IE behält seine eigenen Werte.

Der Tooltip des Kopfs zeigt 5x5x2, Netherite, Geschwindigkeit 14, Angriff 9 und 20000 Haltbarkeit, und der Bohrer zeigt die neue Textur. Um die Stufe selbst zu ändern, schreibe den nackten Werkzeugmaterial-Namen. Ein Objekt unter `perms.drillLevel` macht eine Kopie des Werkzeugmaterials mit deinen Werten, und der Tooltip zeigt weiter den Namen des Werkzeugmaterials, von dem es stammt, etwa Diamond.

Gib dir den Kopf und einen Bohrer, der ihn hält:

```
/give @s mypack:drillhead_tungsten
/give @s immersiveengineering:drill[immersiveengineering:items=[{slot:0,item:{id:"mypack:drillhead_tungsten",count:1}}]]
```

Eine Kopie bekommt keine Rezepte von IE für den Stahlkopf, daher gib dem neuen Kopf ein eigenes Rezept.

#### Abgeleitete Blöcke

`<namespace>/blocks/*.json`

Ein abgeleiteter Block ist ein eigener, echter Block, der auf dem Verhalten eines anderen Blocks aufbaut. Er funktioniert wie ein abgeleitetes Item, mit `block` statt `item`: Die Datei bekommt eine Kopie der Klasse und der Felder des Basisblocks unter ihrem eigenen Registernamen, und der Basisblock bleibt unverändert. Eine Datei in `blocks/` mit einem `block`-Schlüssel wird als abgeleiteter Block gelesen. Die Kopie bekommt eigene Blockzustände mit denselben Eigenschaften und demselben Standardzustand wie die Basis und ihren eigenen Loot-Tabellennamen, sofern die Basis keinen nennt, dazu den erzeugten Blockstate, das Item-Modell und die Loot-Tabelle, damit der Block wie seine Basis gezeichnet wird und sich selbst fallen lässt.

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0, "explosionResistance": 60.0 }
}
```

| Schlüssel     | Pflicht | Wert                                    | Standard | Was er macht                                                                                                                                                                                                        |
| ------------- | ------- | --------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | ja      | `<mod>:<block>`                         |          | Der zu kopierende Block. Er muss registriert sein, wenn der abgeleitete Block lädt, daher `requires` für einen Mod setzen, der ihn mitbringt                                                                        |
| `set`         | nein    | Objekt von gepunktetem Feldpfad zu Wert | keiner   | Schreibt Felder der Kopie, geschrieben wie `set` bei einem abgeleiteten Item. Es wird angewendet, bevor die Blockzustände gebaut werden                                                                             |
| `returns`     | nein    | Objekt von Methodenname zu Konstante    | keiner   | Lässt Methoden der Kopie eine Konstante zurückgeben, geschrieben wie `returns` bei einem abgeleiteten Item                                                                                                          |
| `calls`       | nein    | Objekt von Methodenname zu Skript       | keiner   | Führt ein Skript aus, wenn das Spiel eine Methode der Kopie aufruft, geschrieben wie `calls` bei einem abgeleiteten Item, etwa `useWithoutItem`. Ein Skript, das nichts zurückgibt, lässt das Basisverhalten laufen |
| `name`        | nein    | Text                                    | keiner   | Der Anzeigename des Blocks und seines Items. Ein `getName`-Eintrag in `returns` hat für den Block Vorrang                                                                                                           |
| `creativeTab` | nein    | Tab-Name                                | keiner   | Der Creative-Tab, der das Item des Blocks auflistet                                                                                                                                                                 |
| `addTo`       | nein    | `<fully.qualified.Class>.<member>`      | keiner   | Fügt den neuen Block einer statischen Sammlung einer anderen Klasse hinzu, geschrieben wie `addTo` bei einem abgeleiteten Item                                                                                      |
| `requires`    | nein    | Array von Mod-IDs                       | keiner   | Lässt den Block weg, wenn ein aufgelisteter Mod nicht geladen ist                                                                                                                                                   |
| `inherits`    | nein    | die Datei des Eltern-Blocks             | keiner   | Übernimmt die Schlüssel des Elternteils. Ein `set` im Kind ersetzt das des Elternteils ganz, es wird nicht zusammengeführt                                                                                          |

Feldnamen, Methodennamen, verschachtelte Objekte und die Regeln, was eine Kopie nicht bekommt, sind dieselben wie bei einem abgeleiteten Item oben. Ein Blockname, der schon registriert ist, wird übersprungen. Bei einem abgeleiteten Block heißen die Log-Zeilen unten, die `Derived item {}` sagen, `Derived block {}`.

Eine Kopie eines Pack-`container`- oder Detektorblocks verhält sich wie ihre Basis, aber Behälter-Verknüpfungen werden nicht übernommen: sie bleiben bei der Basis. Eine Detektor-Kopie löst den Detektornamen der Basis aus. Das Log warnt vor beidem.

#### Log-Meldungen

`{}` steht für einen Namen oder Wert, den das Log einsetzt.

| Meldung                                                                                                                   | Bedeutung                                                                                            |
| ------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` fehlt oder ist kein Item-Name                                                                 |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set`, `returns`, `calls` oder `components` ist kein Objekt                                          |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Ein Schlüssel aus der obigen Liste steht an einem abgeleiteten Item                                  |
| `An item named {} is already registered, skipping the pack definition`                                                    | Der Registername ist belegt                                                                          |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | Das Basis-Item existiert nicht, `requires` für dessen Mod ergänzen                                   |
| `Derived item {} is based on {}, a block item, and derived blocks are not supported, leaving it out`                      | Die Basis ist ein Block-Item                                                                         |
| `A block named {} is already registered, skipping the pack definition`                                                    | Der Registername des abgeleiteten Blocks ist belegt                                                  |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | Der Registername des Items des Blocks ist belegt, daher hat der Block kein Item                      |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | Der Basisblock hat kein Block-Item zum Kopieren, daher hat der abgeleitete Block keins               |
| `Derived block {} could not make its item, leaving it out`                                                                | Ein Fehler hat das Item des Blocks gestoppt, der Stacktrace folgt                                    |
| `Derived block {} found no blockstate of {} to copy, so it draws as the missing model`                                    | Die Blockstate-Datei des Basisblocks konnte nicht gelesen werden                                     |
| `Registered {} derived block(s) from packs`                                                                               | Die Zusammenfassungszeile mit der Anzahl der erzeugten abgeleiteten Blöcke                           |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | Die Basisklasse ist final                                                                            |
| `Could not make a class for derived item {}`                                                                              | Die Klasse der Kopie konnte nicht definiert werden, der Stacktrace folgt                             |
| `Derived item {} could not be made, leaving it out`                                                                       | Ein anderer Fehler hat das Item gestoppt, der Stacktrace folgt                                       |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Eine Schleife über Basen oder wiederverwendete Objekte, jedes Item darin wird weggelassen            |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` und ein `getName`-Eintrag in `returns` sind beide gesetzt                                     |
| `Derived item {} could not take its components, the base components stay: {}`                                             | Das Anwenden der `components` des Items ist fehlgeschlagen, die Ursache folgt                        |
| `Derived item {} sets the component {}, which is no component with a codec, leaving it out`                               | Ein Name in `components` ist keine registrierte Komponente, oder die Komponente hat keinen Codec     |
| `Derived item {} sets the component {} to {}, which is {}, leaving it out`                                                | Der Codec der Komponente hat den Wert abgelehnt, seine eigene Meldung folgt                          |
| `{} has no field named {}`                                                                                                | Ein Pfad in `set` nennt kein Feld                                                                    |
| `{} has no method named {}`                                                                                               | Ein Name in `returns` oder `calls` trifft keine Methode                                              |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Eine überladene Methode braucht `name(type,type)`                                                    |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Zwei `returns`-Schlüssel nennen dieselbe Methode                                                     |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | Die Methode wird abgelehnt: sie ist statisch, final, privat, paketprivat oder gibt nichts zurück     |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | Die Konstante hat den falschen Typ für die Methode                                                   |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Ein Stapel oder Registereintrag in `returns` nennt etwas, das nie registriert wurde                  |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Ein verschachteltes Objekt bei einer Methode mit Parametern                                          |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Es gibt kein Quellobjekt zum Kopieren                                                                |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | Die Methode hat an der Basis null zurückgegeben                                                      |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | Die Methode wird abgelehnt: sie ist statisch, final, privat oder paketprivat                         |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | Der Wert von `calls` ist kein Objekt mit genau einem `script` oder `scriptFile`                      |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Eine Methode ist in `returns` und `calls` genannt, und nur das Skript läuft                          |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Zwei `calls`-Schlüssel nennen dieselbe Methode                                                       |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | Das Skript ließ sich nicht kompilieren oder warf einen Fehler, einmal pro Methode protokolliert      |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | Der Wert lässt sich nicht in den Rückgabetyp der Methode umwandeln, einmal pro Methode protokolliert |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Der Aufruf der Methode an der Basis ist fehlgeschlagen                                               |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Das Schreiben eines Feldes ist fehlgeschlagen, die Ursache folgt                                     |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Ein Pfad geht durch ein Feld, das null ist                                                           |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | Der Pfad endet auf einem statischen Feld                                                             |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Ein verschachteltes Objekt an einem Feld, das null ist                                               |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | Der Wert passt nicht zum Typ des Feldes, siehe die Werttabelle                                       |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | Ein `#`-Wert in einem Tag-Feld nennt kein Tag, das der Register bauen kann                           |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Ein wiederverwendetes Objekt existiert an diesem Pfad nicht                                          |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Ein Pfad oder ein verschachteltes Objekt geht in ein Array oder eine Sammlung                        |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Ein Enum, ein Record als verschachteltes Objekt oder ein `java.`-Objekt als verschachteltes Objekt   |
| `Derived item {} sets {}, but there is no field named {} there, leaving it out`                                           | Ein Pfad durch einen Record nennt ein Feld, das der Record nicht hat                                 |
| `Derived item {} sets {}, but paths do not go through {}, leaving it out`                                                 | Ein Pfad geht in ein Recordfeld, das keinen Record hält                                              |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Ein verschachteltes Objekt hat einen anderen Schlüssel als `set`, `returns` und `addTo`              |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Ein verschachteltes `set` oder `returns` ist kein Objekt                                             |
| `Could not make a material named {} for derived item {}`                                                                  | Das Kopieren des Werkzeugmaterials ist fehlgeschlagen                                                |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` hat keine Klasse und kein Mitglied                                                           |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | Das Mitglied wurde nicht gefunden                                                                    |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | Das Mitglied ist keine Sammlung                                                                      |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | Der Elementtyp der Sammlung akzeptiert das Item nicht                                                |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` ist fehlgeschlagen, etwa weil die Klasse nicht existiert                                     |
| `Registered {} derived item(s) from packs`                                                                                | Die Zusammenfassungszeile mit der Anzahl gebauter Items                                              |

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](02-how-packs-work.md) · [Weiter →](03-blocks-and-items-2.md)
