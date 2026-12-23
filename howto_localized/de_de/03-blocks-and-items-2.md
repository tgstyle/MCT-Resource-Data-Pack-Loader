[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](03-blocks-and-items-1.md) · [Weiter →](04-crafting-loot-and-trade.md)

## Items

*blöcke und items*

`<namespace>/items/*.json`

Der Pfad der Datei ist der Registry-Name des Items, `mypack/items/ruby.json` registriert also `mypack:ruby`. Die Schlüssel in `variants` benennen die Metadatenwerte dieses einen Items, und das Modell zu jedem liegt unter `models/item/ruby/<key>.json`.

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
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "rocket": "mypack:supply_rocket",
  "attackReach": 5.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": { "window": 40, "steps": [{ "damage": 1.0 }, { "damage": 1.5 }] },
  "fireSeconds": 10,
  "finisher": { "targets": ["minecraft:skeleton"], "health": 1.0, "damage": 150.0, "damageType": "fireworks", "push": { "horizontal": 2.0, "vertical": 4.0 } },
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" },
  "fallImmune": true,
  "explosionResistance": 0.1,
  "knockbackResistance": 0.6,
  "attractItems": { "radius": 6.0, "strength": 0.004 },
  "heldSound": "mypack:beam_hum",
  "onHit": [{ "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }],
  "unbreakable": false,
  "noBlockBreak": false,
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "bauble": "ring",
  "wornEffects": [{ "potion": "minecraft:night_vision", "amplifier": 0, "ambient": false, "showParticles": false }],
  "wornAttributes": [{ "attribute": "generic.maxHealth", "amount": 2.0, "operation": 0 }],
  "needs": { "advancement": "mypack:story/ruby", "team": "miners" },
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "meta": 0,
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "oreDict": ["foodRuby"],
      "potion": "minecraft:speed,600,1",
      "potions": [{ "potion": "minecraft:regeneration", "duration": 100, "amplifier": 0, "chance": 50 }]
    },
    "dried_ruby_apple": { "meta": 1, "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Item-Typen

*items*

| Typ                 | Was du bekommst                                                                                                                                                       |
| ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`             | Ein einfaches Item. Wird genommen, wenn `type` fehlt                                                                                                                  |
| `food`              | Wird gegessen, mit Hunger und Sättigung                                                                                                                               |
| `drink`             | Wird getrunken statt gegessen und lässt ein leeres Behältnis zurück                                                                                                   |
| `tool`              | Spitzhacke, Axt, Schaufel oder Schwert aus einem Material                                                                                                             |
| `armor`             | Helm, Brustpanzer, Beinschutz oder Stiefel aus einem Material                                                                                                         |
| `seed`              | Pflanzt eine deiner Feldfrüchte                                                                                                                                       |
| `potion`            | Wendet beim Benutzen deine Trankeffekte an                                                                                                                            |
| `portway`           | Reist zu einem Wegportal: öffnet das Menü aller Ziele oder geht zu dem, an das er gebunden ist. Siehe [Wegportale](03-blocks-and-items-1.md#wegportale)               |
| `potion_bottle`     | Fasst deine Trankarten und zeigt sie in einem Kreativtab                                                                                                              |
| `container_upgrade` | Verwandelt einen platzierten Behälter in einen größeren und behält seinen Inhalt. Siehe [Einen Behälter aufwerten](03-blocks-and-items-1.md#einen-behälter-aufwerten) |
| `rocket`            | Stellt eine deiner Galacticraft-Raketenvarianten auf eine Startrampe                                                                                                  |
| `record`            | Eine Musik-CD, die in einer Jukebox läuft. Ihre `jukebox`-Schlüssel stehen unten                                                                                      |
| `bow`               | Ein Bogen mit eigener Haltbarkeit, Reparatur-Item, Pfeilschaden, Pfeilgeschwindigkeit, Zugzeit und Streuung. Seine Schlüssel stehen unten                             |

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

Ein `rocket` nennt mit `rocket` die Entity-Variante, die es aufstellt. Es braucht Galacticraft, und ohne Galacticraft oder ohne `rocket` registriert es nichts, und das Log sagt es. Siehe Galacticraft-Raketen unter Entity-Varianten.

Ein `record` ist eine Musik-CD. Sein `jukebox`-Objekt nennt das Lied und wie es sich in einer Jukebox verhält.

```json
{
  "type": "record",
  "jukebox": {
    "sound": "mypack:song_one",
    "ticks": 2400,
    "comparator": 7
  }
}
```

| Schlüssel            | Pflicht | Wert             | Standard                      | Was er macht                                                                                                                                                                                                                 |
| -------------------- | ------- | ---------------- | ----------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jukebox.sound`      | ja      | Sound-ID         | keiner                        | Das Lied, das die Jukebox abspielt. Ohne es wird ein Fehler geloggt, und das Item wird nicht registriert                                                                                                                     |
| `jukebox.ticks`      | nein    | int, 1 oder mehr | das Lied endet nie von selbst | Die Länge des Lieds in Ticks. 1.12.2 ignoriert sie, da eine Jukebox dort ein Lied nie von selbst beendet                                                                                                                     |
| `jukebox.comparator` | nein    | 0 bis 15         | siehe unten                   | Die Stufe, die ein Komparator aus einer Jukebox liest, in der die CD liegt. Fehlt sie, behält 1.12.2 die Vanilla-Stufe, und 1.20.1 und neuer geben 1. Ein Wert außerhalb von 0 bis 15 wird geloggt und wie fehlend behandelt |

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

Ein schlichtes Item mit `locates` ist ein Ortungskompass. Ein Rechtsklick sucht den nächsten Ort dieses Namens und richtet das Item darauf aus; der Halter erfährt, wo sich die Nadel eingependelt hat. Der Name ist eine Vanilla-Struktur wie `Village`, eine Biom-ID wie `minecraft:river` oder ein per `locateAs` registrierter Name. Das Item stapelt sich nur einzeln, und `cooldown` legt fest, wie lange es eine weitere Suche verweigert.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "cooldown": 100,
  "variants": {
    "seeker": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

Das Ziel wird im Stack gespeichert, das Item zeigt also bis zum nächsten Rechtsklick darauf und dreht sich in jeder anderen Dimension. Die Nadel zeichnet das eigene Modell des Items, das dieselbe `angle`-Überschreibung wie der Vanilla-Kompass nutzt, einen Eintrag pro Bild:

`assets/mypack/models/item/seeker/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:items/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

Ein einfaches Item mit `sleepingBag` ist ein Schlafsack. Wer nachts einen Rechtsklick auf die Oberseite eines festen Blocks macht, legt sich auf den Block darüber. Es gelten dieselben Bedingungen wie bei einem Bett: Nacht, eine Dimension, in der geschlafen werden darf, und kein feindliches Wesen im Umkreis von acht Blöcken. Die Nacht wird übersprungen, sobald alle Spieler schlafen, genau wie bei Betten. Das Aufwachen ändert den Spawnpunkt nicht, und der Schlafsack bleibt im Inventar. `cooldown` verhindert, dass er sofort wieder benutzt wird.

### Item-Dateischlüssel

*items*

`<namespace>/items/*.json`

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
  ]
}
```

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.endereye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Ein `locates`-Name, der mit `#` beginnt, ist ein Tag, für das diese Version keine Strukturtags hat: das Item wird ohne `locates` registriert, und das Log meldet es.

| Schlüssel             | Pflicht           | Wert                                                         | Standard                   | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| --------------------- | ----------------- | ------------------------------------------------------------ | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | ja                | Objekt aus Variantenname zu Variante                         |                            | Ein Eintrag pro Metadatenwert. Der Schlüssel benennt diesen Wert im Blockstate, im Modellpfad und im Sprachschlüssel. Der Registry-Name kommt aus dem Pfad der Datei selbst                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `type`                | nein              | einer der Typen oben                                         | `basic`                    | Welchen Typ das Item annimmt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `creativeTab`         | nein              | Tab-Name                                                     | keiner                     | Der Tab, in dem es auftaucht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `material`            | tool, armor       | Materialname                                                 | keiner                     | Aus welchem deiner Materialien es gemacht ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `toolClass`           | Werkzeug          | `pickaxe`, `axe`, `shovel`, `sword`, `hoe`                   | keine                      | Welches Werkzeug es ist. Eine `hoe` ist eine Vanilla-Hacke aus dem Material: Sie bearbeitet Erde wie die Hacke des Spiels, und `attackSpeed` gilt nicht für sie                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `durability`          | Bogen             | Ganzzahl, 0 oder mehr                                        | `384`                      | Schüsse, bevor ein Bogen bricht. Siehe [Item-Typen](#item-typen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `repair`              | Bogen             | Item-ID oder `#`-Erzname                                     | keine                      | Was einen Bogen repariert. Siehe [Item-Typen](#item-typen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `damage`              | Bogen             | Fließkommazahl                                               | `1.0`                      | Multipliziert den Schaden eines Pfeils. Siehe [Item-Typen](#item-typen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `velocity`            | Bogen             | Fließkommazahl                                               | `1.0`                      | Multipliziert die Geschwindigkeit eines Pfeils. Siehe [Item-Typen](#item-typen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `drawTime`            | Bogen             | Fließkommazahl                                               | `1.0`                      | Skaliert die volle Spannzeit. Siehe [Item-Typen](#item-typen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `inaccuracy`          | Bogen             | Fließkommazahl                                               | `1.0`                      | Wie weit Pfeile abweichen. Siehe [Item-Typen](#item-typen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `ammo`                | Bogen             | Liste von Item-IDs                                           | jeder Pfeil                | Was den Bogen lädt. Siehe [Item-Typen](#item-typen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `slot`                | armor             | `head`, `chest`, `legs`, `feet`                              | keiner                     | Wo es getragen wird. `helmet`, `chestplate`, `leggings` und `boots` gehen auch                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `eat`                 | food              | boolean                                                      | `false`                    | `true`: Nutzt die Ess-Animation. `false`: Das tut er nicht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `alwaysEdible`        | food              | boolean                                                      | `false`                    | `true`: Lässt sich auch bei voller Hungerleiste essen. `false`: Nur bei Hunger, wie in Vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `useDuration`         | drink, potion     | int, Ticks                                                   | `32`                       | Für `drink` und `potion`: wie lange das Trinken dauert, in Ticks (20 Ticks = 1 Sekunde). Andere Typen ignorieren es                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `attackReach`         | nein              | float, Blöcke                                                | `3.0`                      | Wie weit ein Schlag mit dem Item in der Haupthand reicht. Gilt auch für Rechtsklicks auf Kreaturen. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `sweep`               | nein              | Objekt                                                       | keine                      | Verletzt bei einem Schlag mit voller Stärke auch andere Kreaturen in der Umgebung. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `combo`               | nein              | Objekt                                                       | keine                      | Schläge höchstens `window` Ticks nacheinander durchlaufen `steps`. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `fireSeconds`         | nein              | int, 0 oder mehr                                             | `0`                        | Ein Treffer setzt das Ziel so viele Sekunden in Brand. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `fireSkips`           | nein              | Liste von Entitäts-IDs oder Arten                            | keine                      | Mobs, die ein gelandeter Schlag nie in Brand setzt, etwa die, die `finisher` schon behandelt. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `finisher`            | nein              | Objekt                                                       | keine                      | Ein Finishing-Schlag gegen die genannten Mobs, nach dem Schlag am Ende des Ticks. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `chargeLeap`          | nein              | Objekt                                                       | keiner                     | Benutzen halten und loslassen schleudert den Spieler nach vorn. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `landingSlam`         | nein              | Objekt                                                       | keiner                     | Eine Landung nach genug Flugzeit verursacht Schaden und trifft alles in der Nähe. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `fallImmune`          | nein              | boolean                                                      | `false`                    | Nur Rüstung. `true` an einem `feet`-Teil: Wer es trägt, nimmt keinen Fallschaden. Ein anderer Slot oder ein anderer Typ meldet einen Fehler, und der Schlüssel wird ignoriert                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `explosionResistance` | nein              | Zahl von 0 bis 1                                             | `0`                        | Nur Rüstung. Der Anteil des Explosionsschadens, der abgezogen wird; `0.1` sind zehn Prozent. Über die getragenen Teile addiert und bei `1` begrenzt. Er wird vor den Rüstungspunkten abgezogen                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `knockbackResistance` | nein              | Zahl von 0 bis 1                                             | `0`                        | Nur Rüstung. Rückstoßresistenz, die solange hinzukommt, wie das Teil in seinem eigenen Slot getragen wird; `0.6` sind sechzig Prozent, `1` bedeutet gar keinen Rückstoß. Sie addiert sich zur allgemeinen Rückstoßresistenz des Trägers und entfällt, sobald das Teil abgelegt wird                                                                                                                                                                                                                                                                                                                                             |
| `attractItems`        | nein              | Objekt                                                       | keiner                     | Zieht heruntergefallene Items jeden Tick zum Halter: bei Rüstung, solange sie getragen wird, bei jedem anderen Item, solange es in der Haupthand ist. Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `heldSound`           | nein              | Geräuschname                                                 | keiner                     | Ein Geräusch, das für den Spieler in einer Schleife läuft, der den Gegenstand in einer der Hände hält, etwa das Summen eines Strahlenschwerts, und das sofort endet, wenn er gewechselt oder weggesteckt wird. Nur der Träger hört es, und es spielt in voller Lautstärke ohne Richtung. Außer dem `sounds.json`-Eintrag, der die Datei nennt, braucht das Geräusch keinen eigenen                                                                                                                                                                                                                                              |
| `onHit`               | nein              | Liste von Objekten                                           | keiner                     | Jeder Eintrag wendet einen Trank-Effekt und/oder Flächenschaden an, wenn ein Schlag trifft. Siehe [Waffen](#waffen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `unbreakable`         | nein              | `true` oder `false`                                          | `false`                    | Das Item nutzt sich nicht ab und zeigt keine Haltbarkeitsleiste                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `noBlockBreak`        | nein              | `true` oder `false`                                          | `false`                    | Ein Schwung mit dem Item in der Haupthand bricht keinen Block, wie ein Kreativ-Schwert es tut                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `attackSpeed`         | nein              | float                                                        | passend zur Werkzeugklasse | Für `tool` das Angriffstempo-Attribut, ein Schwert liegt bei `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `cooldown`            | nein              | Ganzzahl, Ticks                                              | `0`                        | Für `food`, `drink` und `potion`: wie lange das Item nach dem Verzehr die erneute Benutzung verweigert; bei einem Item mit `rolls` die Zeit zwischen zwei Würfen; bei einem Item mit `runs` die Zeit bis zum nächsten Rechtsklick, angezeigt als der Abklingbalken des Vanilla-Items                                                                                                                                                                                                                                                                                                                                            |
| `container`           | Essen, Trank      | Itemname                                                     | keiner                     | Was übrig bleibt, etwa eine Flasche oder eine Schale, und zurückgegeben wird, wenn das letzte Item eines Stacks verzehrt wird                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `crop`                | seed              | Blockname                                                    | keiner                     | Die Feldfrucht, die es pflanzt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `soil`                | seed              | Blockname                                                    | `minecraft:farmland`       | Worauf es gepflanzt werden kann                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `portway`             | portway           | Objekt                                                       | keine                      | Die Einstellungen eines Reisegegenstands: die [Wegportal-Schlüssel](03-blocks-and-items-1.md#wegportale), die für eine Reise gelten, dazu `consume` und `bind`. Siehe [Reisegegenstände](03-blocks-and-items-1.md#reisegegenstände)                                                                                                                                                                                                                                                                                                                                                                                             |
| `upgrade`             | container_upgrade | Objekt                                                       | keines                     | Die Einstellungen eines Behälter-Aufwertungsgegenstands: `paths`, `consume` und `unopenedLoot`. Siehe [Einen Behälter aufwerten](03-blocks-and-items-1.md#einen-behälter-aufwerten)                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `rocket`              | rocket            | `namespace:name`                                             | keine                      | Die Entity-Variante, die es aufstellt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `rolls`               | nein              | `coin`, `d6`, `2d6+1`, ein Würfel oder ein Deck              | keine                      | Bei einem einfachen Item würfelt ein Rechtsklick wie `/rdplserver game` und sagt es dem Standardpublikum des Packs. Siehe [Würfel und Decks](08-game-modes.md#würfel-und-decks)                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `rollStore`           | nein              | Name eines Punkteziels                                       | keine                      | Für einen Gegenstand mit `rolls` das Punkteziel, das bei jeder Benutzung die Summe des Wurfs als Punktestand des Besitzers übernimmt. Existiert das Ziel nicht, wird der Wurf mit einer Chatzeile abgelehnt                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `bauble`              | nein              | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | keiner                     | Der Baubles-Slot, in dem das Item getragen werden kann, bei jedem Item-Typ. Wird ignoriert, wenn Baubles nicht installiert ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `locates`             | nein              | `Village`, `minecraft:river`                                 | keine                      | Bei einem schlichten Item sucht ein Rechtsklick den nächsten Ort dieses Namens und richtet das Item wie einen Kompass darauf aus. Der Name ist eine Vanilla-Struktur oder ein Vanilla-Biom oder ein per `locateAs` registrierter Name. Das Item stapelt sich nur einzeln. Siehe den Absatz zum Ortungskompass darüber                                                                                                                                                                                                                                                                                                           |
| `locatesEye`          | nein              | boolean                                                      | `false`                    | `true`: Bei einem Item, das `locates`, wirft ein Rechtsklick, der den Ort findet, außerdem ein Enderauge vom Halter in Richtung des Ortes, das wie ein Vanilla-Enderauge fliegt                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `locatesSound`        | nein              | Sound-Event-ID                                               | keiner                     | Bei einem Item, das `locates`, ein Sound, der dem Halter bei jedem Rechtsklick vorgespielt wird, etwa `minecraft:entity.endereye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `locatesRange`        | nein              | int, Blöcke                                                  | `0`                        | Bei einem Item, das `locates`, wie weit der Ort entfernt sein darf, flach vom Halter aus gemessen. Ein weiter entfernter Ort gilt als nicht gefunden. `0` setzt kein Limit                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `passesTurn`          | nein              | boolean                                                      | `false`                    | `true`: Bei einem einfachen Item gibt ein Rechtsklick den Zug seines Halters ab, wie `/rdplserver game pass`. `false`: Das tut er nicht. Siehe [Züge](08-game-modes.md#züge)                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `wornEffects`         | nein              | Liste von Effekten                                           | keine                      | Trankeffekte, die auf dem Träger liegen, solange das Item in seinem Baubles-Slot steckt oder, bei einem Rüstungs-Item, in seinem Rüstungsslot getragen wird, als `potion`, `amplifier`, `ambient` und `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                           |
| `wornAttributes`      | nein              | Liste von Attributänderungen                                 | keine                      | Attributänderungen, die auf dem Träger liegen, solange das Item in seinem Baubles-Slot steckt oder, bei einem Rüstungs-Item, in seinem Rüstungsslot getragen wird, als `attribute`, `amount` und `operation`                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `sleepingBag`         | nein              | boolean                                                      | `false`                    | `true`: Bei einem einfachen Item legt ein Rechtsklick auf die Oberseite eines festen Blocks den Halter zum Schlafen hin und überspringt die Nacht, wie ein Bett es tut. Er setzt nie den Spawnpunkt und wird nicht verbraucht. Es funktioniert nur, wo Schlafen erlaubt ist. Bei `locates`, `rolls` oder `passesTurn` wird er ignoriert. `false`: Ein Rechtsklick legt den Halter nicht schlafen                                                                                                                                                                                                                                |
| `firework`            | nein              | Objekt                                                       | keines                     | Ein Rechtsklick startet oder zündet ein Feuerwerk, bei jedem Item-Typ. Siehe [Feuerwerk](#feuerwerk)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `runs`                | nein              | Funktions-ID                                                 | keine                      | Ein Rechtsklick, in der Luft oder auf einen Block, führt die Funktion als und am Halter aus, auf dem Server. Es wirkt bei einfachen Items und läuft nach dem festen Gebrauch von `rolls`, `locates`, `passesTurn` oder `sleepingBag`, wenn das Item einen hat. Werkzeug-, Rüstungs- und Container-Items behalten ihren eigenen Rechtsklick. Ein Essen-, Trank- oder Zaubertrank-Item führt sie aus, sobald das Item verzehrt ist, und ein Skript, das `"cancel"` zurückgibt, überspringt die Abklingzeit. Eine Funktion, die kein Pack liefert, wird geloggt, und nichts läuft. Ohne sie tut der Rechtsklick, was er vorher tat |
| `script`              | nein              | Text                                                         | keiner                     | Ein Skript für den Rechtsklick, siehe [Skripte](09-control-1.md#skripte). Es darf zusammen mit `runs` gesetzt werden. Ein Skript, dessen Ergebnis `"cancel"` ist, überspringt die Abklingzeit des Items                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `needs`               | nein              | Objekt                                                       | keiner                     | Was ein Spieler erfüllen muss, um das Item überhaupt zu nutzen. Ein Spieler, der es nicht erfüllt, kann mit dem Item weder einen Rechtsklick ausführen noch zuschlagen, und ihm wird gesagt, dass er es noch nicht nutzen kann. Die Schlüssel sind `advancement` und die dauerhaften Schlüssel des `unlock` eines Tors: `team`, `notTeam`, `anyTeam`, `tag`, `objective` mit `scoreAtLeast` und `scoreOf`. Siehe das Beispiel oben                                                                                                                                                                                              |
| `scriptFile`          | nein              | Pfad                                                         | keiner                     | Dasselbe, als Pfad unter `scripts/`, der auf `.js` endet, siehe [Skripte](09-control-1.md#skripte)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `requires`            | nein              | Liste von Mod-IDs oder Pack-Namespaces                       | keine                      | Die Datei wird übersprungen, wenn nicht alle da sind                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `weight`              | nein              | Zahl ab 0                                                    | keine                      | Traggewicht eines dieser Items (bei einem Block das seines Items), in der Einheit der Gewichtsdateien. Schlägt jeden Eintrag in den Gewichtsdateien. Siehe [Item-Gewichte](04-crafting-loot-and-trade.md#item-gewichte)                                                                                                                                                                                                                                                                                                                                                                                                         |
| `fireResistant`       | nein              | `true` oder `false`                                          | `false`                    | `true`: das abgelegte Item brennt nicht in Feuer oder Lava                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `rarity`              | nein              | `common`, `uncommon`, `rare`, `epic` oder eine Chatfarbe     | `common`                   | Setzt die Seltenheit des Items, die seine Namensfarbe bestimmt. Eine Farbe wie `gold` oder `dark_purple` funktioniert ebenfalls. Hat Vorrang vor der `rarity` jeder Variante. Ein unbekannter Name meldet einen Fehler im Log, und das Item wird `common`                                                                                                                                                                                                                                                                                                                                                                       |
| `rarityWhen`          | nein              | Liste von Objekten                                           | keine                      | Eine Seltenheit, die vom Stack abhängt. Jeder Eintrag hat eine `rarity`, wie oben geschrieben, und `nbt` (SNBT, die die Daten des Stacks enthalten müssen), `damage` (die Metadaten des Stacks) oder beides. Der erste Eintrag, der passt, gewinnt und hat Vorrang vor `rarity`                                                                                                                                                                                                                                                                                                                                                 |
| `glint`               | nein              | boolean                                                      | unverändert                | `true`: Das Item zeigt immer den Verzauberungsglanz. `false`: Es zeigt ihn nie, auch wenn es verzaubert ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `enchantability`      | nein              | int, 0 oder mehr                                             | unverändert                | Wie gut die Verzauberungen sind, die ein Verzauberungstisch dem Item gibt, bei jeder Art von Item. Gold ist 22                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `full3d`              | nein              | boolean                                                      | unverändert                | `true`: wird wie ein Werkzeug oder Schwert gehalten. `false`: wird wie ein einfaches Item gehalten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `attributes`          | nein              | Objekt                                                       | keine                      | Attributmodifikatoren, die zu denen des Items hinzukommen, etwa `{"generic.attackDamage": 4}`. Die lange Form, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, legt außerdem `operation` (`0` bis `2`) und `slot` fest: `mainhand`, `offhand`, `feet`, `legs`, `chest` oder `head`. Ohne Slot gilt der natürliche Slot des Items: der Rüstungsslot bei Rüstung, Nebenhand bei einem Schild, sonst Haupthand. Die Modifikatoren addieren sich zu denen des Items, daher zeigt ein Eisenschwert mit `+4` Angriffsschaden `1 + 5 + 4 = 10`                                                                  |
| `repair`              | nein              | `false`, oder eine Item-ID, `ns:id:meta`, `#ore` oder `*`    | keine                      | `false` verweigert die Reparatur am Amboss, zwei gleiche Items lassen sich aber weiter kombinieren. Ein Text ist das Material, das das Item repariert, zu den Vanilla-Kosten. `true` oder ein leerer Text meldet einen Fehler im Log und lässt die Reparatur unberührt. Die `repair` des Items gewinnt gegen jede Amboss-Regeldatei und funktioniert auch bei ausgeschaltetem Amboss-Schalter. Bei einem `bow` bleibt ein Text das eigene Reparaturmaterial des Bogens, wie bisher                                                                                                                                              |

`attractItems` nimmt `radius` in Blöcken (`4.0`, 0,5 bis 32) und `strength`, wie stark jeder Tick ein Item in Blöcken pro Tick hoch zwei zu dir schiebt (`0.004`, 0,0001 bis 0,2; die Schwerkraft ist 0.04). Items, die noch nicht aufgenommen werden können, bleiben unberührt. Zwei Teile mit `attractItems` ziehen jeweils, sodass sich das addiert. Ein Schlüssel mit einem Wert außerhalb seines Bereichs meldet einen Fehler im Log und nutzt den Standardwert.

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
    "detonate": "mypack:popcorn_burst",
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework.blast" },
      { "texture": "mypack:particle/popcorn", "count": 20, "pattern": "sphere" },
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

| Schlüssel          | Pflicht | Wert                                                       | Standard                    | Was er tut                                                                     |
| ------------------ | ------- | ---------------------------------------------------------- | --------------------------- | ------------------------------------------------------------------------------ |
| `shape`            | nein    | `small_ball`, `large_ball`, `star`, `creeper` oder `burst` | `small_ball`                | Die Vanilla-Form dieses Bursts                                                 |
| `colors`, `fade`   | nein    | Liste von Hex-Farben                                       | `colors` weiß, `fade` keine | Die Farben und die Farben, in die sie übergehen, als Vanilla-Farbstoffe        |
| `trail`, `twinkle` | nein    | boolean                                                    | `false`                     | `true`: Vanillas Spur und Funkeln. `false`: Keines von beiden wird hinzugefügt |

**Schlüssel eines `burst`-Eintrags**

| Schlüssel  | Pflicht               | Wert                                       | Standard                                            | Was er tut                                                                                                                                                                                                                                                                                                             |
| ---------- | --------------------- | ------------------------------------------ | --------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | ohne `texture`        | Item-Name                                  | keiner                                              | Das Item, dessen Symbol die Partikel zeigen. Pflicht, solange `texture` nicht gesetzt ist; sonst wird der Eintrag mit einem Fehler im Log weggelassen                                                                                                                                                                  |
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
  "result": { "item": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "item": "mypack:popcorn_star" },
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

| Schlüssel   | Pflicht | Wert                                     | Standard                          | Was er bewirkt                                                                                                                               |
| ----------- | ------- | ---------------------------------------- | --------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | ja      | `resourcedatapackloader:firework_rocket` | keiner                            | Der Rezepttyp                                                                                                                                |
| `result`    | nein    | Item-Objekt mit `item` und `count`       | `minecraft:fireworks`, Anzahl `3` | Die hergestellte Rakete                                                                                                                      |
| `paper`     | nein    | Item-Objekt                              | `minecraft:paper`                 | Das eine Papier, das das Raster aufnimmt                                                                                                     |
| `powder`    | nein    | Item-Objekt                              | `minecraft:gunpowder`             | Der Antrieb: die Anzahl Pulver im Raster, von `1` bis `maxPowder`                                                                            |
| `star`      | nein    | Item-Objekt                              | `minecraft:firework_charge`       | Jeder Stern im Raster fügt seine Vanilla-Explosion aus seinem `Explosion` hinzu. Ein Stern ohne sie fügt nichts hinzu. Beliebig viele Sterne |
| `maxPowder` | nein    | Ganzzahl `1` bis `3`                     | `3`                               | Das meiste Pulver, das das Raster aufnimmt                                                                                                   |

**Schlüssel eines Rezepts für Feuerwerkssterne**

| Schlüssel             | Pflicht | Wert                                                       | Standard                                                                   | Was er bewirkt                                                                                                                                                        |
| --------------------- | ------- | ---------------------------------------------------------- | -------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | ja      | `resourcedatapackloader:firework_star`                     | keiner                                                                     | Der Rezepttyp                                                                                                                                                         |
| `result`              | nein    | Item-Objekt mit `item` und `count`                         | `minecraft:firework_charge`, Anzahl `1`                                    | Der hergestellte Stern                                                                                                                                                |
| `powder`              | nein    | Item-Objekt                                                | `minecraft:gunpowder`                                                      | Genau ein Pulver im Raster ergibt einen neuen Stern. Ohne Pulver blendet das Raster einen Stern des Ergebnis-Items aus: Seine Farbstoffe werden zu den Ausblendfarben |
| `shapes`              | nein    | Liste von Objekten mit `ingredient` und `shape`            | Feuerkugel `large_ball`, Goldklumpen `star`, Kopf `creeper`, Feder `burst` | Die Formen. Eine angegebene `shapes` ersetzt die Vanilla-Liste. Höchstens ein Form-Item im Raster                                                                     |
| `shapes[].ingredient` | ja      | Item-Objekt                                                | keiner                                                                     | Das Item, das die Form gibt                                                                                                                                           |
| `shapes[].shape`      | ja      | `small_ball`, `large_ball`, `star`, `creeper` oder `burst` | keiner                                                                     | Die Vanilla-Form, die es gibt                                                                                                                                         |
| `flicker`             | nein    | Item-Objekt                                                | `minecraft:glowstone_dust`                                                 | Fügt das Vanilla-Flackern hinzu. Höchstens eines im Raster                                                                                                            |
| `trail`               | nein    | Item-Objekt                                                | `minecraft:diamond`                                                        | Fügt die Vanilla-Spur hinzu. Höchstens eine im Raster                                                                                                                 |

Die Farbstoffe im Raster geben die Farben, wie in Vanilla. Ein Pack-Stern-Item zeigt dieselben Farben und Form-Tooltips wie ein Vanilla-Stern. Eine Zutat, die zwei Schlüsseln entspricht, etwa ein Pulver, das auch ein Stern ist, passt auf den zuerst geprüften Schlüssel; daher werden sich überschneidende Pulver- und Stern-Zutaten nicht unterstützt.

**Ausgelöst wird per Rechtsklick.** Werfen und Schlagen sind keine Auslöser, da kein Item-Schlüssel sie abbildet. `cooldown` ist der gewöhnliche Item-Schlüssel und gilt nach einem Start. Eine Rakete mit `explosions` verletzt Kreaturen in der Nähe genau wie eine Vanilla-Rakete, mit leerer Liste richtet sie keinen Schaden an. Der Elytra-Schub ist nicht abgedeckt.

### Abgeleitete Items

*items*

`<namespace>/items/*.json`

Ein abgeleitetes Item ist ein eigenes, echtes Item, das auf dem Verhalten eines anderen Items aufbaut. Nenne die Basis mit `item`, so wie eine Entity-Variante ihre `entity` nennt, und die Datei bekommt eine Kopie der Klasse und der Felder dieses Items unter ihrem eigenen Registernamen. Das Basis-Item bleibt unverändert. Von dort aus änderst du Felder mit `set`, lässt Methoden mit `returns` feste Werte liefern und trägst das Item mit `addTo` in eine Sammlung der Mod ein. Ein Block-Item als Basis wird protokolliert und ausgelassen: Kopiere seinen Block mit einem abgeleiteten Block, siehe unten. Das Item bezieht sein Modell wie jedes andere Item aus `assets/<ns>/models/item/<name>.json`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "set": {
    "maxDamage": 2000,
    "efficiency": 9.0,
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true,
    "getRarity": "EPIC"
  }
}
```

| Schlüssel     | Pflicht | Wert                                    | Standard | Was er macht                                                                                                                               |
| ------------- | ------- | --------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | ja      | `<mod>:<item>`                          |          | Das zu kopierende Item. Es muss registriert sein, wenn das abgeleitete Item lädt, daher bei einer Mod, die es mitbringt, `requires` setzen |
| `set`         | nein    | Objekt von gepunktetem Feldpfad zu Wert | keiner   | Schreibt Felder der Kopie. Siehe `set` unten                                                                                               |
| `returns`     | nein    | Objekt von Methodenname zu Konstante    | keiner   | Lässt Methoden der Kopie eine Konstante zurückgeben. Siehe `returns` unten                                                                 |
| `calls`       | nein    | Objekt von Methodenname zu Skript       | keiner   | Lässt ein Skript laufen, wenn die Methode aufgerufen wird. Siehe `calls` unten                                                             |
| `addTo`       | nein    | `<fully.qualified.Class>.<member>`      | keiner   | Fügt das neue Item einer statischen Sammlung einer anderen Klasse hinzu. Siehe `addTo` unten                                               |
| `name`        | nein    | Text                                    | keiner   | Der Anzeigename, wie bei Entity-Varianten. Ein `returns`-Eintrag für `getItemStackDisplayName` hat Vorrang, und das Log warnt              |
| `creativeTab` | nein    | Tab-Name                                | keiner   | Der Tab, in dem es erscheint                                                                                                               |
| `requires`    | nein    | Array von Mod-IDs                       | keiner   | Lässt das Item weg, wenn eine aufgelistete Mod nicht geladen ist                                                                           |
| `inherits`    | nein    | die Datei des Eltern-Items              | keiner   | Übernimmt die Schlüssel des Elternteils. Ein `set` im Kind ersetzt das des Elternteils ganz, es wird nicht zusammengeführt                 |

Diese Schlüssel behalten ihre übliche Bedeutung auf einem abgeleiteten Item: `bauble`, `wornEffects`, `wornAttributes`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` und `needs`. Ein abgeleitetes Item mit `cooldown`, `firework`, `runs`, `script`, `scriptFile` oder `needs` führt sie bei einem Rechtsklick aus, in der Luft oder auf einem Block, nach dem eigenen Gebrauch des Basis-Items; ein Skript, das `"cancel"` zurückgibt, überspringt die Abklingzeit.

Diese Schlüssel tun bei einem abgeleiteten Item nichts, da sie zu einer RDPL-Item-Klasse gehören, die die Kopie nicht hat. Jeder vorhandene wird einmal protokolliert und ignoriert: `type`, `variants`, `rolls`, `rollStore`, `locates`, `sleepingBag`, `container`, `containerItem`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket` und `passesTurn`. Ihre Wirkung, sofern es eine gibt, steckt schon im Basis-Item, oder du schreibst sie mit `set` und `returns`.

#### Felder und Methoden benennen

Felder und Methoden schreibst du mit den lesbaren Vanilla-Namen, nicht mit den verschleierten: `maxDamage`, `efficiency`, `getRarity`. Der Name wird zuerst in der Klasse des Basis-Items gesucht, dann in jeder Oberklasse darüber, und der erste Treffer wird verwendet.

Eine Methode, die es mit mehreren Parameterlisten gibt, benennst du mit ihren Parametertypen in Klammern, mit einfachen Klassennamen und ohne Leerzeichen: `getItemStackDisplayName(ItemStack)`, oder `name(type,type)` bei zwei Parametern. Ein einfacher Name reicht, wenn nur eine Methode so heißt. Ist der Name mehrdeutig, listet das Log die Möglichkeiten auf. Ein Name, der nichts trifft, wird protokolliert und der Eintrag übersprungen.

#### `set`

`set` ist ein Objekt aus gepunkteten Feldpfaden und Werten. `"maxDamage": 2000` schreibt das Feld `maxDamage` der Kopie. `"toolMaterial.enchantability": 30` geht in das Objekt, das `toolMaterial` hält, und schreibt dort. Statische Felder werden nie geschrieben, weil alle Items die Änderung teilen würden.

| JSON-Wert                  | Feldtyp                                              | Hinweise                                                                                     |
| -------------------------- | ---------------------------------------------------- | -------------------------------------------------------------------------------------------- |
| Zahl                       | `int`, `long`, `short`, `byte`, `float`, `double`    | Nur ganze Zahlen für die Ganzzahltypen, und der Wert muss in den Typ passen                  |
| `true`, `false`            | `boolean`                                            |                                                                                              |
| Zeichenkette               | `String`, `char`                                     | Ein `char` nimmt eine Zeichenkette aus einem Zeichen                                         |
| Zeichenkette               | ein Enum                                             | Ein Konstantenname, in Groß- oder Kleinschreibung                                            |
| Zeichenkette               | `ResourceLocation`                                   | `mod:name`                                                                                   |
| Zeichenkette               | `ItemStack`                                          | Ein Stapel, so geschrieben, wie Pack-Dateien Stapel sonst schreiben. Er darf nicht leer sein |
| Zeichenkette               | ein Registereintrag wie `Item`, `Block`, `Potion`    | Der Registername. Er muss registriert sein                                                   |
| Array                      | ein Array, oder eine `List`, `Set` oder `Collection` | Jedes Element folgt dieser Tabelle. Ein Sammlungsfeld wird ganz ersetzt, nie ergänzt         |
| Objekt                     | jedes andere Objekt                                  | Ein verschachteltes Objekt, siehe unten                                                      |
| Zeichenkette `<ns>:<item>` | jedes andere Objekt                                  | Verwendet das Objekt wieder, das das abgeleitete Item am selben Pfad gebaut hat, siehe unten |

**Verschachtelte Objekte.** Ein JSON-Objekt unter `set` hat dieselben drei Schlüssel wie die Datei: `set`, `returns` und `addTo`. Es ändert eine Kopie des Objekts, das das Feld hält, damit das Basis-Item und alles andere, das dieses Objekt teilt, das Original behalten. Das ist Copy-on-Write: Nur die Objekte entlang eines Pfads, den du schreibst, werden kopiert, jedes andere Feld zeigt weiter auf dasselbe Objekt wie die Basis.

Ein Werkzeug- oder Rüstungsmaterial wird als neue Enum-Konstante kopiert, wobei das Reparatur-Item erhalten bleibt. Jedes andere Enum als verschachteltes Objekt wird abgelehnt, ebenso ein Objekt aus einem `java.`-Paket. Arrays und Sammlungen werden nicht durchlaufen: Ein Pfad kann nicht durch sie hindurchgehen, und ein Sammlungsfeld wird ganz aus einem JSON-Array ersetzt.

Eine Zeichenkette `"<ns>:<item>"` an der Stelle eines Objekts verwendet das Objekt dieses abgeleiteten Items am selben Pfad wieder. Zwei abgeleitete Items können so ein Material teilen, und das genannte wird zuerst gebaut.

**Was die Konstruktoren schon kopiert haben.** `ItemTool`, `ItemSword` und `ItemArmor` lesen ihr Material einmal im Konstruktor und halten die Werte in eigenen Feldern. Eine Änderung des verschachtelten Materials ändert diese nicht. Setze sie am Item: `maxDamage`, `efficiency`, `attackDamage`, `damageReduceAmount`, `toughness` und die Abbaustufe in `toolClasses`. Ein verschachteltes Material ändert nur, was später daraus gelesen wird: die Verzauberbarkeit, das Reparatur-Item und den Namen des Werkzeugmaterials.

#### `returns`

`returns` ist ein Objekt von Methodenname zu der Konstante, die die Methode nun zurückgibt. Die Kopie überschreibt die Methode und gibt diesen Wert zurück. Zahlen, Wahrheitswerte und Zeichenketten werden direkt geschrieben. Ein Enum nimmt seinen Konstantennamen, ein Item-Stapel oder ein Registereintrag nimmt seinen Namen als Zeichenkette, und sie werden erst nachgeschlagen, nachdem alle Items registriert sind, sodass sie ein Item nennen können, das später lädt. Ein Name, der am Ende immer noch nicht registriert ist, wird protokolliert, und das Basisverhalten bleibt.

Eine Methode wird abgelehnt, und der Eintrag weggelassen, wenn sie statisch, final, privat, paketprivat außerhalb des Pakets der Basis ist oder keinen Rückgabewert hat. Eine Konstante des falschen Typs wird ebenfalls abgelehnt. Ein verschachteltes Objekt unter `returns` funktioniert nur für Methoden ohne Argumente: Es ist eine Kopie dessen, was die Methode zurückgibt, nach dem Muster eines verschachtelten `set`-Objekts angepasst, und die Kopie ist das, was die Methode zurückgibt.

#### `calls`

`calls` lässt ein Skript laufen, wenn das Spiel eine Methode aufruft, statt eine Konstante zurückzugeben. Die Schlüssel nennen Methoden wie bei `returns`, mit den Parametertypen, wenn der Name überladen ist. Jeder Wert ist ein Skript, wie jedes andere RDPL-Skript geschrieben: `script` für Inline-Code oder `scriptFile` für eine Datei unter `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "onItemRightClick": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,IBlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Name   | Was das Skript bekommt                                                                                                                             |
| ------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | Das Item selbst                                                                                                                                    |
| `args` | Ein JavaScript-Array der Argumente der Methode, in Reihenfolge                                                                                     |
| `rdpl` | Die Skript-API. Ihre Welt ist die Welt unter den Argumenten, falls eine dabei ist, sonst die Oberwelt, und ihr Spieler ist der Spieler unter ihnen |

Der Wert, mit dem das Skript endet, wird zum Ergebnis der Methode, umgewandelt in deren Rückgabetyp: eine Zahl für einen Zahlentyp, `true` oder `false` für einen Wahrheitswert, ein Objekt der richtigen Klasse, oder eine Zeichenkette für einen Item-Stapel, ein Enum oder einen Registereintrag, so wie `returns` sie liest. Ein Skript, das ohne Wert endet (`undefined`), fehlschlägt oder einen Wert des falschen Typs liefert, lässt die Basismethode laufen, und das Log sagt es einmal pro Methode. Eine Methode ohne Rückgabewert ist hier erlaubt: Das Skript läuft an ihrer Stelle, und die Basismethode läuft nur, wenn das Skript fehlschlägt.

Das Skript läuft nur auf dem logischen Server. Wird eine Methode auf einem Client aufgerufen, läuft die Basismethode. Eine Methode wird abgelehnt, und der Eintrag weggelassen, wenn sie statisch, final, privat oder paketprivat außerhalb des Pakets der Basis ist. Ist eine Methode sowohl in `returns` als auch in `calls` genannt, gewinnt `calls`, und das Log sagt es.

#### `addTo`

`addTo` ist `<fully.qualified.Class>.<member>`. Das Mitglied ist ein statisches `Collection`-Feld oder ein statischer Getter ohne Argumente, mit den leeren Klammern geschrieben, etwa `com.example.Registry.items()`. Sobald alles registriert ist, wird das neue Item in diese Sammlung aufgenommen, falls es noch nicht darin ist, und nur wenn der Elementtyp der Sammlung das Item akzeptiert. Verwende es für eine Mod, die eine eigene Liste ihrer Items führt, damit die Kopie wie das Original behandelt wird.

#### Was eine Kopie nicht bekommt

Eine Kopie ist ein eigenes Objekt, in das die Felder der Basis kopiert wurden. Deshalb werden folgende Dinge nicht übernommen:

- Identitätsprüfungen wie `== ModItems.X` und `getClass`-Vergleiche. Code, der auf das Basis-Item prüft, erkennt die Kopie nicht.
- Registrierungen, die am Basis-Item hängen: sein Modell, sein Farbhandler, seine Ore-Dictionary-Einträge, seine JEI-Untertypen und seine Rezepte. Gib der Kopie eigene.
- Nebenwirkungen des Konstruktors, etwa eine Registrierung, die der Konstruktor der Basis vorgenommen hat.
- Felder, die nicht in `set` genannt sind. Veränderliche bleiben mit der Basis geteilt, sodass eine Liste oder Map in dem einen dieselbe Liste oder Map im anderen ist.

Eine Basis mit Untertypen behält sie, mit einem Modell bei Metadaten 0. Setze `"hasSubtypes": false` in `set`, wenn die Kopie ein einzelnes Item ist.

#### Reihenfolge und requires

Ein abgeleitetes Item, dessen Basis ein anderes abgeleitetes Item ist oder das das Objekt eines anderen wiederverwendet, wird danach gebaut. Hängen abgeleitete Items in einer Schleife voneinander ab, werden alle protokolliert und weggelassen. Ein abgeleitetes Item, dessen `requires` nicht erfüllt ist, wird übersprungen, daher braucht eine Basis aus einer anderen Mod dasselbe `requires`. Ein Item-Name, der bereits registriert ist, wird übersprungen.

Drei Dinge lassen das ganze Item weg: Die Basis fehlt, die Basis ist ein Block-Item (dafür gibt es einen abgeleiteten Block), oder die Basisklasse ist final. Eine Klasse, die von einem Class Loader geladen wurde, der RDPL nicht sehen kann, wird ebenfalls weggelassen.

#### Beispiel: ein Mod-Item, das seine Werte in Feldern hält

Manche Mods halten die Zahlen eines Items in einfachen Feldern oder in einem Material, das das Item hält. Ein abgeleitetes Item kopiert das Item mit diesen Feldern, daher braucht eine Variante keinen Code. Kopiere das Item und setze mit `set` die Felder, die du willst. Die Namen unten sind ein Beispiel: `othermod`, `power_blade` und die Feldnamen stehen für echte Namen einer Mod.

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "maxDamage": 3000,
    "attackDamage": 9.0,
    "toolMaterial": "DIAMOND",
    "repairStack": "othermod:steel_ingot:0"
  }
}
```

| Eintrag        | Was sich ändert                                                                                  |
| -------------- | ------------------------------------------------------------------------------------------------ |
| `maxDamage`    | Ein ganzzahliges Feld                                                                            |
| `attackDamage` | Ein Dezimalfeld                                                                                  |
| `toolMaterial` | Ein Feld, das ein Werkzeugmaterial hält. Ein Enum, daher ist die Zeichenkette ein Konstantenname |
| `repairStack`  | Ein `ItemStack`-Feld, geschrieben als `mod:item` oder `mod:item:meta`                            |

Das Basis-Item behält seine eigenen Zahlen. Lege das Icon der Kopie in `assets/mypack/textures/items/power_blade_plus.png` und ihr Modell in `assets/mypack/models/item/power_blade_plus.json` ab. Eine Kopie bekommt keine Rezepte und keine Ore-Dictionary-Einträge der Basis, gib ihr also eigene.

#### Abgeleitete Blöcke

`<namespace>/blocks/*.json`

Ein abgeleiteter Block ist ein eigener, echter Block, der auf dem Verhalten eines anderen Blocks aufbaut. Er funktioniert wie ein abgeleitetes Item, mit `block` anstelle von `item`: Die Datei bekommt eine Kopie der Klasse und der Felder des Basisblocks unter ihrem eigenen Registernamen, und der Basisblock bleibt unverändert. Eine Datei in `blocks/` mit einem `block`-Schlüssel wird als abgeleiteter Block gelesen. Der Block wird mit dem Blockstate und den Modellen des Basisblocks gezeichnet, und das Item eines abgeleiteten Blocks ist eine Kopie des Block-Items der Basis unter demselben Registernamen und zeigt das Item-Modell der Basis. Hat die Basis kein Item, bekommt der abgeleitete Block auch keins.

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| Schlüssel     | Pflicht | Wert                                        | Standard | Was er tut                                                                                                                                         |
| ------------- | ------- | ------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | ja      | `<mod>:<block>`                             |          | Der Block, der kopiert wird. Er muss beim Laden des abgeleiteten Blocks registriert sein, daher `requires` für eine Mod verwenden, die ihn liefert |
| `set`         | nein    | Objekt von punktgetrenntem Feldpfad zu Wert | keiner   | Schreibt Felder der Kopie, geschrieben wie `set` bei einem abgeleiteten Item                                                                       |
| `returns`     | nein    | Objekt von Methodenname zu Konstante        | keiner   | Lässt Methoden der Kopie eine Konstante zurückgeben, geschrieben wie `returns` bei einem abgeleiteten Item                                         |
| `calls`       | nein    | Objekt von Methodenname zu Skript           | keiner   | Lässt ein Skript laufen, wenn das Spiel eine Methode der Kopie aufruft, geschrieben wie `calls` bei einem abgeleiteten Item                        |
| `addTo`       | nein    | `<fully.qualified.Class>.<member>`          | keiner   | Fügt den neuen Block einer statischen Sammlung einer anderen Klasse hinzu, geschrieben wie `addTo` bei einem abgeleiteten Item                     |
| `name`        | nein    | Text                                        | keiner   | Der Anzeigename. Ein `returns`-Eintrag für `getLocalizedName()` hat Vorrang                                                                        |
| `creativeTab` | nein    | Tab-Name                                    | keiner   | Der Tab, in dem er erscheint                                                                                                                       |
| `requires`    | nein    | Array von Mod-IDs                           | keiner   | Lässt den Block weg, wenn eine aufgeführte Mod nicht geladen ist                                                                                   |
| `inherits`    | nein    | die Datei des Elternblocks                  | keiner   | Übernimmt die Schlüssel des Elternblocks. Ein `set` des Kindes ersetzt das des Elternteils ganz und wird nicht zusammengeführt                     |

Feld- und Methodennamen, verschachtelte Objekte und die Regeln, was eine Kopie nicht bekommt, sind die eines abgeleiteten Items oben. Ein Blockname, der bereits registriert ist, wird übersprungen. Ein abgeleiteter Block braucht keine eigenen Modelldateien, und ein Rezept oder ein Ore-Dictionary-Eintrag der Basis wird nicht kopiert.

Eine Kopie eines Pack-`container`- oder Detektorblocks verhält sich wie ihre Basis, aber Behälter-Verknüpfungen werden nicht übernommen: sie bleiben bei der Basis. Eine Detektor-Kopie löst den Detektornamen der Basis aus. Das Log warnt vor beidem.

`calls` bei einem abgeleiteten Block nennt Methoden der Block-Klasse über ihre Laufzeitnamen, mit den Parametertypen, wenn der Name überladen ist, und jeder Wert ist ein Skript, genau wie bei einem abgeleiteten Item. Der Block unten beantwortet einen Rechtsklick und setzt seine eigene Härte aus einem Skript.

```json
{
  "block": "minecraft:stone",
  "name": "Script Stone",
  "calls": {
    "onBlockActivated": { "script": "rdpl.actionbar('Clicked'); true" },
    "getBlockHardness(IBlockState,World,BlockPos)": { "script": "4.5" }
  }
}
```

| Name   | Was das Skript bekommt                                                                                                                                                                                      |
| ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | Der abgeleitete Block                                                                                                                                                                                       |
| `args` | Ein JavaScript-Array der Argumente der Methode, in Reihenfolge                                                                                                                                              |
| `rdpl` | Die Skript-API. Ihre Welt ist die Welt unter den Argumenten (ein `World` oder ein `IBlockAccess`, der eine Welt ist), falls eine dabei ist, sonst die Oberwelt, und ihr Spieler ist der Spieler unter ihnen |

Das Ergebnis wird in den Rückgabetyp der Methode umgewandelt. Ein Skript, das `undefined` zurückgibt, fehlschlägt oder den falschen Typ liefert, lässt die Basismethode laufen, wie bei einem abgeleiteten Item. Das Skript läuft nur auf dem logischen Server; ein Aufruf auf einem Client führt die Basismethode aus.

#### Log-Meldungen

`{}` steht für einen Namen oder Wert, den das Log einsetzt. Bei einem abgeleiteten Block lauten die Zeilen, die `Derived item {}` sagen, stattdessen `Derived block {}`.

| Meldung                                                                                                                   | Bedeutung                                                                                               |
| ------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` fehlt oder ist kein Item-Name                                                                    |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` oder `returns` ist kein Objekt                                                                    |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Ein Schlüssel aus der obigen Liste steht an einem abgeleiteten Item                                     |
| `An item named {} is already registered, skipping the pack definition`                                                    | Der Registername ist belegt                                                                             |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | Das Basis-Item existiert nicht, `requires` für dessen Mod ergänzen                                      |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | Die Basis ist ein Block-Item                                                                            |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | Die Basisklasse ist final                                                                               |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | Die Basisklasse stammt von einem Loader, den RDPL nicht erreicht                                        |
| `Could not make a class for derived item {}`                                                                              | Die Klasse der Kopie konnte nicht definiert werden, der Stacktrace folgt                                |
| `Derived item {} could not be made, leaving it out`                                                                       | Ein anderer Fehler hat das Item gestoppt, der Stacktrace folgt                                          |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Eine Schleife über Basen oder wiederverwendete Objekte, jedes Item darin wird weggelassen               |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` und ein `getItemStackDisplayName`-Eintrag in `returns` sind beide gesetzt                        |
| `{} has no field named {}`                                                                                                | Ein Pfad in `set` nennt kein Feld                                                                       |
| `{} has no method named {}`                                                                                               | Ein Name in `returns` oder `calls` trifft keine Methode                                                 |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Eine überladene Methode braucht `name(type,type)`                                                       |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Zwei `returns`-Schlüssel nennen dieselbe Methode                                                        |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | Die Methode wird abgelehnt: sie ist statisch, final, privat, paketprivat oder gibt nichts zurück        |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | Die Konstante hat den falschen Typ für die Methode                                                      |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Ein Stapel oder Registereintrag in `returns` nennt etwas, das nie registriert wurde                     |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Ein verschachteltes Objekt bei einer Methode mit Parametern                                             |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Es gibt kein Quellobjekt zum Kopieren                                                                   |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | Die Methode wird abgelehnt: sie ist statisch, final, privat oder paketprivat                            |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | Der Wert von `calls` ist kein Objekt mit genau einem `script` oder `scriptFile`                         |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Eine Methode steht in beiden Schlüsseln, und nur das Skript läuft                                       |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Zwei `calls`-Schlüssel nennen dieselbe Methode                                                          |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | Das Skript ließ sich nicht kompilieren oder hat einen Fehler geworfen, einmal pro Methode protokolliert |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | Der Wert lässt sich nicht in den Rückgabetyp der Methode umwandeln, einmal pro Methode protokolliert    |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | Die Methode hat an der Basis null zurückgegeben                                                         |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Der Aufruf der Methode an der Basis ist fehlgeschlagen                                                  |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Das Schreiben eines Feldes ist fehlgeschlagen, die Ursache folgt                                        |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Ein Pfad geht durch ein Feld, das null ist                                                              |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | Der Pfad endet auf einem statischen Feld                                                                |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Ein verschachteltes Objekt an einem Feld, das null ist                                                  |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | Der Wert passt nicht zum Typ des Feldes, siehe die Werttabelle                                          |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Ein wiederverwendetes Objekt existiert an diesem Pfad nicht                                             |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Ein Pfad oder verschachteltes Objekt geht in ein Array oder eine Sammlung                               |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Ein anderes Enum als ein Material oder ein `java.`-Objekt als verschachteltes Objekt                    |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Ein verschachteltes Objekt hat einen anderen Schlüssel als `set`, `returns` und `addTo`                 |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Ein verschachteltes `set` oder `returns` ist kein Objekt                                                |
| `Could not make a material named {} for derived item {}`                                                                  | Das Kopieren des Werkzeug- oder Rüstungsmaterials ist fehlgeschlagen                                    |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` hat keine Klasse und kein Mitglied                                                              |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | Das Mitglied wurde nicht gefunden                                                                       |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | Das Mitglied ist keine Sammlung                                                                         |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | Der Elementtyp der Sammlung akzeptiert das Item nicht                                                   |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` ist fehlgeschlagen, zum Beispiel weil die Klasse nicht existiert                                |
| `Registered {} derived item(s) from packs`                                                                                | Die Zusammenfassungszeile mit der Anzahl gebauter Items                                                 |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | Der Basisblock existiert nicht, `requires` für dessen Mod ergänzen                                      |
| `A block named {} is already registered, skipping the pack definition`                                                    | Der Registername des Blocks ist bereits belegt                                                          |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | Der Registername eines abgeleiteten Blocks ist bereits durch ein Item belegt                            |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | Der Basisblock hat kein Item, daher bekommt der abgeleitete Block keins                                 |
| `Registered {} derived block(s) from packs`                                                                               | Die Zusammenfassungszeile mit der Anzahl gebauter Blöcke                                                |

### Item-Variantenschlüssel

*items*

| Schlüssel    | Pflicht      | Wert                                 | Standard | Was er macht                                                                                                                                                                                                                            |
| ------------ | ------------ | ------------------------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`       | ja           | 0 bis 15                             |          | Der Metadatenwert, den diese Variante beansprucht                                                                                                                                                                                       |
| `maxSize`    | nein         | 1 bis 64                             | `64`     | Stapelgröße                                                                                                                                                                                                                             |
| `rarity`     | nein         | `common`, `uncommon`, `rare`, `epic` | `common` | Farbe des Namens im Tooltip                                                                                                                                                                                                             |
| `healAmount` | Essen, Trank | Ganzzahl, halbe Hähnchenkeulen       | `0`      | Wiederhergestellter Hunger                                                                                                                                                                                                              |
| `saturation` | Essen, Trank | Fließkommazahl                       | `0.0`    | Wiederhergestellte Sättigung                                                                                                                                                                                                            |
| `oreDict`    | nein         | Liste von Ore-Dictionary-Namen       | keine    | Ore-Dictionary-Namen, unter denen diese Variante eingetragen wird                                                                                                                                                                       |
| `potion`     | food, drink  | `potion,duration,amplifier`          | keiner   | Ein Effekt, der beim Essen oder Trinken der Variante angewandt wird. Ein vierter Teil, `true`, macht ihn zu einem Umgebungseffekt. Ein guter Effekt wird im Tooltip genannt                                                             |
| `potions`    | Essen, Trank | Liste von Objekten                   | keiner   | Mehrere Effekte, die angewendet werden, wenn die Variante gegessen oder getrunken wird, jeder mit `potion` (ein Effektname), `duration` (Ticks, `200`), `amplifier` (`0`) und `chance` (Prozent, `100`; jeder Eintrag würfelt für sich) |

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
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 6.0, "width": 1.5 } }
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

`fireSeconds` setzt das Ziel bei jedem Treffer des Items, der durchkommt, so viele Sekunden in Brand, in ganzen Sekunden, `0` oder mehr. `fireSkips` listet die Mobs auf, die es nie in Brand setzt, nach ID oder Art (`"fireSkips": ["#skeleton"]` mit einem Finisher auf Skeletten), geschrieben als `finisher.targets`; ohne `fireSeconds` tut es nichts, und das Log meldet es.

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

`finisher` fügt einen Finishing-Schlag hinzu, nachdem der eigene Schlag des Spiels getroffen hat. Der Schlag des Spiels bleibt vollständig: Rückstoß, Sweep und Haltbarkeitsverlust, und der Kill wird weiterhin dem Spieler zugerechnet, sodass Erfahrung und Drops für Spielerkills wie gewohnt kommen. Am Ende des Server-Ticks wird bei jedem Ziel, das noch lebt, die Schadensabklingzeit gelöscht, es erhält Leben und Schaden des Finishers und wird weggestoßen. Ein Ziel, das bis dahin gestorben, entladen oder entfernt worden ist, wird übersprungen.

```json
{
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Schlüssel    | Pflicht | Wert                                     | Standard  | Was er macht                                                                                                                                                                           |
| ------------ | ------- | ---------------------------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | ja      | Liste von Entitäts-IDs                   | keine     | Die Mobs, die den Todesstoß bekommen. Jedes Skelett einzeln per ID auflisten; die Arten `#monster`, `#creature`, `#ambient`, `#water_creature` und `#skeleton` funktionieren ebenfalls |
| `health`     | nein    | Float über 0                             | keine     | Setzt zuerst das Leben des Ziels auf diesen Wert                                                                                                                                       |
| `damage`     | nein    | Float über 0                             | keine     | Fügt danach diesen festen Schaden ohne Angreifer zu                                                                                                                                    |
| `damageType` | nein    | Name der Schadensquelle                  | `generic` | Die Quelle dieses Schadens: `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor`, `generic`, `fireworks` oder ein beliebiger anderer Name                             |
| `push`       | nein    | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`, `0`  | Ein zufälliger seitlicher Stoß bis `horizontal` in beide Richtungen und ein Stoß nach oben bis `vertical`, jeweils von 0 bis 64                                                        |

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
| `landingSlam.fullAirTicks` | nein    | int, 1 oder mehr       | `35`     | Luftzeit für vollen Schaden; darunter wird sie darauf angehoben                    |
| `landingSlam.potion`       | nein    | Trank-ID               | keiner   | Effekt für jede getroffene Kreatur                                                 |
| `landingSlam.duration`     | nein    | int Ticks, 1 oder mehr | `100`    | Dauer des Effekts                                                                  |
| `landingSlam.amplifier`    | nein    | int, 0 oder mehr       | `0`      | Die Effektstufe minus eins                                                         |
| `landingSlam.knockback`    | nein    | float, 0 bis 16        | `0`      | Stoß weg vom Spieler; Rückstoßresistenz mindert ihn                                |
| `landingSlam.lift`         | nein    | float, 0 bis 4         | `0`      | Aufwärtsstoß bei jeder Kreatur                                                     |
| `landingSlam.particles`    | nein    | Partikelname           | keiner   | Partikel an den Füßen des Spielers, von jedem Client gesehen                       |
| `landingSlam.sound`        | nein    | Sound-ID               | keiner   | Wird einmal an den Füßen des Spielers abgespielt                                   |

## Flüssigkeiten

*blöcke und items*

`<namespace>/fluids/*.json`

Der Pfad der Datei ist der Registry-Name der Flüssigkeit, sofern `name` ihn nicht überschreibt.

```json
{
  "name": "molten_ruby",
  "still": "mypack:blocks/molten_ruby_still",
  "flow": "mypack:blocks/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:blocks/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "isFinite": false,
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

| Schlüssel     | Pflicht | Wert                                   | Standard                     | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------- | ------- | -------------------------------------- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | nein    | Text                                   | der Dateiname                | Der Registry-Name der Flüssigkeit                                                                                                                                                                                                                                                                                                                                                                                                   |
| `still`       | nein    | Texturpfad                             | Vanilla-Wasser, stehend      | Textur für die stehende Flüssigkeit                                                                                                                                                                                                                                                                                                                                                                                                 |
| `flow`        | nein    | Texturpfad                             | Vanilla-Wasser, fließend     | Textur für die fließende Flüssigkeit                                                                                                                                                                                                                                                                                                                                                                                                |
| `color`       | nein    | Hex-Farbe                              | keine                        | Färbung, die auf diese Texturen gelegt wird                                                                                                                                                                                                                                                                                                                                                                                         |
| `bucket`      | nein    | boolean                                | `true`                       | `true`: Registriert einen Eimer dafür. `false`: Es wird kein Eimer registriert                                                                                                                                                                                                                                                                                                                                                      |
| `luminosity`  | nein    | 0 bis 15                               | `0`                          | Abgegebenes Licht                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `density`     | nein    | int                                    | `1000`                       | Negative Werte lassen sie nach oben steigen, wie ein Gas                                                                                                                                                                                                                                                                                                                                                                            |
| `temperature` | nein    | int, Kelvin                            | `300`                        | Wasser ist 300, Lava 1300                                                                                                                                                                                                                                                                                                                                                                                                           |
| `viscosity`   | nein    | int                                    | `1000`                       | Wie träge sie fließt. Wasser ist 1000, Lava 6000                                                                                                                                                                                                                                                                                                                                                                                    |
| `gaseous`     | nein    | boolean                                | `false`                      | `true`: Wird als Gas behandelt. `false`: Wird nicht als Gas behandelt                                                                                                                                                                                                                                                                                                                                                               |
| `creativeTab` | nein    | Tab-Name                               | keiner                       | Der Tab, in dem der Eimer erscheint. Der Block der Flüssigkeit kommt in denselben Tab; ein hier genannter Tab, den keine Datei definiert, wird angelegt                                                                                                                                                                                                                                                                             |
| `rarity`      | nein    | `common`, `uncommon`, `rare`, `epic`   | `common`                     | Die Seltenheit der Flüssigkeit                                                                                                                                                                                                                                                                                                                                                                                                      |
| `overlay`     | nein    | Texturpfad                             | keine                        | Textur, die auf einer Seite der Flüssigkeit gezeichnet wird, die an einer festen Fläche anliegt, etwa Glas                                                                                                                                                                                                                                                                                                                          |
| `fillSound`   | nein    | Soundname                              | der Füllsound des Eimers     | Wird abgespielt, wenn die Flüssigkeit aufgeschöpft wird. Ein Sound, den es nicht gibt, wird im Log gemeldet, und der Standard wird genutzt                                                                                                                                                                                                                                                                                          |
| `emptySound`  | nein    | Soundname                              | der Leerungssound des Eimers | Wird abgespielt, wenn die Flüssigkeit ausgegossen wird, mit demselben Ersatz                                                                                                                                                                                                                                                                                                                                                        |
| `isFinite`    | nein    | boolean                                | `false`                      | `true`: Die Flüssigkeit in der Welt hat eine feste Menge, die sich verteilt und dünner wird, statt aus einer Quelle zu fließen. Von den `block`-Einstellungen gelten `potions`, `quantaPerBlock` und die Fließgeschwindigkeit, aber die übrigen Regeln unter [Fluss](#fluss), [Kreaturen](#kreaturen), [Gedroppte Items](#gedroppte-items) und [Reaktionen](#reaktionen) erreichen sie nicht. `false`: eine gewöhnliche Flüssigkeit |
| `block`       | nein    | Objekt oder `false`                    |                              | `false`: Die Flüssigkeit bekommt keinen Block in der Welt, siehe unten. Ein Objekt: der Flüssigkeitsblock. `material` (`water`), `flammability` (`0`), `fireSpread` (`0`), `quantaPerBlock` (`0`), `potions` (keine, eine Liste von Effekten für alles, was darin steht, je geschrieben als `potion,duration,amplifier`, mit einem optionalen vierten Teil `true` für einen Umgebungseffekt)                                        |
| `requires`    | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine                        | Die Datei wird übersprungen, wenn nicht alle da sind                                                                                                                                                                                                                                                                                                                                                                                |

Eine Flüssigkeit mit `"block": false` hat keinen Block in der Welt. Sie ist für Tanks, Rezepte und Eimer gedacht, und ihr Eimer lässt sich nicht ausgießen. `block` wegzulassen oder ein Objekt zu schreiben, verhält sich wie bisher.

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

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
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true },
      { "dimensions": ["overworld"], "environments": ["storm"], "flowTicks": 20 }
    ]
  }
}
```

| Schlüssel     | Pflicht | Wert             | Standard             | Was er macht                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------- | ------- | ---------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | nein    | int, 1 oder mehr | aus `viscosity`      | Ticks zwischen den Fließschritten. Hat für den Fluss Vorrang vor `viscosity`                                                                                                                                                                                                                                                                                                                          |
| `spread`      | nein    | int, 1 bis 15    | aus `quantaPerBlock` | Blöcke, die eine Quelle seitlich erreicht. Hat Vorrang vor `quantaPerBlock`. Moderne Versionen bleiben bei 7 stehen und schreiben eine Warnung ins Log                                                                                                                                                                                                                                                |
| `infinite`    | nein    | boolean          | `false`              | `true`: Zwei Quellen neben einem fließenden Block, mit fester Fläche oder einer Quelle dahinter, machen eine neue Quelle. `false`: Es entsteht nie eine neue                                                                                                                                                                                                                                          |
| `byDimension` | nein    | Liste von Zeilen | keine                | Die erste Zeile, deren `dimensions` passt und deren `environments` passen, wenn sie gesetzt sind, gewinnt. Jede Zeile braucht `dimensions` und kann `environments`, `flowTicks`, `spread` und `infinite` setzen. Ein weggelassener Schlüssel fällt auf den Wert der Flüssigkeit zurück                                                                                                                |
| `rain`        | nein    | Objekt           | keiner (aus)         | Macht einen fließenden Block dieser Flüssigkeit zu einer Quelle, während es darauf regnet, unter freiem Himmel, in einem Biom, in dem es regnet. Dieselben Glieder wie `rain` in einer Flüssigkeitsregel-Datei (`biomes`, `dimensions`, `chance`, `maxLevel`, `minHeight`, `maxHeight`, `seaLevel`, `inClaims`), `maxLevel` bis 15. Wirkt für Flüssigkeiten, deren `material` `water` oder `lava` ist |
| `infiniteIn`  | nein    | Objekt           | keine                | `biomes` und/oder `dimensions`: wo zwei Quellen neben einem fließenden Block eine neue Quelle machen, auch wenn `infinite` `false` ist. Es ergänzt `infinite`, nimmt es nie weg                                                                                                                                                                                                                       |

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
| `drown`       | nein    | boolean            | `true` auf Wasser, sonst `false`      | `true`: Die Luft geht aus, wenn der Kopf in der Flüssigkeit ist. Die Luftleiste wird angezeigt. `false`: Die Luft geht nicht aus                                                                                                                                                  |
| `swim`        | nein    | boolean            | `true` auf Wasser, sonst `false`      | `true`: Schwimmbewegung. Löscht außerdem Feuer und setzt die Fallhöhe zurück, wie Wasser es tut. `false`: Keine Schwimmbewegung, und Feuer und Fallhöhe werden nicht zurückgesetzt                                                                                                |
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
| `burn`     | nein    | boolean            | `true` auf Lava, sonst `false` | `true`: Brandschaden, bis das Item zerstört ist. `false`: Kein Brandschaden                                    |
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
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt", "dimensions": ["the_nether"], "environments": ["storm"] },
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

| Schlüssel        | Pflicht | Wert                                                     | Standard   | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------- | ------- | -------------------------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `touching`       | ja      | Block-ID, Flüssigkeits-ID, `#tag` oder eine Liste davon  | keiner     | Der Block oder die Flüssigkeit, nach der die Regel sucht. Eine Flüssigkeits-ID trifft sowohl ihre Quelle als auch ihre fließenden Blöcke. Ein Eintrag, der nichts benennt, schreibt einen Fehler ins Log, und eine Regel ohne brauchbaren Eintrag wird verworfen                                                                                                                                                         |
| `faces`          | nein    | Liste aus `down`, `up`, `north`, `south`, `west`, `east` | alle sechs | Welche Seiten der Flüssigkeit zählen. Der erste Treffer in dieser Reihenfolge wird genutzt                                                                                                                                                                                                                                                                                                                               |
| `chance`         | nein    | float, 0 bis 1                                           | `1`        | Wird bei jeder Prüfung gewürfelt. Ein Fehlschlag lässt die nächste Regel prüfen                                                                                                                                                                                                                                                                                                                                          |
| `interval`       | nein    | int, 20 oder mehr                                        | aus        | Prüft einen stehenden Kontakt alle so viele Ticks neu. Ohne sie reagiert ein stehender Teich gar nicht; siehe die Hinweise unten                                                                                                                                                                                                                                                                                         |
| `becomes`        | nein    | Blockzustand                                             | keiner     | Wozu der berührte Block wird                                                                                                                                                                                                                                                                                                                                                                                             |
| `drops`          | nein    | boolean                                                  | `false`    | `true`: Der berührte Block lässt seine Items fallen, wenn `becomes` ihn ersetzt. `false`: Er lässt keine Items fallen                                                                                                                                                                                                                                                                                                    |
| `source`         | nein    | Blockzustand                                             | keiner     | Wozu diese Stelle wird, wenn sie eine Quelle ist. `minecraft:air` verbraucht die Flüssigkeit                                                                                                                                                                                                                                                                                                                             |
| `flowing`        | nein    | Blockzustand                                             | keiner     | Wozu diese Stelle wird, wenn sie fließt                                                                                                                                                                                                                                                                                                                                                                                  |
| `explosion`      | nein    | Objekt                                                   | keine      | Eine Explosion. `power` (ein float über 0, Pflicht), `fire` (`false`), `grief` (`true`), `at` (`touching` oder `self`, Standard `touching`). Ist `grief` auf `false`, verletzt sie Lebewesen und lässt Blöcke stehen                                                                                                                                                                                                     |
| `sound`          | nein    | Sound-ID                                                 | keiner     | Wird an der Stelle abgespielt                                                                                                                                                                                                                                                                                                                                                                                            |
| `particles`      | nein    | Partikelname                                             | keiner     | Wird vom Server an der Stelle gesendet                                                                                                                                                                                                                                                                                                                                                                                   |
| `function`       | nein    | Funktions-ID oder Objekt                                 | keiner     | Läuft an der Stelle, in ihrer Dimension, mit Berechtigungsstufe 2 und ohne Ausgabe. Die Objektform nimmt `runs`, `script` oder `scriptFile`, `args` und `include`, alle optional. Zuerst läuft die Funktion, dann das Skript, mit gebundenen `pos` und `state`, wie in [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition). Ein fehlschlagendes Skript wird ins Log geschrieben und ändert nichts |
| `dimensions`     | nein    | Liste von Dimensionsnamen                                | beliebig   | Die Regel wird nur in diesen Dimensionen versucht. Gleiche Namen wie bei `byDimension`                                                                                                                                                                                                                                                                                                                                   |
| `environments`   | nein    | Liste von Umgebungsnamen                                 | beliebig   | Die Regel wird nur dort versucht, wo eine dieser Umgebungen an der Flüssigkeit aktiv ist. Ist auch `dimensions` gesetzt, müssen beide passen                                                                                                                                                                                                                                                                             |
| `respectsClaims` | nein    | boolean                                                  | `false`    | `true`: Die Reaktion setzt nichts in einen beanspruchten Chunk                                                                                                                                                                                                                                                                                                                                                           |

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
    "biomes": ["minecraft:ocean", "#RIVER"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#RIVER"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

Eine Pack-Flüssigkeit braucht diese Datei nicht für ihre eigenen Kontakte. Ihre eigenen `reactions` nennen bereits die Vanilla-Flüssigkeit, auf die sie trifft.

Mit `rain` macht Regen flaches Wasser zu Quellen. Jedes Mal, wenn Vanilla eine Spalte für Schnee oder einen Kessel in einem geladenen Chunk nahe einem Spieler wählt und es dort regnet, kann fließendes Wasser oben in dieser Spalte unter freiem Himmel zu einer Quelle werden. Wenn mehrere Dateien `rain` enthalten, entscheidet die erste, die zur Spalte passt.

Diese Regeln funktionieren mit `vanillaClients`. Sie sind nur Serverzustand, daher braucht ein einfacher Client nichts aus dem Pack. Eine Regel, die einen Block nennt, den der Server nicht registriert, wird mit ihrem Fehler verworfen.

| Schlüssel             | Pflicht | Wert                    | Standard         | Was er macht                                                                                                                                                                                                                                          |
| --------------------- | ------- | ----------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | nein    | Objekt                  | keiner (Vanilla) | `fluid` muss `minecraft:water` sein. Zwei Quellen neben einem fließenden Block erzeugen nur an den genannten Orten eine dritte; sonst nie. Ohne den Schlüssel gilt überall die Vanilla-Regel. Lava-Dateien ignorieren ihn mit einem Fehler.           |
| `infinite.biomes`     | nein    | Liste aus Text          | jeder Biom       | Biom-IDs, oder `#` gefolgt von einem BiomeDictionary-Typ, etwa `#OCEAN`.                                                                                                                                                                              |
| `infinite.dimensions` | nein    | Liste aus Text          | jede Dimension   | Gleiche Namen wie `byDimension`. Sind beide Listen angegeben, muss der Ort auf beide passen.                                                                                                                                                          |
| `rain`                | nein    | Objekt                  | keiner (aus)     | `fluid` muss `minecraft:water` sein. Macht fließendes Wasser zu einer Quelle, solange es darauf regnet, wie oben beschrieben. Lava-Dateien ignorieren es mit einem Fehler, und ein unbekannter Schlüssel darin verwirft den Eintrag mit einem Fehler. |
| `rain.biomes`         | nein    | Liste aus Text          | jeder Biom       | Wie `infinite.biomes`.                                                                                                                                                                                                                                |
| `rain.dimensions`     | nein    | Liste aus Text          | jede Dimension   | Wie `infinite.dimensions`.                                                                                                                                                                                                                            |
| `rain.chance`         | nein    | ganze Zahl, 1 oder mehr | 160              | Eine von so vielen gewählten Spalten wird umgewandelt. Kleiner ist schneller; 1 wandelt jede gewählte Spalte um.                                                                                                                                      |
| `rain.maxLevel`       | nein    | ganze Zahl, 1 bis 7     | 4                | Fließendes Wasser von Stufe 1 bis zu dieser Stufe wird umgewandelt. Stufe 1 liegt neben einer Quelle, 7 ist der dünnste Rand. Fallendes Wasser wird nie umgewandelt.                                                                                  |
| `rain.minHeight`      | nein    | ganze Zahl              | keiner           | Niedrigstes Y, auf dem der Wasserblock liegen darf.                                                                                                                                                                                                   |
| `rain.maxHeight`      | nein    | ganze Zahl              | keiner           | Höchstes Y, auf dem der Wasserblock liegen darf.                                                                                                                                                                                                      |
| `rain.seaLevel`       | nein    | true oder false         | `false`          | `true`: Nur Wasser auf oder unter dem Meeresspiegel der Welt wird umgewandelt. `false`: Wasser wird in jeder Höhe umgewandelt.                                                                                                                        |
| `rain.inClaims`       | nein    | true oder false         | `true`           | `true`: Wasser innerhalb eines Claims wird wie jedes andere umgewandelt. `false`: Wasser innerhalb eines Claims wird nie umgewandelt.                                                                                                                 |

### Hinweise zu Versionen

- **Reichweite.** 1.12.2 nimmt ein `spread` bis 15. Moderne Versionen bleiben bei 7 stehen und schreiben eine Warnung, da ihr Flüssigkeitsstand nur 8 Mengen hält.
- **Items in Lava.** Auf 1.12.2 brennt ein gedropptes Item in einer Flüssigkeit mit Lava-Material und springt mit dem Brandgeräusch. Auf modernen Versionen springt es nicht.
- **Sinkende Items.** Auf 1.12.2 und 26.1.2 sinkt ein gedropptes Item in einer Flüssigkeit, wenn keine Schlüssel gesetzt sind. Auf 1.20.1, 1.21.1 und 26.2 schwebt es langsam. `buoyancy` macht jede Linie gleich.
- **Bewegungsschlüssel.** `drag`, `drift` und `buoyancy` wendet der Mod auf jeder Linie an, nicht der eigene Flüssigkeitscode des Spiels. `push` gilt auf 1.12.2 ebenfalls und setzt auf modernen Versionen die Strömung der Flüssigkeit. Ein Client mit einem anderen Pack ruckelt, wie bei jedem nicht passenden Inhalt.
- **Lava-Flüssigkeiten und Bewegung.** Auf 1.12.2 bewegt eine Lava-Flüssigkeit Lebewesen mit der Lava-Physik, oder wie an Land, sobald ein Kreatur- oder Item-Schlüssel ihr Brennen ersetzt. Auf modernen Versionen bewegen sich Lebewesen in jeder Flüssigkeit außer Wasser mit der Wasser-Physik.
- **Sicht in der Flüssigkeit.** Mit dem Kopf in einer Flüssigkeit verschleiert ein Lava-Material die Sicht auf etwa einen Block, jedes andere Material auf etwa 20. Das Unterwasser-Overlay erscheint, wenn `drown` auf `true` steht, oder auf einem Wasser-Material, wenn `drown` weggelassen wird.

## Materialien, Tabs, Sounds, Ore Dictionary

*blöcke und items*

`<namespace>/materials/*.json`

Der Pfad der Datei ist der Name des Materials, das ein Werkzeug- oder Rüstungsitem dann in `material` nennt.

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

| Schlüssel        | Pflicht | Wert                     | Standard                | Was er macht                                                                                                                                                              |
| ---------------- | ------- | ------------------------ | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | nein    | Ganzzahl, 0 oder mehr    | `1`                     | Werkzeugstufe. 0 Holz, 1 Stein, 2 Eisen, 3 Diamant; höhere Stufen bauen Blöcke aus Mods oder Pack-Blöcke ab, die mehr verlangen                                           |
| `durability`     | nein    | int                      | `250`                   | Benutzungen, bis es kaputtgeht                                                                                                                                            |
| `efficiency`     | nein    | float                    | `6.0`                   | Abbaugeschwindigkeit. Diamant ist 8                                                                                                                                       |
| `damage`         | nein    | float                    | `2.0`                   | Bonus auf den Angriffsschaden                                                                                                                                             |
| `enchantability` | nein    | int                      | `14`                    | Wie gut die Verzauberungen ausfallen. Gold ist 22                                                                                                                         |
| `repairItem`     | nein    | Itemname oder `#oreName` | keiner                  | Was es im Amboss repariert. Ein Wert, der mit `#` beginnt, ist ein Name aus dem Erzwörterbuch, sodass jedes Item, das darunter registriert ist, repariert (`#netherStar`) |
| `reduction`      | nein    | Liste aus vier Ints      |                         | Rüstungspunkte, in der Reihenfolge Füße, Beine, Brust, Kopf                                                                                                               |
| `toughness`      | nein    | float                    | `0.0`                   | Rüstungshärte, wie Diamant sie hat                                                                                                                                        |
| `equipSound`     | nein    | Soundname                | `item.armor.equip_iron` | Sound beim Anlegen der Rüstung                                                                                                                                            |
| `armorTexture`   | nein    | Texturpräfix             | der Dateiname           | Die Textur der getragenen Rüstung                                                                                                                                         |
| `requires`       | nein    | Liste von Zeichenketten  | keine                   | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die alle vorhanden sein müssen, sonst wird die Datei übersprungen                                                       |

### Kreativ-Tabs

*materialien, tabs, sounds, ore dictionary*

`<namespace>/tabs/*.json`

Der Pfad der Datei ist der Name des Tabs, sofern `label` ihn nicht überschreibt, und Blöcke, Items und Flüssigkeiten nennen ihn in `creativeTab`.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Schlüssel  | Pflicht | Wert                    | Standard      | Was er macht                                                                                                                          |
| ---------- | ------- | ----------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | nein    | Text                    | der Dateiname | Die ID des Tabs: Blöcke und Items nennen sie in `creativeTab`, der angezeigte Name kommt aus `itemGroup.<label>` in den Sprachdateien |
| `icon`     | nein    | Itemname                | keiner        | Das Item, das auf dem Tab abgebildet ist                                                                                              |
| `requires` | nein    | Liste von Zeichenketten | keine         | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die alle vorhanden sein müssen, sonst wird die Datei übersprungen                   |

Die Tabs werden einmal beim Serverstart gelesen, daher braucht eine Änderung einen Neustart. Weder `/rdpl reload` noch `/rdplserver reload` lesen sie neu.

### Sounds

*materialien, tabs, sounds, ore dictionary*

`<namespace>/sounds/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Eine Datei hier registriert ein Sound-Event mit dem Namen der Datei, ihr Inhalt wird nicht gelesen. Das Audio kommt aus der packeigenen `assets/<namespace>/sounds.json` im Vanilla-Format, liefere also beides.

Die Sounds werden einmal beim Serverstart gelesen, daher braucht eine Änderung einen Neustart. Weder `/rdpl reload` noch `/rdplserver reload` lesen sie neu.

### Ore Dictionary

*materialien, tabs, sounds, ore dictionary*

`<namespace>/oredict/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Fügt Ore-Dictionary-Namen zu Items hinzu, die es schon gibt. Jeder Schlüssel ist ein Ore-Dictionary-Name und sein Wert die Items, die darunter eingetragen werden, eigene feste Schlüssel hat eine solche Datei also nicht. Eigene Blöcke und Items eines Packs nennen ihre Namen stattdessen im `oreDict` der Variante.

Ein Schlüssel, der mit `-` beginnt, entfernt stattdessen: `"-ingotCopper": ["thermalfoundation:material:128"]` nimmt dieses Item vom Namen, und `["*"]` leert den Namen. Rezepte, die den Namen nutzten, passen sofort nicht mehr auf das Item, und genau das ist der Sinn. Ein Name, den nichts registriert, wird mit einem Fehler abgewiesen, ebenso ein Item, das der Name nicht trägt. Ein Eintrag, der für jede Metadaten-Variante registriert ist, wie Vanilla `plankWood` registriert, wird als Ganzes entfernt, welche Metadaten du auch nennst, und das Log sagt es; nenne ihn mit `:*`, um dasselbe offen zu sagen.

**Kopieren nach Muster.** Eine Datei mit einem `tag`-Schlüssel listet keine Namen auf. Sie fügt jedes Item, dessen Registry-Name einem Muster entspricht, einem Ore-Dictionary-Namen hinzu, sodass ein Pack einen Namen füllen kann, ohne jedes Mitglied aufzuzählen. Die anderen Schlüssel dieser Datei werden nicht als Ore-Dictionary-Namen gelesen.

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| Schlüssel  | Pflicht | Wert                    | Standard | Was er macht                                                                                                                                                                                                                                                                                                          |
| ---------- | ------- | ----------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`      | ja      | Ore-Dictionary-Name     |          | Der Name, der die Items bekommt. Ein Name mit Doppelpunkt, etwa `forge:ingots/copper`, wird in seinen Ore-Dictionary-Namen umgewandelt, wo es einen gibt. Sonst sagt das Log, dass er auf dieser Version keinen Ore-Dictionary-Namen hat, und die Datei wird ignoriert                                                |
| `matches`  | ja      | regulärer Ausdruck      |          | Ein Java-Muster, das mit einer Suche gegen den Registry-Namen jedes Items geprüft wird, geschrieben als `namespace:path`, sodass es überall im Namen trifft, außer es beginnt mit `^` oder endet mit `$`. Eine Datei ohne Muster, oder mit einem, das kein gültiger Ausdruck ist, wird ignoriert, und das Log sagt es |
| `from`     | nein    | Ore-Dictionary-Name     | keiner   | Kopiert nur von den Items, die schon unter diesem Namen eingetragen sind, mit dem Metadatenwert, den sie dort tragen. Ohne Angabe wird jedes Item im Spiel geprüft, und jeder Treffer tritt für jeden Metadatenwert `tag` bei. Ein `from`-Name ohne Mitglieder loggt einen Fehler und kopiert nichts                  |
| `requires` | nein    | Liste von Zeichenketten | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die alle vorhanden sein müssen, sonst wird die Datei übersprungen                                                                                                                                                                                                   |

Das Kopieren läuft einmal, nachdem jeder Mod seine Items registriert hat und nachdem die einfachen Dateien oben angewendet wurden. Ein Muster, das nichts trifft, wird als Warnung geloggt, und die Datei tut nichts. `content.oreDictionary` in der Konfiguration schaltet den ganzen Ordner ab.

```json
{
  "_note": "ruby equivalents",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| Schlüssel                     | Pflicht | Wert                | Standard | Was er macht                                                                              |
| ----------------------------- | ------- | ------------------- | -------- | ----------------------------------------------------------------------------------------- |
| ein Ore-Dictionary-Name       | ja      | Liste von Itemnamen |          | Die Items, die darunter eingetragen werden. Metadaten als dritter Teil, `"mypack:ruby:1"` |
| ein Name, der mit `_` beginnt | nein    | beliebig            |          | Wird übersprungen, eine Datei kann also eine Notiz an sich selbst tragen                  |

Das Ore Dictionary wird einmal beim Serverstart gelesen, daher braucht eine Änderung einen Neustart. Weder `/rdpl reload` noch `/rdplserver reload` lesen es neu.

## Eigenschaften überschreiben

*blöcke und items*

`<namespace>/overrides/<target>/<name>.json`

Der Pfad benennt das Ziel: Alles nach `overrides/` ist Namespace und Name des Blocks, Items oder Tranktyps, der geändert wird.

Überall sonst ersetzt ein Pack eine Datei oder fügt eine hinzu. Ein Override tut keines von beidem: Es ändert die Eigenschaften eines Blocks, Items oder Tranktyps, den es schon gibt, Vanilla oder Mod, ohne eine seiner Dateien anzufassen. Der Pfad benennt das Ziel: `overrides/minecraft/stone.json` ändert `minecraft:stone`, und `overrides/tconstruct/<name>.json` ändert den Block dieses Mods auf dieselbe Weise.

Eine Override-Datei kann statt eines Pfads einen Selektor nehmen: `"items": [...]` , `"blocks": [...]` oder `"fluids": [...]`. Mit einem Selektor benennt der Pfad nur noch die Datei, nicht mehr das Ziel. Item-Schlüssel erreichen dann jedes ausgewählte Item, Block-Schlüssel jeden ausgewählten Block und [Flüssigkeitsschlüssel](#flüssigkeitseigenschaften) jede ausgewählte Flüssigkeit. Die Einträge des Selektors nutzen die Item-Selektorformen: IDs, `ns:*`, `ns:id:meta`, `#ore` und `@tab:<name>`. `effects` bleibt pfadgebunden und wird in einer Selektordatei mit einem Fehler ignoriert. `weight` bezieht sich auf die eigene ID jedes Items und funktioniert daher auch mit Selektoren.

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
  "blocksSpawns": { "radius": 48, "mobs": "hostile" },
  "blocksWeather": { "radius": 32 },
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "full3d": true,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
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

| Schlüssel       | Wert                               | Was er macht                                                                                                                                                                                                                                                                                                       |
| --------------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hardness`      | float                              | Abbauzeit, dieselbe Zahl wie in einer Blockdefinition                                                                                                                                                                                                                                                              |
| `resistance`    | float                              | Explosionswiderstand                                                                                                                                                                                                                                                                                               |
| `slipperiness`  | float                              | `0.6` ist normaler Boden, `0.98` ist Eis                                                                                                                                                                                                                                                                           |
| `light`         | `0` bis `15`                       | Abgegebenes Licht                                                                                                                                                                                                                                                                                                  |
| `lightOpacity`  | `0` bis `255`                      | Wie viel Licht der Block schluckt                                                                                                                                                                                                                                                                                  |
| `soundType`     | einer der Sound-Typen              | Schritt-, Setz- und Abbaugeräusche                                                                                                                                                                                                                                                                                 |
| `harvestTool`   | Werkzeugklasse                     | Womit er abgebaut wird; `harvestToolLevel`, Standard `0`, setzt die Stufe                                                                                                                                                                                                                                          |
| `flammability`  | int                                | Wie bereitwillig er verbrennt; `fireSpread`, Standard `5`, wie bereitwillig Feuer ihn erreicht                                                                                                                                                                                                                     |
| `blocksSpawns`  | Objekt                             | Lässt den Block natürliches Spawnen um sich herum unterbinden, mit denselben `radius`, `mobs` und `entities` wie eine [Spawn-Abschirmung](03-blocks-and-items-1.md#schutz-vor-spawns-und-wetter) in einer Block-Definition. Eine Abschirmung, die die eigene Definition des Blocks setzt, wird durch diese ersetzt |
| `blocksWeather` | Objekt                             | Lässt den Block Regen und Schnee um sich herum abhalten, mit demselben `radius` wie eine [Wetter-Abschirmung](03-blocks-and-items-1.md#schutz-vor-spawns-und-wetter) in einer Block-Definition. Eine Abschirmung, die die eigene Definition des Blocks setzt, wird durch diese ersetzt                             |
| `randomTick`    | Objekt                             | Der Block wird bei seinem Zufallstick zu einem anderen Block, mit denselben `becomes`, `chance` und `sound` wie das [`randomTick`](03-blocks-and-items-1.md#dateischlüssel) einer Blockdefinition. Ein eigener Zufallstick des Blocks, falls er einen hat, läuft weiterhin zuerst                                  |
| `collision`     | `false` oder sechs Zahlen, 0 bis 1 | Ersetzt, woran Wesen stoßen, geschrieben wie das [`collision`](03-blocks-and-items-1.md#dateischlüssel) einer Blockdefinition. `false` lässt sie hindurchgehen. Funktioniert bei Blöcken, die ihre Boxen selbst bauen, etwa Zäune, Treppen und Scheiben                                                            |
| `speedFactor`   | Zahl, 0 oder mehr                  | Bei jedem Tick, den ein Wesen auf dem Block verbringt, wird seine Geschwindigkeit damit multipliziert, wie beim [`speedFactor`](03-blocks-and-items-1.md#dateischlüssel) einer Blockdefinition                                                                                                                     |
| `jumpFactor`    | Zahl, 0 oder mehr                  | Multipliziert den Sprung eines Mobs oder Spielers, der vom Block springt, wie beim [`jumpFactor`](03-blocks-and-items-1.md#dateischlüssel) einer Blockdefinition                                                                                                                                                   |
| `creativeTab`   | Tab-Name                           | Verschiebt den Block in diesen Tab                                                                                                                                                                                                                                                                                 |

### Item-Eigenschaften

*eigenschaften überschreiben*

Und diese, wenn das Ziel ein Item ist:

| Schlüssel        | Wert                                                      | Was er macht                                                                                                                                                                                                                                                                                                                   |
| ---------------- | --------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `maxStackSize`   | `1` bis `64`                                              | Stapelgröße                                                                                                                                                                                                                                                                                                                    |
| `maxDamage`      | int                                                       | Haltbarkeit                                                                                                                                                                                                                                                                                                                    |
| `containerItem`  | Item-Name                                                 | Bleibt im Handwerksraster zurück, wie ein Eimer                                                                                                                                                                                                                                                                                |
| `food`           | Objekt                                                    | Macht das Item essbar, siehe unten                                                                                                                                                                                                                                                                                             |
| `weight`         | Zahl ab 0                                                 | Traggewicht eines dieser Items (bei einem Block das seines Items), in der Einheit der Gewichtsdateien. Schlägt jeden Eintrag in den Gewichtsdateien. Siehe [Item-Gewichte](04-crafting-loot-and-trade.md#item-gewichte)                                                                                                        |
| `fireResistant`  | `true` oder `false`                                       | Das abgelegte Item brennt nicht in Feuer oder Lava. Ersetzt den Wert von `fireResistant` des Pack-Items, nur für diesen Schlüssel                                                                                                                                                                                              |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` oder eine Chatfarbe  | Ersetzt die `rarity` des Pack-Items, nur für diesen Schlüssel. Hat Vorrang vor der eigenen `rarity` jeder Variante. Ein unbekannter Name meldet einen Fehler im Log, und das Item wird `common`                                                                                                                                |
| `rarityWhen`     | Liste von Objekten                                        | Seltenheit nach den Daten oder Metadaten des Stacks, geschrieben wie in einer [Item-Datei](#item-dateischlüssel). Diese Einträge werden vor denen des Pack-Items selbst geprüft                                                                                                                                                |
| `glint`          | `true` oder `false`                                       | Erzwingt den Verzauberungsglanz an oder aus                                                                                                                                                                                                                                                                                    |
| `full3d`         | `true` oder `false`                                       | Wird wie ein Werkzeug (`true`) oder wie ein einfaches Item (`false`) gehalten                                                                                                                                                                                                                                                  |
| `enchantability` | int, 0 oder mehr                                          | Wie gut die Verzauberungen sind, die ein Verzauberungstisch ihm gibt, bei jedem Item. Gold ist 22                                                                                                                                                                                                                              |
| `creativeTab`    | Tab-Name                                                  | Verschiebt das Item in diesen Tab                                                                                                                                                                                                                                                                                              |
| `harvestLevels`  | Objekt von Werkzeugklasse zu Stufe                        | Setzt die Erntestufe des Items für jede Werkzeugklasse, die es nennt, etwa `pickaxe`                                                                                                                                                                                                                                           |
| `attributes`     | Objekt                                                    | Ersetzt die `attributes` des Pack-Items, nur für diesen Schlüssel. Nimmt dieselben Formen wie eine Item-Datei: `{"generic.attackDamage": 4}` oder die lange Form mit `amount`, `operation` (`0` bis `2`) und `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` oder `head`). Ohne Slot gilt der natürliche Slot des Items |
| `repair`         | `false`, oder eine Item-ID, `ns:id:meta`, `#ore` oder `*` | Ersetzt die `repair` des Pack-Items, nur für diesen Schlüssel. `false` verweigert die Reparatur am Amboss. `true` oder ein leerer Text meldet einen Fehler im Log und lässt die Reparatur unberührt                                                                                                                            |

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

Unter `overrides/minecraft/planks.json` brechen Bretter damit ungefähr so schnell wie Erde und lassen sich essen. `food` nimmt `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` erlaubt Essen bei voller Hungerleiste) und `effects`, dessen Einträge genauso geschrieben werden wie bei einem Tranktyp. Ein Item, das schon Essen ist, nimmt neue `heal`, `saturation` und `alwaysEdible`; `effects` darauf wird nicht unterstützt, und das Log sagt es. Setzt das essbare Item einen Block, ziel zum Essen in den Himmel, denn Zielen auf einen Block setzt ihn: Das ist Vanillas Benutzungsreihenfolge, kein Fehler.

### Flüssigkeitseigenschaften

*Eigenschaftsüberschreibungen*

Eine Datei mit einer `fluids`-Liste ändert bereits vorhandene Flüssigkeiten. Die Liste enthält Flüssigkeitsnamen oder `*` für jede Flüssigkeit, und diese Schlüssel gelten nur in einer solchen Datei:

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

| Schlüssel         | Wert                                     | Was er bewirkt                                                                                    |
| ----------------- | ---------------------------------------- | ------------------------------------------------------------------------------------------------- |
| `temperature`     | int, Kelvin                              | Die Temperatur der Flüssigkeit                                                                    |
| `density`         | int                                      | Negative Werte lassen sie nach oben steigen                                                       |
| `viscosity`       | int                                      | Wie langsam sie fließt                                                                            |
| `luminosity`      | `0` bis `15`                             | Abgegebenes Licht                                                                                 |
| `gaseous`         | `true` oder `false`                      | Ob sie als Gas behandelt wird                                                                     |
| `color`           | Hex-Farbe                                | Farbton der Flüssigkeit                                                                           |
| `rarity`          | `common`, `uncommon`, `rare` oder `epic` | Die Seltenheit der Flüssigkeit                                                                    |
| `unlocalizedName` | Text                                     | Der Name, unter dem die Flüssigkeit angezeigt wird, gelesen aus dem Lang-Schlüssel `fluid.<text>` |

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

Overrides sind live. Die ursprünglichen Werte werden vor der ersten Änderung festgehalten, also springt nach dem Deaktivieren des Packs und `/rdpl reload` alles auf den alten Stand zurück, ganz ohne Neustart; dasselbe passiert bei jedem Betreten einer Welt. Eine Datei pro Ziel: Überschreiben zwei Packs dasselbe, ersetzt die Datei des späteren Packs die frühere komplett, und das Log sagt es.

Dazu gehört `randomTick`: Eine Regel, die ein Neuladen hinzufügt oder entfernt, greift sofort, und zwar in bereits geladenen Chunks ebenso wie in neuen.

Zwei Grenzen, die man kennen sollte. Ein Block oder Item, dessen eigener Code eine Eigenschaft berechnet, ignoriert das Feld dahinter: Das Override greift, ändert aber nichts; Vanilla macht das nur beim Explosionswiderstand von Treppen, Mods dürfen es überall. Und essbar gemachte Items funktionieren nur bei Items ohne eigenes Rechtsklick-Verhalten: Ein Item, das beim Benutzen schon etwas tut, tut das weiterhin.

Overrides brauchen das Pack auf Client und Server, denn Abbaugeschwindigkeit, Licht und Essen passieren auf dem Bildschirm des Spielers; für rein serverseitige Packs taugen sie nicht. `overrides` in der Config-Kategorie `content` schaltet den Ordner komplett ab.

**Was `/rdplserver reload` neu lädt.** In einer laufenden Welt werden diese Ordner erneut gelesen: `anvils`, `affixes`, `enchanting`, `sleeping`, `hardness` (die Gruppen, nicht der Durchlauf des Welt-Generators, der Blöcke tauscht), `raids`, `ranks`, `fluids` (die Vanilla-Flüssigkeitsregeln), `orders`, `disabled` (welche Items und Blöcke ausgeblendet oder gesperrt sind, nicht bereits entfernte Rezepte), `dungeons`, `dungeonthemes`, `structuremaps`, `exposures`, `gates`, `intro`, `weights` und die Mob-Drops. Ein Handler, dessen Bedingung erst durch eine Pack-Änderung wahr wird, wird am Ende des Neuladens registriert. Das Leeren von `weights` löscht die Gewichtsanzeige auf jedem Client auf einmal.

**Was weiterhin einen Neustart braucht.** `materials`, `tabs`, `sounds`, `oredict`, die Dateien der Behälter-, Portway- und Upgrade-Blöcke und -Items, `entities` (Entitätsvarianten), die Daten der Handels-Tore, die Härte-Blocktausche in der Weltgenerierung, Rezepte, die bereits deaktivierte Dateien entfernt haben, und der gefüllte Generator, alles unter `worldgen` sowie die Dateien `celestial`, `dimensions` und Station. Wird eine davon geändert und neu geladen, passiert nichts, bis der Server neu startet.

## Härtegruppen

*blöcke und items*

`<namespace>/hardness/*.json`

Der Pfad der Datei benennt die Gruppe im Log, sonst liest ihn nichts, mehrere Dateien addieren sich also.

Gibt einer Gruppe von Blöcken einen Faktor für die Abbauzeit, der pro Blockposition gewürfelt wird. Der Block selbst wird nie verändert: Nichts wird registriert, nichts in die Welt geschrieben, und eine Welt ohne das Pack ist ganz gewöhnliches Vanilla.

```json
{
  "blocks": ["minecraft:stone:0"],
  "except": [{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": 0,
  "maxHeight": 255,
  "unbreakable": false,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "team": "red",
  "dimensions": ["overworld"], "dimensionsAreBlacklist": false,
  "environments": ["storm"],
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Abbauen und Sprengen

*härtegruppen*

| Schlüssel         | Pflicht | Wert                                   | Standard    | Was er macht                                                                                                                                                                                                                                                                             |
| ----------------- | ------- | -------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | ja      | Liste von Blocknamen oder Objekten     |             | Die Gruppe. Dieselben drei Formen wie `replace` bei der Weltgenerierung                                                                                                                                                                                                                  |
| `except`          | nein    | Liste von Blocknamen oder Objekten     | keine       | Wieder aus der Gruppe genommen, was auch immer `blocks` sagt                                                                                                                                                                                                                             |
| `miningTime`      | nein    | Zahl oder Objekt mit `min` und `max`   | `1.0`       | Um wie viel länger der Block zum Abbauen braucht, für einen Spieler wie für einen `digs`-Mob                                                                                                                                                                                             |
| `blastResistance` | nein    | Zahl oder Objekt mit `min` und `max`   | `1.0`       | Multipliziert den Explosionswiderstand des Blocks                                                                                                                                                                                                                                        |
| `buckets`         | nein    | 1 bis 256                              | `10`        | In wie viele Stufen die Spanne geteilt wird                                                                                                                                                                                                                                              |
| `minHeight`       | nein    | int                                    | `0`         | Darunter ist der Wurf die härteste Stufe                                                                                                                                                                                                                                                 |
| `maxHeight`       | nein    | int                                    | `255`       | Darüber ist der Wurf die härteste Stufe                                                                                                                                                                                                                                                  |
| `unbreakable`     | nein    | Wahrheitswert                          | `false`     | `true`: Kein Spieler im Überleben oder Abenteuer und kein `digs`-Mob kann die Blöcke der Gruppe abbauen, egal was `miningTime` sagt. Kreativ bricht sie weiterhin, und Sprengungen richten sich weiter nach `blastResistance`. `false`: Sie brechen in dem Tempo, das `miningTime` setzt |
| `field`           | nein    | Objekt                                 | siehe unten | Die Form, zu der sich der Wurf zusammenballt                                                                                                                                                                                                                                             |
| `requires`        | nein    | Liste von Mod-IDs oder Pack-Namespaces | keine       | Die Datei wird übersprungen, wenn nicht alle da sind                                                                                                                                                                                                                                     |

Eine einzelne Zahl gibt jedem Block der Gruppe denselben Faktor, und nichts wird gewürfelt. Ein `min` und ein `max` würfeln pro Position: `max`, wo das Feld leer ist, `min` in der Mitte eines Klumpens, und die Stufen dazwischen entscheidet `buckets`.

### Abbauen im Abenteuermodus und Freischaltungen

*härtegruppen*

| Schlüssel     | Pflicht | Wert             | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------- | ------- | ---------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | nein    | Wahrheitswert    | `false`  | `true`: Der Block bleibt stehen, wenn er abgebaut ist: Drops, Erfahrung, Werkzeugverschleiß und Bruchgeräusch geschehen alle, und der Block ist noch da, um ihn erneut abzubauen, sodass die Gruppe eine endlose Ader ist, in dem Tempo, das `miningTime` setzt. Das Skript-Ereignis `block_break` feuert zuerst, vor jedem Drop, und ein Skript, das es abbricht, stoppt das Abbauen ohne Drop. Kreativ entfernt ihn wie immer. `false`: Der Block wird wie üblich abgebaut        |
| `adventure`   | nein    | Objekt           | keines   | Wer die Gruppe im Abenteuermodus abbauen darf, wo sonst nichts bricht. `tools` nennt die Gegenstände, von denen einer in der Hand sein muss, leer für alles, was gehalten wird; `teams`, `players` und `entities` sagen wer, ein Team über seinen Namen, ein Spieler über seinen Namen, ein Mob über seine Entity-ID für die `digs`-Aufgabe, und alle drei leer heißt jeder mit dem Werkzeug. Überlebens- und Kreativmodus bleiben unberührt                                        |
| `advancement` | nein    | `namespace:path` | keiner   | Die Gruppe gilt für einen Spieler erst, wenn er diesen Fortschritt hat. Zwei Gruppen dürfen denselben Block nennen, eine mit Fortschritt und eine ohne, und die freigeschaltete gewinnt; ein Spieler ohne ihn bekommt die schlichte Gruppe, oder Vanilla, wenn es keine gibt. Mobs haben keine Fortschritte, also erreicht eine gesperrte Gruppe nie eine `digs`-Aufgabe, und Explosionswiderstand und der Texturwurf, die keinem Spieler gehören, kommen aus der schlichten Gruppe |
| `becomes`     | nein    | Objekt           | keiner   | Die Blöcke der Gruppe werden weltweit zu einem anderen Block, sobald irgendein Spieler `advancement` erreicht: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Jeder geladene Chunk wird sofort durchgegangen, ein später geladener beim Laden, ein später erzeugter gleich nach dem Setzen seiner Erze, sodass der alte Block für immer weg ist. Gib dem neuen Block eine eigene Gruppe, um sein Abbauen zu ändern                                           |

### Wer und wo

*Härtegruppen*

| Schlüssel                                                                                               | Pflicht | Wert                                 | Standard | Was er bewirkt                                                                                                                                                                                                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------- | ------- | ------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | nein    | wie bei einer Rezeptsperre           | keine    | Die Stellung, die ein Spieler braucht, damit die Gruppe für ihn zählt, geprüft wie bei einer Rezeptsperre und zusammen mit `advancement`, wenn beides gesetzt ist. Mobs haben keine Stellung, daher erreicht eine solche Gruppe nie eine `digs`-Aufgabe                                                                                      |
| `dimensions`                                                                                            | nein    | Liste von Dimensions-IDs oder -Namen | beliebig | Die Gruppe zählt nur in diesen Dimensionen, oder überall außer dort, wenn `dimensionsAreBlacklist` auf `true` steht. Gleiche Namen wie bei `byDimension` einer Flüssigkeit, numerische IDs funktionieren auch. Abbaugeschwindigkeit, Sprengwiderstand und der Texturwurf folgen alle daraus, und anderswo lässt `becomes` die Blöcke in Ruhe |
| `dimensionsAreBlacklist`                                                                                | nein    | boolean                              | `false`  | `true`: `dimensions` nennt die zu meidenden Dimensionen. `false`: es nennt die einzigen Dimensionen, in denen die Gruppe zählt                                                                                                                                                                                                               |
| `environments`                                                                                          | nein    | Liste von Umgebungsnamen             | beliebig | Die Gruppe zählt nur dort, wo eine dieser Umgebungen am Block aktiv ist. Ist auch `dimensions` gesetzt, müssen beide zutreffen. Abbaugeschwindigkeit, Explosionsresistenz und die Texturauswahl richten sich alle danach                                                                                                                     |

Explosionsresistenz und Texturauswahl gehören keinem Spieler, daher gibt eine Gruppe mit einem Rang sie nie.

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

Jeder Block zieht seine eigene Stufe, und ein Block eine Fläche weiter kann eine schwächere Stufe an ihn weitergeben. Das gibt dichte, feine Sprenkel, meist einzelne Blöcke, mit hier und da einem größeren Fleck, wo sie zusammentreffen. Von beiden kommt das dem Gefühl beim Abbauen in dem Mod am nächsten, von dem diese Idee stammt.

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
| `chances` | nein    | Liste von ints, je Tausend | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Wie oft ein Block auf welcher Stufe anfängt, weichste zuletzt. Was übrig bleibt, ist die härteste Stufe |
| `spread`  | nein    | 0.0 bis 1.0                | `0.15`                                 | Wie oft eine Stufe an den Nachbarblock weitergeht, eine oder drei Stufen schwächer                      |

Die Liste ist von hart nach weich geordnet, der letzte Eintrag ist also die weichste Stufe und der erste liegt eine über der härtesten. Die Zahlen oben ergeben zusammen 190 Promille, also ziehen etwa acht von zehn Blöcken keine eigene Stufe und beginnen als härteste Stufe. `spread` hebt einige davon an, sodass gut sieben von zehn bei der härtesten Stufe bleiben und der Rest verstreut dazwischen liegt.

#### seeded

*das feld*

Saatpunkte sitzen auf einem Gitter, das sich aus der Welt und der Position ergibt, und die Stufe eines Blocks ergibt sich daraus, wie nah er dem nächsten liegt. Das gibt weniger, größere, rundere Flecken, die ineinanderlaufen, und es kann Arme treiben.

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

Ohne `arms` sind die Flecken rund. Gibt man einem Saatpunkt Arme, wird er zu einem Knoten mit Ranken, und Arme benachbarter Knoten strecken sich einander entgegen – das ist dann eine Ader statt eines Klumpens. Halte `reach` über der Hälfte von `cell`, sonst können die Flecken einander nicht berühren und es bleiben einzelne Kugeln mit nichts dazwischen.

### Sichtbar machen

*härtegruppen*

Der Faktor allein ist unsichtbar. Damit ein Spieler sieht, welche Blöcke zäh sind, gib dem Block einen Blockstate mit einer Variante je Stufe, alle mit gleichem Gewicht, die härteste zuerst:

```json
{
  "variants": {
    "normal": [
      { "model": "mypack:stone_step0", "weight": 1 },
      { "model": "mypack:stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft wählt eine Variante ohnehin schon anhand der Position eines Blocks, und eine Härtegruppe gibt ihm stattdessen die Stufe, so passen Textur und Faktor immer zusammen.

Drei Dinge müssen stimmen, und keines davon meldet sich, wenn es falsch ist.

**Genau `buckets` Einträge, alle gleich schwer.** Die Stufe wird als Platz in der Liste genommen, eine Liste anderer Länge oder mit unterschiedlichen Gewichten zeigt also stillschweigend auf die falsche Textur.

**Ein Modellname ohne `block/` davor.** Ein Blockstate setzt `block/` selbst davor, `"model": "mypack:step_stone"` liest also die Datei unter `models/block/step_stone.json`. Schreibt man `mypack:block/step_stone`, wird nach `models/block/block/step_stone.json` gesucht, was es nicht gibt, und der Eintrag fällt kommentarlos weg.

**Derselbe Schlüssel, nach dem das Spiel fragt.** Nicht jeder Block ist unter dem Schlüssel abgelegt, den seine Eigenschaften vermuten lassen. Vanilla-Stein legt alles unter `normal` ab, nicht unter `variant=stone`, ein Override, das nur `variant=stone` schreibt, wird also zusammengeführt und danach nie angesehen. Beide Schlüssel zu schreiben ist unbedenklich, denn zusammengeführt wird je Schlüssel, und ein Pack sticht, was vorher da war.

Setze `worldgenDebug` auf `true`, dann wird jede Härtegruppe beim Betreten einer Welt gegen ihr gebackenes Modell geprüft: welcher Blockstate, wie viele Varianten übrig blieben, welche Textur jede davon bekam und welche Packs das Spiel dafür zusammengeführt hat. Das ist der schnellste Weg zu allen drei Punkten oben, und es warnt auch, wenn das Ersetzen eines geteilten Blockstates einen Zustand verändert hat, den die Gruppe nie genannt hat.

### Was nicht erreicht wird

*härtegruppen*

Nur das Abbauen durch einen Spieler wird verändert. Maschinen, die Blöcke abbauen, lesen die Härte des Blocks direkt und merken nichts davon. Blöcke, die ein Spieler setzt, werden wie alle anderen gewürfelt, denn der Wurf gehört zum Ort und nicht zum Block, und ein anderswohin getragener Block nimmt an, was sein neuer Ort sagt.

## Grassamen

*blöcke und items*

`<namespace>/grass_seeds/*.json`

Der Dateiname steht nur im Log, sonst liest ihn niemand, daher stapeln sich mehrere Dateien.

Ändert die Samen, die beim Abbauen von hohem Gras fallen können. Ein Pack fügt seinen eigenen Samen zur Liste hinzu oder nimmt einen Vanilla-Samen heraus.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Schlüssel      | Typ                | Standard | Was er macht                                                                                                                                                                 |
| -------------- | ------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | Liste              | keine    | Hinzuzufügende Samen. Jeder Eintrag ist ein Objekt mit den Schlüsseln unten.                                                                                                 |
| `add[].item`   | Item-ID            | keine    | Das Samen-Item als `namespace:name` oder `namespace:name:meta`. Ein unbekanntes Item schreibt eine Zeile ins Log, die Datei und ID nennt, und der Eintrag wird übersprungen. |
| `add[].weight` | Zahl               | `10`     | Wie wahrscheinlich der Samen gegenüber den anderen in der Liste ist. Vanilla-Weizensamen wiegen 10. Nie unter 1.                                                             |
| `remove`       | Liste von Item-IDs | keine    | Samen-Items, die aus der Liste genommen werden, auch Vanilla-Samen. Ein `remove`, das keinen Eintrag trifft, schreibt ins Log, dass nichts getroffen wurde.                  |
| `requires`     | Liste              | keine    | Pack-IDs, die alle geladen sein müssen, damit die Datei gilt.                                                                                                                |

Alle Entfernungen einer Datei laufen zuerst, danach alle Hinzufügungen, daher ist ein Samen, der in einer Datei entfernt und in einer anderen hinzugefügt wird, vorhanden. Die Liste wird vor jedem Neuladen auf die des Spiels zurückgesetzt, sodass das Entfernen eines Packs Weizensamen wiederherstellt.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](03-blocks-and-items-1.md) · [Weiter →](04-crafting-loot-and-trade.md)
