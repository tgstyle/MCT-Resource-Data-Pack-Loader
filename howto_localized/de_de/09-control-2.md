[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](09-control-1.md) · [Weiter →](10-other-mods.md)

## Was jede Gruppe macht

*steuerung*

### Erze

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": [0, -1],
    "blockOreDimensionsAreBlacklist": false,
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectWear": 2,
    "prospectSlow": 2,
    "prospectDrops": false
  }
}
```

| Einstellung                      | Typ                        | Standard        | Was sie macht                                                                                                                                                                                                                                                                                   |
| -------------------------------- | -------------------------- | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | boolean                    | `false`         | `true`: Hindert jeden Mod und Minecraft daran, Erz zu generieren, außer den Mods in `oreWhitelist`. Erreichbar ist nur Generierung, die über Forges Erzgenerierungs-Event läuft, also Minecraft und die meisten, aber nicht alle Mods. `false`: Erz generiert wie üblich, nichts wird blockiert |
| `oreWhitelist`                   | Liste von Mod-IDs          | `["minecraft"]` | Die Mods, die weiter Erz generieren dürfen, solange `blockOres` `true` ist                                                                                                                                                                                                                      |
| `oreTypes`                       | Liste von Erztypen         | keine           | Für welche Erztypen das gilt, in Forges Schreibweise `COAL`, `IRON`. Leer heißt jeder Typ                                                                                                                                                                                                       |
| `oreTypesAreBlacklist`           | boolean                    | `true`          | `true`: Die in `oreTypes` genannten Typen werden blockiert. `false`: Nur diese Typen generieren                                                                                                                                                                                                 |
| `blockOreDimensions`             | Liste von int              | keine           | Die Dimensionen, in denen Erz blockiert wird, leer heißt jede. Eine Dimension außerhalb wird gar nicht angefasst, die Erze eines anderen Mods generieren dort also unbehelligt, während die Oberwelt blockiert bleibt                                                                           |
| `blockOreDimensionsAreBlacklist` | boolean                    | `false`         | `true`: Die genannten Dimensionen sind die, die in Ruhe gelassen werden. `false`: Es gilt nur für die genannten Dimensionen                                                                                                                                                                     |
| `prospectItems`                  | Liste von `item=Einträgen` | keine           | Gegenstände, die nach Worldgen-Einträgen der Form `vein` schürfen, wenn ein schleichender Spieler mit einem davon in der Hand einen Block abbaut. Die Schreibweise steht im Absatz darunter                                                                                                     |
| `prospectItemsAreBlacklist`      | boolean                    | `false`         | `true`: Die Liste jedes Items nennt die Einträge, die es nicht liest. `false`: Sie nennt die Einträge, die es liest                                                                                                                                                                             |
| `prospectWear`                   | int                        | `2`             | Das Wievielfache der normalen Abnutzung ein Schürfabbau das Werkzeug kostet. `2`, doppelt, ist das Mindeste, und ein Gegenstand ohne Haltbarkeit zahlt nichts                                                                                                                                   |
| `prospectSlow`                   | int                        | `2`             | Um das Wievielfache länger braucht ein schleichender Spieler mit einem markierten Gegenstand zum Abbau eines Blocks. `1` ist normale Geschwindigkeit                                                                                                                                            |
| `prospectDrops`                  | boolean                    | `false`         | `true`: Ein im Schürfmodus abgebauter Block droppt weiterhin und gibt Erfahrung. `false`: Die Probe wird verbraucht                                                                                                                                                                             |

**Die Lesung.** Ein `prospectItems`-Eintrag wird `item=eintrag|eintrag[,Radius in Chunks]` geschrieben, oder `item=*[,Radius]` für jeden vein-Eintrag, Radius standardmäßig 8. Wer schleichend mit so einem Gegenstand in der Hand einen Block abbaut, erfährt für jeden Eintrag, den er liest, `Möglicher Fund von <Erz> <Richtung> von hier, <weiter unten | weiter oben | etwa auf dieser Tiefe>` — eine von acht Himmelsrichtungen vom abgebauten Block zur nächsten angelegten Ader, nie eine Position; `genau hier`, wenn der Block schon in der Reichweite der Ader liegt, und `Hier deutet nichts auf etwas hin`, wenn im Radius nichts angelegt ist. Das Erz heißt nach dem `prospectAs` des Eintrags, sonst nach seinem Dateinamen. Die Lesung spielt dieselben Würfe nach, die die Generierung macht, stimmt also auch für noch nicht gebautes Land, und ein markierter Gegenstand sagt in seinem Tooltip, wonach er schürft.

### Biome

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:mesa", "minecraft:mesa_rock"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": [0],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

| Einstellung                        | Typ                 | Standard          | Was sie macht                                                                                                                                                                                                                                                                                                                             |
| ---------------------------------- | ------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockBiomes`                      | boolean             | `false`           | `true`: Hindert jedes Biom am Generieren außer denen der Mods in `biomeWhitelist`. Blockierte Biome werden auf der fertigen Biomkarte ersetzt, der einzige Weg zu Ozeanen, Pilzinseln, Mesa-Varianten, Dschungel, Hügeln und Küsten. Blockiere alle, und die Oberwelt wird von selbst zur Void-Welt. `false`: Biome generieren wie üblich |
| `biomeWhitelist`                   | Liste von Mod-IDs   | `minecraft`       | Die Mods, deren Biome trotz `blockBiomes` weiter generieren. Ein Pack-Biom nutzt den Namespace des Packs                                                                                                                                                                                                                                  |
| `biomeNames`                       | Liste von Biomnamen | keine             | Biome, für die das gilt, nach Namen, egal wem sie gehören und was die Whitelist sagt. Ein lesbarer Name wie `Birch Forest`, ein vollständiger Registrierungsname, ein nackter Pfad wie `mesa` oder ein `#`-Biom-Dictionary-Typ, unabhängig von Groß- und Kleinschreibung                                                                  |
| `biomeNamesAreBlacklist`           | boolean             | `true`            | `true`: Die Namen in `biomeNames` werden blockiert. `false`: Nur diese Namen generieren                                                                                                                                                                                                                                                   |
| `blockBiomeDimensions`             | Liste von int       | `0`, die Oberwelt | Die Dimensionen, in denen Biome blockiert werden. Leer heißt jede                                                                                                                                                                                                                                                                         |
| `blockBiomeDimensionsAreBlacklist` | boolean             | `false`           | `true`: Das Blockieren überspringt die genannten Dimensionen. `false`: Es gilt nur für sie                                                                                                                                                                                                                                                |

`blockBiomes` und `biomeWhitelist` arbeiten nach Mod, `biomeNames` mit `biomeNamesAreBlacklist` nach Namen. Blockierte Biome werden auf der fertigen Biomkarte ersetzt, und nur so kommt man an Ozeane, Pilzinseln, Mesa-Varianten, Dschungel, Hügel und Küsten heran: Die werden außerhalb der Listen ausgewählt, die ein Mod bearbeiten kann. Blockiere jedes Biom, und die Oberwelt wird von selbst zur Void-Welt. `blockBiomeDimensions` beschränkt das Ganze auf bestimmte Dimensionen – leer heißt jede –, und `blockBiomeDimensionsAreBlacklist` macht aus dieser Liste einen Ausschluss.

`biomeNames`, `biomeWhitelist` und `flatBedrockBiomes` nehmen neben einfachen Namen auch Muster- und kombinierte Einträge. Das blockiert die Mesa, jedes Biom, dessen Name auf `ocean` endet, und jedes Biom mit `ocean` im Namen, das kalt oder der Tiefsee ist:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:mesa",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Eintrag                  | Passt auf                                                                                                                                                     |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<pattern>"}` | Biome, deren vollständiger Registername, etwa `minecraft:deep_ocean`, ganz zum Muster passt. In `biomeWhitelist` prüft der Eintrag das Biom, nicht die Mod-ID |
| `{"and": [<entries>]}`   | Biome, auf die jeder Eintrag darin passt                                                                                                                      |
| `{"or": [<entries>]}`    | Biome, auf die mindestens ein Eintrag darin passt                                                                                                             |

Ein Eintrag in `and` oder `or` ist ein einfacher Name in den obigen Formen oder ein weiteres Objekt. Ein Muster, das kein gültiger regulärer Ausdruck ist, wird mit Datei, Liste und Muster ins Log geschrieben, und sein Eintrag wird ignoriert. Ein Muster, das auf kein registriertes Biom passt, wird ebenfalls ins Log geschrieben. Die ganze Tabelle steht auf der Referenzseite.

#### Features und Seen nach Biom

*was jede Gruppe tut*

**Ein Biom-Eintrag kann Welt-Features entfernen und einen See hinzufügen.** Das Objekt `biomes` in `settings` nimmt einen Eintrag je Biom, benannt nach seiner ID, einem nackten Pfad wie `plains`, einem Anzeigenamen oder einem `#`-Biomtyp wie `#SANDY`. `remove_features` listet Features, die in den genannten Biomen nicht mehr erzeugt werden. `lakes` fügt in ihnen einen See aus einem gewählten Block hinzu.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:lake_water", "minecraft:tree"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      },
      "#SANDY": {
        "remove_features": ["minecraft:cactus", "minecraft:desert_well"]
      }
    }
  }
}
```

| Schlüssel         | Typ           | Standard | Was er macht                                                                                                                                                                                                                   |
| ----------------- | ------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `remove_features` | Liste von IDs | keine    | Features, deren Erzeugung in den genannten Biomen abgebrochen wird. Eine ID, die in der Tabelle unten nicht steht, wird einmal mit den bekannten IDs ins Log geschrieben und ignoriert                                         |
| `lakes`           | Objekt        | keine    | Fügt einen See aus `block` in den genannten Biomen hinzu, gesetzt vom Seen-Generator von Vanilla, wenn die Population des Chunks fertig ist. Ein Chunk mit einem Dorf darin bekommt keinen, wie bei den Wasserseen von Vanilla |
| `lakes.block`     | Block-ID      | keine    | Der Block, mit dem der See gefüllt wird: `minecraft:water`, `minecraft:lava` oder ein anderer Block. Pflicht                                                                                                                   |
| `lakes.chance`    | ganze Zahl    | `4`      | Einer von so vielen Chunks bekommt einen See, wie bei Vanillas `waterLakeChance`. `1` ist jeder Chunk. Jeder See ist ein Versuch an einer zufälligen Stelle, und ein Versuch ohne Platz setzt nichts                           |

| Feature-ID                    | Was nicht mehr erzeugt wird                |
| ----------------------------- | ------------------------------------------ |
| `minecraft:tree`              | Bäume                                      |
| `minecraft:flower`            | Blumen                                     |
| `minecraft:grass`             | Hohes Gras und Farne                       |
| `minecraft:dead_bush`         | Totes Gebüsch                              |
| `minecraft:mushroom`          | Pilze                                      |
| `minecraft:big_mushroom`      | Riesenpilze                                |
| `minecraft:reed`              | Zuckerrohr                                 |
| `minecraft:cactus`            | Kakteen                                    |
| `minecraft:sand`              | Sandflecken                                |
| `minecraft:gravel`            | Kiesflecken                                |
| `minecraft:clay`              | Lehmflecken                                |
| `minecraft:lily_pad`          | Seerosenblätter                            |
| `minecraft:pumpkin`           | Kürbisflecken                              |
| `minecraft:desert_well`       | Wüstenbrunnen                              |
| `minecraft:ice_spike`         | Eiszapfen                                  |
| `minecraft:fossil`            | Fossilien                                  |
| `minecraft:forest_rock`       | Moosfelsen                                 |
| `minecraft:lake_water`        | Wasserseen                                 |
| `minecraft:lake_lava`         | Lavaseen                                   |
| `minecraft:dungeon`           | Verliese                                   |
| `minecraft:animals`           | Tiere, die mit dem Chunk entstehen         |
| `minecraft:freeze`            | Eis- und Schneeschichten an der Oberfläche |
| `minecraft:nether_fire`       | Feuer im Nether                            |
| `minecraft:nether_glowstone`  | Glowstone-Haufen im Nether                 |
| `minecraft:nether_lava`       | Lava im Nether                             |
| `minecraft:nether_lava_small` | Kleine Lavataschen im Nether               |
| `minecraft:nether_magma`      | Magma im Nether                            |

Ein Feature wird nach dem Biom an einem Punkt des gerade befüllten Chunks beurteilt, daher folgt ein Chunk an einer Biomgrenze diesem einen Biom als Ganzes. `minecraft:lake_water` und `minecraft:lake_lava` verhindern die Seen, die der Weltgenerator selbst macht, und lassen die von `lakes` hinzugefügten stehen.

### Generatoren

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": [0],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mrtjpcore=ores", "deworldgenhandler=structures"],
    "logBlockedGenerators": true
  }
}
```

| Einstellung                            | Typ                                       | Standard          | Was sie macht                                                                                                                                                                                                                                                                                                  |
| -------------------------------------- | ----------------------------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | boolean                                   | `false`           | `true`: Hindert andere Mods daran, über ihre eigenen Weltgeneratoren zu generieren — so fügen Mods hinzu, was Forges Events nie sehen: Schleiminseln, Höhlenkristalle und dergleichen. Die eigene Pack-Generierung dieses Mods wird nie blockiert. `false`: Die Weltgeneratoren anderer Mods laufen wie üblich |
| `generatorWhitelist`                   | Liste von Mod-IDs                         | `minecraft`       | Die Mods, die ihre eigenen Generatoren weiter laufen lassen dürfen                                                                                                                                                                                                                                             |
| `blockedGenerators`                    | Liste von Mod-IDs oder Klassennamenteilen | keine             | Einzelne Generatoren, die rundweg blockiert werden, was die Whitelist auch sagt                                                                                                                                                                                                                                |
| `blockGeneratorDimensions`             | Liste von int                             | `0`, die Oberwelt | Die Dimensionen, für die das gilt. Leer heißt jede                                                                                                                                                                                                                                                             |
| `blockGeneratorDimensionsAreBlacklist` | boolean                                   | `false`           | `true`: Das Sperren überspringt die genannten Dimensionen. `false`: Es gilt nur für sie                                                                                                                                                                                                                        |
| `generatorTypes`                       | Liste von Typen                           | keine             | Blockiert danach, was ein Generator macht, statt danach, wem er gehört: `ores`, `structures`, `flora`, `lakes`, `terrain` oder `unknown` für die, auf die nichts passte                                                                                                                                        |
| `generatorTypesAreBlacklist`           | boolean                                   | `true`            | `true`: Die Typen in `generatorTypes` werden gesperrt. `false`: Nur diese Typen generieren                                                                                                                                                                                                                     |
| `generatorTypeMap`                     | Liste von `muster=typ`                    | keine             | Typen für Generatoren, die der Klassenname nicht beschreibt; das Muster ist eine Mod-ID oder ein Teil eines Generator-Klassennamens. Zugeordnete Einträge werden vor den eingebauten Wörtern geprüft und korrigieren so auch einen, den die Wörter falsch lesen                                                |
| `logBlockedGenerators`                 | boolean                                   | `true`            | `true`: Protokolliert jeden Generator beim ersten Sperren mit dem Typ, den er bekommen hat. `/rdplserver generators` zeigt die laufenden Summen nach Mod und Typ. `false`: Dafür wird nichts protokolliert                                                                                                     |

`blockWorldGenerators` hindert andere Mods daran, über ihre eigenen Weltgeneratoren zu generieren – so fügen Mods das hinzu, was Forges Events nie zu sehen bekommen: Schleiminseln, Höhlenkristalle und dergleichen. `generatorWhitelist` behält die genannten Mods, `blockedGenerators` nennt einzelne, und die Pack-Generierung dieses Mods wird nie blockiert. `blockGeneratorDimensions` beschränkt es auf bestimmte Dimensionen, `blockGeneratorDimensionsAreBlacklist` dreht die Liste um.

`generatorTypes` blockiert danach, was ein Generator macht, statt danach, welchem Mod er gehört: `ores`, `structures`, `flora`, `lakes`, `terrain` oder `unknown` für die, auf die nichts gepasst hat. `generatorTypesAreBlacklist` entscheidet die Richtung: bei `true` werden die genannten Typen blockiert, bei `false` generieren nur die genannten Typen. Ein Typ blockiert unabhängig davon, was die Whitelist sagt, genau wie `oreTypes` – du kannst also jedem Mod das Erz abgewöhnen und seine Verliese und Bäume in Ruhe lassen.

Der Typ kommt aus dem Klassennamen des Generators, abgeglichen mit einer eingebauten Wortliste pro Typ. Das liest die meisten Mods richtig – `NetherOreGenerator` ist ores, `SlimeIslandGenerator` ist structures –, aber ein Generator, der nach nichts Bestimmtem benannt ist, etwa ProjectReds `SimpleGenHandler` oder Draconic Evolutions `DEWorldGenHandler`, kommt als `unknown` heraus. `generatorTypeMap` korrigiert die von Hand, ein `muster=typ` pro Zeile, wobei das Muster eine Mod-ID oder ein Teil eines Generator-Klassennamens ist:

```
mrtjpcore=ores
deworldgenhandler=structures
```

Zugeordnete Einträge werden vor den eingebauten Wörtern geprüft, sie korrigieren also auch einen Generator, den die Wörter falsch gelesen haben. Setze `logBlockedGenerators` auf `true`, und jeder Generator wird beim ersten Blockieren mit dem Typ, den er bekommen hat, ins Log geschrieben; `/rdplserver generators` zeigt die laufenden Summen nach Mod und Typ.

### Ersetzungen

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": [
      "bigreactors:oreyellorite=minecraft:stone",
      "mekanism:oreblock:0=minecraft:stone"
    ],
    "blockReplacementDimensions": [0],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": 0,
    "blockReplacementMaxHeight": 255,
    "blockReplacementKey": "cleanup_v1"
  }
}
```

| Einstellung                              | Typ                     | Standard | Was sie macht                                                                                                                                                                                                      |
| ---------------------------------------- | ----------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockReplacements`                      | Liste von `block=block` | keine    | Blöcke, die aus schon vorhandenen Chunks getauscht werden, mit optionaler Metadaten-Angabe auf beiden Seiten. Jeder Chunk wird einmal beim Laden bearbeitet und in seinen eigenen Daten markiert, also nie zweimal |
| `blockReplacementDimensions`             | Liste von int           | keine    | Die Dimensionen, für die das gilt. Leer heißt jede                                                                                                                                                                 |
| `blockReplacementDimensionsAreBlacklist` | boolean                 | `false`  | `true`: Das Ersetzen überspringt die genannten Dimensionen. `false`: Es gilt nur für sie                                                                                                                           |
| `blockReplacementMinHeight`              | int                     | `0`      | Das niedrigste y, das betrachtet wird                                                                                                                                                                              |
| `blockReplacementMaxHeight`              | int                     | `255`    | Das höchste y, das betrachtet wird                                                                                                                                                                                 |
| `blockReplacementKey`                    | Text                    | `0000`   | Ändere ihn, und jeder Chunk durchläuft das Ersetzen erneut                                                                                                                                                         |

`blockReplacements` tauscht Blöcke aus Chunks heraus, die es schon gibt, ein `block=block` pro Zeile, mit optionalen Metadaten auf beiden Seiten:

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

Jeder Chunk wird einmal bearbeitet, beim Laden von der Festplatte, und in seinen eigenen Daten markiert, damit es nie zweimal passiert. Ein Chunk, der zum ersten Mal generiert wird, wird erst beim nächsten Laden gesäubert und nicht sofort, weil Nachbar-Chunks während seiner Generierung noch in ihn hineinschreiben. Ein Chunk am Rand des erkundeten Landes wird gesäubert, aber nicht markiert, er wird also erneut gesäubert, sobald das Land um ihn herum existiert. `blockReplacementDimensions` und `blockReplacementDimensionsAreBlacklist` legen fest, wo, `blockReplacementMinHeight` und `blockReplacementMaxHeight` bestimmen das Höhenband, das betrachtet wird, und `blockReplacementKey` ist ein Text, den du änderst, damit jeder Chunk noch einmal durchläuft. Es läuft unabhängig davon, ob `retrogen` auf `true` steht, denn eine Welt, die aufgeräumt werden muss, ist meist eine, in die du keine neuen Adern legen willst. Es tauscht nur Blöcke: Etwas, das ein Mod als Struktur generiert hat, lässt sich so nicht wieder herausnehmen, weil das ersetzte Gelände nie festgehalten wurde.

### Dörfer

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageBlocks": [
      "minecraft:cobblestone=mypack:ruby_brick",
      "minecraft:cobblestone=minecraft:mossy_cobblestone,20",
      "minecraft:planks=minecraft:sandstone,100,under=minecraft:sand"
    ],
    "villagePieces": ["field1", "field2"],
    "villagePiecesAreBlacklist": true,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageLayout": "mypack:downtown",
    "villageCitySpacing": 1,
    "villagePathSupportBlock": "minecraft:cobblestone",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:stone_slab",
    "villagePathBridgeDrop": 4,
    "villagePathBridgeFrameBlock": "minecraft:log",
    "villagePathBridgeFrameTopBlock": "minecraft:planks",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=1", "minecraft:hay_block=2,2", "empty=5"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:glowstone",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stone_slab",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 25,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villageSubwayLines": 1,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "ew",
    "villageSubwayWidth": 3,
    "villageSubwayTracks": 1,
    "villageSubwayTrackGap": 2,
    "villageSubwayBlock": "minecraft:rail",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks",
    "villageSubwayTieRun": 2,
    "villageSubwayShoulderBlock": "minecraft:cobblestone",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "minecraft:golden_rail",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25,
    "villageSubwayStationLength": 12,
    "villageSubwayStationRun": 96,
    "villageSubwayStationRepeat": 12,
    "villageSubwayStationFoot": 4,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stone_slab",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5
  }
}
```

| Einstellung                 | Typ                         | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                    |
| --------------------------- | --------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageBlocks`             | Liste von `original=ersatz` | keine    | Die Blöcke, aus denen Dorfteile gebaut werden, angewandt, nachdem jeder andere Mod sein Wort hatte. Ein Paar kann eine Chance und eine Bedingung tragen und ist dann eine Regel; die Felder stehen in der Tabelle darunter                                                                                                                       |
| `villagePieces`             | Liste von Teilnamen         | keine    | Vanilla-Dorfteile, einer pro Zeile: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`. Ein Pack-Grundstück wird nach seiner eigenen Vorlage benannt, ebenso Teile, die andere Mods hinzufügen                                                                                                        |
| `villagePiecesAreBlacklist` | boolean                     | `true`   | `true`: Die genannten Teile werden blockiert. `false`: Nur diese Teile generieren, und eine Whitelist entfernt immer nur Vanillas eigene Teile                                                                                                                                                                                                   |
| `villagePlotsLeast`         | int                         | `0`      | Die wenigsten gebauten Grundstücke, mit denen sich ein Dorf zufriedengibt — Häuser, Felder und Pack-Grundstücke, nie Wege, Fackeln oder der Brunnen. Ein Dorf, das kleiner ausgelegt wird, wird ein paar Mal neu gezogen, und die größte Auslegung gewinnt. `0` behält Vanilla                                                                   |
| `villagePlotsBackRow`       | boolean                     | `true`   | `true`: sobald das Dorf gewachsen ist, setzt ein zweiter Durchgang hinter jedes Grundstück an einer Straße ein weiteres, ihm zugewandt, mit demselben Wurf und derselben Platzprüfung, damit das Innere eines Blocks zwischen zwei Straßen bebaut wird statt leer zu bleiben. `false`: das Innere eines Blocks zwischen zwei Straßen bleibt leer |
| `villagePlotsMost`          | int                         | `0`      | Die meisten, die es haben darf; beim Höchstwert hört es rundweg auf zu wachsen, keine Gebäude und keine Wege mehr. `0` behält Vanilla                                                                                                                                                                                                            |
| `villageTieStreets`         | boolean                     | `true`   | `true`: Ein Viertel, das seine Straßen nicht bis zum stehenden Dorf wachsen lassen kann, bekommt eine gerade Verbindungsstraße zur nächsten Straße, mit der es fluchtet. `false`: Ein solches Viertel wird wieder abgeräumt                                                                                                                      |
| `villageCitySpacing`        | int, 0 bis 256              | `0`      | `1` macht bei `terrainAdaptation` auf `true` jedes Viertel der Welt zu einer Stadt, die durchgehende Stadt. In 1.12.2 ändert nur `1` etwas: `0` und jede andere Zahl lassen die Dörfer nach `structureSpacing` entstehen                                                                                                                         |
| `villageBlockSizes`         | Liste von `größe=gewicht`   | keine    | Wie tief die Blöcke zwischen den parallelen Straßen einer Stadt sind, je Viertel einmal aus seiner Platzlage gewürfelt. Leer bemisst jeden Block nach dem größten Grundstück, das das Pack mitbringt                                                                                                                                             |
| `villageLayout`             | Text                        | leer     | Nennt einen [Stadtplan](07-generating-the-world.md#stadtpläne) oder eine gewichtete Liste davon, nach dem das Dorf aus einem gezeichneten Straßenplan angelegt wird, statt zu wachsen                                                                                                                                                            |

Dörfer nutzen dieselben `structure=wert`-Listen wie jede andere Struktur, unter dem Namen `villages`; `structureSpacing`, `structureMinDistanceFromSpawn`, `structureBiomes` und `structureBiomesAreBlacklist` wirken also alle auf sie. Eine `structureBiomes`-Liste, die keine Blacklist ist, fügt außerdem jedes genannte Biom hinzu, das die eigene Liste der Struktur nie enthielt – so lassen sich Dörfer ins Gebirge schicken; nenne sie dafür beim Registry-Namen, denn nur Registry-Namen können hinzufügen. Ihr Abstand hat eine Untergrenze von 9, weil Vanilla 8 davon abzieht. `villagePieces` gehört zur selben Gruppe, ein Schalter deckt also alles darüber ab, wo Dörfer hinkommen und woraus sie gebaut sind, während die Gruppe `villages` nur die Grundstücke abdeckt, die ein Pack hinzufügt.

`villageBlocks` ersetzt die Blöcke, aus denen ein Dorf gebaut wird, als `original=ersatz`-Paare: `minecraft:cobblestone=mypack:ruby_brick`. Es greift, nachdem jeder andere Mod sein Wort hatte, ein Pack setzt sich also immer durch, auch gegen Mods, die Dorfmaterialien je Biom austauschen. Beide Seiten akzeptieren einen einfachen Blocknamen oder einen Namen mit Zuständen. Wege werden getrennt über `villagePathBlock` und seine Geschwister benannt.

Ein Paar darf eine Chance und eine Bedingung hinter sich tragen, als durch Kommas getrennte Felder, und ist dann eine Regel statt eines schlichten Tauschs. `minecraft:cobblestone=minecraft:mossy_cobblestone,20` verwittert ein Fünftel des Bruchsteins, den ein Dorf verlegt; `minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` ändert den Boden nur dort, wo ein Haus auf Sand steht. Die Felder hinter dem Paar dürfen in beliebiger Reihenfolge stehen, und ein Eintrag, der ein Feld nennt, das sich nicht lesen lässt, wird ganz verworfen statt halb angewandt.

| Feld     | Wert           | Standard | Was es macht                                                   |
| -------- | -------------- | -------- | -------------------------------------------------------------- |
| Chance   | int, 1 bis 100 | `100`    | Wie oft die Regel greift, von hundert                          |
| `at=`    | Blockname      | keiner   | Nur dort, wo dieser Block bereits an der bebauten Stelle steht |
| `under=` | Blockname      | keiner   | Nur dort, wo dieser Block unmittelbar darunter liegt           |

Ein schlichtes Paar wird dort beantwortet, wo ein Teil das Spiel fragt, woraus es bauen soll, es ändert also jede Wand aus diesem Block auf einmal. Eine Regel wird dort gewogen, wo der Block tatsächlich gesetzt wird, Stelle für Stelle – erst das gibt einer Chance und einer Bedingung überhaupt Sinn –, und sie sieht den Block so, wie er gleich gesetzt wird, also nachdem ein schlichtes Paar sein Wort hatte. Auf welche Stellen eine Chance fällt, ergibt sich aus dem Weltseed und der Stelle selbst; dieselbe Welt verwittert also immer dieselben Blöcke, so oft sie auch erzeugt wird.

Wege werden nie geregelt, damit Steigungen, Brücken und Kreuzungsmuster weiterhin den Weg lesen, den sie verlegt haben. Ein Vorlagen-Grundstück setzt seine eigene `.nbt`-Datei, statt auf die Art des Spiels zu bauen; Regeln reichen also nicht in eines hinein, seine Blöcke sind die der Datei. Schlichte Paare wie Regeln wirken, ob `terrainAdaptation` auf `true` steht oder nicht.

`villagePieces` nennt Vanilla-Dorfteile: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1` und `field2`, und `villagePiecesAreBlacklist` entscheidet die Richtung – du kannst also Vanillas Weizenfelder streichen und die Häuser lassen oder nur die Teile auflisten, die du willst. Ein Pack-Grundstück wird über seine eigene Vorlage benannt: entweder mit dem vollen Namen, `mypack:big_house`, oder einfach `big_house`, oder wahlweise über den Namen des Grundstücks selbst. Ein Pack kann also zehn Grundstücke mitbringen, und eine Weltvorlage lässt eines davon weg, ohne die anderen neun anzurühren. Ebenso benannt werden Teile, die andere Mods hinzufügen, etwa die Häuser von Tektopia oder die Grundstücke von Recurrent Complex: Eine Whitelist entfernt immer nur Vanillas eigene Teile, wer also die gewünschten Vanilla-Teile auflistet, löscht damit nicht stillschweigend fremde. Um einen Mod-Teil loszuwerden, nimm eine Blacklist und nenne ihn beim Namen, etwa `tekhouse2`.

`villagePlotsLeast` und `villagePlotsMost` begrenzen, mit wie vielen Grundstücken ein Dorf gebaut wird. Gezählt werden Häuser, Felder und Pack-Grundstücke, nie Straßen, Fackeln oder der Brunnen. Ein Dorf, das unter dem Minimum bleibt, wird in größerem Zuschnitt neu angelegt, einige Versuche lang, und der größte Entwurf gewinnt, auf engem Gelände kann es also trotzdem darunter bleiben. Beim Maximum hört das Dorf ganz auf zu wachsen: keine weiteren Gebäude und keine weiteren Straßen. `0` lässt das jeweilige Ende bei Vanilla.

`villageTieStreets`, `true`, solange es nicht gesetzt ist, legt für ein Viertel, das seine Straßen nicht bis zum bestehenden Dorf wachsen lassen kann, eine Verbindungsstraße an: eine gerade Straße voller Breite von einem Straßenende des Viertels zur nächsten bestehenden Straße, mit der es in einer Linie liegt, wenn diese Linie länger ist als eine Straße breit, höchstens 112 Reihen lang, frei von jedem Teil, nicht neben einer parallelen Straße, nicht durch einen Tunnel und eben genug zum Gehen. Ohne sie wird so ein Viertel wieder abgetragen, was eine Stadt auf zerklüftetem Boden auf ihren Platz und vier Straßen beschränkt; mit ihr schließt das Viertel an und wächst weiter. Eine Stadt auf flachem Boden braucht sie selten, und sie ist standardmäßig `true`, damit ein Pack, das eine große Stadt verlangt, auch eine bekommt; setze sie auf `false`, um eine Stadt auf zerklüftetem Boden klein zu halten.

`villageBlockSizes` legt fest, wie tief die Blöcke zwischen den parallelen Straßen einer Stadt sind, als gewichtete `größe=gewicht`-Einträge: `32=3` und `64=1` legen drei von vier Vierteln mit 32 tiefen Blöcken an und den Rest mit 64. Jedes Viertel würfelt seine Größe einmal aus der Lage seines Platzes, dieselbe Welt bekommt also immer dieselbe Mischung. Seine Straßen zweigen entlang ihrer Länge alle zwei Blöcke plus eine Straßenbreite Seitenstraßen ab, ein 16er Viertel ist also ein feines Raster und ein 64er ein grobes, und zwei parallele Straßen halten so viele Blöcke plus die des Nachbarviertels zueinander Abstand, ein 32er Viertel neben einem 64er lässt also 96 dazwischen. An den Straßen eines Viertels werden nur Grundstücke gebaut, die in die Tiefe passen, und unter denen, die passen, ist die Chance eines Grundstücks sein Gewicht mal seine Breite, tiefe Blöcke bevorzugen also die Gebäude, die sie ausfüllen, und ein 64 breites Grundstück steht nie an einem 32 tiefen Block. Straßenlänge und Platzabstand richten sich weiterhin nach dem größten Grundstück des Packs, denn das lässt jedes Viertel die Stadt erreichen. Leer bemisst jeden Block nach diesem größten Grundstück und zweigt Straßen wie bisher nur an ihren Enden ab.

`villageLayout` nennt einen [Stadtplan](07-generating-the-world.md#stadtpläne), nach dem das Dorf aus einem gezeichneten Straßenplan angelegt wird, statt zu wachsen; leer wächst es wie gewohnt. Eine gewichtete Liste wie `mypack:downtown=3,mypack:harbor` wählt pro Dorf einen Plan, ein Eintrag ohne Gewicht zählt 1. Gewürfelt wird aus der Position des Dorfes und dem Weltseed, sodass dieselbe Welt am selben Ort immer denselben Plan bekommt.

#### Dorfwege

*dörfer*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stonebrick",
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:planks",
    "villagePathBridgeDrop": 3,
    "villagePathBridgeFrameBlock": "minecraft:stonebrick",
    "villagePathBridgeFrameTopBlock": "minecraft:stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:planks",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stonebrick:3",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:stone_slab",
    "villagePathSidewalkBlock": "minecraft:stonebrick",
    "villagePathSidewalkWidth": 2,
    "villagePathExtraWidth": 1,
    "villagePathMinimumWidth": 0,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathFlatRun": 6,
    "villagePathIntersects": ["mypack:crosswalk"],
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:skull:1{SkullType:3}",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

Alles Folgende greift nur, solange `terrainAdaptation` auf `true` steht. Jeder dieser Schlüssel ist standardmäßig leer oder null, was Vanillas Wege genau so lässt, wie sie waren.

**Blöcke mischen.** Einige Block-Einstellungen nehmen statt eines Blocks eine Mischung: Blöcke durch Kommas getrennt, jeder mit einem Leerzeichen und einem Gewicht dahinter, etwa `"minecraft:stonebrick 3, minecraft:cobblestone 1"`. Ein Block ohne Gewicht zählt einfach. Jeder gesetzte Block würfelt die Mischung aus dem Welt-Seed und seiner Position aus, dieselbe Welt baut also immer dasselbe Muster. Eine Mischung nehmen `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` und `villageSewerMossBlock`. Alle anderen Block-Einstellungen nehmen durchgehend den ersten Block einer Mischung.

| Einstellung                  | Typ                        | Standard            | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------------------- | -------------------------- | ------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`           | Block                      | leer                | Die Wegoberfläche. Leer behält den Block, den das Biom nehmen würde: Sandstein über Sand, gebrannter Ton in der Mesa, Trampelpfad über Erde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathVergeBlock`      | Block                      | leer                | Der Block, mit dem der Boden neben einer Straße und unter einem Grundstück aufgefüllt wird, wo das Dorf Land schaffen muss. Leer folgt dem Gelände und legt den Füllblock des Bioms mit Gras obenauf, wo es Erde wäre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathVergeWaterBlock` | Block                      | `minecraft:planks`  | Was aus dieser Füllung wird, wo sie über Wasser steht, damit ein auf einen See hinausgeführter Randstreifen keine Erdsäule ist. Er kleidet auch eine über Wasser stehengebliebene Steinstufe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathCenterBlock`     | Block                      | leer                | Eine Mittellinie den Weg entlang. Leer zeichnet keine                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathCenterDash`      | int                        | `0`                 | Strichelt diese Linie: N Blöcke Linie, dann ein Wegblock. An Weltkoordinaten verankert, sodass die Striche eines Wegstücks im nächsten weiterlaufen. `0` lässt sie durchgezogen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLineBlock`       | Block                      | leer                | Randlinien zwischen Weg und Gehweg. Leer zeichnet keine                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathSidewalkBlock`   | Block                      | leer                | Gehwege, auf Weghöhe außerhalb der Randlinien gelegt. Leer legt keine                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathSidewalkWidth`   | int                        | `2`                 | Wie breit jeder Gehweg ist, sobald `villagePathSidewalkBlock` gesetzt ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathExtraWidth`      | int                        | `0`                 | Zusätzliche Wegblöcke je Seite über Vanillas 3 hinaus. Verbreitert die Wegteile selbst, sodass Häuser von einer breiten Straße zurücktreten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathMinimumWidth`    | int                        | `0`                 | Der schmalste Weg, der sich noch lohnt. Ein Stück, das seinen vollen Ausbau nicht unterbringt, fällt auf eine schlichte 3 breite Gasse zurück; unterhalb dieser Breite wird es gar nicht gelegt und das Dorf ordnet sich darum an. `0` lehnt nie ab                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathAlleyBlock`      | Block                      | leer                | Der Belag einer Gasse, eines Weges, der für Linien und Gehwege zu schmal ist. Eine Gasse läuft zwischen den Gehwegen der Straßen, auf die sie trifft, und hat selbst keine; wo sie auf eine Straße trifft, wird kein Übergang gemalt. Leer legt Gassen mit dem Wegblock                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathAlleyChance`     | int                        | `0`                 | Die Wahrscheinlichkeit in Prozent, dass ein Weg als Gasse gelegt wird, statt sich zur vollen Straße zu verbreitern. `0` legt eine Gasse nur dort, wo eine volle Straße nicht passt, in der Praxis also nur im gedrängten ersten Bezirk. Ein höherer Wert ändert, welche Wege gelegt werden, und formt damit das ganze Straßennetz um; bei 50 gemessen kostete er sieben weitere geteilte Kreuzungen, also erhöhe ihn und prüfe das Ergebnis                                                                                                                                                                                                                                                                                      |
| `villagePathFlatRun`         | int                        | `6`                 | Wie viele Blöcke ein Weg eine Höhe hält, bevor er stuft. An Weltkoordinaten verankert, damit benachbarte Stücke übereinstimmen. `0` stuft jeden Block, wie Vanillas Hänge es tun                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathIntersects`      | Liste                      | keine               | Muster, die an Kreuzungen gemalt werden, benannt nach Registrierungsschlüssel aus `<namespace>/pathintersects/` eines Packs. Ein Eintrag malt jede Kreuzung gleich; mehrere werden je Kreuzung nach Gewicht gewählt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathDeadEnds`        | Liste                      | keine               | Wie eine Straße abgeschlossen wird, die tot endet und keine Wendeschleife bekommen hat, unten aufgeführt. Ein Eintrag schließt jedes tote Ende gleich, mehrere losen je Ende eines aus dem Weltseed. Leer lässt tote Enden offen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathLampBlock`       | Block oder Block mit Daten | `minecraft:fence`   | Der Block, aus dem eine Laterne an der Straße gebaut wird, am Bordstein gestapelt. Leer stellt keine Laternen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathLampHeight`      | int                        | `3`                 | Wie viele Blöcke hoch der Mast bis zu seinem Kopf steht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLampTopBlock`    | Block oder Block mit Daten | `minecraft:wool:15` | Der Kopf oben auf dem Mast. Leer lässt ihn kahl                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampSideBlock`   | Block oder Block mit Daten | `minecraft:torch`   | Das Licht, das an jeder Seite des Kopfes nach außen hängt. Leer hängt keines                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampStructure`   | Text                       | leer                | Eine Strukturdatei, die als ganze Laterne gesetzt wird, statt die drei Laternenblöcke zu stapeln, benannt `mypack:street_lamp` und aus dem `structures`-Ordner dieses Packs gelesen. Sie wird auf den Laternenplatz zentriert, ihre unterste Lage auf dem Bordstein, und die gesetzten Blöcke werden gehalten, damit nichts sie überschreibt. Leer stapelt die Blöcke                                                                                                                                                                                                                                                                                                                                                            |
| `villageWellStructure`       | Liste                      | keine               | Strukturdateien, die als Mittelpunkt des Platzes statt des Brunnens gesetzt werden, als gewichtete `name=weight`-Einträge wie `mypack:plaza_spire=3`, aus dem `structures`-Ordner dieses Packs gelesen und einmal je Brunnen aus seiner Position ausgelost, derselbe Brunnen bekommt also immer dieselbe. Ein Eintrag `empty=weight` behält für diesen Anteil den Brunnen. Die gewählte wird auf die sechs mal sechs Grundfläche des Brunnens zentriert, ihre unterste Lage auf dem Platzboden, der Boden darunter wird gepflastert, und die gesetzten Blöcke werden festgehalten, damit die Platzgestaltung sie in Ruhe lässt. Eine breitere Struktur greift über den Ring des Platzes hinaus. Keine Einträge bauen den Brunnen |

Ein Weg wird von der Mitte nach außen ausgebaut: Mittellinie, dann Weg, dann Randlinien, dann Gehwege. Breiten, die nicht passen, fallen zurück statt überzulaufen, ein schmales Stück verliert also still seinen Gehweg, bevor es seinen Weg verliert.

`villagePathBlock` und seine Geschwister gewinnen über `villageBlocks`. Ein benannter Wegblock wird genommen, wie er ist, während die Zuordnung nur das anfasst, was der Weg sonst selbst gewählt hätte. Lässt man sie leer, entscheidet die Zuordnung, und genau so behält ein Pack die biomgerechte Oberfläche und färbt sie trotzdem um.

**Laternenblöcke tragen Daten.** Die drei Laternenblöcke nehmen einen einfachen Namen, einen Namen mit Metadaten oder einen Namen mit Blockobjektdaten in geschweiften Klammern, `minecraft:skull:1{SkullType:3}`. Die Klammern werden als NBT gelesen und nach dem Setzen auf das Blockobjekt angewandt, womit eine Laterne aus einem anderen Mod die Einstellungen behält, die sie braucht. Fehlerhaftes NBT wird gemeldet und übergangen, statt den Bau der Laterne zu verhindern.

**Tote Enden.** Eine Straße, die tot endet und keine Wendeschleife bekommen hat, wird durch `villagePathDeadEnds` abgeschlossen, je Ende wird eine Art aus dem Weltseed ausgelost. Eine Art, deren Block nicht gesetzt ist, fällt aus der Auslosung, `barrier` schließt also nichts, solange `villagePathBridgeBarrierBlock` keinen Block nennt, und das Ende einer Gasse nimmt nie `sidewalk`.

| Wert       | Was er macht                                                                             |
| ---------- | ---------------------------------------------------------------------------------------- |
| `sidewalk` | Pflastert die Endreihe mit dem Gehwegblock                                               |
| `barrier`  | Stellt den Geländerblock entlang der Endreihe auf, `villagePathBridgeBarrierHeight` hoch |

**Kreuzungsmuster.** `villagePathIntersects` nennt Dateien, die ein Pack mitbringt, jede davon ein kleines Bild davon, was dort gemalt wird, wo zwei Straßen sich treffen, gezeichnet als Zeilen aus einzelnen Zeichen, ein Zeichen je Block.

`<namespace>/pathintersects/*.json`

Der Pfad der Datei ist der Registrierungsschlüssel des Musters, den `villagePathIntersects` dann nennt.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Schlüssel | Wert                                    | Standard      | Was er macht                                                                                                                                                                                                                                                                          |
| --------- | --------------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`    | Text                                    | der Dateiname | Der Name, der im Log steht                                                                                                                                                                                                                                                            |
| `weight`  | int, ab 1                               | `1`           | Anteil der Kreuzungen, die dieses Muster gewinnt, wenn mehrere genannt sind                                                                                                                                                                                                           |
| `legend`  | Objekt aus einem Zeichen zu einem Block | keines        | Die Zeichen, die die Zeilen über die Rollen unten hinaus nutzen dürfen. Ein Zeichen, das bereits eine Rolle ist, wird mit einer Logzeile abgelehnt                                                                                                                                    |
| `mouth`   | Liste von Texten                        | keine         | Zeilen, die auf jeder Zufahrt außerhalb der kreuzenden Straße gemalt werden. Die erste Zeile liegt der Kreuzung am nächsten, die übrigen gehen nach außen. Die Zeichen laufen quer über die Straße und wiederholen sich, wo eine Zeile kürzer ist als die Straße breit                |
| `corner`  | Liste von Texten                        | keine         | Zeilen, die in der Kreuzung selbst gemalt werden. Die erste Zeile liegt der Kante der kreuzenden Straße am nächsten, und in einer Zeile liegt das erste Zeichen der eigenen Straßenkante am nächsten, weiter nach innen. Eine Zelle, die das Bild nicht erreicht, bleibt unangetastet |

Fünf Zeichen sind Rollen statt Blöcke und folgen damit dem, womit die Straße ohnehin schon gedeckt ist: `r` ist die Straßenoberfläche, `l` die Randlinie, `s` der Gehweg, `.` lässt den Block genau so, wie er war, und `c` ist reserviert und malt die Straßenoberfläche. Eine Rolle, deren Block das Pack nie gesetzt hat, fällt auf die Straßenoberfläche zurück, und jedes andere Zeichen wird in der `legend` nachgeschlagen und fällt ebenfalls auf die Straßenoberfläche zurück.

Welches Muster eine Kreuzung bekommt, wird aus dem Weltseed und der Lage der Kreuzung berechnet, dieselbe Welt malt ihre Kreuzungen also immer gleich. Gemalt wird ein Muster nur dort, wo drei oder mehr Straßen zusammentreffen, an einer Kreuzung wie am Platz eines Brunnens; wo sich nur zwei Straßen treffen, entsteht eine schlichte Ecke.

#### Dorfbrücken und Stege

*dörfer*

| Einstellung                      | Typ   | Standard                                   | Was sie macht                                                                                                                                                                                                                                                                           |
| -------------------------------- | ----- | ------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | Block | leer                                       | Die Oberfläche selbst dort, wo der Boden blanker Fels ist, und die Pfeiler und Beine unter einem Weg über Wasser. Leer behält Vanilla-Kies, in Wüstendörfern Sandstein                                                                                                                  |
| `villagePathBridgeBlock`         | Block | leer                                       | Womit ein Weg Wasser überquert. Leer behält Vanilla-Bretter                                                                                                                                                                                                                             |
| `villagePathBridgeBarrierBlock`  | Block | leer                                       | Geländer, an beiden Kanten eines Brückendecks aufgestapelt. Leer baut keine                                                                                                                                                                                                             |
| `villagePathBridgeBarrierHeight` | int   | `1`                                        | Wie viele Blöcke hoch diese Geländer stehen                                                                                                                                                                                                                                             |
| `villagePathBridgeSidewalkBlock` | Block | leer                                       | Deckt den Gehweg dort, wo ein Weg Wasser überquert. Leer führt den normalen Gehwegblock hinüber                                                                                                                                                                                         |
| `villagePathBridgeDrop`          | int   | `0`                                        | Wie weit die Trasse einer Straße frei über dem Boden stehen muss, ehe der Abgrund darunter überbrückt statt aufgefüllt wird. `0` hält Straßen am Boden: sie überbrücken nur Wasser. `3` ist die Regel, der ein Eisenbahnviadukt folgt. Das ändert die Trasse, nicht nur die Ausstattung |
| `villagePathBridgeFrameBlock`    | Block | leer                                       | Ein Überkopfrahmen über einer langen Brücke: je ein Pfosten neben dem Deck und ein Querbalken darüber. Jeder Rahmen trägt unter dem Deck einen Pfeiler bis zum Grund, und in seiner Reihe wird keine Laterne aufgestellt. Leer baut keinen                                              |
| `villagePathBridgeFrameTopBlock` | Block | leer                                       | Der Querbalken oben auf diesem Rahmen. Leer nimmt `villagePathBridgeFrameBlock`                                                                                                                                                                                                         |
| `villagePathBridgeFrameHeight`   | int   | `4`                                        | Wie viele Blöcke lichte Höhe der Rahmen über dem Deck lässt; der Balken liegt einen Block darüber                                                                                                                                                                                       |
| `villagePathBridgeFrameRun`      | int   | `24`                                       | Wie viele Reihen die Rahmen auseinanderstehen, wenn eine Brücke für mehrere lang genug ist                                                                                                                                                                                              |
| `villagePathBridgeFrameLeast`    | int   | `24`                                       | Der kürzeste überbrückte Lauf, der überhaupt einen Rahmen bekommt. Eine kürzere Brücke bleibt schlicht                                                                                                                                                                                  |
| `villagePathPiers`               | Liste | keine                                      | Stegformen für eine Straße, die über dem Wasser ins Leere endet, unten aufgeführt. Der überbrückte Auslauf wird zum Steg; mehrere Einträge losen je Steg eine Form aus. Leer bleibt eine solche Brücke eine schlichte Brücke                                                            |
| `villagePathPierCargo`           | Liste | keine                                      | Fracht, die innen an den Geländern eines Stegs steht, als gewichtete Einträge, unten aufgeführt. Jede zweite Reihe jedes Stegs lost die Liste auf beiden Seiten aus, die Gewichte entscheiden also, wie voll ein Steg wirkt. Leer bleibt ein Steg leer                                  |
| `villagePathPierLoot`            | Text  | `resourcedatapackloader:chests/pier_cargo` | Die Beutetabelle, aus der Fracht mit Inventar gefüllt wird, ausgelost beim ersten Öffnen. Leer bleibt solche Fracht leer                                                                                                                                                                |

**Ein ebenes Deck.** Jede Brücke liegt von Anfang bis Ende auf einer Höhe, wie auch immer ihre beiden Ufer stehen; die Straße zu beiden Seiten steigt darauf zu.

**Ein trockener Abgrund.** Eine Straße füllt eine Senke auf und überbrückt nur Wasser, solange `villagePathBridgeDrop` keine Höhe nennt: eine Reihe, deren Trasse dann mehr als so viele Blöcke frei über dem Boden steht, bekommt stattdessen ein Deck auf Pfosten, so wie ein Eisenbahnviadukt eine Schlucht quert. Das ändert die Trasse und nicht nur die Ausstattung, ein damit angelegtes Dorf gleicht also keinem ohne.

**Überkopfrahmen.** Ein überbrückter Lauf von `villagePathBridgeFrameLeast` Reihen oder mehr trägt Rahmen über dem Deck, sobald `villagePathBridgeFrameBlock` einen Block nennt: je einen Pfosten an den Seiten und einen Balken darüber, mit `villagePathBridgeFrameHeight` Blöcken lichter Höhe darunter. Auf einer langen Brücke stehen mehrere, `villagePathBridgeFrameRun` Reihen auseinander und symmetrisch um die Mitte des Laufs verteilt, sodass dieselbe Brücke immer dieselben Rahmen trägt. Eine Reihe, in der eine andere Straße die Brücke kreuzt, bleibt frei, und ein Steg trägt überhaupt keinen Rahmen — ein Steg ist keine Brücke.

**Stege.** Eine Straße, die aufs Wasser hinausläuft und auf nichts endet, wird zum Steg statt zur Brücke ins Nirgendwo, sobald `villagePathPiers` mindestens eine Form nennt. Mehrere Einträge losen je Steg eine Form aus, aus dem Weltseed und dem Stegende, dieselbe Welt baut also immer denselben Steg. Jeder Steg steht auf Pfählen aus dem Unterbaublock, an beiden Deckkanten in jeder vierten Reihe bis hinab zum Grund gerammt, ganz gleich welcher Form. Das Deck ist der Brückenblock, Geländer und Pfosten der Geländerblock, die Pfähle der Unterbaublock.

| Wert        | Was er macht                                                                                                  |
| ----------- | ------------------------------------------------------------------------------------------------------------- |
| `railed`    | Behält das volle Deck, schlicht ohne Linien und Gehwegband, und schließt das ferne Ende mit dem Geländerblock |
| `pilings`   | Löst die seitlichen Geländer in Pfosten in jeder vierten Reihe auf, die genau über diesen Pfählen stehen      |
| `boardwalk` | Verschmälert das Deck auf die Kernbreite der Straße                                                           |

**Stegfracht.** `villagePathPierCargo` stellt Fracht auf einen Steg. Jede zweite Reihe lost die Liste einmal je Seite aus, eine Spalte innerhalb der Geländer, damit die Mitte des Decks begehbar bleibt, die abgeschlossene Endreihe frei und nie zwei Frachtstücke nebeneinander stehen, denn zwei Truhen Seite an Seite würden zu einer Doppeltruhe zusammenfallen. Ein Stapel wird nur gesetzt, wo jeder seiner Blöcke Platz hat, und denselben Block zweimal mit verschiedenen Höhen zu nennen ist der Weg zu Stapeln unterschiedlicher Größe.

| Wert                       | Was er macht                                                        |
| -------------------------- | ------------------------------------------------------------------- |
| `<block>=<gewicht>`        | Ein Block und sein Anteil an den Plätzen, einen Block hoch gestellt |
| `<block>=<gewicht>,<höhe>` | Derselbe, so viele Blöcke hoch gestapelt, von 1 bis 8               |
| `empty=<gewicht>`          | Der Anteil des Decks, der frei bleibt                               |

Ein Block mit Beuteinventar, z. B. eine Truhe, wird aus `villagePathPierLoot` gefüllt, ausgelost beim ersten Öffnen, wie es eine Vanilla-Truhe tut. Die eingebaute Tabelle ist leicht zu findendes Strandgut. Ein Pack ersetzt sie, indem es eine eigene `loot_tables/chests/pier_cargo.json` im Namespace `resourcedatapackloader` mitliefert oder eine eigene Tabelle benennt.

#### Dorftunnel

*dörfer*

| Einstellung                   | Typ   | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------------- | ----- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathTunnelBlock`      | Block | leer     | Kleidet eine Straße dort aus, wo sie einen Hügel durchbohrt, statt ihn aufzuschneiden: die Wände zu beiden Seiten der Röhre und die Decke darüber. Leer bohrt keine Tunnel, und eine Straße schneidet wie bisher durch den Hügel                                                                                                                                                     |
| `villagePathTunnelDepth`      | int   | `10`     | Wie viel Boden über der Fahrbahn stehen muss, bevor ein Abschnitt gebohrt statt aufgeschnitten wird. Eine Erhebung, die über zwölf Reihen oder mehr so tief über der Straße liegt, wird eben gehalten und durchbohrt, ihre flacheren Zufahrten werden aufgeschnitten; eine kürzere Kuppe wird wie bisher aufgeschnitten. Zählt erst, wenn `villagePathTunnelBlock` einen Block nennt |
| `villagePathTunnelLightBlock` | Block | leer     | Ein Licht, das entlang der Mittellinie in die Tunneldecke gesetzt wird. Leer setzt keins                                                                                                                                                                                                                                                                                             |
| `villagePathTunnelLightRun`   | int   | `8`      | Wie viele Blöcke diese Lichter auseinander sitzen. An Weltkoordinaten verankert, damit die Lichter eines Straßenstücks im nächsten weiterlaufen; ein Tunnel, der zu kurz ist, um eine dieser Stellen zu erreichen, wird einmal beleuchtet, in seiner Mitte                                                                                                                           |

**Tunnel.** Ohne Tunnelblock steigt eine Straße, die auf einen Hügel trifft, höchstens einen Block je Reihe hinauf und schneidet höchstens zwei Blöcke tief in eine kurze Erhebung. Nennt `villagePathTunnelBlock` einen Block, wird eine Erhebung, die über mindestens zwölf Reihen `villagePathTunnelDepth` oder mehr über der Straße steht, stattdessen durchbohrt: Die Straße hält durch die ganze Erhebung die Höhe der höheren Seite, jede Reihe mit so viel Boden darüber bekommt eine vier Blöcke hohe Röhre mit dem Auskleidungsblock als Wände und Decke, und die flacheren Reihen vor den Portalen werden als Zufahrt aufgeschnitten. Eine Straße, die statt auf einen überschaubaren Hügel auf eine Bergflanke trifft, steigt ebenfalls nicht hinauf: Sie hält die Höhe, mit der sie ankommt, und sucht die andere Seite, bis zu 98 Reihen über das Ende hinaus, das das Straßenstück sonst gehabt hätte. Wird sie in dieser Reichweite gefunden und ist der Boden dazwischen frei von anderen Teilen, wird das Straßenstück bis zum Portal auf der anderen Seite verlängert, ein Tunnel führt also immer hindurch. Wird sie nicht gefunden, endet die Straße am Fuß des Berges und dringt nie in ihn ein. Die ganze Straße läuft hindurch, Fahrbahn, Linien und Gehwege gleichermaßen, aus der Decke beleuchtet von `villagePathTunnelLightBlock` alle `villagePathTunnelLightRun` Blöcke, während Laternen und Randbewuchs an den Portalen enden. Eine Kreuzung wird nie gebohrt, eine querende Straße trifft die Straße also immer im Freien. Entlang eines Abschnitts, den die Straße durchbohren wird, wird kein Grundstück gesetzt und keine Straße zweigt dort ab, kein Haus steht also vor einem Tunnel und keine Kreuzung wird in einen geschnitten; ein Viertel, das anderswo keinen Platz für seine Grundstücke findet, legt dort weniger Straßen an.

#### Dorfkanalisation

*dörfer*

| Einstellung                | Typ       | Standard          | Was sie macht                                                                                                                                                                                                                                                                                                                                                                |
| -------------------------- | --------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | Blockname | keiner            | Der Block, mit dem ein Kanal unter den Straßen und Gassen eines Dorfes ausgekleidet wird: Boden, beide Wände und Decke. Leer gräbt keine Kanäle                                                                                                                                                                                                                              |
| `villageSewerDepth`        | int       | `8`               | Wie weit unter der Straßenoberfläche der Kanalboden liegt. Der Kanal folgt seiner Straße, eine steigende Straße trägt also einen steigenden Kanal                                                                                                                                                                                                                            |
| `villageSewerHeight`       | int       | `3`               | Wie viele Blöcke Kopfhöhe über dem Gehweg stehen                                                                                                                                                                                                                                                                                                                             |
| `villageSewerWidth`        | int       | `5`               | Wie breit der Kanal läuft, quer gezählt einschließlich seiner beiden Wände. Eine gerade Zahl wird aufgerundet, damit die Rinne die Mitte behält                                                                                                                                                                                                                              |
| `villageSewerWaterBlock`   | Blockname | `minecraft:water` | Was die Rinne in der Mitte füllt. Leer lässt sie trocken                                                                                                                                                                                                                                                                                                                     |
| `villageSewerWalkBlock`    | Blockname | keiner            | Womit die Gehwege beiderseits der Rinne belegt sind. Leer läuft man auf dem Auskleidungsblock                                                                                                                                                                                                                                                                                |
| `villageSewerLightBlock`   | Blockname | keiner            | Der Block, der über der Rinne als Licht in die Decke gesetzt wird. Leer beleuchtet nichts                                                                                                                                                                                                                                                                                    |
| `villageSewerLightRun`     | int       | `8`               | Wie viele Blöcke diese Lichter auseinander sitzen. An Weltkoordinaten verankert, damit die Lichter eines Straßenstücks im nächsten weiterlaufen                                                                                                                                                                                                                              |
| `villageSewerLadderBlock`  | Blockname | keiner            | Der Block, an dem ein Einstiegsschacht erklommen wird, von der Straße bis zum Gehweg im Kanal gesetzt. Leer lässt den Schacht offen                                                                                                                                                                                                                                          |
| `villageSewerCoverBlock`   | Blockname | keiner            | Der Block, der einen Einstieg abdeckt, bündig in eine Ost-West-Straße gesetzt, wo eine Straße oder Gasse auf sie trifft, und auf dem Platz, wo diese Straße den Kanalring kreuzt. Eine hölzerne Falltür ist die übliche Wahl: eine eiserne braucht ein Redstone-Signal und lässt sich von Hand nicht öffnen, was den Kanal verschließt. Leer lässt die Schachtmündung offen  |
| `villageSewerMossBlock`    | Blockname | keiner            | Ein zweiter Block, der hier und da in die Auskleidung gemischt wird, bemooster Stein unter glattem etwa. Leer kleidet den Kanal durchgehend mit einem Block aus                                                                                                                                                                                                              |
| `villageSewerMossChance`   | 0 bis 100 | `25`              | Wie viel Prozent der Auskleidungsblöcke als dieser zweite Block herauskommen. Pro Blockposition aus dem Weltseed gewürfelt, derselbe Kanal sieht also immer gleich aus                                                                                                                                                                                                       |
| `villageSewerVineBlock`    | Blockname | keiner            | Ein Block, der hier und da innen an den Kanalwänden hängt, Ranken etwa. Er hängt sich an die Wand, an der er steht. Leer hängt nichts                                                                                                                                                                                                                                        |
| `villageSewerVineChance`   | 0 bis 100 | `20`              | Wie viel Prozent der Zellen neben einer Wand ihn tragen. Pro Blockposition aus dem Weltseed gewürfelt, derselbe Kanal hängt also immer gleich                                                                                                                                                                                                                                |
| `villageSewerWellEntrance` | boolean   | `true`            | `true`: Ein Kanalring unter dem Platzring um den Brunnen, durch den der Kanal jeder Straße läuft, und je ein Gullydeckel auf dem Platz hinab auf den Ring, wo eine Ost-West-Straße ihn kreuzt, sodass die Kanalisation ein zusammenhängendes System mit Einstieg in der Stadtmitte ist. `false`: Der Kanal jeder Straße endet am Brunnen, und der Platz hat keinen Weg hinab |

**Kanäle.** Wird `villageSewerBlock` genannt, entsteht unter jeder Straße und Gasse ein Kanal, `villageSewerDepth` Blöcke unter deren eigener Oberfläche. Er ist kein eigenes Netz: er folgt den Straßen, geht also überall dorthin, wohin sie gehen, biegt ab, wo sie abbiegen, steigt, wo sie steigen, und zwei Kanäle treffen sich unter einer Kreuzung, weil sich die Straßen darüber treffen; endet eine Straße oder Gasse an einem anderen Weg, läuft ihr Kanal unter diesem weiter, bis er in dessen Kanal mündet. Ein Wendehammer und eine auf einer Brücke getragene Reihe tragen keinen. Der Querschnitt ist ein ausgekleideter Boden, eine Rinne in der Mitte, gefüllt mit `villageSewerWaterBlock`, beiderseits ein Gehweg aus `villageSewerWalkBlock`, `villageSewerHeight` Blöcke Kopfhöhe und eine ausgekleidete Decke, quer `villageSewerWidth` breit einschließlich der beiden Wände. `villageSewerLightBlock` setzt alle `villageSewerLightRun` Blöcke ein Licht über der Rinne in die Decke. Ein Kanal steigt nie so weit, dass er die Straße darüber stört, und ein Abschnitt ohne Platz zwischen Straße und Weltboden wird ausgelassen statt gequetscht.

#### Dorfeisenbahnen

*dörfer*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:planks:1",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:golden_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8,
    "villageRailPowerRun": 16,
    "villageRailSupportBlock": "minecraft:log",
    "villageRailDeckBlock": "minecraft:planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stonebrick",
    "villageRailBridgeFrameTopBlock": "minecraft:stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stonebrick",
    "villageRailTunnelDepth": 6,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks:1",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stonebrick:1",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12,
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5,
    "villageSubwaySurfaces": 25
  }
}
```

Eine Eisenbahnlinie ist ein gerader Gleisstrang, der das ganze Dorf auf einer Achse durchquert und an beiden Enden über das letzte Teil hinausläuft. Sie wird vor der ersten Straße gelegt, sodass der Ort um sie herum wächst: Kein Haus steht auf der Linie, eine Straße darf sie nur gerade durchqueren, und nichts zweigt von ihr ab. Wie die Straßen braucht sie `terrainAdaptation`. `villageRailLines` ist standardmäßig `0`, legt also keine und lässt ein Dorf genau, wie es war.

| Einstellung                      | Typ                    | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                         |
| -------------------------------- | ---------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | int                    | `0`      | Wie viele Linien durch jedes Dorf laufen. `0` legt keine                                                                                                                                                                                                                                                                                                                              |
| `villageRailSpacing`             | int                    | `48`     | Wie viele Blöcke freier Boden zwischen dem Bett einer Linie und dem der nächsten desselben Dorfes mindestens liegen. `1` legt sie einen Block auseinander, so baut ein Pack ein Gleisfeld aus parallelen Linien                                                                                                                                                                       |
| `villageRailDirection`           | Text                   | `any`    | In welche Richtung die Linien laufen: `ew` von Ost nach West, `ns` von Nord nach Süd, `any` würfelt es je Dorf. `e`, `w`, `n` und `s` werden genauso gelesen                                                                                                                                                                                                                          |
| `villageRailWidth`               | int                    | `3`      | Wie breit das Gleisbett mindestens ist. `3` trägt ein Gleis in der Mitte und `5` zwei; ein Bett, dem mehr Gleise abverlangt werden, als daraufpassen, wird breiter, um sie zu tragen                                                                                                                                                                                                  |
| `villageRailTracks`              | int                    | `0`      | Wie viele Gleise das eine Bett trägt, nebeneinander und `villageRailTrackGap` auseinander. **Das Bett wird breiter, um sie alle zu tragen**, drei Gleise teilen sich also ein Gleisbett, statt zu drei Linien zu werden. `0` legt ein Gleis auf ein Bett unter fünf Blöcken Breite und zwei auf ein breiteres                                                                         |
| `villageRailTrackGap`            | int                    | `2`      | Wie viele Blöcke die Gleise auf einem Bett auseinanderliegen, Mitte zu Mitte. `2`, das Mindeste, lässt einen Block Bett zwischen ihnen, und genau das hält sie davon ab, ineinander zu biegen, wie berührende Schienen es tun                                                                                                                                                         |
| `villageRailBlock`               | Block                  | leer     | Das Gleis. Leer legt Vanilla-Schienen, auf denen Loren fahren; jeder andere Block wird gelegt, wie er ist                                                                                                                                                                                                                                                                             |
| `villageRailTrackSeat`           | `auto`, `on` oder `in` | `auto`   | Wo das Gleis sitzt. `auto` setzt ein Schienenblock auf das Bett und jeden anderen Block bündig in die Bettoberfläche; `on` legt es immer auf das Bett; `in` setzt es immer hinein. Ein ins Bett gesetztes Gleis ist der Weg, mit dem ein Pack eine Schienenoptik aus Eisenblöcken oder Stufen statt aus Lorenschienen legt, und ein Bahnübergang läuft dann bündig durch das Pflaster |
| `villageRailBedBlock`            | Block                  | leer     | Das Bett unter dem Gleis. Leer legt Kies                                                                                                                                                                                                                                                                                                                                              |
| `villageRailTieBlock`            | Block                  | leer     | Die Schwelle, die alle `villageRailTieRun` Reihen quer über das Bett gelegt wird. Leer legt Bretter                                                                                                                                                                                                                                                                                   |
| `villageRailTieRun`              | int                    | `2`      | Wie viele Reihen die Schwellen auseinanderliegen                                                                                                                                                                                                                                                                                                                                      |
| `villageRailShoulderBlock`       | Block                  | leer     | Kleidet die äußersten Spalten des Bettes, einen Wartungspfad neben dem Gleis, die Antwort der Eisenbahn auf einen Gehweg. Leer legt keinen                                                                                                                                                                                                                                            |
| `villageRailShoulderWidth`       | int                    | `1`      | Wie viele Spalten breit diese Schulter je Seite ist, außerhalb von `villageRailWidth` hinzugefügt                                                                                                                                                                                                                                                                                     |
| `villageRailPowerBlock`          | Block                  | leer     | Das Antriebsgleis, das alle `villageRailPowerRun` Reihen in die Linie gesetzt wird. Leer nimmt eine Vanilla-Antriebsschiene; ein Block, der kein Gleis ist, wird einfach dorthin gelegt                                                                                                                                                                                               |
| `villageRailPowerBase`           | Block                  | leer     | Was unter einem Antriebsgleis liegt, um es zu speisen. Leer nimmt einen Redstone-Block                                                                                                                                                                                                                                                                                                |
| `villageRailPowerRun`            | int                    | `0`      | Alle so viele Reihen wird eine Antriebsschiene über einem Redstone-Block in ein Vanilla-Gleis gesetzt, damit eine Lore weiterrollt. `0` setzt keine, und jedes andere Gleis als Vanilla-Schienen übergeht es                                                                                                                                                                          |
| `villageRailSupportBlock`        | Block                  | leer     | Die Pfosten unter einem Viadukt. Leer nimmt Stämme                                                                                                                                                                                                                                                                                                                                    |
| `villageRailDeckBlock`           | Block                  | leer     | Das Deck, auf dem ein Viadukt das Bett trägt. Leer nimmt Bretter                                                                                                                                                                                                                                                                                                                      |
| `villageRailBarrierBlock`        | Block                  | leer     | Geländer entlang beider Kanten eines Brückendecks. Leer stellt keine auf                                                                                                                                                                                                                                                                                                              |
| `villageRailBridgeFrameBlock`    | Block                  | leer     | Ein Überkopfrahmen über einem langen Viadukt: je ein Pfosten an den Deckkanten und ein Balken darüber. Jede Reihe, die einen trägt, bekommt auch ihre Pfosten bis auf den Grund. Leer baut keine                                                                                                                                                                                      |
| `villageRailBridgeFrameTopBlock` | Block                  | leer     | Der Balken oben auf dem Rahmen. Leer nimmt `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                              |
| `villageRailBridgeFrameHeight`   | int                    | `4`      | Wie viele Blöcke lichte Höhe der Rahmen über dem Deck lässt; der Balken liegt einen Block darüber                                                                                                                                                                                                                                                                                     |
| `villageRailBridgeFrameRun`      | int                    | `24`     | Wie viele Reihen die Rahmen auseinanderstehen, wenn eine Brücke für mehrere lang genug ist                                                                                                                                                                                                                                                                                            |
| `villageRailBridgeFrameLeast`    | int                    | `24`     | Das kürzeste Viadukt, das überhaupt einen Rahmen bekommt. Ein kürzeres bleibt schlicht                                                                                                                                                                                                                                                                                                |
| `villageRailTunnelBlock`         | Block                  | leer     | Verkleidet Wände und Decke, wo sich die Linie durch einen Hügel bohrt. Leer bohrt keine Tunnel und schneidet jeden Hügel auf                                                                                                                                                                                                                                                          |
| `villageRailTunnelDepth`         | int                    | `6`      | Wie viel Boden über dem Bett stehen muss, ehe ein Abschnitt gebohrt statt aufgeschnitten wird. Braucht `villageRailTunnelBlock`                                                                                                                                                                                                                                                       |
| `villageRailTunnelLightBlock`    | Block                  | leer     | Ein Licht, das in die Decke eines Eisenbahntunnels entlang seiner Mittellinie gesetzt wird. Leer setzt keines                                                                                                                                                                                                                                                                         |
| `villageRailTunnelLightRun`      | int                    | `8`      | Wie viele Blöcke diese Tunnellichter auseinanderstehen, an Weltkoordinaten verankert, damit die Teile übereinstimmen                                                                                                                                                                                                                                                                  |
| `villageRailClimb`               | int                    | `8`      | Wie viele Reihen die Linie eben läuft für jeden Block, den sie steigt oder fällt. `1` legt sie so steil wie eine Straße an                                                                                                                                                                                                                                                            |
| `villageRailTail`                | int                    | `48`     | Wie weit die Linie an beiden Enden über das letzte Teil des Dorfes hinausläuft                                                                                                                                                                                                                                                                                                        |

**Wo eine Linie verläuft.** Die Linien laufen parallel, auf der Achse, die `villageRailDirection` nennt, und werden vom Brunnenplatz aus abwechselnd verteilt, erst auf die eine Seite, dann auf die andere, jede mit mindestens `villageRailSpacing` Blöcken Boden zwischen ihrem Bett und dem der nächsten Linie. Eine Linie führt nie durch den Platz oder ein Grundstück: Sie wird vor der ersten Straße gelegt, sodass jede Straße und jedes Haus des Dorfes um sie herum gesetzt wird, und sie wird auf das gewachsene Dorf plus `villageRailTail` an beiden Enden zurechtgeschnitten, sobald das Dorf angelegt ist.

**Gefälle.** Eine Eisenbahn steigt nicht wie eine Straße. Ihr Bett folgt dem über eine lange Strecke geglätteten Boden und ändert die Höhe höchstens alle `villageRailClimb` Reihen um einen Block. Wo der Boden um mehr als drei Blöcke abfällt, läuft die Linie auf einem Viadukt, `villageRailDeckBlock` auf Pfosten aus `villageRailSupportBlock` alle vier Reihen, über Wasser genauso wie über eine Schlucht. Wo der Boden ansteigt, wird die Linie aufgeschnitten oder mit `villageRailTunnelBlock` durchbohrt, sobald der Boden über dem Bett auf zwölf Reihen oder mehr `villageRailTunnelDepth` tief steht. Über dem Bett bleiben entlang der ganzen Linie vier Blöcke frei. Ein Viadukt liegt von Anfang bis Ende auf einer Höhe, und das Bett zu beiden Seiten steigt darauf zu; wo die eine Höhe und die Steigungsrate sich widersprechen, gewinnt die Höhe, und die Rampe daneben darf früher als `villageRailClimb` eine Stufe nehmen. Ein Viadukt von `villageRailBridgeFrameLeast` Reihen oder mehr trägt Überkopfrahmen, sobald `villageRailBridgeFrameBlock` einen Block nennt, `villageRailBridgeFrameRun` Reihen auseinander und symmetrisch um die Mitte der Brücke verteilt, und jede Reihe, die einen trägt, bekommt ihre Pfosten bis auf den Grund dazu. Eine Reihe, in der eine Straße die Linie kreuzt, bleibt frei.

**Kreuzungen.** Eine Straße durchquert eine Linie gerade und läuft an beiden Bettkanten sieben Blöcke oder mehr darüber hinaus. Eine Straße, die auf der Linie oder innerhalb dieser sieben Blöcke enden würde, wird darüber hinweggeführt, wenn ihr Gefälle es zulässt, und sonst sieben Blöcke vor dem Bett angehalten; eine Straße, die auf der Linie beginnen oder an ihr entlanglaufen würde, wird abgelehnt. An einer Kreuzung wird die Straße auf die Linie eingeebnet, nie umgekehrt, und steigt beiderseits mit ihrer eigenen begehbaren Steigung auf diese Höhe. Das Pflaster behält die Oberfläche, und das Gleis läuft einen Block höher darüber, sodass eine Lore die Straße quert und ein Dorfbewohner das Gleis. Eine durch einen Hügel gebohrte Linie wird gar nicht gekreuzt: Die Straße führt über den Tunnel hinweg.

**Türschwellen.** Bei `terrainAdaptation` auf `true` legt kein Dorfgebäude einen Treppenblock außerhalb seines eigenen Kastens: Die Schwellentreppe, die Vanilla vor eine Tür setzt, entfällt, weil die Straßenfront und die Grundstücksschürze den Boden selbst bis zur Tür tragen.

**Gleis.** Mit leerem `villageRailBlock` ist das Gleis eine entlang der Linie gedrehte Vanilla-Schiene, und `villageRailPowerRun` setzt alle so viele Reihen eine Antriebsschiene über einem Redstone-Block, damit eine Lore die ganze Linie fährt. Ein Pack, das Eisenblöcke, Gitter oder etwas anderes will, nennt sie stattdessen, und die Linie wird mit diesem Block so ausgestattet, wie er ist.

#### Dorf-U-Bahnen

*dörfer*

| Einstellung                     | Typ   | Standard | Was sie macht                                                                                                                                                                                                                           |
| ------------------------------- | ----- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | int   | `0`      | Wie viele unterirdische Bahnlinien ein Dorf gräbt. 0 gräbt keine und würfelt nichts, das Dorf wird also genau so angelegt, wie es ohne sie wäre                                                                                         |
| `villageSubwayDepth`            | int   | `24`     | Wie tief unter der Oberfläche das Bett liegt. Die Linie wird nach dem Boden über ihr abgestuft, folgt dem Gelände also in dieser Tiefe, statt eben zu verlaufen                                                                         |
| `villageSubwaySpacing`          | int   | `64`     | Wie weit die U-Bahn-Linien eines Dorfes voneinander entfernt gehalten werden                                                                                                                                                            |
| `villageSubwayDirection`        | Text  | `any`    | In welche Richtung U-Bahn-Linien verlaufen: `ew` von Ost nach West, `ns` von Nord nach Süd, oder `any`, um je Dorf zu würfeln                                                                                                           |
| `villageSubwayWidth`            | int   | `3`      | Wie breit das Bett ist, ohne Schultern                                                                                                                                                                                                  |
| `villageSubwayTracks`           | int   | `0`      | Wie viele parallele Gleise das Bett trägt. 0 nimmt so viele, wie die Breite zulässt                                                                                                                                                     |
| `villageSubwayTrackGap`         | int   | `2`      | Wie weit parallele Gleise auseinanderliegen                                                                                                                                                                                             |
| `villageSubwayBlock`            | Block | leer     | Der Gleisblock. Leer legt Vanilla-Schienen                                                                                                                                                                                              |
| `villageSubwayTrackSeat`        | Text  | `auto`   | Ob das Gleis auf dem Bett liegt, darin, oder `auto`, damit der Block entscheidet                                                                                                                                                        |
| `villageSubwayBedBlock`         | Block | leer     | Der Block, aus dem das Bett besteht. Leer nimmt Kies                                                                                                                                                                                    |
| `villageSubwayTieBlock`         | Block | leer     | Der Block, der als Schwellen quer über das Bett gelegt wird. Leer nimmt Bretter                                                                                                                                                         |
| `villageSubwayTieRun`           | int   | `2`      | Wie viele Blöcke Abstand die Schwellen haben                                                                                                                                                                                            |
| `villageSubwayShoulderBlock`    | Block | leer     | Der Block zu beiden Seiten des Bettes. Leer lässt keine Schulter                                                                                                                                                                        |
| `villageSubwayShoulderWidth`    | int   | `1`      | Wie breit diese Schulter ist                                                                                                                                                                                                            |
| `villageSubwayPowerBlock`       | Block | leer     | Der Block für das angetriebene Gleis. Leer nimmt Vanilla-Antriebsschienen                                                                                                                                                               |
| `villageSubwayPowerBase`        | Block | leer     | Der Block, der unter ein angetriebenes Gleis gesetzt wird, um es zu treiben. Leer nimmt einen Redstone-Block                                                                                                                            |
| `villageSubwayPowerRun`         | int   | `0`      | Wie viele Blöcke Abstand die Antriebsschienen haben. 0 legt keine                                                                                                                                                                       |
| `villageSubwayTunnelBlock`      | Block | leer     | Der Block, mit dem die Röhre ausgekleidet wird: die Wände zu beiden Seiten und die Decke darüber. Leer gräbt die Röhre und ihre Stationen unausgekleidet                                                                                |
| `villageSubwayTunnelLightBlock` | Block | leer     | Der Block, der als Licht in die Tunneldecke gesetzt wird. Leer beleuchtet nichts                                                                                                                                                        |
| `villageSubwayTunnelLightRun`   | int   | `8`      | Wie viele Blöcke Abstand diese Lichter haben, an Weltkoordinaten verankert, damit die Teilstücke übereinstimmen                                                                                                                         |
| `villageSubwayClimb`            | int   | `8`      | Wie viele Blöcke eine Linie läuft, bevor sie einen Block steigen oder fallen darf                                                                                                                                                       |
| `villageSubwayTail`             | int   | `48`     | Wie weit über die eigenen Teile des Dorfes hinaus eine Linie läuft, bevor sie endet                                                                                                                                                     |
| `villageSubwaySurfaces`         | int   | `25`     | Die Chance in Hundert, dass eine U-Bahn-Linie an einem Ende an die Oberfläche steigt und von dort als gewöhnliche Bahn weiterläuft, Tunnel hinter sich und offenes Gleis vor sich. `0` hält jede U-Bahn auf ganzer Länge unter der Erde |

**Auftauchen.** `villageSubwaySurfaces` ist die Chance in Hundert, dass eine Linie nicht auf ganzer Länge vergraben bleibt, sondern an einem Ende ans Tageslicht steigt und von dort als gewöhnliche Eisenbahn weiterläuft — Tunnel hinter sich, offenes Gleis vor sich. Der Aufstieg folgt `villageSubwayClimb`, ein Block auf so viele Reihen, eine `villageSubwayDepth` tiefe Linie verbringt also Tiefe mal Steigung Reihen allein auf der Rampe und braucht danach ein gutes Stück, damit der Name sich lohnt; eine Linie ohne Platz für beides bleibt schlicht unter der Erde. Auf einer kurzen Linie mit Station schafft ein höheres `villageSubwayClimb` den Platz für beides.

#### U-Bahnhöfe

*dörfer*

| Einstellung                  | Typ   | Standard               | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ---------------------------- | ----- | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | int   | `0`                    | Wie viele Blöcke lang eine Stationskammer ist, mittig auf der Reihe, auf der die Linie am nächsten am Brunnen vorbeiführt. 0 baut überhaupt keine Stationen                                                                                                                                                                                                                                                                                                                                                                        |
| `villageSubwayStationRun`    | int   | `0`                    | Wie viele Blöcke Abstand weitere Stationen entlang der Linie haben, hinter der am Brunnen. Jede rückt ein Stück weiter, um Boden zu finden, der sie trägt, und entfällt dort, wo es keinen gibt. 0 baut nur jene eine                                                                                                                                                                                                                                                                                                              |
| `villageSubwayStationRepeat` | int   | `12`                   | Wie viele Lagen eines Stationsbauwerks sich wiederholen, damit ein Bauwerk jeder Tiefe dient: der Schacht wächst um ganze Kopien dieses Bandes, und der Gang nimmt auf, was übrig bleibt. Es muss eine ganze Windung der Treppe sein, sonst schließen die Läufe nicht an. `0` lässt das Bauwerk nie wachsen                                                                                                                                                                                                                        |
| `villageSubwayStationFoot`   | int   | `4`                    | Wie viele Lagen am Fuß eines Stationsbauwerks einmalig gelegt werden, vor dem Teil, der sich wiederholt. Der Boden und der Durchgang hinaus zum Bahnsteig liegen hier                                                                                                                                                                                                                                                                                                                                                              |
| `villageSubwayPlatformWidth` | int   | `3`                    | Wie weit die Kammer zu beiden Seiten des Bettes aufgeweitet wird, um einen Bahnsteig zu bilden                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayPlatformBlock` | Block | leer                   | Der Block, mit dem der Bahnsteig ausgelegt wird. Leer legt ihn mit der Tunnelauskleidung aus                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villageSubwayStation`       | Text  | leer                   | Die Bauwerksdatei, aus der jede Station gebaut wird, benannt `mypack:subway_station` und aus dem `structures`-Ordner dieses Packs gelesen. Ihre Blöcke werden gelegt, wie sie gebaut sind, wobei Schwamm für die Tunnelauskleidung steht, und ihre Luftzellen werden ausgehauen, sodass unter der Erde das Bauwerk steht und nicht eine Beschreibung davon. Eine Linie bekommt nur dann Stationen, wenn hier ein Bauwerk genannt ist, das sich laden lässt: Leer oder ein Name, der sich nicht laden lässt, baut gar keine Station |
| `villageSubwayRailingBlock`  | Block | `minecraft:iron_bars`  | Der Block, mit dem der Kopf der Stationstreppe eingefasst wird, wo sie auf die Straße mündet, damit niemand in den Schacht läuft. Leer lässt den Kopf ohne Geländer                                                                                                                                                                                                                                                                                                                                                                |
| `villageSubwayBenchBlock`    | Block | `minecraft:oak_stairs` | Der Sitz der Bänke, die auf dem Bahnsteig einer Station und neben ihrem Treppenkopf stehen. Ein Treppenblock wird von der Linie weggedreht und liest sich als Bank; jeder Block geht. Leer lässt die Bänke weg                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayBenchEndBlock` | Block | `minecraft:log`        | Die Lehnen an beiden Enden einer Stationsbank. Leer lässt den Sitz an beiden Enden kahl                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayBenchLength`   | int   | `5`                    | Wie lang eine Stationsbank ist, Lehnen eingerechnet. `0` lässt die Bänke weg                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

**Stationen.** Eine U-Bahn-Linie bekommt dort eine Station, wo sie dem Brunnen am nächsten kommt, sobald `villageSubwayStationLength` gesetzt ist und `villageSubwayStation` ein Bauwerk nennt, das sich laden lässt, und weitere alle `villageSubwayStationRun` Blöcke entlang der Linie. Jede davon verschiebt sich ein paar Blöcke in die eine oder andere Richtung, bis sie Boden findet, der sie trägt, hält Abstand zu den schon vergebenen Stationen und entfällt schlicht, wo nichts Passendes in der Nähe liegt — so trägt eine Linie nie eine Halle ohne Zugang. Die Halle ist das um `villageSubwayPlatformWidth` zu beiden Seiten geweitete Bett, mit `villageSubwayPlatformBlock` gepflastert, in der Tunnelverkleidung gemauert und überdeckt und aus den eigenen Tunnelschlüsseln `villageSubwayTunnelLightBlock` und `villageSubwayTunnelLightRun` beleuchtet. Vom Bahnsteig führt ein Gang zu einem Treppenschacht, der neben der Straße ans Tageslicht steigt, nie unter ihr, und nie durch den Brunnenplatz oder ein Haus; wo der Aufstieg für den geraden Weg zu lang ist, führt der Gang zuerst an der Halle zurück. Ein Geländer aus `villageSubwayRailingBlock` umschließt den Treppenkopf auf Straßenhöhe und lässt die nahe Seite als Zugang offen, und eine Bank aus `villageSubwayBenchBlock` mit Armlehnen aus `villageSubwayBenchEndBlock`, `villageSubwayBenchLength` lang, steht auf dem Bahnsteig und noch einmal neben dem Treppenkopf.

**Die Station von Hand bauen.** `villageSubwayStation` nennt die Strukturdatei, aus der jede Station gebaut wird; ohne sie entsteht keine Station. So liefert ein Pack eine Form aus, die jemand gebaut hat, statt einer, die in Einstellungen beschrieben ist. Baue sie in einer Welt, markiere sie in einem beliebigen Block, exportiere sie und liefere sie mit dem Pack aus: Ihre Blöcke werden gelegt, wie sie gebaut sind, wobei Schwamm für die Tunnelauskleidung steht, und ihre Luftzellen werden ausgehauen. Ein Bau dient jeder Tiefe, weil sich seine Mitte wiederholt — `villageSubwayStationFoot` Lagen werden unten einmal gelegt und tragen den Boden und die Tür zum Bahnsteig, dann stapeln sich ganze Kopien der nächsten `villageSubwayStationRepeat` Lagen, bis der Bau die Straße erreicht. Dieses Band muss eine ganze Wendung der Treppe sein, sonst treffen sich die Läufe an der Fuge zweier Kopien nicht. Das Bauwerk bringt seinen Zugang zur Straße selbst mit.

#### Bahnverbindungen zwischen Dörfern

*dörfer*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stonebrick"
  }
}
```

Bahnverbindungen verknüpfen benachbarte Dörfer zu einem Netz. Dörfer werden je eines pro Zelle des Dorfrasters gegründet (`structureSpacing`), und eine Verbindung verläuft entlang der Naht zwischen zwei Zellen: Die erste Linie jedes Dorfes führt über ihr Ende hinaus als Stichstrecke geradeaus bis zur Naht und trifft dort im rechten Winkel auf eine Stammstrecke, die entlang der Naht liegt. Die Stammstrecke reicht von einer Stichstrecke zur anderen und nie darüber hinaus. Sie braucht `villageRailLines`, oder `villageSubwayLines` in einem Pack ohne oberirdische Linien, und `villageRailLinks` ist standardmäßig `false`.

| Einstellung                    | Typ                 | Standard | Was sie macht                                                                                                                                                                                                      |
| ------------------------------ | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageRailLinks`             | `true` oder `false` | `false`  | `true`: Verbindet benachbarte Dörfer, deren erste Linien sich über eine Naht hinweg gegenüberliegen. `false`: Benachbarte Dörfer werden nicht per Schiene verbunden                                                |
| `villageRailLinkLeast`         | int                 | `128`    | Die kürzeste Verbindung, die gelegt wird, Stichstrecke plus Stammstrecke plus Stichstrecke, in Blöcken                                                                                                             |
| `villageRailLinkMost`          | int                 | `1024`   | Die längste Verbindung, die gelegt wird, Stichstrecke plus Stammstrecke plus Stichstrecke, in Blöcken                                                                                                              |
| `villageRailLinkBridgeMost`    | int                 | `96`     | Die längste Brücke, die eine Verbindung brauchen darf. Eine Verbindung über breiteres Wasser oder eine tiefere Senke wird nicht gelegt                                                                             |
| `villageRailLinkTunnelMost`    | int                 | `192`    | Der längste Tunnel, den eine Verbindung brauchen darf, wo `villageRailTunnelBlock` Tunnel bohrt. Eine Verbindung, die weiter bohren müsste, wird nicht gelegt                                                      |
| `villageRailLinkStation`       | Text                | `both`   | Der Bahnhof auf jeder Stichstrecke kurz vor der Stammstrecke: `both` legt zu beiden Seiten der Linie einen Bahnsteig, `one` einen einzigen links eines Zuges, der auf die Stammstrecke zufährt, `none` baut keinen |
| `villageRailLinkStationLength` | int                 | `16`     | Wie viele Reihen lang die Bahnsteige sind. `0` baut keine Bahnhöfe                                                                                                                                                 |
| `villageRailLinkPlatformWidth` | int                 | `3`      | Wie viele Blöcke breit jeder Bahnsteig ist                                                                                                                                                                         |
| `villageRailLinkPlatformBlock` | Block               | leer     | Der Block, aus dem die Bahnsteige gebaut sind. Leer nimmt Steinziegel                                                                                                                                              |

**Welche Dörfer verbunden werden.** Zwei Dörfer werden nur verbunden, wenn sie in benachbarten Zellen stehen, ihre ersten Linien auf der Achse laufen, die die Naht zwischen ihnen kreuzt, und die ganze Verbindung, von Brunnen zu Brunnen entlang des Gleises gemessen, zwischen `villageRailLinkLeast` und `villageRailLinkMost` Blöcken lang ist. Jeder Teil dieser Entscheidung ergibt sich aus dem Seed und den beiden Dorfstandorten, sie fällt also gleich aus, egal welches Dorf oder welcher Chunk zuerst entsteht. Eine Verbindung, die sich nicht ganz bauen lässt, wird gar nicht gelegt, nie halb: eine, die eine längere Brücke oder einen längeren Tunnel bräuchte, als die Einstellungen erlauben, über die Weltgrenze reichen, auf ein Waldanwesen treffen, zwei Dörfer näher zusammenbringen, als `structureSeparation` erlaubt, oder einen Abzweig zu nah an eine Ecke der Zellen setzen würde. Eine Stammstrecke wird nur zu einem Dorf hin gelegt, das tatsächlich gegründet wurde: Hält eine Obergrenze wie `structureMost` den Nachbarn auf oder bleibt er zu klein, um zu bestehen, wird weder eine Hälfte der Stammstrecke noch die Stichstrecke jenseits des eigenen Dorfendes gebaut. Festgelegte Dörfer werden genauso verbunden, eines pro Zelle; eine Zelle mit zwei festgelegten Dörfern verbindet keines. Andere Dörfer halten beim Wachsen Abstand zu den Stich- und Stammstrecken einer Verbindung, so wie sie Abstand zueinander halten.

**Gefälle.** Stich- und Stammstrecken sind Bahnlinien und werden genau wie eine Dorflinie trassiert, überbrückt, untertunnelt und gekreuzt, mit `villageRailClimb` und den Viadukt- und Tunneleinstellungen oben. Wo eine Stichstrecke auf die Stammstrecke trifft, liegen beide eben, und der Bahnhof daneben ebenso.

**Der Abzweig.** Eine Stichstrecke mündet nur in das nahe Gleis der Stammstrecke. Dieses Gleis ist dort unterbrochen, wo die Mitte der Stichstrecke darauf trifft, das linke Gleis der Stichstrecke biegt nach links hinein und das rechte nach rechts, und das ferne Gleis läuft gerade durch. Mit zwei Gleisen, die Stammstrecke oben und die Stichstrecke von unten kommend:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` ist Gleisbett und `o` Gleis. Wo die beiden Stichstrecken nur wenige Blöcke auseinander ankämen, rückt die erste Linie des zweiten Dorfes auf die Höhe der ersten, und beide treffen sich stattdessen in einer Kreuzung: Jede Stichstrecke mündet genau wie oben nur in ihr eigenes nahes Gleis, beide Stammgleise sind an der Mitte der Stichstrecke unterbrochen, und keine Schiene kreuzt eine andere:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Eine eingleisige Stammstrecke hat kein zweites Gleis für die andere Stichstrecke, deshalb wird eine Verbindung, deren Stichstrecken sich auf einem einzigen Gleis frontal treffen würden, nicht gelegt. Mit nur einem Gleis biegt das Gleis der Stichstrecke nach links in das Gleis der Stammstrecke ein, und das Stammgleis jenseits dieser Kurve endet an ihr. Die Kurven werden mit festgelegter Form gesetzt, sodass Vanilla-Schienen genau dort abbiegen, wo der Abzweig gezeichnet ist, und nirgends sonst.

**Bahnhöfe.** Die letzten Reihen einer Stichstrecke vor dem Abzweig sind ein Bahnhof: Bahnsteige aus `villageRailLinkPlatformBlock` auf Höhe der Schiene, an der Außenkante mit `villageSubwayRailingBlock` eingefasst, mit einer Bank aus `villageSubwayBenchBlock` auf halber Länge jedes Bahnsteigs.

**U-Bahnen.** In einem Pack nur mit U-Bahn-Linien trägt die Verbindung die erste U-Bahn-Linie eines Dorfes. Die Linie steigt zur Stammstrecke hin aus dem Boden, über eine Rampe von `villageSubwayDepth` mal `villageSubwayClimb` Reihen, und erreicht Bahnhof und Abzweig an der Oberfläche; ein solches Dorf wird nur auf einer Seite verbunden, auf der mit der kürzeren Verbindung, und die Stammstrecke ist eine oberirdische Bahn aus den `villageRail`-Einstellungen. Wo eine Stichstrecke keinen Platz für diese Rampe und ihren Bahnhof hat, steigt stattdessen die Stammstrecke zur U-Bahn hinab: Die ganze Verbindung, Stich- und Stammstrecken, bleibt in `villageSubwayDepth` unter der Erde, wird aus den `villageSubway`-Einstellungen gebaut und trifft sich im selben Abzweig, ohne Bahnhof.

#### Dorfschmuck

*dörfer*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Einstellung           | Typ                      | Standard | Was sie macht                                                                                                                                                                                                                                 |
| --------------------- | ------------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | Liste von `name=Gewicht` | keine    | Streut die eigene Weltgenerierung des Packs an die Ränder der Dorfwege. Der Name ist ein Worldgen-Registrierungsschlüssel, das Gewicht der Anteil dieses Eintrags an den Plätzen, und `empty=Gewicht` der Anteil der Plätze, die leer bleiben |
| `villageDecorSpacing` | int, 1 bis 16            | `3`      | Der Abstand der Dekorationsplätze entlang jeder Seite eines Dorfwegs, in Blöcken. Auf 1 bis 16 begrenzt. Eine Vorlage, die breiter ist als der Abstand, kann in die benachbarte Vorlage hineinragen                                           |

`villageDecor` streut die eigene Weltgenerierung eines Packs an die Ränder der Dorfwege, und genau das nimmt einem Dorf den Eindruck, seine Häuser stünden in blankem Gras. Jeder Eintrag lautet `name=gewicht`: Der Name ist ein Registry-Schlüssel aus der Weltgenerierung, `mypack:street_flowers`, das Gewicht ist der Anteil dieses Eintrags an den Plätzen. Der Name `empty` ist der Anteil der Plätze, die leer bleiben, und auf ihn kommt es an, denn eine Liste ohne ihn füllt jeden Platz an jedem Wegrand, und das Dorf gerät zur Gärtnerei statt zur Straße.

Entlang beider Wegseiten liegt im Abstand von `villageDecorSpacing` Blöcken ein Platz, standardmäßig drei, gezählt nach Weltkoordinaten, damit der Abstand von einem Wegstück ins nächste durchläuft. Eine Vorlage, die breiter ist als der Abstand, kann in die benachbarte Vorlage hineinragen. Ein Platz wird übergangen, wo er in ein Teilstück des Dorfes fällt, auf den Weg selbst, vor eine Tür, oder wo der Boden nicht offene Luft über etwas Festem ist. Was auf einem Platz wächst, ergibt sich aus dem Weltseed und dem Platz selbst, dieselbe Welt streut also immer gleich.

Der Name zeigt auf einen gewöhnlichen Weltgenerierungs-Eintrag aus `<namespace>/worldgen/*.json`, eine `decoration`, ein `tree` oder ein `imprint` taugen also alle und behalten ihre eigenen Blöcke, Größen und Streuung. Genutzt wird hier allein die Form dieses Eintrags: Seine Biome, Dimensionen, Höhen und Seltenheit sind der Weg, auf dem er sich von selbst über die Welt sät, und das Dorf zieht sie nicht zu Rate – ein Eintrag für den Wegrand schreibt sich daher am besten für nichts anderes. Ein Wegrand ist offene Luft über Boden, ein solcher Eintrag will `replace` also auf `minecraft:air` gesetzt haben; einer, der `replace` nie nennt, bekommt den üblichen Standard `minecraft:stone` und stellt hier stillschweigend nichts hin.

Solange `terrainAdaptation` auf `true` steht, wird gehalten, was auf einem Platz wächst, damit ein Baum am Wegrand nicht wieder fällt, sobald der nächste Chunk hergerichtet wird. Steht es auf `false`, gibt es kein Herrichten, wogegen zu halten wäre, und gestreut wird genauso.

#### Dorfeinstellungen nach Biom

*dörfer*

**Ein Biom kann anders bauen.** Ein `biomes`-Objekt in `settings` hält eigene Dorf-Einstellungen für ein benanntes Biom, sodass ein Wüstendorf Sandsteinstraßen legt, wo ein Ebenendorf Beton legt, ohne dass eines von beiden ein eigenes Pack wäre. Nenne ein Biom über seine ID, `minecraft:desert`, oder über einen Forge-Biomtyp, `SANDY`, `SNOWY`, `MESA`, `JUNGLE` und die übrigen; eine genaue ID wird vor den Typen angesehen, sodass eine allgemeine Regel für ein Biom übersteuert werden kann. Alles, was in einem Abschnitt nicht genannt ist, fällt auf die einfache Einstellung darüber zurück.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:concrete:15",
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "biomes": {
      "SANDY": {
        "villagePathBlock": "minecraft:sandstone:2",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:icy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

Jede Blockeinstellung, die eine Straße, eine Brücke, eine Bahn, eine U-Bahn, eine Station oder eine Kanalisation nimmt, antwortet darauf, und die gewichtete Mischschreibweise funktioniert in einem Abschnitt wie außerhalb. Das Biom wird beim Bauen eines Teilstücks gelesen, und die Blöcke werden überall dort neu genommen, wo der Boden das Biom wechselt, sodass eine Straße oder eine Bahn, die aus einer Wüste hinausführt, genau an der Grenze das Material wechselt. Eine Logzeile beim Laden der Welt sagt, wie viele Abschnitte ein Pack mitbringt, und nennt sie; mit Debug sagt jedes Biom, welchen Abschnitt es genommen hat, oder dass es keinen genommen hat und worauf es geantwortet hätte.

### Blast Plaster

*was jede gruppe macht*

Was nach einer Explosion geschieht, aus `<namespace>/blastplaster/*.json`. `default` lässt Packs entscheiden, `global` übergeht Pack-Dateien und legt die Standardwerte dieses Mods über Blast Plasters Config, und `off` gibt Blast Plaster ganz an seine eigene Config zurück.

### Strukturen

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": false,
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureAt": ["villages=1000,-500"],
    "structureMost": ["villages=100"]
  }
}
```

| Einstellung                     | Typ                                                       | Standard | Was sie macht                                                                                                                                                                                                                                      |
| ------------------------------- | --------------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | Liste von `structure=chunks`                              | Vanilla  | Wie weit auseinander eine Struktur gesät wird. Erreicht Tempel, Monumente, Herrenhäuser, Endstädte und Festungen; bei `mineshafts` bedeutet die Zahl einen Chunk von so vielen, denn so setzt Vanilla sie                                          |
| `structureSeparation`           | Liste von `structure=chunks`                              | Vanilla  | Wie nah zwei einer Struktur einander kommen dürfen. Erreicht Monumente, Herrenhäuser, Endstädte, Festungen und Dörfer, für die es die wenigsten Chunks zwischen einem Dorf und dem nächsten sind, was das Raster auch erlauben würde               |
| `structureMinDistanceFromSpawn` | Liste von `structure=blöcke`                              | Vanilla  | Wie weit vom Weltspawn eine Struktur zu generieren beginnt                                                                                                                                                                                         |
| `structureBiomes`               | Liste von `structure=biom,biom`                           | Vanilla  | In welchen Biomen eine Struktur generiert, nach Registrierungsname oder Biome-Dictionary-Typ. Erreicht jede Struktur außer Endstädten, denn das Ende ist in dieser Version ein einziges Biom                                                       |
| `structureBiomesAreBlacklist`   | Liste von `structure=true` oder `structure=false`         | `false`  | Die Richtung der Biomliste je Struktur                                                                                                                                                                                                             |
| `structureSpawns`               | Liste von `structure=entity:gewicht:mindestens:höchstens` | Vanilla  | Die Mobs, die eine Struktur spawnt, egal, was das Biom ringsum sagt. Nur Tempel, Monumente und Netherfestungen führen so eine Liste; eine leere Zeile nach dem Gleichheitszeichen hält diese Struktur davon ab, überhaupt etwas Eigenes zu spawnen |
| `structureSpawners`             | Liste von `structure=entity`                              | Vanilla  | Was der Spawner in einer Vanilla-Struktur spawnt, mit Komma getrennt für eine zufällige Wahl je Spawner. Die vier, die einen setzen, sind Verliese, Minen, Netherfestungen und Festungen                                                           |
| `structureAt`                   | Liste von `structure=x,z`                                 | keine    | Nagelt eine Struktur an eine genaue Stelle. Siehe [Strukturen an genauen Stellen](07-generating-the-world.md#strukturen-an-genauen-stellen)                                                                                                        |
| `structureMost`                 | Liste von `structure=anzahl`                              | keine    | Wie viele einer Struktur eine Dimension höchstens haben darf. Nur Dörfer lesen es, und ein mit `structureAt` festgenageltes wird trotzdem gegründet                                                                                                |

Vanilla-Strukturen lassen sich nach Namen und pro Dimension abschalten. Die Platzierung steuern vier Listen in der Form `structure=wert`, eine pro Zeile: `structureSpacing` für den Abstand, in dem sie gesät werden, `structureSeparation` dafür, wie nah zwei einander kommen dürfen, `structureMinDistanceFromSpawn` dafür, wie weit draußen sie anfangen, und `structureBiomes` mit `structureBiomesAreBlacklist` dafür, wo sie erlaubt sind.

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

Nicht jede Struktur versteht jede Einstellung. Der Abstand erreicht Tempel, Monumente, Herrenhäuser, Endstädte und Festungen; bei `mineshafts` bedeutet die Zahl einer von so vielen Chunks statt eines Rasters, weil Vanilla sie so platziert. Die Trennung erreicht Monumente, Herrenhäuser, Endstädte und Festungen, und Dörfer, für die sie die wenigsten Chunks zwischen einem Dorf und dem nächsten ist, was auch immer das Raster erlauben würde. `structureMost` deckelt, wie viele einer Struktur eine Dimension haben darf, `villages=100`: Sind so viele gegründet, wird kein weiteres gegründet, wohin das Raster es auch setzen würde, während ein mit `structureAt` festgenageltes Dorf trotzdem gegründet wird. Nur Dörfer lesen es. Die Biome erreichen jede Struktur außer den Endstädten, weil das Ende in dieser Version ein einziges Biom ist und es nichts auszuwählen gibt. Endstädte suchen sich ihren Platz im Raster trotzdem selbst: Sie sitzen nur auf einer äußeren Insel, deren Oberfläche bis y60 reicht, ein größerer Abstand dünnt sie also aus, kann aber keine über die Leere setzen. Netherfestungen sitzen auf einem festen Raster, das Vanilla nicht offenlegt, sie erreichen also nur die Listen für Biome und Spawnabstand. Dörfer behalten ihre eigenen `villageSpacing`, `villageBiomes` und den Rest.

`structureSpawns` ersetzt die Mobs, die eine Struktur spawnt, ganz gleich, was das Biom ringsum sagt, geschrieben als `structure=namespace:entity:gewicht:mindestens:höchstens`, durch Kommas getrennt:

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

Nur Tempel, Monumente und Netherfestungen halten in dieser Version so eine Liste; Dörfer setzen ihre Bewohner aus den Bauteilen selbst, und Minen, Festungen und Endstädte nutzen stattdessen Spawner und gesetzte Mobs. Lässt du die Zeile nach dem Gleichheitszeichen leer, wie bei den Monumenten oben, spawnt diese Struktur nichts Eigenes mehr.

`structureSpawners` sagt, was der Mobspawner in einer Vanilla-Struktur spawnt, geschrieben als `structure=namespace:entity`, durch Kommas getrennt für eine zufällige Auswahl pro Spawner:

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

Vier Vanilla-Strukturen setzen einen Spawner: der Verliesraum, der Minengang, der Thron der Netherfestung und der Portalraum der Festung. Jeder wird für sich erreicht, Spawner anderer Mods werden also nie angefasst. Verliese wählen normalerweise aus der Liste, zu der Mods über Forge beitragen, sie hier zu nennen übernimmt also auch diese Auswahl.

Der Abstand entscheidet, wo eine Struktur gesät wird, ihn in einer bestehenden Welt zu ändern lässt das Vorhandene also stehen und setzt neue auf ein anderes Raster.

### Spawnen

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": false,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

| Einstellung                   | Typ                          | Standard | Was sie macht                                                                                                                                                                                                                          |
| ----------------------------- | ---------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | float                        | `1.0`    | Faktor auf feindliches Spawnen an der Oberfläche bei Tag, `1.0` ist Vanilla, sodass Tagesspawnen an der Oberfläche abgeschaltet werden kann, ohne die Höhlen anzurühren                                                                |
| `surfaceNightMonsterRate`     | float                        | `1.0`    | Dasselbe für die Oberfläche bei Nacht                                                                                                                                                                                                  |
| `undergroundDayMonsterRate`   | float                        | `1.0`    | Dasselbe unter Tage bei Tag                                                                                                                                                                                                            |
| `undergroundNightMonsterRate` | float                        | `1.0`    | Dasselbe unter Tage bei Nacht                                                                                                                                                                                                          |
| `monsterCap`                  | int                          | `-1`     | Wie viele feindliche Mobs zugleich geladen sein dürfen. Vanilla ist 70, und `-1` lässt es in Ruhe                                                                                                                                      |
| `creatureCap`                 | int                          | `-1`     | Dasselbe für friedliche Tiere. Vanilla ist 10                                                                                                                                                                                          |
| `ambientCap`                  | int                          | `-1`     | Dasselbe für Fledermäuse und dergleichen. Vanilla ist 15                                                                                                                                                                               |
| `waterCreatureCap`            | int                          | `-1`     | Dasselbe für Tintenfische. Vanilla ist 5                                                                                                                                                                                               |
| `monsterSpawnLight`           | int                          | `-1`     | Wie viel Blocklicht ein feindliches Spawnen höchstens verträgt, zusätzlich zu den Vanilla-Prüfungen. `0` ist die moderne Regel, bei der eine Fackel eine Höhle ganz schützt; `-1` behält Vanillas Würfel                               |
| `skyAnimals`                  | boolean                      | `true`   | `true`: Friedliche Mobs lassen sich auf dem Land nieder, das eine Rubic-Welt über ihrem Geländefenster generiert, vor allem den Himmelsinseln. `false`: Tiere und Fledermäuse bleiben auf dem Boden darunter. Spawner übergehen beides |
| `threatItems`                 | Liste von `item=stufe,count` | keine    | Die Gegenstände, die die Bedrohungspunkte eines Trägers heben, mit optionalem `,each` oder `,batch`: `each`, der Standard, zählt die Stufe für jedes gehaltene Stück bis `count`; `batch` zählt sie einmal je vollen `count`           |
| `threatLevels`                | Liste von int                | keine    | Die Punktzahlen, ab denen ein Band beginnt, aufsteigend, sodass `10, 25, 50` drei Bänder macht. Leer schaltet die Bedrohungsstufe ab                                                                                                   |
| `threatMost`                  | int                          | `-1`     | Deckelt die Punktzahl. `-1` lässt sie ungedeckelt                                                                                                                                                                                      |
| `threatSpawnRate`             | float                        | `1.0`    | Skaliert feindliches Spawnen im Umkreis von 128 Blöcken um einen Träger im obersten Band, zusätzlich zu den anderen Faktoren; niedrigere Bänder nehmen einen anteiligen Teil                                                           |
| `threatNotice`                | float    , Blöcke            | `0.0`    | Wie viele Blöcke weiter feindliche Mobs, Vanilla-Mobs eingeschlossen, einen Träger im obersten Band sehen, wieder anteilig über die niedrigeren Bänder verteilt                                                                        |
| `threatSays`                  | Liste von `band=nachricht`   | keine    | Die Zeilen, die in Gelb erscheinen, wenn das eigene Band eines Spielers wechselt; Band `0` ist die Zeile für den Rückfall unter das erste Band                                                                                         |

Spawnraten und Obergrenzen für Mobs, pro Biom. Das Spawnen feindlicher Mobs wird über `surfaceDayMonsterRate`, `surfaceNightMonsterRate`, `undergroundDayMonsterRate` und `undergroundNightMonsterRate` skaliert, jeweils ein Faktor, bei dem `1.0` Vanilla ist – Spawnen bei Tageslicht an der Oberfläche lässt sich also abschalten, ohne die Höhlen anzurühren. Die Obergrenzen sind `monsterCap`, `creatureCap` für friedliche Tiere, `ambientCap` für Fledermäuse und Ähnliches und `waterCreatureCap` für Tintenfische; Vanillas Werte sind 70, 10, 15 und 5, und `-1` lässt eine davon unangetastet. `monsterSpawnLight` begrenzt zusätzlich zu den Vanilla-Prüfungen das Blocklicht, das ein feindlicher Spawn verträgt: `0` ist die moderne Regel, bei der eine Fackel eine Höhle vollständig schützt, und `-1`, der Standard, behält Vanillas Würfeln bei. `skyAnimals` entscheidet, ob sich friedliche Mobs auf dem Land ansiedeln, das eine Rubic-Welt über ihrem Terrainfenster erzeugt, allen voran auf den schwebenden Inseln: `true`, der Standard, lässt Vanillas Herden dort, wo der oberste Block liegt, `false` hält Tiere und Fledermäuse auf dem Boden darunter. Spawner ignorieren beides.

Die Bedrohungsstufe bewertet, was jeder Spieler bei sich trägt, und lässt die Welt darauf antworten. `threatItems` listet die zählenden Gegenstände als `item=level,count`-Einträge mit einem optionalen `,each` oder `,batch` am Ende: `each`, der Standard, addiert die Stufe für jedes getragene Stück, zählt aber höchstens `count` davon, und `batch` addiert die Stufe einmal je `count` getragener Stücke, nur ganze Sätze. Ein `count` über der Stapelgröße des Gegenstands wird auf die Stapelgröße gekürzt, ein voller Stapel ist also das Meiste, was ein Eintrag zählen kann, und der Gegenstand darf Metadaten tragen wie `minecraft:dye:4`. Jede geladene Entity, die Gegenstände hält, ist ein Träger, nicht nur Spieler: Hauptinventar, Rüstung und Zweithand eines Spielers, ein fallen gelassener Stapel, alles mit einem Gegenstandsinventar wie ein Maultier mit Truhe oder eine Güterlore, und die gehaltenen Gegenstände und die Rüstung jedes anderen Mobs, sodass ein Gebiet gefährlich bleibt rund um das, was dort liegt, reitet oder läuft. Spieler im Kreativ- oder Zuschauermodus erzielen keine Punkte. `threatLevels` sind die Punktzahlen, mit denen jedes Band beginnt, aufsteigend, `[10, 25, 50]` ergibt also drei Bänder, und `threatMost` deckelt die Punktzahl, `-1` lässt sie ungedeckelt. Die Punktzahl wird alle fünf Sekunden erhoben. `threatSpawnRate` skaliert das Spawnen feindlicher Mobs im Umkreis von 128 Blöcken um einen Träger im obersten Band, zusätzlich zu den anderen Raten, und niedrigere Bänder bekommen einen anteiligen Teil der Änderung: `2.0` verdoppelt es ganz oben und legt im ersten von drei Bändern ein Drittel drauf. `threatNotice` ist, um wie viele Blöcke weiter feindliche Mobs, Vanilla-Mobs eingeschlossen, einen Träger im obersten Band sehen, wieder anteilig über die niedrigeren Bänder verteilt. `threatSays` sind die Zeilen, die gelb erscheinen, wenn sich das eigene Band eines Spielers ändert, als `band=message`-Einträge, wobei Band `0` die Zeile für das Zurückfallen unter das erste Band ist. Eine Entity-Variante kann `threatLeast` setzen, um nur dann natürlich zu spawnen, solange ein Träger im Umkreis von 128 Blöcken in diesem Band oder darüber steht. Bleibt eine der beiden Listen leer, ist die Bedrohungsstufe aus.

### Strukturen aufsetzen

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| Einstellung           | Typ                         | Standard                                              | Was sie macht                                                                                                                                                                              |
| --------------------- | --------------------------- | ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureAdaptation` | Liste von `structure=modus` | Dörfer und Herrenhäuser `beard_thin`, der Rest `none` | An welche Strukturen sich das Gelände anpasst und wie, für Dörfer, Festungen, Minen, Monumente und Herrenhäuser. Die Modi sind `none`, `bury`, `beard_thin`, `beard_box` und `encapsulate` |

`structureAdaptation` entscheidet, an welche Strukturen sich das Gelände anpasst und wie, als `structure=modus`-Einträge, `"mansions=bury"`, `"monuments=none"`, für Dörfer, Festungen, Minen, Monumente und Herrenhäuser, mit den fünf Modi, die moderne Versionen nutzen: `none`, `bury`, `beard_thin`, `beard_box` und `encapsulate`. Dörfer und Herrenhäuser sind `beard_thin`, wenn nichts anderes gesetzt ist, und alles andere ist `none`, solange es nicht genannt wird. Tempel lassen sich noch nicht nennen, weil sie sich erst beim Bauen selbst platzieren, es gibt also rechtzeitig nichts, woran das Gelände sich anpassen könnte.

### Dörfer aufsetzen

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| Einstellung         | Typ     | Standard | Was sie macht                                                                                                                                                                                                                                                               |
| ------------------- | ------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | boolean | `false`  | `true`: Ändert, wie Dörfer ihren Boden wählen und darauf sitzen: abgestufte Wege, aufgesetzte Gebäude, angeböschte Ringe und alles Weitere, was dieser Abschnitt beschreibt. Was es hinlegt, bleibt liegen. `false`: Dörfer wählen ihren Boden und sitzen darauf wie üblich |

**Was es legt, ist endgültig.** Es formt das Gelände schon beim Erzeugen der Welt um, alles, was es in einen Spielstand setzt, bleibt dort. Ein Dorf aus einem älteren Build wird von einem neueren weder erneut besucht noch ausgebessert. Zwei Welten aus demselben Seed, aber mit unterschiedlichen Mod-Versionen erzeugt, sehen deshalb nicht gleich aus, und die Dörfer einer Welt zeigen den Stand des Tages, an dem diese Chunks entstanden sind.

`terrainAdaptation` ändert, wie Dörfer ihren Boden wählen und darauf sitzen, sinngemäß davon übernommen, wie moderne Versionen ihre Strukturen aufsetzen, und dann weiterentwickelt. Ein Dorf wird nur auf einem Chunk gegründet, dessen Boden um höchstens zehn Blöcke schwankt, und nie näher als acht Chunks an einem anderen Dorf; Regionen, die keinen solchen Chunk hergeben, gründen gar nichts. Der Brunnen setzt sich auf den tiefsten Boden, den seine eigene Grundfläche berührt, und das ganze Dorf verschiebt sich mit ihm, sodass sich alles Übrige von dort aus einrichtet.

Wege werden beim Legen abgestuft: Die Oberfläche folgt über die Wegbreite dem tiefsten natürlichen Boden, Buckel werden abgetragen, Senken gefüllt, das Gefälle überschreitet nie einen Block pro Schritt, und kurze Schluchten werden mit Brettern überbrückt. Die Wegoberfläche richtet sich nach dem Boden, über den sie führt: Trampelpfade auf Erde, Sandstein auf Sand, gebrannter Ton in der Mesa, Kies auf Stein und auf Kies, Bretter über Wasser. Ein Wüstendorf bekommt so Sandsteinstraßen statt eines Feldwegs, und Wege verschwinden nicht mehr dort, wo der Boden kein Gras ist. Wo zwei Wege sich kreuzen, treffen sie sich auf der niedrigeren der beiden Höhen, denn nur eine Höhe, die beide erreichen können, lässt keine Stufe zwischen ihnen.

Jedes Gebäude sitzt einen Block über dem Weg, an dem es steht, abgelesen vom gelegten Weg oder vorhergesagt aus dem Boden, auf den der Weg abgestuft wird, wenn er noch nicht gebaut ist – so ruhen seine Türstufen auf der Wegoberfläche und seine Tür sitzt dahinter. Ein Gebäude, unter dem irgendwo mehr als zwei Blöcke aufgeschütteter Boden nötig wären, wird dort nicht gebaut: Es rutscht bis zu zwölf Blöcke am Weg entlang auf der Suche nach dem flachsten Sitz und fällt ganz weg, wenn es keinen findet – Dörfer auf zerklüftetem Boden fallen so lockerer aus, statt auf Sockeln zu stehen. Der Ring um ein Gebäude wird bergab aufgeschüttet und bergauf abgetragen, einen Block flacher noch einen Ring weiter außen.

Felder behalten Vanillas eigene Bodenhöhe. Laternenpfähle stehen auf der Höhe des Weges, den sie beleuchten, statt auf dem Seitenstreifen daneben, mit aufgefülltem Boden darunter, wo der Weg über dem Randstreifen liegt, und Vanillas eigene Fackelpfosten bleiben aus dem Grundriss heraus, weil diese sie ersetzen. Unter jedem Gebäude wird bis zur nächsten tragenden Fläche mit demselben Material aufgefüllt, auf dem es steht, Wände und Türöffnungen werden aus Hängen herausgeschnitten, Erde wird von Dächern gehoben, und jeder Baum, der in einer Struktur steht, wird ganz gefällt, seine Blätter gehen mit seinem Holz, während jedes Blatt, das noch zu einem stehenden Ast gehört, in Ruhe gelassen wird. Herrenhäuser und die verstreuten Bauwerke (Tempel, Hütten, Iglus) müssen dieselbe Anforderung an flachen Boden erfüllen, bevor sie gesetzt werden dürfen.

Es formt das Gelände selbst beim Entstehen um, eine Welt, die mit `true` generiert wurde, unterscheidet sich also von einer, die mit `false` generiert wurde – dieselbe Warnung, die moderne Versionen mitbringen –, und es ist `false`, solange ein Pack nicht darum bittet.

### Grundgestein

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockRetrogen": false,
    "flatBedrockRetrogenKey": "0000",
    "bedrockLayers": 1,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:stone",
    "flatBedrockFillers": ["-1=minecraft:netherrack", "1=minecraft:end_stone"],
    "flatBedrockDimensions": [0, -1],
    "flatBedrockDimensionsAreBlacklist": false,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomeTypes": ["MOUNTAIN"],
    "flatBedrockBiomesAreBlacklist": true
  }
}
```

| Einstellung                         | Typ                         | Standard                              | Was sie macht                                                                                                                                                                                                                                                              |
| ----------------------------------- | --------------------------- | ------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | boolean                     | `false`                               | `true`: Ersetzt das zerklüftete Grundgestein am Weltboden durch flache Schichten. Nur neue Chunks, solange `flatBedrockRetrogen` nicht `true` ist. `false`: Das Grundgestein bleibt zerklüftet                                                                             |
| `flatBedrockRetrogen`               | boolean                     | `false`                               | `true`: ebnet das Grundgestein auch in schon vorhandenen Chunks. Jeder Chunk wird einmal bearbeitet und merkt es sich, und es lässt sich nicht rückgängig machen: Das ursprüngliche Muster ist nirgends festgehalten. `false`: vorhandene Chunks behalten ihr Grundgestein |
| `flatBedrockRetrogenKey`            | Text                        | `0000`                                | Ändere ihn, damit jeder Chunk wieder zum Ebnen infrage kommt. Schon vorhandene Chunks werden nur mit `flatBedrockRetrogen` auf `true` angefasst                                                                                                                            |
| `bedrockLayers`                     | int                         | `1`                                   | Wie viele Schichten Grundgestein bleiben                                                                                                                                                                                                                                   |
| `flatBedrockRoof`                   | boolean                     | `false`                               | `true`: Ebnet auch die Grundgesteinsdecke, wo eine Dimension eine hat, etwa das Netherdach. `false`: Die Grundgesteinsdecke bleibt zerklüftet                                                                                                                              |
| `flatBedrockFiller`                 | Block                       | leer                                  | Was das weggenommene Grundgestein ersetzt. Leer wählt je Dimension: Stein, Netherrack, Endstein                                                                                                                                                                            |
| `flatBedrockFillers`                | Liste von `dimension=block` | die Standardwerte für Nether und Ende | Ein Füller je Dimension, der `flatBedrockFiller` für die genannten Dimensionen überschreibt                                                                                                                                                                                |
| `flatBedrockDimensions`             | Liste von int               | `0`, die Oberwelt                     | Die Dimensionen, in denen geebnet wird. Leer heißt jede                                                                                                                                                                                                                    |
| `flatBedrockDimensionsAreBlacklist` | boolean                     | `false`                               | `true`: Das Ebnen überspringt die genannten Dimensionen. `false`: Es gilt nur für sie                                                                                                                                                                                      |
| `flatBedrockBiomes`                 | Liste von Biomnamen         | keine                                 | Die Biome, in denen geebnet wird, nach lesbarem Namen, vollständigem Registrierungsnamen, nacktem Pfad oder `#`-Biom-Dictionary-Typ, unabhängig von Groß- und Kleinschreibung. Leer heißt jedes Biom                                                                       |
| `flatBedrockBiomeTypes`             | Liste von Dictionary-Typen  | keine                                 | Biome-Dictionary-Typen, in denen geebnet wird, neben `flatBedrockBiomes`. `OCEAN`, `RIVER`, `MOUNTAIN` und die übrigen                                                                                                                                                     |
| `flatBedrockBiomesAreBlacklist`     | boolean                     | `false`                               | `true`: Das Ebnen überspringt die genannten Biome. `false`: Es gilt nur für sie                                                                                                                                                                                            |

`flatBedrock` ersetzt die zerklüftete Schicht durch flache, pro Dimension und pro Biom, mit einem Füllblock deiner Wahl. `flatBedrockRetrogen` macht das auch mit Chunks, die es schon gibt. Es lässt sich nicht rückgängig machen, das ursprüngliche Muster wird nirgends festgehalten. `bedrockLayers` legt fest, wie viele Schichten bleiben, `flatBedrockRoof` macht auch die Decke, wo eine Dimension eine hat, und `flatBedrockFiller` ist das, was das weggenommene Grundgestein ersetzt, leer gelassen wird pro Dimension gewählt, und `flatBedrockFillers` nennt stattdessen einen pro Dimension. Welche Dimensionen und Biome es erreicht, bestimmen `flatBedrockDimensions`, `flatBedrockBiomes` und `flatBedrockBiomeTypes`, wobei `flatBedrockDimensionsAreBlacklist` und `flatBedrockBiomesAreBlacklist` diese Listen zu Ausschlüssen machen.

### Langsameres Ticken in der Ferne

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

Entities kosten einen Server mehr als alles andere, und die meisten sind weit von jedem Spieler entfernt. `slowDistantEntities` gibt einem Chunk ohne Spieler innerhalb von `slowDistance` Blöcken nur einen von `slowRate` Ticks, was darin ist, bewegt sich also weiterhin, schwebt, brennt und despawnt, nur langsamer. Nichts bleibt je ungetickt.

| Schlüssel             | Pflicht | Wert                                           | Standard              | Was er macht                                                                                                                                                     |
| --------------------- | ------- | ---------------------------------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | nein    | boolean                                        | `true`                | `true`: Es wird überhaupt etwas verlangsamt. `false`: Nichts wird verlangsamt                                                                                    |
| `slowedKinds`         | nein    | Liste von `items`, `experience`, `projectiles` | `{items, experience}` | Welche Arten weniger Ticks bekommen. Alles, was für sich selbst denkt, wird stattdessen immer verlangsamt und steht hier nicht. Maschinen werden nie verlangsamt |
| `slowDistance`        | nein    | int, ab 64                                     | `192`                 | Wie weit vom nächsten Spieler entfernt, bevor ein Chunk verlangsamt wird                                                                                         |
| `slowRate`            | nein    | int, 1 bis 20                                  | `4`                   | Einer von so vielen Ticks geht an einen verlangsamten Chunk. `1` verlangsamt nichts                                                                              |
| `neverSlowed`         | nein    | Liste von Entity-Namen                         | keine                 | Werden in Ruhe gelassen, egal wie weit weg                                                                                                                       |
| `slowRecheck`         | nein    | int, 1 bis 100                                 | `20`                  | Wie oft der Abstand zum nächsten Spieler neu bestimmt wird                                                                                                       |

Alles, was für sich selbst denkt – jeder Mob, jedes Tier, jeder Dorfbewohner und jeder Golem, aus welchem Mod auch immer – wird anders behandelt als der Rest und steht in `slowedKinds` überhaupt nicht. Es bekommt nie weniger Ticks, weil ein Spieler ihm beim Laufen zusehen kann. Stattdessen tickt es weiter jeden Tick und denkt seltener: Der Teil seines Verstands, der entscheidet, was als Nächstes zu tun ist, und der zugleich der teure Teil ist, wird nur einmal pro `slowRate` Ticks gefragt statt jeden dritten Tick. Es bewegt sich, fällt, ertrinkt, brennt und findet seinen Weg genau wie sonst und ändert nur seltener seine Meinung, solange niemand in der Nähe ist. Zu sehen ist davon nichts, kein Stocken und kein Aufholen, und was ein Spieler antrifft, ist wieder ganz es selbst, bevor es in Sicht kommt. Weil es nicht auffallen kann, ist es auch keine Wahl: Es passiert überall dort, wo das Verlangsamen überhaupt an ist.

Was weniger Ticks bekommt, altert trotzdem im normalen Tempo. Ein fallengelassener Gegenstand und eine Erfahrungskugel tragen jeweils ihren eigenen Zähler, der entscheidet, wann sie verschwinden, und an einem Tick, den ein verlangsamter Chunk nicht bekommt, wird dieser Zähler trotzdem weitergestellt. Ein Gegenstand liegt also weiterhin fünf Minuten am Boden und nicht zwanzig. Verringert wird nur, was es pro Tick tut, nie, wie lange es besteht.

Ein Chunk, den etwas absichtlich geladen hält, wird nie verlangsamt, egal wie weit weg er ist. Das sind die Chunks, die ein Chunkloader hält, und der ganze Sinn des Haltens ist, dass darin weiterläuft, was darin ist – eine Farm, die arbeitet, während ihr Besitzer woanders ist, läuft also in dem Tempo, für das sie gebaut wurde. Die Chunks um den Spawn einer Welt gehören nicht dazu, weil niemand um sie gebeten hat, sie werden also verlangsamt wie überall sonst.

Ein ganzer Chunk wird gemeinsam verlangsamt oder nicht, damit sich das, was darin ist, weiter richtig verhält: Gegenstände landen auf demselben Haufen, ein Mob folgt weiterhin dem neben ihm. Jeder Spieler zählt für sich, wer allein unterwegs ist, hat also überall ruhigen Raum um sich. Was geritten, benannt, gezähmt, angeleint, leuchtend, vom Despawnen ausgenommen, unter einem Effekt oder schon hinter einem Spieler her ist, wird in Ruhe gelassen, egal wie weit weg, und Maschinen ebenso. Es gilt für jede Welt, auch für die, die ein Mod hinzufügt.

### Chunk-Arbeit beobachten

*was jede gruppe macht*

Mit `worldgenDebug` auf `true` sagt alle hundert Runden eine Zeile, wofür die Welt ihre Chunk-Arbeit ausgibt: wie viele Chunks frisch gebaut wurden, wie viele nach dem Loslassen zurückgeholt werden mussten, wie viele davon von der Festplatte kamen statt aus der Warteschlange, die noch aufs Schreiben wartet, wie viele Regionsdateien geöffnet und wie oft sie alle auf einmal geschlossen wurden, und die höchste Zahl gehaltener Chunks und ausstehender Schreibvorgänge zu irgendeinem Zeitpunkt. Sie ist dafür geschrieben, herauszufinden, ob das Erzeugen von Land Zeit in der Generierung oder im Zurückholen desselben Bodens kostet – es lohnt sich also, sie vor einer großen Vorgenerierung auf `true` zu setzen und danach wieder auf `false`.

Drei weitere Zeilen folgen darauf: eine fürs Zurückschreiben der Chunks auf den Datenträger, eine fürs Beleuchten und eine, die den Bau des Landes selbst aufteilt in den Boden, die Ausschmückung, die das Spiel darauflegt, und die Ausschmückung, die jeder Mod darauflegt, die schlimmsten fünf namentlich. Eine langsame Welt lässt sich dann als vier getrennte Kosten lesen statt als eine, und der verantwortliche Mod ist benannt statt geraten.

### Land im Voraus bauen

*was jede gruppe macht*

Groß genug für einen eigenen Abschnitt, siehe [Vorgenerierung](07-generating-the-world.md#vorgenerierung).

### Blöcke, die auf ihren Zug warten

*was jede gruppe macht*

Wasser, das sich ausbreitet, Lava, die abkühlt, und Feldfrüchte, die wachsen, sind alle Blöcke, die eine Weile warten, bevor sie etwas tun, und das Spiel hält jeden einzelnen davon in einem einzigen Haufen. Jedes Mal, wenn ein Chunk geschrieben wird, läuft es diesen ganzen Haufen von vorn bis hinten ab und sucht die wenigen, die zu ihm gehören – je mehr davon eine Welt hat, desto langsamer wird also jeder Schreibvorgang, ob der geschriebene Chunk überhaupt welche hat oder nicht. Sie werden jetzt danach sortiert, in welchem Chunk sie sitzen, und die Sortierung wird verworfen und neu gemacht, sobald sich der Haufen ändert oder die Runde weitergeht, sodass ein Schreibvorgang nur die Handvoll um sich herum ansieht.

### Wachsender Platz für die Blöcke in einem Chunk

*was jede gruppe macht*

Ein Chunk wird in Scheiben gehalten, und jede Scheibe hält eine Liste der Blockarten in ihr, anfangs mit Platz für sechzehn. Über sechzehn hinaus heißt: eine größere Liste anlegen und jeden der viertausend Blöcke der Scheibe hinüberkopieren, und dann noch einmal bei zweiunddreißig und noch einmal bei vierundsechzig. Boden mit ein paar Sorten Stein und Erz darin überschreitet alle diese Grenzen, es wird also viermal gemacht, für ein bisschen Platz. Jetzt wird beim ersten Überlaufen direkt auf die größte dieser Größen gegangen, was ein Kopieren statt vier ist und ein paar Kilobyte pro Scheibe kostet, die ohnehin binnen Momenten gebraucht werden.

### Chunks fürs Schreiben vorbereiten

*was jede gruppe macht*

Bevor ein Chunk geschrieben werden kann, wird er in die Form gebracht, die auf die Festplatte geht, und dabei wird jeder seiner Blöcke durchlaufen und jeder einzeln in einer Tabelle nach Namen nachgeschlagen. Boden kommt in langen Läufen desselben Materials, dasselbe Nachschlagen passiert also tausendfach für denselben Stein – und die Antwort des letzten wird jetzt einfach behalten und wiederverwendet, wenn der nächste Block derselbe ist. Das lässt sich nicht abschalten, weil es nichts abzuwägen gibt: Die Antwort ist so oder so dieselbe.

### Chunks hinausschreiben

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| Einstellung        | Typ         | Standard | Was sie macht                                                                                                                                                                                                                     |
| ------------------ | ----------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hurryWritesAbove` | int, Chunks | `100`    | Wie viele fertige Chunks auf das Schreiben warten dürfen, bevor der Schreiber aufhört, nach jedem eine Hundertstelsekunde zu ruhen, und einfach so schnell schreibt, wie er kann. `0` lässt ihn immer ruhen, wie das Spiel es tut |

Das Spiel schreibt fertige Chunks auf einem eigenen Thread, einen nach dem anderen, und ruht nach jedem eine hundertstel Sekunde. Das hält es bei etwa hundert Chunks pro Sekunde, egal wie schnell die Festplatte ist, was beim Spielen reichlich und beim Bau von Land in großen Mengen bei Weitem nicht genug ist – die ungeschriebenen Chunks stapeln sich stattdessen im Speicher. `hurryWritesAbove` sagt, wie viele warten dürfen, bevor es aufhört zu ruhen und einfach so schnell schreibt, wie es kann. `100` ist der Standard und trifft den Punkt, an dem das Spiel selbst die Generierung zu bremsen beginnt; `0` lässt es immer ruhen, so wie das Spiel es tut. Solange die Zahl der Wartenden klein ist, ändert sich nichts, und das ist jeder gewöhnliche Moment des Spielens.

Jedes Mal, wenn das Aufräumen läuft, wird dafür eine Zeile geschrieben, während es passiert: welcher Sammler lief, wie lange er brauchte, was vorher und nachher gehalten wurde und wie viel Platz das Spiel zu diesem Zeitpunkt hatte. Ändert sich dieser Platz, wird das gesagt, denn der wachsende Platz ist selbst die Ursache der längsten dieser Pausen: Ein Spiel, das mit weniger Platz startet, als es am Ende braucht, hält an, um ihn zu vergrößern, immer wieder, in Momenten, die nichts mit dem zu tun haben, was es gerade tut. Es mit so viel Platz zu starten, wie es haben darf, vermeidet das vollständig.

Eine letzte Zeile sagt, wie viel Arbeitsabfall seit dem letzten Blick weggeworfen wurde, wie lange das Aufräumen davon dauerte und wie viele Durchgänge das waren, und wie viel des erlaubten Platzes das Spiel gerade hält. Land zu bauen wirft naturgemäß eine Menge weg, weil jeder Chunk vor dem Schreiben in frische Listen umgewandelt wird, und dieses Aufräumen passiert zwischen den Runden statt während ihnen, es zeigt sich also als Hänger und nicht als Zeit in einer der Zahlen oben.

### Spawn-Chunks

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| Einstellung        | Typ                          | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------ | ---------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | int , Blöcke                 | `128`    | Wie weit vom Spawnpunkt einer Welt, in Blöcken, Chunks geladen gehalten werden, ob jemand da ist oder nicht. B Blöcke halten `r = (B + 8) / 16` Chunks in jede Richtung um den Spawn-Chunk, insgesamt `(2r+1)²`, und beim Start bereitet die Welt `(2r+9)²` Chunks darum herum vor. `128` ist, was das Spiel tut, mit 289 gehaltenen und 625 vorbereiteten Chunks, und `0` hält und bereitet gar keine vor |
| `spawnChunkRadii`  | Liste von `dimension=blöcke` | keine    | Ein Radius für einzelne Dimensionen, der `spawnChunkRadius` für die genannten Dimensionen überschreibt                                                                                                                                                                                                                                                                                                     |

Das Spiel hält die Chunks um den Spawnpunkt einer Welt geladen, ob jemand da ist oder nicht, damit Mods irgendwo etwas haben, das immer tickt. Das sind 128 Blöcke in jede Richtung, etwa 289 Chunks, und im Spiel lässt sich das nicht einstellen. `spawnChunkRadius` setzt diese Entfernung. `128` ist das, was das Spiel macht, und der Standard, eine kleinere Zahl hält einen kleineren Anker, und `0` hält gar keine, der Spawnbereich entlädt also wie überall sonst. `spawnChunkRadii` setzt einen Radius für einzelne Dimensionen, geschrieben als `dimension=blöcke`, einer pro Zeile, und überschreibt `spawnChunkRadius` für die genannten Dimensionen.

Nur eine Dimension, die dafür registriert wurde, ihren Spawn zu halten, hält einen, und das ist im Spiel selbst allein die Oberwelt – der Nether und das Ende hielten nie einen, das dafür zu setzen ändert also nichts. Eine Dimension, die ein Mod hinzufügt, hält nur dann einen, wenn dieser Mod darum gebeten hat, und ein Mod, der das getan hat, schleppt oft weitere 289 Chunks mit, die ein Pack nie wollte. Ob eine Welt überhaupt geladen bleibt, ist eine andere Sache, die das hier nicht berührt: Eine Dimension, die ein Mod als dauerhaft geladen markiert hat, bleibt auch bei `0` geladen, sie hält nur keine Chunks mehr. Die meisten Mods, die den Spawn als Anker nutzen, wollen dort irgendetwas haben und keine 289 Chunks davon, eine kleine Zahl hält sie also meist am Laufen, während eine `0` das nicht tut.

### Void-Welt

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformSize": 5,
    "voidPlatformHeight": 64,
    "voidWorldDimensions": [0],
    "voidWorldDimensionsAreBlacklist": false
  }
}
```

| Einstellung                       | Typ           | Standard          | Was sie macht                                                                                                                                                                                           |
| --------------------------------- | ------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | boolean       | `false`           | `true`: Generiert eine leere Welt mit einer Plattform am Spawnpunkt und hält Mobs, Tiere, Strukturen und alles ab, was ein Mod dort sonst generieren würde. `false`: Die Welt wird wie üblich generiert |
| `voidPlatformBlock`               | Block         | `minecraft:stone` | Woraus die Plattform besteht                                                                                                                                                                            |
| `voidPlatformSize`                | int , Blöcke  | `9`               | Wie breit die Plattform ist, auf eine ungerade Zahl abgerundet, damit sie mittig auf dem Spawn sitzt                                                                                                    |
| `voidPlatformHeight`              | int           | `64`              | Wie hoch über dem Weltboden die Plattform sitzt                                                                                                                                                         |
| `voidWorldDimensions`             | Liste von int | `0`, die Oberwelt | Welche Dimensionen geleert werden. Nur die Oberwelt bekommt eine Plattform                                                                                                                              |
| `voidWorldDimensionsAreBlacklist` | boolean       | `false`           | `true`: die genannten Dimensionen sind die, die in Ruhe gelassen werden. `false`: nur die genannten Dimensionen sind betroffen                                                                          |

`voidWorld` generiert eine leere Welt mit einer Plattform am Spawnpunkt und unterbindet Mobs, Tiere, Strukturen und alles, was ein Mod dort sonst generieren würde. Block, Größe und Höhe der Plattform sind `voidPlatformBlock`, `voidPlatformSize` und `voidPlatformHeight`; die Größe wird auf eine ungerade Blockzahl abgerundet, damit die Plattform mittig auf dem Spawn sitzt. `voidWorldDimensions` wählt, welche Welten geleert werden, standardmäßig allein die Oberwelt, und `voidWorldDimensionsAreBlacklist` macht aus dieser Liste die, die in Ruhe gelassen werden. Der Nether und das Ende werden genauso geleert wie die Oberwelt, ob es die sind, die diese Version baut, oder solche, die ein Mod an ihre Stelle gesetzt hat. Nur die Oberwelt bekommt eine Plattform, einen Weg in einen geleerten Nether oder ein geleertes Ende liefert ein Pack also selbst. Ein geleertes Ende hat außerdem keinen Drachen, keine Kristalle und keinen Grundgestein-Brunnen, weil der Kampf, der sie baut, nie beginnt.

### Der Drache

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Einstellung   | Typ     | Standard | Was sie macht                                                                                                                                                                                                                                                  |
| ------------- | ------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | boolean | `true`   | `true`: Das Ganze findet überhaupt statt: der Drache, seine Leiste, die Kristalle, der Brunnen, auf dem er steht, und das Wiederbeleben, das ein Spieler mit Enderkristallen starten würde. Gehört zur Gruppe `structures`. `false`: Nichts davon findet statt |

`dragonFight` gehört zur Gruppe `structures` und entscheidet, ob das Ganze überhaupt stattfindet: der Drache, seine Leiste, die Kristalle, der Brunnen, auf dem er steht, und das Wiederbeleben, das ein Spieler mit Enderkristallen starten würde. Ein geleertes Ende lässt ihn weg, solange ein Pack nicht darum bittet, und ein gewöhnliches Ende hat ihn, solange ein Pack nicht etwas anderes sagt – `dragonFight` lohnt sich also in beide Richtungen.

### Gelände

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldType": "biomesop",
    "worldTypeExceptions": ["flat", "debug_all_block_states"],
    "worldSeed": "Hollow Ridge",
    "generatorOptions": "3;minecraft:bedrock,59*minecraft:stone,3*minecraft:dirt,minecraft:grass;1",
    "terrainWorldTypes": ["default", "customized"],
    "terrainWorldTypesAreBlacklist": false
  }
}
```

| Einstellung                     | Typ                 | Standard                         | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------------------- | ------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldType`                     | Text                | leer                             | Der Welttyp, mit dem jede neue Welt gemacht wird, was auf dem Erstellungsbildschirm auch gewählt wurde: `default`, `largebiomes`, `amplified`, `customized` oder einer, den ein Mod hinzufügt. Ein dedizierter Server schreibt ihn vor dem Laden der Welten als `level-type` in die `server.properties`, außer `level-type` nennt schon einen der `worldTypeExceptions`. Leer überlässt die Wahl dem, der die Welt macht |
| `worldTypeExceptions`           | Liste von Welttypen | `flat`, `debug_all_block_states` | Die Wahlen, die `worldType` stehen lässt                                                                                                                                                                                                                                                                                                                                                                                 |
| `worldSeed`                     | Text                | leer                             | Der Seed, mit dem jede neue Welt gemacht wird, so geschrieben, wie er getippt würde: eine Zahl wird genommen, wie sie ist, alles andere wird in eine verwandelt, wie das Spiel es tut. Ein dedizierter Server schreibt ihn vor dem Laden der Welten als `level-seed` in die `server.properties`                                                                                                                          |
| `terrainWorldTypes`             | Liste von Welttypen | keine                            | Welchen Welttypen die Geländeeinstellungen überhaupt gegeben werden. Leer heißt jedem                                                                                                                                                                                                                                                                                                                                    |
| `terrainWorldTypesAreBlacklist` | boolean             | `false`                          | `true`: Die genannten Welttypen sind die, die in Ruhe gelassen werden. `false`: Es gilt nur für die genannten Welttypen                                                                                                                                                                                                                                                                                                  |

`worldType` entscheidet, welche Art Welt eine neue Welt ist, ganz gleich, was im Bildschirm beim Erstellen ausgewählt wurde: `default`, `largebiomes`, `amplified`, `customized` oder ein Typ, den ein Mod hinzufügt, etwa `biomesop` oder `realistic`. Ein Pack, das um einen Welttyp herum gebaut ist, nennt ihn hier, und jede neue Welt wird so gebaut. Leer, der Standard, überlässt die Wahl dem, der die Welt erstellt. Eine Welt, die es schon gibt, behält den Typ, mit dem sie gebaut wurde, und ein Name, den niemand bereitstellt, wird ins Log geschrieben und ignoriert. `worldTypeExceptions` nennt die Auswahlen, die stehen bleiben, zunächst Superflach und die Debug-Welt, denn ein Pack, das einen Welttyp will, will jemandem beim Testen selten Superflach wegnehmen; und wer eine Welt erstellt, erfährt im Chat, sobald er drin ist, dass das Pack den Typ gewählt hat. Diese Meldung entscheidet die Config-Datei über `tellWorldType`, nicht ein Pack, wer spielt, kann sie also für sich abschalten, und kein Pack kann sie wieder einschalten. Einstellungen, mit denen die Welt erstellt wurde, fallen beim Wechsel des Typs weg, weil sie für den gewählten Typ geschrieben waren.

`worldSeed` entscheidet, mit welchem Seed jede neue Welt gebaut wird, ganz gleich, was im Erstellungsbildschirm eingetippt wurde. Er wird genauso geschrieben, wie er dort getippt würde: Eine Zahl wird genommen, wie sie ist, alles andere wird so in eine Zahl verwandelt, wie das Spiel ein Wort in eine verwandelt – `Hollow Ridge` und `-4172144997902289642` sind also beide erlaubt und ergeben beide immer dieselbe Welt. Leer, der Standard, überlässt die Wahl dem, der die Welt erstellt. Eine Welt, die es schon gibt, behält den Seed, mit dem sie gebaut wurde, das hier entscheidet also immer nur, was eine neue bekommt. Ein Pack, das um eine Karte herum gebaut ist, nennt hier ihren Seed, und jede Welt, die mit diesem Pack erstellt wird, ist diese Karte.

`generatorOptions` formt die Oberwelt selbst – Meereshöhe, Lavaozeane und jedes Geländerauschen –, im selben Format, das der Welttyp `customized` schreibt. Es wird auf eine Welt beim Erstellen angewendet und nie danach, eine Welt, die es schon gibt, bleibt also genau, wie sie war. Eine Welt, die schon eigene Optionen trägt, behält sie, und das Log nennt den Text, der genutzt wurde. Ein dedizierter Server schreibt sie vor dem Laden der Welten als `generator-settings` in die `server.properties`.

Ein Welttyp, der eigene Einstellungen trägt und nie in die der Welt sieht, wie es der realistische Welttyp von Quark tut, bekommt die Einstellungen des Packs in seine eigenen eingemischt, die Form, für die er gebaut wurde, bleibt also erhalten, solange ein Pack nicht um etwas anderes bittet.

`terrainWorldTypes` nennt die Welttypen, an die die Einstellungen überhaupt weitergegeben werden – `default`, `customized`, `biomesop`, `realistic` und so weiter –, und `terrainWorldTypesAreBlacklist` macht daraus die Liste derer, die in Ruhe gelassen werden. Leer, der Standard, heißt jeder Welttyp. Ein Pack, das die gewöhnliche Welt formt, aber den Welttyp eines Mods genau so lassen will, wie dieser Mod ihn gemacht hat, nennt ihn hier und ist fertig: Es wird nichts eingemischt, nichts weitergereicht, und der eigene Anpassungsbildschirm des Mods bleibt offen. Die Namen werden mit dem Welttyp abgeglichen, mit dem eine Welt gebaut wurde, einen zu nennen, den es hier nicht gibt, passt also einfach nie und kostet nichts.

Alles Folgende über Biomes O' Plenty passiert nur, wenn dieser Mod installiert ist, denn die Arbeit erledigt Kompatibilitätscode, der nur bei seiner Anwesenheit geladen wird. Ohne ihn gibt es keinen Welttyp `biomesop` zur Auswahl, und ein Pack, das einen nennt, bleibt bei dem Welttyp, mit dem die Welt tatsächlich gebaut wurde.

Auf einer Biomes-O'-Plenty-Welt werden dieselben Einstellungen in die Wörter übersetzt, die dieser Mod liest, ein Pack braucht also keine zweite Fassung davon. `biomeSize` wird zu einer seiner fünf Größen, die Einstellungen für Rauschen und Skalierung gehen unverändert durch, und was er nie liest, bleibt weg, mit einer Zeile im Log, die es sagt. Dieser Mod liest weit weniger als der Welttyp `customized` und liest Meereshöhe, Höhlen, Seen und die Strukturschalter überhaupt nie aus seinen Einstellungen, die werden ihm also direkt übergeben, und ein Pack setzt sie genauso wie für jede andere Welt.

Zwei Dinge entscheidet er selbst. Flüsse kommen aus seinen eigenen Schichten und haben keine Einstellung, `riverSize` bedeutet dort also nichts. Und wo Ozeane, Gebirge und Regionen tatsächlich liegen, sind ebenfalls seine Schichten, erreichbar nur über `landScheme`, `tempScheme`, `rainScheme` und `biomeSize` – ein Pack formt diese Welt also in den Begriffen dieses Mods statt in denen des Welttyps `customized`. Eine Welt aus einem einzigen Biom kann ein Pack trotzdem bauen: Blockiere jedes Biom und nenne das gewünschte als `default` der Vorlage, was auf seinem Welttyp genauso funktioniert wie auf jedem anderen.

Alles andere, was ein Pack tut – Biome und Erze blockieren, Blöcke ersetzen, flaches Grundgestein, Strukturplatzierung, die eigene Weltgenerierung –, lief nie über diesen Text und funktioniert auf jedem Welttyp gleich.

#### Die generatorOptions-Schlüssel

*jeder Schlüssel mit seinem Standard*

`generatorOptions` ist für die Oberwelt ein JSON-Objekt, das als maskierter Text geschrieben wird. Ein Schlüssel, den es weglässt, behält den hier genannten Standard. Es gilt für den Geländetyp `overworld` einer Dimension und für den Welttyp `customized`; eine Superflach-Vorlage behält ihr eigenes Format, das diese Tabelle nicht abdeckt.

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

Dieselben Schlüssel als einfaches JSON geschrieben, jeder mit seinem Standardwert:

```json
{
  "coordinateScale": 684.412,
  "heightScale": 684.412,
  "upperLimitScale": 512.0,
  "lowerLimitScale": 512.0,
  "depthNoiseScaleX": 200.0,
  "depthNoiseScaleZ": 200.0,
  "depthNoiseScaleExponent": 0.5,
  "mainNoiseScaleX": 80.0,
  "mainNoiseScaleY": 160.0,
  "mainNoiseScaleZ": 80.0,
  "baseSize": 8.5,
  "stretchY": 12.0,
  "seaLevel": 63,
  "useLavaOceans": false,
  "oceanFluid": "",
  "useWaterLakes": true,
  "waterLakeChance": 4,
  "useLavaLakes": true,
  "lavaLakeChance": 80,
  "useCaves": true,
  "useRavines": true,
  "useDungeons": true,
  "dungeonChance": 8,
  "useStrongholds": true,
  "useVillages": true,
  "useMineShafts": true,
  "useTemples": true,
  "useMonuments": true,
  "useMansions": true,
  "biomeDepthWeight": 1.0,
  "biomeDepthOffset": 0.0,
  "biomeScaleWeight": 1.0,
  "biomeScaleOffset": 0.0,
  "fixedBiome": -1,
  "biomeSize": 4,
  "riverSize": 4,
  "dirtSize": 33,
  "dirtCount": 10,
  "dirtMinHeight": 0,
  "dirtMaxHeight": 256,
  "gravelSize": 33,
  "gravelCount": 8,
  "gravelMinHeight": 0,
  "gravelMaxHeight": 256,
  "graniteSize": 33,
  "graniteCount": 10,
  "graniteMinHeight": 0,
  "graniteMaxHeight": 80,
  "dioriteSize": 33,
  "dioriteCount": 10,
  "dioriteMinHeight": 0,
  "dioriteMaxHeight": 80,
  "andesiteSize": 33,
  "andesiteCount": 10,
  "andesiteMinHeight": 0,
  "andesiteMaxHeight": 80,
  "coalSize": 17,
  "coalCount": 20,
  "coalMinHeight": 0,
  "coalMaxHeight": 128,
  "ironSize": 9,
  "ironCount": 20,
  "ironMinHeight": 0,
  "ironMaxHeight": 64,
  "goldSize": 9,
  "goldCount": 2,
  "goldMinHeight": 0,
  "goldMaxHeight": 32,
  "redstoneSize": 8,
  "redstoneCount": 8,
  "redstoneMinHeight": 0,
  "redstoneMaxHeight": 16,
  "diamondSize": 8,
  "diamondCount": 1,
  "diamondMinHeight": 0,
  "diamondMaxHeight": 16,
  "lapisSize": 7,
  "lapisCount": 1,
  "lapisCenterHeight": 16,
  "lapisSpread": 16
}
```

| Schlüssel                 | Typ     | Standard  | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------------- | ------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `coordinateScale`         | float   | `684.412` | Horizontale Skalierung des Haupt-Geländerauschens                                                                                                                                                                                                                                                                                                                                                                                      |
| `heightScale`             | float   | `684.412` | Vertikale Skalierung des Haupt-Geländerauschens                                                                                                                                                                                                                                                                                                                                                                                        |
| `upperLimitScale`         | float   | `512.0`   | Skalierung des Rauschens, das das Gelände nach oben begrenzt                                                                                                                                                                                                                                                                                                                                                                           |
| `lowerLimitScale`         | float   | `512.0`   | Skalierung des Rauschens, das das Gelände nach unten begrenzt                                                                                                                                                                                                                                                                                                                                                                          |
| `depthNoiseScaleX`        | float   | `200.0`   | Skalierung des Tiefenrauschens entlang x                                                                                                                                                                                                                                                                                                                                                                                               |
| `depthNoiseScaleZ`        | float   | `200.0`   | Skalierung des Tiefenrauschens entlang z                                                                                                                                                                                                                                                                                                                                                                                               |
| `depthNoiseScaleExponent` | float   | `0.5`     | Ohne Wirkung: Das Tiefenrauschen des Spiels ignoriert ihn, eine Änderung bewirkt also nichts. Bleibt erhalten, damit ein angepasster Weltstring, der ihn enthält, so gelesen wird, wie er geschrieben ist                                                                                                                                                                                                                              |
| `mainNoiseScaleX`         | float   | `80.0`    | Wie weit das Hauptrauschen entlang x gestreckt wird                                                                                                                                                                                                                                                                                                                                                                                    |
| `mainNoiseScaleY`         | float   | `160.0`   | Wie weit das Hauptrauschen entlang y gestreckt wird                                                                                                                                                                                                                                                                                                                                                                                    |
| `mainNoiseScaleZ`         | float   | `80.0`    | Wie weit das Hauptrauschen entlang z gestreckt wird                                                                                                                                                                                                                                                                                                                                                                                    |
| `baseSize`                | float   | `8.5`     | Grundhöhe des Geländes                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `stretchY`                | float   | `12.0`    | Wie weit das Gelände senkrecht gestreckt wird                                                                                                                                                                                                                                                                                                                                                                                          |
| `seaLevel`                | int     | `63`      | Die Y-Höhe, bis zu der die Ozeane gefüllt sind                                                                                                                                                                                                                                                                                                                                                                                         |
| `useLavaOceans`           | boolean | `false`   | `true`: Füllt die Ozeane mit Lava statt Wasser. `false`: Die Ozeane füllen sich mit Wasser                                                                                                                                                                                                                                                                                                                                             |
| `oceanFluid`              | String  | leer      | Die Flüssigkeit, aus der Ozeane, Flüsse und die Füllung unter dem Meeresspiegel bestehen: jede Flüssigkeits-ID, etwa `minecraft:lava` oder eine Pack-Flüssigkeit wie `mypack:molten_ruby`; sie braucht einen Flüssigkeitsblock. Leer bedeutet Wasser, oder Lava, wenn `useLavaOceans` wahr ist; dieser Schlüssel hat Vorrang vor `useLavaOceans`. Eine nicht geladene Flüssigkeit wird protokolliert, dann entscheidet `useLavaOceans` |
| `useWaterLakes`           | boolean | `true`    | `true`: Wasserseen generieren. `false`: Sie generieren nicht                                                                                                                                                                                                                                                                                                                                                                           |
| `waterLakeChance`         | int     | `4`       | Chance für Wasserseen, eins zu so vielen; höher ist seltener                                                                                                                                                                                                                                                                                                                                                                           |
| `useLavaLakes`            | boolean | `true`    | `true`: Lavaseen generieren. `false`: Sie generieren nicht                                                                                                                                                                                                                                                                                                                                                                             |
| `lavaLakeChance`          | int     | `80`      | Chance für Lavaseen, eins zu so vielen; höher ist seltener                                                                                                                                                                                                                                                                                                                                                                             |
| `useCaves`                | boolean | `true`    | `true`: Höhlen generieren. `false`: Sie generieren nicht                                                                                                                                                                                                                                                                                                                                                                               |
| `useRavines`              | boolean | `true`    | `true`: Schluchten generieren. `false`: Sie generieren nicht                                                                                                                                                                                                                                                                                                                                                                           |
| `useDungeons`             | boolean | `true`    | `true`: Verliese generieren. `false`: Sie generieren nicht                                                                                                                                                                                                                                                                                                                                                                             |
| `dungeonChance`           | int     | `8`       | Verlies-Versuche pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                             |
| `useStrongholds`          | boolean | `true`    | `true`: Festungen generieren. `false`: Sie generieren nicht                                                                                                                                                                                                                                                                                                                                                                            |
| `useVillages`             | boolean | `true`    | `true`: Dörfer generieren. `false`: Sie generieren nicht                                                                                                                                                                                                                                                                                                                                                                               |
| `useMineShafts`           | boolean | `true`    | `true`: Minenschächte generieren. `false`: Sie generieren nicht                                                                                                                                                                                                                                                                                                                                                                        |
| `useTemples`              | boolean | `true`    | `true`: Tempel, Iglus und Hexenhütten generieren. `false`: Sie generieren nicht                                                                                                                                                                                                                                                                                                                                                        |
| `useMonuments`            | boolean | `true`    | `true`: Ozeanmonumente generieren. `false`: Sie generieren nicht                                                                                                                                                                                                                                                                                                                                                                       |
| `useMansions`             | boolean | `true`    | `true`: Waldanwesen generieren. `false`: Sie generieren nicht                                                                                                                                                                                                                                                                                                                                                                          |
| `biomeDepthWeight`        | float   | `1.0`     | Gewicht der eigenen Grundhöhe jedes Bioms                                                                                                                                                                                                                                                                                                                                                                                              |
| `biomeDepthOffset`        | float   | `0.0`     | Versatz, der zur Grundhöhe jedes Bioms addiert wird                                                                                                                                                                                                                                                                                                                                                                                    |
| `biomeScaleWeight`        | float   | `1.0`     | Gewicht der eigenen Höhenvarianz jedes Bioms                                                                                                                                                                                                                                                                                                                                                                                           |
| `biomeScaleOffset`        | float   | `0.0`     | Versatz, der zur Höhenvarianz jedes Bioms addiert wird                                                                                                                                                                                                                                                                                                                                                                                 |
| `fixedBiome`              | int     | `-1`      | Die numerische Biom-ID, die jede Spalte bekommt; -1 heißt keine                                                                                                                                                                                                                                                                                                                                                                        |
| `biomeSize`               | int     | `4`       | Biomgröße in Zoomstufen, normal 4 und bei großen Biomen 6                                                                                                                                                                                                                                                                                                                                                                              |
| `riverSize`               | int     | `4`       | Flussgröße in Zoomstufen                                                                                                                                                                                                                                                                                                                                                                                                               |
| `dirtSize`                | int     | `33`      | Erde: Aderngröße in Blöcken                                                                                                                                                                                                                                                                                                                                                                                                            |
| `dirtCount`               | int     | `10`      | Erde: Adern pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `dirtMinHeight`           | int     | `0`       | Erde: unterste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `dirtMaxHeight`           | int     | `256`     | Erde: oberste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `gravelSize`              | int     | `33`      | Kies: Aderngröße in Blöcken                                                                                                                                                                                                                                                                                                                                                                                                            |
| `gravelCount`             | int     | `8`       | Kies: Adern pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `gravelMinHeight`         | int     | `0`       | Kies: unterste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `gravelMaxHeight`         | int     | `256`     | Kies: oberste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `graniteSize`             | int     | `33`      | Granit: Aderngröße in Blöcken                                                                                                                                                                                                                                                                                                                                                                                                          |
| `graniteCount`            | int     | `10`      | Granit: Adern pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                                |
| `graniteMinHeight`        | int     | `0`       | Granit: unterste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                |
| `graniteMaxHeight`        | int     | `80`      | Granit: oberste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `dioriteSize`             | int     | `33`      | Diorit: Aderngröße in Blöcken                                                                                                                                                                                                                                                                                                                                                                                                          |
| `dioriteCount`            | int     | `10`      | Diorit: Adern pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                                |
| `dioriteMinHeight`        | int     | `0`       | Diorit: unterste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                |
| `dioriteMaxHeight`        | int     | `80`      | Diorit: oberste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `andesiteSize`            | int     | `33`      | Andesit: Aderngröße in Blöcken                                                                                                                                                                                                                                                                                                                                                                                                         |
| `andesiteCount`           | int     | `10`      | Andesit: Adern pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                               |
| `andesiteMinHeight`       | int     | `0`       | Andesit: unterste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                               |
| `andesiteMaxHeight`       | int     | `80`      | Andesit: oberste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                |
| `coalSize`                | int     | `17`      | Kohle: Aderngröße in Blöcken                                                                                                                                                                                                                                                                                                                                                                                                           |
| `coalCount`               | int     | `20`      | Kohle: Adern pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `coalMinHeight`           | int     | `0`       | Kohle: unterste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `coalMaxHeight`           | int     | `128`     | Kohle: oberste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `ironSize`                | int     | `9`       | Eisen: Aderngröße in Blöcken                                                                                                                                                                                                                                                                                                                                                                                                           |
| `ironCount`               | int     | `20`      | Eisen: Adern pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `ironMinHeight`           | int     | `0`       | Eisen: unterste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `ironMaxHeight`           | int     | `64`      | Eisen: oberste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `goldSize`                | int     | `9`       | Gold: Aderngröße in Blöcken                                                                                                                                                                                                                                                                                                                                                                                                            |
| `goldCount`               | int     | `2`       | Gold: Adern pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `goldMinHeight`           | int     | `0`       | Gold: unterste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `goldMaxHeight`           | int     | `32`      | Gold: oberste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `redstoneSize`            | int     | `8`       | Redstone: Aderngröße in Blöcken                                                                                                                                                                                                                                                                                                                                                                                                        |
| `redstoneCount`           | int     | `8`       | Redstone: Adern pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                              |
| `redstoneMinHeight`       | int     | `0`       | Redstone: unterste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                              |
| `redstoneMaxHeight`       | int     | `16`      | Redstone: oberste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                               |
| `diamondSize`             | int     | `8`       | Diamant: Aderngröße in Blöcken                                                                                                                                                                                                                                                                                                                                                                                                         |
| `diamondCount`            | int     | `1`       | Diamant: Adern pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                               |
| `diamondMinHeight`        | int     | `0`       | Diamant: unterste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                               |
| `diamondMaxHeight`        | int     | `16`      | Diamant: oberste Y-Höhe                                                                                                                                                                                                                                                                                                                                                                                                                |
| `lapisSize`               | int     | `7`       | Lapis: Aderngröße in Blöcken                                                                                                                                                                                                                                                                                                                                                                                                           |
| `lapisCount`              | int     | `1`       | Lapis: Adern pro Chunk                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `lapisCenterHeight`       | int     | `16`      | Die Y-Höhe, um die Lapis-Adern zentriert liegen                                                                                                                                                                                                                                                                                                                                                                                        |
| `lapisSpread`             | int     | `16`      | Wie weit die Lapis-Adern über und unter der Mitte streuen                                                                                                                                                                                                                                                                                                                                                                              |

### Server

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGameMode": "creative",
    "worldDifficulty": ["normal", "-1=hard"],
    "worldLanCommands": false,
    "worldForceGameMode": true,
    "worldPvp": false,
    "worldFlight": true,
    "worldSpawnProtection": 0,
    "worldNether": false,
    "worldCommandBlocks": true,
    "worldIdleTimeout": 30,
    "worldMotd": "Ruby World",
    "worldMaxSize": 10000,
    "worldStructures": true,
    "worldSpawnMonsters": true,
    "worldSpawnAnimals": true,
    "worldSpawnNpcs": false,
    "worldViewDistance": 12,
    "worldBuildHeight": 256
  }
}
```

`control.server` entscheidet diese Gruppe: die Zeilen der `server.properties`, die ein Pack setzen darf, dazu Spielmodus, Schwierigkeitsgrad und Befehle in einer im LAN geöffneten Welt. Auf einem dedizierten Server wird jeder Wert, den ein Pack hier setzt, beim Start in die `server.properties` geschrieben, sodass die Datei zeigt, was gilt, und was der Server schon gelesen hat, wird ihm zusätzlich direkt gesetzt. Eine Einzelspielerwelt übernimmt, was es auf einem integrierten Server gibt, wie es in jeder Zeile steht. Leer, bei Zahlen `-1`, lässt den Wert des Servers stehen, und mit `control.server` auf `off` bleibt jede Zeile, wie der Server sie hat.

| Einstellung            | Typ                                                              | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------------- | ---------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGameMode`        | `survival`, `hardcore`, `creative`, `adventure` oder `spectator` | leer     | Der Modus, in dem jede neue Welt startet, in einer Einzelspielerwelt nur bei der Erstellung angewandt. Ein dedizierter Server setzt bei jedem Start jede Welt auf den Modus aus seiner `server.properties`, dort wird der Modus des Packs deshalb vor dem Laden der Welten in die `server.properties` geschrieben (`gamemode` und `hardcore`). `hardcore` ist Survival plus dem weltweiten Hardcore-Flag, und `creative` schaltet zusätzlich Cheats ein |
| `worldLanCommands`     | boolean                                                          | `true`   | `true`: ein Spieler, der eine Einzelspielerwelt im LAN öffnet, darf Befehle für alle freischalten, die beitreten. `false`: graut die Cheats-Schaltfläche im Bildschirm „Im LAN öffnen“ aus und hält sie auf `false`; die Welt wird dann ohne Befehle geöffnet, egal auf welchem Weg, `/publish` eingeschlossen                                                                                                                                          |
| `worldDifficulty`      | Liste                                                            | keine    | Legt den Schwierigkeitsgrad auf `peaceful`, `easy`, `normal` oder `hard` fest. Ein bloßer Grad gilt für jede Dimension, eine Zeile `dimension=grad` überschreibt ihn für diese. Ein dedizierter Server schreibt den Schwierigkeitsgrad der Oberwelt als `difficulty` in die `server.properties`                                                                                                                                                         |
| `worldForceGameMode`   | boolean                                                          | leer     | `true`: Ein beitretender Spieler wird jedes Mal in den Spielmodus des Servers zurückgesetzt, die Zeile `force-gamemode`. Eine im LAN geöffnete Einzelspielerwelt übernimmt es auch. `false`: Ein beitretender Spieler wird nicht zurückgesetzt                                                                                                                                                                                                          |
| `worldPvp`             | boolean                                                          | leer     | `true`: Spieler können einander schaden, die Zeile `pvp`. Eine Einzelspielerwelt übernimmt es auch. `false`: Spieler können einander nicht verletzen                                                                                                                                                                                                                                                                                                    |
| `worldFlight`          | boolean                                                          | leer     | `true`: Ein Spieler, der im Überlebensmodus fliegt, wird in Ruhe gelassen statt gekickt, die Zeile `allow-flight`. Eine Einzelspielerwelt übernimmt es auch. `false`: Ein Spieler, der im Überlebensmodus fliegt, wird gekickt                                                                                                                                                                                                                          |
| `worldSpawnProtection` | int , -1 oder mehr                                               | `-1`     | Wie viele Blöcke um den Spawnpunkt nur Operatoren bebauen dürfen, die Zeile `spawn-protection`, 0 für keinen Schutz. Nur ein dedizierter Server schützt seinen Spawn                                                                                                                                                                                                                                                                                    |
| `worldNether`          | boolean                                                          | leer     | `true`: der Nether kann betreten werden, die Zeile `allow-nether`. `false`: schließt ihn auch in einer Einzelspielerwelt                                                                                                                                                                                                                                                                                                                                |
| `worldCommandBlocks`   | boolean                                                          | leer     | `true`: Befehlsblöcke laufen, die Zeile `enable-command-block`. In einer Einzelspielerwelt laufen sie ohnehin, und `false` stoppt sie auch dort                                                                                                                                                                                                                                                                                                         |
| `worldIdleTimeout`     | int , -1 oder mehr                                               | `-1`     | Wie viele Minuten ein Spieler untätig herumstehen darf, bevor er gekickt wird, die Zeile `player-idle-timeout`, 0 für nie. Eine Einzelspielerwelt übernimmt es auch                                                                                                                                                                                                                                                                                     |
| `worldMotd`            | Text                                                             | leer     | Die Zeile unter dem Namen des Servers in der Serverliste, die Zeile `motd`. Eine im LAN geöffnete Einzelspielerwelt zeigt sie anstelle von Besitzer und Weltname                                                                                                                                                                                                                                                                                        |
| `worldMaxSize`         | int , -1 bis 29999984                                            | `-1`     | Wie weit, in Blöcken von der Mitte aus, eine Weltgrenze höchstens reichen darf, die Zeile `max-world-size`. Eine Einzelspielerwelt übernimmt es auch                                                                                                                                                                                                                                                                                                    |
| `worldStructures`      | boolean                                                          | leer     | `true`: Eine neue Welt erzeugt Bauwerke, die Zeile `generate-structures` und die Wahl „Bauwerke generieren“ auf dem Weltbildschirm. Gilt nur für eine Welt, während sie erstellt wird. `false`: Eine neue Welt erzeugt keine Bauwerke                                                                                                                                                                                                                   |
| `worldSpawnMonsters`   | boolean                                                          | leer     | `true`: feindliche Mobs spawnen, die Zeile `spawn-monsters`. `false`: stoppt sie auch in einer Einzelspielerwelt                                                                                                                                                                                                                                                                                                                                        |
| `worldSpawnAnimals`    | boolean                                                          | leer     | `true`: Tiere spawnen, die Zeile `spawn-animals`. `false`: stoppt sie auch in einer Einzelspielerwelt                                                                                                                                                                                                                                                                                                                                                   |
| `worldSpawnNpcs`       | boolean                                                          | leer     | `true`: Dorfbewohner spawnen, die Zeile `spawn-npcs`. `false`: stoppt sie auch in einer Einzelspielerwelt                                                                                                                                                                                                                                                                                                                                               |
| `worldViewDistance`    | int , -1 bis 32                                                  | `-1`     | Wie viele Chunks weit ein dedizierter Server jedem Spieler die Welt schickt, die Zeile `view-distance`. Eine Einzelspielerwelt folgt stattdessen der Sichtweite                                                                                                                                                                                                                                                                                         |
| `worldBuildHeight`     | int , -1 bis 256                                                 | `-1`     | Das höchste y, auf dem ein Block gesetzt werden darf, die Zeile `max-build-height`, gerundet auf ein Vielfaches von 16 zwischen 64 und 256. Eine Einzelspielerwelt übernimmt es auch                                                                                                                                                                                                                                                                    |

**`worldGameMode`** (Gruppe `server`): `survival`, `hardcore`, `creative`, `adventure` oder `spectator`. Gilt nur beim Erstellen der Welt; bestehende Welten bleiben unberührt, spätere Moduswechsel ebenso. `hardcore` ist Überleben plus das Vanilla-Hardcore-Flag für den ganzen Spielstand; `creative` schaltet zusätzlich Befehle frei, wie das Häkchen des Erstellungsbildschirms. Der Bildschirm öffnet mit dem Modus (und dem Seed des Packs) vorausgewählt; der Spieler darf dort ändern, das Pack setzt es beim Erstellen zurück. `adventure` und `spectator` werden dort nicht angeboten und beim Erstellen der Welt angewendet.

**`worldLanCommands`** (Gruppe `server`): `true` (Standard) lässt den Bildschirm „Im LAN öffnen“ so, wie Vanilla ihn hat. `false` graut dort die Cheats-Schaltfläche aus und hält sie auf Aus, sodass ein Spieler, der seine Welt im LAN öffnet, nicht allen, die beitreten, Befehle freigeben kann. Auch serverseitig wird die Welt dann ohne Befehle geöffnet, egal wer danach fragt, `/publish` eingeschlossen. Die Einstellung gilt nur für das Öffnen im LAN; ein dedizierter Server ist davon nicht betroffen.

**`worldDifficulty`** (Gruppe `server`): `peaceful`, `easy`, `normal` oder `hard`. Ein bloßer Wert gilt für jede Dimension; Zeilen der Form `Dimension=Schwierigkeitsgrad` (`-1=hard`) überschreiben pro Dimension. Die Sperre hält dem Pausenmenü stand. Leer (Standard) überlässt den Schwierigkeitsgrad dem Spieler.

### Logging

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedOres": true,
    "logBlockedBiomes": true,
    "logBlockedGenerators": true,
    "logBlockedRecipes": true,
    "logBlockReplacements": true
  }
}
```

| Einstellung            | Typ     | Standard | Was sie macht                                                                                                                        |
| ---------------------- | ------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `logBlockedOres`       | boolean | `true`   | `true`: Protokolliert, wenn ein Mod oder Erztyp zum ersten Mal abgewiesen wird. `false`: Dafür wird nichts protokolliert             |
| `logBlockedBiomes`     | boolean | `true`   | `true`: Protokolliert je Mod, welche Biome blockiert wurden. `false`: Dafür wird nichts protokolliert                                |
| `logBlockedGenerators` | boolean | `true`   | `true`: Schreibt ins Log, wenn ein Mod und ein Generator zum ersten Mal blockiert wird. `false`: Es wird nichts protokolliert        |
| `logBlockedRecipes`    | boolean | `true`   | `true`: protokolliert je Mod, was blockiert wurde. `false`: es wird nichts protokolliert                                             |
| `logBlockReplacements` | boolean | `true`   | `true`: Protokolliert die erste Ersetzung jeder Art und eine Summe, wenn eine Welt aufholt. `false`: Dafür wird nichts protokolliert |

`logBlockedOres`, `logBlockedBiomes`, `logBlockedRecipes` und `logBlockReplacements` schreiben jeweils beim ersten Mal, dass etwas abgewiesen wird, ins Log, du siehst also, was eine Sperrregel tatsächlich erwischt hat, statt es aus dem zu erraten, was fehlt. Schalte sie als Erstes ein, wenn eine Regel nichts oder zu viel zu tun scheint.

Operatoren werden im Chat benachrichtigt, wenn ein Pack Fehler ins Log schreibt. Die Mod-Konfiguration kann sie auch über Warnungen benachrichtigen lassen:

| Einstellung       | Kategorie | Standard | Was sie macht                                                                                                                                                                                                  |
| ----------------- | --------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tellOpsWarnings` | `packs`   | `false`  | `true`: Operatoren werden außerdem einmal darüber informiert, welche Packs Warnungen geschrieben haben, beim Beitritt oder sobald die Warnung geschrieben wird. `false`: Sie werden nur über Fehler informiert |

### Rezepte

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockRecipes": true,
    "recipeWhitelist": ["minecraft", "mypack"],
    "blockedRecipeMods": ["tconstruct"],
    "blockFurnaceRecipes": true,
    "furnaceWhitelist": ["minecraft", "mypack"],
    "blockedFurnaceMods": ["tconstruct"],
    "recipeMatch": "recipe"
  }
}
```

| Einstellung           | Typ                            | Standard    | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                              |
| --------------------- | ------------------------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockRecipes`        | boolean                        | `false`     | `true`: Entfernt jedes Handwerksrezept außer denen der Mods in `recipeWhitelist`. Die Whitelist enthält standardmäßig nur `minecraft`, also bleiben Vanilla-Rezepte erhalten und die aller anderen Mods fallen weg; nimm den eigenen Namespace des Packs auf, um seine Rezepte zu behalten. Ergänzungen von CraftTweaker und GroovyScript überleben immer. `false`: Handwerksrezepte bleiben, wie sie sind |
| `recipeWhitelist`     | Liste von Mod-IDs              | `minecraft` | Die Mods, deren Handwerksrezepte überleben                                                                                                                                                                                                                                                                                                                                                                 |
| `blockedRecipeMods`   | Liste von Mod-IDs              | keine       | Mods, deren Handwerksrezepte rundweg entfernt werden, was die Whitelist auch sagt                                                                                                                                                                                                                                                                                                                          |
| `blockFurnaceRecipes` | boolean                        | `false`     | `true`: Dasselbe für Ofenrezepte; der Mod wird aus dem hergestellten Item gelesen. `false`: Kein Ofenrezept wird entfernt                                                                                                                                                                                                                                                                                  |
| `furnaceWhitelist`    | Liste von Mod-IDs              | `minecraft` | Die Mods, deren Ofenrezepte überleben                                                                                                                                                                                                                                                                                                                                                                      |
| `blockedFurnaceMods`  | Liste von Mod-IDs              | keine       | Mods, deren Ofenrezepte rundweg entfernt werden                                                                                                                                                                                                                                                                                                                                                            |
| `recipeMatch`         | `recipe`, `output` oder `both` | `recipe`    | Woraus die Mod-ID beim Blockieren von Handwerksrezepten gelesen wird: aus dem Namen des Rezepts, aus dem hergestellten Gegenstand, oder aus beidem, was blockiert, wenn eines passt, und verschont, wenn eines auf der Whitelist steht                                                                                                                                                                     |

`blockRecipes` und `blockFurnaceRecipes` entfernen alles außer den Mods in ihren Whitelists. Beide Whitelists enthalten standardmäßig nur `minecraft`, also bleiben Vanilla-Rezepte erhalten und die aller anderen Mods fallen weg; trag den Namespace deines eigenen Packs ein, um seine Rezepte zu behalten. Ergänzungen von CraftTweaker und GroovyScript überleben immer, egal was die Whitelist sagt. Die Whitelists sind `recipeWhitelist` und `furnaceWhitelist`; `blockedRecipeMods` und `blockedFurnaceMods` gehen in die andere Richtung und entfernen die Rezepte eines genannten Mods, egal was die Whitelist sagt. `recipeMatch` entscheidet, woher die Mod-ID gelesen wird, wenn Handwerksrezepte blockiert werden: `recipe`, der Standard, nimmt den Namen des Rezepts, `output` nimmt den Gegenstand, den es herstellt, und `both` blockiert, wenn eines von beiden passt, und verschont, wenn eines von beiden auf der Whitelist steht.

#### Rezepte neu laden

*was jede Gruppe macht*

Rezepte werden normalerweise einmal beim Start gelesen. Eine Einstellung in der Mod-Konfiguration lässt `/rdplserver reload` sie erneut ausführen:

| Einstellung | Kategorie | Standard | Was sie macht                                                                                                                                                                                                                                                      |
| ----------- | --------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `recipes`   | `reload`  | `false`  | `true`: `/rdplserver reload` führt auch Änderungen an Handwerksrezepten, Ofenrezepten und am Erzwörterbuch erneut aus. Rezepte, die ein anderer Mod oder ein Skript hinzugefügt hat, bleiben unberührt. `false`: Für jede dieser Änderungen ist ein Neustart nötig |

Eine Datei, die ein ganzes Rezept ersetzt, braucht weiterhin einen Neustart, und das Log nennt sie. Spieler sollten sich neu einloggen, um geänderte Rezepte im Rezeptbuch und in JEI zu sehen.

Ein paar andere Dinge warten ebenfalls auf einen Neustart: ein Entitätstyp mit einem `kind` und eine Block- oder Item-Definition mit einem `container`. Das Log nennt jede, die hinzugefügt, geändert oder entfernt wurde. Generatoren laufen gleich nach dem Scannen der Packs erneut, und Spieler auf einem Server, die den Mod haben, aktualisieren ihre eigene Seite selbstständig. Mit `vanillaClients` an tun sie das nicht.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](09-control-1.md) · [Weiter →](10-other-mods.md)
