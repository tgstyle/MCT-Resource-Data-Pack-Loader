[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](10-other-mods.md)

# Referenz

## Wertelisten

*referenz*

### Zulässige Namen

*wertelisten*

Das sind die Namen, die der Parser überall dort annimmt, wo die Tabellen oben „eines der Materialien“ und Ähnliches sagen. Alles Unbekannte wird protokolliert und durch den Standardwert ersetzt.

**Blockmaterialien.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`. Das Spiel selbst hat keine Materialien mehr; jeder Name tut, was dieses Material in 1.12.2 tat: Er legt die Kartenfarbe fest, ob der Block ein Werkzeug braucht, um etwas zu droppen, wie Kolben mit ihm umgehen, ob Lava ihn entzündet, ob fließende Flüssigkeit ihn wegspült und ob ein gesetzter Block ihn ersetzt.

**Sound-Typen.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Kartenfarben.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Render-Layer.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Leer gelassen sucht sich der Block einen passend zu seinem Typ.

**Seltenheiten.** `common`, `uncommon`, `rare`, `epic`.

**Fackelpartikel.** `none`, `flame`, `colored`. `colored` nutzt `particleColor`.

**Werkzeugklassen.** `pickaxe`, `axe`, `shovel`, `hoe`, `sword`.

**Rüstungsslots.** `head` oder `helmet`, `chest` oder `chestplate`, `legs` oder `leggings`, `feet` oder `boots`.

**Färbungen.** `biome`, `none` oder eine sechsstellige Hex-Farbe. Farben sind überall in einer Definition Hex-Werte, mit oder ohne führendes `#`.

**Item-Selektoren.** Überall, wo eine Liste Item-Namen nimmt (eine Deaktivierungs- oder Sperrdatei, das `inputs` einer Rezeptdatei, eine Tooltip-Liste), steht `"@tab:<id>"` für jedes Item im Kreativ-Tab mit dieser ID, zum Beispiel `"@tab:building_blocks"` oder `"@tab:minecraft:tools_and_utilities"`. Ohne Namensraum gilt `minecraft`. Ein unbekannter Tab protokolliert einen Fehler, der den Selektor und die bekannten Tabs nennt, und wählt nichts aus.

**Verhalten** für `behavesAs`. `till`, `path`, `bush`, `animals`.

**Pflanzentypen** für `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`. Nur 1.20.1; 1.21.1 liest den Schlüssel und ignoriert ihn.

**Biomtypen**, die Wörter, die überall dort für einen Biom-Tag stehen, wo eine Tabelle „Liste von Biomtypen“ sagt, in `biomeTypes`, den `types` eines Bioms, den `roles` einer Vorlage und einem `biomes`-Abschnitt: `ocean`, `deepocean`, `beach`, `river`, `mountain`, `mesa`, `hills`, `coniferous`, `jungle`, `forest`, `savanna`, `overworld`, `nether`, `end`, `hot`, `cold`, `sparse`, `dense`, `wet`, `dry`, `spooky`, `dead`, `lush`, `mushroom`, `magical`, `rare`, `plateau`, `modified`, `water`, `desert`, `plains`, `swamp`, `sandy`, `snowy`, `wasteland`, `void`. Die Vanilla-Wörter bilden sich auf `minecraft:is_*`-Tags ab und die übrigen auf die Konventions-Tags, `forge:is_*` auf 1.20.1 und `c:is_*` auf 1.21.1. Ein ausgeschriebener Tag, `minecraft:is_forest` oder `#minecraft:is_forest`, wird genommen, wie er ist. Groß- und Kleinschreibung spielt keine Rolle, das `FOREST` aus 1.12.2 liest sich also weiterhin.

**Rollen** für die `roles` einer Weltvorlage. Jedes Biomtyp-Wort oben: jedes nennt ein Biom, das die Biome mit diesem Tag füllt, sobald die Sperre sie entfernt hat, `"ocean": "mypack:ruby_ocean"` setzt den Rubinozean also überall dorthin, wo ein Ozean gesperrt wurde.

**Strukturen** für die `structures` einer Weltvorlage und die eigenen Listen der Gruppe `structures`: die 1.12.2-Namen `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges` und `endcities`, oder jedes Structure-Set, das das Spiel oder ein Mod mitbringt, etwa `pillager_outposts`, `ancient_cities`, `trail_ruins`, `shipwrecks`, `ocean_ruins`, `ruined_portals`, `nether_fossils`, `buried_treasures`, `desert_pyramids`, `jungle_temples`, `igloos`, `swamp_huts`, `woodland_mansions`, `ocean_monuments`, `nether_complexes`, `end_cities`. Ein 1.12.2-Name wird als die Sets gelesen, für die er stand, `temples` sind also die Pyramiden, die Dschungeltempel, die Iglus und die Sumpfhütten zusammen. Die Populate-Namen aus 1.12.2 werden ebenfalls gelesen, als die Teile der Welt dieser Version, für die sie stehen: `caves` die Höhlen-Carver (die Rauschhöhlen sind `noiseCaves`), `ravines` die Schluchten, `dungeons` die Monsterräume, `lavalakes` die Lavaseen, `netherlava` die offenen Lavaquellen des Nethers, `fire` seine Feuerflecken, `glowstone` sein Glowstone, `ice` die gefrorene oberste Schicht und `animals` die Tiere, die beim Erzeugen eines Chunks gesetzt werden. `waterlakes` wird angenommen und bewirkt nichts, da es in dieser Version keine Wasserseen gibt.

**Kreaturtypen** für Biom-Spawns und -Raten. `creature`, `monster`, `ambient`, `water`. Der Spawn einer Entity-Variante nimmt auch die übrigen Listen dieser Version beim Namen, etwa `water_ambient` oder `underground_water_creature`.

**Erztypen** für `oreTypes`. `COAL`, `IRON`, `COPPER`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `TUFF`, `CLAY`, `SILVERFISH`, `CUSTOM` für jedes andere Erz.

**Schadensarten** für das `immuneTo` einer Entity-Variante, in beliebiger Schreibung und mit oder ohne Unterstriche. Die Namen aus 1.12.2, jeder mit dem, was er dort abdeckte: `inFire` (auch ein Lagerfeuer), `onFire` (auch ein Feuerball, den niemand geschossen hat), `lava`, `hotFloor`, `inWall` (auch die Weltgrenze), `cramming`, `drown`, `starve`, `cactus`, `fall`, `flyIntoWall`, `outOfWorld` (auch `/kill`), `generic`, `magic`, `indirectMagic`, `wither`, `anvil`, `fallingBlock`, `dragonBreath`, `fireworks`, `lightningBolt`, `thorns`, `arrow`, `fireball`, `thrown`, `mob` für den Schlag einer Kreatur, die Spucke eines Lamas, das Geschoss eines Shulkers oder den Schädel eines Withers, `player` für den Schlag eines Spielers, `explosion` für eine Explosion, die niemand ausgelöst hat, etwa ein Bett, und `explosion.player` für eine, die eine Kreatur oder ein Spieler ausgelöst hat, einen Creeper oder angezündetes TNT. Auch der Schaden dieser Version hat Namen: `fire` für beide Arten zu brennen, `lightning`, `void`, `freeze`, `dryOut` und `sweetBerry`. Alles andere wird als ID einer Schadensart gelesen, `minecraft:sonic_boom` oder die eines Mods.

**Sound-Namen** für die `sounds` einer Entity-Variante, das `openSound` einer Schatzkiste und den `sound` eines Portals: jedes registrierte Sound-Event, ob aus dem Spiel, aus einem Mod oder von einem Pack über `sounds` hinzugefügt. Ein 1.12.2-Name wird als der Name gelesen, den der Sound heute trägt, `entity.endermen.scream` spielt also `entity.enderman.scream`, `block.cloth.step` spielt `block.wool.step`, `entity.small_slime.squish` spielt `entity.slime.squish_small` und `record.cat` spielt `music_disc.cat`. Die vier Papageien-Imitationen, die diese Version nicht mehr hat, von Enderman, Eisbär, Wolf und Zombie Pigman, spielen nichts.

### Biom-Listeneinträge

*wertelisten*

Jeder Eintrag von `biomeNames`, `biomeWhitelist` und `flatBedrockBiomes` ist ein einfacher Name oder eines dieser Objekte.

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| Form                     | Trifft                                                                                   |
| ------------------------ | ---------------------------------------------------------------------------------------- |
| `"name"`                 | Ein Anzeigename oder ein vollständiger Registername                                      |
| `"#tag"`                 | Biome in einem Biom-Tag, etwa `#minecraft:is_ocean`, oder ein Biomtyp-Wort, `#ocean`     |
| `{"regex": "<pattern>"}` | Biome, deren vollständiger Registername, etwa `minecraft:ocean`, das ganze Muster trifft |
| `{"and": [<entries>]}`   | Biome, die jeder Eintrag darin trifft                                                    |
| `{"or": [<entries>]}`    | Biome, die mindestens ein Eintrag darin trifft                                           |

## Tasten-, HUD- und Client-Ereignis-Schlüssel

*referenz*

Die Schlüssel der fünf Pack-Dateien, die auf dem Client laufen. Jeder Abschnitt hat seine eigenen Regeln in [Tastenbelegungs-Dateien](09-control-1.md#tastenbelegungs-dateien), [Mod-Namen-Dateien](09-control-1.md#mod-namen-dateien), [HUD-Dateien](09-control-1.md#hud-dateien), [Client-Ereignisse](09-control-1.md#client-ereignisse) sowie [Rezept-Viewer-Dateien](10-other-mods.md#rezept-viewer-dateien).

### Tastenbelegungs-Schlüssel

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Schlüssel  | Pflicht | Wert             | Standard | Was er macht                                                                                                                                                                                                                                                                   |
| ---------- | ------- | ---------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires` | nein    | Liste von Texten | keine    | Mods, Namensräume oder `config:`-Optionen, die vorhanden sein müssen                                                                                                                                                                                                           |
| `key`      | ja      | Tastenname       | keine    | Die gedrückte Taste, etwa `key.keyboard.g` oder `key.mouse.left`                                                                                                                                                                                                               |
| `name`     | ja      | Text             | keine    | Die Beschriftung im Steuerungsbildschirm; ein Sprachschlüssel wird übersetzt                                                                                                                                                                                                   |
| `category` | nein    | Text             | `RDPL`   | Die Gruppe im Steuerungsbildschirm                                                                                                                                                                                                                                             |
| `runs`     | nein    | Text             | keine    | Wird bei einem Druck für den Spieler gestartet                                                                                                                                                                                                                                 |
| `cooldown` | nein    | ganze Ticks      | `0`      | Die kürzeste Zeit zwischen zwei Tastendrücken                                                                                                                                                                                                                                  |
| `command`  | nein    | Kleinbuchstaben  | keine    | Ein Pack-Befehl für dieselbe Aktion; braucht eine Funktion als `runs`. Er erscheint nach `/reload` oder einem Neustart                                                                                                                                                         |
| `when`     | nein    | Objekt           | keiner   | Bedingungen, die der Client prüfen kann; solange sie nicht erfüllt sind, sendet ein Tastendruck nichts. Ein Schlüssel, den nur der Server prüfen kann, sorgt dafür, dass die ganze Datei ignoriert wird. Dieselben Schlüssel wie das [When](08-game-modes.md#when) einer Karte |

Beim Neuladen wird eine geänderte Taste oder Kategorie übernommen, und eine Taste, die der Spieler neu belegt hat, bleibt erhalten. Eine neue oder umbenannte Tastenbelegung braucht einen Neustart. Eine entfernte oder umbenannte Tastenbelegung bleibt im Steuerungsmenü, bis das Spiel neu startet, und tut nichts; das Log meldet das einmal.

### Mod-Namen-Schlüssel

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Schlüssel     | Pflicht          | Wert             | Standard | Was er macht                                                            |
| ------------- | ---------------- | ---------------- | -------- | ----------------------------------------------------------------------- |
| `requires`    | nein             | Liste von Texten | keine    | Mods, Namensräume oder `config:`-Optionen, die vorhanden sein müssen    |
| `mod`         | ja               | Mod-ID           | keine    | Der umzubenennende geladene Mod; ein nicht geladener Mod wird ignoriert |
| `name`        | eines der beiden | Text             | keine    | Der neue Name in der Modliste und in der JEI- und HWYLA-Tooltipzeile    |
| `description` | eines der beiden | Text             | keine    | Die neue Beschreibung in der Modliste                                   |

### HUD-Schlüssel

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Wo      | Schlüssel                             | Wert                                                                                               | Standard             | Was er macht                                                                                                                                     |
| ------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| Datei   | `requires`                            | Liste von Texten                                                                                   | keine                | Mods, Namensräume oder `config:`-Optionen, die vorhanden sein müssen                                                                             |
| Datei   | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Wo die Reihe sitzt                                                                                                                               |
| Datei   | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Verschiebt die Reihe von ihrem Anker, in Pixeln                                                                                                  |
| Datei   | `show`                                | Objekt                                                                                             | immer                | Wann die Reihe gezeigt wird                                                                                                                      |
| Datei   | `parts`                               | Liste                                                                                              | keine                | Die Teile, von links nach rechts gezeichnet                                                                                                      |
| Anzeige | `synced`                              | Name eines synchronisierten Werts                                                                  | keine                | Der Wert, den die Schlüssel unten prüfen                                                                                                         |
| Anzeige | `is`, `isNot`                         | Text, Zahl oder true/false                                                                         | keine                | Gleich oder ungleich                                                                                                                             |
| Anzeige | `atLeast`, `atMost`, `above`, `below` | Zahl                                                                                               | keine                | Zahlengrenzen; `above` und `below` sind strikt                                                                                                   |
| Anzeige | `set`                                 | Wahrheitswert                                                                                      | `true`               | `false` zeigt nur, solange der Wert nicht gesetzt ist                                                                                            |
| Anzeige | `data`                                | eine Prüfung oder eine Liste                                                                       | keine                | Prüfungen wie bei synchronisierten Daten                                                                                                         |
| Anzeige | `stage`, `notStage`                   | Stufenname oder Liste                                                                              | keine                | Gezeigt mit oder ohne diese Stufen                                                                                                               |
| Anzeige | `holds`                               | Item-ID, `#`-Tag oder `*`                                                                          | keine                | Wird gezeigt, solange eine Hand ein passendes Item hält                                                                                          |
| Anzeige | `screen`                              | `none`, `any` oder ein Klassenname                                                                 | jeder                | Welcher Screen offen sein darf                                                                                                                   |
| show    | `when`                                | Objekt                                                                                             | keiner               | Die [When](08-game-modes.md#when)-Schlüssel einer Karte, die der Client prüfen kann; ein nur serverseitiger Schlüssel wird geloggt und ignoriert |
| Teil    | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`, `script`                           | keine                | Das Teil, das gezeichnet wird                                                                                                                    |
| Teil    | `script`, `scriptFile`                | JavaScript oder ein Pfad unter `scripts/`                                                          | keiner               | Was ein `script`-Teil ausführt, siehe [HUD-Skripte](09-control-1.md#hud-skripte)                                                                 |
| Teil    | `text`                                | Text mit `{name}`                                                                                  | leer                 | Text eines Textteils                                                                                                                             |
| Teil    | `texture`                             | `namespace:path`                                                                                   | keine                | Bild eines Icons oder eines Rechtecks                                                                                                            |
| Teil    | `item`                                | Item-ID                                                                                            | keine                | Item eines Item-Teils                                                                                                                            |
| Teil    | `value`, `max`                        | Zahl oder `{name}`                                                                                 | `0`, `100`           | Füllung des Balkens, gegen `max`                                                                                                                 |
| Teil    | `color`                               | Hexfarbe                                                                                           | `#FFFFFF`            | Füllfarbe eines Balkens, Farbe eines Rechtecks oder einer Linie                                                                                  |
| Teil    | `back`                                | Hexfarbe                                                                                           | `#000000`            | Hintergrund eines Balkens                                                                                                                        |
| Teil    | `from`, `to`                          | Hexfarben für einen Verlauf                                                                        | `#FFFFFF`, `#000000` | Anfang und Ende eines Verlaufs                                                                                                                   |
| Teil    | `to`                                  | `[x, y]` für eine Linie                                                                            | keine                | Endpunkt einer Linie, relativ zum Teil                                                                                                           |
| Teil    | `direction`                           | `vertical` oder `horizontal`                                                                       | `vertical`           | Richtung eines Verlaufs                                                                                                                          |
| Teil    | `width`, `height`                     | ganze Pixel                                                                                        | nach Art             | Größe des Teils                                                                                                                                  |
| Teil    | `x`, `y`, `alpha`                     | ganze Pixel; 0 bis 1                                                                               | `0`, `1`             | Verschiebung und Deckkraft                                                                                                                       |

Ein Teil liest diese eingebauten Namen wie synchronisierte Werte: `screen_width`, `screen_height`, `mouse_x`, `mouse_y`, `weight` (was du trägst), `weight_max`, `season` (Text), `day` und `hunger`. Ein synchronisierter Wert mit demselben Namen scheint nie durch, und die Prüfungen `synced` und `data` von `show` sehen die eingebauten Namen nicht.

### Client-Ereignis-Schlüssel

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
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
| `sound`      | nein                   | Sound-Ereignis-ID                                                                                                                                      | keine     | Abzuspielender Sound, in der UI-Kategorie, ohne Position                   |
| `volume`     | nein                   | Zahl                                                                                                                                                   | `1.0`     | Lautstärke des Sounds                                                      |
| `pitch`      | nein                   | Zahl                                                                                                                                                   | `1.0`     | Tonhöhe des Sounds                                                         |
| `line`       | `debug_text` Pflicht   | Text mit `{name}`                                                                                                                                      | keine     | Hinzugefügte F3-Zeile                                                      |
| `side`       | nein                   | `left` oder `right`                                                                                                                                    | `left`    | F3-Spalte der Zeile                                                        |
| `color`      | nein                   | Hexfarbe                                                                                                                                               | `#000000` | Farbe des Kastens bei `block_highlight`                                    |
| `alpha`      | nein                   | 0 bis 1                                                                                                                                                | `0.4`     | Deckkraft des Kastens bei `block_highlight`                                |
| `script`     | nein                   | Text                                                                                                                                                   | keine     | Inline-JavaScript, nicht zusammen mit `scriptFile`                         |
| `scriptFile` | nein                   | Pfad unter `scripts/`, endet auf `.js`                                                                                                                 | keine     | Skriptdatei desselben Namensraums                                          |
| `key`        | `key_press` Pflicht    | Tastenbelegungs-ID                                                                                                                                     | keine     | Tastenbelegung, auf die der Eintrag hört                                   |
| `class`      | `client_event` Pflicht | voller Ereignisklassenname                                                                                                                             | keine     | Ereignisklasse, auf die gehört wird                                        |
| `bus`        | nein                   | `forge`                                                                                                                                                | `forge`   | Bus der Klasse, nur bei `client_event`; nur `forge` wird angenommen        |
| `subclasses` | nein                   | Wahrheitswert                                                                                                                                          | `false`   | Läuft auch für Klassen, die `class` erweitern                              |
| `priority`   | nein                   | `highest`, `high`, `normal`, `low`, `lowest`                                                                                                           | `low`     | Wo der Listener auf dem Bus sitzt, nur `client_event`                      |

Client-Ereignis-`when`-Schlüssel, die der Client nicht lesen kann, lehnen den Eintrag ab: `structures`, `caveRegions`, `gate`, `portway`, `network`, `via` sowie die Punkte- und Glück-Schlüssel. Ein `when` mit einem `script` wird ebenfalls verweigert. `hud_draw` ist ein HUD-Dateiteil vom Typ `script`, keine Art hier, und `screen_close` wird beim Laden abgelehnt. Skripte: [Client-Ereignisse](09-control-1.md#client-ereignisse).

### Viewer-Schlüssel

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Schlüssel        | Pflicht | Wert                                                                | Standard | Was er macht                                                                                                                                                                                                                                                                                                   |
| ---------------- | ------- | ------------------------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | nein    | Liste von Texten                                                    | keine    | Mods, Namensräume oder `config:`-Optionen, die vorhanden sein müssen                                                                                                                                                                                                                                           |
| `info`           | nein    | Liste von Objekten mit `items` und `text`                           | keine    | Eine Beschreibungsseite in JEI für die aufgelisteten Items; `text` ist ein Sprachschlüssel. `*` wird in `items` nicht akzeptiert                                                                                                                                                                               |
| `hide_recipes`   | nein    | Rezeptauswahl, dazu `types` als JEI-Kategorie-IDs und `anyCategory` | keine    | Blendet die Crafting-Rezepte aus, die die Auswahl trifft, und jede Kategorie in `types`. `anyCategory`: `true` wendet `inputs` und `outputs` auf die Rezepte jeder JEI-Kategorie an und beurteilt dabei nur Item-Stapel; `names`, `regex`, `namespaces` und `groups` wählen weiterhin nur Crafting-Rezepte aus |
| `anyCategory`    | nein    | `true` oder `false`, innerhalb von `hide_recipes`                   | `false`  | Siehe `hide_recipes`                                                                                                                                                                                                                                                                                           |
| `add_items`      | nein    | Liste von Item-IDs, `{nbt}` erlaubt                                 | keine    | Item-Stacks, die der JEI-Item-Liste hinzugefügt werden; einer, der sich nur durch NBT unterscheidet, braucht `subtypes`                                                                                                                                                                                        |
| `hide_items`     | nein    | Liste von Block- und Item-Namen, `#tag` oder `*` erlaubt            | keine    | Items, die aus der JEI-Item-Liste ausgeblendet werden; `*` ist jedes Item                                                                                                                                                                                                                                      |
| `withPlacedForm` | nein    | `true` oder `false`                                                 | `false`  | `true` blendet außerdem zu jedem Gegenstand aus `hide_items` den Gegenstand aus, als den er platziert wird                                                                                                                                                                                                     |
| `hide_fluids`    | nein    | Liste von Flüssigkeits-IDs                                          | keine    | Flüssigkeiten, die aus der JEI-Zutatenliste ausgeblendet werden                                                                                                                                                                                                                                                |
| `subtypes`       | nein    | Objekt, Item-ID zu Liste von NBT-Schlüsseln                         | keine    | NBT-Schlüssel, die Stacks eines Items zu verschiedenen Einträgen machen                                                                                                                                                                                                                                        |
| `catalysts`      | nein    | Liste von Objekten mit `category` und `items`                       | keine    | Items, die als Katalysator einer JEI-Kategorie gezeigt werden                                                                                                                                                                                                                                                  |
| `groups`         | nein    | Liste von Objekten                                                  | keine    | Unter JEI nicht unterstützt: einmal protokolliert und nicht gezeigt                                                                                                                                                                                                                                            |
| `drops`          | nein    | `true` oder `false`                                                 | `false`  | `true` fügt jedem Item, das Dateien von `mob_drops` oder `block_drops` ergeben, eine JEI-Infoseite hinzu, die auflistet, wo es fällt. Ein Spieler auf einem dedizierten Server sieht die Seiten aus den eigenen Packs des Clients                                                                              |
| `categories`     | nein    | Liste von Kategorie-Objekten                                        | keiner   | Fügt eigene JEI-Kategorien hinzu, siehe unten                                                                                                                                                                                                                                                                  |

Eine eigene Kategorie:

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| Wo        | Schlüssel   | Pflicht | Wert                      | Standard | Was es tut                                                                                                          |
| --------- | ----------- | ------- | ------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------- |
| Kategorie | `id`        | ja      | Text                      | keine    | Benennt die Kategorie, `resourcedatapackloader:viewer_<id>` in JEI; Kleinbuchstaben, Ziffern, `/`, `.`, `_` und `-` |
| category  | `title`     | nein    | Sprachschlüssel oder Text | die ID   | Der Titel des Reiters                                                                                               |
| category  | `icon`      | nein    | Item-ID                   | keiner   | Das Bild des Reiters                                                                                                |
| category  | `rows`      | ja      | Liste von Zeilen-Objekten | keiner   | Je ein Rezept                                                                                                       |
| category  | `catalysts` | nein    | Liste von Item-IDs        | keiner   | Items, die als Katalysator der Kategorie gezeigt werden                                                             |
| row       | `inputs`    | ja      | 1 bis 9 Item-IDs          | keiner   | Was hineinkommt                                                                                                     |
| row       | `outputs`   | ja      | 1 bis 9 Item-IDs          | keiner   | Was herauskommt                                                                                                     |
| row       | `text`      | nein    | Sprachschlüssel oder Text | keiner   | Eine Zeile, die mit dem Rezept gezeigt wird                                                                         |

Eine Kategorie ohne `id` oder ohne brauchbare Zeile wird übersprungen, ebenso eine Zeile ohne `inputs` und `outputs` oder mit mehr als 9 von jedem davon; das Log sagt, warum. JEI bekommt außerdem eine Kategorie für jede Art von Umwandlung in der Welt, die ein Pack hat, `resourcedatapackloader:item_in_fluid`, `resourcedatapackloader:burn`, `resourcedatapackloader:explosion` und `resourcedatapackloader:piston`, ohne dass eine Viewer-Datei nötig ist. Eine Umwandlung mit einem `when` oder einem Skript wird als bedingt markiert.

## Ordnerliste

*referenz*

Jeder Ordner, mit vollem Pfad und einem Link zum Abschnitt, der ihn beschreibt, steht unter [Wo die Dateien liegen](01-getting-started.md#wo-die-dateien-liegen).

## Befehle

*referenz*

### Eigene Befehle

*befehle*

`/rdpl` läuft auf deinem eigenen Rechner und braucht keine Rechte, weil alles, was er anfasst, dir gehört. Ein Reload liest den Ordner neu ein, der dir gehört, und lädt deine eigenen Ressourcen neu; er erreicht keinen Server, die Kopie des Servers wird also stattdessen mit `/rdplserver reload` neu geladen. Im Einzelspieler sind beide dieselbe Maschine, `/rdpl reload` ist dort also auch das, was deine [Eigenschafts-Overrides](03-blocks-and-items-2.md#eigenschaften-überschreiben) erneut anwendet und deine Teams neu aufstellt.

| Befehl                                                                                                     | Stufe           | Was er macht                                                                                                                                                                                                                                              |
| ---------------------------------------------------------------------------------------------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                               | keine           | Jedes geladene Pack, seine Priorität und was es enthält. Klick ein Pack an, um eine Datei darin nachzuschlagen                                                                                                                                            |
| `/rdpl which <namespace:path>`                                                                             | keine           | Welches Pack eine bestimmte Datei liefert und welche Packs es dabei verdeckt                                                                                                                                                                              |
| `/rdpl reload`                                                                                             | keine           | Den Ordner neu einlesen und alles neu laden, den eigenen Ressourcen-Reload des Spiels eingeschlossen                                                                                                                                                      |
| `/rdpl reload <group>`                                                                                     | keine           | Nur eine Sorte neu laden: `textures`, `models`, `languages`, `sounds` oder `shaders`                                                                                                                                                                      |
| `/rdpl unused`                                                                                             | keine           | Dateien in deinen Packs, nach denen noch nichts gefragt hat, meist ein Tippfehler im Pfad                                                                                                                                                                 |
| `/rdpl config unused`                                                                                      | keine           | Optionsdateien in `rdploader/config`, die kein installiertes Pack mehr definiert                                                                                                                                                                          |
| `/rdpl config prune`                                                                                       | keine           | Diese Dateien löschen                                                                                                                                                                                                                                     |
| `/rdpl pixelmap <namespace:path>`                                                                          | keine           | Was aus einer [Pixelkarte](03-blocks-and-items-1.md#texturen-als-pixelkarte) geworden ist, Zeichen für Zeichen                                                                                                                                            |
| `/rdpl biome`, `biome list`, `biome list all`                                                              | keine           | Jedes Biom, das generieren kann, mit seiner ID; `all` nimmt die dazu, die nichts generieren kann                                                                                                                                                          |
| `/rdpl biome here`                                                                                         | keine           | Das Biom, in dem du stehst: Name, ID und Nummer                                                                                                                                                                                                           |
| `/rdpl dumpregistry`                                                                                       | die des Servers | Verknüpft. Schreibt jede Block- und Item-ID mit Blockzuständen und Standard-NBT in `rdpl-registry.txt` im Ordner des Servers                                                                                                                              |
| `/rdpl biome find <name>`                                                                                  | die des Servers | Verknüpft. Wird wortwörtlich an `/rdplserver` weitergereicht, der entscheidet, siehe die Tabelle unten                                                                                                                                                    |
| `/rdpl team`                                                                                               | keine           | Die Seiten, die ein Pack aufgestellt hat, jede in ihrer Farbe, auf welcher du bist und wer jede führt                                                                                                                                                     |
| `/rdpl team join [name]`                                                                                   | keine           | Einer Seite beitreten. Angeboten werden nur Seiten, die ein Pack offen lässt; eine Seite aus Mobs ist keine, in die man hineinlaufen kann. Ohne Namen kommst du auf die Seite mit den wenigsten Spielern unter denen, die Spieler per `balance` aufnehmen |
| `/rdpl team leave`                                                                                         | keine           | Die Seite verlassen, auf der du bist                                                                                                                                                                                                                      |
| `/rdpl team vote <player>`                                                                                 | keine           | Wähle, wer deine Seite führt, sofern das Pack die Führung per Wahl bestimmt. Ein Gleichstand lässt niemanden führen                                                                                                                                       |
| `/rdpl team claim`                                                                                         | keine           | Die Führung deiner Seite übernehmen, sofern das Pack sie beanspruchen lässt und niemand auf der Seite sie hält                                                                                                                                            |
| `/rdpl team members [side]`                                                                                | die des Servers | Verknüpft. Die Spieler jeder Seite oder der genannten Seite                                                                                                                                                                                               |
| `/rdpl round end`                                                                                          | die des Servers | Verknüpft. Beendet die laufende Runde über das normale Ende und löst `round_end` aus. Nur für Operatoren                                                                                                                                                  |
| `/rdpl round scores`                                                                                       | die des Servers | Verknüpft. Der Punktestand jeder Seite in dieser Runde                                                                                                                                                                                                    |
| `/rdpl intro [player] [now]`                                                                               | die des Servers | Verknüpft. Spielt das Intro beim nächsten Beitritt erneut ab, oder mit `now` sofort. Ein anderer Spieler braucht einen Operator                                                                                                                           |
| `/rdpl locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen`, `game` | die des Servers | Verknüpft. Wird wortwörtlich an `/rdplserver` weitergereicht, der entscheidet, siehe die Tabelle unten                                                                                                                                                    |

**Welche Server-Unterbefehle verknüpft sind und warum die übrigen nicht.** `locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen` und `game` können immer nur die des Servers meinen, denn nur der Server kennt die Welt, ihre Spieler und ihre Runden, `/rdpl` gibt sie also weiter. Im Einzelspieler bietet die Tab-Vervollständigung dahinter an, was `/rdplserver` anbieten würde; auf einem Server bietet `goto` die Namen der Vanilla-Strukturen an. Die übrigen, `reload`, `list`, `which`, `unused`, `config`, `pixelmap` und `biome`, behalten ihre eigene Bedeutung von deinen Packs und deinem Client. Die eigene Berechtigungsprüfung des Servers entscheidet über einen verknüpften Befehl, ein Client kann sie also weder umgehen noch eine erfundene Antwort bekommen.

**Beim täglichen Arbeiten:** F3+T lädt Texturen, Modelle und Sprachdateien neu, und `/reload` die Daten des Servers. Nimm `/rdpl reload`, wenn du eine Datei *hinzufügst* oder *löschst*, weil sich damit ändert, was der Ordner enthält.

### Serverbefehle

*befehle*

Auf einem dedizierten Server macht `/rdplserver` dasselbe für die Kopie des Ordners auf dem Server. Die Spalte Stufe ist die Berechtigungsstufe, die ein Absender braucht: `3` ist ein Operator, `2` lässt auch Befehlsblöcke zu, `0` ist jeder Spieler, und `4` liegt über Operator und erreicht niemanden.

#### Packs und Dateien

*serverbefehle*

| Befehl                                  | Stufe | Was er macht                                                                                                                                                                          |
| --------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                    | 3     | Den Ordner des Servers neu einlesen und alles neu laden, dann die Teams und Ziele neu aufstellen                                                                                      |
| `/rdplserver list`                      | 3     | Jedes Pack, das der Server geladen hat, seine Priorität und was es enthält                                                                                                            |
| `/rdplserver which <namespace:path>`    | 3     | Welches Pack eine bestimmte Datei liefert und welche Packs es dabei verdeckt                                                                                                          |
| `/rdplserver unused`                    | 3     | Dateien in den Packs des Servers, nach denen nichts gefragt hat                                                                                                                       |
| `/rdplserver config unused`             | 3     | Optionsdateien in `rdploader/config`, die kein installiertes Pack mehr definiert                                                                                                      |
| `/rdplserver config prune`              | 3     | Diese Dateien löschen                                                                                                                                                                 |
| `/rdplserver dumpregistry`              | 3     | Schreibt jede Block- und Item-ID mit Blockzuständen und Standard-NBT in `rdpl-registry.txt` im Ordner des Servers und antwortet mit Pfad und Anzahlen                                 |
| `/rdplserver dump generated`            | 3     | Schreibt jede Datei, die die [Generatoren](04-crafting-loot-and-trade.md#generatoren) erzeugt haben, nach `rdpl_generated/` im Ordner des Servers, und meldet die Anzahl und den Pfad |
| `/rdplserver pixelmap <namespace:path>` | 3     | Was aus einer Pixelkarte geworden ist                                                                                                                                                 |

`/rdplserver reload` lädt jetzt auch die Spawn-Sperren, Rezeptsperren und [Herstellungsregeln](04-crafting-loot-and-trade.md#herstellungsregeln) neu und führt die [Generatoren](04-crafting-loot-and-trade.md#generatoren) erneut aus.

#### Welt und Generierung

*serverbefehle*

| Befehl                                    | Stufe | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3     | Laufende Summen der blockierten Erzgenerierung, pro Mod und Typ                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver generators`                  | 3     | Laufende Summen der blockierten Weltgeneratoren, pro Mod und Typ                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver biome list [all]`            | 3     | Jedes Biom, das auf dem Server generieren kann, mit Nummer, ID und Name; `all` nimmt die dazu, die nichts generieren kann                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver biome`                       | 3     | Das Biom, in dem du stehst, und was das Pack damit macht: seine ID, Nummer und sein Name, ob `blockBiomes` auf `true` steht und welche Weltvorlage gilt, dazu der Boden, der Block darunter und der Stein auf y 40                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver biome here [player]`         | 3     | Das Biom, in dem du oder der genannte Spieler steht: Name, ID und Nummer. Die Konsole nennt einen Spieler                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver biome find <name>`           | 3     | Die nächste Stelle innerhalb von 6400 Blöcken, an der ein zu dieser ID oder dem angezeigten Namen passendes Biom generiert: seine Koordinaten und die Entfernung von der Stelle, an der er ausgeführt wird. Sagt es, wenn keins so nah ist oder der Name zu keinem Biom passt. `/rdpl biome find` leitet es weiter                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver dimensions`                  | 3     | Jede Dimension, auch die, die Packs hinzugefügt haben                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver vein <entry> [radius]`       | 3     | Wo ein Worldgen-Eintrag der Form `vein` seine Adern in so vielen Chunks (1 bis 64, Standard 8) um die Stelle angelegt hat, an der er ausgeführt wird, die nächste zuerst, ob diese Chunks schon da sind oder nicht. `/rdpl vein` leitet es weiter                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3     | Ohne `grow` gibt er den wachsenden Baum an dieser Basis oder diesem Setzling aus, oder an jedem Block, den dieser Baum gesetzt hat: seine Regel oder sein Setzling, die gewählte Form mit Drehung und Spiegelung, der Schritt bisher von insgesamt, Höhe und Breite der endgültigen Form, Phase, Modus, Fortschritt zum nächsten Schritt, Alter, der letzte Grund, warum er nicht gewachsen ist, wie viele Blöcke er besitzt und verloren hat, und wie viele Stämme lose vom Stamm liegen (0, wenn er gesund ist). Ein gefällter Baum sagt, wie viele Blätter er noch freigeben muss. Sagt `no tree at x y z`, wenn keiner da ist. `grow n` (standardmäßig 1, höchstens 64) führt n Schritte auf einmal aus, zuerst die Setzlingsstufen, ohne Prüfung von Chance, Licht oder Bedingungen; Platz wird weiterhin geprüft. Bei einem passenden Setzling mit `trees` ohne Baum startet das erste `grow` ihn |

#### Tor-Befehle

*serverbefehle*

| Befehl                                    | Stufe | Was er macht                                                           |
| ----------------------------------------- | ----- | ---------------------------------------------------------------------- |
| `/rdplserver gate`, `gate list`           | 3     | Jedes Tor, seine Dimension, seinen Geltungsbereich und ob es offen ist |
| `/rdplserver gate check <player>`         | 3     | Welche Tore ein Spieler passiert hat                                   |
| `/rdplserver gate grant <player> <gate>`  | 3     | Ein Tor für einen Spieler öffnen                                       |
| `/rdplserver gate revoke <player> <gate>` | 3     | Es wieder schließen                                                    |

#### Befehle für synchronisierte Daten

*serverbefehle*

`<target>` ist `world` oder ein Spieler: ein Name oder ein Selektor, der genau einen Spieler auswählt. `<name>` ist der Name des Wertes. Jeder Befehl antwortet im Chat, und eine Setzung, die die Regeln ablehnen, wird dort und im Log gemeldet.

| Befehl                                                | Stufe | Was er macht                                                                                                                                                                                         |
| ----------------------------------------------------- | ----- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`        | 2     | Setzt einen deklarierten Wert, mit dem Typ, mit dem er deklariert wurde. Der Text darf Leerzeichen enthalten                                                                                         |
| `/rdplserver data set <target> <name> <type> <value>` | 2     | Setzt einen Wert und nennt seinen Typ, `text`, `number` oder `bool`. Ein Name ohne Datei braucht den Typ, und einer mit Datei braucht seinen eigenen Typ. Ein bool ist `true`, `false`, `1` oder `0` |
| `/rdplserver data add <target> <name> <amount>`       | 2     | Addiert eine Zahl zu einem Zahlenwert, ausgehend von seinem Standard oder 0. Ein Wert, der keine Zahl ist, wird abgelehnt                                                                            |
| `/rdplserver data remove <target> <name>`             | 2     | Entfernt den Wert, sodass wieder sein Standard oder nichts erscheint                                                                                                                                 |
| `/rdplserver data get <target> <name>`                | 2     | Sagt, was ein Lesen ergibt: bei einem Spieler dessen eigenen Wert, dann den der Welt, dann den Standard; bei der Welt ihren Wert, dann den Standard                                                  |
| `/rdplserver data list [target]`                      | 2     | Listet die gesetzten Werte eines Ziels auf, ohne Angabe die der Welt. Standardwerte werden nicht aufgelistet                                                                                         |
| `/rdplserver data team <team> set <name> <value>`     | 2     | Setzt einen deklarierten Wert für ein Team, vom Typ, mit dem er deklariert wurde. Ein Team, das nicht existiert, wird abgelehnt                                                                      |

#### Wegportal-Befehle

*serverbefehle*

| Befehl                                                        | Stufe | Was er macht                                                                                                                        |
| ------------------------------------------------------------- | ----- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2     | Die Ziele auf der Liste eines Spielers                                                                                              |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2     | Trägt das Wegportal an dieser Position in die Liste eines Spielers ein. Ohne Dimension zählt die des Absenders                      |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2     | Entfernt ein Ziel aus der Liste eines Spielers                                                                                      |
| `/rdplserver portway forget <player> all`                     | 2     | Leert die Liste eines Spielers                                                                                                      |
| `/rdplserver portway forget <player> network <name>`          | 2     | Entfernt die Ziele eines Netzes                                                                                                     |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2     | Schickt einen Spieler zum Wegportal dort, mit Mitnehmen, Tönen, Partikeln und der Ankunftskarte, aber ohne Tor, Preis und Wartezeit |
| `/rdplserver portway cooldown <player> <seconds>`             | 2     | Setzt, wie lange ein Spieler bis zur nächsten Reise warten muss. `0` löscht sie                                                     |

#### Vorgenerierungsbefehle

*serverbefehle*

| Befehl                        | Stufe | Was er macht                                                                                                        |
| ----------------------------- | ----- | ------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>` | 3     | Jeden Chunk in so vielen Chunks Umkreis erzeugen. Siehe [Vorgenerierung](07-generating-the-world.md#vorgenerierung) |
| `/rdplserver pregen status`   | 3     | Wie weit ein Lauf ist                                                                                               |
| `/rdplserver pregen stop`     | 3     | Ihn beenden                                                                                                         |

#### Spieler, Teams und Runden

*serverbefehle*

| Befehl                                                                                   | Stufe | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------------------------------------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [Spieler]`, `intro now`, `intro <Spieler> now`                        | 0     | Lässt das Welt-Intro beim nächsten Beitritt erneut abspielen, oder spielt es mit `now` sofort ab, so wie der Skriptaufruf `rdpl.playIntro()` es tut. Ohne Spieler gilt es für dich, und jeder Spieler darf es ausführen. Einen anderen Spieler zu nennen braucht Stufe 3. `now` tut nichts für einen Spieler auf einem Vanilla-Client, für einen, der das Intro schon liest, oder für einen ohne Seite für ihn. Abgelehnt wird es, wenn kein Pack ein Intro hat      |
| `/rdplserver sneak [on\|off]`                                                            | 0     | Schaltet das Schleichwachstum für dich ein oder aus, wo die Umgebung `growth.sneak.toggle` hat (ein Wort allein schaltet nichts um); anderswo meldet der Befehl nur, dass der Effekt aus ist. Jeder Spieler darf ihn ausführen                                                                                                                                                                                                                                       |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0     | Die Seiten, die ein Pack aufgestellt hat, und die Wege hinein und hinaus, nur angeboten, solange ein Pack Seiten aufstellt, siehe [Teams](08-game-modes.md#teams)                                                                                                                                                                                                                                                                                                    |
| `/rdplserver round start`, `round reset`, `round vote yes`, `round vote no`              | 0     | Eine Runde starten, die das Pack in einer Lobby hält, eine laufende Runde zurücksetzen oder dazu abstimmen lassen, und in einer Abstimmung stimmen, so weit die Wertung des Packs es erlaubt, und starten kann sie nur ein Spieler; Spielern nur angeboten, solange ein Pack Punkte führt, siehe [Wertung](08-game-modes.md#wertung)                                                                                                                                 |
| `/rdplserver card <rule> [players]`                                                      | 2     | Eine [Kartenregel](08-game-modes.md#karten) den genannten Spielern oder dir selbst zeigen, nach ihrer ID oder ihrem Dateinamen. `when`, `repeat` und `cooldown` werden übergangen                                                                                                                                                                                                                                                                                    |
| `/rdplserver card <Regel> [Spieler] key=value...`                                        | 2     | Wie der Befehl oben, und jedes `key=value` ersetzt `{key}` im Titel und in den Zeilen der Karte. Wörter nach einem Paar ohne `=` gehören zu dessen Wert                                                                                                                                                                                                                                                                                                              |
| `/rdplserver talk <number>`                                                              | 0     | Wählt im offenen Dialog eine Antwort nach ihrer Nummer. Die anklickbaren Antworten eines Vanilla-Clients führen ihn aus. [Dialoge](08-game-modes.md#dialoge)                                                                                                                                                                                                                                                                                                         |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2     | Öffnet einen Dialog für die genannten Spieler, mit der genannten Entität als Sprecher, über die ID oder den Dateinamen des Dialogs. Der Sprecher muss in derselben Welt und höchstens 8 Blöcke entfernt sein. [Dialoge](08-game-modes.md#dialoge)                                                                                                                                                                                                                    |
| `/rdplserver raid <raid> [Spieler oder x y z]`                                           | 3     | Startet den genannten [Raid](08-game-modes.md#raids) bei einem Spieler, an einer Position oder, ohne beides, bei dir, ohne Dorf. Wird abgelehnt, solange innerhalb von `reach` ein anderer Raid läuft                                                                                                                                                                                                                                                                |
| `/rdplserver raid <raid> base [Spieler]`                                                 | 3     | Startet den genannten [Raid](08-game-modes.md#raids) auf der Basis eines Spielers oder, ohne Angabe, auf der eigenen, so wie [Raids auf Basen und Spieler](08-game-modes.md#raids-auf-basen-und-spieler) es beschreibt. Wird abgelehnt, wenn keine Basis infrage kommt oder auf der Basis dieses Spielers bereits ein Raid läuft                                                                                                                                     |
| `/rdplserver raid <raid> player <Spieler>`                                               | 3     | Startet den genannten [Raid](08-game-modes.md#raids) bei diesem Spieler, wo auch immer er steht. Wird abgelehnt, solange bei diesem Spieler bereits ein Raid läuft                                                                                                                                                                                                                                                                                                   |
| `/rdplserver season <dimension> [name]`                                                  | 2     | Zeigt die aktuelle [Jahreszeit](06-the-world-1.md#jahreszeiten) der Dimension mit ihrem Tag und ihrem Platz im Jahr. Mit einem Namen verschiebt er die Uhr der Dimension auf den ersten Tag dieser Jahreszeit: Eine Dimension auf `ownDay` ändert nur ihren eigenen Tageszähler, eine auf `worldTime` verschiebt den Tageszähler der Oberwelt und damit jede Dimension auf dieser Uhr, und eine auf `totalTime` lehnt ab, da sich diese Uhr nicht verschieben lässt  |
| `/rdplserver team members [side]`                                                        | 0     | Die Spieler jeder Seite oder der genannten Seite in deren Farbe. Eine leere Seite wird als solche gemeldet                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver round scores`                                                               | 0     | Der Punktestand jeder Seite in dieser Runde, eine Zeile je Seite in deren Farbe, mit jedem Punkteziel der Runde                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver locks [player]`                                                             | 3     | Gibt aus, welche Gruppen der [Item-Sperren](04-crafting-loot-and-trade.md#item-sperren) für den Spieler offen sind und wie viele Rezepte die [Rezeptsperren](04-crafting-loot-and-trade.md#rezeptsperren) ihm versperren (die ersten zehn nach Name). Sagt es, wenn keine Sperren definiert sind                                                                                                                                                                     |
| `/rdplserver weight [player]`                                                            | 3     | Gibt das getragene Gewicht des Spielers aus, dazu Grenze, Stufe und Bewegungstempo, oder meldet, dass Gewichte von Items aus sind                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver weight held`                                                                | 3     | Gibt das Gewicht des Items in deiner Haupthand aus: je Stück, den ganzen Stapel und das Item allein, wenn es ein Behälter ist, der seinen Inhalt zählt                                                                                                                                                                                                                                                                                                               |
| `/rdplserver scriptdata list world`                                                      | 3     | Listet die Schlüssel der [Skriptdaten](09-control-1.md#skripte) der Welt auf. Sagt es, wenn sie leer ist                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata list player <player>`                                            | 3     | Listet die Schlüssel der Skriptdaten dieses online anwesenden Spielers auf                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver scriptdata list team <team>`                                                | 3     | Listet die Schlüssel der Skriptdaten dieses Teams auf. Das Team muss eines sein, das ein Pack definiert                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3     | Gibt den Wert eines Schlüssels aus: Text, eine Zahl oder wahr oder falsch. Wird abgelehnt, wenn der Schlüssel nicht gesetzt ist                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3     | Entfernt einen Schlüssel. Wird abgelehnt, wenn der Schlüssel nicht gesetzt ist                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3     | Entfernt jeden Schlüssel dieses Bereichs                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver diet <player> [get]`                                                        | 3     | Gibt aus, wie viele verschiedene Speisen der Spieler im Ernährungsgedächtnis hat und wie viele Speisen er je gegessen hat. Wird abgelehnt, wenn kein Pack eine [Ernährung](04-crafting-loot-and-trade.md#nahrungsvielfalt) definiert                                                                                                                                                                                                                                 |
| `/rdplserver diet <player> reset`                                                        | 3     | Setzt die gegessenen Speisen des Spielers auf den Ausgangszustand zurück und gibt danach die neuen Zahlen aus                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver hearts <player> [get]`                                                      | 3     | Gibt die aktuellen Herzen des Spielers und seine maximale Gesundheit aus                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver hearts <player> reset`                                                      | 3     | Setzt die Herzzähler des Spielers auf die Startherzen zurück, wie es ein Rundenreset tut: Verlustzähler bleiben, der Rest wird gelöscht. Gibt danach die neuen Herzen aus                                                                                                                                                                                                                                                                                            |
| `/rdplserver exposure <player> [get]`                                                    | 3     | Gibt jede [Exposition](05-creatures-and-hazards.md#expositionen) mit der aktuellen Stufe des Spielers und ihrer höchsten Stufe aus. Wird abgelehnt, wenn kein Pack eine Exposition definiert                                                                                                                                                                                                                                                                         |
| `/rdplserver exposure <player> reset`                                                    | 3     | Setzt jede Expositionsstufe und jeden Schadenstimer des Spielers zurück. Ein Spieler, der noch in der Quelle steht, bekommt seine Stufe beim nächsten Scan zurück                                                                                                                                                                                                                                                                                                    |
| `/rdplserver schedule list`                                                              | 3     | Listet jeden [Zeitplan](05-creatures-and-hazards.md#zeitpläne) mit seiner ID, der Funktion, die er ausführt, und wann er als Nächstes läuft: in wie vielen Ticks, dann täglich bei einem `at`-Zeitplan, oder nie wieder bei einem einmaligen Zeitplan, der schon gelaufen ist. Die ID ist die `id` der Datei, oder der Dateiname, wenn sie keine hat                                                                                                                 |
| `/rdplserver schedule run <id>`                                                          | 3     | Führt die Funktion dieses Zeitplans jetzt als Server aus, egal was seine Bedingungen sagen, und lässt seinen Timer unverändert                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver portal list <player>`                                                       | 2     | Das Portal, das sich der Spieler für jede Dimension merkt, und die Portale jeder geladenen Dimension, die der Spieler entzündet hat                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2     | Lässt den Spieler das gemerkte Portal dieser Dimension vergessen, oder das jeder Dimension ohne Argument oder mit `all`, sodass die nächste Überquerung eines von Grund auf findet oder baut. Der Spieler muss online sein                                                                                                                                                                                                                                           |
| `/rdplserver portway global list`                                                        | 2     | Die Haltestellen, die jeder Spieler kennt, also die Portways mit gesetztem `global`                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2     | Entfernt eine Haltestelle aus der gemeinsamen globalen Liste; `all` und `network <name>` funktionieren anstelle der Position                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver portway team <name> list`                                                   | 2     | Die Haltestellen, die ein Team teilt                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver environment [<Dimension> <Name>]`                                           | 2     | Eine Dimension auf eine ihrer [Umgebungen](06-the-world-1.md#umgebungen) umschalten oder mit `default` zurück auf ihr eigenes Aussehen. Ohne Angaben listet er jede Dimension mit Umgebungen und die, die sie gerade nutzt                                                                                                                                                                                                                                           |
| `/rdplserver reset`                                                                      | 3     | Setzt die Karte zurück, wie es ein Rundenende tut: Alle werden festgehalten, die Entities weggefegt, die Punkte gelöscht, `resetRuns` ausgeführt, die Spieler nach `resetSendsTo` gesetzt und freigegeben, und eine Runde öffnet mit dem Startzähler, wie die Reset-Einstellungen unter [Vorgenerierung](07-generating-the-world.md#vorgenerierung) beschreiben. Nicht von `/rdpl` durchgereicht                                                                     |
| `/rdplserver ownership sweep [dimension]`                                                | 3     | Lädt jeden gespeicherten Chunk, einen pro Tick, damit die Freigabe oder Entfernung der Blöcke verschwundener Seiten auch Chunks erreicht, die niemand besucht. Ohne Dimension werden alle Dimensionen durchlaufen, danach wird gezählt, wie viele Blöcke jeder Besitzer hält, und verschwundene Besitzer, die keine halten, werden vergessen; mit einer Dimension wird nur diese durchlaufen und nichts gezählt. Ein Neustart macht dort weiter, wo er aufgehört hat |
| `/rdplserver ownership status`                                                           | 3     | Wie weit der Durchlauf gekommen ist                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver ownership cancel`                                                           | 3     | Stoppt den Durchlauf                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver claim`                                                                      | 0     | Beansprucht den Chunk, in dem du stehst, für dein Team oder für dich selbst, wie `claimWho` es sagt. Braucht `command` in `methods`; die Stufe ist `commandLevel`                                                                                                                                                                                                                                                                                                    |
| `/rdplserver claim <radius>`                                                             | 0     | Beansprucht jeden freien Chunk in einem Quadrat von so vielen Chunks um dich, bis `commandRadius`. Belegte Chunks werden übersprungen und in der Antwort gezählt; der ganze Befehl wird abgelehnt, wenn das Quadrat das Limit überschreiten würde                                                                                                                                                                                                                    |
| `/rdplserver claim for <Team oder Spieler>`                                              | 2     | Beansprucht den Chunk, in dem du stehst, für ein anderes Team oder einen anderen Spieler, unter Umgehung des Limits, von `mustTouch`, `minDistance` und `spawnRadius`. Braucht `opLevel` zusätzlich zur Stufe des Befehls                                                                                                                                                                                                                                            |
| `/rdplserver unclaim`                                                                    | 0     | Gibt den Chunk frei, in dem du stehst, wenn er dir gehört. Ops dürfen auf diese Weise den Chunk eines anderen Besitzers freigeben                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver unclaim <radius>`                                                           | 0     | Gibt deine Chunks in einem Quadrat von so vielen Chunks um dich frei                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver unclaim all`                                                                | 0     | Gibt jeden Chunk frei, den dein Team oder du hältst                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver claims`                                                                     | 0     | Listet deine Claims nach Dimension und Chunk auf, zu Reihen gruppiert, mit Anzahl und Limit                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver claims <Team oder Spieler>`                                                 | 2     | Listet die Claims eines anderen Besitzers auf. Braucht `opLevel`                                                                                                                                                                                                                                                                                                                                                                                                     |

#### Orte anspringen

*serverbefehle*

| Befehl                              | Stufe                | Was er macht                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver locate <name>`         | 3                    | Die nächste Struktur, die ein Pack unter diesem `locateAs`-Namen gesetzt hat                                                                                                                                                                                                                                                                 |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Bringt dich zur nächsten, bei der noch niemand war, und sucht, ohne das Land auf dem Weg zu erzeugen. Ein Ort, den ein Pack mit `locateAs` angemeldet hat, ist der nächste gesetzte, ob besucht oder nicht. `temple` meint jedes verstreute Bauwerk: Wüsten- und Dschungeltempel, Hexenhütten und Iglus. Abgelehnt, solange Land gebaut wird |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Bringt dich weiter zur nächstgelegenen, zu der du in dieser Sitzung noch nicht gebracht wurdest, ob schon einmal besucht oder nicht. Eine im Umkreis von acht Chunks um dich wird übergangen; bei einem Ort eines Packs ist es der nächste, der mehr als 128 Blöcke entfernt ist                                                             |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Bringt dich zur vorherigen zurück und geht Schritt für Schritt durch das, wohin diese Sitzung dich geschickt hat                                                                                                                                                                                                                             |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Bringt dich zur nächsten Stelle dieses Bioms, angegeben mit seiner ID wie `minecraft:river`, und setzt dich auf seine Oberfläche; `next` und `back` wirken wie bei einer Struktur. Eine Funktion oder ein Befehlsblock darf jedes `goto` mit Stufe 2 ausführen                                                                               |

#### Spiele

*serverbefehle*

| Befehl                                                     | Stufe         | Was er macht                                                                                                                                                       |
| ---------------------------------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver game coin`                                    | 0             | Eine Münze werfen. Kopf zählt als 1, Zahl als 0                                                                                                                    |
| `/rdplserver game die <sides>`                             | 0             | Einen Würfel mit 2 bis 1000 Seiten werfen                                                                                                                          |
| `/rdplserver game die <name>`                              | 0             | Einen [Pack-Würfel](08-game-modes.md#würfel-und-decks) nach seinen Gewichten werfen                                                                                |
| `/rdplserver game dice <roll>`                             | 0             | Bis zu 100 Würfel werfen und zusammenzählen, etwa `2d6`, `d20` oder `3d8-2`. Jeder Würfel wird gezeigt                                                             |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0             | Zweimal würfeln und die höhere bzw. niedrigere Summe behalten. Ohne Angabe ist der Wurf `1d20`                                                                     |
| `/rdplserver game pick player`                             | 0             | Einen Spieler, der online ist, zufällig auslosen                                                                                                                   |
| `/rdplserver game pick team [team]`                        | 0             | Ein Scoreboard-Team zufällig auslosen, oder ein Mitglied des genannten Teams, das online ist                                                                       |
| `/rdplserver game deck draw <name>`                        | 0             | Eine Karte aus dem Rest eines Pack-Decks ziehen                                                                                                                    |
| `/rdplserver game deck left <name>`                        | 0             | Wie viele Karten das Deck noch hat                                                                                                                                 |
| `/rdplserver game deck shuffle <name>`                     | 2             | Alle Karten zurücklegen                                                                                                                                            |
| `/rdplserver game teamroll [roll]`                         | 0             | Jeder auf der Seite des Absenders würfelt, der höchste gewinnt, ein Gleichstand wird ausgelost. Ohne Teams würfelt der Absender allein                             |
| `/rdplserver game tiebreak [objective]`                    | 2             | Eine der an der Spitze gleichauf liegenden Seiten eines Ziels auslosen: des genannten, sonst des ersten Wertungsziels mit `tiebreak`, sonst des ersten             |
| `/rdplserver game board list`                              | 0             | Jedes Brett der Welt, mit seinem Spiel, seiner Position und seinem Stand                                                                                           |
| `/rdplserver game board start <game> <board> [x y z]`      | 2             | Ein Brett dort aufbauen, wo der Absender steht, oder an der angegebenen Position, und seine Figuren aufstellen                                                     |
| `/rdplserver game board end <board>`                       | 2             | Ein Brett und seine Figuren entfernen                                                                                                                              |
| `/rdplserver game board show <board>`                      | 0             | Die Stellung als Buchstaben, Reihe für Reihe, mit dem, der jede Seite führt, ihrer Zeit und wer am Zug ist                                                         |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0             | Eine Figur nach Feldnamen ziehen, etwa `e2 e4`, mit der Figur, zu der eine Umwandlung wird                                                                         |
| `/rdplserver game board resign <board>`                    | 0             | Die Partie aufgeben                                                                                                                                                |
| `/rdplserver game board draw <board>`                      | 0             | Ein Remis anbieten oder das Angebot der anderen Seite annehmen                                                                                                     |
| `/rdplserver game board takeback <board>`                  | 0             | Bitten, den letzten Zug zurückzunehmen, oder der Bitte der anderen Seite zustimmen                                                                                 |
| `/rdplserver game board ai <board> <side> <level>`         | 2             | Den Computer eine Seite auf einer Stufe von 1 bis 4 spielen lassen, oder mit 0 zurückgeben                                                                         |
| `/rdplserver game last [count]`                            | 0             | Die letzten Würfe, neueste zuerst: 10, oder die angegebene Zahl bis 50                                                                                             |
| `/rdplserver game <roll> store <objective>`                | die des Wurfs | Schreibt die Zahl des Wurfs in den eigenen Spielstand des Absenders für dieses Ziel                                                                                |
| `/rdplserver game <roll> audience <who>`                   | die des Wurfs | Überschreibt die Standardzuhörerschaft des Packs für diesen Wurf, wie unter der Tabelle beschrieben                                                                |
| `/rdplserver ender <player> list`                          | 3             | Listet die Slots im [Ender-Lager](03-blocks-and-items-1.md#behälter) des Spielers auf, online oder nicht                                                           |
| `/rdplserver ender <player> give`                          | 3             | Verschiebt den Item-Stapel in deiner Haupthand in das Ender-Lager des Spielers, füllt zuerst passende Stapel auf und sagt es, wenn kein Platz ist                  |
| `/rdplserver ender <player> take <slot>`                   | 3             | Verschiebt den Stapel in diesem Slot (ab 1 gezählt) in dein Inventar; was nicht passt, bleibt im Slot                                                              |
| `/rdplserver ender <player> clear [slot]`                  | 3             | Leert diesen Slot, oder ohne Slot das ganze Lager                                                                                                                  |
| `/rdplserver game pass`                                    | 0             | Den Zug der eigenen Seite früher beenden, wo eine Wertungsdatei ziehen lässt. Von einem Befehlsblock oder der Konsole endet der Zug der Seite, die gerade dran ist |

Jeder Wurf kann mit `store <objective>` enden, das seine Zahl in den eigenen Punktestand des Absenders in diesem Ziel schreibt, und mit `audience <who>`, das den Standard des Packs übergeht: `self`, `team` (die Seite des Absenders, ohne Teams nur der Absender), `all`, `radius <blocks>` (Spieler in derselben Welt in dieser Entfernung) oder `silent`, das nur speichert. `/rdpl game` wird dorthin weitergereicht.

### Wer goto benutzen darf

*befehle*

**`goto` öffnen.** Jeder Teil von `/rdplserver` braucht einen Operator, Stufe 3, außer `intro`, `team` und `round`, die jeder Spieler ausführen darf, wie in 1.12.2, und `game`, dessen Teile [eigene Stufen](#wer-game-benutzen-darf) tragen. Die drei `goto`-Formen sind das eine, worüber ein Pack entscheidet: Jede trägt eine eigene Berechtigungsstufe, die ein Pack senken darf, getrennt von den beiden anderen und vom Rest des Befehls. Ein Pack, das `reset` für Spieler erreichbar machen will, legt ihn auf einen Befehlsblock oder in eine Funktion, die auf Stufe 3 läuft.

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
| `gotoLevel`       | `goto <structure>`                                |
| `gotoNextLevel`   | `goto <structure> next`                           |
| `gotoBackLevel`   | `goto <structure> back`                           |
| `gotoPlaceLevels` | Ein einzelner benannter Ort, in allen drei Formen |

Der Wert ist die Berechtigungsstufe, die der Absender braucht. `3` (Operator) ist der Standard. `2` lässt auch Befehlsblöcke zu, ein Pack kann den Sprung also auf einen Knopf oder eine Druckplatte legen, ohne den Rest von `/rdplserver` freizugeben. `0` öffnet ihn für jeden Spieler. Die drei Einstellungen sind unabhängig: etwa `next` offen für Befehlsblöcke einer Dorfrundfahrt, während `back` bei den Operatoren bleibt. Ein Wert unter 0 zählt als 0 und einer über 4 als 4, und einem Operator wird `goto` selbst immer angeboten, was die Einstellungen auch sagen.

`gotoPlaceLevels` überschreibt die drei Einstellungen für einzelne Orte, als `name=stufe`-Einträge wie im Beispiel oben. Der Name ist das, was du hinter `goto` tippen würdest: ein Vanilla-Name wie `village` oder `mansion`, oder ein mit `locateAs` an einem Imprint-Eintrag angemeldeter Name. Groß-/Kleinschreibung spielt keine Rolle. Stufe `4` liegt über Operator und verschließt den Ort für alle, der Weg, einen einzelnen Ort zu verstecken, während `goto` sonst offen ist. Wegportale sind keine Orte für `goto`: Die Reise zwischen Wegportalen folgt den eigenen Schlüsseln des Wegportals, und `gotoPlaceLevels` gilt dafür nicht.

Ein Eintrag setzt eine Stufe für alle drei Formen dieses Ortes. Ein nicht gelisteter Ort fällt auf die drei Einstellungen oben zurück, und ein nirgends angemeldeter Name passt nie. Die Tab-Vervollständigung hält sich an dieselben Regeln: Nach `goto` werden nur die Orte angeboten, zu denen der Absender auch wirklich gebracht werden kann.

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

Den Dateinamen wählst du frei, und mehrere Dateien stapeln sich. Eine Datei fügt einen Slash-Befehl hinzu, den jeder tippen kann, der laut `permission` erlaubt ist, mit typisierten Argumenten, und sie führt beim Verwenden eine Funktion aus. Die Funktion läuft als der Spieler, der den Befehl getippt hat, mit Berechtigungsstufe 2 für die Befehle darin und ohne Chat-Ausgabe, oder als Server, wenn der Befehl von der Konsole oder einem Befehlsblock kommt. Befehle werden hinzugefügt, wenn der Server seine Befehle registriert.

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

| Schlüssel         | Pflicht                                 | Wert                    | Standard      | Was er macht                                                                                                                                                                                                      |
| ----------------- | --------------------------------------- | ----------------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`            | nein                                    | Text                    | der Dateiname | Das Wort, das nach dem Schrägstrich getippt wird: Kleinbuchstaben, Ziffern und Unterstriche. Alles andere wird ins Log geschrieben und die Datei ignoriert. Ebenso ein Name, den schon ein anderer Befehl benutzt |
| `runs`            | eins von `runs`, `script`, `scriptFile` | Funktions-ID            | keiner        | Die Funktion, die läuft. Eine Datei mit keinem der drei wird ignoriert, und das Log sagt es. Eine Funktion, die kein Pack bereitstellt, wird bei jeder Benutzung des Befehls ins Log geschrieben                  |
| `permission`      | nein                                    | ganze Zahl `0` bis `4`  | `2`           | Die nötige Berechtigungsstufe. `0` lässt jeden Spieler ihn benutzen, `2` lässt auch Befehlsblöcke zu, `3` ist ein Operator. Eine Zahl außerhalb von `0` bis `4` wird ins Log geschrieben, und `2` wird benutzt    |
| `args`            | nein                                    | Liste von Objekten      | keine         | Die Argumente in der Reihenfolge, in der sie getippt werden. Siehe unten                                                                                                                                          |
| `requires`        | nein                                    | Liste von Mod-IDs       | keine         | Die Datei wird übersprungen, solange nicht jede davon geladen ist. Einträge `config:` und `file:` funktionieren wie überall sonst                                                                                 |
| `script`          | eins von `runs`, `script`, `scriptFile` | Text                    | keiner        | Inline-JavaScript, das statt einer Funktion läuft                                                                                                                                                                 |
| `scriptFile`      | eins von `runs`, `script`, `scriptFile` | Pfad                    | keiner        | Ein Pfad unter `scripts/` im selben Namespace, der auf `.js` endet.                                                                                                                                               |
| `side`            | nein                                    | `server` oder `client`  | `server`      | `client` macht einen Befehl, der auf dem eigenen Spiel des Spielers läuft, siehe unten                                                                                                                            |
| `show`, `hide`    | nein                                    | Liste von HUD-Datei-IDs | keiner        | Nur bei `side` `client`: HUD-Elemente, die gezeigt oder ausgeblendet werden                                                                                                                                       |
| `sound`           | nein                                    | Sound-Event-ID          | keiner        | Nur bei `side` `client`: Sound, der abgespielt wird                                                                                                                                                               |
| `volume`, `pitch` | nein                                    | Zahl                    | `1.0`         | Nur bei `side` `client`: wie der Sound abgespielt wird                                                                                                                                                            |

Eine Befehlsdatei braucht genau eins von `runs`, `script` und `scriptFile`, außer ein Client-Befehl mit `show`, `hide` oder `sound`, der keins braucht. Eine Datei ohne davon wird ignoriert, ebenso eine mit mehr als einem, und das Log sagt es. Ein Script-Befehl bekommt jedes Argument als Variable gleichen Namens: eine ganze Zahl bei `int`, eine Dezimalzahl bei `number`, Text bei den übrigen, und nichts, wenn das Argument weggelassen wurde oder keine Zahl ist. Kein Argument darf `rdpl` oder `sender` heißen, denn das Script bekommt diese beiden ebenfalls. `sender.reply(text)` antwortet dem, der den Befehl benutzt hat, `sender.getName()` ist sein Name, `sender.isPlayer()` sagt, ob es ein Spieler ist, und `sender.player()` ist dieser Spieler oder nichts. Ein Script, das fehlschlägt, nicht kompiliert oder die Zeitgrenze überschreitet, lässt den Befehl mit `The command /<name> failed; the server log names the script` antworten, und das Script wird dabei nicht abgeschaltet.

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

Die Argumente sind echte Befehlsargumente, der Spieler sieht sie also beim Tippen, und ein Wert, der nicht passt, wird abgelehnt, bevor die Funktion läuft. Tippt man zu wenige Argumente oder zu viele, wenn das letzte nicht `text` ist, erscheint die Verwendungszeile, etwa `/giveruby [who] [count] [note]`, mit Pflichtargumenten in spitzen und optionalen in eckigen Klammern. Ein `string`- oder `text`-Wert, der mit `@` beginnt oder eines der Zeichen `{ } " \` oder einen Zeilenumbruch enthält, wird mit der Verwendungszeile abgelehnt, damit ein Spieler keinen Selektor oder zusätzlichen Befehlstext in die Funktion schmuggeln kann. Eine `number` wird als reine Ziffern weitergegeben. Bevor die Funktion läuft, wird jedes `$(name)` darin durch den Wert des Arguments ersetzt, Zeile für Zeile, und eine Zeile, die mit `$` beginnt, verliert dieses `$`. Ein `$(name)`, zu dem der Befehl kein Argument hat, bleibt wie geschrieben, und das Log nennt es beim Laden der Befehle. Eine Funktion, die sich mit den eingesetzten Werten nicht mehr parsen lässt, wird protokolliert, und nichts wird ausgeführt.

Ein Client-Befehl läuft im eigenen Spiel des Spielers, daher darf ihn jeder benutzen, und `permission` begrenzt ihn nicht. Er kann `runs` nicht verwenden. Einer, der den Namen eines Server-Befehls teilt, verschwindet nach einem Neuladen aus der Tab-Vervollständigung, bis der Server seine Befehle erneut sendet.

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

Mit einem Script läuft das Script zuerst, im Script-Objekt `rdpl` des Clients mit `player` und den Argumenten, sodass es `rdpl.chat(text)`, `rdpl.stage(tag)`, `rdpl.season()` und `rdpl.weight()` nutzen kann. Ein Ergebnis `"cancel"` überspringt das `show`, `hide` und `sound` der Datei. Ein Server-Befehl, der eines von `show`, `hide`, `sound`, `volume` oder `pitch` nutzt, wird geloggt und ignoriert. Unter `vanillaClients` gibt es keine Client-Befehle.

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

| Schlüssel | Pflicht | Wert                      | Standard                             | Was er macht                                                                                                                                                                                                                                                     |
| --------- | ------- | ------------------------- | ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | ja      | Befehlsname               |                                      | Der Befehl, der gestoppt wird, ohne Schrägstrich geschrieben, etwa `home` oder `tp`. Ein Alias des Befehls zählt auch. Eine Datei ohne Namen wird ignoriert. `rdpl` und `rdplserver` lassen sich nicht sperren, und die Datei wird mit einer Log-Zeile ignoriert |
| `when`    | nein    | Objekt                    | immer                                | Die Sperre stoppt den Befehl nur, solange diese Bedingungen zutreffen. Dieselben Schlüssel wie bei [When](08-game-modes.md#when) einer Karte                                                                                                                     |
| `unless`  | nein    | Objekt                    | keine                                | Die Sperre lässt den Befehl durch, solange diese Bedingungen zutreffen, und stoppt ihn sonst. Dieselben Schlüssel wie `when`                                                                                                                                     |
| `message` | nein    | Sprachschlüssel oder Text | vanillas Text für unbekannte Befehle | Wird dem gestoppten Spieler rot angezeigt. Text ohne Leerzeichen, der einen Punkt enthält, wird als Sprachschlüssel gelesen, alles andere wird unverändert angezeigt                                                                                             |

Ein Befehl wird gestoppt, wenn `when` zutrifft oder fehlt, und `unless` nicht zutrifft oder fehlt. Eine Datei mit keinem der beiden Schlüssel stoppt den Befehl für alle, und das Log warnt davor. Ein leeres `when` oder `unless` wird ins Log geschrieben und ignoriert. Sperren gelten nur für Spieler: die Konsole und Befehlsblöcke werden nie gestoppt, und das Log vermerkt jeden Stopp mit Datei, Befehl und Spieler. Die erste Sperre, die einen Befehl stoppt, ist die einzige, die spricht. Bei `unless` gibst du die Bedingung an, die der Spieler erfüllen muss, um den Befehl zu benutzen; bei `when` die Bedingung, unter der er gesperrt ist.

## Gut zu wissen

*referenz*

- KubeJS und CraftTweaker laufen nach RDPL, ihre Änderungen gewinnen also weiterhin.
- Rezepte, Beutetabellen, Fortschritte und Funktionen sind hier die eigenen Datendateien des Spiels, `/reload` nimmt also eine Änderung auf und `/rdpl reload` eine neue Datei.
- Verwenden zwei Packs denselben Namen für etwas, gewinnt der letzte Pack, und das Log sagt `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`.
- Ein `mod_event`- oder `hook`-Skripteintrag, der abbricht, stoppt die Einträge danach, wie jedes andere Skriptereignis auch. `stopOnCancel` in der Kategorie `scripts`: `false` führt sie alle aus und bricht ab, sobald einer von ihnen abgebrochen hat.
- Eine Struktur, die schon generiert wurde, bleibt geladen, bis du die Welt verlässt.
- Groß- und Kleinschreibung im Dateinamen zählt. Passt die Schreibweise deiner Datei nicht zu dem, wonach das Spiel gefragt hat, lädt RDPL sie trotzdem, warnt dich aber, denn unter Linux würde sie überhaupt nicht gefunden.
- Leg eine `pack.png` in `rdploader`, um dem Pack ein Symbol zu geben. Ohne eine zeigt es das RDPL-Symbol.
- Der Ordner lässt sich mit der Option `rootDirectory` in `config/resourcedatapackloader-common.toml` verschieben oder umbenennen. Ein absoluter Pfad geht auch, und es braucht einen Neustart.
- Ein Modell, das ein fertiges Vanilla-Modell nennt, erbt auch Vanillas Texturen. Eltern-Modelle wie `cube_all` und `cross` nehmen ihre Texturen aus dem Modell, das sie nennt, und sind unproblematisch.
- Die Telemetrie des Spiels ist abgeschaltet, solange `privacy` in der Kategorie `tweaks` `true` ist, was der Standard ist: kein Telemetrie-Ereignis wird gesendet oder protokolliert. Bei `privacy` auf `false` sendet das Spiel Telemetrie wie üblich.
- Der Warnhinweis zu sicherem Chat wird standardmäßig über `hiddenToasts` ausgeblendet, sodass beim Betreten eines Servers, der keinen sicheren Chat erzwingt, nichts erscheint. Seine ID, `unsecure_server_warning`, erscheint, bevor die Liste eines Servers ankommt, daher entscheidet die eigene `hiddenToasts`-Einstellung jedes Spielers darüber.
- Eine geänderte Pack-Option wird von der Welt gemerkt, die sie ändert; lässt die Änderung Inhalte der Welt unregistriert zurück, wird die Welt in den `backups`-Ordner des Spiels gesichert, bevor sie wieder geöffnet wird, und bleibt geschlossen, wenn diese Sicherung fehlschlägt.

## Wenn etwas nicht funktioniert

*referenz*

**Sieh zuerst in `logs/rdpl.log`.** Alles, was RDPL tut, landet dort statt im Hauptlog. Fortschritte, Beutetabellen, Rezepte, Funktionen, Strukturen und jeder Inhalt werden mit dem Pack protokolliert, aus dem sie kamen, und alles Fehlerhafte mit dem Grund.

**Fehler werden den Operatoren gemeldet.** Verursacht ein Pack beim Laden oder im Betrieb einen Fehler (eine Datei, die sich nicht parsen lässt, ein Skript, das abbricht, ein fehlerhaftes Rezept oder eine fehlerhafte Beutetabelle), bekommt jeder online Operator (Berechtigungsstufe 2 oder höher) eine Chat-Zeile: "<pack> hatte Fehler, weitere Informationen stehen in der rdpl.log". Ein Operator, der offline ist, bekommt sie beim nächsten Einloggen. Jedes Pack wird pro Neuladen einmal gemeldet, und dieselbe Zeile landet kurz nach dem Serverstart auch in `logs/latest.log`. Die Zeile sagt, welches Pack man sich ansehen sollte; `rdpl.log` sagt, was falsch ist.

**Bei Texturen und anderen Assets ist es anders.** Nach ihnen wird viel zu oft gefragt, um sie einzeln zu protokollieren, stattdessen listet `/rdpl unused` die Dateien in deinen Packs auf, nach denen nichts gefragt hat. Führ ihn aus, wenn das Spiel fertig geladen hat. Nach einer Datei mit dem richtigen Pfad wird immer gefragt, alles Aufgelistete ist also meist ein Tippfehler, bedenke aber, dass manche Dateien nur bei Bedarf laden, etwa andere Sprachen als die, in der du spielst.

**Eine Zip ohne `assets`- oder `data`-Verzeichnis darin wird übersprungen,** ebenso jeder Ordner in `rdploader`, und das Log sagt es. Eine Zip, deren oberste Ebene ein einzelner Ordner um sie herum ist, wird genauso übersprungen.

**`/rdpl which minecraft:textures/block/stone.png`** sagt dir genau, welches Pack eine Datei liefert und was es dabei verdeckt.

**Ein für 1.12.2 geschriebenes Pack wird über die Portierung gelesen.** Siehe [Packs für 1.12.2](02-how-packs-work.md#packs-für-1122); das Log nennt jede Datei, die es verschoben, weggelassen oder nicht übernehmen konnte.

## Bonus: Vanilla-Tweaks

*referenz*

Kleine Änderungen daran, wie Vanilla sich verhält, jede über die Config-Kategorie `tweaks` schaltbar.

| Option                 | Standard | Was sie macht                                                                                                                                                                                                                   |
| ---------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`   | `true`: Blätter, die ihren Baum verlieren, zerfallen binnen einer Sekunde. `false`: Sie warten auf Random-Ticks, wie in Vanilla                                                                                                 |
| `lenientPaths`         | `true`   | `true`: Pfade lassen sich unter einem Block anlegen und bleiben liegen, wenn einer darübergesetzt wird. `false`: Ein Pfad mit einem darübergesetzten Block wird wieder Erde, wie in Vanilla                                     |
| `unbreakableSpawners`  | `false`  | `true`: Mobspawner lassen sich weder abbauen noch sprengen. Der Kreativmodus entfernt sie weiterhin. Braucht einen Neustart. `false`: Spawner werden wie in Vanilla abgebaut und gesprengt                                      |
| `experimentalWarning`  | `false`  | `true`: Die Warnung des Spiels vor experimentellen Einstellungen zeigen, wenn eine Welt erstellt oder geöffnet wird. `false`: Sie wird beantwortet, als hättest du auf Fortfahren geklickt                                      |
| `privacy`              | `true`   | `true`: Schaltet die Telemetrie des Spiels ab; siehe [Gut zu wissen](#gut-zu-wissen). `false`: Die Telemetrie bleibt dem Spiel überlassen                                                                                       |
| `hideRecipeBookButton` | `false`  | `true`: Entfernt die Rezeptbuch-Schaltfläche aus den Inventar- und Werkbank-Oberflächen und hält das Rezeptbuch dort geschlossen. `false`: Die Schaltfläche und das Rezeptbuch funktionieren wie gewohnt                        |
| `darkSplash`           | `true`   | `true`: Dunkler Ladebildschirm mit dem Logo des Pack-Loaders; die Option Monochromes Logo des Spiels wird für den nächsten Start auf `true` gesetzt. `false`: Der Ladebildschirm wird so gezeichnet, wie das Spiel ihn zeichnet |

Vier weitere sitzen in der Kategorie `content` statt in `tweaks`:

| Option                       | Standard | Was sie macht                                                                                                                                                                           |
| ---------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`      | Wie hoch Vanilla-Kakteen wachsen                                                                                                                                                        |
| `caneMaxHeight`              | `3`      | Wie hoch Vanilla-Zuckerrohr wächst                                                                                                                                                      |
| `fluidRules`                 | `true`   | `true`: Liest `fluid_rules/*.json`, die Reaktionen an Vanilla-Wasser und -Lava hängen. `false`: Diese Dateien werden nicht gelesen, und Vanilla-Wasser und -Lava haben keine Reaktionen |
| `fluidReactionsPerChunk`     | `16`     | Reaktionspunkte, die ein Chunk pro Tick ausgeben darf. Eine Blockänderung kostet 1, eine Funktion 4 und eine Explosion 16                                                               |
| `fluidReactionsPerDimension` | `256`    | Reaktionspunkte, die eine Dimension pro Tick ausgeben darf, über alle ihre Chunks zusammen                                                                                              |
| `fluidWatched`               | `4096`   | Höchstzahl der Flüssigkeitskontakte auf der Beobachtungsliste pro Dimension, für Reaktionen, die vom Budget zurückgehalten werden oder in einem Intervall neu geprüft werden            |
| `shovelPaths`                | `true`   | `true`: Eine Schaufel macht aus Blöcken mit `behavesAs`-Pfad einen Pfad, und Schleichen macht das rückgängig. `false`: Eine Schaufel macht aus diesen Blöcken keinen Pfad               |
| `hoeTilling`                 | `true`   | `true`: Eine Hacke pflügt Blöcke mit `behavesAs` till. `false`: Eine Hacke pflügt diese Blöcke nicht                                                                                    |

**Nichts davon erreicht ein Pack.** Diese Optionen ändern nur Minecrafts eigene Kakteen, Zuckerrohre, Blätter und Pfade. Ein Block, den dein Pack mit `"type": "cane"` definiert, bringt seinen eigenen `growth`-Abschnitt mit und wächst auf die Höhe, die du ihm gegeben hast, egal was sonst installiert ist.

### Unzerstörbare Spawner

*bonus: vanilla-tweaks*

`unbreakableSpawners` gibt dem Mobspawner-Block die Werte von Grundgestein: eine unzerstörbare Härte und einen Explosionswiderstand, den nichts übersteht. Ein Spieler bekommt keinen abgebaut, egal wie gut die Spitzhacke ist, und weder Creeper noch TNT noch eine Pack-Entity mit `explodes` reißen einen weg. Der Kreativmodus entfernt sie weiterhin, genau wie er Grundgestein weiterhin entfernt, ein Pack-Autor sperrt sich also nie aus dem eigenen Bau aus. Es braucht einen Neustart, weil die Werte des Blocks beim Registrieren gesetzt werden.

**Es geht um den Block, nicht um den einzelnen Spawner.** Es gibt keinen Schalter pro Spawner. Die Option ändert `minecraft:spawner` selbst, sie erreicht also jeden Spawner der Welt auf einmal: die Vanilla-Strukturen, die einen setzen, jeden, den ein Mod setzt, und jeden, den deine eigenen Packs setzen. Ein Spawner in einer deiner `.nbt`-Vorlagen, gesetzt von einem `imprint`-Eintrag, ist ein gewöhnlicher Spawnerblock mit seiner eigenen Block-Entity, er ist also abgedeckt, sobald die Option `true` ist.

## Schlüssel, die nicht übernommen wurden

*referenz*

Was ein Pack für 1.12.2 schreiben kann, diese Version aber nicht liest, und warum. Ein Pack, das einen davon schreibt, lädt trotzdem; der Schlüssel bewirkt nichts. Eine Zeile mit *noch nicht übernommen* kam in 1.12.2 hinzu, nachdem dieser Teil portiert war, und soll noch folgen. Jede andere Zeile kann oder muss auf dieser Engine nicht übernommen werden. Die Tabelle wird aktuell gehalten, während sich die Linien weiterentwickeln.

`<namespace>/blocks/*.json`

```json
{
  "type": "basic",
  "meta": 0,
  "oreDict": "oreRuby",
  "modelMeta": 0,
  "variants": { "ruby_ore": { "hardness": 3.0 } }
}
```

`<namespace>/biomes/*.json`

```json
{
  "id": 5,
  "baseHeight": 0.2,
  "heightVariation": 0.1
}
```

`<namespace>/dimensions/*.json`

```json
{
  "id": 7,
  "suffix": "_ruby",
  "keepLoaded": true
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "rubicHeightLimit": 512,
    "regionCacheLimit": 64,
    "deepRavines": true,
    "oreVeins": true,
    "readCofhWorldFiles": true,
    "loadingScreenPercent": true,
    "disableOptimizations": true,
    "fixTinkersModelErrors": true,
    "modernChestPlacement": false
  }
}
```

`<namespace>/entities/*.json`

```json
{
  "entity": "minecraft:cow",
  "galacticraft": true
}
```

`<namespace>/overrides/<target>/<name>.json`

```json
{
  "harvestTool": "shears"
}
```

`<namespace>/villagers/*.json`

```json
{
  "careers": ["farmer"]
}
```

`<namespace>/trades/*.json`

```json
{
  "trades": [
    { "profession": "minecraft:farmer", "career": "farmer", "buy": { "item": "minecraft:wheat" }, "sell": { "item": "minecraft:emerald" } }
  ]
}
```

`<namespace>/gamerules/*.json`

```json
{
  "minecraft:overworld": { "gameLoopFunction": "mypack:tick" }
}
```

`<namespace>/biomes/*.json`

```json
{
  "placement": { "villageSpawn": true }
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "oreDictionary": true,
    "disableOverrides": false,
    "tolerateMissingInAdvancements": true,
    "terrainWorldTypes": ["default"],
    "terrainWorldTypesAreBlacklist": false,
    "pregenKeepLoaded": true,
    "pregenPauseAbove": 90,
    "pregenMillisPerRound": 50,
    "pregenRelightSays": "Relighting",
    "hurryWritesAbove": 100,
    "rubicWorldDimensions": ["minecraft:overworld"],
    "rubicWorldDimensionsAreBlacklist": false,
    "verticalCubeLoadDistance": 8,
    "cubeGCInterval": 20,
    "cubeGenMillisPerRound": 20,
    "cubesSentPerTick": 25
  }
}
```

| Schlüssel                                                                                                                                                           | Wo                                                                                                  | Warum                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`                                                                                                                                                              | Blöcke, Items, Worldgen, Block-Drops                                                                | Seit dem Flattening tragen IDs keine Metadaten. Die Portierung schickt jedes `name:meta` durch die Datenfixer des Spiels und verwirft den Schlüssel                                                                                                                                                                                                                                                                                    |
| `oreDict`                                                                                                                                                           | Blöcke, Items, Ofen, Brennstoffe, Filter eines Entity-Lagers                                        | Das Ore Dictionary gibt es nicht mehr. Die Portierung macht daraus `tags` auf den Konventions-Tags, bei einem Brennstoff oder einem Filtereintrag eines Lagers `tag`                                                                                                                                                                                                                                                                   |
| `galacticraft`                                                                                                                                                      | Entity-Varianten                                                                                    | Für diese Version gibt es kein Galacticraft. Das Gegenstück für Ad Astra ist das `adastra`-Objekt einer Variante und der `adastra`-Block einer Dimension, siehe Ad Astra-Raketen und Ad Astra-Planeten                                                                                                                                                                                                                                 |
| `oreDictionary`                                                                                                                                                     | Einstellungen                                                                                       | Das Ore Dictionary gibt es nicht mehr, also auch keine Ore-Dictionary-Dateien, die sich abschalten ließen. Tags übernehmen seine Aufgabe, und die Portierung schreibt sie aus dem `oreDict` eines Packs                                                                                                                                                                                                                                |
| `modelMeta`                                                                                                                                                         | Blöcke                                                                                              | Modelle werden pro Variante erzeugt, es gibt also keine Metadaten, nach denen sie sich zuordnen ließen                                                                                                                                                                                                                                                                                                                                 |
| `disableOverrides`, `tolerateMissingInAdvancements`                                                                                                                 | Einstellungen                                                                                       | Ein Datenpaket ersetzt ein Vanilla-Rezept oder einen Vanilla-Fortschritt, indem es eines unter demselben Namen mitliefert                                                                                                                                                                                                                                                                                                              |
| `#CONSTANT`-Itemnamen                                                                                                                                               | Rezepte                                                                                             | Rezeptkonstanten lagen in der `_constants.json` eines 1.12.2-Mods, die kein Pack mitbringt und kein Mod dieser Version hat. Nenne das Item oder den Tag, für den die Konstante stand                                                                                                                                                                                                                                                   |
| `harvestTool` außer `pickaxe`, `axe`, `shovel`, `hoe` und `sword`                                                                                                   | Eigenschaften überschreiben                                                                         | Werkzeuge bauen hier über Block-Tags ab, und nur diese fünf haben einen. Eine Werkzeugklasse, die sich ein 1.12.2-Mod ausgedacht hat, hat keinen Tag, in den man schreiben könnte, also bleiben die Werkzeuge des Blocks unberührt, und das Log sagt es                                                                                                                                                                                |
| `careers`                                                                                                                                                           | Dorfbewohner                                                                                        | Seit 1.14 gibt es keine Karrieren mehr, also wird jede Karriere eine eigene Dorfbewohner-Datei                                                                                                                                                                                                                                                                                                                                         |
| `career`                                                                                                                                                            | Handelsangebote, Entities                                                                           | Keine Karrieren; nenne den Beruf selbst. Ein Handelsangebot, das einen Vanilla-Beruf aus 1.12.2 mit seiner Karriere nennt, geht an den Beruf, zu dem diese Karriere geworden ist                                                                                                                                                                                                                                                       |
| `gameLoopFunction`                                                                                                                                                  | Spielregeln                                                                                         | Die Spielregel gibt es nicht mehr; das Funktions-Tag `#minecraft:tick` führt eine Funktion jeden Tick aus, und die Portierung schreibt eines                                                                                                                                                                                                                                                                                           |
| `id`                                                                                                                                                                | Biome, Dimensionen                                                                                  | Biome und Dimensionen kennt man an ihrer Ressourcen-Location, nie an einer Zahl                                                                                                                                                                                                                                                                                                                                                        |
| `suffix`, `keepLoaded`                                                                                                                                              | Dimensionen                                                                                         | Der Speicherordner folgt dem Namen der Dimension. Nur die Oberwelt hat Spawn-Chunks, eine Dimension, die geladen bleiben muss, bekommt also ein `forceload`                                                                                                                                                                                                                                                                            |
| `baseHeight`, `heightVariation`                                                                                                                                     | Biome                                                                                               | Die Geländehöhe gehört den Noise-Einstellungen, nicht dem Biom                                                                                                                                                                                                                                                                                                                                                                         |
| `placement.villageSpawn`                                                                                                                                            | Biome                                                                                               | Dorfbewohner kommen mit der Dorfstruktur selbst                                                                                                                                                                                                                                                                                                                                                                                        |
| `rubicWorld`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist`, `verticalCubeLoadDistance`, `cubeGCInterval`, `cubeGenMillisPerRound`, `cubesSentPerTick` | Rubic-Welten                                                                                        | Die Rubic-Welt war der Weg von 1.12.2 über eine 256 Blöcke hohe Welt hinaus. Hier legen `minHeight` und `maxHeight` einer Dimension ihre Größe fest, und das Chunk-System streamt sie                                                                                                                                                                                                                                                  |
| `rubicHeightLimit`                                                                                                                                                  | Rubic-Welten                                                                                        | Die Höhengrenze der Rubic-Welt ist mit ihr gegangen; `minHeight` und `maxHeight` einer Dimension legen ihre Größe stattdessen fest, ohne eigene Grenze zum Anheben                                                                                                                                                                                                                                                                     |
| `regionCacheLimit`                                                                                                                                                  | Rubic-Welten                                                                                        | Sein Cache für die offenen Regionsdateien einer Rubic-Welt ist mit der Rubic-Welt gegangen; das Chunk-System hier verwaltet seine eigenen Dateien                                                                                                                                                                                                                                                                                      |
| `deepRavines`, `oreVeins`                                                                                                                                           | die tiefe Welt                                                                                      | Das eigene Gelände der Engine reicht schon unter y 0, mit eigenen Schluchten und großen Erzadern                                                                                                                                                                                                                                                                                                                                       |
| ein `fixedBiome` mit einer Nummer über 39 in einem angepassten `generatorOptions`                                                                                   | Einstellungen                                                                                       | Es nennt ein Biom, das diese Version nicht zuordnen kann                                                                                                                                                                                                                                                                                                                                                                               |
| `terrainWorldTypes`, `terrainWorldTypesAreBlacklist`                                                                                                                | Einstellungen                                                                                       | Welttypen sind hier Welt-Presets, und eine Weltvorlage nennt ihr eigenes                                                                                                                                                                                                                                                                                                                                                               |
| `lake` und `dungeon` in einem Flachwelt-Text                                                                                                                        | Einstellungen, Dimensionen                                                                          | Wasserseen gibt es im Spiel seit 1.18 nicht mehr, und nur das waterLakeChance der Oberwelt bringt sie zurück. Verliese kommen auf einer Flachwelt mit `decoration` und nicht für sich allein                                                                                                                                                                                                                                           |
| `inherit` als Quelle der `biomes` einer `flat`- oder `void`-Dimension                                                                                               | Dimensionen                                                                                         | Ein Flachwelt-Generator hat nur ein einziges Biom, eine solche Dimension nimmt also das, das ihr Flachwelt-Text nennt, oder die Ebene                                                                                                                                                                                                                                                                                                  |
| im Code erzeugte Dimension eines anderen Mods in `flatBedrockDimensions` oder `voidWorldDimensions`                                                                 | Einstellungen                                                                                       | Grundgestein und Leere werden in das erzeugte Welt-Preset, die eigenen Dimensionsdateien eines Packs und, für eine Dimension, die ein anderer Mod in einer Dimensionsdatei unter `data/<Namespace>/dimension` definiert, in eine erzeugte Überschreibung dieser Datei geschrieben. Eine Dimension, die ein anderer Mod im Code macht, ist außer Reichweite: RDPL schreibt eine Warnung mit ihrem Namen und lässt ihr Gelände unberührt |
| Welttyp eines Mods, oder `debug_all_block_states`, als `worldType`                                                                                                  | Einstellungen                                                                                       | Welttypen sind heute Welt-Presets, und die geformte Welt baut auf dem spieleigenen Noise von default, largebiomes, amplified oder flat auf. Eine Debug-Welt hat kein Gelände, das sich formen ließe                                                                                                                                                                                                                                    |
| `pregenKeepLoaded`, `pregenPauseAbove`, `pregenMillisPerRound`, `pregenRelightSays`, `hurryWritesAbove`                                                             | Vorgenerierung                                                                                      | Sie stimmten den Chunk-Schreiber und den Relight-Durchlauf von 1.12.2 ab. Das Chunk-System hier beleuchtet Land beim Erzeugen und schreibt nach eigenem Takt                                                                                                                                                                                                                                                                           |
| `readCofhWorldFiles`                                                                                                                                                | Einstellungen                                                                                       | CoFH World und sein eigenes Dateiformat gibt es auf dieser Engine nicht. Diese Dateien in ein Pack zu übersetzen, wie es schon 1.12.2 empfahl, ist weiterhin der Weg dorthin                                                                                                                                                                                                                                                           |
| `name:meta` in `villagePathLamp*`                                                                                                                                   | Dörfer                                                                                              | IDs tragen keine Metadaten, daher wird ein Laternenblock mit seinem Zustand in eckigen Klammern geschrieben, und Blockdaten in geschweiften Klammern werden weiter gelesen                                                                                                                                                                                                                                                             |
| `harvestTool` mit `shears` oder einer Werkzeugklasse eines Mods                                                                                                     | Blöcke                                                                                              | Ein Werkzeug liest hier Block-Tags, keinen Klassennamen, also antwortet nichts darauf. Nenne den Block-Tag des Mod-Werkzeugs unter `tags` der Variante                                                                                                                                                                                                                                                                                 |
| Tab-Label eines anderen Mods in `creativeTab`                                                                                                                       | Blöcke, Items, Flüssigkeiten                                                                        | Ein Tab wird heute über seine ID erkannt, ein bloßes Label gilt also als Tab des eigenen Packs. Nenne den Tab des Mods mit seiner ID, etwa `modid:main`                                                                                                                                                                                                                                                                                |
| `modernChestPlacement`                                                                                                                                              | Vanilla-Tweaks                                                                                      | Das Spiel verbindet Truhen seit 1.13 selbst so: Eine Truhe schließt sich nur an eine einzelne Truhe daneben an, die in dieselbe Richtung schaut, und beim Schleichen bleibt sie einzeln                                                                                                                                                                                                                                                |
| `loadingScreenPercent`                                                                                                                                              | Einstellungen                                                                                       | Der Ladebildschirm des Spiels zeigt beim Laden einer Welt schon selbst, wie weit der Spawn-Bereich fertig ist                                                                                                                                                                                                                                                                                                                          |
| `disableOptimizations`                                                                                                                                              | Einstellungen                                                                                       | Der Schlüssel schaltete die Optimierungen für Vorgenerierung und Generierung von 1.12.2 ab. Sie waren für jene Engine geschrieben und haben hier kein Gegenstück                                                                                                                                                                                                                                                                       |
| `fixTinkersModelErrors`                                                                                                                                             | Einstellungen                                                                                       | Der Schlüssel unterdrückte die Modellfehler, die die 1.12.2-Versionen von Tinkers' Construct und Construct's Armory für jedes Werkzeug, jedes Teil und jedes Rüstungsteil ins Log schrieben. Der Fix griff in genau diese Versionen ein, also gibt es hier nichts, worauf er wirken könnte                                                                                                                                             |
| `achievement.`-Kriterien                                                                                                                                            | Wertung, Funktionen                                                                                 | Erfolge sind zu Fortschritten geworden, die keinen Zählerstand führen. Ein `stat.`-Kriterium wird als die Statistik gelesen, die daraus wurde                                                                                                                                                                                                                                                                                          |
| `toggledownfall`, `stats`                                                                                                                                           | Funktionen                                                                                          | Die Befehle gibt es nicht mehr. `weather` nennt das Wetter, das gesetzt werden soll, und `execute store` hält das Ergebnis eines Befehls fest                                                                                                                                                                                                                                                                                          |
| `gamerule gameLoopFunction` und eine Spielregel, die sich ein Pack ausgedacht hat                                                                                   | Funktionen                                                                                          | Welche Spielregeln es gibt, legt das Spiel fest. Die Portierung macht aus dem `gameLoopFunction` einer Spielregel-Datei den Tag `#minecraft:tick`, eine Befehlszeile, die es setzt, bleibt aber stehen, damit du sie entfernst                                                                                                                                                                                                         |
| ein Name mit dem Datenwert `-1` oder `*`, der zu mehreren Blöcken oder Items wurde                                                                                  | Funktionen: `clear`, `testforblock`, `execute ... detect`, `fill ... replace`, `clone ... filtered` | Ein Test nennt heute einen Block oder ein Item. Nenne den gemeinten oder einen Tag wie `#minecraft:wool`                                                                                                                                                                                                                                                                                                                               |
| ein Blockzustand aus `name=wert`-Paaren, der nicht der ganze 1.12.2-Zustand des Blocks ist, und ein Datenwert am Block oder Item eines anderen Mods                 | Funktionen                                                                                          | Die Data Fixer kennen nur ganze 1.12.2-Zustände, und die Metadaten eines anderen Mods haben keinen flachen Namen, zu dem sie werden könnten                                                                                                                                                                                                                                                                                            |
| die Partikel `footstep` und `take`, `locate Temple`, `spreadplayers` mit mehr als einem Ziel                                                                        | Funktionen                                                                                          | Die Partikel gibt es nicht mehr, ein Tempel sind heute vier Strukturen, und `spreadplayers` nimmt ein einziges Ziel-Argument                                                                                                                                                                                                                                                                                                           |

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](10-other-mods.md)
