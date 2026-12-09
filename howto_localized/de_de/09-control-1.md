[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](08-game-modes.md) · [Weiter →](09-control-2.md)

# Steuerung

## Skripte

Ein Skript läuft nur, wenn eine Pack-JSON es nennt, entweder mit `scriptFile` (eine `.js`-Datei im Pack) oder mit `script` (JavaScript direkt im JSON geschrieben). Eine `.js`-Datei, die keine JSON nennt, läuft nie. Skripte sind ES6-JavaScript, das die im Mod eingebaute Rhino-Engine im interpretierten Modus ausführt. Dieser Abschnitt beginnt mit einer Schritt-für-Schritt-Anleitung zu einem funktionierenden Skript. Danach folgt die Referenz: die Ereignisse, das Objekt `rdpl`, die Werte, die ein Skript bekommt, welches JavaScript funktioniert und wohin Fehler gehen.

### Skripte einschalten

Ein Pack, das eine Datei `scripts/events/*.json` mit einem gültigen Eintrag hat, führt seine Skripte aus, sobald das Pack lädt, und `/rdplserver reload` lädt sie erneut. Nichts in den Konfigurationsdateien des Spiels schaltet Ereignisskripte, Item-Skripte oder `rdpl` ab, und das Log enthält keine Zeile, dass ein Skript übersprungen wurde, weil Skripte aus oder nicht erlaubt sind.

Registry-Skripte sind die Ausnahme. Sie laufen während des Ladens des Spiels, deshalb brauchen sie die Kategorie `content` mit `load` an (Standard) und `vanillaClients` aus (Standard). Ist eines davon anders, laufen Registry-Skripte nie, und keine Zeile sagt es. Bei `load` an und `vanillaClients` aus wird ein Eintrag, dessen Registry kein Mod bereitstellt, als `no mod provides the registry '<name>', ignoring it` ins Log geschrieben.

Ein Skript, das installiert ist, aber nichts tut, wird also nie abgeschaltet: Prüfe stattdessen die Pack-JSON und das Log (siehe [Wo Fehler landen](#wo-fehler-landen)).

### Dein erstes Skript

Dieses Pack meldet, was eine Kiste enthielt. Wenn ein Spieler eine Kiste abbaut, zeigt die Aktionsleiste, wie viele Goldbarren darin waren. Das Pack ist eine Zip-Datei in `rdploader/` mit diesem Aufbau:

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` ist die übliche Datei:

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` nennt das Ereignis, filtert es auf Kisten und verweist auf die Skriptdatei:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`assets/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

Das Skript bekommt `pos` (die Position des abgebauten Blocks) und `rdpl`, weil `block_break` sie übergibt, wie die Tabelle der Ereignisarten zeigt. `rdpl.world.scanAt` zählt die Goldbarren in der Kiste an dieser Position, und `rdpl.actionbar` zeigt Text dem Spieler, der den Block abgebaut hat.

Zum Ausprobieren:

1. Lege die Zip-Datei in `rdploader/` und starte eine Welt, oder führe `/rdplserver reload` in einer schon laufenden Welt aus.
2. Platziere eine Kiste, lege ein paar Goldbarren hinein und baue sie ab.
3. Die Aktionsleiste zeigt `Chest held 3 gold ingots, item handler: true` mit deiner Anzahl.

Passiert nichts, öffne `logs/rdpl.log` im Spielordner. Ein Eintrag mit einem Tippfehler in einem Schlüssel, einem unbekannten Ereignis oder einer `scriptFile`, die nicht mit `scripts/` beginnt und mit `.js` endet, wird dort mit dem Dateinamen geloggt, und der Eintrag wird übersprungen. Ein fehlschlagendes Skript wird als `Script shrine:scripts/chest_broken.js failed: ...` mit der Zeilennummer geloggt.

### Weitere Beispiele

Alle diese liegen im Pack RDPLExampleScripts unter `assets/shrine/`, außer den letzten beiden.

Ein inline `script` hält ein kurzes Skript im JSON, ohne `.js`-Datei. Der letzte Wert des Skripts entscheidet: Endet es mit dem Text `'cancel'`, bricht es das Ereignis ab. Dieser Eintrag verweigert einen Treffer auf ein Schaf, wenn der Spieler einen Stock hält, und setzt den Stock auf zwei Sekunden Abklingzeit:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Jeder Lauf startet mit frischen Variablen, deshalb speichert ein Skript, das sich etwas merken muss, es mit `rdpl.data()`. `scripts/login.js`, ausgeführt von einem `player_login`-Eintrag, zählt die Besuche eines Spielers:

```json
{
  "event": "player_login",
  "scriptFile": "scripts/login.js"
}
```

```js
rdpl.runCommand("scoreboard objectives add shrine dummy");
var seen = rdpl.data(rdpl.player);
var visits = (seen.has("visits") ? seen.get("visits") : 0) + 1;
seen.set("visits", visits);
rdpl.actionbar("Shrine pack: visit " + visits + (rdpl.hasStage("shrine_blessed") ? ", blessed" : ", not blessed"));
```

Ein Pack, das Spielern nur beim Beitritt Items geben will, braucht keinen Ereignis-Eintrag. Eine Datei in `starting_items/` gibt ihre Items, sobald ein Spieler sich anmeldet:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Schlüssel | Typ           | Standard | Bedeutung                                                                                                                                              |
| --------- | ------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `items`   | Liste         | keine    | Die Stapel, die gegeben werden. Jeder Eintrag hat ein `item` (etwa `minecraft:bread`, mit Meta oder NBT wie überall) und eine `count` ab 1, Standard 1 |
| `once`    | Wahrheitswert | `true`   | `true`: Jeder Spieler bekommt die Items bei der ersten Anmeldung, nachdem die Datei erscheint, und nie wieder. `false`: Jede Anmeldung gibt sie        |

Der Once-Schalter wird pro Spieler unter Pack- und Dateiname gespeichert, daher bekommen Spieler, die schon beigetreten sind, die Items einer später hinzugefügten Datei ebenfalls. Was im Inventar keinen Platz findet, fällt dem Spieler vor die Füße. Ein Eintrag ohne Item oder mit einem unbekannten Item wird mit Dateiname und Eintrag ins Log geschrieben und übersprungen.

`rdpl.schedule` führt eine Funktion später aus. `scripts/altar_placed.js` läuft, wenn ein Spieler einen Goldblock in der Oberwelt platziert, nutzt die Daten der Welt, die des Spielers und die eines Teams, erzeugt ein Schaf und zeigt fünf Sekunden später eine zweite Aktionsleisten-Nachricht:

```json
{
  "event": "block_place",
  "filter": { "dimension": "overworld", "block": "minecraft:gold_block" },
  "scriptFile": "scripts/altar_placed.js"
}
```

```js
if (rdpl.player) {
  var store = rdpl.data();
  var altars = (store.has("altars") ? store.get("altars") : 0) + 1;
  store.set("altars", altars);
  rdpl.data(rdpl.player).set("last_altar", pos.getX() + "," + pos.getY() + "," + pos.getZ());
  rdpl.teamData("shrine").set("founded", true);
  rdpl.addStage("shrine_builder");
  rdpl.world.summon("minecraft:sheep", pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, "{Color:11b}");
  rdpl.world.placeStructure("minecraft:igloo/igloo_top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

Ein `loot_drop`-Skript ändert, was ein Mob fallen lässt, über `drops`. Dieses nimmt das verweste Fleisch aus den Drops eines Zombies und fügt einen Smaragd hinzu:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (String(drops.stack(i).getItem().getRegistryName()) === "minecraft:rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

Die Schleife zählt rückwärts, damit das Entfernen eines Stapels nicht die Indizes der Stapel verschiebt, die sie noch prüfen muss.

Ein `loot_roll`-Skript arbeitet mit dem Ergebnis jeder Beutetabelle, nicht nur mit dem eines Mobs. Dieses fügt jedem Wurf der Kisten-Tabelle des Packs einen Smaragd hinzu:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

Ein Registry-Skript fügt ein Item hinzu, während das Spiel lädt. Sein Eintrag liegt in `scripts/registries/`, nicht in `scripts/events/`:

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("shrine:script_food", new Food(4, 0.3, false));
```

Der Name muss im eigenen Namespace des Packs liegen, hier `shrine`. Das Item braucht noch ein Modell, eine Textur und einen Lang-Eintrag, bevor es im Spiel richtig aussieht.

### Welches JavaScript funktioniert

Die Engine ist Rhino, auf die ES6-Sprachstufe gesetzt, im interpretierten Modus. Diese funktionieren:

- `var`, `let` und `const`, wobei `let` und `const` auf ihren Block begrenzt sind
- Pfeilfunktionen, Standardparameter sowie Spread und Rest `...`
- Template-Literale, etwa `` `Visit ${visits}` ``
- Destrukturierung von Arrays und Objekten, in Deklarationen und in Parametern
- `for...of`, Generatoren mit `function*` und `Symbol`
- `Map`, `Set`, `WeakMap` und `WeakSet`
- `JSON.parse` und `JSON.stringify`, sowie `Math`, einschließlich des Operators `**`
- `??`, `??=` und `?.`
- String-Methoden wie `includes`, `startsWith`, `repeat` und `at`, Array-Methoden wie `includes`, `at` und `flatMap`, sowie `Object.assign` und `Object.fromEntries`

Diese funktionieren nicht:

- `class`. Es ist ein reserviertes Wort, das der Parser ablehnt, daher lässt sich ein Skript, das es nutzt, nicht kompilieren. Verwende stattdessen eine Funktion und ein Objekt.
- `async` und `await`, sowie `import` und `export`.
- `java` und `Packages` in einem Ereignis- oder Item-Skript und `Packages` in jedem Skript (siehe [Was ein Skript erreichen kann](#was-ein-skript-erreichen-kann)).
- Browser- und Node-Namen wie `console`, `setTimeout` und `require`. Ein Skript bekommt sie nicht. Verwende `rdpl.schedule` zum Warten und das Log zum Melden.

Jeder Lauf startet mit einem frischen Satz Variablen: Ein `var`, das in einem Lauf gesetzt wurde, ist im nächsten weg. Bewahre auf, was bleiben muss, in `rdpl.data()`. Ein Lauf stoppt nach etwa 50 ms (siehe [Grenzen](#grenzen)), und ein Aufrufstapel, der mehr als 200 tief ist, schlägt fehl.

### Die Werte, die ein Skript bekommt

Jedes Ereignis übergibt einem Skript seine eigenen Werte (siehe die Tabelle der Ereignisarten). Es sind die eigenen Objekte des Spiels, daher ruft ein Skript die MCP-Methodennamen von 1.12.2 auf, etwa `pos.getX()` und `player.getName()`. RDPL ordnet die lesbaren Namen den verschleierten Membern des Spiels zu; eine Methode, die die Tabelle unten nicht aufführt, ist nutzbar, wenn sie einen lesbaren MCP-Namen hat. Eine Methode, die einen Spieltyp als Argument nimmt, etwa einen `DamageSource`, lässt sich aus einem Ereignisskript nicht aufrufen, da ein Skript keinen bauen kann.

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (eine Blockposition):

| Mitglied                                 | Was es liefert                                     |
| ---------------------------------------- | -------------------------------------------------- |
| `getX()`, `getY()`, `getZ()`             | Die Koordinaten als Zahlen                         |
| `up()`, `down()`                         | Die Position einen Block darüber oder darunter     |
| `north()`, `south()`, `east()`, `west()` | Die Position einen Block weiter in dieser Richtung |
| `add(x, y, z)`                           | Die um so viel verschobene Position                |

`state` (ein Blockzustand):

| Mitglied                       | Was es liefert                                 |
| ------------------------------ | ---------------------------------------------- |
| `getBlock()`                   | Der Block                                      |
| `getBlock().getRegistryName()` | Die ID des Blocks, etwa `minecraft:gold_block` |
| `getMaterial()`                | Das Material des Blocks                        |
| `isFullCube()`                 | Wahr bei einem vollen Würfel                   |

`entity` und `player` (ein Spieler ist eine Entität mit mehr):

| Mitglied                                     | Was es liefert                                                     |
| -------------------------------------------- | ------------------------------------------------------------------ |
| `getName()`                                  | Der Name; der Name des Spielers oder des Mobs                      |
| `getEntityId()`, `getUniqueID()`             | Die numerische ID und die UUID (rufe `toString()` darauf auf)      |
| `getPosition()`                              | Die Blockposition, in der sie steht                                |
| `posX`, `posY`, `posZ`                       | Ihre genaue Position, als Felder                                   |
| `isDead`                                     | Wahr, wenn sie entfernt wurde                                      |
| `isBurning()`, `isSneaking()`, `isInWater()` | Wahr, solange sie brennt, schleicht oder im Wasser ist             |
| `getHealth()`, `getMaxHealth()`              | Leben einer lebenden Entität, eines Mobs oder eines Spielers       |
| `setHealth(value)`                           | Setzt das Leben einer lebenden Entität                             |
| `getHeldItemMainhand()`                      | Der Stapel in ihrer Haupthand                                      |
| `getEntityWorld()`                           | Die Welt, in der sie ist                                           |
| `getDisplayName()` (Spieler)                 | Der Name, wie er im Chat erscheint                                 |
| `getFoodStats().getFoodLevel()` (Spieler)    | Der Hungerwert des Spielers                                        |
| `isCreative()` (Spieler)                     | Wahr im Kreativmodus                                               |
| `addExperienceLevel(n)` (Spieler)            | Gibt dem Spieler n Erfahrungsstufen                                |
| `getTags()` (Spieler)                        | Die Tags des Spielers, einschließlich der von `addStage` gesetzten |

Ein Item-Stapel, etwa `player.getHeldItemMainhand()` oder `drops.stack(0)`, hat diese Methoden: `getCount()` gibt die Anzahl der Items zurück, `isEmpty()` ist wahr bei einem leeren Stapel, `getItem().getRegistryName()` gibt die Item-ID zurück, und `getDisplayName()` gibt seinen Namen zurück.

Einfache Werte:

| Name         | In Ereignissen                                        | Was es ist                                                                                                                                                                |
| ------------ | ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`                            | Die Entität, die den Schaden verursacht hat, oder `null` bei Sturz, Feuer und ähnlichem Schaden. Vor der Nutzung auf `null` prüfen                                        |
| `damageType` | `entity_hurt`, `loot_drop`                            | Text, etwa `player`, `mob`, `fall`, `lava` oder `drown`                                                                                                                   |
| `amount`     | `entity_hurt`                                         | Der Schaden als Zahl                                                                                                                                                      |
| `from`, `to` | `dimension_change`, `entity_travel`, `portway_travel` | Dimensionsnummern, `0` für die Oberwelt, `-1` für den Nether, `1` für das End. Bei `portway_travel` sind es die Block-IDs der Portway, und `from` ist bei einem Item leer |
| `from`, `to` | `entity_phase`                                        | Phasennummern, `0` für die Basis und `1` für die erste Phase                                                                                                              |
| `tick`       | `server_tick`, `entity_tick`                          | Die Weltzeit: die der Oberwelt bei `server_tick`                                                                                                                          |
| `event`      | `mod_event`                                           | Das Ereignisobjekt der Klasse, die in `class` steht; seine lesbaren Methoden funktionieren                                                                                |
| `drops`      | `loot_drop`, `loot_roll`, `block_break`               | Die Drop-Liste, siehe unter der Tabelle der Ereignisarten                                                                                                                 |
| `hurt`       | `entity_hurt`                                         | Das Schadensobjekt, siehe unter der Tabelle der Ereignisarten                                                                                                             |
| `swept`      | `map_reset`                                           | Die Anzahl der Entitäten, die der Reset entfernt hat                                                                                                                      |
| `gate`       | `gate_open`, `gate_unlock`, `gate_refused`            | Der Schlüssel des Tors                                                                                                                                                    |
| `portal`     | `portal_lit`, `portal_travel`                         | Die ID des Portalblocks                                                                                                                                                   |
| `portway`    | `portway_activate`, `portway_travel`                  | Die Block-ID des Portways                                                                                                                                                 |
| `network`    | `portway_activate`, `portway_travel`                  | Das Netzwerk des Portways                                                                                                                                                 |
| `container`  | `container_open`                                      | Die Block-ID des Behälters                                                                                                                                                |
| `board`      | `board_move`, `board_end`                             | Der Name des Bretts, so wie `game board start` ihn gesetzt hat                                                                                                            |
| `game`       | `board_move`, `board_end`                             | Der Dateiname des Spiels, etwa `chess`                                                                                                                                    |
| `side`       | `board_move`                                          | Der Name der Seite, die gezogen hat                                                                                                                                       |
| `piece`      | `board_move`                                          | Der Name der Figur, die bewegt wurde                                                                                                                                      |
| `winner`     | `board_end`                                           | Der Name der gewinnenden Seite oder `draw`                                                                                                                                |
| `reason`     | `board_end`                                           | Wie das Spiel endete, etwa `checkmate`, `resign` oder `time`                                                                                                              |
| `table`      | `loot_roll`                                           | Die ID der Beutetabelle, die gewürfelt wurde, etwa `minecraft:chests/simple_dungeon`                                                                                      |
| `targetType` | `loot_roll`                                           | Wofür die Tabelle da ist: `chest`, `block`, `entity`, `fishing` oder `other`, aus dem Anfang ihres Pfads genommen                                                         |
| `card`       | `card_show`                                           | Der Schlüssel der Kartenregel                                                                                                                                             |
| `dimension`  | `entity_tick`                                         | Die Dimensionsnummer, in der die Entität steht, `0` für die Oberwelt                                                                                                      |
| `shooter`    | `projectile_hit`                                      | Die Entität, die das Geschoss abgefeuert hat, oder `null`, wenn es keine hat                                                                                              |
| `target`     | `projectile_hit`                                      | Die Entität, die das Geschoss getroffen hat, oder `null`, wenn es einen Block traf                                                                                        |
| `hit`        | `projectile_hit`                                      | `"entity"` oder `"block"`, was das Geschoss getroffen hat                                                                                                                 |
| `facing`     | `block_interact`, item scripts                        | Die Seite als Text: `down`, `up`, `north`, `south`, `west` oder `east`                                                                                                    |

`rdpl.level` ist die Serverwelt. `rdpl.level.getBlockState(pos)` gibt einen Blockzustand zurück, `rdpl.level.getTotalWorldTime()` gibt die Weltzeit zurück, und `rdpl.level.getMoonPhase()` gibt die Mondphase von 0 bis 7 zurück, `0` ist der Vollmond und `4` der Neumond, dieselben Zahlen, die `moonPhases` in den Spawnbedingungen verwendet.

### Wo Fehler landen

Jede Skriptmeldung landet in `logs/rdpl.log` im Spielordner. Ein fehlschlagendes Skript bringt das Spiel nie zum Absturz und stoppt auch keine anderen Skripte. Namen in den Zeilen sind `<namespace>:<path>` für eine Datei, etwa `shrine:scripts/chest_broken.js`, und `<entry file id>#<number>` für ein inline Skript.

| Fall                                        | Zeile                                                                                                                                                                                                                                                                                                            |
| ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Datei genannt, aber fehlend                 | `Script <name> not found`                                                                                                                                                                                                                                                                                        |
| Kompilierfehler (ein Tippfehler, `class`)   | `Script <name> did not compile: <message>`, und das Skript wird bis zum nächsten Neuladen übersprungen                                                                                                                                                                                                           |
| Laufzeitfehler                              | `Script <name> failed: <message>`, dann der Skript-Stack mit Zeilennummern                                                                                                                                                                                                                                       |
| Über die Zeitgrenze                         | `Script <name> took longer than 50 ms, stopped`, mit 50 ms, sofern `timeLimitMs` nichts anderes angibt                                                                                                                                                                                                           |
| Abgeschaltet                                | `Script <name> is turned off until the next reload`, geschrieben, nachdem ein Skript von `player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`, Item-Skripte, `block_harvest`, `trade` oder `weight_tier` oder ein Registry-Skript fehlschlägt oder die Zeit überschreitet |
| Verweigerter Java-Zugriff                   | `Script <name> failed: Scripts may not use <class>`, für ein `Class`-, `ClassLoader`-, `Thread`-, `Runtime`- oder Reflection-Objekt, das ein Skript erreicht                                                                                                                                                     |
| Eine geplante Funktion schlägt fehl         | `Script scheduled function of <name> took longer than 50 ms, stopped`, oder `Script scheduled function of <name> failed: <message>`                                                                                                                                                                              |
| Zu viele geplante Funktionen                | `Script scheduler: too many scheduled script functions, dropped`, einmal protokolliert. Danach verwirft `rdpl.schedule` weitere Funktionen ohne Protokollzeile, bis die Warteschlange leer ist                                                                                                                   |
| Ein Skript hat zu viele geplante Funktionen | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, pro Skript einmal protokolliert, bis die Warteschlange leer ist. `N` ist `maxScheduledPerScript`, weitere werden ohne Protokollzeile verworfen                                                                                      |
| Über dem Tick-Budget                        | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, einmal pro Tick protokolliert. `N` ist `tickBudgetMs`. Ein Skriptlauf, der danach starten würde, wird bis zum nächsten Tick übersprungen, und fällige geplante Funktionen warten in der Warteschlange                            |
| Über `errorLogLimit` hinaus                 | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, einmal pro Skript, beim ersten Fehler nach `N`. `N` ist `errorLogLimit`                                                                                                                                            |
| Eintrag wird nicht geladen                  | `<file id>: <reason>, ignoring it`, mit den Gründen unter den Tabellen der Ereignisse und Registrys                                                                                                                                                                                                              |

Ein Skript, das nicht kompiliert hat, bleibt bis `/rdplserver reload` übersprungen; korrigiere die Datei und lade neu. `java` und `Packages` in einem Ereignisskript sind keine Verweigerung: den Namen gibt es dort nicht, und das Log zeigt `Script <name> failed:` mit einem Referenzfehler dafür.

### Skriptereignisse

`<namespace>/scripts/events/*.json`

Der Dateiname ist frei wählbar, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Jede Datei ist ein Eintrag: das Ereignis, auf das gehört wird, ein optionaler Filter und das Skript, das läuft, wenn das Ereignis eintritt.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
}
```

```json
{
  "event": "raid_wave",
  "filter": { "raid": "mypack:night_raid" },
  "script": "rdpl.runCommand('say Wave ' + wave + ' of ' + waves + ' is coming');"
}
```

```json
{
  "event": "board_end",
  "filter": { "game": "chess" },
  "script": "rdpl.runCommand('say ' + board + ' ended, ' + winner + ' won');"
}
```

```json
{
  "event": "item_use",
  "filter": { "item": "minecraft:clock" },
  "when": { "advancement": "mypack:timekeeper", "dimension": "minecraft:overworld" },
  "runs": "mypack:clock/tell_time",
  "cancel": true,
  "deny": "You do not know how to read this yet"
}
```

| Schlüssel    | Pflicht             | Wert                    | Standard                                      | Was er macht                                                                                                                                                                                                                                                                                                             |
| ------------ | ------------------- | ----------------------- | --------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | nein                | Liste von Zeichenketten | keine                                         | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                                    |
| `event`      | ja                  | eine Ereignisart        | keine                                         | Das Ereignis, auf das gehört wird, aus der Tabelle unten                                                                                                                                                                                                                                                                 |
| `every`      | nein                | int, Ticks              | `1`; `20` bei `player_tick` und `server_tick` | Läuft nur auf Ticks, an denen die Weltzeit ein Vielfaches davon ist. Wird vor dem Skript geprüft. Unter 1 wird ins Log geschrieben und der Eintrag übersprungen                                                                                                                                                          |
| `filter`     | nein                | Objekt                  | alle                                          | Engt das Ereignis auf passende ein. Wird vor dem Skript geprüft, siehe die Filterschlüssel unten                                                                                                                                                                                                                         |
| `script`     | nein                | Text                    | keiner                                        | Inline-JavaScript, das läuft                                                                                                                                                                                                                                                                                             |
| `scriptFile` | nein                | Pfad                    | keiner                                        | Ein Pfad unter `scripts/` im selben Namespace, der auf `.js` endet                                                                                                                                                                                                                                                       |
| `class`      | nur bei `mod_event` | Text                    | keiner                                        | Der volle Name der Ereignisklasse, auf die ein `mod_event`-Eintrag hört. Siehe unten                                                                                                                                                                                                                                     |
| `bus`        | nur bei `mod_event` | Text                    | `forge`                                       | Der Ereignisbus, auf dem die Klasse gesendet wird: `forge`, `terrain_gen` oder `ore_gen`. Siehe unten                                                                                                                                                                                                                    |
| `subclasses` | nur bei `mod_event` | Wahrheitswert           | `false`                                       | `true` lässt den Eintrag auch für jede Ereignisklasse laufen, die `class` erweitert                                                                                                                                                                                                                                      |
| `when`       | nein                | Objekt                  | keine                                         | Dieselben Bedingungen wie beim `when` eines Dialogs: `advancement`, `dimension`, `scoreAtLeast` mit `objective`, `team`, `data`, `gate` und die übrigen. Geprüft für den Spieler des Ereignisses; ein Ereignis ohne Spieler besteht ein `when` nie                                                                       |
| `runs`       | nein                | Text                    | keiner                                        | Startet für den Spieler: `mypack:name` führt eine Funktion aus, `card:<id>` zeigt eine Karte, `dialog:<id>` öffnet einen Dialog, `command:<line>` führt einen Befehl aus, auch einen Pack-Befehl. Ohne Spieler läuft eine Funktion an der Position des Ereignisses; eine Karte oder ein Dialog wird beim Laden abgelehnt |
| `cancel`     | nein                | Wahrheitswert           | `false`                                       | Stoppt das Ereignis, wo es sich stoppen lässt. Unten ist es pro Ereignis aufgeführt; bei einem, das sich nicht stoppen lässt, wird es ins Log geschrieben und ignoriert                                                                                                                                                  |
| `deny`       | nein                | Text                    | keiner                                        | Wird dem Spieler gezeigt, wenn `when` fehlschlägt, als Zeile in der Meldungsleiste, oder als Karte mit `card:<id>`. Höchstens alle zwei Sekunden pro Eintrag                                                                                                                                                             |

Ein Eintrag mit `script` und `scriptFile` zugleich wird übersprungen und als Fehler ins Log geschrieben. Ein Eintrag braucht mindestens eines von `runs`, `cancel` und einem Skript, sonst wird er übersprungen und ins Log geschrieben. Schlägt `when` fehl, werden `runs`, `cancel` und das Skript alle übersprungen.

Filterschlüssel:

| Schlüssel     | Wert                                         | Trifft                                                                                                                                                |
| ------------- | -------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | Dimensions-ID oder eine Liste davon          | Die Dimension, in der das Ereignis geschieht                                                                                                          |
| `block`       | Block-ID oder eine `#`-Form                  | Der Block, der gesetzt oder abgebaut wird                                                                                                             |
| `entity`      | Entitäts-ID                                  | Die Entität, um die es im Ereignis geht                                                                                                               |
| `item`        | Item-ID oder eine `#`-Form                   | Das Item in der Haupthand des Spielers, Angreifers oder Platzierers, siehe unten                                                                      |
| `biomes`      | Biomname oder eine Liste davon               | Das Biom an der Position des Ereignisses, benannt wie in `biomes` einer Kartenregel                                                                   |
| `raid`        | Raid-ID oder eine Liste davon                | Der Raid, um den es beim Ereignis geht, für `raid_start`, `raid_wave` und `raid_end`. Ein Name ohne Namensraum übernimmt den Namensraum der Packdatei |
| `caveRegions` | Höhlenregionsschlüssel oder eine Liste davon | Die Höhlenregion an der Position des Ereignisses. Ein Schlüssel ohne Namensraum übernimmt den Namensraum der Packdatei                                |
| `game`        | Spieldateiname oder eine Liste davon         | Das Brettspiel, um das es im Ereignis geht, für `board_move` und `board_end`, benannt wie die Spieldatei, etwa `chess`                                |
| `command`     | Befehlsname                                  | Der Befehlsname, für `command_run`                                                                                                                    |
| `advancement` | Fortschritts-ID                              | Die Fortschritts-ID, für `advancement`                                                                                                                |
| `button`      | `left` oder `right`                          | Die Maustaste, für `block_click`                                                                                                                      |

Ein Ereignis ohne Block passt nie zu einem `block`-Filter, daher läuft ein Eintrag mit einem `block`-Schlüssel bei `entity_hurt`, `entity_spawn`, `entity_despawn` oder `player_login` nie.

Der `item`-Filter prüft diese Hände:

- `entity_hurt`: die Haupthand des Angreifers, der auch ein Mob sein kann.
- `block_break` und `player_login`: die Haupthand des Spielers.
- `block_place`: die Hand, mit der der Spieler den Block gesetzt hat. Ist der Platzierer kein Spieler, zählt die Haupthand des Platzierers.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` und `trade`: der Stapel, um den es beim Ereignis geht, also der benutzte, hergestellte, aufgenommene, weggeworfene oder im Handel erhaltene Stapel. `block_harvest` und `weight_tier`: die Haupthand des Spielers.

Jede Ereignisart erhält außer den Werten unten auch `pos`, `entity`, `player` und `item`, damit ein Skript nie wissen muss, für welches Ereignis es läuft. `pos` ist die Position des Ereignisses (der Weltursprung bei `server_tick` und `map_reset`). `entity` ist die Entität, um die es beim Ereignis geht, oder `null`. `player` ist diese Entität, wenn sie ein Spieler ist, sonst der Spieler hinter dem Ereignis, etwa der Angreifer oder der Töter, oder `null`. `item` ist der Stapel, den der Filter `item` prüft; er ist leer, wenn es keinen gibt. Die Werte unten sind diejenigen, die ein Ereignis selbst hinzufügt oder für sich benennt. Ein `mod_event` erhält dieselben vier Werte von seinem Ereignis.

Ereignisarten:

| Ereignis             | Wann es ausgelöst wird                                                                                                                                                                                                                                                        | Zusätzliche Werte für das Skript                                                                                                                                            | `"cancel"` wirkt                                 |
| -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------ |
| `block_place`        | Ein Block wird platziert                                                                                                                                                                                                                                                      | `rdpl`, `pos`, `state`, `entity` (der Platzierer)                                                                                                                           | Ja                                               |
| `block_break`        | Ein Spieler baut einen Block ab                                                                                                                                                                                                                                               | `rdpl`, `pos`, `state`, `player`                                                                                                                                            | Ja                                               |
| `entity_hurt`        | Jede lebende Entität, Spieler eingeschlossen, nimmt gleich Schaden; ausgenommen sind Entitäten, die gegen den Schaden unverwundbar sind, schon tot sind oder bei Feuerschaden feuerresistent sind                                                                             | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                                        | Ja                                               |
| `entity_spawn`       | Ein Mob erscheint zum ersten Mal in der Welt (keine Spieler)                                                                                                                                                                                                                  | `rdpl`, `entity`                                                                                                                                                            | Ja, und die Entität erscheint nie                |
| `entity_despawn`     | Ein Mob verschwindet, oder das zeitgesteuerte Entfernen einer Entitätsvariante beendet ihn                                                                                                                                                                                    | `rdpl`, `entity`                                                                                                                                                            | Nein                                             |
| `player_login`       | Ein Spieler tritt bei                                                                                                                                                                                                                                                         | `rdpl`, `player`                                                                                                                                                            | Nein                                             |
| `player_tick`        | Alle `every` Ticks, für jeden Spieler, nach dem Tick                                                                                                                                                                                                                          | `rdpl`, `player`, `pos`                                                                                                                                                     | Nein                                             |
| `server_tick`        | Alle `every` Ticks, einmal, nach dem Tick                                                                                                                                                                                                                                     | `rdpl` (die Oberwelt), `tick` (die Weltzeit)                                                                                                                                | Nein                                             |
| `dimension_change`   | Ein Spieler ist in einer anderen Dimension angekommen                                                                                                                                                                                                                         | `rdpl`, `player`, `from`, `to` (Dimensionsnummern)                                                                                                                          | Nein                                             |
| `loot_drop`          | Ein Mob ist gestorben, und seine Drops stehen kurz davor zu erscheinen (`"cancel"` entfernt sie)                                                                                                                                                                              | `rdpl`, `entity`, `attacker`, `damageType`, `drops`                                                                                                                         | Nein                                             |
| `loot_roll`          | Eine Beutetabelle ist gewürfelt, und ihre Drops stehen kurz davor zu erscheinen: eine Kiste, ein Block, ein Mob oder ein Angelfang (`"cancel"` entfernt sie)                                                                                                                  | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                                           | Ja, und es entfernt die Drops                    |
| `entity_travel`      | Eine Entität ist dabei, in eine andere Dimension zu gehen                                                                                                                                                                                                                     | `rdpl`, `entity`, `from`, `to` (Dimensionsnummern)                                                                                                                          | Ja, und die Entität bleibt, wo sie ist           |
| `rocket_launch`      | Eine Rakete (Galacticraft, Extra Planets oder GalaxySpace) startet ins All: durch eine Startkontrolle, nachdem die Tore und die Stufenprüfung bestanden wurden (`"cancel"` kehrt sie um), oder zur Planetenkarte (`to` ist ihre aktuelle Dimension, Abbrechen wird ignoriert) | `rdpl`, `entity` (die Rakete), `rocket` (dasselbe), `player` (ein Mitfahrer, leer bei einer unbemannten Rakete), `from`, `to`                                               | Ja, und die Rakete kehrt um                      |
| `rocket_land`        | Eine Rakete (Galacticraft, ExtraPlanets oder GalaxySpace) ist nach einem Flug auf einer Landeplattform gelandet                                                                                                                                                               | `rdpl`, `entity` (die Rakete), `player` (ein Mitfahrer, leer, wenn unbemannt), `to` (die Dimension, in der sie gelandet ist)                                                | Nein                                             |
| `mod_event`          | Das Ereignis, das `class` nennt, löst auf dem Server aus                                                                                                                                                                                                                      | `rdpl`, `event`, `player`                                                                                                                                                   | Ja, wenn dieses Ereignis abgebrochen werden kann |
| `pregen_done`        | Eine Vorgenerierung ist fertig. Eine abgebrochene löst es nicht aus                                                                                                                                                                                                           | `rdpl`                                                                                                                                                                      | Nein                                             |
| `map_reset`          | Ein Kartenreset ist abgeschlossen                                                                                                                                                                                                                                             | `rdpl`, `swept`                                                                                                                                                             | Nein                                             |
| `firework_burst`     | Eine Rakete eines Items mit `firework` explodiert                                                                                                                                                                                                                             | `rdpl`, `firework`, `pos`                                                                                                                                                   | Nein                                             |
| `bell_ring`          | Ein Glockenblock eines Packs wird gleich läuten, durch einen Klick, ein Projektil oder Redstone (`"cancel"` stoppt das Läuten)                                                                                                                                                | `rdpl`, `pos`, `state`, `player` (keiner, wenn kein Spieler sie geläutet hat)                                                                                               | Ja, und die Glocke bleibt stumm                  |
| `portal_lit`         | Ein Dimensionsportalrahmen wird entzündet, durch seinen Zünder oder durch eine Flüssigkeit                                                                                                                                                                                    | `rdpl`, `pos` (der erste Portalblock), `player` (keiner bei einer Flüssigkeit), `portal`                                                                                    | Nein                                             |
| `portal_travel`      | Ein Spieler betritt einen Dimensionsportalblock                                                                                                                                                                                                                               | `rdpl`, `pos`, `player`, `portal`                                                                                                                                           | Nein                                             |
| `gate_unlock`        | Ein Tor öffnet sich für einen Spieler, im selben Moment wie `gate_open`                                                                                                                                                                                                       | `rdpl`, `player`, `gate`                                                                                                                                                    | Nein                                             |
| `gate_refused`       | Ein Tor weist einen Spieler ab                                                                                                                                                                                                                                                | `rdpl`, `player`, `gate`                                                                                                                                                    | Nein                                             |
| `portway_activate`   | Ein Spieler aktiviert einen Portway, indem er ihn rechts anklickt                                                                                                                                                                                                             | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                                               | Nein                                             |
| `portway_travel`     | Eine Portway-Reise hat alle Prüfungen bestanden und steht unmittelbar bevor                                                                                                                                                                                                   | `rdpl`, `player`, `from` (der Portway, den sie verlässt, leer bei einem Item), `to` (das Ziel), `portway` (das Ziel), `network`                                             | Ja, die Reise wird abgelehnt                     |
| `board_move`         | Ein Zug wurde auf einem Brettspiel gespielt, von einem Spieler oder vom Computer                                                                                                                                                                                              | `rdpl`, `pos`, `player` (der erste online anwesende Halter der Seite, die gezogen hat, leer, wenn der Computer gezogen hat), `board`, `game`, `side`, `from`, `to`, `piece` | Nein                                             |
| `board_end`          | Ein Brettspiel ist beendet, durch ein Ergebnis, eine Aufgabe, eine Einigung oder die Uhr. Ein Brett mit `game board end` zu beenden löst es nicht aus                                                                                                                         | `rdpl`, `pos`, `board`, `game`, `winner` (ein Seitenname oder `draw`), `reason`                                                                                             | Nein                                             |
| `container_open`     | Ein Spieler öffnet einen Behälterblock eines Packs                                                                                                                                                                                                                            | `rdpl`, `pos`, `player`, `container`                                                                                                                                        | Nein                                             |
| `gate_open`          | Ein Tor öffnet sich für einen Spieler                                                                                                                                                                                                                                         | `rdpl`, `player`, `gate`                                                                                                                                                    | Nein                                             |
| `card_show`          | Eine Kartenregel hat einem Spieler ihre Karte gezeigt                                                                                                                                                                                                                         | `rdpl`, `player`, `card`                                                                                                                                                    | Nein                                             |
| `hearts_change`      | Einem Spieler wurde eine Herzenbelohnung oder ein Herzenverlust gewährt                                                                                                                                                                                                       | `rdpl`, `player`, `reward` (die `id` des Eintrags), `loss`                                                                                                                  | Nein                                             |
| `player_downed`      | Ein Spieler geht zu Boden, statt zu sterben, siehe Going down                                                                                                                                                                                                                 | `rdpl`, `player`, `by` (die Entität, die den Schlag ausgeteilt hat, oder leer)                                                                                              | Nein                                             |
| `player_revived`     | Ein gefallener Spieler wird von einem Teammitglied wiederbelebt                                                                                                                                                                                                               | `rdpl`, `player`, `by` (der Wiederbeleber)                                                                                                                                  | Nein                                             |
| `exposure_level`     | Die Stufe eines Spielers in einer Gefahr ändert sich, nach oben oder unten                                                                                                                                                                                                    | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                                    | Nein                                             |
| `order_done`         | Ein Arbeitsauftrag ist erfüllt, einmal für jeden Spieler, den er belohnt                                                                                                                                                                                                      | `rdpl`, `player`, `sign` (das Wort `sign` des Auftrags)                                                                                                                     | Nein                                             |
| `round_start`        | Eine Runde beginnt, nachdem die Teams platziert sind                                                                                                                                                                                                                          | `rdpl`                                                                                                                                                                      | Nein                                             |
| `round_end`          | Eine Runde endet, durch Zeit, Punktestand, einen Gewinner oder einen Reset                                                                                                                                                                                                    | `rdpl`, `objective` (das beendete Ziel), `winner` (das gewinnende Team oder der angezeigte Name des Spielers, leer, wenn es keinen gibt)                                    | Nein                                             |
| `team_join`          | Ein Spieler tritt einem Team bei, durch einen Befehl, eine Karte, eine Auswahl oder eine Ziehung                                                                                                                                                                              | `rdpl`, `player`, `team` (der Name des Teams), `teamName` (sein angezeigter Name)                                                                                           | Nein                                             |
| `team_leave`         | Ein Spieler verlässt ein Team, auch wenn er zu einem anderen wechselt                                                                                                                                                                                                         | `rdpl`, `player`, `team` (der Name des Teams), `teamName` (sein angezeigter Name)                                                                                           | Nein                                             |
| `intro_done`         | Ein Spieler hat das Welt-Intro beendet                                                                                                                                                                                                                                        | `rdpl`, `player`                                                                                                                                                            | Nein                                             |
| `player_logout`      | Ein Spieler verlässt das Spiel                                                                                                                                                                                                                                                | `rdpl`, `player`                                                                                                                                                            | Nein                                             |
| `player_respawn`     | Ein Spieler ist wieder erschienen                                                                                                                                                                                                                                             | `rdpl`, `player`                                                                                                                                                            | Nein                                             |
| `player_death`       | Ein Spieler stirbt gerade                                                                                                                                                                                                                                                     | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                                  | Nein                                             |
| `entity_death`       | Eine lebende Entität, die kein Spieler ist, stirbt gerade                                                                                                                                                                                                                     | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                                  | Nein                                             |
| `entity_phase`       | Eine Entitätsvariante wechselt in eine andere Gesundheitsphase oder zurück zu ihrer Basis, siehe Phases. Löst bei einem Spieler nicht aus                                                                                                                                     | `rdpl`, `entity`, `from`, `to` (Phasennummern, `0` für die Basis)                                                                                                           | Nein                                             |
| `entity_tick`        | Alle `every` Ticks (20) für jede geladene Entität, die kein Spieler ist. Filter: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                               | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                                | Nein                                             |
| `projectile_hit`     | Ein Pfeil, Feuerball oder geworfener Gegenstand trifft eine Entität oder einen Block. `entity` ist das Geschoss, deshalb nennt der Filter `entity` es, etwa `minecraft:arrow`. Filter: `entity`, `dimension`, `biomes`                                                        | `rdpl`, `entity` (das Geschoss), `shooter`, `target`, `hit` (`"entity"` oder `"block"`), `pos`, `player` (wenn ein Spieler es abgeschossen hat)                             | Ja, und der Treffer stoppt es                    |
| `block_interact`     | Ein Spieler klickt einen Block rechts an                                                                                                                                                                                                                                      | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                                          | Ja                                               |
| `item_use`           | Ein Spieler klickt mit einem Item rechts, in der Luft oder auf einen Block. Ein Klick auf einen Block kann es für den Block und noch einmal für das Item auslösen                                                                                                             | `rdpl`, `pos` (null bei einem Klick in die Luft), `player`, `item`, `hand`, und `state`, wenn ein Block angeklickt wurde                                                    | Ja                                               |
| `block_click`        | Ein Spieler klickt einen Block links oder rechts an (`"cancel"` stoppt es)                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                                          | Ja                                               |
| `entity_interact`    | Ein Spieler klickt eine Entität rechts an (`"cancel"` stoppt es)                                                                                                                                                                                                              | `rdpl`, `entity`, `player`, `hand`                                                                                                                                          | Ja                                               |
| `chat`               | Ein Spieler schickt eine Chatnachricht. Ein Skript, das den Text `"cancel"` zurückgibt, bricht die Nachricht ab; jeder andere Text, den es zurückgibt, ersetzt die Nachricht                                                                                                  | `rdpl`, `player`, `message`                                                                                                                                                 | Ja                                               |
| `command_run`        | Ein Befehl soll gleich laufen (`"cancel"` stoppt ihn)                                                                                                                                                                                                                         | `rdpl`, `command`, `args`, `sender`, `player` (wenn ein Spieler ihn geschickt hat)                                                                                          | Ja                                               |
| `explosion`          | Eine Explosion bricht gleich Blöcke ab. `"cancel"` behält die Blöcke; Entitäten werden trotzdem verletzt                                                                                                                                                                      | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                                           | Ja                                               |
| `advancement`        | Ein Spieler erreicht einen Fortschritt                                                                                                                                                                                                                                        | `rdpl`, `player`, `id`                                                                                                                                                      | Nein                                             |
| `container_close`    | Ein Spieler schließt einen Behälterblock eines Packs                                                                                                                                                                                                                          | `rdpl`, `pos`, `player`, `container`                                                                                                                                        | Nein                                             |
| `inventory_change`   | Ein Platz im Inventar eines Spielers ändert sich. Während ein Fenster wie eine Truhe offen ist, wird die Änderung gemeldet, wenn es schließt                                                                                                                                  | `rdpl`, `player`, `slot`, `item`                                                                                                                                            | Nein                                             |
| `server_started`     | Der Server ist gestartet                                                                                                                                                                                                                                                      | `rdpl` (die Oberwelt)                                                                                                                                                       | Nein                                             |
| `server_stopping`    | Der Server wird gleich angehalten                                                                                                                                                                                                                                             | `rdpl` (die Oberwelt)                                                                                                                                                       | Nein                                             |
| `level_tick`         | Alle `every` Ticks (20), in jeder Dimension                                                                                                                                                                                                                                   | `rdpl`, `tick`, `dimension`                                                                                                                                                 | Nein                                             |
| `block_random_tick`  | Ein Block erhält einen Zufallstick                                                                                                                                                                                                                                            | `rdpl`, `pos`, `state`                                                                                                                                                      | Nein                                             |
| `block_fall_start`   | Ein Block beginnt zu fallen                                                                                                                                                                                                                                                   | `rdpl`, `pos`, `state`, `entity`                                                                                                                                            | Nein                                             |
| `block_fall_end`     | Ein fallender Block landet und wird an seiner Landestelle platziert. Er löst es nicht aus, wenn der Block stattdessen zerbricht                                                                                                                                               | `rdpl`, `pos`, `state`, `entity`                                                                                                                                            | Nein                                             |
| `block_pick`         | Ein kreativer Spieler wählt einen Block mit der mittleren Maustaste                                                                                                                                                                                                           | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                                    | Nein                                             |
| `item_consume`       | Ein Spieler beendet die Benutzung eines Items, etwa Essen oder Trinken                                                                                                                                                                                                        | `rdpl`, `player`, `item`                                                                                                                                                    | Nein                                             |
| `item_craft`         | Ein Spieler nimmt einen hergestellten oder geschmolzenen Gegenstand aus einem Werkstattraster oder einem Ofen                                                                                                                                                                 | `rdpl`, `player`, `item`, `source` (`"craft"` oder `"smelt"`)                                                                                                               | Nein                                             |
| `item_pickup`        | Ein Spieler hebt ein liegendes Item auf                                                                                                                                                                                                                                       | `rdpl`, `player`, `item`                                                                                                                                                    | Nein                                             |
| `item_toss`          | Ein Spieler wirft ein Item weg                                                                                                                                                                                                                                                | `rdpl`, `player`, `item`                                                                                                                                                    | Nein                                             |
| `block_harvest`      | Ein Spieler erntet eine reife Pflanze per Rechtsklick, siehe Rechtsklick-Ernte                                                                                                                                                                                                | `rdpl`, `pos`, `state` (die Pflanze, bevor sie geerntet wurde), `player`, `fortune`, `replant`                                                                              | Nein                                             |
| `trade`              | Ein Spieler schließt einen Dorfbewohner-Handel ab                                                                                                                                                                                                                             | `rdpl`, `entity` (der Dorfbewohner), `player`, `item` (was der Spieler bekommen hat), `bought`, `boughtSecond`, `sold` (Item-Stapel des Handels)                            | Nein                                             |
| `weight_tier`        | Das getragene Gewicht eines Spielers wechselt in eine andere Stufe der Item-Gewichtsregel oder fällt aus jeder Stufe heraus                                                                                                                                                   | `rdpl`, `player`, `from`, `to` (Stufennummern ab `0` gezählt, `-1` für keine Stufe)                                                                                         | Nein                                             |
| `structure_place`    | Eine Struktur aus einem Pack wird in die Welt geschrieben: eine Strukturkarte, ein Verlies oder ein Dorfgrundstück. Es feuert einmal für jede Struktur, im Chunk, der ihren Ursprung enthält, und läuft, während die Welt erzeugt wird                                        | `rdpl`, `pos` (der Ursprung der Struktur), `id` (der Schlüssel der Struktur), `dimension`                                                                                   | Nein                                             |
| `structure_respawn`  | Eine wiedererscheinende Struktur wurde zurückgesetzt (ihre `respawn`-Regel lief)                                                                                                                                                                                              | `rdpl`, `pos` (der Ursprung der Struktur), `id` (der Schlüssel der Struktur), `dimension`                                                                                   | Nein                                             |
| `raid_start`         | Ein Raid beginnt, ohne Spieler                                                                                                                                                                                                                                                | `rdpl`, `raid` (die Raid-ID), `waves` (wie viele Wellen er hat)                                                                                                             | Nein                                             |
| `raid_wave`          | Eine Welle eines Raids trifft ein, ohne Spieler                                                                                                                                                                                                                               | `rdpl`, `raid`, `wave` (die Welle, die eingetroffen ist), `waves`                                                                                                           | Nein                                             |
| `raid_end`           | Ein Raid endet, gewonnen oder verloren, ohne Spieler                                                                                                                                                                                                                          | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` bei einem Sieg)                                                                                                              | Nein                                             |
| `dialog_pick`        | Ein Spieler wählt eine Antwort, nachdem ihre `sets`, `runs`, `card` und `loot` gelaufen sind, bevor das Gespräch zu seinem nächsten Knoten weitergeht                                                                                                                         | `rdpl`, `dialog`, `node`, `reply` (die gewählte Nummer), `text` (der Text der Antwort)                                                                                      | Nein                                             |
| `dialog_end`         | Ein Gespräch endet, nachdem seine Funktion `closes` gelaufen ist                                                                                                                                                                                                              | `rdpl`, `dialog`, `node`                                                                                                                                                    | Nein                                             |
| `environment_change` | Eine Umgebung wird in einer Dimension an- oder ausgeschaltet, durch einen Befehl oder eine Jahreszeit. Das Laden einer gespeicherten Welt löst es nie aus                                                                                                                     | `rdpl`, `dimension`, `environment` (die erste Umgebung, die angeschaltet wurde, oder leer), `entered` und `left` (Listen von Namen), `pos` (der Spawn-Punkt der Dimension)  | Nein                                             |
| `dice_roll`          | Ein Wurf von `/rdplserver game` oder eines Items, das `rolls` hat, wird bekanntgegeben, nachdem seine Kartenregeln gelaufen sind                                                                                                                                              | `rdpl`, `pos`, `player` (keiner für die Konsole oder einen Befehlsblock), `what`, `total`                                                                                   | Nein                                             |

Ein Skript, dessen Endwert der Text `"cancel"` ist, bricht das Ereignis ab, überall dort, wo die Tabelle sagt, dass es wirkt. Ein Ereignis, das eine Zonenregel oder ein anderer Mod schon abgebrochen hat, erreicht nie ein Skript. `entity_despawn` feuert nicht bei Abschüssen, beim Entladen von Chunks oder bei `/kill`.

`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel` und `mod_event` lesen nur einige Filterschlüssel:

- `player_tick` und `dimension_change` lesen `dimension` und `item`.
- `loot_drop`, `entity_travel`, `map_reset`, `card_show`, `order_done`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier` und `dice_roll` lesen `dimension`, `entity`, `item` und `rank`.
- `loot_roll` liest `dimension`, `entity`, `table` und `targetType`.
- `block_interact` und `block_harvest` lesen jeden Schlüssel.
- `bell_ring` liest `dimension` und `block`.
- `entity_tick` liest `dimension`, `entity`, `biomes` und `caveRegions`; `projectile_hit` liest `dimension`, `entity` und `biomes`, wobei `entity` das Geschoss nennt.
- `structure_place` und `structure_respawn` lesen `dimension`, `biomes` und `caveRegions`; `environment_change` liest `dimension`.
- `biomes` und `caveRegions` werden außerdem von jeder oben genannten Art gelesen, die `dimension` liest, außer `mod_event`.
- `mod_event` liest `dimension` und `rank`.
- `server_tick` liest keinen Schlüssel.
- `rocket_launch` und `rocket_land` lesen `dimension` und `entity`.

`rank` nimmt den Schlüssel einer Rang-Definition oder eine Liste von Schlüsseln und trifft zu, wenn die Entität, um die es im Ereignis geht, einen dieser Ränge trägt. Ein Schlüssel ohne Namensraum nimmt den Namensraum der Pack-Datei, in der der Filter steht. Ereignisse, deren Entität keinen Rang hat, treffen nie auf einen Filter mit `rank` zu. `rdpl.rank(entity)` gibt einem Skript denselben Schlüssel als Text, oder einen leeren Text für eine Entität ohne Rang. Der Rang eines Mobs wird ausgewürfelt, wenn er in die Welt kommt, und `entity_spawn` läuft danach, sodass `rdpl.rank(entity)` schon in einem `entity_spawn`-Skript antwortet.

Hat der Filter einen Schlüssel, den das Ereignis nicht liest, wird der Eintrag übersprungen, und das Log sagt `the <event> event does not read the filter key '<key>', skipping the entry`.

Weitere Angaben zu diesen Ereignissen:

- `entity` nimmt IDs und die Arten `#monster`, `#creature`, `#ambient`, `#water_creature` und `#skeleton`.
- Bei `loot_drop` ist `entity` das Mob, das gestorben ist, und `item` ist das Item, das sein Töter hält. Bei `entity_travel` ist `entity` die Entität, die reist.
- `loot_roll` feuert einmal für jeden Wurf einer Beutetabelle, nachdem die Drops deaktivierter Items entfernt sind. Es feuert für jede Beutetabelle, auch die Todestabelle eines Mobs, sodass der Tod eines Mobs sowohl `loot_drop` als auch `loot_roll` feuern lässt. `entity` ist das Mob, zu dem die Tabelle gehört, und leer bei einer Kiste. `player` ist der Spieler, der das Mob getötet oder die Kiste geöffnet hat, und leer, wenn kein Spieler den Wurf verursacht hat, etwa bei einem Trichter oder einem Befehl. `pos` ist die Position des Mobs, sonst die des Spielers, sonst der Ursprung der Welt.
- `table` und `targetType` nehmen einen Wert oder eine Liste. `table` passt auf die ganze ID (`shrine:chests/vault`) oder auf die ID ohne ihren Namensraum (`chests/vault`). `targetType` ist `chest` für einen Pfad, der mit `chests/` beginnt, `block` für `blocks/`, `entity` für `entities/`, `fishing` für `gameplay/fishing` und `other` für jeden anderen Pfad.
- Ein `loot_roll`-Skript feuert nicht erneut für einen Wurf, den seine eigenen Befehle auslösen.
- `player_tick` und `server_tick` laufen alle 20 Ticks, sofern `every` nichts anderes sagt.
- `server_tick` läuft einmal für den Server, nach der Uhr der Oberwelt, und hat keinen Spieler.

Ein Skript für eine der neuen Ereignisarten, das fehlschlägt oder die Zeitgrenze überschreitet, wird bis zum nächsten Neuladen abgeschaltet, und das Log sagt `Script <name> is turned off until the next reload`. Skripte der anderen Ereignisse laufen weiter.

Die neuen Arten:

```json
{
  "event": "entity_death",
  "filter": { "entity": "#monster", "dimension": "0" },
  "script": "rdpl.actionbar('A monster died at ' + pos.getX() + ' ' + pos.getZ());"
}
```

```json
{
  "event": "rocket_launch",
  "filter": { "dimension": "0", "entity": "galacticraftcore:rocket_t1" },
  "script": "to == 5 ? 'cancel' : 'go';"
}
```

- `map_reset` feuert einmal, in der Oberwelt, wenn ein Kartenreset fertig ist; `swept` ist die Anzahl der Entitäten, die der Reset entfernt hat. Es hat keine `entity` und keinen `player`.
- `gate_open` feuert, wenn sich ein Tor für einen Spieler öffnet, was auch passiert, wenn eine Karte oder ein Befehl es öffnet; `gate` ist der Schlüssel des Tors. `gate_unlock` feuert im selben Moment; `gate_refused` feuert immer dann, wenn ein Tor einen Spieler zurückweist, von einem Portal, einem Portway oder einem Container-Upgrade.
- `portal_lit` und `portal_travel` nennen den Portal-Block in `portal`, `portway_activate` und `portway_travel` den Portway-Block in `portway` und sein `network`; `portway_travel` setzt außerdem `from` auf den Portway, den es verlässt (leer bei einem Item), und `to` auf den, zu dem es reist, und `container_open` den Container-Block in `container`. Jedes liest die Filter-Schlüssel `dimension`, `entity`, `item`, `rank`, `biomes` und `caveRegions` sowie den Schlüssel seines eigenen Namens: `gate` für `gate_open`, `gate_unlock` und `gate_refused`, `portal`, `portway` oder `container`. Der Wert ist eine ID, ein reiner Pfad wie `ember_portal` oder eine Liste davon.

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` feuert, wenn eine Rakete eines Items mit `firework` explodiert; `firework` ist der Itemname und `pos` die Blockposition der Explosion. Es hat keinen `player`.
- `card_show` feuert, nachdem eine Kartenregel einem Spieler ihre Karte gezeigt hat; `card` ist der Regelschlüssel.
- `board_move` feuert, nachdem ein Zug gespielt wurde, bevor ein Spiel, das er beendet, geschlossen wird; `from` und `to` sind die Felder als Text, etwa `e2`, `player` ist der erste online Spieler, der die Seite hält, die gezogen hat, und er ist leer, wenn der Computer gezogen hat. `board_end` feuert, wenn das Ergebnis gesetzt wird; es hat keinen `player`. Beide setzen `pos` auf die Startposition des Bretts.
- `bell_ring` feuert auf dem Server kurz bevor der Glockenblock eines Packs läutet, egal ob ein Spieler ihn angeklickt hat, ein Projektil ihn getroffen hat oder Redstone ihn angetrieben hat. `pos` und `state` gehören zur Glocke, `player` ist der Spieler, der sie angeklickt hat, und er ist leer bei einem Projektil oder Redstone, und `"cancel"` lässt die Glocke stumm. Es liest den `block`-Filter ebenso wie `dimension`.

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` feuert, nachdem eine Herzbelohnung oder ein Herzverlust gewährt und die Herzen angewendet wurden; `reward` ist die `id` des Eintrags, und `loss` ist `true` bei einem Verlust. Es liest die Filter-Schlüssel `dimension`, `entity`, `item`, `rank`, `biomes` und `caveRegions`, ebenso wie `player_downed`, `player_revived` und `exposure_level`.
- `player_downed` feuert nach den Kartenregeln für einen Spieler, der zu Boden ging; `by` ist die Entität, die den Schlag ausgeteilt hat, leer, wenn es keine gab. `player_revived` feuert, nachdem ein Teammitglied einen Spieler wiederbelebt hat; `by` ist der Wiederbeleber.
- `exposure_level` feuert nach den Karten, wenn sich die Stufe eines Spielers in einer Gefahr ändert; `hazard` ist der Dateiname der Gefahr, `from` und `to` sind die alte und die neue Stufe, und `0` bedeutet nicht ausgesetzt. Es feuert nicht bei der ersten Messung, nachdem ein Spieler beitritt.
- `round_start` feuert einmal, in der Oberwelt, wenn eine Runde öffnet, vor den `round_start`-Karten. `round_end` feuert einmal, in der Oberwelt, wenn das Ziel einer Runde endet, vor den `round_end`-Karten; `objective` ist der Name des Ziels und `winner` der angezeigte Name des Gewinners, leer, wenn die Runde keinen hat. Keins von beiden hat eine `entity` oder einen `player`, und keins liest einen Filter-Schlüssel.
- `team_join` und `team_leave` feuern nach den Karten `team_joined` und `team_left`, für einen Spieler, der online ist; `team` ist der Name des Teams und `teamName` der Name, unter dem es angezeigt wird. Ein Wechsel von einem Team zum anderen feuert erst `team_leave` und dann `team_join`. `intro_done` feuert, nachdem ein Spieler die Welteinführung beendet hat, einmal pro Anzeige. Alle drei lesen die Filter-Schlüssel `dimension`, `entity`, `item`, `rank`, `biomes` und `caveRegions`.

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` feuert für jeden Wurf, der benennt, was gewürfelt wurde: `coin`, eine Schreibweise wie `2d6`, ein Pack-Würfel oder ein Stapel. `what` ist dieser Name, mit der Schreibweise ausgeschrieben, so wie der Kartenschlüssel `roll` sie liest, und `total` ist die Zahl, auf die der Wurf kam (ein Stapel gibt den Platz der gezogenen Karte im Stapel, ab 1 gezählt). Würfe, die einen Spieler, ein Team oder einen Gewinner eines Gleichstandes bestimmen, feuern nichts. Es liest `dimension`, `entity`, `item` und `rank`.
- `order_done` feuert, wenn ein Arbeitsauftrag erfüllt wird, einmal für jeden Spieler, den er belohnt, nach den eigenen Belohnungen des Auftrags; `sign` ist das Wort `sign` des Auftrags, leer, wenn es keins hat.
- `player_logout` feuert, wenn ein Spieler den Server verlässt. `player_respawn` feuert, nachdem ein Spieler wiederbelebt wurde oder aus dem End zurückgekehrt ist.
- `player_death` feuert, wenn ein Spieler stirbt, und `entity_death`, wenn eine andere lebende Entität stirbt, beide vor den Drops. Sie haben `attacker` und `damageType` wie `entity_hurt`, und `"cancel"` bewirkt bei ihnen nichts. `entity` ist die, die gestorben ist.
- `block_interact` feuert auf dem Server, wenn ein Spieler einen Block rechts anklickt, einmal pro Hand. Es hat `state`, `facing` (die angeklickte Seite als Text) und `hand`, und `"cancel"` stoppt den Klick. Es liest den `block`-Filter ebenso wie `dimension`, `entity` und `item`.
- `entity_hurt` bekommt außerdem `hurt`. `hurt.getAmount()` ist der Schaden, und `hurt.setAmount(value)` ersetzt ihn durch eine Zahl von null oder mehr. Beides ist der Schaden vor der Rüstung, sodass Rüstung und Verzauberungen trotzdem reduzieren, was die Entität am Ende nimmt; null hebt den Schaden des Treffers auf.
- `loot_drop` entfernt alle Drops des Mobs, wenn das Skript `"cancel"` zurückgibt.
- `block_break` bekommt `drops`, ein Objekt mit `drops.clear()`, das jeden Drop des Blocks entfernt, und `drops.add(item, count)`, das einen Stapel von höchstens 32 pro Abbau hinzufügt. Es ändert die Drops nur, wenn der Block Items fallen lässt und der Abbau nicht abgebrochen wird.

`drops` bei `loot_drop` ist die Liste der Drops des Mobs. `drops.size()` gibt die Zahl der Stapel zurück, `drops.stack(index)` gibt den Itemstapel an einem Index zurück, `drops.remove(index)` entfernt einen Stapel, `drops.clear()` entfernt alle, und `drops.add(item, count)` fügt einen Stapel hinzu, der dort erscheint, wo das Mob starb. Ein Skript darf höchstens 32 Stapel pro Tod hinzufügen. Mehr stoppt das Skript mit `A loot_drop script can add at most 32 stacks`. Ein unbekanntes Item oder eine Anzahl unter 1 stoppt es mit `Unknown item`. Beides sind Skriptfehler wie alle anderen.

`drops` bei `loot_roll` ist die Liste, die die Tabelle gewürfelt hat, und sie hat dieselben Methoden. Die Grenze von 32 Stapeln gilt pro Wurf, und die Fehlermeldung lautet `A loot_roll script can add at most 32 stacks`.

`mod_event` lässt ein Skript auf ein Ereignis eines anderen Mods hören, oder eines des Spiels selbst, über seinen Klassennamen. Trage den vollständigen Klassennamen in `class` ein. Das Log meldet und ignoriert den Eintrag in diesen Fällen:

- `class` fehlt: `a mod_event needs a class`.
- Es gibt keine solche Klasse: `the class <name> was not found`.
- Die Klasse ist keine Ereignisklasse, auf die man hören kann: `the class <name> is not a Forge event`.
- `bus` nennt keinen bekannten Bus: `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`.
- Die Klasse ist abstrakt, und `subclasses` ist nicht `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Forge sendet die meisten Ereignisse auf dem `forge`-Bus, dem Standard. Einige Ereignisse der Weltgenerierung unter `net.minecraftforge.event.terraingen` laufen auf eigenen Bussen. Auf `terrain_gen`: `InitNoiseGensEvent`, `InitMapGenEvent`, `PopulateChunkEvent$Populate`, `DecorateBiomeEvent$Decorate`, `SaplingGrowTreeEvent`, `WorldTypeEvent$BiomeSize`, `WorldTypeEvent$InitBiomeGens`, `BiomeEvent$GetVillageBlockID` und `BiomeEvent$CreateDecorator`. Auf `ore_gen`: `OreGenEvent$Pre`, `OreGenEvent$Post` und `OreGenEvent$GenerateMinable`. Die übrigen Ereignisse dieses Pakets, etwa `PopulateChunkEvent$Pre` und `DecorateBiomeEvent$Post`, bleiben auf `forge`. Ein Eintrag, dessen Klasse auf einem anderen Bus gesendet wird als in seinem `bus`, bleibt erhalten, und das Log warnt `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`. Jeder erhaltene Eintrag schreibt die Zeile `mod_event hears <name> on the <bus> bus`, damit das Log zeigt, was jeder Eintrag hört.

Nur diese genaue Klasse zählt, es sei denn, `subclasses` ist `true`. Mit ihm löst ein Ereignis jeder Klasse, die `class` erweitert, das Skript ebenfalls aus, und die Log-Zeile endet mit `, and every event that extends it`. Das Skript läuft nur im Server-Thread, in der Welt der Entität oder des Ereignisses, oder in der Oberwelt, wenn das Ereignis keins von beiden hat. Ein Ereignis derselben Klasse, das das Skript selbst auslöst, startet es nicht erneut. Das Skript bekommt `rdpl`, `event` (das Ereignisobjekt) und `player` (den Spieler, um den es im Ereignis geht, oder `null`). Bei einem Amboss-Update (`net.minecraftforge.event.AnvilUpdateEvent`) ist das der Spieler am Amboss, und das Skript läuft in der Dimension dieses Spielers. Bei einem Verzauberungs-Stufenereignis (`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`) läuft das Skript in der Dimension des Tisches, `pos` ist der Tisch, und `player` ist der nächste Spieler innerhalb von 8 Blöcken, oder `null`. Der `filter` eines `mod_event` nimmt `dimension`, und `rank` für die Entität, um die es im Ereignis geht. `every` und die anderen Schlüssel wirken wie bei jedem Ereignis. Ein Ergebnis `"cancel"` bricht das Ereignis ab, wenn es abgebrochen werden kann.

### Registry-Skripte

`<namespace>/scripts/registries/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Ein Registry-Skript fügt Objekte zu einer Spiel-Registry hinzu, während das Spiel lädt, was ein Pack sonst nicht kann. Dafür muss die Kategorie `content` `load` an und `vanillaClients` aus haben, wie bei Blöcken und Items.

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("mypack:script_food", new Food(4, 0.3, false));
```

| Schlüssel    | Pflicht         | Wert                    | Standard | Was er macht                                                                                                           |
| ------------ | --------------- | ----------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------- |
| `requires`   | nein            | Liste von Zeichenketten | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                  |
| `registry`   | ja              | Registry-Name           | keiner   | Die Registry, zu der hinzugefügt wird, so benannt, wie Forge sie nennt, etwa `minecraft:items` oder `minecraft:blocks` |
| `script`     | eins von beiden | Text                    | keiner   | Inline-JavaScript, das läuft                                                                                           |
| `scriptFile` | eins von beiden | Pfad                    | keiner   | Ein Pfad unter `scripts/` im selben Namespace, der auf `.js` endet                                                     |

Das Skript läuft einmal, wenn diese Registry für die Registrierung öffnet, nachdem jeder Mod seine eigenen Objekte registriert hat. Es bekommt zwei Werte:

- `registry` hat eine Methode, `register(name, object)`, die `object` unter `name` hinzufügt.
- `java(className)` gibt eine Java-Klasse über ihren vollständigen Namen zurück, damit das Skript das Objekt bauen kann. Eine Klasse, die es nicht gibt, scheitert mit `The class <name> was not found`.

Das Skript bekommt kein `rdpl`, weil noch keine Welt existiert.

`register` schreibt ins Log und registriert das Objekt nicht, und das Skript läuft weiter, in diesen Fällen:

- Das Objekt ist nicht die Art, die die Registry hält: `is not a <type>, not registering it`.
- Der Name liegt nicht im eigenen Namespace des Packs: `is not in the pack namespace <namespace>, not registering it`.
- Der Name ist schon vergeben: `is already registered in <registry>, skipping it`.
- Die Registry selbst lehnt das Objekt ab: `could not be registered`.

Ein Erfolg schreibt `Script <name> registered <id> in <registry>` ins Log.

Der Eintrag selbst wird ins Log geschrieben und ignoriert, in diesen Fällen:

- `registry` fehlt: `needs a registry`.
- Er hat kein Skript: `needs script or scriptFile`.
- Kein Mod stellt die Registry bereit: `no mod provides the registry '<name>', ignoring it`.

Ein Registry-Skript, das fehlschlägt oder die Zeitgrenze überschreitet, wird bis zum nächsten Neuladen abgeschaltet. Ein so registriertes Objekt hat nur, was das Skript ihm gegeben hat, also braucht ein Block oder Item weiterhin sein eigenes Modell, seine Textur und seine Lang-Einträge.

### Wo Skriptdateien liegen

Alles, was mit Skripten zu tun hat, liegt im Ordner `scripts/` des Packs. Ereigniseinträge gehören in `scripts/events/`. Eine `.js`-Datei kann überall unter `scripts/` liegen, und sie wird über ihren Pfad im Pack benannt: `"scriptFile": "scripts/trophy_altar.js"` liest also `<namespace>/scripts/trophy_altar.js`. Ein Item nennt sein Skript auf dieselbe Weise, mit `script` oder `scriptFile` (siehe [Items](03-blocks-and-items-2.md#items)), und ebenso ein Pack-Befehl (siehe [Pack-Befehle](11-reference.md#pack-befehle)).

Ein Item-Skript läuft auf dem Server, wenn ein Spieler mit dem Item rechts klickt. Es bekommt `rdpl`, `item` (den Stapel in der Hand, mit dem geklickt wurde), `hand` (den Text `MAIN_HAND` oder `OFF_HAND`), `player`, `pos` (den angeklickten Block, oder bei einem Klick in die Luft den Block, in dem der Spieler steht) und `facing` (die angeklickte Seite, oder bei einem Klick in die Luft die Blickrichtung des Spielers, als Text wie `north` oder `up`). Ein Ergebnis `"cancel"` überspringt nur das `cooldown` des Items. Der Rechtsklick passiert trotzdem.

Ein Befehlsskript bekommt `rdpl`, `sender` (siehe [Pack-Befehle](11-reference.md#pack-befehle) für dessen Methoden) und je eine Variable für jedes Argument.

### Das rdpl-Objekt

Ein Skript erreicht das Spiel über `rdpl`. Seine Mitglieder:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
```

| Mitglied                                             | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                             | Der Spieler, oder `null`, wenn das Ereignis keinen hat                                                                                                                                                                                                                                                                                                                                                                                                              |
| `level`                                              | Die Welt                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `runCommand(command)`                                | Führt einen Befehl als Spieler aus, oder am Weltspawn, wenn kein Spieler da ist, auf der Berechtigungsstufe, die `scriptLevel` in der Konfiguration setzt (standardmäßig 2). Gibt true bei Erfolg zurück                                                                                                                                                                                                                                                            |
| `give(item, count)`                                  | Gibt dem Spieler eine Anzahl eines Items                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `actionbar(text)`                                    | Zeigt Text in der Aktionsleiste des Spielers. Tut nichts, wenn kein Spieler da ist                                                                                                                                                                                                                                                                                                                                                                                  |
| `cooldown(item, ticks)`                              | Setzt das Item für den Spieler für so viele Ticks in Abklingzeit. Tut nichts ohne Spieler, und ein unbekanntes Item wirft in jedem Fall einen Script-Fehler                                                                                                                                                                                                                                                                                                         |
| `card(id, "key=value", ...)`                         | Zeigt eine Karte mit ihren Argumenten. Gibt false zurück bei einer unbekannten Karten-ID oder ohne Spieler, sonst true. Ein Argument, das nicht `key=value` ist, wird verworfen                                                                                                                                                                                                                                                                                     |
| `schedule(ticks, function)`                          | Führt die Funktion nach den Ticks aus, mindestens 1 Tick später. Höchstens 1000 warten gleichzeitig; darüber hinaus werden die weiteren verworfen. Die Warteschlange wird beim Neuladen und beim Entladen der Oberwelt geleert. Eine Funktion, die ein Ereignis mit einem Spieler geplant hat, wird verworfen, wenn dieser Spieler bei Fälligkeit offline ist                                                                                                       |
| `data()`, `data(player)`, `teamData(name)`           | Ein gespeicherter Speicher mit `get`, `set`, `has` und `remove`. Hält Text, Zahlen und true/false und wird im Weltspeicher gehalten. `data()` ist der der Welt, `data(player)` der des Spielers, `teamData(name)` der eines Teams. `data()` und `teamData` geben `null` zurück, wenn die Welt keinen Speicher hat, und `data(player)` wirft einen Script-Fehler, wenn kein Spieler da ist                                                                           |
| `clearData(scope)`                                   | Leert einen gespeicherten Speicher. Der Bereich ist `"world"`, `"player"` für den Spieler, für den das Skript läuft, oder `"team:<name>"`. Jeder andere Bereich wirft einen Skriptfehler                                                                                                                                                                                                                                                                            |
| `sync(name, value)`                                  | Setzt einen synchronisierten Wert für den Spieler, oder für die Welt, wenn das Ereignis keinen Spieler hat. Der Wert muss Text, eine Zahl oder true/false sein, sonst wirft der Aufruf einen Script-Fehler. Gibt true zurück, wenn er gesetzt wird, und false, wenn die Regeln ihn ablehnen, was das Log sagt                                                                                                                                                       |
| `syncTo(player, name, value)`                        | Dasselbe für einen anderen Spieler                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `syncAll(name, value)`                               | Dasselbe für die Welt                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `unsync(name)`                                       | Entfernt den Wert des Spielers, oder den der Welt, wenn das Ereignis keinen Spieler hat. Gibt true zurück, wenn es einen gab                                                                                                                                                                                                                                                                                                                                        |
| `unsyncFor(player, name)`                            | Dasselbe wie `unsync`, für einen anderen Spieler. Gibt true zurück, wenn es einen Wert zum Entfernen gab                                                                                                                                                                                                                                                                                                                                                            |
| `unsyncAll(name)`                                    | Dasselbe wie `unsync`, für die Welt                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `syncedFor(player, name)`                            | Dasselbe wie `synced`, für einen anderen Spieler: dessen eigener Wert, dann der seines Teams, dann der der Welt, dann der Standard. Gibt `null` zurück, wenn keiner gesetzt ist                                                                                                                                                                                                                                                                                     |
| `synced(name)`                                       | Gibt den Wert so zurück, wie ein Lesen ihn sieht: den eigenen Wert des Spielers, dann den seines Teams, dann den der Welt, dann den Standard. Hat das Ereignis keinen Spieler, dann den Wert der Welt, dann den Standard. Gibt `null` zurück, wenn keiner gesetzt ist                                                                                                                                                                                               |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | Prüft, setzt oder entfernt einen Tag am Spieler. Ohne Spieler ist `hasStage` false, und die beiden anderen tun nichts                                                                                                                                                                                                                                                                                                                                               |
| `score(objective)`, `setScore(objective, value)`     | Liest oder setzt den Punktestand des Spielers in einem Scoreboard-Ziel. Ohne Spieler gibt `score` 0, und `setScore` tut nichts; `setScore` wirft einen Script-Fehler bei einem unbekannten Ziel, mit oder ohne Spieler                                                                                                                                                                                                                                              |
| `team()`                                             | Der Name des Teams des Spielers, oder ein leerer Text, wenn der Spieler keins hat oder kein Spieler da ist                                                                                                                                                                                                                                                                                                                                                          |
| `joinTeam(name)`                                     | Setzt den Spieler in das Team mit diesem Namen aus dem Pack, so wie der eigene Beitritt des Teams es tut, sodass die Karten `team_joined` und `team_left` sowie die Ereignisse `team_join` und `team_leave` feuern. Gibt false zurück für einen Namen, den kein Pack definiert, oder wenn kein Spieler da ist, sonst true                                                                                                                                           |
| `teamScore(objective)`                               | Der Punktestand des Teams des Spielers auf einem Scoreboard-Ziel. Gibt 0 zurück für ein unbekanntes Ziel, einen Spieler ohne Team oder ohne Spieler                                                                                                                                                                                                                                                                                                                 |
| `addScore(objective, points)`                        | Schreibt dem Spieler Punkte auf einem Punkteziel der Datei `scores` eines Packs gut, so wie ein Kill oder eine Karte es tut, sodass `individuals`, `teamTotals`, `ends` und die Dimensionen der Regel gelten und eine Runde, die ihren Punktestand erreicht, endet. Tut nichts für ein Ziel, das kein Pack wertet, wenn die Runde vorbei ist oder ohne Spieler                                                                                                      |
| `roundRunning()`                                     | Wahr, solange eine Runde läuft, die endet und ihre Teams sperrt; falsch zwischen den Runden und wenn keine Runde das tut                                                                                                                                                                                                                                                                                                                                            |
| `rank(entity)`                                       | Der Schlüssel des Mob-Rangs, den die Entität ausgewürfelt hat, etwa `mypack:elite`, oder ein leerer Text, wenn sie keinen hat                                                                                                                                                                                                                                                                                                                                       |
| `dialog(id)`                                         | Öffnet den Dialog mit dieser ID für den Spieler, ohne Sprecher. Gibt false zurück für eine unbekannte Dialog-ID oder wenn kein Spieler da ist, sonst true                                                                                                                                                                                                                                                                                                           |
| `isDisabled(itemId)`                                 | Wahr, wenn [Deaktivierte Blöcke und Items](04-crafting-loot-and-trade.md#deaktivierte-blöcke-und-items) das Item in der Dimension deaktiviert, in der das Skript läuft. Nimmt eine ID wie `minecraft:wool` oder `minecraft:wool:5`; eine ID, zu der kein Item existiert, wird protokolliert und ergibt false                                                                                                                                                        |
| `hearts()`                                           | Die Herzen des Spielers unter den Herzregeln, etwa `10`, `0` ohne Spieler                                                                                                                                                                                                                                                                                                                                                                                           |
| `grantHearts(id)`                                    | Gewährt dem Spieler die Herzbelohnung oder den Herzverlust mit dieser `id`, unabhängig von ihrem `when`. Wahr, wenn sie gewährt wurde; falsch, wenn es keinen solchen Eintrag gibt, er ein `while_met`-Eintrag ist oder sein Limit erreicht ist                                                                                                                                                                                                                     |
| `gate(name)`                                         | Das Tor mit diesem Schlüssel oder Dateinamen, oder ein Skriptfehler, wenn es keins gibt. Sein `open()` ist wahr, wenn das Tor den Spieler des Ereignisses einlässt; `grant(player)` öffnet es für einen Spieler, und `revoke(player)` schließt es wieder, so wie `/rdplserver gate grant` und `revoke` es tun. `grant` gibt false zurück für ein Team-Tor, wenn der Spieler kein Team hat                                                                           |
| `hasAdvancement(id)`                                 | Wahr, wenn der Spieler den Fortschritt hat                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `weight(player)`                                     | Das getragene Gewicht des Spielers unter der Item-Gewichtsregel, so wie die Gewichtsleiste es zählt. 0, wenn keine Gewichte definiert sind, oder für einen Spieler, den die Regel nicht zählt, etwa im Kreativmodus, außer `creative` ist gesetzt                                                                                                                                                                                                                   |
| `weightLimit(player)`                                | Die Gewichtsgrenze des Spielers, einschließlich der Boni. 0, wenn keine Gewichte definiert sind                                                                                                                                                                                                                                                                                                                                                                     |
| `world.scan(player, match)`                          | Zählt passende Items im Inventar des Spielers und in den Shulker-Boxen darin. `match` ist eine Item-ID, eine `#`-Form oder eine Funktion, die jeden Stapel bekommt                                                                                                                                                                                                                                                                                                  |
| `world.scanAt(x, y, z, match)`                       | Dasselbe Zählen, für den Container-Block an dieser Position. 0 in einem Claim, in dem der Spieler nicht bauen darf, solange `respectClaims` eingeschaltet ist                                                                                                                                                                                                                                                                                                       |
| `world.capability(x, y, z, type)`                    | Gibt den Handler des Blocks an dieser Position für `type` zurück, also `"items"`, `"fluids"` oder `"energy"`. Zuerst wird der Block ohne Seite gefragt, dann jede der sechs Seiten. `"items"` nimmt auch jeden einfachen Inventarblock an. Gibt `null` zurück, wenn der Block nicht geladen ist, keinen solchen Handler hat, in einem Claim liegt, in dem der Spieler nicht bauen darf, solange `respectClaims` eingeschaltet ist, oder `type` ein anderer Wert ist |
| `world.scanAt(who, match)`                           | Dasselbe Zählen, für den Item-Speicher einer Entität. `who` ist die Entität oder ihre UUID als Text. Gibt 0 zurück, wenn die Entität nicht geladen ist oder keinen Speicher hat                                                                                                                                                                                                                                                                                     |
| `world.capability(who, type)`                        | Dasselbe wie die Positionsform, für den Speicher einer Entität: `who` ist die Entität oder ihre UUID als Text, und `type` ist `"items"`, `"fluids"` oder `"energy"`. Gibt `null` zurück, wenn die Entität nicht geladen ist oder keinen Speicher dieser Art hat                                                                                                                                                                                                     |
| `world.biome(x, y, z)`                               | Die Biom-ID an der Position, etwa `minecraft:plains`. Gibt `null` zurück, wenn die Position nicht geladen ist                                                                                                                                                                                                                                                                                                                                                       |
| `world.caveRegion(x, y, z)`                          | Der Schlüssel der Höhlenregion an der Position, etwa `mypack:crystal`. Gibt `null` zurück außerhalb jeder Höhlenregion oder wenn die Position nicht geladen ist                                                                                                                                                                                                                                                                                                     |
| `world.nearest(kind, x, y, z)`                       | Die nächste Struktur dieser Art, als Objekt mit `x`, `y` und `z`, oder `null`. `kind` ist der Name einer Struktur, die RDPL platziert hat, dieselben Namen, die `/rdpl goto` annimmt. Es liest nur die Orte, die RDPL schon aufgezeichnet hat, und durchsucht nie die Welt; Vanilla-Strukturen findet man mit `/locate`                                                                                                                                             |
| `world.inStructure(x, y, z, id)`                     | Wahr, wenn die Position in der Struktur liegt oder innerhalb von 32 Blöcken einer platzierten. `id` ist ein Vanilla-Strukturname oder ein Name einer platzierten Struktur                                                                                                                                                                                                                                                                                           |
| `world.dimension()`                                  | Eine nur lesbare Sicht auf die Dimensionsmerkmale der Welt mit `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (die Namen der aktiven Umgebungen) und `season` (der Name der Jahreszeit oder `null`). Eine Dimension ohne Definition meldet die Vanilla-Werte                                                                                                                                                              |
| `playIntro()`                                        | Spielt die Welteinführung für den Spieler ab, mit den Dateien, deren `when` und `requires` für ihn gelten, auch eine mit `once`, die er schon gesehen hat. Wahr, wenn sie startet. Falsch ohne Spieler, wenn der Spieler schon eine Einführung liest, auf einem Vanilla-Client oder wenn keine Datei gilt                                                                                                                                                           |
| `environment(dimension)`                             | Die Namen der aktiven Umgebungen der Dimensions-ID, etwa `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                     |
| `season(dimension)`                                  | Der aktuelle Jahreszeitname der Dimensions-ID, oder `null`, wenn sie keine Jahreszeiten hat                                                                                                                                                                                                                                                                                                                                                                         |
| `world.placeStructure(template, x, y, z)`            | Platziert eine Strukturvorlage an der Position. Gibt false zurück, wenn es keine solche Vorlage gibt, oder, bei eingeschaltetem `respectClaims`, wenn ein Teil davon in einem Claim liegt, in dem der Spieler nicht bauen darf                                                                                                                                                                                                                                      |
| `world.summon(id, x, y, z, nbt)`                     | Erzeugt eine Entität an der Position, mit optionalem NBT. Schlechtes NBT wirft einen Skriptfehler (`Bad entity NBT`), und false kommt zurück, wenn die Entität nicht erzeugt werden konnte oder, bei eingeschaltetem `respectClaims`, wenn die Position in einem Claim liegt, in dem der Spieler nicht bauen darf. Bei leerem NBT bekommt ein Mob außerdem dieselbe Ersteinrichtung wie bei einem natürlichen Spawn                                                 |

### Was ein Skript erreichen kann

Ein Ereignisskript, ein Item-Skript und eine geplante Funktion sehen nur das Objekt `rdpl`, die Werte, die das Ereignis ihnen übergibt (siehe die Tabelle der Ereignisarten), und was die Methoden dieser Objekte zurückgeben. `java` und `Packages` gibt es in ihnen nicht, sie können also keine Java-Klasse nennen oder mit `new` ein Objekt bauen. `Packages` gibt es in keinem Skript.

Ein Registry-Skript bekommt außerdem `java(className)`, das die Klasse mit diesem vollen Namen zurückgibt, etwa `net.minecraft.item.ItemFood`. Jede Klasse auf dem Klassenpfad des Spiels lässt sich so anfordern, ohne Erlaubnisliste. Eine Klasse, die noch nicht geladen ist, wird durch den Aufruf geladen und initialisiert. Ein Name, der keine Klasse ist, scheitert mit `The class <name> was not found`.

In jedem Skript wird ein Objekt dieser Arten abgelehnt, wenn ein Aufruf es zurückgibt oder übergibt: ein `Class`, ein `ClassLoader`, ein `Thread`, ein `Runtime` und die Reflection-Objekte (`Method`, `Field`, `Constructor`). Das Skript stoppt mit `Scripts may not use <class>`, und das Log bekommt eine Zeile `Script <name> failed:`.

### Grenzen

- Ein Lauf stoppt nach 50 ms. Die Log-Fehlermeldung nennt das Skript. Die Zeit wird alle 10000 Anweisungen geprüft, daher ist der Stopp ungenau, und ein Lauf kann etwas darüber hinausgehen.
- Ein `try`/`catch` kann einen Lauf nicht über diese Grenze hinaus am Leben halten.
- Fehler werden mit dem Pfad des Skripts im Pack geloggt. Sie bringen das Spiel nie zum Absturz.
- `every` und die Filter werden vor einem Skript geprüft, daher kosten Ereignisse, die nicht passen, fast nichts.
- Skripte werden einmal kompiliert und bis zu `/rdplserver reload` zwischengespeichert.

### Skript-Einstellungen

*scripts*

Diese liegen in der Kategorie `scripts` der Konfiguration, und `scriptLevel` in `commands`.

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  },
  "commands": {
    "scriptLevel": 2,
    "commandLevels": ["gate=3", "weight own=0", "talk open=2"]
  }
}
```

| Schlüssel                | Wert                                | Standard | Was er bewirkt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------------ | ----------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`         | Liste von Ereignisarten oder `none` | leer     | Die Arten, die ein Skript bis zum nächsten Neuladen abschalten, wenn es fehlschlägt oder zu lange läuft. Leer behält den Standard: jede Art außer `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` und `player_login`. `none` schaltet kein Skript ab. Eine Liste ersetzt den Standardsatz                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `errorLogLimit`          | whole number, `0` for no limit      | `0`      | Wie viele Fehler das Log für ein Skript nennt. Am Limit steht eine Zeile, dass das Skript so viele ins Log geschrieben hat, und seine späteren Fehler werden erst nach dem nächsten Neuladen geloggt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `timeLimitMs`            | Millisekunden, mindestens 1         | `50`     | Wie lange ein Skriptlauf dauern darf, bevor er angehalten wird                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `tickBudgetMs`           | Millisekunden, `0` für kein Limit   | `0`      | Das Höchstmaß, das alle Skripte zusammen in einem Server-Tick verbrauchen dürfen. Ein Skriptlauf, der danach starten würde, wartet auf den nächsten Tick, und fällige geplante Funktionen warten dafür in der Warteschlange                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `maxScheduledPerScript`  | ganze Zahl, `0` für kein Limit      | `0`      | Wie viele geplante Funktionen ein Skript gleichzeitig warten lassen darf. Weitere werden verworfen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `respectClaims`          | `true` oder `false`                 | `false`  | `true`: `placeStructure`, `summon`, die Positionsform von `capability` und von `scanAt` lehnen einen Platz innerhalb eines Anspruchs ab, in dem der Spieler des Skripts nicht bauen darf. Ohne Spieler lehnt jeder Anspruch ab. `false` ignoriert Ansprüche                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `commands.scriptLevel`   | `0` bis `4`                         | `2`      | Die Berechtigungsstufe, mit der `rdpl.runCommand` seinen Befehl ausführt. `2` lässt zu, was ein Befehlsblock darf, `4` alles                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `commands.commandLevels` | Liste von `name=level`              | leer     | Die Berechtigungsstufe jedes Teils von `/rdplserver`, ein `name=level`-Eintrag pro Teil, auf der Skala, die `goto` benutzt: `4` sperrt einen Teil für alle, `3` nur Operatoren, `2` auch einen Befehlsblock, `0` jeden. Ein nicht aufgeführter Teil behält seine eigene Stufe: `2` für `card`, `data`, `portway`, `environment`, `season`, `portal` und `talk open`, `0` für `intro`, `team`, `round`, `game`, `sneak`, `talk` und `weight own` (das einfache `/rdplserver weight`, das dein eigenes Gewicht liest), die Stufe der Claims-Datei für `claim`, `unclaim` und `claims`, und `3` für alle anderen. `goto` und `game` behalten `gotoLevel` und `gameLevels`. Die Tab-Vervollständigung bietet nur die Teile an, die ein Absender ausführen darf |

## Die Steuerungsebene

*steuerung*

Alles, was Generierung unterbindet oder verändert, ist in Gruppen zusammengefasst, und jede Gruppe hat einen Schlüssel in der Config-Kategorie `control` mit drei Werten:

| Wert      | Was er bedeutet                                                      |
| --------- | -------------------------------------------------------------------- |
| `default` | Das Pack entscheidet. Die Config-Werte sind der Rückfall             |
| `global`  | Die Config gewinnt. Pack-Abschnitte werden ignoriert                 |
| `off`     | Die Gruppe ist ganz abgeschaltet, und kein Pack kann sie einschalten |

Die Gruppen sind `ores`, `biomes`, `generators`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `commands` und `server`.

Einstellungen lösen sich in der Reihenfolge **Biom → Weltvorlage → Config** auf. Der `settings`-Block einer Weltvorlage nutzt dieselben Schlüsselnamen wie die Config, ein Pack setzt sie also genauso, wie du es tun würdest:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "monsterCap": 40,
    "flatBedrock": true,
    "worldGameMode": "creative",
    "oreWhitelist": ["minecraft", "mypack"],
    "pregenOnNewWorld": 63
  }
}
```

Steht die Steuerung einer Gruppe auf `default`, gewinnen diese Werte, auf `global` werden sie ignoriert, und auf `off` tut die ganze Gruppe nichts, egal was ein Pack sagt.

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](08-game-modes.md) · [Weiter →](09-control-2.md)
