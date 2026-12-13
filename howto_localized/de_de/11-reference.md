[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](10-other-mods.md)

# Referenz

## Wertelisten

*referenz*

Das sind die Namen, die der Parser überall dort annimmt, wo die Tabellen oben „eines der Materialien“ und Ähnliches sagen. Alles Unbekannte wird ins Log geschrieben und durch den Standardwert ersetzt.

### Zulässige Namen

*wertelisten*

**Blockmaterialien.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`.

**Sound-Typen.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Kartenfarben.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Render-Layer.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Leer gelassen sucht sich der Block einen passend zu seinem Typ.

**Seltenheiten.** `common`, `uncommon`, `rare`, `epic`.

**Fackelpartikel.** `none`, `flame`, `colored`. `colored` nutzt `particleColor`.

**Werkzeugklassen.** `pickaxe`, `axe`, `shovel`, `sword`.

**Rüstungsslots.** `head` oder `helmet`, `chest` oder `chestplate`, `legs` oder `leggings`, `feet` oder `boots`.

**Färbungen.** `biome`, `none` oder eine sechsstellige Hex-Farbe. Farben sind überall in einer Definition Hex-Werte, mit oder ohne führendes `#`.

**Item-Selektoren.** Überall, wo eine Liste Itemnamen nimmt (eine Sperr- oder Deaktivierungsdatei, `inputs` einer Rezeptdatei, eine Tooltip-Liste), steht `"@tab:<label>"` für jedes Item des Kreativ-Tabs mit dieser Bezeichnung, etwa `"@tab:buildingBlocks"` oder `"@tab:tools"`. Die Bezeichnung unterscheidet Groß- und Kleinschreibung. Eine unbekannte Bezeichnung schreibt eine Fehlerzeile mit dem Selektor und den bekannten Bezeichnungen ins Log und wählt nichts aus.

**Verhalten** für `behavesAs`. `till`, `path`, `bush`, `animals`.

**Pflanzentypen** für `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`.

**Strukturen** für eine Weltvorlage und für die Listen der Gruppe `structures` selbst. `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges`, `endcities`, `caves`, `ravines` und `reccomplex`, das alles abschaltet, was Recurrent Complex von sich aus erzeugt – seine natürlichen Strukturen und seine Dekorations-Stellvertreter –, während das, was schon in der Welt steht, unangetastet bleibt. Acht weitere benennen, was der Populate-Schritt setzt, statt eines Strukturgenerators: `dungeons`, `waterlakes`, `lavalakes`, `netherlava`, `fire`, `glowstone`, `ice` und `animals`.

**Kreaturtypen** für Biom-Spawns und -Raten. `creature`, `monster`, `ambient`, `water_creature`.

**Rollen** für `roles` einer Weltvorlage. `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains`, `water`. Jede benennt ein Biom, das diese Rolle füllt, sobald die Blockierung die weggenommen hat, die es sonst getan hätten.

**Erztypen** für `oreTypes`. `COAL`, `IRON`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `SILVERFISH`, `CUSTOM`.

### Biom-Listeneinträge

*wertelisten*

Jeder Eintrag von `biomeNames`, `biomeWhitelist` und `flatBedrockBiomes` ist ein einfacher Name oder eines dieser Objekte.

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| Form                     | Passt auf                                                                                    |
| ------------------------ | -------------------------------------------------------------------------------------------- |
| `"name"`                 | Ein Anzeigename, ein vollständiger Registername, ein nackter Pfad oder ein `#`-Wörterbuchtyp |
| `{"regex": "<pattern>"}` | Biome, deren vollständiger Registername, etwa `minecraft:ocean`, ganz zum Muster passt       |
| `{"and": [<entries>]}`   | Biome, auf die jeder Eintrag darin passt                                                     |
| `{"or": [<entries>]}`    | Biome, auf die mindestens ein Eintrag darin passt                                            |

### Welteinstellungen

*wertelisten*

Die `terrain`-Schlüssel unten, zusammen im `settings`-Block einer Weltvorlage:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldName": "Ruby World",
    "worldSpawn": "0,72,0",
    "worldBorder": 4096,
    "worldTime": 6000,
    "weatherCeiling": ["0=128"],
    "cloudHeight": ["0=384"]
  }
}
```

| Einstellung      | Typ                     | Standard | Was sie macht                                                                                                                                                                                                                         |
| ---------------- | ----------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldName`      | Text                    | leer     | Füllt das Namensfeld des Erstellungsbildschirms vor; der Speicherordner folgt daraus. Es füllt das Feld nur, solange dort noch der Standard des Spiels steht, und wird anders als Seed und Spielmodus danach nicht erneut gesetzt     |
| `worldSpawn`     | `x,z` oder `x,y,z`      | leer     | Wo jede neue Welt spawnt, nur bei der Erstellung angewandt. Ohne y wird die Oberfläche auf Bodenhöhe des Welttyps genommen                                                                                                            |
| `worldBorder`    | int, Blöcke             | `0`      | Der Durchmesser der Weltgrenze jeder neuen Welt, die Zahl, die `/worldborder set` nimmt. `0` lässt die Grenze in Ruhe                                                                                                                 |
| `worldTime`      | int, Ticks              | `-1`     | Die Tageszeit, auf der die Oberwelt festgehalten wird, in Ticks, der Wert, den /time set nimmt, also ist 18000 Mitternacht. Die Uhr bleibt stehen und bewegt sich nie, in neuen wie in bestehenden Welten. `-1` lässt die Zeit laufen |
| `weatherCeiling` | Liste von `dimension=y` | keine    | Das höchste y, das Regen und Schnee erreichen. Eine bloße Zahl gilt für jede Dimension                                                                                                                                                |
| `cloudHeight`    | Liste von `dimension=y` | keine    | Das y, auf dem Wolken gezeichnet werden. Eine bloße Zahl gilt für jede Dimension, leer behält die Höhe des Spiels                                                                                                                     |

**`worldName`** (Gruppe `terrain`) füllt das Namensfeld des Erstellungsbildschirms vor; der Speicherordner folgt daraus wie üblich. Es füllt das Feld nur, solange dort noch der Spielstandard steht – ein vom Spieler getippter Name wird nie überschrieben –, und wird anders als Seed und Spielmodus hinterher nicht erneut gesetzt: Was beim Erstellen im Feld steht, ist der Name.

**`worldSpawn`** (Gruppe `terrain`): `x,z` oder `x,y,z`. Gilt nur beim Erstellen. Ohne y wird die Oberfläche auf der Bodenhöhe des Welttyps genommen. Nicht-ganzzahlige Einträge werden gemeldet und ignoriert. Besonders relevant auf Superflach: Vanillas Spawnsuche sucht Gras auf Meereshöhe, findet auf einem Schichtstapel nie welches und kann Hunderte Blöcke abwandern – `worldSpawn` nagelt den Spawn fest.

**`worldBorder`** (Gruppe `terrain`): Durchmesser der Weltgrenze in Blöcken, dieselbe Zahl wie bei `/worldborder set`. Gilt beim Erstellen; `0` (Standard) lässt die Grenze in Ruhe; verschieben per Befehl geht weiterhin. `worldBorderLimit` in der Config deckelt, was ein Pack verlangen darf – ein Pack, das mehr will, wird abgelehnt und ins Log geschrieben, nicht gekürzt, ein Pack kann einem Server also keine Grenze verpassen, der der Betreiber nicht zugestimmt hat.

**`worldTime`** (Gruppe `terrain`): ein Tick-Wert wie bei `/time set` (`18000` Mitternacht, `6000` Mittag). Hält die Uhr der Oberwelt an; alles, was die Tageszeit liest (Mobspawn, Schlafen), sieht den festgehaltenen Wert. `-1` (Standard) lässt die Zeit laufen. Das Oberwelt-Gegenstück zum `fixedTime` einer eigenen Dimension, unabhängig von `doDaylightCycle`.

**`cloudHeight`** (Gruppe `terrain`): das y, auf dem die Wolken gezeichnet werden. Ein bloßer Wert gilt für jede Dimension; Zeilen der Form `Dimension=y` (`0=384`) überschreiben pro Dimension. Ein Pack mit hohen Gebäuden setzt das, damit die Skyline unter den Wolken steht statt durch sie hindurch, und in einer Rubic-Welt ist es ein absolutes y, eine angehobene Decke ist also der Platz, die Wolken darüber zu legen. Leer (Standard) behält die Höhe des Spiels, 128 in der Oberwelt, in einer Rubic-Welt um `terrainOffset` angehoben.

**`weatherCeiling`** (Gruppe `terrain`): das höchste y, das Regen und Schnee erreichen. Ein bloßer Wert gilt für jede Dimension; Zeilen der Form `Dimension=y` (`0=128`) überschreiben pro Dimension. Darüber fällt kein Regen, setzt sich kein Schnee ab, füllen sich keine Kessel, schlägt kein Blitz ein und wird kein Niederschlag gezeichnet; darunter bleibt das Wetter unverändert. Leer (Standard) heißt keine Grenze. Eis ist Temperatur und kein Niederschlag, bildet sich also weiterhin über der Linie.

### Weltphysik

*wertelisten*

**Weltphysik** – vier `terrain`-Schlüssel, jeder ein Multiplikator des Vanilla-Werts (`1.0` = unverändert), jeder mit einem bloßen Wert für alle Dimensionen oder `Dimension=Wert`-Überschreibungen:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGravity": ["0.17", "0=1.0"],
    "worldFallDamage": ["0.17"],
    "worldJumpStrength": ["1.0"],
    "worldTerminalVelocity": ["1.0"]
  }
}
```

| Einstellung             | Skaliert                                                                                                                               | Anmerkungen                                                                                                                                                                   |
| ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGravity`          | Fallbeschleunigung von Spielern, Mobs, fallengelassenen Gegenständen, fallenden Blöcken, Pfeilen, Geworfenem, TNT und Erfahrungskugeln | `0.17` ist mondartig; Sprungbögen und Wurfweiten ziehen von selbst mit                                                                                                        |
| `worldFallDamage`       | Fallschaden                                                                                                                            | Eine Dimension mit wenig Schwerkraft will das meist passend gesetzt haben                                                                                                     |
| `worldJumpStrength`     | Sprunggeschwindigkeit                                                                                                                  | Skaliert die Sprungkraft auf dieselbe Weise. Er vervielfacht die Geschwindigkeit des Sprungs, die Höhe wächst also schneller als der Wert: 1.5 verdoppelt die Sprunghöhe etwa |
| `worldTerminalVelocity` | Maximale Fallgeschwindigkeit, als Anteil der Vanilla-Obergrenze                                                                        | Elytrenflug bleibt unberührt                                                                                                                                                  |

Alle vier leer (Standard) behalten die Vanilla-Physik. Auf Galacticraft-Dimensionen skaliert der Gravitationsschlüssel Galacticrafts eigene Schwerkraft.

### Weltnähte

*wertelisten*

**Weltnähte** — Dimensionen vertikal stapeln: wer eine Welt durch Boden oder Decke verlässt, gelangt bei gleichem x und z in die Dimension darunter oder darüber.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldBelow": ["0=-1"],
    "worldAbove": ["-1=0"],
    "worldSeamEntities": true,
    "worldSeamBedrock": false
  }
}
```

| Einstellung         | Wert                                                            | Standard | Was sie macht                                                                                                                  |
| ------------------- | --------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `worldBelow`        | Zeilen `dimension=ziel`, oder eine nackte ID für jede Dimension | keiner   | Dimension, in die ein Sturz unter den Weltboden führt                                                                          |
| `worldAbove`        | dasselbe                                                        | keiner   | Dimension, in die der Aufstieg über die erzeugte Obergrenze führt, also über das Netherdach und nicht über das Baulimit        |
| `worldSeamEntities` | boolean                                                         | `true`   | `true`: Gegenstände, Mobs und andere Entitäten reisen mit. `false`: Nur Spieler reisen mit                                     |
| `worldSeamBedrock`  | boolean                                                         | `false`  | `true`: Grundgestein an einer Nahtgrenze behalten. `false`: Die Grenze erzeugt keines, der Weg hindurch lässt sich also graben |

Beide Listen leer (Standard) halten jede Welt geschlossen. Die äußerste Blockschicht einer Welt ist ihre Tür: wer die unterste betritt, fährt hinunter, wer die oberste betritt, kommt zurück herauf. Ankünfte landen davon frei, drei Schichten tief nach unten und eine nach oben, damit niemand sofort zurückgeworfen wird. Nach unten wird zugleich alles über der Ankunft bis zur Tür hin freigeschlagen, der Weg hinein bleibt also von unten sichtbar und dient als Rückweg.

Schlägt man einen Block in einer Türschicht heraus, scheint die Welt dahinter hindurch: unter dem Boden der Himmel der Dimension darunter, über der Decke der Himmel der darüber. Das zeichnet allein der Client, innerhalb der Sichtweite, und an der Welt selbst ändert es nichts. Der Schwung bleibt erhalten.

Die Übergänge eines Spielers werden gemerkt. Der Weg nach unten markiert das Loch, und wer in dessen Nähe zurückkommt, landet dort, wo ihn dieses Loch beim letzten Mal abgesetzt hat, ein oft benutzter Schacht bringt einen also immer an dieselbe bekannte Stelle statt jedes Mal woandershin. Die erste Rückkehr ermittelt den Platz: diese Stelle, wenn dort fester Boden darunter liegt, sonst der nächste freie Stand, Höhe für Höhe von der Naht nach außen, und sonst eine Nische im Rand direkt neben dem Loch, denn ein glatt hinuntergegrabener Schacht hat noch keine eigene Kante. Wer ohne eigenes Loch in der Nähe nach oben wechselt, bekommt dort einfach einen neuen Platz. Kommt man von unten und ist nirgends fester Stand, bleibt die Oberfläche derselben Säule. Fuß- und Kopfhöhe werden freigehauen, falls die Stelle im Fels liegt, wobei diese Blöcke ordentlich abgebaut werden und fallen, Behälter eingeschlossen.

Ketten entstehen, indem jede Dimension eigene Zeilen bekommt; Reiter und Reittiere wechseln getrennt.

Tore gelten für Spieler. Wer das Ziel nicht freigeschaltet hat, bekommt die Meldung des Tors und wird auf den zuletzt betretenen festen Boden gesetzt, sonst auf einen Sims nahe der Naht; Nähte setzen keine Blöcke, ein verriegelter Schacht lässt sich also nicht durch Hineinspringen abfarmen. Gegenstände und Mobs haben kein eigenes Tor: bei `worldSeamEntities` auf `true` reisen sie unabhängig davon, wer sie verloren hat, bei `false` fallen sie bei offenem Boden an ihm vorbei und sind verloren wie in jedem Loch. `worldSeamBedrock` schließt stattdessen den Boden; ein Pack, das das Grundgestein behält, stellt den Durchgang selbst bereit, üblicherweise mit einer [Eigenschaftsüberschreibung](03-blocks-and-items-2.md#eigenschaften-überschreiben), die `minecraft:bedrock` eine positive `hardness` gibt. Vor der Naht erzeugte Chunks behalten ihr Grundgestein.

**Rubic-Welten** – auch `rubicWorld`, `worldMinHeight`, `worldMaxHeight`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist` und `terrainOffset` sind `terrain`-Schlüssel: siehe [Rubic-Welten](06-the-world-2.md#rubic-welten).

## Tasten-, HUD- und Client-Ereignis-Schlüssel

*referenz*

Die Schlüssel der vier Pack-Dateien, die auf dem Client laufen. Jeder Abschnitt hat seine eigenen Regeln in [Tastenbelegungs-Dateien](09-control-1.md#tastenbelegungs-dateien), [HUD-Dateien](09-control-1.md#hud-dateien), [Client-Ereignisse](09-control-1.md#client-ereignisse) sowie [Rezept-Viewer-Dateien](10-other-mods.md#rezept-viewer-dateien).

### Tastenbelegungs-Schlüssel

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Schlüssel  | Pflicht | Wert             | Standard | Was er macht                                                                 |
| ---------- | ------- | ---------------- | -------- | ---------------------------------------------------------------------------- |
| `requires` | nein    | Liste von Texten | keine    | Mods, Namensräume oder `config:`-Optionen, die vorhanden sein müssen         |
| `key`      | ja      | Tastenname       | keine    | Die gedrückte Taste, etwa `key.keyboard.g`                                   |
| `name`     | ja      | Text             | keine    | Die Beschriftung im Steuerungsbildschirm; ein Sprachschlüssel wird übersetzt |
| `category` | nein    | Text             | `RDPL`   | Die Gruppe im Steuerungsbildschirm                                           |
| `runs`     | nein    | Text             | keine    | Wird bei einem Druck für den Spieler gestartet                               |
| `cooldown` | nein    | ganze Ticks      | `0`      | Die kürzeste Zeit zwischen zwei Tastendrücken                                |
| `command`  | nein    | Kleinbuchstaben  | keine    | Ein Pack-Befehl für dieselbe Aktion; braucht eine Funktion als `runs`        |

### HUD-Schlüssel

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Wo      | Schlüssel                             | Wert                                                                                               | Standard             | Was er macht                                                         |
| ------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | -------------------------------------------------------------------- |
| Datei   | `requires`                            | Liste von Texten                                                                                   | keine                | Mods, Namensräume oder `config:`-Optionen, die vorhanden sein müssen |
| Datei   | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Wo die Reihe sitzt                                                   |
| Datei   | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Verschiebt die Reihe von ihrem Anker, in Pixeln                      |
| Datei   | `show`                                | Objekt                                                                                             | immer                | Wann die Reihe gezeigt wird                                          |
| Datei   | `parts`                               | Liste                                                                                              | keine                | Die Teile, von links nach rechts gezeichnet                          |
| Anzeige | `synced`                              | Name eines synchronisierten Werts                                                                  | keine                | Der Wert, den die Schlüssel unten prüfen                             |
| Anzeige | `is`, `isNot`                         | Text, Zahl oder true/false                                                                         | keine                | Gleich oder ungleich                                                 |
| Anzeige | `atLeast`, `atMost`, `above`, `below` | Zahl                                                                                               | keine                | Zahlengrenzen; `above` und `below` sind strikt                       |
| Anzeige | `set`                                 | Wahrheitswert                                                                                      | `true`               | `false` zeigt nur, solange der Wert nicht gesetzt ist                |
| Anzeige | `data`                                | eine Prüfung oder eine Liste                                                                       | keine                | Prüfungen wie bei synchronisierten Daten                             |
| Anzeige | `stage`, `notStage`                   | Stufenname oder Liste                                                                              | keine                | Gezeigt mit oder ohne diese Stufen                                   |
| Anzeige | `holds`                               | Item-ID, `#`-Tag oder `*`                                                                          | keine                | Wird gezeigt, solange eine Hand ein passendes Item hält              |
| Anzeige | `screen`                              | `none`, `any` oder ein Klassenname                                                                 | jeder                | Welcher Screen offen sein darf                                       |
| Teil    | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`                                     | keine                | Das Teil, das gezeichnet wird                                        |
| Teil    | `text`                                | Text mit `{name}`                                                                                  | leer                 | Text eines Textteils                                                 |
| Teil    | `texture`                             | `namespace:path`                                                                                   | keine                | Bild eines Icons oder eines Rechtecks                                |
| Teil    | `item`                                | Item-ID                                                                                            | keine                | Item eines Item-Teils                                                |
| Teil    | `value`, `max`                        | Zahl oder `{name}`                                                                                 | `0`, `100`           | Füllung des Balkens, gegen `max`                                     |
| Teil    | `color`                               | Hexfarbe                                                                                           | `#FFFFFF`            | Füllfarbe eines Balkens, Farbe eines Rechtecks oder einer Linie      |
| Teil    | `back`                                | Hexfarbe                                                                                           | `#000000`            | Hintergrund eines Balkens                                            |
| Teil    | `from`, `to`                          | Hexfarben für einen Verlauf                                                                        | `#FFFFFF`, `#000000` | Anfang und Ende eines Verlaufs                                       |
| Teil    | `to`                                  | `[x, y]` für eine Linie                                                                            | keine                | Endpunkt einer Linie, relativ zum Teil                               |
| Teil    | `direction`                           | `vertical` oder `horizontal`                                                                       | `vertical`           | Richtung eines Verlaufs                                              |
| Teil    | `width`, `height`                     | ganze Pixel                                                                                        | nach Art             | Größe des Teils                                                      |
| Teil    | `x`, `y`, `alpha`                     | ganze Pixel; 0 bis 1                                                                               | `0`, `1`             | Verschiebung und Durchsichtigkeit                                    |

### Client-Ereignis-Schlüssel

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| Schlüssel    | Pflicht                | Wert                                                                                                                                                   | Standard  | Was er macht                                                               |
| ------------ | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | -------------------------------------------------------------------------- |
| `requires`   | nein                   | Liste von Texten                                                                                                                                       | keine     | Mods, Namensräume oder `config:`-Optionen, die vorhanden sein müssen       |
| `event`      | ja                     | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | keine     | Die Art                                                                    |
| `every`      | nein                   | ganze Ticks, mindestens 1                                                                                                                              | `20`      | Nur für `client_tick`                                                      |
| `filter`     | nein                   | `dimension`; dazu `item` bei `tooltip`, `block` und `item` bei `block_highlight`                                                                       | alle      | Welche Ereignisse zählen                                                   |
| `when`       | nein                   | Objekt                                                                                                                                                 | keine     | Bedingungen, die der Client prüfen kann; die übrigen lehnen den Eintrag ab |
| `show`       | nein                   | Liste von HUD-Datei-IDs                                                                                                                                | keine     | HUD-Elemente zeigen                                                        |
| `hide`       | nein                   | Liste von HUD-Datei-IDs                                                                                                                                | keine     | HUD-Elemente verbergen                                                     |
| `sound`      | nein                   | Sound-Ereignis-ID                                                                                                                                      | keine     | Abzuspielender Sound                                                       |
| `volume`     | nein                   | Zahl                                                                                                                                                   | `1.0`     | Lautstärke des Sounds                                                      |
| `pitch`      | nein                   | Zahl                                                                                                                                                   | `1.0`     | Tonhöhe des Sounds                                                         |
| `line`       | `debug_text` Pflicht   | Text mit `{name}`                                                                                                                                      | keine     | Hinzugefügte F3-Zeile                                                      |
| `side`       | nein                   | `left` oder `right`                                                                                                                                    | `left`    | F3-Spalte der Zeile                                                        |
| `color`      | nein                   | Hexfarbe                                                                                                                                               | `#000000` | Farbe des Kastens bei `block_highlight`                                    |
| `alpha`      | nein                   | 0 bis 1                                                                                                                                                | `0.4`     | Durchsichtigkeit des Kastens bei `block_highlight`                         |
| `script`     | nein                   | Text                                                                                                                                                   | keine     | Inline-JavaScript, nicht zusammen mit `scriptFile`                         |
| `scriptFile` | nein                   | Pfad unter `scripts/`, endet auf `.js`                                                                                                                 | keine     | Skriptdatei desselben Namensraums                                          |
| `key`        | `key_press` Pflicht    | Tastenbelegungs-ID                                                                                                                                     | keine     | Tastenbelegung, auf die der Eintrag hört                                   |
| `class`      | `client_event` Pflicht | voller Ereignisklassenname                                                                                                                             | keine     | Ereignisklasse, auf die gehört wird                                        |
| `bus`        | nein                   | `forge`, `terrain_gen`, `ore_gen`                                                                                                                      | `forge`   | Bus der Klasse, nur bei `client_event`                                     |
| `subclasses` | nein                   | Wahrheitswert                                                                                                                                          | `false`   | Läuft auch für Klassen, die `class` erweitern                              |

Client-Ereignis-`when`-Schlüssel, die der Client nicht lesen kann, lehnen den Eintrag ab: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via` sowie die Team-, Punkte- und Diät-Schlüssel. Ein `when` mit einem `script` wird ebenfalls verweigert. `hud_draw` ist ein HUD-Dateiteil vom Typ `script`, keine Art hier, und `screen_close` wird beim Laden abgelehnt. Skripte: [Client-Ereignisse](09-control-1.md#client-ereignisse).

### Viewer-Schlüssel

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Schlüssel      | Pflicht | Wert                                                  | Standard | Was er macht                                                                                                                        |
| -------------- | ------- | ----------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | nein    | Liste von Texten                                      | keine    | Mods, Namensräume oder `config:`-Optionen, die vorhanden sein müssen                                                                |
| `info`         | nein    | Liste von Objekten mit `items` und `text`             | keine    | Eine Beschreibungsseite in JEI für die aufgelisteten Gegenstände; `text` ist ein Sprachschlüssel                                    |
| `hide_recipes` | nein    | Rezeptauswahl, dazu `types` als JEI-Kategorie-IDs     | keine    | Blendet die Handwerksrezepte aus, die die Auswahl trifft, und jede Kategorie in `types`                                             |
| `add_items`    | nein    | Liste von Gegenstands-IDs, `{nbt}` erlaubt            | keine    | Gegenstandsstapel, die der JEI-Gegenstandsliste hinzugefügt werden; einer, der sich nur durch NBT unterscheidet, braucht `subtypes` |
| `hide_items`   | nein    | Liste von Block- und Gegenstandsnamen, `#ore` erlaubt | keine    | Gegenstände, die aus der JEI-Gegenstandsliste ausgeblendet werden                                                                   |
| `hide_fluids`  | nein    | Liste von Flüssigkeitsnamen                           | keine    | Flüssigkeiten, die aus der JEI-Zutatenliste ausgeblendet werden                                                                     |
| `subtypes`     | nein    | Objekt, Gegenstands-ID auf Liste von NBT-Schlüsseln   | keine    | NBT-Schlüssel, die Stapel eines Gegenstands als verschiedene Einträge zählen lassen                                                 |
| `catalysts`    | nein    | Liste von Objekten mit `category` und `items`         | keine    | Gegenstände, die als Katalysator einer JEI-Kategorie gezeigt werden                                                                 |
| `groups`       | nein    | Liste von Objekten                                    | keine    | Von JEI nicht unterstützt: wird einmal ins Log geschrieben und nicht gezeigt                                                        |

## Ordnerliste

*referenz*

Jeder Ordner, mit vollem Pfad und einem Link zum Abschnitt, der ihn beschreibt, steht unter [Wo die Dateien liegen](01-getting-started.md#wo-die-dateien-liegen).

## Befehle

*referenz*

### Eigene Befehle

*befehle*

`/rdpl` läuft auf deinem eigenen Rechner und braucht keine Rechte, weil alles, was er anfasst, dir gehört. Ein Reload liest den Ordner neu ein, der dir gehört, wendet deine [Eigenschafts-Overrides](03-blocks-and-items-2.md#eigenschaften-überschreiben) erneut auf deine eigene Kopie der Blöcke und Gegenstände an und lädt deine eigenen Ressourcen neu; er erreicht keinen Server, die Kopie des Servers wird also stattdessen mit `/rdplserver reload` neu geladen. In einem Einzelspielerspiel sind beide dieselbe Maschine, `/rdpl reload` lädt dort also auch Beutetabellen, Fortschritte und Funktionen des integrierten Servers neu, genau wie Vanillas eigener Reload. Er funktioniert auf jedem Server, ob der Server den Mod hat oder nicht.

| Befehl                                                                                        | Stufe           | Was er macht                                                                                                                                                                                                                                              |
| --------------------------------------------------------------------------------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                  | keine           | Jedes geladene Pack, seine Priorität und was es enthält. Klick ein Pack an, um eine Datei darin nachzuschlagen                                                                                                                                            |
| `/rdpl which <namespace:path>`                                                                | keine           | Welches Pack eine bestimmte Datei liefert und welche Packs es dabei verdeckt                                                                                                                                                                              |
| `/rdpl reload`                                                                                | keine           | Liest den Ordner neu ein, wendet deine Eigenschafts-Overrides erneut an und lädt deine eigenen Ressourcen neu. Es erreicht keinen Server, die Kopie des Servers lädt man mit `/rdplserver reload` neu; Rezepte brauchen einen Neustart                    |
| `/rdpl reload <group>`                                                                        | keine           | Nur eine Sorte neu laden: `textures`, `models`, `languages`, `sounds` oder `shaders`                                                                                                                                                                      |
| `/rdpl unused`                                                                                | keine           | Dateien in deinen Packs, nach denen noch nichts gefragt hat, meist ein Tippfehler im Pfad                                                                                                                                                                 |
| `/rdpl config unused`                                                                         | keine           | Optionsdateien in `rdploader/config`, die kein installiertes Pack mehr definiert                                                                                                                                                                          |
| `/rdpl config prune`                                                                          | keine           | Diese Dateien löschen                                                                                                                                                                                                                                     |
| `/rdpl pixelmap <namespace:path>`                                                             | keine           | Was aus einer [Pixelkarte](03-blocks-and-items-1.md#texturen-als-pixelkarte) geworden ist, Zeichen für Zeichen                                                                                                                                            |
| `/rdpl biome list`                                                                            | keine           | Jedes Biom, das generieren kann, mit seiner ID                                                                                                                                                                                                            |
| `/rdpl biome list all`                                                                        | keine           | Dasselbe, auch mit den Biomen, die nichts erzeugen kann                                                                                                                                                                                                   |
| `/rdpl biome here`                                                                            | keine           | Das Biom, in dem du stehst                                                                                                                                                                                                                                |
| `/rdpl dumpregistry`                                                                          | die des Servers | Verknüpft. Schreibt jede Block- und Item-ID mit Metawerten und Standard-NBT in `rdpl-registry.txt` im Ordner des Servers                                                                                                                                  |
| `/rdpl biome find <name>`                                                                     | die des Servers | Verknüpft. Geht an `/rdplserver biome find`, die einzige Seite, die den Seed kennt                                                                                                                                                                        |
| `/rdpl team`                                                                                  | keine           | Die Seiten, die ein Pack aufgestellt hat, jede in ihrer Farbe, auf welcher du bist und wer jede führt                                                                                                                                                     |
| `/rdpl team join [name]`                                                                      | keine           | Einer Seite beitreten. Angeboten werden nur Seiten, die ein Pack offen lässt; eine Seite aus Mobs ist keine, in die man hineinlaufen kann. Ohne Namen kommst du auf die Seite mit den wenigsten Spielern unter denen, die Spieler per `balance` aufnehmen |
| `/rdpl team leave`                                                                            | keine           | Die Seite verlassen, auf der du bist                                                                                                                                                                                                                      |
| `/rdpl team vote <player>`                                                                    | keine           | Wähle, wer deine Seite führt, sofern das Pack die Führung per Wahl bestimmt. Ein Gleichstand lässt niemanden führen                                                                                                                                       |
| `/rdpl team claim`                                                                            | keine           | Die Führung deiner Seite übernehmen, sofern das Pack sie beanspruchen lässt und niemand auf der Seite sie hält                                                                                                                                            |
| `/rdpl round start`                                                                           | keine           | Die Runde starten, wo das Pack sie in einer Lobby hält (`opens.by`). Für die Führung einer Seite oder einen Operator                                                                                                                                      |
| `/rdpl round reset`                                                                           | keine           | Die laufende Runde zurücksetzen oder dazu eine Abstimmung ausrufen, wie `reset` des Packs es erlaubt. Für die Führung einer Seite, einen Spieler einer Seite, die das Pack abstimmen lässt, oder einen Operator                                           |
| `/rdpl round vote yes`, `no`                                                                  | keine           | In einer laufenden Abstimmung über das Zurücksetzen der Runde abstimmen. Für einen Spieler auf einer Seite                                                                                                                                                |
| `/rdpl team members [side]`                                                                   | keine           | Verknüpft. Die Spieler jeder Seite oder der genannten Seite                                                                                                                                                                                               |
| `/rdpl team join <side> <player>`                                                             | die des Servers | Verknüpft. Setzt einen Spieler sofort auf eine Seite und löst `team_join` aus. Nur für Operatoren                                                                                                                                                         |
| `/rdpl round end`                                                                             | die des Servers | Verknüpft. Beendet die laufende Runde über das normale Ende und löst `round_end` aus. Nur für Operatoren                                                                                                                                                  |
| `/rdpl round scores`                                                                          | keine           | Verknüpft. Die Punkte jeder Seite in dieser Runde                                                                                                                                                                                                         |
| `/rdpl intro [player] [now]`                                                                  | keine           | Verknüpft. Spielt das Intro beim nächsten Beitritt erneut ab, oder mit `now` sofort. Für einen anderen Spieler braucht es einen Operator                                                                                                                  |
| `/rdpl oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `game` | die des Servers | Verknüpft. Wird wortwörtlich an `/rdplserver` weitergereicht, der entscheidet, siehe die Tabelle unten                                                                                                                                                    |

**Welche Server-Unterbefehle verknüpft sind und warum die übrigen nicht.** Ein Server-Unterbefehl bekommt genau dann eine Weiterreichung, wenn der Client für diesen Namen keine eigene Bedeutung hat: `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` und `game` können immer nur die des Servers meinen, `/rdpl` gibt sie also weiter. Die sechs, die der Client ebenfalls hat, `reload`, `list`, `which`, `unused`, `config` und `biome`, behalten ihre eigene Bedeutung von deinen Packs und deinem Client, und ein Weiterreichen würde sie ihnen nehmen. `biome find` ist der eine Teil eines geteilten Namens, der ohnehin dem Server gehört, denn nur der Server kennt den Weltseed; diese eine Form wird also weitergereicht, während `biome list` und `biome here` bei dir bleiben. Damit ist auch die Berechtigung geklärt: Die Operator-Prüfung des Servers entscheidet, und ein Client kann sie weder umgehen noch eine erfundene Antwort bekommen.

**`/rdpl` erreicht auch den Server-Befehl.** Alles, was `/rdpl` nicht selbst erledigt – `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` und `game` –, wird unverändert an `/rdplserver` weitergereicht und in der Tab-Vervollständigung mit angeboten, im Einzelspieler gibt es also nur einen Befehl zu tippen. Weitergereicht wird Wort für Wort, und der Server entscheidet wie immer, Berechtigungen eingeschlossen; durch den kürzeren Namen wird also nichts geöffnet. Die Unterbefehle, die es doppelt gibt – `reload`, `list`, `which`, `unused`, `biome` und `config` –, bleiben bei `/rdpl` und meinen die Packs des Clients. `biome find` ist die eine Ausnahme innerhalb eines geteilten Namens: Nur der Server kennt den Weltseed, diese Form wird also weitergereicht, während `biome list` und `biome here` von deinem eigenen Client beantwortet werden.

**Beim täglichen Arbeiten:** `/rdpl reload textures` ist in einem großen Modpack viel schneller als F3+T. F3+T funktioniert weiterhin und lädt alles neu. Nimm das schlichte `/rdpl reload`, wenn du eine Datei *hinzufügst* oder *löschst*, weil sich damit ändert, was der Ordner enthält.

### Serverbefehle

*befehle*

Auf einem dedizierten Server macht `/rdplserver` dasselbe für die Kopie des Ordners auf dem Server. Die Spalte Stufe ist die Berechtigungsstufe, die ein Absender braucht: `3` ist ein Operator, `2` lässt auch Befehlsblöcke zu, `0` ist jeder Spieler, und `4` liegt über Operator und erreicht niemanden. Nur `intro`, `team`, `card`, `data` und die drei `goto`-Formen liegen unter Operator, und bewegen kann ein Pack davon `goto`.

#### Packs und Dateien

*serverbefehle*

| Befehl                                                                        | Stufe | Was er macht                                                                                                                                                                                                                                                                                                                                           |
| ----------------------------------------------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver reload`                                                          | 3     | Den Ordner des Servers neu einlesen und die Ordner aus der Tabelle unten neu laden                                                                                                                                                                                                                                                                     |
| `/rdplserver list`                                                            | 3     | Jedes Pack, das der Server geladen hat, seine Priorität und was es enthält                                                                                                                                                                                                                                                                             |
| `/rdplserver which <namespace:path>`                                          | 3     | Welches Pack eine bestimmte Datei liefert und welche Packs es dabei verdeckt                                                                                                                                                                                                                                                                           |
| `/rdplserver unused`                                                          | 3     | Dateien in den Packs des Servers, nach denen nichts gefragt hat                                                                                                                                                                                                                                                                                        |
| `/rdplserver config unused`                                                   | 3     | Optionsdateien in `rdploader/config`, die kein installiertes Pack mehr definiert                                                                                                                                                                                                                                                                       |
| `/rdplserver config prune`                                                    | 3     | Diese Dateien löschen                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver dumpregistry`                                                    | 3     | Schreibt jede Block- und Item-ID mit Metawerten, Varianten und Standard-NBT in `rdpl-registry.txt` im Ordner des Servers und antwortet mit Pfad und Anzahlen                                                                                                                                                                                           |
| `/rdplserver weight [player]`                                                 | 3     | Zeigt das getragene Gewicht, die Grenze, die Stufe und die Bewegungsgeschwindigkeit des Spielers, oder meldet, dass Item-Gewichte aus sind                                                                                                                                                                                                             |
| `/rdplserver weight held`                                                     | 3     | Gibt das Gewicht des Items in deiner Haupthand aus: je Stück, den ganzen Stapel und das Item allein, wenn es ein Behälter ist, der seinen Inhalt zählt                                                                                                                                                                                                 |
| `/rdplserver locks [player]`                                                  | 3     | Gibt aus, welche Gruppen der [Item-Sperren](04-crafting-loot-and-trade.md#item-sperren) für den Spieler offen sind und wie viele Rezepte die [Rezeptsperren](04-crafting-loot-and-trade.md#rezeptsperren) ihm versperren (die ersten zehn nach Name). Sagt es, wenn keine Sperren definiert sind                                                       |
| `/rdplserver ender <player> list`                                             | 3     | Listet die Slots im [Ender-Lager](03-blocks-and-items-1.md#behälter) des Spielers auf, online oder nicht                                                                                                                                                                                                                                               |
| `/rdplserver ender <player> give`                                             | 3     | Verschiebt den Item-Stapel in deiner Haupthand in das Ender-Lager des Spielers, füllt zuerst passende Stapel auf und sagt es, wenn kein Platz ist                                                                                                                                                                                                      |
| `/rdplserver ender <player> take <slot>`                                      | 3     | Verschiebt den Stapel in diesem Slot (ab 1 gezählt) in dein Inventar; was nicht passt, bleibt im Slot                                                                                                                                                                                                                                                  |
| `/rdplserver ender <player> clear [slot]`                                     | 3     | Leert diesen Slot, oder ohne Slot das ganze Lager                                                                                                                                                                                                                                                                                                      |
| `/rdplserver scriptdata list world`                                           | 3     | Listet die Schlüssel der [Skriptdaten](09-control-1.md#skripte) der Welt auf. Sagt es, wenn sie leer ist                                                                                                                                                                                                                                               |
| `/rdplserver scriptdata list player <player>`                                 | 3     | Listet die Schlüssel der Skriptdaten dieses online anwesenden Spielers auf                                                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata list team <team>`                                     | 3     | Listet die Schlüssel der Skriptdaten dieses Teams auf. Das Team muss eines sein, das ein Pack definiert                                                                                                                                                                                                                                                |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3     | Gibt den Wert eines Schlüssels aus: Text, eine Zahl oder wahr oder falsch. Wird abgelehnt, wenn der Schlüssel nicht gesetzt ist                                                                                                                                                                                                                        |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3     | Entfernt einen Schlüssel. Wird abgelehnt, wenn der Schlüssel nicht gesetzt ist                                                                                                                                                                                                                                                                         |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3     | Entfernt jeden Schlüssel dieses Bereichs                                                                                                                                                                                                                                                                                                               |
| `/rdplserver diet <player> [get]`                                             | 3     | Gibt aus, wie viele verschiedene Speisen der Spieler im Ernährungsgedächtnis hat und wie viele Speisen er je gegessen hat. Wird abgelehnt, wenn kein Pack eine [Ernährung](04-crafting-loot-and-trade.md#nahrungsvielfalt) definiert                                                                                                                   |
| `/rdplserver diet <player> reset`                                             | 3     | Setzt die gegessenen Speisen des Spielers auf den Ausgangszustand zurück und gibt danach die neuen Zahlen aus                                                                                                                                                                                                                                          |
| `/rdplserver hearts <player> [get]`                                           | 3     | Gibt die aktuellen Herzen des Spielers und seine maximale Gesundheit aus                                                                                                                                                                                                                                                                               |
| `/rdplserver hearts <player> reset`                                           | 3     | Setzt die Herzzähler des Spielers auf die Startherzen zurück, wie es ein Rundenreset tut: Verlustzähler bleiben, der Rest wird gelöscht. Gibt danach die neuen Herzen aus                                                                                                                                                                              |
| `/rdplserver exposure <player> [get]`                                         | 3     | Gibt jede [Exposition](05-creatures-and-hazards-2.md#expositionen) mit der aktuellen Stufe des Spielers und ihrer höchsten Stufe aus. Wird abgelehnt, wenn kein Pack eine Exposition definiert                                                                                                                                                         |
| `/rdplserver exposure <player> reset`                                         | 3     | Setzt jede Expositionsstufe und jeden Schadenstimer des Spielers zurück. Ein Spieler, der noch in der Quelle steht, bekommt seine Stufe beim nächsten Scan zurück                                                                                                                                                                                      |
| `/rdplserver schedule list`                                                   | 3     | Listet jeden [Zeitplan](05-creatures-and-hazards-1.md#zeitpläne) mit seiner ID, der Funktion, die er ausführt, und wann er als Nächstes läuft: in wie vielen Ticks, dann täglich bei einem `at`-Zeitplan, oder nie wieder bei einem einmaligen Zeitplan, der schon gelaufen ist. Die ID ist die `id` der Datei, oder der Dateiname, wenn sie keine hat |
| `/rdplserver schedule run <id>`                                               | 3     | Führt die Funktion dieses Zeitplans jetzt als Server aus, egal was seine Bedingungen sagen, und lässt seinen Timer unverändert                                                                                                                                                                                                                         |

`/rdplserver reload` scannt zuerst den Ordner neu und lädt danach die Ordner in dieser Tabelle neu; dabei fügt es [Pack-Befehle](#pack-befehle) hinzu, entfernt sie und stuft sie neu ein. Alles andere wird beim Serverstart einmal gelesen, eine Änderung daran braucht also einen Neustart. Die Rezeptordner gehören zu dieser zweiten Gruppe: `recipes`, `recipe_swaps`, `craft_rules` und `recipe_removals` werden angewendet, während das Spiel beim Start seine Rezepte baut, und ein Reload führt das nicht erneut aus. `recipe_locks` ist der einzige Rezeptordner, der neu geladen wird.

| Ordner                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | Wird bei `/rdplserver reload` neu geladen                                                                                                                                                                                             |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancements`, `loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Ja, das Spiel lädt seine eigenen Kopien neu                                                                                                                                                                                           |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Ja, wird beim Scan gelesen                                                                                                                                                                                                            |
| `teams`, `scoring`, `dice`, `games`, `cards`, `dialogs`, `hearts`, `diets`, `scripts`, `syncdata`, `zones`, `hurt_rules`, `schedules`, `spawn_locks`, `spawn_swaps`, `item_locks`, `recipe_locks`, `weights`, `overrides`, `entity_overrides`, `brewing`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Ja, jede wird durch den Reload erneut geladen                                                                                                                                                                                         |
| `loot_injections`, `loot_removals`, `block_drops`, `player_loot`, `soulbound`, `columns`, `veins`, `paired_doors`, `carries`, `harvests`, `flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Ja, jede wird nach dem Scan erneut gelesen                                                                                                                                                                                            |
| `blocks`, `items`, `fluids`, `fluid_rules`, `materials`, `tabs`, `sounds`, `potions`, `potion_types`, `enchantments`, `recipes`, `recipe_swaps`, `craft_rules`, `recipe_removals`, `furnace`, `fuels`, `functions`, `worldgen`, `worldtemplates`, `gates`, `exposures`, `caveregions`, `dimensions`, `celestial`, `portalframes`, `worldintro`, `structures`, `villages`, `structuremaps`, `citymaps`, `pathintersects`, `dungeons`, `dungeonthemes`, `blastplaster`, `gamerules`, `raids`, `biomes`, `entities`, `villagers`, `trades`, `tooltips`, `oredict`, `langgates`, `registry_remap`, `disabled`, `hardness`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `sleeping`, `leaf_decay`, `orders`, `ranks`, `commands`, `command_guards` | Nein, diese werden beim Start gelesen und brauchen einen Neustart                                                                                                                                                                     |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Ja, die Generatoren laufen erneut. Eine Änderung an den `items`-, `blocks`-, `recipes`-, `furnace`- oder `oredict`-Dateien, die sie schreiben, braucht einen Neustart; siehe [Generatoren](04-crafting-loot-and-trade.md#generatoren) |

#### Welt und Generierung

*serverbefehle*

| Befehl                                    | Stufe | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3     | Laufende Summen der blockierten Erzgenerierung, pro Mod und Typ                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver generators`                  | 3     | Laufende Summen der blockierten Weltgeneratoren, pro Mod und Typ                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver biome`                       | 3     | Jedes Biom, das auf dem Server generieren kann                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver biome list [all]`            | 3     | Dasselbe mit der ID jedes Bioms, und `all` nimmt die dazu, die nichts generieren kann                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver biome here`                  | 3     | Das Biom, in dem du stehst, dann die Höhlenregion (oder `none`) und die Strukturen dort. Die Konsole steht nirgends, von dort verlangt er stattdessen einen Spieler                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver biome here <player>`         | 3     | Biom, Höhlenregion und Strukturen bei diesem Spieler, in der Form, die Konsole und Skripte brauchen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver biome find <name>`           | 3     | Die nächste Stelle, an der ein Biom generiert, ohne dafür Chunks zu erzeugen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver dimensions`                  | 3     | Jede Dimension, auch die, die Packs hinzugefügt haben, jeweils mit einer zweiten Zeile ihrer Eigenschaften (Schwerkraft, Fallschaden, Pfeilschwerkraft, Tageslänge, Regen, Schnee), ihren Umgebungen und der benutzten, ihrer Jahreszeit und ihrem Tag sowie ob ihre Datei eine bestehende Dimension überlagert oder die Dimension dem Pack selbst gehört                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver vein <Eintrag> [Radius]`     | 3     | Wo ein Worldgen-Eintrag der Form `vein` seine Adern in so vielen Chunks (1 bis 64, Standard 8) um die Stelle angelegt hat, an der er ausgeführt wird, die nächste zuerst, ob diese Chunks schon da sind oder nicht. `/rdpl vein` leitet dorthin weiter                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3     | Ohne `grow` gibt er den wachsenden Baum an dieser Basis oder diesem Setzling aus, oder an jedem Block, den dieser Baum gesetzt hat: seine Regel oder sein Setzling, die gewählte Form mit Drehung und Spiegelung, der Schritt bisher von insgesamt, Höhe und Breite der endgültigen Form, Phase, Modus, Fortschritt zum nächsten Schritt, Alter, der letzte Grund, warum er nicht gewachsen ist, wie viele Blöcke er besitzt und verloren hat, und wie viele Stämme lose vom Stamm liegen (0, wenn er gesund ist). Ein gefällter Baum sagt, wie viele Blätter er noch freigeben muss. Sagt `no tree at x y z`, wenn keiner da ist. `grow n` (standardmäßig 1, höchstens 64) führt n Schritte auf einmal aus, zuerst die Setzlingsstufen, ohne Prüfung von Chance, Licht oder Bedingungen; Platz wird weiterhin geprüft. Bei einem passenden Setzling mit `trees` ohne Baum startet das erste `grow` ihn |

#### Tor-Befehle

*serverbefehle*

| Befehl                                    | Stufe | Was er macht                         |
| ----------------------------------------- | ----- | ------------------------------------ |
| `/rdplserver gate list`                   | 3     | Jedes Tor und ob es offen ist        |
| `/rdplserver gate check <player>`         | 3     | Welche Tore ein Spieler passiert hat |
| `/rdplserver gate grant <player> <gate>`  | 3     | Ein Tor für einen Spieler öffnen     |
| `/rdplserver gate revoke <player> <gate>` | 3     | Es wieder schließen                  |

#### Befehle für synchronisierte Daten

*serverbefehle*

`<target>` ist `world` oder ein Spieler: ein Name oder ein Selektor, der genau einen Spieler auswählt. `<team>` ist der Name eines Scoreboard-Teams. `<name>` ist der Name des Wertes. Jeder Befehl antwortet im Chat, und eine Setzung, die die Regeln ablehnen, wird dort und im Log gemeldet.

| Befehl                                                   | Stufe | Was er macht                                                                                                                                                                                         |
| -------------------------------------------------------- | ----- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`           | 2     | Setzt einen deklarierten Wert, mit dem Typ, mit dem er deklariert wurde. Der Text darf Leerzeichen enthalten                                                                                         |
| `/rdplserver data set <target> <name> <type> <value>`    | 2     | Setzt einen Wert und nennt seinen Typ, `text`, `number` oder `bool`. Ein Name ohne Datei braucht den Typ, und einer mit Datei braucht seinen eigenen Typ. Ein bool ist `true`, `false`, `1` oder `0` |
| `/rdplserver data add <target> <name> <amount>`          | 2     | Addiert eine Zahl zu einem Zahlenwert, ausgehend von seinem Standard oder 0. Ein Wert, der keine Zahl ist, wird abgelehnt                                                                            |
| `/rdplserver data remove <target> <name>`                | 2     | Entfernt den Wert, sodass wieder sein Standard oder nichts erscheint                                                                                                                                 |
| `/rdplserver data get <target> <name>`                   | 2     | Sagt, was ein Lesen ergibt: bei einem Spieler dessen eigenen Wert, dann den seines Teams, dann den der Welt, dann den Standard; bei der Welt ihren Wert, dann den Standard                           |
| `/rdplserver data list [target]`                         | 2     | Listet die gesetzten Werte eines Ziels auf, ohne Angabe die der Welt. Standardwerte werden nicht aufgelistet                                                                                         |
| `/rdplserver data team <team> set <name> <value>`        | 2     | Setzt einen deklarierten Wert für ein Team, vom Typ, mit dem er deklariert wurde. Ein Team, das nicht existiert, wird abgelehnt                                                                      |
| `/rdplserver data team <team> set <name> <type> <value>` | 2     | Setzt einen Teamwert und nennt dabei seinen Typ, wie bei einem Spieler                                                                                                                               |
| `/rdplserver data team <team> add <name> <amount>`       | 2     | Addiert eine Zahl zum Zahlenwert eines Teams, ausgehend vom Standard oder 0                                                                                                                          |
| `/rdplserver data team <team> remove <name>`             | 2     | Entfernt den Wert des Teams, sodass für seine Mitglieder wieder der Wert der Welt, der Standard oder nichts angezeigt wird. Funktioniert auch für ein Team, das nicht mehr existiert                 |
| `/rdplserver data team <team> get <name>`                | 2     | Sagt den eigenen Wert des Teams, dann den Standard                                                                                                                                                   |
| `/rdplserver data team <team> list`                      | 2     | Listet die für ein Team gesetzten Werte auf. Standardwerte werden nicht aufgelistet                                                                                                                  |

#### Wegportal-Befehle

*serverbefehle*

| Befehl                                                           | Stufe | Was er macht                                                                                                                                                                                                                                                                         |
| ---------------------------------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver portway list <Spieler>`                             | 2     | Die Ziele auf der Liste eines Spielers                                                                                                                                                                                                                                               |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`     | 2     | Trägt das Wegportal an dieser Position in die Liste ein, die sein `scope` nennt: die globale Liste für ein globales Wegportal, die Teamliste des Spielers für ein `team`-Portal, sonst die eigene Liste des Spielers. Die Dimension ist die des Absenders, wenn sie weggelassen wird |
| `/rdplserver portway forget <Spieler> <x> <y> <z> [Dimension]`   | 2     | Entfernt ein Ziel aus der Liste eines Spielers                                                                                                                                                                                                                                       |
| `/rdplserver portway forget <Spieler> all`                       | 2     | Leert die Liste eines Spielers                                                                                                                                                                                                                                                       |
| `/rdplserver portway forget <Spieler> network <Name>`            | 2     | Entfernt die Ziele eines Netzes                                                                                                                                                                                                                                                      |
| `/rdplserver portway global list`                                | 2     | Die Haltestellen, die jeder Spieler kennt, also die Portways mit gesetztem `global`                                                                                                                                                                                                  |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`      | 2     | Entfernt eine Haltestelle aus der gemeinsamen globalen Liste; `all` und `network <name>` funktionieren anstelle der Position                                                                                                                                                         |
| `/rdplserver portway team <name> list`                           | 2     | Die Haltestellen, die ein Team teilt                                                                                                                                                                                                                                                 |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]` | 2     | Entfernt eine Haltestelle aus der Liste eines Teams; `all` und `network <name>` funktionieren anstelle der Position                                                                                                                                                                  |
| `/rdplserver portway send <Spieler> <x> <y> <z> [Dimension]`     | 2     | Schickt einen Spieler zum Wegportal dort, mit Mitnehmen, Tönen, Partikeln und der Ankunftskarte, aber ohne Tor, Preis und Wartezeit                                                                                                                                                  |
| `/rdplserver portway cooldown <Spieler> <Sekunden>`              | 2     | Setzt, wie lange ein Spieler bis zur nächsten Reise warten muss. `0` löscht sie                                                                                                                                                                                                      |

#### Vorgenerierungsbefehle

*serverbefehle*

| Befehl                                | Stufe | Was er macht                                                                                                        |
| ------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3     | Jeden Chunk in so vielen Chunks Umkreis erzeugen. Siehe [Vorgenerierung](07-generating-the-world.md#vorgenerierung) |
| `/rdplserver pregen <radius> relight` | 3     | Nur den Lichtdurchlauf über bereits vorhandenes Land laufen lassen                                                  |
| `/rdplserver pregen status`           | 3     | Wie weit ein Lauf ist                                                                                               |
| `/rdplserver pregen stop`             | 3     | Ihn beenden                                                                                                         |

#### Spieler, Teams und Runden

*serverbefehle*

| Befehl                                                                                    | Stufe | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------------------------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver intro [player] [now]`                                                        | 0     | Lässt das Welt-Intro beim nächsten Beitritt erneut abspielen, oder mit `now` sofort, so wie der Skriptaufruf `rdpl.playIntro()` es tut. Ohne Spieler bist du es, und jeder Spieler darf ihn ausführen. Einen anderen Spieler zu nennen braucht Stufe 3. `now` wirkt nicht bei einem Spieler mit Vanilla-Client, bei einem, der das Intro gerade liest, oder bei einem, für den keine Seite vorliegt                                                                                                                                                                                                                                  |
| `/rdplserver sneak [on\|off]`                                                             | 0     | Schaltet das Schleichwachstum für dich ein oder aus, wo die Umgebung `growth.sneak.toggle` hat (ein Wort allein schaltet nichts um); anderswo meldet der Befehl nur, dass der Effekt aus ist. Jeder Spieler darf ihn ausführen                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <Spieler>`, `team claim` | 0     | Dasselbe wie die `/rdpl team`-Formen oben, die an diese weitergereicht werden                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver round start`                                                                 | 0     | Dasselbe wie `/rdpl round start`, das daran weitergereicht wird                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver round reset`, `round vote yes`, `round vote no`                              | 0     | Dasselbe wie die `/rdpl round`-Formen oben, die an diese weitergereicht werden                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver card <Regel> [Spieler]`                                                      | 2     | Eine [Kartenregel](08-game-modes.md#karten) den genannten Spielern oder dir selbst zeigen, nach ihrer ID oder ihrem Dateinamen. `when`, `repeat` und `cooldown` werden übergangen                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver card <Regel> [Spieler] key=value...`                                         | 2     | Wie der Befehl oben, und jedes `key=value` ersetzt `{key}` im Titel und in den Zeilen der Karte. Wörter nach einem Paar ohne `=` gehören zu dessen Wert                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver talk <number>`                                                               | 0     | Wählt im offenen Dialog eine Antwort nach ihrer Nummer. Die anklickbaren Antworten eines Vanilla-Clients führen ihn aus. [Dialoge](08-game-modes.md#dialoge)                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver talk open <players> <dialog> <npc>`                                          | 2     | Öffnet einen Dialog für die genannten Spieler, mit der genannten Entität als Sprecher, über die ID oder den Dateinamen des Dialogs. Der Sprecher muss in derselben Welt und höchstens 8 Blöcke entfernt sein. [Dialoge](08-game-modes.md#dialoge)                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver team members [side]`                                                         | 0     | Die Spieler jeder Seite oder der genannten Seite, in der Farbe der Seite. Eine Seite ohne Spieler wird als solche gemeldet. Dasselbe wie `/rdpl team members`, an das es weitergegeben wird                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver team join <side> <player>`                                                   | 3     | Setzt diesen Spieler sofort auf die Seite, über denselben Beitritt, den der eigene `team join` eines Spielers nimmt, sodass `team_join` ausgelöst wird. Er tritt sofort bei, auch während eine Runde läuft. Abgelehnt bei einer unbekannten Seite oder einer, die ein Pack geschlossen lässt                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver team set <player> [side]`                                                    | 3     | Setzt diesen Spieler sofort auf die Seite, über denselben Beitritt wie `team join <side> <player>`, sodass für die verlassene Seite `team_leave` und für die neue `team_join` ausgelöst wird. Ohne Seite kommt der Spieler auf die kleinste Seite, die ausgleicht. Abgelehnt bei einer unbekannten Seite oder einer, die ein Pack geschlossen lässt                                                                                                                                                                                                                                                                                  |
| `/rdplserver team remove <player>`                                                        | 3     | Nimmt diesen Spieler von seiner Seite, sodass `team_leave` ausgelöst wird. Meldet das, wenn der Spieler auf keiner Seite ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver round end`                                                                   | 3     | Beendet die laufende Runde über das normale Ende, sodass die Punkte vergeben, die Ergebnisse gezeigt und `round_end` ausgelöst werden. Abgelehnt, wenn keine Runde läuft oder die Lobby eine hält                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver round scores`                                                                | 0     | Die Punkte jeder Seite in dieser Runde, eine Zeile pro Seite in ihrer Farbe, mit jedem Punkteziel der Runde. Dasselbe wie `/rdpl round scores`, an das es weitergegeben wird                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver raid list`                                                                   | 3     | Jeder laufende Raid in jeder Dimension: sein Raid, Zielart, Dimension, Position und Welle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver raid stop [raid\|player]`                                                    | 3     | Beendet die laufenden Raids: ohne Angabe alle, mit einem genannten Raid dessen Raids, mit einem genannten Spieler die Raids auf diesen Spieler oder seine Basis. Ein beendeter Raid endet ohne Sieg oder Niederlage                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver raid <raid> [Spieler oder x y z]`                                            | 3     | Startet den genannten [Raid](08-game-modes.md#raids) bei einem Spieler, an einer Position oder, ohne beides, bei dir, ohne Dorf. Wird abgelehnt, solange innerhalb von `reach` ein anderer Raid läuft                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver raid <raid> base [Spieler]`                                                  | 3     | Startet den genannten [Raid](08-game-modes.md#raids) auf der Basis eines Spielers oder, ohne Angabe, auf der eigenen, so wie [Raids auf Basen und Spieler](08-game-modes.md#raids-auf-basen-und-spieler) es beschreibt. Wird abgelehnt, wenn keine Basis infrage kommt oder auf der Basis dieses Spielers bereits ein Raid läuft                                                                                                                                                                                                                                                                                                     |
| `/rdplserver raid <raid> player <Spieler>`                                                | 3     | Startet den genannten [Raid](08-game-modes.md#raids) bei diesem Spieler, wo auch immer er steht. Wird abgelehnt, solange bei diesem Spieler bereits ein Raid läuft                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver environment [<Dimension> <Name>]`                                            | 2     | Eine Dimension auf eine ihrer [Umgebungen](06-the-world-1.md#umgebungen) umschalten oder mit `default` zurück auf ihr eigenes Aussehen. Ohne Angaben listet er jede Dimension mit Umgebungen und die, die sie gerade nutzt                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver season <dimension> [name]`                                                   | 2     | Zeigt die aktuelle [Jahreszeit](06-the-world-1.md#jahreszeiten) der Dimension mit ihrem Tag und ihrem Platz im Jahr. Mit einem Namen wird die Uhr der Dimension auf den ersten Tag dieser Jahreszeit gestellt: eine Dimension mit `ownDay` ändert nur ihre eigene Tageszählung, eine mit `worldTime` verschiebt die Tageszählung der Oberwelt und damit jede Dimension auf dieser Uhr, und eine mit `totalTime` wird abgelehnt, da diese Zeit nicht gesetzt werden kann. `/rdplserver environment` ohne Argumente endet außerdem jede Zeile mit Jahreszeit und Tag der Dimension. Der Umgebungswechsel folgt innerhalb einer Sekunde |
| `/rdplserver portal list <player>`                                                        | 2     | Das Portal, das sich der Spieler für jede Dimension merkt, und die Portale jeder geladenen Dimension, die der Spieler entzündet hat                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver portal forget <player> [dimension\|all]`                                     | 2     | Lässt den Spieler das gemerkte Portal dieser Dimension vergessen, oder das jeder Dimension ohne Argument oder mit `all`, sodass die nächste Überquerung eines von Grund auf findet oder baut. Der Spieler muss online sein                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver reset`                                                                       | 3     | Setzt die Karte zurück, wie es ein Rundenende tut: Alle werden festgehalten, die Entities weggefegt, die Punkte gelöscht, `resetRuns` ausgeführt, die Spieler nach `resetSendsTo` gesetzt und freigegeben, und eine Runde öffnet mit dem Startzähler, wie die Reset-Einstellungen unter [Vorgenerierung](07-generating-the-world.md#vorgenerierung) beschreiben. Wird nicht von `/rdpl` weitergereicht                                                                                                                                                                                                                               |
| `/rdplserver ownership sweep [dimension]`                                                 | 3     | Lädt jeden gespeicherten Chunk, einen pro Tick, damit die Freigabe oder Entfernung der Blöcke verschwundener Seiten auch Chunks erreicht, die niemand besucht. Ohne Dimension werden alle Dimensionen durchlaufen, danach wird gezählt, wie viele Blöcke jeder Besitzer hält, und verschwundene Besitzer, die keine halten, werden vergessen; mit einer Dimension wird nur diese durchlaufen und nichts gezählt. Ein Neustart macht dort weiter, wo er aufgehört hat                                                                                                                                                                 |
| `/rdplserver ownership status`                                                            | 3     | Wie weit der Durchlauf gekommen ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver ownership cancel`                                                            | 3     | Stoppt den Durchlauf                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver claim`                                                                       | 0     | Beansprucht den Chunk, in dem du stehst, für dein Team oder für dich selbst, wie `claimWho` es sagt. Braucht `command` in `methods`; die Stufe ist `commandLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver claim <radius>`                                                              | 0     | Beansprucht jeden freien Chunk in einem Quadrat von so vielen Chunks um dich, bis `commandRadius`. Belegte Chunks werden übersprungen und in der Antwort gezählt; der ganze Befehl wird abgelehnt, wenn das Quadrat das Limit überschreiten würde                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver claim for <Team oder Spieler>`                                               | 2     | Beansprucht den Chunk, in dem du stehst, für ein anderes Team oder einen anderen Spieler, unter Umgehung des Limits, von `mustTouch`, `minDistance` und `spawnRadius`. Braucht `opLevel` zusätzlich zur Stufe des Befehls                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver unclaim`                                                                     | 0     | Gibt den Chunk frei, in dem du stehst, wenn er dir gehört. Ops dürfen auf diese Weise den Chunk eines anderen Besitzers freigeben                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver unclaim <radius>`                                                            | 0     | Gibt deine Chunks in einem Quadrat von so vielen Chunks um dich frei                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver unclaim all`                                                                 | 0     | Gibt jeden Chunk frei, den dein Team oder du hältst                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver claims`                                                                      | 0     | Listet deine Claims nach Dimension und Chunk auf, zu Reihen gruppiert, mit Anzahl und Limit                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver claims <Team oder Spieler>`                                                  | 2     | Listet die Claims eines anderen Besitzers auf. Braucht `opLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

#### Orte anspringen

*serverbefehle*

| Befehl                             | Stufe                | Was er macht                                                                                                                                                                                                                                                                      |
| ---------------------------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver goto <struktur>`      | `gotoLevel`, `3`     | Bringt dich zur nächsten, bei der noch niemand war, und sucht, ohne das Land auf dem Weg zu erzeugen                                                                                                                                                                              |
| `/rdplserver goto <struktur> next` | `gotoNextLevel`, `3` | Bringt dich weiter zur nächstgelegenen, zu der du in dieser Sitzung noch nicht gebracht wurdest, ob schon einmal besucht oder nicht                                                                                                                                               |
| `/rdplserver goto <struktur> back` | `gotoBackLevel`, `3` | Bringt dich zur vorherigen zurück und geht Schritt für Schritt durch das, wohin diese Sitzung dich geschickt hat                                                                                                                                                                  |
| `/rdplserver goto <biom>`          | `gotoLevel`, `3`     | Bringt dich zur nächsten Stelle dieses Bioms, angegeben mit seiner ID wie `minecraft:river`, und setzt dich auf seine Oberfläche; `next` und `back` wirken wie bei einer Struktur. Ein Befehlsblock oder die Konsole darf jedes `goto` immer ausführen, egal was die Stufen sagen |

#### Spiele

*serverbefehle*

| Befehl                                                     | Stufe        | Was er macht                                                                                                                                                       |
| ---------------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver game coin`                                    | 0            | Eine Münze werfen. Kopf zählt als 1, Zahl als 0                                                                                                                    |
| `/rdplserver game die <sides>`                             | 0            | Einen Würfel mit 2 bis 1000 Seiten werfen                                                                                                                          |
| `/rdplserver game die <name>`                              | 0            | Einen [Pack-Würfel](08-game-modes.md#würfel-und-decks) nach seinen Gewichten werfen                                                                                |
| `/rdplserver game dice <roll>`                             | 0            | Bis zu 100 Würfel werfen und zusammenzählen, etwa `2d6`, `d20` oder `3d8-2`. Jeder Würfel wird gezeigt                                                             |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0            | Zweimal würfeln und die höhere bzw. niedrigere Summe behalten. Ohne Angabe ist der Wurf `1d20`                                                                     |
| `/rdplserver game pick player`                             | 0            | Einen Spieler, der online ist, zufällig auslosen                                                                                                                   |
| `/rdplserver game pick team [team]`                        | 0            | Ein Scoreboard-Team zufällig auslosen, oder ein Mitglied des genannten Teams, das online ist                                                                       |
| `/rdplserver game deck draw <name>`                        | 0            | Eine Karte aus dem Rest eines Pack-Decks ziehen                                                                                                                    |
| `/rdplserver game deck left <name>`                        | 0            | Wie viele Karten das Deck noch hat                                                                                                                                 |
| `/rdplserver game deck shuffle <name>`                     | 2            | Alle Karten zurücklegen                                                                                                                                            |
| `/rdplserver game teamroll [roll]`                         | 0            | Jeder auf der Seite des Absenders würfelt, der höchste gewinnt, ein Gleichstand wird ausgelost. Ohne Teams würfelt der Absender allein                             |
| `/rdplserver game tiebreak [objective]`                    | 2            | Eine der an der Spitze gleichauf liegenden Seiten eines Ziels auslosen: des genannten, sonst des ersten Wertungsziels mit `tiebreak`, sonst des ersten             |
| `/rdplserver game board list`                              | 0            | Jedes Brett der Welt, mit seinem Spiel, seiner Position und seinem Stand                                                                                           |
| `/rdplserver game board start <game> <board> [x y z]`      | 2            | Ein Brett dort aufbauen, wo der Absender steht, oder an der angegebenen Position, und seine Figuren aufstellen                                                     |
| `/rdplserver game board end <board>`                       | 2            | Ein Brett und seine Figuren entfernen                                                                                                                              |
| `/rdplserver game board show <board>`                      | 0            | Die Stellung als Buchstaben, Reihe für Reihe, mit dem Halter jeder Seite, ihrer Zeit und wer am Zug ist                                                            |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0            | Eine Figur nach Feldnamen ziehen, etwa `e2 e4`, mit der Figur, zu der eine Umwandlung wird                                                                         |
| `/rdplserver game board resign <board>`                    | 0            | Die Partie aufgeben                                                                                                                                                |
| `/rdplserver game board draw <board>`                      | 0            | Ein Remis anbieten oder das Angebot der anderen Seite annehmen                                                                                                     |
| `/rdplserver game board takeback <board>`                  | 0            | Bitten, den letzten Zug zurückzunehmen, oder der Bitte der anderen Seite zustimmen                                                                                 |
| `/rdplserver game board ai <board> <side> <level>`         | 2            | Den Computer eine Seite auf einer Stufe von 1 bis 4 spielen lassen, oder mit 0 zurückgeben                                                                         |
| `/rdplserver game last [count]`                            | 0            | Die letzten Würfe, neueste zuerst: 10, oder die angegebene Zahl bis 50                                                                                             |
| `/rdplserver game pass`                                    | 0            | Den Zug der eigenen Seite früher beenden, wo eine Wertungsdatei ziehen lässt. Von einem Befehlsblock oder der Konsole endet der Zug der Seite, die gerade dran ist |
| `/rdplserver game <roll> store <objective>`                | wie der Wurf | Die Zahl des Wurfs in den eigenen Punktestand des Absenders für dieses Ziel schreiben                                                                              |
| `/rdplserver game <roll> audience <who>`                   | wie der Wurf | Überschreiben, wer vom Wurf erfährt, wie unten aufgeführt                                                                                                          |

Jeder Wurf kann mit `store <objective>` enden, das seine Zahl in den eigenen Punktestand des Absenders in diesem Ziel schreibt, und mit `audience <wer>`, das den Standard des Packs übergeht: `self`, `team` (die Seite des Absenders, ohne Teams nur der Absender), `all`, `radius <Blöcke>` (Spieler in derselben Welt in dieser Entfernung) oder `silent`, das nur speichert. `/rdpl game` wird dorthin weitergereicht.

### Wer goto benutzen darf

*befehle*

**`goto` öffnen.** Jeder Teil von `/rdplserver` braucht einen Operator, Stufe 3, außer `intro` und `team`, die die eigenen Befehle eines Spielers sind und immer auf Stufe 0 liegen, und `card`, das auf Stufe 2 liegt, damit ein Befehlsblock eine Karte zeigen kann, und `game`, dessen Teile [eigene Stufen](#wer-game-benutzen-darf) tragen. Die drei `goto`-Formen sind das eine, worüber ein Pack entscheidet: Jede trägt eine eigene Berechtigungsstufe, die ein Pack oder die Config senken darf – getrennt von den beiden anderen und vom Rest des Befehls.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gotoLevel": 3,
    "gotoNextLevel": 2,
    "gotoBackLevel": 3,
    "gotoPlaceLevels": ["Crypt=2", "Stronghold=0", "Mansion=4"],
    "locateLevel": 3
  }
}
```

`locateLevel` gehört zur selben Gruppe und bestimmt, wer den Vanilla-Befehl `/locate` ausführen darf. Der Standard `2` ist der von Vanilla, es ändert sich also nichts, bis ein Pack ihn setzt. `0` erlaubt ihn jedem Spieler, `3` überlässt ihn den Operatoren, und `4` beschränkt ihn auf Operatoren der Stufe 4.

| Einstellung       | Wofür sie gilt                                    |
| ----------------- | ------------------------------------------------- |
| `locateLevel`     | Der Vanilla-Befehl `/locate`                      |
| `gotoLevel`       | `goto <struktur>`                                 |
| `gotoNextLevel`   | `goto <struktur> next`                            |
| `gotoBackLevel`   | `goto <struktur> back`                            |
| `gotoPlaceLevels` | Ein einzelner benannter Ort, in allen drei Formen |

Der Wert ist die Berechtigungsstufe, die der Absender braucht. `3` (Operator) ist der Standard. `2` lässt auch Moderatoren zu, und `0` öffnet ihn für jeden Spieler. Ein Befehlsblock oder die Konsole darf `goto` immer ausführen, egal was die Stufen sagen, ein Pack kann den Sprung also auf einen Knopf oder eine Druckplatte legen, ohne den Rest von `/rdplserver` freizugeben. Die drei Einstellungen sind unabhängig: etwa `next` offen für Moderatoren bei einer Dorf-Rundfahrt, während `back` bei den Operatoren bleibt.

Weil `intro` für alle offen ist, kommt jeder Spieler an `/rdplserver` selbst heran, deshalb prüft jeder andere Unterbefehl für sich auf einen Operator und verweigert mit einer Meldung. Die Tab-Vervollständigung zieht mit: Ein Nicht-Operator bekommt `intro` angeboten, `team`, wo ein Pack eine Seite aufstellt, und `goto` dazu, sobald eine Stufe es ihm erlaubt.

`gotoPlaceLevels` überschreibt die drei Einstellungen für einzelne Orte, als `name=stufe`-Einträge wie im Beispiel oben. Der Name ist das, was du hinter `goto` tippen würdest: ein Vanilla-Name wie `Village` oder `Mansion`, oder ein mit `locateAs` an einem Imprint-Eintrag angemeldeter Name. Groß-/Kleinschreibung spielt keine Rolle. Stufe `4` liegt über Operator und verschließt den Ort für alle – der Weg, einen einzelnen Ort zu verstecken, während `goto` sonst offen ist. Wegportale sind keine Orte für `goto`: Die Reise zwischen Wegportalen folgt den eigenen Schlüsseln des Wegportals, und `gotoPlaceLevels` gilt dafür nicht.

Ein Eintrag setzt eine Stufe für alle drei Formen dieses Ortes. Ein nicht gelisteter Ort fällt auf die drei Einstellungen oben zurück, und ein nirgends angemeldeter Name passt nie.

Die Tab-Vervollständigung hält sich an dieselben Regeln: Nach `goto` werden nur die Orte angeboten, zu denen der Absender auch wirklich gebracht werden kann.

Sie liegen in der Gruppe `commands`, also entscheidet `control.commands` in der Config, ob ein Pack sie überhaupt setzen darf, und `off` dort hält alles bei Operator, ganz gleich was ein Pack verlangt.

### Wer game benutzen darf

*befehle*

Jeder Teil von `game` hat eine eigene Stufe: 0 für jeden Wurf, 2 für `deck shuffle`, `tiebreak`, `board start`, `board end` und `board ai`. `gameLevels` ändert jede davon, als Einträge `teil=stufe`, wobei der Teil das ist, was nach `game` folgt.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| Einstellung  | Was sie regelt                                                                                                                                                                                                      |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | Ein Teil von `game`: `coin`, `die`, `dice`, `advantage`, `disadvantage`, `pick`, `deck draw`, `deck shuffle`, `deck left`, `teamroll`, `tiebreak`, `last`, `pass` oder `board` mit seiner Aktion, etwa `board move` |

Die Skala ist die von `goto`, und `4` sperrt einen Teil für alle. Die Tab-Vervollständigung bietet nur die Teile an, die ein Absender ausführen darf. `gameLevels` liegt in der Gruppe `commands` bei den `goto`-Einstellungen.

### Pack-Befehle

*befehle*

`<namespace>/commands/*.json`

Der Dateiname ist deine Wahl, und mehrere Dateien addieren sich. Eine Datei fügt einen Slash-Befehl hinzu, den jeder tippen darf, der ihn über `permission` erlaubt bekommt. Er nimmt typisierte Argumente an und führt beim Aufruf eine Funktion aus. Die Funktion läuft als der Spieler, der den Befehl getippt hat, mit Berechtigungsstufe 2 für die Befehle darin und ohne Chat-Ausgabe, oder als Server, wenn der Befehl aus der Konsole oder einem Befehlsblock kommt. Befehle werden beim Serverstart hinzugefügt, und danach fügt `/rdplserver reload` sie hinzu, ändert und entfernt sie, sodass eine neue, geänderte oder gelöschte Datei nur einen Reload braucht. Ein Befehl, dessen Datei fehlt, antwortet `The command /<name> is no longer defined by any pack`.

```json
{
  "name": "giveruby",
  "permission": 2,
  "args": [
    { "name": "who", "type": "player", "optional": true },
    { "name": "count", "type": "int", "optional": true, "default": "1" },
    { "name": "note", "type": "text", "optional": true }
  ],
  "runs": "mypack:giveruby"
}
```

und die Funktion `mypack/functions/giveruby.mcfunction`:

```
give $(who) mypack:ruby $(count)
say Gave $(count) ruby to $(who): $(note)
```

| Schlüssel    | Pflicht                                 | Wert                   | Standard      | Was er macht                                                                                                                                                                                                      |
| ------------ | --------------------------------------- | ---------------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | nein                                    | Text                   | der Dateiname | Das Wort, das nach dem Schrägstrich getippt wird: Kleinbuchstaben, Ziffern und Unterstriche. Alles andere wird ins Log geschrieben und die Datei ignoriert. Ebenso ein Name, den schon ein anderer Befehl benutzt |
| `runs`       | eins von `runs`, `script`, `scriptFile` | Funktions-ID           | keiner        | Die Funktion, die läuft. Eine Datei mit keinem der drei wird ignoriert, und das Log sagt es. Eine Funktion, die kein Pack bereitstellt, wird bei jeder Benutzung des Befehls ins Log geschrieben                  |
| `permission` | nein                                    | ganze Zahl `0` bis `4` | `2`           | Die nötige Berechtigungsstufe. `0` lässt jeden Spieler ihn benutzen, `2` lässt auch Befehlsblöcke zu, `3` ist ein Operator. Eine Zahl außerhalb von `0` bis `4` wird ins Log geschrieben, und `2` wird benutzt    |
| `args`       | nein                                    | Liste von Objekten     | keine         | Die Argumente in der Reihenfolge, in der sie getippt werden. Siehe unten                                                                                                                                          |
| `requires`   | nein                                    | Liste von Mod-IDs      | keine         | Die Datei wird übersprungen, solange nicht jede davon geladen ist. Einträge `config:` und `file:` funktionieren wie überall sonst                                                                                 |
| `script`     | eins von `runs`, `script`, `scriptFile` | Text                   | keiner        | Inline-JavaScript, das statt einer Funktion läuft                                                                                                                                                                 |
| `scriptFile` | eins von `runs`, `script`, `scriptFile` | Pfad                   | keiner        | Ein Pfad unter `scripts/` im selben Namespace, der auf `.js` endet.                                                                                                                                               |

Eine Befehlsdatei braucht genau eins von `runs`, `script` und `scriptFile`. Eine Datei ohne davon wird ignoriert, ebenso eine mit mehr als einem, und das Log sagt es. Ein Script-Befehl bekommt jedes Argument als Variable gleichen Namens: eine ganze Zahl bei `int`, eine Dezimalzahl bei `number`, Text bei den übrigen, und nichts, wenn das Argument weggelassen wurde oder keine Zahl ist. Kein Argument darf `rdpl` oder `sender` heißen, denn das Script bekommt diese beiden ebenfalls. `sender.reply(text)` antwortet dem, der den Befehl benutzt hat, `sender.getName()` ist sein Name, `sender.isPlayer()` sagt, ob es ein Spieler ist, und `sender.player()` ist dieser Spieler oder nichts. Ein Script, das fehlschlägt, nicht kompiliert oder die Zeitgrenze überschreitet, lässt den Befehl mit `The command /<name> failed; the server log names the script` antworten, und das Script wird dabei nicht abgeschaltet.

```json
{
  "name": "greet",
  "permission": 0,
  "args": [{ "name": "who", "type": "player", "optional": true }],
  "scriptFile": "scripts/greet.js"
}
```

```js
sender.reply("Hello " + who);
```

Jedes Argument:

| Schlüssel  | Pflicht | Wert                                        | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------- | ------- | ------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | ja      | Text                                        |          | Der Name, den die Funktion benutzt, `$(name)`, in Kleinbuchstaben, Ziffern und Unterstrichen. Ein Argument ohne brauchbaren Namen oder ein zweites mit demselben Namen wird ins Log geschrieben und weggelassen                                                                                                                                                                                       |
| `type`     | nein    | `player`, `int`, `number`, `string`, `text` | `string` | `player` ist der Name eines Spielers, der online ist, mit Tab-Vervollständigung. `int` ist eine ganze Zahl und `number` eine beliebige Zahl. `string` ist ein Wort. `text` ist der Rest der Zeile, Leerzeichen eingeschlossen, und kann nur das letzte Argument sein, sonst wird es ins Log geschrieben und ist ein `string`. Ein unbekannter Typ wird ins Log geschrieben, und `string` wird benutzt |
| `optional` | nein    | boolean                                     | `false`  | `true`: der Spieler darf es weglassen. Ein Pflichtargument, das nach einem optionalen steht, wird ins Log geschrieben und ebenfalls optional gemacht                                                                                                                                                                                                                                                  |
| `default`  | nein    | Text                                        | leer     | Was die Funktion bekommt, wenn ein optionales Argument weggelassen wird. Ein weggelassenes `player`-Argument ist der Spieler, der den Befehl getippt hat, oder eine falsche Nutzungsmeldung für die Konsole, und ignoriert `default`                                                                                                                                                                  |

Werden zu wenige Argumente getippt oder zu viele, wenn das letzte nicht `text` ist, zeigt sich die Nutzungszeile, etwa `/giveruby [who] [count] [note]`, mit Pflichtargumenten in spitzen und optionalen in eckigen Klammern. Ein `string`- oder `text`-Wert, der mit `@` beginnt oder eines von `{ } " \` oder einen Zeilenumbruch enthält, wird mit der Nutzungszeile abgelehnt, damit ein Spieler keinen Selektor oder zusätzlichen Befehlstext in die Funktion schmuggeln kann. Eine `number` wird in einfachen Ziffern ausgeschrieben weitergegeben. Bevor die Funktion läuft, wird jedes `$(name)` darin durch den Wert des Arguments ersetzt, Zeile für Zeile, und eine Zeile, die mit `$` beginnt, verliert dieses `$`. Ein `$(name)`, für das der Befehl kein Argument hat, bleibt wie geschrieben, und das Log nennt es beim Laden der Befehle. Eine Funktion, die nach dem Einsetzen der Werte nicht mehr parst, wird ins Log geschrieben, und nichts wird ausgeführt.

### Befehlssperren

*befehle*

`<namespace>/command_guards/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Eine Sperre hindert einen Spieler daran, einen Befehl zu benutzen, aus dem Spiel oder von einem anderen Mod, solange eine Bedingung zutrifft. Sie wird beim Start gelesen und erneut durch `/rdplserver reload`.

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| Schlüssel | Pflicht | Wert                     | Standard                        | Was er macht                                                                                                                                                                                                                                                     |
| --------- | ------- | ------------------------ | ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | ja      | Befehlsname              |                                 | Der Befehl, der gestoppt wird, ohne Schrägstrich geschrieben, etwa `home` oder `tp`. Ein Alias des Befehls zählt auch. Eine Datei ohne Namen wird ignoriert. `rdpl` und `rdplserver` lassen sich nicht sperren, und die Datei wird mit einer Log-Zeile ignoriert |
| `when`    | nein    | Objekt                   | immer                           | Die Sperre stoppt den Befehl nur, solange diese Bedingungen zutreffen. Dieselben Schlüssel wie bei [When](08-game-modes.md#when) einer Karte                                                                                                                     |
| `unless`  | nein    | Objekt                   | keine                           | Die Sperre lässt den Befehl durch, solange diese Bedingungen zutreffen, und stoppt ihn sonst. Dieselben Schlüssel wie `when`                                                                                                                                     |
| `message` | nein    | Lang-Schlüssel oder Text | der Vanilla-Berechtigungsfehler | Wird dem gestoppten Spieler in Rot gezeigt. Text ohne Leerzeichen, der einen Punkt enthält, wird als Lang-Schlüssel gelesen, alles andere wird unverändert gezeigt                                                                                               |

Ein Befehl wird gestoppt, wenn `when` zutrifft oder fehlt, und `unless` nicht zutrifft oder fehlt. Eine Datei mit keinem der beiden Schlüssel stoppt den Befehl für alle, und das Log warnt davor. Ein leeres `when` oder `unless` wird ins Log geschrieben und ignoriert. Sperren gelten nur für Spieler: die Konsole und Befehlsblöcke werden nie gestoppt, und das Log vermerkt jeden Stopp mit Datei, Befehl und Spieler. Die erste Sperre, die einen Befehl stoppt, ist die einzige, die spricht. Bei `unless` gibst du die Bedingung an, die der Spieler erfüllen muss, um den Befehl zu benutzen; bei `when` die Bedingung, unter der er gesperrt ist.

## Gut zu wissen

*referenz*

- CraftTweaker und GroovyScript laufen nach RDPL, ihre Änderungen gewinnen also weiterhin.
- Rezepte laden nur beim Start, Rezeptänderungen brauchen also einen Neustart statt eines Reloads.
- Funktionen, die im Datenordner einer Welt liegen, schlagen weiterhin eine Funktion aus einem Pack, und die eigenen Fortschritte dieser Welt ebenso.
- Eine Struktur, die schon generiert wurde, bleibt geladen, bis du die Welt verlässt.
- Groß- und Kleinschreibung im Dateinamen zählt. Passt die Schreibweise deiner Datei nicht zu dem, wonach das Spiel gefragt hat, lädt RDPL sie trotzdem, warnt dich aber – denn unter Linux würde sie überhaupt nicht gefunden. `warnOnCaseMismatch` in der Config-Kategorie `packs` schaltet die Warnung ab.
- Leg eine `pack.png` in `rdploader`, um dem Pack ein Symbol zu geben. Ohne eine zeigt es das RDPL-Symbol.
- Der Ordner lässt sich mit der Option `rootDirectory` in `config/mct_resourcedatapackloader_mixin.cfg` verschieben oder umbenennen. Ein absoluter Pfad geht auch, und es braucht einen Neustart.
- Blockstates, die ein nacktes Vanilla-Modell nennen, erben auch Vanillas Texturen. Eltern-Modelle wie `cube_all` und `cross` nehmen ihre Texturen aus dem Blockstate und sind unproblematisch.
- `forge_marker: 1` unterstützt kein Multipart, Blockstates für Ranken müssen also reines Vanilla-Multipart sein, mit den Texturen im Modell selbst.
- Der Forge-Ladebildschirm wird in dunklen Farben gezeichnet, mit dem Logo dieses Mods an Stelle des Forge-Logos. `darkSplash` in der Config-Kategorie `client` stellt Forges eigene Farben wieder her; von Hand in `config/splash.properties` gesetzte Farben bleiben so oder so unangetastet, und es braucht einen Neustart.

## Wenn etwas nicht funktioniert

*referenz*

**Sieh zuerst in `logs/rdpl.log`.** Alles, was RDPL macht, landet dort statt im Haupt-Log. Fortschritte, Beutetabellen, Rezepte, Funktionen, Strukturen und jeder Inhalt werden mit dem Pack ins Log geschrieben, aus dem sie kamen, und alles Fehlerhafte mit dem Grund.

**Fehler werden den Operatoren gemeldet.** Verursacht ein Pack beim Laden oder im Betrieb einen Fehler (eine Datei, die sich nicht parsen lässt, ein Skript, das abbricht, ein fehlerhaftes Rezept oder eine fehlerhafte Beutetabelle), bekommt jeder online Operator (Berechtigungsstufe 2 oder höher) eine Chat-Zeile: "<pack> hatte Fehler, weitere Informationen stehen in der rdpl.log". Ein Operator, der offline ist, bekommt sie beim nächsten Einloggen. Jedes Pack wird pro Neuladen einmal gemeldet, und dieselbe Zeile landet kurz nach dem Serverstart auch in `logs/latest.log`. Die Zeile sagt, welches Pack man sich ansehen sollte; `rdpl.log` sagt, was falsch ist.

**Bei Texturen und anderen Assets ist es anders.** Nach ihnen wird viel zu oft gefragt, um sie einzeln ins Log zu schreiben – stattdessen listet `/rdpl unused` die Dateien in deinen Packs auf, nach denen nichts gefragt hat. Führ ihn aus, wenn das Spiel fertig geladen hat. Nach einer Datei mit dem richtigen Pfad wird immer gefragt, alles Aufgelistete ist also meist ein Tippfehler – bedenke aber, dass manche Dateien nur bei Bedarf laden, etwa andere Sprachen als die, in der du spielst.

**Ein Zip ohne `assets`-Ordner darin wird übersprungen**, ebenso jeder Ordner in `rdploader`, und das Log sagt es.

**`/rdpl which minecraft:textures/blocks/stone.png`** sagt dir genau, welches Pack eine Datei liefert und was es dabei verdeckt.

**Um zu sehen, was jedes Pack liefert,** setze `logContents` in der Config-Kategorie `packs` auf `true`. Das Log nennt dann jedes gefundene Pack und wie viele Dateien jeder Art es bereitstellt. Standardmäßig ist es `false`.

**Eine Anfrage nach einer Datei mit `#` im Namen** bedeutet meist eine Texturvariable in einem Modell, die nichts gefüllt hat. `traceUnresolvedVariables` in derselben Kategorie schreibt beim ersten Mal einen Stacktrace ins Log und nennt, was danach gefragt hat. Standardmäßig ist es `false`.

**Wenn du die Beschleunigungen der Weltgenerierung verdächtigst,** setzt `disableOptimizations` in der Config-Kategorie `worldgen` jede Optimierung beim Vorgenerieren und Generieren außer Kraft, sodass du siehst, ob eine davon die Ursache ist. Standardmäßig ist es `false`, und es braucht einen Neustart.

## Bonus: Vanilla-Tweaks

*referenz*

Kleine Änderungen daran, wie Vanilla sich verhält, jede über die Config-Kategorie `tweaks` schaltbar.

| Einstellung            | Standard | Was sie macht                                                                                                                                         |
| ---------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`   | `true`: Blätter, die ihren Baum verlieren, zerfallen binnen einer Sekunde, statt auf Random-Ticks zu warten. `false`: Blätter warten auf Random-Ticks |
| `lenientPaths`         | `true`   | `true`: Trampelpfade lassen sich unter einem Block anlegen und bleiben liegen, wenn einer darübergesetzt wird. `false`: Es gilt die Vanilla-Regel     |
| `unbreakableSpawners`  | `false`  | `true`: Mobspawner lassen sich weder abbauen noch sprengen. `false`: Sie lassen sich wie üblich abbauen und sprengen                                  |
| `modernChestPlacement` | `true`   | `true`: Truhen verbinden sich wie ab 1.13. `false`: Truhen behalten die Platzierung von 1.12.2                                                        |

Weitere sitzen in der Kategorie `content` statt in `tweaks`:

| Einstellung                  | Standard | Was sie macht                                                                                                                                                                |
| ---------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`      | Wie hoch Vanilla-Kakteen wachsen                                                                                                                                             |
| `caneMaxHeight`              | `3`      | Wie hoch Vanilla-Zuckerrohr wächst                                                                                                                                           |
| `fluidRules`                 | `true`   | `true`: Liest `fluid_rules/*.json`, die Reaktionen an Vanilla-Wasser und -Lava hängen. `false`: Diese Dateien werden nicht gelesen                                           |
| `fluidReactionsPerChunk`     | `16`     | Reaktionspunkte, die ein Chunk pro Tick ausgeben darf. Eine Blockänderung kostet 1, eine Funktion 4 und eine Explosion 16                                                    |
| `fluidReactionsPerDimension` | `256`    | Reaktionspunkte, die eine Dimension pro Tick ausgeben darf, über alle ihre Chunks zusammen                                                                                   |
| `fluidWatched`               | `4096`   | Höchstzahl der Flüssigkeitskontakte auf der Beobachtungsliste pro Dimension, für Reaktionen, die vom Budget zurückgehalten werden oder in einem Intervall neu geprüft werden |
| `shovelPaths`                | `true`   | `true`: Eine Schaufel macht aus Blöcken mit `behavesAs`-Pfad einen Pfad, und Schleichen macht das rückgängig. `false`: Eine Schaufel macht aus diesen Blöcken keinen Pfad    |
| `shovelPathBecomes`          | leer     | In was eine Schaufel diese Blöcke verwandelt, als Blockname. Leer nimmt den Trampelpfad                                                                                      |
| `shovelPathReverts`          | leer     | In was Schleichen mit der Schaufel einen Pfad zurückverwandelt, als Blockname. Leer nimmt Erde                                                                               |
| `hoeTilling`                 | `true`   | `true`: Eine Hacke pflügt Blöcke mit `behavesAs` till. `false`: Eine Hacke pflügt diese Blöcke nicht                                                                         |
| `hoeTillsInto`               | leer     | In was eine Hacke diese Blöcke verwandelt, als Blockname. Leer nimmt Ackerland                                                                                               |

Zwei weitere sitzen in anderen Kategorien:

| Einstellung             | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hideRecipeBookButton`  | `false`  | In der Kategorie `client`. `true`: Entfernt die Rezeptbuch-Schaltfläche vom Inventar- und Werkbank-Bildschirm und hält die Rezeptbuch-Leiste dort geschlossen, auch wenn sie offen geblieben war. `false`: Die Schaltfläche bleibt                                                                                                                                                         |
| `loadingScreenPercent`  | `true`   | In der Kategorie `client`. `true`: Ergänzt den Ladebildschirm der Welt um den Prozentwert des Spawn-Bereichs, sodass ein langsames erstes Laden Fortschritt zeigt statt eines reglosen „Building terrain“. `false`: Es wird kein Prozentwert angezeigt                                                                                                                                     |
| `fixTinkersModelErrors` | `false`  | In der Kategorie `compat`. `true`: Unterdrückt die Fehler „Could not load material model“ und „Could not load multimodel“, die Tinkers' Construct und Construct's Armory für jedes Werkzeug, jedes Teil und jedes Rüstungsstück ins Log schreiben. Welches Modell verwendet wird, ändert sich nicht, und ein Neustart ist nötig. `false`: Die Fehler werden wie üblich ins Log geschrieben |

**Diese treten hinter Universal Tweaks zurück**, das dieselben Vanilla-Blöcke ändert. Wann genau, steht unter [Universal Tweaks](10-other-mods.md#universal-tweaks).

**Nichts davon erreicht ein Pack.** Diese Optionen ändern nur Minecrafts eigene Kakteen, Zuckerrohr, Blätter und Pfade. Ein Block, den dein Pack mit `"type": "cane"` definiert, bringt seinen eigenen `growth`-Abschnitt mit und wächst auf die Höhe, die du ihm gegeben hast, egal was sonst installiert ist. `lenientPaths` hebt dieselbe Einschränkung auch für Pack-Blöcke auf, die `behavesAs` nutzen, was Universal Tweaks nicht anfasst – diese Hälfte bleibt also so oder so an.

### Unzerstörbare Spawner

*bonus: vanilla-tweaks*

`unbreakableSpawners` gibt dem Mobspawner-Block die Werte von Grundgestein: eine unzerstörbare Härte und einen Explosionswiderstand, den nichts übersteht. Ein Spieler bekommt keinen abgebaut, egal wie gut die Spitzhacke ist, und weder Creeper noch TNT noch eine Pack-Entity mit `explodes` zerstört einen. Der Kreativmodus entfernt sie weiterhin, genau wie er Grundgestein weiterhin entfernt, ein Pack-Autor sperrt sich also nie aus dem eigenen Bau aus. Es braucht einen Neustart, weil die Werte einmal gesetzt werden, wenn das Spiel fertig lädt.

**Es geht um den Block, nicht um den einzelnen Spawner.** Es gibt keinen Schalter pro Spawner. Die Option ändert `minecraft:mob_spawner` selbst, sie erreicht also jeden Spawner der Welt auf einmal: die vier Vanilla-Strukturen, die einen setzen, jeden, den ein Mod setzt, und jeden, den deine eigenen Packs setzen.

Genau das ist die Antwort für eine eigene Struktur. Ein Spawner in einer deiner `.nbt`-Vorlagen, gesetzt von einem `imprint`-Eintrag, ist ein gewöhnlicher Mobspawner-Block mit seiner eigenen Tile Entity, er ist also abgedeckt, sobald die Option auf `true` steht. Bau die Struktur wie üblich mit einem Spawner darin, leg in den Tile-Entity-Daten der Vorlage fest, was er spawnt, setze `unbreakableSpawners` auf `true`, und der in deinem Verlies ist genauso unzerstörbar wie der in Vanillas. Dafür kommt nichts ins Pack, und es gibt keine Möglichkeit, nur deine zu schützen und den Rest der Welt abbaubar zu lassen.

### Truhen setzen

*bonus: vanilla-tweaks*

`modernChestPlacement` setzt Truhen und Redstone-Truhen so, wie es 1.13 und neuer tun.

- Eine Truhe verbindet sich mit einer einzelnen Truhe direkt links oder rechts von ihr, und nur wenn beide in dieselbe Richtung zeigen. Eine Truhe vor oder hinter einer anderen verbindet sich nie mit ihr.
- Schleichen hält die neue Truhe einzeln, außer man klickt die Seite einer einzelnen Truhe an: Dann verbindet sie sich mit dieser Truhe und dreht sich in dieselbe Richtung.
- Neben einer Doppeltruhe darf eine Truhe stehen und bleibt dort einzeln, so ist eine Reihe Truhen an einer Wand möglich.

Jede Truhe merkt sich ihre Partnertruhe, daher bleibt nach dem Neuladen verbunden oder einzeln, was so gesetzt wurde, ein Trichter oder eine Röhre füllt nur die Truhe, die sie berührt, und wird eine Hälfte abgebaut, bleibt die andere einzeln. Truhen, die gesetzt wurden, bevor die Option auf `true` gesetzt war, oder die die Weltgenerierung und Strukturen setzen, verbinden sich wie in 1.12. Ein Client ohne RDPL zeichnet zwei sich berührende einzelne Truhen weiterhin als eine Doppeltruhe, öffnet sie aber getrennt.

## Bonus: JEI-Plugin-Konflikt beheben

*referenz*

Manche Mods fragen JEIs Rezept-Registry ab, bevor die Mods, die sie füllen, mit ihrer Initialisierung fertig sind, was die Logs mit Hunderten harmloser, aber störender Fehlermeldungen flutet und die JEI-Anbindung eines Mods stillschweigend kaputtmachen kann. RDPL erkennt das automatisch und korrigiert die Reihenfolge der Benachrichtigungen. Es funktioniert mit Just Enough Items und mit Had Enough Items. Ist keines von beiden installiert, passiert nichts.

## Bonus: weniger Startfehler

*referenz*

- Rezepte, die auf ein Item verweisen, das kein Mod tatsächlich registriert hat – meist Inhalt, der in der Config eines Mods abgeschaltet ist –, werden übersprungen, statt einen Parse-Fehler zu werfen. Die Anzahl wird einmal protokolliert. (`skipMissingItems`)
- Fortschritte, die ein Rezept freischalten, das ein Skript inzwischen entfernt hat, laden trotzdem, statt zu scheitern. Sie schalten dieses Rezept nur nie frei, und das Ganze wird in einer Zeile zusammengefasst. (`tolerateMissingInAdvancements`)

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](10-other-mods.md)
